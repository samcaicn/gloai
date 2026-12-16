package n.a.a.b;

import java.util.Arrays;
import net.lingala.zip4j.exception.ZipException;

/* compiled from: AESDecrypter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class a implements c {
    public n.a.a.d.g a;
    public n.a.a.b.h.a b;
    public n.a.a.b.e.a c;
    public int d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f116f;

    /* renamed from: g, reason: collision with root package name */
    public byte[] f117g;

    /* renamed from: h, reason: collision with root package name */
    public byte[] f118h;

    /* renamed from: i, reason: collision with root package name */
    public byte[] f119i;

    /* renamed from: j, reason: collision with root package name */
    public byte[] f120j;

    /* renamed from: l, reason: collision with root package name */
    public byte[] f122l;

    /* renamed from: m, reason: collision with root package name */
    public byte[] f123m;

    /* renamed from: k, reason: collision with root package name */
    public int f121k = 1;

    /* renamed from: n, reason: collision with root package name */
    public int f124n = 0;

    public a(n.a.a.d.g gVar, byte[] bArr, byte[] bArr2) {
        if (gVar != null) {
            this.a = gVar;
            this.f120j = null;
            this.f122l = new byte[16];
            this.f123m = new byte[16];
            g(bArr, bArr2);
            return;
        }
        throw new ZipException("one of the input parameters is null in AESDecryptor Constructor");
    }

    @Override // n.a.a.b.c
    public int a(byte[] bArr, int i2, int i3) {
        if (this.b == null) {
            throw new ZipException("AES not initialized properly");
        }
        int i4 = i2;
        while (true) {
            int i5 = i2 + i3;
            if (i4 >= i5) {
                return i3;
            }
            int i6 = i4 + 16;
            int i7 = i6 <= i5 ? 16 : i5 - i4;
            try {
                this.f124n = i7;
                this.c.e(bArr, i4, i7);
                n.a.a.g.d.d(this.f122l, this.f121k, 16);
                this.b.e(this.f122l, this.f123m);
                for (int i8 = 0; i8 < this.f124n; i8++) {
                    int i9 = i4 + i8;
                    bArr[i9] = (byte) (bArr[i9] ^ this.f123m[i8]);
                }
                this.f121k++;
                i4 = i6;
            } catch (Exception e) {
                throw new ZipException(e);
            } catch (ZipException e2) {
                throw e2;
            }
        }
    }

    public final byte[] b(byte[] bArr, char[] cArr) {
        try {
            return new n.a.a.b.e.b(new n.a.a.b.e.c("HmacSHA1", "ISO-8859-1", bArr, 1000)).f(cArr, this.d + this.e + 2);
        } catch (Exception e) {
            throw new ZipException(e);
        }
    }

    public byte[] c() {
        return this.c.d();
    }

    public int d() {
        return 2;
    }

    public int e() {
        return this.f116f;
    }

    public byte[] f() {
        return this.f120j;
    }

    public final void g(byte[] bArr, byte[] bArr2) {
        n.a.a.d.g gVar = this.a;
        if (gVar != null) {
            n.a.a.d.a a = gVar.a();
            if (a != null) {
                int a2 = a.a();
                if (a2 == 1) {
                    this.d = 16;
                    this.e = 16;
                    this.f116f = 8;
                } else if (a2 == 2) {
                    this.d = 24;
                    this.e = 24;
                    this.f116f = 12;
                } else if (a2 == 3) {
                    this.d = 32;
                    this.e = 32;
                    this.f116f = 16;
                } else {
                    StringBuffer stringBuffer = new StringBuffer("invalid aes key strength for file: ");
                    stringBuffer.append(this.a.h());
                    throw new ZipException(stringBuffer.toString());
                }
                if (this.a.m() != null && this.a.m().length > 0) {
                    byte[] b = b(bArr, this.a.m());
                    if (b != null) {
                        int length = b.length;
                        int i2 = this.d;
                        int i3 = this.e;
                        if (length == i2 + i3 + 2) {
                            byte[] bArr3 = new byte[i2];
                            this.f117g = bArr3;
                            this.f118h = new byte[i3];
                            this.f119i = new byte[2];
                            System.arraycopy(b, 0, bArr3, 0, i2);
                            System.arraycopy(b, this.d, this.f118h, 0, this.e);
                            System.arraycopy(b, this.d + this.e, this.f119i, 0, 2);
                            byte[] bArr4 = this.f119i;
                            if (bArr4 != null) {
                                if (Arrays.equals(bArr2, bArr4)) {
                                    this.b = new n.a.a.b.h.a(this.f117g);
                                    n.a.a.b.e.a aVar = new n.a.a.b.e.a("HmacSHA1");
                                    this.c = aVar;
                                    aVar.c(this.f118h);
                                    return;
                                }
                                StringBuffer stringBuffer2 = new StringBuffer("Wrong Password for file: ");
                                stringBuffer2.append(this.a.h());
                                throw new ZipException(stringBuffer2.toString(), 5);
                            }
                            throw new ZipException("invalid derived password verifier for AES");
                        }
                    }
                    throw new ZipException("invalid derived key");
                }
                throw new ZipException("empty or null password provided for AES Decryptor");
            }
            throw new ZipException("invalid aes extra data record - in init method of AESDecryptor");
        }
        throw new ZipException("invalid file header in init method of AESDecryptor");
    }

    public void h(byte[] bArr) {
        this.f120j = bArr;
    }
}
