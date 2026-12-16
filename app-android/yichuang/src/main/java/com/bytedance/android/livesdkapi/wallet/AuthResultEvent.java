package com.bytedance.android.livesdkapi.wallet;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class AuthResultEvent {
    public static final String ALIPAY = "alipay";

    @Deprecated
    public static final String BANK = "credit_card";
    public static final String BANKCARD = "bankcard";
    public static final String WEIXIN = "weixin";
    private Exception e;
    private String platform;
    private boolean result;
    private boolean shouldShowToast;

    public AuthResultEvent(boolean z, String str, boolean z2) {
        this.result = z;
        this.platform = str;
        this.shouldShowToast = z2;
    }

    public AuthResultEvent(boolean z, String str, Exception exc) {
        this(z, str, false);
        this.e = exc;
    }

    public boolean isShouldShowToast() {
        return this.shouldShowToast;
    }

    public boolean getResult() {
        return this.result;
    }

    public String getPlatform() {
        return this.platform;
    }

    public Exception getException() {
        return this.e;
    }
}
