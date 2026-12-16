package com.bytedance.android.dy.sdk.api.series.listener;

import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public interface SeriesLightPlayerListener {
    void onPlayerComplete(Long l, Long l2, Map<String, Object> map);

    void onPlayerFailed(Long l, Long l2, Map<String, Object> map);

    void onPlayerPause(Long l, Long l2, Map<String, Object> map);

    void onPlayerProgress(Long l, Long l2, int i, Map<String, Object> map);

    void onPlayerRestart(Long l, Long l2, Map<String, Object> map);

    void onPlayerResume(Long l, Long l2, Map<String, Object> map);

    void onPlayerStart(Long l, Long l2, Map<String, Object> map);

    void onPlayerStop(Long l, Long l2, Map<String, Object> map);
}
