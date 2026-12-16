package com.bytedance.android.livesdk.gift.platform.core.utils;

import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.ab;
import com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogUIStrategy;
import com.bytedance.android.livesdk.gift.util.a;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.c.a.g;
import com.bytedance.c.a.j;
import com.bytedance.c.a.w;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: GiftUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001e\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u001a\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n\u001a\u0006\u0010\u000b\u001a\u00020\u0007¨\u0006\f"}, d2 = {"getRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "roomContext", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "isInComeToCoinsLeftToRecharge", "", "isVertical", "event", "Lcom/bytedance/android/livesdk/chatroom/event/LiveLoginEvent;", "isLogin", "livegift-impl_release"}, k = 2, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class f {
    public static final boolean a(boolean z, ab abVar) {
        return ((IGiftDialogUIStrategy) ZeusTransformUtils.preCheckCast(a.c().a(IGiftDialogUIStrategy.class), IGiftDialogUIStrategy.class, "com.byted.broadcast.lite")).f() && z && a() && (abVar == null || (abVar.b != null && abVar.a));
    }

    public static final boolean a() {
        return ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d();
    }

    public static /* synthetic */ Room a(com.bytedance.ies.sdk.widgets.a aVar, RoomContext roomContext, int i, Object obj) {
        if ((i & 2) != 0) {
            roomContext = (RoomContext) ZeusTransformUtils.preCheckCast((Object) null, RoomContext.class, "com.byted.broadcast.lite");
        }
        return a(aVar, roomContext);
    }

    public static final Room a(com.bytedance.ies.sdk.widgets.a aVar, RoomContext roomContext) {
        Room room;
        w<Room> a;
        Room room2;
        w<Room> a2;
        Room room3;
        if (roomContext != null && (a2 = roomContext.a()) != null && (room3 = (Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite")) != null) {
            return room3;
        }
        g a3 = j.a(RoomContext.class);
        if (!ZeusTransformUtils.instanceOf(a3, RoomContext.class)) {
            a3 = null;
        }
        RoomContext roomContext2 = (RoomContext) ZeusTransformUtils.preCheckCast((g) ZeusTransformUtils.preCheckCast((RoomContext) ZeusTransformUtils.preCheckCast(a3, RoomContext.class, "com.byted.broadcast.lite"), g.class, "com.byted.broadcast.lite"), RoomContext.class, "com.byted.broadcast.lite");
        if (roomContext2 != null && (a = roomContext2.a()) != null && (room2 = (Room) ZeusTransformUtils.preCheckCast(a.a(), Room.class, "com.byted.broadcast.lite")) != null) {
            return room2;
        }
        if (aVar == null || (room = (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite")) == null) {
            return null;
        }
        return room;
    }
}
