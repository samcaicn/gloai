package com.bytedance.android.livesdk.performance;

import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.performance.f;
import com.bytedance.android.livesdkapi.degrade.BaseDegradeTask;
import com.bytedance.android.livesdkapi.degrade.IDegradeManager;
import com.bytedance.android.livesdkapi.degrade.IDegradeMonitor;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: LiveDegradeStrategyManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e implements IDegradeManager {
    private a a;
    private a b;
    private int c = -1;
    private boolean d = false;
    private boolean e = false;
    private boolean f = false;
    private boolean g = false;
    private boolean h = false;
    private long i = -1;
    private long j = -1;
    private Map<Integer, BaseDegradeTask> k = new ConcurrentHashMap();
    private final IDegradeMonitor l = new IDegradeMonitor() { // from class: com.bytedance.android.livesdk.performance.e.1
        @Override // com.bytedance.android.livesdkapi.degrade.IDegradeMonitor
        public void updateDegradeMonitor(Map<String, String> map, int i, boolean z, boolean z2) {
            com.bytedance.android.livesdk.log.h.a().a(z ? "livesdk_performance_monitor_biz_recover" : "livesdk_performance_monitor_biz_degrade", a((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i, z), new Object[0]);
        }

        @Override // com.bytedance.android.livesdkapi.degrade.IDegradeMonitor
        public void updateNotifyMonitor(Map<String, String> map, int i, boolean z, boolean z2) {
            com.bytedance.android.livesdk.log.h.a().a(z ? "livesdk_performance_monitor_recover_notify" : "livesdk_performance_monitor_degrade_notify", a((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i, z), new Object[0]);
        }

        private Map<String, String> a(Map<String, String> map, int i, boolean z) {
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            HashMap hashMap = new HashMap();
            if (!z) {
                if (i == 1) {
                    hashMap.put("degrade_level", "serious");
                } else if (i == 2) {
                    hashMap.put("degrade_level", "critical");
                } else if (i == 11) {
                    hashMap.put("degrade_level", "low_battery");
                }
            }
            if (map2 != null) {
                hashMap.putAll(map2);
            }
            return hashMap;
        }
    };

    public e() {
        a();
    }

    public void a() {
        com.bytedance.android.live.m.e.a(IDegradeManager.class, this);
        this.a = new a(1);
        this.b = new a(2);
    }

    public void a(PerformanceCacheData performanceCacheData) {
        if (performanceCacheData == null || !g()) {
            return;
        }
        int m = performanceCacheData.getM();
        int r = performanceCacheData.getR();
        this.d = m <= 30 && !(r == 2 || r == 4 || r == 5);
        boolean h = h();
        double aa = performanceCacheData.getAa();
        float c = performanceCacheData.getC();
        if (this.e) {
            if (!h) {
                this.e = false;
                if (this.i < 0) {
                    this.i = System.currentTimeMillis();
                    return;
                }
                return;
            }
            if (!this.d) {
                if (this.i < 0) {
                    this.i = System.currentTimeMillis();
                }
                if (d()) {
                    b(11);
                    return;
                }
                return;
            }
            this.i = -1L;
            return;
        }
        boolean a2 = this.b.a(c, aa);
        boolean a3 = this.a.a(c, aa);
        if (c()) {
            if (this.f) {
                if (a2) {
                    this.i = -1L;
                    return;
                }
                if (a3) {
                    a(1);
                    this.a.a();
                    this.i = -1L;
                    this.f = false;
                    this.g = true;
                    return;
                }
                if (this.i < 0) {
                    this.i = System.currentTimeMillis();
                }
                if (d()) {
                    b(11);
                    return;
                }
                return;
            }
            if (a2) {
                a(2);
                this.b.a();
                this.a.a();
                this.i = -1L;
                this.f = true;
                this.g = false;
                return;
            }
            if (a3) {
                this.i = -1L;
                return;
            }
            if (this.i < 0) {
                this.i = System.currentTimeMillis();
            }
            if (d()) {
                b(11);
                return;
            }
            return;
        }
        if (h && this.d) {
            if (this.j < 0) {
                this.j = System.currentTimeMillis();
            }
            if (b()) {
                a(11);
                this.e = true;
                this.i = -1L;
                this.g = false;
                this.f = false;
            }
        } else {
            this.j = -1L;
        }
        if (!this.e) {
            if (a2) {
                a(2);
                this.i = -1L;
                this.b.a();
                this.a.a();
                this.f = true;
            } else if (a3) {
                a(1);
                this.i = -1L;
                this.a.a();
                this.g = true;
            }
        }
        if (!d() || this.h) {
            return;
        }
        b(11);
    }

    public boolean b() {
        return this.j > 0 && System.currentTimeMillis() - this.j >= 15000;
    }

    private boolean d() {
        return this.i > 0 && System.currentTimeMillis() - this.i >= e();
    }

    private long e() {
        f fVar = (f) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_DEGRADE_THRESHOLD_SETTING.getValue(), f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (fVar == null) {
            return 60000L;
        }
        long j = fVar.d;
        if (j > 0) {
            return j;
        }
        return 60000L;
    }

    public boolean c() {
        return this.g || this.f;
    }

    private void a(int i) {
        this.h = false;
        com.bytedance.android.livesdk.ak.a.a().a(new d(true, i));
        this.c = i;
        Iterator<Integer> it = this.k.keySet().iterator();
        while (it.hasNext()) {
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(it.next(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            try {
                BaseDegradeTask baseDegradeTask = (BaseDegradeTask) ZeusTransformUtils.preCheckCast(this.k.get(num), BaseDegradeTask.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (baseDegradeTask != null) {
                    if (i == 1) {
                        baseDegradeTask.onTriggerDegradeOne(i, new HashMap(), this.l);
                    } else if (i == 2) {
                        baseDegradeTask.onTriggerDegradeTwo(i, new HashMap(), this.l);
                    } else if (i == 11) {
                        baseDegradeTask.onTriggerLowPowerMode(i, new HashMap(), this.l);
                    }
                }
            } catch (Exception e) {
                com.bytedance.android.live.core.b.a.e("IDegradeManager", "触发降级时发生异常：type = " + num + "; message = " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    private void b(int i) {
        this.h = true;
        f();
        this.c = i;
        Iterator<Integer> it = this.k.keySet().iterator();
        while (it.hasNext()) {
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(it.next(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            try {
                BaseDegradeTask baseDegradeTask = (BaseDegradeTask) ZeusTransformUtils.preCheckCast(this.k.get(num), BaseDegradeTask.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (baseDegradeTask != null) {
                    baseDegradeTask.onRecoverAllFeatures(new HashMap(), this.l);
                }
            } catch (Exception e) {
                com.bytedance.android.live.core.b.a.e("IDegradeManager", "恢复功能时发生异常：type = " + num + "; message = " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    private void f() {
        this.g = false;
        this.f = false;
        this.e = false;
    }

    private boolean g() {
        return ((f) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_DEGRADE_THRESHOLD_SETTING.getValue(), f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a;
    }

    private boolean h() {
        return ((f) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_DEGRADE_THRESHOLD_SETTING.getValue(), f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c;
    }

    @Override // com.bytedance.android.livesdkapi.degrade.IDegradeManager
    public void registerDegradeTask(int i, BaseDegradeTask baseDegradeTask) {
        this.k.put(Integer.valueOf(i), baseDegradeTask);
    }

    @Override // com.bytedance.android.livesdkapi.degrade.IDegradeManager
    public void unregisterDegradeTask(int i) {
        if (this.k.containsKey(Integer.valueOf(i))) {
            this.k.remove(Integer.valueOf(i));
        }
    }

    @Override // com.bytedance.android.livesdkapi.degrade.IDegradeManager
    public int getCurrentDegradeLevel() {
        return this.c;
    }

    /* compiled from: LiveDegradeStrategyManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        private int a;
        private long b = -1;
        private long c = -1;

        public a(int i) {
            this.a = i;
        }

        public boolean a(float f, double d) {
            if (f <= f()) {
                this.b = -1L;
            } else if (this.b <= 0) {
                this.b = System.currentTimeMillis();
            }
            if (d <= e()) {
                this.c = -1L;
            } else if (this.c <= 0) {
                this.c = System.currentTimeMillis();
            }
            return b();
        }

        private boolean b() {
            boolean z = this.b > 0 && System.currentTimeMillis() - this.b >= d();
            boolean z2 = this.c > 0 && System.currentTimeMillis() - this.c >= d();
            if (c() == 1) {
                if (z || z2) {
                    return true;
                }
            } else if (z && z2) {
                return true;
            }
            return false;
        }

        public void a() {
            this.c = -1L;
            this.b = -1L;
        }

        private int c() {
            int i;
            f.a g = g();
            if (g != null && (i = g.b) >= 0 && i <= 1) {
                return i;
            }
            return 0;
        }

        private long d() {
            f.a g = g();
            if (g == null) {
                return 60000L;
            }
            long j = g.a;
            if (j > 0) {
                return j;
            }
            return 60000L;
        }

        private double e() {
            f.a g = g();
            if (g == null) {
                return 0.009999999776482582d;
            }
            float f = g.d;
            if (((f) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_DEGRADE_THRESHOLD_SETTING.getValue(), f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b) {
                f = Math.max(f, 0.01f);
            }
            return f;
        }

        private float f() {
            f.a g = g();
            if (g == null) {
                return 40.0f;
            }
            float f = g.e;
            return ((f) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_DEGRADE_THRESHOLD_SETTING.getValue(), f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b ? Math.max(f, 40.0f) : f;
        }

        private f.a g() {
            int i = this.a;
            if (i == 1) {
                return ((f) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_DEGRADE_THRESHOLD_SETTING.getValue(), f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e;
            }
            if (i == 2) {
                return ((f) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_DEGRADE_THRESHOLD_SETTING.getValue(), f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).f;
            }
            return null;
        }
    }
}
