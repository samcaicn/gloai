package com.bytedance.android.dy.sdk.api.c2card.ad;

import android.content.Context;
import android.view.View;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public interface IHostC2CardInsertAd {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public interface AdListener {
        void onAdClick(View view, JSONObject jSONObject);

        void onAdShow(View view, JSONObject jSONObject);

        void onReportCPM(View view, JSONObject jSONObject);
    }

    View createView(Context context, int i);

    void onBind(View view, JSONObject jSONObject);

    void onUnBind(View view);

    void setAdEventListener(AdListener adListener);
}
