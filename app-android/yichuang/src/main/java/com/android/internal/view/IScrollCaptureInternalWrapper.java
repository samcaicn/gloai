package com.android.internal.view;

import android.view.View;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IScrollCaptureInternalWrapper {
    default IScrollCaptureInternalExt getExtImpl() {
        return IScrollCaptureInternalExt.DEFAULT;
    }

    default int detectScrollingType(View view) {
        return 0;
    }
}
