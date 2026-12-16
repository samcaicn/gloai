package com.bytedance.android.monitorV2.util;

import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.livesdkapi.sti.framework.IconTemplateKt;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.hybridSetting.entity.BidRegex;
import com.bytedance.android.monitorV2.hybridSetting.entity.a;
import com.bytedance.android.monitorV2.hybridSetting.entity.d;
import com.bytedance.android.monitorV2.hybridSetting.entity.e;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.BuildConfig;
import com.bytedance.applog.server.Api;
import com.bytedance.common.jato.Jato;
import com.bytedance.geckox.Constants;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.e.k;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: ConvertUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    public static d a(String str) {
        com.bytedance.android.monitorV2.l.b.a("HybridMonitor", "resToSettingsResponse: " + str);
        JSONObject optJSONObject = f.a(str).optJSONObject("data");
        d dVar = new d();
        dVar.c = f.b(optJSONObject, "update_time");
        dVar.d = f.a(optJSONObject, Api.KEY_DURATION);
        dVar.e = f.b(optJSONObject, "setting_id");
        dVar.a = a(f.d(optJSONObject, "bid_info"), dVar.e);
        dVar.b = a(f.b(optJSONObject, "enable_switch"), 26);
        dVar.f = a(f.d(optJSONObject, "all_event_sample"));
        return dVar;
    }

    public static a a(JSONObject jSONObject, long j) {
        a aVar = new a();
        if (jSONObject == null) {
            return aVar;
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            JSONObject d = f.d(jSONObject, str);
            long b = f.b(d, "hit_sample");
            a.C0027a c0027a = new a.C0027a(str);
            c0027a.b = b;
            c0027a.c = j;
            c0027a.d = a(f.d(d, "event_name_sample"));
            aVar.b.put(str, a(c0027a, b, 46));
            JSONArray optJSONArray = d.optJSONArray("regex_list");
            if (optJSONArray != null && optJSONArray.length() > 0) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    aVar.c.add(new BidRegex(str, new k(optJSONArray.optString(i))));
                }
            }
        }
        Collections.sort(aVar.c);
        return aVar;
    }

    public static e a(long j, int i) {
        e eVar = new e();
        for (int i2 = 0; i2 < i; i2++) {
            boolean z = true;
            if (i2 != 0) {
                j >>= 1;
            }
            if (j % 2 == 0) {
                z = false;
            }
            a(eVar, i2, z);
        }
        return eVar;
    }

    public static Map<String, Integer> a(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        if (jSONObject == null) {
            return hashMap;
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            hashMap.put(str, Integer.valueOf(f.a(jSONObject, str)));
        }
        return hashMap;
    }

    public static void a(e eVar, int i, boolean z) {
        switch (i) {
            case 0:
                eVar.a(z);
                return;
            case 1:
                eVar.b(z);
                return;
            case 2:
                eVar.c(z);
                return;
            case 3:
                eVar.d(z);
                return;
            case 4:
                eVar.e(z);
                return;
            case 5:
                eVar.f(z);
                return;
            case 6:
                eVar.g(z);
                return;
            case 7:
                eVar.h(z);
                return;
            case 8:
                eVar.i(z);
                return;
            case 9:
                eVar.j(z);
                return;
            case 10:
                eVar.k(z);
                return;
            case 11:
                eVar.l(z);
                return;
            case 12:
                eVar.m(z);
                return;
            default:
                switch (i) {
                    case NewToolbarButtonConstants.TOOLBAR_MORE /* 24 */:
                        eVar.n(z);
                        return;
                    case 25:
                        eVar.o(z);
                        return;
                    case 26:
                        eVar.p(z);
                        return;
                    case 27:
                        eVar.q(z);
                        return;
                    default:
                        return;
                }
        }
    }

    public static a.C0027a a(a.C0027a c0027a, long j, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 != 0) {
                j >>= 1;
            }
            if (j % 2 == 1) {
                a(c0027a, i2);
            }
        }
        return c0027a;
    }

    public static void a(a.C0027a c0027a, int i) {
        switch (i) {
            case 0:
                c0027a.e = true;
                return;
            case 1:
                c0027a.f = true;
                return;
            case 2:
                c0027a.g = true;
                return;
            case 3:
                c0027a.h = true;
                return;
            case 4:
                c0027a.i = true;
                return;
            case 5:
                c0027a.j = true;
                return;
            case 6:
                c0027a.k = true;
                return;
            case 7:
                c0027a.l = true;
                return;
            case 8:
                c0027a.m = true;
                return;
            case 9:
                c0027a.n = true;
                return;
            case 10:
                c0027a.o = true;
                return;
            case 11:
                c0027a.p = true;
                return;
            case 12:
                c0027a.q = true;
                return;
            case 13:
                c0027a.r = true;
                return;
            case 14:
                c0027a.s = true;
                return;
            case 15:
                c0027a.t = true;
                return;
            case 16:
                c0027a.u = true;
                return;
            case 17:
                c0027a.v = true;
                return;
            case 18:
                c0027a.w = true;
                return;
            case 19:
                c0027a.x = true;
                return;
            case 20:
                c0027a.y = true;
                return;
            case 21:
                c0027a.z = true;
                return;
            case 22:
                c0027a.A = true;
                return;
            case NewToolbarButtonConstants.TOOLBAR_VR /* 23 */:
                c0027a.B = true;
                return;
            case NewToolbarButtonConstants.TOOLBAR_MORE /* 24 */:
                c0027a.C = true;
                return;
            case 25:
                c0027a.D = true;
                return;
            case 26:
                c0027a.E = true;
                return;
            case 27:
                c0027a.F = true;
                return;
            case 28:
                c0027a.G = true;
                return;
            case BuildConfig.SDK_TARGET_VERSION /* 29 */:
                c0027a.H = true;
                return;
            case 30:
                c0027a.I = true;
                return;
            case Constants.EventMessageType.SubType.ACTIVE_UNZIP /* 31 */:
                c0027a.J = true;
                return;
            case 32:
                c0027a.K = true;
                return;
            case 33:
                c0027a.L = true;
                return;
            case 34:
                c0027a.M = true;
                return;
            case 35:
                c0027a.N = true;
                return;
            case IconTemplateKt.STI_ICON_SIZE_DP /* 36 */:
                c0027a.O = true;
                return;
            case 37:
                c0027a.P = true;
                return;
            case 38:
                c0027a.Q = true;
                return;
            case 39:
                c0027a.S = true;
                return;
            case 40:
                c0027a.R = true;
                return;
            case 41:
                c0027a.T = true;
                return;
            case 42:
                c0027a.U = true;
                return;
            case 43:
                c0027a.W = true;
                return;
            case 44:
                c0027a.V = true;
                return;
            case 45:
                c0027a.X = true;
                return;
            default:
                return;
        }
    }

    public static boolean b(a.C0027a c0027a, int i) {
        boolean z;
        switch (i) {
            case 0:
                z = c0027a.e;
                break;
            case 1:
                z = c0027a.f;
                break;
            case 2:
                z = c0027a.g;
                break;
            case 3:
                z = c0027a.h;
                break;
            case 4:
                z = c0027a.i;
                break;
            case 5:
                z = c0027a.j;
                break;
            case 6:
                z = c0027a.k;
                break;
            case 7:
                z = c0027a.l;
                break;
            default:
                z = c0027a.m;
                break;
        }
        com.bytedance.android.monitorV2.l.b.b("CustomMonitor", String.format("canSample level: %s, sampleHit: %b, use: %s", Integer.valueOf(i), Boolean.valueOf(z), c0027a.a));
        return z;
    }

    public static boolean a(String str, a.C0027a c0027a) {
        boolean z;
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1480388560:
                if (str.equals("performance")) {
                    c = 0;
                    break;
                }
                break;
            case -1323516222:
                if (str.equals("jsbPerf")) {
                    c = 1;
                    break;
                }
                break;
            case -892481938:
                if (str.equals(Jato.JATO_VERSION_STATIC)) {
                    c = 2;
                    break;
                }
                break;
            case 93819220:
                if (str.equals("blank")) {
                    c = 3;
                    break;
                }
                break;
            case 194292771:
                if (str.equals("res_loader_perf_template")) {
                    c = 4;
                    break;
                }
                break;
            case 281935726:
                if (str.equals("fetchError")) {
                    c = 5;
                    break;
                }
                break;
            case 299602137:
                if (str.equals("js_exception")) {
                    c = 6;
                    break;
                }
                break;
            case 831602183:
                if (str.equals("containerError")) {
                    c = 7;
                    break;
                }
                break;
            case 1008268974:
                if (str.equals("navigationStart")) {
                    c = '\b';
                    break;
                }
                break;
            case 1157772918:
                if (str.equals("res_loader_perf")) {
                    c = '\t';
                    break;
                }
                break;
            case 1521451035:
                if (str.equals("res_loader_error")) {
                    c = '\n';
                    break;
                }
                break;
            case 1727072305:
                if (str.equals("nativeError")) {
                    c = 11;
                    break;
                }
                break;
            case 1830775838:
                if (str.equals("res_loader_error_template")) {
                    c = '\f';
                    break;
                }
                break;
            case 1910899023:
                if (str.equals("jsbError")) {
                    c = '\r';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                z = c0027a.A;
                break;
            case 1:
                z = c0027a.E;
                break;
            case 2:
                z = c0027a.O;
                break;
            case 3:
                z = c0027a.B;
                break;
            case 4:
                z = c0027a.W;
                break;
            case 5:
                z = c0027a.C;
                break;
            case 6:
                z = c0027a.N;
                break;
            case 7:
                z = c0027a.M;
                break;
            case '\b':
                z = c0027a.G;
                break;
            case '\t':
                z = c0027a.U;
                break;
            case '\n':
                z = c0027a.V;
                break;
            case 11:
                z = c0027a.F;
                break;
            case '\f':
                z = c0027a.X;
                break;
            case '\r':
                z = c0027a.D;
                break;
            default:
                z = false;
                break;
        }
        com.bytedance.android.monitorV2.l.b.c("HybridMonitor", String.format("sampling eventType: %s, sampleHit: %b， use: %s", str, Boolean.valueOf(z), c0027a.a));
        return z;
    }

    public static boolean b(String str, a.C0027a c0027a) {
        boolean z;
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1898518694:
                if (str.equals("falconPerf")) {
                    c = 0;
                    break;
                }
                break;
            case -1577087617:
                if (str.equals("resource_performance")) {
                    c = 1;
                    break;
                }
                break;
            case -1323516222:
                if (str.equals("jsbPerf")) {
                    c = 2;
                    break;
                }
                break;
            case -892481938:
                if (str.equals(Jato.JATO_VERSION_STATIC)) {
                    c = 3;
                    break;
                }
                break;
            case -109980519:
                if (str.equals("static_sri")) {
                    c = 4;
                    break;
                }
                break;
            case 2994720:
                if (str.equals("ajax")) {
                    c = 5;
                    break;
                }
                break;
            case 3437289:
                if (str.equals("perf")) {
                    c = 6;
                    break;
                }
                break;
            case 93819220:
                if (str.equals("blank")) {
                    c = 7;
                    break;
                }
                break;
            case 194292771:
                if (str.equals("res_loader_perf_template")) {
                    c = '\b';
                    break;
                }
                break;
            case 281935726:
                if (str.equals("fetchError")) {
                    c = '\t';
                    break;
                }
                break;
            case 299602137:
                if (str.equals("js_exception")) {
                    c = '\n';
                    break;
                }
                break;
            case 831602183:
                if (str.equals("containerError")) {
                    c = 11;
                    break;
                }
                break;
            case 1008268974:
                if (str.equals("navigationStart")) {
                    c = '\f';
                    break;
                }
                break;
            case 1157772918:
                if (str.equals("res_loader_perf")) {
                    c = '\r';
                    break;
                }
                break;
            case 1521451035:
                if (str.equals("res_loader_error")) {
                    c = 14;
                    break;
                }
                break;
            case 1727072305:
                if (str.equals("nativeError")) {
                    c = 15;
                    break;
                }
                break;
            case 1830775838:
                if (str.equals("res_loader_error_template")) {
                    c = 16;
                    break;
                }
                break;
            case 1910899023:
                if (str.equals("jsbError")) {
                    c = 17;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                z = c0027a.w;
                break;
            case 1:
                z = c0027a.p;
                break;
            case 2:
                z = c0027a.v;
                break;
            case 3:
                z = c0027a.q;
                break;
            case 4:
                z = c0027a.z;
                break;
            case 5:
                z = c0027a.o;
                break;
            case 6:
                z = c0027a.n;
                break;
            case 7:
                z = c0027a.s;
                break;
            case '\b':
                z = c0027a.S;
                break;
            case '\t':
                z = c0027a.t;
                break;
            case '\n':
                z = c0027a.r;
                break;
            case 11:
                z = c0027a.M;
                break;
            case '\f':
                z = c0027a.y;
                break;
            case '\r':
                z = c0027a.Q;
                break;
            case 14:
                z = c0027a.R;
                break;
            case 15:
                z = c0027a.x;
                break;
            case 16:
                z = c0027a.T;
                break;
            case 17:
                z = c0027a.u;
                break;
            default:
                z = false;
                break;
        }
        com.bytedance.android.monitorV2.l.b.c("HybridMonitor", String.format("sampling eventType: %s, sampleHit: %b, use: %s", str, Boolean.valueOf(z), c0027a.a));
        return z;
    }

    public static boolean c(String str, a.C0027a c0027a) {
        str.hashCode();
        if (str.equals("containerError")) {
            return c0027a.M;
        }
        return false;
    }

    public static int b(String str) {
        Map<String, Integer> e = HybridMultiMonitor.getInstance().getHybridSettingManager().e();
        if (e.containsKey(str)) {
            return ((Integer) ZeusTransformUtils.preCheckCast(e.get(str), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
        }
        return -1;
    }

    public static int a(String str, String str2) {
        Map<String, Integer> b = HybridMultiMonitor.getInstance().getHybridSettingManager().b().b(str);
        if (b.containsKey(str2)) {
            return ((Integer) ZeusTransformUtils.preCheckCast(b.get(str2), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
        }
        return -1;
    }

    public static boolean c(String str) {
        return HybridMultiMonitor.getInstance().getHybridSettingManager().b().a(str).P;
    }
}
