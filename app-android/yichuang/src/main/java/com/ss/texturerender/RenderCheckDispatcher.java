package com.ss.texturerender;

import android.os.Handler;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class RenderCheckDispatcher {
    private static final String TAG = "RenderCheckDispatcher";
    private ConcurrentHashMap<VideoSurfaceTexture, FrameRenderChecker> checkerMap = new ConcurrentHashMap<>();
    private volatile boolean isEnabled;
    private final Handler msgHandler;
    private volatile int startCount;

    public RenderCheckDispatcher(Handler handler) {
        this.msgHandler = handler;
    }

    public void onFrameCome(VideoSurfaceTexture videoSurfaceTexture) {
        FrameRenderChecker frameRenderChecker;
        if (this.isEnabled && (frameRenderChecker = (FrameRenderChecker) ZeusTransformUtils.preCheckCast(this.checkerMap.get(videoSurfaceTexture), FrameRenderChecker.class, "com.byted.broadcast.lite")) != null) {
            frameRenderChecker.onFrameCome();
        }
    }

    public void onDrawSucceed(VideoSurfaceTexture videoSurfaceTexture) {
        FrameRenderChecker frameRenderChecker;
        if (this.isEnabled && (frameRenderChecker = (FrameRenderChecker) ZeusTransformUtils.preCheckCast(this.checkerMap.get(videoSurfaceTexture), FrameRenderChecker.class, "com.byted.broadcast.lite")) != null) {
            frameRenderChecker.onDrawSucceed();
        }
    }

    public void checkSurfaceTextureCallbackTime() {
        if (this.isEnabled) {
            Iterator<Map.Entry<VideoSurfaceTexture, FrameRenderChecker>> it = this.checkerMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                if (entry != null && entry.getValue() != null) {
                    ((FrameRenderChecker) ZeusTransformUtils.preCheckCast(entry.getValue(), FrameRenderChecker.class, "com.byted.broadcast.lite")).checkSurfaceTextureCallbackTime();
                }
            }
        }
    }

    public void onSurfaceTextureCallbackCalled(VideoSurfaceTexture videoSurfaceTexture) {
        FrameRenderChecker frameRenderChecker;
        if (this.isEnabled && (frameRenderChecker = (FrameRenderChecker) ZeusTransformUtils.preCheckCast(this.checkerMap.get(videoSurfaceTexture), FrameRenderChecker.class, "com.byted.broadcast.lite")) != null) {
            frameRenderChecker.onSurfaceTextureCallbackCalled();
        }
    }

    public void setEnabled(boolean z) {
        TextureRenderLog.d(TAG, "setEnabled, " + z);
        this.isEnabled = z;
    }

    public void increase(VideoSurfaceTexture videoSurfaceTexture, FrameRenderChecker frameRenderChecker) {
        TextureRenderLog.d(TAG, "increase, VideoSurfaceTexture " + videoSurfaceTexture);
        if (videoSurfaceTexture == null || frameRenderChecker == null) {
            return;
        }
        this.checkerMap.put(videoSurfaceTexture, frameRenderChecker);
        if (this.startCount == 0) {
            doStart();
        }
        this.startCount++;
    }

    private void doStart() {
        TextureRenderLog.d(TAG, "doStart");
        Handler handler = this.msgHandler;
        if (handler != null) {
            handler.sendEmptyMessage(38);
        }
    }

    public void decrease(VideoSurfaceTexture videoSurfaceTexture, FrameRenderChecker frameRenderChecker) {
        TextureRenderLog.d(TAG, "decrease, VideoSurfaceTexture " + videoSurfaceTexture);
        if (videoSurfaceTexture == null || frameRenderChecker == null) {
            return;
        }
        this.checkerMap.remove(videoSurfaceTexture);
        if (this.startCount <= 0) {
            return;
        }
        this.startCount--;
        if (this.startCount == 0) {
            doStop();
        }
    }

    private void doStop() {
        TextureRenderLog.d(TAG, "doStop");
        Handler handler = this.msgHandler;
        if (handler != null) {
            handler.sendEmptyMessage(39);
        }
    }

    public boolean isEnabled() {
        return this.isEnabled;
    }

    public boolean isStarted() {
        return this.startCount > 0;
    }
}
