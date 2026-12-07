package com.yunke.lib_call.window;
public final class ForegroundAnchorWindow {
    public static final com.yunke.lib_call.window.ForegroundAnchorWindow INSTANCE = None;
    private static final String TAG = "ForegroundAnchor";
    private static volatile android.view.View anchorView;
    private static final android.os.Handler mainHandler;

    static ForegroundAnchorWindow()
    {
        com.yunke.lib_call.window.ForegroundAnchorWindow.INSTANCE = new com.yunke.lib_call.window.ForegroundAnchorWindow();
        com.yunke.lib_call.window.ForegroundAnchorWindow.mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    private ForegroundAnchorWindow()
    {
        return;
    }

    public static synthetic void a(android.content.Context p0)
    {
        com.yunke.lib_call.window.ForegroundAnchorWindow.show$lambda$0(p0);
        return;
    }

    public static synthetic void b()
    {
        com.yunke.lib_call.window.ForegroundAnchorWindow.hide$lambda$0();
        return;
    }

    private static final void hide$lambda$0()
    {
        String v1_0 = com.yunke.lib_call.window.ForegroundAnchorWindow.anchorView;
        if (v1_0 != null) {
            String v2_1 = 0;
            com.yunke.lib_call.window.ForegroundAnchorWindow.anchorView = 0;
            Object v3_1 = v1_0.getContext().getSystemService("window");
            if ((v3_1 instanceof android.view.WindowManager)) {
                v2_1 = ((android.view.WindowManager) v3_1);
            }
            if (v2_1 != null) {
                v2_1.removeViewImmediate(v1_0);
            }
            com.yunke.lib_common.util.LogUtil.w("ForegroundAnchor", "hide 前台锚点窗口已移除");
            return;
        } else {
            return;
        }
    }

    private static final void show$lambda$0(android.content.Context p8)
    {
        if (com.yunke.lib_call.window.ForegroundAnchorWindow.anchorView == null) {
            String v8_3 = p8.getApplicationContext();
            if (android.provider.Settings.canDrawOverlays(v8_3)) {
                String v8_2;
                String v0_5 = new android.view.View(v8_3);
                android.view.WindowManager$LayoutParams v2_1 = new android.view.WindowManager$LayoutParams(1, 1, 2038, 56, -3);
                v2_1.gravity = 8388659;
                v2_1.x = 0;
                v2_1.y = 0;
                String v8_1 = v8_3.getSystemService("window");
                if (!(v8_1 instanceof android.view.WindowManager)) {
                    v8_2 = 0;
                } else {
                    v8_2 = ((android.view.WindowManager) v8_1);
                }
                if (v8_2 != null) {
                    v8_2.addView(v0_5, v2_1);
                    com.yunke.lib_call.window.ForegroundAnchorWindow.anchorView = v0_5;
                    com.yunke.lib_common.util.LogUtil.w("ForegroundAnchor", "show 前台锚点窗口已显示");
                    return;
                } else {
                    com.yunke.lib_common.util.LogUtil.w("ForegroundAnchor", "show skip: WindowManager 不可用");
                    return;
                }
            } else {
                com.yunke.lib_common.util.LogUtil.w("ForegroundAnchor", "show skip: 无悬浮窗权限");
                return;
            }
        } else {
            return;
        }
    }

    public final void hide()
    {
        com.yunke.lib_call.window.ForegroundAnchorWindow.mainHandler.post(new j61(17));
        return;
    }

    public final void show(android.content.Context p3)
    {
        p3.getClass();
        com.yunke.lib_call.window.ForegroundAnchorWindow.mainHandler.post(new f1(p3, 6));
        return;
    }
}
