package f.a.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class h5 {
    public int a = 0;
    public int b = 0;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f461c = new byte[5242880];

    /* renamed from: d, reason: collision with root package name */
    public int f462d = 0;

    /* renamed from: e, reason: collision with root package name */
    public Object f463e = new Object();

    public final synchronized void a() {
        synchronized (this.f463e) {
            this.b = 0;
            this.a = 0;
            this.f462d = 0;
        }
    }

    public final boolean b(int i) {
        boolean z;
        synchronized (this.f463e) {
            z = 5242880 - this.f462d < i;
        }
        return z;
    }

    public final synchronized boolean c(byte[] bArr) {
        if (e(bArr.length)) {
            return false;
        }
        synchronized (this.f463e) {
            int i = this.a;
            if (bArr.length + i > 5242880) {
                if (i != 5242880) {
                    System.arraycopy(this.f461c, i, bArr, 0, 5242880 - i);
                }
                byte[] bArr2 = this.f461c;
                int i2 = this.a;
                System.arraycopy(bArr2, 0, bArr, 5242880 - i2, bArr.length - (5242880 - i2));
                this.a = bArr.length - (5242880 - this.a);
            } else {
                System.arraycopy(this.f461c, i, bArr, 0, bArr.length);
                this.a += bArr.length;
            }
            this.f462d -= bArr.length;
        }
        return true;
    }

    public final synchronized boolean d(byte[] bArr, int i) {
        if (b(i)) {
            return false;
        }
        synchronized (this.f463e) {
            int i2 = this.b;
            if (5242880 - i2 < i) {
                System.arraycopy(bArr, 0, this.f461c, i2, 5242880 - i2);
                int i3 = this.b;
                System.arraycopy(bArr, 5242880 - i3, this.f461c, 0, i - (5242880 - i3));
                this.b = i - (5242880 - this.b);
            } else {
                System.arraycopy(bArr, 0, this.f461c, i2, i);
                this.b += i;
            }
            this.f462d += i;
        }
        return true;
    }

    public final boolean e(int i) {
        boolean z;
        synchronized (this.f463e) {
            z = this.f462d < i;
        }
        return z;
    }
}
