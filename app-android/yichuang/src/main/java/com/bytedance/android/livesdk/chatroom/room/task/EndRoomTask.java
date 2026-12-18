package com.bytedance.android.livesdk.chatroom.room.task;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.media.api.IMediaReplayService;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.model.o;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.chatroom.ui.StopInteractionTask;
import com.bytedance.android.livesdk.chatroom.ui.n;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.ba;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomState;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.EndReason;
import com.bytedance.android.livesdkapi.roomplayer.IRoomLifecycleObserver;
import com.bytedance.android.livesdkapi.roomplayer.IRoomTask;
import com.bytedance.android.livesdkapi.roomplayer.IRoomTaskGraph;
import com.bytedance.android.livesdkapi.roomplayer.RoomError;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.t;

/* compiled from: EndRoomTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u000fH\u0002J\u0010\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\nH\u0002J\b\u0010\u0017\u001a\u00020\u000fH\u0002J\u001a\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u001b\u001a\u00020\u000fH\u0002J\u0010\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\nH\u0002J\u001c\u0010\u001e\u001a\u00020\u000f2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020!0 H\u0016J\b\u0010\"\u001a\u00020\u000fH\u0002J\b\u0010#\u001a\u00020\u000fH\u0002J\b\u0010$\u001a\u00020\u000fH\u0002J\b\u0010%\u001a\u00020\u000fH\u0002J\b\u0010&\u001a\u00020\u000fH\u0002J\b\u0010'\u001a\u00020\u000fH\u0002J\u0010\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\nH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/room/task/EndRoomTask;", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomTask;", "session", "Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;", "lifecycleObserver", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomLifecycleObserver;", "(Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;Lcom/bytedance/android/livesdkapi/roomplayer/IRoomLifecycleObserver;)V", "context", "Landroid/content/Context;", "endedOnce", "", "roomId", "", "showEnterFailToast", "endRoom", "", "reason", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason;", "prompt", "", "exitRoom", "handleLiveEnd", "showEndPage", "notifyUserClose", "onExit", "error", "Lcom/bytedance/android/livesdkapi/roomplayer/RoomError;", "onUserClose", "postRoomStatus", "isFinish", "process", "extra", "", "", "resetEnterRoom", "resetFetchRoomState", "resetFetchUserRoom", "resetOrientationSwitchStateFetcher", "resetPrepare", "stopRoomInternal", "releasePlayer", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.room.task.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class EndRoomTask extends IRoomTask {
    private Context a;
    private long b;
    private boolean c;
    private boolean d;
    private final RoomSession e;
    private final IRoomLifecycleObserver f;

    public EndRoomTask(RoomSession roomSession, IRoomLifecycleObserver iRoomLifecycleObserver) {
        IRoomLifecycleObserver iRoomLifecycleObserver2 = (IRoomLifecycleObserver) ZeusTransformUtils.wrapperContextForParams(iRoomLifecycleObserver, IRoomLifecycleObserver.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(roomSession, "session");
        kotlin.jvm.internal.l.d(iRoomLifecycleObserver2, "lifecycleObserver");
        this.e = roomSession;
        this.f = iRoomLifecycleObserver2;
        this.d = true;
    }

    public void process(Map<String, ? extends Object> extra) {
        String string;
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(extra, Map.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(map, "extra");
        this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.e.getAj(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.b = this.e.getAl();
        Object obj = map.get("key_error");
        EndReason endReason = null;
        if (!ZeusTransformUtils.instanceOf(obj, RoomError.class)) {
            obj = null;
        }
        RoomError roomError = (RoomError) ZeusTransformUtils.preCheckCast(obj, RoomError.class, "com.byted.broadcast.lite");
        Object obj2 = map.get("key_end_reason");
        if (!ZeusTransformUtils.instanceOf(obj2, EndReason.class)) {
            obj2 = null;
        }
        EndReason endReason2 = (EndReason) ZeusTransformUtils.preCheckCast(obj2, EndReason.class, "com.byted.broadcast.lite");
        if (endReason2 != null) {
            endReason = endReason2;
        } else if (roomError != null) {
            endReason = roomError.getReason();
        }
        if (endReason != null) {
            if (roomError == null || (string = roomError.getErrPrompt()) == null) {
                Context context = this.a;
                if (context == null) {
                    kotlin.jvm.internal.l.c("context");
                }
                string = context.getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_enter_failed, "string", "ttlive_live_enter_failed"));
                kotlin.jvm.internal.l.b(string, "context.getString(R.stri…ttlive_live_enter_failed)");
            }
            a(endReason, string);
            if ((!kotlin.jvm.internal.l.a(endReason, EndReason.FINAL_CLEANUP.INSTANCE)) || !this.c) {
                a(roomError, endReason);
            }
            this.c = true;
        }
    }

    private final void a(RoomError roomError, EndReason endReason) {
        com.bytedance.android.livesdk.log.j.b().b("ttlive_room", "end room task " + this.e.getAl() + ", end reason " + endReason);
        IRoomLifecycleObserver iRoomLifecycleObserver = this.f;
        long al = this.e.getAl();
        String am = this.e.getAm();
        boolean o = this.e.getF().getO();
        Room m = this.e.getM();
        if (roomError == null) {
            roomError = new RoomError(-1);
            roomError.setReason(endReason);
        }
        iRoomLifecycleObserver.onExit(al, am, o, m, roomError);
    }

    private final void a(EndReason endReason, String str) {
        com.ss.ugc.live.b.a.c_.d dVar;
        this.e.getJ().d().setValue(true);
        if (kotlin.jvm.internal.l.a(endReason, EndReason.ENTER_FAILED.INSTANCE) || kotlin.jvm.internal.l.a(endReason, EndReason.PLAYER_ERROR.INSTANCE) || kotlin.jvm.internal.l.a(endReason, EndReason.AUDIENCE_BAN.INSTANCE)) {
            com.bytedance.android.livesdk.log.j.b().b("ttlive_room", "end room task " + this.e.getAl() + ", exit room");
            if (this.d) {
                Context context = this.a;
                if (context == null) {
                    kotlin.jvm.internal.l.c("context");
                }
                au.a(context, str);
            }
            this.d = false;
            a();
            return;
        }
        if (ZeusTransformUtils.instanceOf(endReason, EndReason.LIVE_END.class)) {
            Room m = this.e.getM();
            if (m != null && m.isMediaRoom()) {
                IRoomTaskGraph.DefaultImpls.start$default(getTaskGraph(), EndMediaRoomTask.class, (Map) null, 2, (Object) null);
                return;
            }
            Room m2 = this.e.getM();
            if (m2 != null && m2.hasMicRoomField()) {
                getTaskGraph().start(EndMicRoomTask.class, ak.a(t.a("key_show_end_page", Boolean.valueOf(((EndReason.LIVE_END) ZeusTransformUtils.preCheckCast(endReason, EndReason.LIVE_END.class, "com.byted.broadcast.lite")).getShowEndPage()))));
                return;
            } else {
                a(((EndReason.LIVE_END) ZeusTransformUtils.preCheckCast(endReason, EndReason.LIVE_END.class, "com.byted.broadcast.lite")).getShowEndPage());
                return;
            }
        }
        if (ZeusTransformUtils.instanceOf(endReason, EndReason.LIVE_END_NO_INTERCEPT.class)) {
            a(((EndReason.LIVE_END_NO_INTERCEPT) ZeusTransformUtils.preCheckCast(endReason, EndReason.LIVE_END_NO_INTERCEPT.class, "com.byted.broadcast.lite")).getShowEndPage());
            return;
        }
        if (ZeusTransformUtils.instanceOf(endReason, EndReason.FETCH_FAILED.class)) {
            if (this.e.getF().getO()) {
                Context context2 = this.a;
                if (context2 == null) {
                    kotlin.jvm.internal.l.c("context");
                }
                au.a(context2, ZeusTransformUtils.mapRes(R.string.ttlive_live_end_goto_profile_label, "string", "ttlive_live_end_goto_profile_label"));
                this.e.getJ().m().setValue(this.e.getAm());
            } else {
                Context context3 = this.a;
                if (context3 == null) {
                    kotlin.jvm.internal.l.c("context");
                }
                au.a(context3, ZeusTransformUtils.mapRes(R.string.ttlive_live_end_label, "string", "ttlive_live_end_label"));
                a();
            }
            b(true);
            return;
        }
        if (kotlin.jvm.internal.l.a(endReason, EndReason.EMPTY_URL.INSTANCE)) {
            Context context4 = this.a;
            if (context4 == null) {
                kotlin.jvm.internal.l.c("context");
            }
            au.a(context4, ZeusTransformUtils.mapRes(R.string.ttlive_live_enter_failed, "string", "ttlive_live_enter_failed"));
            a();
            return;
        }
        if (kotlin.jvm.internal.l.a(endReason, EndReason.PING_KICK_OUT.INSTANCE)) {
            Context context5 = this.a;
            if (context5 == null) {
                kotlin.jvm.internal.l.c("context");
            }
            au.a(context5, ZeusTransformUtils.mapRes(R.string.ttlive_live_need_go_out, "string", "ttlive_live_need_go_out"), 1);
            this.e.getJ().f().setValue(true);
            b();
            this.e.a(LiveRoomState.LIVE_FINISHED);
            return;
        }
        if (kotlin.jvm.internal.l.a(endReason, EndReason.PING_LOST_FOCUS.INSTANCE) || kotlin.jvm.internal.l.a(endReason, EndReason.BACKGROUND_TIMEOUT.INSTANCE)) {
            IRoomTaskGraph.DefaultImpls.start$default(getTaskGraph(), StopInteractionTask.class, (Map) null, 2, (Object) null);
            com.bytedance.ies.sdk.widgets.a an = this.e.getAn();
            if (an != null && (dVar = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(an.b("data_message_manager", (Object) null), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite")) != null) {
                com.bytedance.ies.sdk.widgets.a an2 = this.e.getAn();
                if (an2 != null) {
                    an2.a("data_room_text_message_presenter", (Object) null);
                }
                dVar.a(true);
            }
            this.e.getJ().v().setValue(false);
            this.e.o(true);
            return;
        }
        if (kotlin.jvm.internal.l.a(endReason, EndReason.MEDIA_END.INSTANCE)) {
            this.e.getJ().f().setValue(true);
            b();
            this.e.a(LiveRoomState.LIVE_FINISHED);
            return;
        }
        if (kotlin.jvm.internal.l.a(endReason, EndReason.USER_CLOSE.INSTANCE)) {
            i();
            b(this.e.getD() == LiveRoomState.LIVE_FINISHED);
            b();
            h();
            a();
            return;
        }
        if (kotlin.jvm.internal.l.a(endReason, EndReason.USER_KICK_OUT.INSTANCE)) {
            com.bytedance.android.livesdk.log.j.b().b("ttlive_room", "end room task " + this.e.getAl() + ", exit room, end reason " + endReason);
            Context context6 = this.a;
            if (context6 == null) {
                kotlin.jvm.internal.l.c("context");
            }
            au.a(context6, ZeusTransformUtils.mapRes(R.string.ttlive_live_user_kickout, "string", "ttlive_live_user_kickout"), 1);
            b();
            a();
            return;
        }
        if (kotlin.jvm.internal.l.a(endReason, EndReason.WATCHER_KIT_OUT.INSTANCE)) {
            Context context7 = this.a;
            if (context7 == null) {
                kotlin.jvm.internal.l.c("context");
            }
            n nVar = new n(context7);
            if (!getTaskGraph().isDestroyed() && !nVar.isShowing()) {
                nVar.show();
            }
            new Handler(Looper.getMainLooper()).postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new a(nVar), Runnable.class, "com.byted.broadcast.lite"), 2500L);
            return;
        }
        if (kotlin.jvm.internal.l.a(endReason, EndReason.JUMP_TO_OTHER.INSTANCE) || kotlin.jvm.internal.l.a(endReason, EndReason.JUMP_TO_OTHER_MIX_ROOM.INSTANCE) || kotlin.jvm.internal.l.a(endReason, EndReason.FINAL_CLEANUP.INSTANCE)) {
            b();
        } else if (kotlin.jvm.internal.l.a(endReason, EndReason.STOP_WITHOUT_RELEASE_PLAYER.INSTANCE)) {
            c(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EndRoomTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.task.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements Runnable {
        final /* synthetic */ n b;

        a(n nVar) {
            this.b = nVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.b.isShowing()) {
                if (Build.VERSION.SDK_INT >= 17) {
                    Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(EndRoomTask.this.e.getAj(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                    if (!ZeusTransformUtils.instanceOf(context, Activity.class)) {
                        context = null;
                    }
                    Activity activity = (Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite");
                    if (activity == null) {
                        return;
                    }
                    if (activity.isDestroyed() || activity.isFinishing()) {
                        return;
                    }
                }
                this.b.dismiss();
            }
            EndRoomTask.this.a();
        }
    }

    private final void a(boolean z) {
        if (this.e.getF().getO()) {
            Context context = this.a;
            if (context == null) {
                kotlin.jvm.internal.l.c("context");
            }
            au.a(context, ZeusTransformUtils.mapRes(R.string.ttlive_live_end_goto_profile_label, "string", "ttlive_live_end_goto_profile_label"));
            this.e.getJ().m().setValue(this.e.getAm());
        } else if (z) {
            this.e.getJ().f().setValue(true);
            b();
            this.e.a(LiveRoomState.LIVE_FINISHED);
        } else {
            Context context2 = this.a;
            if (context2 == null) {
                kotlin.jvm.internal.l.c("context");
            }
            au.a(context2, ZeusTransformUtils.mapRes(R.string.ttlive_live_end_label, "string", "ttlive_live_end_label"));
            a();
        }
        b(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a() {
        this.e.getJ().e().setValue(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ae, code lost:
    
        if (r8 != null) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void b(boolean r8) {
        /*
            r7 = this;
            com.bytedance.android.livesdk.chatroom.room.e r0 = r7.e
            com.bytedance.ies.sdk.widgets.a r0 = r0.getAn()
            r1 = 0
            if (r0 == 0) goto L10
            java.lang.String r2 = "data_member_count"
            java.lang.Object r0 = r0.e(r2)
            goto L11
        L10:
            r0 = r1
        L11:
            java.lang.Class<java.lang.Integer> r2 = java.lang.Integer.class
            boolean r2 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r0, r2)
            if (r2 != 0) goto L1a
            goto L1b
        L1a:
            r1 = r0
        L1b:
            java.lang.Class<java.lang.Integer> r0 = java.lang.Integer.class
            java.lang.String r2 = "com.byted.broadcast.lite"
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r0, r2)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L2c
            int r0 = r0.intValue()
            goto L2d
        L2c:
            r0 = 0
        L2d:
            com.bytedance.android.livesdk.chatroom.room.e r1 = r7.e
            kotlin.jvm.functions.Function0 r1 = r1.ac()
            java.lang.Object r1 = r1.invoke()
            java.lang.Class<androidx.fragment.app.Fragment> r3 = androidx.fragment.app.Fragment.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r3, r2)
            androidx.fragment.app.Fragment r1 = (androidx.fragment.app.Fragment) r1
            if (r1 == 0) goto Lc8
            androidx.fragment.app.FragmentActivity r1 = r1.getActivity()
            android.content.Context r1 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r1, r2)
            java.lang.Class<androidx.fragment.app.FragmentActivity> r3 = androidx.fragment.app.FragmentActivity.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r3, r2)
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            if (r1 == 0) goto Lc8
            android.content.Intent r1 = r1.getIntent()
            if (r1 == 0) goto Lc8
            java.lang.String r3 = "host_room_status_event"
            android.os.Parcelable r4 = r1.getParcelableExtra(r3)
            java.lang.Class<com.bytedance.android.live.base.b_.a> r5 = com.bytedance.android.live.base.b_.a.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r2)
            com.bytedance.android.live.base.b_.a r4 = (com.bytedance.android.live.base.b_.a) r4
            if (r4 == 0) goto L6a
            goto L6f
        L6a:
            com.bytedance.android.live.base.b_.a r4 = new com.bytedance.android.live.base.b_.a
            r4.<init>()
        L6f:
            r4.c = r8
            r4.d = r0
            com.bytedance.android.livesdk.chatroom.room.e r0 = r7.e
            java.lang.String r0 = r0.getAm()
            r4.b = r0
            com.bytedance.android.livesdk.chatroom.room.e r0 = r7.e
            long r5 = r0.getAl()
            r4.a = r5
            if (r8 == 0) goto Lbd
            java.util.List r8 = r4.e
            if (r8 == 0) goto Lb1
            java.lang.Class<java.lang.Iterable> r0 = java.lang.Iterable.class
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r8, r0, r2)
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Set r8 = kotlin.collections.s.p(r8)
            if (r8 == 0) goto Lb1
            long r5 = r7.b
            java.lang.Long r0 = java.lang.Long.valueOf(r5)
            r8.add(r0)
            if (r8 == 0) goto Lb1
            java.lang.Class<java.lang.Iterable> r0 = java.lang.Iterable.class
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r8, r0, r2)
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.List r8 = kotlin.collections.s.l(r8)
            if (r8 == 0) goto Lb1
            goto Lbb
        Lb1:
            long r5 = r7.b
            java.lang.Long r8 = java.lang.Long.valueOf(r5)
            java.util.List r8 = kotlin.collections.s.a(r8)
        Lbb:
            r4.e = r8
        Lbd:
            java.lang.Class<android.os.Parcelable> r8 = android.os.Parcelable.class
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r8, r2)
            android.os.Parcelable r8 = (android.os.Parcelable) r8
            r1.putExtra(r3, r8)
        Lc8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.room.task.EndRoomTask.b(boolean):void");
    }

    private final void b() {
        c(true);
    }

    private final void c(boolean z) {
        if (ay.a(this.e.getD(), new Object[]{LiveRoomState.IDLE, LiveRoomState.INITIALIZED}) || this.e.getD() == LiveRoomState.LIVE_FINISHED) {
            return;
        }
        if (ay.a(this.e.getD(), new Object[]{LiveRoomState.PREPARED, LiveRoomState.PREPARING, LiveRoomState.LIVE_STARTED})) {
            this.e.getJ().v().setValue(Boolean.valueOf(z));
            c();
        }
        if (this.e.getD() == LiveRoomState.LIVE_STARTED) {
            IRoomTaskGraph.DefaultImpls.start$default(getTaskGraph(), StopInteractionTask.class, (Map) null, 2, (Object) null);
        }
        this.e.a(LiveRoomState.INITIALIZED);
        this.e.n(false);
        Room m = this.e.getM();
        if (m != null && m.isMediaRoom()) {
            IMediaReplayService iMediaReplayService = (IMediaReplayService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMediaReplayService.class), IMediaReplayService.class, "com.byted.broadcast.lite");
            if (iMediaReplayService != null) {
                iMediaReplayService.stopReplay();
            }
            this.e.a(false);
        }
        com.ss.ugc.live.b.a.c_.d a2 = ba.a();
        if (a2 != null) {
            com.bytedance.ies.sdk.widgets.a an = this.e.getAn();
            if (an != null) {
                an.a("data_room_text_message_presenter", (Object) null);
            }
            a2.a(true);
        }
        com.bytedance.android.live.base.d.b.a();
    }

    private final void c() {
        if (ay.a(this.e.getD(), new Object[]{LiveRoomState.PREPARING, LiveRoomState.PREPARED})) {
            d();
            e();
            f();
            g();
        }
    }

    private final void d() {
        com.bytedance.android.livesdk.chatroom.detail.h ac = this.e.getAc();
        if (ac != null) {
            ac.b();
        }
        this.e.a((com.bytedance.android.livesdk.chatroom.detail.h) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.livesdk.chatroom.detail.h.class, "com.byted.broadcast.lite"));
    }

    private final void e() {
        com.bytedance.android.livesdk.chatroom.detail.b aa = this.e.getAa();
        if (aa != null) {
            aa.b();
        }
        this.e.a((com.bytedance.android.livesdk.chatroom.detail.b) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.livesdk.chatroom.detail.b.class, "com.byted.broadcast.lite"));
    }

    private final void f() {
        com.bytedance.android.livesdk.chatroom.detail.g ab = this.e.getAb();
        if (ab != null) {
            ab.b();
        }
        this.e.a((com.bytedance.android.livesdk.chatroom.detail.g) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.livesdk.chatroom.detail.g.class, "com.byted.broadcast.lite"));
    }

    private final void g() {
        com.bytedance.android.livesdk.chatroom.detail.g ad = this.e.getAd();
        if (ad != null) {
            ad.b();
        }
        this.e.b((com.bytedance.android.livesdk.chatroom.detail.g) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.livesdk.chatroom.detail.g.class, "com.byted.broadcast.lite"));
    }

    private final void h() {
        Context context = this.a;
        if (context == null) {
            kotlin.jvm.internal.l.c("context");
        }
        com.bytedance.ies.e.a a2 = com.bytedance.ies.e.a.a(context);
        if (com.bytedance.android.livesdk.chatroom.utils.k.a() && a2.a("live.pref.SHOW_ENTRANCE_GUIDE", 1) == 1) {
            a2.a("live.pref.SHOW_ENTRANCE_GUIDE", 2).c();
        }
    }

    private final void i() {
        com.bytedance.android.livesdk.chatroom.detail.b aa;
        o c;
        Room room;
        User owner;
        com.bytedance.android.livesdk.user.f g = TTLiveSDKContext.getHostService().g();
        kotlin.jvm.internal.l.b(g, "TTLiveSDKContext.getHostService().user()");
        if (!g.d() || (aa = this.e.getAa()) == null || (c = aa.c()) == null || (room = c.a) == null || (owner = room.getOwner()) == null || !owner.isFollowing()) {
            return;
        }
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.o.a());
    }
}
