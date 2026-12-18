package com.bytedance.android.livesdk.chatroom.room.task;

import com.bytedance.android.livesdk.chatroom.detail.a;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.IRoomTask;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: FetchRoomForInteractTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0002J\u001c\u0010\u0007\u001a\u00020\u00062\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/room/task/FetchRoomForInteractTask;", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomTask;", "session", "Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;", "(Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;)V", "fetchRoomStateForInteract", "", "process", "extra", "", "", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.room.task.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class FetchRoomForInteractTask extends IRoomTask {
    private final RoomSession a;

    public FetchRoomForInteractTask(RoomSession roomSession) {
        kotlin.jvm.internal.l.d(roomSession, "session");
        this.a = roomSession;
    }

    public void process(Map<String, ? extends Object> extra) {
        kotlin.jvm.internal.l.d((Map) ZeusTransformUtils.wrapperContextForParams(extra, Map.class, "com.byted.broadcast.lite"), "extra");
        a();
    }

    private final void a() {
        if (this.a.getZ() != LiveMode.THIRD_PARTY) {
            return;
        }
        this.a.b(new com.bytedance.android.livesdk.chatroom.detail.g((a.InterfaceC0059a) ZeusTransformUtils.preCheckCast(new a(), a.InterfaceC0059a.class, "com.byted.broadcast.lite"), this.a.getAl(), "orientation_change"));
        com.bytedance.android.livesdk.chatroom.detail.g ad = this.a.getAd();
        if (ad != null) {
            ad.a();
        }
    }

    /* compiled from: FetchRoomForInteractTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"com/bytedance/android/livesdk/chatroom/room/task/FetchRoomForInteractTask$fetchRoomStateForInteract$fetchListener$1", "Lcom/bytedance/android/livesdk/chatroom/detail/BaseRoomFetcher$FetchListener;", "onFetchFailed", "", "errorCode", "", "errMsg", "", "onFetched", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.task.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements a.InterfaceC0059a {
        a() {
        }

        @Override // com.bytedance.android.livesdk.chatroom.detail.a.InterfaceC0059a
        public void a(int i, String str) {
            com.bytedance.android.live.core.b_.a.e("FetchRoomForInteractTask", "fetchRoomStateForInteract, fetch fail:errorCode=" + i + ",errMsg=" + str);
        }

        @Override // com.bytedance.android.livesdk.chatroom.detail.a.InterfaceC0059a
        public void a(Room room) {
            kotlin.jvm.internal.l.d(room, "room");
            Room m = FetchRoomForInteractTask.this.a.getM();
            if (m != null) {
                m.linkMap = room.linkMap;
                m.setWithLinkMic(room.isWithLinkMic());
                m.setLinkMicInfo(room.getLinkMicInfo());
            }
            com.bytedance.android.live.linkpk.c.h().aB = false;
            com.bytedance.ies.sdk.widgets.a an = FetchRoomForInteractTask.this.a.getAn();
            if (an != null) {
                an.a("data_interact_update_room", room);
            }
        }
    }
}
