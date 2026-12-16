package WV;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import org.chromium.mojo.system.MojoException;
import org.chromium.mojo.system.ResultAnd;
import org.chromium.mojo.system.impl.CoreImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.aD, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0691aD extends AbstractC0122Es implements ZC {
    @Override // WV.ZC
    public final void D(ByteBuffer byteBuffer, ArrayList arrayList) {
        ByteBuffer byteBuffer2;
        YC yc = YC.c;
        CoreImpl coreImpl = this.b;
        coreImpl.getClass();
        int i = 0;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size() * 8;
            int i2 = coreImpl.a;
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(size + i2);
            if (i2 != 0) {
                allocateDirect.position(i2);
                allocateDirect = allocateDirect.slice();
            }
            byteBuffer2 = allocateDirect.order(ByteOrder.nativeOrder());
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                byteBuffer2.putLong(((InterfaceC0096Ds) obj).p());
            }
            byteBuffer2.position(0);
        } else {
            byteBuffer2 = null;
        }
        ByteBuffer byteBuffer3 = byteBuffer2;
        long j = this.a;
        if (byteBuffer != null) {
            i = byteBuffer.limit();
        }
        int IIIJOOO = J.N.IIIJOOO(0, i, yc.a, j, coreImpl, byteBuffer, byteBuffer3);
        if (IIIJOOO == 0) {
        } else {
            throw new MojoException(IIIJOOO);
        }
    }

    @Override // WV.ZC
    public final ResultAnd G() {
        WC wc = WC.c;
        CoreImpl coreImpl = this.b;
        coreImpl.getClass();
        ResultAnd resultAnd = (ResultAnd) J.N.OIJO(1, wc.a, this.a, coreImpl);
        int i = resultAnd.a;
        if (i != 0 && i != 17) {
            throw new MojoException(resultAnd.a);
        }
        XC xc = (XC) resultAnd.b;
        long[] jArr = xc.b;
        if (jArr != null && jArr.length != 0) {
            xc.c = new ArrayList(jArr.length);
            for (long j : jArr) {
                xc.c.add(new AbstractC0122Es(coreImpl, j));
            }
            return resultAnd;
        }
        xc.c = new ArrayList(0);
        return resultAnd;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [WV.ZC, WV.Es] */
    @Override // WV.ZC
    public final ZC q() {
        return new AbstractC0122Es(this);
    }
}
