package WV;

import org.chromium.device.geolocation.LocationProviderAdapter;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Rz, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC0466Rz implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ LocationProviderAdapter b;

    public RunnableC0466Rz(LocationProviderAdapter locationProviderAdapter, boolean z) {
        this.a = z;
        this.b = locationProviderAdapter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.b(this.a);
    }
}
