package com.bytedance.android.dy.sdk.api.series.light;

import android.view.View;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public interface ISeriesLightLayout {
    void bind(long j, long j2, int i);

    View getView();

    boolean isPlaying();

    void pause();

    void pauseOrPlay();

    void play();

    void selected();

    void setSpeed(float f);

    void unBind();

    void unSelected();
}
