package WV;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.UninitializedMessageException;
import java.io.IOException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.qA, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class C1717qA {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, WV.q, WV.uA, WV.rr] */
    public static C1972uA a(byte[] bArr) {
        C1972uA c1972uA = C1972uA.f;
        int length = bArr.length;
        C0984em c0984em = C0984em.b;
        C2109wJ c2109wJ = C2109wJ.c;
        if (length != 0) {
            c1972uA.getClass();
            ?? obj = new Object();
            obj.a = 0;
            obj.b = -1;
            obj.c = NW.f;
            obj.e = C2173xJ.e;
            try {
                C2109wJ c2109wJ2 = C2109wJ.c;
                c2109wJ2.getClass();
                InterfaceC1154hN a = c2109wJ2.a(C1972uA.class);
                a.j(obj, bArr, 0, length, new P3());
                a.i(obj);
                c1972uA = obj;
            } catch (InvalidProtocolBufferException e) {
                if (e.a) {
                    throw new IOException(e.getMessage(), e);
                }
                throw e;
            } catch (UninitializedMessageException e2) {
                throw e2.a();
            } catch (IOException e3) {
                if (e3.getCause() instanceof InvalidProtocolBufferException) {
                    throw ((InvalidProtocolBufferException) e3.getCause());
                }
                throw new IOException(e3.getMessage(), e3);
            } catch (IndexOutOfBoundsException unused) {
                throw InvalidProtocolBufferException.h();
            }
        }
        AbstractC1823rr.e(c1972uA);
        return c1972uA;
    }
}
