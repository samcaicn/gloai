package WV;

import android.media.MediaDrm;
import java.util.UUID;
import org.chromium.base.Callback;
import org.chromium.media.MediaDrmBridge;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class VB implements Callback {
    public final /* synthetic */ long a;
    public final /* synthetic */ C1208iC b;
    public final /* synthetic */ C1271jC c;
    public final /* synthetic */ MediaDrmBridge d;

    public VB(MediaDrmBridge mediaDrmBridge, long j, C1208iC c1208iC, C1271jC c1271jC) {
        this.a = j;
        this.b = c1208iC;
        this.c = c1271jC;
        this.d = mediaDrmBridge;
    }

    @Override // org.chromium.base.Callback
    /* renamed from: onResult */
    public final void a(Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        MediaDrmBridge mediaDrmBridge = this.d;
        if (!booleanValue) {
            UUID uuid = MediaDrmBridge.l;
            mediaDrmBridge.n(this.a, "Fail to update persistent storage", 1100008L);
            return;
        }
        C1271jC c1271jC = this.c;
        UUID uuid2 = MediaDrmBridge.l;
        C1208iC c1208iC = this.b;
        MediaDrm.KeyRequest f = mediaDrmBridge.f(c1208iC, null, c1271jC.b, 3, null);
        long j = this.a;
        if (f == null) {
            mediaDrmBridge.n(j, "Fail to generate key release request", 1100011L);
            return;
        }
        if (mediaDrmBridge.j()) {
            J.N.VJJO(12, mediaDrmBridge.c, j, mediaDrmBridge);
            mediaDrmBridge = mediaDrmBridge;
        }
        mediaDrmBridge.p(c1208iC, f);
    }
}
