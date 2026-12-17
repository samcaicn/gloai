package com.bytedance.android.livesdk.action.instance;

import com.bytedance.android.livesdk.action.ActionMethod;
import com.bytedance.android.livesdk.action.BaseActionMethod;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: LiveLogAction.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u001f\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0096\u0002J\b\u0010\n\u001a\u00020\u0005H\u0014J\u0018\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\f*\u00020\u0002H\u0002¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/action/instance/LiveLogAction;", "Lcom/bytedance/android/livesdk/action/BaseActionMethod;", "Lorg/json/JSONObject;", "()V", "invoke", "", "params", "", "", "", "onTerminate", "asMap", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
@ActionMethod("webcast_inroom_livelog")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveLogAction extends BaseActionMethod<JSONObject> {
    @Override // com.bytedance.android.livesdk.action.BaseActionMethod
    public void onTerminate() {
    }

    @Override // com.bytedance.android.livesdk.action.BaseActionMethod
    public void invoke(Map<String, Object> params) {
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(params, Map.class, "com.byted.broadcast.lite");
        if (map != null) {
            Object obj = map.get("event_name");
            Object obj2 = map.get("params");
            try {
                JSONObject jSONObject = new JSONObject(obj2 != null ? obj2.toString() : null);
                if (obj != null) {
                    h.a().a(obj.toString(), asMap(jSONObject), new Object[]{Room.class, s.class});
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            finishWithResult(null);
        }
    }

    private final Map<String, String> asMap(JSONObject jSONObject) {
        Iterator<String> keys = jSONObject.keys();
        l.b(keys, "keys()");
        return ak.a(kotlin.d.h.c(kotlin.d.h.a(keys), (Function1) ZeusTransformUtils.preCheckCast(new LiveLogAction$asMap$1(jSONObject), Function1.class, "com.byted.broadcast.lite")));
    }
}
