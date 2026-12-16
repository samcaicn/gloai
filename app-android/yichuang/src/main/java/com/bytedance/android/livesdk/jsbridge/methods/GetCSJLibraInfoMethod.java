package com.bytedance.android.livesdk.jsbridge.methods;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.room.IEnterConfigManager;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: GetCSJLibraInfoMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0096\u0002¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/jsbridge/methods/GetCSJLibraInfoMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "", "Lorg/json/JSONObject;", "()V", "invoke", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.jsbridge.methods.m, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GetCSJLibraInfoMethod extends com.bytedance.ies.web.jsbridge2.f<Object, JSONObject> {
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public JSONObject invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        kotlin.jvm.internal.l.d(obj, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        IService a = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
        kotlin.jvm.internal.l.b(a, "ServiceManager.getServic…IRoomService::class.java)");
        IEnterConfigManager.a a2 = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getEnterConfigManager().a();
        if (a2 == null) {
            return null;
        }
        String i = a2.i();
        if (((CharSequence) ZeusTransformUtils.preCheckCast(i, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
            return new JSONObject(i);
        }
        return null;
    }
}
