package com.bytedance.android.livesdk.log;

import com.bytedance.android.live.core.b_.b;
import com.bytedance.android.livesdk.log.filter.i;
import com.bytedance.android.livesdk.log.filter.y;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LiveTraceLogger.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class j extends b {
    private static j a;

    private j() {
    }

    public static synchronized j b() {
        j jVar;
        synchronized (j.class) {
            if (a == null) {
                a = new j();
            }
            jVar = a;
        }
        return jVar;
    }

    public JSONObject a() {
        String str;
        String str2;
        String str3;
        JSONObject jSONObject = new JSONObject();
        i a2 = h.a().a(Room.class);
        str = "";
        if (ZeusTransformUtils.instanceOf(a2, y.class)) {
            y yVar = (y) ZeusTransformUtils.preCheckCast(a2, y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            str3 = yVar.a().containsKey(IPerformanceManager.Params.room_id) ? (String) ZeusTransformUtils.preCheckCast(yVar.a().get(IPerformanceManager.Params.room_id), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : "";
            String str4 = yVar.a().containsKey("anchor_id") ? (String) ZeusTransformUtils.preCheckCast(yVar.a().get("anchor_id"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : "";
            str = ((y) ZeusTransformUtils.preCheckCast(a2, y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
            str2 = str4;
        } else {
            str2 = "";
            str3 = str2;
        }
        try {
            jSONObject.put(Api.KEY_USER_ID, String.valueOf(str));
            jSONObject.put(IPerformanceManager.Params.room_id, str3);
            jSONObject.put("anchor_id", str2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }
}
