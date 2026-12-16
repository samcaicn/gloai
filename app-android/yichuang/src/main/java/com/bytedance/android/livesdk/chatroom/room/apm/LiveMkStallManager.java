package com.bytedance.android.livesdk.chatroom.room.apm;

import android.util.Log;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.performance.LivePerformanceManager;
import com.bytedance.android.livesdk.performance.c.c;
import com.bytedance.android.livesdk.performance.g;
import com.bytedance.android.livesdk.performance.j;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdk.utils.k;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.performance.IStallCallback;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import org.json.JSONObject;

/* compiled from: LiveMkStallManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 12\u00020\u0001:\u00011B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0018\u001a\u00020\bJ@\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u001bH\u0002J\u0018\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00172\b\u0010%\u001a\u0004\u0018\u00010\u0013J\u0018\u0010&\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00172\b\u0010%\u001a\u0004\u0018\u00010\u0013J\u0018\u0010'\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00172\b\u0010%\u001a\u0004\u0018\u00010\u0013J<\u0010(\u001a\u00020#2\u0006\u0010%\u001a\u00020\u00172\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010)\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010\u00132\b\u0010+\u001a\u0004\u0018\u00010\u00132\u0006\u0010$\u001a\u00020\u0017J\b\u0010,\u001a\u00020#H\u0002J\u000e\u0010-\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0017J<\u0010.\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00172\b\u0010%\u001a\u0004\u0018\u00010\u00132\b\u0010*\u001a\u0004\u0018\u00010\u00132\u0006\u0010)\u001a\u00020\b2\u0010\b\u0002\u0010/\u001a\n\u0012\u0004\u0012\u00020#\u0018\u000100R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\b0\u0012j\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\b`\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0012j\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013`\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/room/apm/LiveMkStallManager;", "", "livePerformanceManager", "Lcom/bytedance/android/livesdk/performance/LivePerformanceManager;", "livePlayerStallManager", "Lcom/bytedance/android/livesdk/performance/playerstall/LivePlayerStallManager;", "(Lcom/bytedance/android/livesdk/performance/LivePerformanceManager;Lcom/bytedance/android/livesdk/performance/playerstall/LivePlayerStallManager;)V", "isMonitoring", "", "getLivePerformanceManager", "()Lcom/bytedance/android/livesdk/performance/LivePerformanceManager;", "getLivePlayerStallManager", "()Lcom/bytedance/android/livesdk/performance/playerstall/LivePlayerStallManager;", "livePlayerStallMonitor", "Lcom/bytedance/android/livesdk/performance/playerstall/LivePlayerStallMonitor;", "performanceData", "Lcom/bytedance/android/livesdk/performance/PerformanceCacheData;", "readyRecords", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "reportParams", "startTime", "", "enable", "isDataValid", "fps", "", "uiStallCountSum", "uiStallDurationSum", "videoStallCount", "videoStallDuration", "uiRate", "totalRate", "notifyP1WidgetLoaded", "", "roomId", "duration", "notifyP2WidgetLoaded", "notifyWidgetLoaded", "prepareReportData", "isP0", "type", "p0Duration", "sendLog", "start", "stop", "onReady", "Lkotlin/Function0;", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.room.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveMkStallManager {
    public static final a a = new a(null);
    private volatile boolean b;
    private long c;
    private final j d;
    private final c e;
    private final HashMap<String, String> f;
    private volatile HashMap<String, Boolean> g;
    private final LivePerformanceManager h;
    private final com.bytedance.android.livesdk.performance.c.b i;

    public LiveMkStallManager(LivePerformanceManager livePerformanceManager, com.bytedance.android.livesdk.performance.c.b bVar) {
        l.d(livePerformanceManager, "livePerformanceManager");
        l.d(bVar, "livePlayerStallManager");
        this.h = livePerformanceManager;
        this.i = bVar;
        this.d = new j();
        this.e = new c(bVar);
        this.f = new HashMap<>();
        this.g = new HashMap<>();
    }

    public final void a(long j) {
        if (!a() || this.b) {
            return;
        }
        this.b = true;
        j jVar = this.d;
        jVar.ap();
        jVar.d(j);
        this.f.clear();
        this.g.clear();
        this.c = System.currentTimeMillis();
        this.h.startMonitorFps("mk_stall");
        this.e.a();
    }

    public final void a(long j, String str, String str2, boolean z, Function0<ab> function0) {
        Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        if (a() && this.b && j == this.d.ak()) {
            this.h.stopMonitorFps("mk_stall", (IStallCallback) ZeusTransformUtils.preCheckCast(new b(this, z, function02, str2, str, j), IStallCallback.class, "com.byted.broadcast.lite"));
            this.h.releaseFpsMonitor("mk_stall");
        } else if (function02 != null) {
        }
    }

    /* compiled from: LiveMkStallManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0016J\u001a\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u000e"}, d2 = {"com/bytedance/android/livesdk/chatroom/room/apm/LiveMkStallManager$stop$1", "Lcom/bytedance/android/livesdkapi/performance/IStallCallback;", "onBlockReady", "", "blockTime", "", "blockCount", "", "totalTime", "onFpsReady", "fps", "", "dropFrame", "Lorg/json/JSONObject;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.b.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements IStallCallback {
        final /* synthetic */ LiveMkStallManager a;
        final /* synthetic */ boolean b;
        final /* synthetic */ Function0 c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ long f;

        public void onBlockReady(long blockTime, int blockCount, long totalTime) {
        }

        /* compiled from: LiveMkStallManager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.room.b.a$b$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class a extends m implements Function0<ab> {
            final /* synthetic */ long b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(long j) {
                super(0);
                this.b = j;
            }

            public /* synthetic */ Object invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                b.this.a.a(this.b, b.this.a.d, b.this.b, b.this.d, b.this.e, b.this.f);
                ((Map) ZeusTransformUtils.preCheckCast(b.this.a.g, Map.class, "com.byted.broadcast.lite")).put(String.valueOf(b.this.f), true);
            }
        }

        b(LiveMkStallManager liveMkStallManager, boolean z, Function0 function0, String str, String str2, long j) {
            Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
            this.a = liveMkStallManager;
            this.b = z;
            this.c = function02;
            this.d = str;
            this.e = str2;
            this.f = j;
        }

        public void onFpsReady(double fps, JSONObject dropFrame) {
            long currentTimeMillis = System.currentTimeMillis() - this.a.c;
            this.a.d.a(fps, dropFrame);
            this.a.d.f(this.a.e.b());
            if (currentTimeMillis > 0) {
                this.a.d.a(currentTimeMillis);
            }
            this.a.c = 0L;
            if (!this.b) {
                this.a.b = false;
                Function0 function0 = this.c;
                if (function0 != null) {
                }
            }
            ay.a(0L, false, false, (Function0) ZeusTransformUtils.preCheckCast(new a(currentTimeMillis), Function0.class, "com.byted.broadcast.lite"), 7, (Object) null);
        }
    }

    public final void a(long j, String str) {
        if (a() && this.b && j == this.d.ak()) {
            Map map = (Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, "com.byted.broadcast.lite");
            if (str == null) {
                str = "";
            }
            map.put("p1_duration", str);
        }
    }

    public final void b(long j, String str) {
        if (a() && this.b && j == this.d.ak()) {
            Map map = (Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, "com.byted.broadcast.lite");
            if (str == null) {
                str = "";
            }
            map.put("p2_duration", str);
        }
    }

    public final void c(long j, String str) {
        if (a() && this.b && j == this.d.ak()) {
            Map map = (Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, "com.byted.broadcast.lite");
            if (str == null) {
                str = "";
            }
            map.put("widget_duration", str);
            if (l.a((Boolean) ZeusTransformUtils.preCheckCast(this.g.get(String.valueOf(j)), Boolean.class, "com.byted.broadcast.lite"), true)) {
                j jVar = this.d;
                if (jVar != null) {
                    if (a(jVar.P(), this.d.ab() + this.d.Z(), this.d.aa() + this.d.ac(), this.d.Z(), this.d.aa(), this.d.R(), this.d.Q())) {
                        b();
                    }
                }
                this.b = false;
                return;
            }
            ((Map) ZeusTransformUtils.preCheckCast(this.g, Map.class, "com.byted.broadcast.lite")).put(String.valueOf(j), true);
        }
    }

    public final void a(long j, j jVar, boolean z, String str, String str2, long j2) {
        Room room;
        String str3 = str2;
        if (jVar == null || l.a(str3, "")) {
            return;
        }
        long Z = jVar.Z() + jVar.ab();
        float aa = jVar.aa() + jVar.ac();
        if (a(jVar.P(), Z, aa, jVar.Z(), jVar.aa(), jVar.R(), jVar.Q())) {
            ((Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, "com.byted.broadcast.lite")).put("is_first_start", jVar.aq() <= 1 ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
            ((Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, "com.byted.broadcast.lite")).put("stall_duration", String.valueOf(j));
            ((Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, "com.byted.broadcast.lite")).put("avg_fps", String.valueOf(jVar.P()));
            ((Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, "com.byted.broadcast.lite")).put("video_stall_count", String.valueOf(jVar.Z()));
            ((Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, "com.byted.broadcast.lite")).put("video_stall_duration", String.valueOf(jVar.aa()));
            ((Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, "com.byted.broadcast.lite")).put("ui_stall_count", String.valueOf(jVar.ab()));
            ((Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, "com.byted.broadcast.lite")).put("ui_stall_duration", String.valueOf(jVar.ac()));
            ((Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, "com.byted.broadcast.lite")).put("video_ui_total_stall_rate", String.valueOf(jVar.Q()));
            ((Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, "com.byted.broadcast.lite")).put("ui_total_stall_rate", String.valueOf(jVar.R()));
            ((Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, "com.byted.broadcast.lite")).put("video_total_stall_rate", String.valueOf(jVar.S()));
            ((Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, "com.byted.broadcast.lite")).put("ui_slight_stall_rate", String.valueOf(jVar.T()));
            ((Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, "com.byted.broadcast.lite")).put("ui_moderate_stall_rate", String.valueOf(jVar.U()));
            ((Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, "com.byted.broadcast.lite")).put("ui_serious_stall_rate", String.valueOf(jVar.V()));
            ((Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, "com.byted.broadcast.lite")).put("ui_stall_duration_sum", String.valueOf(aa));
            ((Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, "com.byted.broadcast.lite")).put("ui_stall_count_sum", String.valueOf(Z));
            ((Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, "com.byted.broadcast.lite")).put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(jVar.ak()));
            Map map = (Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, "com.byted.broadcast.lite");
            String valueOf = String.valueOf(g.a.a());
            l.b(valueOf, "java.lang.String.valueOf…mNumberCounter.roomCount)");
            map.put("draw_room_count", valueOf);
            jVar.am();
            RoomContext a2 = RoomContext.b.a(null, jVar.ak());
            if (a2 != null && (room = (Room) ZeusTransformUtils.preCheckCast(a2.a().a(), Room.class, "com.byted.broadcast.lite")) != null) {
                jVar.a(room.getStreamType());
            }
            ((Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, "com.byted.broadcast.lite")).put("room_type", jVar.an());
            ((Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, "com.byted.broadcast.lite")).put("type", str != null ? str : "");
            ((Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, "com.byted.broadcast.lite")).put("p0_duration", str3 != null ? str3 : "");
            if (!z) {
                ((Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, "com.byted.broadcast.lite")).put("p0_loaded", IHostAction.IBeautyValueChangeService.GENDER_MALE);
                ((Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, "com.byted.broadcast.lite")).put("p1_duration", str3 != null ? str3 : "");
                ((Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, "com.byted.broadcast.lite")).put("p2_duration", str3 != null ? str3 : "");
                Map map2 = (Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, "com.byted.broadcast.lite");
                if (str3 == null) {
                    str3 = "";
                }
                map2.put("widget_duration", str3);
                b();
                return;
            }
            ((Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, "com.byted.broadcast.lite")).put("p0_loaded", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
            if (l.a((Boolean) ZeusTransformUtils.preCheckCast(this.g.get(String.valueOf(j2)), Boolean.class, "com.byted.broadcast.lite"), true)) {
                b();
                this.b = false;
            }
        }
    }

    private final boolean a(float f, long j, float f2, long j2, float f3, float f4, float f5) {
        float f6 = 0;
        if (Float.compare(f, f6) <= 0 || j < 0 || Float.compare(f2, f6) < 0 || j2 < 0 || Float.compare(f3, f6) < 0) {
            return false;
        }
        float f7 = 1;
        return Float.compare(f4, f7) < 0 && Float.compare(f5, f7) < 0;
    }

    private final void b() {
        h.a().a("livesdk_mk_performance", (Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, "com.byted.broadcast.lite"), new Object[0]);
        if (k.a()) {
            Log.d("LiveMkStallManager", "p0已加载：" + ((String) ZeusTransformUtils.preCheckCast(this.f.get("p0_loaded"), String.class, "com.byted.broadcast.lite")) + ", p0耗时： " + ((String) ZeusTransformUtils.preCheckCast(this.f.get("p0_duration"), String.class, "com.byted.broadcast.lite")) + ", p1耗时：" + ((String) ZeusTransformUtils.preCheckCast(this.f.get("p1_duration"), String.class, "com.byted.broadcast.lite")) + ", p2耗时：" + ((String) ZeusTransformUtils.preCheckCast(this.f.get("p2_duration"), String.class, "com.byted.broadcast.lite")) + ", 所有耗时：" + ((String) ZeusTransformUtils.preCheckCast(this.f.get("widget_duration"), String.class, "com.byted.broadcast.lite")) + "\nFPS：" + ((String) ZeusTransformUtils.preCheckCast(this.f.get("avg_fps"), String.class, "com.byted.broadcast.lite")) + ", 卡顿次数：" + ((String) ZeusTransformUtils.preCheckCast(this.f.get("ui_stall_count_sum"), String.class, "com.byted.broadcast.lite")) + ", UI卡顿率：" + ((String) ZeusTransformUtils.preCheckCast(this.f.get("ui_total_stall_rate"), String.class, "com.byted.broadcast.lite")) + ", 流卡顿率：" + ((String) ZeusTransformUtils.preCheckCast(this.f.get("video_total_stall_rate"), String.class, "com.byted.broadcast.lite")) + "\n轻度卡顿率：" + ((String) ZeusTransformUtils.preCheckCast(this.f.get("ui_slight_stall_rate"), String.class, "com.byted.broadcast.lite")) + ", 中度卡顿率：" + ((String) ZeusTransformUtils.preCheckCast(this.f.get("ui_moderate_stall_rate"), String.class, "com.byted.broadcast.lite")) + ", 重度卡顿率：" + ((String) ZeusTransformUtils.preCheckCast(this.f.get("ui_serious_stall_rate"), String.class, "com.byted.broadcast.lite")));
        }
    }

    public final boolean a() {
        SettingKey<Integer> settingKey = LiveConfigSettingKeys.LIVE_ROOM_MK_DATA;
        l.b(settingKey, "LiveConfigSettingKeys.LIVE_ROOM_MK_DATA");
        return l.a(((Number) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Number.class, "com.byted.broadcast.lite")).intValue(), 0) > 0;
    }

    /* compiled from: LiveMkStallManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/room/apm/LiveMkStallManager$Companion;", "", "()V", "EVENT_NAME", "", "FPS_SCENE", "TAG", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.b.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
