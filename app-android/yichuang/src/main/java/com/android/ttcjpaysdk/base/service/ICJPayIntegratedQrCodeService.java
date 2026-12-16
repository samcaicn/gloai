package com.android.ttcjpaysdk.base.service;

import androidx.fragment.app.Fragment;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ICJPayIntegratedQrCodeService extends ICJPayService {
    Fragment getFragment();

    void release();

    void setCallBack(ICJPayIntegratedQrCodeServiceCallback iCJPayIntegratedQrCodeServiceCallback);

    void setOutAnim(int i);
}
