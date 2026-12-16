package com.ss.android.videoshop.api;

import android.content.Context;
import android.graphics.Bitmap;
import com.ss.android.videoshop.mediaview.VideoFrameCallback;
import com.ss.ttvideoengine.TTVideoEngine;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public interface IVideoContext {
    Context getContext();

    TTVideoEngine getVideoEngine();

    Bitmap getVideoFrame(int i, int i2);

    Bitmap getVideoFrame(Bitmap bitmap);

    void getVideoFrame(VideoFrameCallback videoFrameCallback);

    void getVideoFrame(VideoFrameCallback videoFrameCallback, int i, int i2);

    void getVideoFrame(VideoFrameCallback videoFrameCallback, Bitmap bitmap);

    Bitmap getVideoFrameMax(int i, int i2, boolean z);

    void getVideoFrameMax(VideoFrameCallback videoFrameCallback, int i, int i2, boolean z);

    boolean isEnteringFullScreen();

    boolean isExitingFullScreen();

    boolean isFullScreen();

    boolean isFullScreening();

    boolean isHalfScreen();
}
