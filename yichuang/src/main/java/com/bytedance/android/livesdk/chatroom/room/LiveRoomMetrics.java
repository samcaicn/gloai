package com.bytedance.android.livesdk.chatroom.room;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.performance.c;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.helper.d;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.player.aj;
import com.bytedance.android.livesdk.log.filter.v;
import com.bytedance.android.livesdk.log.filter.y;
import com.bytedance.android.livesdk.log.model.u;
import com.bytedance.android.livesdk.log.l;
import com.bytedance.android.livesdk.utils.LiveTypeUtils;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.model.live.EnterExtra;
import com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.roomplayer.EndReason;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.IRoomLifecycleObserver;
import com.bytedance.android.livesdkapi.roomplayer.RoomError;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.livesdkapi.ws.LiveWsManager;
import com.google.gson.reflect.TypeToken;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LiveRoomMetrics.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J \u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00170)2\b\b\u0002\u0010*\u001a\u00020\u0015H\u0002J\u0018\u0010+\u001a\u00020,2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u0015H\u0002J\b\u0010.\u001a\u00020,H\u0002J\u0010\u0010/\u001a\u00020,2\b\u00100\u001a\u0004\u0018\u00010\bJ\u0010\u00101\u001a\u00020,2\u0006\u00102\u001a\u00020\u0017H\u0002J\u0018\u00103\u001a\u00020,2\u0006\u00104\u001a\u00020\u00172\u0006\u00105\u001a\u000206H\u0002J*\u00107\u001a\u00020,2\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u00172\u0006\u00105\u001a\u0002062\b\u0010;\u001a\u0004\u0018\u00010<H\u0002J\u0006\u0010=\u001a\u00020,J\b\u0010>\u001a\u00020,H\u0002J\u0018\u0010?\u001a\u00020,2\u0006\u0010;\u001a\u00020<2\u0006\u00100\u001a\u00020@H\u0016J2\u0010A\u001a\u00020,2\u0006\u00105\u001a\u0002062\u0006\u0010:\u001a\u00020\u00172\u0006\u0010B\u001a\u00020\u00152\b\u0010;\u001a\u0004\u0018\u00010<2\u0006\u00108\u001a\u000209H\u0016J\b\u0010C\u001a\u00020,H\u0002J\u0014\u0010D\u001a\u00020,2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010FH\u0002J\b\u0010G\u001a\u00020,H\u0002J\u0006\u0010H\u001a\u00020,J\u0010\u0010I\u001a\u00020,2\u0006\u0010;\u001a\u00020<H\u0002J\u000e\u0010J\u001a\u00020,2\u0006\u0010K\u001a\u000206R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n \u0018*\u0004\u0018\u00010\u00170\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\u001d@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010!\u001a\n \u0018*\u0004\u0018\u00010\u00170\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\"\u001a\u00020#¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010'\u001a\n \u0018*\u0004\u0018\u00010\u00170\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006L"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/room/LiveRoomMetrics;", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomLifecycleObserver;", "session", "Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;", "hub", "Lcom/bytedance/android/livesdk/chatroom/room/LiveZygoteEventHub;", "(Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;Lcom/bytedance/android/livesdk/chatroom/room/LiveZygoteEventHub;)V", "args", "Landroid/os/Bundle;", "<set-?>", "Lcom/bytedance/android/livesdk/chatroom/helper/EnterRoomMonitor;", "enterRoomMonitor", "getEnterRoomMonitor", "()Lcom/bytedance/android/livesdk/chatroom/helper/EnterRoomMonitor;", "enterRoomTimeTracer", "Lcom/bytedance/android/livesdk/chatroom/helper/EnterRoomTimeTracer;", "getEnterRoomTimeTracer", "()Lcom/bytedance/android/livesdk/chatroom/helper/EnterRoomTimeTracer;", "setEnterRoomTimeTracer", "(Lcom/bytedance/android/livesdk/chatroom/helper/EnterRoomTimeTracer;)V", "hasInitEnterRoomMonitor", "", "logPb", "", "kotlin.jvm.PlatformType", "playerHub", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomEventHub;", "getPlayerHub", "()Lcom/bytedance/android/livesdkapi/roomplayer/IRoomEventHub;", "Lcom/bytedance/android/livesdk/player/LivePlayerMonitor;", "playerMonitor", "getPlayerMonitor", "()Lcom/bytedance/android/livesdk/player/LivePlayerMonitor;", "requestId", "roomLogger", "Lcom/bytedance/android/livesdk/chatroom/detail/LiveRoomLogger;", "getRoomLogger", "()Lcom/bytedance/android/livesdk/chatroom/detail/LiveRoomLogger;", "tryToStopTrace", "userFrom", "getPlayerEventMap", "", "isSuccess", "initEnterRoomMonitor", "", "focusInit", "initLoggers", "initRoomFilter", "enterExtra", "logPushCheckLiveState", "status", "logSlideSource", "anchorId", "roomId", "", "monitorEnterFailedForSafetyReason", "error", "Lcom/bytedance/android/livesdkapi/roomplayer/RoomError;", "userId", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "observePlayerHub", "observeWithinFragment", "onEnter", "Lcom/bytedance/android/livesdkapi/depend/model/live/EnterExtra;", "onExit", "fromNotification", "reportDouPlusEffectLog", "resetLoggers", "reason", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason;", "tryStopTrace", "updateEnterRoomMonitor", "updateRoomFilter", "updateStartTime", "startTime", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.room.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveRoomMetrics implements IRoomLifecycleObserver {
    private final Bundle a;
    private com.bytedance.android.livesdk.player.l b;
    private com.bytedance.android.livesdk.chatroom.helper.c c;
    private final com.bytedance.android.livesdk.chatroom.detail.d d;
    private com.bytedance.android.livesdk.chatroom.helper.d e;
    private boolean f;
    private final String g;
    private String h;
    private String i;
    private boolean j;
    private final RoomSession k;
    private final LiveZygoteEventHub l;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRoomMetrics.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Observer<Boolean> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: LiveRoomMetrics.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"logPerfMonitor", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.room.a$b$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass1 extends kotlin.jvm.internal.m implements Function0<ab> {
            AnonymousClass1() {
                super(0);
            }

            public /* synthetic */ Object invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                HashMap a = com.bytedance.android.live.core.performance.c.a("hasDefaultUrl", String.valueOf(LiveRoomMetrics.this.k.getP()));
                kotlin.jvm.internal.l.b(a, "hashMap");
                ((Map) ZeusTransformUtils.preCheckCast(a, Map.class, "com.byted.broadcast.lite")).put("enable_surface_view", "false");
                com.bytedance.android.live.core.performance.c.a(c.a.d, a);
                com.bytedance.android.live.core.performance.c.a(c.a.e, a);
                com.bytedance.android.live.core.performance.b.a().a(c.a.d.name(), a);
                com.bytedance.android.live.core.performance.b.a().a(c.a.e.name(), a);
            }
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            JSONObject statsLog;
            if (!kotlin.jvm.internal.l.a(bool, true)) {
                return;
            }
            ILivePlayerClient ah = LiveRoomMetrics.this.k.ah();
            if (ah != null && (statsLog = ah.getStatsLog()) != null) {
                kotlin.n[] nVarArr = new kotlin.n[2];
                nVarArr[0] = kotlin.t.a("video_codec", statsLog.optString("Codec_Type:"));
                nVarArr[1] = kotlin.t.a("hardware", kotlin.jvm.internal.l.a(statsLog.optString("Codec_Name:"), "hardware_codec") ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
                ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).onModuleStart("stream", ak.a(nVarArr));
            }
            com.bytedance.android.livesdk.log.h.a().a("live_first_play", LiveRoomMetrics.a(LiveRoomMetrics.this, false, 1, (Object) null), new Object[]{Room.class});
            LiveRoomMetrics.this.getE().a(d.b.first_frame);
            com.bytedance.android.livesdk.chatroom.helper.c c = LiveRoomMetrics.this.getC();
            c.b();
            c.a(com.bytedance.android.livesdk.chatroom.helper.c.a(c));
            c.c("duration");
            c.c("innerDuration");
            c.d();
            c.c();
            com.bytedance.android.livesdk.chatroom.detail.d d = LiveRoomMetrics.this.getD();
            d.r();
            d.a(true, false, null, LiveRoomMetrics.this.a.getBoolean("is_mic_room_refresh", false));
            d.m();
            d.C();
            com.bytedance.android.live.core.performance.c.a(c.a.d, com.bytedance.android.live.core.performance.c.a("hasDefaultUrl", String.valueOf(LiveRoomMetrics.this.k.getP())));
            com.bytedance.android.live.core.performance.c.a(c.a.e, com.bytedance.android.live.core.performance.c.a("hasDefaultUrl", String.valueOf(LiveRoomMetrics.this.k.getP())));
            HashMap hashMap = new HashMap((Map) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.performance.c.a("hasDefaultUrl", String.valueOf(LiveRoomMetrics.this.k.getP())), Map.class, "com.byted.broadcast.lite"));
            LiveWsManager liveWsManager = LiveWsManager.getInstance();
            kotlin.jvm.internal.l.b(liveWsManager, "LiveWsManager.getInstance()");
            boolean isWsConnected = liveWsManager.isWsConnected();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_message_fetch_type", String.valueOf(isWsConnected ? 1 : 0) + "");
            com.bytedance.android.live.core.performance.b.a().a(c.a.d.name(), hashMap);
            com.bytedance.android.live.core.performance.b.a().a(c.a.e.name(), com.bytedance.android.live.core.performance.c.a("hasDefaultUrl", String.valueOf(LiveRoomMetrics.this.k.getP())));
            new AnonymousClass1().a();
        }
    }

    /* compiled from: LiveRoomMetrics.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T> implements Observer<Boolean> {
        a() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            if (!kotlin.jvm.internal.l.a(bool, true)) {
                return;
            }
            LiveRoomMetrics.this.getE().a(d.b.playing);
            LiveRoomMetrics.this.j = true;
            LiveRoomMetrics.this.j();
        }
    }

    /* compiled from: LiveRoomMetrics.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lorg/json/JSONObject;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Observer<JSONObject> {
        c() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"));
        }

        public final void a(JSONObject jSONObject) {
            if (jSONObject == null || !kotlin.jvm.internal.l.a("first_frame", jSONObject.opt("event_key"))) {
                return;
            }
            LiveRoomMetrics.this.getE().a(jSONObject);
        }
    }

    /* compiled from: LiveRoomMetrics.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Observer<Boolean> {
        d() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            if (!kotlin.jvm.internal.l.a(bool, true)) {
                return;
            }
            LiveRoomMetrics.this.getD().B();
            LiveRoomMetrics.this.getE().a(d.b.start_pull_stream);
        }
    }

    /* compiled from: LiveRoomMetrics.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "error", "", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e<T> implements Observer<String> {
        e() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
        }

        public final void a(String str) {
            if (str != null) {
                LiveRoomMetrics.this.getE().b();
                String str2 = (String) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(GsonHelper.getDefault().fromJson(str, new a().getType()), Map.class, "com.byted.broadcast.lite")).get("error_code"), String.class, "com.byted.broadcast.lite");
                if (str2 != null) {
                    com.bytedance.android.livesdk.player.l b = LiveRoomMetrics.this.getB();
                    Integer valueOf = Integer.valueOf(str2);
                    kotlin.jvm.internal.l.b(valueOf, "Integer.valueOf(it)");
                    b.b(valueOf.intValue(), str, LiveRoomMetrics.this.k.getAl(), ar.a.a(LiveRoomMetrics.this.k.getZ()), LiveRoomMetrics.this.k.getR());
                }
                com.bytedance.android.livesdk.log.h.a().a("live_first_play", LiveRoomMetrics.this.a(false), new Object[]{Room.class});
            }
        }

        /* compiled from: LiveRoomMetrics.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u001a\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00020\u0001¨\u0006\u0004"}, d2 = {"com/bytedance/android/livesdk/chatroom/room/LiveRoomMetrics$observePlayerHub$5$type$1", "Lcom/google/gson/reflect/TypeToken;", "", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.room.a$e$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a extends TypeToken<Map<String, ? extends String>> {
            a() {
            }
        }
    }

    /* compiled from: LiveRoomMetrics.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f<T> implements Observer<Boolean> {
        f() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            com.bytedance.android.livesdk.log.h.a().a("live_block_start", LiveRoomMetrics.a(LiveRoomMetrics.this, false, 1, (Object) null), new Object[]{Room.class});
        }
    }

    /* compiled from: LiveRoomMetrics.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.a$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g<T> implements Observer<Boolean> {
        g() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            com.bytedance.android.livesdk.log.h.a().a("live_block_end", LiveRoomMetrics.a(LiveRoomMetrics.this, false, 1, (Object) null), new Object[]{Room.class});
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRoomMetrics.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.a$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h<T> implements Observer<Boolean> {
        h() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            if (bool != null) {
                LiveRoomMetrics.this.i();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRoomMetrics.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.a$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i<T> implements Observer<Room> {
        i() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Room) ZeusTransformUtils.preCheckCast(obj, Room.class, "com.byted.broadcast.lite"));
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x0119 A[Catch: JSONException -> 0x0150, TryCatch #0 {JSONException -> 0x0150, blocks: (B:3:0x0032, B:5:0x0081, B:6:0x0087, B:9:0x00a7, B:12:0x00b6, B:15:0x00c3, B:18:0x00d8, B:21:0x00fb, B:23:0x010d, B:28:0x0119, B:29:0x011c, B:31:0x012a, B:32:0x0130, B:34:0x013e, B:36:0x014c, B:51:0x00b2), top: B:2:0x0032 }] */
        /* JADX WARN: Removed duplicated region for block: B:31:0x012a A[Catch: JSONException -> 0x0150, TryCatch #0 {JSONException -> 0x0150, blocks: (B:3:0x0032, B:5:0x0081, B:6:0x0087, B:9:0x00a7, B:12:0x00b6, B:15:0x00c3, B:18:0x00d8, B:21:0x00fb, B:23:0x010d, B:28:0x0119, B:29:0x011c, B:31:0x012a, B:32:0x0130, B:34:0x013e, B:36:0x014c, B:51:0x00b2), top: B:2:0x0032 }] */
        /* JADX WARN: Removed duplicated region for block: B:40:0x0173  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x017e  */
        /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void a(com.bytedance.android.livesdkapi.depend.model.live.Room r10) {
            /*
                Method dump skipped, instructions count: 438
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.room.LiveRoomMetrics.i.a(com.bytedance.android.livesdkapi.depend.model.live.Room):void");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRoomMetrics.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.a$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j<T> implements Observer<Boolean> {
        j() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            LiveRoomMetrics.this.getD().p();
            LiveRoomMetrics.this.getD().d(LiveRoomMetrics.this.k.getAn());
            AudienceVideoResolutionManager.c("audience_quit");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRoomMetrics.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.a$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class k<T> implements Observer<Boolean> {
        k() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            if (kotlin.jvm.internal.l.a(bool, true)) {
                LiveRoomMetrics.this.getC().b("apiDuration");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRoomMetrics.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.a$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class l<T> implements Observer<Boolean> {
        l() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            LiveRoomMetrics.this.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRoomMetrics.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.a$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class m<T> implements Observer<Boolean> {
        m() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            if (!kotlin.jvm.internal.l.a(bool, true)) {
                return;
            }
            LiveRoomMetrics.this.getD().B();
            LiveRoomMetrics.this.getE().a(d.b.start_pull_stream);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRoomMetrics.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.a$o */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class o<T> implements Observer<Boolean> {
        o() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            LiveRoomMetrics.this.getE().a(LiveRoomMetrics.this.a);
            LiveRoomMetrics.this.getE().b(true);
            LiveRoomMetrics.this.getE().a(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRoomMetrics.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.a$p */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class p<T> implements Observer<Boolean> {
        p() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            MutableLiveData playerMediaError;
            MutableLiveData playerMediaError2;
            MutableLiveData playerMediaError3;
            String str;
            MutableLiveData playing;
            if (bool != null) {
                IRoomEventHub g = LiveRoomMetrics.this.g();
                String str2 = null;
                if (g != null && (playerMediaError3 = g.getPlayerMediaError()) != null && (str = (String) ZeusTransformUtils.preCheckCast(playerMediaError3.getValue(), String.class, "com.byted.broadcast.lite")) != null && kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
                    IRoomEventHub g2 = LiveRoomMetrics.this.g();
                    if (!kotlin.jvm.internal.l.a((g2 == null || (playing = g2.getPlaying()) == null) ? null : (Boolean) ZeusTransformUtils.preCheckCast(playing.getValue(), Boolean.class, "com.byted.broadcast.lite"), true)) {
                        LiveRoomMetrics.this.getB().a(LiveRoomMetrics.this.k.getAl());
                        LiveRoomMetrics.this.getB().a(new aj(113, "room cancel", LiveRoomMetrics.this.k.getAl()));
                        LiveRoomMetrics.this.getD().s();
                        return;
                    } else {
                        LiveRoomMetrics.this.getD().a(true, 0, (String) null);
                        LiveRoomMetrics.this.getD().s();
                        return;
                    }
                }
                com.bytedance.android.livesdk.chatroom.detail.d d = LiveRoomMetrics.this.getD();
                IRoomEventHub g3 = LiveRoomMetrics.this.g();
                d.a(false, 104, (g3 == null || (playerMediaError2 = g3.getPlayerMediaError()) == null) ? null : (String) ZeusTransformUtils.preCheckCast(playerMediaError2.getValue(), String.class, "com.byted.broadcast.lite"));
                com.bytedance.android.livesdk.player.l b = LiveRoomMetrics.this.getB();
                IRoomEventHub g4 = LiveRoomMetrics.this.g();
                if (g4 != null && (playerMediaError = g4.getPlayerMediaError()) != null) {
                    str2 = (String) ZeusTransformUtils.preCheckCast(playerMediaError.getValue(), String.class, "com.byted.broadcast.lite");
                }
                b.a(new aj(104, str2, LiveRoomMetrics.this.k.getAl()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRoomMetrics.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.a$q */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class q<T> implements Observer<Boolean> {
        q() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            if (kotlin.jvm.internal.l.a(bool, true)) {
                LiveRoomMetrics.this.getD().a(true, true, null, LiveRoomMetrics.this.a.getBoolean("is_mic_room_refresh", false));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRoomMetrics.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.a$r */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class r<T> implements Observer<Room> {
        r() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Room) ZeusTransformUtils.preCheckCast(obj, Room.class, "com.byted.broadcast.lite"));
        }

        public final void a(Room room) {
            if (room != null) {
                LiveRoomMetrics.this.getD().a(LiveRoomMetrics.this.k.getAl(), ar.a.a(LiveRoomMetrics.this.k.getZ()), room.isThirdParty, LiveRoomMetrics.this.k.getAm(), room.getLinkMicInfo());
                LiveRoomMetrics.this.getE().a(room.isScreenshot, room.isThirdParty);
                LiveRoomMetrics.this.getE().a(room.getStreamType());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRoomMetrics.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.a$s */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class s<T> implements Observer<String> {
        s() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
        }

        public final void a(String str) {
            if (str == null) {
                return;
            }
            int hashCode = str.hashCode();
            if (hashCode == 3529469) {
                if (str.equals("show")) {
                    LiveRoomMetrics.this.getD().y();
                }
            } else if (hashCode == 94750088 && str.equals("click")) {
                LiveRoomMetrics.this.getD().z();
            }
        }
    }

    public LiveRoomMetrics(RoomSession roomSession, LiveZygoteEventHub liveZygoteEventHub) {
        kotlin.jvm.internal.l.d(roomSession, "session");
        kotlin.jvm.internal.l.d(liveZygoteEventHub, "hub");
        this.k = roomSession;
        this.l = liveZygoteEventHub;
        Bundle ap = roomSession.getAp();
        this.a = ap;
        this.b = new com.bytedance.android.livesdk.player.l();
        this.c = new com.bytedance.android.livesdk.chatroom.helper.c();
        com.bytedance.android.livesdk.chatroom.helper.d dVar = new com.bytedance.android.livesdk.chatroom.helper.d();
        dVar.a(ap.getBoolean("live.intent.extra.EXTRA_LIVE_IS_SCREEN_SHOT"), ap.getBoolean("live.intent.extra.EXTRA_LIVE_IS_THIRD_PARTY"));
        this.e = dVar;
        String i2 = roomSession.getF().getI();
        this.g = i2;
        this.h = roomSession.getF().getJ();
        this.i = roomSession.getF().getK();
        String e2 = roomSession.getF().getE();
        String f2 = roomSession.getF().getF();
        String string = ap.getString("live.intent.extra.ROOM_LABELS", null);
        String b2 = roomSession.getF().getB();
        Bundle a2 = com.bytedance.android.livesdk.chatroom.h_.a(ap);
        a2 = a2 == null ? new Bundle() : a2;
        ap.getString("live.intent.extra.PRIVATE_INFO");
        Bundle bundle = ap.getBundle("live.intent.extra.BACK_PRE_ROOM_EXTRA");
        String g2 = roomSession.getF().getG();
        String string2 = ap.getString("scene_id");
        String c2 = roomSession.getF().getC();
        boolean z = ap.getBoolean("live.intent.extra.IS_THIRD_PARTY", false);
        ap.getBoolean("is_mic_room_refresh", false);
        com.bytedance.android.livesdk.chatroom.detail.d dVar2 = new com.bytedance.android.livesdk.chatroom.detail.d((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(roomSession.getAj(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), i2, this.h, this.i, string, b2, ap, a2, bundle, e2, f2);
        dVar2.a(roomSession.getAl(), ar.a.a(roomSession.getZ()), z, roomSession.getAm(), null);
        dVar2.a(g2);
        dVar2.c(string2);
        dVar2.d(c2);
        this.d = dVar2;
        a(a2);
        h();
    }

    /* renamed from: a, reason: from getter */
    public final com.bytedance.android.livesdk.player.l getB() {
        return this.b;
    }

    /* renamed from: b, reason: from getter */
    public final com.bytedance.android.livesdk.chatroom.helper.c getC() {
        return this.c;
    }

    /* renamed from: c, reason: from getter */
    public final com.bytedance.android.livesdk.chatroom.detail.d getD() {
        return this.d;
    }

    /* renamed from: d, reason: from getter */
    public final com.bytedance.android.livesdk.chatroom.helper.d getE() {
        return this.e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IRoomEventHub g() {
        return this.k.j();
    }

    public final void e() {
        MutableLiveData stallEnd;
        MutableLiveData stallStart;
        MutableLiveData playerMediaError;
        MutableLiveData playMonitorLog;
        LifecycleOwner ao = this.k.getAo();
        if (ao != null) {
            IRoomEventHub g2 = g();
            MutableLiveData playing = g2 != null ? g2.getPlaying() : null;
            if (!ZeusTransformUtils.instanceOf(playing, com.bytedance.ies.sdk.widgets.e.class)) {
                playing = null;
            }
            com.bytedance.ies.sdk.widgets.e eVar = (com.bytedance.ies.sdk.widgets.e) ZeusTransformUtils.preCheckCast(playing, com.bytedance.ies.sdk.widgets.e.class, "com.byted.broadcast.lite");
            if (eVar != null) {
                eVar.a(ao, (Observer) ZeusTransformUtils.preCheckCast(new a(), Observer.class, "com.byted.broadcast.lite"), true);
            }
            IRoomEventHub g3 = g();
            MutableLiveData firstFrame = g3 != null ? g3.getFirstFrame() : null;
            com.bytedance.ies.sdk.widgets.e eVar2 = (com.bytedance.ies.sdk.widgets.e) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(firstFrame, com.bytedance.ies.sdk.widgets.e.class) ? firstFrame : null, com.bytedance.ies.sdk.widgets.e.class, "com.byted.broadcast.lite");
            if (eVar2 != null) {
                eVar2.a(ao, (Observer) ZeusTransformUtils.preCheckCast(new b(), Observer.class, "com.byted.broadcast.lite"), true);
            }
            IRoomEventHub g4 = g();
            if (g4 != null && (playMonitorLog = g4.getPlayMonitorLog()) != null) {
                playMonitorLog.observe(ao, (Observer) ZeusTransformUtils.preCheckCast(new c(), Observer.class, "com.byted.broadcast.lite"));
            }
            this.l.t().observe(ao, (Observer) ZeusTransformUtils.preCheckCast(new d(), Observer.class, "com.byted.broadcast.lite"));
            IRoomEventHub g5 = g();
            if (g5 != null && (playerMediaError = g5.getPlayerMediaError()) != null) {
                playerMediaError.observe(ao, (Observer) ZeusTransformUtils.preCheckCast(new e(), Observer.class, "com.byted.broadcast.lite"));
            }
            IRoomEventHub g6 = g();
            if (g6 != null && (stallStart = g6.getStallStart()) != null) {
                stallStart.observe(ao, (Observer) ZeusTransformUtils.preCheckCast(new f(), Observer.class, "com.byted.broadcast.lite"));
            }
            IRoomEventHub g7 = g();
            if (g7 == null || (stallEnd = g7.getStallEnd()) == null) {
                return;
            }
            stallEnd.observe(ao, (Observer) ZeusTransformUtils.preCheckCast(new g(), Observer.class, "com.byted.broadcast.lite"));
        }
    }

    private final void h() {
        LifecycleOwner ao = this.k.getAo();
        if (ao != null) {
            this.l.a().observe(ao, (Observer) ZeusTransformUtils.preCheckCast(new h(), Observer.class, "com.byted.broadcast.lite"));
            this.l.k().observe(ao, (Observer) ZeusTransformUtils.preCheckCast(new l(), Observer.class, "com.byted.broadcast.lite"));
            this.l.t().observe(ao, (Observer) ZeusTransformUtils.preCheckCast(new m(), Observer.class, "com.byted.broadcast.lite"));
            this.l.c().observe(ao, (Observer) ZeusTransformUtils.preCheckCast(new n(), Observer.class, "com.byted.broadcast.lite"));
            this.l.g().observe(ao, (Observer) ZeusTransformUtils.preCheckCast(new o(), Observer.class, "com.byted.broadcast.lite"));
            this.l.v().observe(ao, (Observer) ZeusTransformUtils.preCheckCast(new p(), Observer.class, "com.byted.broadcast.lite"));
            this.l.o().observe(ao, (Observer) ZeusTransformUtils.preCheckCast(new q(), Observer.class, "com.byted.broadcast.lite"));
            this.l.b().observe(ao, (Observer) ZeusTransformUtils.preCheckCast(new r(), Observer.class, "com.byted.broadcast.lite"));
            this.l.n().observe(ao, (Observer) ZeusTransformUtils.preCheckCast(new s(), Observer.class, "com.byted.broadcast.lite"));
            this.l.h().observe(ao, (Observer) ZeusTransformUtils.preCheckCast(new i(), Observer.class, "com.byted.broadcast.lite"));
            this.l.i().observeForever((Observer) ZeusTransformUtils.preCheckCast(new j(), Observer.class, "com.byted.broadcast.lite"));
            this.l.x().observe(ao, (Observer) ZeusTransformUtils.preCheckCast(new k(), Observer.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRoomMetrics.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.a$n */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class n<T> implements Observer<Object> {
        n() {
        }

        public final void onChanged(Object obj) {
            LiveRoomMetrics.this.getB().c();
            LiveRoomMetrics.this.a("fetch_room_error");
            LiveRoomMetrics liveRoomMetrics = LiveRoomMetrics.this;
            liveRoomMetrics.a(IHostAction.IBeautyValueChangeService.GENDER_MALE, liveRoomMetrics.k.getAl());
        }
    }

    public void onEnter(Room room, EnterExtra enterExtra) {
        kotlin.jvm.internal.l.d(room, "room");
        kotlin.jvm.internal.l.d(enterExtra, "enterExtra");
        String ownerUserId = room.getOwnerUserId();
        kotlin.jvm.internal.l.b(ownerUserId, "room.ownerUserId");
        a(ownerUserId, room.getId());
        this.b.b();
        this.c.c("apiDuration");
        this.b.a(room.getId(), room.buildPullUrl());
        this.d.a(room);
        com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(u.class);
        if (!ZeusTransformUtils.instanceOf(a2, v.class)) {
            a2 = null;
        }
        v vVar = (v) ZeusTransformUtils.preCheckCast(a2, v.class, "com.byted.broadcast.lite");
        if (vVar != null) {
            vVar.a(new u(this.d.f()));
        }
        com.bytedance.android.livesdk.log.h.a().a("livesdk_room_enter_success", new Object[]{new com.bytedance.android.livesdk.log.model.s(), Room.class});
        IMicRoomService iMicRoomService = (IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
        if (iMicRoomService != null) {
            iMicRoomService.setLoyalAudience(!enterExtra.isOfficialChannel());
        }
        a(room);
        this.d.a(false, true, room, this.a.getBoolean("is_mic_room_refresh", false));
    }

    public void onExit(long roomId, String userId, boolean fromNotification, Room room, RoomError error) {
        StreamUrl streamUrl;
        Context context;
        kotlin.jvm.internal.l.d(userId, "userId");
        kotlin.jvm.internal.l.d(error, "error");
        EndReason reason = error.getReason();
        com.bytedance.android.livesdk.log.j b2 = com.bytedance.android.livesdk.log.j.b();
        StringBuilder sb = new StringBuilder();
        sb.append(reason != null ? reason.toString() : null);
        sb.append(" cause to room exit; id");
        sb.append(roomId);
        b2.b("ttlive_room_exit", sb.toString());
        String a2 = ar.a.a(this.k.getZ());
        RoomSession roomSession = this.k;
        String context2 = (roomSession == null || (context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(roomSession.getAj(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) ? null : context.toString();
        com.bytedance.android.livesdk.chatroom.helper.c cVar = this.c;
        RoomSession roomSession2 = this.k;
        cVar.a(error, "no support", context2, (roomSession2 != null ? Boolean.valueOf(roomSession2.a) : null).booleanValue());
        RoomSession roomSession3 = this.k;
        if (roomSession3 != null) {
            roomSession3.a = false;
        }
        if (kotlin.jvm.internal.l.a(reason, EndReason.PLAYER_ERROR.INSTANCE)) {
            this.j = false;
            this.d.a(false, 105, "ttplayer init failed");
            com.bytedance.android.livesdk.u.f.a("player error", 207, "frame_fail");
            this.b.a(105, "ttplayer init failed", roomId, a2, this.k.getR());
            this.b.a(new aj(105, "ttplayer init failed", roomId));
            a("pull_stream_error");
            this.e.b();
            com.bytedance.android.live.core.performance.c.a(c.a.d, com.bytedance.android.live.core.performance.c.a("error", "ttplayer init failed"));
            com.bytedance.android.live.core.performance.c.a(c.a.e, com.bytedance.android.live.core.performance.c.a("error", "ttplayer init failed"));
            com.bytedance.android.live.core.performance.b.a().b(c.a.d.name());
            com.bytedance.android.live.core.performance.b.a().b(c.a.e.name());
            return;
        }
        if (kotlin.jvm.internal.l.a(reason, EndReason.ENTER_FAILED.INSTANCE)) {
            int roomErrorCode = error.getRoomErrorCode();
            String str = roomErrorCode != 203 ? roomErrorCode != 205 ? null : "rd_enter_room_failed" : "rd_info_by_user_failed";
            if (str != null) {
                com.bytedance.android.livesdk.log.h.a().a(str, new Object[]{com.bytedance.android.livesdk.log.model.s.class, Room.class});
            }
            int errorCode = error.getErrorCode() != 0 ? error.getErrorCode() : 103;
            this.d.a(false, errorCode, error.getErrMsg());
            this.b.a(errorCode, error.getErrMsg(), roomId, a2, room != null ? room.buildPullUrl() : null);
            com.bytedance.android.livesdk.u.f.a(error.getErrMsg(), error.getErrorCode(), "frame_fail");
            a(error, userId, roomId, room);
            return;
        }
        if (ZeusTransformUtils.instanceOf(reason, EndReason.LIVE_END.class)) {
            if (fromNotification) {
                this.b.a(new aj(126, "leave for profile", roomId));
            } else {
                com.bytedance.android.livesdk.log.h.a().a("rd_enter_room_live_end", new Object[]{com.bytedance.android.livesdk.log.model.s.class, Room.class});
                this.b.a(new aj(107, "frame_fail", roomId));
                com.bytedance.android.livesdk.u.f.a("room finish", 201, "frame_fail");
            }
            a(this, (EndReason) null, 1, (Object) null);
            return;
        }
        if (ZeusTransformUtils.instanceOf(reason, EndReason.FETCH_FAILED.class)) {
            if (fromNotification) {
                this.b.a(new aj(126, "leave for profile", roomId));
                return;
            }
            JSONObject jSONObject = new JSONObject();
            if (room != null && (streamUrl = room.getStreamUrl()) != null) {
                try {
                    jSONObject.put("stream_url", GsonHelper.get().toJson(streamUrl));
                    jSONObject.put("log_id", com.bytedance.android.live.core.c.h.a().a(room));
                } catch (JSONException e2) {
                    e2.printStackTrace();
                    ab abVar = ab.a;
                } catch (Exception e3) {
                    e3.printStackTrace();
                    ab abVar2 = ab.a;
                }
            }
            this.b.a(new aj(108, "fetch failed because the pull_url isn't valid", jSONObject, roomId));
            com.bytedance.android.livesdk.u.f.a("pull url invalid", 204, "frame_fail");
            return;
        }
        if (kotlin.jvm.internal.l.a(reason, EndReason.EMPTY_URL.INSTANCE)) {
            this.b.a(new aj(109, "empty url", roomId));
            return;
        }
        if (kotlin.jvm.internal.l.a(reason, EndReason.PING_KICK_OUT.INSTANCE)) {
            this.b.a(new aj(118, "ping kick out", roomId));
            a(this, (EndReason) null, 1, (Object) null);
            return;
        }
        if (kotlin.jvm.internal.l.a(reason, EndReason.AUDIENCE_BAN.INSTANCE)) {
            this.b.a(new aj(131, "audience ban", roomId));
            a(this, (EndReason) null, 1, (Object) null);
            return;
        }
        if (kotlin.jvm.internal.l.a(reason, EndReason.PING_LOST_FOCUS.INSTANCE)) {
            this.b.a(new aj(120, "isn't resumed and lost audio", roomId));
            return;
        }
        if (kotlin.jvm.internal.l.a(reason, EndReason.MEDIA_END.INSTANCE)) {
            a(this, (EndReason) null, 1, (Object) null);
            return;
        }
        if (kotlin.jvm.internal.l.a(reason, EndReason.USER_CLOSE.INSTANCE)) {
            this.b.a(new aj(114, "user close", roomId));
            this.d.p();
            a(this, (EndReason) null, 1, (Object) null);
            return;
        }
        if (kotlin.jvm.internal.l.a(reason, EndReason.USER_KICK_OUT.INSTANCE)) {
            this.b.a(new aj(110, "this user is kicked out by other device", roomId));
            a(this, (EndReason) null, 1, (Object) null);
            return;
        }
        if (kotlin.jvm.internal.l.a(reason, EndReason.WATCHER_KIT_OUT.INSTANCE)) {
            new Handler(Looper.getMainLooper()).postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new t(roomId), Runnable.class, "com.byted.broadcast.lite"), 2500L);
            return;
        }
        if (kotlin.jvm.internal.l.a(reason, EndReason.JUMP_TO_OTHER.INSTANCE)) {
            a(this, (EndReason) null, 1, (Object) null);
            this.b.a(new aj(112, "jump to other room", roomId));
            AudienceVideoResolutionManager.a.g();
            return;
        }
        if (kotlin.jvm.internal.l.a(reason, EndReason.JUMP_TO_OTHER_MIX_ROOM.INSTANCE)) {
            a(this, (EndReason) null, 1, (Object) null);
            this.b.a(new aj(123, "jump to other mix room", roomId));
            return;
        }
        if (kotlin.jvm.internal.l.a(reason, EndReason.FINAL_CLEANUP.INSTANCE)) {
            a((EndReason) ZeusTransformUtils.preCheckCast(EndReason.FINAL_CLEANUP.INSTANCE, EndReason.class, "com.byted.broadcast.lite"));
            this.b.a(new aj(199, "final cleanup", roomId));
        } else if (kotlin.jvm.internal.l.a(reason, EndReason.STOP_WITHOUT_RELEASE_PLAYER.INSTANCE)) {
            a(this, (EndReason) null, 1, (Object) null);
            this.b.a(new aj(115, "change page", roomId));
        } else if (ZeusTransformUtils.instanceOf(reason, EndReason.LIVE_END_NO_INTERCEPT.class)) {
            a(this, (EndReason) null, 1, (Object) null);
            this.b.a(new aj(132, "live end no intercept", roomId));
        }
    }

    /* compiled from: LiveRoomMetrics.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.a$t */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class t implements Runnable {
        final /* synthetic */ long b;

        t(long j) {
            this.b = j;
        }

        @Override // java.lang.Runnable
        public final void run() {
            LiveRoomMetrics.this.getB().a(new aj(111, "watcher kit out", this.b));
        }
    }

    private final void a(RoomError roomError, String str, long j2, Room room) {
        String str2;
        int roomErrorCode = roomError.getRoomErrorCode();
        String str3 = roomErrorCode != 127 ? roomErrorCode != 128 ? null : "ttlive_teen_enter_live_room_success" : "ttlive_enter_privateAccount_live_room_success";
        if (str3 != null) {
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("user_id", str);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(DefaultLivePlayerActivity.ROOM_ID, Long.valueOf(j2));
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            if (room == null || (str2 = room.getOwnerUserId()) == null) {
                str2 = "";
            }
            map.put("anchor_id", str2);
            com.bytedance.android.live.core.monitor.f.a(str3, 0, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        }
    }

    public final void f() {
        a(this.k, true);
        this.c.a();
        this.c.c();
    }

    public final void a(Bundle bundle) {
        com.bytedance.android.livesdk.log.filter.i a2;
        if (bundle == null || (a2 = com.bytedance.android.livesdk.log.h.a().a(Room.class)) == null) {
            return;
        }
        String str = this.h;
        String str2 = this.g;
        a2.a("request_id");
        if (!com.bytedance.android.livesdk.chatroom.utils.r.d(bundle)) {
            a2.a("live_window_mode");
        }
        a2.a(DefaultLivePlayerActivity.LOG_PB);
        a2.a("starlight_rank");
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            str = bundle.getString(DefaultLivePlayerActivity.LOG_PB);
        }
        a2.a(DefaultLivePlayerActivity.LOG_PB, str);
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"))) {
            str2 = bundle.getString("request_id");
        }
        a2.a("request_id", str2);
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"))) {
            if (a2 == null) {
                throw new kotlin.u("null cannot be cast to non-null type com.bytedance.android.livesdk.log.filter.RoomFilter");
            }
            str2 = ((y) ZeusTransformUtils.preCheckCast(a2, y.class, "com.byted.broadcast.lite")).e(String.valueOf(this.k.getAl()));
        }
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            if (a2 == null) {
                throw new kotlin.u("null cannot be cast to non-null type com.bytedance.android.livesdk.log.filter.RoomFilter");
            }
            str = ((y) ZeusTransformUtils.preCheckCast(a2, y.class, "com.byted.broadcast.lite")).d(String.valueOf(this.k.getAl()));
        }
        if (ZeusTransformUtils.instanceOf(a2, y.class)) {
            ((y) ZeusTransformUtils.preCheckCast(a2, y.class, "com.byted.broadcast.lite")).a(String.valueOf(this.k.getAl()), str, str2);
        }
        int i2 = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.k.getAj(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSharedPreferences("feed_live_span", 0).getInt("span_count", 0);
        if (i2 > 0) {
            a2.a("live_window_mode", i2 > 1 ? "live_small_picture" : "live_big_picture");
        }
        a2.a("gd_label", bundle.getString("gd_label", ""));
        a2.a("card_id");
        a2.a("card_position");
        String string = bundle.getString("card_id");
        if (string != null) {
            if (!(!kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(string, CharSequence.class, "com.byted.broadcast.lite")))) {
                string = null;
            }
            if (string != null) {
                a2.a("card_id", string);
            }
        }
        String string2 = bundle.getString("card_position");
        if (string2 != null) {
            String str3 = kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(string2, CharSequence.class, "com.byted.broadcast.lite")) ^ true ? string2 : null;
            if (str3 != null) {
                a2.a("card_position", str3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, long j2) {
        if (this.a.getInt("slide_to_room_source") == 1) {
            com.bytedance.android.livesdk.log.h.a().a("livesdk_show_next_room", ak.a(new kotlin.n[]{kotlin.t.a("enter_from_merge", "live_merge"), kotlin.t.a("enter_method", "common_area"), kotlin.t.a("action_type", "draw"), kotlin.t.a("anchor_id", str), kotlin.t.a(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(j2))}), new Object[]{new com.bytedance.android.livesdk.log.filter.t()});
        }
    }

    static /* synthetic */ void a(LiveRoomMetrics liveRoomMetrics, EndReason endReason, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            endReason = (EndReason) ZeusTransformUtils.preCheckCast((Object) null, EndReason.class, "com.byted.broadcast.lite");
        }
        liveRoomMetrics.a(endReason);
    }

    private final void a(EndReason endReason) {
        k();
        this.d.v();
        if (!kotlin.jvm.internal.l.a(endReason, EndReason.FINAL_CLEANUP.INSTANCE)) {
            this.d.q();
        }
        this.d.k();
        this.c.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        this.e.a(this.a);
        this.d.t();
        this.b.a(this.d.u());
        com.bytedance.android.live.core.monitor.b.b();
        a(this.k, false);
        long j2 = this.a.getLong("live.intent.extra.EXTRA_PREVIEW_ENTER_ROOM_STAR_TIME", 0L);
        String string = this.a.getString("previous_page", null);
        this.a.remove("previous_page");
        String string2 = this.a.getString("live.intent.extra.PAGE_DELAY_TYPE");
        this.a.remove("live.intent.extra.PAGE_DELAY_TYPE");
        String string3 = this.a.getString("live.intent.extra.EXTRA_ENTER_FEED_STYLE");
        boolean z = this.a.getBoolean("live.intent.extra.EXTRA_LIVE_IS_AUTO_ENTER_ROOM", false);
        com.bytedance.android.livesdk.chatroom.detail.d dVar = this.d;
        dVar.a(this.k.getF().getA(), string2, string3);
        dVar.a(this.k.getAn());
        dVar.b(string);
        dVar.a(j2);
        dVar.a(z);
        dVar.l();
        dVar.d(this.k.getF().getC());
        com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(com.bytedance.android.livesdk.log.model.s.class);
        if (a2 != null) {
            a2.a("live_reason");
        }
        Bundle a3 = com.bytedance.android.livesdk.chatroom.h_.a(this.a);
        if (a3 != null) {
            String string4 = a3.getString("live_reason");
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(string4, CharSequence.class, "com.byted.broadcast.lite")) || a2 == null) {
                return;
            }
            a2.a("live_reason", string4);
        }
    }

    private final void a(RoomSession roomSession, boolean z) {
        String str;
        long j2 = this.a.getLong("live.intent.extra.EXTRA_ENTER_ROOM_STAR_TIME", 0L);
        long j3 = this.a.getLong("live.intent.extra.EXTRA_ENTER_ROOM_STAR_INNER_TIME", 0L);
        long j4 = this.a.getLong("live.intent.extra.EXTRA_ENTER_ROOM_SLIDE_ANIM_DURATION", 0L);
        String string = this.a.getString("live.intent.extra.EXTRA_ENTER_ROOM_STAR_TYPE", null);
        String string2 = this.a.getString("enter_from_merge", null);
        String string3 = this.a.getString("enter_method", null);
        com.bytedance.android.livesdk.live.b.a u = this.d.u();
        if (u == null || (str = u.a) == null) {
            str = "";
        }
        String str2 = str;
        if (z || !this.f) {
            this.c.a(com.bytedance.android.livesdk.chatroom.helper.c.a(this), string, string2, string3, str2, j2, j3, roomSession.getAl(), roomSession.getR(), roomSession.getT(), j4, 1);
            this.c.a();
            this.f = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        Map a2;
        Fragment parentFragment;
        Bundle arguments;
        String string;
        Fragment fragment = (Fragment) ZeusTransformUtils.preCheckCast(this.k.ac().invoke(), Fragment.class, "com.byted.broadcast.lite");
        String str2 = "";
        if (fragment != null && (parentFragment = fragment.getParentFragment()) != null && (arguments = parentFragment.getArguments()) != null && (string = arguments.getString("livesdk_live_push_status", "")) != null) {
            str2 = string;
        }
        com.bytedance.android.livesdk.log.filter.i a3 = com.bytedance.android.livesdk.log.h.a().a(com.bytedance.android.livesdk.log.model.s.class);
        if (kotlin.jvm.internal.l.a((a3 == null || (a2 = a3.a()) == null) ? null : (String) ZeusTransformUtils.preCheckCast(a2.get("enter_method"), String.class, "com.byted.broadcast.lite"), "push")) {
            com.bytedance.android.livesdk.log.h a4 = com.bytedance.android.livesdk.log.h.a();
            l.a a5 = l.a.a();
            Room m2 = this.k.getM();
            a4.a("livesdk_push_error", a5.a("anchor_id", m2 != null ? m2.getOwnerUserId() : null).a("anchor_status", str).a(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.k.getAl())).a("push_lookup_status", str2).b(), new Object[0]);
        }
    }

    private final void a(Room room) {
        String str;
        String str2;
        OfficialChannelInfo officialChannelInfo;
        OfficialChannelInfo officialChannelInfo2;
        User user;
        OfficialChannelInfo officialChannelInfo3;
        com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(Room.class);
        if (ZeusTransformUtils.instanceOf(a2, y.class)) {
            ((y) ZeusTransformUtils.preCheckCast(a2, y.class, "com.byted.broadcast.lite")).a(room);
            com.bytedance.android.livesdk.log.filter.i a3 = com.bytedance.android.livesdk.log.h.a().a(com.bytedance.android.livesdk.log.model.LiveSearchLog.class);
            if (!ZeusTransformUtils.instanceOf(a3, com.bytedance.android.livesdk.u.b.q.class)) {
                a3 = null;
            }
            com.bytedance.android.livesdk.u.b.q qVar = (com.bytedance.android.livesdk.u.b.q) ZeusTransformUtils.preCheckCast(a3, com.bytedance.android.livesdk.u.b.q.class, "com.byted.broadcast.lite");
            if (qVar != null) {
                Map a4 = ((y) ZeusTransformUtils.preCheckCast(a2, y.class, "com.byted.broadcast.lite")).a();
                kotlin.jvm.internal.l.b(a4, "filter.map");
                qVar.a(a4, room.getId());
            }
            com.bytedance.android.livesdk.log.filter.i a5 = com.bytedance.android.livesdk.log.h.a().a(com.bytedance.android.livesdk.u.c.k.class);
            if (!ZeusTransformUtils.instanceOf(a5, com.bytedance.android.livesdk.u.b.m.class)) {
                a5 = null;
            }
            com.bytedance.android.livesdk.u.b.m mVar = (com.bytedance.android.livesdk.u.b.m) ZeusTransformUtils.preCheckCast(a5, com.bytedance.android.livesdk.u.b.m.class, "com.byted.broadcast.lite");
            if (mVar != null) {
                Map a6 = ((y) ZeusTransformUtils.preCheckCast(a2, y.class, "com.byted.broadcast.lite")).a();
                kotlin.jvm.internal.l.b(a6, "filter.map");
                mVar.a(a6, room.getId());
            }
        }
        if (a2 != null) {
            room.setLog_pb(String.valueOf(a2.a().get(DefaultLivePlayerActivity.LOG_PB)));
            room.setRequestId(String.valueOf(a2.a().get("request_id")));
            String string = this.a.getString("is_preview");
            Map a7 = a2.a();
            kotlin.jvm.internal.l.b(a7, "filter.map");
            if (string == null) {
                string = IHostAction.IBeautyValueChangeService.GENDER_MALE;
            }
            a7.put("is_preview", string);
            Map a8 = a2.a();
            kotlin.jvm.internal.l.b(a8, "filter.map");
            a8.put("starlight_rank", this.a.getString("starlight_rank"));
            Map a9 = a2.a();
            kotlin.jvm.internal.l.b(a9, "filter.map");
            a9.put("is_sale", room.hasCommerceGoods ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
            Map a10 = a2.a();
            kotlin.jvm.internal.l.b(a10, "filter.map");
            a10.put("is_live_recall", IHostAction.IBeautyValueChangeService.GENDER_MALE);
            IMicRoomService iMicRoomService = (IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
            boolean z = false;
            boolean z2 = iMicRoomService != null && iMicRoomService.isMicRoom(room);
            IMicRoomService iMicRoomService2 = (IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
            if (iMicRoomService2 != null && iMicRoomService2.isLoyalAudience()) {
                z = true;
            }
            Map a11 = a2.a();
            kotlin.jvm.internal.l.b(a11, "filter.map");
            String str3 = "";
            a11.put("room_type", z2 ? "carousel" : "");
            Map a12 = a2.a();
            kotlin.jvm.internal.l.b(a12, "filter.map");
            if (z2) {
                str = String.valueOf((room == null || (officialChannelInfo3 = room.officialChannelInfo) == null) ? null : Long.valueOf(officialChannelInfo3.backupRoomId));
            } else {
                str = "";
            }
            a12.put("carousel_room_id", str);
            Map a13 = a2.a();
            kotlin.jvm.internal.l.b(a13, "filter.map");
            if (z2) {
                str2 = String.valueOf((room == null || (officialChannelInfo2 = room.officialChannelInfo) == null || (user = officialChannelInfo2.channelUser) == null) ? null : user.getId());
            } else {
                str2 = "";
            }
            a13.put("channel_uid", str2);
            Map a14 = a2.a();
            kotlin.jvm.internal.l.b(a14, "filter.map");
            if (z2 && z) {
                str3 = "loyal_audience";
            } else if (z2 && !z) {
                str3 = "carousel_audience";
            }
            a14.put("user_type", str3);
            if (z2) {
                Map a15 = a2.a();
                kotlin.jvm.internal.l.b(a15, "filter.map");
                a15.put("anchor_room_id", String.valueOf(room.getId()));
                Map a16 = a2.a();
                kotlin.jvm.internal.l.b(a16, "filter.map");
                a16.put("carousel_anchor_id", room.getOwnerUserId().toString());
                Map a17 = a2.a();
                kotlin.jvm.internal.l.b(a17, "filter.map");
                a17.put("enter_way", z ? "anchor" : "official_id");
            }
            if (z2 && !z && room != null && (officialChannelInfo = room.officialChannelInfo) != null) {
                Map a18 = a2.a();
                kotlin.jvm.internal.l.b(a18, "filter.map");
                a18.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(officialChannelInfo.backupRoomId));
                Map a19 = a2.a();
                kotlin.jvm.internal.l.b(a19, "filter.map");
                User user2 = officialChannelInfo.channelUser;
                a19.put("anchor_id", String.valueOf(user2 != null ? user2.getId() : null));
            }
            Bundle a20 = com.bytedance.android.livesdk.chatroom.h_.a(this.a);
            if (a20 != null) {
                Map a21 = a2.a();
                kotlin.jvm.internal.l.b(a21, "filter.map");
                a21.put("starlight_rank", a20.getString("starlight_rank"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        if (kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(this.k.getJ().k().getValue(), Boolean.class, "com.byted.broadcast.lite"), false) && this.j) {
            this.e.a();
            this.j = false;
        }
    }

    public final void a(long j2) {
        this.e.a(j2);
    }

    private final void k() {
        if (this.d.d()) {
            if (this.a.getBoolean("enter_from_dou_plus", false)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", String.valueOf(this.d.c()));
                    jSONObject.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.k.getAl()));
                    jSONObject.put("anchor_id", this.k.getAm().toString());
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
                Serializable serializable = this.a.getSerializable("live_douplus_log_extra");
                if (!ZeusTransformUtils.instanceOf(serializable, HashMap.class)) {
                    serializable = null;
                }
                HashMap hashMap = (HashMap) ZeusTransformUtils.preCheckCast(serializable, HashMap.class, "com.byted.broadcast.lite");
                if (hashMap != null) {
                    ((ILiveDouPlusService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(ILiveDouPlusService.class), ILiveDouPlusService.class, "com.byted.broadcast.lite")).logEvent(true, "live_ad", "exit", l.a.a().a(jSONObject).a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).b());
                }
            }
            HashMap hashMap2 = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("duration", String.valueOf(this.d.c()));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.k.getAl()));
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite");
            Room m2 = this.k.getM();
            map.put("anchor_id", String.valueOf(m2 != null ? m2.getOwnerUserId() : null));
            com.bytedance.android.livesdk.log.model.a(this.a, "live_ad", "exit", hashMap2);
            if (com.bytedance.android.live.core.feed.a.a.a().a(Long.valueOf(this.k.getAl()))) {
                com.bytedance.android.livesdk.log.model.a(this.a, "draw_ad", "show_over", hashMap2);
            }
            com.bytedance.android.livesdk.utils.r.b(this.k.getAn(), this.a);
        }
    }

    static /* synthetic */ Map a(LiveRoomMetrics liveRoomMetrics, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        return liveRoomMetrics.a(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, String> a(boolean z) {
        kotlin.n[] nVarArr = new kotlin.n[6];
        nVarArr[0] = kotlin.t.a("event_page", "live_detail");
        nVarArr[1] = kotlin.t.a("time", String.valueOf(System.currentTimeMillis()));
        StreamUrl i2 = this.k.getI();
        nVarArr[2] = kotlin.t.a(IHostAction.BUNDLE_URL, i2 != null ? i2.getRtmpPullUrl() : null);
        StreamUrl i3 = this.k.getI();
        nVarArr[3] = kotlin.t.a("pull_stream_data", i3 != null ? i3.getMultiStreamData() : null);
        StreamUrl i4 = this.k.getI();
        nVarArr[4] = kotlin.t.a("default_resolution", i4 != null ? i4.getDefaultQuality() : null);
        nVarArr[5] = kotlin.t.a("is_success", String.valueOf(z));
        return ak.a(nVarArr);
    }
}
