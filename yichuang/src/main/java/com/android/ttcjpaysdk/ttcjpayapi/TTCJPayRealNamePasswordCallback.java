package com.android.ttcjpaysdk.ttcjpayapi;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface TTCJPayRealNamePasswordCallback {
    void onSetPasswordResult(PasswordResult passwordResult);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum PasswordResult {
        SET_PASSWORD_SUCCESS,
        SET_PASSWORD_CANCEL;

        public static PasswordResult valueOf(String str) {
            return (PasswordResult) ZeusTransformUtils.preCheckCast(Enum.valueOf(PasswordResult.class, str), PasswordResult.class, "com.byted.broadcast.lite");
        }
    }
}
