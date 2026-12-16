package android.graphics;

import android.app.ActivityThread;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemProperties;
import android.os.Trace;
import android.util.Log;
import android.view.Surface;
import android.view.flags.Flags;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public class SurfaceTexture {
    private final Looper mCreatorLooper;
    private long mFrameAvailableListener;
    private boolean mIsSingleBuffered;
    private Handler mOnFrameAvailableHandler;
    private Handler mOnSetFrameRateHandler;
    private long mProducer;
    private long mSurfaceTexture;
    private static final List<String> PACKAGES_NEED_SEND_MESSAGE_AT_FRONT = Arrays.asList("com.ss.android.ugc.aweme", "com.sina.weibo", "com.ss.android.article.news");
    private static String TAG = "SurfaceTexture";
    private static boolean DEBUG_GRAPHIC = SystemProperties.getBoolean("persist.sys.assert.panic", false);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public interface OnFrameAvailableListener {
        void onFrameAvailable(SurfaceTexture surfaceTexture);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public interface OnSetFrameRateListener {
        void onSetFrameRate(SurfaceTexture surfaceTexture, float f, int i, int i2);
    }

    private native int nativeAttachToGLContext(int i);

    private native int nativeDetachFromGLContext();

    private native void nativeFinalize();

    private native int nativeGetDataSpace();

    private native long nativeGetTimestamp();

    private native void nativeGetTransformMatrix(float[] fArr);

    private native void nativeInit(boolean z, int i, boolean z2, WeakReference<SurfaceTexture> weakReference) throws Surface.OutOfResourcesException;

    private native boolean nativeIsReleased();

    private native void nativeRelease();

    private native void nativeReleaseTexImage();

    private native void nativeSetDefaultBufferSize(int i, int i2);

    private native void nativeUpdateTexImage();

    @Deprecated
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static class OutOfResourcesException extends Exception {
        public OutOfResourcesException() {
        }

        public OutOfResourcesException(String name) {
            super(name);
        }
    }

    public SurfaceTexture(int texName) {
        this(texName, false);
    }

    public SurfaceTexture(int texName, boolean singleBufferMode) {
        this.mCreatorLooper = Looper.myLooper();
        this.mIsSingleBuffered = singleBufferMode;
        nativeInit(false, texName, singleBufferMode, new WeakReference<>(this));
    }

    public SurfaceTexture(boolean singleBufferMode) {
        this.mCreatorLooper = Looper.myLooper();
        this.mIsSingleBuffered = singleBufferMode;
        nativeInit(true, 0, singleBufferMode, new WeakReference<>(this));
    }

    public void setOnFrameAvailableListener(OnFrameAvailableListener listener) {
        setOnFrameAvailableListener(listener, null);
    }

    public void setOnFrameAvailableListener(final OnFrameAvailableListener listener, Handler handler) {
        Looper looper;
        String msg = "SurfaceTexture setOnFrameAvailableListener,SurfaceTexture=" + String.valueOf(System.identityHashCode(this)) + ",listener=" + String.valueOf(System.identityHashCode(listener)) + ",handler=" + String.valueOf(System.identityHashCode(handler));
        if (DEBUG_GRAPHIC) {
            Log.d(TAG, msg);
        }
        Trace.traceBegin(8L, msg);
        if (listener != null) {
            if (handler != null) {
                looper = handler.getLooper();
            } else {
                looper = this.mCreatorLooper != null ? this.mCreatorLooper : Looper.getMainLooper();
            }
            this.mOnFrameAvailableHandler = new Handler(looper, null, true) { // from class: android.graphics.SurfaceTexture.1
                @Override // android.os.Handler
                public void handleMessage(Message msg2) {
                    Trace.traceBegin(8L, "ST_handleMessage" + String.valueOf(System.identityHashCode(this)));
                    listener.onFrameAvailable(SurfaceTexture.this);
                    Trace.traceEnd(8L);
                }
            };
        } else {
            this.mOnFrameAvailableHandler = null;
        }
        Trace.traceEnd(8L);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    private static class SetFrameRateArgs {
        final int mChangeFrameRateStrategy;
        final int mCompatibility;
        final float mFrameRate;

        SetFrameRateArgs(float frameRate, int compatibility, int changeFrameRateStrategy) {
            this.mFrameRate = frameRate;
            this.mCompatibility = compatibility;
            this.mChangeFrameRateStrategy = changeFrameRateStrategy;
        }
    }

    public void setOnSetFrameRateListener(final OnSetFrameRateListener listener, Handler handler) {
        Looper looper;
        if (listener != null) {
            if (handler != null) {
                looper = handler.getLooper();
            } else {
                looper = this.mCreatorLooper != null ? this.mCreatorLooper : Looper.getMainLooper();
            }
            this.mOnSetFrameRateHandler = new Handler(looper, null, true) { // from class: android.graphics.SurfaceTexture.2
                @Override // android.os.Handler
                public void handleMessage(Message msg) {
                    Trace.traceBegin(8L, "onSetFrameRateHandler");
                    try {
                        SetFrameRateArgs args = (SetFrameRateArgs) msg.obj;
                        listener.onSetFrameRate(SurfaceTexture.this, args.mFrameRate, args.mCompatibility, args.mChangeFrameRateStrategy);
                    } finally {
                        Trace.traceEnd(8L);
                    }
                }
            };
            return;
        }
        this.mOnSetFrameRateHandler = null;
    }

    public void setDefaultBufferSize(int width, int height) {
        nativeSetDefaultBufferSize(width, height);
    }

    public void updateTexImage() {
        nativeUpdateTexImage();
    }

    public void releaseTexImage() {
        nativeReleaseTexImage();
    }

    public void detachFromGLContext() {
        int err = nativeDetachFromGLContext();
        if (err != 0) {
            throw new RuntimeException("Error during detachFromGLContext (see logcat for details)");
        }
    }

    public void attachToGLContext(int texName) {
        int err = nativeAttachToGLContext(texName);
        if (err != 0) {
            throw new RuntimeException("Error during attachToGLContext (see logcat for details)");
        }
    }

    public void getTransformMatrix(float[] mtx) {
        if (mtx.length != 16) {
            throw new IllegalArgumentException();
        }
        nativeGetTransformMatrix(mtx);
    }

    public long getTimestamp() {
        return nativeGetTimestamp();
    }

    public int getDataSpace() {
        return nativeGetDataSpace();
    }

    public void release() {
        nativeRelease();
    }

    public boolean isReleased() {
        return nativeIsReleased();
    }

    protected void finalize() throws Throwable {
        try {
            nativeFinalize();
        } finally {
            super.finalize();
        }
    }

    private static void postEventFromNative(WeakReference<SurfaceTexture> weakSelf) {
        boolean success;
        SurfaceTexture st = weakSelf.get();
        if (st != null) {
            Handler handler = st.mOnFrameAvailableHandler;
            if (handler != null) {
                Trace.traceBegin(8L, "StMessageToMSGQueue");
                String packageName = ActivityThread.currentPackageName();
                boolean pkgNameInWhiteList = false;
                if (packageName != null && packageName.length() > 0) {
                    Iterator<String> it = PACKAGES_NEED_SEND_MESSAGE_AT_FRONT.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        String whiteListName = it.next();
                        if (packageName.contains(whiteListName)) {
                            pkgNameInWhiteList = true;
                            break;
                        }
                    }
                }
                Message msg = Message.obtain();
                if (handler.getLooper() == Looper.getMainLooper() && pkgNameInWhiteList) {
                    success = handler.sendMessageAtFrontOfQueue(msg);
                } else {
                    success = handler.sendEmptyMessage(0);
                }
                if (!success) {
                    Trace.traceBegin(8L, "StSendMsgFail");
                    Trace.traceEnd(8L);
                }
                Trace.traceEnd(8L);
                return;
            }
            String msg2 = "SurfaceTexture postEventFromNative,SurfaceTexture=" + String.valueOf(System.identityHashCode(st)) + ",handler=" + String.valueOf(System.identityHashCode(handler));
            if (DEBUG_GRAPHIC) {
                Log.e(TAG, msg2);
            }
            Trace.traceBegin(8L, msg2);
            Trace.traceEnd(8L);
        }
    }

    private static void postOnSetFrameRateEventFromNative(WeakReference<SurfaceTexture> weakSelf, float frameRate, int compatibility, int changeFrameRateStrategy) {
        SurfaceTexture st;
        Handler handler;
        Trace.traceBegin(8L, "postOnSetFrameRateEventFromNative");
        try {
            if (Flags.toolkitSetFrameRateReadOnly() && (st = weakSelf.get()) != null && (handler = st.mOnSetFrameRateHandler) != null) {
                Message msg = new Message();
                msg.obj = new SetFrameRateArgs(frameRate, compatibility, changeFrameRateStrategy);
                handler.sendMessage(msg);
            }
        } finally {
            Trace.traceEnd(8L);
        }
    }

    public boolean isSingleBuffered() {
        return this.mIsSingleBuffered;
    }
}
