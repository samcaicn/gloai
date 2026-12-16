package com.bytedance.android.live.base.model.proto;

import com.bytedance.android.livesdk.chatroom.model.EnterRoomExtra;
import com.bytedance.android.livesdk.chatroom.model.aq;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: _ProtoDecoders_LIVEROOMAPI.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    private static final Map<Class, com.bytedance.android.tools.pbadapter.a.b> f2252a = new HashMap();

    public final void a(Map<Class, com.bytedance.android.tools.pbadapter.a.b> map) {
        ((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite")).put(EnterRoomExtra.class, new aq());
    }
}
