package android.widget;

import android.widget.ImageView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IImageViewExt {
    default ImageView.ScaleType modifyScaleType(ImageView.ScaleType scaleType) {
        return scaleType;
    }
}
