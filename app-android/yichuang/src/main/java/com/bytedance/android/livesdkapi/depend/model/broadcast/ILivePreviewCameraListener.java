package com.bytedance.android.livesdkapi.depend.model.broadcast;

import kotlin.Metadata;

/* compiled from: ILivePreviewCameraListener.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdkapi/depend/model/broadcast/ILivePreviewCameraListener;", "", "closeCamera", "", "openCamera", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILivePreviewCameraListener {

    /* compiled from: ILivePreviewCameraListener.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class DefaultImpls {
        public static void closeCamera(ILivePreviewCameraListener iLivePreviewCameraListener) {
        }

        public static void openCamera(ILivePreviewCameraListener iLivePreviewCameraListener) {
        }
    }

    void closeCamera();

    void openCamera();
}
