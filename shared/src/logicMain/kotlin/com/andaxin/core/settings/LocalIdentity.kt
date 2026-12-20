package com.andaxin.core.settings

import com.andaxin.core.store.Store
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/*
 * 本机自定义显示 ID（昵称）。
 *
 * 只存在本机那份首选项文件里（Store，键 identity.displayId），不上传、
 * 不改学校账号的真实姓名/学号。显示处（首页问候、「我的」、个人信息）
 * 优先用它，空串 = 没设置，退回校方给的原值。
 * 头像图片同理只存本机文件，走 AvatarDeps 宿主口，不进这里。
 */
class IdentityStore(private val store: Store) {

    /** 自定义显示 ID；空串 = 未设置。 */
    val displayId: Flow<String> = store.text(KEY_DISPLAY_ID).map { it.orEmpty() }

    suspend fun saveDisplayId(value: String) {
        store.setText(KEY_DISPLAY_ID, value.trim().ifBlank { null })
    }

    suspend fun clear() {
        store.setText(KEY_DISPLAY_ID, null)
    }

    private companion object {
        const val KEY_DISPLAY_ID = "identity.displayId"
    }
}
