package com.bytedance.android.dy.sdk.api.series;

import android.app.Activity;
import android.util.Pair;
import android.view.View;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public interface AoSeriesPlayConfig {
    int getAdUnLockNum(Long l, int i, int i2, int i3, int i4);

    int getDefaultLockIndex(Long l, int i);

    String getHostUid();

    Pair<Integer, Integer> getLockIndexAndUnLockNum(Long l);

    View getPayDialogView(JSONObject jSONObject, AoSeriesPayResultCallback aoSeriesPayResultCallback);

    boolean isAutoShowSeriesPayDialog();

    void showAd(Activity activity, AoSeriesAdListener aoSeriesAdListener);
}
