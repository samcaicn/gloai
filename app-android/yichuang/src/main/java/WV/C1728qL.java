package WV;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.qL, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1728qL {
    public static C1728qL g;
    public WeakHashMap a;
    public final WeakHashMap b = new WeakHashMap(0);
    public TypedValue c;
    public boolean d;
    public U2 e;
    public static final PorterDuff.Mode f = PorterDuff.Mode.SRC_IN;
    public static final C1664pL h = new NA(6);

    public static synchronized C1728qL b() {
        C1728qL c1728qL;
        synchronized (C1728qL.class) {
            try {
                if (g == null) {
                    g = new C1728qL();
                }
                c1728qL = g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1728qL;
    }

    public static synchronized PorterDuffColorFilter e(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        synchronized (C1728qL.class) {
            C1664pL c1664pL = h;
            c1664pL.getClass();
            int i2 = (31 + i) * 31;
            porterDuffColorFilter = (PorterDuffColorFilter) c1664pL.a(Integer.valueOf(mode.hashCode() + i2));
            if (porterDuffColorFilter == null) {
                porterDuffColorFilter = new PorterDuffColorFilter(i, mode);
            }
        }
        return porterDuffColorFilter;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [WV.JA, java.lang.Object] */
    public final Drawable a(Context context, int i) {
        Drawable drawable;
        Object obj;
        int i2;
        if (this.c == null) {
            this.c = new TypedValue();
        }
        TypedValue typedValue = this.c;
        context.getResources().getValue(i, typedValue, true);
        long j = (typedValue.assetCookie << 32) | typedValue.data;
        synchronized (this) {
            JA ja = (JA) this.b.get(context);
            drawable = null;
            if (ja != null) {
                int b = AbstractC0240Jg.b(ja.b, ja.d, j);
                if (b < 0 || (obj = ja.c[b]) == KA.a) {
                    obj = null;
                }
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference != null) {
                    Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                    if (constantState != null) {
                        drawable = constantState.newDrawable(context.getResources());
                    } else {
                        int b2 = AbstractC0240Jg.b(ja.b, ja.d, j);
                        if (b2 >= 0) {
                            Object[] objArr = ja.c;
                            Object obj2 = objArr[b2];
                            Object obj3 = KA.a;
                            if (obj2 != obj3) {
                                objArr[b2] = obj3;
                                ja.a = true;
                            }
                        }
                    }
                }
            }
        }
        if (drawable != null) {
            return drawable;
        }
        LayerDrawable layerDrawable = null;
        if (this.e != null) {
            if (i == VJ.j) {
                layerDrawable = new LayerDrawable(new Drawable[]{c(context, VJ.i), c(context, VJ.k)});
            } else if (i == VJ.x) {
                layerDrawable = U2.c(this, context, UJ.c);
            } else if (i == VJ.w) {
                layerDrawable = U2.c(this, context, UJ.d);
            } else if (i == VJ.y) {
                layerDrawable = U2.c(this, context, UJ.e);
            }
        }
        if (layerDrawable != null) {
            layerDrawable.setChangingConfigurations(typedValue.changingConfigurations);
            synchronized (this) {
                try {
                    Drawable.ConstantState constantState2 = layerDrawable.getConstantState();
                    if (constantState2 != null) {
                        JA ja2 = (JA) this.b.get(context);
                        JA ja3 = ja2;
                        if (ja2 == null) {
                            ?? obj4 = new Object();
                            int i3 = 4;
                            while (true) {
                                i2 = 80;
                                if (i3 >= 32) {
                                    break;
                                }
                                int i4 = (1 << i3) - 12;
                                if (80 <= i4) {
                                    i2 = i4;
                                    break;
                                }
                                i3++;
                            }
                            int i5 = i2 / 8;
                            obj4.b = new long[i5];
                            obj4.c = new Object[i5];
                            this.b.put(context, obj4);
                            ja3 = obj4;
                        }
                        ja3.a(j, new WeakReference(constantState2));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return layerDrawable;
        }
        return layerDrawable;
    }

    public final synchronized Drawable c(Context context, int i) {
        return d(context, i);
    }

    public final synchronized Drawable d(Context context, int i) {
        Drawable a;
        try {
            if (!this.d) {
                this.d = true;
                Drawable c = c(context, VJ.S);
                if (c == null || (!(c instanceof VX) && !"android.graphics.drawable.VectorDrawable".equals(c.getClass().getName()))) {
                    this.d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            a = a(context, i);
            if (a == null) {
                a = context.getDrawable(i);
            }
            if (a != null) {
                a = g(context, i, a);
            }
            if (a != null) {
                AbstractC1880sk.a(a);
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }

    public final synchronized ColorStateList f(Context context, int i) {
        ColorStateList colorStateList;
        C1860sQ c1860sQ;
        Object obj;
        WeakHashMap weakHashMap = this.a;
        ColorStateList colorStateList2 = null;
        if (weakHashMap != null && (c1860sQ = (C1860sQ) weakHashMap.get(context)) != null) {
            int a = AbstractC0240Jg.a(c1860sQ.c, i, c1860sQ.a);
            if (a < 0 || (obj = c1860sQ.b[a]) == AbstractC1924tQ.a) {
                obj = null;
            }
            colorStateList = (ColorStateList) obj;
        } else {
            colorStateList = null;
        }
        if (colorStateList == null) {
            U2 u2 = this.e;
            if (u2 != null) {
                colorStateList2 = u2.d(context, i);
            }
            if (colorStateList2 != null) {
                if (this.a == null) {
                    this.a = new WeakHashMap();
                }
                C1860sQ c1860sQ2 = (C1860sQ) this.a.get(context);
                if (c1860sQ2 == null) {
                    c1860sQ2 = new C1860sQ();
                    this.a.put(context, c1860sQ2);
                }
                c1860sQ2.a(i, colorStateList2);
            }
            colorStateList = colorStateList2;
        }
        return colorStateList;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.drawable.Drawable g(android.content.Context r6, int r7, android.graphics.drawable.Drawable r8) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C1728qL.g(android.content.Context, int, android.graphics.drawable.Drawable):android.graphics.drawable.Drawable");
    }
}
