package com.bytedance.android.livehostapi.business;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: LiveHostWMiniGameInitializerDummy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livehostapi/business/LiveHostWMiniGameInitializerDummy;", "Lcom/bytedance/android/livehostapi/business/IHostWMiniGameInitializer;", "()V", "init", "", "livehostadapter_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveHostWMiniGameInitializerDummy implements IHostWMiniGameInitializer {
    @Override // com.bytedance.android.livehostapi.business.IHostWMiniGameInitializer
    public void init() {
    }

    public LiveHostWMiniGameInitializerDummy() {
        e.a((Class<IService>) IHostWMiniGameInitializer.class, (IService) ZeusTransformUtils.preCheckCast(this, IService.class, "com.byted.broadcast.lite"));
    }
}
