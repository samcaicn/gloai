package WV;

import java.util.UUID;
import org.chromium.media.MediaDrmBridge;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class TB implements Runnable {
    public final /* synthetic */ MediaDrmBridge a;

    public TB(MediaDrmBridge mediaDrmBridge) {
        this.a = mediaDrmBridge;
    }

    @Override // java.lang.Runnable
    public final void run() {
        UUID uuid = MediaDrmBridge.l;
        this.a.d();
    }
}
