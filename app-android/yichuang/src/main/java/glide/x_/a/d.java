package glide.x_.a;

import com.squareup.wire.FieldEncoding;
import okio.ByteString;

/* compiled from: ProtoWriter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class d {
    public final p.d a;

    public d(p.d dVar) {
        this.a = dVar;
    }

    public static int a(int i) {
        if (i >= 0) {
            return e(i);
        }
        return 10;
    }

    public static int b(int i, FieldEncoding fieldEncoding) {
        return (i << 3) | fieldEncoding.value;
    }

    public static int c(int i) {
        return e(b(i, FieldEncoding.VARINT));
    }

    public static int d(String str) {
        int i;
        int length = str.length();
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            char charAt = str.charAt(i2);
            if (charAt >= 128) {
                if (charAt < 2048) {
                    i3 += 2;
                } else if (charAt < 55296 || charAt > 57343) {
                    i3 += 3;
                } else if (charAt <= 56319 && (i = i2 + 1) < length && str.charAt(i) >= 56320 && str.charAt(i) <= 57343) {
                    i3 += 4;
                    i2 = i;
                }
                i2++;
            }
            i3++;
            i2++;
        }
        return i3;
    }

    public static int e(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int f(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public void g(ByteString byteString) {
        this.a.B(byteString);
    }

    public void h(int i) {
        this.a.l(i);
    }

    public void i(long j) {
        this.a.j(j);
    }

    public void j(int i) {
        if (i >= 0) {
            m(i);
        } else {
            n(i);
        }
    }

    public void k(String str) {
        this.a.r(str);
    }

    public void l(int i, FieldEncoding fieldEncoding) {
        m(b(i, fieldEncoding));
    }

    public void m(int i) {
        while ((i & (-128)) != 0) {
            this.a.writeByte((i & 127) | 128);
            i >>>= 7;
        }
        this.a.writeByte(i);
    }

    public void n(long j) {
        while (((-128) & j) != 0) {
            this.a.writeByte((((int) j) & 127) | 128);
            j >>>= 7;
        }
        this.a.writeByte((int) j);
    }
}
