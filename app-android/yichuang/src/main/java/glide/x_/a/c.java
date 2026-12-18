package glide.x_.a;

import com.squareup.wire.FieldEncoding;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import okio.ByteString;

/* compiled from: ProtoReader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class c {
    public final p.e a;
    public int d;
    public FieldEncoding h;
    public long b = 0;
    public long c = Long.MAX_VALUE;
    public int e = 2;

    /* renamed from: f, reason: collision with root package name */
    public int f424f = -1;
    public long g = -1;

    public c(p.e eVar) {
        this.a = eVar;
    }

    public final void a(int i) {
        if (this.e == i) {
            this.e = 6;
            return;
        }
        long j = this.b;
        long j2 = this.c;
        if (j > j2) {
            throw new IOException("Expected to end at " + this.c + " but was " + this.b);
        }
        if (j == j2) {
            this.c = this.g;
            this.g = -1L;
            this.e = 6;
            return;
        }
        this.e = 7;
    }

    public final long b() {
        if (this.e == 2) {
            long j = this.c - this.b;
            this.a.F(j);
            this.e = 6;
            this.b = this.c;
            this.c = this.g;
            this.g = -1L;
            return j;
        }
        throw new ProtocolException("Expected LENGTH_DELIMITED but was " + this.e);
    }

    public long c() {
        if (this.e == 2) {
            int i = this.d + 1;
            this.d = i;
            if (i <= 65) {
                long j = this.g;
                this.g = -1L;
                this.e = 6;
                return j;
            }
            throw new IOException("Wire recursion limit exceeded");
        }
        throw new IllegalStateException("Unexpected call to beginMessage()");
    }

    public void d(long j) {
        if (this.e == 6) {
            int i = this.d - 1;
            this.d = i;
            if (i < 0 || this.g != -1) {
                throw new IllegalStateException("No corresponding call to beginMessage()");
            }
            if (this.b != this.c && i != 0) {
                throw new IOException("Expected to end at " + this.c + " but was " + this.b);
            }
            this.c = j;
            return;
        }
        throw new IllegalStateException("Unexpected call to endMessage()");
    }

    public final int e() {
        int i;
        this.a.F(1L);
        this.b++;
        byte readByte = this.a.readByte();
        if (readByte >= 0) {
            return readByte;
        }
        int i2 = readByte & Byte.MAX_VALUE;
        this.a.F(1L);
        this.b++;
        byte readByte2 = this.a.readByte();
        if (readByte2 >= 0) {
            i = readByte2 << 7;
        } else {
            i2 |= (readByte2 & Byte.MAX_VALUE) << 7;
            this.a.F(1L);
            this.b++;
            byte readByte3 = this.a.readByte();
            if (readByte3 >= 0) {
                i = readByte3 << 14;
            } else {
                i2 |= (readByte3 & Byte.MAX_VALUE) << 14;
                this.a.F(1L);
                this.b++;
                byte readByte4 = this.a.readByte();
                if (readByte4 < 0) {
                    int i3 = i2 | ((readByte4 & Byte.MAX_VALUE) << 21);
                    this.a.F(1L);
                    this.b++;
                    byte readByte5 = this.a.readByte();
                    int i4 = i3 | (readByte5 << 28);
                    if (readByte5 >= 0) {
                        return i4;
                    }
                    for (int i5 = 0; i5 < 5; i5++) {
                        this.a.F(1L);
                        this.b++;
                        if (this.a.readByte() >= 0) {
                            return i4;
                        }
                    }
                    throw new ProtocolException("Malformed VARINT");
                }
                i = readByte4 << 21;
            }
        }
        return i2 | i;
    }

    public int f() {
        int i = this.e;
        if (i == 7) {
            this.e = 2;
            return this.f424f;
        }
        if (i != 6) {
            throw new IllegalStateException("Unexpected call to nextTag()");
        }
        while (this.b < this.c && !this.a.m()) {
            int e = e();
            if (e != 0) {
                int i2 = e >> 3;
                this.f424f = i2;
                int i3 = e & 7;
                if (i3 == 0) {
                    this.h = FieldEncoding.VARINT;
                    this.e = 0;
                    return i2;
                }
                if (i3 == 1) {
                    this.h = FieldEncoding.FIXED64;
                    this.e = 1;
                    return i2;
                }
                if (i3 == 2) {
                    this.h = FieldEncoding.LENGTH_DELIMITED;
                    this.e = 2;
                    int e2 = e();
                    if (e2 < 0) {
                        throw new ProtocolException("Negative length: " + e2);
                    }
                    if (this.g == -1) {
                        long j = this.c;
                        this.g = j;
                        long j2 = this.b + e2;
                        this.c = j2;
                        if (j2 <= j) {
                            return this.f424f;
                        }
                        throw new EOFException();
                    }
                    throw new IllegalStateException();
                }
                if (i3 != 3) {
                    if (i3 == 4) {
                        throw new ProtocolException("Unexpected end group");
                    }
                    if (i3 == 5) {
                        this.h = FieldEncoding.FIXED32;
                        this.e = 5;
                        return i2;
                    }
                    throw new ProtocolException("Unexpected field encoding: " + i3);
                }
                n(i2);
            } else {
                throw new ProtocolException("Unexpected tag 0");
            }
        }
        return -1;
    }

    public FieldEncoding g() {
        return this.h;
    }

    public ByteString h() {
        long b = b();
        this.a.F(b);
        return this.a.h(b);
    }

    public int i() {
        int i = this.e;
        if (i != 5 && i != 2) {
            throw new ProtocolException("Expected FIXED32 or LENGTH_DELIMITED but was " + this.e);
        }
        this.a.F(4L);
        this.b += 4;
        int z = this.a.z();
        a(5);
        return z;
    }

    public long j() {
        int i = this.e;
        if (i != 1 && i != 2) {
            throw new ProtocolException("Expected FIXED64 or LENGTH_DELIMITED but was " + this.e);
        }
        this.a.F(8L);
        this.b += 8;
        long D = this.a.D();
        a(1);
        return D;
    }

    public String k() {
        long b = b();
        this.a.F(b);
        return this.a.g(b);
    }

    public int l() {
        int i = this.e;
        if (i != 0 && i != 2) {
            throw new ProtocolException("Expected VARINT or LENGTH_DELIMITED but was " + this.e);
        }
        int e = e();
        a(0);
        return e;
    }

    public long m() {
        int i = this.e;
        if (i != 0 && i != 2) {
            throw new ProtocolException("Expected VARINT or LENGTH_DELIMITED but was " + this.e);
        }
        long j = 0;
        for (int i2 = 0; i2 < 64; i2 += 7) {
            this.a.F(1L);
            this.b++;
            j |= (r4 & Byte.MAX_VALUE) << i2;
            if ((this.a.readByte() & 128) == 0) {
                a(0);
                return j;
            }
        }
        throw new ProtocolException("WireInput encountered a malformed varint");
    }

    public final void n(int i) {
        while (this.b < this.c && !this.a.m()) {
            int e = e();
            if (e == 0) {
                throw new ProtocolException("Unexpected tag 0");
            }
            int i2 = e >> 3;
            int i3 = e & 7;
            if (i3 == 0) {
                this.e = 0;
                m();
            } else if (i3 == 1) {
                this.e = 1;
                j();
            } else if (i3 == 2) {
                long e2 = e();
                this.b += e2;
                this.a.skip(e2);
            } else if (i3 == 3) {
                n(i2);
            } else if (i3 == 4) {
                if (i2 != i) {
                    throw new ProtocolException("Unexpected end group");
                }
                return;
            } else if (i3 == 5) {
                this.e = 5;
                i();
            } else {
                throw new ProtocolException("Unexpected field encoding: " + i3);
            }
        }
        throw new EOFException();
    }
}
