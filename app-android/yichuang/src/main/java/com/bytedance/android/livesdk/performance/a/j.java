package com.bytedance.android.livesdk.performance.a;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.bc;
import com.bytedance.android.livesdk.utils.bg;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.live.datacontext.DataContexts;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nonnull;

/* compiled from: SlardarLogReporter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
final class j {
    private long a;
    private long b;
    private long c;
    private long d;

    public void a(Map<String, String> map, boolean z) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a++;
        if (a(map2, false, z)) {
            map2.put("base_collection_count", String.valueOf(this.a));
            if (z) {
                com.bytedance.android.live.core.c.f.a("ttlive_performance_monitor_base_anchor", 0, new HashMap(map2));
            } else {
                com.bytedance.android.live.core.c.f.a("ttlive_performance_monitor_base_audience", 0, new HashMap(map2));
            }
            this.c = System.currentTimeMillis();
        }
    }

    private boolean a(Map<String, String> map, boolean z, boolean z2) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        bc bcVar = (bc) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PERFORMANCE_LOG_CONSTRAINT_CONFIG.getValue(), bc.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bcVar == null) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis() - (z ? this.d : this.c);
        if ((bcVar.g() == 0 || currentTimeMillis < bcVar.g() * 1000) && !a(bcVar, z2)) {
            return z ? b(map2, bcVar) : a(map2, bcVar);
        }
        return true;
    }

    private boolean a(Map<String, String> map, bc bcVar) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        long a = bg.a((String) ZeusTransformUtils.preCheckCast(map2.get("pss_app_usage"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (bcVar.c() != 0 && a > bcVar.c()) {
            return true;
        }
        double b = bg.b((String) ZeusTransformUtils.preCheckCast(map2.get(IPerformanceManager.CPU.cpu_rate), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (b == 0.0d) {
            b = bg.b((String) ZeusTransformUtils.preCheckCast(map2.get(IPerformanceManager.CPU.cpu_speed), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) / 8.0d;
        }
        if (bcVar.a() == 0.0d || b <= bcVar.a()) {
            return bcVar.d() != 0.0f && bg.a((String) ZeusTransformUtils.preCheckCast(map2.get(IPerformanceManager.GPU.gpu_usage), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0.0f) > bcVar.d();
        }
        return true;
    }

    public void b(Map<String, String> map, boolean z) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b++;
        if (a(map2, true, z)) {
            map2.put("fps_collection_count", String.valueOf(this.b));
            if (z) {
                com.bytedance.android.live.core.c.f.a("ttlive_performance_monitor_fps_anchor", 0, new HashMap(map2));
            } else {
                com.bytedance.android.live.core.c.f.a("ttlive_performance_monitor_fps_audience", 0, new HashMap(map2));
            }
            this.d = System.currentTimeMillis();
        }
    }

    private boolean b(Map<String, String> map, bc bcVar) {
        return bcVar.b() != 0.0f && bg.a((String) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get("avg_fps"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0.0f) < bcVar.b();
    }

    private boolean a(@Nonnull bc bcVar, boolean z) {
        Room room;
        User owner;
        String id = ((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().a().getId();
        if (!CollectionUtils.isEmpty(bcVar.f()) && bcVar.f().contains(id)) {
            return true;
        }
        if (!z) {
            com.bytedance.android.livesdk.chatroom.i iVar = (com.bytedance.android.livesdk.chatroom.i) ZeusTransformUtils.preCheckCast(DataContexts.a(com.bytedance.android.livesdk.chatroom.i.class), com.bytedance.android.livesdk.chatroom.i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            id = (iVar == null || (room = (Room) ZeusTransformUtils.preCheckCast(iVar.a().a(), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || (owner = room.getOwner()) == null) ? "" : owner.getId();
        }
        return !CollectionUtils.isEmpty(bcVar.e()) && bcVar.e().contains(id);
    }
}
