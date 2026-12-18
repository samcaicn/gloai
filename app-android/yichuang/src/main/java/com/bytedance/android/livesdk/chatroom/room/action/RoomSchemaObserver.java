package com.bytedance.android.livesdk.chatroom.room.action;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.live.core.b_.a;
import com.bytedance.android.livesdk.chatroom.h_;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.EnterExtra;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.IRoomLifecycleObserver;
import com.bytedance.android.livesdkapi.roomplayer.RoomError;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: RoomSchemaObserver.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0002J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J2\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/room/action/RoomSchemaObserver;", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomLifecycleObserver;", "roomSession", "Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;", "args", "Landroid/os/Bundle;", "(Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;Landroid/os/Bundle;)V", "handleSchema", "", "onEnter", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "enterExtra", "Lcom/bytedance/android/livesdkapi/depend/model/live/EnterExtra;", "onExit", "roomId", "", "userId", "", "fromNotification", "", "error", "Lcom/bytedance/android/livesdkapi/roomplayer/RoomError;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.room.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class RoomSchemaObserver implements IRoomLifecycleObserver {
    private final RoomSession a;
    private final Bundle b;

    public void onExit(long roomId, String userId, boolean fromNotification, Room room, RoomError error) {
        l.d(userId, "userId");
        l.d(error, "error");
    }

    public RoomSchemaObserver(RoomSession roomSession, Bundle bundle) {
        l.d(roomSession, "roomSession");
        l.d(bundle, "args");
        this.a = roomSession;
        this.b = bundle;
    }

    private final void a() {
        String string;
        a.c("RoomSchemaObserver", "schema=" + this.a.getF().getQ());
        Bundle a = h.a(this.b);
        if (a == null || (string = a.getString("extra_live_enter_room_handle_schema", "")) == null) {
            return;
        }
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            liveService.handleSchema((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getAj(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Uri.parse(string));
        }
        a.remove("extra_live_enter_room_handle_schema");
    }

    public void onEnter(Room room, EnterExtra enterExtra) {
        l.d(room, "room");
        l.d(enterExtra, "enterExtra");
        a();
    }
}
