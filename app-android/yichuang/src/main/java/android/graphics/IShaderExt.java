package android.graphics;

import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IShaderExt {
    default void setColors(long[] color) {
    }

    default long[] getColorLongs() {
        return null;
    }

    default List<long[]> getComposeShaderColor() {
        return null;
    }

    default void setComposeShaderColor(List<long[]> color) {
    }
}
