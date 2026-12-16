package com.bytedance.android.livesdk.chatroom.widget;

import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: RoomContextInjector.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/widget/RoomContextInjector;", "Lcom/bytedance/ies/sdk/widgets/WidgetManager$IWidgetConfigHandler;", "dataContext", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "(Lcom/bytedance/android/livesdk/chatroom/RoomContext;)V", "onDestroy", "", "widget", "Lcom/bytedance/ies/sdk/widgets/Widget;", "onLoad", "onUnload", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.widget.k, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RoomContextInjector implements h.a {
    private final RoomContext a;

    public RoomContextInjector(RoomContext roomContext) {
        kotlin.jvm.internal.l.d(roomContext, "dataContext");
        this.a = roomContext;
    }

    public void a(Widget widget) {
        kotlin.jvm.internal.l.d(widget, "widget");
        if (!ZeusTransformUtils.instanceOf(widget, HasRoomContext.class)) {
            widget = null;
        }
        HasRoomContext hasRoomContext = (HasRoomContext) ZeusTransformUtils.preCheckCast(widget, HasRoomContext.class, "com.byted.broadcast.lite");
        if (hasRoomContext != null) {
            hasRoomContext.setRoomContext(this.a);
        }
    }

    public void b(Widget widget) {
        kotlin.jvm.internal.l.d(widget, "widget");
        if (!ZeusTransformUtils.instanceOf(widget, HasRoomContext.class)) {
            widget = null;
        }
        HasRoomContext hasRoomContext = (HasRoomContext) ZeusTransformUtils.preCheckCast(widget, HasRoomContext.class, "com.byted.broadcast.lite");
        if (hasRoomContext != null) {
            hasRoomContext.setRoomContext(null);
        }
    }

    public void c(Widget widget) {
        kotlin.jvm.internal.l.d(widget, "widget");
        if (!ZeusTransformUtils.instanceOf(widget, HasRoomContext.class)) {
            widget = null;
        }
        HasRoomContext hasRoomContext = (HasRoomContext) ZeusTransformUtils.preCheckCast(widget, HasRoomContext.class, "com.byted.broadcast.lite");
        if (hasRoomContext != null) {
            hasRoomContext.setRoomContext(null);
        }
    }
}
