package com.bytedance.android.livesdkapi.depend.model.broadcast;

import kotlin.Metadata;

/* compiled from: ILivePreviewContainerBaseListener.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdkapi/depend/model/broadcast/ILivePreviewContainerBaseListener;", "", "onBottomTabShowingChange", "", "show", "", "onCloseButtonClick", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILivePreviewContainerBaseListener {

    /* compiled from: ILivePreviewContainerBaseListener.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class DefaultImpls {
        public static void onBottomTabShowingChange(ILivePreviewContainerBaseListener iLivePreviewContainerBaseListener, boolean z) {
        }

        public static void onCloseButtonClick(ILivePreviewContainerBaseListener iLivePreviewContainerBaseListener) {
        }
    }

    void onBottomTabShowingChange(boolean show);

    void onCloseButtonClick();
}
