package com.andaxin.core.design

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Segoe Fluent 风格线条图标（WinUI 3 那个味儿）：细线条、圆角端点、几何感。
 *
 * 全部自己用 Compose Path 按 24×24 网格手绘，不复制微软字体文件与字形数据。
 * 线宽统一为边长的 1/16 左右，端点与转角一律圆角，和底栏 Swift 侧
 * `FluentTabIcon` 是同一套画法，两边看着是一家人。
 */
enum class FluentGlyph {
    Home, Calendar, Mail, Megaphone, Person,
    Sport, Dorm, Card, Wrench, Book, Check, Grid,
    Todo, Play, People, Medal, Badge, Sprout, Pin, History, Sliders, Info,
}

@Composable
fun FluentIcon(
    glyph: FluentGlyph,
    color: Color,
    modifier: Modifier = Modifier,
    size: Dp = 22.dp,
) {
    Canvas(modifier.size(size)) {
        val u = this.size.minDimension / 24f
        val stroke = Stroke(
            width = 1.55f * u,
            cap = StrokeCap.Round,
            join = StrokeJoin.Round,
        )
        fun p(x: Float, y: Float) = Offset(x * u, y * u)
        fun line(x1: Float, y1: Float, x2: Float, y2: Float) =
            drawLine(color, p(x1, y1), p(x2, y2), stroke.width, StrokeCap.Round)
        fun path(block: Path.() -> Unit) {
            val path = Path().apply(block)
            drawPath(path, color, style = stroke)
        }
        fun Path.m(x: Float, y: Float) = moveTo(x * u, y * u)
        fun Path.l(x: Float, y: Float) = lineTo(x * u, y * u)
        fun roundRect(x: Float, y: Float, w: Float, h: Float, r: Float) = drawRoundRect(
            color = color,
            topLeft = p(x, y),
            size = Size(w * u, h * u),
            cornerRadius = CornerRadius(r * u, r * u),
            style = stroke,
        )
        fun circle(cx: Float, cy: Float, r: Float) =
            drawCircle(color, r * u, p(cx, cy), style = stroke)

        when (glyph) {
            FluentGlyph.Home -> path {
                m(4f, 11f); l(12f, 4f); l(20f, 11f)
                m(6f, 9.5f); l(6f, 20f); l(18f, 20f); l(18f, 9.5f)
                m(10f, 20f); l(10f, 14.5f); l(14f, 14.5f); l(14f, 20f)
            }
            FluentGlyph.Calendar -> {
                roundRect(4f, 5.5f, 16f, 15f, 2.5f)
                line(4f, 10f, 20f, 10f)
                line(8.5f, 3.5f, 8.5f, 7.5f)
                line(15.5f, 3.5f, 15.5f, 7.5f)
                drawCircle(color, 1.15f * u, p(8.5f, 14.5f))
                drawCircle(color, 1.15f * u, p(12f, 14.5f))
                drawCircle(color, 1.15f * u, p(15.5f, 14.5f))
            }
            FluentGlyph.Mail -> {
                roundRect(3.5f, 6f, 17f, 12.5f, 2.5f)
                path { m(4.5f, 8f); l(12f, 13.5f); l(19.5f, 8f) }
            }
            FluentGlyph.Megaphone -> path {
                m(4f, 10.5f); l(4f, 14.5f); l(7f, 14.5f)
                l(17.5f, 19f); l(17.5f, 5.5f); l(7f, 10.5f); l(4f, 10.5f)
                m(7.5f, 14.5f); l(8.5f, 19.5f); l(11f, 19.5f)
                m(20.5f, 9.5f); l(20.5f, 15f)
            }
            FluentGlyph.Person -> {
                circle(12f, 8.5f, 3.8f)
                path {
                    m(5f, 20.5f)
                    cubicTo(5f * u, 16.5f * u, 8f * u, 14.5f * u, 12f * u, 14.5f * u)
                    cubicTo(16f * u, 14.5f * u, 19f * u, 16.5f * u, 19f * u, 20.5f * u)
                }
            }
            FluentGlyph.Sport -> {
                // 跑者：头 + 躯干 + 摆臂摆腿，Segoe 里 PersonRunning 的简化骨架
                circle(15.5f, 4.8f, 2.2f)
                path {
                    m(13.5f, 8f); l(10.5f, 12.5f); l(13f, 15.5f); l(12f, 20.5f)
                    m(10.5f, 12.5f); l(7f, 15f); l(4.5f, 13.5f)
                    m(12.8f, 9.5f); l(16f, 11.5f); l(18.5f, 10.5f)
                    m(13f, 15.5f); l(16.5f, 17.5f); l(19.5f, 17f)
                }
            }
            FluentGlyph.Dorm -> {
                // 床：床头 + 床面 + 枕头
                path {
                    m(3.5f, 18.5f); l(3.5f, 7f)
                    m(3.5f, 14.5f); l(20.5f, 14.5f); l(20.5f, 18.5f)
                    m(3.5f, 17f); l(20.5f, 17f)
                }
                roundRect(5.5f, 11f, 5.5f, 3.5f, 1.5f)
            }
            FluentGlyph.Card -> {
                roundRect(3.5f, 6f, 17f, 12.5f, 2.5f)
                line(3.5f, 10f, 20.5f, 10f)
                line(6.5f, 15.5f, 10.5f, 15.5f)
            }
            FluentGlyph.Wrench -> path {
                // 扳手：开口圆头 + 斜柄
                m(15.5f, 4.5f)
                cubicTo(13f * u, 4f * u, 10.5f * u, 6f * u, 10.8f * u, 8.8f * u)
                l(4.8f, 14.8f)
                cubicTo(3.8f * u, 15.8f * u, 3.8f * u, 17.5f * u, 4.8f * u, 18.5f * u)
                cubicTo(5.8f * u, 19.5f * u, 7.5f * u, 19.5f * u, 8.5f * u, 18.5f * u)
                l(14.5f, 12.5f)
                cubicTo(17.3f * u, 12.8f * u, 19.5f * u, 10.5f * u, 19f * u, 8f * u)
                l(16f, 10.8f); l(13.2f, 8f); l(15.5f, 4.5f)
            }
            FluentGlyph.Book -> path {
                m(6f, 4f); l(17.5f, 4f); l(17.5f, 20f); l(6f, 20f)
                cubicTo(4.8f * u, 20f * u, 4f * u, 19f * u, 4f * u, 17.8f * u)
                l(4f, 6.2f)
                cubicTo(4f * u, 5f * u, 4.8f * u, 4f * u, 6f * u, 4f * u)
                m(4f, 17.8f); l(17.5f, 17.8f)
                m(8.5f, 8.5f); l(14f, 8.5f)
            }
            FluentGlyph.Check -> {
                roundRect(4.5f, 4.5f, 15f, 15f, 3.5f)
                path { m(8.5f, 12.5f); l(11f, 15f); l(15.5f, 9.5f) }
            }
            FluentGlyph.Grid -> {
                roundRect(4f, 4f, 7f, 7f, 2f)
                roundRect(13f, 4f, 7f, 7f, 2f)
                roundRect(4f, 13f, 7f, 7f, 2f)
                roundRect(13f, 13f, 7f, 7f, 2f)
            }
            FluentGlyph.Todo -> {
                // 清单板：板身 + 顶部夹子 + 对勾与两行字
                roundRect(5.5f, 4.5f, 13f, 16f, 2.5f)
                roundRect(9f, 3f, 6f, 3.5f, 1.5f)
                path { m(8.5f, 11.5f); l(10.2f, 13.2f); l(13.5f, 9.8f) }
                line(15f, 11.5f, 16.5f, 11.5f)
                line(8.5f, 16.5f, 15.5f, 16.5f)
            }
            FluentGlyph.Play -> {
                // 屏幕 + 播放三角（AI 课堂录播）
                roundRect(3.5f, 5f, 17f, 13f, 2.5f)
                path { m(10.5f, 9f); l(15.5f, 11.5f); l(10.5f, 14f); l(10.5f, 9f) }
                line(9f, 21f, 15f, 21f)
            }
            FluentGlyph.People -> {
                // 双人：前一位完整，后一位只露头与肩
                circle(9.5f, 8.5f, 3.5f)
                path {
                    m(3.5f, 20.5f)
                    cubicTo(3.5f * u, 16.8f * u, 6f * u, 15f * u, 9.5f * u, 15f * u)
                    cubicTo(13f * u, 15f * u, 15.5f * u, 16.8f * u, 15.5f * u, 20.5f * u)
                }
                path {
                    m(15.8f, 5.6f)
                    cubicTo(17.8f * u, 5.2f * u, 19.8f * u, 6.8f * u, 19.8f * u, 9f * u)
                    cubicTo(19.8f * u, 10.8f * u, 18.6f * u, 12.2f * u, 17f * u, 12.6f * u)
                    m(17.5f, 15.8f)
                    cubicTo(19.3f * u, 16.6f * u, 20.5f * u, 18.2f * u, 20.5f * u, 20.5f * u)
                }
            }
            FluentGlyph.Medal -> {
                // 奖章：圆章 + 章心星点 + 两条缎带
                circle(12f, 9.5f, 5.5f)
                drawCircle(color, 1.3f * u, p(12f, 9.5f))
                path {
                    m(8.8f, 14f); l(7f, 20.5f); l(10.5f, 18.8f); l(12f, 20.8f)
                    m(15.2f, 14f); l(17f, 20.5f); l(13.5f, 18.8f); l(12f, 20.8f)
                }
            }
            FluentGlyph.Badge -> path {
                // 五角星徽章（素质学分）
                m(12f, 3.8f); l(14.5f, 9.2f); l(20.3f, 9.8f); l(15.9f, 13.7f)
                l(17.3f, 19.4f); l(12f, 16.3f); l(6.7f, 19.4f); l(8.1f, 13.7f)
                l(3.7f, 9.8f); l(9.5f, 9.2f); l(12f, 3.8f)
            }
            FluentGlyph.Sprout -> {
                // 幼苗：茎 + 两片叶（劳动教育）
                path {
                    m(12f, 21f); l(12f, 12f)
                    m(12f, 12f)
                    cubicTo(12f * u, 8.5f * u, 9.5f * u, 6f * u, 5.5f * u, 5.8f * u)
                    cubicTo(5.8f * u, 9.8f * u, 8.2f * u, 12f * u, 12f * u, 12f * u)
                    m(12f, 10f)
                    cubicTo(12f * u, 6.8f * u, 14.2f * u, 4.8f * u, 18f * u, 4.6f * u)
                    cubicTo(17.8f * u, 8.4f * u, 15.6f * u, 10.2f * u, 12f * u, 10f * u)
                }
                line(7f, 21f, 17f, 21f)
            }
            FluentGlyph.Pin -> {
                // 定位针（离返校）
                path {
                    m(12f, 21f)
                    cubicTo(12f * u, 21f * u, 5.5f * u, 15.5f * u, 5.5f * u, 10.5f * u)
                    cubicTo(5.5f * u, 6.8f * u, 8.4f * u, 4f * u, 12f * u, 4f * u)
                    cubicTo(15.6f * u, 4f * u, 18.5f * u, 6.8f * u, 18.5f * u, 10.5f * u)
                    cubicTo(18.5f * u, 15.5f * u, 12f * u, 21f * u, 12f * u, 21f * u)
                }
                circle(12f, 10.5f, 2.6f)
            }
            FluentGlyph.History -> {
                // 时钟 + 回溯箭头（运动记录）
                path {
                    m(5.2f, 6.2f)
                    cubicTo(7f * u, 4.2f * u, 9.6f * u, 3.2f * u, 12.4f * u, 3.4f * u)
                    cubicTo(17.2f * u, 3.8f * u, 20.6f * u, 7.6f * u, 20.6f * u, 12.4f * u)
                    cubicTo(20.6f * u, 17.4f * u, 16.8f * u, 21f * u, 12f * u, 21f * u)
                    cubicTo(7.2f * u, 21f * u, 3.4f * u, 17.4f * u, 3.4f * u, 12.4f * u)
                    cubicTo(3.4f * u, 10.4f * u, 4f * u, 8.4f * u, 5.2f * u, 6.8f * u)
                }
                path { m(3.6f, 3.8f); l(5.2f, 6.8f); l(8.2f, 5.6f) }
                path { m(12f, 8f); l(12f, 12.4f); l(15.2f, 14.2f) }
            }
            FluentGlyph.Sliders -> {
                // 三根调节滑杆（主题/材质）
                line(4f, 7f, 20f, 7f)
                line(4f, 12f, 20f, 12f)
                line(4f, 17f, 20f, 17f)
                circle(9f, 7f, 2.3f)
                circle(15.5f, 12f, 2.3f)
                circle(7.5f, 17f, 2.3f)
            }
            FluentGlyph.Info -> {
                circle(12f, 12f, 8.5f)
                drawCircle(color, 1.3f * u, p(12f, 8f))
                line(12f, 11.5f, 12f, 16.5f)
            }
        }
    }
}
