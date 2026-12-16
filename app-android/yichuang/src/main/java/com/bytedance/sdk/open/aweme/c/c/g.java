package com.bytedance.sdk.open.aweme.c.c;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.sdk.open.aweme.init.DouYinSdkContext;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g {
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;
    private long k;
    private String l;
    private int m;
    private String n;
    private String o;
    private String p;
    private String q;
    private Map<String, String> r;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b {
        private String c;
        private String d;
        private String e;
        private String f;
        private String i;
        private String j;
        private int k;
        private String l;
        private String m;
        private String n;
        private String o;
        private String p;
        private long q;
        private Map<String, String> r;
        private String a = "https://is.snssdk.com/service/settings/v3/";
        private String b = "douyin_open_sdk";
        private String g = Build.MODEL;
        private String h = Build.BRAND;

        public b a(int i) {
            this.k = i;
            return this;
        }

        public b a(long j) {
            this.q = j;
            return this;
        }

        public b a(String str) {
            this.c = str;
            return this;
        }

        public b a(Map<String, String> map) {
            this.r = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public g a() {
            g gVar = new g();
            gVar.a = this.a;
            gVar.b = this.b;
            gVar.c = this.c;
            gVar.d = this.d;
            gVar.e = this.e;
            gVar.f = this.f;
            gVar.g = this.g;
            gVar.h = this.h;
            gVar.i = this.i;
            gVar.j = this.p;
            gVar.k = this.q;
            gVar.l = this.j;
            gVar.m = this.k;
            gVar.n = this.l;
            g.a(gVar, this.r);
            gVar.o = this.m;
            gVar.p = this.n;
            gVar.q = this.o;
            return gVar;
        }

        public b b(String str) {
            this.d = str;
            return this;
        }

        public b c(String str) {
            this.e = str;
            return this;
        }

        public b d(String str) {
            this.f = str;
            return this;
        }

        public b e(String str) {
            this.g = str;
            return this;
        }

        public b f(String str) {
            this.h = str;
            return this;
        }

        public b g(String str) {
            this.i = str;
            return this;
        }

        public b h(String str) {
            this.p = str;
            return this;
        }

        public b i(String str) {
            this.j = str;
            return this;
        }

        public b j(String str) {
            this.l = str;
            return this;
        }

        public b k(String str) {
            this.m = str;
            return this;
        }

        public b l(String str) {
            this.n = str;
            return this;
        }

        public b m(String str) {
            this.o = str;
            return this;
        }
    }

    private g() {
    }

    static /* synthetic */ Map a(g gVar, Map map) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        gVar.r = map2;
        return map2;
    }

    private void a(StringBuilder sb, String str, String str2, Map<String, String> map, boolean z) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!TextUtils.isEmpty(str2) || (map2 != null && map2.containsKey(str))) {
            if (map2 != null && map2.containsKey(str)) {
                str2 = (String) ZeusTransformUtils.preCheckCast(map2.get(str), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                map2.remove(str);
            }
            sb.append(z ? "?" : "&");
            sb.append(str);
            sb.append("=");
            sb.append(str2);
        }
    }

    public String a() {
        StringBuilder sb = new StringBuilder(this.a);
        HashMap hashMap = new HashMap();
        Map<String, String> map = this.r;
        if (map != null) {
            hashMap.putAll(map);
        }
        a(sb, "caller_name", this.b, hashMap, true);
        a(sb, "app_id", this.c, hashMap, false);
        a(sb, "app_name", this.d, hashMap, false);
        a(sb, Api.KEY_VERSION_CODE, this.e, hashMap, false);
        a(sb, "device_platform", this.f, hashMap, false);
        a(sb, "device_type", this.g, hashMap, false);
        a(sb, "device_brand", this.h, hashMap, false);
        a(sb, Api.KEY_DEVICE_ID, this.i, hashMap, false);
        a(sb, "ctx_infos", this.j, hashMap, false);
        a(sb, "settings_time", "" + this.k, hashMap, false);
        a(sb, "os_version", this.l, hashMap, false);
        a(sb, "os_api", "" + this.m, hashMap, false);
        a(sb, Api.KEY_CHANNEL, this.n, hashMap, false);
        a(sb, "update_version_code", this.o, hashMap, false);
        a(sb, "version_name", this.p, hashMap, false);
        a(sb, "iid", this.q, hashMap, false);
        a(sb, "open_platform_sdk_china_name", "opensdk-common", hashMap, false);
        a(sb, "open_platform_sdk_china_version_code", "0.2.0.10", hashMap, false);
        a(sb, "open_platform_sdk_is_inner", com.bytedance.sdk.open.aweme.f.g.a() ? "1" : Room.USER_FROM_TIMELINE, hashMap, false);
        a(sb, "open_platform_sdk_client_key", DouYinSdkContext.inst().getClientKey(), hashMap, false);
        Iterator<Map.Entry<String, String>> it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            a(sb, (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), null, false);
        }
        return sb.toString();
    }

    public String toString() {
        return a();
    }
}
