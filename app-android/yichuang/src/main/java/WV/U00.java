package WV;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class U00 extends Z00 {
    public static boolean h = false;
    public static Method i;
    public static Class j;
    public static Field k;
    public static Field l;
    public final WindowInsets c;
    public C0929dw d;
    public C0744b10 e;
    public C0929dw f;
    public int g;

    public U00(C0744b10 c0744b10, WindowInsets windowInsets) {
        super(c0744b10);
        this.d = null;
        this.c = windowInsets;
    }

    @Override // WV.Z00
    public void d(View view) {
        if (Build.VERSION.SDK_INT < 30) {
            C0929dw c0929dw = null;
            if (!h) {
                try {
                    i = View.class.getDeclaredMethod("getViewRootImpl", null);
                    Class<?> cls = Class.forName("android.view.View$AttachInfo");
                    j = cls;
                    k = cls.getDeclaredField("mVisibleInsets");
                    l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                    k.setAccessible(true);
                    l.setAccessible(true);
                } catch (ReflectiveOperationException e) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
                }
                h = true;
            }
            Method method = i;
            if (method != null && j != null && k != null) {
                try {
                    Object invoke = method.invoke(view, null);
                    if (invoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    } else {
                        Rect rect = (Rect) k.get(l.get(invoke));
                        if (rect != null) {
                            c0929dw = C0929dw.a(rect.left, rect.top, rect.right, rect.bottom);
                        }
                    }
                } catch (ReflectiveOperationException e2) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e2.getMessage(), e2);
                }
            }
            if (c0929dw == null) {
                c0929dw = C0929dw.e;
            }
            this.f = c0929dw;
            return;
        }
        throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
    }

    @Override // WV.Z00
    public C0929dw f(int i2) {
        C0929dw a;
        C0929dw c0929dw;
        C0929dw c0929dw2;
        int i3;
        C1305jk e;
        C0929dw c0929dw3 = C0929dw.e;
        C0929dw c0929dw4 = c0929dw3;
        for (int i4 = 1; i4 <= 512; i4 <<= 1) {
            if ((i2 & i4) != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 8) {
                            if (i4 != 16) {
                                if (i4 != 32) {
                                    if (i4 != 64) {
                                        if (i4 == 128) {
                                            C0744b10 c0744b10 = this.e;
                                            if (c0744b10 != null) {
                                                e = c0744b10.a.e();
                                            } else {
                                                e = e();
                                            }
                                            if (e != null) {
                                                DisplayCutout displayCutout = e.a;
                                                a = C0929dw.a(displayCutout.getSafeInsetLeft(), displayCutout.getSafeInsetTop(), displayCutout.getSafeInsetRight(), displayCutout.getSafeInsetBottom());
                                            }
                                        }
                                        a = c0929dw3;
                                    } else {
                                        a = k();
                                    }
                                } else {
                                    a = g();
                                }
                            } else {
                                a = i();
                            }
                            c0929dw4 = C0929dw.a(Math.max(c0929dw4.a, a.a), Math.max(c0929dw4.b, a.b), Math.max(c0929dw4.c, a.c), Math.max(c0929dw4.d, a.d));
                        } else {
                            C0929dw j2 = j();
                            C0744b10 c0744b102 = this.e;
                            if (c0744b102 != null) {
                                c0929dw2 = c0744b102.a.h();
                            } else {
                                c0929dw2 = c0929dw3;
                            }
                            int i5 = j2.d;
                            if (i5 > c0929dw2.d) {
                                a = C0929dw.a(0, 0, 0, i5);
                            } else {
                                C0929dw c0929dw5 = this.f;
                                if (c0929dw5 != null && !c0929dw5.equals(c0929dw3) && (i3 = this.f.d) > c0929dw2.d) {
                                    a = C0929dw.a(0, 0, 0, i3);
                                }
                                a = c0929dw3;
                            }
                            c0929dw4 = C0929dw.a(Math.max(c0929dw4.a, a.a), Math.max(c0929dw4.b, a.b), Math.max(c0929dw4.c, a.c), Math.max(c0929dw4.d, a.d));
                        }
                    } else {
                        if ((2 & this.g) == 0) {
                            C0929dw j3 = j();
                            C0744b10 c0744b103 = this.e;
                            if (c0744b103 != null) {
                                c0929dw = c0744b103.a.h();
                            } else {
                                c0929dw = null;
                            }
                            int i6 = j3.d;
                            if (c0929dw != null) {
                                i6 = Math.min(i6, c0929dw.d);
                            }
                            a = C0929dw.a(j3.a, 0, j3.c, i6);
                            c0929dw4 = C0929dw.a(Math.max(c0929dw4.a, a.a), Math.max(c0929dw4.b, a.b), Math.max(c0929dw4.c, a.c), Math.max(c0929dw4.d, a.d));
                        }
                        a = c0929dw3;
                        c0929dw4 = C0929dw.a(Math.max(c0929dw4.a, a.a), Math.max(c0929dw4.b, a.b), Math.max(c0929dw4.c, a.c), Math.max(c0929dw4.d, a.d));
                    }
                } else {
                    if ((this.g & 4) == 0) {
                        a = C0929dw.a(0, j().b, 0, 0);
                        c0929dw4 = C0929dw.a(Math.max(c0929dw4.a, a.a), Math.max(c0929dw4.b, a.b), Math.max(c0929dw4.c, a.c), Math.max(c0929dw4.d, a.d));
                    }
                    a = c0929dw3;
                    c0929dw4 = C0929dw.a(Math.max(c0929dw4.a, a.a), Math.max(c0929dw4.b, a.b), Math.max(c0929dw4.c, a.c), Math.max(c0929dw4.d, a.d));
                }
            }
        }
        return c0929dw4;
    }

    @Override // WV.Z00
    public final C0929dw j() {
        if (this.d == null) {
            WindowInsets windowInsets = this.c;
            this.d = C0929dw.a(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.d;
    }

    @Override // WV.Z00
    public final boolean n() {
        return this.c.isRound();
    }

    @Override // WV.Z00
    public final void p(C0744b10 c0744b10) {
        this.e = c0744b10;
    }

    @Override // WV.Z00
    public final void q(int i2) {
        this.g = i2;
    }

    @Override // WV.Z00
    public final void o() {
    }
}
