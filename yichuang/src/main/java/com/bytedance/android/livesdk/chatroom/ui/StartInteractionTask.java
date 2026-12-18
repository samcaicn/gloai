package com.bytedance.android.livesdk.chatroom.ui;

import android.view.View;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.api.GameConfigApi;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.dp;
import com.bytedance.android.livesdk.message.model.dy;
import com.bytedance.android.livesdkapi.depend.model.live.ConfigExtra;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomTask;
import com.google.gson.Gson;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.functions.Consumer;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: StartInteractionTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\nH\u0002J\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u001c\u0010\u0014\u001a\u00020\n2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00170\u0016H\u0016J\b\u0010\u0018\u001a\u00020\nH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/StartInteractionTask;", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomTask;", "session", "Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;", "radioCoverView", "Lcom/bytedance/android/live/core/widget/HSImageView;", "radioDarkBackgroundView", "Landroid/view/View;", "(Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;Lcom/bytedance/android/live/core/widget/HSImageView;Landroid/view/View;)V", "enterIllegalState", "", "msg", "", "exitIllegalState", "fetchGameConfig", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "onIllegalStatus", "remindMessage", "Lcom/bytedance/android/livesdk/message/model/RemindMessage;", "process", "extra", "", "", "startInteraction", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.ui.aq, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class StartInteractionTask extends IRoomTask {
    private final RoomSession a;
    private final HSImageView b;
    private final View c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StartInteractionTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "config", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdkapi/depend/model/live/ConfigExtra;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.aq$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a<T> implements Consumer<com.bytedance.android.live.network.response.d<ConfigExtra>> {
        a() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<ConfigExtra> dVar) {
            ConfigExtra configExtra = (ConfigExtra) ZeusTransformUtils.preCheckCast(dVar.data, ConfigExtra.class, "com.byted.broadcast.lite");
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(configExtra != null ? configExtra.getExtra() : null, CharSequence.class, "com.byted.broadcast.lite");
            if (charSequence == null || kotlin.e.n.a(charSequence)) {
                return;
            }
            Gson gson = GsonHelper.get();
            ConfigExtra configExtra2 = dVar.data;
            if (configExtra2 == null) {
                kotlin.jvm.internal.l.a();
            }
            dy a = com.bytedance.android.livesdk.chatroom.bl.b.a(StartInteractionTask.this.a.getAl(), ((ConfigExtra.Extra) ZeusTransformUtils.preCheckCast(gson.fromJson(((ConfigExtra) ZeusTransformUtils.preCheckCast(configExtra2, ConfigExtra.class, "com.byted.broadcast.lite")).getExtra(), ConfigExtra.Extra.class), ConfigExtra.Extra.class, "com.byted.broadcast.lite")).getLegalText());
            kotlin.jvm.internal.l.b(a, "MessageConstructHelper.g….roomId, extra.legalText)");
            com.bytedance.android.livesdk.message.model.i iVar = (com.bytedance.android.livesdk.message.model.i) ZeusTransformUtils.preCheckCast(a, com.bytedance.android.livesdk.message.model.i.class, "com.byted.broadcast.lite");
            com.bytedance.ies.sdk.widgets.a an = StartInteractionTask.this.a.getAn();
            if (an != null) {
                an.a("data_room_game_extra_status", iVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StartInteractionTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.aq$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<Throwable> {
        public static final b a = new b();

        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            com.bytedance.android.live.core.b_.a.b("gameConfigFetch", th);
        }
    }

    public StartInteractionTask(RoomSession roomSession, HSImageView hSImageView, View view) {
        kotlin.jvm.internal.l.d(roomSession, "session");
        kotlin.jvm.internal.l.d(hSImageView, "radioCoverView");
        kotlin.jvm.internal.l.d(view, "radioDarkBackgroundView");
        this.a = roomSession;
        this.b = hSImageView;
        this.c = view;
    }

    public void process(Map<String, ? extends Object> extra) {
        kotlin.jvm.internal.l.d((Map) ZeusTransformUtils.wrapperContextForParams(extra, Map.class, "com.byted.broadcast.lite"), "extra");
        com.bytedance.android.livesdk.log.j.b().b("ttlive_room", "start interaction task " + this.a.getAl());
        a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0179, code lost:
    
        if (r5 != null) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a() {
        /*
            Method dump skipped, instructions count: 401
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.StartInteractionTask.a():void");
    }

    private final void a(Room room) {
        ((GameConfigApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(GameConfigApi.class), GameConfigApi.class, "com.byted.broadcast.lite")).fetchGameConfigExtra(room.getId(), room.gameExtraInfo.gameId, room.gameExtraInfo.kind).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(b.a, Consumer.class, "com.byted.broadcast.lite"));
    }

    private final void a(dp dpVar) {
        if (getTaskGraph().isDestroyed()) {
            return;
        }
        boolean z = dpVar.a() == 2;
        if (z == this.a.getO()) {
            return;
        }
        this.a.c(z);
        this.a.getJ().l().setValue(Boolean.valueOf(z));
        if (this.a.getO()) {
            String str = dpVar.a;
            kotlin.jvm.internal.l.b(str, "remindMessage.content");
            a(str);
            return;
        }
        b();
    }

    private final void a(String str) {
        ILivePlayerClient ah;
        if (getTaskGraph().isDestroyed() || (ah = this.a.ah()) == null) {
            return;
        }
        ah.mute();
    }

    private final void b() {
        ILivePlayerClient ah;
        if (getTaskGraph().isDestroyed() || (ah = this.a.ah()) == null) {
            return;
        }
        ah.unmute();
    }
}
