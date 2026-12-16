package com.squareup.wire;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;

/* compiled from: ProtoReader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class e {
    private final g.e a;
    private long b;
    private long c;

    /* renamed from: d, reason: collision with root package name */
    private int f165d;

    /* renamed from: e, reason: collision with root package name */
    private int f166e;

    /* renamed from: f, reason: collision with root package name */
    private int f167f;

    /* renamed from: g, reason: collision with root package name */
    private long f168g;
    private a h;

    public e(g.e eVar) {
        g.e eVar2 = (g.e) ZeusTransformUtils.wrapperContextForParams(eVar, g.e.class, "com.byted.broadcast.lite");
        this.b = 0L;
        this.c = Long.MAX_VALUE;
        this.f166e = 2;
        this.f167f = -1;
        this.f168g = -1L;
        this.a = eVar2;
    }

    public long a() throws IOException {
        if (this.f166e != 2) {
            throw new IllegalStateException("Unexpected call to beginMessage()");
        }
        int i = this.f165d + 1;
        this.f165d = i;
        if (i > 65) {
            throw new IOException("Wire recursion limit exceeded");
        }
        long j = this.f168g;
        this.f168g = -1L;
        this.f166e = 6;
        return j;
    }

    public void a(long j) throws IOException {
        if (this.f166e != 6) {
            throw new IllegalStateException("Unexpected call to endMessage()");
        }
        int i = this.f165d - 1;
        this.f165d = i;
        if (i < 0 || this.f168g != -1) {
            throw new IllegalStateException("No corresponding call to beginMessage()");
        }
        if (this.b != this.c && i != 0) {
            throw new IOException("Expected to end at " + this.c + " but was " + this.b);
        }
        this.c = j;
    }

    public int b() throws IOException {
        int i = this.f166e;
        if (i == 7) {
            this.f166e = 2;
            return this.f167f;
        }
        if (i != 6) {
            throw new IllegalStateException("Unexpected call to nextTag()");
        }
        while (this.b < this.c && !this.a.g()) {
            int j = j();
            if (j == 0) {
                throw new ProtocolException("Unexpected tag 0");
            }
            int i2 = j >> 3;
            this.f167f = i2;
            int i3 = j & 7;
            if (i3 == 0) {
                this.h = a.VARINT;
                this.f166e = 0;
                return this.f167f;
            }
            if (i3 == 1) {
                this.h = a.FIXED64;
                this.f166e = 1;
                return this.f167f;
            }
            if (i3 == 2) {
                this.h = a.LENGTH_DELIMITED;
                this.f166e = 2;
                int j2 = j();
                if (j2 < 0) {
                    throw new ProtocolException("Negative length: " + j2);
                }
                if (this.f168g != -1) {
                    throw new IllegalStateException();
                }
                long j3 = this.c;
                this.f168g = j3;
                long j4 = this.b + j2;
                this.c = j4;
                if (j4 > j3) {
                    throw new EOFException();
                }
                return this.f167f;
            }
            if (i3 != 3) {
                if (i3 == 4) {
                    throw new ProtocolException("Unexpected end group");
                }
                if (i3 == 5) {
                    this.h = a.FIXED32;
                    this.f166e = 5;
                    return this.f167f;
                }
                throw new ProtocolException("Unexpected field encoding: " + i3);
            }
            a(i2);
        }
        return -1;
    }

    public a c() {
        return this.h;
    }

    private void a(int i) throws IOException {
        while (this.b < this.c && !this.a.g()) {
            int j = j();
            if (j == 0) {
                throw new ProtocolException("Unexpected tag 0");
            }
            int i2 = j >> 3;
            int i3 = j & 7;
            if (i3 == 0) {
                this.f166e = 0;
                g();
            } else if (i3 == 1) {
                this.f166e = 1;
                i();
            } else if (i3 == 2) {
                long j2 = j();
                this.b += j2;
                this.a.h(j2);
            } else if (i3 == 3) {
                a(i2);
            } else if (i3 == 4) {
                if (i2 != i) {
                    throw new ProtocolException("Unexpected end group");
                }
                return;
            } else if (i3 == 5) {
                this.f166e = 5;
                h();
            } else {
                throw new ProtocolException("Unexpected field encoding: " + i3);
            }
        }
        throw new EOFException();
    }

    public g.f d() throws IOException {
        return this.a.c(k());
    }

    public String e() throws IOException {
        return this.a.d(k());
    }

    public int f() throws IOException {
        int i = this.f166e;
        if (i != 0 && i != 2) {
            throw new ProtocolException("Expected VARINT or LENGTH_DELIMITED but was " + this.f166e);
        }
        int j = j();
        b(0);
        return j;
    }

    private int j() throws IOException {
        int i;
        this.b++;
        byte j = this.a.j();
        if (j >= 0) {
            return j;
        }
        int i2 = j & Byte.MAX_VALUE;
        this.b++;
        byte j2 = this.a.j();
        if (j2 >= 0) {
            i = j2 << 7;
        } else {
            i2 |= (j2 & Byte.MAX_VALUE) << 7;
            this.b++;
            byte j3 = this.a.j();
            if (j3 >= 0) {
                i = j3 << 14;
            } else {
                i2 |= (j3 & Byte.MAX_VALUE) << 14;
                this.b++;
                byte j4 = this.a.j();
                if (j4 < 0) {
                    int i3 = i2 | ((j4 & Byte.MAX_VALUE) << 21);
                    this.b++;
                    byte j5 = this.a.j();
                    int i4 = i3 | (j5 << 28);
                    if (j5 >= 0) {
                        return i4;
                    }
                    for (int i5 = 0; i5 < 5; i5++) {
                        this.b++;
                        if (this.a.j() >= 0) {
                            return i4;
                        }
                    }
                    throw new ProtocolException("Malformed VARINT");
                }
                i = j4 << 21;
            }
        }
        return i2 | i;
    }

    public long g() throws IOException {
        int i = this.f166e;
        if (i != 0 && i != 2) {
            throw new ProtocolException("Expected VARINT or LENGTH_DELIMITED but was " + this.f166e);
        }
        long j = 0;
        for (int i2 = 0; i2 < 64; i2 += 7) {
            this.b++;
            j |= (r4 & Byte.MAX_VALUE) << i2;
            if ((this.a.j() & 128) == 0) {
                b(0);
                return j;
            }
        }
        throw new ProtocolException("WireInput encountered a malformed varint");
    }

    public int h() throws IOException {
        int i = this.f166e;
        if (i != 5 && i != 2) {
            throw new ProtocolException("Expected FIXED32 or LENGTH_DELIMITED but was " + this.f166e);
        }
        this.a.a(4L);
        this.b += 4;
        int o = this.a.o();
        b(5);
        return o;
    }

    public long i() throws IOException {
        int i = this.f166e;
        if (i != 1 && i != 2) {
            throw new ProtocolException("Expected FIXED64 or LENGTH_DELIMITED but was " + this.f166e);
        }
        this.a.a(8L);
        this.b += 8;
        long p = this.a.p();
        b(1);
        return p;
    }

    private void b(int i) throws IOException {
        if (this.f166e == i) {
            this.f166e = 6;
            return;
        }
        long j = this.b;
        long j2 = this.c;
        if (j > j2) {
            throw new IOException("Expected to end at " + this.c + " but was " + this.b);
        }
        if (j == j2) {
            this.c = this.f168g;
            this.f168g = -1L;
            this.f166e = 6;
            return;
        }
        this.f166e = 7;
    }

    private long k() throws IOException {
        if (this.f166e != 2) {
            throw new ProtocolException("Expected LENGTH_DELIMITED but was " + this.f166e);
        }
        long j = this.c - this.b;
        this.a.a(j);
        this.f166e = 6;
        this.b = this.c;
        this.c = this.f168g;
        this.f168g = -1L;
        return j;
    }
}
