package com.bytedance.android.livesdk.performance.b;

import com.bytedance.android.live.core.utils.t;
import com.bytedance.android.livesdk.chatroom.i;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.performance.LivePerformanceManager;
import com.bytedance.android.livesdk.performance.LiveRoomNumberCounter;
import com.bytedance.android.livesdk.performance.PerformanceCacheData;
import com.bytedance.android.livesdk.performance.b.a;
import com.bytedance.android.livesdk.performance.c.b;
import com.bytedance.android.livesdk.performance.c.c;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.performance.IStallCallback;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: LoadStallManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private c a;
    private LivePerformanceManager b;
    private volatile boolean c = false;
    private long d = -1;
    private PerformanceCacheData e = new PerformanceCacheData();
    private Runnable f = new Runnable() { // from class: com.bytedance.android.livesdk.performance.b.a.1
        @Override // java.lang.Runnable
        public void run() {
            if (a.this.c) {
                a.this.c();
            }
        }
    };
    private IStallCallback g = new AnonymousClass2();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LoadStallManager.java */
    /* renamed from: com.bytedance.android.livesdk.performance.b.a$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class AnonymousClass2 implements IStallCallback {
        @Override // com.bytedance.android.livesdkapi.performance.IStallCallback
        public void onBlockReady(long j, int i, long j2) {
        }

        AnonymousClass2() {
        }

        @Override // com.bytedance.android.livesdkapi.performance.IStallCallback
        public void onFpsReady(double d, JSONObject jSONObject) {
            final long currentTimeMillis = System.currentTimeMillis() - a.this.d;
            a.this.e.a(d, jSONObject);
            a.this.e.f(a.this.a.b());
            a.this.e.a(currentTimeMillis);
            a.this.b.runOnUIThread(new Runnable() { // from class: com.bytedance.android.livesdk.performance.b.-$$Lambda$a$2$2tseXADjdSZ_q2dC-l1_zb7hpFA
                @Override // java.lang.Runnable
                public final void run() {
                    a.AnonymousClass2.this.a(currentTimeMillis);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(long j) {
            a.this.d(j);
            a.this.d = -1L;
            a.this.c = false;
        }
    }

    public a(LivePerformanceManager livePerformanceManager, b bVar) {
        this.b = livePerformanceManager;
        this.a = new c(bVar);
    }

    private boolean a() {
        return ((Long) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_LOAD_STALL_MONITOR_DURATION.getValue(), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue() > 0;
    }

    public void a(long j) {
        if (!a() || this.c) {
            return;
        }
        this.c = true;
        this.e.ap();
        c(j);
        this.d = System.currentTimeMillis();
        this.b.startMonitorFps("load_stall");
        this.a.a();
        b();
    }

    public void b(long j) {
        if (a() && this.c && j == this.e.getF()) {
            t.a().removeCallbacks(this.f);
            c();
        }
    }

    private void b() {
        t.a().removeCallbacks(this.f);
        t.a().postDelayed(this.f, ((Long) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_LOAD_STALL_MONITOR_DURATION.getValue(), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        this.b.stopMonitorFps("load_stall", this.g);
        this.b.releaseFpsMonitor("load_stall");
    }

    private void c(long j) {
        this.e.d(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(long j) {
        Room room;
        HashMap hashMap = new HashMap();
        hashMap.put("is_first_start", this.e.aq() <= 1 ? "1" : Room.USER_FROM_TIMELINE);
        hashMap.put(Api.KEY_DURATION, String.valueOf(j));
        hashMap.put("avg_fps", String.valueOf(this.e.getY()));
        hashMap.put("video_stall_count", String.valueOf(this.e.getAq()));
        hashMap.put("video_stall_duration", String.valueOf(this.e.getAr()));
        hashMap.put("total_drop_count", String.valueOf(this.e.getAp()));
        hashMap.put("total_drop_time", String.valueOf(this.e.getAo()));
        hashMap.put("ui_stall_count", String.valueOf(this.e.getAp()));
        hashMap.put("ui_stall_duration", String.valueOf(this.e.getAo()));
        hashMap.put("video_ui_total_stall_rate", String.valueOf(this.e.getZ()));
        hashMap.put("ui_total_stall_rate", String.valueOf(this.e.getAa()));
        hashMap.put("video_total_stall_rate", String.valueOf(this.e.getAb()));
        hashMap.put("ui_slight_stall_rate", String.valueOf(this.e.getAc()));
        hashMap.put("ui_moderate_stall_rate", String.valueOf(this.e.getAf()));
        hashMap.put("ui_serious_stall_rate", String.valueOf(this.e.getAi()));
        hashMap.put(IPerformanceManager.Stall.has_stall, String.valueOf(this.e.getAl()));
        hashMap.put("ui_stall_duration_sum", String.valueOf(this.e.getAr() + this.e.getAo()));
        hashMap.put("ui_stall_count_sum", String.valueOf(this.e.getAq() + this.e.getAp()));
        hashMap.put(IPerformanceManager.Params.room_id, String.valueOf(this.e.getF()));
        hashMap.put(IPerformanceManager.Params.draw_room_count, String.valueOf(LiveRoomNumberCounter.b()));
        this.e.am();
        i a = i.b.a((com.bytedance.ies.sdk.widgets.a) null, this.e.getF());
        if (a != null && (room = (Room) ZeusTransformUtils.preCheckCast(a.a().a(), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            this.e.a(room.getStreamType());
        }
        hashMap.put(IPerformanceManager.Params.room_type, this.e.getD());
        h.a().a("livesdk_performance_load_stall", hashMap, new Object[0]);
    }
}
