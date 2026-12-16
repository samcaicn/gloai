package WV;

import android.os.Looper;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.w7, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2097w7 {
    public long a;
    public boolean b;
    public final AbstractC1073g7 c;
    public final HandlerC1777r7 d;
    public C2288z6 e;

    public C2097w7(Looper looper, AbstractC1073g7 abstractC1073g7) {
        this.d = new HandlerC1777r7(this, looper);
        this.c = abstractC1073g7;
    }

    public final void a(String str) {
        HandlerC1777r7 handlerC1777r7 = this.d;
        handlerC1777r7.sendMessage(handlerC1777r7.obtainMessage(9, str));
    }
}
