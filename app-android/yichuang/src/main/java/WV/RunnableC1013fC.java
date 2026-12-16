package WV;

import java.util.UUID;
import org.chromium.media.MediaDrmBridge;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.fC, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC1013fC implements Runnable {
    public final /* synthetic */ C1208iC a;
    public final /* synthetic */ byte[] b;
    public final /* synthetic */ C1078gC c;

    public RunnableC1013fC(C1078gC c1078gC, C1208iC c1208iC, byte[] bArr) {
        this.a = c1208iC;
        this.b = bArr;
        this.c = c1078gC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1208iC c1208iC = this.a;
        if (c1208iC == null) {
            AbstractC2269yp.a("SessionLost: Unknown session ", C1208iC.a(this.b), "cr_media");
            return;
        }
        String.valueOf(c1208iC);
        C1078gC c1078gC = this.c;
        UUID uuid = MediaDrmBridge.l;
        MediaDrmBridge mediaDrmBridge = c1078gC.a;
        if (mediaDrmBridge.j()) {
            J.N.VJOO(27, mediaDrmBridge.c, mediaDrmBridge, c1208iC.a);
        }
    }
}
