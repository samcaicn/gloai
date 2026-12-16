package com.bytedance.android.livesdk.log;

import com.bytedance.android.livesdk.log.filter.i;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Mob.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface l {

    /* compiled from: Mob.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        private Map<String, String> a = new HashMap();

        public static a a() {
            return new a();
        }

        public a a(String str, String str2) {
            this.a.put(str, str2);
            return this;
        }

        public a a(Map<String, String> map) {
            Map<? extends String, ? extends String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (map2 != null && !map2.isEmpty()) {
                this.a.putAll(map2);
            }
            return this;
        }

        public a a(String str, i iVar) {
            this.a.put(str, CC.a(str, (i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
            return this;
        }

        public a a(i iVar, String... strArr) {
            i iVar2 = (i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (strArr != null && strArr.length >= 1) {
                for (String str : strArr) {
                    a(str, iVar2);
                }
            }
            return this;
        }

        public a a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return this;
            }
            this.a.put("ad_extra_data", jSONObject.toString());
            return this;
        }

        public Map<String, String> b() {
            return this.a;
        }
    }

    /* compiled from: Mob.java */
    /* renamed from: com.bytedance.android.livesdk.u.l$-CC, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public final /* synthetic */ class CC {
        public static String a(String str, i iVar) {
            String str2;
            i iVar2 = (i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return (iVar2 == null || (str2 = (String) ZeusTransformUtils.preCheckCast(iVar2.a().get(str), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? "" : str2;
        }
    }
}
