package com.android.ttcjpaysdk.base.service;

import android.content.Context;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: ICJPayFastPayService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001JL\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH&J\b\u0010\u0010\u001a\u00020\u0003H&J \u0010\u0011\u001a\u00020\u00032\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007H&JL\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH&¨\u0006\u0013"}, d2 = {"Lcom/android/ttcjpaysdk/base/service/ICJPayFastPayService;", "Lcom/android/ttcjpaysdk/base/service/ICJPayService;", "fastPay", "", "context", "Landroid/content/Context;", "params", "", "", "ptcode", "heightInPx", "", "hostInfo", "Lorg/json/JSONObject;", "failureCallback", "Lcom/android/ttcjpaysdk/base/service/IFastPayFailureCallback;", "fastPayHideLoading", "fastPayOnlySendRequest", "fastPayShowLoading", "base-service_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ICJPayFastPayService extends ICJPayService {
    void fastPay(Context context, Map<String, String> params, String ptcode, int heightInPx, JSONObject hostInfo, IFastPayFailureCallback failureCallback);

    void fastPayHideLoading();

    void fastPayOnlySendRequest(Map<String, String> params);

    void fastPayShowLoading(Context context, Map<String, String> params, String ptcode, int heightInPx, JSONObject hostInfo, IFastPayFailureCallback failureCallback);
}
