package WV;

import android.util.Log;
import java.util.Locale;
import java.util.UUID;
import org.chromium.media.MediaDrmBridge;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class YB implements Runnable {
    public final /* synthetic */ C1208iC a;
    public final /* synthetic */ byte[] b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ZB d;

    public YB(ZB zb, C1208iC c1208iC, byte[] bArr, long j) {
        this.a = c1208iC;
        this.b = bArr;
        this.c = j;
        this.d = zb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1208iC c1208iC = this.a;
        if (c1208iC == null) {
            AbstractC2269yp.a("ExpirationUpdate: Unknown session ", C1208iC.a(this.b), "cr_media");
            return;
        }
        long j = this.c;
        Log.i("cr_media", String.format(Locale.US, "ExpirationUpdate(%s): %tF %tT", c1208iC, Long.valueOf(j), Long.valueOf(j)));
        MediaDrmBridge mediaDrmBridge = this.d.a;
        UUID uuid = MediaDrmBridge.l;
        if (mediaDrmBridge.j()) {
            J.N.VJJOO(2, mediaDrmBridge.c, this.c, mediaDrmBridge, c1208iC.a);
        }
    }
}
