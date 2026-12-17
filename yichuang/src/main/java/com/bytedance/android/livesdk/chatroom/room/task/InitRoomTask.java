package com.bytedance.android.livesdk.chatroom.room.task;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.player.room.LiveRoomPlayer;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomState;
import com.bytedance.android.livesdkapi.lifecycle.ILiveLifecycleConsumer;
import com.bytedance.android.livesdkapi.roomplayer.EndReason;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomTask;
import com.bytedance.android.livesdkapi.roomplayer.IRoomTaskGraph;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.n;
import kotlin.t;

/* compiled from: InitRoomTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0002J\b\u0010\t\u001a\u00020\bH\u0002J\u001c\u0010\n\u001a\u00020\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/room/task/InitRoomTask;", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomTask;", "session", "Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;", "(Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;)V", "args", "Landroid/os/Bundle;", "initRoom", "", "prepareNextStep", "process", "extra", "", "", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.room.task.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class InitRoomTask extends IRoomTask {
    private Bundle a;
    private final RoomSession b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InitRoomTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "err", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.task.h$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements ILiveLifecycleConsumer<Throwable> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            com.bytedance.android.livesdk.log.j.b().b("ttlive_room_exit", "host intercept cause end room; id " + InitRoomTask.this.b.getAl() + ";err: " + th.getMessage());
            InitRoomTask.this.getTaskGraph().start(EndRoomTask.class, ak.a(t.a("key_end_reason", EndReason.HOST_INTERCEPTED.INSTANCE)));
        }
    }

    public InitRoomTask(RoomSession roomSession) {
        kotlin.jvm.internal.l.d(roomSession, "session");
        this.b = roomSession;
    }

    public void process(Map<String, ? extends Object> extra) {
        kotlin.jvm.internal.l.d((Map) ZeusTransformUtils.wrapperContextForParams(extra, Map.class, "com.byted.broadcast.lite"), "extra");
        this.a = this.b.getAp();
        com.bytedance.android.livesdk.log.j.b().b("ttlive_room", "initroom task id " + this.b.getAl());
        this.b.ag();
        LiveRoomPlayer.curRoomPlayer(this.b.getAl(), this.b.getT()).bindActivityContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getAj(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        a();
    }

    private final void a() {
        if (!ay.a(this.b.getD(), new Object[]{LiveRoomState.INITIALIZED, LiveRoomState.LIVE_FINISHED})) {
            com.bytedance.android.livesdk.al.h.k().d().a((com.bytedance.android.livesdk.live.b.a) null);
            return;
        }
        this.b.getJ().a().setValue(true);
        if (this.b.getD() == LiveRoomState.LIVE_FINISHED) {
            if (kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(this.b.getJ().f().getValue(), Boolean.class, "com.byted.broadcast.lite"), true)) {
                return;
            } else {
                this.b.a(LiveRoomState.INITIALIZED);
            }
        }
        this.b.getJ().f().setValue(false);
        com.bytedance.ies.sdk.widgets.a an = this.b.getAn();
        Bundle bundle = this.a;
        if (bundle == null) {
            kotlin.jvm.internal.l.c("args");
        }
        com.bytedance.android.livesdk.chatroom.helper.a.a(an, bundle);
        this.b.a(LiveRoomState.PREPARING);
        com.bytedance.ies.sdk.widgets.a an2 = this.b.getAn();
        if (an2 != null) {
            an2.a("log_action_type", this.b.getF().getA());
        }
        com.bytedance.ies.sdk.widgets.a an3 = this.b.getAn();
        if (an3 != null) {
            an3.a("data_room_text_message_presenter", (Object) null);
        }
        ((com.bytedance.android.livesdk.lifecycle.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.livesdk.lifecycle.a.class), com.bytedance.android.livesdk.lifecycle.a.class, "com.byted.broadcast.lite")).interceptPreEnterRoom(String.valueOf(this.b.getAl()), (Runnable) ZeusTransformUtils.preCheckCast(new a(), Runnable.class, "com.byted.broadcast.lite"), (ILiveLifecycleConsumer) ZeusTransformUtils.preCheckCast(new b(), ILiveLifecycleConsumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InitRoomTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.task.h$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            InitRoomTask.this.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        if (this.b.getAl() != 0) {
            IRoomTaskGraph taskGraph = getTaskGraph();
            n[] nVarArr = new n[2];
            Bundle bundle = this.a;
            if (bundle == null) {
                kotlin.jvm.internal.l.c("args");
            }
            nVarArr[0] = t.a("share_user_id", bundle.getString("share_user_id"));
            Bundle bundle2 = this.a;
            if (bundle2 == null) {
                kotlin.jvm.internal.l.c("args");
            }
            nVarArr[1] = t.a("live.intent.extra.SCENARIO", Integer.valueOf(bundle2.getInt("live.intent.extra.SCENARIO")));
            taskGraph.start(EnterRoomTask.class, ak.a(nVarArr));
        } else {
            IRoomTaskGraph.DefaultImpls.start$default(getTaskGraph(), FetchUserTask.class, (Map) null, 2, (Object) null);
        }
        IRoomTaskGraph.DefaultImpls.start$default(getTaskGraph(), PullStreamTask.class, (Map) null, 2, (Object) null);
        ILivePlayerClient ah = this.b.ah();
        if (ah != null) {
            ah.unmute();
        }
        com.bytedance.android.livesdk.log.j.b().b("ttlive_room_exit", "prepareNextStep cause show interaction; id " + this.b.getAl());
    }
}
