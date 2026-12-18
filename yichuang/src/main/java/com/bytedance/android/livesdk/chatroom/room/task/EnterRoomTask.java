package com.bytedance.android.livesdk.chatroom.room.task;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.audiencerecord.BacktrackProvider;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.detail.b;
import com.bytedance.android.livesdk.chatroom.model.EnterRoomExtra;
import com.bytedance.android.livesdk.chatroom.model.o;
import com.bytedance.android.livesdk.chatroom.paidlive.PaidLiveUtils;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.ba;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomState;
import com.bytedance.android.livesdkapi.depend.model.live.EnterExtra;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig;
import com.bytedance.android.livesdkapi.room.IExternalFunctionInjector;
import com.bytedance.android.livesdkapi.roomplayer.EndReason;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.IRoomLifecycleObserver;
import com.bytedance.android.livesdkapi.roomplayer.IRoomTask;
import com.bytedance.android.livesdkapi.roomplayer.IRoomTaskGraph;
import com.bytedance.android.livesdkapi.roomplayer.RoomError;
import com.bytedance.android.livesdkapi.sti.IShortTermIndicatorManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.jvm.functions.Function1;
import kotlin.n;
import kotlin.t;

/* compiled from: EnterRoomTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001c\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0016J\b\u0010\u000f\u001a\u00020\nH\u0002J\u0010\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\u0010\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/room/task/EnterRoomTask;", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomTask;", "session", "Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;", "observer", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomLifecycleObserver;", "(Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;Lcom/bytedance/android/livesdkapi/roomplayer/IRoomLifecycleObserver;)V", "hasSyncGiftList", "", "process", "", "extra", "", "", "", "resetEnterRoom", "setLoyalAudience", "result", "Lcom/bytedance/android/livesdk/chatroom/model/EnterRoomResult;", "syncGiftResource", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "syncShortTermIconConfig", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.room.task.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class EnterRoomTask extends IRoomTask {
    private boolean a;
    private final RoomSession b;
    private final IRoomLifecycleObserver c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EnterRoomTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdkapi/sti/IShortTermIndicatorManager;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.task.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends kotlin.jvm.internal.m implements Function1<IShortTermIndicatorManager, ab> {
        final /* synthetic */ ShortTermIndicatorConfig a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ShortTermIndicatorConfig shortTermIndicatorConfig) {
            super(1);
            this.a = shortTermIndicatorConfig;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((IShortTermIndicatorManager) ZeusTransformUtils.preCheckCast(obj, IShortTermIndicatorManager.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(IShortTermIndicatorManager iShortTermIndicatorManager) {
            IShortTermIndicatorManager iShortTermIndicatorManager2 = (IShortTermIndicatorManager) ZeusTransformUtils.wrapperContextForParams(iShortTermIndicatorManager, IShortTermIndicatorManager.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(iShortTermIndicatorManager2, "it");
            iShortTermIndicatorManager2.config(this.a);
        }
    }

    public EnterRoomTask(RoomSession roomSession, IRoomLifecycleObserver iRoomLifecycleObserver) {
        IRoomLifecycleObserver iRoomLifecycleObserver2 = (IRoomLifecycleObserver) ZeusTransformUtils.wrapperContextForParams(iRoomLifecycleObserver, IRoomLifecycleObserver.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(roomSession, "session");
        kotlin.jvm.internal.l.d(iRoomLifecycleObserver2, "observer");
        this.b = roomSession;
        this.c = iRoomLifecycleObserver2;
    }

    public void process(Map<String, ? extends Object> extra) {
        kotlin.jvm.internal.l.d((Map) ZeusTransformUtils.wrapperContextForParams(extra, Map.class, "com.byted.broadcast.lite"), "extra");
        IBroadcastService iBroadcastService = (IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite");
        if (iBroadcastService != null) {
            iBroadcastService.setPlayingGame(false);
        }
        this.b.getJ().d().setValue(false);
        if (this.b.getD() == LiveRoomState.LIVE_STARTED) {
            com.bytedance.android.livesdk.log.j.b().c("ttlive_room", "enterroom error, room started " + this.b.getAl());
            return;
        }
        com.bytedance.android.livesdk.log.j.b().b("ttlive_room", "enterroom task id " + this.b.getAl());
        a();
        IExternalFunctionInjector iExternalFunctionInjector = (IExternalFunctionInjector) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IExternalFunctionInjector.class), IExternalFunctionInjector.class, "com.byted.broadcast.lite");
        if (iExternalFunctionInjector != null) {
            iExternalFunctionInjector.getLiveRoomController(String.valueOf(this.b.getAl())).onPreEnterRoom();
        }
        this.b.a(new com.bytedance.android.livesdk.chatroom.detail.b((b.a) ZeusTransformUtils.preCheckCast(new a(), b.a.class, "com.byted.broadcast.lite"), this.b.getAl(), this.b.getE(), this.b.getF()));
        com.bytedance.android.livesdk.chatroom.detail.b aa = this.b.getAa();
        if (aa != null) {
            aa.a();
        }
    }

    /* compiled from: EnterRoomTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"com/bytedance/android/livesdk/chatroom/room/task/EnterRoomTask$process$1", "Lcom/bytedance/android/livesdk/chatroom/detail/EnterRoomController$EnterListener;", "onEnterFailed", "", "errorCode", "", "errMsg", "", "errPrompt", "onEnterSucceed", "result", "Lcom/bytedance/android/livesdk/chatroom/model/EnterRoomResult;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.task.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements b.a {

        /* compiled from: EnterRoomTask.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.room.task.d$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class C0067a<T> implements Consumer<com.bytedance.android.live.network.response.d<Object>> {
            public static final C0067a a = new C0067a();

            C0067a() {
            }

            public final void a(com.bytedance.android.live.network.response.d<Object> dVar) {
            }

            public /* synthetic */ void accept(Object obj) {
                a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
            }
        }

        /* compiled from: EnterRoomTask.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.room.task.d$a$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class b<T> implements Consumer<Throwable> {
            public static final b a = new b();

            b() {
            }

            public final void a(Throwable th) {
            }

            public /* synthetic */ void accept(Object obj) {
                a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }
        }

        a() {
        }

        @Override // com.bytedance.android.livesdk.chatroom.detail.b.a
        public void a(o oVar) {
            User owner;
            kotlin.jvm.internal.l.d(oVar, "result");
            if (EnterRoomTask.this.getTaskGraph().isDestroyed()) {
                return;
            }
            if (oVar.a == null) {
                com.bytedance.android.livesdk.log.j.b().c("ttlive_room", "enterroom error, room null " + EnterRoomTask.this.b.getAl());
            }
            Room room = oVar.a;
            if (room != null) {
                EnterRoomTask.this.b.a(room);
                com.bytedance.android.livesdk.log.j.b().b("ttlive_room", "enterroom succeed " + EnterRoomTask.this.b.getAl());
                com.bytedance.android.livesdk.widget.j ag = EnterRoomTask.this.b.getAg();
                if (ag != null) {
                    if (!ag.isShowing()) {
                        ag = null;
                    }
                    if (ag != null) {
                        ag.dismiss();
                    }
                }
                User owner2 = room.getOwner();
                boolean z = false;
                if (owner2 != null && owner2.getSecret() == 1 && (owner = room.getOwner()) != null && !owner.isFollowing()) {
                    IRoomTaskGraph taskGraph = EnterRoomTask.this.getTaskGraph();
                    RoomError roomError = new RoomError(127);
                    roomError.setRoomErrorCode(205);
                    roomError.setErrMsg("The anchor is secret user and user not followed.");
                    String a = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_enter_failed_secret_user, "string", "ttlive_enter_failed_secret_user"));
                    kotlin.jvm.internal.l.b(a, "ResUtil.getString(R.stri…enter_failed_secret_user)");
                    roomError.setErrPrompt(a);
                    taskGraph.start(EndRoomTask.class, ak.a(new n[]{t.a("key_error", roomError), t.a("key_end_reason", EndReason.ENTER_FAILED.INSTANCE)}));
                    return;
                }
                IService a2 = com.bytedance.android.live.m.e.a(IHostContext.class);
                kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…IHostContext::class.java)");
                if (!((IHostContext) ZeusTransformUtils.preCheckCast(a2, IHostContext.class, "com.byted.broadcast.lite")).isNeedProtectUnderage()) {
                    RoomSession roomSession = EnterRoomTask.this.b;
                    com.bytedance.ies.sdk.widgets.a an = roomSession.getAn();
                    if (an != null) {
                        an.a("data_room", room);
                    }
                    roomSession.ae().a().a(room);
                    IRoomLifecycleObserver iRoomLifecycleObserver = EnterRoomTask.this.c;
                    EnterRoomExtra enterRoomExtra = oVar.b;
                    iRoomLifecycleObserver.onEnter(room, new EnterExtra(enterRoomExtra != null ? enterRoomExtra.isOfficialChannel : false));
                    EnterRoomTask.this.getTaskGraph().start(UpdateRoomTask.class, ak.a(t.a("show_live_end", true)));
                    EnterRoomTask.this.a(room);
                    EnterRoomTask.this.b(room);
                    EnterRoomTask.this.a(oVar);
                    if (!PaidLiveUtils.a(room, null, 2, null) && !room.isPullUrlValid()) {
                        com.bytedance.android.livesdk.log.j.b().c("ttlive_room", "enterroom error, room invalid " + EnterRoomTask.this.b.getAl());
                        return;
                    }
                    if (room.getStatus() != 4 || room.isMediaRoom()) {
                        if (EnterRoomTask.this.b.getD() == LiveRoomState.PREPARING) {
                            EnterRoomTask.this.b.a(LiveRoomState.PREPARED);
                        }
                        if (!EnterRoomTask.this.b.getG()) {
                            IRoomTaskGraph.DefaultImpls.start$default(EnterRoomTask.this.getTaskGraph(), PullStreamTask.class, (Map) null, 2, (Object) null);
                            ILivePlayerClient ah = EnterRoomTask.this.b.ah();
                            if (ah != null) {
                                ah.unmute();
                            }
                        }
                        com.ss.ugc.live.b.a.c_.d a3 = ba.a(room.getId(), false, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(EnterRoomTask.this.b.getAj(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), room.isMediaRoom());
                        RoomSession roomSession2 = EnterRoomTask.this.b;
                        com.bytedance.ies.sdk.widgets.a an2 = roomSession2.getAn();
                        if (an2 != null) {
                            an2.a("data_message_manager", a3);
                        }
                        com.bytedance.ies.sdk.widgets.a an3 = roomSession2.getAn();
                        if (an3 != null) {
                            an3.a("data_audience_backtrace_service", BacktrackProvider.a(an3, room));
                        }
                        roomSession2.ae().i().b(a3);
                        roomSession2.getJ().j().setValue(oVar.b);
                        com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.du;
                        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LANDSCAPE_BLOCK_ENABLE");
                        RoomAuthStatus roomAuthStatus = room.getRoomAuthStatus();
                        if (roomAuthStatus != null && roomAuthStatus.danmakuDefault == 2) {
                            z = true;
                        }
                        cVar.setValue(Boolean.valueOf(z));
                        ((RoomRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(RoomRetrofitApi.class), RoomRetrofitApi.class, "com.byted.broadcast.lite")).enterRoomACK(room.getOwnerUserId(), EnterRoomTask.this.b.getAp().getInt("extra_enter_from_live_push", 1)).subscribe((Consumer) ZeusTransformUtils.preCheckCast(C0067a.a, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(b.a, Consumer.class, "com.byted.broadcast.lite"));
                        return;
                    }
                    com.bytedance.android.livesdk.log.j.b().c("ttlive_room", "enterroom error(live end but not media), room invalid " + EnterRoomTask.this.b.getAl());
                    return;
                }
                IRoomTaskGraph taskGraph2 = EnterRoomTask.this.getTaskGraph();
                RoomError roomError2 = new RoomError(128);
                roomError2.setRoomErrorCode(205);
                roomError2.setErrMsg("Teenager mode cannot enter room.");
                String a4 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_enter_failed_teen_mode, "string", "ttlive_enter_failed_teen_mode"));
                kotlin.jvm.internal.l.b(a4, "ResUtil.getString(R.stri…e_enter_failed_teen_mode)");
                roomError2.setErrPrompt(a4);
                taskGraph2.start(EndRoomTask.class, ak.a(new n[]{t.a("key_error", roomError2), t.a("key_end_reason", EndReason.ENTER_FAILED.INSTANCE)}));
            }
        }

        @Override // com.bytedance.android.livesdk.chatroom.detail.b.a
        public void a(int i, String str, String str2) {
            if (EnterRoomTask.this.getTaskGraph().isDestroyed()) {
                return;
            }
            com.bytedance.android.livesdk.log.j.b().b("ttlive_room", "enterroom failed " + EnterRoomTask.this.b.getAl() + " error code " + i + ", error msg " + str);
            EnterRoomTask.this.b.getJ().c().setValue(true);
            IRoomTaskGraph taskGraph = EnterRoomTask.this.getTaskGraph();
            RoomError roomError = new RoomError(i);
            roomError.setRoomErrorCode(205);
            if (str == null) {
                str = "进房失败，请稍后再试！";
            }
            roomError.setErrMsg(str);
            if (str2 == null) {
                str2 = "";
            }
            roomError.setErrPrompt(str2);
            taskGraph.start(RoomErrorTask.class, ak.a(t.a("key_error", roomError)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(o oVar) {
        IMicRoomService iMicRoomService = (IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
        if (iMicRoomService != null) {
            EnterRoomExtra enterRoomExtra = oVar.b;
            iMicRoomService.setLoyalAudience((enterRoomExtra == null || enterRoomExtra.isOfficialChannel) ? false : true);
        }
    }

    public final void a(Room room) {
        String str;
        User owner;
        MutableLiveData playing;
        if (this.a) {
            return;
        }
        com.bytedance.android.livesdk.chatroom.detail.b aa = this.b.getAa();
        Boolean bool = null;
        boolean z = (aa != null ? aa.c() : null) != null;
        IRoomEventHub j = this.b.j();
        if (j != null && (playing = j.getPlaying()) != null) {
            bool = (Boolean) ZeusTransformUtils.preCheckCast(playing.getValue(), Boolean.class, "com.byted.broadcast.lite");
        }
        kotlin.jvm.internal.l.a(bool, true);
        if (com.bytedance.android.live.m.e.a(IGiftService.class) == null || !z) {
            return;
        }
        this.a = true;
        IGiftService iGiftService = (IGiftService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite");
        long al = this.b.getAl();
        if (room == null || (owner = room.getOwner()) == null || (str = owner.getId()) == null) {
            str = "";
        }
        iGiftService.syncGiftList((com.bytedance.android.live.gift.e) null, al, 2, false, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(Room room) {
        ShortTermIndicatorConfig shortTermIndicatorConfig = room.getShortTermIndicatorConfig();
        if (shortTermIndicatorConfig != null) {
            this.b.ae().k().a((Function1) ZeusTransformUtils.preCheckCast(new b(shortTermIndicatorConfig), Function1.class, "com.byted.broadcast.lite"));
        }
    }

    private final void a() {
        com.bytedance.android.livesdk.chatroom.detail.b aa = this.b.getAa();
        if (aa != null) {
            aa.b();
        }
        this.b.a((com.bytedance.android.livesdk.chatroom.detail.b) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.livesdk.chatroom.detail.b.class, "com.byted.broadcast.lite"));
    }
}
