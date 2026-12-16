package com.bytedance.android.livesdkapi.view;

import com.bytedance.android.livesdkapi.model.CropSeiData;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IVideoViewCropper {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface CropCallback {
        void resizeViewByCropper(boolean z, int i, int i2);

        boolean supportCrop();
    }

    CropSeiData currentCropSeiData();

    boolean isInteract();

    void onOrientationChanged(boolean z);

    void onSeiUpdate(long j, String str);

    void onSurfaceTextureUpdated(long j);
}
