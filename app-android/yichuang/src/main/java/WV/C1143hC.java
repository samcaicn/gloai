package WV;

import java.nio.ByteBuffer;
import org.chromium.base.Callback;
import org.chromium.media.MediaDrmStorageBridge$PersistentInfo;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.hC, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1143hC implements Callback {
    public final /* synthetic */ UB a;
    public final /* synthetic */ C1335kC b;

    public C1143hC(C1335kC c1335kC, UB ub) {
        this.a = ub;
        this.b = c1335kC;
    }

    @Override // org.chromium.base.Callback
    /* renamed from: onResult */
    public final void a(Object obj) {
        MediaDrmStorageBridge$PersistentInfo mediaDrmStorageBridge$PersistentInfo = (MediaDrmStorageBridge$PersistentInfo) obj;
        UB ub = this.a;
        if (mediaDrmStorageBridge$PersistentInfo == null) {
            ub.a(null);
            return;
        }
        byte[] bArr = mediaDrmStorageBridge$PersistentInfo.b;
        byte[] bArr2 = mediaDrmStorageBridge$PersistentInfo.a;
        C1208iC c1208iC = new C1208iC(bArr2, null, bArr);
        int i = mediaDrmStorageBridge$PersistentInfo.d;
        if (i != 2 && i != 3) {
            i = 2;
        }
        this.b.a.put(ByteBuffer.wrap(bArr2), new C1271jC(c1208iC, mediaDrmStorageBridge$PersistentInfo.c, i));
        ub.a(c1208iC);
    }
}
