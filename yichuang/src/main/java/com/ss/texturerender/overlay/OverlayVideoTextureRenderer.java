package com.ss.texturerender.overlay;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Surface;
import com.ss.texturerender.ITexture;
import com.ss.texturerender.TexGLUtils;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.TextureRenderManager;
import com.ss.texturerender.TextureRenderer;
import com.ss.texturerender.VideoSurfaceTexture;
import com.ss.texturerender.VsyncHelper;
import com.ss.texturerender.effect.AbsEffect;
import com.ss.texturerender.effect.EffectConfig;
import com.ss.texturerender.effect.EffectTexture;
import com.ss.texturerender.effect.FrameBuffer;
import com.ss.texturerender.effect.GLDefaultFilter;
import com.ss.texturerender.effect.GLOesTo2DFilter;
import com.ss.texturerender.overlay.FrameTimeQueue;
import com.ss.ttm.player.C;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Vector;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class OverlayVideoTextureRenderer extends TextureRenderer {
    private static int ALL_VIDEO_STREAM_NUM = 2;
    private static int DROP_NUM_THRESHOLD = 3;
    private static int DROP_THRESHOLD_MS = 500;
    private static final String LOG_TAG = "OverlayVideoTextureRenderer";
    private int mAvailCount;
    private NormalClock mClock;
    private Surface mCurrentSurface;
    private GLDefaultFilter mDefaultDrawer;
    private EGLSurface mEglSurface;
    private FrameBuffer mFBO;
    private int mFBOTexH;
    private int mFBOTexW;
    private boolean mIsMakeCurrent;
    private boolean mIsOverlayRatioChanged;
    private boolean mIsVsyncWorking;
    private FrameTimeQueue mMainFrameTimeQueue;
    private VideoSurfaceTexture mMainSurfaceTexture;
    private ITexture mMainTex;
    private float[] mMainTexVerticesData;
    private int mMainVideoFastDropNum;
    private boolean mNeedSync;
    private GLOesTo2DFilter mOESDrawer;
    private float mOverlayRatio;
    private Vector<SurfaceTextureStatus> mReadySurfaceTextureVector;
    private FrameTimeQueue mSubFrameTimeQueue;
    private ITexture mSubTex;
    private float[] mSubTexVerticesData;
    private int mSubVideoFastDropNum;
    private HashMap<VideoSurfaceTexture, Message> mTextureNotifyMap;
    private long mTid;
    private long mUpdateSurfaceTime;
    private VsyncHelper.VsyncCallback mVsyncCallback;
    private VsyncHelper mVsyncHelper;

    @Override // com.ss.texturerender.TextureRenderer
    public void deinitEffectComponents() {
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void onInternalStateChanged(int i) {
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void updateDisplaySize(int i, int i2) {
    }

    public OverlayVideoTextureRenderer(EffectConfig effectConfig, int i) {
        super(effectConfig, i);
        this.mCurrentSurface = null;
        this.mEglSurface = EGL14.EGL_NO_SURFACE;
        this.mIsMakeCurrent = false;
        this.mAvailCount = 0;
        this.mIsVsyncWorking = false;
        this.mFBOTexH = 0;
        this.mFBOTexW = 0;
        this.mOverlayRatio = 0.5f;
        this.mIsOverlayRatioChanged = false;
        this.mNeedSync = false;
        this.mMainVideoFastDropNum = 0;
        this.mSubVideoFastDropNum = 0;
        this.mTextureNotifyMap = new HashMap<>();
        this.mReadySurfaceTextureVector = new Vector<>(2);
        this.mVsyncHelper = new VsyncHelper((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(TextureRenderManager.getManager().getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        this.mMainFrameTimeQueue = new FrameTimeQueue();
        this.mSubFrameTimeQueue = new FrameTimeQueue();
        this.mClock = new NormalClock();
        TextureRenderLog.d(LOG_TAG, LOG_TAG);
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void handleSetSurface(Message message) {
        Bundle data = message.getData();
        if (data == null) {
            throw new RuntimeException("OverlayVideoTextureRenderer update surface but missing bundle?");
        }
        VideoSurfaceTexture videoSurfaceTexture = (VideoSurfaceTexture) ZeusTransformUtils.preCheckCast(data.getSerializable(VideoSurfaceTexture.KEY_TEXTURE), VideoSurfaceTexture.class, "com.byted.broadcast.lite");
        if (videoSurfaceTexture == null) {
            throw new RuntimeException("OverlayVideoTextureRenderer update surface but missing texture");
        }
        Surface updateSurface = videoSurfaceTexture.getUpdateSurface();
        Surface surface = this.mCurrentSurface;
        if (surface != null && surface == updateSurface && updateSurface != null && updateSurface.toString().contains("SurfaceTexture")) {
            TextureRenderLog.d(LOG_TAG, "set same surface, return");
            return;
        }
        if (updateSurface == null) {
            _dropAllFrames();
            if (this.mCurrentSurface == null) {
                TextureRenderLog.d(LOG_TAG, "reset null surface, return");
                return;
            }
        }
        if (this.mEglSurface != EGL14.EGL_NO_SURFACE) {
            TextureRenderLog.d(LOG_TAG, "destory previous surface = " + this.mEglSurface);
            if (updateSurface == null) {
                TextureRenderLog.d(LOG_TAG, "make current to dummy surface due to non render surface");
                EGL14.eglMakeCurrent(this.mEglDisplay, this.mEglDummySurface, this.mEglDummySurface, this.mEglContext);
            }
            boolean eglDestroySurface = EGL14.eglDestroySurface(this.mEglDisplay, this.mEglSurface);
            this.mEglSurface = EGL14.EGL_NO_SURFACE;
            this.mIsMakeCurrent = false;
            TextureRenderLog.d(LOG_TAG, "destory previous surface done = " + this.mEglSurface + " ret:" + eglDestroySurface);
        }
        if (updateSurface != null && updateSurface.isValid()) {
            int[] iArr = {12344};
            try {
                TextureRenderLog.d(LOG_TAG, this + ",create window surface from " + updateSurface);
                EGLSurface eglCreateWindowSurface = EGL14.eglCreateWindowSurface(this.mEglDisplay, this.mEglConfig, updateSurface, iArr, 0);
                this.mEglSurface = eglCreateWindowSurface;
                if (eglCreateWindowSurface == EGL14.EGL_NO_SURFACE) {
                    TextureRenderLog.d(LOG_TAG, "create window surface failed" + GLUtils.getEGLErrorString(EGL14.eglGetError()));
                    return;
                }
                _makeCurrent();
                int length = GLDefaultFilter.mTextureVerticesData.length;
                this.mMainTexVerticesData = new float[length];
                System.arraycopy(GLDefaultFilter.mTextureVerticesData, 0, this.mMainTexVerticesData, 0, length);
                this.mSubTexVerticesData = new float[length];
                System.arraycopy(GLDefaultFilter.mTextureVerticesData, 0, this.mSubTexVerticesData, 0, length);
            } catch (Exception unused) {
                TextureRenderLog.d(LOG_TAG, "create current exception failed");
                return;
            }
        }
        this.mUpdateSurfaceTime = System.nanoTime();
        this.mCurrentSurface = updateSurface;
        Object obj = message.obj;
        if (obj != null) {
            synchronized (obj) {
                obj.notify();
            }
        }
        TextureRenderLog.d(LOG_TAG, "set surface done, mEglSurface=" + this.mEglSurface + " render:" + this);
    }

    private void _dropAllFrames() {
        Iterator<SurfaceTextureStatus> it = this.mReadySurfaceTextureVector.iterator();
        while (it.hasNext()) {
            SurfaceTextureStatus surfaceTextureStatus = (SurfaceTextureStatus) ZeusTransformUtils.preCheckCast(it.next(), SurfaceTextureStatus.class, "com.byted.broadcast.lite");
            TextureRenderLog.d(LOG_TAG, "_dropAllFrames isMain:" + isMainSurface(surfaceTextureStatus.surfaceTexture));
            _updateTexImage(surfaceTextureStatus.surfaceTexture);
            notify(surfaceTextureStatus.surfaceTexture);
            it.remove();
        }
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void handleFrameAvailable(Message message) {
        FrameTimeQueue.FrameTime poll;
        VideoSurfaceTexture videoSurfaceTexture = (VideoSurfaceTexture) ZeusTransformUtils.preCheckCast(message.obj, VideoSurfaceTexture.class, "com.byted.broadcast.lite");
        if (isMainSurface(videoSurfaceTexture)) {
            poll = this.mMainFrameTimeQueue.poll(videoSurfaceTexture.getTimestamp());
        } else {
            poll = this.mSubFrameTimeQueue.poll(videoSurfaceTexture.getTimestamp());
        }
        long masterTimeStamp = poll != null ? poll.pts - getMasterTimeStamp() : -1L;
        StringBuilder sb = new StringBuilder();
        sb.append("handleFrameAvailable,st = ");
        sb.append(videoSurfaceTexture);
        sb.append(" isMainSurface:");
        sb.append(isMainSurface(videoSurfaceTexture));
        sb.append(" pts:");
        sb.append(poll != null ? poll.pts : -1L);
        sb.append(" master:");
        sb.append(getMasterTimeStamp());
        sb.append(" diff:");
        sb.append(masterTimeStamp);
        TextureRenderLog.d(LOG_TAG, sb.toString());
        if (masterTimeStamp < 0) {
            _updateTexImage(videoSurfaceTexture);
            notify(videoSurfaceTexture);
        } else {
            if (!this.mIsVsyncWorking) {
                this.mVsyncHelper.addObserver(this.mVsyncCallback);
                this.mIsVsyncWorking = true;
            }
            this.mReadySurfaceTextureVector.add(new SurfaceTextureStatus(videoSurfaceTexture, poll));
        }
    }

    private void _initFBOComponents() {
        if (this.mFBO == null) {
            this.mFBO = new FrameBuffer();
        }
        if (this.mSubTex == null) {
            this.mSubTex = this.mTextureFactory.createTexture(3553);
        }
        if (this.mMainTex == null) {
            this.mMainTex = this.mTextureFactory.createTexture(3553);
        }
        int consumerWidth = getConsumerWidth();
        int consumerHeight = getConsumerHeight();
        if (consumerWidth <= 0 || consumerHeight <= 0) {
            return;
        }
        if (this.mFBOTexW == consumerWidth && this.mFBOTexH == consumerHeight) {
            return;
        }
        TextureRenderLog.d(LOG_TAG, "_initFBOComponents surface H:" + consumerHeight + " W:" + consumerWidth + " mFBOTexH:" + this.mFBOTexH + " mFBOTexW:" + this.mFBOTexW);
        GLES20.glBindTexture(3553, this.mSubTex.lock());
        GLES20.glTexImage2D(3553, 0, 6408, consumerWidth, consumerHeight, 0, 6408, 5121, null);
        this.mSubTex.unlock();
        TexGLUtils.checkGLError("createTexture sub");
        GLES20.glBindTexture(3553, this.mMainTex.lock());
        GLES20.glTexImage2D(3553, 0, 6408, consumerWidth, consumerHeight, 0, 6408, 5121, null);
        this.mMainTex.unlock();
        TexGLUtils.checkGLError("createTexture main");
        this.mFBOTexH = consumerHeight;
        this.mFBOTexW = consumerWidth;
    }

    private boolean _makeCurrent() {
        if (this.mEglSurface == EGL14.EGL_NO_SURFACE) {
            TextureRenderLog.d(LOG_TAG, "no surface for make current");
            return false;
        }
        TextureRenderLog.d(LOG_TAG, this + " make current again");
        GLES20.glFinish();
        EGLDisplay eGLDisplay = this.mEglDisplay;
        EGLSurface eGLSurface = this.mEglSurface;
        if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.mEglContext)) {
            TextureRenderLog.d(LOG_TAG, "make current failed = " + this.mEglSurface);
            return false;
        }
        TextureRenderLog.d(LOG_TAG, this + "make current done");
        this.mIsMakeCurrent = true;
        return true;
    }

    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    private boolean _draw() {
        ITexture iTexture;
        _initFBOComponents();
        Iterator<SurfaceTextureStatus> it = this.mReadySurfaceTextureVector.iterator();
        var r2 = 0;
        int i = 0;
        while (it.hasNext()) {
            SurfaceTextureStatus surfaceTextureStatus = (SurfaceTextureStatus) ZeusTransformUtils.preCheckCast(it.next(), SurfaceTextureStatus.class, "com.byted.broadcast.lite");
            if (surfaceTextureStatus.status == SurfaceTextureStatus.NEED_DRAW) {
                i++;
            } else if (surfaceTextureStatus.status == SurfaceTextureStatus.NEED_DROP) {
                TextureRenderLog.d(LOG_TAG, "_draw drop isMainSurface:" + isMainSurface(surfaceTextureStatus.surfaceTexture));
                _updateTexImage(surfaceTextureStatus.surfaceTexture);
                notify(surfaceTextureStatus.surfaceTexture);
                it.remove();
            }
        }
        boolean z = this.mNeedSync;
        boolean z2 = (z && i >= ALL_VIDEO_STREAM_NUM) || (!z && i > 0);
        int consumerWidth = getConsumerWidth();
        int consumerHeight = getConsumerHeight();
        Iterator<SurfaceTextureStatus> it2 = this.mReadySurfaceTextureVector.iterator();
        while (it2.hasNext()) {
            SurfaceTextureStatus surfaceTextureStatus2 = (SurfaceTextureStatus) ZeusTransformUtils.preCheckCast(it2.next(), SurfaceTextureStatus.class, "com.byted.broadcast.lite");
            if (surfaceTextureStatus2.status == SurfaceTextureStatus.NEED_DRAW) {
                if (isMainSurface(surfaceTextureStatus2.surfaceTexture)) {
                    this.mMainVideoFastDropNum = r2;
                } else {
                    this.mSubVideoFastDropNum = r2;
                }
                _updateTexImage(surfaceTextureStatus2.surfaceTexture);
                if (!z2 || surfaceTextureStatus2.surfaceTexture.needDrop()) {
                    notify(surfaceTextureStatus2.surfaceTexture);
                    it2.remove();
                } else {
                    this.mNeedSync = r2;
                    ITexture texId = surfaceTextureStatus2.surfaceTexture.getTexId();
                    int lock = texId.lock();
                    GLOesTo2DFilter gLOesTo2DFilter = this.mOESDrawer;
                    if (isMainSurface(surfaceTextureStatus2.surfaceTexture)) {
                        iTexture = this.mMainTex;
                    } else {
                        iTexture = this.mSubTex;
                    }
                    this.mFBO.bindTexture2D(iTexture.lock());
                    gLOesTo2DFilter.setSurfaceTexture(surfaceTextureStatus2.surfaceTexture);
                    gLOesTo2DFilter.setOption(AbsEffect.OPTION_EFFECT_FLOATARRAY_TEXTURE_VERTICES, GLDefaultFilter.mTextureVerticesData);
                    gLOesTo2DFilter.setOption(10006, consumerWidth);
                    gLOesTo2DFilter.setOption(10007, consumerHeight);
                    gLOesTo2DFilter.setOption(AbsEffect.OPTION_EFFECT_INT_NEED_CLEAR_BEFORE_DRAW, 1);
                    gLOesTo2DFilter.process(new EffectTexture(null, lock, -1, -1, 36197), null);
                    iTexture.unlock();
                    texId.unlock();
                    notify(surfaceTextureStatus2.surfaceTexture);
                    surfaceTextureStatus2.surfaceTexture.notifyRenderFrame(surfaceTextureStatus2.surfaceTexture.getSerial());
                    it2.remove();
                }
            }
            r2 = 0;
        }
        boolean z3 = z2 || this.mIsOverlayRatioChanged;
        TextureRenderLog.d(LOG_TAG, "_draw needDrawCount:" + i + " needDrawToFBO:" + z2 + " needDrawToScreen" + z3 + " mNeedSync:" + this.mNeedSync);
        if (z3) {
            GLES20.glBindFramebuffer(36160, 0);
            float[] fArr = this.mMainTexVerticesData;
            float f2 = this.mOverlayRatio;
            fArr[2] = f2;
            fArr[6] = f2;
            this.mDefaultDrawer.setOption(AbsEffect.OPTION_EFFECT_INT_VIEWPORT_X, 0);
            float f3 = consumerWidth;
            this.mDefaultDrawer.setOption(10006, (int) (this.mOverlayRatio * f3));
            this.mDefaultDrawer.setOption(10007, consumerHeight);
            this.mDefaultDrawer.setOption(AbsEffect.OPTION_EFFECT_FLOATARRAY_TEXTURE_VERTICES, this.mMainTexVerticesData);
            this.mDefaultDrawer.setOption(AbsEffect.OPTION_EFFECT_INT_NEED_CLEAR_BEFORE_DRAW, 1);
            this.mDefaultDrawer.process(new EffectTexture(null, this.mMainTex.lock(), -1, -1, 3553), null);
            this.mMainTex.unlock();
            float[] fArr2 = this.mSubTexVerticesData;
            float f4 = this.mOverlayRatio;
            fArr2[0] = f4;
            fArr2[4] = f4;
            this.mDefaultDrawer.setOption(AbsEffect.OPTION_EFFECT_INT_VIEWPORT_X, (int) (f4 * f3));
            this.mDefaultDrawer.setOption(10006, (int) (f3 * (1.0f - this.mOverlayRatio)));
            this.mDefaultDrawer.setOption(10007, getConsumerHeight());
            this.mDefaultDrawer.setOption(AbsEffect.OPTION_EFFECT_FLOATARRAY_TEXTURE_VERTICES, this.mSubTexVerticesData);
            this.mDefaultDrawer.setOption(AbsEffect.OPTION_EFFECT_INT_NEED_CLEAR_BEFORE_DRAW, 0);
            this.mDefaultDrawer.process(new EffectTexture(null, this.mSubTex.lock(), -1, -1, 3553), null);
            this.mSubTex.unlock();
            this.mIsOverlayRatioChanged = false;
        }
        return z3;
    }

    private int _render() {
        if (this.mEglSurface == EGL14.EGL_NO_SURFACE) {
            TextureRenderLog.d(LOG_TAG, "no surface to render");
            return -1;
        }
        if (EGL14.eglSwapBuffers(this.mEglDisplay, this.mEglSurface)) {
            return 0;
        }
        TextureRenderLog.d(LOG_TAG, this + "swap buffer failed");
        return -1;
    }

    public void updateMaster(long j) {
        this.mClock.updateClock(j);
    }

    public long getMasterTimeStamp() {
        return this.mClock.getClock();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class SurfaceTextureStatus {
        public static int NEED_DRAW = 1;
        public static int NEED_DROP = 3;
        public static int NEED_NOT_DRAW = 2;
        public FrameTimeQueue.FrameTime frameTime;
        public int status = NEED_DRAW;
        public VideoSurfaceTexture surfaceTexture;

        public SurfaceTextureStatus(VideoSurfaceTexture videoSurfaceTexture, FrameTimeQueue.FrameTime frameTime) {
            this.surfaceTexture = videoSurfaceTexture;
            this.frameTime = frameTime;
        }
    }

    private void _updateTexImage(VideoSurfaceTexture videoSurfaceTexture) {
        try {
            try {
                videoSurfaceTexture.lock();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            if (videoSurfaceTexture.isRelease()) {
                return;
            }
            videoSurfaceTexture.updateTexImage();
        } finally {
            videoSurfaceTexture.unlock();
        }
    }

    public long getSurfaceUpdateTime() {
        return this.mUpdateSurfaceTime;
    }

    public int getConsumerWidth() {
        if (this.mEglSurface == EGL14.EGL_NO_SURFACE) {
            return -1;
        }
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(this.mEglDisplay, this.mEglSurface, 12375, iArr, 0);
        return iArr[0];
    }

    public int getConsumerHeight() {
        if (this.mEglSurface == EGL14.EGL_NO_SURFACE) {
            return -1;
        }
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(this.mEglDisplay, this.mEglSurface, 12374, iArr, 0);
        return iArr[0];
    }

    public void handleSetOverlayRatio(Message message) {
        float f2 = message.getData().getFloat(TextureRenderKeys.OVERLAY_RATIO);
        TextureRenderLog.d(LOG_TAG, "SetOverlayRatio ratio:" + f2);
        if (f2 != this.mOverlayRatio) {
            this.mOverlayRatio = f2;
            this.mIsOverlayRatioChanged = true;
            if (this.mIsVsyncWorking) {
                return;
            }
            this.mVsyncHelper.addObserver(this.mVsyncCallback);
            this.mIsVsyncWorking = true;
        }
    }

    public void handleVsyncComing(Message message) {
        handleVsyncDraw();
    }

    private void handleVsyncDraw() {
        _avSyncByVsync();
        if (_draw()) {
            _render();
        }
        TextureRenderLog.d(LOG_TAG, "handleVsyncDraw end, ReadyVector size:" + this.mReadySurfaceTextureVector.size());
        if (this.mReadySurfaceTextureVector.isEmpty()) {
            this.mVsyncHelper.removeObserver(this.mVsyncCallback);
            this.mIsVsyncWorking = false;
        }
    }

    private void _avSyncByVsync() {
        int i;
        long masterTimeStamp = getMasterTimeStamp();
        Iterator<SurfaceTextureStatus> it = this.mReadySurfaceTextureVector.iterator();
        while (it.hasNext()) {
            SurfaceTextureStatus surfaceTextureStatus = (SurfaceTextureStatus) ZeusTransformUtils.preCheckCast(it.next(), SurfaceTextureStatus.class, "com.byted.broadcast.lite");
            long j = surfaceTextureStatus.frameTime.pts - masterTimeStamp;
            if (j > DROP_THRESHOLD_MS) {
                if (isMainSurface(surfaceTextureStatus.surfaceTexture)) {
                    i = this.mMainVideoFastDropNum + 1;
                    this.mMainVideoFastDropNum = i;
                } else {
                    i = this.mSubVideoFastDropNum + 1;
                    this.mSubVideoFastDropNum = i;
                }
                if (i <= DROP_NUM_THRESHOLD) {
                    surfaceTextureStatus.status = SurfaceTextureStatus.NEED_DROP;
                } else {
                    surfaceTextureStatus.status = SurfaceTextureStatus.NEED_NOT_DRAW;
                }
            } else {
                long j2 = C.MICROS_PER_SECOND * j;
                if (j2 < this.mVsyncHelper.getVsyncDurationNs() * (-2)) {
                    surfaceTextureStatus.status = SurfaceTextureStatus.NEED_DROP;
                } else if (j2 > this.mVsyncHelper.getVsyncDurationNs()) {
                    surfaceTextureStatus.status = SurfaceTextureStatus.NEED_NOT_DRAW;
                } else {
                    surfaceTextureStatus.status = SurfaceTextureStatus.NEED_DRAW;
                }
            }
            TextureRenderLog.d(LOG_TAG, "_avSyncByVsync pts:" + surfaceTextureStatus.frameTime.pts + " master:" + masterTimeStamp + " diff:" + j + " isMainSurface:" + isMainSurface(surfaceTextureStatus.surfaceTexture) + " status:" + surfaceTextureStatus.status);
        }
    }

    @Override // com.ss.texturerender.TextureRenderer
    public synchronized void release() {
        super.release();
        _dropAllFrames();
        this.mAvailCount = 0;
        this.mClock.stop();
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void initGLComponents() {
        if (this.mState == -1) {
            return;
        }
        try {
            GLOesTo2DFilter gLOesTo2DFilter = this.mOESDrawer;
            if (gLOesTo2DFilter != null) {
                gLOesTo2DFilter.release();
            }
            GLOesTo2DFilter gLOesTo2DFilter2 = new GLOesTo2DFilter();
            this.mOESDrawer = gLOesTo2DFilter2;
            gLOesTo2DFilter2.init(null);
            GLDefaultFilter gLDefaultFilter = this.mDefaultDrawer;
            if (gLDefaultFilter != null) {
                gLDefaultFilter.release();
            }
            GLDefaultFilter gLDefaultFilter2 = new GLDefaultFilter();
            this.mDefaultDrawer = gLDefaultFilter2;
            gLDefaultFilter2.init(null);
            this.mVsyncCallback = new VsyncHelper.VsyncCallback(this.mHandler);
        } catch (Exception e2) {
            notifyEGLError(0, e2.toString());
        }
        TextureRenderLog.d(LOG_TAG, "initGLComponents done render:" + this);
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void deinitGLComponents() {
        GLOesTo2DFilter gLOesTo2DFilter = this.mOESDrawer;
        if (gLOesTo2DFilter != null) {
            gLOesTo2DFilter.release();
            this.mOESDrawer = null;
        }
        GLDefaultFilter gLDefaultFilter = this.mDefaultDrawer;
        if (gLDefaultFilter != null) {
            gLDefaultFilter.release();
            this.mDefaultDrawer = null;
        }
        FrameBuffer frameBuffer = this.mFBO;
        if (frameBuffer != null) {
            frameBuffer.release();
            this.mFBO = null;
        }
        ITexture iTexture = this.mMainTex;
        if (iTexture != null) {
            iTexture.decRef();
            this.mMainTex = null;
        }
        ITexture iTexture2 = this.mSubTex;
        if (iTexture2 != null) {
            iTexture2.decRef();
            this.mSubTex = null;
        }
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void handleGLThreadMessage(Message message) {
        switch (message.what) {
            case 26:
                if (isMainSurface((VideoSurfaceTexture) ZeusTransformUtils.preCheckCast(message.obj, VideoSurfaceTexture.class, "com.byted.broadcast.lite"))) {
                    int i = message.arg1;
                    if (i == 1) {
                        this.mClock.start();
                        return;
                    }
                    if (i != 3) {
                        if (i != 4) {
                            return;
                        }
                        this.mClock.pause();
                        return;
                    } else {
                        TextureRenderLog.d(LOG_TAG, "TEXTURE_STATE_STOP");
                        this.mMainFrameTimeQueue.clear();
                        this.mSubFrameTimeQueue.clear();
                        this.mClock.stop();
                        return;
                    }
                }
                return;
            case 27:
                handleSetOverlayRatio(message);
                return;
            case 28:
                handleVsyncComing(message);
                return;
            case 29:
            case 30:
            default:
                return;
            case 31:
                this.mNeedSync = message.arg1 == 1;
                TextureRenderLog.d(LOG_TAG, "MSG_SET_OVERLAY_SYNC mNeedSync:" + this.mNeedSync);
                return;
            case 32:
                Bundle data = message.getData();
                VideoSurfaceTexture videoSurfaceTexture = (VideoSurfaceTexture) ZeusTransformUtils.preCheckCast(data.getSerializable(VideoSurfaceTexture.KEY_TEXTURE), VideoSurfaceTexture.class, "com.byted.broadcast.lite");
                FrameTimeQueue.FrameTime frameTime = (FrameTimeQueue.FrameTime) ZeusTransformUtils.preCheckCast(data.getSerializable(TextureRenderKeys.OVERLAY_UPDATE_FRAME_TIME), FrameTimeQueue.FrameTime.class, "com.byted.broadcast.lite");
                if (isMainSurface(videoSurfaceTexture)) {
                    String string = data.getString(TextureRenderKeys.OVERLAY_MASTER_CLOCK);
                    if (!TextUtils.isEmpty(string)) {
                        updateMaster(Long.parseLong(string.trim()) + (SystemClock.elapsedRealtime() - data.getLong(TextureRenderKeys.OVERLAY_MASTER_CLOCK_DIFF)));
                    }
                }
                boolean needNotify = needNotify(videoSurfaceTexture);
                if (needNotify) {
                    Message message2 = (Message) ZeusTransformUtils.preCheckCast(message.obj, Message.class, "com.byted.broadcast.lite");
                    synchronized (message2) {
                        message2.arg1 = (int) frameTime.pts;
                        message.obj.notify();
                    }
                }
                this.mTextureNotifyMap.put(videoSurfaceTexture, (Message) ZeusTransformUtils.preCheckCast(message.obj, Message.class, "com.byted.broadcast.lite"));
                if (isMainSurface(videoSurfaceTexture)) {
                    this.mMainFrameTimeQueue.add(frameTime);
                } else {
                    this.mSubFrameTimeQueue.add(frameTime);
                }
                TextureRenderLog.d(LOG_TAG, "MSG_UPDATE_FRAME_TIME needNotify:" + needNotify + " MainQueue:" + this.mMainFrameTimeQueue.getSize() + " SubQueue:" + this.mSubFrameTimeQueue.getSize());
                return;
            case 33:
                this.mMainSurfaceTexture = (VideoSurfaceTexture) ZeusTransformUtils.preCheckCast(message.obj, VideoSurfaceTexture.class, "com.byted.broadcast.lite");
                TextureRenderLog.d(LOG_TAG, "MSG_SET_MAIN_SURFACE st:" + this.mMainSurfaceTexture);
                return;
        }
    }

    private boolean isMainSurface(VideoSurfaceTexture videoSurfaceTexture) {
        return videoSurfaceTexture == this.mMainSurfaceTexture;
    }

    private boolean needNotify(VideoSurfaceTexture videoSurfaceTexture) {
        Iterator<SurfaceTextureStatus> it = this.mReadySurfaceTextureVector.iterator();
        while (it.hasNext()) {
            if (((SurfaceTextureStatus) ZeusTransformUtils.preCheckCast(it.next(), SurfaceTextureStatus.class, "com.byted.broadcast.lite")).surfaceTexture == videoSurfaceTexture) {
                return false;
            }
        }
        return isMainSurface(videoSurfaceTexture) ? this.mMainFrameTimeQueue.getSize() <= 0 : this.mSubFrameTimeQueue.getSize() <= 0;
    }

    private void notify(VideoSurfaceTexture videoSurfaceTexture) {
        Message message = (Message) ZeusTransformUtils.preCheckCast(this.mTextureNotifyMap.get(videoSurfaceTexture), Message.class, "com.byted.broadcast.lite");
        if (message != null) {
            synchronized (message) {
                TextureRenderLog.d(LOG_TAG, "notify st:" + videoSurfaceTexture + " MainQueue:" + this.mMainFrameTimeQueue.toString() + " SubQueue:" + this.mSubFrameTimeQueue.toString());
                message.arg1 = Integer.MIN_VALUE;
                message.notify();
            }
        }
    }
}
