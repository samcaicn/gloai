package com.ss.android.videoshop.controller;

import android.util.SparseArray;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.VideoInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class VideoSnapshotInfo {
    private boolean asyncRelease;
    private Resolution currentResolution;
    private VideoInfo currentVideoInfo;
    private boolean hideHostWhenRelease;
    private boolean loop;
    private boolean playCompleted;
    private PlayEntity playEntity;
    private PlaybackParams playbackParams;
    private int resolutionCount;
    private TTVideoEngine videoEngine;
    private int videoHeight;
    private SparseArray<VideoInfo> videoInfos;
    private int videoWidth;

    public TTVideoEngine getVideoEngine() {
        return this.videoEngine;
    }

    public void setVideoEngine(TTVideoEngine tTVideoEngine) {
        this.videoEngine = (TTVideoEngine) ZeusTransformUtils.wrapperContextForParams(tTVideoEngine, TTVideoEngine.class, "com.byted.broadcast.lite");
    }

    public boolean isPlayCompleted() {
        return this.playCompleted;
    }

    public void setPlayCompleted(boolean z) {
        this.playCompleted = z;
    }

    public PlayEntity getPlayEntity() {
        return this.playEntity;
    }

    public void setPlayEntity(PlayEntity playEntity) {
        this.playEntity = playEntity;
    }

    public Resolution getCurrentResolution() {
        return this.currentResolution;
    }

    public void setCurrentResolution(Resolution resolution) {
        this.currentResolution = (Resolution) ZeusTransformUtils.wrapperContextForParams(resolution, Resolution.class, "com.byted.broadcast.lite");
    }

    public int getResolutionCount() {
        return this.resolutionCount;
    }

    public void setResolutionCount(int i) {
        this.resolutionCount = i;
    }

    public PlaybackParams getPlaybackParams() {
        return this.playbackParams;
    }

    public void setPlaybackParams(PlaybackParams playbackParams) {
        this.playbackParams = playbackParams;
    }

    public SparseArray<VideoInfo> getVideoInfos() {
        return this.videoInfos;
    }

    public void setVideoInfos(SparseArray<VideoInfo> sparseArray) {
        this.videoInfos = sparseArray;
    }

    public VideoInfo getCurrentVideoInfo() {
        return this.currentVideoInfo;
    }

    public void setCurrentVideoInfo(VideoInfo videoInfo) {
        this.currentVideoInfo = (VideoInfo) ZeusTransformUtils.wrapperContextForParams(videoInfo, VideoInfo.class, "com.byted.broadcast.lite");
    }

    public boolean isLoop() {
        return this.loop;
    }

    public void setLoop(boolean z) {
        this.loop = z;
    }

    public int getVideoWidth() {
        return this.videoWidth;
    }

    public void setVideoWidth(int i) {
        this.videoWidth = i;
    }

    public int getVideoHeight() {
        return this.videoHeight;
    }

    public void setVideoHeight(int i) {
        this.videoHeight = i;
    }

    public boolean isAsyncRelease() {
        return this.asyncRelease;
    }

    public void setAsyncRelease(boolean z) {
        this.asyncRelease = z;
    }

    public boolean isHideHostWhenRelease() {
        return this.hideHostWhenRelease;
    }

    public void setHideHostWhenRelease(boolean z) {
        this.hideHostWhenRelease = z;
    }
}
