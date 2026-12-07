package com.yunke.lib_call.window;
public final class WindowManage {
    public static final com.yunke.lib_call.window.WindowManage INSTANCE = None;
    private static final String TAG = "WindowManage";

    static WindowManage()
    {
        com.yunke.lib_call.window.WindowManage.INSTANCE = new com.yunke.lib_call.window.WindowManage();
        return;
    }

    private WindowManage()
    {
        return;
    }

    public final android.view.WindowManager$LayoutParams aiFloating(android.content.Context p7)
    {
        p7.getClass();
        android.view.WindowManager$LayoutParams v0_1 = new android.view.WindowManager$LayoutParams(-2, -2, 2038, 8, -3);
        v0_1.gravity = 51;
        v0_1.x = ((com.yunke.lib_common.util.DisplayUtil.getWidth(p7) / 2) - com.yunke.lib_common.util.DisplayUtil.dip2px(p7, 1112014848));
        v0_1.y = (com.yunke.lib_common.util.DisplayUtil.getHeight(p7) / 3);
        return v0_1;
    }

    public final android.view.WindowManager$LayoutParams aiTaskFloating(android.content.Context p8)
    {
        p8.getClass();
        int v7_6 = com.yunke.lib_common.util.DisplayUtil.dip2px(p8, 1097859072);
        int v0_1 = com.yunke.lib_common.util.DisplayUtil.dip2px(p8, 1120403456);
        android.view.WindowManager$LayoutParams v1_0 = new android.view.WindowManager$LayoutParams(-2, -2, 2038, 808, -3);
        v1_0.gravity = 51;
        v1_0.x = kotlin.ranges.RangesKt.coerceAtLeast(((com.yunke.lib_common.util.DisplayUtil.getWidth(p8) - v0_1) - v7_6), 0);
        v1_0.y = (com.yunke.lib_common.util.DisplayUtil.getHeight(p8) / 3);
        v1_0.setTitle("AITaskFloating");
        v1_0.layoutInDisplayCutoutMode = 1;
        if (android.os.Build$VERSION.SDK_INT >= 30) {
            p15.c(v1_0);
            p15.e(v1_0);
            p15.g(v1_0);
        }
        return v1_0;
    }

    public final android.view.WindowManager$LayoutParams fullScreen()
    {
        android.view.WindowManager$LayoutParams v0_1 = new android.view.WindowManager$LayoutParams(-1, -1, 2038, 1288, 4);
        v0_1.layoutInDisplayCutoutMode = 3;
        v0_1.systemUiVisibility = 512;
        return v0_1;
    }

    public final android.view.WindowManager$LayoutParams notification(android.content.Context p7)
    {
        p7.getClass();
        android.view.WindowManager$LayoutParams v0_1 = new android.view.WindowManager$LayoutParams(-1, -2, 2038, 8, -3);
        v0_1.height = com.yunke.lib_common.util.DisplayUtil.dip2px(p7, 1114636288);
        v0_1.width = (com.yunke.lib_common.util.DisplayUtil.getWidth(p7) - com.yunke.lib_common.util.DisplayUtil.dip2px(p7, 1106247680));
        v0_1.gravity = 49;
        return v0_1;
    }

    public final android.content.Context overlayContext(android.content.Context p4)
    {
        p4.getClass();
        android.content.Context v3_0 = p4.getApplicationContext();
        android.content.Context v4_3 = android.os.Build$VERSION.SDK_INT;
        if (v4_3 >= 30) {
            boolean v0_8 = com.yunke.lib_common.util.AppUtil.getPhoneType();
            if ((v0_8 != com.yunke.lib_common.bean.PhoneBrandEnum.HONOR) && (v0_8 != com.yunke.lib_common.bean.PhoneBrandEnum.HUAWEI)) {
                android.content.Context v4_1;
                boolean v0_2 = ((android.hardware.display.DisplayManager) v3_0.getSystemService(android.hardware.display.DisplayManager));
                if (!v0_2) {
                    v4_1 = v3_0;
                } else {
                    boolean v0_3 = v0_2.getDisplay(0);
                    if (!v0_3) {
                    } else {
                        if (v4_3 < 31) {
                            v4_1 = p15.b(v3_0.createDisplayContext(v0_3));
                        } else {
                            v4_1 = zg4.a(v3_0, v0_3);
                        }
                    }
                }
                android.content.Context v4_6 = kotlin.Result.constructor-impl(v4_1);
                boolean v0_5 = kotlin.Result.exceptionOrNull-impl(v4_6);
                if (v0_5) {
                    ec4.n("创建悬浮窗 Context 失败: ", v0_5.getMessage(), "WindowManage");
                }
                if (!kotlin.Result.isFailure-impl(v4_6)) {
                    v3_0 = v4_6;
                }
                v3_0.getClass();
                return ((android.content.Context) v3_0);
            } else {
                v3_0.getClass();
                return v3_0;
            }
        } else {
            v3_0.getClass();
            return v3_0;
        }
    }

    public final android.view.WindowManager$LayoutParams translucent()
    {
        return new android.view.WindowManager$LayoutParams(-1, -1, 2038, 8, -3);
    }
}
