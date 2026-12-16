package n.a.a.c;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.zip.CRC32;
import n.a.a.d.l;
import n.a.a.d.m;
import net.lingala.zip4j.exception.ZipException;

/* compiled from: CipherOutputStream.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class c extends b {
    public OutputStream a;
    public File b;
    public n.a.a.d.f c;
    public n.a.a.d.g d;
    public n.a.a.b.d e;

    /* renamed from: f, reason: collision with root package name */
    public m f140f;

    /* renamed from: g, reason: collision with root package name */
    public l f141g;

    /* renamed from: h, reason: collision with root package name */
    public long f142h;

    /* renamed from: i, reason: collision with root package name */
    public CRC32 f143i;

    /* renamed from: j, reason: collision with root package name */
    public long f144j;

    /* renamed from: k, reason: collision with root package name */
    public byte[] f145k;

    /* renamed from: l, reason: collision with root package name */
    public int f146l;

    /* renamed from: m, reason: collision with root package name */
    public long f147m;

    public c(OutputStream outputStream, l lVar) {
        this.a = outputStream;
        R(lVar);
        this.f143i = new CRC32();
        this.f142h = 0L;
        this.f144j = 0L;
        this.f145k = new byte[16];
        this.f146l = 0;
        this.f147m = 0L;
    }

    public void K(int i2) {
        if (i2 <= 0) {
            return;
        }
        long j2 = i2;
        long j3 = this.f144j;
        if (j2 <= j3) {
            this.f144j = j3 - j2;
        }
    }

    public final void L(byte[] bArr, int i2, int i3) {
        n.a.a.b.d dVar = this.e;
        if (dVar != null) {
            try {
                dVar.a(bArr, i2, i3);
            } catch (ZipException e) {
                throw new IOException(e.getMessage());
            }
        }
        this.a.write(bArr, i2, i3);
        long j2 = i3;
        this.f142h += j2;
        this.f144j += j2;
    }

    public void M() {
        this.f141g.c().o(this.f142h);
        new n.a.a.a.b().d(this.f141g, this.a);
    }

    public final n.a.a.d.a N(m mVar) {
        if (mVar != null) {
            n.a.a.d.a aVar = new n.a.a.d.a();
            aVar.j(39169L);
            aVar.i(7);
            aVar.k("AE");
            aVar.l(2);
            if (mVar.b() == 1) {
                aVar.g(1);
            } else if (mVar.b() == 3) {
                aVar.g(3);
            } else {
                throw new ZipException("invalid AES key strength, cannot generate AES Extra data record");
            }
            aVar.h(mVar.d());
            return aVar;
        }
        throw new ZipException("zip parameters are null, cannot generate AES Extra Data record");
    }

    public final int[] O(boolean z, int i2) {
        int[] iArr = new int[8];
        if (z) {
            iArr[0] = 1;
        } else {
            iArr[0] = 0;
        }
        if (i2 != 8) {
            iArr[1] = 0;
            iArr[2] = 0;
        }
        iArr[3] = 1;
        return iArr;
    }

    public final int P(File file) {
        if (file != null) {
            if (!file.exists()) {
                return 0;
            }
            if (file.isDirectory()) {
                return file.isHidden() ? 18 : 16;
            }
            if (!file.canWrite() && file.isHidden()) {
                return 3;
            }
            if (file.canWrite()) {
                return file.isHidden() ? 2 : 0;
            }
            return 1;
        }
        throw new ZipException("input file is null, cannot get file attributes");
    }

    public final void Q() {
        if (!this.f140f.l()) {
            this.e = null;
            return;
        }
        int f2 = this.f140f.f();
        if (f2 == 0) {
            this.e = new n.a.a.b.g(this.f140f.h(), (this.d.k() & 65535) << 16);
        } else {
            if (f2 == 99) {
                this.e = new n.a.a.b.b(this.f140f.h(), this.f140f.b());
                return;
            }
            throw new ZipException("invalid encprytion method");
        }
    }

    public final void R(l lVar) {
        if (lVar == null) {
            this.f141g = new l();
        } else {
            this.f141g = lVar;
        }
        if (this.f141g.c() == null) {
            this.f141g.m(new n.a.a.d.d());
        }
        if (this.f141g.b() == null) {
            this.f141g.l(new n.a.a.d.b());
        }
        if (this.f141g.b().a() == null) {
            this.f141g.b().b(new ArrayList());
        }
        if (this.f141g.e() == null) {
            this.f141g.o(new ArrayList());
        }
        OutputStream outputStream = this.a;
        if ((outputStream instanceof g) && ((g) outputStream).N()) {
            this.f141g.p(true);
            this.f141g.q(((g) this.a).K());
        }
        this.f141g.c().p(101010256L);
    }

    public void S(File file, m mVar) {
        if (!mVar.o() && file == null) {
            throw new ZipException("input file is null");
        }
        if (!mVar.o() && !n.a.a.g.e.a(file)) {
            throw new ZipException("input file does not exist");
        }
        if (mVar == null) {
            mVar = new m();
        }
        try {
            this.b = file;
            this.f140f = (m) mVar.clone();
            if (!mVar.o()) {
                if (this.b.isDirectory()) {
                    this.f140f.t(false);
                    this.f140f.u(-1);
                    this.f140f.r(0);
                }
            } else if (n.a.a.g.e.v(this.f140f.g())) {
                if (this.f140f.g().endsWith("/") || this.f140f.g().endsWith("\\")) {
                    this.f140f.t(false);
                    this.f140f.u(-1);
                    this.f140f.r(0);
                }
            } else {
                throw new ZipException("file name is empty for external stream");
            }
            c();
            d();
            if (this.f141g.j() && (this.f141g.b() == null || this.f141g.b().a() == null || this.f141g.b().a().size() == 0)) {
                byte[] bArr = new byte[4];
                n.a.a.g.d.j(bArr, 0, 134695760);
                this.a.write(bArr);
                this.f142h += 4;
            }
            OutputStream outputStream = this.a;
            if (!(outputStream instanceof g)) {
                long j2 = this.f142h;
                if (j2 == 4) {
                    this.c.S(4L);
                } else {
                    this.c.S(j2);
                }
            } else if (this.f142h == 4) {
                this.c.S(4L);
            } else {
                this.c.S(((g) outputStream).d());
            }
            this.f142h += new n.a.a.a.b().j(this.f141g, this.d, this.a);
            if (this.f140f.l()) {
                Q();
                if (this.e != null) {
                    if (mVar.f() == 0) {
                        this.a.write(((n.a.a.b.g) this.e).e());
                        this.f142h += r6.length;
                        this.f144j += r6.length;
                    } else if (mVar.f() == 99) {
                        byte[] f2 = ((n.a.a.b.b) this.e).f();
                        byte[] d = ((n.a.a.b.b) this.e).d();
                        this.a.write(f2);
                        this.a.write(d);
                        this.f142h += f2.length + d.length;
                        this.f144j += f2.length + d.length;
                    }
                }
            }
            this.f143i.reset();
        } catch (CloneNotSupportedException e) {
            throw new ZipException(e);
        } catch (ZipException e2) {
            throw e2;
        } catch (Exception e3) {
            throw new ZipException(e3);
        }
    }

    public void T(int i2) {
        if (i2 > 0) {
            this.f147m += i2;
        }
    }

    public void a() {
        int i2 = this.f146l;
        if (i2 != 0) {
            L(this.f145k, 0, i2);
            this.f146l = 0;
        }
        if (this.f140f.l() && this.f140f.f() == 99) {
            n.a.a.b.d dVar = this.e;
            if (dVar instanceof n.a.a.b.b) {
                this.a.write(((n.a.a.b.b) dVar).e());
                this.f144j += 10;
                this.f142h += 10;
            } else {
                throw new ZipException("invalid encrypter for AES encrypted file");
            }
        }
        this.c.z(this.f144j);
        this.d.t(this.f144j);
        if (this.f140f.o()) {
            this.c.V(this.f147m);
            long o2 = this.d.o();
            long j2 = this.f147m;
            if (o2 != j2) {
                this.d.K(j2);
            }
        }
        long value = this.f143i.getValue();
        if (this.c.w() && this.c.g() == 99) {
            value = 0;
        }
        if (this.f140f.l() && this.f140f.f() == 99) {
            this.c.B(0L);
            this.d.v(0L);
        } else {
            this.c.B(value);
            this.d.v(value);
        }
        this.f141g.e().add(this.d);
        this.f141g.b().a().add(this.c);
        this.f142h += new n.a.a.a.b().h(this.d, this.a);
        this.f143i.reset();
        this.f144j = 0L;
        this.e = null;
        this.f147m = 0L;
    }

    public final void c() {
        String t2;
        int i2;
        n.a.a.d.f fVar = new n.a.a.d.f();
        this.c = fVar;
        fVar.U(33639248);
        this.c.W(20);
        this.c.X(20);
        if (this.f140f.l() && this.f140f.f() == 99) {
            this.c.A(99);
            this.c.y(N(this.f140f));
        } else {
            this.c.A(this.f140f.d());
        }
        if (this.f140f.l()) {
            this.c.G(true);
            this.c.H(this.f140f.f());
        }
        if (this.f140f.o()) {
            this.c.R((int) n.a.a.g.e.y(System.currentTimeMillis()));
            if (n.a.a.g.e.v(this.f140f.g())) {
                t2 = this.f140f.g();
            } else {
                throw new ZipException("fileNameInZip is null or empty");
            }
        } else {
            this.c.R((int) n.a.a.g.e.y(n.a.a.g.e.s(this.b, this.f140f.k())));
            this.c.V(this.b.length());
            t2 = n.a.a.g.e.t(this.b.getAbsolutePath(), this.f140f.i(), this.f140f.e());
        }
        if (n.a.a.g.e.v(t2)) {
            this.c.M(t2);
            if (n.a.a.g.e.v(this.f141g.d())) {
                this.c.N(n.a.a.g.e.l(t2, this.f141g.d()));
            } else {
                this.c.N(n.a.a.g.e.k(t2));
            }
            OutputStream outputStream = this.a;
            if (outputStream instanceof g) {
                this.c.F(((g) outputStream).c());
            } else {
                this.c.F(0);
            }
            byte[] bArr = new byte[4];
            bArr[0] = (byte) (!this.f140f.o() ? P(this.b) : 0);
            this.c.I(bArr);
            if (this.f140f.o()) {
                this.c.E(t2.endsWith("/") || t2.endsWith("\\"));
            } else {
                this.c.E(this.b.isDirectory());
            }
            if (this.c.v()) {
                this.c.z(0L);
                this.c.V(0L);
            } else if (!this.f140f.o()) {
                long o2 = n.a.a.g.e.o(this.b);
                if (this.f140f.d() == 0) {
                    if (this.f140f.f() == 0) {
                        this.c.z(12 + o2);
                    } else if (this.f140f.f() == 99) {
                        int b = this.f140f.b();
                        if (b == 1) {
                            i2 = 8;
                        } else {
                            if (b != 3) {
                                throw new ZipException("invalid aes key strength, cannot determine key sizes");
                            }
                            i2 = 16;
                        }
                        this.c.z(i2 + o2 + 10 + 2);
                    } else {
                        this.c.z(0L);
                    }
                } else {
                    this.c.z(0L);
                }
                this.c.V(o2);
            }
            if (this.f140f.l() && this.f140f.f() == 0) {
                this.c.B(this.f140f.j());
            }
            byte[] bArr2 = new byte[2];
            bArr2[0] = n.a.a.g.d.a(O(this.c.w(), this.f140f.d()));
            boolean v = n.a.a.g.e.v(this.f141g.d());
            if (!(v && this.f141g.d().equalsIgnoreCase("UTF8")) && (v || !n.a.a.g.e.g(this.c.k()).equals("UTF8"))) {
                bArr2[1] = 0;
            } else {
                bArr2[1] = 8;
            }
            this.c.P(bArr2);
            return;
        }
        throw new ZipException("fileName is null or empty. unable to create file header");
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        OutputStream outputStream = this.a;
        if (outputStream != null) {
            outputStream.close();
        }
    }

    public final void d() {
        if (this.c != null) {
            n.a.a.d.g gVar = new n.a.a.d.g();
            this.d = gVar;
            gVar.J(67324752);
            this.d.L(this.c.t());
            this.d.u(this.c.c());
            this.d.G(this.c.n());
            this.d.K(this.c.r());
            this.d.D(this.c.l());
            this.d.C(this.c.k());
            this.d.y(this.c.w());
            this.d.z(this.c.g());
            this.d.s(this.c.a());
            this.d.v(this.c.d());
            this.d.t(this.c.b());
            this.d.F((byte[]) this.c.m().clone());
            return;
        }
        throw new ZipException("file header is null, cannot create local file header");
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i2, int i3) {
        int i4;
        if (i3 == 0) {
            return;
        }
        if (this.f140f.l() && this.f140f.f() == 99) {
            int i5 = this.f146l;
            if (i5 != 0) {
                if (i3 >= 16 - i5) {
                    System.arraycopy(bArr, i2, this.f145k, i5, 16 - i5);
                    byte[] bArr2 = this.f145k;
                    L(bArr2, 0, bArr2.length);
                    i2 = 16 - this.f146l;
                    i3 -= i2;
                    this.f146l = 0;
                } else {
                    System.arraycopy(bArr, i2, this.f145k, i5, i3);
                    this.f146l += i3;
                    return;
                }
            }
            if (i3 != 0 && (i4 = i3 % 16) != 0) {
                System.arraycopy(bArr, (i3 + i2) - i4, this.f145k, 0, i4);
                this.f146l = i4;
                i3 -= i4;
            }
        }
        if (i3 != 0) {
            L(bArr, i2, i3);
        }
    }
}
