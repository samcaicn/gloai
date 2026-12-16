package WV;

import org.chromium.base.Callback;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class J9 implements Callback {
    public boolean a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ L9 e;

    public J9(L9 l9, int i, int i2, int i3) {
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = l9;
    }

    @Override // org.chromium.base.Callback
    /* renamed from: onResult */
    public final void a(Object obj) {
        String[] strArr = (String[]) obj;
        if (!this.a) {
            this.a = true;
            if (strArr == null) {
                J.N.VIIIOO(0, this.b, this.c, this.d, null, null);
                return;
            } else {
                L9 l9 = this.e;
                new K9(l9.d, this.b, this.c, this.d, strArr).c(AbstractC1455m4.e);
                return;
            }
        }
        throw new IllegalStateException("Duplicate showFileChooser result");
    }
}
