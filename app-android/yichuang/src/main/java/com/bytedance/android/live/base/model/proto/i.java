package com.bytedance.android.live.base.model.proto;

import com.bytedance.android.livesdk.customize.api.UserSetting;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: _ProtoDecoders_LIVESDK.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    private static final Map<Class, com.bytedance.android.tools.pbadapter.a.b> f2253a = new HashMap();

    public final void a(Map<Class, com.bytedance.android.tools.pbadapter.a.b> map) {
        ((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite")).put(UserSetting.class, new com.bytedance.android.livesdk.customize.api.a());
    }
}
