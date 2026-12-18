package com.lynx.tasm;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.tasm.base.TraceEvent;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: TimingHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class s {
    public r a;
    public String b;
    private final a c;
    private final Map<String, Long> d;
    private final Map<String, Map<String, Long>> e;
    private final Map<String, Long> f;
    private WeakReference<com.lynx.tasm.behavior.j> g;

    /* compiled from: TimingHandler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        public long a = 0;
        public long b = 0;
        public long c = 0;
        public long d = 0;
        public long e = 0;

        public Map<String, Long> a() {
            HashMap hashMap = new HashMap();
            hashMap.put("open_time", Long.valueOf(this.a));
            hashMap.put("container_init_start", Long.valueOf(this.b));
            hashMap.put("container_init_end", Long.valueOf(this.c));
            hashMap.put("prepare_template_start", Long.valueOf(this.d));
            hashMap.put("prepare_template_end", Long.valueOf(this.e));
            return hashMap;
        }
    }

    public s(com.lynx.tasm.behavior.j jVar) {
        com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = new a();
        this.d = new HashMap();
        this.e = new HashMap();
        this.f = new HashMap();
        this.g = new WeakReference<>(jVar2);
    }

    public void a() {
        com.lynx.tasm.utils.k.b(new Runnable() { // from class: com.lynx.tasm.s.1
            @Override // java.lang.Runnable
            public void run() {
                s.this.d.clear();
                s.this.e.clear();
                s.this.f.clear();
            }
        });
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            TraceEvent.a(1L, "FirstContentfulPaint", "#0CCE6A");
            a("setup_draw_end", System.currentTimeMillis(), (String) null);
        } else {
            TraceEvent.a(1L, str, "#0CCE6A");
            a("update_draw_end", System.currentTimeMillis(), str);
        }
    }

    public void a(final String str, final long j, final String str2) {
        com.lynx.tasm.utils.k.b(new Runnable() { // from class: com.lynx.tasm.s.2
            @Override // java.lang.Runnable
            public void run() {
                String str3 = str;
                if (str3 == null || j == 0) {
                    return;
                }
                if (str3.startsWith("setup_")) {
                    s.this.a(str.replace("setup_", ""), j);
                    return;
                }
                if (str.startsWith("update_")) {
                    s.this.b(str.replace("update_", ""), j, str2);
                    return;
                }
                if (str.equals("prepare_template_start") && s.this.c.d == 0) {
                    s.this.c.d = j;
                } else if (str.equals("prepare_template_end") && s.this.c.e == 0) {
                    s.this.c.e = j;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, long j) {
        this.d.put(str, Long.valueOf(j));
        if (this.d.containsKey("draw_end") && this.d.containsKey("load_app_end")) {
            long longValue = ((Long) ZeusTransformUtils.preCheckCast(this.d.get("draw_end"), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue();
            long longValue2 = ((Long) ZeusTransformUtils.preCheckCast(this.d.get("load_app_end"), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue();
            if (this.c.d > 0) {
                long j2 = longValue - this.c.d;
                long max = Math.max(longValue, longValue2) - this.c.d;
                this.f.put("fcp", Long.valueOf(j2));
                this.f.put("tti", Long.valueOf(max));
            }
            if (this.d.containsKey("load_template_start")) {
                long longValue3 = ((Long) ZeusTransformUtils.preCheckCast(this.d.get("load_template_start"), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue();
                long j3 = longValue - longValue3;
                long max2 = Math.max(longValue, longValue2) - longValue3;
                this.f.put("lynx_fcp", Long.valueOf(j3));
                this.f.put("lynx_tti", Long.valueOf(max2));
            }
            c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str, long j, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        if (!this.e.containsKey(str2)) {
            this.e.put(str2, new HashMap());
        }
        Map<String, Long> map = (Map) ZeusTransformUtils.preCheckCast(this.e.get(str2), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map.containsKey(str)) {
            return;
        }
        map.put(str, Long.valueOf(j));
        if (str.endsWith("draw_end")) {
            if (str2.equals("__lynx_timing_actual_fmp")) {
                if (this.c.d > 0) {
                    this.f.put("actual_fmp", Long.valueOf(j - this.c.d));
                }
                if (this.d.containsKey("load_template_start")) {
                    this.f.put("lynx_actual_fmp", Long.valueOf(j - ((Long) ZeusTransformUtils.preCheckCast(this.d.get("load_template_start"), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue()));
                }
            }
            a(map, str2);
        }
    }

    private void c() {
        com.lynx.tasm.behavior.j jVar = (com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(this.g.get(), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (jVar == null) {
            return;
        }
        n f = jVar.f();
        if (f != null) {
            glide.b(b());
        }
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        javaOnlyArray.pushMap(d());
        jVar.a("lynx.performance.timing.onSetup", javaOnlyArray);
    }

    private void a(Map<String, Long> map, String str) {
        Map<String, Long> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.lynx.tasm.behavior.j jVar = (com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(this.g.get(), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (jVar == null) {
            return;
        }
        n f = jVar.f();
        if (f != null) {
            glide.a(b(), map2, str);
        }
        JavaOnlyMap d = d();
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.putMap(str, JavaOnlyMap.a(map2));
        d.put("update_timings", javaOnlyMap);
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        javaOnlyArray.pushMap(d);
        jVar.a("lynx.performance.timing.onUpdate", javaOnlyArray);
    }

    public HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("url", TextUtils.isEmpty(this.b) ? "" : this.b);
        hashMap.put("thread_strategy", Integer.valueOf(this.a.a()));
        hashMap.put("metrics", this.f);
        hashMap.put("setup_timing", this.d);
        hashMap.put("update_timings", this.e);
        hashMap.put("extra_timing", this.c.a());
        return hashMap;
    }

    private JavaOnlyMap d() {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.put("url", TextUtils.isEmpty(this.b) ? "" : this.b);
        javaOnlyMap.put("thread_strategy", Integer.valueOf(this.a.a()));
        javaOnlyMap.put("metrics", JavaOnlyMap.a(this.f));
        javaOnlyMap.put("setup_timing", JavaOnlyMap.a(this.d));
        javaOnlyMap.put("update_timings", e());
        javaOnlyMap.put("extra_timing", JavaOnlyMap.a(this.c.a()));
        return javaOnlyMap;
    }

    private JavaOnlyMap e() {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        Iterator<Map.Entry<String, Map<String, Long>>> it = this.e.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            javaOnlyMap.putMap((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), JavaOnlyMap.a((Map) ZeusTransformUtils.preCheckCast(entry.getValue(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
        }
        return javaOnlyMap;
    }

    public void a(long j) {
        if (j != 0) {
            a("prepare_template_start", j, (String) null);
        }
    }

    public void b(long j) {
        if (j != 0) {
            a("prepare_template_end", j, (String) null);
        }
    }

    public void a(final a aVar) {
        com.lynx.tasm.utils.k.b(new Runnable() { // from class: com.lynx.tasm.s.3
            @Override // java.lang.Runnable
            public void run() {
                s.this.c.a = aVar.a;
                s.this.c.b = aVar.b;
                s.this.c.c = aVar.c;
                if (aVar.d > 0) {
                    s.this.c.d = aVar.d;
                }
                if (aVar.e > 0) {
                    s.this.c.e = aVar.e;
                }
            }
        });
    }
}
