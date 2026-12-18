package com.bytedance.android.livesdk.performance.d_;

import com.bytedance.android.livesdk.config.LiveInitSettingKeys;
import com.bytedance.android.livesdk.performance.PerformanceCacheData;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: PerformanceReporterV2.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class i {
    private com.bytedance.android.livesdk.performance.i c;
    private final ArrayList<com.bytedance.android.livesdk.performance.b> a = new ArrayList<>();
    private j b = new j();
    private boolean d = false;
    private boolean e = false;
    private long f = 0;

    public i(com.bytedance.android.livesdk.performance.i iVar) {
        this.c = iVar;
        a();
    }

    public void a() {
        this.a.add(new h());
        this.a.add(new b());
        this.a.add(new d());
        this.a.add(new e());
        this.a.add(new l());
        this.a.add(new m());
        this.a.add(new a());
        this.a.add(new k());
        this.a.add(new c());
        this.a.add(new g());
        this.a.add(new f(this.c));
    }

    public void a(PerformanceCacheData performanceCacheData) {
        if (b()) {
            this.d = true;
            c(performanceCacheData);
        }
    }

    public void b(PerformanceCacheData performanceCacheData) {
        if (b()) {
            this.e = true;
            c(performanceCacheData);
        }
    }

    private void c(PerformanceCacheData performanceCacheData) {
        if (this.d && this.e) {
            if (this.f % d(performanceCacheData) == 0) {
                HashMap hashMap = new HashMap();
                Iterator<com.bytedance.android.livesdk.performance.b> it = this.a.iterator();
                while (it.hasNext()) {
                    ((com.bytedance.android.livesdk.performance.b) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.performance.b_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(hashMap, performanceCacheData);
                }
                com.bytedance.android.livesdk.log.h.a().a("livesdk_performance_monitor_base_new", hashMap, new Object[0]);
                this.b.a(hashMap, performanceCacheData);
            }
            this.f++;
            this.d = false;
            this.e = false;
        }
    }

    private boolean b() {
        return LiveInitSettingKeys.get_LIVE_PERFORMANCE_SETTING().enableReportV2;
    }

    private long d(PerformanceCacheData performanceCacheData) {
        if (performanceCacheData == null || performanceCacheData.getB()) {
            return 1L;
        }
        long j = LiveInitSettingKeys.get_LIVE_PERFORMANCE_SETTING().sampleCountAudience;
        if (j >= 1) {
            return j;
        }
        return 1L;
    }
}
