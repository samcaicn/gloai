package com.bytedance.android.dy.sdk.api.series.light;

import com.bytedance.android.dy.sdk.api.feed.api.ILifeCycleInterface;
import com.bytedance.android.dy.sdk.api.series.model.SeriesUnlockResult;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public interface ISeriesLightManager extends ILifeCycleInterface {
    void deliverHiddenChanged(boolean z);

    boolean reportCpmForDraw(long j, long j2, int i, int i2, int i3);

    void seekTo(int i);

    SeriesUnlockResult unlockAllEpisodes(long j, boolean z);

    SeriesUnlockResult unlockSeries(long j, int i, int i2, int i3, int i4);

    @Deprecated
    boolean unlockSeries(long j, int i, int i2, int i3);
}
