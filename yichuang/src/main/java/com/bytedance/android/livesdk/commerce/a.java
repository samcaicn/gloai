package com.bytedance.android.livesdk.commerce;

import android.text.TextUtils;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdkapi.commerce.param.IECEventParams;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: ECCommerceEventParams.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a implements IECEventParams {
    private HashMap<String, String> a;

    public a(Room room) {
        HashMap<String, String> hashMap = new HashMap<>();
        this.a = hashMap;
        String str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, room == null ? IHostAction.IBeautyValueChangeService.GENDER_MALE : String.valueOf(room.getId()));
        if (room != null) {
            if (room.getOwner() != null) {
                this.a.put("anchor_id", room.getOwner().getId());
            }
            if (!TextUtils.isEmpty(room.getRequestId())) {
                this.a.put("request_id", room.getRequestId());
            }
            this.a.put("follow_status", a(room) ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : str);
        }
        this.a.put("sdk_version", String.valueOf(2114));
        this.a.put("_param_live_platform", "live");
        this.a.put("media_app_id", String.valueOf(((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).appId()));
    }

    private boolean a(Room room) {
        if (room == null || room.getOwner() == null) {
            return false;
        }
        return room.getOwner().isFollowing();
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.a.put("enter_from_merge", str);
    }

    public void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.a.put("enter_from_tob", str);
    }

    public void c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("creative_id")) {
                this.a.put("creative_id", jSONObject.getString("creative_id"));
            }
            if (jSONObject.has("log_extra")) {
                this.a.put("log_extra", jSONObject.getString("log_extra"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void d(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.a.put("is_other_channel", str);
    }

    public void e(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.a.put("enter_method", str);
    }

    public void f(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.a.put("action_type", str);
    }

    public void g(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.a.put("group_id", str);
    }

    public void a(Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (map2 != null) {
            String str = (String) ZeusTransformUtils.preCheckCast(map2.get("request_id"), String.class, "com.byted.broadcast.lite");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.a.put("request_id", str);
        }
    }

    public void b(Map map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (map2 != null) {
            Object obj = map2.get("value");
            Object obj2 = map2.get("log_extra");
            if (obj == null || obj2 == null) {
                return;
            }
            this.a.put("aweme_ad_type", "dou_plus");
            this.a.put("creative_id", obj.toString());
            this.a.put("log_extra", obj2.toString());
        }
    }

    public void c(Map map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (map2 != null) {
            Object obj = map2.get("value");
            Object obj2 = map2.get("log_extra");
            if (obj == null || obj2 == null) {
                return;
            }
            this.a.put("aweme_ad_type", "effect_ad");
            this.a.put("creative_id", obj.toString());
            this.a.put("log_extra", obj2.toString());
        }
    }

    public void d(Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (map2 != null) {
            String str = (String) ZeusTransformUtils.preCheckCast(map2.get("search_id"), String.class, "com.byted.broadcast.lite");
            String str2 = (String) ZeusTransformUtils.preCheckCast(map2.get("search_type"), String.class, "com.byted.broadcast.lite");
            if (str == null || str2 == null) {
                return;
            }
            this.a.put("search_id", str);
            this.a.put("search_type", str2);
        }
    }

    public void h(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                Object obj = jSONObject.get(str2);
                if (ZeusTransformUtils.instanceOf(obj, Boolean.class) || ZeusTransformUtils.instanceOf(obj, Byte.class) || ZeusTransformUtils.instanceOf(obj, Character.class) || ZeusTransformUtils.instanceOf(obj, Double.class) || ZeusTransformUtils.instanceOf(obj, Float.class) || ZeusTransformUtils.instanceOf(obj, Integer.class) || ZeusTransformUtils.instanceOf(obj, Long.class) || ZeusTransformUtils.instanceOf(obj, Short.class) || ZeusTransformUtils.instanceOf(obj, String.class) || ZeusTransformUtils.instanceOf(obj, JSONObject.class) || ZeusTransformUtils.instanceOf(obj, JSONArray.class)) {
                    this.a.put(str2, String.valueOf(obj));
                }
            }
        } catch (Throwable unused) {
        }
    }

    public HashMap<String, String> getGeneralParams() {
        return this.a;
    }
}
