package com.bytedance.android.livesdk.feed.openui;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.base.api.IBaseHorizontalLiveListViewWrapper;
import com.bytedance.android.live.base.api.IFeedProvider;
import com.bytedance.android.live.base.api.ILiveBorderAnimControllerWrapper;
import com.bytedance.android.livesdk.feed.openui.view.LiveOuterFollowListView;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class FeedProviderService implements IFeedProvider {
    public FeedProviderService() {
        com.bytedance.android.live.m.e.a((Class<FeedProviderService>) IFeedProvider.class, this);
    }

    public IBaseHorizontalLiveListViewWrapper getFollowListView(Context context, Bundle bundle, ILiveBorderAnimControllerWrapper iLiveBorderAnimControllerWrapper) {
        return new LiveOuterFollowListView((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), bundle, (ILiveBorderAnimControllerWrapper) ZeusTransformUtils.wrapperContextForParams(iLiveBorderAnimControllerWrapper, ILiveBorderAnimControllerWrapper.class, "com.byted.broadcast.lite"));
    }
}
