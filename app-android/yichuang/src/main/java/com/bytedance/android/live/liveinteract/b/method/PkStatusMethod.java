package com.bytedance.android.live.liveinteract.b.method;

import com.bytedance.android.live.linkpk.c;
import com.bytedance.ies.web.jsbridge2.f;
import com.bytedance.ies.web.jsbridge2.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: PkStatusMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0096\u0002¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/liveinteract/jsbridge/method/PkStatusMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "", "()V", "invoke", "p0", "p1", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.b.a.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PkStatusMethod extends f<Object, Object> {
    public Object invoke(Object obj, g gVar) {
        l.d(obj, "p0");
        l.d(gVar, "p1");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_pk", ((c.f) ZeusTransformUtils.preCheckCast(c.h().b("data_pk_state", c.f.DISABLED), c.f.class, "com.byted.broadcast.lite")) != c.f.PK ? 0 : 1);
        return jSONObject;
    }
}
