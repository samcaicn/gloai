package com.oplus.wrapper.media;

import android.media.Image;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ImageReader {
    private final android.media.ImageReader mImageReader;

    public ImageReader(android.media.ImageReader imageReader) {
        this.mImageReader = imageReader;
    }

    public void detachImage(Image image) {
        this.mImageReader.detachImage(image);
    }
}
