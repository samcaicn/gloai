package com.bytedance.android.live.liveinteract.b.method;

import com.bytedance.android.live.linkpk.c;
import com.bytedance.ies.web.jsbridge2.f;
import com.bytedance.ies.web.jsbridge2.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: PkInfoMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0096\u0002¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/liveinteract/jsbridge/method/PkInfoMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "", "()V", "invoke", "p0", "p1", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.b.a.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PkInfoMethod extends f<Object, Object> {
    public Object invoke(Object obj, g gVar) {
        l.d(obj, "p0");
        l.d(gVar, "p1");
        JSONObject jSONObject = new JSONObject();
        c.e eVar = (c.e) ZeusTransformUtils.preCheckCast(c.h().b("data_pk_result", c.e.UNFINISHED), c.e.class, "com.byted.broadcast.lite");
        Object b2 = c.h().b("data_pk_anchor_score", 0);
        l.b(b2, "LinkCrossRoomDataHolder.…er.DATA_PK_LEFT_SCORE, 0)");
        jSONObject.put("left_score", ((Number) ZeusTransformUtils.preCheckCast(b2, Number.class, "com.byted.broadcast.lite")).intValue());
        Object b3 = c.h().b("data_pk_guest_score", 0);
        l.b(b3, "LinkCrossRoomDataHolder.…r.DATA_PK_RIGHT_SCORE, 0)");
        jSONObject.put("right_score", ((Number) ZeusTransformUtils.preCheckCast(b3, Number.class, "com.byted.broadcast.lite")).intValue());
        jSONObject.put("pk_result", eVar.ordinal());
        Object b4 = c.h().b("data_pk_time_left", 0);
        l.b(b4, "LinkCrossRoomDataHolder.…der.DATA_PK_TIME_LEFT, 0)");
        jSONObject.put("remain_time", ((Number) ZeusTransformUtils.preCheckCast(b4, Number.class, "com.byted.broadcast.lite")).intValue());
        jSONObject.put("pk_id", c.h().d);
        jSONObject.put("channel_id", c.h().f4368c);
        jSONObject.put("punish_time", c.h().v);
        return jSONObject;
    }
}
