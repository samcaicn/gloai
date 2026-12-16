package com.bytedance.android.tools.pbadapter.a;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.tools.pbadapter.a.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;

/* compiled from: ProtoReader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class g {
    private d.b a;
    private int d;
    private long b = 0;
    private long c = Long.MAX_VALUE;
    private int e = 2;
    private int f = -1;
    private long g = -1;
    private int h = -1;

    public g a(d.b bVar) {
        this.a = (d.b) ZeusTransformUtils.wrapperContextForParams(bVar, d.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = 0L;
        this.c = Long.MAX_VALUE;
        this.d = 0;
        this.e = 2;
        this.f = -1;
        this.g = -1L;
        this.h = -1;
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

    public void a(long j) throws IOException {
        if (this.e != 6) {
            throw new IllegalStateException("Unexpected call to endMessage()");
        }
        int i = this.d - 1;
        this.d = i;
        if (i < 0 || this.g != -1) {
            throw new IllegalStateException("No corresponding call to beginMessage()");
        }
        if (this.b != this.c && i != 0) {
            throw new IOException("Expected to end at " + this.c + " but was " + this.b);
        }
        this.c = j;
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
        while (this.b < this.c && this.a.a()) {
            int j = j();
            if (j == 0) {
                throw new ProtocolException("Unexpected tag 0");
            }
            int i2 = j >> 3;
            this.f = i2;
            int i3 = j & 7;
            if (i3 == 0) {
                this.h = 0;
                this.e = 0;
                return i2;
            }
            if (i3 == 1) {
                this.h = 1;
                this.e = 1;
                return i2;
            }
            if (i3 == 2) {
                this.h = 2;
                this.e = 2;
                int j2 = j();
                if (j2 < 0) {
                    throw new ProtocolException("Negative length: " + j2);
                }
                if (this.g != -1) {
                    throw new IllegalStateException();
                }
                long j3 = this.c;
                this.g = j3;
                long j4 = this.b + j2;
                this.c = j4;
                if (j4 > j3) {
                    throw new EOFException();
                }
                return this.f;
            }
            if (i3 != 3) {
                if (i3 == 4) {
                    throw new ProtocolException("Unexpected end group");
                }
                if (i3 == 5) {
                    this.h = 5;
                    this.e = 5;
                    return i2;
                }
                throw new ProtocolException("Unexpected field encoding: " + i3);
            }
            a(i2);
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c() {
        return this.h;
    }

    private void a(int i) throws IOException {
        while (this.b < this.c && this.a.a()) {
            int j = j();
            if (j == 0) {
                throw new ProtocolException("Unexpected tag 0");
            }
            int i2 = j >> 3;
            int i3 = j & 7;
            if (i3 == 0) {
                this.e = 0;
                g();
            } else if (i3 == 1) {
                this.e = 1;
                i();
            } else if (i3 == 2) {
                long j2 = j();
                this.b += j2;
                this.a.a(j2);
            } else if (i3 == 3) {
                a(i2);
            } else if (i3 == 4) {
                if (i2 != i) {
                    throw new ProtocolException("Unexpected end group");
                }
                return;
            } else if (i3 == 5) {
                this.e = 5;
                h();
            } else {
                throw new ProtocolException("Unexpected field encoding: " + i3);
            }
        }
        throw new EOFException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte[] d() throws IOException {
        return this.a.b(k());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String e() throws IOException {
        return this.a.c(k());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int f() throws IOException {
        int i = this.e;
        if (i != 0 && i != 2) {
            throw new ProtocolException("Expected VARINT or LENGTH_DELIMITED but was " + this.e);
        }
        int j = j();
        b(0);
        return j;
    }

    private int j() throws IOException {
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

    /* JADX INFO: Access modifiers changed from: package-private */
    public long g() throws IOException {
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

    /* JADX INFO: Access modifiers changed from: package-private */
    public int h() throws IOException {
        int i = this.e;
        if (i != 5 && i != 2) {
            throw new ProtocolException("Expected FIXED32 or LENGTH_DELIMITED but was " + this.e);
        }
        this.b += 4;
        int c = this.a.c();
        b(5);
        return c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long i() throws IOException {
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

    private long k() throws IOException {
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
