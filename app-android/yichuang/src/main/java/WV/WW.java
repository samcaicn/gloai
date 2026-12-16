package WV;

import libcore.io.Memory;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class WW extends YW {
    @Override // WV.YW
    public final void c(long j, byte[] bArr, long j2, long j3) {
        Memory.peekByteArray((int) j, bArr, (int) 0, (int) j3);
    }

    @Override // WV.YW
    public final boolean d(long j, Object obj) {
        if (ZW.h) {
            if (((byte) ((ZW.c.h((-4) & j, obj) >>> ((int) (((~j) & 3) << 3))) & 255)) == 0) {
                return false;
            }
            return true;
        }
        if (((byte) ((ZW.c.h((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & 255)) == 0) {
            return false;
        }
        return true;
    }

    @Override // WV.YW
    public final byte e(long j) {
        return Memory.peekByte((int) j);
    }

    @Override // WV.YW
    public final double f(long j, Object obj) {
        return Double.longBitsToDouble(i(j, obj));
    }

    @Override // WV.YW
    public final float g(long j, Object obj) {
        return Float.intBitsToFloat(h(j, obj));
    }

    @Override // WV.YW
    public final void l(Object obj, long j, boolean z) {
        if (ZW.h) {
            ZW.g(obj, j, z ? (byte) 1 : (byte) 0);
        } else {
            ZW.h(obj, j, z ? (byte) 1 : (byte) 0);
        }
    }

    @Override // WV.YW
    public final void m(Object obj, long j, byte b) {
        if (ZW.h) {
            ZW.g(obj, j, b);
        } else {
            ZW.h(obj, j, b);
        }
    }

    @Override // WV.YW
    public final void n(Object obj, long j, double d) {
        q(obj, j, Double.doubleToLongBits(d));
    }

    @Override // WV.YW
    public final void o(float f, long j, Object obj) {
        p(Float.floatToIntBits(f), j, obj);
    }
}
