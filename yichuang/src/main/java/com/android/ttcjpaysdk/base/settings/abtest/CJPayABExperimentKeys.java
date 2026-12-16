package com.android.ttcjpaysdk.base.settings.abtest;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.JvmStatic;
import kotlin.n;
import kotlin.t;

/* compiled from: CJPayABExperiment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010$\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010$R\"\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0002\u001a\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\n\u0010\u0002\u001a\u0004\b\u000b\u0010\bR\"\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u0002\u001a\u0004\b\u000e\u0010\bR\"\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0002\u001a\u0004\b\u000f\u0010\bR\"\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0002\u001a\u0004\b\u0013\u0010\bR\"\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0002\u001a\u0004\b\u0016\u0010\bR\"\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0002\u001a\u0004\b\u0019\u0010\bR\"\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0002\u001a\u0004\b\u001c\u0010\bR\"\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0002\u001a\u0004\b\u001f\u0010\bR\"\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\u0002\u001a\u0004\b\"\u0010\b¨\u0006%"}, d2 = {"Lcom/android/ttcjpaysdk/base/settings/abtest/CJPayABExperimentKeys;", "", "()V", "cjPayBindCardKeepDialog", "Lcom/android/ttcjpaysdk/base/settings/abtest/CJPayExperimentValue;", "", "cjPayBindCardKeepDialog$annotations", "getCjPayBindCardKeepDialog", "()Lcom/android/ttcjpaysdk/base/settings/abtest/CJPayExperimentValue;", "cjPayQuickBindFront", "cjPayQuickBindFront$annotations", "getCjPayQuickBindFront", "inpayNoPwdGuide", "inpayNoPwdGuide$annotations", "getInpayNoPwdGuide", "isShowFollowDyPay", "isShowFollowDyPay$annotations", "newUserQuickBindCard", "newUserQuickBindCard$annotations", "getNewUserQuickBindCard", "noiseReduction", "noiseReduction$annotations", "getNoiseReduction", "passwordKeyboardViewWithInsurance", "passwordKeyboardViewWithInsurance$annotations", "getPasswordKeyboardViewWithInsurance", "quickBindCardTestA", "quickBindCardTestA$annotations", "getQuickBindCardTestA", "quickBindCardTestB", "quickBindCardTestB$annotations", "getQuickBindCardTestB", "twoRealNameAuth", "twoRealNameAuth$annotations", "getTwoRealNameAuth", "getALLExperimentWithoutExposure", "", "base-settings_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayABExperimentKeys {
    public static final CJPayABExperimentKeys INSTANCE = new CJPayABExperimentKeys();
    private static final CJPayExperimentValue<String> cjPayQuickBindFront = new CJPayExperimentValue<>("cjpay_quickbind_front", String.class, "0");
    private static final CJPayExperimentValue<String> inpayNoPwdGuide = new CJPayExperimentValue<>("cjpay_inpay_no_pwd_guide", String.class, "0");
    private static final CJPayExperimentValue<String> passwordKeyboardViewWithInsurance = new CJPayExperimentValue<>("cjpay_password_keyboard_view_with_insurance", String.class, "disable");
    private static final CJPayExperimentValue<String> newUserQuickBindCard = new CJPayExperimentValue<>("cjpay_quickbind_style", String.class, "old");

    @CJPaySettingPanel(option = {"0: 线上样式", "1: 安全挽留-系统样式", "3: 优惠挽留-系统样式", "4: 安全挽留-系统样式", "8: 安全关注卡片"}, value = "优化绑卡挽留弹窗")
    private static final CJPayExperimentValue<String> cjPayBindCardKeepDialog = new CJPayExperimentValue<>("cjpay_bind_card_keep_dialog", String.class, "0");
    private static final CJPayExperimentValue<String> isShowFollowDyPay = new CJPayExperimentValue<>("cjpay_follow_dy_account", String.class, "dismiss");

    @CJPaySettingPanel(option = {"0: 不降噪", "1: 降噪"}, value = "UI 降噪")
    private static final CJPayExperimentValue<String> noiseReduction = new CJPayExperimentValue<>("cjpay_payment_process_noise_reduction", String.class, "0");

    @CJPaySettingPanel(option = {"old: 线上流程", "new: 新流程"}, value = "二要素实名授权全流程优化")
    private static final CJPayExperimentValue<String> twoRealNameAuth = new CJPayExperimentValue<>("cjpay_2_real_name_auth", String.class, "old");

    @CJPaySettingPanel(option = {"0: 线上流程", "1: 一键绑卡选择卡类型弹板形式", "2: 一键绑卡选择卡类型全屏形式"}, value = "一键绑卡流程优化，经绑卡首页和我的银行卡进入一键绑卡时")
    private static final CJPayExperimentValue<String> quickBindCardTestA = new CJPayExperimentValue<>("cjpay_quick_bind_test_a", String.class, "0");

    @CJPaySettingPanel(option = {"0: 线上流程", "1: 一键绑卡选择卡类型全屏形式"}, value = "一键绑卡流程优化，非经绑卡首页和我的银行卡进入一键绑卡时")
    private static final CJPayExperimentValue<String> quickBindCardTestB = new CJPayExperimentValue<>("cjpay_quick_bind_test_b", String.class, "0");

    @JvmStatic
    public static /* synthetic */ void cjPayBindCardKeepDialog$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void cjPayQuickBindFront$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void inpayNoPwdGuide$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void isShowFollowDyPay$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void newUserQuickBindCard$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void noiseReduction$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void passwordKeyboardViewWithInsurance$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void quickBindCardTestA$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void quickBindCardTestB$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void twoRealNameAuth$annotations() {
    }

    private CJPayABExperimentKeys() {
    }

    public static final CJPayExperimentValue<String> getCjPayQuickBindFront() {
        return cjPayQuickBindFront;
    }

    public static final CJPayExperimentValue<String> getInpayNoPwdGuide() {
        return inpayNoPwdGuide;
    }

    public static final CJPayExperimentValue<String> getPasswordKeyboardViewWithInsurance() {
        return passwordKeyboardViewWithInsurance;
    }

    public static final CJPayExperimentValue<String> getNewUserQuickBindCard() {
        return newUserQuickBindCard;
    }

    public static final CJPayExperimentValue<String> getCjPayBindCardKeepDialog() {
        return cjPayBindCardKeepDialog;
    }

    public static final CJPayExperimentValue<String> isShowFollowDyPay() {
        return isShowFollowDyPay;
    }

    public static final CJPayExperimentValue<String> getNoiseReduction() {
        return noiseReduction;
    }

    public static final CJPayExperimentValue<String> getTwoRealNameAuth() {
        return twoRealNameAuth;
    }

    public static final CJPayExperimentValue<String> getQuickBindCardTestA() {
        return quickBindCardTestA;
    }

    public static final CJPayExperimentValue<String> getQuickBindCardTestB() {
        return quickBindCardTestB;
    }

    public final Map<String, Object> getALLExperimentWithoutExposure() {
        CJPayExperimentValue<String> cJPayExperimentValue = cjPayQuickBindFront;
        CJPayExperimentValue<String> cJPayExperimentValue2 = newUserQuickBindCard;
        CJPayExperimentValue<String> cJPayExperimentValue3 = twoRealNameAuth;
        CJPayExperimentValue<String> cJPayExperimentValue4 = quickBindCardTestA;
        CJPayExperimentValue<String> cJPayExperimentValue5 = quickBindCardTestB;
        return ak.a(new n[]{t.a(cJPayExperimentValue.getKey(), cJPayExperimentValue.value(false)), t.a(cJPayExperimentValue2.getKey(), cJPayExperimentValue2.value(false)), t.a(cJPayExperimentValue3.getKey(), cJPayExperimentValue3.value(false)), t.a(cJPayExperimentValue4.getKey(), cJPayExperimentValue4.value(false)), t.a(cJPayExperimentValue5.getKey(), cJPayExperimentValue5.value(false))});
    }
}
