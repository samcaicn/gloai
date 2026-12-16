package WV;

import java.nio.ByteBuffer;
import org.chromium.mojo.system.MojoException;
import org.chromium.mojo.system.ResultAnd;
import org.chromium.mojo.system.impl.CoreImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class LO extends AbstractC0122Es implements KO {
    @Override // WV.KO
    public final void N(ByteBuffer byteBuffer) {
        CoreImpl coreImpl = this.b;
        coreImpl.getClass();
        int IOO = J.N.IOO(0, coreImpl, byteBuffer);
        if (IOO == 0) {
        } else {
            throw new MojoException(IOO);
        }
    }

    @Override // WV.KO
    public final ByteBuffer g(long j) {
        JO jo = JO.c;
        CoreImpl coreImpl = this.b;
        coreImpl.getClass();
        ResultAnd resultAnd = (ResultAnd) J.N.OIJJJO(0, jo.a, this.a, 0L, j, coreImpl);
        if (resultAnd.a == 0) {
            return (ByteBuffer) resultAnd.b;
        }
        throw new MojoException(resultAnd.a);
    }
}
