package com.bytedance.ies.web.jsbridge2;

import android.net.Uri;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.ies.web.jsbridge2.TimeLineEvent;
import com.bytedance.ies.web.jsbridge2.n;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PermissionConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class af {
    private Map<String, List<b>> a;
    private final LruCache<String, c> b;
    private final n.a c;
    private final String d;
    private volatile boolean e;

    /* compiled from: PermissionConfig.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c {
        public ah a = ah.PUBLIC;
        public Set<String> b = new HashSet();
        public Set<String> c = new HashSet();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public af(String str, int i, n.a aVar, Executor executor, JSONObject jSONObject, List<TimeLineEvent> list) {
        n.a aVar2 = (n.a) ZeusTransformUtils.wrapperContextForParams(aVar, n.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Executor executor2 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List<TimeLineEvent> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = new ConcurrentHashMap();
        this.e = false;
        this.d = str;
        if (i <= 0) {
            this.b = new LruCache<>(16);
        } else {
            this.b = new LruCache<>(i);
        }
        this.c = aVar2;
        if (jSONObject == null) {
            aVar2.a(c(str), new n.a.InterfaceC0070a(this, list2, executor2) { // from class: com.bytedance.ies.web.jsbridge2.af.1
                final /* synthetic */ List a;
                final /* synthetic */ Executor b;
                final /* synthetic */ af c;

                {
                    List list3 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    Executor executor3 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor2, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.c = this;
                    this.a = list3;
                    this.b = executor3;
                }
            });
        } else {
            update(jSONObject, list2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void update(JSONObject jSONObject, List<TimeLineEvent> list) {
        a(jSONObject, (List<TimeLineEvent>) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.c.a(c(this.d), jSONObject.toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c a(String str, List<TimeLineEvent> list) {
        List<TimeLineEvent> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Uri parse = Uri.parse(str);
        String scheme = parse.getScheme();
        String authority = parse.getAuthority();
        String builder = new Uri.Builder().scheme(scheme).authority(authority).path(parse.getPath()).toString();
        c cVar = new c();
        if (authority == null || authority.isEmpty()) {
            TimeLineEvent.a.a().a(TimeLineEvent.b.p, TimeLineEvent.b.h).a(TimeLineEvent.b.az, list2);
            cVar.a = ah.PUBLIC;
            return cVar;
        }
        c cVar2 = (c) ZeusTransformUtils.preCheckCast(this.b.get(builder), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (cVar2 != null) {
            TimeLineEvent.a.a().a(TimeLineEvent.b.g, TimeLineEvent.b.K).a(TimeLineEvent.b.A, cVar2.a.toString()).a(TimeLineEvent.b.B, cVar2.b.toString()).a(TimeLineEvent.b.C, cVar2.c.toString()).a(TimeLineEvent.b.aE, list2);
            return cVar2;
        }
        c b2 = b(builder, list2);
        TimeLineEvent.a.a().a(TimeLineEvent.b.g, TimeLineEvent.b.L).a(TimeLineEvent.b.ax, list2);
        return b2;
    }

    private void a(JSONObject jSONObject, List<TimeLineEvent> list) {
        List<TimeLineEvent> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            TimeLineEvent.a a2 = TimeLineEvent.a.a();
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            JSONObject jSONObject2 = jSONObject.getJSONObject("content");
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                JSONArray jSONArray = jSONObject2.getJSONArray(str);
                CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                for (int i = 0; i < jSONArray.length(); i++) {
                    copyOnWriteArrayList.add(a(jSONArray.getJSONObject(i)));
                }
                concurrentHashMap.put(str, copyOnWriteArrayList);
                a2.a(jSONObject.getString(Api.KEY_CHANNEL), Long.valueOf(jSONObject.getLong("package_version")));
            }
            this.a = concurrentHashMap;
            a2.a(TimeLineEvent.b.an, list2);
        } catch (JSONException e) {
            j.b("Parse configurations failed, response: " + jSONObject.toString(), e);
            if (list2 != null) {
                TimeLineEvent.a.a().a(TimeLineEvent.b.G, e.getClass().getSimpleName()).a(TimeLineEvent.b.H, e.getMessage()).a(TimeLineEvent.b.e, jSONObject.toString()).a(TimeLineEvent.b.ao, list2);
            }
        }
        this.b.evictAll();
        this.e = true;
    }

    private c b(String str, List<TimeLineEvent> list) throws a {
        List<TimeLineEvent> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        c cVar = new c();
        Uri parse = Uri.parse(str);
        String scheme = parse.getScheme();
        String authority = parse.getAuthority();
        String a2 = a(authority);
        if (TextUtils.isEmpty(scheme) || TextUtils.isEmpty(authority) || a2 == null) {
            this.b.put(str, cVar);
            return cVar;
        }
        List<b> b2 = b(a2);
        TimeLineEvent.a.a().a(TimeLineEvent.b.q, a2).a(TimeLineEvent.b.m, b2 == null ? TimeLineEvent.b.h : Integer.valueOf(b2.size())).a(TimeLineEvent.b.aF, list2);
        if (b2 == null) {
            cVar.a = ah.PUBLIC;
            this.b.put(str, cVar);
            return cVar;
        }
        Iterator<b> it = b2.iterator();
        while (it.hasNext()) {
            b bVar = (b) ZeusTransformUtils.preCheckCast(it.next(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (bVar.a.matcher(str).find()) {
                if (bVar.b.compareTo(cVar.a) >= 0) {
                    cVar.a = bVar.b;
                }
                cVar.b.addAll(bVar.c);
                cVar.c.addAll(bVar.d);
            }
        }
        this.b.put(str, cVar);
        TimeLineEvent.a.a().a(TimeLineEvent.b.g, TimeLineEvent.b.N).a(TimeLineEvent.b.A, cVar.a.toString()).a(TimeLineEvent.b.B, cVar.b.toString()).a(TimeLineEvent.b.C, cVar.c.toString()).a(TimeLineEvent.b.aG, list2);
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PermissionConfig.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a extends IllegalStateException {
        /* JADX INFO: Access modifiers changed from: package-private */
        public a(String str) {
            super(str);
        }
    }

    public static String a(String str) {
        String[] split;
        int length;
        if (str == null || (length = (split = str.split("[.]")).length) < 2) {
            return null;
        }
        if (length == 2) {
            return str;
        }
        return split[length - 2] + "." + split[length - 1];
    }

    public List<b> b(String str) throws a {
        if (!this.e) {
            throw new a("Permission config is outdated!");
        }
        return (List) ZeusTransformUtils.preCheckCast(this.a.get(str), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private static b a(JSONObject jSONObject) throws JSONException {
        b bVar = new b();
        bVar.a = Pattern.compile(jSONObject.getString("pattern"));
        bVar.b = ah.a(jSONObject.getString("group"));
        bVar.c = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("included_methods");
        if (optJSONArray != null) {
            for (int i = 0; i < optJSONArray.length(); i++) {
                bVar.c.add(optJSONArray.getString(i));
            }
        }
        bVar.d = new ArrayList();
        JSONArray optJSONArray2 = jSONObject.optJSONArray("excluded_methods");
        if (optJSONArray2 != null) {
            for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                bVar.d.add(optJSONArray2.getString(i2));
            }
        }
        return bVar;
    }

    private static String c(String str) {
        return "com.bytedance.ies.web.jsbridge2.PermissionConfig." + str;
    }

    /* compiled from: PermissionConfig.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b {
        public Pattern a;
        public ah b;
        public List<String> c;
        public List<String> d;

        public String toString() {
            return "RemoteConfig{pattern=" + this.a + ", permissionGroup=" + this.b + ", includedMethods=" + this.c + ", excludedMethods=" + this.d + '}';
        }
    }
}
