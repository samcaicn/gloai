package com.bytedance.android.livesdkapi.depend.live;

import android.content.Context;
import com.bytedance.android.live.base.IService;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILiveGiftService extends IService {
    void initGiftResourceManager(Context context);

    void syncGiftList();
}
