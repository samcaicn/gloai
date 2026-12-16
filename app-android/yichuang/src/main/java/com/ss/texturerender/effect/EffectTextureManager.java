package com.ss.texturerender.effect;

import android.opengl.GLES20;
import com.ss.texturerender.TexGLUtils;
import com.ss.texturerender.TextureRenderLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class EffectTextureManager {
    private static final String LOG_TAG = "TR_EffectTextureManager";
    private LinkedList<EffectTexture> mTextureList = new LinkedList<>();
    private int mMaxSize = 4;

    public EffectTexture genTexture(int i, int i2) {
        int texID;
        Iterator<EffectTexture> it = this.mTextureList.iterator();
        while (it.hasNext()) {
            EffectTexture effectTexture = (EffectTexture) ZeusTransformUtils.preCheckCast(it.next(), EffectTexture.class, "com.byted.broadcast.lite");
            if (i == effectTexture.getWidth() && i2 == effectTexture.getHeight()) {
                it.remove();
                return effectTexture;
            }
        }
        EffectTexture effectTexture2 = (EffectTexture) ZeusTransformUtils.preCheckCast(this.mTextureList.poll(), EffectTexture.class, "com.byted.broadcast.lite");
        if (effectTexture2 == null) {
            texID = TexGLUtils.genTexture(3553);
        } else {
            texID = effectTexture2.getTexID();
        }
        int i3 = texID;
        GLES20.glBindTexture(3553, i3);
        GLES20.glTexImage2D(3553, 0, 6408, i, i2, 0, 6408, 5121, null);
        EffectTexture effectTexture3 = new EffectTexture(this, i3, i, i2, 3553);
        TextureRenderLog.d(LOG_TAG, "genTexture:" + effectTexture3.toString());
        return effectTexture3;
    }

    public void onTextureReturn(EffectTexture effectTexture) {
        Iterator<EffectTexture> it = this.mTextureList.iterator();
        while (it.hasNext()) {
            if (effectTexture.isEqualTo((EffectTexture) ZeusTransformUtils.preCheckCast(it.next(), EffectTexture.class, "com.byted.broadcast.lite"))) {
                return;
            }
        }
        this.mTextureList.offer(effectTexture);
        while (this.mTextureList.size() > this.mMaxSize) {
            EffectTexture effectTexture2 = (EffectTexture) ZeusTransformUtils.preCheckCast(this.mTextureList.poll(), EffectTexture.class, "com.byted.broadcast.lite");
            TexGLUtils.deleteTexture(effectTexture2.getTexID());
            TextureRenderLog.d(LOG_TAG, "onTextureReturn delTex:" + effectTexture2);
        }
    }

    public void release() {
        while (!this.mTextureList.isEmpty()) {
            EffectTexture effectTexture = (EffectTexture) ZeusTransformUtils.preCheckCast(this.mTextureList.poll(), EffectTexture.class, "com.byted.broadcast.lite");
            TexGLUtils.deleteTexture(effectTexture.getTexID());
            TextureRenderLog.d(LOG_TAG, "release delTex:" + effectTexture);
        }
    }
}
