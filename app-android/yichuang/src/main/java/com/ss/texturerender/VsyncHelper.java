package com.ss.texturerender;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.WindowManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class VsyncHelper implements Handler.Callback, Choreographer.FrameCallback {
    private static final double DEFAULT_REFRESH_RATE = 60.0d;
    private static final long NANOS_PER_SECOND = 1000000000;
    private static final String TAG = "VsyncHelper";
    private Choreographer choreographer;
    private ArrayList<VsyncCallback> mCallbackList;
    private Handler mainHandler;
    private volatile long vsyncDurationNs;
    private final WindowManager windowManager;

    public VsyncHelper(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Handler handler = new Handler(Looper.getMainLooper(), this);
        this.mainHandler = handler;
        handler.post(new Runnable() { // from class: com.ss.texturerender.VsyncHelper.1
            @Override // java.lang.Runnable
            public void run() {
                VsyncHelper.this.choreographer = Choreographer.getInstance();
            }
        });
        this.mCallbackList = new ArrayList<>();
        if (context2 != null) {
            this.windowManager = (WindowManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSystemService("window"), WindowManager.class, "com.byted.broadcast.lite");
        } else {
            this.windowManager = null;
        }
        updateDefaultDisplayRefreshRateParams();
    }

    public void addObserver(VsyncCallback vsyncCallback) {
        TextureRenderLog.d(TAG, "addObserver");
        if (vsyncCallback == null) {
            return;
        }
        Message obtainMessage = this.mainHandler.obtainMessage(29);
        obtainMessage.obj = vsyncCallback;
        obtainMessage.sendToTarget();
    }

    public void removeObserver(VsyncCallback vsyncCallback) {
        TextureRenderLog.d(TAG, "removeObserver");
        if (vsyncCallback == null) {
            return;
        }
        Message obtainMessage = this.mainHandler.obtainMessage(30);
        obtainMessage.obj = vsyncCallback;
        obtainMessage.sendToTarget();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        Iterator<VsyncCallback> it = this.mCallbackList.iterator();
        while (it.hasNext()) {
            ((VsyncCallback) ZeusTransformUtils.preCheckCast(it.next(), VsyncCallback.class, "com.byted.broadcast.lite")).notifyVsync();
        }
        this.choreographer.postFrameCallback(this);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        switch (message.what) {
            case 29:
                addObserverInternal(message);
            case 28:
                return true;
            case 30:
                removeObserverInternal(message);
                return true;
            default:
                return false;
        }
    }

    private void addObserverInternal(Message message) {
        Choreographer choreographer;
        if (!this.mCallbackList.contains((VsyncCallback) ZeusTransformUtils.preCheckCast(message.obj, VsyncCallback.class, "com.byted.broadcast.lite"))) {
            this.mCallbackList.add((VsyncCallback) ZeusTransformUtils.preCheckCast(message.obj, VsyncCallback.class, "com.byted.broadcast.lite"));
        }
        if (this.mCallbackList.size() != 1 || (choreographer = this.choreographer) == null) {
            return;
        }
        choreographer.postFrameCallback(this);
    }

    private void removeObserverInternal(Message message) {
        Choreographer choreographer;
        this.mCallbackList.remove(message.obj);
        if (this.mCallbackList.size() != 0 || (choreographer = this.choreographer) == null) {
            return;
        }
        choreographer.removeFrameCallback(this);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class VsyncCallback {
        public Handler mHandler;

        public VsyncCallback(Handler handler) {
            this.mHandler = handler;
        }

        public void notifyVsync() {
            this.mHandler.sendEmptyMessage(28);
        }
    }

    private void updateDefaultDisplayRefreshRateParams() {
        WindowManager windowManager = this.windowManager;
        Display defaultDisplay = windowManager != null ? windowManager.getDefaultDisplay() : null;
        if (defaultDisplay != null) {
            this.vsyncDurationNs = (long) (1.0E9d / defaultDisplay.getRefreshRate());
        } else {
            this.vsyncDurationNs = 16666666L;
        }
        TextureRenderLog.d(TAG, "vsyncDurationNs:" + this.vsyncDurationNs + "defaultDisplay:" + defaultDisplay);
    }

    public long getVsyncDurationNs() {
        return this.vsyncDurationNs;
    }
}
