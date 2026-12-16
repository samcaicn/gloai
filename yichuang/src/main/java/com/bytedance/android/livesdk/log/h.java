package com.bytedance.android.livesdk.log;

import android.content.Context;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livehostapi.platform.IHostLog;
import com.bytedance.android.livesdk.log.filter.ClickSourceFilter;
import com.bytedance.android.livesdk.log.filter.LiveDrawerFilter;
import com.bytedance.android.livesdk.log.filter.LiveEndPageFilter;
import com.bytedance.android.livesdk.log.filter.LiveSearchFilter;
import com.bytedance.android.livesdk.log.filter.LiveShareFilter;
import com.bytedance.android.livesdk.log.filter.ac;
import com.bytedance.android.livesdk.log.filter.ad;
import com.bytedance.android.livesdk.log.filter.c;
import com.bytedance.android.livesdk.log.filter.f;
import com.bytedance.android.livesdk.log.filter.g;
import com.bytedance.android.livesdk.log.filter.i;
import com.bytedance.android.livesdk.log.filter.j;
import com.bytedance.android.livesdk.log.filter.k;
import com.bytedance.android.livesdk.log.filter.n;
import com.bytedance.android.livesdk.log.filter.p;
import com.bytedance.android.livesdk.log.filter.t;
import com.bytedance.android.livesdk.log.filter.u;
import com.bytedance.android.livesdk.log.filter.y;
import com.bytedance.android.livesdk.log.model.ClickSourceLog;
import com.bytedance.android.livesdk.log.model.LiveDrawerLog;
import com.bytedance.android.livesdk.log.model.LiveEndPageLog;
import com.bytedance.android.livesdk.log.model.LiveSearchLog;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.a;
import com.bytedance.android.livesdk.log.model.aa;
import com.bytedance.android.livesdk.log.model.b;
import com.bytedance.android.livesdk.log.model.d;
import com.bytedance.android.livesdk.log.model.l;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.model.v;
import com.bytedance.android.livesdk.log.model.w;
import com.bytedance.android.livesdk.log.model.x;
import com.bytedance.android.livesdk.log.model.z;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdkapi.depend.live.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IEventFilterService;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.common.utility.NetworkUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: LiveLogger.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class h implements ILiveLogger {
    public static String a = "0";
    private static h e;
    private final Map<Class, i> b = new HashMap();
    private Set<String> c = new HashSet();
    private Map<String, String> d = new HashMap();

    public static synchronized h a() {
        h hVar;
        synchronized (h.class) {
            if (e == null) {
                e = new h();
            }
            hVar = e;
        }
        return hVar;
    }

    private h() {
        d();
    }

    public void a(String str, Map<String, String> map, Object... objArr) {
        a(str, true, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), objArr);
    }

    public void a(String str, boolean z, Map<String, String> map, Object... objArr) {
        String str2;
        Map<? extends String, ? extends String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        HashMap hashMap = new HashMap();
        if (this.b.containsKey(d.class)) {
            ((i) ZeusTransformUtils.preCheckCast(this.b.get(d.class), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((Map<String, String>) hashMap);
        }
        if (this.b.containsKey(z.class)) {
            ((i) ZeusTransformUtils.preCheckCast(this.b.get(z.class), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((Map<String, String>) hashMap);
        }
        if (this.b.containsKey(aa.class)) {
            ((i) ZeusTransformUtils.preCheckCast(this.b.get(aa.class), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((Map<String, String>) hashMap);
        }
        if (objArr != null) {
            for (Object obj : objArr) {
                if (obj != null) {
                    if (ZeusTransformUtils.instanceOf(obj, Class.class)) {
                        if (this.b.containsKey(obj)) {
                            ((i) ZeusTransformUtils.preCheckCast(this.b.get(obj), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((Map<String, String>) hashMap);
                        }
                    } else if (this.b.containsKey(obj.getClass())) {
                        ((i) ZeusTransformUtils.preCheckCast(this.b.get(obj.getClass()), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((Map<String, String>) hashMap, (HashMap) obj);
                    }
                }
            }
        }
        if (map2 != null && map2.size() > 0) {
            hashMap.putAll(map2);
        }
        Map<String, String> map3 = this.d;
        if (map3 != null && map3.size() > 0) {
            hashMap.putAll(this.d);
        }
        if (z && !str.startsWith("livesdk_") && !str.startsWith("tobsdk_livesdk_")) {
            str = "livesdk_" + str;
        }
        if (!hashMap.containsKey("_param_live_platform")) {
            hashMap.put("_param_live_platform", "live");
        }
        if (!hashMap.containsKey("device_type")) {
            hashMap.put("device_type", "mobile");
        }
        hashMap.put(Api.KEY_SDK_VERSION, String.valueOf(2114));
        hashMap.put("room_orientation", a);
        String str3 = "";
        if (str.equals("livesdk_live_show")) {
            str2 = hashMap.containsKey("event_page") ? (String) ZeusTransformUtils.preCheckCast(hashMap.get("event_page"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : "";
            if (hashMap.containsKey("event_module")) {
                str3 = (String) ZeusTransformUtils.preCheckCast(hashMap.get("event_module"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        } else {
            str2 = hashMap.containsKey("enter_from") ? (String) ZeusTransformUtils.preCheckCast(hashMap.get("enter_from"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : "";
            if (hashMap.containsKey(ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_MODULE)) {
                str3 = (String) ZeusTransformUtils.preCheckCast(hashMap.get(ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_MODULE), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        }
        if (!this.c.contains(str)) {
            k.a(str2, str3, hashMap);
        }
        if (str.contains("livesdk_live_show") && !"draw".equals(hashMap.get("action_type"))) {
            hashMap.remove(ILiveRoomPlayFragment.EXTRA_ENTER_ROOM_ID);
        }
        IHostLog iHostLog = (IHostLog) ZeusTransformUtils.preCheckCast(e.a(IHostLog.class), IHostLog.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iHostLog != null) {
            iHostLog.logV3(str, hashMap);
        }
        b(hashMap);
        IEventFilterService iEventFilterService = (IEventFilterService) ZeusTransformUtils.preCheckCast(e.a(IEventFilterService.class), IEventFilterService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iEventFilterService != null) {
            iEventFilterService.handle(str, hashMap);
        }
    }

    private void b(Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        HashMap hashMap = new HashMap();
        Iterator it = map2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            hashMap.put(entry.getKey(), entry.getValue());
        }
        j.b().a("ttlive_eventlog", hashMap);
    }

    public void a(String str, Object... objArr) {
        a(str, true, objArr);
    }

    public void a(String str, boolean z, Object... objArr) {
        a(str, z, null, objArr);
    }

    public i a(Class cls) {
        if (this.b.containsKey(cls)) {
            return (i) ZeusTransformUtils.preCheckCast(this.b.get(cls), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return null;
    }

    public <T> void a(Class<T> cls, i<T> iVar) {
        this.b.put(cls, (i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public <T> void b(Class<T> cls) {
        this.b.remove(cls);
    }

    private void d() {
        a(Room.class, new y());
        a(d.class, new com.bytedance.android.livesdk.log.filter.e());
        a(com.bytedance.android.livesdk.log.model.y.class, new com.bytedance.android.livesdk.log.filter.aa());
        a(x.class, new com.bytedance.android.livesdk.log.filter.z());
        a(w.class, new com.bytedance.android.livesdk.log.filter.x());
        a(com.bytedance.android.livesdk.log.model.e.class, new f());
        a(l.class, new n());
        a(com.bytedance.android.livesdk.log.model.h.class, new j());
        a(b.class, new c());
        a(s.class, new t());
        a(ClickSourceLog.class, new ClickSourceFilter());
        a(User.class, new ad());
        a(com.bytedance.android.livesdk.log.model.i.class, new k());
        a(a.class, new com.bytedance.android.livesdk.log.filter.b());
        a(com.bytedance.android.livesdk.log.model.t.class, new u());
        a(aa.class, new ac());
        a(com.bytedance.android.livesdk.log.model.f.class, new g());
        a(com.bytedance.android.livesdk.log.model.g.class, new com.bytedance.android.livesdk.log.filter.h());
        a(v.class, new com.bytedance.android.livesdk.log.filter.w());
        a(com.bytedance.android.livesdk.log.model.u.class, new com.bytedance.android.livesdk.log.filter.v());
        a(LiveShareLog.class, new LiveShareFilter());
        a(LiveEndPageLog.class, new LiveEndPageFilter());
        a(LiveSearchLog.class, new LiveSearchFilter());
        a(com.bytedance.android.livesdk.log.model.n.class, new p());
        a(com.bytedance.android.livesdk.log.model.j.class, new com.bytedance.android.livesdk.log.filter.l());
        a(LiveDrawerLog.class, new LiveDrawerFilter());
        a(LoginParams.class, new com.bytedance.android.livesdk.log.filter.s());
        this.c.add("livesdk_draw_room_bottom");
        this.c.add("livesdk_show_next_room");
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveLogger
    public void hostDataMapping(Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        k.a(map2.containsKey("event_page") ? (String) ZeusTransformUtils.preCheckCast(map2.get("event_page"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : "", map2.containsKey("event_module") ? (String) ZeusTransformUtils.preCheckCast(map2.get("event_module"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : "", map2);
        map2.put("_param_live_platform", "live");
    }

    public void a(Map<String, String> map) {
        this.d = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void b() {
        this.d = null;
    }

    public void a(int i) {
        HashMap hashMap = new HashMap();
        if (i == 1) {
            hashMap.put("action_type", "click");
        } else {
            hashMap.put("action_type", "show");
        }
        a().a("livesdk_more_anchor_live_take_button", hashMap, new Object[0]);
    }

    /* compiled from: LiveLogger.java */
    /* renamed from: com.bytedance.android.livesdk.u.h$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[NetworkUtils.NetworkType.values().length];
            a = iArr;
            try {
                iArr[NetworkUtils.NetworkType.MOBILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[NetworkUtils.NetworkType.MOBILE_2G.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[NetworkUtils.NetworkType.MOBILE_3G.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[NetworkUtils.NetworkType.MOBILE_4G.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[NetworkUtils.NetworkType.WIFI.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static String c() {
        int i = AnonymousClass1.a[NetworkUtils.getNetworkType((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).ordinal()];
        return (i == 1 || i == 2 || i == 3 || i == 4) ? TTLiveSDK.hostService().config().appConfig().isFreeFlow() ? "free_card" : "limited_data" : i != 5 ? "none" : "wifi";
    }
}
