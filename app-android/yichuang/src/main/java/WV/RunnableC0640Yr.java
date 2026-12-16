package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Yr, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC0640Yr implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ RunnableC0640Yr(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((C0797bs) this.b).h();
                return;
            default:
                A2 a2 = ((C0732as) this.b).a.b;
                ((com.google.android.gms.common.internal.a) a2).g(a2.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
        }
    }
}
