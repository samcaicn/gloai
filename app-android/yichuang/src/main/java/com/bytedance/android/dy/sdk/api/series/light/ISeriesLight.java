package com.bytedance.android.dy.sdk.api.series.light;

import com.bytedance.android.dy.sdk.api.base.CommonErrorInfo;
import com.bytedance.android.dy.sdk.api.base.VideoCommonCallback;
import com.bytedance.android.dy.sdk.api.series.model.OpenSeriesDetail;
import com.bytedance.android.dy.sdk.api.series.model.SeriesLightManagerConfig;
import com.bytedance.android.dy.sdk.api.series.model.SeriesLightViewConfig;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public interface ISeriesLight {
    ISeriesLightLayout createSeriesLightView(SeriesLightViewConfig seriesLightViewConfig);

    @Deprecated
    void getSeriesDetail(Long l, int i, int i2, int i3, String str, VideoCommonCallback<OpenSeriesDetail, String> videoCommonCallback);

    void getSeriesDetail(Long l, int i, int i2, String str, VideoCommonCallback<OpenSeriesDetail, CommonErrorInfo> videoCommonCallback);

    ISeriesLightManager initSeriesLight(SeriesLightManagerConfig seriesLightManagerConfig);
}
