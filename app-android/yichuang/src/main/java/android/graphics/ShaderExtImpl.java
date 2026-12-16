package android.graphics;

import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ShaderExtImpl implements IShaderExt {
    private Shader mShader;

    public ShaderExtImpl(Object base) {
        this.mShader = (Shader) base;
    }

    public void setColors(long[] color) {
        if (this.mShader instanceof LinearGradient) {
            ((LinearGradient) this.mShader).getWrapper().setColorLongs(color);
            this.mShader.discardNativeInstance();
        } else if (this.mShader instanceof SweepGradient) {
            ((SweepGradient) this.mShader).getWrapper().setColorLongs(color);
            this.mShader.discardNativeInstance();
        } else if (this.mShader instanceof RadialGradient) {
            ((RadialGradient) this.mShader).getWrapper().setColorLongs(color);
            this.mShader.discardNativeInstance();
        }
    }

    public long[] getColorLongs() {
        if (this.mShader instanceof LinearGradient) {
            return ((LinearGradient) this.mShader).getWrapper().getColorLongs();
        }
        if (this.mShader instanceof SweepGradient) {
            return ((SweepGradient) this.mShader).getWrapper().getColorLongs();
        }
        if (this.mShader instanceof RadialGradient) {
            return ((RadialGradient) this.mShader).getWrapper().getColorLongs();
        }
        return null;
    }

    public List<long[]> getComposeShaderColor() {
        if (this.mShader instanceof ComposeShader) {
            Shader shaderA = ((ComposeShader) this.mShader).getWrapper().getShaderA();
            Shader shaderB = ((ComposeShader) this.mShader).getWrapper().getShaderB();
            return getComposeShaderColor(shaderA, shaderB);
        }
        return null;
    }

    private List<long[]> getComposeShaderColor(Shader shaderA, Shader shaderB) {
        List<long[]> colors = new ArrayList<>();
        if (shaderA != null && shaderA.mShaderExt != null && shaderB != null && shaderB.mShaderExt != null) {
            colors.add(shaderA.mShaderExt.getColorLongs());
            colors.add(shaderB.mShaderExt.getColorLongs());
        }
        return colors;
    }

    public void setComposeShaderColor(List<long[]> color) {
        if (this.mShader instanceof ComposeShader) {
            Shader shaderA = ((ComposeShader) this.mShader).getWrapper().getShaderA();
            Shader shaderB = ((ComposeShader) this.mShader).getWrapper().getShaderB();
            setComposeShaderColor(shaderA, shaderB, color);
        }
    }

    private void setComposeShaderColor(Shader shaderA, Shader shaderB, List<long[]> color) {
        if (color != null && color.size() == 2 && shaderA != null && shaderA.mShaderExt != null && shaderB != null && shaderB.mShaderExt != null) {
            shaderA.mShaderExt.setColors(color.get(0));
            shaderB.mShaderExt.setColors(color.get(1));
            this.mShader.discardNativeInstance();
        }
    }
}
