package com.bytedance.android.livesdk.chatroom.widget;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: AnchorGameStateWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u001f\u0010\b\u001a\u00020\u00072\u0010\u0010\t\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000b\u0018\u00010\nH\u0016¢\u0006\u0002\u0010\fJ\u001f\u0010\r\u001a\u00020\u00072\u0010\u0010\t\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000b\u0018\u00010\nH\u0016¢\u0006\u0002\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0012H\u0002J\b\u0010\u0013\u001a\u00020\u0007H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/widget/AnchorGameStateWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "()V", "messageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "onClear", "", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "onReceiveGameStateMessage", "Lcom/bytedance/android/livesdk/message/model/AnchorGameStateMessage;", "onUnload", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AnchorGameStateWidget extends LiveRecyclableWidget implements com.ss.ugc.live.b.a.c_.g {
    private com.ss.ugc.live.b.a.c_.d a;

    public void a(Object[] objArr) {
        this.a = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_message_manager", (Object) null), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
    }

    public void b(Object[] objArr) {
        com.ss.ugc.live.b.a.c_.d dVar = this.a;
        if (dVar != null) {
            dVar.a(MessageType.ANCHOR_GAME_STATE_MESSAGE.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
    }

    public void a_() {
        com.ss.ugc.live.b.a.c_.d dVar = this.a;
        if (dVar != null) {
            dVar.b(MessageType.ANCHOR_GAME_STATE_MESSAGE.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
    }

    public void q_() {
        super.q_();
        this.a = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast((Object) null, com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(bVar2, "message");
        if (bVar2.getIntType() == MessageType.ANCHOR_GAME_STATE_MESSAGE.getIntType()) {
            a((com.bytedance.android.livesdk.message.model.a) ZeusTransformUtils.preCheckCast(bVar2, com.bytedance.android.livesdk.message.model.a.class, "com.byted.broadcast.lite"));
        }
    }

    private final void a(com.bytedance.android.livesdk.message.model.a aVar) {
        IService a = com.bytedance.android.live.m.e.a(IBroadcastService.class);
        kotlin.jvm.internal.l.b(a, "ServiceManager.getServic…dcastService::class.java)");
        ((IBroadcastService) ZeusTransformUtils.preCheckCast(a, IBroadcastService.class, "com.byted.broadcast.lite")).setPlayingGame(aVar.b == 1);
    }
}
