package com.bytedance.android.livesdk.feed.api;

import android.content.Context;
import com.bytedance.android.livesdk.feed.context.LiveFeedContext;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: InnerLiveSDKProxy.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d implements com.bytedance.android.live.core.a {
    public Context getContext() {
        return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveFeedContext.hostService().appContext().context(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
    }
}
