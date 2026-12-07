package com.yunke.login;
public class a {
    private static android.os.Handler a;

    public a()
    {
        return;
    }

    public static int a(android.content.Context p0, float p1)
    {
        return ((int) ((p1 * p0.getResources().getDisplayMetrics().density) + 1056964608));
    }

    private static void b(Runnable p2)
    {
        if (android.os.Looper.getMainLooper() != android.os.Looper.myLooper()) {
            com.yunke.login.a.a.post(p2);
            return;
        } else {
            p2.run();
            return;
        }
    }

    public static int c(android.content.Context p1)
    {
        int v1_2 = ((android.view.WindowManager) p1.getSystemService("window"));
        android.util.DisplayMetrics v0_2 = new android.util.DisplayMetrics();
        v1_2.getDefaultDisplay().getMetrics(v0_2);
        return v0_2.widthPixels;
    }

    public static int d(android.content.Context p1, boolean p2)
    {
        int v1_5 = ((android.view.WindowManager) p1.getSystemService("window"));
        android.util.DisplayMetrics v0_2 = new android.util.DisplayMetrics();
        v1_5.getDefaultDisplay().getMetrics(v0_2);
        int v1_7 = v0_2.widthPixels;
        if (p2 != 0) {
            return ((int) (((float) v1_7) / v0_2.density));
        } else {
            return v1_7;
        }
    }

    public static void e(android.view.View p1, int p2, int p3)
    {
        android.view.ViewGroup$LayoutParams v0 = p1.getLayoutParams();
        if (v0 != null) {
            v0.width = p2;
            v0.height = p3;
            p1.setLayoutParams(v0);
            p1.requestLayout();
            return;
        } else {
            return;
        }
    }

    public static void f(android.app.Activity p2)
    {
        android.view.Window v2_1 = p2.getWindow();
        v2_1.clearFlags(67108864);
        v2_1.getDecorView().setSystemUiVisibility(1280);
        v2_1.addFlags(-2147483648);
        v2_1.setStatusBarColor(0);
        return;
    }

    public static void g(android.content.Context p2, String p3)
    {
        com.yunke.login.a.a = new android.os.Handler(android.os.Looper.getMainLooper());
        com.yunke.login.a.b(new com.yunke.login.a$a(p2, p3));
        return;
    }
}
