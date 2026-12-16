package WV;

import org.chromium.base.Callback;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class M3 extends C1275jG {
    public final int d;

    public M3() {
        new Callback() { // from class: WV.L3
            @Override // org.chromium.base.Callback
            /* renamed from: onResult */
            public final void a(Object obj) {
                M3.this.b();
            }
        };
        this.d = 1;
        super.a(new Object());
    }

    @Override // WV.C1275jG
    public final void a(Object obj) {
        throw new IllegalStateException("#set(...) should not be called directly on ApplicationViewportInsetSupplier.");
    }

    public final void b() {
        Object obj = new Object();
        if (this.d != 3) {
        }
        super.a(obj);
    }
}
