package com.bytedance.android.live.media.api;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import kotlin.Metadata;

/* compiled from: IMediaReplayService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u000bH&J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H&J\b\u0010\u0011\u001a\u00020\u0010H&J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0013\u001a\u00020\u0010H&J\b\u0010\u0014\u001a\u00020\u0003H&J\b\u0010\u0015\u001a\u00020\u0003H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0005H&J\u0018\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0010H&J\u0010\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001dH&J0\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H&J\b\u0010(\u001a\u00020\u0003H&J\u0010\u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u0010H&J\u0018\u0010+\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u0010H&¨\u0006-"}, d2 = {"Lcom/bytedance/android/live/media/api/IMediaReplayService;", "Lcom/bytedance/android/live/base/IService;", "checkReplay", "", "roomId", "", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "mediaReplayCallback", "Lcom/bytedance/android/live/media/api/IMediaReplayCallback;", "getCurrentTime", "", "getDuration", "getVideoControlWidget", "Lcom/bytedance/ies/sdk/widgets/LiveWidget;", "isPortrait", "", "isPlaying", "isReplaySync", "isShowGenerating", "pause", "play", "seekTo", "setInteractionVisibility", "container", "Landroid/view/View;", "visible", "shouldStartReplay", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "startReplay", "Landroid/view/ViewGroup;", "pullVideoRatio", "", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "mediaRoomMeta", "Lcom/bytedance/android/live/media/api/MediaRoomMeta;", "mediaReplayListener", "Lcom/bytedance/android/live/media/api/IMediaReplayListener;", "stopReplay", "updatePlaying", "playing", "updateReplayState", "isReplay", "livemedia-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IMediaReplayService extends IService {
    void checkReplay(long j, LifecycleOwner lifecycleOwner, IMediaReplayCallback iMediaReplayCallback);

    int getCurrentTime();

    int getDuration();

    LiveWidget getVideoControlWidget(boolean isPortrait);

    boolean isPlaying();

    boolean isReplaySync(long roomId);

    boolean isShowGenerating();

    void pause();

    void play();

    void seekTo(long seekTo);

    void setInteractionVisibility(View container, boolean visible);

    boolean shouldStartReplay(Room room);

    void startReplay(ViewGroup viewGroup, float f, com.bytedance.ies.sdk.widgets.a aVar, MediaRoomMeta mediaRoomMeta, IMediaReplayListener iMediaReplayListener);

    void stopReplay();

    void updatePlaying(boolean playing);

    void updateReplayState(long roomId, boolean isReplay);
}
