package com.bytedance.android.live.browser.jsbridge.newmethods;

import android.text.TextUtils;
import com.bytedance.android.livehostapi.business.IHostOCRApiProxy;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ReadSettingMethod extends com.bytedance.ies.web.jsbridge2.f<a, JsonObject> {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("key")
        public String f2870a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName("type")
        public String f2871b;
    }

    public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        return invoke((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"), gVar);
    }

    /* JADX WARN: Type inference failed for: r3v5, types: [com.bytedance.android.live.browser.jsbridge.newmethods.ReadSettingMethod$1] */
    public JsonObject invoke(a aVar, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        com.bytedance.android.livesdk.config.at atVar;
        JsonElement jsonTree;
        JsonObject jsonObject = new JsonObject();
        JsonObject jsonObject2 = new JsonObject();
        if (TextUtils.isEmpty(aVar.f2870a)) {
            return jsonObject;
        }
        String str = aVar.f2870a;
        if ("live_certification_setting_dic".equals(str)) {
            IHostOCRApiProxy iHostOCRApiProxy = (IHostOCRApiProxy) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostOCRApiProxy.class), IHostOCRApiProxy.class, "com.byted.broadcast.lite");
            if (iHostOCRApiProxy == null) {
                return jsonObject;
            }
            com.bytedance.android.livesdk.model.h hVar = (com.bytedance.android.livesdk.model.h) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_CERTIFICATION_SETTING_DIC.getValue(), com.bytedance.android.livesdk.model.h.class, "com.byted.broadcast.lite");
            if (hVar != null) {
                JsonObject jsonObject3 = new JsonObject();
                boolean isSDKReady = iHostOCRApiProxy.isSDKReady();
                jsonObject3.addProperty("live_certification_setting_face_identify", com.bytedance.android.live.core.verify.d.a.a());
                jsonObject3.addProperty("live_certification_setting_info_input", isSDKReady ? hVar.a() : "default");
                jsonObject3.addProperty("live_certification_setting_show_artificial_entrance", Boolean.valueOf(hVar.b()));
                jsonObject3.addProperty("live_certification_setting_manual_use_ocr", Integer.valueOf(isSDKReady ? hVar.c() : 0));
                jsonObject2.add(str, jsonObject3);
            }
        } else {
            Gson c2 = com.bytedance.android.live.core.setting.n.c();
            Object a2 = com.bytedance.android.live.core.setting.n.a("key_ttlive_sdk_setting", str);
            if (a2 != null) {
                if (ZeusTransformUtils.instanceOf(a2, JSONObject.class)) {
                    jsonTree = c2.toJsonTree(c2.fromJson(((JSONObject) ZeusTransformUtils.preCheckCast(a2, JSONObject.class, "com.byted.broadcast.lite")).toString(), Object.class));
                } else if (ZeusTransformUtils.instanceOf(a2, JSONArray.class)) {
                    jsonTree = c2.toJsonTree(c2.fromJson(((JSONArray) ZeusTransformUtils.preCheckCast(a2, JSONArray.class, "com.byted.broadcast.lite")).toString(), new TypeToken<List<Object>>() { // from class: com.bytedance.android.live.browser.jsbridge.newmethods.ReadSettingMethod.1
                    }.getType()));
                } else if (ZeusTransformUtils.instanceOf(a2, Boolean.class)) {
                    if (((Boolean) ZeusTransformUtils.preCheckCast(a2, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                        jsonTree = c2.toJsonTree(1);
                    } else {
                        jsonTree = c2.toJsonTree(0);
                    }
                } else {
                    jsonTree = c2.toJsonTree(a2);
                }
                jsonObject2.add(str, jsonTree);
            } else if ("live_tob_task_center_config".equals(str) && (atVar = (com.bytedance.android.livesdk.config.at) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LITE_LIVE_TOB_TASK_CENTER_CONFIG.getValue(), com.bytedance.android.livesdk.config.at.class, "com.byted.broadcast.lite")) != null) {
                JsonObject jsonObject4 = new JsonObject();
                jsonObject4.addProperty("task_list", atVar.a());
                jsonObject2.add(str, jsonObject4);
            }
        }
        jsonObject.add("data", jsonObject2);
        return jsonObject;
    }
}
