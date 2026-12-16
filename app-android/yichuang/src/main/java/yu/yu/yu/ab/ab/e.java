package yu.yu.yu.ab.ab;

import android.content.Intent;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import yu.yu.yu.a;
import yu.yu.yu.ab.yu.f;
import yu.yu.yu.ab.yu.g;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public class e extends a.AbstractBinderC0003a {
    public volatile String a;
    public volatile yu.yu.yu.ab.yu.c b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final AtomicInteger g = new AtomicInteger(0);
    public final yu.yu.yu.ab.yu.d h = new a();
    public final Map<String, CountDownLatch> i = new ConcurrentHashMap();
    public final Map<String, yu.yu.yu.b> j = new ConcurrentHashMap();
    public final ExecutorService k = Executors.newFixedThreadPool(4);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
    public class a implements yu.yu.yu.ab.yu.d {
        public a() {
        }
    }

    public e(Intent intent) {
        yu.yu.yu.ab.d.a("new ReportServiceStub");
        this.c = intent.getStringExtra("pid");
        this.d = intent.getStringExtra("ps");
        this.e = intent.getStringExtra("did");
        this.f = intent.getStringExtra("appver");
        yu.yu.yu.ab.Hx.a.a().a(new Runnable() { // from class: yu.yu.yu.ab.ab.-$$Lambda$e$12QLRNZX5X-QFbjTtF4k4a5wQQM
            @Override // java.lang.Runnable
            public final void run() {
                e.this.a();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a() {
        g.a(this.c, this.d, this.e, this.f, this.h);
    }

    @Override // yu.yu.yu.a
    public int a(String str, yu.yu.yu.b bVar) {
        if (this.b == null) {
            return 3;
        }
        String format = String.format(Locale.ROOT, "$iot/%s/user/report/%d/%s", this.a, Integer.valueOf(this.g.incrementAndGet()), this.c);
        try {
            yu.yu.yu.ab.d.c("begin report publish=%d", Integer.valueOf(str.length()));
            a(format, str, bVar);
            return 6;
        } catch (Exception e) {
            yu.yu.yu.ab.d.a(6, e.toString());
            this.j.remove(format);
            this.i.remove(format);
            return 1;
        }
    }

    public final void a(final String str, String str2, final yu.yu.yu.b bVar) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.i.put(str, countDownLatch);
        this.j.put(str, bVar);
        this.k.execute(new Runnable() { // from class: yu.yu.yu.ab.ab.-$$Lambda$e$xzdGsXz3vekE1MYNKsnSXubNDuY
            @Override // java.lang.Runnable
            public final void run() {
                e.this.a(countDownLatch, bVar, str);
            }
        });
        ((f) this.b).b.publish(str, str2.getBytes(), 1, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(CountDownLatch countDownLatch, yu.yu.yu.b bVar, String str) {
        try {
            try {
                countDownLatch.await(20L, TimeUnit.SECONDS);
                if (countDownLatch.getCount() > 0) {
                    bVar.a(2);
                }
                this.j.remove(str);
                this.i.remove(str);
                yu.yu.yu.ab.d.c("cb=%d,latch=%d", Integer.valueOf(this.j.size()), Integer.valueOf(this.i.size()));
            } catch (Exception e) {
                e.printStackTrace();
                yu.yu.yu.ab.d.c("cb=%d,latch=%d", Integer.valueOf(this.j.size()), Integer.valueOf(this.i.size()));
            }
        } catch (Throwable th) {
            yu.yu.yu.ab.d.c("cb=%d,latch=%d", Integer.valueOf(this.j.size()), Integer.valueOf(this.i.size()));
            throw th;
        }
    }
}
