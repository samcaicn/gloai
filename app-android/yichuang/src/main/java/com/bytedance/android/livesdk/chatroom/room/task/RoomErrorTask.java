package com.bytedance.android.livesdk.chatroom.room.task;

import android.content.Context;
import android.content.DialogInterface;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.chatroom.AutoPageChangeManager;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.android.livesdkapi.roomplayer.EndReason;
import com.bytedance.android.livesdkapi.roomplayer.IRoomTask;
import com.bytedance.android.livesdkapi.roomplayer.IRoomTaskGraph;
import com.bytedance.android.livesdkapi.roomplayer.RoomError;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.e.n;
import kotlin.t;

/* compiled from: RoomErrorTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0016J\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u0006H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/room/task/RoomErrorTask;", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomTask;", "session", "Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;", "(Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;)V", "process", "", "extra", "", "", "", "processEnterFailed", "error", "Lcom/bytedance/android/livesdkapi/roomplayer/RoomError;", "roomId", "", "promptQuitLive", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.room.task.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RoomErrorTask extends IRoomTask {
    private final RoomSession a;

    public RoomErrorTask(RoomSession roomSession) {
        kotlin.jvm.internal.l.d(roomSession, "session");
        this.a = roomSession;
    }

    public void process(Map<String, ? extends Object> extra) {
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(extra, Map.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(map, "extra");
        Object obj = map.get("key_error");
        if (!ZeusTransformUtils.instanceOf(obj, RoomError.class)) {
            obj = null;
        }
        RoomError roomError = (RoomError) ZeusTransformUtils.preCheckCast(obj, RoomError.class, "com.byted.broadcast.lite");
        if (roomError != null) {
            com.bytedance.android.livesdk.widget.j ag = this.a.getAg();
            if (ag != null) {
                if (!ag.isShowing()) {
                    ag = null;
                }
                if (ag != null) {
                    ag.dismiss();
                }
            }
            if (n.c((CharSequence) ZeusTransformUtils.preCheckCast(roomError.getErrMsg(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(20062), CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null) || roomError.getErrorCode() == 20062) {
                IRoomTaskGraph taskGraph = getTaskGraph();
                roomError.setErrPrompt(roomError.getErrMsg());
                roomError.setReason((EndReason) ZeusTransformUtils.preCheckCast(EndReason.AUDIENCE_BAN.INSTANCE, EndReason.class, "com.byted.broadcast.lite"));
                taskGraph.start(EndRoomTask.class, ak.a(t.a("key_error", roomError)));
                return;
            }
            if (n.c((CharSequence) ZeusTransformUtils.preCheckCast(roomError.getErrMsg(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(30003), CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null) || roomError.getErrorCode() == 30003) {
                getTaskGraph().start(FetchRoomTask.class, ak.a(new kotlin.n[]{t.a("key_goto_live_end", true), t.a("key_fetch_scene", "finished_err_forward")}));
            } else if (n.c((CharSequence) ZeusTransformUtils.preCheckCast(roomError.getErrMsg(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(30005), CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null) || roomError.getErrorCode() == 30005) {
                a();
            } else {
                a(roomError, this.a.getAl());
            }
        }
    }

    private final void a() {
        com.bytedance.android.livesdk.widget.j ag = this.a.getAg();
        if (ag == null || !ag.isShowing()) {
            this.a.getJ().n().setValue("show");
            RoomSession roomSession = this.a;
            j.a a2 = new j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(roomSession.getAj(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a(false).c(ZeusTransformUtils.mapRes(R.string.ttlive_live_play_tip, "string", "ttlive_live_play_tip")).a(0, ZeusTransformUtils.mapRes(R.string.ttlive_live_play_finish, "string", "ttlive_live_play_finish"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new a(), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).a(1, ZeusTransformUtils.mapRes(R.string.ttlive_text_cancel, "string", "ttlive_text_cancel"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite"));
            a2.a();
            roomSession.a(a2.b());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RoomErrorTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "which", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.task.i$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements DialogInterface.OnClickListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            com.bytedance.android.livesdk.chatroom.detail.b aa = RoomErrorTask.this.a.getAa();
            if (aa != null) {
                aa.e();
            }
            RoomErrorTask.this.a.getJ().n().setValue("click");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RoomErrorTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "which", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.task.i$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements DialogInterface.OnClickListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
            IRoomTaskGraph taskGraph = RoomErrorTask.this.getTaskGraph();
            RoomError roomError = new RoomError(208);
            roomError.setRoomErrorCode(208);
            roomError.setErrMsg("user cancel");
            roomError.setReason((EndReason) ZeusTransformUtils.preCheckCast(EndReason.ENTER_FAILED.INSTANCE, EndReason.class, "com.byted.broadcast.lite"));
            taskGraph.start(EndRoomTask.class, ak.a(t.a("key_error", roomError)));
        }
    }

    private final void a(RoomError roomError, long j) {
        String str;
        String string = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getAj(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_enter_failed, "string", "ttlive_live_enter_failed"));
        String errPrompt = roomError.getErrPrompt();
        if (!(!n.a((CharSequence) ZeusTransformUtils.preCheckCast(errPrompt, CharSequence.class, "com.byted.broadcast.lite")))) {
            errPrompt = null;
        }
        if (errPrompt != null) {
            string = errPrompt;
        }
        if (this.a.getAe() == null) {
            IRoomTaskGraph taskGraph = getTaskGraph();
            kotlin.jvm.internal.l.b(string, "content");
            roomError.setErrPrompt(string);
            roomError.setReason((EndReason) ZeusTransformUtils.preCheckCast(EndReason.ENTER_FAILED.INSTANCE, EndReason.class, "com.byted.broadcast.lite"));
            taskGraph.start(EndRoomTask.class, ak.a(t.a("key_error", roomError)));
            return;
        }
        AutoPageChangeManager ae = this.a.getAe();
        Integer valueOf = ae != null ? Integer.valueOf(ae.a(this.a.getAp(), "reason_enter_failed")) : null;
        if (valueOf != null && valueOf.intValue() == 2) {
            au.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getAj(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.string.ttlive_auto_change_page, "string", "ttlive_auto_change_page"));
            str = "auto change page after slide down error";
        } else if (valueOf != null && valueOf.intValue() == 1) {
            au.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getAj(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.string.ttlive_auto_change_page, "string", "ttlive_auto_change_page"));
            str = "auto change next page";
        } else if (valueOf != null && valueOf.intValue() == 3) {
            IRoomTaskGraph taskGraph2 = getTaskGraph();
            String string2 = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getAj(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_auto_change_page_upper_limit, "string", "ttlive_auto_change_page_upper_limit"));
            kotlin.jvm.internal.l.b(string2, "session.context.getStrin…_change_page_upper_limit)");
            roomError.setErrPrompt(string2);
            roomError.setReason((EndReason) ZeusTransformUtils.preCheckCast(EndReason.ENTER_FAILED.INSTANCE, EndReason.class, "com.byted.broadcast.lite"));
            taskGraph2.start(EndRoomTask.class, ak.a(t.a("key_error", roomError)));
            str = "auto change page upper limit";
        } else {
            IRoomTaskGraph taskGraph3 = getTaskGraph();
            kotlin.jvm.internal.l.b(string, "content");
            roomError.setErrPrompt(string);
            roomError.setReason((EndReason) ZeusTransformUtils.preCheckCast(EndReason.ENTER_FAILED.INSTANCE, EndReason.class, "com.byted.broadcast.lite"));
            taskGraph3.start(EndRoomTask.class, ak.a(t.a("key_error", roomError)));
            str = "enter failed";
        }
        com.bytedance.android.livesdk.log.j.b().b("ttlive_room", ak.a(new kotlin.n[]{t.a("error_msg", roomError.getErrMsg()), t.a("error_code", String.valueOf(roomError.getErrorCode())), t.a(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(j)), t.a("event_name", "processEnterFailed"), t.a("event_type", str)}));
    }
}
