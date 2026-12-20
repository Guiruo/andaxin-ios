package com.andaxin.core.design

import androidx.compose.ui.graphics.Color

/**
 * 调色板。数值来自我们已经定稿并装机验收过的那套外观（十六进制是事实，不是表达式），
 * 名字和分组重新起：亮色按"纸/卡/沙"分三层底，暗色按"夜"分三层底，墨是文字。
 */
object Palette {

    // 亮色：三层底 + 墨
    val Paper = Color(0xFFF4F8FC)
    val Cream = Color(0xFFFCFDFE)
    val Card = Color(0xFFFFFFFF)
    val Sand = Color(0xFFEAF1F8)
    val SandDeep = Color(0xFFD6E3F0)
    val Hairline = Color(0x14162A44)

    /*
     * 墨色五档是**按 WCAG AA 现算过一遍再定的**（10-21 凌晨，脚本在 `lxtmp/contrast.py`）。
     * 以前下面三档是凭手感往浅里走的：`InkFaint` 在纸色上只有 **2.41:1**、`InkGhost` **1.51:1**，
     * 而 `faint` 是拿来写时间戳和每一行副标题的 —— 那不是装饰，是正文。
     * 现在这五档在纸 #F4F6F9 上的对比度是 15.8 / 9.5 / 6.3 / 4.6 / 3.1：
     * 写小字的四档全部 ≥4.5（AA），只有最浅那档留给占位符、禁用态这类"看不清也没关系"的东西。
     * 层级没有变平：步长从"浅到糊"换成"深到能读"，五档还是一档比一档轻。
     */
    val Ink = Color(0xFF16233A)
    val InkSoft = Color(0xFF33445E)
    val InkMuted = Color(0xFF4E617A)
    val InkFaint = Color(0xFF5C6F88)
    val InkGhost = Color(0xFF7E92AB)

    // 暗色
    val NightPaper = Color(0xFF0E1116)
    val NightCream = Color(0xFF12161D)
    val NightCard = Color(0xFF1B212B)
    val NightSand = Color(0xFF242C38)
    val NightSandDeep = Color(0xFF323D4D)
    /** 夜间那张校园卡：白天用系统天蓝整块，在黑底上是一块刺眼的灯板，压深一档。 */
    val NightCardBlue = Color(0xFF1C2E47)
    val NightHairline = Color(0x14FFFFFF)

    val NightInk = Color(0xFFF2F5F9)
    val NightInkSoft = Color(0xFFCBD6E4)
    val NightInkMuted = Color(0xFF9FB0C4)
    // 同上一趟浅色阶梯一起量的：这两档以前是 3.90 / 2.15，写时间戳和副标题读不动。
    // 现在夜纸 #0E1116 上是 15.7 / 11.4 / 7.3 / 5.0 / 3.1；faint 单独再按夜卡 #161A21 上
    // 也够（4.63）复核过一次 —— 大部分副标题是写在卡里的。
    val NightInkFaint = Color(0xFF8296AE)
    val NightInkGhost = Color(0xFF5F7189)

    // 语义色：亮/暗各一档，soft 是同一色的低透明版，用来做底色而不是描边
    val Blue = Color(0xFF007AFF)
    val BlueSoft = Color(0x1A007AFF)
    val BlueGlow = Color(0x12007AFF)
    val Teal = Color(0xFF0E9F8F)
    val TealSoft = Color(0x1A0E9F8F)
    val Amber = Color(0xFFF59E0B)
    val AmberSoft = Color(0x1AF59E0B)
    /*
     * 状态色里"拿去写小字"的那一档。上面 `Teal`/`Amber` 是给大数字、圆点、淡底用的，
     * 直接写 12sp 的状态字（通过 / 审批中）在纸色上只有 3.46 和 1.98:1 —— 琥珀那颗几乎读不出。
     * 所以同一族压深一档只给文字：`TealInk` 4.71、`AmberInk` 4.72（AA 门槛 4.5）。
     * 夜间不用另压：`NightTeal` 10.1、`NightAmber` 11.3，本来就在浅的那一头。
     */
    val TealInk = Color(0xFF007C70)
    val AmberInk = Color(0xFFAD5600)
    val Violet = Color(0xFF6FA3DC)
    val VioletSoft = Color(0x1A6FA3DC)
    val Slate = Color(0xFF71859E)
    val SlateSoft = Color(0x1A71859E)
    /** 报错文字、失败状态都吃这颗。原来是 #E5484D，纸色上 3.61:1，写小字不合格 → 压到 4.73。 */
    val Rose = Color(0xFFCC333A)

    val NightBlue = Color(0xFF5EB1FF)
    val NightBlueSoft = Color(0x2E5EB1FF)
    val NightTeal = Color(0xFF4FD1C5)
    val NightTealSoft = Color(0x334FD1C5)
    val NightAmber = Color(0xFFFBBF24)
    val NightAmberSoft = Color(0x33FBBF24)
    val NightViolet = Color(0xFFA8C8EE)
    val NightVioletSoft = Color(0x2EA8C8EE)
    val NightSlate = Color(0xFF94A3B8)
    val NightSlateSoft = Color(0x3394A3B8)
    val NightRose = Color(0xFFFF8080)
}
