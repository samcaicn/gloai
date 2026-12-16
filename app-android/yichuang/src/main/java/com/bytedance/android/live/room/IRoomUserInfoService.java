package com.bytedance.android.live.room;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.room.fans.IFansResDelegate;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IRoomUserInfoService extends IService {
    IFansResDelegate getFansResDelegate();

    Class<? extends LiveRecyclableWidget> getMinimalistUserInfoWidget();

    Class<? extends LiveRecyclableWidget> getOvalFollowWidget();
}
