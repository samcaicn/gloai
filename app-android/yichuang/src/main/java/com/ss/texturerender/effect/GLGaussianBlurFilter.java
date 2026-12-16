package com.ss.texturerender.effect;

import android.opengl.GLES20;
import android.os.Bundle;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.texturerender.TextureRenderLog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class GLGaussianBlurFilter extends GLDefaultFilter {
    private static final int BASE_RESOLUTION = 172800;
    private static final float DEFAULT_SIGMA = 2.0f;
    private static final String LOG_TAG = "TR_GLGaussianBlurFilter";
    private static final float MAX_SIGMA = 26.0f;
    private int mBlurRadius;
    private int mBlurRadiusLoc;
    private float mGaussianAlpha;
    private int mGaussianAlphaLoc;
    private float[] mGaussianWeights;
    private int mGaussianWeightsLoc;
    private boolean mIsGaussianWeightsSet;
    private float mScaleRatio;
    private float mSigma;
    private int mTexH;
    private int mTexW;
    private float mTexelHeightOffset;
    private int mTexelHeightOffsetLoc;
    private float mTexelWidthOffset;
    private int mTexelWidthOffsetLoc;
    private final String vertexDefaultShader;

    public GLGaussianBlurFilter() {
        super(10);
        this.vertexDefaultShader = "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform float gaussianWeights[44];\nuniform int radius;\nuniform float texelWidthOffset;\nuniform float texelHeightOffset;\nuniform float gaussianAlpha;\nvoid main() {\n    vec4 sum = texture2D(sTexture, vTextureCoord) * gaussianWeights[0];\n    for (int i = 1; i <= radius; i++) {\n        vec2 stepOffset = vec2(texelWidthOffset * float(i), texelHeightOffset * float(i));\n        sum += texture2D(sTexture, vTextureCoord + stepOffset) * gaussianWeights[i];\n        sum += texture2D(sTexture, vTextureCoord - stepOffset) * gaussianWeights[i];\n    }\n    gl_FragColor = vec4(sum.rgb, gaussianAlpha);\n}\n";
        this.mSigma = DEFAULT_SIGMA;
        this.mIsGaussianWeightsSet = false;
        this.mGaussianWeightsLoc = -1;
        this.mTexelWidthOffsetLoc = -1;
        this.mTexelHeightOffsetLoc = -1;
        this.mBlurRadiusLoc = -1;
        this.mGaussianAlphaLoc = -1;
        this.mTexelWidthOffset = 0.0f;
        this.mTexelHeightOffset = 0.0f;
        this.mGaussianAlpha = 1.0f;
        this.mOrder = 6;
        TextureRenderLog.d(LOG_TAG, "new GLGaussianBlurFilter,this:" + this);
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        super.init(bundle);
        this.mGaussianWeightsLoc = GLES20.glGetUniformLocation(this.mProgram, "gaussianWeights");
        this.mTexelWidthOffsetLoc = GLES20.glGetUniformLocation(this.mProgram, "texelWidthOffset");
        this.mTexelHeightOffsetLoc = GLES20.glGetUniformLocation(this.mProgram, "texelHeightOffset");
        this.mBlurRadiusLoc = GLES20.glGetUniformLocation(this.mProgram, "radius");
        this.mGaussianAlphaLoc = GLES20.glGetUniformLocation(this.mProgram, "gaussianAlpha");
        float f2 = bundle.getFloat(TextureRenderKeys.KEY_IS_STRENGTH_FLOAT, -1.0f);
        if (f2 > 1.0f) {
            updateGaussianWeights(f2);
        } else {
            updateGaussianWeights(DEFAULT_SIGMA);
        }
        this.mGaussianAlpha = bundle.getFloat(TextureRenderKeys.KEY_IS_ALPHA, 1.0f);
        TextureRenderLog.d(LOG_TAG, "GLGaussianBlurFilter init,this:" + this);
        return 0;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        if (this.mSigma == 1.0f) {
            return effectTexture;
        }
        if (this.mTexH != effectTexture.getHeight() || this.mTexW != effectTexture.getWidth()) {
            this.mTexW = effectTexture.getWidth();
            this.mTexH = effectTexture.getHeight();
            float sqrt = (float) Math.sqrt(((this.mTexW * 1.0f) * r0) / 172800.0f);
            this.mScaleRatio = sqrt;
            this.mScaleRatio = Math.max(sqrt, 1.0f);
            TextureRenderLog.d(LOG_TAG, "tex w:" + this.mTexW + ",h:" + this.mTexH + ",ratio:" + this.mScaleRatio);
        }
        this.mTexelWidthOffset = (1.0f / effectTexture.getWidth()) * this.mScaleRatio;
        this.mTexelHeightOffset = 0.0f;
        EffectTexture process = super.process(effectTexture, frameBuffer);
        this.mTexelWidthOffset = 0.0f;
        this.mTexelHeightOffset = (1.0f / effectTexture.getHeight()) * this.mScaleRatio;
        return super.process(process, frameBuffer);
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int onDrawFrameBefore() {
        if (!this.mIsGaussianWeightsSet) {
            GLES20.glUniform1fv(this.mGaussianWeightsLoc, this.mBlurRadius + 1, this.mGaussianWeights, 0);
            this.mIsGaussianWeightsSet = true;
        }
        GLES20.glUniform1i(this.mBlurRadiusLoc, this.mBlurRadius);
        GLES20.glUniform1f(this.mTexelWidthOffsetLoc, this.mTexelWidthOffset);
        GLES20.glUniform1f(this.mTexelHeightOffsetLoc, this.mTexelHeightOffset);
        GLES20.glUniform1f(this.mGaussianAlphaLoc, this.mGaussianAlpha);
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(770, 771);
        return 0;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int onDrawFrameAfter() {
        GLES20.glDisable(3042);
        return 0;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public void setOption(int i, float f2) {
        if (i == 20 && f2 != this.mSigma) {
            updateGaussianWeights(f2);
            TextureRenderLog.d(LOG_TAG, "set strength:" + this.mSigma + ",this:" + this);
        }
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public void setOption(Bundle bundle) {
        if (bundle == null || this.mEffectType != bundle.getInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE)) {
            return;
        }
        TextureRenderLog.d(LOG_TAG, "setOption:" + bundle.toString() + ",this:" + this);
        if (bundle.getInt(TextureRenderKeys.KEY_IS_ACTION) != 20) {
            return;
        }
        float f2 = bundle.getFloat(TextureRenderKeys.KEY_IS_FLOAT_VALUE, -1.0f);
        if (f2 == this.mSigma || f2 <= 0.0f) {
            return;
        }
        updateGaussianWeights(f2);
        TextureRenderLog.d(LOG_TAG, "set strength:" + this.mSigma + ",this:" + this);
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public String getStringOption(int i) {
        return i != 11001 ? super.getStringOption(i) : "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform float gaussianWeights[44];\nuniform int radius;\nuniform float texelWidthOffset;\nuniform float texelHeightOffset;\nuniform float gaussianAlpha;\nvoid main() {\n    vec4 sum = texture2D(sTexture, vTextureCoord) * gaussianWeights[0];\n    for (int i = 1; i <= radius; i++) {\n        vec2 stepOffset = vec2(texelWidthOffset * float(i), texelHeightOffset * float(i));\n        sum += texture2D(sTexture, vTextureCoord + stepOffset) * gaussianWeights[i];\n        sum += texture2D(sTexture, vTextureCoord - stepOffset) * gaussianWeights[i];\n    }\n    gl_FragColor = vec4(sum.rgb, gaussianAlpha);\n}\n";
    }

    private void updateGaussianWeights(float f2) {
        float max = Math.max(Math.min(f2, MAX_SIGMA), 1.0f);
        this.mSigma = max;
        this.mBlurRadius = (int) Math.floor(Math.sqrt(Math.pow(max, 2.0d) * (-2.0d) * Math.log(0.00390625f * Math.sqrt(Math.pow(this.mSigma, 2.0d) * 6.283185307179586d))));
        TextureRenderLog.d(LOG_TAG, "updateGaussianWeights sigma:" + this.mSigma + ",mBlurRadius:" + this.mBlurRadius);
        this.mGaussianWeights = new float[this.mBlurRadius + 1];
        for (int i = 0; i <= this.mBlurRadius; i++) {
            this.mGaussianWeights[i] = (float) getGaussianWeight(this.mSigma, i);
        }
        float f3 = this.mGaussianWeights[0];
        for (int i2 = 1; i2 <= this.mBlurRadius; i2++) {
            f3 += this.mGaussianWeights[i2] * DEFAULT_SIGMA;
        }
        for (int i3 = 0; i3 <= this.mBlurRadius; i3++) {
            float[] fArr = this.mGaussianWeights;
            fArr[i3] = fArr[i3] / f3;
        }
        this.mIsGaussianWeightsSet = false;
    }

    private double getGaussianWeight(float f2, int i) {
        double d2 = f2;
        return (1.0d / Math.sqrt(Math.pow(d2, 2.0d) * 6.283185307179586d)) * Math.exp((-Math.pow(i, 2.0d)) / (Math.pow(d2, 2.0d) * 2.0d));
    }
}
