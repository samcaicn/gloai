package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.jz, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC1320jz implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ JC b;

    public /* synthetic */ RunnableC1320jz(JC jc, int i) {
        this.a = i;
        this.b = jc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                IC ic = this.b.c;
                if (ic != null) {
                    ic.h = true;
                    ic.requestLayout();
                    return;
                }
                return;
            default:
                JC jc = this.b;
                IC ic2 = jc.c;
                if (ic2 != null && ic2.isAttachedToWindow() && jc.c.getCount() > jc.c.getChildCount() && jc.c.getChildCount() <= Integer.MAX_VALUE) {
                    jc.v.setInputMethodMode(2);
                    jc.a();
                    return;
                }
                return;
        }
    }
}
