package io.legado.app.ui.video.player

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View
import io.legado.app.R
import java.text.NumberFormat

/** 顶栏时钟旁的电池图标，横向电池，填充宽度随电量变化。 */
class VideoBatteryView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
) : View(context, attrs) {

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)

    var percent: Int = -1
        set(value) {
            val level = value.coerceIn(-1, 100)
            val description = if (level >= 0) {
                val formatted = NumberFormat.getPercentInstance().format(level / 100.0)
                context.getString(R.string.video_battery_level, formatted)
            } else {
                null
            }
            if (field != level || contentDescription != description) {
                field = level
                contentDescription = description
                visibility = if (level >= 0) VISIBLE else GONE
                invalidate()
            } else if (level < 0) {
                visibility = GONE
            }
        }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val scale = minOf(width / 23f, height / 12f)
        if (scale <= 0f) return
        canvas.save()
        canvas.translate((width - 23f * scale) / 2f, (height - 12f * scale) / 2f)
        canvas.scale(scale, scale)
        paint.color = Color.WHITE
        paint.style = Paint.Style.STROKE
        paint.strokeWidth = 1.2f
        // 电池主体
        canvas.drawRoundRect(1f, 1.5f, 20.4f, 10.5f, 2f, 2f, paint)
        // 右侧正极触点
        paint.style = Paint.Style.FILL
        canvas.drawRoundRect(20.9f, 4.4f, 22.9f, 7.6f, 0.7f, 0.7f, paint)
        if (percent > 0) {
            val left = 2.6f
            val right = 18.8f
            canvas.drawRoundRect(left, 3.1f, left + (right - left) * percent / 100f, 8.9f, 1f, 1f, paint)
        }
        canvas.restore()
    }
}
