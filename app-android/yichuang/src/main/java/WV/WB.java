package WV;

import android.util.Log;
import java.util.UUID;
import org.chromium.base.Callback;
import org.chromium.media.MediaDrmBridge;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class WB implements Callback {
    public final /* synthetic */ MediaDrmBridge a;

    public WB(MediaDrmBridge mediaDrmBridge) {
        this.a = mediaDrmBridge;
    }

    @Override // org.chromium.base.Callback
    /* renamed from: onResult */
    public final void a(Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        MediaDrmBridge mediaDrmBridge = this.a;
        if (!booleanValue) {
            Log.e("cr_media", "Failed to initialize storage for origin");
            UUID uuid = MediaDrmBridge.l;
            mediaDrmBridge.s();
        } else {
            UUID uuid2 = MediaDrmBridge.l;
            mediaDrmBridge.d();
        }
    }
}
