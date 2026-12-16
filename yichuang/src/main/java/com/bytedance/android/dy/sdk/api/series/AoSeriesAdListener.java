package com.bytedance.android.dy.sdk.api.series;

import android.os.Bundle;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public interface AoSeriesAdListener {
    void onAdClose();

    void onAdShow();

    void onAdVideoBarClick();

    void onLoadRewardVideoError();

    void onRewardArrived(boolean z, int i, int i2, int i3, Bundle bundle);

    void onSkippedVideo();

    void onVideoComplete();

    void onVideoError();
}
