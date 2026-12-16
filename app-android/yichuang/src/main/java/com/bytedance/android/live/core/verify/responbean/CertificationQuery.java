package com.bytedance.android.live.core.verify.responbean;

import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CertificationQuery {
    public static final int NOT_PASSED = 0;
    public static final int PASSED = 1;

    @SerializedName("failed_reason")
    private String failedReason;

    @SerializedName("prompts_type")
    private int promptsType;

    @SerializedName("sdk_verified")
    private boolean sdkVerified;

    @SerializedName("use_manual_verify")
    private boolean useManualVerify;

    public boolean getSdkVerified() {
        return this.sdkVerified;
    }

    public boolean isUseManualVerify() {
        return this.useManualVerify;
    }

    public int getPromptsType() {
        return this.promptsType;
    }
}
