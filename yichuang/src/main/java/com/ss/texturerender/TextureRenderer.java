package com.ss.texturerender;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import com.ss.texturerender.effect.EffectConfig;
import com.ss.texturerender.effect.EffectTextureManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class TextureRenderer implements Handler.Callback {
    public static final int ERROR_FATAl = 0;
    public static final int ERROR_WARN = 1;
    private static final long EXPIRE_TIME = 120000;
    private static final int FLOAT_SIZE_BYTES = 4;
    protected static final String KEY_SURFACE_OBJ = "surface";
    public static String LOG_TAG = "TextureRenderer";
    protected static final int MSG_ADD_OBSERVER = 29;
    protected static final int MSG_AUTO_RELEASE = 11;
    protected static final int MSG_CHECK_FRAME_CALLBACK = 37;
    protected static final int MSG_CLEAR_SURFACE = 13;
    protected static final int MSG_DEINIT = 3;
    protected static final int MSG_ERROR = 6;
    protected static final int MSG_GEN_TEXTURE = 9;
    protected static final int MSG_INIT = 1;
    protected static final int MSG_REMOVE_OBSERVER = 30;
    protected static final int MSG_RENDER = 2;
    protected static final int MSG_RESET_CROP_PARAMS = 40;
    protected static final int MSG_SAVE_FRAME = 14;
    protected static final int MSG_SET_ACTIVE_TEXTURE = 10;
    protected static final int MSG_SET_EFFECT = 36;
    protected static final int MSG_SET_EXTRA_SURFACE = 25;
    protected static final int MSG_SET_FLOAT_OPTION = 35;
    protected static final int MSG_SET_INT_OPTION = 34;
    protected static final int MSG_SET_MAIN_SURFACE = 33;
    protected static final int MSG_SET_OVERLAY_RATIO = 27;
    protected static final int MSG_SET_OVERLAY_SYNC = 31;
    protected static final int MSG_SET_SURFACE = 4;
    protected static final int MSG_SR_INIT_CONFIG = 12;
    protected static final int MSG_START_RENDER_CHECK = 38;
    protected static final int MSG_STATE_CHANGED = 7;
    protected static final int MSG_STOP_RENDER_CHECK = 39;
    protected static final int MSG_TEXTURE_RENDERED = 8;
    protected static final int MSG_UPDATE_FRAME_TIME = 32;
    protected static final int MSG_UPDATE_VIDEO_STATUS = 26;
    protected static final int MSG_VSYNC_COMING = 28;
    public static final int STATE_ERROR = -1;
    public static final int STATE_EXECUTING = 2;
    public static final int STATE_IDLE = 0;
    public static final int STATE_INITED = 1;
    public static final int TEX_LIVE = 1;
    public static final int TEX_VOD = 0;
    private static final String VERSION = "3.15.1";
    protected RenderCheckDispatcher mCheckDispatcher;
    protected long mDrawingObjectId;
    protected EffectConfig mEffectConfig;
    protected EffectConfig mEffectConfigWant;
    protected EffectTextureManager mEffectTextureManager;
    protected EGLConfig mEglConfig;
    protected EGLContext mEglContext;
    protected EGLDisplay mEglDisplay;
    protected EGLSurface mEglDummySurface;
    private OnEglErrorListener mErrorListener;
    private String mErrorReason;
    protected volatile Handler mHandler;
    private HandlerThread mHandlerThread;
    protected Handler mNotifyHandler;
    protected volatile int mState;
    private OnStateChangeListener mStateChangeListener;
    protected int mTexType;
    protected TextureFactory mTextureFactory;
    protected List<VideoSurfaceTexture> mTextureList;
    protected FloatBuffer mTriangleVertexBuffer;
    private final Object mHandlerObject = new Object();
    protected final float[] sVertexData = {-1.0f, -1.0f, 1.0f, -1.0f, 1.0f, 1.0f, -1.0f, 1.0f};
    private Object mSetupFence = new Object();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface OnEglErrorListener {
        void onError(int i, String str);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface OnStateChangeListener {
        void onStateChanged(int i);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface OnTextureFocusLossListener {
        void onFocusLoss();
    }

    public abstract void deinitEffectComponents();

    public abstract void deinitGLComponents();

    public abstract void handleFrameAvailable(Message message);

    public abstract void handleGLThreadMessage(Message message);

    public abstract void handleSetSurface(Message message);

    public abstract void initGLComponents();

    public abstract void onInternalStateChanged(int i);

    public abstract void updateDisplaySize(int i, int i2);

    public String getErrorReason() {
        return this.mErrorReason;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 6) {
            OnEglErrorListener onEglErrorListener = this.mErrorListener;
            if (onEglErrorListener == null) {
                return true;
            }
            onEglErrorListener.onError(message.arg1, message.obj.toString());
            return true;
        }
        if (i != 7) {
            if (i != 8) {
                return true;
            }
            int i2 = message.arg1;
            VideoSurfaceTexture videoSurfaceTexture = (VideoSurfaceTexture) ZeusTransformUtils.preCheckCast(message.obj, VideoSurfaceTexture.class, "com.byted.broadcast.lite");
            if (videoSurfaceTexture == null) {
                return true;
            }
            videoSurfaceTexture.notifyRenderFrame(i2);
            return true;
        }
        OnStateChangeListener onStateChangeListener = this.mStateChangeListener;
        if (onStateChangeListener == null) {
            return true;
        }
        onStateChangeListener.onStateChanged(message.arg1);
        if (message.arg1 != 0) {
            return true;
        }
        this.mNotifyHandler.removeCallbacksAndMessages(null);
        this.mNotifyHandler = null;
        return true;
    }

    public void setOnErrorListener(OnEglErrorListener onEglErrorListener) {
        OnEglErrorListener onEglErrorListener2 = (OnEglErrorListener) ZeusTransformUtils.wrapperContextForParams(onEglErrorListener, OnEglErrorListener.class, "com.byted.broadcast.lite");
        TextureRenderLog.d(LOG_TAG, "setOnErrorListener =  " + onEglErrorListener2);
        this.mErrorListener = onEglErrorListener2;
    }

    public void setOnStateChangedListener(OnStateChangeListener onStateChangeListener) {
        OnStateChangeListener onStateChangeListener2 = (OnStateChangeListener) ZeusTransformUtils.wrapperContextForParams(onStateChangeListener, OnStateChangeListener.class, "com.byted.broadcast.lite");
        TextureRenderLog.d(LOG_TAG, "setOnStateChangedListener =  " + onStateChangeListener2);
        this.mStateChangeListener = onStateChangeListener2;
    }

    private void changeState(int i, boolean z) {
        Handler handler;
        if (this.mState == i) {
            return;
        }
        if (this.mState != -1 || i == 0) {
            TextureRenderLog.d(LOG_TAG, "state change from " + this.mState + " to " + i);
            this.mState = i;
            if (z) {
                synchronized (this.mHandlerObject) {
                    if (this.mStateChangeListener != null && (handler = this.mNotifyHandler) != null) {
                        Message obtainMessage = handler.obtainMessage(7);
                        obtainMessage.arg1 = i;
                        obtainMessage.sendToTarget();
                    }
                }
            }
        }
    }

    public TextureRenderer(EffectConfig effectConfig, int i) {
        TextureRenderLog.d(LOG_TAG, "version :3.15.1 config:" + effectConfig + " type:" + i);
        this.mState = 0;
        this.mErrorReason = null;
        this.mEglDummySurface = EGL14.EGL_NO_SURFACE;
        this.mEglContext = EGL14.EGL_NO_CONTEXT;
        this.mEglDisplay = EGL14.EGL_NO_DISPLAY;
        this.mDrawingObjectId = 0L;
        this.mEffectConfig = new EffectConfig();
        this.mEffectConfigWant = effectConfig;
        this.mTexType = i;
        this.mTextureFactory = new TextureFactory();
        this.mTextureList = new ArrayList();
        HandlerThread handlerThread = new HandlerThread("TRThread_" + i);
        this.mHandlerThread = handlerThread;
        handlerThread.start();
        this.mHandler = new Handler(this.mHandlerThread.getLooper()) { // from class: com.ss.texturerender.TextureRenderer.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i2 = message.what;
                if (i2 == 1) {
                    TextureRenderer.this.handleInit(message.obj);
                    return;
                }
                if (i2 == 2) {
                    TextureRenderer.this.handleFrameAvailable(message);
                    return;
                }
                if (i2 == 3) {
                    TextureRenderer.this.handleDeinit();
                    return;
                }
                if (i2 == 4) {
                    TextureRenderer.this.handleSetSurface(message);
                    return;
                }
                if (i2 == 13) {
                    TextureRenderer.this.handleClearSurface(message);
                    return;
                }
                if (i2 != 14) {
                    switch (i2) {
                        case 9:
                            TextureRenderer.this.handleGenTexture((Message) ZeusTransformUtils.preCheckCast(message.obj, Message.class, "com.byted.broadcast.lite"));
                            return;
                        case 10:
                            TextureRenderer.this.handleChangeActiveTexture((VideoSurfaceTexture) ZeusTransformUtils.preCheckCast(message.obj, VideoSurfaceTexture.class, "com.byted.broadcast.lite"));
                            return;
                        case 11:
                            TextureRenderer.this.checkExpired();
                            return;
                        default:
                            switch (i2) {
                                case 37:
                                    TextureRenderer.this.handleCheckFrameCallback();
                                    return;
                                case 38:
                                    TextureRenderer.this.handleStartRenderCheck();
                                    return;
                                case 39:
                                    TextureRenderer.this.handleStopRenderCheck();
                                    return;
                                default:
                                    TextureRenderer.this.handleGLThreadMessage(message);
                                    return;
                            }
                    }
                }
                TextureRenderer.this.handleSaveFrame(message);
            }
        };
        this.mCheckDispatcher = new RenderCheckDispatcher(this.mHandler);
        Message obtainMessage = this.mHandler.obtainMessage(1);
        obtainMessage.obj = this.mSetupFence;
        synchronized (this.mSetupFence) {
            obtainMessage.sendToTarget();
            try {
                this.mSetupFence.wait(1000L);
            } catch (InterruptedException unused) {
                throw new RuntimeException("EGL initial timeout");
            }
        }
        this.mHandler.sendMessageDelayed(this.mHandler.obtainMessage(11), EXPIRE_TIME);
        TextureRenderLog.d(LOG_TAG, "construct done");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleStartRenderCheck() {
        TextureRenderLog.d(LOG_TAG, "handleStartRenderCheck " + this);
        this.mHandler.sendEmptyMessage(37);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleStopRenderCheck() {
        TextureRenderLog.d(LOG_TAG, "handleStopRenderCheck " + this);
        if (this.mHandler != null) {
            this.mHandler.removeMessages(37);
        }
    }

    public void handleCheckFrameCallback() {
        if (!this.mCheckDispatcher.isEnabled() || !this.mCheckDispatcher.isStarted()) {
            TextureRenderLog.d(LOG_TAG, "handleCheckFrameCallback invalid state " + this);
            return;
        }
        this.mHandler.removeMessages(37);
        this.mCheckDispatcher.checkSurfaceTextureCallbackTime();
        this.mHandler.sendEmptyMessageDelayed(37, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkExpired() {
        if (this.mHandler != null) {
            if ((this.mEffectConfig.isOpenSR() || this.mEffectConfig.isOpenSharpen()) && (this.mTexType & 4) == 0) {
                return;
            }
            TextureRenderLog.d(LOG_TAG, "renderer =" + this + ", check expired");
            synchronized (this.mTextureList) {
                if (!this.mHandler.hasMessages(8) && !this.mHandler.hasMessages(9)) {
                    if (this.mTextureList.size() == 0) {
                        TextureRenderLog.d(LOG_TAG, "renderer is expired");
                        release();
                        return;
                    }
                    boolean z = false;
                    Iterator<VideoSurfaceTexture> it = this.mTextureList.iterator();
                    while (it.hasNext()) {
                        VideoSurfaceTexture videoSurfaceTexture = (VideoSurfaceTexture) ZeusTransformUtils.preCheckCast(it.next(), VideoSurfaceTexture.class, "com.byted.broadcast.lite");
                        if (!videoSurfaceTexture.isRelease() && (videoSurfaceTexture.isAlive() || !videoSurfaceTexture.couldForceRelease())) {
                            TextureRenderLog.d(LOG_TAG, "a texture is still working " + videoSurfaceTexture);
                            z = true;
                            break;
                        }
                    }
                    if (!z) {
                        TextureRenderLog.d(LOG_TAG, "non live texture , renderer is expired");
                        release();
                        return;
                    } else {
                        this.mHandler.sendEmptyMessageDelayed(11, EXPIRE_TIME);
                        return;
                    }
                }
                TextureRenderLog.d(LOG_TAG, "renderer is excuting");
                this.mHandler.sendEmptyMessageDelayed(11, EXPIRE_TIME);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleInit(Object obj) {
        TextureRenderLog.d(LOG_TAG, "init start");
        initEGL();
        if (this.mState == -1) {
            return;
        }
        initGLComponents();
        if (this.mState == -1) {
            return;
        }
        changeState(1, true);
        synchronized (obj) {
            obj.notify();
            TextureRenderLog.d(LOG_TAG, "init done");
        }
    }

    public int getState() {
        return this.mState;
    }

    private void deleteTextures() {
        synchronized (this.mTextureList) {
            if (this.mTextureList.size() > 0) {
                Iterator<VideoSurfaceTexture> it = this.mTextureList.iterator();
                while (it.hasNext()) {
                    ((VideoSurfaceTexture) ZeusTransformUtils.preCheckCast(it.next(), VideoSurfaceTexture.class, "com.byted.broadcast.lite")).release(true);
                    it.remove();
                }
            }
            TextureRenderLog.d(LOG_TAG, "delete textures : " + this.mTextureList.size());
            this.mTextureFactory.release();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleDeinit() {
        TextureRenderLog.d(LOG_TAG, this + "deinit");
        changeState(0, true);
        deinitEffectComponents();
        deleteTextures();
        deinitGLComponents();
        deinitEGL();
        this.mHandler = null;
        TextureRenderLog.d(LOG_TAG, this + "deinit done");
    }

    private EGLDisplay getDefaultDisplay() {
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        if (eglGetDisplay == null) {
            notifyEGLError(0, "egl get display failed");
        }
        int[] iArr = new int[2];
        if (EGL14.eglInitialize(eglGetDisplay, iArr, 0, iArr, 1)) {
            return eglGetDisplay;
        }
        notifyEGLError(0, "eglInitialize failed");
        return null;
    }

    public void notifyEGLError(int i, String str) {
        synchronized (this.mHandlerObject) {
            this.mErrorReason = str + ", reason = " + GLUtils.getEGLErrorString(EGL14.eglGetError());
            changeState(-1, false);
            if (this.mErrorListener != null) {
                Message obtainMessage = this.mNotifyHandler.obtainMessage(6);
                obtainMessage.arg1 = i;
                obtainMessage.obj = "EGL fail = " + str + ", reason = " + GLUtils.getEGLErrorString(EGL14.eglGetError());
                obtainMessage.sendToTarget();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0034, code lost:
    
        if (r0 == android.opengl.EGL14.EGL_NO_SURFACE) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void initEGL() {
        /*
            r4 = this;
            android.opengl.EGLDisplay r0 = r4.getDefaultDisplay()
            r4.mEglDisplay = r0
            if (r0 != 0) goto L9
            return
        L9:
            android.opengl.EGLConfig r0 = r4.chooseEglConfig()
            r4.mEglConfig = r0
            if (r0 != 0) goto L12
            return
        L12:
            android.opengl.EGLDisplay r1 = r4.mEglDisplay
            android.opengl.EGLContext r0 = r4.createContext(r1, r0)
            r4.mEglContext = r0
            android.opengl.EGLContext r1 = android.opengl.EGL14.EGL_NO_CONTEXT
            if (r0 != r1) goto L1f
            return
        L1f:
            r0 = 5
            int[] r0 = new int[r0]
            r0 = {x0078: FILL_ARRAY_DATA , data: [12375, 1, 12374, 1, 12344} // fill-array
            android.opengl.EGLDisplay r1 = r4.mEglDisplay
            android.opengl.EGLConfig r2 = r4.mEglConfig
            r3 = 0
            android.opengl.EGLSurface r0 = android.opengl.EGL14.eglCreatePbufferSurface(r1, r2, r0, r3)
            r4.mEglDummySurface = r0
            if (r0 == 0) goto L36
            android.opengl.EGLSurface r1 = android.opengl.EGL14.EGL_NO_SURFACE     // Catch: java.lang.Exception -> L6d
            if (r0 != r1) goto L3b
        L36:
            java.lang.String r0 = "create eglCreatePbufferSurface failed"
            r4.notifyEGLError(r3, r0)     // Catch: java.lang.Exception -> L6d
        L3b:
            android.opengl.EGLDisplay r0 = r4.mEglDisplay     // Catch: java.lang.Exception -> L6d
            android.opengl.EGLSurface r1 = r4.mEglDummySurface     // Catch: java.lang.Exception -> L6d
            android.opengl.EGLContext r2 = r4.mEglContext     // Catch: java.lang.Exception -> L6d
            boolean r0 = android.opengl.EGL14.eglMakeCurrent(r0, r1, r1, r2)     // Catch: java.lang.Exception -> L6d
            if (r0 != 0) goto L4c
            java.lang.String r0 = "eglMakeCurrent failed"
            r4.notifyEGLError(r3, r0)     // Catch: java.lang.Exception -> L6d
        L4c:
            float[] r0 = r4.sVertexData
            int r0 = r0.length
            int r0 = r0 * 4
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocateDirect(r0)
            java.nio.ByteOrder r1 = java.nio.ByteOrder.nativeOrder()
            java.nio.ByteBuffer r0 = r0.order(r1)
            java.nio.FloatBuffer r0 = r0.asFloatBuffer()
            r4.mTriangleVertexBuffer = r0
            float[] r1 = r4.sVertexData
            java.nio.FloatBuffer r0 = r0.put(r1)
            r0.position(r3)
            return
        L6d:
            r0 = move-exception
            r0.printStackTrace()
            java.lang.String r0 = "create dummy env failed"
            r4.notifyEGLError(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.TextureRenderer.initEGL():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleChangeActiveTexture(VideoSurfaceTexture videoSurfaceTexture) {
        if (videoSurfaceTexture == null) {
            return;
        }
        TextureRenderLog.d(LOG_TAG, "resume texture =" + videoSurfaceTexture);
        if (videoSurfaceTexture.isCurrentObject(this.mDrawingObjectId)) {
            return;
        }
        videoSurfaceTexture.makeCurrent();
        this.mDrawingObjectId = videoSurfaceTexture.getOjbectId();
        TextureRenderLog.d(LOG_TAG, "change active drawing id = " + this.mDrawingObjectId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleGenTexture(Message message) {
        ITexture createTexture = this.mTextureFactory.createTexture(36197);
        if (createTexture == null) {
            TextureRenderLog.d(LOG_TAG, "Create Texture failed.");
        }
        message.obj = createTexture;
        synchronized (message) {
            message.notify();
        }
    }

    private final void msgNotify(Message message) {
        if (message != null) {
            synchronized (message) {
                message.arg1 = this.mState;
                message.notify();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleSaveFrame(Message message) {
        TextureRenderLog.d(LOG_TAG, "handle save frame");
        Bundle data = message.getData();
        if (data == null) {
            throw new RuntimeException("update surface but missing bundle?");
        }
        VideoSurfaceTexture videoSurfaceTexture = (VideoSurfaceTexture) ZeusTransformUtils.preCheckCast(data.getSerializable(VideoSurfaceTexture.KEY_TEXTURE), VideoSurfaceTexture.class, "com.byted.broadcast.lite");
        if (videoSurfaceTexture == null) {
            throw new RuntimeException("update surface but missing texture");
        }
        Message message2 = (Message) ZeusTransformUtils.preCheckCast(message.obj, Message.class, "com.byted.broadcast.lite");
        if (this.mState < 1) {
            TextureRenderLog.d(LOG_TAG, "state is invalid : " + this.mState);
            msgNotify(message2);
            return;
        }
        try {
            int viewportWidth = videoSurfaceTexture.getViewportWidth();
            int viewportHeight = videoSurfaceTexture.getViewportHeight();
            if (viewportWidth == 0 || viewportHeight == 0) {
                TextureRenderLog.d(LOG_TAG, "texture size is invalid = " + viewportWidth + ", height =" + viewportHeight);
            }
            TextureRenderLog.d(LOG_TAG, "savexx frame = " + viewportWidth + ", " + viewportHeight);
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(viewportWidth * viewportHeight * 4);
            allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
            GLES20.glFinish();
            GLES20.glReadPixels(0, 0, viewportWidth, viewportHeight, 6408, 5121, allocateDirect);
            TexGLUtils.checkGLError("handleSaveFrame");
            Bitmap createBitmap = Bitmap.createBitmap(viewportWidth, viewportHeight, Bitmap.Config.ARGB_8888);
            allocateDirect.rewind();
            createBitmap.copyPixelsFromBuffer(allocateDirect);
            Matrix matrix = new Matrix();
            matrix.postScale(1.0f, -1.0f);
            message2.obj = Bitmap.createBitmap(createBitmap, 0, 0, viewportWidth, viewportHeight, matrix, true);
            createBitmap.recycle();
        } catch (Exception e2) {
            TextureRenderLog.d(LOG_TAG, "save frame failed " + e2.getMessage());
        }
        msgNotify(message2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleClearSurface(Message message) {
        EGLSurface eglCreateWindowSurface;
        TextureRenderLog.d(LOG_TAG, "handle clear surface");
        Message message2 = (Message) ZeusTransformUtils.preCheckCast(message.obj, Message.class, "com.byted.broadcast.lite");
        if (this.mState < 1) {
            TextureRenderLog.d(LOG_TAG, "state is invalid : " + this.mState);
            msgNotify(message2);
            return;
        }
        Surface surface = (Surface) ZeusTransformUtils.preCheckCast(message.getData().getParcelable("surface"), Surface.class, "com.byted.broadcast.lite");
        try {
            TextureRenderLog.d(LOG_TAG, this + ",create window surface from " + surface);
            eglCreateWindowSurface = EGL14.eglCreateWindowSurface(this.mEglDisplay, this.mEglConfig, surface, new int[]{12344}, 0);
        } catch (Exception unused) {
            TextureRenderLog.d(LOG_TAG, "create current exception failed");
        }
        if (eglCreateWindowSurface == EGL14.EGL_NO_SURFACE) {
            TextureRenderLog.d(LOG_TAG, "create window surface failed" + GLUtils.getEGLErrorString(EGL14.eglGetError()));
            msgNotify(message2);
            return;
        }
        if (!EGL14.eglMakeCurrent(this.mEglDisplay, eglCreateWindowSurface, eglCreateWindowSurface, this.mEglContext)) {
            TextureRenderLog.d(LOG_TAG, "make current failed = " + eglCreateWindowSurface);
            msgNotify(message2);
            return;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        EGL14.eglSwapBuffers(this.mEglDisplay, eglCreateWindowSurface);
        EGLDisplay eGLDisplay = this.mEglDisplay;
        EGLSurface eGLSurface = this.mEglDummySurface;
        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.mEglContext);
        EGL14.eglDestroySurface(this.mEglDisplay, eglCreateWindowSurface);
        msgNotify(message2);
    }

    private void deinitEGL() {
        if (this.mEglDisplay == EGL14.EGL_NO_DISPLAY) {
            return;
        }
        EGL14.eglMakeCurrent(this.mEglDisplay, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_CONTEXT);
        if (this.mEglDummySurface != EGL14.EGL_NO_SURFACE) {
            EGL14.eglDestroySurface(this.mEglDisplay, this.mEglDummySurface);
            this.mEglDummySurface = EGL14.EGL_NO_SURFACE;
        }
        if (this.mEglContext != EGL14.EGL_NO_CONTEXT) {
            EGL14.eglDestroyContext(this.mEglDisplay, this.mEglContext);
            this.mEglContext = EGL14.EGL_NO_CONTEXT;
        }
        EGL14.eglTerminate(this.mEglDisplay);
        this.mEglDisplay = EGL14.EGL_NO_DISPLAY;
        TextureRenderLog.d(LOG_TAG, this + "OpenGL deinit OK.");
    }

    private VideoSurfaceTexture getSurfaceTexture() {
        synchronized (this.mTextureList) {
            Iterator<VideoSurfaceTexture> it = this.mTextureList.iterator();
            while (true) {
                VideoSurfaceTexture videoSurfaceTexture = null;
                while (it.hasNext()) {
                    videoSurfaceTexture = (VideoSurfaceTexture) ZeusTransformUtils.preCheckCast(it.next(), VideoSurfaceTexture.class, "com.byted.broadcast.lite");
                    if (!videoSurfaceTexture.isRelease() && !videoSurfaceTexture.isAlive()) {
                        if (videoSurfaceTexture.canReuse(Looper.myLooper())) {
                            TextureRenderLog.d(LOG_TAG, "same looper reuse texture");
                            videoSurfaceTexture.pause(false, false);
                            videoSurfaceTexture.getOffScreenSurface();
                            videoSurfaceTexture.setFrameRenderChecker(this.mCheckDispatcher);
                            return videoSurfaceTexture;
                        }
                        TextureRenderLog.d(LOG_TAG, "can't reuse, delete = " + videoSurfaceTexture);
                        videoSurfaceTexture.release(false);
                        it.remove();
                    } else if (!this.mEffectConfig.isOpenSR() && !this.mEffectConfig.isOpenSharpen() && (this.mTexType & 4) == 0) {
                        TextureRenderLog.d(LOG_TAG, "still living");
                        return null;
                    }
                }
                ITexture texture = getTexture();
                if (texture != null) {
                    videoSurfaceTexture = new VideoSurfaceTexture(texture, this.mHandler, this);
                    videoSurfaceTexture.setOption(5, this.mTexType);
                    videoSurfaceTexture.bindEGLEnv(this.mEglContext, this.mEglDisplay, this.mEglConfig);
                    texture.decRef();
                    videoSurfaceTexture.getOffScreenSurface();
                    videoSurfaceTexture.setFrameRenderChecker(this.mCheckDispatcher);
                    this.mTextureList.add(videoSurfaceTexture);
                }
                return videoSurfaceTexture;
            }
        }
    }

    public VideoSurface genOffscreenSurface() {
        VideoSurfaceTexture surfaceTexture;
        if (this.mState >= 1 && (surfaceTexture = getSurfaceTexture()) != null) {
            return surfaceTexture.getOffScreenSurface();
        }
        return null;
    }

    private ITexture getTexture() {
        try {
            Message obtainMessage = this.mHandler.obtainMessage(9);
            Message message = new Message();
            obtainMessage.obj = message;
            try {
                synchronized (message) {
                    this.mHandler.sendMessageAtFrontOfQueue(obtainMessage);
                    message.wait(1000L);
                }
                if (message.obj == null) {
                    if (this.mHandler.hasMessages(9)) {
                        this.mErrorReason = "The handler is busy for other operation timeout";
                    } else {
                        this.mErrorReason = "Try modify the wait timeOut";
                    }
                }
                return (ITexture) ZeusTransformUtils.preCheckCast(message.obj, ITexture.class, "com.byted.broadcast.lite");
            } catch (Exception e2) {
                TextureRenderLog.d(LOG_TAG, "texture render may exit, error:" + e2.toString());
                return null;
            }
        } catch (Exception unused) {
            TextureRenderLog.d(LOG_TAG, "texture render already exit");
            return null;
        }
    }

    public void release() {
        TextureRenderLog.d(LOG_TAG, this + "call release");
        synchronized (this) {
            if (this.mState != 0 && this.mHandler != null) {
                TextureRenderLog.d(LOG_TAG, this + "send deinit");
                this.mHandler.sendEmptyMessage(3);
                try {
                    if (Build.VERSION.SDK_INT >= 18) {
                        this.mHandlerThread.quitSafely();
                    } else {
                        this.mHandlerThread.quit();
                    }
                } catch (Exception unused) {
                }
                TextureRenderLog.d(LOG_TAG, this + "call release end");
                return;
            }
            TextureRenderLog.d(LOG_TAG, this + "release return");
        }
    }

    private EGLContext createContext(EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
        EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
        EGLContext eglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
        if (eglCreateContext == EGL14.EGL_NO_CONTEXT) {
            notifyEGLError(0, "eglcreateContext failed");
        }
        return eglCreateContext;
    }

    private EGLConfig chooseEglConfig() {
        int[] iArr = new int[1];
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[][] iArr2 = {getRGB888Attributes(), getRGB565Attributes()};
        for (int i = 0; i < 2; i++) {
            if (EGL14.eglChooseConfig(this.mEglDisplay, iArr2[0], 0, eGLConfigArr, 0, 1, iArr, 0) && iArr[0] > 0) {
                return eGLConfigArr[0];
            }
        }
        notifyEGLError(0, "eglChooseConfig failed");
        return null;
    }

    private int[] getRGB888Attributes() {
        return new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12344};
    }

    private int[] getRGB565Attributes() {
        return new int[]{12352, 4, 12324, 5, 12323, 6, 12322, 5, 12344};
    }

    public EffectConfig getEffectConfig() {
        return this.mEffectConfig;
    }

    public int texType() {
        return this.mTexType;
    }

    public EffectTextureManager getEffectTextureManager() {
        return this.mEffectTextureManager;
    }

    public boolean clearSurface(Surface surface, boolean z) {
        Message obtainMessage = this.mHandler.obtainMessage(13);
        Bundle bundle = new Bundle();
        bundle.putParcelable("surface", surface);
        obtainMessage.setData(bundle);
        if (!z) {
            Message message = new Message();
            obtainMessage.obj = message;
            try {
                synchronized (message) {
                    TextureRenderLog.d(LOG_TAG, "clear surface start");
                    this.mHandler.sendMessage(obtainMessage);
                    message.wait(1000L);
                    TextureRenderLog.d(LOG_TAG, "clear surface end : ret = " + message.arg1);
                }
                if (message.arg1 < 1) {
                    return false;
                }
            } catch (InterruptedException unused) {
                return false;
            }
        } else {
            this.mHandler.sendMessage(obtainMessage);
        }
        return true;
    }

    public void sendMessage(int i, Bundle bundle) {
        if (this.mHandler != null) {
            try {
                Message obtainMessage = this.mHandler.obtainMessage(i);
                obtainMessage.setData(bundle);
                this.mHandler.sendMessage(obtainMessage);
            } catch (Exception unused) {
            }
        }
    }
}
