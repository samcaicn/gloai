package com.bytedance.android.live.core.utils.c_;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.aq;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: IESStatusBarUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {
    public static void a(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            Window window = ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite");
            window.clearFlags(67108864);
            window.getDecorView().setSystemUiVisibility(1280);
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(0);
            return;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite").setFlags(67108864, 67108864);
        }
    }

    public static void a(Window window) {
        if (window == null || Build.VERSION.SDK_INT < 19 || b(window, true) || a(window, true) || Build.VERSION.SDK_INT < 23) {
            return;
        }
        c(window, true);
    }

    public static void a(Window window, int i) {
        if (window == null) {
            return;
        }
        if (i == 1) {
            b(window, false);
        } else if (i == 2) {
            a(window, false);
        } else if (i == 3) {
            c(window, false);
        }
    }

    public static void b(Window window) {
        if (window == null) {
            return;
        }
        String a2 = b.a();
        a(window, "MIUI".equals(a2) ? 1 : "FLYME".equals(a2) ? 2 : 3);
    }

    public static boolean a(Window window, boolean z) {
        if (window != null) {
            try {
                WindowManager.LayoutParams attributes = window.getAttributes();
                Field declaredField = WindowManager.LayoutParams.class.getDeclaredField("MEIZU_FLAG_DARK_STATUS_BAR_ICON");
                Field declaredField2 = WindowManager.LayoutParams.class.getDeclaredField("meizuFlags");
                declaredField.setAccessible(true);
                declaredField2.setAccessible(true);
                int i = declaredField.getInt(null);
                int i2 = declaredField2.getInt(attributes);
                declaredField2.setInt(attributes, z ? i2 | i : (~i) & i2);
                window.setAttributes(attributes);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static boolean b(Window window, boolean z) {
        if (window != null) {
            Class<?> cls = window.getClass();
            try {
                Class forName = ZeusTransformUtils.forName("android.view.MiuiWindowManager$LayoutParams", "com.byted.broadcast.lite");
                int i = forName.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(forName);
                Method method = cls.getMethod("setExtraFlags", Integer.TYPE, Integer.TYPE);
                if (z) {
                    method.invoke(window, Integer.valueOf(i), Integer.valueOf(i));
                } else {
                    method.invoke(window, 0, Integer.valueOf(i));
                }
                if (Build.VERSION.SDK_INT < 23) {
                    return true;
                }
                if (z) {
                    window.getDecorView().setSystemUiVisibility(8192);
                    return true;
                }
                window.getDecorView().setSystemUiVisibility(0);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static void c(Window window, boolean z) {
        if (window == null) {
            return;
        }
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z ? systemUiVisibility | 8192 : systemUiVisibility & (-8193));
    }

    public static boolean a() {
        return b.b();
    }

    public static void d(Window window, boolean z) {
        int c2;
        if (window == null) {
            return;
        }
        if (b.d() && (c2 = b.c()) > 0 && c2 < 9) {
            z = !z;
        }
        if (z) {
            b(window);
        } else {
            a(window);
        }
        if (Build.VERSION.SDK_INT >= 21) {
            window.clearFlags(201326592);
            int systemUiVisibility = window.getDecorView().getSystemUiVisibility() | 1024 | 256;
            window.getDecorView().setSystemUiVisibility(z ? systemUiVisibility | 8192 : systemUiVisibility & (-8193));
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(0);
            return;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            window.addFlags(67108864);
        }
    }

    private static void b(Dialog dialog, View view) {
        if (dialog == null || dialog.getWindow() == null) {
            return;
        }
        if (a()) {
            if (Build.VERSION.SDK_INT >= 21) {
                Window window = dialog.getWindow();
                window.addFlags(Integer.MIN_VALUE);
                window.setStatusBarColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_core_hs_w1, "color", "ttlive_core_hs_w1")));
            }
            a(dialog.getWindow());
        }
        if (((((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(dialog.getOwnerActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")) == null || ZeusTransformUtils.getWindow((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(dialog.getOwnerActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite") == null) ? false : c(ZeusTransformUtils.getWindow((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(dialog.getOwnerActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite"))) || c(dialog.getWindow())) {
            a(view);
        }
    }

    private static boolean c(Window window) {
        if (window == null) {
            return false;
        }
        return ((window.getDecorView().getSystemUiVisibility() & 1024) == 0 && (window.getAttributes().flags & 67108864) == 0) ? false : true;
    }

    private static void c(Dialog dialog, View view) {
        if (dialog == null || dialog.getWindow() == null) {
            return;
        }
        int a2 = aq.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(dialog.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = a2;
        view.setLayoutParams(layoutParams);
        d(dialog.getWindow(), true);
    }

    public static void a(Dialog dialog, View view) {
        if (Build.VERSION.SDK_INT >= 23) {
            c(dialog, view);
        } else {
            b(dialog, view);
        }
    }

    public static void a(View view) {
        int a2 = aq.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = a2;
        view.setLayoutParams(layoutParams);
    }
}
