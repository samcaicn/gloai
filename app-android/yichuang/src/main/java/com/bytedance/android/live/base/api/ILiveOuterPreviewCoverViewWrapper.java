package com.bytedance.android.live.base.api;

import android.view.View;
import com.bytedance.android.live.base.api.callback_.EmptyCallbackWrapper;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ILiveOuterPreviewCoverViewWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.live.base.api.ILiveOuterPreviewCoverView";

    void cancelAutoEnterGuide(boolean z);

    View getView();

    void onShow();

    void release();

    void setCustomBottomView(View view);

    void setOnDislikeCallback(EmptyCallbackWrapper emptyCallbackWrapper);

    void stream(String str);
}
