package com.bytedance.android.live.base.model.proto;

import com.bytedance.android.livesdk.rank.model.CurrentRankListResponse;
import com.bytedance.android.livesdk.rank.model.m;
import com.bytedance.android.livesdk.rank.model.n;
import com.bytedance.android.livesdk.rank.model.o;
import com.bytedance.android.livesdk.rank.model.p;
import com.bytedance.android.livesdk.rank.model.q;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: _ProtoDecoders_LIVERANKAPI.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    private static final Map<Class, com.bytedance.android.tools.pbadapter.a.b> f2251a = new HashMap();

    public final void a(Map<Class, com.bytedance.android.tools.pbadapter.a.b> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        map2.put(com.bytedance.android.livesdk.rank.model.b.class, new o());
        map2.put(CurrentRankListResponse.class, new n());
        map2.put(com.bytedance.android.livesdk.rank.model.i.class, new q());
        map2.put(com.bytedance.android.livesdk.rank.model.a.class, new m());
        map2.put(com.bytedance.android.livesdk.rank.model.h.class, new p());
    }
}
