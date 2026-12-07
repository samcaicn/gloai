package com.yunke.view.stickyhead.utils;
public class a {

    public a()
    {
        return;
    }

    public static void a(android.graphics.Canvas p3, android.graphics.drawable.Drawable p4, android.view.View p5, android.view.ViewGroup$MarginLayoutParams p6)
    {
        int v0_2 = ((p5.getLeft() - p6.leftMargin) - p4.getIntrinsicWidth());
        int v1_1 = ((p5.getRight() + p6.rightMargin) + p4.getIntrinsicWidth());
        int v5_2 = (p5.getBottom() + p6.bottomMargin);
        p4.setBounds(v0_2, v5_2, v1_1, (p4.getIntrinsicHeight() + v5_2));
        p4.draw(p3);
        return;
    }

    public static void b(android.graphics.Canvas p3, android.graphics.drawable.Drawable p4, android.view.View p5, android.view.ViewGroup$MarginLayoutParams p6)
    {
        int v0_1 = (p5.getLeft() - p6.leftMargin);
        int v1_2 = (p5.getRight() + p6.rightMargin);
        int v5_1 = (p5.getBottom() + p6.bottomMargin);
        p4.setBounds(v0_1, v5_1, v1_2, (p4.getIntrinsicHeight() + v5_1));
        p4.draw(p3);
        return;
    }

    public static void c(android.graphics.Canvas p3, android.graphics.drawable.Drawable p4, android.view.View p5, android.view.ViewGroup$MarginLayoutParams p6)
    {
        int v0_2 = ((p5.getTop() - p6.topMargin) - p4.getIntrinsicHeight());
        int v1_1 = ((p5.getBottom() + p6.bottomMargin) + p4.getIntrinsicHeight());
        int v5_3 = ((p5.getLeft() - p6.leftMargin) - p4.getIntrinsicWidth());
        p4.setBounds(v5_3, v0_2, (p4.getIntrinsicWidth() + v5_3), v1_1);
        p4.draw(p3);
        return;
    }

    public static void d(android.graphics.Canvas p3, android.graphics.drawable.Drawable p4, android.view.View p5, android.view.ViewGroup$MarginLayoutParams p6)
    {
        int v0_1 = (p5.getTop() - p6.topMargin);
        int v1_2 = (p5.getBottom() + p6.bottomMargin);
        int v5_2 = ((p5.getLeft() - p6.leftMargin) - p4.getIntrinsicWidth());
        p4.setBounds(v5_2, v0_1, (p4.getIntrinsicWidth() + v5_2), v1_2);
        p4.draw(p3);
        return;
    }

    public static void e(android.graphics.Canvas p3, android.graphics.drawable.Drawable p4, android.view.View p5, android.view.ViewGroup$MarginLayoutParams p6)
    {
        int v0_2 = ((p5.getTop() - p6.topMargin) - p4.getIntrinsicHeight());
        int v1_1 = ((p5.getBottom() + p6.bottomMargin) + p4.getIntrinsicHeight());
        int v5_2 = (p5.getRight() + p6.rightMargin);
        p4.setBounds(v5_2, v0_2, (p4.getIntrinsicWidth() + v5_2), v1_1);
        p4.draw(p3);
        return;
    }

    public static void f(android.graphics.Canvas p3, android.graphics.drawable.Drawable p4, android.view.View p5, android.view.ViewGroup$MarginLayoutParams p6)
    {
        int v0_1 = (p5.getTop() - p6.topMargin);
        int v1_2 = (p5.getBottom() + p6.bottomMargin);
        int v5_1 = (p5.getRight() + p6.rightMargin);
        p4.setBounds(v5_1, v0_1, (p4.getIntrinsicWidth() + v5_1), v1_2);
        p4.draw(p3);
        return;
    }

    public static void g(android.graphics.Canvas p3, android.graphics.drawable.Drawable p4, android.view.View p5, android.view.ViewGroup$MarginLayoutParams p6)
    {
        int v0_2 = ((p5.getLeft() - p6.leftMargin) - p4.getIntrinsicWidth());
        int v1_1 = ((p5.getRight() + p6.rightMargin) + p4.getIntrinsicWidth());
        int v5_3 = ((p5.getTop() - p6.topMargin) - p4.getIntrinsicHeight());
        p4.setBounds(v0_2, v5_3, v1_1, (p4.getIntrinsicHeight() + v5_3));
        p4.draw(p3);
        return;
    }

    public static void h(android.graphics.Canvas p3, android.graphics.drawable.Drawable p4, android.view.View p5, android.view.ViewGroup$MarginLayoutParams p6)
    {
        int v0_1 = (p5.getLeft() - p6.leftMargin);
        int v1_2 = (p5.getRight() + p6.rightMargin);
        int v5_2 = ((p5.getTop() - p6.topMargin) - p4.getIntrinsicHeight());
        p4.setBounds(v0_1, v5_2, v1_2, (p4.getIntrinsicHeight() + v5_2));
        p4.draw(p3);
        return;
    }
}
