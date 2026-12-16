package com.bytedance.android.livesdk.feed.drawercategory.vm;

import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.rxutils.n;
import com.bytedance.android.livesdk.feed.setting.LiveFeedSettings;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;

/* compiled from: LiveDrawerTimeOutRefreshViewModel.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends n {
    private boolean a;
    private PublishSubject<Object> b = PublishSubject.create();
    private long c = Long.MAX_VALUE;

    public void a() {
        if (this.c == Long.MAX_VALUE) {
            this.c = System.currentTimeMillis();
        }
    }

    public void b() {
        if (!this.a && this.c != Long.MAX_VALUE && System.currentTimeMillis() - this.c > d()) {
            this.b.onNext(j.a);
        }
        this.c = Long.MAX_VALUE;
        this.a = false;
    }

    public Observable<Object> c() {
        return this.b;
    }

    public long d() {
        return ((Integer) ZeusTransformUtils.preCheckCast(LiveFeedSettings.DRAWER_REFRESH_TIME_OUT.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() * 1000;
    }
}
