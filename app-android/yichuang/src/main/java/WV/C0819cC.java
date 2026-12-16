package WV;

import android.util.Log;
import java.util.UUID;
import org.chromium.base.Callback;
import org.chromium.media.MediaDrmBridge;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.cC, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0819cC implements Callback {
    public final C1208iC a;
    public final long b;
    public final boolean c;
    public final /* synthetic */ MediaDrmBridge d;

    public C0819cC(MediaDrmBridge mediaDrmBridge, C1208iC c1208iC, long j, boolean z) {
        this.d = mediaDrmBridge;
        this.a = c1208iC;
        this.b = j;
        this.c = z;
    }

    @Override // org.chromium.base.Callback
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final void a(Boolean bool) {
        String str;
        boolean booleanValue = bool.booleanValue();
        MediaDrmBridge mediaDrmBridge = this.d;
        if (!booleanValue) {
            UUID uuid = MediaDrmBridge.l;
            mediaDrmBridge.n(this.b, "failed to update key after response accepted", 1100010L);
            return;
        }
        if (this.c) {
            str = "released";
        } else {
            str = "added";
        }
        Log.i("cr_media", "Key successfully " + str + " for session " + this.a);
        UUID uuid2 = MediaDrmBridge.l;
        if (mediaDrmBridge.j()) {
            J.N.VJJO(12, mediaDrmBridge.c, this.b, mediaDrmBridge);
        }
    }
}
