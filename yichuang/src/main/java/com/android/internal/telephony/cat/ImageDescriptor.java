package com.android.internal.telephony.cat;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class ImageDescriptor {
    int mWidth = 0;
    int mHeight = 0;
    int mCodingScheme = 0;
    int mImageId = 0;
    int mHighOffset = 0;
    int mLowOffset = 0;
    int mLength = 0;

    ImageDescriptor() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ImageDescriptor parse(byte[] bArr, int i) {
        ImageDescriptor imageDescriptor = new ImageDescriptor();
        int i2 = i + 1;
        try {
            imageDescriptor.mWidth = bArr[i] & 255;
            imageDescriptor.mHeight = bArr[i2] & 255;
            imageDescriptor.mCodingScheme = bArr[i + 2] & 255;
            imageDescriptor.mImageId = ((bArr[i + 3] & 255) << 8) | (bArr[i + 4] & 255);
            imageDescriptor.mHighOffset = bArr[i + 5] & 255;
            imageDescriptor.mLowOffset = bArr[i + 6] & 255;
            imageDescriptor.mLength = (bArr[i + 8] & 255) | ((bArr[i + 7] & 255) << 8);
            CatLog.d("ImageDescriptor", "parse; Descriptor : " + imageDescriptor.mWidth + ", " + imageDescriptor.mHeight + ", " + imageDescriptor.mCodingScheme + ", 0x" + Integer.toHexString(imageDescriptor.mImageId) + ", " + imageDescriptor.mHighOffset + ", " + imageDescriptor.mLowOffset + ", " + imageDescriptor.mLength);
            return imageDescriptor;
        } catch (IndexOutOfBoundsException unused) {
            CatLog.d("ImageDescriptor", "parse; failed parsing image descriptor");
            return null;
        }
    }
}
