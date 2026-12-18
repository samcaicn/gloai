package glide.r_.a.p;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;

/* compiled from: CustomizeCountDownTimer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public final long f80558a;

    /* renamed from: b, reason: collision with root package name */
    public final long f80559b;

    /* renamed from: c, reason: collision with root package name */
    public long f80560c;

    /* renamed from: d, reason: collision with root package name */
    public long f80561d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f80562e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f80563f = false;

    /* renamed from: g, reason: collision with root package name */
    public Handler f80564g = new a();

    /* compiled from: CustomizeCountDownTimer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            long j2;
            synchronized (i.this) {
                if (i.this.f80562e) {
                    return;
                }
                long elapsedRealtime = i.this.f80560c - SystemClock.elapsedRealtime();
                long j3 = 0;
                if (elapsedRealtime <= 0) {
                    i.this.g();
                } else {
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    i.this.h(elapsedRealtime);
                    long elapsedRealtime3 = SystemClock.elapsedRealtime() - elapsedRealtime2;
                    if (elapsedRealtime < i.this.f80559b) {
                        j2 = elapsedRealtime - elapsedRealtime3;
                        if (j2 < 0) {
                            sendMessageDelayed(obtainMessage(1), j3);
                        }
                    } else {
                        j2 = i.this.f80559b - elapsedRealtime3;
                        while (j2 < 0) {
                            j2 += i.this.f80559b;
                        }
                    }
                    j3 = j2;
                    sendMessageDelayed(obtainMessage(1), j3);
                }
            }
        }
    }

    public i(long j2, long j3) {
        this.f80558a = j2;
        this.f80559b = j3;
    }

    public final synchronized void d() {
        this.f80562e = true;
        this.f80564g.removeMessages(1);
    }

    public boolean e() {
        return this.f80562e;
    }

    public boolean f() {
        return this.f80563f;
    }

    public abstract void g();

    public abstract void h(long j2);

    public final synchronized void i() {
        this.f80563f = false;
        if (this.f80561d <= 0) {
            g();
            return;
        }
        this.f80560c = SystemClock.elapsedRealtime() + this.f80561d;
        Handler handler = this.f80564g;
        handler.sendMessage(handler.obtainMessage(1));
    }

    public final synchronized i j() {
        this.f80562e = false;
        if (this.f80558a <= 0) {
            g();
            return this;
        }
        this.f80560c = SystemClock.elapsedRealtime() + this.f80558a;
        Handler handler = this.f80564g;
        handler.sendMessage(handler.obtainMessage(1));
        return this;
    }

    public final synchronized void k() {
        this.f80563f = true;
        this.f80561d = this.f80560c - SystemClock.elapsedRealtime();
        this.f80564g.removeMessages(1);
    }
}
