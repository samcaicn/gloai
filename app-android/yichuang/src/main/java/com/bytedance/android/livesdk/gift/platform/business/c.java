package com.bytedance.android.livesdk.gift.platform.business;

import com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: GiftInternalServiceImpl_MembersInjector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class c implements dagger.b<GiftInternalServiceImpl> {
    public static void a(GiftInternalServiceImpl giftInternalServiceImpl, Map<GiftPluginType, IGiftPlugin.a> map) {
        giftInternalServiceImpl.a = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }
}
