package WV;

import com.google.protobuf.CodedOutputStream$OutOfSpaceException;
import com.google.protobuf.Utf8$UnpairedSurrogateException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.We, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0575We extends AbstractC0598Xb {
    public static final boolean b = ZW.e;
    public C0601Xe a;

    public static int b(int i, C0716ac c0716ac) {
        int f = f(i);
        int size = c0716ac.size();
        return g(size) + size + f;
    }

    public static int c(int i) {
        return g((i >> 31) ^ (i << 1));
    }

    public static int d(long j) {
        return h((j >> 63) ^ (j << 1));
    }

    public static int e(String str) {
        int length;
        try {
            length = AbstractC2123wX.c(str);
        } catch (Utf8$UnpairedSurrogateException unused) {
            length = str.getBytes(AbstractC0152Fw.a).length;
        }
        return g(length) + length;
    }

    public static int f(int i) {
        return g(i << 3);
    }

    public static int g(int i) {
        return (352 - (Integer.numberOfLeadingZeros(i) * 9)) >>> 6;
    }

    public static int h(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public abstract void A(int i, int i2);

    public abstract void B(int i, int i2);

    public abstract void C(int i);

    public abstract void D(int i, long j);

    public abstract void E(long j);

    public final void i(String str) {
        byte[] bytes = str.getBytes(AbstractC0152Fw.a);
        try {
            C(bytes.length);
            a(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e) {
            throw new CodedOutputStream$OutOfSpaceException(e);
        }
    }

    public abstract void j(byte b2);

    public abstract void k(int i, boolean z);

    public abstract void l(byte[] bArr, int i);

    public abstract void m(int i, C0716ac c0716ac);

    public abstract void n(C0716ac c0716ac);

    public abstract void o(int i, int i2);

    public abstract void p(int i);

    public abstract void q(int i, long j);

    public abstract void r(long j);

    public abstract void s(int i, int i2);

    public abstract void t(int i);

    public abstract void u(int i, RC rc, InterfaceC1154hN interfaceC1154hN);

    public abstract void v(RC rc);

    public abstract void w(RC rc, int i);

    public abstract void x(int i, C0716ac c0716ac);

    public abstract void y(int i, String str);

    public abstract void z(String str);
}
