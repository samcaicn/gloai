package n.a.a.b;

import java.util.Random;
import net.lingala.zip4j.exception.ZipException;

/* compiled from: AESEncrpyter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class b implements d {
    public char[] a;
    public int b;
    public n.a.a.b.h.a c;
    public n.a.a.b.e.a d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f125f;

    /* renamed from: g, reason: collision with root package name */
    public int f126g;

    /* renamed from: h, reason: collision with root package name */
    public byte[] f127h;

    /* renamed from: i, reason: collision with root package name */
    public byte[] f128i;

    /* renamed from: j, reason: collision with root package name */
    public byte[] f129j;

    /* renamed from: k, reason: collision with root package name */
    public byte[] f130k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f131l;

    /* renamed from: m, reason: collision with root package name */
    public int f132m = 1;

    /* renamed from: n, reason: collision with root package name */
    public int f133n = 0;

    /* renamed from: o, reason: collision with root package name */
    public byte[] f134o;

    /* renamed from: p, reason: collision with root package name */
    public byte[] f135p;

    public b(char[] cArr, int i2) {
        if (cArr == null || cArr.length == 0) {
            throw new ZipException("input password is empty or null in AES encrypter constructor");
        }
        if (i2 != 1 && i2 != 3) {
            throw new ZipException("Invalid key strength in AES encrypter constructor");
        }
        this.a = cArr;
        this.b = i2;
        this.f131l = false;
        this.f135p = new byte[16];
        this.f134o = new byte[16];
        g();
    }

    public static byte[] c(int i2) {
        if (i2 != 8 && i2 != 16) {
            throw new ZipException("invalid salt size, cannot generate salt");
        }
        int i3 = i2 == 8 ? 2 : 0;
        if (i2 == 16) {
            i3 = 4;
        }
        byte[] bArr = new byte[i2];
        for (int i4 = 0; i4 < i3; i4++) {
            int nextInt = new Random().nextInt();
            int i5 = i4 * 4;
            bArr[i5 + 0] = (byte) (nextInt >> 24);
            bArr[i5 + 1] = (byte) (nextInt >> 16);
            bArr[i5 + 2] = (byte) (nextInt >> 8);
            bArr[i5 + 3] = (byte) nextInt;
        }
        return bArr;
    }

    @Override // n.a.a.b.d
    public int a(byte[] bArr, int i2, int i3) {
        int i4;
        if (!this.f131l) {
            if (i3 % 16 != 0) {
                this.f131l = true;
            }
            int i5 = i2;
            while (true) {
                int i6 = i2 + i3;
                if (i5 >= i6) {
                    return i3;
                }
                int i7 = i5 + 16;
                this.f133n = i7 <= i6 ? 16 : i6 - i5;
                n.a.a.g.d.d(this.f134o, this.f132m, 16);
                this.c.e(this.f134o, this.f135p);
                int i8 = 0;
                while (true) {
                    i4 = this.f133n;
                    if (i8 >= i4) {
                        break;
                    }
                    int i9 = i5 + i8;
                    bArr[i9] = (byte) (bArr[i9] ^ this.f135p[i8]);
                    i8++;
                }
                this.d.e(bArr, i5, i4);
                this.f132m++;
                i5 = i7;
            }
        } else {
            throw new ZipException("AES Encrypter is in finished state (A non 16 byte block has already been passed to encrypter)");
        }
    }

    public final byte[] b(byte[] bArr, char[] cArr) {
        try {
            return new n.a.a.b.e.b(new n.a.a.b.e.c("HmacSHA1", "ISO-8859-1", bArr, 1000)).f(cArr, this.e + this.f125f + 2);
        } catch (Exception e) {
            throw new ZipException(e);
        }
    }

    public byte[] d() {
        return this.f129j;
    }

    public byte[] e() {
        byte[] bArr = new byte[10];
        System.arraycopy(this.d.d(), 0, bArr, 0, 10);
        return bArr;
    }

    public byte[] f() {
        return this.f130k;
    }

    public final void g() {
        int i2 = this.b;
        if (i2 == 1) {
            this.e = 16;
            this.f125f = 16;
            this.f126g = 8;
        } else if (i2 == 3) {
            this.e = 32;
            this.f125f = 32;
            this.f126g = 16;
        } else {
            throw new ZipException("invalid aes key strength, cannot determine key sizes");
        }
        byte[] c = c(this.f126g);
        this.f130k = c;
        byte[] b = b(c, this.a);
        if (b != null) {
            int length = b.length;
            int i3 = this.e;
            int i4 = this.f125f;
            if (length == i3 + i4 + 2) {
                byte[] bArr = new byte[i3];
                this.f127h = bArr;
                this.f128i = new byte[i4];
                this.f129j = new byte[2];
                System.arraycopy(b, 0, bArr, 0, i3);
                System.arraycopy(b, this.e, this.f128i, 0, this.f125f);
                System.arraycopy(b, this.e + this.f125f, this.f129j, 0, 2);
                this.c = new n.a.a.b.h.a(this.f127h);
                n.a.a.b.e.a aVar = new n.a.a.b.e.a("HmacSHA1");
                this.d = aVar;
                aVar.c(this.f128i);
                return;
            }
        }
        throw new ZipException("invalid key generated, cannot decrypt file");
    }
}
