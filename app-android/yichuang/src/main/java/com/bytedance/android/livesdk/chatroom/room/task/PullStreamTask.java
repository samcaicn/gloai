package com.bytedance.android.livesdk.chatroom.room.task;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.live.player.api.ILivePlayerControl;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.player.room.LiveRoomPlayer;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.android.livesdkapi.model.StreamSrConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.IRoomTask;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: PullStreamTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0012\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0007H\u0002J\b\u0010\u000b\u001a\u00020\tH\u0017J\b\u0010\f\u001a\u00020\tH\u0007J\u001c\u0010\r\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0016J\u0018\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007H\u0002J\u0012\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u0007H\u0002J\u0012\u0010\u0016\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0007H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/room/task/PullStreamTask;", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomTask;", "Landroidx/lifecycle/LifecycleObserver;", "session", "Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;", "(Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;)V", "isAtBackgrounded", "", "legacyStreamUrl", "", "isBackground", "onPause", "onResume", "process", "extra", "", "", "", "startPlayer", "legacy", "inBackground", "startPullStream", "streamUrl", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PullStreamTask extends IRoomTask implements LifecycleObserver {
    private boolean a;
    private final RoomSession b;

    public PullStreamTask(RoomSession roomSession) {
        Lifecycle lifecycle;
        kotlin.jvm.internal.l.d(roomSession, "session");
        this.b = roomSession;
        LifecycleOwner ao = roomSession.getAo();
        if (ao == null || (lifecycle = ao.getLifecycle()) == null) {
            return;
        }
        lifecycle.addObserver((LifecycleObserver) ZeusTransformUtils.preCheckCast(this, LifecycleObserver.class, "com.byted.broadcast.lite"));
    }

    public void process(Map<String, ? extends Object> extra) {
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(extra, Map.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(map, "extra");
        Object obj = map.get("key_pre_pull");
        if (!ZeusTransformUtils.instanceOf(obj, Boolean.class)) {
            obj = null;
        }
        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite");
        boolean booleanValue = bool != null ? bool.booleanValue() : false;
        Object obj2 = map.get("key_pull_in_background");
        Boolean bool2 = (Boolean) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(obj2, Boolean.class) ? obj2 : null, Boolean.class, "com.byted.broadcast.lite");
        boolean booleanValue2 = bool2 != null ? bool2.booleanValue() : false;
        if (booleanValue) {
            this.b.getJ().g().setValue(true);
            this.b.getJ().t().setValue(false);
            ILivePlayerClient ah = this.b.ah();
            if (ah != null) {
                ah.mute();
            }
        }
        a(booleanValue2);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        this.a = true;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        this.a = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029 A[Catch: Exception -> 0x0063, TryCatch #0 {Exception -> 0x0063, blocks: (B:6:0x000b, B:8:0x001d, B:13:0x0029, B:15:0x0037, B:21:0x0044, B:23:0x0052, B:26:0x005b, B:31:0x005f), top: B:5:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0044 A[Catch: Exception -> 0x0063, TryCatch #0 {Exception -> 0x0063, blocks: (B:6:0x000b, B:8:0x001d, B:13:0x0029, B:15:0x0037, B:21:0x0044, B:23:0x0052, B:26:0x005b, B:31:0x005f), top: B:5:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a(boolean r7) {
        /*
            r6 = this;
            java.lang.String r0 = "com.byted.broadcast.lite"
            com.bytedance.android.livesdk.chatroom.room.e r1 = r6.b
            boolean r1 = r1.getG()
            if (r1 == 0) goto Lb
            return
        Lb:
            com.bytedance.android.livesdk.chatroom.room.e r1 = r6.b     // Catch: java.lang.Exception -> L63
            java.lang.String r2 = r1.getQ()     // Catch: java.lang.Exception -> L63
            java.lang.Class<java.lang.CharSequence> r3 = java.lang.CharSequence.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r0)     // Catch: java.lang.Exception -> L63
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2     // Catch: java.lang.Exception -> L63
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L26
            boolean r2 = kotlin.e.n.a(r2)     // Catch: java.lang.Exception -> L63
            if (r2 == 0) goto L24
            goto L26
        L24:
            r2 = 0
            goto L27
        L26:
            r2 = 1
        L27:
            if (r2 == 0) goto L5f
            java.lang.String r2 = r1.getT()     // Catch: java.lang.Exception -> L63
            java.lang.Class<java.lang.CharSequence> r5 = java.lang.CharSequence.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r5, r0)     // Catch: java.lang.Exception -> L63
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2     // Catch: java.lang.Exception -> L63
            if (r2 == 0) goto L40
            boolean r2 = kotlin.e.n.a(r2)     // Catch: java.lang.Exception -> L63
            if (r2 == 0) goto L3e
            goto L40
        L3e:
            r2 = 0
            goto L41
        L40:
            r2 = 1
        L41:
            if (r2 != 0) goto L44
            goto L5f
        L44:
            java.lang.String r1 = r1.getR()     // Catch: java.lang.Exception -> L63
            java.lang.Class<java.lang.CharSequence> r2 = java.lang.CharSequence.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r2, r0)     // Catch: java.lang.Exception -> L63
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1     // Catch: java.lang.Exception -> L63
            if (r1 == 0) goto L58
            boolean r1 = kotlin.e.n.a(r1)     // Catch: java.lang.Exception -> L63
            if (r1 == 0) goto L59
        L58:
            r3 = 1
        L59:
            if (r3 != 0) goto L96
            r6.a(r4, r7)     // Catch: java.lang.Exception -> L63
            goto L96
        L5f:
            r6.a(r3, r7)     // Catch: java.lang.Exception -> L63
            goto L96
        L63:
            r7 = move-exception
            com.bytedance.android.livesdkapi.roomplayer.IRoomTaskGraph r1 = r6.getTaskGraph()
            java.lang.Class<com.bytedance.android.livesdk.chatroom.room.task.c> r2 = com.bytedance.android.livesdk.chatroom.room.task.EndRoomTask.class
            com.bytedance.android.livesdkapi.roomplayer.RoomError r3 = new com.bytedance.android.livesdkapi.roomplayer.RoomError
            r4 = -1
            r3.<init>(r4)
            java.lang.String r7 = r7.getMessage()
            if (r7 == 0) goto L77
            goto L79
        L77:
            java.lang.String r7 = ""
        L79:
            r3.setErrMsg(r7)
            com.bytedance.android.livesdkapi.roomplayer.EndReason$PLAYER_ERROR r7 = com.bytedance.android.livesdkapi.roomplayer.EndReason.PLAYER_ERROR.INSTANCE
            java.lang.Class<com.bytedance.android.livesdkapi.roomplayer.EndReason> r4 = com.bytedance.android.livesdkapi.roomplayer.EndReason.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r4, r0)
            com.bytedance.android.livesdkapi.roomplayer.EndReason r7 = (com.bytedance.android.livesdkapi.roomplayer.EndReason) r7
            r3.setReason(r7)
            java.lang.String r7 = "key_error"
            kotlin.n r7 = kotlin.t.a(r7, r3)
            java.util.Map r7 = kotlin.collections.ak.a(r7)
            r1.start(r2, r7)
        L96:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.room.task.PullStreamTask.a(boolean):void");
    }

    private final void a(boolean z, boolean z2) {
        if (kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(this.b.getJ().t().getValue(), Boolean.class, "com.byted.broadcast.lite"), true)) {
            com.bytedance.android.live.core.b_.a.c("pull_stream", "过滤 startPull is true -- " + this.b.getAl());
            return;
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getAj(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (!ZeusTransformUtils.instanceOf(context, Activity.class)) {
            context = null;
        }
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite");
        if (activity == null || !activity.isFinishing()) {
            LiveRoomPlayer.setCurInfo(this.b.getAl(), this.b.getT());
            if (z) {
                c(z2);
            } else {
                b(z2);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0024, code lost:
    
        if (r2 != null) goto L11;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void b(boolean r10) {
        /*
            Method dump skipped, instructions count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.room.task.PullStreamTask.b(boolean):void");
    }

    private final void c(boolean z) {
        MutableLiveData playerMute;
        Boolean bool;
        this.b.getJ().u().setValue(true);
        RoomSession roomSession = this.b;
        LiveRequest.Builder builder = new LiveRequest.Builder();
        String u = this.b.getU();
        kotlin.jvm.internal.l.b(u, "session.defaultResolution");
        LiveRequest.Builder resolution = builder.resolution(u);
        LiveMode z2 = this.b.getZ();
        kotlin.jvm.internal.l.b(z2, "session.streamType");
        LiveRequest build = resolution.streamType(z2).inBackground(z).build();
        build.setLegacyPullUrl(this.b.getR());
        build.setLegacySdkParams(this.b.getS());
        IRoomEventHub j = this.b.j();
        build.setMute((j == null || (playerMute = j.getPlayerMute()) == null || (bool = (Boolean) ZeusTransformUtils.preCheckCast(playerMute.getValue(), Boolean.class, "com.byted.broadcast.lite")) == null) ? false : bool.booleanValue());
        StreamUrlExtra.SrConfig y = this.b.getY();
        if (y != null) {
            build.setLegacySrConfig(new StreamSrConfig(y.enabled, y.antiAlias, y.strength));
        }
        build.getInAnchorInteractMode().setValue(Boolean.valueOf(this.b.getP()));
        build.isPortrait().setValue(Boolean.valueOf(this.b.getW() == 1));
        build.setSharePlayer(this.b.getB());
        if (!this.b.getB()) {
            build.setPreview(false);
        }
        ILivePlayerClient ah = this.b.ah();
        if (ah != null) {
            ILivePlayerControl.DefaultImpls.stream$default(ah, build, null, 2, null);
        }
        roomSession.a(build);
        this.b.getJ().t().setValue(true);
    }
}
