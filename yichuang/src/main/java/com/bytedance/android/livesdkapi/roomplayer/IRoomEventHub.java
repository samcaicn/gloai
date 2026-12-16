package com.bytedance.android.livesdkapi.roomplayer;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerException;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController;
import com.bytedance.android.livesdkapi.view.IRenderView;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.n;
import org.json.JSONObject;

/* compiled from: IRoomEventHub.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u00012\u00020\u0002R\u0018\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0007R\u0018\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0007R\u0018\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007R\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0007R\u0018\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0007R\u0018\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0007R\u0018\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0007R\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0007R\u0018\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0007R\u0018\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0007R\u0018\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u0007R\u0018\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0007R\u0018\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u0007R\u0018\u0010&\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\u0007R\u0018\u0010(\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u0007R\u0018\u0010*\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\u0007R\u0018\u0010,\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010\u0007R\u0018\u0010.\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\u0007R\u0018\u00100\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\u0007R\u0018\u00102\u001a\b\u0012\u0004\u0012\u00020$0\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b3\u0010\u0007R\u0018\u00104\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b5\u0010\u0007R\u0018\u00106\u001a\b\u0012\u0004\u0012\u0002070\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b8\u0010\u0007R\u0018\u00109\u001a\b\u0012\u0004\u0012\u00020$0\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b:\u0010\u0007R\u0018\u0010;\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b<\u0010\u0007R\u0018\u0010=\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b>\u0010\u0007R\u0018\u0010?\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b@\u0010\u0007R\u0018\u0010A\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\bB\u0010\u0007R\u0018\u0010C\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\bD\u0010\u0007R\u0018\u0010E\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\bF\u0010\u0007R\u0018\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\bH\u0010\u0007R$\u0010I\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050J0\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\bK\u0010\u0007¨\u0006L"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/IRoomEventHub;", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerVRController$VREvent;", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerException$Observers;", "audioRenderStall", "Landroidx/lifecycle/MutableLiveData;", "", "getAudioRenderStall", "()Landroid/arch/lifecycle/MutableLiveData;", "backgroundHandlerRunning", "", "getBackgroundHandlerRunning", "backgroundStopIn4G", "getBackgroundStopIn4G", "binarySeiUpdate", "Ljava/nio/ByteBuffer;", "getBinarySeiUpdate", "bindRenderView", "Lcom/bytedance/android/livesdkapi/view/IRenderView;", "getBindRenderView", "firstFrame", "getFirstFrame", "isSeiCropping", "liveEnd", "getLiveEnd", "playComplete", "getPlayComplete", "playMonitorLog", "Lorg/json/JSONObject;", "getPlayMonitorLog", "playPrepared", "getPlayPrepared", "playResume", "getPlayResume", "playerBlur", "getPlayerBlur", "playerMediaError", "", "getPlayerMediaError", "playerMute", "getPlayerMute", "playing", "getPlaying", "playingHandlerRunning", "getPlayingHandlerRunning", "released", "getReleased", "renderViewChanged", "getRenderViewChanged", "reset", "getReset", "resolutionDegrade", "getResolutionDegrade", "roomFinish", "getRoomFinish", "sceneChange", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerScene;", "getSceneChange", "seiUpdate", "getSeiUpdate", "stallEnd", "getStallEnd", "stallStart", "getStallStart", "startPullStream", "getStartPullStream", "stopped", "getStopped", "surfaceReady", "getSurfaceReady", "switchResolutionError", "getSwitchResolutionError", "videoRenderStall", "getVideoRenderStall", "videoSizeChanged", "Lkotlin/Pair;", "getVideoSizeChanged", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IRoomEventHub extends ILivePlayerException.Observers, ILivePlayerVRController.VREvent {
    MutableLiveData<Integer> getAudioRenderStall();

    MutableLiveData<Boolean> getBackgroundHandlerRunning();

    MutableLiveData<Boolean> getBackgroundStopIn4G();

    MutableLiveData<ByteBuffer> getBinarySeiUpdate();

    MutableLiveData<IRenderView> getBindRenderView();

    MutableLiveData<Boolean> getFirstFrame();

    MutableLiveData<Boolean> getLiveEnd();

    MutableLiveData<Boolean> getPlayComplete();

    MutableLiveData<JSONObject> getPlayMonitorLog();

    MutableLiveData<Boolean> getPlayPrepared();

    MutableLiveData<Boolean> getPlayResume();

    MutableLiveData<Boolean> getPlayerBlur();

    MutableLiveData<String> getPlayerMediaError();

    MutableLiveData<Boolean> getPlayerMute();

    MutableLiveData<Boolean> getPlaying();

    MutableLiveData<Boolean> getPlayingHandlerRunning();

    MutableLiveData<Boolean> getReleased();

    MutableLiveData<Boolean> getRenderViewChanged();

    MutableLiveData<Boolean> getReset();

    MutableLiveData<String> getResolutionDegrade();

    MutableLiveData<Boolean> getRoomFinish();

    MutableLiveData<ILivePlayerScene> getSceneChange();

    MutableLiveData<String> getSeiUpdate();

    MutableLiveData<Boolean> getStallEnd();

    MutableLiveData<Boolean> getStallStart();

    MutableLiveData<Boolean> getStartPullStream();

    MutableLiveData<Boolean> getStopped();

    MutableLiveData<Boolean> getSurfaceReady();

    MutableLiveData<Boolean> getSwitchResolutionError();

    MutableLiveData<Integer> getVideoRenderStall();

    MutableLiveData<n<Integer, Integer>> getVideoSizeChanged();

    MutableLiveData<Boolean> isSeiCropping();
}
