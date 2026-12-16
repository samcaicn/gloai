package WV;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class T2 {
    public final View a;
    public final V2 b;
    public int c = -1;
    public C1482mV d;
    public C1482mV e;

    public T2(View view) {
        V2 v2;
        this.a = view;
        synchronized (V2.class) {
            try {
                if (V2.c == null) {
                    V2.b();
                }
                v2 = V2.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.b = v2;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [WV.mV, java.lang.Object] */
    public final void a() {
        View view = this.a;
        Drawable background = view.getBackground();
        if (background != null) {
            if (this.d != null) {
                if (this.e == null) {
                    this.e = new Object();
                }
                C1482mV c1482mV = this.e;
                c1482mV.a = null;
                c1482mV.d = false;
                c1482mV.b = null;
                c1482mV.c = false;
                ViewTreeObserverOnGlobalLayoutListenerC2188xY viewTreeObserverOnGlobalLayoutListenerC2188xY = AY.a;
                ColorStateList backgroundTintList = view.getBackgroundTintList();
                if (backgroundTintList != null) {
                    c1482mV.d = true;
                    c1482mV.a = backgroundTintList;
                }
                PorterDuff.Mode backgroundTintMode = view.getBackgroundTintMode();
                if (backgroundTintMode != null) {
                    c1482mV.c = true;
                    c1482mV.b = backgroundTintMode;
                }
                if (c1482mV.d || c1482mV.c) {
                    V2.c(background, c1482mV, view.getDrawableState());
                    return;
                }
            }
            C1482mV c1482mV2 = this.d;
            if (c1482mV2 != null) {
                V2.c(background, c1482mV2, view.getDrawableState());
            }
        }
    }

    public final void b(AttributeSet attributeSet, int i) {
        ColorStateList f;
        View view = this.a;
        Context context = view.getContext();
        int[] iArr = AbstractC0892dK.d0;
        C1610oV d = C1610oV.d(context, attributeSet, iArr, i);
        TypedArray typedArray = d.b;
        View view2 = this.a;
        Context context2 = view2.getContext();
        ViewTreeObserverOnGlobalLayoutListenerC2188xY viewTreeObserverOnGlobalLayoutListenerC2188xY = AY.a;
        view2.saveAttributeDataForStyleable(context2, iArr, attributeSet, d.b, i, 0);
        try {
            if (typedArray.hasValue(0)) {
                this.c = typedArray.getResourceId(0, -1);
                V2 v2 = this.b;
                Context context3 = view.getContext();
                int i2 = this.c;
                synchronized (v2) {
                    f = v2.a.f(context3, i2);
                }
                if (f != null) {
                    e(f);
                }
            }
            if (typedArray.hasValue(1)) {
                view.setBackgroundTintList(d.a(1));
            }
            if (typedArray.hasValue(2)) {
                view.setBackgroundTintMode(AbstractC1880sk.b(typedArray.getInt(2, -1), null));
            }
            d.e();
        } catch (Throwable th) {
            d.e();
            throw th;
        }
    }

    public final void c() {
        this.c = -1;
        e(null);
        a();
    }

    public final void d(int i) {
        ColorStateList colorStateList;
        this.c = i;
        V2 v2 = this.b;
        if (v2 != null) {
            Context context = this.a.getContext();
            synchronized (v2) {
                colorStateList = v2.a.f(context, i);
            }
        } else {
            colorStateList = null;
        }
        e(colorStateList);
        a();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [WV.mV, java.lang.Object] */
    public final void e(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.d == null) {
                this.d = new Object();
            }
            C1482mV c1482mV = this.d;
            c1482mV.a = colorStateList;
            c1482mV.d = true;
        } else {
            this.d = null;
        }
        a();
    }
}
