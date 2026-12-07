package com.yunke.common.utils;
public class e0 {

    private e0()
    {
        throw new UnsupportedOperationException("cannot be instantiated");
    }

    public static int a(android.content.Context p1, int p2)
    {
        return ((int) android.util.TypedValue.applyDimension(1, ((float) p2), p1.getResources().getDisplayMetrics()));
    }

    public static int b(android.content.Context p1)
    {
        int v1_2 = ((android.view.WindowManager) p1.getSystemService("window"));
        android.util.DisplayMetrics v0_2 = new android.util.DisplayMetrics();
        v1_2.getDefaultDisplay().getMetrics(v0_2);
        return v0_2.heightPixels;
    }

    public static int c(android.content.Context p1)
    {
        int v1_2 = ((android.view.WindowManager) p1.getSystemService("window"));
        android.util.DisplayMetrics v0_2 = new android.util.DisplayMetrics();
        v1_2.getDefaultDisplay().getMetrics(v0_2);
        return v0_2.widthPixels;
    }

    public static int d(android.content.Context p3)
    {
        try {
            int v0_3 = Class.forName("com.android.internal.R$dimen");
            return p3.getResources().getDimensionPixelSize(Integer.parseInt(v0_3.getField("status_bar_height").get(v0_3.newInstance()).toString()));
        } catch (Exception) {
            return -1;
        }
    }

    public static android.graphics.Bitmap e(android.app.Activity p4)
    {
        android.view.View v0_1 = p4.getWindow().getDecorView();
        v0_1.setDrawingCacheEnabled(1);
        v0_1.buildDrawingCache();
        android.graphics.Bitmap v4_2 = android.graphics.Bitmap.createBitmap(v0_1.getDrawingCache(), 0, 0, com.yunke.common.utils.e0.c(p4), com.yunke.common.utils.e0.b(p4));
        v0_1.destroyDrawingCache();
        return v4_2;
    }

    public static android.graphics.Bitmap f(android.app.Activity p5)
    {
        android.view.View v0_1 = p5.getWindow().getDecorView();
        v0_1.setDrawingCacheEnabled(1);
        v0_1.buildDrawingCache();
        android.graphics.Bitmap v1_1 = v0_1.getDrawingCache();
        int v2_0 = new android.graphics.Rect();
        p5.getWindow().getDecorView().getWindowVisibleDisplayFrame(v2_0);
        int v2_1 = v2_0.top;
        android.graphics.Bitmap v5_3 = android.graphics.Bitmap.createBitmap(v1_1, 0, v2_1, com.yunke.common.utils.e0.c(p5), (com.yunke.common.utils.e0.b(p5) - v2_1));
        v0_1.destroyDrawingCache();
        return v5_3;
    }
}
