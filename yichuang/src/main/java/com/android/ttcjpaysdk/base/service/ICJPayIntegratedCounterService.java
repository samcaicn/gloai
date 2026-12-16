package com.android.ttcjpaysdk.base.service;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.android.ttcjpaysdk.base.service.bean.CJPayProcessInfoBean;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ICJPayIntegratedCounterService extends ICJPayService {
    public static final String INTENT_KEY_DATA_FROM_DY = "tt_cj_pay_data_from_dy";

    String getIntegratedCounterAppId();

    Map<String, String> getIntegratedCounterHttpData(Map<String, String> map, String str, String str2);

    Map<String, String> getIntegratedCounterHttpHeader(String str, String str2);

    String getIntegratedCounterMerchantId();

    String getIntegratedCounterUrl(String str, String str2);

    Object getIntegratedObserver();

    CJPayProcessInfoBean getProcessInfo();

    void preLoad();

    void setIntegratedObserver(Object obj);

    void startCounterActivity(Context context, String str, JSONObject jSONObject);

    void startOuterPayActivity(Activity activity, Uri uri, JSONObject jSONObject);
}
