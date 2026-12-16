package f.a.c;

import android.media.AudioRecord;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class g6 {
    public volatile long b;

    /* renamed from: e, reason: collision with root package name */
    public AudioRecord f450e;
    public h2 h;
    public byte[] i;
    public int l;
    public volatile long a = 0;

    /* renamed from: c, reason: collision with root package name */
    public AtomicBoolean f448c = new AtomicBoolean(false);

    /* renamed from: d, reason: collision with root package name */
    public LinkedBlockingQueue<s6> f449d = new LinkedBlockingQueue<>();

    /* renamed from: f, reason: collision with root package name */
    public i6 f451f = null;
    public h6 g = null;
    public h5 j = null;
    public byte[] k = new byte[4096];

    public g6(h2 h2Var, int i) {
        this.h = null;
        this.h = h2Var;
        this.l = i;
    }

    public static /* synthetic */ void b(byte[] bArr, byte[] bArr2, int i) {
        for (int i2 = 0; i2 < i / 2; i2++) {
            int i3 = i2 << 2;
            int i4 = i2 << 1;
            bArr[i3] = bArr2[i4];
            int i5 = i4 + 1;
            bArr[i3 + 1] = bArr2[i5];
            bArr[i3 + 2] = bArr2[i4];
            bArr[i3 + 3] = bArr2[i5];
        }
    }

    public final void a() {
        if (this.f448c.get()) {
            this.f448c.set(false);
            try {
                this.f451f.join();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            this.f451f = null;
        }
        h6 h6Var = this.g;
        if (h6Var != null) {
            try {
                h6Var.join();
            } catch (InterruptedException e3) {
                s.e("e:", e3);
            }
            this.g = null;
        }
        h5 h5Var = this.j;
        if (h5Var != null) {
            h5Var.a();
            this.j = null;
        }
    }

    public final void c() {
        a();
    }
}
