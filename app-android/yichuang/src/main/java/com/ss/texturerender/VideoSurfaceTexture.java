package com.ss.texturerender;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
import com.ss.android.ugc.dex.maindexslimming.annotation.MainDexIgnore;
import com.ss.texturerender.TextureRenderer;
import com.ss.texturerender.VideoSurface;
import com.ss.texturerender.effect.EffectConfig;
import com.ss.texturerender.effect.EffectTexture;
import com.ss.texturerender.effect.EffectTextureManager;
import com.ss.texturerender.overlay.FrameTimeQueue;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class VideoSurfaceTexture extends SurfaceTexture implements TextureRenderer.OnTextureFocusLossListener, Serializable {

    @Deprecated
    public static final int ERROR_SR_EXE_FAIL = 2;

    @Deprecated
    public static final int ERROR_SR_INIT_FAIL = 1;
    private static final long FORCE_EXIPRE_TIME_MS = 120000;
    public static final String KEY_SURFACE = "surface";
    public static final String KEY_TEXTURE = "texture";
    public static final String KEY_TIME = "timeStamp";
    private static final int MAX_DROP_COUNT = 5;
    protected static final int SUPER_RES_CLOSE = 0;
    protected static final int SUPER_RES_OPEN = 1;
    private static final String TAG = "VideoSurfaceTexture";
    private static final long TIME_UNSET = -9223372036854775807L;
    private EffectConfig mConfig;
    private Looper mCreateLooper;
    private int mDropCount;
    private EGLConfig mEglConfig;
    private EGLContext mEglContext;
    private EGLDisplay mEglDisplay;
    private EGLSurface mEglSurface;
    private Bundle mExtraRenderCropParamsBundle;
    private HashMap<Surface, EGLSurface> mExtraSurfaceMap;
    private long mIdleTimeStamp;
    private boolean mIgnoreSRResCheck;
    private boolean mIsMakeCurrent;
    public volatile int mIsMirrorHorizontal;
    public volatile int mIsMirrorVertical;
    private boolean mIsPaused;
    private boolean mIsPreRender;
    private volatile boolean mIsRelease;
    public volatile int mLayoutMode;
    public volatile float mLayoutRatio;
    private ReentrantLock mLock;
    private Bundle mMainRenderCropParamsBundle;
    private long mObjectId;
    private VideoSurface mOffScreenSurface;
    private MyOnFrameAvailableListener mOnFrameAvailableListener;
    private CopyOnWriteArrayList<Bundle> mParamList;
    private Handler mRenderHandler;
    private Bundle mRenderMsgBundle;
    private Surface mRenderSurface;
    public volatile int mRotationType;
    private Bundle mSaveFrameBundle;
    private int mSerial;
    private long mStartPlayTimeNanos;
    private int mState;
    private volatile int mSuperOpen;
    private Message mSyncMsg;
    private int mSyncUpdateSurface;
    private int mTexHeight;
    private int mTexType;
    private int mTexWidth;
    private ITexture mTextureId;
    private LinkedList<EffectTexture> mTextureQueue;
    private TextureRenderer mTextureRenderer;
    private long mTid;
    private Surface mUpdateSurface;
    private long mUpdateSurfaceTime;
    private HashMap<Integer, Integer> mUsingEffect;
    private int mViewportHeight;
    private int mViewportWidth;
    private static int[] resWdithTab = {480, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HW_ERR_REASON, MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_BITRATE_4UP_CEILING, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_MCHIP_SKIP_ADAPTIVE_WORKAROUND, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_MCHIP_SKIP_ADAPTIVE_WORKAROUND, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_MCHIP_SKIP_ADAPTIVE_WORKAROUND};
    private static int[] resHeightTab = {864, MediaPlayer.MEDIA_PLAYER_OPTION_SET_SESSIONID, MediaPlayer.MEDIA_PLAYER_OPTION_SET_SESSIONID, MainDexIgnore.IGNORE_METHODS_INSTANCE_PARAMETERS_RUNTIME_ANNOTATION, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODE_SEI_ONCE, 1016};

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface TextureDrawCallback {
        void onTextureUpdate(int i, long j);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface TextureErrorCallback {
        void onTextureRenderError(int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class MyOnFrameAvailableListener implements SurfaceTexture.OnFrameAvailableListener {
        private boolean mIsEnable;

        private MyOnFrameAvailableListener() {
            this.mIsEnable = true;
        }

        public void disable() {
            this.mIsEnable = false;
        }

        @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
        public void onFrameAvailable(SurfaceTexture surfaceTexture) {
            if (this.mIsEnable) {
                ((VideoSurfaceTexture) ZeusTransformUtils.preCheckCast(surfaceTexture, VideoSurfaceTexture.class, "com.byted.broadcast.lite")).sendRenderMsg(1);
            } else {
                ((VideoSurfaceTexture) ZeusTransformUtils.preCheckCast(surfaceTexture, VideoSurfaceTexture.class, "com.byted.broadcast.lite")).sendRenderMsg(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendRenderMsg(int i) {
        Handler handler = this.mRenderHandler;
        if (handler != null) {
            try {
                Message obtainMessage = handler.obtainMessage(2);
                obtainMessage.obj = this;
                obtainMessage.arg1 = i;
                if (!this.mSaveFrameBundle.isEmpty()) {
                    synchronized (this.mSaveFrameBundle) {
                        obtainMessage.setData(this.mSaveFrameBundle);
                        this.mSaveFrameBundle = new Bundle();
                    }
                }
                obtainMessage.sendToTarget();
            } catch (Exception unused) {
            }
        }
    }

    public boolean isMakeCurrent() {
        return this.mIsMakeCurrent && this.mEglSurface != EGL14.EGL_NO_SURFACE;
    }

    public boolean makeCurrent() {
        if (!makeCurrent(this.mEglSurface)) {
            return false;
        }
        this.mIsMakeCurrent = true;
        return true;
    }

    public boolean makeCurrent(EGLSurface eGLSurface) {
        if (eGLSurface == EGL14.EGL_NO_SURFACE) {
            TextureRenderLog.d(TAG, "no surface for make current");
            return false;
        }
        TextureRenderLog.d(TAG, this + " make current again");
        GLES20.glFinish();
        if (!EGL14.eglMakeCurrent(this.mEglDisplay, eGLSurface, eGLSurface, this.mEglContext)) {
            notifyError(EGL14.eglGetError());
            TextureRenderLog.d(TAG, "make current failed:" + eGLSurface + " error:" + GLUtils.getEGLErrorString(EGL14.eglGetError()));
            return false;
        }
        TextureRenderLog.d(TAG, this + "make current done = " + this.mOffScreenSurface);
        return true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public VideoSurfaceTexture(com.ss.texturerender.ITexture r5, android.os.Handler r6, com.ss.texturerender.TextureRenderer r7) {
        /*
            r4 = this;
            java.lang.Class<com.ss.texturerender.ITexture> r0 = com.ss.texturerender.ITexture.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            com.ss.texturerender.ITexture r5 = (com.ss.texturerender.ITexture) r5
            int r0 = r5.lock()
            r4.<init>(r0)
            r0 = 0
            r4.mIsRelease = r0
            r4.mIsPaused = r0
            r4.mIsMakeCurrent = r0
            android.opengl.EGLSurface r1 = android.opengl.EGL14.EGL_NO_SURFACE
            r4.mEglSurface = r1
            r4.mViewportWidth = r0
            r4.mViewportHeight = r0
            r1 = 0
            r4.mRenderSurface = r1
            r4.mUpdateSurface = r1
            r4.mOffScreenSurface = r1
            r4.mSerial = r0
            r4.mIsPreRender = r0
            r4.mIgnoreSRResCheck = r0
            r2 = -1
            r4.mStartPlayTimeNanos = r2
            r4.mDropCount = r0
            android.os.Message r2 = new android.os.Message
            r2.<init>()
            r4.mSyncMsg = r2
            r4.mSyncUpdateSurface = r0
            com.ss.texturerender.effect.EffectConfig r2 = new com.ss.texturerender.effect.EffectConfig
            r2.<init>()
            r4.mConfig = r2
            java.util.LinkedList r2 = new java.util.LinkedList
            r2.<init>()
            r4.mTextureQueue = r2
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r4.mUsingEffect = r2
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            r4.mSaveFrameBundle = r2
            r2 = 3
            r4.mState = r2
            r2 = 1
            r4.mLayoutMode = r2
            r2 = 1056964608(0x3f000000, float:0.5)
            r4.mLayoutRatio = r2
            r4.mRotationType = r0
            r4.mIsMirrorHorizontal = r0
            r4.mIsMirrorVertical = r0
            r4.mExtraRenderCropParamsBundle = r1
            r4.mMainRenderCropParamsBundle = r1
            r5.addRef()
            r4.mTextureId = r5
            r5.unlock()
            r4.internalConstruct(r6)
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            r4.mExtraSurfaceMap = r5
            r4.mTextureRenderer = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.VideoSurfaceTexture.<init>(com.ss.texturerender.ITexture, android.os.Handler, com.ss.texturerender.TextureRenderer):void");
    }

    public void lock() {
        this.mLock.lock();
    }

    public void unlock() {
        this.mLock.unlock();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public VideoSurfaceTexture(com.ss.texturerender.ITexture r4, boolean r5, android.os.Handler r6, com.ss.texturerender.TextureRenderer r7) {
        /*
            r3 = this;
            java.lang.Class<com.ss.texturerender.ITexture> r0 = com.ss.texturerender.ITexture.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            com.ss.texturerender.ITexture r4 = (com.ss.texturerender.ITexture) r4
            int r0 = r4.lock()
            r3.<init>(r0, r5)
            r5 = 0
            r3.mIsRelease = r5
            r3.mIsPaused = r5
            r3.mIsMakeCurrent = r5
            android.opengl.EGLSurface r0 = android.opengl.EGL14.EGL_NO_SURFACE
            r3.mEglSurface = r0
            r3.mViewportWidth = r5
            r3.mViewportHeight = r5
            r0 = 0
            r3.mRenderSurface = r0
            r3.mUpdateSurface = r0
            r3.mOffScreenSurface = r0
            r3.mSerial = r5
            r3.mIsPreRender = r5
            r3.mIgnoreSRResCheck = r5
            r1 = -1
            r3.mStartPlayTimeNanos = r1
            r3.mDropCount = r5
            android.os.Message r1 = new android.os.Message
            r1.<init>()
            r3.mSyncMsg = r1
            r3.mSyncUpdateSurface = r5
            com.ss.texturerender.effect.EffectConfig r1 = new com.ss.texturerender.effect.EffectConfig
            r1.<init>()
            r3.mConfig = r1
            java.util.LinkedList r1 = new java.util.LinkedList
            r1.<init>()
            r3.mTextureQueue = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r3.mUsingEffect = r1
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            r3.mSaveFrameBundle = r1
            r1 = 3
            r3.mState = r1
            r1 = 1
            r3.mLayoutMode = r1
            r1 = 1056964608(0x3f000000, float:0.5)
            r3.mLayoutRatio = r1
            r3.mRotationType = r5
            r3.mIsMirrorHorizontal = r5
            r3.mIsMirrorVertical = r5
            r3.mExtraRenderCropParamsBundle = r0
            r3.mMainRenderCropParamsBundle = r0
            r4.addRef()
            r3.mTextureId = r4
            r4.unlock()
            r3.internalConstruct(r6)
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            r3.mExtraSurfaceMap = r4
            r3.mTextureRenderer = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.VideoSurfaceTexture.<init>(com.ss.texturerender.ITexture, boolean, android.os.Handler, com.ss.texturerender.TextureRenderer):void");
    }

    private void internalConstruct(Handler handler) {
        this.mObjectId = new Random().nextLong();
        this.mRenderHandler = handler;
        this.mLock = new ReentrantLock();
        this.mCreateLooper = Looper.myLooper();
        this.mRenderMsgBundle = new Bundle();
        this.mEglSurface = EGL14.EGL_NO_SURFACE;
        this.mSuperOpen = 0;
        MyOnFrameAvailableListener myOnFrameAvailableListener = new MyOnFrameAvailableListener();
        this.mOnFrameAvailableListener = myOnFrameAvailableListener;
        setOnFrameAvailableListener(myOnFrameAvailableListener);
        TextureRenderLog.d(TAG, this + "gen a texture :" + this.mObjectId + ", thread id " + Thread.currentThread().getId() + ", looper = " + looperToString(this.mCreateLooper));
    }

    public void bindEGLEnv(EGLContext eGLContext, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
        if (eGLContext == null || eGLDisplay == null || eGLConfig == null) {
            throw new RuntimeException("no egl env for texture bind");
        }
        this.mEglContext = eGLContext;
        this.mEglDisplay = eGLDisplay;
        this.mEglConfig = eGLConfig;
    }

    public long getOjbectId() {
        return this.mObjectId;
    }

    public boolean isCurrentObject(long j) {
        return this.mObjectId == j;
    }

    public ITexture getTexId() {
        return this.mTextureId;
    }

    public int getSerial() {
        return this.mSerial;
    }

    public long getSurfaceUpdateTime() {
        return this.mUpdateSurfaceTime;
    }

    public boolean isRelease() {
        return this.mIsRelease;
    }

    public synchronized void releaseInternal() {
        if (!this.mIsRelease) {
            try {
                lock();
                TextureRenderLog.d(TAG, this + " release internal");
                this.mIsRelease = true;
                this.mTextureId.decRef();
                this.mRenderHandler = null;
                this.mCreateLooper = null;
                EffectTextureManager effectTextureManager = this.mTextureRenderer.getEffectTextureManager();
                while (this.mTextureQueue.size() > 0) {
                    EffectTexture effectTexture = (EffectTexture) ZeusTransformUtils.preCheckCast(this.mTextureQueue.poll(), EffectTexture.class, "com.byted.broadcast.lite");
                    if (effectTextureManager != null) {
                        effectTextureManager.onTextureReturn(effectTexture);
                    } else {
                        TexGLUtils.deleteTexture(effectTexture.getTexID());
                    }
                    TextureRenderLog.d(TAG, "return fbotex:" + effectTexture.getTexID() + ",st:" + this);
                }
                TextureRenderLog.d(TAG, this + " release internal done");
                unlock();
            } catch (Throwable th) {
                unlock();
                throw th;
            }
        }
    }

    public void release(boolean z) {
        TextureRenderLog.d(TAG, "release " + this + ", glthread = " + z);
        releaseOffScreenSurface(z);
        release();
    }

    @Override // android.graphics.SurfaceTexture
    public void release() {
        TextureRenderLog.d(TAG, "release");
        releaseInternal();
        super.release();
    }

    @Override // android.graphics.SurfaceTexture
    public void finalize() throws Throwable {
        TextureRenderLog.d(TAG, "finalize");
        releaseInternal();
        super.finalize();
    }

    public synchronized void setSuperResolutionConfig(int i, String str, String str2, String str3, int i2, int i3, String str4) {
        Handler handler = this.mRenderHandler;
        if (handler != null) {
            Message obtainMessage = handler.obtainMessage(12);
            obtainMessage.obj = this;
            Bundle bundle = new Bundle();
            bundle.putInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE, 5);
            bundle.putInt(TextureRenderKeys.KEY_IS_ACTION, 21);
            bundle.putInt(TextureRenderKeys.KEY_SR_ALG_TYPE, i);
            bundle.putInt(TextureRenderKeys.KEY_SR_ALG_MAX_SIZE_WIDTH, i2);
            bundle.putInt(TextureRenderKeys.KEY_SR_ALG_MAX_SIZE_HEIGHT, i3);
            bundle.putString(TextureRenderKeys.KEY_KERNEL_BIN_PATH, str);
            bundle.putString(TextureRenderKeys.KEY_OCL_MODLE_NAME, str2);
            bundle.putString(TextureRenderKeys.KEY_DSP_MODLE_NAME, str3);
            bundle.putString(TextureRenderKeys.KEY_MODULE_NAME, str4);
            obtainMessage.setData(bundle);
            this.mRenderHandler.sendMessageAtFrontOfQueue(obtainMessage);
        }
    }

    public synchronized void setSuperResolutionMode(int i) {
        TextureRenderLog.d(TAG, this + " set sr = " + i);
        this.mSuperOpen = i;
        this.mConfig.setEffectOpen(5, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0074 A[Catch: all -> 0x00f6, TryCatch #0 {, blocks: (B:7:0x0005, B:14:0x0037, B:16:0x0070, B:18:0x0074, B:28:0x0094, B:30:0x0098, B:31:0x009f, B:34:0x00b2, B:36:0x00b6, B:38:0x00d4, B:40:0x00d8, B:42:0x003b, B:43:0x0044, B:44:0x004d, B:45:0x0056, B:46:0x0061), top: B:6:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0098 A[Catch: all -> 0x00f6, TryCatch #0 {, blocks: (B:7:0x0005, B:14:0x0037, B:16:0x0070, B:18:0x0074, B:28:0x0094, B:30:0x0098, B:31:0x009f, B:34:0x00b2, B:36:0x00b6, B:38:0x00d4, B:40:0x00d8, B:42:0x003b, B:43:0x0044, B:44:0x004d, B:45:0x0056, B:46:0x0061), top: B:6:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void setEffect(android.os.Bundle r7) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.VideoSurfaceTexture.setEffect(android.os.Bundle):void");
    }

    private void removeParamBundle(int i, int i2) {
        Iterator<Bundle> it = this.mParamList.iterator();
        while (it.hasNext()) {
            Bundle bundle = (Bundle) ZeusTransformUtils.preCheckCast(it.next(), Bundle.class, "com.byted.broadcast.lite");
            if (bundle.getInt(TextureRenderKeys.KEY_IS_ACTION) == i && bundle.getInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE) == i2) {
                this.mParamList.remove(bundle);
                return;
            }
        }
    }

    public CopyOnWriteArrayList<Bundle> getParamList() {
        return this.mParamList;
    }

    public Bundle getCropParamsBundle(boolean z) {
        return z ? this.mExtraRenderCropParamsBundle : this.mMainRenderCropParamsBundle;
    }

    public synchronized void pause(boolean z, boolean z2) {
        if (z2 && !z) {
            if (this.mRenderHandler != null && (this.mIsPaused || this.mIsPreRender)) {
                TextureRenderLog.d(TAG, this + "need active , post a resume msg");
                Message obtainMessage = this.mRenderHandler.obtainMessage(10);
                obtainMessage.obj = this;
                this.mIsPreRender = false;
                this.mRenderHandler.sendMessageAtFrontOfQueue(obtainMessage);
            }
        }
        this.mIsPaused = z;
        TextureRenderLog.d(TAG, this + "paused = " + this.mIsPaused);
    }

    public boolean canReuse(Looper looper) {
        StringBuilder sb;
        try {
            r4 = looper == this.mCreateLooper;
            sb = new StringBuilder();
        } catch (Exception unused) {
            sb = new StringBuilder();
        } catch (Throwable unused2) {
            sb = new StringBuilder();
        }
        sb.append(this);
        sb.append("ret = ");
        sb.append(r4);
        sb.append(" looper =");
        sb.append(looperToString(looper));
        sb.append(", mlooper = ");
        sb.append(looperToString(this.mCreateLooper));
        TextureRenderLog.d(TAG, sb.toString());
        return r4;
    }

    private String looperToString(Looper looper) {
        if (looper == null) {
            return null;
        }
        Thread thread = looper.getThread();
        if (thread != null) {
            return "Looper (" + thread.getName() + ", tid " + thread.getId() + ") {" + Integer.toHexString(System.identityHashCode(looper)) + "}";
        }
        return "Looper {" + Integer.toHexString(System.identityHashCode(looper)) + "}";
    }

    public synchronized void updateSurface(Surface surface) {
        TextureRenderLog.d(TAG, "update Surface = " + this + ", " + surface + ", " + this.mUpdateSurface);
        if (surface == this.mUpdateSurface && surface != null && surface.toString().contains("SurfaceTexture")) {
            TextureRenderLog.d(TAG, "prevent the same surface???");
            return;
        }
        this.mLock.lock();
        this.mUpdateSurface = surface;
        this.mLock.unlock();
        Handler handler = this.mRenderHandler;
        if (handler != null) {
            Message obtainMessage = handler.obtainMessage(4);
            this.mRenderMsgBundle.putSerializable(KEY_TEXTURE, this);
            obtainMessage.setData(this.mRenderMsgBundle);
            if (this.mSyncUpdateSurface != 1) {
                this.mRenderHandler.sendMessageAtFrontOfQueue(obtainMessage);
            } else {
                Object obj = new Object();
                obtainMessage.obj = obj;
                synchronized (obj) {
                    this.mRenderHandler.sendMessageAtFrontOfQueue(obtainMessage);
                    try {
                        TextureRenderLog.d(TAG, "update surface wait");
                        obj.wait(100L);
                    } catch (Exception unused) {
                    }
                }
            }
        }
        TextureRenderLog.d(TAG, "update Surface end");
    }

    public synchronized void setExtraSurface(Surface surface, int i) {
        TextureRenderLog.d(TAG, "setExtraSurface = " + this + ", " + surface + ", opera:" + i);
        Handler handler = this.mRenderHandler;
        if (handler != null) {
            Message obtainMessage = handler.obtainMessage(25);
            obtainMessage.arg1 = i;
            Bundle bundle = new Bundle();
            bundle.putSerializable(KEY_TEXTURE, this);
            bundle.putParcelable(KEY_SURFACE, surface);
            obtainMessage.setData(bundle);
            this.mRenderHandler.sendMessage(obtainMessage);
        }
        TextureRenderLog.d(TAG, "setExtraSurface end");
    }

    public void initExtraSurface(Surface surface) {
        TextureRenderLog.d(TAG, "initExtraSurface begin sf:" + this + ", surface:" + surface + ", mExtraSurfaceMap size:" + this.mExtraSurfaceMap.size());
        if (surface == null || this.mExtraSurfaceMap.containsKey(surface)) {
            return;
        }
        EGLSurface createEGLWindowSurface = createEGLWindowSurface(surface);
        this.mExtraSurfaceMap.put(surface, createEGLWindowSurface);
        TextureRenderLog.d(TAG, "initExtraSurface end sf:" + this + ", eglSurface:" + createEGLWindowSurface + ", mExtraSurfaceMap size:" + this.mExtraSurfaceMap.size());
    }

    public void releaseExtraSurface(Surface surface) {
        TextureRenderLog.d(TAG, "releaseExtraSurface begin sf:" + this + ", surface:" + surface + ", mExtraSurfaceMap size:" + this.mExtraSurfaceMap.size());
        EGLSurface eGLSurface = (EGLSurface) ZeusTransformUtils.preCheckCast(this.mExtraSurfaceMap.get(surface), EGLSurface.class, "com.byted.broadcast.lite");
        if (eGLSurface != null) {
            if (eGLSurface != EGL14.EGL_NO_SURFACE) {
                EGL14.eglDestroySurface(this.mEglDisplay, eGLSurface);
            }
            this.mExtraSurfaceMap.remove(surface);
        }
        TextureRenderLog.d(TAG, "releaseExtraSurface end sf:" + this + ", eglSurface:" + eGLSurface + ", mExtraSurfaceMap size:" + this.mExtraSurfaceMap.size());
    }

    public synchronized void releaseAllExtraSurface_l() {
        Handler handler = this.mRenderHandler;
        if (handler != null) {
            Message obtainMessage = handler.obtainMessage(25);
            obtainMessage.arg1 = 3;
            Bundle bundle = new Bundle();
            bundle.putSerializable(KEY_TEXTURE, this);
            obtainMessage.setData(bundle);
            this.mRenderHandler.sendMessage(obtainMessage);
        }
    }

    public void releaseAllExtraSurface() {
        Iterator<Map.Entry<Surface, EGLSurface>> it = this.mExtraSurfaceMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            if (entry.getValue() != EGL14.EGL_NO_SURFACE && entry.getValue() != null) {
                EGL14.eglDestroySurface(this.mEglDisplay, (EGLSurface) ZeusTransformUtils.preCheckCast(entry.getValue(), EGLSurface.class, "com.byted.broadcast.lite"));
                TextureRenderLog.d(TAG, "releaseAllExtraSurface sf:" + this + ", eglSurface:" + entry.getValue());
            }
            it.remove();
        }
    }

    public HashMap<Surface, EGLSurface> getExtraRealSurfaces() {
        return this.mExtraSurfaceMap;
    }

    public boolean handleSurfaceChange(boolean z, EGLSurface eGLSurface) {
        this.mLock.lock();
        Surface surface = this.mRenderSurface;
        Surface surface2 = this.mUpdateSurface;
        if (surface == surface2 && surface2 != null && surface2.toString().contains("SurfaceTexture")) {
            TextureRenderLog.d(TAG, "surface change the same surface hashcode");
            this.mLock.unlock();
            return false;
        }
        Surface surface3 = this.mRenderSurface;
        Surface surface4 = this.mUpdateSurface;
        boolean z2 = surface3 == surface4 && surface4 != null;
        this.mRenderSurface = surface4;
        this.mOnFrameAvailableListener.disable();
        MyOnFrameAvailableListener myOnFrameAvailableListener = new MyOnFrameAvailableListener();
        this.mOnFrameAvailableListener = myOnFrameAvailableListener;
        setOnFrameAvailableListener(myOnFrameAvailableListener);
        this.mLock.unlock();
        boolean createEGLWindowSurface = createEGLWindowSurface(z, z2, eGLSurface);
        if (!createEGLWindowSurface) {
            return createEGLWindowSurface;
        }
        this.mSerial++;
        TextureRenderLog.d(TAG, this + "update surface done serial = " + this.mSerial + "update time = " + this.mUpdateSurfaceTime);
        return this.mEglSurface != EGL14.EGL_NO_SURFACE;
    }

    public boolean createEGLWindowSurface(boolean z, boolean z2, EGLSurface eGLSurface) {
        if (this.mEglSurface != EGL14.EGL_NO_SURFACE) {
            TextureRenderLog.d(TAG, "destory previous surface = " + this.mEglSurface);
            if ((this.mRenderSurface == null && z) || z2) {
                TextureRenderLog.d(TAG, "make current to dummy surface due to non render surface, force:" + z2);
                EGL14.eglMakeCurrent(this.mEglDisplay, eGLSurface, eGLSurface, this.mEglContext);
            }
            EGL14.eglDestroySurface(this.mEglDisplay, this.mEglSurface);
            this.mEglSurface = EGL14.EGL_NO_SURFACE;
            this.mIsMakeCurrent = false;
            TextureRenderLog.d(TAG, "destory previous surface done = " + this.mEglSurface);
        }
        EGLSurface createEGLWindowSurface = createEGLWindowSurface(this.mRenderSurface);
        this.mEglSurface = createEGLWindowSurface;
        if (createEGLWindowSurface == EGL14.EGL_NO_SURFACE) {
            return false;
        }
        try {
            makeCurrent();
            this.mUpdateSurfaceTime = System.nanoTime();
            return true;
        } catch (Exception unused) {
            TextureRenderLog.d(TAG, "makeCurrent exception failed");
            return false;
        }
    }

    public EGLSurface createEGLWindowSurface(Surface surface) {
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        if (surface == null || !surface.isValid()) {
            return eGLSurface;
        }
        int[] iArr = {12344};
        try {
            TextureRenderLog.d(TAG, this + ",create window surface from " + surface);
            EGLSurface eglCreateWindowSurface = EGL14.eglCreateWindowSurface(this.mEglDisplay, this.mEglConfig, surface, iArr, 0);
            if (eglCreateWindowSurface != EGL14.EGL_NO_SURFACE) {
                return eglCreateWindowSurface;
            }
            notifyError(EGL14.eglGetError());
            TextureRenderLog.d(TAG, "create window surface failed" + GLUtils.getEGLErrorString(EGL14.eglGetError()));
            return eglCreateWindowSurface;
        } catch (Exception unused) {
            notifyError(5);
            TextureRenderLog.d(TAG, "createEGLWindowSurface exception failed");
            return EGL14.EGL_NO_SURFACE;
        }
    }

    @Override // com.ss.texturerender.TextureRenderer.OnTextureFocusLossListener
    public void onFocusLoss() {
        this.mIsMakeCurrent = false;
    }

    public synchronized VideoSurface getOffScreenSurface() {
        if (this.mIsRelease) {
            return null;
        }
        if (this.mOffScreenSurface == null) {
            this.mOffScreenSurface = new VideoSurface(this);
        }
        this.mIdleTimeStamp = -9223372036854775807L;
        return this.mOffScreenSurface;
    }

    public void setFrameRenderChecker(RenderCheckDispatcher renderCheckDispatcher) {
        VideoSurface videoSurface = this.mOffScreenSurface;
        if (videoSurface != null) {
            videoSurface.setFrameRenderChecker(renderCheckDispatcher);
        }
    }

    public void releaseOffScreenSurface(boolean z) {
        this.mOffScreenSurface = null;
        if (z) {
            this.mUpdateSurface = null;
            if (this.mEglSurface != EGL14.EGL_NO_SURFACE) {
                EGL14.eglDestroySurface(this.mEglDisplay, this.mEglSurface);
                this.mEglSurface = EGL14.EGL_NO_SURFACE;
                this.mIsMakeCurrent = false;
            }
            releaseAllExtraSurface();
        } else {
            updateSurface(null);
            releaseAllExtraSurface_l();
        }
        if ((this.mTexType & 4) > 0) {
            synchronized (this.mSyncMsg) {
                this.mSyncMsg.arg1 = Integer.MIN_VALUE;
                this.mSyncMsg.notify();
                TextureRenderLog.d(TAG, "releaseOffScreenSurface mSyncMsg.notify");
            }
        }
        this.mIdleTimeStamp = SystemClock.elapsedRealtime();
        this.mState = 3;
        CopyOnWriteArrayList<Bundle> copyOnWriteArrayList = this.mParamList;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
            this.mParamList = null;
        }
        if (this.mTexType == 1 && (this.mExtraRenderCropParamsBundle != null || this.mMainRenderCropParamsBundle != null)) {
            this.mExtraRenderCropParamsBundle = null;
            this.mMainRenderCropParamsBundle = null;
            Handler handler = this.mRenderHandler;
            if (handler != null) {
                try {
                    Message obtainMessage = handler.obtainMessage(40);
                    obtainMessage.obj = this;
                    this.mRenderHandler.sendMessageAtFrontOfQueue(obtainMessage);
                } catch (Exception unused) {
                }
            }
        }
        TextureRenderLog.d(TAG, this + "release offscreen surface done = " + this.mIdleTimeStamp);
    }

    public boolean isAlive() {
        TextureRenderLog.d(TAG, "is alive = " + this.mOffScreenSurface + ", eglsur = " + this.mEglSurface);
        return (this.mOffScreenSurface == null && this.mEglSurface == EGL14.EGL_NO_SURFACE) ? false : true;
    }

    public boolean couldForceRelease() {
        return SystemClock.elapsedRealtime() - this.mIdleTimeStamp > FORCE_EXIPRE_TIME_MS;
    }

    public int getConsumerWidth(EGLSurface eGLSurface) {
        if (eGLSurface == EGL14.EGL_NO_SURFACE) {
            return -1;
        }
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(this.mEglDisplay, eGLSurface, 12375, iArr, 0);
        return iArr[0];
    }

    public int getConsumerHeight(EGLSurface eGLSurface) {
        if (eGLSurface == EGL14.EGL_NO_SURFACE) {
            return -1;
        }
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(this.mEglDisplay, eGLSurface, 12374, iArr, 0);
        return iArr[0];
    }

    public int getViewportWidth() {
        int consumerWidth = getConsumerWidth(this.mEglSurface);
        if (this.mViewportWidth != consumerWidth) {
            this.mViewportWidth = consumerWidth;
        }
        return this.mViewportWidth;
    }

    public int getViewportHeight() {
        int consumerHeight = getConsumerHeight(this.mEglSurface);
        if (this.mViewportHeight != consumerHeight) {
            this.mViewportHeight = consumerHeight;
        }
        return this.mViewportHeight;
    }

    public boolean render() {
        if (!eglSwapBuffer(this.mEglSurface)) {
            return false;
        }
        notifyRenderFrame(this.mSerial);
        return true;
    }

    public boolean eglSwapBuffer(EGLSurface eGLSurface) {
        if (EGL14.eglSwapBuffers(this.mEglDisplay, eGLSurface)) {
            return true;
        }
        notifyError(EGL14.eglGetError());
        TextureRenderLog.d(TAG, this + "swap buffer failed:" + GLUtils.getEGLErrorString(EGL14.eglGetError()));
        return false;
    }

    public void notifyRenderFrame(int i) {
        if (i != this.mSerial) {
            return;
        }
        try {
            this.mOffScreenSurface.onTextureUpdate(i, getTimestamp());
        } catch (Exception unused) {
        }
    }

    public void notifyError(int i) {
        try {
            this.mOffScreenSurface.onTextureRenderError(i);
        } catch (Exception unused) {
        }
    }

    public int getUseSr() {
        return this.mSuperOpen;
    }

    public void updateTexDimension(int i, int i2) {
        TextureRenderLog.d(TAG, "update tex dimension : " + i + ", " + i2);
        this.mTexWidth = i;
        this.mTexHeight = i2;
    }

    public int getTexWidth() {
        return this.mTexWidth;
    }

    public int getTexHeight() {
        return this.mTexHeight;
    }

    public boolean supportProcessResolution(int i, int i2) {
        if (this.mIgnoreSRResCheck) {
            return true;
        }
        int i3 = 0;
        while (true) {
            int[] iArr = resWdithTab;
            if (i3 < iArr.length) {
                if (iArr[i3] == i && resHeightTab[i3] == i2) {
                    return true;
                }
                i3++;
            } else {
                TextureRenderLog.d(TAG, "sr not support resolution width:" + i + ",height：" + i2);
                return false;
            }
        }
    }

    public void ignoreSRResolutionCheck(boolean z) {
        this.mIgnoreSRResCheck = z;
        TextureRenderLog.d(TAG, "ignoreSRResolutionCheck:" + z);
    }

    public void preRender() {
        this.mIsPreRender = true;
    }

    public boolean isPreRender() {
        return this.mIsPreRender;
    }

    public Surface getRenderSurface() {
        return this.mRenderSurface;
    }

    public Surface getUpdateSurface() {
        return this.mUpdateSurface;
    }

    public EffectConfig getEffectConfig() {
        return this.mConfig;
    }

    public Bitmap saveFrame(Bundle bundle, VideoSurface.SaveFrameCallback saveFrameCallback) {
        VideoSurface.SaveFrameCallback saveFrameCallback2 = (VideoSurface.SaveFrameCallback) ZeusTransformUtils.wrapperContextForParams(saveFrameCallback, VideoSurface.SaveFrameCallback.class, "com.byted.broadcast.lite");
        Handler handler = this.mRenderHandler;
        if (handler == null) {
            return null;
        }
        if (saveFrameCallback2 != null) {
            synchronized (this.mSaveFrameBundle) {
                if (!this.mSaveFrameBundle.isEmpty()) {
                    this.mSaveFrameBundle.clear();
                }
                this.mSaveFrameBundle.putAll(bundle);
                this.mSaveFrameBundle.putSerializable(TextureRenderKeys.KEY_IS_CALLBACK, saveFrameCallback2);
            }
            if (this.mState != 1) {
                sendRenderMsg(1);
            }
            return null;
        }
        Message obtainMessage = handler.obtainMessage(14);
        this.mRenderMsgBundle.putSerializable(KEY_TEXTURE, this);
        obtainMessage.setData(this.mRenderMsgBundle);
        Message message = new Message();
        obtainMessage.obj = message;
        try {
            synchronized (message) {
                this.mRenderHandler.sendMessageAtFrontOfQueue(obtainMessage);
                message.wait(500L);
            }
            if (message.obj == null && this.mRenderHandler.hasMessages(14)) {
                TextureRenderLog.d(TAG, "render thread is busy");
            }
            TextureRenderLog.d(TAG, "save frame done = " + message.obj);
            return (Bitmap) ZeusTransformUtils.preCheckCast(message.obj, Bitmap.class, "com.byted.broadcast.lite");
        } catch (InterruptedException unused) {
            return null;
        }
    }

    public synchronized void updateVideoState(int i) {
        Handler handler = this.mRenderHandler;
        if (handler != null) {
            Message obtainMessage = handler.obtainMessage(26);
            obtainMessage.obj = this;
            obtainMessage.arg1 = i;
            this.mRenderHandler.sendMessageAtFrontOfQueue(obtainMessage);
        }
    }

    public void handleUpdateVideoState(int i) {
        this.mState = i;
        if (i == 1) {
            if (this.mStartPlayTimeNanos <= 0) {
                this.mStartPlayTimeNanos = System.nanoTime();
                TextureRenderLog.d(TAG, "TEXTURE_STATE_PLAYING mStartPlayTimeNanos:" + this.mStartPlayTimeNanos);
                return;
            }
            return;
        }
        if (i != 2) {
            if (i != 3) {
                return;
            }
            this.mDropCount = 0;
            TextureRenderLog.d(TAG, "TEXTURE_STATE_STOP");
            return;
        }
        TextureRenderLog.d(TAG, "TEXTURE_STATE_STOP mStartPlayTimeNanos:" + this.mStartPlayTimeNanos);
    }

    public boolean needDrop() {
        int i;
        long j = this.mStartPlayTimeNanos;
        if (j > 0 && j > getTimestamp() && (i = this.mDropCount) < 5) {
            this.mDropCount = i + 1;
            TextureRenderLog.d(TAG, KEY_TEXTURE + this + " previous play period,drop count:" + this.mDropCount);
            return true;
        }
        if (!this.mIsPaused) {
            return false;
        }
        TextureRenderLog.d(TAG, KEY_TEXTURE + this + " is paused");
        return true;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:21:0x0022. Please report as an issue. */
    public synchronized void setOption(int i, int i2) {
        if (i != 2) {
            if (i == 3) {
                TextureRenderLog.d(TAG, "set TEXTURE_OPTION_SET_OVERLAY_SYNC st:" + this);
                Message obtainMessage = this.mRenderHandler.obtainMessage(31);
                obtainMessage.obj = this;
                obtainMessage.arg1 = i2;
                obtainMessage.sendToTarget();
            } else if (i == 5) {
                this.mTexType = i2;
            } else if (i == 6) {
                this.mUsingEffect.put(5, Integer.valueOf(i2));
            } else if (i == 9) {
                this.mSyncUpdateSurface = i2;
            } else if (i == 15) {
                this.mUsingEffect.put(1, Integer.valueOf(i2));
            } else if (i == 16) {
                this.mConfig.setEffectOpen(1, i2);
            } else if (i == 25) {
                for (int i3 = 0; i3 < i2; i3++) {
                    sendRenderMsg(1);
                }
            } else if (i == 26) {
                this.mLayoutMode = i2;
            } else {
                switch (i) {
                    case 29:
                        this.mRotationType = i2;
                        break;
                    case 30:
                        this.mIsMirrorHorizontal = i2;
                        break;
                    case 31:
                        this.mIsMirrorVertical = i2;
                        break;
                    default:
                        Handler handler = this.mRenderHandler;
                        if (handler != null) {
                            Message obtainMessage2 = handler.obtainMessage(34);
                            obtainMessage2.obj = this;
                            obtainMessage2.arg1 = i;
                            obtainMessage2.arg2 = i2;
                            obtainMessage2.sendToTarget();
                            break;
                        } else {
                            return;
                        }
                }
            }
        }
        if (i2 != 1) {
            return;
        }
        Handler handler2 = this.mRenderHandler;
        if (handler2 == null) {
            return;
        }
        Message obtainMessage3 = handler2.obtainMessage(33);
        obtainMessage3.obj = this;
        this.mRenderHandler.sendMessageAtFrontOfQueue(obtainMessage3);
    }

    public synchronized void setOption(int i, float f2) {
        if (i == 4) {
            TextureRenderLog.d(TAG, "set TEXTURE_OPTION_SET_OVERLAY_RATIO ratio:" + f2);
            Message obtainMessage = this.mRenderHandler.obtainMessage(27);
            obtainMessage.obj = this;
            Bundle bundle = new Bundle();
            bundle.putFloat(TextureRenderKeys.OVERLAY_RATIO, f2);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        } else if (i == 27) {
            this.mLayoutRatio = f2;
        } else {
            switch (i) {
                case 11:
                case 12:
                case 13:
                    Handler handler = this.mRenderHandler;
                    if (handler != null) {
                        Message obtainMessage2 = handler.obtainMessage(35);
                        obtainMessage2.obj = this;
                        obtainMessage2.arg1 = i;
                        Bundle bundle2 = new Bundle();
                        bundle2.putFloat(TextureRenderKeys.KEY_IS_FLOAT_VALUE, f2);
                        obtainMessage2.setData(bundle2);
                        obtainMessage2.sendToTarget();
                        break;
                    } else {
                        return;
                    }
                default:
            }
        }
    }

    public void setOption(int i, int i2, int i3) {
        if (i == 19 && i2 >= 0) {
            this.mUsingEffect.put(Integer.valueOf(i2), Integer.valueOf(i3));
        }
    }

    public void resetFlag() {
        this.mUsingEffect.clear();
    }

    public int getIntOption(int i, int i2) {
        if (i != 6) {
            if (i == 10) {
                TextureRenderer textureRenderer = this.mTextureRenderer;
                return (textureRenderer == null || !textureRenderer.getEffectConfig().isOpenSR()) ? 0 : 1;
            }
            if (i == 23) {
                TextureRenderer textureRenderer2 = this.mTextureRenderer;
                return (textureRenderer2 == null || !textureRenderer2.getEffectConfig().getEffectOpen(i2)) ? 0 : 1;
            }
            if (i != 15) {
                if (i == 16) {
                    return this.mConfig.getEffectOpen(1) ? 1 : 0;
                }
                if (i == 18) {
                    TextureRenderer textureRenderer3 = this.mTextureRenderer;
                    return (textureRenderer3 == null || !textureRenderer3.getEffectConfig().isOpenSharpen()) ? 0 : 1;
                }
                if (i != 19) {
                    return -1;
                }
            }
        }
        if (i == 6) {
            i2 = 5;
        } else if (i == 15) {
            i2 = 1;
        }
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.mUsingEffect.get(Integer.valueOf(i2)), Integer.class, "com.byted.broadcast.lite");
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public void frameMetaCallback(long j, long j2, Map<Integer, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        TextureRenderLog.d(TAG, "frameMetaCallback this:" + this + " pts:" + j + " mRenderHandler:" + this.mRenderHandler);
        Handler handler = this.mRenderHandler;
        if (handler == null || (this.mTexType & 4) == 0) {
            return;
        }
        if (this.mOffScreenSurface == null) {
            TextureRenderLog.d(TAG, "mOffScreenSurface null,return this:" + this);
            return;
        }
        try {
            Message obtainMessage = handler.obtainMessage(32);
            Bundle bundle = new Bundle();
            bundle.putSerializable(TextureRenderKeys.OVERLAY_UPDATE_FRAME_TIME, new FrameTimeQueue.FrameTime(j, j2));
            bundle.putString(TextureRenderKeys.OVERLAY_MASTER_CLOCK, map2 != null ? (String) ZeusTransformUtils.preCheckCast(map2.get(46), String.class, "com.byted.broadcast.lite") : null);
            bundle.putLong(TextureRenderKeys.OVERLAY_MASTER_CLOCK_DIFF, SystemClock.elapsedRealtime());
            bundle.putSerializable(KEY_TEXTURE, this);
            obtainMessage.setData(bundle);
            obtainMessage.obj = this.mSyncMsg;
            synchronized (this.mSyncMsg) {
                obtainMessage.sendToTarget();
                try {
                    this.mSyncMsg.wait();
                    if (this.mSyncMsg.arg1 != Integer.MIN_VALUE && this.mSyncMsg.arg1 != j) {
                        this.mSyncMsg.wait();
                    }
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }
}
