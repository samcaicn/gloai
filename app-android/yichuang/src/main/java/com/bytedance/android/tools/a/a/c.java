package com.bytedance.android.tools.a.a;

import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;

/* compiled from: ProtoReader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class c {
    private com.bytedance.android.tools.a.c a;
    private int d;
    private long b = 0;
    private long c = Long.MAX_VALUE;
    private int e = 2;
    private int f = -1;
    private long g = -1;

    public c() {
    }

    public c(com.bytedance.android.tools.a.c cVar) {
        this.a = cVar;
    }

    public c a(com.bytedance.android.tools.a.c cVar) {
        this.a = cVar;
        this.b = 0L;
        this.c = Long.MAX_VALUE;
        this.d = 0;
        this.e = 2;
        this.f = -1;
        this.g = -1L;
        return this;
    }

    public long a() throws IOException {
        if (this.e != 2) {
            throw new IllegalStateException("Unexpected call to beginMessage()");
        }
        int i = this.d + 1;
        this.d = i;
        if (i > 65) {
            throw new IOException("Wire recursion limit exceeded");
        }
        long j = this.g;
        this.g = -1L;
        this.e = 6;
        return j;
    }

    public int b() throws IOException {
        int i = this.e;
        if (i == 7) {
            this.e = 2;
            return this.f;
        }
        if (i != 6) {
            throw new IllegalStateException("Unexpected call to nextTag()");
        }
        while (this.b < this.c && !this.a.a()) {
            int i2 = i();
            if (i2 == 0) {
                throw new ProtocolException("Unexpected tag 0");
            }
            int i3 = i2 >> 3;
            this.f = i3;
            int i4 = i2 & 7;
            if (i4 == 0) {
                this.e = 0;
                return i3;
            }
            if (i4 == 1) {
                this.e = 1;
                return i3;
            }
            if (i4 == 2) {
                this.e = 2;
                int i5 = i();
                if (i5 < 0) {
                    throw new ProtocolException("Negative length: " + i5);
                }
                if (this.g != -1) {
                    throw new IllegalStateException();
                }
                long j = this.c;
                this.g = j;
                long j2 = this.b + i5;
                this.c = j2;
                if (j2 > j) {
                    throw new EOFException();
                }
                return this.f;
            }
            if (i4 != 3) {
                if (i4 == 4) {
                    throw new ProtocolException("Unexpected end group");
                }
                if (i4 == 5) {
                    this.e = 5;
                    return i3;
                }
                throw new ProtocolException("Unexpected field encoding: " + i4);
            }
            a(i3);
        }
        return -1;
    }

    private void a(int i) throws IOException {
        while (this.b < this.c && !this.a.a()) {
            int i2 = i();
            if (i2 == 0) {
                throw new ProtocolException("Unexpected tag 0");
            }
            int i3 = i2 >> 3;
            int i4 = i2 & 7;
            if (i4 == 0) {
                this.e = 0;
                f();
            } else if (i4 == 1) {
                this.e = 1;
                h();
            } else if (i4 == 2) {
                long i5 = i();
                this.b += i5;
                this.a.a(i5);
            } else if (i4 == 3) {
                a(i3);
            } else if (i4 == 4) {
                if (i3 != i) {
                    throw new ProtocolException("Unexpected end group");
                }
                return;
            } else if (i4 == 5) {
                this.e = 5;
                g();
            } else {
                throw new ProtocolException("Unexpected field encoding: " + i4);
            }
        }
        throw new EOFException();
    }

    public byte[] c() throws IOException {
        return this.a.b(j());
    }

    public String d() throws IOException {
        return this.a.c(j());
    }

    public int e() throws IOException {
        int i = this.e;
        if (i != 0 && i != 2) {
            throw new ProtocolException("Expected VARINT or LENGTH_DELIMITED but was " + this.e);
        }
        int i2 = i();
        b(0);
        return i2;
    }

    private int i() throws IOException {
        int i;
        this.b++;
        byte b = this.a.b();
        if (b >= 0) {
            return b;
        }
        int i2 = b & Byte.MAX_VALUE;
        this.b++;
        byte b2 = this.a.b();
        if (b2 >= 0) {
            i = b2 << 7;
        } else {
            i2 |= (b2 & Byte.MAX_VALUE) << 7;
            this.b++;
            byte b3 = this.a.b();
            if (b3 >= 0) {
                i = b3 << 14;
            } else {
                i2 |= (b3 & Byte.MAX_VALUE) << 14;
                this.b++;
                byte b4 = this.a.b();
                if (b4 < 0) {
                    int i3 = i2 | ((b4 & Byte.MAX_VALUE) << 21);
                    this.b++;
                    byte b5 = this.a.b();
                    int i4 = i3 | (b5 << 28);
                    if (b5 >= 0) {
                        return i4;
                    }
                    for (int i5 = 0; i5 < 5; i5++) {
                        this.b++;
                        if (this.a.b() >= 0) {
                            return i4;
                        }
                    }
                    throw new ProtocolException("Malformed VARINT");
                }
                i = b4 << 21;
            }
        }
        return i2 | i;
    }

    public long f() throws IOException {
        int i = this.e;
        if (i != 0 && i != 2) {
            throw new ProtocolException("Expected VARINT or LENGTH_DELIMITED but was " + this.e);
        }
        long j = 0;
        for (int i2 = 0; i2 < 64; i2 += 7) {
            this.b++;
            j |= (r4 & Byte.MAX_VALUE) << i2;
            if ((this.a.b() & 128) == 0) {
                b(0);
                return j;
            }
        }
        throw new ProtocolException("WireInput encountered a malformed varint");
    }

    public int g() throws IOException {
        int i = this.e;
        if (i != 5 && i != 2) {
            throw new ProtocolException("Expected FIXED32 or LENGTH_DELIMITED but was " + this.e);
        }
        this.b += 4;
        int c = this.a.c();
        b(5);
        return c;
    }

    public long h() throws IOException {
        int i = this.e;
        if (i != 1 && i != 2) {
            throw new ProtocolException("Expected FIXED64 or LENGTH_DELIMITED but was " + this.e);
        }
        this.b += 8;
        long d = this.a.d();
        b(1);
        return d;
    }

    private void b(int i) throws IOException {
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

    private long j() throws IOException {
        if (this.e != 2) {
            throw new ProtocolException("Expected LENGTH_DELIMITED but was " + this.e);
        }
        long j = this.c;
        long j2 = j - this.b;
        this.e = 6;
        this.b = j;
        this.c = this.g;
        this.g = -1L;
        return j2;
    }
}
