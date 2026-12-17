package com.bytedance.android.livesdk.chatroom.room.task;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.media.api.IMediaReplayListener;
import com.bytedance.android.live.media.api.IMediaReplayService;
import com.bytedance.android.live.media.api.MediaRoomMeta;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.roomplayer.EndReason;
import com.bytedance.android.livesdkapi.roomplayer.IRoomTask;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.t;

/* compiled from: StartMediaReplayTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/room/task/StartMediaReplayTask;", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomTask;", "session", "Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;", "(Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;)V", "process", "", "extra", "", "", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.room.task.k, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class StartMediaReplayTask extends IRoomTask {
    private final RoomSession a;

    public StartMediaReplayTask(RoomSession roomSession) {
        kotlin.jvm.internal.l.d(roomSession, "session");
        this.a = roomSession;
    }

    public void process(Map<String, ? extends Object> extra) {
        FrameLayout frameLayout;
        com.bytedance.ies.sdk.widgets.a an;
        kotlin.jvm.internal.l.d((Map) ZeusTransformUtils.wrapperContextForParams(extra, Map.class, "com.byted.broadcast.lite"), "extra");
        if (this.a.getM() != null) {
            IMediaReplayService iMediaReplayService = (IMediaReplayService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMediaReplayService.class), IMediaReplayService.class, "com.byted.broadcast.lite");
            if (iMediaReplayService == null) {
                com.bytedance.android.livesdk.log.j.b().b("ttlive_room_exit", "startMediaReplay cause to hide interaction; id" + this.a.getAl());
                getTaskGraph().start(EndRoomTask.class, ak.a(t.a("key_end_reason", EndReason.MEDIA_END.INSTANCE)));
                return;
            }
            if (this.a.getG()) {
                return;
            }
            this.a.a(true);
            this.a.getJ().v().setValue(true);
            MediaRoomMeta mediaRoomMeta = new MediaRoomMeta();
            Fragment fragment = (Fragment) ZeusTransformUtils.preCheckCast(this.a.ac().invoke(), Fragment.class, "com.byted.broadcast.lite");
            if (fragment == null || (frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(fragment.getView().findViewById(ZeusTransformUtils.mapRes(R.id.media_replay_container, "id", "media_replay_container")), FrameLayout.class, "com.byted.broadcast.lite")) == null || (an = this.a.getAn()) == null) {
                return;
            }
            iMediaReplayService.startReplay((ViewGroup) ZeusTransformUtils.preCheckCast(frameLayout, ViewGroup.class, "com.byted.broadcast.lite"), 1.0f, an, mediaRoomMeta, (IMediaReplayListener) ZeusTransformUtils.preCheckCast(this.a.getH(), IMediaReplayListener.class, "com.byted.broadcast.lite"));
        }
    }
}
