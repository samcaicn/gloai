package com.bytedance.android.livesdk.log.filter;

import android.text.TextUtils;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.StringUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: PageSourceFilter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class t extends a<s> {
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private boolean h;
    private String i;

    @Override // com.bytedance.android.livesdk.log.filter.a, com.bytedance.android.livesdk.log.filter.i
    public /* synthetic */ void a(Map map, Object obj) {
        a((Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (s) ZeusTransformUtils.preCheckCast(obj, s.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdk.log.filter.a, com.bytedance.android.livesdk.log.filter.i
    public void a(Map<String, String> map) {
        String str;
        String str2;
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.a(map2);
        b(map2);
        if (map2 != null && (str2 = this.f) != null) {
            map2.put("distribute_source", str2);
        }
        if (map2 == null || (str = this.i) == null) {
            return;
        }
        map2.put("link_user_id", str);
    }

    public void a(Map<String, String> map, s sVar) {
        String str;
        String str2;
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.a(map2, (Map<String, String>) sVar);
        if (sVar == null) {
            return;
        }
        if (!StringUtils.isEmpty(sVar.b())) {
            map2.put("event_page", sVar.b());
        }
        if (!StringUtils.isEmpty(sVar.c())) {
            map2.put("event_module", sVar.c());
        }
        if (!StringUtils.isEmpty(sVar.d())) {
            map2.put(ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_MODULE, sVar.d());
        }
        if (!StringUtils.isEmpty(sVar.e())) {
            map2.put("enter_from", sVar.e());
        }
        if (!StringUtils.isEmpty(sVar.a())) {
            map2.put("event_belong", sVar.a());
        }
        if (!StringUtils.isEmpty(sVar.f())) {
            map2.put("event_type", sVar.f());
        }
        if (!StringUtils.isEmpty(sVar.g())) {
            map2.put("action_type", sVar.g());
        }
        if (!StringUtils.isEmpty(sVar.h())) {
            map2.put(ILiveRoomPlayFragment.EXTRA_LOG_TOP_MESSAGE_TYPE, sVar.h());
        }
        b(map2);
        if (map2 != null && (str2 = this.f) != null) {
            map2.put("distribute_source", str2);
        }
        if (map2 == null || (str = this.i) == null) {
            return;
        }
        map2.put("link_user_id", str);
    }

    public String b() {
        return this.a;
    }

    public String c() {
        return this.b;
    }

    public String d() {
        return this.e;
    }

    public void b(String str) {
        this.c = str;
    }

    public String e() {
        return this.c;
    }

    public void c(String str) {
        this.d = str;
    }

    public String f() {
        return this.d;
    }

    public boolean g() {
        return this.h;
    }

    public String h() {
        return this.g;
    }

    private void b(Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 == null || !map2.containsKey("enter_from_ad_type") || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(map2.get("enter_from_ad_type"), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            return;
        }
        map2.put("enter_from_merge", map2.get("enter_from_ad_type"));
        map2.remove("enter_from_ad_type");
    }
}
