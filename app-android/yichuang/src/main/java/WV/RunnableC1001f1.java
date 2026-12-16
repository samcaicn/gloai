package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.f1, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC1001f1 implements Runnable {
    public final /* synthetic */ ViewOnTouchListenerC1259j1 a;

    public RunnableC1001f1(ViewOnTouchListenerC1259j1 viewOnTouchListenerC1259j1) {
        this.a = viewOnTouchListenerC1259j1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewOnTouchListenerC1259j1 viewOnTouchListenerC1259j1 = this.a;
        if (viewOnTouchListenerC1259j1.f.isShowing()) {
            viewOnTouchListenerC1259j1.f.dismiss();
        }
    }
}
