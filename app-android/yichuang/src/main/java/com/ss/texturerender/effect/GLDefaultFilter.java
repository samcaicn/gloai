package com.ss.texturerender.effect;

import android.opengl.GLES20;
import android.os.Bundle;
import com.ss.texturerender.ShaderHelper;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.texturerender.TextureRenderLog;
import com.ss.ttm.player.MediaPlayer;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class GLDefaultFilter extends AbsEffect {
    private static final String LOG_TAG = "TR_GLDefaultFilter";
    int FLOAT_SIZE_BYTES;
    int TEXTURE_VERTICES_DATA_STRIDE_BYTES;
    int TRIANGLE_VERTICES_DATA_POS_OFFSET;
    int TRIANGLE_VERTICES_DATA_STRIDE_BYTES;
    int TRIANGLE_VERTICES_DATA_UV_OFFSET;
    private final String fragmentDefaultShader;
    protected boolean isMirrorHorizontal;
    protected boolean isMirrorVertical;
    protected float mCropHeightNormalize;
    protected float[] mCropTextureCoord;
    protected float mCropWidthNormalize;
    protected float mCropXNormalize;
    protected float mCropYNormalize;
    protected int mInputTextureHandle;
    protected float mLayoutAspectRatio;
    protected int mLayoutMode;
    protected boolean mNeedClear;
    protected int mOutTexHeight;
    protected int mOutTexWidth;
    protected int mProgram;
    protected int mRotation;
    protected FloatBuffer mTextureVertices;
    protected FloatBuffer mTriangleVertices;
    protected int mViewPortHeight;
    protected int mViewPortWidth;
    protected int mViewPortX;
    protected int mViewPortY;
    protected int maPositionHandle;
    protected int maTextureHandle;
    private final String vertexDefaultShader;
    public static float[] mTriangleVerticesData = {-1.0f, -1.0f, 0.0f, 1.0f, -1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f};
    public static float[] mTextureVerticesData = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};

    public int onDrawFrameAfter() {
        return 0;
    }

    public int onDrawFrameBefore() {
        return 0;
    }

    public int updateRenderParam(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        return -1;
    }

    public GLDefaultFilter() {
        this(7);
    }

    public GLDefaultFilter(int i) {
        super(i);
        this.vertexDefaultShader = "attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position =  aPosition;\n  vTextureCoord = aTextureCoord.xy;\n}\n";
        this.fragmentDefaultShader = "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n";
        this.TRIANGLE_VERTICES_DATA_STRIDE_BYTES = 12;
        this.TEXTURE_VERTICES_DATA_STRIDE_BYTES = 8;
        this.TRIANGLE_VERTICES_DATA_POS_OFFSET = 0;
        this.TRIANGLE_VERTICES_DATA_UV_OFFSET = 0;
        this.FLOAT_SIZE_BYTES = 4;
        this.mViewPortWidth = -1;
        this.mViewPortHeight = -1;
        this.mViewPortX = 0;
        this.mViewPortY = 0;
        this.mNeedClear = true;
        this.mLayoutMode = 1;
        this.mLayoutAspectRatio = 0.5f;
        this.mCropXNormalize = 0.0f;
        this.mCropYNormalize = 0.0f;
        this.mCropWidthNormalize = 1.0f;
        this.mCropHeightNormalize = 1.0f;
        this.mCropTextureCoord = null;
        this.mRotation = 0;
        this.isMirrorHorizontal = false;
        this.isMirrorVertical = false;
        this.mInTextureTarget = 3553;
        this.mOrder = 0;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        int createAndLinkProgram = ShaderHelper.createAndLinkProgram(ShaderHelper.compileShader(35633, getStringOption(11000)), ShaderHelper.compileShader(35632, getStringOption(11001)), null);
        this.mProgram = createAndLinkProgram;
        this.mInputTextureHandle = GLES20.glGetUniformLocation(createAndLinkProgram, "sTexture");
        FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(mTextureVerticesData.length * this.FLOAT_SIZE_BYTES).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mTextureVertices = asFloatBuffer;
        asFloatBuffer.put(mTextureVerticesData).position(0);
        FloatBuffer asFloatBuffer2 = ByteBuffer.allocateDirect(mTriangleVerticesData.length * this.FLOAT_SIZE_BYTES).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mTriangleVertices = asFloatBuffer2;
        asFloatBuffer2.put(mTriangleVerticesData).position(0);
        this.maPositionHandle = GLES20.glGetAttribLocation(this.mProgram, "aPosition");
        this.maTextureHandle = GLES20.glGetAttribLocation(this.mProgram, "aTextureCoord");
        return 0;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        EffectTexture effectTexture2;
        if (effectTexture.getTexTarget() != this.mInTextureTarget) {
            TextureRenderLog.d(getClass().getSimpleName(), "error, texture miss match, accept:" + this.mInTextureTarget + ",in:" + effectTexture.getTexTarget());
            return effectTexture;
        }
        if (updateRenderParam(effectTexture, frameBuffer) == -1) {
            updateDefaultRenderParam(effectTexture, frameBuffer);
        }
        if (frameBuffer != null) {
            if (this.mOutTexWidth == 0 || this.mOutTexHeight == 0) {
                TextureRenderLog.d(LOG_TAG, "error width or height, w:" + this.mOutTexWidth + " h:" + this.mOutTexHeight);
            }
            effectTexture2 = this.mParentRender.getEffectTextureManager().genTexture(this.mOutTexWidth, this.mOutTexHeight);
            frameBuffer.bindTexture2D(effectTexture2.getTexID());
        } else {
            effectTexture2 = null;
        }
        GLES20.glUseProgram(this.mProgram);
        if (this.mNeedClear) {
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(16384);
        }
        GLES20.glViewport(this.mViewPortX, this.mViewPortY, this.mViewPortWidth, this.mViewPortHeight);
        this.mTriangleVertices.position(this.TRIANGLE_VERTICES_DATA_POS_OFFSET);
        GLES20.glVertexAttribPointer(this.maPositionHandle, 3, 5126, false, this.TRIANGLE_VERTICES_DATA_STRIDE_BYTES, (Buffer) this.mTriangleVertices);
        GLES20.glEnableVertexAttribArray(this.maPositionHandle);
        this.mTextureVertices.position(this.TRIANGLE_VERTICES_DATA_UV_OFFSET);
        GLES20.glVertexAttribPointer(this.maTextureHandle, 2, 5126, false, this.TEXTURE_VERTICES_DATA_STRIDE_BYTES, (Buffer) this.mTextureVertices);
        GLES20.glEnableVertexAttribArray(this.maTextureHandle);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(this.mInTextureTarget, effectTexture.getTexID());
        GLES20.glUniform1i(this.mInputTextureHandle, 0);
        onDrawFrameBefore();
        GLES20.glDrawArrays(5, 0, 4);
        onDrawFrameAfter();
        GLES20.glBindTexture(this.mInTextureTarget, 0);
        GLES20.glDisableVertexAttribArray(this.maPositionHandle);
        GLES20.glDisableVertexAttribArray(this.maTextureHandle);
        this.mSurfaceTexture.setOption(19, this.mEffectType, 1);
        effectTexture.giveBack();
        if (frameBuffer == null) {
            return null;
        }
        frameBuffer.unbindTexture2D();
        return effectTexture2;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public AbsEffect release() {
        int i = this.mProgram;
        if (i > 0) {
            GLES20.glDeleteProgram(i);
        }
        return super.release();
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public void setOption(int i, int i2) {
        if (i == 26) {
            if (this.mLayoutMode != i2) {
                FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(mTextureVerticesData.length * this.FLOAT_SIZE_BYTES).order(ByteOrder.nativeOrder()).asFloatBuffer();
                this.mTextureVertices = asFloatBuffer;
                asFloatBuffer.put(mTextureVerticesData).position(0);
                this.mLayoutMode = i2;
                reTransformIfNeeded();
                return;
            }
            return;
        }
        switch (i) {
            case 29:
                int i3 = this.mRotation;
                if (i3 != i2) {
                    rotate(this.mTextureVertices, i2 - i3);
                    this.mRotation = i2;
                    return;
                }
                return;
            case 30:
                if (this.isMirrorHorizontal != (i2 > 0)) {
                    this.isMirrorHorizontal = i2 > 0;
                    mirror(30, this.mTextureVertices);
                    return;
                }
                return;
            case 31:
                if (this.isMirrorVertical != (i2 > 0)) {
                    this.isMirrorVertical = i2 > 0;
                    mirror(31, this.mTextureVertices);
                    return;
                }
                return;
            default:
                switch (i) {
                    case 10006:
                        this.mViewPortWidth = i2;
                        return;
                    case 10007:
                        this.mViewPortHeight = i2;
                        return;
                    case AbsEffect.OPTION_EFFECT_INT_VIEWPORT_X /* 10008 */:
                        this.mViewPortX = i2;
                        return;
                    case AbsEffect.OPTION_EFFECT_INT_VIEWPORT_Y /* 10009 */:
                        this.mViewPortY = i2;
                        return;
                    case AbsEffect.OPTION_EFFECT_INT_NEED_CLEAR_BEFORE_DRAW /* 10010 */:
                        this.mNeedClear = i2 == 1;
                        return;
                    default:
                        super.setOption(i, i2);
                        return;
                }
        }
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public void setOption(int i, float f2) {
        if (i != 27) {
            return;
        }
        this.mLayoutAspectRatio = f2;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public void setOption(int i, float[] fArr) {
        if (i != 13000) {
            super.setOption(i, fArr);
        } else if (fArr != null) {
            this.mTextureVertices.position(this.TRIANGLE_VERTICES_DATA_UV_OFFSET);
            this.mTextureVertices.put(fArr);
        }
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public String getStringOption(int i) {
        return i != 11000 ? i != 11001 ? super.getStringOption(i) : "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n" : "attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position =  aPosition;\n  vTextureCoord = aTextureCoord.xy;\n}\n";
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public void setOption(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int i = bundle.getInt(TextureRenderKeys.KEY_IS_ACTION, -1);
        if (bundle.getInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE, -1) == 11) {
            if (i == 21 || i == 28 || i == 35) {
                float f2 = bundle.getFloat("width", 1.0f);
                float f3 = bundle.getFloat("height", 1.0f);
                float f4 = bundle.getFloat(TextureRenderKeys.KEY_IS_X, 0.0f);
                float f5 = bundle.getFloat(TextureRenderKeys.KEY_IS_Y, 0.0f);
                if (f4 > 1.0f || f4 < 0.0f || f5 > 1.0f || f5 < 0.0f || f2 <= 0.0f || f3 <= 0.0f) {
                    return;
                }
                if (f5 == this.mCropYNormalize && f4 == this.mCropXNormalize && f2 == this.mCropWidthNormalize && f3 == this.mCropHeightNormalize) {
                    return;
                }
                this.mCropWidthNormalize = f2;
                this.mCropHeightNormalize = f3;
                this.mCropXNormalize = f4;
                this.mCropYNormalize = f5;
                if (f4 < 0.0f) {
                    f4 = 0.0f;
                }
                this.mCropXNormalize = f4;
                float f6 = f5 >= 0.0f ? f5 : 0.0f;
                this.mCropYNormalize = f6;
                if (f4 + f2 > 1.0f) {
                    f2 = 1.0f - f4;
                }
                this.mCropWidthNormalize = f2;
                if (f6 + f3 > 1.0f) {
                    f3 = 1.0f - f6;
                }
                this.mCropHeightNormalize = f3;
                this.mCropTextureCoord = new float[]{f4, f6, f4 + f2, f6, f4, f6 + f3, f4 + f2, f6 + f3};
                TextureRenderLog.d(LOG_TAG, "param set success, bundle:" + bundle);
            }
        }
    }

    public int updateDefaultRenderParam(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        int round = Math.round(effectTexture.getWidth() * this.mCropWidthNormalize);
        int round2 = Math.round(effectTexture.getHeight() * this.mCropHeightNormalize);
        if (frameBuffer != null) {
            this.mOutTexWidth = round;
            this.mOutTexHeight = round2;
            this.mViewPortWidth = round;
            this.mViewPortHeight = round2;
            this.mViewPortY = 0;
            this.mViewPortX = 0;
            setOption(AbsEffect.OPTION_EFFECT_FLOATARRAY_TEXTURE_VERTICES, this.mCropTextureCoord);
        } else {
            int i = this.mViewPortWidth;
            int i2 = this.mViewPortHeight;
            float f2 = round2;
            float f3 = round;
            float f4 = (f2 * 1.0f) / f3;
            float f5 = i2 * 1.0f;
            float f6 = i;
            float f7 = f5 / f6;
            int i3 = this.mLayoutMode;
            if (i3 == 0) {
                if (f7 > f4) {
                    int i4 = this.mRotation;
                    if (i4 == 90 || i4 == 270) {
                        int min = Math.min((int) (f5 * f4), i);
                        this.mViewPortWidth = min;
                        this.mViewPortHeight = (int) ((min * 1.0f) / f4);
                        float f8 = i - min;
                        float f9 = this.mLayoutAspectRatio;
                        this.mViewPortX = (int) (f8 * f9);
                        this.mViewPortY = (int) ((i2 - r0) * f9);
                    } else {
                        this.mViewPortWidth = i;
                        this.mViewPortHeight = (int) (f6 * 1.0f * f4);
                        this.mViewPortX = 0;
                        this.mViewPortY = (int) ((i2 - r13) * this.mLayoutAspectRatio);
                    }
                } else {
                    int i5 = this.mRotation;
                    if (i5 == 90 || i5 == 270) {
                        int min2 = Math.min((int) ((f6 * 1.0f) / f4), i2);
                        this.mViewPortHeight = min2;
                        int i6 = (int) (min2 * 1.0f * f4);
                        this.mViewPortWidth = i6;
                        float f10 = i - i6;
                        float f11 = this.mLayoutAspectRatio;
                        this.mViewPortX = (int) (f10 * f11);
                        this.mViewPortY = (int) ((i2 - min2) * f11);
                    } else {
                        this.mViewPortWidth = (int) (f5 / f4);
                        this.mViewPortHeight = i2;
                        this.mViewPortX = (int) ((i - r13) * this.mLayoutAspectRatio);
                        this.mViewPortY = 0;
                    }
                }
                setOption(AbsEffect.OPTION_EFFECT_FLOATARRAY_TEXTURE_VERTICES, this.mCropTextureCoord);
            } else if (i3 == 2) {
                this.mViewPortWidth = i;
                this.mViewPortHeight = i2;
                this.mViewPortY = 0;
                this.mViewPortX = 0;
                int i7 = this.mRotation;
                if (i7 == 90 || i7 == 270) {
                    float f12 = (f3 * 1.0f) / f2;
                    if (f7 > f12) {
                        float f13 = 1.0f - (f12 / f7);
                        this.mTextureVertices.put(0, this.mCropXNormalize);
                        this.mTextureVertices.put(1, this.mCropYNormalize + (this.mCropHeightNormalize * f13 * this.mLayoutAspectRatio));
                        this.mTextureVertices.put(2, this.mCropXNormalize + this.mCropWidthNormalize);
                        this.mTextureVertices.put(5, this.mCropYNormalize + (this.mCropHeightNormalize * (1.0f - (f13 * (1.0f - this.mLayoutAspectRatio)))));
                    } else {
                        float f14 = 1.0f - (f7 / f12);
                        this.mTextureVertices.put(0, this.mCropXNormalize + (this.mCropWidthNormalize * f14 * this.mLayoutAspectRatio));
                        this.mTextureVertices.put(1, this.mCropYNormalize);
                        this.mTextureVertices.put(2, this.mCropXNormalize + (this.mCropWidthNormalize * (1.0f - (f14 * this.mLayoutAspectRatio))));
                        this.mTextureVertices.put(5, this.mCropYNormalize + this.mCropHeightNormalize);
                    }
                } else if (f7 > f4) {
                    float f15 = 1.0f - (f4 / f7);
                    this.mTextureVertices.put(0, this.mCropXNormalize + (this.mCropWidthNormalize * f15 * this.mLayoutAspectRatio));
                    this.mTextureVertices.put(1, this.mCropYNormalize);
                    this.mTextureVertices.put(2, this.mCropXNormalize + (this.mCropWidthNormalize * (1.0f - (f15 * (1.0f - this.mLayoutAspectRatio)))));
                    this.mTextureVertices.put(5, this.mCropYNormalize + this.mCropHeightNormalize);
                } else {
                    float f16 = 1.0f - (f7 / f4);
                    this.mTextureVertices.put(0, this.mCropXNormalize);
                    this.mTextureVertices.put(1, this.mCropYNormalize + (this.mCropHeightNormalize * f16 * this.mLayoutAspectRatio));
                    this.mTextureVertices.put(2, this.mCropXNormalize + this.mCropWidthNormalize);
                    this.mTextureVertices.put(5, this.mCropYNormalize + (this.mCropHeightNormalize * (1.0f - (f16 * (1.0f - this.mLayoutAspectRatio)))));
                }
                FloatBuffer floatBuffer = this.mTextureVertices;
                floatBuffer.put(3, floatBuffer.get(1));
                FloatBuffer floatBuffer2 = this.mTextureVertices;
                floatBuffer2.put(4, floatBuffer2.get(0));
                FloatBuffer floatBuffer3 = this.mTextureVertices;
                floatBuffer3.put(6, floatBuffer3.get(2));
                FloatBuffer floatBuffer4 = this.mTextureVertices;
                floatBuffer4.put(7, floatBuffer4.get(5));
                reTransformIfNeeded();
            } else {
                this.mViewPortWidth = i;
                this.mViewPortHeight = i2;
                this.mViewPortY = 0;
                this.mViewPortX = 0;
                setOption(AbsEffect.OPTION_EFFECT_FLOATARRAY_TEXTURE_VERTICES, this.mCropTextureCoord);
            }
        }
        return 0;
    }

    private void reTransformIfNeeded() {
        int i = this.mRotation;
        if (i != 0) {
            rotate(this.mTextureVertices, i);
        }
        if (this.isMirrorHorizontal) {
            mirror(30, this.mTextureVertices);
        }
        if (this.isMirrorVertical) {
            mirror(31, this.mTextureVertices);
        }
    }

    private void rotate(FloatBuffer floatBuffer, int i) {
        FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(mTextureVerticesData.length * this.FLOAT_SIZE_BYTES).order(ByteOrder.nativeOrder()).asFloatBuffer();
        floatBuffer.rewind();
        asFloatBuffer.put(floatBuffer);
        floatBuffer.rewind();
        asFloatBuffer.flip();
        if (i < 0) {
            i += MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DEMUXER_STALL;
        }
        if (i == 90) {
            this.mTextureVertices.put(0, asFloatBuffer.get(2));
            this.mTextureVertices.put(1, asFloatBuffer.get(3));
            this.mTextureVertices.put(2, asFloatBuffer.get(6));
            this.mTextureVertices.put(3, asFloatBuffer.get(7));
            this.mTextureVertices.put(4, asFloatBuffer.get(0));
            this.mTextureVertices.put(5, asFloatBuffer.get(1));
            this.mTextureVertices.put(6, asFloatBuffer.get(4));
            this.mTextureVertices.put(7, asFloatBuffer.get(5));
        } else if (i == 180) {
            this.mTextureVertices.put(0, asFloatBuffer.get(6));
            this.mTextureVertices.put(1, asFloatBuffer.get(7));
            this.mTextureVertices.put(2, asFloatBuffer.get(4));
            this.mTextureVertices.put(3, asFloatBuffer.get(5));
            this.mTextureVertices.put(4, asFloatBuffer.get(2));
            this.mTextureVertices.put(5, asFloatBuffer.get(3));
            this.mTextureVertices.put(6, asFloatBuffer.get(0));
            this.mTextureVertices.put(7, asFloatBuffer.get(1));
        } else if (i == 270) {
            this.mTextureVertices.put(0, asFloatBuffer.get(4));
            this.mTextureVertices.put(1, asFloatBuffer.get(5));
            this.mTextureVertices.put(2, asFloatBuffer.get(0));
            this.mTextureVertices.put(3, asFloatBuffer.get(1));
            this.mTextureVertices.put(4, asFloatBuffer.get(6));
            this.mTextureVertices.put(5, asFloatBuffer.get(7));
            this.mTextureVertices.put(6, asFloatBuffer.get(2));
            this.mTextureVertices.put(7, asFloatBuffer.get(3));
        } else {
            this.mTextureVertices.put(asFloatBuffer).position(this.TRIANGLE_VERTICES_DATA_UV_OFFSET);
        }
        asFloatBuffer.clear();
    }

    private void mirror(int i, FloatBuffer floatBuffer) {
        FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(mTextureVerticesData.length * this.FLOAT_SIZE_BYTES).order(ByteOrder.nativeOrder()).asFloatBuffer();
        floatBuffer.rewind();
        asFloatBuffer.put(floatBuffer);
        floatBuffer.rewind();
        asFloatBuffer.flip();
        if (i == 30) {
            this.mTextureVertices.put(0, asFloatBuffer.get(2));
            this.mTextureVertices.put(1, asFloatBuffer.get(3));
            this.mTextureVertices.put(2, asFloatBuffer.get(0));
            this.mTextureVertices.put(3, asFloatBuffer.get(1));
            this.mTextureVertices.put(4, asFloatBuffer.get(6));
            this.mTextureVertices.put(5, asFloatBuffer.get(7));
            this.mTextureVertices.put(6, asFloatBuffer.get(4));
            this.mTextureVertices.put(7, asFloatBuffer.get(5));
        } else if (i == 31) {
            this.mTextureVertices.put(0, asFloatBuffer.get(4));
            this.mTextureVertices.put(1, asFloatBuffer.get(5));
            this.mTextureVertices.put(2, asFloatBuffer.get(6));
            this.mTextureVertices.put(3, asFloatBuffer.get(7));
            this.mTextureVertices.put(4, asFloatBuffer.get(0));
            this.mTextureVertices.put(5, asFloatBuffer.get(1));
            this.mTextureVertices.put(6, asFloatBuffer.get(2));
            this.mTextureVertices.put(7, asFloatBuffer.get(3));
        } else {
            this.mTextureVertices.put(asFloatBuffer).position(this.TRIANGLE_VERTICES_DATA_UV_OFFSET);
        }
        asFloatBuffer.clear();
    }

    public void resetCropParams() {
        Bundle bundle = new Bundle();
        bundle.putInt(TextureRenderKeys.KEY_IS_ACTION, 21);
        bundle.putInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE, 11);
        bundle.putFloat("width", 1.0f);
        bundle.putFloat("height", 1.0f);
        bundle.putFloat(TextureRenderKeys.KEY_IS_X, 0.0f);
        bundle.putFloat(TextureRenderKeys.KEY_IS_Y, 0.0f);
        setOption(bundle);
        TextureRenderLog.d(LOG_TAG, "reset crop params");
    }
}
