package glide.d_.b.s;

import android.os.Handler;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class a implements Runnable {
    public Handler a;
    public final long b;

    /* renamed from: c, reason: collision with root package name */
    public final long f937c;

    public a(Handler handler, long j, long j2) {
        this.a = handler;
        this.b = j;
        this.f937c = j2;
    }

    public void a() {
        long c2 = c();
        Handler handler = this.a;
        if (c2 > 0) {
            handler.postDelayed(this, c());
        } else {
            handler.post(this);
        }
    }

    public void b(long j) {
        if (j > 0) {
            this.a.postDelayed(this, j);
        } else {
            this.a.post(this);
        }
    }

    public long c() {
        return this.b;
    }

    public long d() {
        return this.f937c;
    }
}
