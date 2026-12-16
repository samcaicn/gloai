package org.apache.a.a.a;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.net.DatagramPacket;
import java.util.Arrays;

/* compiled from: NtpV3Impl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b implements c {
    private final byte[] a = new byte[48];
    private volatile DatagramPacket b;

    public static final int a(byte b) {
        return b & 255;
    }

    public static final long b(byte b) {
        return b & 255;
    }

    @Override // org.apache.a.a.a.c
    public String getType() {
        return "NTP";
    }

    public int a() {
        return (a(this.a[0]) >> 0) & 7;
    }

    @Override // org.apache.a.a.a.c
    public void a(int i) {
        byte[] bArr = this.a;
        bArr[0] = (byte) ((i & 7) | (bArr[0] & 248));
    }

    public int b() {
        return this.a[2];
    }

    public int c() {
        return this.a[3];
    }

    public int d() {
        return (a(this.a[0]) >> 3) & 7;
    }

    @Override // org.apache.a.a.a.c
    public void b(int i) {
        byte[] bArr = this.a;
        bArr[0] = (byte) (((i & 7) << 3) | (bArr[0] & 199));
    }

    public int e() {
        return a(this.a[1]);
    }

    public int f() {
        return c(4);
    }

    public int g() {
        return c(8);
    }

    public double h() {
        return g() / 65.536d;
    }

    public int i() {
        return c(12);
    }

    public String j() {
        int d2 = d();
        int e2 = e();
        if (d2 == 3 || d2 == 4) {
            if (e2 == 0 || e2 == 1) {
                return p();
            }
            if (d2 == 4) {
                return q();
            }
        }
        if (e2 >= 2) {
            return o();
        }
        return q();
    }

    private String o() {
        return a(this.a[12]) + "." + a(this.a[13]) + "." + a(this.a[14]) + "." + a(this.a[15]);
    }

    private String p() {
        char c;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i <= 3 && (c = (char) this.a[i + 12]) != 0; i++) {
            sb.append(c);
        }
        return sb.toString();
    }

    private String q() {
        return Integer.toHexString(i());
    }

    @Override // org.apache.a.a.a.c
    public e k() {
        return d(40);
    }

    @Override // org.apache.a.a.a.c
    public void a(e eVar) {
        a(40, eVar);
    }

    @Override // org.apache.a.a.a.c
    public e l() {
        return d(24);
    }

    @Override // org.apache.a.a.a.c
    public e m() {
        return d(32);
    }

    private int c(int i) {
        return a(this.a[i + 3]) | (a(this.a[i]) << 24) | (a(this.a[i + 1]) << 16) | (a(this.a[i + 2]) << 8);
    }

    private e d(int i) {
        return new e(e(i));
    }

    private long e(int i) {
        return (b(this.a[i]) << 56) | (b(this.a[i + 1]) << 48) | (b(this.a[i + 2]) << 40) | (b(this.a[i + 3]) << 32) | (b(this.a[i + 4]) << 24) | (b(this.a[i + 5]) << 16) | (b(this.a[i + 6]) << 8) | b(this.a[i + 7]);
    }

    private void a(int i, e eVar) {
        long a = eVar == null ? 0L : eVar.a();
        for (int i2 = 7; i2 >= 0; i2--) {
            this.a[i + i2] = (byte) (255 & a);
            a >>>= 8;
        }
    }

    @Override // org.apache.a.a.a.c
    public synchronized DatagramPacket n() {
        if (this.b == null) {
            byte[] bArr = this.a;
            this.b = new DatagramPacket(bArr, bArr.length);
            this.b.setPort(123);
        }
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.a, ((b) ZeusTransformUtils.preCheckCast(obj, b.class, "com.byted.broadcast.lite")).a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public String toString() {
        return "[version:" + d() + ", mode:" + a() + ", poll:" + b() + ", precision:" + c() + ", delay:" + f() + ", dispersion(ms):" + h() + ", id:" + j() + ", xmitTime:" + k().e() + " ]";
    }
}
