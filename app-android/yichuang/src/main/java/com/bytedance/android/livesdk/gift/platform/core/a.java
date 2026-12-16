package com.bytedance.android.livesdk.gift.platform.core;

import com.bytedance.android.live.core.resources.AssetsModel;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.io.File;

/* compiled from: AssetsDownloadMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    private long a;
    private long b;
    private int c;
    private int d;
    private int e;

    public void a() {
        this.a = System.currentTimeMillis();
    }

    public void a(int i) {
        this.d = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(long j, SingleEmitter singleEmitter) throws Exception {
        b(j);
    }

    public void a(final long j) {
        Single.create(new SingleOnSubscribe() { // from class: com.bytedance.android.livesdk.gift.platform.core.-$$Lambda$a$J7pIGNmqgemsPvhYfXWdH389FjU
            public final void subscribe(SingleEmitter singleEmitter) {
                a.this.a(j, singleEmitter);
            }
        }).subscribeOn(Schedulers.io()).subscribe(new com.bytedance.android.livesdk.user.g());
    }

    private void b(long j) {
        com.ss.ugc.live.a.a.c a;
        synchronized (this) {
            AssetsModel c = com.bytedance.android.livesdk.gift.platform.business.effect.assets.d.a("effects").c((int) j);
            if (c != null && (a = com.bytedance.android.livesdk.gift.platform.business.effect.c.c.a(c)) != null) {
                File file = new File(com.ss.ugc.live.a.a.f.a().c().a(a));
                if (file.exists()) {
                    this.b += a(file) / 1024;
                    this.c++;
                }
            }
            c();
        }
    }

    private long a(File file) {
        if (file.isFile()) {
            return file.length();
        }
        File[] listFiles = file.listFiles();
        long j = 0;
        if (listFiles != null) {
            for (File file2 : listFiles) {
                j += a(file2);
            }
        }
        return j;
    }

    public void b() {
        synchronized (this) {
            c();
        }
    }

    private void c() {
        int i = this.e + 1;
        this.e = i;
        if (i != this.d || this.c <= 0) {
            return;
        }
        long currentTimeMillis = (System.currentTimeMillis() - this.a) / 1000;
        int i2 = this.c;
        long j = this.b;
        float f = (float) currentTimeMillis;
        h.a(i2, j, currentTimeMillis, ((float) j) / f, f / i2);
    }
}
