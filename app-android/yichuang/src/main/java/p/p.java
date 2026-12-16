package p;

import io.netty.handler.codec.http2.Http2CodecUtil;
import javax.annotation.Nullable;

/* compiled from: SegmentPool.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class p {

    @Nullable
    public static o a;
    public static long b;

    public static void a(o oVar) {
        if (oVar.f462f == null && oVar.f463g == null) {
            if (oVar.d) {
                return;
            }
            synchronized (p.class) {
                long j2 = b;
                if (j2 + Http2CodecUtil.DEFAULT_HEADER_LIST_SIZE > 65536) {
                    return;
                }
                b = j2 + Http2CodecUtil.DEFAULT_HEADER_LIST_SIZE;
                oVar.f462f = a;
                oVar.c = 0;
                oVar.b = 0;
                a = oVar;
                return;
            }
        }
        throw new IllegalArgumentException();
    }

    public static o b() {
        synchronized (p.class) {
            o oVar = a;
            if (oVar != null) {
                a = oVar.f462f;
                oVar.f462f = null;
                b -= Http2CodecUtil.DEFAULT_HEADER_LIST_SIZE;
                return oVar;
            }
            return new o();
        }
    }
}
