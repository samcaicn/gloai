package com.bytedance.android.livesdk.chatroom.widget;

import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;

/* compiled from: RoomWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u001a\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0\nJ\u0014\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\fJ\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/widget/RoomWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveWidget;", "Lcom/bytedance/android/livesdk/chatroom/widget/HasRoomContext;", "()V", "dataContext", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "getRoomContext", "runWithRoomEntered", "", "consumer", "Lkotlin/Function1;", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "Lcom/bytedance/android/live/core/utils/functional/Consumer;", "setRoomContext", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class RoomWidget extends LiveWidget implements HasRoomContext {
    protected RoomContext dataContext;

    /* compiled from: RoomWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T> implements com.bytedance.android.live.core.utils.a.a<Room> {
        final /* synthetic */ Function1 a;

        a(Function1 function1) {
            this.a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((Room) ZeusTransformUtils.preCheckCast(obj, Room.class, "com.byted.broadcast.lite"));
        }

        public final void a(Room room) {
            Function1 function1 = this.a;
            kotlin.jvm.internal.l.b(room, "it");
            function1.invoke(room);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RoomWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/live/datacontext/util/Optional;", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<com.bytedance.live.datacontext.a.b<? extends Room>> {
        final /* synthetic */ com.bytedance.android.live.core.utils.a.a a;

        b(com.bytedance.android.live.core.utils.a.a aVar) {
            this.a = (com.bytedance.android.live.core.utils.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.core.utils.a.a.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.live.datacontext.a.b) ZeusTransformUtils.preCheckCast(obj, com.bytedance.live.datacontext.a.b.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.live.datacontext.a.b<? extends Room> bVar) {
            com.bytedance.android.live.core.utils.a.a aVar = this.a;
            kotlin.jvm.internal.l.b(bVar, "it");
            aVar.accept(com.bytedance.live.datacontext.util.c.a(bVar));
        }
    }

    /* renamed from: getRoomContext, reason: from getter */
    public RoomContext getDataContext() {
        return this.dataContext;
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.HasRoomContext
    public void setRoomContext(RoomContext roomContext) {
        this.dataContext = roomContext;
    }

    public final void runWithRoomEntered(Function1<? super Room, ab> consumer) {
        Function1 function1 = (Function1) ZeusTransformUtils.wrapperContextForParams(consumer, Function1.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(function1, "consumer");
        runWithRoomEntered((com.bytedance.android.live.core.utils.a.a<Room>) ZeusTransformUtils.preCheckCast(new a(function1), com.bytedance.android.live.core.utils.a.a.class, "com.byted.broadcast.lite"));
    }

    public final void runWithRoomEntered(com.bytedance.android.live.core.utils.a.a<Room> aVar) {
        com.bytedance.android.live.core.utils.a.a aVar2 = (com.bytedance.android.live.core.utils.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.core.utils.a.a.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(aVar2, "consumer");
        RoomContext roomContext = this.dataContext;
        if (roomContext != null) {
            Room room = (Room) ZeusTransformUtils.preCheckCast(roomContext.t().a(), Room.class, "com.byted.broadcast.lite");
            if (room != null) {
                aVar2.accept(room);
            } else {
                ((y) ZeusTransformUtils.preCheckCast(roomContext.t().b().as((ObservableConverter) ZeusTransformUtils.preCheckCast(autoDispose(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new b(aVar2), Consumer.class, "com.byted.broadcast.lite"));
            }
        }
    }
}
