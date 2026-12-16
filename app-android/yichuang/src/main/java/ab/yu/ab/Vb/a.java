package ab.yu.ab.Vb;

import android.text.TextUtils;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public class a implements ab.yu.ab.Hx.b {
    private volatile ab.yu.ab.Hx.f a;
    private volatile RandomAccessFile b;
    private final int c;
    private String d;
    private final ab.yu.ab.Hx.g e;
    private int f = -1;
    private volatile int g = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ab.yu.ab.Vb.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
    public static class C0000a extends Exception {
        C0000a(String str) {
            super(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(int i, ab.yu.ab.Hx.g gVar) {
        this.c = i;
        this.e = gVar;
    }

    private void c() {
        if (this.a != null) {
            this.e.b(this.a);
            ab.yu.ab.yu.b.c("thread[%d] block[%d] interrupted", Integer.valueOf(this.c), Integer.valueOf(this.a.o()));
        }
        this.e.p().a(this.c, this.g == -1);
    }

    private int d() {
        boolean z;
        boolean a;
        this.d = "";
        this.a = this.e.l();
        if (this.a == null) {
            ab.yu.ab.yu.b.b("thread[%d] no more blocks.", Integer.valueOf(this.c));
            return 0;
        }
        int a2 = this.a.a();
        int c = this.a.c();
        long e = this.a.e();
        boolean z2 = a2 == this.a.b();
        ab.yu.ab.yu.b.b("thread[%d] block[%d] start work:(from=%d,to=%d,len=%d,writePos=%d)", Integer.valueOf(this.c), Integer.valueOf(this.a.o()), Integer.valueOf(a2), Integer.valueOf(c), Integer.valueOf((c - a2) + 1), Long.valueOf(e));
        if (a2 >= c && c != 0) {
            ab.yu.ab.yu.b.b("thread[%d] block[%d] already finished.", Integer.valueOf(this.c), Integer.valueOf(this.a.o()));
            return d();
        }
        String str = "";
        try {
            try {
                try {
                    this.b = new RandomAccessFile(this.a.k(), "rws");
                    this.b.seek(e);
                    String h = this.e.h();
                    int a3 = this.e.a();
                    int b = this.e.b();
                    c cVar = new c(this.c, this.a, this.b, z2);
                    int h2 = this.a.h();
                    int i = h2 > 0 ? c - h2 : c;
                    a(cVar, h, a3, b, a2, i, z2);
                    a(cVar, h2, h, a3, b, i + 1, c);
                    a = cVar.a();
                    this.e.a(this.a);
                } finally {
                }
            } catch (C0000a e2) {
                str = e2.toString();
                try {
                    if (this.b != null) {
                        this.b.close();
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                    ab.yu.ab.yu.b.d(e3.toString());
                }
                z = true;
            }
        } catch (Exception e4) {
            str = e4.toString();
            e4.printStackTrace();
            try {
                if (this.b != null) {
                    this.b.close();
                }
            } catch (Exception e5) {
                e5.printStackTrace();
                ab.yu.ab.yu.b.d(e5.toString());
            }
        }
        if (a) {
            try {
                if (this.b != null) {
                    this.b.close();
                }
            } catch (Exception e6) {
                e6.printStackTrace();
                ab.yu.ab.yu.b.d(e6.toString());
            }
            z = false;
            if (z) {
                ab.yu.ab.yu.b.c("interrupted:%s", str);
                return 1;
            }
            if (TextUtils.isEmpty(str)) {
                ab.yu.ab.yu.b.b("thread[%d] block[%d] has done.", Integer.valueOf(this.c), Integer.valueOf(this.a.o()));
                return d();
            }
            ab.yu.ab.yu.b.d("thread[%d] block[%d] error:%s", Integer.valueOf(this.c), Integer.valueOf(this.a.o()), str);
            this.d = str;
            return 2;
        }
        throw new Exception("block sha256 is not equal");
    }

    private void e() {
        long o = this.e.o();
        if (o > 0) {
            Thread.sleep(o);
        }
    }

    @Override // ab.yu.ab.Hx.b
    public int a() {
        return this.c;
    }

    @Override // ab.yu.ab.Hx.b
    public boolean b() {
        return this.f >= 0;
    }

    @Override // java.lang.Runnable
    public void run() {
        ab.yu.ab.yu.b.a("thread[%d] start", Integer.valueOf(this.c));
        if (this.g == 0) {
            this.f = -2;
            this.f = d();
            int i = this.f;
            if (i != 0) {
                if (i == 1) {
                    c();
                } else if (i != 2) {
                    ab.yu.ab.yu.b.e("unexpected condition");
                } else {
                    a(this.d);
                }
            } else {
                a("");
            }
        }
        ab.yu.ab.yu.b.a("thread[%d] end, state=[%d]", Integer.valueOf(this.c), Integer.valueOf(this.f));
    }

    @Override // ab.yu.ab.Hx.b
    public void a(boolean z) {
        int i;
        if (z && this.g != 0) {
            ab.yu.ab.yu.b.e("shutdown repeat!");
            return;
        }
        if (!z) {
            i = 1;
        } else {
            i = -1;
        }
        this.g = i;
        if (this.f == -1) {
            c();
        }
    }

    private void a(String str) {
        this.e.p().a(this.c, str);
    }

    private ab.yu.ab.yu.a a(String str, int i, int i2, int i3, int i4) {
        ab.yu.ab.yu.a a = ab.yu.ab.yu.a.a(str);
        a.a("Range", String.format(Locale.getDefault(), "bytes=%d-%d", Integer.valueOf(i3), Integer.valueOf(i4)));
        String k = this.e.k();
        if (!TextUtils.isEmpty(k)) {
            a.a("sdk_ver", k);
        }
        a.b(i2);
        a.a(i);
        int a2 = a.a(3, "GET");
        if (a2 == 206 || a2 == 200) {
            return a;
        }
        throw new Exception("http code:" + a2);
    }

    private void a(c cVar, int i, String str, int i2, int i3, int i4, int i5) {
        Throwable th;
        if (i <= 0) {
            return;
        }
        byte[] r = this.a.r();
        if (r != null && r.length > 0) {
            return;
        }
        if (this.g == 0) {
            ab.yu.ab.yu.b.b("thread[%d] block[%d] read padding:%d", Integer.valueOf(this.c), Integer.valueOf(this.a.o()), Integer.valueOf(i));
            ab.yu.ab.yu.a aVar = null;
            try {
                ab.yu.ab.yu.a a = a(str, i2, i3, i4, i5);
                try {
                    byte[] bArr = new byte[i];
                    int read = a.b().read(bArr);
                    if (read == i) {
                        this.a.b(bArr);
                        cVar.a(null, 0, read, 0);
                        if (a != null) {
                            a.a();
                            return;
                        }
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("read padding len error:except=");
                    sb.append(i);
                    sb.append(",real=");
                    sb.append(read);
                    throw new Exception(sb.toString());
                } catch (Throwable th2) {
                    th = th2;
                    aVar = a;
                    if (aVar == null) {
                        throw th;
                    }
                    aVar.a();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            throw new C0000a("thread[" + this.c + "] interrupted:" + this.g);
        }
    }

    private void a(c cVar, String str, int i, int i2, int i3, int i4, boolean z) {
        ab.yu.ab.yu.a aVar;
        int read;
        try {
            aVar = a(str, i, i2, i3, i4);
            try {
                InputStream b = aVar.b();
                byte[] bArr = new byte[10240];
                boolean z2 = this.a.g() && z;
                while (this.g == 0 && (read = b.read(bArr)) > 0) {
                    if (z2) {
                        ab.yu.ab.yu.b.b("thread[%d] block[%d] read iv", Integer.valueOf(this.c), Integer.valueOf(this.a.o()));
                        byte[] bArr2 = new byte[16];
                        System.arraycopy(bArr, 0, bArr2, 0, 16);
                        this.a.a(bArr2);
                        cVar.a(bArr, 16, read, read - 16);
                        z2 = false;
                    } else {
                        cVar.a(bArr, 0, read, read);
                    }
                    this.e.p().a(read, this.a);
                    e();
                }
                if (this.g == 0) {
                    if (aVar != null) {
                        aVar.a();
                    }
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append("thread[");
                    sb.append(this.c);
                    sb.append("] interrupted:");
                    sb.append(this.g);
                    throw new C0000a(sb.toString());
                }
            } catch (Throwable th) {
                th = th;
                if (aVar != null) {
                    aVar.a();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            aVar = null;
        }
    }
}
