package com.bytedance.android.livesdk.feed.tab.b;

import android.content.Context;
import com.bytedance.android.livesdk.feed.context.LiveFeedContext;
import com.bytedance.android.livesdk.feed.n;
import com.bytedance.android.livesdk.feed.tab.api.FeedTabApi;
import com.bytedance.android.livesdk.feed.tab.config.FeedLocalDataConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: FeedTabRepository.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c extends a {
    private static c a;

    private c(d dVar, e eVar) {
        super((d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite"), (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite"));
    }

    public static c a() {
        if (a == null) {
            a = new c(new f(new FeedLocalDataConfig(), new com.bytedance.android.livesdk.feed.tab.config.d(), (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveFeedContext.appContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), new n()), new g((FeedTabApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(FeedTabApi.class), FeedTabApi.class, "com.byted.broadcast.lite")));
        }
        return a;
    }
}
