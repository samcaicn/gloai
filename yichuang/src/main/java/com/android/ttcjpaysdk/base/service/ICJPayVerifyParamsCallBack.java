package com.android.ttcjpaysdk.base.service;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ICJPayVerifyParamsCallBack {
    String getAppId();

    String getBankName();

    String getButtonColor();

    String getCardNoMask();

    JSONObject getCardSignBizContentParams();

    String getCertificateType();

    JSONObject getCommonLogParams();

    View.OnClickListener getErrorDialogClickListener(int i, Dialog dialog, Activity activity, String str, String str2, String str3, View.OnClickListener onClickListener);

    JSONObject getHttpRiskInfo(boolean z);

    JSONObject getKeepDialogInfo();

    String getMerchantId();

    String getMethod();

    String getMobile();

    String getMobileMask();

    JSONObject getNoPwdPayInfo();

    int getNoPwdPayStyle();

    JSONObject getOneStepGuideInfoParams();

    JSONObject getPayInfo();

    String getPayUid();

    JSONObject getProcessInfo();

    int getQueryResultTimes();

    String getRealName();

    int getShowNoPwdButton();

    JSONObject getTopRightBtnInfo();

    JSONObject getTradeConfirmParams();

    String getTradeNo();

    String getTradeNoForOneStep();

    String getUid();

    boolean isBindCard();

    boolean isCardInactive();

    JSONObject parseTradeConfirmResponse(JSONObject jSONObject);
}
