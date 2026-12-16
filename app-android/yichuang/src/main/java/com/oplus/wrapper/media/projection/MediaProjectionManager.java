package com.oplus.wrapper.media.projection;

import android.media.projection.MediaProjectionManager;
import android.os.Handler;
import com.oplus.wrapper.view.ContentRecordingSession;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class MediaProjectionManager {
    private final Map<Callback, CallBackImpl> mCallbackCache = new ConcurrentHashMap();
    private android.media.projection.MediaProjectionManager mMediaProjectionManager;

    public MediaProjectionManager(android.media.projection.MediaProjectionManager mediaProjectionManager) {
        this.mMediaProjectionManager = mediaProjectionManager;
    }

    public MediaProjectionInfo getActiveProjectionInfo() {
        android.media.projection.MediaProjectionInfo mediaProjectionInfo = this.mMediaProjectionManager.getActiveProjectionInfo();
        if (mediaProjectionInfo == null) {
            return null;
        }
        return new MediaProjectionInfo(mediaProjectionInfo);
    }

    public void addCallback(Callback callback, Handler handler) {
        CallBackImpl impl = this.mCallbackCache.get(callback);
        if (impl == null) {
            impl = new CallBackImpl(callback);
            this.mCallbackCache.put(callback, impl);
        }
        this.mMediaProjectionManager.addCallback(impl, handler);
    }

    public void removeCallback(Callback callback) {
        CallBackImpl impl = this.mCallbackCache.get(callback);
        if (impl == null) {
            return;
        }
        this.mMediaProjectionManager.removeCallback(impl);
        this.mCallbackCache.remove(callback);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Callback {
        public abstract void onStart(MediaProjectionInfo mediaProjectionInfo);

        public abstract void onStop(MediaProjectionInfo mediaProjectionInfo);

        public void onRecordingSessionSet(MediaProjectionInfo info, ContentRecordingSession session) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static class CallBackImpl extends MediaProjectionManager.Callback {
        private Callback mCallback;

        public CallBackImpl(Callback callback) {
            this.mCallback = callback;
        }

        public void onStart(android.media.projection.MediaProjectionInfo info) {
            this.mCallback.onStart(new MediaProjectionInfo(info));
        }

        public void onRecordingSessionSet(android.media.projection.MediaProjectionInfo info, android.view.ContentRecordingSession session) {
            this.mCallback.onRecordingSessionSet(new MediaProjectionInfo(info), session != null ? new ContentRecordingSession(session) : null);
        }

        public void onStop(android.media.projection.MediaProjectionInfo info) {
            this.mCallback.onStop(new MediaProjectionInfo(info));
        }
    }
}
