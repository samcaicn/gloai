package f.w.a.j;

import android.annotation.TargetApi;
import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.ColorInt;
import androidx.core.view.ViewCompat;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: QMUIStatusBarHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class c {
    public static int a;

    /* compiled from: QMUIStatusBarHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class a implements View.OnAttachStateChangeListener {
        public final /* synthetic */ Window a;

        public a(Window window) {
            this.a = window;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            c.h(this.a, view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    @TargetApi(23)
    public static boolean a(Window window, boolean z) {
        window.getDecorView().setSystemUiVisibility(e(window, z ? 8192 : 256));
        if (!f.w.a.j.a.j()) {
            return true;
        }
        c(window, z);
        return true;
    }

    public static boolean b(Window window, boolean z) {
        if (window != null) {
            a(window, z);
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

    public static boolean c(Window window, boolean z) {
        if (window != null) {
            Class<?> cls = window.getClass();
            try {
                Class<?> cls2 = Class.forName("android.view.MiuiWindowManager$LayoutParams");
                int i = cls2.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(cls2);
                Class<?> cls3 = Integer.TYPE;
                Method method = cls.getMethod("setExtraFlags", cls3, cls3);
                if (z) {
                    method.invoke(window, Integer.valueOf(i), Integer.valueOf(i));
                } else {
                    method.invoke(window, 0, Integer.valueOf(i));
                }
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @TargetApi(23)
    public static int e(Window window, int i) {
        return i(window, i(window, i(window, i(window, i(window, i(window, i, 1024), 4), 2), 4096), 1024), 512);
    }

    @TargetApi(28)
    public static void f(Window window) {
        View decorView = window.getDecorView();
        if (decorView != null) {
            if (ViewCompat.isAttachedToWindow(decorView)) {
                h(window, decorView);
            } else {
                decorView.addOnAttachStateChangeListener(new a(window));
            }
        }
    }

    public static boolean g() {
        return (f.w.a.j.a.j() && Build.VERSION.SDK_INT < 23) || f.w.a.j.a.f() || f.w.a.j.a.g() || f.w.a.j.a.h() || f.w.a.j.a.i();
    }

    @TargetApi(28)
    public static void h(Window window, View view) {
        if (view.getRootWindowInsets() == null || view.getRootWindowInsets().getDisplayCutout() == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.layoutInDisplayCutoutMode = 1;
        window.setAttributes(attributes);
    }

    public static int i(Window window, int i, int i2) {
        return (window.getDecorView().getSystemUiVisibility() & i2) == i2 ? i | i2 : i;
    }

    public static boolean j(Activity activity) {
        if (activity == null) {
            return false;
        }
        int i = a;
        if (i == 0) {
            return true;
        }
        if (i == 1) {
            return c(activity.getWindow(), false);
        }
        if (i == 2) {
            return b(activity.getWindow(), false);
        }
        if (i == 3) {
            return a(activity.getWindow(), false);
        }
        return true;
    }

    public static boolean k(Activity activity) {
        if (activity == null || f.w.a.j.a.m()) {
            return false;
        }
        int i = a;
        if (i != 0) {
            return l(activity, i);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 19) {
            if (g() && c(activity.getWindow(), true)) {
                a = 1;
                return true;
            }
            if (b(activity.getWindow(), true)) {
                a = 2;
                return true;
            }
            if (i2 >= 23) {
                a(activity.getWindow(), true);
                a = 3;
                return true;
            }
        }
        return false;
    }

    public static boolean l(Activity activity, int i) {
        if (i == 1) {
            return c(activity.getWindow(), true);
        }
        if (i == 2) {
            return b(activity.getWindow(), true);
        }
        if (i == 3) {
            return a(activity.getWindow(), true);
        }
        return false;
    }

    public static boolean m() {
        return (f.w.a.j.a.n() || f.w.a.j.a.m()) ? false : true;
    }

    public static boolean n() {
        int i = Build.VERSION.SDK_INT;
        return i >= 19 && (!f.w.a.j.a.b() || i >= 26);
    }

    public static void o(Activity activity) {
        p(activity.getWindow());
    }

    public static void p(Window window) {
        q(window, 1073741824);
    }

    @TargetApi(19)
    public static void q(Window window, @ColorInt int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (n()) {
            if (b.a()) {
                f(window);
            }
            if (f.w.a.j.a.d() || (f.w.a.j.a.e() && i2 < 23)) {
                window.setFlags(67108864, 67108864);
                return;
            }
            if (i2 >= 21) {
                window.getDecorView().setSystemUiVisibility(1280);
                if (i2 >= 23 && m()) {
                    window.clearFlags(67108864);
                    window.addFlags(Integer.MIN_VALUE);
                    window.setStatusBarColor(0);
                } else {
                    window.clearFlags(67108864);
                    window.addFlags(Integer.MIN_VALUE);
                    window.setStatusBarColor(i);
                }
            }
        }
    }
}
