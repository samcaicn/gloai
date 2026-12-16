package WV;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import org.chromium.mojo.system.impl.CoreImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Fl, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0141Fl {
    public final CoreImpl a;
    public ByteBuffer b;
    public final ArrayList c = new ArrayList();
    public int d;

    public C0141Fl(CoreImpl coreImpl, int i) {
        this.a = coreImpl;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(i <= 0 ? 1024 : i);
        this.b = allocateDirect;
        allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
        this.d = 0;
    }
}
