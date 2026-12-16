package com.bytedance.android.livesdk.log;

import android.os.Bundle;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.log.l;
import com.bytedance.android.livesdk.utils.r;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* compiled from: EComLogger.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    public static void a(Bundle bundle, String str, String str2, String str3) {
        a(bundle, "live_ad", str, str2, str3);
    }

    public static void a(Bundle bundle, String str, String str2, String str3, String str4) {
        HashMap hashMap = new HashMap();
        hashMap.put("anchor_id", str3);
        hashMap.put(IPerformanceManager.Params.room_id, String.valueOf(str4));
        a(bundle, str, str2, (HashMap<String, String>) hashMap);
    }

    public static void a(Bundle bundle, String str, String str2, HashMap<String, String> hashMap) {
        if (bundle == null || !bundle.getBoolean("enter_from_effect_ad")) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        if (hashMap != null && !hashMap.isEmpty()) {
            try {
                Iterator<String> it = hashMap.keySet().iterator();
                while (it.hasNext()) {
                    String str3 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    jSONObject.put(str3, hashMap.get(str3));
                }
            } catch (Exception unused) {
            }
        }
        Serializable serializable = bundle.getSerializable(ILiveRoomPlayFragment.DATA_LIVE_EFFECT_AD_LOG_EXTRA_MAP);
        if (ZeusTransformUtils.instanceOf(serializable, HashMap.class)) {
            ((ILiveDouPlusService) ZeusTransformUtils.preCheckCast(e.a(ILiveDouPlusService.class), ILiveDouPlusService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).logEvent(true, str, str2, l.a.a().a(jSONObject).a((HashMap) ZeusTransformUtils.preCheckCast(serializable, HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b());
        }
    }

    public static void a(a aVar, String str, String str2, String str3) {
        a(aVar, "live_ad", str, str2, str3);
    }

    public static void a(a aVar, String str, String str2, String str3, String str4) {
        HashMap hashMap = new HashMap();
        hashMap.put("anchor_id", str3);
        hashMap.put(IPerformanceManager.Params.room_id, String.valueOf(str4));
        a(aVar, str, str2, (HashMap<String, String>) hashMap);
    }

    public static void a(a aVar, String str, HashMap<String, String> hashMap) {
        a(aVar, "live_ad", str, hashMap);
    }

    public static void a(a aVar, String str, String str2, HashMap<String, String> hashMap) {
        if (r.d(aVar)) {
            JSONObject jSONObject = new JSONObject();
            if (hashMap != null && !hashMap.isEmpty()) {
                try {
                    Iterator<String> it = hashMap.keySet().iterator();
                    while (it.hasNext()) {
                        String str3 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        jSONObject.put(str3, hashMap.get(str3));
                    }
                } catch (Exception unused) {
                }
            }
            ((ILiveDouPlusService) ZeusTransformUtils.preCheckCast(e.a(ILiveDouPlusService.class), ILiveDouPlusService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).logEvent(true, str, str2, l.a.a().a(jSONObject).a(r.f(aVar)).b());
        }
    }
}
