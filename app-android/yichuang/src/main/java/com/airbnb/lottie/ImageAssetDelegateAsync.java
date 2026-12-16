package com.airbnb.lottie;

import android.graphics.Bitmap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ImageAssetDelegateAsync extends ImageAssetDelegate {
    void fetchBitmapAsync(LottieImageAsset lottieImageAsset, LottieCallback<Bitmap> lottieCallback);
}
