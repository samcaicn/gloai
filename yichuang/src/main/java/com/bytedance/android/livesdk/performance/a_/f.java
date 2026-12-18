package com.bytedance.android.livesdk.performance.a_;

import com.bytedance.android.livesdk.config.LiveInitSettingKeys;
import com.bytedance.android.livesdk.performance.PerformanceCacheData;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: JsonPerformanceReporter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f {
    private final ArrayList<com.bytedance.android.livesdk.performance.b> a = new ArrayList<>();
    private final ArrayList<com.bytedance.android.livesdk.performance.b> b = new ArrayList<>();
    private j c = new j();
    private com.bytedance.android.livesdk.performance.i d;

    public f(com.bytedance.android.livesdk.performance.i iVar) {
        this.d = iVar;
        a();
    }

    public void a() {
        this.a.add(new i());
        this.a.add(new b());
        this.a.add(new e());
        this.a.add(new g());
        this.a.add(new m());
        this.a.add(new l());
        this.a.add(new c());
        this.a.add(new a());
        this.a.add(new d());
        this.a.add(new h(this.d));
        this.b.add(new i());
        this.b.add(new k());
        this.b.add(new h(this.d));
    }

    public void a(PerformanceCacheData performanceCacheData) {
        if (b()) {
            HashMap hashMap = new HashMap();
            Iterator<com.bytedance.android.livesdk.performance.b> it = this.a.iterator();
            while (it.hasNext()) {
                ((com.bytedance.android.livesdk.performance.b) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.performance.b_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(hashMap, performanceCacheData);
            }
            com.bytedance.android.livesdk.log.h.a().a("livesdk_performance_monitor_base", hashMap, new Object[0]);
            this.c.a(hashMap, performanceCacheData.getB());
        }
    }

    public void b(PerformanceCacheData performanceCacheData) {
        if (b()) {
            HashMap hashMap = new HashMap();
            Iterator<com.bytedance.android.livesdk.performance.b> it = this.b.iterator();
            while (it.hasNext()) {
                ((com.bytedance.android.livesdk.performance.b) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.performance.b_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(hashMap, performanceCacheData);
            }
            com.bytedance.android.livesdk.log.h.a().a("livesdk_performance_monitor_fps", hashMap, new Object[0]);
            this.c.b(hashMap, performanceCacheData.getB());
        }
    }

    private boolean b() {
        return LiveInitSettingKeys.get_LIVE_PERFORMANCE_SETTING().enableReportV1;
    }
}
