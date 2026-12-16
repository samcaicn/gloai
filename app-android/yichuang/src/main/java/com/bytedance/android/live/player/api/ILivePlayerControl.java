package com.bytedance.android.live.player.api;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;

/* compiled from: ILivePlayerControl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\tH&J/\u0010\u0010\u001a\u00020\t2%\b\u0002\u0010\u0011\u001a\u001f\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\u0012H&J\b\u0010\u0017\u001a\u00020\tH&J\b\u0010\u0018\u001a\u00020\u0003H&J\b\u0010\u0019\u001a\u00020\tH&J\u0010\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001cH&J\u0010\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u0003H&J\u0010\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u000bH&J\u0010\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020#H&J\b\u0010$\u001a\u00020\tH&J7\u0010%\u001a\u00020\t2\u0006\u0010&\u001a\u00020'2%\b\u0002\u0010\u0011\u001a\u001f\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\u0012H&J\u0010\u0010(\u001a\u00020\t2\u0006\u0010)\u001a\u00020*H&J\u0010\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020*H&J5\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020*2#\u0010-\u001a\u001f\u0012\u0013\u0012\u00110'¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\t\u0018\u00010\u0012H&J\b\u0010.\u001a\u00020\tH&J\b\u0010/\u001a\u00020\tH&R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u00060"}, d2 = {"Lcom/bytedance/android/live/player/api/ILivePlayerControl;", "", "stopBarrier", "", "getStopBarrier", "()Z", "setStopBarrier", "(Z)V", "blur", "", "curPlayerVolume", "", "disableVideoRender", "isMute", "isSrUsed", "mute", "notifyEventForSharePlayer", "eventListener", "Lkotlin/Function1;", "Landroidx/lifecycle/LifecycleOwner;", "Lkotlin/ParameterName;", "name", "lifecycleOwner", "pause", "release", "resume", "seekBy", "shift", "", "setDsr", "enable", "setPlayerVolume", "volume", "setProcessAudioAddr", "audioAddr", "", "stop", "stream", "request", "Lcom/bytedance/android/livesdkapi/roomplayer/LiveRequest;", "switchResolution", "resolutionKey", "", "switchStreamData", "streamData", "updateRequest", "unblur", "unmute", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface ILivePlayerControl {
    void blur();

    float curPlayerVolume();

    void disableVideoRender(boolean disableVideoRender);

    boolean getStopBarrier();

    boolean isMute();

    boolean isSrUsed();

    void mute();

    void notifyEventForSharePlayer(Function1<? super LifecycleOwner, ab> eventListener);

    void pause();

    boolean release();

    void resume();

    void seekBy(int shift);

    void setDsr(boolean enable);

    void setPlayerVolume(float volume);

    void setProcessAudioAddr(long audioAddr);

    void setStopBarrier(boolean z);

    void stop();

    void stream(LiveRequest request, Function1<? super LifecycleOwner, ab> eventListener);

    void switchResolution(String resolutionKey);

    void switchStreamData(String streamData);

    void switchStreamData(String streamData, Function1<? super LiveRequest, ab> updateRequest);

    void unblur();

    void unmute();

    /* compiled from: ILivePlayerControl.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void stream$default(ILivePlayerControl iLivePlayerControl, LiveRequest liveRequest, Function1 function1, int i, Object obj) {
            ILivePlayerControl iLivePlayerControl2 = (ILivePlayerControl) ZeusTransformUtils.wrapperContextForParams(iLivePlayerControl, ILivePlayerControl.class, "com.byted.broadcast.lite");
            Function1<? super LifecycleOwner, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stream");
            }
            if ((i & 2) != 0) {
                function12 = (Function1) ZeusTransformUtils.preCheckCast((Object) null, Function1.class, "com.byted.broadcast.lite");
            }
            iLivePlayerControl2.stream(liveRequest, function12);
        }

        public static /* synthetic */ void notifyEventForSharePlayer$default(ILivePlayerControl iLivePlayerControl, Function1 function1, int i, Object obj) {
            ILivePlayerControl iLivePlayerControl2 = (ILivePlayerControl) ZeusTransformUtils.wrapperContextForParams(iLivePlayerControl, ILivePlayerControl.class, "com.byted.broadcast.lite");
            Function1<? super LifecycleOwner, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: notifyEventForSharePlayer");
            }
            if ((i & 1) != 0) {
                function12 = (Function1) ZeusTransformUtils.preCheckCast((Object) null, Function1.class, "com.byted.broadcast.lite");
            }
            iLivePlayerControl2.notifyEventForSharePlayer(function12);
        }
    }
}
