package com.example.test

import android.view.View
import androidx.viewpager2.widget.ViewPager2
import kotlin.math.abs

class CardPageTransformer : ViewPager2.PageTransformer {

    override fun transformPage(page: View, position: Float) {
        val absPosition = abs(position)

        // 离开屏幕时缩小（最小缩放到 85%）
        val scale = 1f - 0.15f * absPosition
        page.scaleX = scale
        page.scaleY = scale

        // 离开屏幕时变透明（最低 40% 不透明度）
        page.alpha = 1f - 0.6f * absPosition
    }
}
