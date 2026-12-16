package com.bytedance.android.livesdkapi.service;

import android.os.Bundle;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPageFragment;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILiveAudienceSDKService extends IService {
    ILiveRoomPageFragment createLiveRoomFragment(long j, Bundle bundle);

    List<Class<?>> needPreLoadingClasses();
}
