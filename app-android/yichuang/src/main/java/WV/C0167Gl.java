package WV;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import org.chromium.mojo.system.impl.CoreImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Gl, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0167Gl {
    public final int a;
    public final C0141Fl b;

    public C0167Gl(CoreImpl coreImpl, int i) {
        this(new C0141Fl(coreImpl, i));
    }

    public final void a(int i, float f) {
        this.b.b.putFloat(this.a + i, f);
    }

    public final void b(int i, int i2) {
        this.b.b.putInt(this.a + i2, i);
    }

    public final void c(int i, int i2, boolean z) {
        if (z) {
            C0141Fl c0141Fl = this.b;
            ByteBuffer byteBuffer = c0141Fl.b;
            int i3 = this.a + i;
            c0141Fl.b.put(i3, (byte) (byteBuffer.get(i3) | ((byte) (1 << i2))));
        }
    }

    public final void d(int i, long j) {
        this.b.b.putLong(this.a + i, j);
    }

    public final void e(C0008Ai c0008Ai) {
        int i = (c0008Ai.a + 7) & (-8);
        C0141Fl c0141Fl = this.b;
        c0141Fl.d += i;
        if (c0141Fl.b.capacity() < c0141Fl.d) {
            int capacity = c0141Fl.b.capacity();
            do {
                capacity *= 2;
            } while (capacity < c0141Fl.d);
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(capacity);
            allocateDirect.order(ByteOrder.nativeOrder());
            c0141Fl.b.position(0);
            ByteBuffer byteBuffer = c0141Fl.b;
            byteBuffer.limit(byteBuffer.capacity());
            allocateDirect.put(c0141Fl.b);
            c0141Fl.b = allocateDirect;
        }
        b(c0008Ai.a, 0);
        b(c0008Ai.b, 4);
    }

    public final void f(InterfaceC0096Ds interfaceC0096Ds, int i) {
        if (interfaceC0096Ds != null && interfaceC0096Ds.d()) {
            C0141Fl c0141Fl = this.b;
            b(c0141Fl.c.size(), i);
            c0141Fl.c.add(interfaceC0096Ds);
            return;
        }
        n(i);
        throw null;
    }

    public final void g(InterfaceC1637ow interfaceC1637ow, int i, AbstractC1509mw abstractC1509mw) {
        if (interfaceC1637ow != null) {
            CoreImpl coreImpl = this.b.a;
            if (coreImpl != null) {
                if (interfaceC1637ow instanceof AbstractC1445lw) {
                    C1381kw b = ((AbstractC1445lw) interfaceC1637ow).b();
                    f(((InterfaceC0148Fs) b.b).E(), i);
                    b(b.c, i + 4);
                    return;
                } else {
                    C1596oH a = coreImpl.a(null);
                    abstractC1509mw.a(interfaceC1637ow, (ZC) a.a);
                    f((InterfaceC0096Ds) a.b, i);
                    b(0, i + 4);
                    return;
                }
            }
            throw new UnsupportedOperationException("The encoder has been created without a Core. It can't encode an interface.");
        }
        n(i);
        throw null;
    }

    public final void h(C0022Aw c0022Aw, int i) {
        if (c0022Aw != null) {
            if (this.b.a != null) {
                f(c0022Aw.a.q(), i);
                return;
            }
            throw new UnsupportedOperationException("The encoder has been created without a Core. It can't encode an interface.");
        }
        n(i);
        throw null;
    }

    public final void i(AbstractC1925tR abstractC1925tR, int i, boolean z) {
        if (abstractC1925tR == null) {
            o(i, z);
        } else {
            d(i, this.b.d - (this.a + i));
            abstractC1925tR.a(this);
        }
    }

    public final void j(LW lw, int i, boolean z) {
        if (lw == null && !z) {
            throw new RuntimeException("Trying to encode a null pointer for a non-nullable type.");
        }
        if (lw == null) {
            d(i, 0L);
            d(i + 8, 0L);
        } else {
            lw.a(this, i);
        }
    }

    public final void k(String str, int i, boolean z) {
        if (str == null) {
            o(i, z);
        } else {
            l(str.getBytes(Charset.forName("utf8")), i, z ? 1 : 0, -1);
        }
    }

    public final void l(byte[] bArr, int i, int i2, int i3) {
        if (bArr == null) {
            o(i, AbstractC1999ub.a(i2));
        } else {
            q(1, bArr.length, i, i3).b.b.put(bArr);
        }
    }

    public final void m(int[] iArr, int i) {
        if (iArr == null) {
            o(i, AbstractC1999ub.a(0));
        } else {
            q(4, iArr.length, i, -1).b.b.asIntBuffer().put(iArr);
        }
    }

    public final void n(int i) {
        throw new RuntimeException("Trying to encode an invalid handle for a non-nullable type.");
    }

    public final void o(int i, boolean z) {
        if (z) {
            this.b.b.putLong(this.a + i, 0L);
            return;
        }
        throw new RuntimeException("Trying to encode a null pointer for a non-nullable type.");
    }

    public final C0167Gl p(int i, int i2, int i3, int i4) {
        if (i4 != -1 && i4 != i2) {
            throw new RuntimeException("Trying to encode a fixed array of incorrect length.");
        }
        d(i3, this.b.d - (this.a + i3));
        return r(new C0008Ai((i * i2) + 8, i2));
    }

    public final C0167Gl q(int i, int i2, int i3, int i4) {
        C0167Gl p = p(i, i2, i3, i4);
        p.b.b.position(p.a + 8);
        return p;
    }

    public final C0167Gl r(C0008Ai c0008Ai) {
        C0167Gl c0167Gl = new C0167Gl(this.b);
        c0167Gl.e(c0008Ai);
        return c0167Gl;
    }

    public C0167Gl(C0141Fl c0141Fl) {
        this.b = c0141Fl;
        this.a = c0141Fl.d;
    }
}
