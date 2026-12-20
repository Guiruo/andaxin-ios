import UIKit

/// Segoe Fluent 风格底栏图标（WinUI 3 那个味儿）：细线条、圆角端点、几何感。
///
/// 全部自己用 UIBezierPath 按 24×24 网格手绘，不复制微软字体文件与字形数据；
/// 与共享层 `FluentIcons.kt` 是同一套坐标与线宽，底栏和页内入口看着是一家人。
/// 产出模板图（alwaysTemplate），选中/未选中由 UITabBar 的 tint 上色。
enum FluentTabGlyph {
    case home, calendar, mail, megaphone, person
}

enum FluentTabIcon {

    static func image(_ glyph: FluentTabGlyph, size: CGFloat = 26) -> UIImage {
        let format = UIGraphicsImageRendererFormat()
        format.opaque = false
        let renderer = UIGraphicsImageRenderer(
            size: CGSize(width: size, height: size),
            format: format
        )
        let image = renderer.image { ctx in
            let u = size / 24
            let cg = ctx.cgContext
            cg.setStrokeColor(UIColor.black.cgColor)
            cg.setFillColor(UIColor.black.cgColor)
            cg.setLineWidth(1.55 * u)
            cg.setLineCap(.round)
            cg.setLineJoin(.round)

            func p(_ x: CGFloat, _ y: CGFloat) -> CGPoint {
                CGPoint(x: x * u, y: y * u)
            }
            func stroke(_ build: (UIBezierPath) -> Void) {
                let path = UIBezierPath()
                path.lineWidth = 1.55 * u
                path.lineCapStyle = .round
                path.lineJoinStyle = .round
                build(path)
                path.stroke()
            }
            func line(_ x1: CGFloat, _ y1: CGFloat, _ x2: CGFloat, _ y2: CGFloat) {
                stroke { path in
                    path.move(to: p(x1, y1))
                    path.addLine(to: p(x2, y2))
                }
            }
            func roundRect(_ x: CGFloat, _ y: CGFloat, _ w: CGFloat, _ h: CGFloat, _ r: CGFloat) {
                stroke { path in
                    path.append(UIBezierPath(
                        roundedRect: CGRect(x: x * u, y: y * u, width: w * u, height: h * u),
                        cornerRadius: r * u
                    ))
                }
            }

            switch glyph {
            case .home:
                stroke { path in
                    path.move(to: p(4, 11)); path.addLine(to: p(12, 4)); path.addLine(to: p(20, 11))
                    path.move(to: p(6, 9.5)); path.addLine(to: p(6, 20))
                    path.addLine(to: p(18, 20)); path.addLine(to: p(18, 9.5))
                    path.move(to: p(10, 20)); path.addLine(to: p(10, 14.5))
                    path.addLine(to: p(14, 14.5)); path.addLine(to: p(14, 20))
                }
            case .calendar:
                roundRect(4, 5.5, 16, 15, 2.5)
                line(4, 10, 20, 10)
                line(8.5, 3.5, 8.5, 7.5)
                line(15.5, 3.5, 15.5, 7.5)
                for cx in [8.5, 12, 15.5] as [CGFloat] {
                    let r = 1.15 * u
                    cg.fillEllipse(in: CGRect(x: cx * u - r, y: 14.5 * u - r, width: r * 2, height: r * 2))
                }
            case .mail:
                roundRect(3.5, 6, 17, 12.5, 2.5)
                stroke { path in
                    path.move(to: p(4.5, 8)); path.addLine(to: p(12, 13.5)); path.addLine(to: p(19.5, 8))
                }
            case .megaphone:
                stroke { path in
                    path.move(to: p(4, 10.5)); path.addLine(to: p(4, 14.5)); path.addLine(to: p(7, 14.5))
                    path.addLine(to: p(17.5, 19)); path.addLine(to: p(17.5, 5.5))
                    path.addLine(to: p(7, 10.5)); path.addLine(to: p(4, 10.5))
                    path.move(to: p(7.5, 14.5)); path.addLine(to: p(8.5, 19.5)); path.addLine(to: p(11, 19.5))
                    path.move(to: p(20.5, 9.5)); path.addLine(to: p(20.5, 15))
                }
            case .person:
                stroke { path in
                    path.append(UIBezierPath(
                        arcCenter: p(12, 8.5),
                        radius: 3.8 * u,
                        startAngle: 0,
                        endAngle: .pi * 2,
                        clockwise: true
                    ))
                }
                stroke { path in
                    path.move(to: p(5, 20.5))
                    path.addCurve(to: p(12, 14.5), controlPoint1: p(5, 16.5), controlPoint2: p(8, 14.5))
                    path.addCurve(to: p(19, 20.5), controlPoint1: p(16, 14.5), controlPoint2: p(19, 16.5))
                }
            }
        }
        return image.withRenderingMode(.alwaysTemplate)
    }
}
