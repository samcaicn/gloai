package com.android.internal.util;

import android.content.Context;
import android.os.Handler;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IScreenshotHelperExt {
    default boolean takeScreenshotNeedReturn(Context context, int screenshotType, ScreenshotRequest screenshotRequest, Handler handler) {
        return false;
    }
}
