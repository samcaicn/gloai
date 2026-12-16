package WV;

import android.media.MediaDrm;
import android.util.Log;
import java.util.Locale;
import org.chromium.media.MediaDrmBridge;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class XB implements MediaDrm.OnEventListener {
    public final /* synthetic */ MediaDrmBridge a;

    public XB(MediaDrmBridge mediaDrmBridge) {
        this.a = mediaDrmBridge;
    }

    @Override // android.media.MediaDrm.OnEventListener
    public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
        if (bArr == null) {
            if (i != 1) {
                Log.e("cr_media", "EventListener: No session for event " + i + ".");
                return;
            }
            return;
        }
        MediaDrmBridge mediaDrmBridge = this.a;
        C1208iC b = MediaDrmBridge.b(mediaDrmBridge, bArr);
        if (b == null) {
            AbstractC2269yp.a("EventListener: Invalid session ", C1208iC.a(bArr), "cr_media");
            return;
        }
        C1271jC a = mediaDrmBridge.g.a(b);
        if (a == null) {
            Log.w("cr_media", "EventListener: No info for session " + b);
            return;
        }
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    Log.w("cr_media", String.format(Locale.US, AbstractC0657Zi.a(i, "Ignoring MediaDrm event %d for session %s"), b));
                    return;
                }
                MediaDrm.KeyRequest f = this.a.f(b, bArr2, a.b, a.c, null);
                if (f != null) {
                    mediaDrmBridge.p(b, f);
                    return;
                } else {
                    Log.e("cr_media", "EventListener: getKeyRequest failed.");
                    return;
                }
            }
            return;
        }
        MediaDrm.KeyRequest f2 = this.a.f(b, bArr2, a.b, a.c, null);
        if (f2 != null) {
            mediaDrmBridge.p(b, f2);
        } else {
            Log.e("cr_media", "EventListener: getKeyRequest failed.");
        }
    }
}
