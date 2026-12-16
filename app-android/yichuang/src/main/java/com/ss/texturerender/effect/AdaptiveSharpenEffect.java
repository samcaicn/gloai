package com.ss.texturerender.effect;

import android.os.Bundle;
import android.os.SystemClock;
import com.ss.android.socialbase.downloader.constants.DownloadErrorCode;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.texturerender.TextureRenderLog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class AdaptiveSharpenEffect extends AbsEffect {
    private static final String LOG_TAG = "TR_AdaptiveSharpenEffect";
    private float mAmount;
    private int mDiffImgSmoothEnable;
    private float mEdgeWeightGamma;
    private boolean mInitSharpenError;
    private int mMaxHeight;
    private int mMaxWidth;
    private float mOverRatio;
    private int mPowerLevel;
    private int mProcessSuccess;
    private float[] mSTMatrix;
    private int mSceneMode;
    private AdaptiveSharpenWrapper mWrapper;

    public AdaptiveSharpenEffect() {
        super(1);
        this.mMaxWidth = 1920;
        this.mMaxHeight = DownloadErrorCode.ERROR_TTNET_NOT_MODIFIED;
        this.mPowerLevel = 0;
        this.mSceneMode = 0;
        this.mAmount = -1.0f;
        this.mOverRatio = -1.0f;
        this.mEdgeWeightGamma = -1.0f;
        this.mDiffImgSmoothEnable = -1;
        this.mProcessSuccess = Integer.MIN_VALUE;
        TextureRenderLog.d(LOG_TAG, "new AdaptiveSharpenEffect");
        this.mOrder = 10;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        super.init(bundle);
        int i = bundle.getInt(TextureRenderKeys.KEY_IS_TEXTURE_TYPE);
        if ((this.mPowerLevel != bundle.getInt(TextureRenderKeys.KEY_IS_POWER_LEVEL) || this.mInTextureTarget != i) && this.mWrapper != null) {
            TextureRenderLog.d(LOG_TAG, "release prev sharpen instance");
            this.mWrapper.ReleaseAdaptiveSharpen();
            this.mWrapper = null;
        }
        if (this.mWrapper == null) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.mInTextureTarget = i;
            if (this.mInTextureTarget == 36197 && this.mSTMatrix == null) {
                this.mSTMatrix = new float[16];
            }
            this.mMaxWidth = bundle.getInt(TextureRenderKeys.KEY_IS_MAX_WIDTH);
            this.mMaxHeight = bundle.getInt(TextureRenderKeys.KEY_IS_MAX_HEIGHT);
            this.mPowerLevel = bundle.getInt(TextureRenderKeys.KEY_IS_POWER_LEVEL);
            AdaptiveSharpenWrapper adaptiveSharpenWrapper = new AdaptiveSharpenWrapper();
            this.mWrapper = adaptiveSharpenWrapper;
            r6 = adaptiveSharpenWrapper.InitAdaptiveSharpen(this.mInTextureTarget == 36197, this.mMaxWidth, this.mMaxHeight, this.mPowerLevel) ? 0 : -1;
            TextureRenderLog.d(LOG_TAG, "init sharpen, ret:" + r6 + ",cost:" + (SystemClock.elapsedRealtime() - elapsedRealtime));
        }
        if (r6 != 0) {
            this.mInitSharpenError = true;
            this.mWrapper.ReleaseAdaptiveSharpen();
            this.mWrapper = null;
            TextureRenderLog.d(LOG_TAG, "init sharpen fail, release");
        }
        TextureRenderLog.d(LOG_TAG, "sharpen init,ret:" + r6);
        return r6;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public void setOption(int i, int i2) {
        if (i == 14) {
            this.mDiffImgSmoothEnable = i2;
            TextureRenderLog.d(LOG_TAG, "set DiffImgSmoothEnable:" + i2);
            return;
        }
        if (i == 17) {
            this.mSceneMode = i2;
            TextureRenderLog.d(LOG_TAG, "set SceneMode:" + i2);
            return;
        }
        super.setOption(i, i2);
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public void setOption(int i, float f2) {
        switch (i) {
            case 11:
                this.mAmount = f2;
                break;
            case 12:
                this.mOverRatio = f2;
                break;
            case 13:
                this.mEdgeWeightGamma = f2;
                break;
            default:
                super.setOption(i, f2);
                break;
        }
        TextureRenderLog.d(LOG_TAG, "setOption float, key:" + i + ",value:" + f2);
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public int getIntOption(int i) {
        switch (i) {
            case 10001:
                return this.mMaxWidth;
            case 10002:
                return this.mMaxHeight;
            case 10003:
                return this.mPowerLevel;
            case 10004:
                return this.mInTextureTarget;
            default:
                return super.getIntOption(i);
        }
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        int i;
        int AdaptiveSharpenProcess;
        if (this.mSurfaceTexture == null) {
            return effectTexture;
        }
        if (this.mWrapper == null) {
            if (this.mInitSharpenError) {
                this.mSurfaceTexture.notifyError(3);
                this.mInitSharpenError = false;
            }
            TextureRenderLog.d(LOG_TAG, "sharpen empty");
            this.mSurfaceTexture.setOption(15, 0);
            return effectTexture;
        }
        if (this.mSurfaceTexture.getIntOption(16, -1) == 1) {
            int width = effectTexture.getWidth();
            int height = effectTexture.getHeight();
            if (this.mInTextureTarget == 36197) {
                this.mSurfaceTexture.getTransformMatrix(this.mSTMatrix);
                i = height;
                AdaptiveSharpenProcess = this.mWrapper.AdaptiveSharpenOesProcess(effectTexture.getTexID(), width, height, this.mSTMatrix, true, this.mSceneMode, this.mAmount, this.mOverRatio, this.mEdgeWeightGamma, this.mDiffImgSmoothEnable);
            } else {
                i = height;
                AdaptiveSharpenProcess = this.mWrapper.AdaptiveSharpenProcess(effectTexture.getTexID(), width, i, true, this.mSceneMode, this.mAmount, this.mOverRatio, this.mEdgeWeightGamma, this.mDiffImgSmoothEnable);
            }
            if (AdaptiveSharpenProcess != 0) {
                if (this.mProcessSuccess != -1) {
                    TextureRenderLog.d(LOG_TAG, "process error,ret:" + AdaptiveSharpenProcess + ",width:" + width + ",height:" + i);
                    this.mProcessSuccess = -1;
                }
                this.mSurfaceTexture.notifyError(4);
            } else {
                int i2 = i;
                int GetAdaptiveSharpenOutput = this.mWrapper.GetAdaptiveSharpenOutput();
                if (this.mProcessSuccess != 0) {
                    TextureRenderLog.d(LOG_TAG, "process success,texid:" + GetAdaptiveSharpenOutput + ",width:" + width + ",height:" + i2);
                    this.mProcessSuccess = 0;
                }
                this.mSurfaceTexture.setOption(15, 1);
                effectTexture.giveBack();
                return new EffectTexture(null, GetAdaptiveSharpenOutput, width, i2, 3553);
            }
        }
        this.mSurfaceTexture.setOption(15, 0);
        return effectTexture;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public AbsEffect release() {
        AdaptiveSharpenWrapper adaptiveSharpenWrapper = this.mWrapper;
        if (adaptiveSharpenWrapper != null) {
            adaptiveSharpenWrapper.ReleaseAdaptiveSharpen();
            this.mWrapper = null;
            TextureRenderLog.d(LOG_TAG, "sharpen released");
        }
        return super.release();
    }
}
