package com.bytedance.android.live.player.api;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.View;
import com.bytedance.android.livesdk.player.State;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerClientContext;
import java.util.Map;
import kotlin.Metadata;
import kotlin.n;
import org.json.JSONObject;

/* compiled from: ILivePlayerStatus.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\b\u0010,\u001a\u00020-H&J\b\u0010.\u001a\u00020/H&J\n\u00100\u001a\u0004\u0018\u000101H&J\n\u00102\u001a\u0004\u0018\u00010\u000bH&J\u0016\u00103\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u000104H&J\n\u00105\u001a\u0004\u0018\u00010\u000bH&J\n\u00106\u001a\u0004\u0018\u000107H&J\n\u00108\u001a\u0004\u0018\u000101H&J\n\u00109\u001a\u0004\u0018\u000107H&J\n\u0010:\u001a\u0004\u0018\u00010;H&J\b\u0010<\u001a\u00020$H&J\b\u0010=\u001a\u00020\u000bH&J\u0010\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020\u000bH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u00020\u0007X¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\t\"\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0016\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\tR\u0012\u0010\u0017\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\tR\u0014\u0010\u0018\u001a\u0004\u0018\u00010\u0001X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u0004\u0018\u00010\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\rR\u0018\u0010\u001d\u001a\u00020\u0007X¦\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\t\"\u0004\b\u001f\u0010\u0011R\u0012\u0010 \u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\rR$\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0#X¦\u000e¢\u0006\f\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0018\u0010)\u001a\u00020\u0007X¦\u000e¢\u0006\f\u001a\u0004\b*\u0010\t\"\u0004\b+\u0010\u0011¨\u0006A"}, d2 = {"Lcom/bytedance/android/live/player/api/ILivePlayerStatus;", "", "audioLostFocusTime", "", "getAudioLostFocusTime", "()J", "bufferFull", "", "getBufferFull", "()Z", "currentResolution", "", "getCurrentResolution", "()Ljava/lang/String;", "enableBackgroundStop", "getEnableBackgroundStop", "setEnableBackgroundStop", "(Z)V", "extraRenderView", "Landroid/view/View;", "getExtraRenderView", "()Landroid/view/View;", "isPlaying", "isVideoHorizontal", "liveMode", "getLiveMode", "()Ljava/lang/Object;", "pullStreamData", "getPullStreamData", "shouldDestroy", "getShouldDestroy", "setShouldDestroy", "streamFormat", "getStreamFormat", "videoSize", "Lkotlin/Pair;", "", "getVideoSize", "()Lkotlin/Pair;", "setVideoSize", "(Lkotlin/Pair;)V", "videoSizeChangeIntercept", "getVideoSizeChangeIntercept", "setVideoSizeChangeIntercept", "context", "Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerClientContext;", "getCurrentState", "Lcom/bytedance/android/livesdk/player/State;", "getFirstFrameBlockInfo", "Lorg/json/JSONObject;", "getLivePlayerState", "getLiveStreamBaseInfo", "", "getPlayerState", "getPlayerSurface", "Landroid/view/Surface;", "getStatsLog", "getViewSurface", "getViewSurfaceTexture", "Landroid/graphics/SurfaceTexture;", "getVoiceDB", "identifier", "updateIdentifier", "", "newIdentifier", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface ILivePlayerStatus {
    LivePlayerClientContext context();

    long getAudioLostFocusTime();

    boolean getBufferFull();

    String getCurrentResolution();

    State getCurrentState();

    boolean getEnableBackgroundStop();

    View getExtraRenderView();

    JSONObject getFirstFrameBlockInfo();

    Object getLiveMode();

    String getLivePlayerState();

    Map<String, String> getLiveStreamBaseInfo();

    String getPlayerState();

    Surface getPlayerSurface();

    String getPullStreamData();

    boolean getShouldDestroy();

    JSONObject getStatsLog();

    String getStreamFormat();

    n<Integer, Integer> getVideoSize();

    boolean getVideoSizeChangeIntercept();

    Surface getViewSurface();

    SurfaceTexture getViewSurfaceTexture();

    int getVoiceDB();

    String identifier();

    boolean isPlaying();

    boolean isVideoHorizontal();

    void setEnableBackgroundStop(boolean z);

    void setShouldDestroy(boolean z);

    void setVideoSize(n<Integer, Integer> nVar);

    void setVideoSizeChangeIntercept(boolean z);

    void updateIdentifier(String newIdentifier);
}
