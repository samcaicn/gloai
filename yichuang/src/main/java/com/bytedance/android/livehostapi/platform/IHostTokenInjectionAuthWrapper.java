package com.bytedance.android.livehostapi.platform;

import android.app.Activity;
import com.bytedance.android.live.base.IService;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IHostTokenInjectionAuthWrapper extends IService {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.livehostapi.platform.IHostTokenInjectionAuth";

    TokenInfoWrapper getTokenInfo();

    boolean isLogin();

    void onTokenInvalid(TokenInfoWrapper tokenInfoWrapper, TokenRefreshCallbackWrapper tokenRefreshCallbackWrapper, Activity activity, Map<String, String> map);
}
