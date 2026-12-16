package WV;

import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.d3, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0875d3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ WeakReference c;
    public final /* synthetic */ C1069g3 d;

    public C0875d3(C1069g3 c1069g3, int i, int i2, WeakReference weakReference) {
        this.d = c1069g3;
        this.a = i;
        this.b = i2;
        this.c = weakReference;
    }

    public final void a() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: WV.uL
            @Override // java.lang.Runnable
            public final void run() {
                C0875d3.this.getClass();
            }
        });
    }

    public final void b(Typeface typeface) {
        boolean z;
        int i = this.a;
        if (i != -1) {
            if ((this.b & 2) != 0) {
                z = true;
            } else {
                z = false;
            }
            typeface = Typeface.create(typeface, i, z);
        }
        C1069g3 c1069g3 = this.d;
        if (c1069g3.m) {
            c1069g3.k = typeface;
            TextView textView = (TextView) this.c.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new RunnableC0939e3(textView, typeface, c1069g3.i));
                    return;
                }
                int i2 = c1069g3.i;
                NA na = AbstractC1004f3.a;
                String fontVariationSettings = textView.getFontVariationSettings();
                if (!TextUtils.isEmpty(fontVariationSettings)) {
                    AbstractC1004f3.a(textView, null);
                }
                textView.setTypeface(typeface, i2);
                if (!TextUtils.isEmpty(fontVariationSettings)) {
                    AbstractC1004f3.a(textView, fontVariationSettings);
                }
            }
        }
    }
}
