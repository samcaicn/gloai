package com.bytedance.android.dy.sdk.api.series.ad;

import android.content.Context;
import android.view.View;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public interface IHostSeriesInsertAd {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public interface AdListener {
        void onAdClick(View view, JSONObject jSONObject);

        void onAdShow(View view, JSONObject jSONObject);

        void onPlayComplete(View view, JSONObject jSONObject);

        void onPlayPause(View view, JSONObject jSONObject);

        void onPlayResume(View view, JSONObject jSONObject);

        void onPlayStart(View view, JSONObject jSONObject);

        void onPlayStop(View view, JSONObject jSONObject);

        void onReportCPM(View view, JSONObject jSONObject);
    }

    View createView(Context context);

    void onBind(View view, JSONObject jSONObject);

    void onSelected();

    void onUnBind(View view);

    void onUnSelected();

    void setAdEventListener(AdListener adListener);
}
