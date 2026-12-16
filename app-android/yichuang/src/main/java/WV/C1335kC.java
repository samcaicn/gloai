package WV;

import java.nio.ByteBuffer;
import java.util.HashMap;
import org.chromium.media.MediaDrmStorageBridge$PersistentInfo;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.kC, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1335kC {
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final C1399lC c;

    public C1335kC(C1399lC c1399lC) {
        this.c = c1399lC;
    }

    public final C1271jC a(C1208iC c1208iC) {
        return (C1271jC) this.a.get(ByteBuffer.wrap(c1208iC.a));
    }

    public final void b(C1208iC c1208iC, byte[] bArr, C0819cC c0819cC) {
        C1271jC a = a(c1208iC);
        c1208iC.c = bArr;
        C1208iC c1208iC2 = a.a;
        MediaDrmStorageBridge$PersistentInfo mediaDrmStorageBridge$PersistentInfo = new MediaDrmStorageBridge$PersistentInfo(c1208iC2.a, c1208iC2.c, a.b, a.c);
        C1399lC c1399lC = this.c;
        long j = c1399lC.a;
        if (j != -1) {
            J.N.VJOOO(12, j, c1399lC, mediaDrmStorageBridge$PersistentInfo, c0819cC);
        } else {
            c0819cC.a(Boolean.FALSE);
        }
    }
}
