package com.ss.texturerender.effect;

import android.os.Bundle;
import com.ss.texturerender.TextureRenderer;
import com.ss.texturerender.VideoSurfaceTexture;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class AbsEffect {
    public static final int MAX_ORDER = 100;
    public static final int OPTION_EFFECT_FLOATARRAY_TEXTURE_VERTICES = 13000;
    public static final int OPTION_EFFECT_INT_MAX_HEIGHT = 10002;
    public static final int OPTION_EFFECT_INT_MAX_WIDTH = 10001;
    public static final int OPTION_EFFECT_INT_NEED_CLEAR_BEFORE_DRAW = 10010;
    public static final int OPTION_EFFECT_INT_ORDER = 10011;
    public static final int OPTION_EFFECT_INT_POWER_LEVEL = 10003;
    public static final int OPTION_EFFECT_INT_TEXTURE_TARGET_IN = 10004;
    public static final int OPTION_EFFECT_INT_TYPE = 10005;
    public static final int OPTION_EFFECT_INT_VIEWPORT_HEIGHT = 10007;
    public static final int OPTION_EFFECT_INT_VIEWPORT_WIDTH = 10006;
    public static final int OPTION_EFFECT_INT_VIEWPORT_X = 10008;
    public static final int OPTION_EFFECT_INT_VIEWPORT_Y = 10009;
    public static final int OPTION_EFFECT_STR_FRAGMENT_SHADER = 11001;
    public static final int OPTION_EFFECT_STR_VERTEX_SHADER = 11000;
    protected Bundle mBundle;
    protected int mEffectType;
    protected int mInTextureTarget;
    protected AbsEffect mNext;
    protected int mOrder;
    protected TextureRenderer mParentRender;
    protected AbsEffect mPrevious;
    protected VideoSurfaceTexture mSurfaceTexture;

    public String getStringOption(int i) {
        return "";
    }

    public abstract EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer);

    public AbsEffect(int i) {
        this.mEffectType = i;
    }

    public int init(Bundle bundle) {
        this.mBundle = bundle;
        return 0;
    }

    public void insertEffect(AbsEffect absEffect) {
        int i = absEffect.mOrder;
        if (i <= this.mOrder) {
            AbsEffect absEffect2 = this.mNext;
            if (absEffect2 == null) {
                this.mNext = absEffect;
                absEffect.mPrevious = this;
                return;
            } else {
                if (absEffect2.mOrder >= i) {
                    absEffect2.insertEffect(absEffect);
                    return;
                }
                absEffect.mPrevious = this;
                absEffect.mNext = absEffect2;
                this.mNext.mPrevious = absEffect;
                this.mNext = absEffect;
                return;
            }
        }
        AbsEffect absEffect3 = this.mPrevious;
        if (absEffect3 == null) {
            this.mPrevious = absEffect;
            absEffect.mNext = this;
        } else {
            if (absEffect3.mOrder >= i) {
                absEffect3.mNext = absEffect;
                absEffect.mPrevious = absEffect3;
                absEffect.mNext = this;
                this.mPrevious = absEffect;
                return;
            }
            absEffect3.insertEffect(absEffect);
        }
    }

    public void removeEffect() {
        AbsEffect absEffect = this.mPrevious;
        if (absEffect != null) {
            absEffect.mNext = this.mNext;
        }
        AbsEffect absEffect2 = this.mNext;
        if (absEffect2 != null) {
            absEffect2.mPrevious = absEffect;
        }
        this.mNext = null;
        this.mPrevious = null;
    }

    public void setOption(int i, int i2) {
        AbsEffect absEffect;
        if (i == 10011) {
            this.mOrder = i2;
            AbsEffect absEffect2 = this.mPrevious;
            if ((absEffect2 == null || i2 <= absEffect2.mOrder) && ((absEffect = this.mNext) == null || i2 >= absEffect.mOrder)) {
                return;
            }
            removeEffect();
            insertEffect(this);
            return;
        }
        AbsEffect absEffect3 = this.mNext;
        if (absEffect3 != null) {
            absEffect3.setOption(i, i2);
        }
    }

    public void setOption(int i, float f2) {
        AbsEffect absEffect = this.mNext;
        if (absEffect != null) {
            absEffect.setOption(i, f2);
        }
    }

    public void setOption(int i, float[] fArr) {
        AbsEffect absEffect = this.mNext;
        if (absEffect != null) {
            absEffect.setOption(i, fArr);
        }
    }

    public void setOption(Bundle bundle) {
        AbsEffect absEffect = this.mNext;
        if (absEffect != null) {
            absEffect.setOption(bundle);
        }
    }

    public void setSurfaceTexture(VideoSurfaceTexture videoSurfaceTexture) {
        this.mSurfaceTexture = videoSurfaceTexture;
    }

    public void setParentRender(TextureRenderer textureRenderer) {
        this.mParentRender = textureRenderer;
    }

    public int getIntOption(int i) {
        if (i == 10004) {
            return this.mInTextureTarget;
        }
        if (i == 10005) {
            return this.mEffectType;
        }
        if (i != 10011) {
            return -1;
        }
        return this.mOrder;
    }

    public AbsEffect getPreviousEffect() {
        return this.mPrevious;
    }

    public AbsEffect getNextEffect() {
        return this.mNext;
    }

    public AbsEffect release() {
        AbsEffect absEffect = this.mNext;
        removeEffect();
        return absEffect;
    }

    public Bundle getInitBundle() {
        return this.mBundle;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[");
        sb.append(this.mOrder);
        sb.append("]->");
        AbsEffect absEffect = this.mNext;
        sb.append(absEffect != null ? absEffect.toString() : "end");
        return sb.toString();
    }
}
