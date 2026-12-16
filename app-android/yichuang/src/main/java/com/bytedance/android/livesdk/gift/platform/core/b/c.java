package com.bytedance.android.livesdk.gift.platform.core.b;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: GiftInterceptor_MembersInjector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class c implements dagger.b<b> {
    public static void a(b bVar, Map<Class<?>, com.bytedance.android.livesdk.message.c> map) {
        bVar.a = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }
}
