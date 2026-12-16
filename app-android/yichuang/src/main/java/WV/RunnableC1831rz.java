package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.rz, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC1831rz implements Runnable {
    public final /* synthetic */ C2023uz a;
    public final /* synthetic */ InterfaceC1959tz b;

    public /* synthetic */ RunnableC1831rz(C2023uz c2023uz, InterfaceC1959tz interfaceC1959tz) {
        this.a = c2023uz;
        this.b = interfaceC1959tz;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C2023uz c2023uz = this.a;
        InterfaceC1959tz interfaceC1959tz = this.b;
        C0570Vz c0570Vz = c2023uz.b;
        if (c0570Vz == null) {
            return;
        }
        interfaceC1959tz.a(c0570Vz);
    }
}
