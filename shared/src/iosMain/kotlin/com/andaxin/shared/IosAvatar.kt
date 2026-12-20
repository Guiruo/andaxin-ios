package com.andaxin.shared

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.layout.ContentScale
import com.andaxin.core.store.AppFiles
import com.andaxin.feature.me.AvatarDeps
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.addressOf
import kotlinx.cinterop.usePinned
import kotlinx.coroutines.flow.MutableStateFlow
import platform.Foundation.NSData
import platform.Foundation.getBytes
import platform.UIKit.UIApplication
import platform.UIKit.UIImage
import platform.UIKit.UIImageJPEGRepresentation
import platform.UIKit.UIImagePickerController
import platform.UIKit.UIImagePickerControllerDelegateProtocol
import platform.UIKit.UIImagePickerControllerOriginalImage
import platform.UIKit.UIImagePickerControllerSourceType
import platform.UIKit.UINavigationControllerDelegateProtocol
import platform.UIKit.UIViewController
import platform.darwin.NSObject

/*
 * iOS 本机头像：相册选图（UIImagePickerController，photoLibrary）→ JPEG 落
 * Documents/avatar.jpg → Skia 解码画进圆里。只存本机，不上传、不改校方资料。
 *
 * 形状照 IosCamera 那台 picker：delegate 是 weak，handler 必须被强引用住 ——
 * 这里由 IosAvatar 本体持有（图上单例），不会被回收。
 * present 从 keyWindow 最上层 VC 弹（同 IosShare 的口径），因为 AvatarDeps.pick
 * 那根缝不带宿主 VC。
 */
@OptIn(ExperimentalForeignApi::class)
class IosAvatar(private val files: AppFiles) {

    private val presentFlow = MutableStateFlow(false)
    private val noteFlow = MutableStateFlow<String?>(null)
    private var bitmap: ImageBitmap? = null

    private val handler = PickerHandler { image ->
        val bytes = jpeg(image)
        if (bytes == null) {
            noteFlow.value = "这张图没读进来，换一张试试"
            return@PickerHandler
        }
        files.writeBytes(FILE, bytes)
        bitmap = IosImages.decodeBytes(bytes)
        presentFlow.value = bitmap != null
        noteFlow.value = if (bitmap != null) "头像已更新，只保存在本机" else "这张图没读进来，换一张试试"
    }

    val deps: AvatarDeps = AvatarDeps(
        present = presentFlow,
        draw = { size ->
            val bmp = bitmap
            if (bmp != null) {
                Image(
                    bitmap = bmp,
                    contentDescription = null,
                    modifier = Modifier.size(size),
                    contentScale = ContentScale.Crop,
                )
            }
        },
        pick = { presentPicker() },
        note = noteFlow,
        refresh = { refresh() },
        clear = { clear() },
    )

    private fun refresh() {
        if (bitmap != null) return
        val bytes = files.readBytes(FILE) ?: return
        bitmap = IosImages.decodeBytes(bytes)
        presentFlow.value = bitmap != null
    }

    private fun clear() {
        files.delete(FILE)
        bitmap = null
        presentFlow.value = false
        noteFlow.value = null
    }

    private fun presentPicker() {
        val root = UIApplication.sharedApplication.keyWindow()?.rootViewController ?: return
        var top: UIViewController = root
        while (true) {
            top = top.presentedViewController ?: break
        }
        val picker = UIImagePickerController()
        picker.sourceType =
            UIImagePickerControllerSourceType.UIImagePickerControllerSourceTypePhotoLibrary
        picker.delegate = handler
        top.presentViewController(picker, animated = true, completion = null)
    }

    private fun jpeg(image: UIImage): ByteArray? {
        val data: NSData = UIImageJPEGRepresentation(image, 0.85) ?: return null
        val n = data.length.toInt()
        if (n <= 0) return null
        val out = ByteArray(n)
        out.usePinned { data.getBytes(it.addressOf(0)) }
        return out
    }

    private class PickerHandler(
        private val onImage: (UIImage) -> Unit,
    ) : NSObject(), UIImagePickerControllerDelegateProtocol, UINavigationControllerDelegateProtocol {

        override fun imagePickerController(
            picker: UIImagePickerController,
            didFinishPickingMediaWithInfo: Map<Any?, *>,
        ) {
            picker.dismissViewControllerAnimated(true, null)
            val image = didFinishPickingMediaWithInfo[UIImagePickerControllerOriginalImage] as? UIImage
                ?: return
            onImage(image)
        }

        override fun imagePickerControllerDidCancel(picker: UIImagePickerController) {
            picker.dismissViewControllerAnimated(true, null)
        }
    }

    private companion object {
        const val FILE = "avatar.jpg"
    }
}
