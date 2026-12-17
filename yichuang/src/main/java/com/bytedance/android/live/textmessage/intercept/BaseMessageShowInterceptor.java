package com.bytedance.android.live.textmessage.intercept;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.textmessage.model.i;
import com.bytedance.android.live.textmessage.model.m;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdk.gift.model.c;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.az;
import com.bytedance.android.livesdk.message.model.bb;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: BaseMessageShowInterceptor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\u0007\u001a\u00020\b2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/textmessage/intercept/BaseMessageShowInterceptor;", "Lcom/bytedance/android/live/textmessage/intercept/IMessageShowInterceptor;", "currRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "getCurrRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "onIntercepted", "", "textMessage", "Lcom/bytedance/android/livesdk/chatroom/textmessage/AbsTextMessage;", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.textmessage.d.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class BaseMessageShowInterceptor implements IMessageShowInterceptor {
    private final Room a;

    public BaseMessageShowInterceptor(Room room) {
        l.d(room, "currRoom");
        this.a = room;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.android.livesdk.message.model.i, java.lang.Object] */
    @Override // com.bytedance.android.live.textmessage.intercept.IMessageShowInterceptor
    public boolean a(b<?> bVar) {
        c findGiftById;
        l.d(bVar, "textMessage");
        var t = bVar.t();
        if (t == 0 || !t.isCurrentRoom(this.a.getId()) || !t.canText()) {
            return true;
        }
        if (!this.a.isLiteTobBroadcast() && ((ZeusTransformUtils.instanceOf(bVar, m.class) || ZeusTransformUtils.instanceOf(bVar, com.bytedance.android.live.textmessage.model.l.class) || ZeusTransformUtils.instanceOf(bVar, i.class)) && this.a.giftMessageStyle == 1)) {
            return true;
        }
        MessageType messageType = t.getMessageType();
        if (messageType != null) {
            switch (b.a[messageType.ordinal()]) {
                case 1:
                    if (e.a(IGiftService.class) == null) {
                        return false;
                    }
                    bb bbVar = (bb) ZeusTransformUtils.preCheckCast((Object) t, bb.class, "com.byted.broadcast.lite");
                    if (bbVar.s() != null) {
                        findGiftById = bbVar.s();
                    } else {
                        findGiftById = ((IGiftService) ZeusTransformUtils.preCheckCast(e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).findGiftById(bbVar.g());
                    }
                    if (!this.a.isLiteTobBroadcast()) {
                        boolean t2 = bbVar.t();
                        if (findGiftById != null && findGiftById.f()) {
                            t2 = true;
                        }
                        if (findGiftById == null || findGiftById.getType() != 11) {
                            return t2;
                        }
                        return true;
                    }
                    if (((bb) ZeusTransformUtils.preCheckCast((Object) t, bb.class, "com.byted.broadcast.lite")).l() == 0 && findGiftById != null && findGiftById.getType() == 1) {
                        return true;
                    }
                    break;
                case 2:
                    if (e.a(IGiftService.class) == null) {
                        return false;
                    }
                    return ((az) ZeusTransformUtils.preCheckCast((Object) t, az.class, "com.byted.broadcast.lite")).g();
                case 3:
                    if (e.a(IGiftService.class) == null) {
                        return false;
                    }
                    if (t.getBaseMessage() == null || t.getBaseMessage().displayText == null) {
                        return true;
                    }
                    break;
                case 4:
                    if (ZeusTransformUtils.instanceOf((Object) t, com.bytedance.android.livesdk.message.model.c.class) && (!((com.bytedance.android.livesdk.message.model.c) ZeusTransformUtils.preCheckCast((Object) t, com.bytedance.android.livesdk.message.model.c.class, "com.byted.broadcast.lite")).g() || t.getBaseMessage() == null || t.getBaseMessage().displayText == null)) {
                        return true;
                    }
                    break;
                case 5:
                    IService a = e.a(com.bytedance.android.live.room.m.class);
                    l.b(a, "ServiceManager.getServic…IRoomService::class.java)");
                    ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
                    break;
                case 6:
                case 7:
                    IService a2 = e.a(com.bytedance.android.live.room.m.class);
                    l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
                    Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
                    if (currentRoom != null) {
                        return currentRoom.isD3Room();
                    }
                    break;
                case 8:
                case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                    return true;
            }
        }
        return false;
    }
}
