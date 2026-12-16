package com.ss.texturerender;

import android.content.Context;
import android.os.Bundle;
import android.view.Surface;
import com.ss.texturerender.effect.EffectConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class TextureRenderManager {
    private static final String TAG = "TextureRenderManager";
    public static final int TEX_EXT = 2;
    public static final int TEX_LIVE = 1;
    public static final int TEX_OVERLAY = 4;
    public static final int TEX_VOD = 0;
    private static TextureRenderManager mManager;
    private Context mContext;
    private List<TextureRenderer> mRenderers = new ArrayList();
    private ReentrantLock mListLock = new ReentrantLock();
    private String mTextureError = null;

    private TextureRenderManager() {
    }

    public String getTextureError() {
        return this.mTextureError;
    }

    public static synchronized TextureRenderManager getManager() {
        TextureRenderManager textureRenderManager;
        synchronized (TextureRenderManager.class) {
            if (mManager == null) {
                mManager = new TextureRenderManager();
            }
            textureRenderManager = mManager;
        }
        return textureRenderManager;
    }

    public synchronized void release() {
        releaseRenderers();
        mManager = null;
    }

    private void releaseRenderers() {
        if (this.mRenderers.size() == 0) {
            return;
        }
        this.mListLock.lock();
        Iterator<TextureRenderer> it = this.mRenderers.iterator();
        while (it.hasNext()) {
            TextureRenderer textureRenderer = (TextureRenderer) ZeusTransformUtils.preCheckCast(it.next(), TextureRenderer.class, "com.byted.broadcast.lite");
            TextureRenderLog.d(TAG, "render = " + textureRenderer + ", call release");
            textureRenderer.release();
            it.remove();
            TextureRenderLog.d(TAG, "release : remove render =" + textureRenderer + "size = " + this.mRenderers.size());
        }
        this.mListLock.unlock();
    }

    public void releaseAllEffectNodes() {
        if (this.mRenderers.size() == 0) {
            return;
        }
        this.mListLock.lock();
        TextureRenderer textureRenderer = null;
        Iterator<TextureRenderer> it = this.mRenderers.iterator();
        Bundle bundle = new Bundle();
        bundle.putInt(TextureRenderKeys.KEY_IS_ACTION, 32);
        bundle.putInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE, 13);
        while (it.hasNext()) {
            textureRenderer = (TextureRenderer) ZeusTransformUtils.preCheckCast(it.next(), TextureRenderer.class, "com.byted.broadcast.lite");
            TextureRenderLog.d(TAG, "render = " + textureRenderer + ", call release nodes");
            textureRenderer.sendMessage(36, bundle);
        }
        TextureRenderLog.d(TAG, "releaseAllEffectNodes end," + textureRenderer + "size = " + this.mRenderers.size());
        this.mListLock.unlock();
    }

    private VideoSurface genRenderSurface(EffectConfig effectConfig, int i) {
        TextureRenderer createRender = RenderFactory.createRender(effectConfig, i);
        TextureRenderLog.d(TAG, "new TextureRenderer use:" + createRender);
        if (createRender.getState() != -1) {
            VideoSurface genOffscreenSurface = createRender.genOffscreenSurface();
            if (genOffscreenSurface == null) {
                this.mTextureError = createRender.getErrorReason();
                createRender.release();
                return null;
            }
            this.mListLock.lock();
            this.mRenderers.add(createRender);
            TextureRenderLog.d(TAG, "add render = " + createRender + ", effectconfig= " + effectConfig + ", texType =" + i + ",size = " + this.mRenderers.size());
            this.mListLock.unlock();
            return genOffscreenSurface;
        }
        this.mTextureError = createRender.getErrorReason();
        createRender.release();
        return null;
    }

    public synchronized VideoSurface genAvaiableSurface(EffectConfig effectConfig, int i) {
        if (this.mRenderers.size() == 0) {
            return genRenderSurface(effectConfig, i);
        }
        this.mListLock.lock();
        Iterator<TextureRenderer> it = this.mRenderers.iterator();
        VideoSurface videoSurface = null;
        while (it.hasNext()) {
            TextureRenderer textureRenderer = (TextureRenderer) ZeusTransformUtils.preCheckCast(it.next(), TextureRenderer.class, "com.byted.broadcast.lite");
            EffectConfig effectConfig2 = textureRenderer.getEffectConfig();
            if (!effectConfig2.isSubSet(effectConfig)) {
                TextureRenderLog.d(TAG, "render type is mis match = " + effectConfig2 + ", " + effectConfig);
            } else if (textureRenderer.texType() != i) {
                TextureRenderLog.d(TAG, "tex type is mis match = " + textureRenderer.texType() + ", " + i);
            } else if ((i & 4) == (textureRenderer.texType() & 4)) {
                TextureRenderLog.d(TAG, "TextureRenderer use:" + textureRenderer);
                videoSurface = textureRenderer.genOffscreenSurface();
                if (videoSurface == null && textureRenderer.getState() < 1) {
                    TextureRenderLog.d(TAG, "remove render =" + textureRenderer + " state = " + textureRenderer.getState());
                    textureRenderer.release();
                    it.remove();
                } else if (videoSurface != null) {
                    this.mListLock.unlock();
                    return videoSurface;
                }
            }
        }
        this.mListLock.unlock();
        if (videoSurface != null) {
            return null;
        }
        return genRenderSurface(effectConfig, i);
    }

    public synchronized VideoSurface genAvaiableSurface(boolean z, int i) {
        EffectConfig effectConfig;
        effectConfig = new EffectConfig();
        effectConfig.setOpenSR(z);
        return genAvaiableSurface(effectConfig, i);
    }

    public synchronized boolean isSRRenderAvaiable(int i) {
        boolean z = false;
        if (this.mRenderers.size() == 0) {
            return false;
        }
        this.mListLock.lock();
        Iterator<TextureRenderer> it = this.mRenderers.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            TextureRenderer textureRenderer = (TextureRenderer) ZeusTransformUtils.preCheckCast(it.next(), TextureRenderer.class, "com.byted.broadcast.lite");
            if (textureRenderer.getEffectConfig().isOpenSR() && textureRenderer.texType() == i && (textureRenderer.texType() & 4) == 0) {
                z = true;
                break;
            }
        }
        this.mListLock.unlock();
        return z;
    }

    public synchronized boolean isEffectAvailable(EffectConfig effectConfig, int i) {
        boolean z = false;
        if (this.mRenderers.size() == 0) {
            return false;
        }
        this.mListLock.lock();
        Iterator<TextureRenderer> it = this.mRenderers.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            TextureRenderer textureRenderer = (TextureRenderer) ZeusTransformUtils.preCheckCast(it.next(), TextureRenderer.class, "com.byted.broadcast.lite");
            if (textureRenderer.getEffectConfig().isSubSet(effectConfig) && textureRenderer.texType() == i && (textureRenderer.texType() & 4) == 0) {
                z = true;
                break;
            }
        }
        this.mListLock.unlock();
        return z;
    }

    public synchronized void asyncInitSR(int i, int i2, String str, String str2, String str3) {
        if (isSRRenderAvaiable(i)) {
            return;
        }
        VideoSurface genAvaiableSurface = genAvaiableSurface(true, i);
        if (genAvaiableSurface != null) {
            genAvaiableSurface.setSuperResolutionInitConfig(i2, str, str2, str3);
            genAvaiableSurface.release();
        }
    }

    public synchronized void asyncInitSR(int i, int i2, String str, String str2, String str3, int i3, int i4) {
        asyncInitSR(i, i2, str, str2, str3, i3, i4, null);
    }

    public synchronized void asyncInitSR(int i, int i2, String str, String str2, String str3, int i3, int i4, String str4) {
        if (isSRRenderAvaiable(i)) {
            return;
        }
        VideoSurface genAvaiableSurface = genAvaiableSurface(true, i);
        if (genAvaiableSurface != null) {
            genAvaiableSurface.setSuperResolutionInitConfig(i2, str, str2, str3, i3, i4, str4);
            genAvaiableSurface.release();
        }
    }

    private TextureRenderer getRenderer(EffectConfig effectConfig, int i) {
        TextureRenderer textureRenderer;
        TextureRenderer textureRenderer2;
        this.mListLock.lock();
        Iterator<TextureRenderer> it = this.mRenderers.iterator();
        while (true) {
            textureRenderer = null;
            if (!it.hasNext()) {
                textureRenderer2 = null;
                break;
            }
            textureRenderer2 = (TextureRenderer) ZeusTransformUtils.preCheckCast(it.next(), TextureRenderer.class, "com.byted.broadcast.lite");
            if (textureRenderer2.texType() == i) {
                if (textureRenderer2.getState() >= 1) {
                    break;
                }
                TextureRenderLog.d(TAG, "remove render =" + textureRenderer2 + " state = " + textureRenderer2.getState());
                textureRenderer2.release();
                it.remove();
            }
        }
        if (textureRenderer2 == null) {
            TextureRenderer createRender = RenderFactory.createRender(effectConfig, i);
            if (createRender.getState() != -1) {
                this.mRenderers.add(createRender);
                TextureRenderLog.d(TAG, "add render = " + createRender + ", effectconfig= " + effectConfig + ", texType =" + i + ",size = " + this.mRenderers.size());
                textureRenderer = createRender;
            } else {
                this.mTextureError = createRender.getErrorReason();
                createRender.release();
            }
        } else {
            textureRenderer = textureRenderer2;
        }
        this.mListLock.unlock();
        return textureRenderer;
    }

    public boolean clearSurface(Surface surface, boolean z) {
        if (surface == null) {
            TextureRenderLog.d(TAG, "invalid parameter");
            return false;
        }
        TextureRenderer renderer = getRenderer(new EffectConfig(), 2);
        if (renderer == null) {
            TextureRenderLog.d(TAG, "couldn't get a renderer return");
            return false;
        }
        return renderer.clearSurface(surface, z);
    }

    public void setContext(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 != null) {
            this.mContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        }
    }

    public Context getContext() {
        return this.mContext;
    }
}
