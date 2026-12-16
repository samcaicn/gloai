package WV;

import android.media.MediaDrm;
import java.util.List;
import org.chromium.media.MediaDrmBridge;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.bC, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0755bC implements MediaDrm.OnKeyStatusChangeListener {
    public final /* synthetic */ MediaDrmBridge a;

    public C0755bC(MediaDrmBridge mediaDrmBridge) {
        this.a = mediaDrmBridge;
    }

    @Override // android.media.MediaDrm.OnKeyStatusChangeListener
    public final void onKeyStatusChange(MediaDrm mediaDrm, byte[] bArr, List list, boolean z) {
        MediaDrmBridge mediaDrmBridge = this.a;
        C1208iC b = MediaDrmBridge.b(mediaDrmBridge, bArr);
        MediaDrmBridge.a(mediaDrmBridge, b, new RunnableC0690aC(this, b, bArr, z, list));
    }
}
