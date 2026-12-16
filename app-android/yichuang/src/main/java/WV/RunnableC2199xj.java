package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.xj, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC2199xj implements Runnable {
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0061Cj a;

    public RunnableC2199xj(DialogInterfaceOnCancelListenerC0061Cj dialogInterfaceOnCancelListenerC0061Cj) {
        this.a = dialogInterfaceOnCancelListenerC0061Cj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DialogInterfaceOnCancelListenerC0061Cj dialogInterfaceOnCancelListenerC0061Cj = this.a;
        dialogInterfaceOnCancelListenerC0061Cj.Y.onDismiss(dialogInterfaceOnCancelListenerC0061Cj.g0);
    }
}
