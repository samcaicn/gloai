package android.widget;

import android.graphics.Rect;
import android.view.IViewExt;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IScrollBarDrawableExt {
    default void setScrollBarEffect(IViewExt effect) {
    }

    default void getDrawRect(Rect r) {
    }

    default int getThumbLength(int size, int thickness, int extent, int range) {
        return -1;
    }
}
