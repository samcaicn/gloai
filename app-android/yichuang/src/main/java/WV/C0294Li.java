package WV;

import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Li, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0294Li {
    public final NC a;
    public final int b;
    public final C0268Ki c;

    public C0294Li(NC nc) {
        this(nc, new C0268Ki(nc.b.size(), nc.a.limit()), 0);
    }

    public final void a() {
        this.c.c--;
    }

    public final void b() {
        C0268Ki c0268Ki = this.c;
        long j = c0268Ki.c + 1;
        c0268Ki.c = j;
        if (j < 100) {
        } else {
            throw new RuntimeException("Recursion depth limit exceeded.");
        }
    }

    public final C0008Ai c(C0008Ai[] c0008AiArr) {
        C0008Ai c0008Ai;
        C0008Ai f = f();
        int length = c0008AiArr.length - 1;
        C0008Ai c0008Ai2 = c0008AiArr[length];
        int i = c0008Ai2.b;
        int i2 = f.a;
        int i3 = f.b;
        if (i3 <= i) {
            while (true) {
                if (length >= 0) {
                    c0008Ai = c0008AiArr[length];
                    if (i3 >= c0008Ai.b) {
                        break;
                    }
                    length--;
                } else {
                    c0008Ai = null;
                    break;
                }
            }
            if (c0008Ai == null || c0008Ai.a != i2) {
                throw new RuntimeException("Header doesn't correspond to any known version.");
            }
        } else if (i2 < c0008Ai2.a) {
            throw new RuntimeException("Message newer than the last known version cannot be shorter than required by the last known version.");
        }
        return f;
    }

    public final boolean d(int i, int i2) {
        s(i, 1);
        s(i, 1);
        if ((this.a.a.get(this.b + i) & (1 << i2)) != 0) {
            return true;
        }
        return false;
    }

    public final byte[] e(int i, int i2, int i3) {
        C0294Li p = p(i, AbstractC1999ub.a(i2));
        if (p == null) {
            return null;
        }
        byte[] bArr = new byte[p.h(i3, 1L).b];
        NC nc = p.a;
        nc.a.position(p.b + 8);
        nc.a.get(bArr);
        return bArr;
    }

    public final C0008Ai f() {
        int i = this.b;
        C0268Ki c0268Ki = this.c;
        c0268Ki.a(i, i + 8);
        C0008Ai g = g(0, false);
        c0268Ki.a(i + 8, i + g.a);
        return g;
    }

    public final C0008Ai g(int i, boolean z) {
        int l = l(i);
        int l2 = l(i + 4);
        if (l >= 0) {
            if (l2 < 0 && (!z || l2 != -1)) {
                throw new RuntimeException("Negative elements or version. Unsigned integers are not valid for java.");
            }
            return new C0008Ai(l, l2);
        }
        throw new RuntimeException("Negative size. Unsigned integers are not valid for java.");
    }

    public final C0008Ai h(int i, long j) {
        C0008Ai f = f();
        int i2 = f.b;
        if (f.a >= (j * i2) + 8) {
            if (i != -1 && i2 != i) {
                throw new RuntimeException("Incorrect array length. Expected: " + i + ", but got: " + i2 + ".");
            }
            return f;
        }
        throw new RuntimeException("Array header is incorrect.");
    }

    public final C0008Ai i(int i) {
        C0008Ai g = g(i, true);
        int i2 = g.a;
        if (i2 == 0) {
            int i3 = g.b;
            if (i3 != 0) {
                throw new RuntimeException(AbstractC0657Zi.a(i3, "Unexpected version tag for a null union. Expecting 0, found: "));
            }
        } else if (i2 != 16) {
            throw new RuntimeException("Unexpected size of an union. The size must be 0 for a null union, or 16 for a non-null union.");
        }
        return g;
    }

    public final float j(int i) {
        s(i, 4);
        return this.a.a.getFloat(this.b + i);
    }

    public final float[] k(int i, int i2) {
        C0294Li p = p(i, AbstractC1999ub.a(1));
        if (p == null) {
            return null;
        }
        float[] fArr = new float[p.h(i2, 4L).b];
        NC nc = p.a;
        nc.a.position(p.b + 8);
        nc.a.asFloatBuffer().get(fArr);
        return fArr;
    }

    public final int l(int i) {
        s(i, 4);
        return this.a.a.getInt(this.b + i);
    }

    public final C0022Aw m(int i) {
        return new C0022Aw(r(i).l());
    }

    public final int[] n(int i) {
        C0294Li p = p(i, AbstractC1999ub.a(0));
        if (p == null) {
            return null;
        }
        int[] iArr = new int[p.h(-1, 4L).b];
        NC nc = p.a;
        nc.a.position(p.b + 8);
        nc.a.asIntBuffer().get(iArr);
        return iArr;
    }

    public final long o(int i) {
        s(i, 8);
        return this.a.a.getLong(this.b + i);
    }

    public final C0294Li p(int i, boolean z) {
        int i2 = this.b + i;
        long o = o(i);
        if (o == 0) {
            if (z) {
                return null;
            }
            throw new RuntimeException("Trying to decode null pointer for a non-nullable type.");
        }
        return new C0294Li(this.a, this.c, (int) (i2 + o));
    }

    public final String q(int i, boolean z) {
        byte[] e = e(i, z ? 1 : 0, -1);
        if (e == null) {
            return null;
        }
        return new String(e, Charset.forName("utf8"));
    }

    public final InterfaceC0711aX r(int i) {
        int l = l(i);
        if (l != -1) {
            C0268Ki c0268Ki = this.c;
            if (l >= c0268Ki.a) {
                if (l < c0268Ki.e) {
                    c0268Ki.a = l + 1;
                    return ((InterfaceC0096Ds) this.a.b.get(l)).J();
                }
                throw new RuntimeException("Trying to access non present handle.");
            }
            throw new RuntimeException("Trying to access handle out of order.");
        }
        throw new RuntimeException("Trying to decode an invalid handle for a non-nullable type.");
    }

    public final void s(int i, int i2) {
        if (this.a.a.limit() >= i + i2) {
        } else {
            throw new RuntimeException("Buffer is smaller than expected.");
        }
    }

    public C0294Li(NC nc, C0268Ki c0268Ki, int i) {
        this.a = nc;
        nc.a.order(ByteOrder.LITTLE_ENDIAN);
        this.b = i;
        this.c = c0268Ki;
    }
}
