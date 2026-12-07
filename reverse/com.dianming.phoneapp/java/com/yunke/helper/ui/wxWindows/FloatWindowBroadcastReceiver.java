package com.yunke.helper.ui.wxWindows;
public final class FloatWindowBroadcastReceiver extends android.content.BroadcastReceiver {
    public static final int a;

    static FloatWindowBroadcastReceiver()
    {
        return;
    }

    public FloatWindowBroadcastReceiver()
    {
        return;
    }

    public void onReceive(android.content.Context p4, android.content.Intent p5)
    {
        int v4_0;
        if (p5 == 0) {
            v4_0 = 0;
        } else {
            v4_0 = p5.getAction();
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(v4_0, "com.yunke.window.move")) {
            int v4_1 = p5.getIntExtra("updateX", -1);
            int v5_1 = p5.getIntExtra("updateY", -1);
            String v1_2 = new StringBuilder();
            v1_2.append("---移动悬浮球---updateX");
            v1_2.append(v4_1);
            v1_2.append("---updateY");
            v1_2.append(v5_1);
            com.yunke.util.LogUtils.a.c(v1_2.toString());
            com.yunke.helper.ui.FloatWindowUtils.Q().X(v4_1, v5_1, "fl_menu_home_move");
        }
        return;
    }
}
