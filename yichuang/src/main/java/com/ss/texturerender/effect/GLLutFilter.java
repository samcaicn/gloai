package com.ss.texturerender.effect;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.Bundle;
import com.ss.texturerender.TexGLUtils;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.texturerender.TextureRenderLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class GLLutFilter extends GLDefaultFilter {
    private static final String LOG_TAG = "TR_GLLutFilter";
    private final String fragmentShader;
    private int mCurrentIndex;
    private int mLutTextureHandle;
    private HashMap<Integer, LutTextureNode> mLutTextureMap;
    private int mStrengthHandle;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class LutTextureNode {
        public float strength;
        public int texID;
        public boolean using;

        public LutTextureNode(int i, float f2, boolean z) {
            this.texID = i;
            this.using = z;
            this.strength = f2;
        }

        public String toString() {
            return "[texID:" + this.texID + ",strength:" + this.strength + ",using:" + this.using + "]";
        }
    }

    public GLLutFilter() {
        super(2);
        this.fragmentShader = "precision mediump float;\nuniform sampler2D sTexture;\nuniform sampler2D lutTexture;\nvarying vec2 vTextureCoord;\nuniform float strength;\nvoid main() {\n    vec4 inputTexColor = texture2D(sTexture, vTextureCoord);\n    float blueColor = inputTexColor.b * 63.0;\n    vec2 quad1;\n    quad1.y = floor(floor(blueColor) / 8.0);\n    quad1.x = floor(blueColor) - (quad1.y * 8.0);\n    vec2 quad2;\n    quad2.y = floor(ceil(blueColor) / 7.999);\n    quad2.x = ceil(blueColor) - (quad2.y * 8.0);\n    vec2 texturePos1;\n    texturePos1.x = (quad1.x * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * inputTexColor.r);\n    texturePos1.y = (quad1.y * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * inputTexColor.g);\n    vec2 texturePos2;\n    texturePos2.x = (quad2.x * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * inputTexColor.r);\n    texturePos2.y = (quad2.y * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * inputTexColor.g);\n    vec4 newColor1 = texture2D(lutTexture, texturePos1);\n    vec4 newColor2 = texture2D(lutTexture, texturePos2);\n    vec4 newColor = mix(newColor1, newColor2, fract(blueColor));\n    gl_FragColor = mix(inputTexColor, vec4(newColor.rgb, inputTexColor.w), strength);\n}";
        this.mLutTextureMap = new HashMap<>();
        this.mOrder = 15;
        TextureRenderLog.d(LOG_TAG, "new GLLutFilter,this:" + this);
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        HashMap hashMap;
        super.init(bundle);
        this.mStrengthHandle = GLES20.glGetUniformLocation(this.mProgram, TextureRenderKeys.KEY_IS_STRENGTH_FLOAT);
        this.mLutTextureHandle = GLES20.glGetUniformLocation(this.mProgram, "lutTexture");
        disableAllTextureNode();
        if (bundle.containsKey(TextureRenderKeys.KEY_IS_LUT_BITMAP)) {
            if (((Bitmap) ZeusTransformUtils.preCheckCast(bundle.getParcelable(TextureRenderKeys.KEY_IS_LUT_BITMAP), Bitmap.class, "com.byted.broadcast.lite")) != null) {
                addTextureNode(0, (Bitmap) ZeusTransformUtils.preCheckCast(bundle.getParcelable(TextureRenderKeys.KEY_IS_LUT_BITMAP), Bitmap.class, "com.byted.broadcast.lite"));
            }
        } else if (bundle.containsKey(TextureRenderKeys.KEY_IS_LUT_BITMAP_MULTI)) {
            HashMap hashMap2 = (HashMap) ZeusTransformUtils.preCheckCast(bundle.getSerializable(TextureRenderKeys.KEY_IS_LUT_BITMAP_MULTI), HashMap.class, "com.byted.broadcast.lite");
            if (hashMap2 != null) {
                Iterator it = hashMap2.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    addTextureNode(((Integer) ZeusTransformUtils.preCheckCast(entry.getKey(), Integer.class, "com.byted.broadcast.lite")).intValue(), (Bitmap) ZeusTransformUtils.preCheckCast(entry.getValue(), Bitmap.class, "com.byted.broadcast.lite"));
                }
            }
        } else {
            TextureRenderLog.d(LOG_TAG, "init no bitmap,this:" + this);
            return -1;
        }
        removeExtraTextureNode();
        if (bundle.containsKey(TextureRenderKeys.KEY_IS_STRENGTH_FLOAT)) {
            setAllLutStrength(bundle.getFloat(TextureRenderKeys.KEY_IS_STRENGTH_FLOAT));
        } else if (bundle.containsKey(TextureRenderKeys.KEY_IS_STRENGTH_MULTI_FLOAT) && (hashMap = (HashMap) ZeusTransformUtils.preCheckCast(bundle.getSerializable(TextureRenderKeys.KEY_IS_STRENGTH_MULTI_FLOAT), HashMap.class, "com.byted.broadcast.lite")) != null) {
            Iterator it2 = hashMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
                setLutStrength(((Integer) ZeusTransformUtils.preCheckCast(entry2.getKey(), Integer.class, "com.byted.broadcast.lite")).intValue(), ((Float) ZeusTransformUtils.preCheckCast(entry2.getValue(), Float.class, "com.byted.broadcast.lite")).floatValue());
            }
        }
        TextureRenderLog.d(LOG_TAG, "init:" + bundle.toString() + ",this:" + this + " LutMap:" + this.mLutTextureMap);
        return 0;
    }

    private void disableAllTextureNode() {
        Iterator<LutTextureNode> it = this.mLutTextureMap.values().iterator();
        while (it.hasNext()) {
            ((LutTextureNode) ZeusTransformUtils.preCheckCast(it.next(), LutTextureNode.class, "com.byted.broadcast.lite")).using = false;
        }
    }

    private void addTextureNode(int i, Bitmap bitmap) {
        LutTextureNode lutTextureNode = (LutTextureNode) ZeusTransformUtils.preCheckCast(this.mLutTextureMap.get(Integer.valueOf(i)), LutTextureNode.class, "com.byted.broadcast.lite");
        if (lutTextureNode == null) {
            Iterator<Map.Entry<Integer, LutTextureNode>> it = this.mLutTextureMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                LutTextureNode lutTextureNode2 = (LutTextureNode) ZeusTransformUtils.preCheckCast(entry.getValue(), LutTextureNode.class, "com.byted.broadcast.lite");
                if (!lutTextureNode2.using) {
                    this.mLutTextureMap.remove(entry.getKey());
                    this.mLutTextureMap.put(Integer.valueOf(i), lutTextureNode2);
                    setBitmap(lutTextureNode2.texID, bitmap);
                    return;
                }
            }
            LutTextureNode lutTextureNode3 = new LutTextureNode(TexGLUtils.genTexture(3553), 1.0f, true);
            setBitmap(lutTextureNode3.texID, bitmap);
            this.mLutTextureMap.put(Integer.valueOf(i), lutTextureNode3);
            return;
        }
        setBitmap(lutTextureNode.texID, bitmap);
        lutTextureNode.using = true;
    }

    private void removeExtraTextureNode() {
        Iterator<Map.Entry<Integer, LutTextureNode>> it = this.mLutTextureMap.entrySet().iterator();
        while (it.hasNext()) {
            LutTextureNode lutTextureNode = (LutTextureNode) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), LutTextureNode.class, "com.byted.broadcast.lite");
            if (!lutTextureNode.using) {
                TexGLUtils.deleteTexture(lutTextureNode.texID);
                it.remove();
            }
        }
    }

    private void setLutStrength(int i, float f2) {
        LutTextureNode lutTextureNode;
        if (f2 < 0.0f || f2 > 1.0f || (lutTextureNode = (LutTextureNode) ZeusTransformUtils.preCheckCast(this.mLutTextureMap.get(Integer.valueOf(i)), LutTextureNode.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        lutTextureNode.strength = f2;
    }

    private void setAllLutStrength(float f2) {
        if (f2 < 0.0f || f2 > 1.0f) {
            return;
        }
        Iterator<LutTextureNode> it = this.mLutTextureMap.values().iterator();
        while (it.hasNext()) {
            ((LutTextureNode) ZeusTransformUtils.preCheckCast(it.next(), LutTextureNode.class, "com.byted.broadcast.lite")).strength = f2;
        }
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        int i = 0;
        this.mCurrentIndex = 0;
        while (true) {
            this.mCurrentIndex = i;
            if (this.mCurrentIndex >= this.mLutTextureMap.size()) {
                return effectTexture;
            }
            if (((LutTextureNode) ZeusTransformUtils.preCheckCast(this.mLutTextureMap.get(Integer.valueOf(this.mCurrentIndex)), LutTextureNode.class, "com.byted.broadcast.lite")).strength > 0.0f) {
                effectTexture = super.process(effectTexture, frameBuffer);
            }
            i = this.mCurrentIndex + 1;
        }
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int onDrawFrameBefore() {
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, ((LutTextureNode) ZeusTransformUtils.preCheckCast(this.mLutTextureMap.get(Integer.valueOf(this.mCurrentIndex)), LutTextureNode.class, "com.byted.broadcast.lite")).texID);
        GLES20.glUniform1i(this.mLutTextureHandle, 1);
        GLES20.glUniform1f(this.mStrengthHandle, ((LutTextureNode) ZeusTransformUtils.preCheckCast(this.mLutTextureMap.get(Integer.valueOf(this.mCurrentIndex)), LutTextureNode.class, "com.byted.broadcast.lite")).strength);
        return 0;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public void setOption(int i, float f2) {
        if (i == 20) {
            setAllLutStrength(f2);
            TextureRenderLog.d(LOG_TAG, "set strength:" + f2 + ",this:" + this);
            return;
        }
        super.setOption(i, f2);
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public void setOption(Bundle bundle) {
        if (bundle != null && this.mEffectType == bundle.getInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE)) {
            TextureRenderLog.d(LOG_TAG, "setOption:" + bundle.toString() + ",this:" + this);
            int i = bundle.getInt(TextureRenderKeys.KEY_IS_ACTION);
            if (i != 20) {
                if (i == 22 && !this.mLutTextureMap.isEmpty()) {
                    Bitmap bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(bundle.getParcelable(TextureRenderKeys.KEY_IS_LUT_BITMAP), Bitmap.class, "com.byted.broadcast.lite");
                    if (bundle.containsKey("index")) {
                        LutTextureNode lutTextureNode = (LutTextureNode) ZeusTransformUtils.preCheckCast(this.mLutTextureMap.get(Integer.valueOf(bundle.getInt("index"))), LutTextureNode.class, "com.byted.broadcast.lite");
                        if (lutTextureNode != null) {
                            setBitmap(lutTextureNode.texID, bitmap);
                            return;
                        }
                        return;
                    }
                    setBitmap(((LutTextureNode) ZeusTransformUtils.preCheckCast(this.mLutTextureMap.get(0), LutTextureNode.class, "com.byted.broadcast.lite")).texID, bitmap);
                    return;
                }
                return;
            }
            if (bundle.containsKey("index")) {
                setLutStrength(bundle.getInt("index", 0), bundle.getFloat(TextureRenderKeys.KEY_IS_FLOAT_VALUE, -1.0f));
                return;
            } else {
                setAllLutStrength(bundle.getFloat(TextureRenderKeys.KEY_IS_FLOAT_VALUE, -1.0f));
                return;
            }
        }
        super.setOption(bundle);
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public String getStringOption(int i) {
        return i != 11001 ? super.getStringOption(i) : "precision mediump float;\nuniform sampler2D sTexture;\nuniform sampler2D lutTexture;\nvarying vec2 vTextureCoord;\nuniform float strength;\nvoid main() {\n    vec4 inputTexColor = texture2D(sTexture, vTextureCoord);\n    float blueColor = inputTexColor.b * 63.0;\n    vec2 quad1;\n    quad1.y = floor(floor(blueColor) / 8.0);\n    quad1.x = floor(blueColor) - (quad1.y * 8.0);\n    vec2 quad2;\n    quad2.y = floor(ceil(blueColor) / 7.999);\n    quad2.x = ceil(blueColor) - (quad2.y * 8.0);\n    vec2 texturePos1;\n    texturePos1.x = (quad1.x * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * inputTexColor.r);\n    texturePos1.y = (quad1.y * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * inputTexColor.g);\n    vec2 texturePos2;\n    texturePos2.x = (quad2.x * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * inputTexColor.r);\n    texturePos2.y = (quad2.y * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * inputTexColor.g);\n    vec4 newColor1 = texture2D(lutTexture, texturePos1);\n    vec4 newColor2 = texture2D(lutTexture, texturePos2);\n    vec4 newColor = mix(newColor1, newColor2, fract(blueColor));\n    gl_FragColor = mix(inputTexColor, vec4(newColor.rgb, inputTexColor.w), strength);\n}";
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public AbsEffect release() {
        disableAllTextureNode();
        removeExtraTextureNode();
        TextureRenderLog.d(LOG_TAG, "release,this:" + this);
        return super.release();
    }

    public void setBitmap(int i, Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        GLES20.glBindTexture(3553, i);
        GLUtils.texImage2D(3553, 0, bitmap, 0);
        TextureRenderLog.d(LOG_TAG, "setBitmap:" + bitmap + ",this:" + this);
    }
}
