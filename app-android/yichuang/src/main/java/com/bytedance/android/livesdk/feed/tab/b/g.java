package com.bytedance.android.livesdk.feed.tab.b;

import com.bytedance.android.livesdk.feed.tab.api.FeedTabApi;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;

/* compiled from: RemoteFeedTabDataSource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class g implements e {
    private FeedTabApi a;

    public g(FeedTabApi feedTabApi) {
        this.a = (FeedTabApi) ZeusTransformUtils.wrapperContextForParams(feedTabApi, FeedTabApi.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.feed.tab.b.e
    public Observable<com.bytedance.android.live.network.response.a<com.bytedance.android.livesdk.feed.k.f, com.bytedance.android.livesdk.feed.k.g>> a() {
        return this.a.queryTab(0).subscribeOn(Schedulers.io());
    }
}
