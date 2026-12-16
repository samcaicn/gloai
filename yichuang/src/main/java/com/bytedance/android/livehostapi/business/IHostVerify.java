package com.bytedance.android.livehostapi.business;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livehostapi.business.base.IBaseHostVerify;
import com.bytedance.android.livehostapi.business.depend.ICaptchaCallback;
import com.bytedance.android.livehostapi.business.depend.IHostReady;
import com.bytedance.android.livehostapi.business.depend.OnZhimaVerifyListener;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IHostVerify extends IService, IBaseHostVerify, IHostReady {
    public static final int VERIFY_REQUEST_CODE = 23456;

    void dismissCaptcha();

    int getResultCode();

    String getReturnUrl();

    Intent getVerifyActivityIntent(Context context);

    void showCaptcha(Activity activity, int i, ICaptchaCallback iCaptchaCallback);

    void verifyForStartLive(Activity activity, int i, String str);

    void verifyForStartLive(Activity activity, int i, String str, Bundle bundle);

    void zhimaVerify(Activity activity, Map<String, String> map, OnZhimaVerifyListener onZhimaVerifyListener);
}
