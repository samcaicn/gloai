package WV;

import java.nio.ByteBuffer;
import org.chromium.mojo.system.impl.CoreImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.tR, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1925tR {
    public final int a;

    public AbstractC1925tR(int i) {
        this.a = i;
    }

    public abstract void a(C0167Gl c0167Gl);

    public final ByteBuffer b() {
        C0167Gl c0167Gl = new C0167Gl(null, this.a);
        a(c0167Gl);
        C0141Fl c0141Fl = c0167Gl.b;
        c0141Fl.b.position(0);
        c0141Fl.b.limit(c0141Fl.d);
        ByteBuffer byteBuffer = c0141Fl.b;
        if (c0141Fl.c.isEmpty()) {
            return byteBuffer;
        }
        throw new UnsupportedOperationException("Handles are discarded.");
    }

    public final CO c(CoreImpl coreImpl, PC pc) {
        C0008Ai c0008Ai = pc.a;
        C0167Gl c0167Gl = new C0167Gl(coreImpl, this.a + c0008Ai.a);
        c0167Gl.e(c0008Ai);
        c0167Gl.b(0, 8);
        c0167Gl.b(pc.b, 12);
        int i = pc.c;
        c0167Gl.b(i, 16);
        if ((i & 3) != 0) {
            c0167Gl.d(24, pc.d);
        }
        a(c0167Gl);
        C0141Fl c0141Fl = c0167Gl.b;
        c0141Fl.b.position(0);
        c0141Fl.b.limit(c0141Fl.d);
        return new CO(new NC(c0141Fl.b, c0141Fl.c), pc);
    }
}
