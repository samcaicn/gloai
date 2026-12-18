package com.bytedance.android.livesdk.chatroom.game;

import android.os.Bundle;
import android.view.View;
import com.bytedance.android.live.room.e;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.dp;
import com.bytedance.android.livesdk.message.model.i;
import com.bytedance.android.livesdk.utils.ba;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.ies.sdk.widgets.g;
import com.ss.ugc.live.b.a.a_.b;
import com.ss.ugc.live.b.a.c_.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.u;

/* compiled from: GameInteractionDelegate.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010-\u001a\u00020\u0010H\u0016J\u0006\u0010.\u001a\u00020/J\u001c\u00100\u001a\u00020\u00102\b\u00101\u001a\u0004\u0018\u0001022\b\u00103\u001a\u0004\u0018\u000104H\u0016J\u0010\u00105\u001a\u00020\u00102\u0006\u00106\u001a\u000207H\u0016J\u0006\u00108\u001a\u00020\u0010J\u0006\u00109\u001a\u00020/J\u001a\u0010:\u001a\u00020/2\u0006\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010>H\u0016J\u0016\u0010?\u001a\u00020/2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020B0AH\u0016J\u0016\u0010C\u001a\u00020/2\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\"R\u0014\u0010\u0004\u001a\u00020\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0006\u001a\u00020\u0007X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u00020\u0010X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0011\"\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u0016X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010'\u001a\u0004\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006D"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/game/GameAbsInteractionDelegate;", "", "roomContext", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "fragmentCallback", "Lcom/bytedance/android/livesdk/chatroom/game/FragmentDelegateCallback;", "(Lcom/bytedance/android/livesdk/chatroom/RoomContext;Lcom/bytedance/ies/sdk/widgets/DataCenter;Lcom/bytedance/android/livesdk/chatroom/game/FragmentDelegateCallback;)V", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "getFragmentCallback", "()Lcom/bytedance/android/livesdk/chatroom/game/FragmentDelegateCallback;", "gameQuizWidget", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/GameQuizWidget;", "isGeneralGame", "", "()Z", "isVideoHorizontal", "setVideoHorizontal", "(Z)V", "liveMode", "Lcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;", "getLiveMode", "()Lcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;", "messageListener", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "getMessageListener", "()Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "messageListener$delegate", "Lkotlin/Lazy;", "getRoomContext", "()Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "videoBottom", "", "getVideoBottom", "()I", "setVideoBottom", "(I)V", "widgetManager", "Lcom/bytedance/ies/sdk/widgets/RecyclableWidgetManager;", "getWidgetManager", "()Lcom/bytedance/ies/sdk/widgets/RecyclableWidgetManager;", "setWidgetManager", "(Lcom/bytedance/ies/sdk/widgets/RecyclableWidgetManager;)V", "canShowCommentWidget", "continueAfterWidgetLoaded", "", "handleIllegalRemindMsg", "liveStatusListener", "Lcom/bytedance/android/live/room/IInteractionFragment$Callback;", "remindMessage", "Lcom/bytedance/android/livesdk/message/model/RemindMessage;", "handleMsg", "message", "Lcom/bytedance/android/livesdk/message/model/BaseLiveMessage;", "isEnterWidgetSyncLoad", "onDestroy", "prepareWidgets", "rootView", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "provideListenMessages", "list", "", "Lcom/bytedance/android/livesdkapi/depend/message/MessageType;", "updateVideoDirection", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.e.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class GameAbsInteractionDelegate {
    private final LiveMode a;
    private g b;
    private boolean c;
    private int d;
    private final boolean e;
    private final kotlin.g f;
    private final RoomContext g;
    private final com.bytedance.ies.sdk.widgets.a h;
    private final FragmentDelegateCallback i;

    private final com.ss.ugc.live.b.a.c_.g f() {
        return (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this.f.a(), com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite");
    }

    public void a(List<MessageType> list) {
        l.d((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), "list");
    }

    public boolean a(e.a aVar, dp dpVar) {
        return false;
    }

    public boolean a(i iVar) {
        l.d(iVar, "message");
        return false;
    }

    public final boolean c() {
        return false;
    }

    public GameAbsInteractionDelegate(RoomContext roomContext, com.bytedance.ies.sdk.widgets.a aVar, FragmentDelegateCallback fragmentDelegateCallback) {
        FragmentDelegateCallback fragmentDelegateCallback2 = (FragmentDelegateCallback) ZeusTransformUtils.wrapperContextForParams(fragmentDelegateCallback, FragmentDelegateCallback.class, "com.byted.broadcast.lite");
        l.d(roomContext, "roomContext");
        l.d(aVar, "dataCenter");
        l.d(fragmentDelegateCallback2, "fragmentCallback");
        this.g = roomContext;
        this.h = aVar;
        this.i = fragmentDelegateCallback2;
        LiveMode streamType = ((Room) ZeusTransformUtils.preCheckCast(roomContext.a().a(), Room.class, "com.byted.broadcast.lite")).getStreamType();
        l.b(streamType, "roomContext.room.value.streamType");
        this.a = streamType;
        this.c = true;
        Room room = (Room) ZeusTransformUtils.preCheckCast(roomContext.a().a(), Room.class, "com.byted.broadcast.lite");
        this.e = (room.isD3Room() || room.isKoiRoom() || room.isStar()) ? false : true;
        this.f = h.a((Function0) ZeusTransformUtils.preCheckCast(new a(), Function0.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: e, reason: from getter */
    public final RoomContext getG() {
        return this.g;
    }

    public final void a(g gVar) {
        this.b = gVar;
    }

    /* compiled from: GameInteractionDelegate.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.e.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a extends m implements Function0<com.ss.ugc.live.b.a.c_.g> {
        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.ss.ugc.live.b.a.c_.g invoke() {
            return (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(new com.ss.ugc.live.b.a.c_.g() { // from class: com.bytedance.android.livesdk.chatroom.e.b.a.1
                public final void onMessage(b bVar) {
                    b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
                    GameAbsInteractionDelegate gameAbsInteractionDelegate = GameAbsInteractionDelegate.this;
                    if (bVar2 == null) {
                        throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.message.model.BaseLiveMessage");
                    }
                    gameAbsInteractionDelegate.a((i) ZeusTransformUtils.preCheckCast(bVar2, i.class, "com.byted.broadcast.lite"));
                }
            }, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite");
        }
    }

    public void a(View view, Bundle bundle) {
        l.d(view, "rootView");
    }

    public final void a() {
        d a2 = ba.a();
        if (a2 != null) {
            List<MessageType> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
            a(list);
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                a2.a(((MessageType) ZeusTransformUtils.preCheckCast(it.next(), MessageType.class, "com.byted.broadcast.lite")).getIntType(), f());
            }
        }
    }

    public final void b() {
        d a2 = ba.a();
        if (a2 != null) {
            a2.a(f());
        }
    }

    public boolean d() {
        Room room = (Room) ZeusTransformUtils.preCheckCast(this.g.a().a(), Room.class, "com.byted.broadcast.lite");
        if (room.getRoomAuthStatus() == null) {
            return true;
        }
        RoomAuthStatus roomAuthStatus = room.getRoomAuthStatus();
        l.b(roomAuthStatus, "it.roomAuthStatus");
        return roomAuthStatus.isEnableChat();
    }

    public final void a(boolean z, int i) {
        this.c = z;
        this.d = i;
    }
}
