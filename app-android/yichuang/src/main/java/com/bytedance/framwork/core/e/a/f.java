package com.bytedance.framwork.core.e.a;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.framwork.core.e.a.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: LogSender.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f implements com.bytedance.framwork.core.e.b.b {
    private static AtomicInteger c = new AtomicInteger(0);
    private AtomicLong a;
    private ConcurrentLinkedQueue<b> b;
    private long d;

    private f() {
        this.a = new AtomicLong(0L);
        this.b = new ConcurrentLinkedQueue<>();
    }

    public static f a() {
        return a.a;
    }

    public void b() {
        com.bytedance.framwork.core.e.b.a.a().a(this);
    }

    @Override // com.bytedance.framwork.core.e.b.b
    public void onTimeEvent(long j) {
        if (j - this.d >= 90000) {
            try {
                c();
            } catch (Throwable th) {
                com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "onTimeEvent", th);
            }
            this.d = System.currentTimeMillis();
        }
    }

    public void a(List<com.bytedance.framwork.core.e.a.b> list) {
        int i;
        List<com.bytedance.framwork.core.e.a.b> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            if (d.a().i()) {
                if (k.d()) {
                    com.bytedance.framwork.core.e.a.c.d.c("APM-SDK", "stop collect log");
                }
                d(list2);
                return;
            }
            byte[] b2 = b(list2);
            if (b2 == null) {
                d(list2);
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            boolean z = false;
            if (currentTimeMillis - this.a.get() >= 5000) {
                this.a.set(currentTimeMillis);
                if (d.a().f() && com.bytedance.a.a.f.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(k.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                    z = i.a().a(b2);
                    i = 1;
                } else {
                    i = 0;
                }
                if (k.d()) {
                    com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "sendDirect:isReportLogEnable " + d.a().f() + " :sendResult " + z);
                }
            } else {
                i = 0;
            }
            if (!z) {
                long a2 = d.a().a(i);
                long currentTimeMillis2 = System.currentTimeMillis() + a2;
                boolean a3 = g.a().a(b2, i, currentTimeMillis2);
                if (k.d()) {
                    com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "saveFile:Result:" + a3 + " " + i + " " + a2);
                }
                if (!a3) {
                    this.b.add(new b(b2, i, currentTimeMillis2));
                    if (this.b.size() > 10) {
                        this.b.poll();
                    }
                }
            }
            d(list2);
        } catch (Throwable th) {
            com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "sendLog", th);
        }
    }

    private void c() {
        if (com.bytedance.a.a.f.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(k.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) && d.a().f()) {
            if (k.d()) {
                com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "trigger send.");
            }
            d();
            if (k.c()) {
                e();
            }
        }
    }

    private void d() {
        if (this.b.isEmpty()) {
            return;
        }
        b bVar = null;
        for (Object obj : this.b.toArray()) {
            b bVar2 = (b) ZeusTransformUtils.preCheckCast(obj, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (bVar2.b > d.a().d()) {
                this.b.remove(bVar2);
            } else if (bVar2.b <= 0 || System.currentTimeMillis() - bVar2.c > 0) {
                bVar = bVar2;
                break;
            }
        }
        if (bVar == null && this.b.size() > 0) {
            bVar = (b) ZeusTransformUtils.preCheckCast(this.b.peek(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (bVar == null) {
            return;
        }
        if (k.d()) {
            com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "sendMemory");
        }
        if (i.a().a(bVar.a)) {
            this.b.remove(bVar);
        } else {
            bVar.b++;
            bVar.c = d.a().a(bVar.b) + System.currentTimeMillis();
        }
    }

    private void e() {
        File b2 = g.a().b();
        if (b2 == null || !b2.exists()) {
            return;
        }
        if (i.a().a(com.bytedance.a.a.b.a(b2))) {
            if (k.d()) {
                com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "sendFile: success");
            }
            g.a().a(b2);
            return;
        }
        g.b b3 = g.a().b(b2);
        int a2 = b3 != null ? b3.a() + 1 : 0;
        long a3 = d.a().a(a2) + System.currentTimeMillis();
        g.a().a(b2, a2, a3);
        if (k.d()) {
            com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "sendfile error retry count:" + b2.getName() + "  " + a2 + " nextRetryTime:" + a3);
        }
    }

    private byte[] b(List<com.bytedance.framwork.core.e.a.b> list) {
        try {
            Map<String, List<c>> c2 = c((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            a(c2);
            JSONArray b2 = b(c2);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("list", b2);
            if (k.d()) {
                com.bytedance.framwork.core.e.a.c.d.b("APM-SDK", "request : " + jSONObject.toString());
            }
            return com.bytedance.a.a.g.a(jSONObject.toString());
        } catch (Throwable th) {
            com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "LogSender serialize failed.", th);
            return null;
        }
    }

    private void a(Map<String, List<c>> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (k.d()) {
            com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "sendLog: input sendList merged into " + map2.size() + " group(s)");
            Iterator it = map2.keySet().iterator();
            int i = 0;
            while (it.hasNext()) {
                List list = (List) ZeusTransformUtils.preCheckCast(map2.get((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "----------------");
                JSONObject a2 = com.bytedance.framwork.core.e.a.a.a.a().a(((c) ZeusTransformUtils.preCheckCast(list.get(0), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c(), ((c) ZeusTransformUtils.preCheckCast(list.get(0), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b());
                StringBuilder sb = new StringBuilder();
                sb.append("group ");
                int i2 = i + 1;
                sb.append(i);
                sb.append(" aid ");
                sb.append(((c) ZeusTransformUtils.preCheckCast(list.get(0), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c());
                sb.append(" headerId ");
                sb.append(((c) ZeusTransformUtils.preCheckCast(list.get(0), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b());
                sb.append(" header:");
                sb.append(a2);
                com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", sb.toString());
                for (int i3 = 0; i3 < list.size(); i3++) {
                    com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "  log[" + i3 + "]=" + ((c) ZeusTransformUtils.preCheckCast(list.get(i3), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).toString());
                }
                com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "----------------");
                i = i2;
            }
        }
    }

    private Map<String, List<c>> c(List<com.bytedance.framwork.core.e.a.b> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        HashMap hashMap = new HashMap();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Iterator<c> it2 = ((com.bytedance.framwork.core.e.a.b) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.framwork.core.e.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b().iterator();
            while (it2.hasNext()) {
                c cVar = (c) ZeusTransformUtils.preCheckCast(it2.next(), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                String str = cVar.b() + "_" + cVar.c();
                List list3 = (List) ZeusTransformUtils.preCheckCast(hashMap.get(str), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (list3 == null) {
                    list3 = new ArrayList();
                    hashMap.put(str, list3);
                }
                list3.add(cVar);
            }
        }
        return hashMap;
    }

    private JSONArray b(Map<String, List<c>> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        JSONArray jSONArray = new JSONArray();
        Iterator it = map2.keySet().iterator();
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            List list = (List) ZeusTransformUtils.preCheckCast(map2.get(str), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!com.bytedance.a.a.e.a(list)) {
                JSONArray jSONArray2 = new JSONArray();
                for (int i = 0; i < list.size(); i++) {
                    try {
                        JSONObject jSONObject = new JSONObject(new String(((c) ZeusTransformUtils.preCheckCast(list.get(i), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a()));
                        a(jSONObject);
                        jSONArray2.put(jSONObject);
                    } catch (Exception e) {
                        com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "toJSON", e);
                    }
                }
                JSONObject a2 = com.bytedance.framwork.core.e.a.a.a.a().a(((c) ZeusTransformUtils.preCheckCast(list.get(0), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c(), ((c) ZeusTransformUtils.preCheckCast(list.get(0), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b());
                if (a2 == null) {
                    if (k.d()) {
                        com.bytedance.framwork.core.e.a.c.d.b("APM-SDK", "HeaderInfo null for key " + str);
                    }
                } else {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("data", jSONArray2);
                        jSONObject2.put(Api.KEY_HEADER, a2);
                        jSONArray.put(jSONObject2);
                    } catch (Exception e2) {
                        com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "toJSON", e2);
                    }
                }
            }
        }
        return jSONArray;
    }

    private void a(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("_debug_self");
        if (optJSONObject == null) {
            try {
                optJSONObject = new JSONObject();
                jSONObject.put("_debug_self", optJSONObject);
            } catch (Exception unused) {
                return;
            }
        }
        optJSONObject.put("debug_sender_number", c.getAndIncrement());
    }

    private void d(List<com.bytedance.framwork.core.e.a.b> list) {
        Iterator it = ((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            com.bytedance.framwork.core.e.a.b bVar = (com.bytedance.framwork.core.e.a.b) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.framwork.core.e.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            try {
                if (bVar.c() != null) {
                    com.bytedance.a.a.b.b(bVar.c());
                }
            } catch (Exception unused) {
                com.bytedance.framwork.core.e.a.c.d.b("APM-SDK", "delete LogFile's source File failed. logFile=" + bVar.c());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LogSender.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b {
        byte[] a;
        int b;
        long c;

        b(byte[] bArr, int i, long j) {
            this.a = bArr;
            this.b = i;
            this.c = j;
        }
    }

    /* compiled from: LogSender.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class a {
        private static final f a = new f();
    }
}
