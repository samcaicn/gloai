package com.bytedance.android.livesdk.performance.d;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.bc;
import com.bytedance.android.livesdk.performance.PerformanceCacheData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.live.datacontext.DataContexts;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nonnull;

/* compiled from: SlardarPerfReporter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class j {
    private long a;
    private long b;

    public void a(Map<String, String> map, PerformanceCacheData performanceCacheData) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 == null || performanceCacheData == null) {
            return;
        }
        this.a++;
        if (b(map2, performanceCacheData)) {
            map2.put("base_collection_count", String.valueOf(this.a));
            if (performanceCacheData.getB()) {
                com.bytedance.android.live.core.c.f.a("ttlive_performance_monitor_base_anchor", 0, new HashMap(map2));
            } else {
                com.bytedance.android.live.core.c.f.a("ttlive_performance_monitor_base_audience", 0, new HashMap(map2));
            }
            this.b = System.currentTimeMillis();
        }
    }

    private boolean b(Map<String, String> map, PerformanceCacheData performanceCacheData) {
        bc bcVar;
        if (((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || performanceCacheData == null || (bcVar = (bc) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PERFORMANCE_LOG_CONSTRAINT_CONFIG.getValue(), bc.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis() - this.b;
        if ((bcVar.g() != 0 && currentTimeMillis >= bcVar.g() * 1000) || a(bcVar, performanceCacheData.getB())) {
            return true;
        }
        long m = performanceCacheData.getM();
        if (bcVar.c() != 0 && m > bcVar.c()) {
            return true;
        }
        double j = performanceCacheData.getJ();
        if (j == 0.0d) {
            j = performanceCacheData.getK() / 8.0d;
        }
        if (bcVar.a() != 0.0d && j > bcVar.a()) {
            return true;
        }
        double l = performanceCacheData.getL();
        if (bcVar.d() == 0.0f || l <= bcVar.d()) {
            return bcVar.b() != 0.0f && performanceCacheData.getY() < bcVar.b();
        }
        return true;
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
