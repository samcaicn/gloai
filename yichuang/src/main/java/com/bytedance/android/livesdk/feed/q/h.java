package com.bytedance.android.livesdk.feed.q;

import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.rxutils.n;
import com.bytedance.android.livesdk.feed.setting.LiveFeedSettings;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;

/* compiled from: TimeOutRefreshViewModel.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class h extends n {
    private boolean a;
    private PublishSubject<Object> b = PublishSubject.create();
    private long c = Long.MAX_VALUE;

    public void a() {
        this.a = true;
    }

    public void b() {
        if (this.c == Long.MAX_VALUE) {
            this.c = System.currentTimeMillis();
        }
    }

    public void c() {
        if (!this.a && this.c != Long.MAX_VALUE && System.currentTimeMillis() - this.c > e()) {
            this.b.onNext(j.a);
        }
        this.c = Long.MAX_VALUE;
        this.a = false;
    }

    public Observable<Object> d() {
        return this.b;
    }

    public long e() {
        return ((Integer) ZeusTransformUtils.preCheckCast(LiveFeedSettings.MAIN_REFRESH_TIME_OUT.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
    }
}
