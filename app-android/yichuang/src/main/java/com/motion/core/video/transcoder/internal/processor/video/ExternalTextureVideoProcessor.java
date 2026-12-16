package com.motion.core.video.transcoder.internal.processor.video;

import android.opengl.GLES20;
import android.opengl.Matrix;
import com.motion.core.video.transcoder.export.TrackConfig;
import com.motion.core.video.transcoder.internal.processor.video.gl.GlUtils;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ExternalTextureVideoProcessor implements VideoProcessor {
    private static final String CORRECT_FRAGMENT_SHADER = "#version 300 es\n#extension GL_OES_EGL_image_external : require\n#extension GL_OES_EGL_image_external_essl3 : require\nprecision mediump float;\nin vec2 vTextureCoord;\nuniform samplerExternalOES uTexture;\nout vec4 o_outColor;\nvoid main() {\n    vec4 fragColor = texture(uTexture,vTextureCoord);\n    o_outColor = fragColor;\n}";
    private static final String CORRECT_VERTEX_SHADER = "#version 300 es\nuniform mat4 uSTMatrix;\nin vec4 aPosition;\nin vec2 aTextureCoord;\nout vec2 vTextureCoord;\nvoid main()\n{\n   gl_Position = aPosition;\n   vTextureCoord = (uSTMatrix * vec4(aTextureCoord, 0.0 , 1.0)).xy;\n}";
    private static final String DEFAULT_FRAGMENT_SHADER = "#version 300 es\nprecision highp float;\nin vec2 vTextureCoord;\nuniform sampler2D uTexture;\nout vec4 o_outColor;\n// Uniforms for applying the crop parameter.\nuniform vec2 uResolution;\nuniform float uLeftBorder;\nuniform float uTopBorder;\nuniform float uRightBorder;\nuniform float uBottomBorder;\nuniform float uScale;\n\nvec4 getRectRingCropColor(vec2 vVideoTexSamplingCoord) {\n    vec4 outColor;\n    vec2 uv = vVideoTexSamplingCoord;\n    bool isBorder = (uv.x * uResolution.x  < round(uLeftBorder * uResolution.x)) \n                     || (uv.x * uResolution.x > round(uRightBorder * uResolution.x))\n                     || (uv.y * uResolution.y < round((1.0 - uBottomBorder) * uResolution.y))\n                     || (uv.y * uResolution.y > round((1.0 - uTopBorder) * uResolution.y));\n    if (isBorder) {\n        outColor = texture(uTexture, uv);\n        //outColor.r = 0.0;\n        //outColor.g = 1.0;\n        //outColor.b = 0.0;\n    } else {\n        float Sx = uRightBorder - uLeftBorder;\n        float Sy = uBottomBorder - uTopBorder ;\n        float offsetX = (Sx * (uScale - 1.0)) / (2.0 * uScale);\n        float offsetY = (Sy * (uScale - 1.0)) / (2.0 * uScale);\n        vec2 originalUV;\n        originalUV.x = uLeftBorder + offsetX + (uv.x - uLeftBorder) / uScale;\n        originalUV.y = 1.0 - uBottomBorder + offsetY + (uv.y - (1.0 - uBottomBorder)) / uScale;\n        //vec2 center = vec2(uRightBorder + uLeftBorder,  uBottomBorder + uTopBorder) / 2.0 - 0.5;\n        //uv = uv - 0.5;\n        //uv += center;\n        //uv /= uScale;\n        //uv = uv + 0.5;\n        outColor = texture(uTexture, originalUV);\n        //outColor.r = 1.0;\n    }\n    return outColor;\n}\n\nvoid main() {\n    o_outColor = getRectRingCropColor(vTextureCoord);\n}";
    private static final String DEFAULT_HDR2SDR_FRAGMENT_SHADER = "#version 300 es\nprecision highp float;\nin vec2 vTextureCoord;\nout vec4 o_outColor;\nuniform sampler2D uTexture;\nuniform highp usampler2D uLutTexture;\n// Uniforms for applying the crop parameter.\nuniform vec2 uResolution;\nuniform float uLeftBorder;\nuniform float uTopBorder;\nuniform float uRightBorder;\nuniform float uBottomBorder;\nuniform float uScale;\nuniform mat4 uYUV2RGBMatrix;\nuniform mat3 uBT2020TOBT709Matrix;\n\nvec3 hlgeotf(vec3 x)\n{\n    return mix(x * x / 3.0, (exp((x - 0.55991073) / 0.17883277) + 0.28466892) / 12.0, step(0.5, x));\n}\nvec3 hlgootf(vec3 x)\n{\n    float luma = 0.2627 * x.r + 0.6780 * x.g + 0.0593 * x.b;\n    return mix(vec3(0.0), x * pow(luma, 0.2), step(0.0, luma));\n}\n#define SRGB_A 1.0550107189475866\n#define SRGB_C 12.92\n#define SRGB_D 0.0030412825601275209\n#define SRGB_E -0.0550107189475866\n#define SRGB_G 2.4\nvec3 srgbeotf(vec3 x)\n{\n    return mix(x / SRGB_C, pow((x - SRGB_E) / SRGB_A, vec3(SRGB_G)), step(SRGB_C * SRGB_D, x));\n}\n\nvec3 srgboetf(vec3 x)\n{\n    return mix(SRGB_C * x, SRGB_A * pow(x, vec3(1.0 / SRGB_G)) + SRGB_E, step(SRGB_D, x));\n}\nvec4 getRectRingCropColor(vec2 vVideoTexSamplingCoord) {\n    vec4 outColor;\n    vec2 uv = vVideoTexSamplingCoord;\n    bool isBorder = (uv.x * uResolution.x  < round(uLeftBorder * uResolution.x)) \n                     || (uv.x * uResolution.x > round(uRightBorder * uResolution.x))\n                     || (uv.y * uResolution.y < round((1.0 - uBottomBorder) * uResolution.y))\n                     || (uv.y * uResolution.y > round((1.0 - uTopBorder) * uResolution.y));\n    if (isBorder) {\n         outColor = clamp(uYUV2RGBMatrix * texture(uTexture, uv), 0.0, 1.0);\n         vec3 tmp = hlgootf(clamp(hlgeotf(outColor.rgb), 0.0, 1.0));\n         tmp = clamp(tmp.rgb * 1000.0 / 203.0, 0.0, 1.0);\n         tmp = clamp(uBT2020TOBT709Matrix * tmp, 0.0, 1.0);\n         tmp = srgboetf(tmp);\n         outColor = vec4(tmp, outColor.a);\n         //outColor.r = 0.0;\n         //outColor.g = 1.0;\n         //outColor.b = 0.0;\n    } else {\n        float Sx = uRightBorder - uLeftBorder;\n        float Sy = uBottomBorder - uTopBorder ;\n        float offsetX = (Sx * (uScale - 1.0)) / (2.0 * uScale);\n        float offsetY = (Sy * (uScale - 1.0)) / (2.0 * uScale);\n        vec2 originalUV;\n        originalUV.x = uLeftBorder + offsetX + (uv.x - uLeftBorder) / uScale;\n        originalUV.y = 1.0 - uBottomBorder + offsetY + (uv.y - (1.0 - uBottomBorder)) / uScale;\n        //vec2 center = vec2(uRightBorder + uLeftBorder,  2.0 - (uBottomBorder + uTopBorder)) / 2.0 - 0.5;\n        //uv = uv - 0.5;\n        //uv += center;\n        //uv /= uScale;\n        //uv = uv + 0.5;\n        outColor =  clamp(uYUV2RGBMatrix * texture(uTexture, originalUV), 0.0, 1.0);\n        outColor.r = (float (texture(uLutTexture,vec2(outColor.r, 0.0)).r)) / 1023.0;\n        outColor.g = (float (texture(uLutTexture,vec2(outColor.g, 0.0)).r)) / 1023.0;\n        outColor.b = (float (texture(uLutTexture,vec2(outColor.b, 0.0)).r)) / 1023.0;\n        vec3 tmp = outColor.rgb;\n        tmp = srgbeotf(tmp);\n        tmp = clamp(uBT2020TOBT709Matrix * tmp, 0.0, 1.0);\n        tmp = srgboetf(tmp);\n        outColor = vec4(tmp, outColor.a);\n        //outColor.r = 1.0;\n    }\n    return outColor;\n}\n\nvoid main() {\n    o_outColor = getRectRingCropColor(vTextureCoord);\n}";
    private static final String DEFAULT_VERTEX_SHADER = "#version 300 es\nuniform mat4 uMVPMatrix;\nin vec4 aPosition;\nin vec2 aTextureCoord;\nout vec2 vTextureCoord;\nvoid main()\n{\n   gl_Position = uMVPMatrix * aPosition;\n   vTextureCoord = aTextureCoord.xy;\n}";
    private static final int DRAW_COUNT = 4;
    private static final int FLOAT_SIZE_BYTES = 4;
    private static final String HDR_CORRECT_FRAGMENT_SHADER = "#version 300 es\n#extension GL_OES_EGL_image_external : require\n#extension GL_OES_EGL_image_external_essl3 : require\n#extension GL_EXT_YUV_target : require\nprecision mediump float;\nin vec2 vTextureCoord;\nuniform __samplerExternal2DY2YEXT uTexture;\nout vec4 o_outColor;\nvoid main() {\n   o_outColor = texture(uTexture,vTextureCoord);\n}";
    private static final int LUT_SIZE = 1024;
    private static final int SHORT_SIZE_BYTES = 2;
    private static final int TRIANGLE_VERTICES_DATA_POS_OFFSET = 0;
    private static final int TRIANGLE_VERTICES_DATA_POS_SIZE = 3;
    private static final int TRIANGLE_VERTICES_DATA_STRIDE_BYTES = 20;
    private static final int TRIANGLE_VERTICES_DATA_UV_OFFSET = 3;
    private static final int TRIANGLE_VERTICES_DATA_UV_SIZE = 2;
    private static final float ZERO_F = 0.0f;
    private int mAPositionHandle;
    private int mATextureCoordHandle;
    private float mBottomBorder;
    private TrackConfig mConfig;
    private int mCorrectAPositionHandle;
    private int mCorrectATextureCoordHandle;
    private int mCorrectFragmentShaderHandle;
    private int mCorrectGlProgram;
    private int mCorrectUStMatrixHandle;
    private int mCorrectUTextureHandle;
    private int mCorrectVertexShaderHandle;
    private int mCorrectedFrameBufferHandle;
    private int mCorrectedTextureHandle;
    private float mFovScale;
    private int mFragmentShaderHandle;
    private int mGlProgram;
    private int mHeight;
    private int mInputFrameTextureHandle;
    private final boolean mIsCodecAutoConvertSDR;
    private float mLeftBorder;
    private ShortBuffer mLut;
    private int mLutTextureHandle;
    private int mMvpMatrixHandle;
    private float mRightBorder;
    private float mTopBorder;
    private FloatBuffer mTriangleVertices;
    private int mUBT2020TOBT709MatrixHandle;
    private int mUBottomBorderHandle;
    private int mULeftBorderHandle;
    private int mULutTextureHandle;
    private int mUResolutionHandle;
    private int mURightBorderHandle;
    private int mUScaleHandle;
    private int mUTextureHandle;
    private int mUTopBorderHandle;
    private int mUYUV2RGBMatrixHandle;
    private int mVertexShaderHandle;
    private int mWidth;
    private static final float[] BT2020_10BIT_LIMITED_YUV_TO_RGB = {1.167808f, 1.167808f, 1.167808f, 0.0f, -0.0f, -0.187877f, 2.148072f, 0.0f, 1.683611f, -0.652337f, -0.0f, 0.0f, -0.915688f, 0.347458f, -1.148145f, 1.0f};
    private static final float[] BT2020_TO_P3 = {1.343578f, -0.28218f, -0.061399f, -0.065297f, 1.075788f, -0.01049f, 0.002822f, -0.019598f, 1.016777f};
    private static final Float ONE_F = Float.valueOf(1.0f);
    private float[] mTriangleVerticesData = {-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};
    private float[] mMvpMatrix = new float[16];
    private float[] mInputFrameTextureMatrix = new float[16];

    public ExternalTextureVideoProcessor(TrackConfig config, int width, int height, boolean isCodecAutoConvertToSDR) {
        this.mLeftBorder = 0.0f;
        this.mTopBorder = 0.0f;
        this.mRightBorder = 1.0f;
        this.mBottomBorder = 1.0f;
        this.mFovScale = 1.0f;
        this.mLut = null;
        this.mWidth = width;
        this.mHeight = height;
        this.mConfig = config;
        this.mIsCodecAutoConvertSDR = isCodecAutoConvertToSDR;
        initCorrectProgram();
        initCorrectProgramParam();
        this.mCorrectedFrameBufferHandle = GlUtils.createFboForTexture(this.mCorrectedTextureHandle);
        if (this.mConfig.mIsHDR && this.mConfig.mIsConvertToSDR && this.mConfig.mLut != null && !this.mIsCodecAutoConvertSDR) {
            this.mLut = ByteBuffer.allocateDirect(2048).order(ByteOrder.nativeOrder()).asShortBuffer().put(this.mConfig.mLut);
            this.mLut.position(0);
        }
        if (this.mConfig.mHasFrameWaterMark && config.mContentRect != null) {
            this.mLeftBorder = config.mContentRect.left;
            this.mTopBorder = config.mContentRect.top;
            this.mRightBorder = config.mContentRect.right;
            this.mBottomBorder = config.mContentRect.bottom;
        }
        if (this.mConfig.mHasFov) {
            this.mFovScale = this.mConfig.mFovScale;
        }
        Matrix.setIdentityM(this.mMvpMatrix, 0);
        this.mTriangleVertices = ByteBuffer.allocateDirect(this.mTriangleVerticesData.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mTriangleVertices.put(this.mTriangleVerticesData).position(0);
        initConvertProgram();
    }

    private void initCorrectProgram() {
        if (!this.mIsCodecAutoConvertSDR && this.mConfig.mIsHDR && this.mConfig.mIsConvertToSDR) {
            this.mCorrectVertexShaderHandle = GlUtils.loadShader(35633, CORRECT_VERTEX_SHADER);
            if (this.mCorrectVertexShaderHandle == 0) {
                throw new RuntimeException("failed loading vertex shader");
            }
            this.mCorrectFragmentShaderHandle = GlUtils.loadShader(35632, HDR_CORRECT_FRAGMENT_SHADER);
            if (this.mCorrectFragmentShaderHandle == 0) {
                release();
                throw new RuntimeException("failed loading fragment shader");
            }
            this.mCorrectedTextureHandle = GlUtils.createRGBA10102Texture(this.mWidth, this.mHeight);
        } else {
            this.mCorrectVertexShaderHandle = GlUtils.loadShader(35633, CORRECT_VERTEX_SHADER);
            if (this.mCorrectVertexShaderHandle == 0) {
                throw new RuntimeException("failed loading vertex shader");
            }
            this.mCorrectFragmentShaderHandle = GlUtils.loadShader(35632, CORRECT_FRAGMENT_SHADER);
            if (this.mCorrectFragmentShaderHandle == 0) {
                release();
                throw new RuntimeException("failed loading fragment shader");
            }
            if (this.mConfig.mIsHDR) {
                this.mCorrectedTextureHandle = GlUtils.createRGBA10102Texture(this.mWidth, this.mHeight);
            } else {
                this.mCorrectedTextureHandle = GlUtils.createRGBA8888Texture(this.mWidth, this.mHeight);
            }
        }
        this.mCorrectGlProgram = GlUtils.createProgram(this.mCorrectVertexShaderHandle, this.mCorrectFragmentShaderHandle);
        if (this.mCorrectGlProgram == 0) {
            release();
            throw new RuntimeException("failed creating glProgram");
        }
    }

    private void initCorrectProgramParam() {
        this.mCorrectUStMatrixHandle = GLES20.glGetUniformLocation(this.mCorrectGlProgram, "uSTMatrix");
        GlUtils.checkGlError("glGetUniformLocation uSTMatrix");
        if (this.mCorrectUStMatrixHandle == -1) {
            throw new RuntimeException("Could not get attrib location for uSTMatrix");
        }
        this.mCorrectAPositionHandle = GLES20.glGetAttribLocation(this.mCorrectGlProgram, "aPosition");
        GlUtils.checkGlError("glGetAttribLocation aPosition");
        if (this.mCorrectAPositionHandle == -1) {
            throw new RuntimeException("Could not get attrib location for aPosition");
        }
        this.mCorrectATextureCoordHandle = GLES20.glGetAttribLocation(this.mCorrectGlProgram, "aTextureCoord");
        GlUtils.checkGlError("glGetAttribLocation aTextureCoord");
        if (this.mCorrectATextureCoordHandle == -1) {
            throw new RuntimeException("Could not get attrib location for aTextureCoord");
        }
        this.mCorrectUTextureHandle = GLES20.glGetUniformLocation(this.mCorrectGlProgram, "uTexture");
        GlUtils.checkGlError("glGetUniformLocation uTexture");
        if (this.mCorrectUTextureHandle == -1) {
            throw new RuntimeException("Could not get attrib location for uTexture");
        }
    }

    private void initConvertProgram() {
        this.mVertexShaderHandle = GlUtils.loadShader(35633, DEFAULT_VERTEX_SHADER);
        if (this.mVertexShaderHandle == 0) {
            throw new RuntimeException("failed loading vertex shader");
        }
        this.mFragmentShaderHandle = GlUtils.loadShader(35632, (this.mLut == null || this.mIsCodecAutoConvertSDR) ? DEFAULT_FRAGMENT_SHADER : DEFAULT_HDR2SDR_FRAGMENT_SHADER);
        if (this.mFragmentShaderHandle == 0) {
            release();
            throw new RuntimeException("failed loading fragment shader");
        }
        this.mGlProgram = GlUtils.createProgram(this.mVertexShaderHandle, this.mFragmentShaderHandle);
        if (this.mGlProgram == 0) {
            release();
            throw new RuntimeException("failed creating glProgram");
        }
        initConvertProgramAttrib();
        initConvertProgramUniform();
    }

    private void initConvertProgramAttrib() {
        this.mAPositionHandle = GLES20.glGetAttribLocation(this.mGlProgram, "aPosition");
        GlUtils.checkGlError("glGetAttribLocation aPosition");
        if (this.mAPositionHandle == -1) {
            throw new RuntimeException("Could not get attrib location for aPosition");
        }
        this.mATextureCoordHandle = GLES20.glGetAttribLocation(this.mGlProgram, "aTextureCoord");
        GlUtils.checkGlError("glGetAttribLocation aTextureCoord");
        if (this.mATextureCoordHandle == -1) {
            throw new RuntimeException("Could not get attrib location for aTextureCoord");
        }
    }

    private void initConvertProgramUniform() {
        this.mUTextureHandle = GLES20.glGetUniformLocation(this.mGlProgram, "uTexture");
        GlUtils.checkGlError("glGetUniformLocation uTexture");
        if (this.mUTextureHandle == -1) {
            throw new RuntimeException("Could not get attrib location for uTexture");
        }
        if (this.mLut != null && !this.mIsCodecAutoConvertSDR) {
            this.mUYUV2RGBMatrixHandle = GLES20.glGetUniformLocation(this.mGlProgram, "uYUV2RGBMatrix");
            GlUtils.checkGlError("glGetUniformLocation uYUV2RGBMatrix");
            if (this.mUYUV2RGBMatrixHandle == -1) {
                throw new RuntimeException("Could not get attrib location for uYUV2RGBMatrix");
            }
            this.mUBT2020TOBT709MatrixHandle = GLES20.glGetUniformLocation(this.mGlProgram, "uBT2020TOBT709Matrix");
            GlUtils.checkGlError("glGetUniformLocation uBT2020TOBT709Matrix");
            if (this.mUBT2020TOBT709MatrixHandle == -1) {
                throw new RuntimeException("Could not get attrib location for uBT2020TOBT709Matrix");
            }
            this.mULutTextureHandle = GLES20.glGetUniformLocation(this.mGlProgram, "uLutTexture");
            GlUtils.checkGlError("glGetUniformLocation uLutTexture");
            if (this.mULutTextureHandle == -1) {
                throw new RuntimeException("Could not get attrib location for uLutTexture");
            }
            this.mLutTextureHandle = createLutTexture();
        }
        this.mMvpMatrixHandle = GLES20.glGetUniformLocation(this.mGlProgram, "uMVPMatrix");
        GlUtils.checkGlError("glGetUniformLocation uMVPMatrix");
        if (this.mMvpMatrixHandle == -1) {
            throw new RuntimeException("Could not get attrib location for uMVPMatrix");
        }
        this.mUResolutionHandle = GLES20.glGetUniformLocation(this.mGlProgram, "uResolution");
        GlUtils.checkGlError("glGetUniformLocation uResolution");
        if (this.mUResolutionHandle == -1) {
            throw new RuntimeException("Could not get attrib location for uResolution");
        }
        this.mULeftBorderHandle = GLES20.glGetUniformLocation(this.mGlProgram, "uLeftBorder");
        GlUtils.checkGlError("glGetUniformLocation uLeftBorder");
        if (this.mULeftBorderHandle == -1) {
            throw new RuntimeException("Could not get attrib location for uLeftBorder");
        }
        this.mUTopBorderHandle = GLES20.glGetUniformLocation(this.mGlProgram, "uTopBorder");
        GlUtils.checkGlError("glGetUniformLocation uTopBorder");
        if (this.mUTopBorderHandle == -1) {
            throw new RuntimeException("Could not get attrib location for uTopBorder");
        }
        this.mURightBorderHandle = GLES20.glGetUniformLocation(this.mGlProgram, "uRightBorder");
        GlUtils.checkGlError("glGetUniformLocation uRightBorder");
        if (this.mURightBorderHandle == -1) {
            throw new RuntimeException("Could not get attrib location for uRightBorder");
        }
        this.mUBottomBorderHandle = GLES20.glGetUniformLocation(this.mGlProgram, "uBottomBorder");
        GlUtils.checkGlError("glGetUniformLocation uBottomBorder");
        if (this.mUBottomBorderHandle == -1) {
            throw new RuntimeException("Could not get attrib location for uBottomBorder");
        }
        this.mUScaleHandle = GLES20.glGetUniformLocation(this.mGlProgram, "uScale");
        GlUtils.checkGlError("glGetUniformLocation uScale");
        if (this.mUScaleHandle == -1) {
            throw new RuntimeException("Could not get attrib location for uScale");
        }
    }

    @Override // com.motion.core.video.transcoder.internal.processor.video.VideoProcessor
    public void initInputFrameTexture(int textureHandle, float[] transformMatrix) {
        this.mInputFrameTextureHandle = textureHandle;
        this.mInputFrameTextureMatrix = transformMatrix;
    }

    @Override // com.motion.core.video.transcoder.internal.processor.video.VideoProcessor
    public void processFrame(int texId) {
        drawTo2DTexture();
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glViewport(0, 0, this.mWidth, this.mHeight);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, ONE_F.floatValue());
        GLES20.glClear(16384);
        GLES20.glUseProgram(this.mGlProgram);
        this.mTriangleVertices.position(0);
        GLES20.glVertexAttribPointer(this.mAPositionHandle, 3, 5126, false, 20, (Buffer) this.mTriangleVertices);
        GlUtils.checkGlError("glVertexAttribPointer maPosition");
        GLES20.glEnableVertexAttribArray(this.mAPositionHandle);
        GlUtils.checkGlError("glEnableVertexAttribArray aPositionHandle");
        this.mTriangleVertices.position(3);
        GLES20.glVertexAttribPointer(this.mATextureCoordHandle, 2, 5126, false, 20, (Buffer) this.mTriangleVertices);
        GlUtils.checkGlError("glVertexAttribPointer aTextureHandle");
        GLES20.glEnableVertexAttribArray(this.mATextureCoordHandle);
        GlUtils.checkGlError("glEnableVertexAttribArray aTextureHandle");
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, this.mCorrectedTextureHandle);
        GLES20.glUniform1i(this.mUTextureHandle, 0);
        GlUtils.checkGlError("glUniform1i mSTextureHandle");
        if (this.mLut != null && !this.mIsCodecAutoConvertSDR) {
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, this.mLutTextureHandle);
            GLES20.glUniform1i(this.mULutTextureHandle, 1);
            GLES20.glUniformMatrix4fv(this.mUYUV2RGBMatrixHandle, 1, false, BT2020_10BIT_LIMITED_YUV_TO_RGB, 0);
            GLES20.glUniformMatrix3fv(this.mUBT2020TOBT709MatrixHandle, 1, true, BT2020_TO_P3, 0);
        }
        GLES20.glUniformMatrix4fv(this.mMvpMatrixHandle, 1, false, this.mMvpMatrix, 0);
        GLES20.glUniform2f(this.mUResolutionHandle, this.mWidth, this.mHeight);
        GLES20.glUniform1f(this.mULeftBorderHandle, this.mLeftBorder);
        GLES20.glUniform1f(this.mUTopBorderHandle, this.mTopBorder);
        GLES20.glUniform1f(this.mURightBorderHandle, this.mRightBorder);
        GLES20.glUniform1f(this.mUBottomBorderHandle, this.mBottomBorder);
        GLES20.glUniform1f(this.mUScaleHandle, this.mFovScale);
        GlUtils.checkGlError("before draw");
        GLES20.glDrawArrays(5, 0, 4);
        GlUtils.checkGlError("glDrawArrays");
    }

    private void drawTo2DTexture() {
        GLES20.glBindFramebuffer(36160, this.mCorrectedFrameBufferHandle);
        GLES20.glViewport(0, 0, this.mWidth, this.mHeight);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, ONE_F.floatValue());
        GLES20.glClear(16384);
        GLES20.glUseProgram(this.mCorrectGlProgram);
        this.mTriangleVertices.position(0);
        GLES20.glVertexAttribPointer(this.mCorrectAPositionHandle, 3, 5126, false, 20, (Buffer) this.mTriangleVertices);
        GlUtils.checkGlError("glVertexAttribPointer maPosition");
        GLES20.glEnableVertexAttribArray(this.mCorrectAPositionHandle);
        GlUtils.checkGlError("glEnableVertexAttribArray aPositionHandle");
        this.mTriangleVertices.position(3);
        GLES20.glVertexAttribPointer(this.mCorrectATextureCoordHandle, 2, 5126, false, 20, (Buffer) this.mTriangleVertices);
        GlUtils.checkGlError("glVertexAttribPointer aTextureHandle");
        GLES20.glEnableVertexAttribArray(this.mCorrectATextureCoordHandle);
        GlUtils.checkGlError("glEnableVertexAttribArray aTextureHandle");
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.mInputFrameTextureHandle);
        GLES20.glUniform1i(this.mCorrectUTextureHandle, 0);
        GLES20.glUniformMatrix4fv(this.mCorrectUStMatrixHandle, 1, false, this.mInputFrameTextureMatrix, 0);
        GlUtils.checkGlError("before draw");
        GLES20.glDrawArrays(5, 0, 4);
        GlUtils.checkGlError("glDrawArrays");
    }

    private int createLutTexture() {
        int[] textures = new int[1];
        GLES20.glGenTextures(1, textures, 0);
        int textureID = textures[0];
        GLES20.glBindTexture(3553, textureID);
        GlUtils.checkGlError("glBindTexture textureID");
        GLES20.glTexParameterf(3553, 10241, 9728.0f);
        GLES20.glTexParameterf(3553, 10240, 9728.0f);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLES20.glTexImage2D(3553, 0, 33332, 1024, 1, 0, 36244, 5123, this.mLut);
        GlUtils.checkGlError("glTexParameter");
        return textureID;
    }

    @Override // com.motion.core.video.transcoder.internal.processor.video.VideoProcessor
    public void release() {
        GLES20.glDeleteProgram(this.mGlProgram);
        GLES20.glDeleteShader(this.mVertexShaderHandle);
        GLES20.glDeleteShader(this.mFragmentShaderHandle);
        GLES20.glDeleteProgram(this.mCorrectGlProgram);
        GLES20.glDeleteShader(this.mCorrectVertexShaderHandle);
        GLES20.glDeleteShader(this.mCorrectFragmentShaderHandle);
        GLES20.glDeleteFramebuffers(1, new int[]{this.mCorrectedFrameBufferHandle}, 0);
        if (this.mLutTextureHandle != 0) {
            GLES20.glDeleteTextures(1, new int[]{this.mLutTextureHandle}, 0);
            this.mLutTextureHandle = 0;
        }
        if (this.mCorrectedTextureHandle != 0) {
            GLES20.glDeleteTextures(1, new int[]{this.mCorrectedTextureHandle}, 0);
            this.mCorrectedTextureHandle = 0;
        }
        this.mGlProgram = 0;
        this.mVertexShaderHandle = 0;
        this.mFragmentShaderHandle = 0;
        this.mCorrectGlProgram = 0;
        this.mCorrectVertexShaderHandle = 0;
        this.mCorrectFragmentShaderHandle = 0;
    }
}
