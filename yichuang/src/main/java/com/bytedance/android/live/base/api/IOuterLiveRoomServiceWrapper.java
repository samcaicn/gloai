package com.bytedance.android.live.base.api;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.base.api.callback_.CallbackWrapper;
import com.bytedance.android.live.base.api.outer.ILiveProviderWrapper;
import com.bytedance.android.live.base.api.outer.data.OpenUserInfoWrapper;
import com.bytedance.android.live.base.api.push.ILivePushWrapper;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IOuterLiveRoomServiceWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.live.base.api.IOuterLiveRoomService";

    void addEventListener(IEventListenerWrapper iEventListenerWrapper);

    Object callExpandMethod(String str, Object... objArr);

    @Deprecated
    void enterRoomWithDraw();

    void enterRoomWithDraw(Bundle bundle);

    ILiveProviderWrapper getLiveProvider();

    ILivePushWrapper getPushService();

    OpenUserInfoWrapper getUserInfo();

    IBaseHorizontalLiveListViewWrapper makeFollowListView(Context context, Bundle bundle, ILiveBorderAnimControllerWrapper iLiveBorderAnimControllerWrapper);

    void removeEventListener(IEventListenerWrapper iEventListenerWrapper);

    @Deprecated
    void setEventListener(IEventListenerWrapper iEventListenerWrapper);

    void setNeedPersonalRecommend(boolean z);

    void setUseBlackNavigationBar(boolean z);

    void updateConsumer(int i, CallbackWrapper<Object> callbackWrapper, boolean z);
}
