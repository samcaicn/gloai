package WV;

import android.media.MediaDrm;
import org.chromium.media.MediaDrmBridge;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.gC, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1078gC implements MediaDrm.OnSessionLostStateListener {
    public final /* synthetic */ MediaDrmBridge a;

    public C1078gC(MediaDrmBridge mediaDrmBridge) {
        this.a = mediaDrmBridge;
    }

    @Override // android.media.MediaDrm.OnSessionLostStateListener
    public final void onSessionLostState(MediaDrm mediaDrm, byte[] bArr) {
        MediaDrmBridge mediaDrmBridge = this.a;
        C1208iC b = MediaDrmBridge.b(mediaDrmBridge, bArr);
        MediaDrmBridge.a(mediaDrmBridge, b, new RunnableC1013fC(this, b, bArr));
    }
}
