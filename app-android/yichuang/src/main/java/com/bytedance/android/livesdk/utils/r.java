package com.bytedance.android.livesdk.utils;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.LiveCommonConstants;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DouPlusUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class r {
    public static com.bytedance.android.live.base.model.c_.a a(com.bytedance.ies.sdk.widgets.a aVar) {
        com.bytedance.android.live.base.model.c_.a a;
        if (aVar != null) {
            a = (com.bytedance.android.live.base.model.c_.a) ZeusTransformUtils.preCheckCast(aVar.b("data_dou_plus_promote_entry", (String) com.bytedance.android.live.base.model.c_.a.a()), com.bytedance.android.live.base.model.c_.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } else {
            a = com.bytedance.android.live.base.model.c_.a.a();
        }
        boolean z = true;
        if (aVar != null && !((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_dou_plus_share_entry_enable", (String) true), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) {
            z = false;
        }
        a.c = z;
        return (com.bytedance.android.live.base.model.c_.a) ZeusTransformUtils.preCheckCast(aVar.b("data_dou_plus_promote_entry", (String) com.bytedance.android.live.base.model.c_.a.a()), com.bytedance.android.live.base.model.c_.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static boolean b(com.bytedance.ies.sdk.widgets.a aVar) {
        return aVar != null && ((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("enter_from_dou_plus", (String) false), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
    }

    public static Map<String, String> c(com.bytedance.ies.sdk.widgets.a aVar) {
        if (aVar == null) {
            return new HashMap();
        }
        return (Map) ZeusTransformUtils.preCheckCast(aVar.b("live_douplus_log_extra", (String) new HashMap()), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static boolean d(com.bytedance.ies.sdk.widgets.a aVar) {
        return aVar != null && ((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("enter_from_effect_ad", (String) false), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
    }

    public static boolean e(com.bytedance.ies.sdk.widgets.a aVar) {
        return aVar != null && ((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("live_special_ad", (String) false), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
    }

    public static void a(com.bytedance.ies.sdk.widgets.a aVar, Bundle bundle) {
        if (aVar == null || bundle == null) {
            return;
        }
        aVar.c("enter_from_effect_ad", (Object) Boolean.valueOf(bundle.getBoolean("enter_from_effect_ad", false)));
        aVar.c(ILiveRoomPlayFragment.DATA_LIVE_EFFECT_AD_LOG_EXTRA_MAP, (Object) bundle.getSerializable(ILiveRoomPlayFragment.DATA_LIVE_EFFECT_AD_LOG_EXTRA_MAP));
        try {
            aVar.c(LiveCommonConstants.EXTRA_LIVE_AD_TYPE, (Object) Integer.valueOf(Integer.parseInt(bundle.getString(LiveCommonConstants.EXTRA_LIVE_AD_TYPE))));
        } catch (Exception unused) {
            aVar.c(LiveCommonConstants.EXTRA_LIVE_AD_TYPE, (Object) 0);
        }
    }

    public static void a(com.bytedance.ies.sdk.widgets.a aVar, String str) {
        try {
            JSONObject jSONObject = TextUtils.isEmpty(str) ? new JSONObject() : new JSONObject(str);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (str2.equals("is_ad_special") && jSONObject.optBoolean(str2)) {
                    aVar.c("live_special_ad", (Object) true);
                }
            }
        } catch (JSONException e) {
            com.bytedance.android.live.core.b_.a.b("[build_room_state]", e);
        }
    }

    public static Map<String, String> f(com.bytedance.ies.sdk.widgets.a aVar) {
        if (aVar == null) {
            return new HashMap();
        }
        return (Map) ZeusTransformUtils.preCheckCast(aVar.b(ILiveRoomPlayFragment.DATA_LIVE_EFFECT_AD_LOG_EXTRA_MAP, (String) new HashMap()), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static int g(com.bytedance.ies.sdk.widgets.a aVar) {
        if (aVar == null || !d(aVar)) {
            return 0;
        }
        return ((Integer) ZeusTransformUtils.preCheckCast(aVar.b(LiveCommonConstants.EXTRA_LIVE_AD_TYPE, (String) 0), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
    }

    public static void b(com.bytedance.ies.sdk.widgets.a aVar, Bundle bundle) {
        if (bundle == null || aVar == null) {
            return;
        }
        if (bundle.getBoolean("enter_from_effect_ad", false)) {
            bundle.remove("enter_from_effect_ad");
            bundle.remove(ILiveRoomPlayFragment.DATA_LIVE_EFFECT_AD_LOG_EXTRA_MAP);
            bundle.remove(LiveCommonConstants.EXTRA_LIVE_AD_TYPE);
            aVar.c("enter_from_effect_ad", (Object) false);
            aVar.c(LiveCommonConstants.EXTRA_LIVE_AD_TYPE, (Object) 0);
            aVar.c(ILiveRoomPlayFragment.DATA_LIVE_EFFECT_AD_LOG_EXTRA_MAP, (Object) new HashMap());
        }
        if (bundle.getBoolean("enter_from_dou_plus", false)) {
            bundle.remove("enter_from_dou_plus");
            bundle.remove("live_douplus_log_extra");
            aVar.c("enter_from_dou_plus", (Object) false);
            aVar.c("live_douplus_log_extra", (Object) new HashMap());
        }
    }
}
