package com.bytedance.android.live.base.api;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.base.IService;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IFeedProvider extends IService {
    IBaseHorizontalLiveListViewWrapper getFollowListView(Context context, Bundle bundle, ILiveBorderAnimControllerWrapper iLiveBorderAnimControllerWrapper);
}
