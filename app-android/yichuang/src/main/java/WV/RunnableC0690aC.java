package WV;

import android.media.MediaDrm;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import org.chromium.media.MediaDrmBridge;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.aC, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC0690aC implements Runnable {
    public final /* synthetic */ C1208iC a;
    public final /* synthetic */ byte[] b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ List d;
    public final /* synthetic */ C0755bC e;

    public RunnableC0690aC(C0755bC c0755bC, C1208iC c1208iC, byte[] bArr, boolean z, List list) {
        this.a = c1208iC;
        this.b = bArr;
        this.c = z;
        this.d = list;
        this.e = c0755bC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        C1208iC c1208iC = this.a;
        if (c1208iC == null) {
            AbstractC2269yp.a("KeyStatusChange: Unknown session ", C1208iC.a(this.b), "cr_media");
            return;
        }
        MediaDrmBridge mediaDrmBridge = this.e.a;
        C1271jC a = mediaDrmBridge.g.a(c1208iC);
        if (a == null) {
            Log.w("cr_media", "KeyStatusChange: No info for session " + c1208iC);
            return;
        }
        if (a.c == 3) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z;
        StringBuilder sb = new StringBuilder("KeysStatusChange(");
        sb.append(c1208iC);
        sb.append("): ");
        boolean z3 = this.c;
        sb.append(z3);
        Log.i("cr_media", sb.toString());
        ArrayList arrayList = new ArrayList();
        for (MediaDrm.KeyStatus keyStatus : this.d) {
            arrayList.add(new MediaDrmBridge.KeyStatus(keyStatus.getKeyId(), keyStatus.getStatusCode()));
        }
        Object[] array = arrayList.toArray();
        if (mediaDrmBridge.j()) {
            J.N.VJOOOZZ(1, mediaDrmBridge.c, mediaDrmBridge, c1208iC.a, array, z3, z2);
        }
    }
}
