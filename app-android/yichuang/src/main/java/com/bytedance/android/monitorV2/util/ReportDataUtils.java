package com.bytedance.android.monitorV2.util;

import android.text.TextUtils;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.a.b;
import com.bytedance.android.monitorV2.entity.ContainerCommon;
import com.bytedance.android.monitorV2.entity.ContainerInfo;
import com.bytedance.android.monitorV2.entity.c;
import com.bytedance.android.monitorV2.event.CommonEvent;
import com.bytedance.android.monitorV2.event.CustomEvent;
import com.bytedance.android.monitorV2.hybridSetting.entity.a;
import com.bytedance.android.monitorV2.j.g;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.e.n;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: ReportDataUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0001J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bJ \u0010\u000f\u001a\u00020\u000b2\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0011H\u0002¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/monitorV2/util/ReportDataUtils;", "", "()V", "commonEventToJsonObj", "Lorg/json/JSONObject;", Api.KEY_V1, "Lcom/bytedance/android/monitorV2/event/CommonEvent;", "customEventToJsonObj", "customEvent", "Lcom/bytedance/android/monitorV2/event/CustomEvent;", "determineBid", "", "determineBidConfig", "Lcom/bytedance/android/monitorV2/hybridSetting/entity/BidInfo$BidConfig;", "bid", "getBidFromTags", "map", "", "com.bytedance.android.hybrid.monitor.base"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitorV2.n.k, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ReportDataUtils {
    public static final ReportDataUtils a = new ReportDataUtils();

    private ReportDataUtils() {
    }

    public final JSONObject a(CommonEvent commonEvent) {
        l.d(commonEvent, Api.KEY_V1);
        JSONObject jSONObject = new JSONObject();
        String a2 = a((Object) commonEvent);
        a.C0027a a3 = a(a2);
        JSONObject jSONObject2 = new JSONObject();
        f.a(jSONObject, "event_type", commonEvent.getEventType());
        if (commonEvent.getD() != null) {
            JSONObject a4 = commonEvent.getD().a();
            f.a(jSONObject, "nativeBase", a4);
            f.a(a4, "bid_info", jSONObject2);
            f.a(jSONObject2, "bid", a2);
            f.a(jSONObject2, "setting_bid", a3.a);
            f.a(jSONObject2, "hit_sample", a3.b);
            f.a(jSONObject2, "setting_id", a3.c);
        }
        if (commonEvent.getA() != null) {
            b a5 = commonEvent.getA();
            f.a(jSONObject, "nativeInfo", a5 != null ? a5.a() : null);
        }
        if (commonEvent.getC() != null) {
            f.a(jSONObject, "jsInfo", commonEvent.getC());
        }
        if (commonEvent.getE() != null) {
            f.a(jSONObject, "jsBase", commonEvent.getE());
        }
        if (commonEvent.getF() != null) {
            ContainerCommon i = commonEvent.getF();
            f.a(jSONObject, "containerBase", i != null ? i.a() : null);
        }
        if (commonEvent.getB() != null) {
            ContainerInfo b = commonEvent.getB();
            f.a(jSONObject, "containerInfo", b != null ? b.a() : null);
        }
        return jSONObject;
    }

    public final JSONObject a(CustomEvent customEvent) {
        l.d(customEvent, "customEvent");
        String a2 = a((Object) customEvent);
        c a3 = customEvent.getA();
        if (a3 == null) {
            l.a();
        }
        a3.b(a2);
        a.C0027a a4 = a(a2);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        f.a(jSONObject2, "bid_info", jSONObject);
        f.a(jSONObject, "bid", a2);
        f.a(jSONObject, "setting_bid", a4.a);
        f.a(jSONObject, "hit_sample", a4.b);
        f.a(jSONObject, "setting_id", a4.c);
        c a5 = customEvent.getA();
        if (a5 == null) {
            l.a();
        }
        f.a(jSONObject, "can_sample", a5.j());
        c a6 = customEvent.getA();
        if (a6 == null) {
            l.a();
        }
        if (a6.d() != null) {
            c a7 = customEvent.getA();
            if (a7 == null) {
                l.a();
            }
            f.a(jSONObject2, "client_category", a7.d());
        }
        c a8 = customEvent.getA();
        if (a8 == null) {
            l.a();
        }
        if (a8.e() != null) {
            c a9 = customEvent.getA();
            if (a9 == null) {
                l.a();
            }
            f.a(jSONObject2, "client_metric", a9.e());
        }
        c a10 = customEvent.getA();
        if (a10 == null) {
            l.a();
        }
        if (a10.f() != null) {
            c a11 = customEvent.getA();
            if (a11 == null) {
                l.a();
            }
            JSONObject f = a11.f();
            c a12 = customEvent.getA();
            if (a12 == null) {
                l.a();
            }
            f.a(f, "event_name", a12.c());
            c a13 = customEvent.getA();
            if (a13 == null) {
                l.a();
            }
            f.a(a13.f(), Api.KEY_SDK_VERSION, "1.5.3-rc.10");
            c a14 = customEvent.getA();
            if (a14 == null) {
                l.a();
            }
            f.a(jSONObject2, "client_extra", a14.f());
        }
        c a15 = customEvent.getA();
        if (a15 == null) {
            l.a();
        }
        if (a15.g() != null) {
            c a16 = customEvent.getA();
            if (a16 == null) {
                l.a();
            }
            f.a(jSONObject2, "client_timing", a16.g());
        }
        c a17 = customEvent.getA();
        if (a17 == null) {
            l.a();
        }
        if (a17.k() != null) {
            c a18 = customEvent.getA();
            if (a18 == null) {
                l.a();
            }
            f.a(jSONObject2, "nativeBase", a18.k());
        }
        c a19 = customEvent.getA();
        if (a19 == null) {
            l.a();
        }
        if (a19.l() != null) {
            c a20 = customEvent.getA();
            if (a20 == null) {
                l.a();
            }
            f.a(jSONObject2, "containerBase", a20.l());
        }
        c a21 = customEvent.getA();
        if (a21 == null) {
            l.a();
        }
        if (a21.m() != null) {
            c a22 = customEvent.getA();
            if (a22 == null) {
                l.a();
            }
            f.a(jSONObject2, "jsBase", a22.m());
        }
        c a23 = customEvent.getA();
        if (a23 == null) {
            l.a();
        }
        String a24 = a23.a();
        f.a(jSONObject2, "url", a24);
        if (a24 != null) {
            f.a(jSONObject2, "host", m.b(a24));
            f.a(jSONObject2, "path", m.a(a24));
        }
        f.a(jSONObject2, "ev_type", "custom");
        c a25 = customEvent.getA();
        if (a25 == null) {
            l.a();
        }
        f.a(jSONObject2, a25.h());
        c a26 = customEvent.getA();
        if (a26 == null) {
            l.a();
        }
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(a26.i(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            c a27 = customEvent.getA();
            if (a27 == null) {
                l.a();
            }
            f.a(jSONObject2, "virtual_aid", a27.i());
        }
        return jSONObject2;
    }

    public final String a(Object obj) {
        l.d(obj, Api.KEY_V1);
        if (ZeusTransformUtils.instanceOf(obj, CommonEvent.class)) {
            return a(((CommonEvent) ZeusTransformUtils.preCheckCast(obj, CommonEvent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).f());
        }
        if (!ZeusTransformUtils.instanceOf(obj, CustomEvent.class) || ((CustomEvent) ZeusTransformUtils.preCheckCast(obj, CustomEvent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA() == null) {
            return "";
        }
        c a2 = ((CustomEvent) ZeusTransformUtils.preCheckCast(obj, CustomEvent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA();
        if (a2 == null) {
            l.a();
        }
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(a2.b(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            c a3 = ((CustomEvent) ZeusTransformUtils.preCheckCast(obj, CustomEvent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA();
            if (a3 == null) {
                l.a();
            }
            String b = a3.b();
            l.b(b, "event.customInfo!!.bid");
            return b;
        }
        return a(((CustomEvent) ZeusTransformUtils.preCheckCast(obj, CustomEvent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).f());
    }

    public final a.C0027a a(String str) {
        l.d(str, "bid");
        HybridMultiMonitor hybridMultiMonitor = HybridMultiMonitor.getInstance();
        l.b(hybridMultiMonitor, "HybridMultiMonitor.getInstance()");
        g hybridSettingManager = hybridMultiMonitor.getHybridSettingManager();
        l.b(hybridSettingManager, "HybridMultiMonitor.getIn…ce().hybridSettingManager");
        a.C0027a a2 = hybridSettingManager.b().a(str);
        l.b(a2, "HybridMultiMonitor.getIn…gManager.bidInfo.get(bid)");
        return a2;
    }

    private final String a(Map<String, Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 == null) {
            return "";
        }
        Iterator it = s.d(new String[]{"jsb_bid", "regex_bid", "config_bid"}).iterator();
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Object obj = map2.get(str);
            if (ZeusTransformUtils.instanceOf(obj, String.class) && (!n.a((CharSequence) ZeusTransformUtils.preCheckCast(obj, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)))) {
                com.bytedance.android.monitorV2.l.b.b("ValidationReport", "use " + str + ": " + obj);
                return (String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        }
        return "";
    }
}
