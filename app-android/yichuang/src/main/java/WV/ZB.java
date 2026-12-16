package WV;

import android.media.MediaDrm;
import org.chromium.media.MediaDrmBridge;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ZB implements MediaDrm.OnExpirationUpdateListener {
    public final /* synthetic */ MediaDrmBridge a;

    public ZB(MediaDrmBridge mediaDrmBridge) {
        this.a = mediaDrmBridge;
    }

    @Override // android.media.MediaDrm.OnExpirationUpdateListener
    public final void onExpirationUpdate(MediaDrm mediaDrm, byte[] bArr, long j) {
        MediaDrmBridge mediaDrmBridge = this.a;
        C1208iC b = MediaDrmBridge.b(mediaDrmBridge, bArr);
        MediaDrmBridge.a(mediaDrmBridge, b, new YB(this, b, bArr, j));
    }
}
