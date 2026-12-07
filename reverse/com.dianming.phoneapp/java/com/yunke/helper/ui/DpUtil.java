package com.yunke.helper.ui;
public class DpUtil {
    private static android.graphics.Point a;

    public DpUtil()
    {
        return;
    }

    public static int a(android.content.Context p1, int p2)
    {
        return ((int) android.util.TypedValue.applyDimension(1, ((float) p2), p1.getResources().getDisplayMetrics()));
    }

    public static int b(android.content.Context p1)
    {
        if (com.yunke.helper.ui.DpUtil.a == null) {
            com.yunke.helper.ui.DpUtil.a = new android.graphics.Point();
            ((android.view.WindowManager) p1.getSystemService("window")).getDefaultDisplay().getSize(com.yunke.helper.ui.DpUtil.a);
        }
        return com.yunke.helper.ui.DpUtil.a.y;
    }

    public static int c(android.content.Context p1)
    {
        if (com.yunke.helper.ui.DpUtil.a == null) {
            com.yunke.helper.ui.DpUtil.a = new android.graphics.Point();
            ((android.view.WindowManager) p1.getSystemService("window")).getDefaultDisplay().getSize(com.yunke.helper.ui.DpUtil.a);
        }
        return com.yunke.helper.ui.DpUtil.a.x;
    }
}
