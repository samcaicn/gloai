package com.bytedance.android.livesdk.chatroom.room.task;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.media.api.IMediaReplayCallback;
import com.bytedance.android.live.media.api.IMediaReplayService;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.roomplayer.EndReason;
import com.bytedance.android.livesdkapi.roomplayer.IRoomTask;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.t;

/* compiled from: EndMediaRoomTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0002J\u001c\u0010\u0007\u001a\u00020\u00062\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/room/task/EndMediaRoomTask;", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomTask;", "session", "Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;", "(Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;)V", "endMediaRoom", "", "process", "extra", "", "", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.room.task.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class EndMediaRoomTask extends IRoomTask {
    private final RoomSession a;

    public EndMediaRoomTask(RoomSession roomSession) {
        kotlin.jvm.internal.l.d(roomSession, "session");
        this.a = roomSession;
    }

    public void process(Map<String, ? extends Object> extra) {
        kotlin.jvm.internal.l.d((Map) ZeusTransformUtils.wrapperContextForParams(extra, Map.class, "com.byted.broadcast.lite"), "extra");
        a();
    }

    private final void a() {
        IMediaReplayService iMediaReplayService = (IMediaReplayService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMediaReplayService.class), IMediaReplayService.class, "com.byted.broadcast.lite");
        if (iMediaReplayService == null) {
            com.bytedance.android.livesdk.log.j.b().b("ttlive_room_exit", "endMediaRoom cause to hide interaction; id" + this.a.getAl());
            getTaskGraph().start(EndRoomTask.class, ak.a(t.a("key_end_reason", EndReason.MEDIA_END.INSTANCE)));
            return;
        }
        if (this.a.getG() || this.a.ac().invoke() == null) {
            return;
        }
        this.a.a(true);
        long al = this.a.getAl();
        Object invoke = this.a.ac().invoke();
        if (invoke == null) {
            kotlin.jvm.internal.l.a();
        }
        iMediaReplayService.checkReplay(al, (LifecycleOwner) ZeusTransformUtils.preCheckCast(invoke, LifecycleOwner.class, "com.byted.broadcast.lite"), (IMediaReplayCallback) ZeusTransformUtils.preCheckCast(new a(this, iMediaReplayService), IMediaReplayCallback.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: EndMediaRoomTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/chatroom/room/task/EndMediaRoomTask$endMediaRoom$1", "Lcom/bytedance/android/live/media/api/IMediaReplayCallback;", "onResult", "", "mediaRoomMetaResponse", "Lcom/bytedance/android/live/media/api/MediaRoomMetaResponse;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.task.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements IMediaReplayCallback {
        final /* synthetic */ EndMediaRoomTask a;
        final /* synthetic */ IMediaReplayService b;

        a(EndMediaRoomTask endMediaRoomTask, IMediaReplayService iMediaReplayService) {
            IMediaReplayService iMediaReplayService2 = (IMediaReplayService) ZeusTransformUtils.wrapperContextForParams(iMediaReplayService, IMediaReplayService.class, "com.byted.broadcast.lite");
            this.a = endMediaRoomTask;
            this.b = iMediaReplayService2;
        }
    }
}
