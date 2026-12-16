package com.bytedance.android.livesdkapi.customize;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdkapi.service.ILiveCallback;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IFollowTool extends IService {
    void changeUserAllowFollowStateSync(boolean z, ILiveCallback<Boolean> iLiveCallback);

    void isUserAllowFollowStateSync(ILiveCallback<Boolean> iLiveCallback);
}
