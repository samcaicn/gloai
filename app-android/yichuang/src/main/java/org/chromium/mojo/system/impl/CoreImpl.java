package org.chromium.mojo.system.impl;

import J.N;
import WV.AbstractC0122Es;
import WV.C1494mh;
import WV.C1596oH;
import WV.VC;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.chromium.mojo.system.MojoException;
import org.chromium.mojo.system.ResultAnd;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class CoreImpl {
    public final int a;

    public CoreImpl() {
        new ThreadLocal();
        this.a = N.IIOO(0, 8, this, ByteBuffer.allocateDirect(8));
    }

    public static ResultAnd newNativeCreationResult(int i, long j, long j2) {
        return new ResultAnd(i, new C1596oH(Long.valueOf(j), Long.valueOf(j2)));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, WV.XC] */
    public static ResultAnd newReadMessageResult(int i, byte[] bArr, long[] jArr) {
        ?? obj = new Object();
        if (i == 0) {
            obj.a = bArr;
            obj.b = jArr;
        }
        return new ResultAnd(i, obj);
    }

    public static ResultAnd newResultAndBuffer(int i, ByteBuffer byteBuffer) {
        return new ResultAnd(i, byteBuffer);
    }

    public static ResultAnd newResultAndInteger(int i, int i2) {
        return new ResultAnd(i, Integer.valueOf(i2));
    }

    public static ResultAnd newResultAndLong(int i, long j) {
        return new ResultAnd(i, Long.valueOf(j));
    }

    public final C1596oH a(VC vc) {
        ByteBuffer byteBuffer;
        if (vc != null) {
            int i = this.a;
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(8 + i);
            if (i != 0) {
                allocateDirect.position(i);
                allocateDirect = allocateDirect.slice();
            }
            byteBuffer = allocateDirect.order(ByteOrder.nativeOrder());
            byteBuffer.putInt(0, 8);
            byteBuffer.putInt(4, vc.a.a);
        } else {
            byteBuffer = null;
        }
        ResultAnd resultAnd = (ResultAnd) N.OOO(8, this, byteBuffer);
        if (resultAnd.a == 0) {
            C1494mh c1494mh = (C1494mh) resultAnd.b;
            return new C1596oH(new AbstractC0122Es(this, ((Long) c1494mh.a).longValue()), new AbstractC0122Es(this, ((Long) c1494mh.b).longValue()));
        }
        throw new MojoException(resultAnd.a);
    }
}
