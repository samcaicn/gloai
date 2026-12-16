package com.ss.android.videoshop.api.stub;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.SparseArray;
import com.ss.android.videoshop.api.IVideoContext;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.controller.IVideoController;
import com.ss.android.videoshop.mediaview.VideoFrameCallback;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineInfos;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: SimpleVideoStateInquirer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class d implements VideoStateInquirer {
    private IVideoController a;
    private IVideoContext b;

    public d(IVideoController iVideoController, IVideoContext iVideoContext) {
        IVideoController iVideoController2 = (IVideoController) ZeusTransformUtils.wrapperContextForParams(iVideoController, IVideoController.class, "com.byted.broadcast.lite");
        IVideoContext iVideoContext2 = (IVideoContext) ZeusTransformUtils.wrapperContextForParams(iVideoContext, IVideoContext.class, "com.byted.broadcast.lite");
        this.a = iVideoController2;
        this.b = iVideoContext2;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public float getVolume() {
        IVideoController iVideoController = this.a;
        if (iVideoController != null) {
            return iVideoController.getVolume();
        }
        return 0.0f;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public float getMaxVolume() {
        IVideoController iVideoController = this.a;
        if (iVideoController != null) {
            return iVideoController.getMaxVolume();
        }
        return 0.0f;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public int getDuration() {
        IVideoController iVideoController = this.a;
        if (iVideoController != null) {
            return iVideoController.getDuration();
        }
        return 0;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public int getCurrentPosition() {
        IVideoController iVideoController = this.a;
        if (iVideoController != null) {
            return iVideoController.getCurrentPosition();
        }
        return 0;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public int getCurrentPosition(boolean z) {
        IVideoController iVideoController = this.a;
        if (iVideoController != null) {
            return iVideoController.getCurrentPosition(z);
        }
        return 0;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public boolean isStarted() {
        IVideoController iVideoController = this.a;
        return iVideoController != null && iVideoController.isStarted();
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public boolean isShouldPlay() {
        IVideoController iVideoController = this.a;
        return iVideoController != null && iVideoController.isShouldPlay();
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public boolean isPlaying() {
        IVideoController iVideoController = this.a;
        return iVideoController != null && iVideoController.isPlaying();
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public boolean isPlayed() {
        IVideoController iVideoController = this.a;
        return iVideoController != null && iVideoController.isPlayed();
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public boolean isPaused() {
        IVideoController iVideoController = this.a;
        return iVideoController != null && iVideoController.isPaused();
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public boolean isError() {
        IVideoController iVideoController = this.a;
        return iVideoController != null && iVideoController.isError();
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public boolean isReleased() {
        IVideoController iVideoController = this.a;
        return iVideoController != null && iVideoController.isReleased();
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public boolean isLoop() {
        IVideoController iVideoController = this.a;
        return iVideoController != null && iVideoController.isLoop();
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public boolean isVideoPlayCompleted() {
        IVideoController iVideoController = this.a;
        return iVideoController != null && iVideoController.isVideoPlayCompleted();
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    @Deprecated
    public Bitmap getBitmap(int i, int i2) {
        IVideoContext iVideoContext = this.b;
        if (iVideoContext != null) {
            return iVideoContext.getVideoFrame(i, i2);
        }
        return null;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    @Deprecated
    public Bitmap getBitmapMax(int i, int i2, boolean z) {
        IVideoContext iVideoContext = this.b;
        if (iVideoContext != null) {
            return iVideoContext.getVideoFrameMax(i, i2, z);
        }
        return null;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public void getBitmap(VideoFrameCallback videoFrameCallback, int i, int i2) {
        VideoFrameCallback videoFrameCallback2 = (VideoFrameCallback) ZeusTransformUtils.wrapperContextForParams(videoFrameCallback, VideoFrameCallback.class, "com.byted.broadcast.lite");
        IVideoContext iVideoContext = this.b;
        if (iVideoContext != null) {
            iVideoContext.getVideoFrame(videoFrameCallback2, i, i2);
        } else {
            videoFrameCallback2.onVideoFrameReceive(null);
        }
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public void getBitmapMax(VideoFrameCallback videoFrameCallback, int i, int i2, boolean z) {
        VideoFrameCallback videoFrameCallback2 = (VideoFrameCallback) ZeusTransformUtils.wrapperContextForParams(videoFrameCallback, VideoFrameCallback.class, "com.byted.broadcast.lite");
        IVideoContext iVideoContext = this.b;
        if (iVideoContext != null) {
            iVideoContext.getVideoFrameMax(videoFrameCallback2, i, i2, z);
        } else {
            videoFrameCallback2.onVideoFrameReceive(null);
        }
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public int getWatchedDuration() {
        IVideoController iVideoController = this.a;
        if (iVideoController != null) {
            return iVideoController.getWatchedDuration();
        }
        return 0;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public int getWatchedDurationForLastLoop() {
        IVideoController iVideoController = this.a;
        if (iVideoController != null) {
            return iVideoController.getWatchedDurationForLastLoop();
        }
        return 0;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public int getEarDurationForLastLoop() {
        IVideoController iVideoController = this.a;
        if (iVideoController != null) {
            return iVideoController.getEarDurationForLastLoop();
        }
        return 0;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public boolean isFullScreen() {
        IVideoContext iVideoContext = this.b;
        return iVideoContext != null && iVideoContext.isFullScreen();
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public boolean isHalfScreen() {
        IVideoContext iVideoContext = this.b;
        return iVideoContext != null && iVideoContext.isHalfScreen();
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public boolean isFullScreening() {
        IVideoContext iVideoContext = this.b;
        return iVideoContext != null && iVideoContext.isFullScreening();
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public boolean isEnteringFullScreen() {
        IVideoContext iVideoContext = this.b;
        return iVideoContext != null && iVideoContext.isEnteringFullScreen();
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public boolean isExitingFullScreen() {
        IVideoContext iVideoContext = this.b;
        return iVideoContext != null && iVideoContext.isExitingFullScreen();
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public long getStartPlayPosition() {
        IVideoController iVideoController = this.a;
        if (iVideoController != null) {
            return iVideoController.getStartPlayPosition();
        }
        return 0L;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public SparseArray<VideoInfo> getVideoInfos() {
        IVideoController iVideoController = this.a;
        if (iVideoController != null) {
            return iVideoController.getVideoInfos();
        }
        return null;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public List<VideoInfo> getAllVideoInfoList() {
        IVideoController iVideoController = this.a;
        if (iVideoController != null) {
            return iVideoController.getAllVideoInfoList();
        }
        return null;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public VideoInfo getCurrentVideoInfo() {
        IVideoController iVideoController = this.a;
        if (iVideoController != null) {
            return iVideoController.getCurrentVideoInfo();
        }
        return null;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public Resolution getResolution() {
        IVideoController iVideoController = this.a;
        if (iVideoController != null) {
            return iVideoController.getResolution();
        }
        return null;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public Resolution getAutoResolution() {
        IVideoController iVideoController = this.a;
        if (iVideoController != null) {
            return iVideoController.getAutoResolution();
        }
        return null;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public int getResolutionCount() {
        IVideoController iVideoController = this.a;
        if (iVideoController != null) {
            return iVideoController.getResolutionCount();
        }
        return 0;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public PlaybackParams getPlaybackParams() {
        IVideoController iVideoController = this.a;
        if (iVideoController != null) {
            return iVideoController.getPlaybackParams();
        }
        return null;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public boolean isSystemPlayer() {
        IVideoController iVideoController = this.a;
        return iVideoController != null && iVideoController.isSystemPlayer();
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public Context getContext() {
        IVideoContext iVideoContext = this.b;
        if (iVideoContext != null) {
            return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(iVideoContext.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public IVideoContext getVideoContext() {
        return this.b;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public boolean isReleaseEngineEnabled() {
        IVideoController iVideoController = this.a;
        if (iVideoController != null) {
            return iVideoController.isReleaseEngineEnabled();
        }
        return false;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public VideoModel getVideoModel() {
        IVideoController iVideoController = this.a;
        if (iVideoController != null) {
            return iVideoController.getVideoModel();
        }
        return null;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public boolean isRenderStarted() {
        IVideoController iVideoController = this.a;
        return iVideoController != null && iVideoController.isRenderStarted();
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public boolean isDashSource() {
        IVideoController iVideoController = this.a;
        return iVideoController != null && iVideoController.isDashSource();
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public VideoEngineInfos getVideoEngineInfos(String str) {
        IVideoController iVideoController = this.a;
        if (iVideoController != null) {
            return iVideoController.getVideoEngineInfos(str);
        }
        return null;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public int getPlayStartType() {
        IVideoController iVideoController = this.a;
        if (iVideoController != null) {
            return iVideoController.getPlayStartType();
        }
        return 1;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public String getCurrentQualityDesc() {
        IVideoController iVideoController = this.a;
        return iVideoController != null ? iVideoController.getCurrentQualityDesc() : "";
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public boolean isCurrentAutoQuality() {
        IVideoController iVideoController = this.a;
        if (iVideoController != null) {
            return iVideoController.isCurrentAutoQuality();
        }
        return false;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public List<String> supportedQualityInfoList() {
        IVideoController iVideoController = this.a;
        if (iVideoController == null || iVideoController.supportedQualityInfos() == null) {
            return null;
        }
        return this.a.supportedQualityInfos();
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public TTVideoEngine getVideoEngine() {
        IVideoController iVideoController = this.a;
        if (iVideoController != null) {
            return iVideoController.getVideoEngine();
        }
        return null;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public boolean isOpenSR() {
        IVideoController iVideoController = this.a;
        if (iVideoController != null) {
            return iVideoController.isPlayUsedSR();
        }
        return false;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public boolean isLoading() {
        IVideoController iVideoController = this.a;
        return iVideoController != null && iVideoController.isLoading();
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public boolean isPrepared() {
        IVideoController iVideoController = this.a;
        return iVideoController != null && iVideoController.isPrepared();
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public boolean isSupportRealAbr() {
        IVideoController iVideoController = this.a;
        return iVideoController != null && iVideoController.isSupportRealAbr();
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public Resolution getTargetResolutionByQuality(String str) {
        IVideoController iVideoController = this.a;
        if (iVideoController != null) {
            return iVideoController.getTargetResolutionByQuality(str);
        }
        return null;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public Object getEngineLongOptionValue(int i) {
        IVideoController iVideoController = this.a;
        if (iVideoController != null) {
            return iVideoController.getEngineLongOptionValue(i);
        }
        return null;
    }

    @Override // com.ss.android.videoshop.api.VideoStateInquirer
    public boolean isUseSurfaceView() {
        IVideoController iVideoController = this.a;
        if (iVideoController != null) {
            return iVideoController.isUseSurfaceView();
        }
        return false;
    }
}
