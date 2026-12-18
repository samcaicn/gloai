package com.bytedance.bdinstall;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.applog.util.EncryptUtils;
import com.bytedance.common.utility.NetworkUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ApiParamsUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f {
    private ab a;
    private volatile boolean b;
    private int c;
    private final w d;
    private final Map<String, String> e;
    private final Map<String, String> f;
    private com.bytedance.bdinstall.l_.m g;

    public f(w wVar) {
        w wVar2 = (w) ZeusTransformUtils.wrapperContextForParams(wVar, w.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = false;
        this.c = 36;
        this.e = new ConcurrentHashMap();
        this.f = new ConcurrentHashMap();
        this.d = wVar2;
    }

    public void a(ab abVar) {
        ab abVar2 = (ab) ZeusTransformUtils.wrapperContextForParams(abVar, ab.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.a != null || abVar2 == null) {
            return;
        }
        this.a = abVar2;
    }

    public void a(com.bytedance.bdinstall.l_.m mVar) {
        this.g = mVar;
    }

    public String a(Context context, StringBuilder sb, String str, boolean z, Level level) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String sb2 = sb.toString();
        if (TextUtils.isEmpty(sb2)) {
            return sb2;
        }
        Uri parse = Uri.parse(sb2);
        Set<String> queryParameterNames = parse.getQueryParameterNames();
        Uri.Builder buildUpon = parse.buildUpon();
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.c);
        a(context2, z, str, linkedHashMap, level);
        Iterator<Map.Entry<String, String>> it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str2 = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str3 = (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!queryParameterNames.contains(str2) && !TextUtils.isEmpty(str3)) {
                buildUpon.appendQueryParameter(str2, (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
        sb.delete(0, sb.length());
        sb.append(buildUpon.build().toString());
        this.c = linkedHashMap.size();
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(Context context, boolean z, String str, Map<String, String> map, Level level) {
        com.bytedance.bdinstall.j_.c cVar;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 == null) {
            return;
        }
        map2.put("device_platform", "android");
        a(map2);
        if (z) {
            map2.put("ssmix", "a");
        }
        map2.put("_rticket", String.valueOf(System.currentTimeMillis()));
        ai r = this.d.r();
        g s = this.d.s();
        String a = l.a(r);
        if (TextUtils.isEmpty(a) && s != 0 && s.i()) {
            a = l.a(context2);
        }
        if (!TextUtils.isEmpty(a)) {
            map2.put("cdid", a);
        }
        HashMap<String, String> hashMap = null;
        com.bytedance.bdinstall.l_.n nVar = r != null ? new com.bytedance.bdinstall.l_.n(r) : null;
        if (nVar == null && s != 0) {
            nVar = new com.bytedance.bdinstall.l_.n(s);
        }
        if (nVar != null) {
            String a2 = nVar.a();
            if (!TextUtils.isEmpty(a2)) {
                map2.put(Api.KEY_CHANNEL, a2);
            }
            if (str != null) {
                map2.put(Api.KEY_AID, str);
            } else {
                map2.put(Api.KEY_AID, String.valueOf(nVar.b()));
            }
            String c = nVar.c();
            if (c != null) {
                map2.put("app_name", c);
            } else {
                q.a(new IllegalArgumentException("app_name is null"));
            }
            map2.put(Api.KEY_VERSION_CODE, String.valueOf(nVar.d()));
            String e = nVar.e();
            if (e != null) {
                map2.put("version_name", e);
            }
            map2.put("manifest_version_code", String.valueOf(nVar.f()));
            map2.put("update_version_code", String.valueOf(nVar.g()));
        }
        v n = r != null ? r.n() : null;
        if (n != null) {
            s = n;
        }
        if (s != 0) {
            String j = s.j();
            if (!TextUtils.isEmpty(j)) {
                map2.put(EncryptUtils.KEY_AB_VERSION, j);
            }
            String k = s.k();
            if (!TextUtils.isEmpty(k)) {
                map2.put("ab_client", k);
            }
            String l = s.l();
            if (!TextUtils.isEmpty(l)) {
                map2.put("ab_group", l);
            }
            String m = s.m();
            if (!TextUtils.isEmpty(m)) {
                map2.put("ab_feature", m);
            }
            long n2 = s.n();
            if (n2 > 0) {
                map2.put("abflag", String.valueOf(n2));
            }
        }
        if (r != null && (cVar = (com.bytedance.bdinstall.j_.c) ZeusTransformUtils.preCheckCast(com.bytedance.bdinstall.j_.e.a(com.bytedance.bdinstall.j_.c.class, String.valueOf(r.a())), com.bytedance.bdinstall.j_.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            cVar.a(map2);
        }
        String a3 = com.bytedance.bdinstall.l_.w.a(context2);
        if (!TextUtils.isEmpty(a3)) {
            map2.put("resolution", a3);
        }
        int b = com.bytedance.bdinstall.l_.w.b(context2);
        if (b > 0) {
            map2.put("dpi", String.valueOf(b));
        }
        map2.put("device_type", Build.BRAND.equals("Pico") ? com.bytedance.bdinstall.l_.p.c() : Build.MODEL);
        map2.put("device_brand", Build.BRAND);
        map2.put("language", Locale.getDefault().getLanguage());
        map2.put("os_api", String.valueOf(Build.VERSION.SDK_INT));
        try {
            String str2 = Build.VERSION.RELEASE;
            if (str2 != null && str2.length() > 10) {
                str2 = str2.substring(0, 10);
            }
            map2.put("os_version", str2);
        } catch (Exception unused) {
        }
        com.bytedance.bdinstall.l_.m mVar = this.g;
        if (mVar != null) {
            String name = mVar.c().name();
            if (!TextUtils.isEmpty(name)) {
                map2.put("ac", name);
                q.a("NetworkStatusProvider network type is " + name);
            }
        } else {
            String networkAccessType = NetworkUtils.getNetworkAccessType(context2);
            if (!TextUtils.isEmpty(networkAccessType)) {
                map2.put("ac", networkAccessType);
                q.a("NetworkUtils network type is " + networkAccessType);
            }
        }
        a(this.e, map2, false);
        if (level == Level.L0) {
            a(this.f, map2, false);
        }
        try {
            ab abVar = this.a;
            if (abVar != null) {
                hashMap = abVar.a(level);
            }
            a((Map<String, String>) hashMap, map2, true);
        } catch (Exception e2) {
            q.a(e2);
        }
        boolean b2 = au.b(context2);
        ah h = this.d.h();
        if (a(context2, r, b2, h)) {
            if (h != null) {
                if (!TextUtils.isEmpty(h.a())) {
                    map2.put("iid", h.a());
                }
                if (!TextUtils.isEmpty(h.d())) {
                    map2.put(Api.KEY_DEVICE_ID, h.d());
                }
                if (level == Level.L0) {
                    String b3 = h.b();
                    if (!TextUtils.isEmpty(b3)) {
                        map2.put(Api.KEY_OPEN_UDID, b3);
                    }
                }
            }
            if (level == Level.L0) {
                e.a(context2, map2, b2, r);
            }
        }
        e.a(b2, context2, r);
        com.bytedance.bdinstall.e_.c p = this.d.p();
        if (p != null) {
            p.a(map2);
        }
    }

    public void a(String str, String str2, Level level) {
        if (level == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        int i = AnonymousClass1.a[level.ordinal()];
        if (i == 1) {
            this.f.put(str, str2);
        } else {
            if (i != 2) {
                return;
            }
            this.e.put(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ApiParamsUtil.java */
    /* renamed from: com.bytedance.bdinstall.f$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Level.values().length];
            a = iArr;
            try {
                iArr[Level.L0.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Level.L1.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public void a(String str, Level level) {
        if (level == null || TextUtils.isEmpty(str)) {
            return;
        }
        int i = AnonymousClass1.a[level.ordinal()];
        if (i == 1) {
            this.f.remove(str);
        } else {
            if (i != 2) {
                return;
            }
            this.e.remove(str);
        }
    }

    private boolean a(Context context, ai aiVar, boolean z, ah ahVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!z) {
            return (ahVar == null || TextUtils.isEmpty(ahVar.d()) || TextUtils.isEmpty(ahVar.a())) ? false : true;
        }
        boolean z2 = this.b;
        if (!z2 && (z2 = com.bytedance.bdinstall.l_.j.a(context2, aiVar).getBoolean("_install_started_v2", false))) {
            this.b = true;
        }
        return z2;
    }

    private void a(Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        map2.put("os", com.bytedance.bdinstall.l_.p.D() ? "harmony" : "android");
        try {
            if (com.bytedance.bdinstall.l_.p.D()) {
                map2.put("sub_os_api", String.valueOf(com.bytedance.bdinstall.l_.u.a("hw_sc.build.os.apiversion")));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private static void a(Map<String, String> map, Map<String, String> map2, boolean z) {
        Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map3 != null) {
            try {
                if (map3.isEmpty()) {
                    return;
                }
                Iterator it = map3.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (entry != null) {
                        String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        String str2 = (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && (!z || !map4.containsKey(str))) {
                            map4.put(str, str2);
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
    }
}
