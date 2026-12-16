package com.android.ttcjpaysdk.ttcjpayapi;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface TTCJPayRealNameAuthCallback {
    void onAuthResult(AuthResult authResult);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum AuthResult {
        AUTH_SUCCESS,
        AUTH_ERROR,
        AUTH_CANCEL,
        LOGOUT_ACCOUNT,
        AUTHORIZED,
        WITHOUT_REAL_NAME,
        QUERY_AUTH_INFO_ERROR;

        public static AuthResult valueOf(String str) {
            return (AuthResult) ZeusTransformUtils.preCheckCast(Enum.valueOf(AuthResult.class, str), AuthResult.class, "com.byted.broadcast.lite");
        }
    }
}
