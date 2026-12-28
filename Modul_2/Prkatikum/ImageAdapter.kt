package com.example.myapplication

import android.content.Context
import android.graphics.Color
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter

class ImageAdapter(private val context: Context) : BaseAdapter() {

    private val colors = intArrayOf(
        Color.rgb(248, 200, 220),
        Color.rgb(216, 201, 240),
        Color.rgb(205, 232, 213),
        Color.rgb(249, 226, 174),
        Color.rgb(250, 210, 190),
        Color.rgb(190, 220, 235)
    )

    override fun getCount(): Int = colors.size

    override fun getItem(position: Int): Any = colors[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(
        position: Int,
        convertView: View?,
        parent: ViewGroup?
    ): View {
        val view = View(context)
        view.layoutParams = ViewGroup.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            130
        )
        view.setBackgroundColor(colors[position])
        return view
    }
}
