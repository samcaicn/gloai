package com.yunke.common.utils;
public class h {
    private static android.graphics.Point a;

    public h()
    {
        return;
    }

    public static int a(android.content.Context p1, int p2)
    {
        return ((int) android.util.TypedValue.applyDimension(1, ((float) p2), p1.getResources().getDisplayMetrics()));
    }

    public static int b(android.content.Context p1)
    {
        if (com.yunke.common.utils.h.a == null) {
            com.yunke.common.utils.h.a = new android.graphics.Point();
            ((android.view.WindowManager) p1.getSystemService("window")).getDefaultDisplay().getSize(com.yunke.common.utils.h.a);
        }
        return com.yunke.common.utils.h.a.y;
    }

    public static int c(android.content.Context p1)
    {
        if (com.yunke.common.utils.h.a == null) {
            com.yunke.common.utils.h.a = new android.graphics.Point();
            ((android.view.WindowManager) p1.getSystemService("window")).getDefaultDisplay().getSize(com.yunke.common.utils.h.a);
        }
        return com.yunke.common.utils.h.a.x;
    }
}
