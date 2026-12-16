package com.ss.texturerender;

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Bundle;
import android.os.Message;
import android.view.Surface;
import com.ss.texturerender.VideoSurface;
import com.ss.texturerender.effect.AbsEffect;
import com.ss.texturerender.effect.EffectConfig;
import com.ss.texturerender.effect.EffectFactory;
import com.ss.texturerender.effect.EffectTexture;
import com.ss.texturerender.effect.EffectTextureManager;
import com.ss.texturerender.effect.EmptyEffect;
import com.ss.texturerender.effect.FrameBuffer;
import com.ss.texturerender.effect.GLDefaultFilter;
import com.ss.texturerender.effect.GLOesTo2DFilter;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class VideoTextureRenderer extends TextureRenderer {
    private static VideoTextureRenderer mRenderInstance;
    private Queue<Integer> mErrorList;
    private FrameBuffer mFrameBuffer;
    private ByteBuffer mSaveFrameBuffer;
    private GLDefaultFilter mTex2dDrawer;
    private GLOesTo2DFilter mTexOesDrawer;
    private AbsEffect mTopEffect;

    @Override // com.ss.texturerender.TextureRenderer
    public void onInternalStateChanged(int i) {
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void updateDisplaySize(int i, int i2) {
    }

    int genQuadArrayBuffer() {
        int[] iArr = new int[1];
        GLES20.glGenBuffers(1, iArr, 0);
        if (iArr[0] == 0) {
            TextureRenderLog.d(LOG_TAG, "glGenBuffers bufferID: 0");
            return 0;
        }
        TextureRenderLog.d(LOG_TAG, "gen buffer id : " + iArr[0]);
        GLES20.glBindBuffer(34962, iArr[0]);
        GLES20.glBufferData(34962, this.sVertexData.length, this.mTriangleVertexBuffer, 35044);
        return iArr[0];
    }

    private void setupGraphics() {
        try {
            GLOesTo2DFilter gLOesTo2DFilter = this.mTexOesDrawer;
            if (gLOesTo2DFilter != null) {
                gLOesTo2DFilter.release();
            }
            GLOesTo2DFilter gLOesTo2DFilter2 = (GLOesTo2DFilter) ZeusTransformUtils.preCheckCast(EffectFactory.createEffect(3), GLOesTo2DFilter.class, "com.byted.broadcast.lite");
            this.mTexOesDrawer = gLOesTo2DFilter2;
            gLOesTo2DFilter2.init(null);
            this.mTexOesDrawer.setParentRender(this);
        } catch (Exception e2) {
            notifyEGLError(0, e2.toString());
        }
    }

    private void setup2DGraphics() {
        try {
            GLDefaultFilter gLDefaultFilter = this.mTex2dDrawer;
            if (gLDefaultFilter != null) {
                gLDefaultFilter.release();
            }
            GLDefaultFilter gLDefaultFilter2 = (GLDefaultFilter) ZeusTransformUtils.preCheckCast(EffectFactory.createEffect(7), GLDefaultFilter.class, "com.byted.broadcast.lite");
            this.mTex2dDrawer = gLDefaultFilter2;
            gLDefaultFilter2.init(null);
            this.mTex2dDrawer.setParentRender(this);
        } catch (Exception e2) {
            notifyEGLError(0, e2.toString());
        }
    }

    public VideoTextureRenderer(EffectConfig effectConfig, int i) {
        super(effectConfig, i);
        this.mTopEffect = new EmptyEffect();
        this.mErrorList = new LinkedList();
        this.mSaveFrameBuffer = null;
    }

    @Override // com.ss.texturerender.TextureRenderer
    public synchronized void release() {
        super.release();
        mRenderInstance = null;
    }

    public static synchronized VideoTextureRenderer getRenderer() {
        synchronized (VideoTextureRenderer.class) {
            if (mRenderInstance == null) {
                mRenderInstance = new VideoTextureRenderer(new EffectConfig(), 0);
            }
            VideoTextureRenderer videoTextureRenderer = mRenderInstance;
            if (videoTextureRenderer != null && videoTextureRenderer.mState == -1) {
                return null;
            }
            return mRenderInstance;
        }
    }

    private int getConsumerWidth(EGLSurface eGLSurface) {
        if (eGLSurface == EGL14.EGL_NO_SURFACE) {
            return -1;
        }
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(this.mEglDisplay, eGLSurface, 12375, iArr, 0);
        return iArr[0];
    }

    private int getConsumerHeight(EGLSurface eGLSurface) {
        if (eGLSurface == EGL14.EGL_NO_SURFACE) {
            return -1;
        }
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(this.mEglDisplay, eGLSurface, 12374, iArr, 0);
        return iArr[0];
    }

    private boolean draw(VideoSurfaceTexture videoSurfaceTexture, int i) {
        boolean z;
        try {
            if (videoSurfaceTexture == null) {
                TextureRenderLog.d(LOG_TAG, "surface texture is null not draw");
                return false;
            }
            try {
                videoSurfaceTexture.lock();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            if (videoSurfaceTexture.isRelease()) {
                TextureRenderLog.d(LOG_TAG, "surface texture is released not draw");
                return false;
            }
            videoSurfaceTexture.updateTexImage();
            while (!this.mErrorList.isEmpty()) {
                videoSurfaceTexture.notifyError(((Integer) ZeusTransformUtils.preCheckCast(this.mErrorList.poll(), Integer.class, "com.byted.broadcast.lite")).intValue());
            }
            if (videoSurfaceTexture.needDrop() || i == 0) {
                return false;
            }
            if (!videoSurfaceTexture.isMakeCurrent()) {
                if (videoSurfaceTexture.getRenderSurface() == null) {
                    TextureRenderLog.d(LOG_TAG, "texture : " + videoSurfaceTexture + " not set surface");
                    return false;
                }
                if (!this.mHandler.hasMessages(4)) {
                    TextureRenderLog.d(LOG_TAG, "texture : " + videoSurfaceTexture + ", retry create");
                    if (!videoSurfaceTexture.createEGLWindowSurface(false, false, EGL14.EGL_NO_SURFACE)) {
                        TextureRenderLog.d(LOG_TAG, "texture : " + videoSurfaceTexture + ", retry failed");
                        return false;
                    }
                }
            }
            CopyOnWriteArrayList<Bundle> paramList = videoSurfaceTexture.getParamList();
            if (paramList != null) {
                Iterator<Bundle> it = paramList.iterator();
                while (it.hasNext()) {
                    setEffect((Bundle) ZeusTransformUtils.preCheckCast(it.next(), Bundle.class, "com.byted.broadcast.lite"), videoSurfaceTexture);
                }
            }
            ITexture texId = videoSurfaceTexture.getTexId();
            int lock = texId.lock();
            ConcurrentHashMap<Integer, Integer> effectConfigMap = this.mEffectConfig.getEffectConfigMap();
            EffectConfig effectConfig = videoSurfaceTexture.getEffectConfig();
            Iterator<Map.Entry<Integer, Integer>> it2 = effectConfigMap.entrySet().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = false;
                    break;
                }
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
                if (((Integer) ZeusTransformUtils.preCheckCast(entry.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 1 && effectConfig.getEffectOpen(((Integer) ZeusTransformUtils.preCheckCast(entry.getKey(), Integer.class, "com.byted.broadcast.lite")).intValue())) {
                    z = true;
                    break;
                }
            }
            EffectTexture effectTexture = new EffectTexture(null, lock, videoSurfaceTexture.getTexWidth(), videoSurfaceTexture.getTexHeight(), 36197);
            if (z) {
                for (AbsEffect nextEffect = this.mTopEffect.getNextEffect(); nextEffect != null; nextEffect = nextEffect.getNextEffect()) {
                    int intOption = nextEffect.getIntOption(10005);
                    if (effectConfig.getEffectOpen(intOption)) {
                        if (effectTexture.getTexTarget() == 36197 && nextEffect.getIntOption(10004) == 3553) {
                            if (this.mTexType == 1) {
                                this.mTexOesDrawer.resetCropParams();
                            }
                            this.mTexOesDrawer.setSurfaceTexture(videoSurfaceTexture);
                            effectTexture = this.mTexOesDrawer.process(effectTexture, this.mFrameBuffer);
                        }
                        nextEffect.setSurfaceTexture(videoSurfaceTexture);
                        effectTexture = nextEffect.process(effectTexture, this.mFrameBuffer);
                    } else {
                        videoSurfaceTexture.setOption(19, intOption, 0);
                    }
                }
            } else {
                videoSurfaceTexture.resetFlag();
            }
            Iterator<Map.Entry<Surface, EGLSurface>> it3 = videoSurfaceTexture.getExtraRealSurfaces().entrySet().iterator();
            boolean z2 = false;
            while (it3.hasNext()) {
                EGLSurface eGLSurface = (EGLSurface) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it3.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), EGLSurface.class, "com.byted.broadcast.lite");
                videoSurfaceTexture.makeCurrent(eGLSurface);
                drawToSurface(effectTexture, videoSurfaceTexture, videoSurfaceTexture.getConsumerHeight(eGLSurface), videoSurfaceTexture.getConsumerWidth(eGLSurface), true);
                videoSurfaceTexture.eglSwapBuffer(eGLSurface);
                z2 = true;
            }
            if (videoSurfaceTexture.isCurrentObject(this.mDrawingObjectId)) {
                if (z2) {
                    videoSurfaceTexture.makeCurrent();
                }
            } else if (videoSurfaceTexture.isMakeCurrent()) {
                TextureRenderLog.d(LOG_TAG, "not active texture but already make current : " + videoSurfaceTexture);
                videoSurfaceTexture.makeCurrent();
                this.mDrawingObjectId = videoSurfaceTexture.getOjbectId();
                TextureRenderLog.d(LOG_TAG, "texture switch surface & playing " + this.mDrawingObjectId);
            } else {
                TextureRenderLog.d(LOG_TAG, "tex: " + videoSurfaceTexture + " not current object id " + this.mDrawingObjectId + ", " + videoSurfaceTexture.getOjbectId());
                texId.unlock();
                return false;
            }
            drawToSurface(effectTexture, videoSurfaceTexture, videoSurfaceTexture.getViewportHeight(), videoSurfaceTexture.getViewportWidth(), false);
            texId.unlock();
            return GLES20.glGetError() == 0;
        } finally {
            videoSurfaceTexture.unlock();
        }
    }

    private void drawToSurface(EffectTexture effectTexture, VideoSurfaceTexture videoSurfaceTexture, int i, int i2, boolean z) {
        AbsEffect absEffect;
        if (effectTexture.getTexTarget() == 3553) {
            absEffect = this.mTex2dDrawer;
        } else {
            absEffect = this.mTexOesDrawer;
        }
        if (absEffect == null) {
            return;
        }
        absEffect.setSurfaceTexture(videoSurfaceTexture);
        absEffect.setOption(26, videoSurfaceTexture.mLayoutMode);
        absEffect.setOption(27, videoSurfaceTexture.mLayoutRatio);
        absEffect.setOption(29, videoSurfaceTexture.mRotationType);
        absEffect.setOption(30, videoSurfaceTexture.mIsMirrorHorizontal);
        absEffect.setOption(31, videoSurfaceTexture.mIsMirrorVertical);
        absEffect.setOption(10006, i2);
        absEffect.setOption(10007, i);
        if (this.mTexType == 1) {
            absEffect.setOption(videoSurfaceTexture.getCropParamsBundle(z));
        }
        absEffect.process(effectTexture, null);
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void initGLComponents() {
        if (this.mState == -1) {
            return;
        }
        setupGraphics();
        if (this.mEffectConfig.isOpenSR()) {
            setup2DGraphics();
        }
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void deinitGLComponents() {
        TextureRenderLog.d(LOG_TAG, "delete program");
        GLOesTo2DFilter gLOesTo2DFilter = this.mTexOesDrawer;
        if (gLOesTo2DFilter != null) {
            gLOesTo2DFilter.release();
            this.mTexOesDrawer = null;
        }
        GLDefaultFilter gLDefaultFilter = this.mTex2dDrawer;
        if (gLDefaultFilter != null) {
            gLDefaultFilter.release();
            this.mTex2dDrawer = null;
        }
        FrameBuffer frameBuffer = this.mFrameBuffer;
        if (frameBuffer != null) {
            frameBuffer.release();
            this.mFrameBuffer = null;
        }
        if (this.mEffectTextureManager != null) {
            this.mEffectTextureManager.release();
            this.mEffectTextureManager = null;
        }
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void deinitEffectComponents() {
        for (AbsEffect release = this.mTopEffect.release(); release != null; release = release.release()) {
            this.mEffectConfig.setEffectOpen(release.getIntOption(10005), 0);
        }
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void handleGLThreadMessage(Message message) {
        int i = message.what;
        if (i != 12) {
            if (i == 40) {
                resetCropParams();
                return;
            }
            if (i == 25) {
                Bundle data = message.getData();
                Surface surface = (Surface) ZeusTransformUtils.preCheckCast(data.getParcelable(VideoSurfaceTexture.KEY_SURFACE), Surface.class, "com.byted.broadcast.lite");
                VideoSurfaceTexture videoSurfaceTexture = (VideoSurfaceTexture) ZeusTransformUtils.preCheckCast(data.getSerializable(VideoSurfaceTexture.KEY_TEXTURE), VideoSurfaceTexture.class, "com.byted.broadcast.lite");
                if (message.arg1 == 1) {
                    videoSurfaceTexture.initExtraSurface(surface);
                    return;
                } else if (message.arg1 == 2) {
                    videoSurfaceTexture.releaseExtraSurface(surface);
                    return;
                } else {
                    if (message.arg1 == 3) {
                        videoSurfaceTexture.releaseAllExtraSurface();
                        return;
                    }
                    return;
                }
            }
            if (i == 26) {
                VideoSurfaceTexture videoSurfaceTexture2 = (VideoSurfaceTexture) ZeusTransformUtils.preCheckCast(message.obj, VideoSurfaceTexture.class, "com.byted.broadcast.lite");
                if (videoSurfaceTexture2 != null) {
                    videoSurfaceTexture2.handleUpdateVideoState(message.arg1);
                    return;
                }
                return;
            }
            switch (i) {
                case 34:
                    _setValueToElement(message.arg1, message.arg2);
                    return;
                case TextureRenderKeys.TEXTURE_OPTION_SET_EXTRA_RENDER_CROP_PARAM /* 35 */:
                    Bundle data2 = message.getData();
                    if (data2 != null) {
                        _setValueToElement(message.arg1, data2.getFloat(TextureRenderKeys.KEY_IS_FLOAT_VALUE));
                        return;
                    }
                    return;
                case MediaPlayer.MEDIA_PLAYER_OPTION_IMAGE_LAYOUT /* 36 */:
                    break;
                default:
                    return;
            }
        }
        TextureRenderLog.d(LOG_TAG, "setEffect bundle:" + message.getData() + " surfacetexture:" + message.obj);
        setEffect(message.getData(), (VideoSurfaceTexture) ZeusTransformUtils.preCheckCast(message.obj, VideoSurfaceTexture.class, "com.byted.broadcast.lite"));
    }

    private void _setValueToElement(int i, int i2) {
        if (i == 8 || i == 14 || i == 17) {
            this.mTopEffect.setOption(i, i2);
        }
    }

    private void _setValueToElement(int i, float f2) {
        switch (i) {
            case 11:
            case 12:
            case 13:
                this.mTopEffect.setOption(i, f2);
                return;
            default:
                return;
        }
    }

    private void initFbo() {
        if (this.mFrameBuffer == null) {
            this.mFrameBuffer = new FrameBuffer();
        }
        if (this.mEffectTextureManager == null) {
            this.mEffectTextureManager = new EffectTextureManager();
        }
    }

    private void resetCropParams() {
        GLOesTo2DFilter gLOesTo2DFilter = this.mTexOesDrawer;
        if (gLOesTo2DFilter != null) {
            gLOesTo2DFilter.resetCropParams();
        }
        GLDefaultFilter gLDefaultFilter = this.mTex2dDrawer;
        if (gLDefaultFilter != null) {
            gLDefaultFilter.resetCropParams();
        }
    }

    private void setEffect(Bundle bundle, VideoSurfaceTexture videoSurfaceTexture) {
        if (bundle == null) {
            TextureRenderLog.d(LOG_TAG, "set effect but missing bundle?");
            return;
        }
        int i = bundle.getInt(TextureRenderKeys.KEY_IS_ACTION);
        if (i == 21) {
            initEffect(bundle, videoSurfaceTexture);
            return;
        }
        if (i == 32) {
            releaseEffect(bundle, videoSurfaceTexture);
            return;
        }
        AbsEffect effect = getEffect(bundle.getInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE));
        if (effect != null) {
            effect.setOption(bundle);
        }
    }

    private int initEffect(Bundle bundle, VideoSurfaceTexture videoSurfaceTexture) {
        AbsEffect effect;
        int init;
        int i = bundle.getInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE);
        if (i == 1 || i == 5) {
            effect = getEffect(i);
            if (effect == null) {
                effect = EffectFactory.createEffect(i);
            }
            if (this.mEffectConfigWant.hasFboEffect() || this.mEffectConfig.hasFboEffect()) {
                initFbo();
                bundle.putInt(TextureRenderKeys.KEY_IS_TEXTURE_TYPE, 3553);
            } else {
                bundle.putInt(TextureRenderKeys.KEY_IS_TEXTURE_TYPE, 36197);
            }
            init = effect.init(bundle);
            if (init < 0) {
                effect.release();
                effect = null;
                this.mErrorList.offer(Integer.valueOf(i == 5 ? 1 : 3));
            }
        } else {
            if (i == 11) {
                this.mTexOesDrawer.setOption(bundle);
                initFbo();
                if (reInitIfNeed(5, 3553) != 0) {
                    this.mErrorList.offer(1);
                }
                if (reInitIfNeed(1, 3553) != 0) {
                    this.mErrorList.offer(3);
                }
                this.mEffectConfig.setEffectOpen(i, 1);
                return 0;
            }
            effect = getEffect(i);
            if (effect == null) {
                effect = EffectFactory.createEffect(i);
            }
            if (effect == null) {
                return -1;
            }
            init = effect.init(bundle);
            effect.setParentRender(this);
        }
        if (effect != null) {
            this.mEffectConfig.setEffectOpen(i, 1);
            if (this.mTex2dDrawer == null) {
                setup2DGraphics();
            }
            if (bundle.containsKey(TextureRenderKeys.KEY_IS_EFFECT_ORDER)) {
                effect.setOption(AbsEffect.OPTION_EFFECT_INT_ORDER, bundle.getInt(TextureRenderKeys.KEY_IS_EFFECT_ORDER));
            }
            if (getEffect(i) == null) {
                this.mTopEffect.insertEffect(effect);
            }
            if (i != 1 && i != 5) {
                initFbo();
                if (reInitIfNeed(5, 3553) != 0) {
                    this.mErrorList.offer(1);
                }
                if (reInitIfNeed(1, 3553) != 0) {
                    this.mErrorList.offer(3);
                }
            }
            if (videoSurfaceTexture != null && bundle.containsKey(TextureRenderKeys.KEY_IS_USE_EFFECT)) {
                videoSurfaceTexture.getEffectConfig().setEffectOpen(i, bundle.getInt(TextureRenderKeys.KEY_IS_USE_EFFECT));
            }
        }
        TextureRenderLog.d(LOG_TAG, "initEffect render:" + this + ",chain:" + this.mTopEffect.toString());
        return init;
    }

    private void releaseEffect(Bundle bundle, VideoSurfaceTexture videoSurfaceTexture) {
        if (bundle == null) {
            TextureRenderLog.d(LOG_TAG, "releaseEffect bundle null");
            return;
        }
        int i = bundle.getInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE);
        if (i == 13) {
            if (videoSurfaceTexture != null) {
                for (AbsEffect nextEffect = this.mTopEffect.getNextEffect(); nextEffect != null; nextEffect = nextEffect.getNextEffect()) {
                    videoSurfaceTexture.setOption(19, nextEffect.getIntOption(10005), 0);
                }
            }
            deinitEffectComponents();
        } else {
            AbsEffect effect = getEffect(i);
            if (effect != null) {
                effect.release();
            }
            this.mEffectConfig.setEffectOpen(i, 0);
            if (videoSurfaceTexture != null) {
                videoSurfaceTexture.setOption(19, i, 0);
            }
        }
        TextureRenderLog.d(LOG_TAG, "releaseEffect render:" + this + " type:" + i + " chain:" + this.mTopEffect);
    }

    private AbsEffect getEffect(int i) {
        for (AbsEffect nextEffect = this.mTopEffect.getNextEffect(); nextEffect != null; nextEffect = nextEffect.getNextEffect()) {
            if (nextEffect.getIntOption(10005) == i) {
                return nextEffect;
            }
        }
        return null;
    }

    private int reInitIfNeed(int i, int i2) {
        AbsEffect effect = getEffect(i);
        if (effect == null || effect.getIntOption(10004) == i2) {
            return 0;
        }
        Bundle initBundle = effect.getInitBundle();
        if (initBundle != null) {
            initBundle.putInt(TextureRenderKeys.KEY_IS_TEXTURE_TYPE, i2);
        }
        int init = effect.init(initBundle);
        TextureRenderLog.d(LOG_TAG, "reInit, effectType:" + i + ",texTarget:" + TexGLUtils.texTargetToString(i2));
        if (init == 0) {
            return 0;
        }
        effect.release();
        return init;
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void handleSetSurface(Message message) {
        Bundle data = message.getData();
        if (data == null) {
            throw new RuntimeException("update surface but missing bundle?");
        }
        VideoSurfaceTexture videoSurfaceTexture = (VideoSurfaceTexture) ZeusTransformUtils.preCheckCast(data.getSerializable(VideoSurfaceTexture.KEY_TEXTURE), VideoSurfaceTexture.class, "com.byted.broadcast.lite");
        if (videoSurfaceTexture == null) {
            throw new RuntimeException("update surface but missing texture");
        }
        boolean z = true;
        if (this.mDrawingObjectId != 0 && !videoSurfaceTexture.isCurrentObject(this.mDrawingObjectId)) {
            z = false;
        }
        if (videoSurfaceTexture.handleSurfaceChange(z, this.mEglDummySurface)) {
            this.mDrawingObjectId = videoSurfaceTexture.getOjbectId();
            TextureRenderLog.d(LOG_TAG, "texture switch surface & playing " + this.mDrawingObjectId);
        }
        Object obj = message.obj;
        if (obj != null) {
            synchronized (obj) {
                obj.notify();
            }
        }
        TextureRenderLog.d(LOG_TAG, "set surface done");
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void handleFrameAvailable(Message message) {
        if (message == null) {
            return;
        }
        VideoSurfaceTexture videoSurfaceTexture = (VideoSurfaceTexture) ZeusTransformUtils.preCheckCast(message.obj, VideoSurfaceTexture.class, "com.byted.broadcast.lite");
        this.mCheckDispatcher.onSurfaceTextureCallbackCalled(videoSurfaceTexture);
        this.mCheckDispatcher.onFrameCome(videoSurfaceTexture);
        boolean draw = draw(videoSurfaceTexture, message.arg1);
        if (draw) {
            saveImage(message);
            draw = videoSurfaceTexture.render();
        }
        if (draw) {
            this.mCheckDispatcher.onDrawSucceed(videoSurfaceTexture);
        }
    }

    private void saveImage(Message message) {
        int i;
        int i2;
        int i3;
        int i4;
        ByteBuffer allocateDirect;
        VideoSurfaceTexture videoSurfaceTexture = (VideoSurfaceTexture) ZeusTransformUtils.preCheckCast(message.obj, VideoSurfaceTexture.class, "com.byted.broadcast.lite");
        Bundle data = message.getData();
        VideoSurface.SaveFrameCallback saveFrameCallback = (VideoSurface.SaveFrameCallback) ZeusTransformUtils.preCheckCast(data.getSerializable(TextureRenderKeys.KEY_IS_CALLBACK), VideoSurface.SaveFrameCallback.class, "com.byted.broadcast.lite");
        if (saveFrameCallback != null) {
            try {
                int viewportWidth = videoSurfaceTexture.getViewportWidth();
                int viewportHeight = videoSurfaceTexture.getViewportHeight();
                float f2 = data.getFloat("width", -1.0f);
                if (f2 > 0.0f) {
                    float f3 = viewportWidth;
                    i2 = Math.round(f2 * f3);
                    float f4 = viewportHeight;
                    int round = Math.round(data.getFloat("height") * f4);
                    int round2 = Math.round(data.getFloat(TextureRenderKeys.KEY_IS_X) * f3);
                    i4 = Math.round(data.getFloat(TextureRenderKeys.KEY_IS_Y) * f4);
                    i3 = round2;
                    i = round;
                } else {
                    i = viewportHeight;
                    i2 = viewportWidth;
                    i3 = 0;
                    i4 = 0;
                }
                TextureRenderLog.d(LOG_TAG, "async saveframe = " + i2 + ", " + i + " viewW:" + viewportWidth + " viewH:" + viewportHeight);
                int i5 = i2 * i * 4;
                if (data.getBoolean(TextureRenderKeys.KEY_IS_REUSE_BUFFER)) {
                    ByteBuffer byteBuffer = this.mSaveFrameBuffer;
                    if (byteBuffer == null || byteBuffer.capacity() < i5) {
                        this.mSaveFrameBuffer = ByteBuffer.allocateDirect(i5);
                    }
                    allocateDirect = this.mSaveFrameBuffer;
                } else {
                    allocateDirect = ByteBuffer.allocateDirect(i5);
                }
                allocateDirect.rewind();
                allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
                GLES20.glFinish();
                GLES20.glReadPixels(i3, i4, i2, i, 6408, 5121, allocateDirect);
                TexGLUtils.checkGLError("handleSaveFrame");
                allocateDirect.rewind();
                int i6 = i2 * 4;
                byte[] bArr = new byte[i6];
                for (int i7 = 0; i7 < i / 2; i7++) {
                    allocateDirect.get(bArr);
                    System.arraycopy(allocateDirect.array(), allocateDirect.limit() - allocateDirect.position(), allocateDirect.array(), allocateDirect.position() - i6, i6);
                    System.arraycopy(bArr, 0, allocateDirect.array(), allocateDirect.limit() - allocateDirect.position(), i6);
                }
                allocateDirect.rewind();
                saveFrameCallback.onFrame(allocateDirect, i2, i);
            } catch (Exception e2) {
                TextureRenderLog.d(LOG_TAG, "save frame failed " + e2.getMessage());
            }
        }
    }
}
