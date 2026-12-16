package com.bytedance.android.live.base.model.proto;

import com.bytedance.android.live.profit.privilege.model.ScreenChatSendResponse;
import com.bytedance.android.live.profit.privilege.model.ScreenChatTabResponse;
import com.bytedance.android.livesdk.chatroom.model.ac;
import com.bytedance.android.livesdk.chatroom.model.as;
import com.bytedance.android.livesdk.chatroom.model.at;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: _ProtoDecoders_LIVEPROFITAPI.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    private static final Map<Class, com.bytedance.android.tools.pbadapter.a.b> f2250a = new HashMap();

    public final void a(Map<Class, com.bytedance.android.tools.pbadapter.a.b> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        map2.put(ac.class, new at());
        map2.put(ScreenChatTabResponse.TabItem.class, new com.bytedance.android.live.profit.privilege.model.e());
        map2.put(ScreenChatTabResponse.class, new com.bytedance.android.live.profit.privilege.model.d());
        map2.put(ac.a.class, new as());
        map2.put(ScreenChatSendResponse.class, new com.bytedance.android.live.profit.privilege.model.c());
    }
}
