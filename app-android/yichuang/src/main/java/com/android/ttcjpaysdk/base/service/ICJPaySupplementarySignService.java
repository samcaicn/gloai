package com.android.ttcjpaysdk.base.service;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ICJPaySupplementarySignService extends ICJPayService {
    ICJPaySupplementarySignCallBack getCallBack();

    Fragment getFragment(int i, Bundle bundle, ICJPaySupplementarySignCallBack iCJPaySupplementarySignCallBack);

    boolean getIsQueryConnecting(Fragment fragment);

    void inOrOutWithAnimation(Fragment fragment, boolean z, boolean z2);

    void release();

    void startUpdateCardInfoActivity(Context context, JSONObject jSONObject, JSONObject jSONObject2, ICJPaySupplementarySignCallBack iCJPaySupplementarySignCallBack);
}
