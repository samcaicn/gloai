package com.bytedance.android.live.livepullstream.api;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.room.IDnsOptimizer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IPullStreamService extends IService {
    IDnsOptimizer getDnsOptimizer();

    ILivePlayerOptimizer getLivePlayerOptimizer();

    ILiveStatusErrorView getLiveStatusErrorView(Context context, boolean z);
}
