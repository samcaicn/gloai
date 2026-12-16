package com.android.ttcjpaysdk.base.theme;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.app.AppCompatDelegate;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.h5.jsb.CJJSBModule;
import com.android.ttcjpaysdk.base.settings.CJPaySettingsManager;
import com.android.ttcjpaysdk.base.statusbar.CJPayImmersedStatusBarUtils;
import com.android.ttcjpaysdk.integrated.counter.CJPayBaseConstant;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayThemeManager {
    public static final String THEME_TYPE_DARK = "dark";
    public static final String THEME_TYPE_LARK = "lark";
    public static final String THEME_TYPE_LIGHT = "light";
    public static List<String> defaultMultipleThemeForH5Paths = new ArrayList() { // from class: com.android.ttcjpaysdk.base.theme.CJPayThemeManager.1
        {
            add("/usercenter/paymng");
            add("/usercenter/member/info");
            add("/cardbind/personal/info");
            add("/usercenter/paymng/mobilepass");
            add(CJJSBModule.TT_CJ_PAY_BANK_CARD_URL);
            add("/usercenter/cards/detail");
            add("/usercenter/help/walletFaq");
            add("/activity/protocol/usercenter/help/protocol");
            add("/activity/protocol/year");
            add("/activity/protocol/account");
            add("/activity/protocol/cancelAccount");
            add("/activity/protocol/privacy");
            add("/activity/protocol/psbc");
            add("/activity/protocol/quickpay");
            add("/activity/protocol/auth");
            add("/activity/protocol/CMB");
            add("/activity/protocol/hzAccount");
            add("/activity/protocol/sms");
            add("/cashdesk_withdraw");
            add("/cashdesk_withdraw/error");
            add("/cashdesk_withdraw/orderStatus");
            add("/cashdesk_withdraw/alipaybind");
            add("/cashdesk_withdraw/faq");
            add("/cashdesk_withdraw/recordList");
            add("/usercenter/balance/detail");
            add("/usercenter/balance/list");
            add("/usercenter/paymng/protocol");
            add("/cashdesk_withdraw/balance");
            add("/usercenter/bindphone/relationInfo");
            add("/usercenter/home");
            add("/usercenter/balance/list");
            add("/usercenter/balance/detail");
            add("/usercenter/member");
            add(CJJSBModule.TT_CJ_PAY_BANK_CARD_URL);
            add("/usercenter/cards/detail");
            add("/usercenter/paymng");
            add("/finance_union_passport");
            add("/usercenter/bindphone/confirmIdentity");
            add("/cashdesk/balance_recharge");
            add("/withdraw/faq");
        }
    };
    public static CJPayThemeManager instance;
    private ThemeInfo mThemeInfo;
    private HashMap<String, String> mThemeMap = new HashMap<>();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class AgreementTextInfo {
        public String textColor = "#04498D";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class ButtonInfo {
        public String startBgColor = CJPayColorConstants.CJ_PAY_RED;
        public String endBgColor = CJPayColorConstants.CJ_PAY_RED;
        public String disableStartBgColor = "#4D8F8E8F";
        public String disableEndBgColor = "#4D8F8E8F";
        public String textColor = "#FFFFFF";
        public String corner = "2";
        public double disableAlpha = 0.5d;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class CheckBoxInfo {
        public String bgColor = CJPayColorConstants.CJ_PAY_RED;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class CursorInfo {
        public String cursorColor = CJPayColorConstants.CJ_PAY_RED;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class LinkTextInfo {
        public String textColor = CJPayColorConstants.CJ_PAY_RED;
    }

    private CJPayThemeManager() {
    }

    public static CJPayThemeManager getInstance() {
        if (instance == null) {
            synchronized (CJPayThemeManager.class) {
                if (instance == null) {
                    instance = new CJPayThemeManager();
                }
            }
        }
        return instance;
    }

    public void applyStyle(Activity activity, boolean z, boolean z2) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (z) {
            String str = CJPayHostInfo.inheritTheme;
            if (!TextUtils.isEmpty(str)) {
                if ("light".equals(str)) {
                    setTheme(activity2, "light", z2);
                    return;
                } else if ("dark".equals(str)) {
                    setTheme(activity2, "dark", z2);
                    return;
                } else {
                    setTheme(activity2, "light", z2);
                    return;
                }
            }
            if (CJPayHostInfo.isFollowSystemTheme) {
                if (AppCompatDelegate.getDefaultNightMode() == 2) {
                    setTheme(activity2, "dark", z2);
                    return;
                } else if (AppCompatDelegate.getDefaultNightMode() == 1) {
                    setTheme(activity2, "light", z2);
                    return;
                } else {
                    setTheme(activity2, "light", z2);
                    return;
                }
            }
            ThemeInfo themeInfo = getThemeInfo();
            if (themeInfo != null) {
                String str2 = themeInfo.themeType;
                if ("light".equals(str2)) {
                    setTheme(activity2, "light", z2);
                    return;
                }
                if ("dark".equals(str2)) {
                    setTheme(activity2, "dark", z2);
                    return;
                } else if (THEME_TYPE_LARK.equals(str2)) {
                    setTheme(activity2, THEME_TYPE_LARK, z2);
                    return;
                } else {
                    setTheme(activity2, "light", z2);
                    return;
                }
            }
            if (isDouYin()) {
                setTheme(activity2, "dark", z2);
                return;
            } else {
                setTheme(activity2, "light", z2);
                return;
            }
        }
        setTheme(activity2, "light", z2);
    }

    private void setTheme(Activity activity, String str, boolean z) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case 3075958:
                if (str.equals("dark")) {
                    c2 = 0;
                    break;
                }
                break;
            case 3314286:
                if (str.equals(THEME_TYPE_LARK)) {
                    c2 = 1;
                    break;
                }
                break;
            case 102970646:
                if (str.equals("light")) {
                    c2 = 2;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                if (z) {
                    activity2.setTheme(ZeusTransformUtils.mapRes(R.style.CJ_Pay_Swipe_Theme_Dark, "style", "CJ_Pay_Swipe_Theme_Dark"));
                } else {
                    activity2.setTheme(ZeusTransformUtils.mapRes(R.style.CJ_Pay_Theme_Dark, "style", "CJ_Pay_Theme_Dark"));
                }
                this.mThemeMap.put(activity2.getClass().getName(), "dark");
                return;
            case 1:
                if (z) {
                    activity2.setTheme(ZeusTransformUtils.mapRes(R.style.CJ_Pay_Swipe_Theme_Lark, "style", "CJ_Pay_Swipe_Theme_Lark"));
                } else {
                    activity2.setTheme(ZeusTransformUtils.mapRes(R.style.CJ_Pay_Theme_Lark, "style", "CJ_Pay_Theme_Lark"));
                }
                this.mThemeMap.put(activity2.getClass().getName(), THEME_TYPE_LARK);
                return;
            case 2:
                if (z) {
                    activity2.setTheme(ZeusTransformUtils.mapRes(R.style.CJ_Pay_Swipe_Theme_Light, "style", "CJ_Pay_Swipe_Theme_Light"));
                } else {
                    activity2.setTheme(ZeusTransformUtils.mapRes(R.style.CJ_Pay_Theme_Light, "style", "CJ_Pay_Theme_Light"));
                }
                this.mThemeMap.put(activity2.getClass().getName(), "light");
                return;
            default:
                if (z) {
                    activity2.setTheme(ZeusTransformUtils.mapRes(R.style.CJ_Pay_Swipe_Theme_Light, "style", "CJ_Pay_Swipe_Theme_Light"));
                } else {
                    activity2.setTheme(ZeusTransformUtils.mapRes(R.style.CJ_Pay_Theme_Light, "style", "CJ_Pay_Theme_Light"));
                }
                this.mThemeMap.put(activity2.getClass().getName(), "light");
                return;
        }
    }

    public void setStatusBar(Activity activity, View view, boolean z) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (z) {
            String str = CJPayHostInfo.inheritTheme;
            if (!TextUtils.isEmpty(str)) {
                if ("light".equals(str)) {
                    CJPayImmersedStatusBarUtils.adjustStatusBarLightMode(activity2, view, true);
                } else if ("dark".equals(str)) {
                    CJPayImmersedStatusBarUtils.adjustStatusBarLightMode(activity2, view, false);
                }
            } else if (CJPayHostInfo.isFollowSystemTheme) {
                if (AppCompatDelegate.getDefaultNightMode() == 2) {
                    CJPayImmersedStatusBarUtils.adjustStatusBarLightMode(activity2, view, false);
                } else if (AppCompatDelegate.getDefaultNightMode() == 1) {
                    CJPayImmersedStatusBarUtils.adjustStatusBarLightMode(activity2, view, true);
                } else {
                    CJPayImmersedStatusBarUtils.adjustStatusBarLightMode(activity2, view, true);
                }
            } else {
                ThemeInfo themeInfo = getThemeInfo();
                if (themeInfo != null) {
                    String str2 = themeInfo.themeType;
                    if ("light".equals(str2)) {
                        CJPayImmersedStatusBarUtils.adjustStatusBarLightMode(activity2, view, true);
                    } else if ("dark".equals(str2)) {
                        CJPayImmersedStatusBarUtils.adjustStatusBarLightMode(activity2, view, false);
                    } else if (THEME_TYPE_LARK.equals(str2)) {
                        CJPayImmersedStatusBarUtils.adjustStatusBarLightMode(activity2, view, true);
                    } else {
                        CJPayImmersedStatusBarUtils.adjustStatusBarLightMode(activity2, view, true);
                    }
                } else {
                    CJPayImmersedStatusBarUtils.adjustStatusBarLightMode(activity2, view, true);
                }
            }
        } else {
            CJPayImmersedStatusBarUtils.adjustStatusBarLightMode(activity2, view, true);
        }
        if (view != null) {
            view.setBackgroundColor(CJPayThemeUtils.getColor(activity2, ZeusTransformUtils.mapRes(R.attr.cj_pay_page_bg_color, "attr", "cj_pay_page_bg_color")));
        }
    }

    public void adjustStatusBarMode(Activity activity, View view, boolean z) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (z) {
            String str = CJPayHostInfo.inheritTheme;
            if (!TextUtils.isEmpty(str)) {
                if ("light".equals(str)) {
                    CJPayImmersedStatusBarUtils.setStatusBarLightModeCompatLollipop(activity2, true);
                } else if ("dark".equals(str)) {
                    CJPayImmersedStatusBarUtils.setStatusBarLightModeCompatLollipop(activity2, false);
                }
            } else if (CJPayHostInfo.isFollowSystemTheme) {
                if (AppCompatDelegate.getDefaultNightMode() == 2) {
                    CJPayImmersedStatusBarUtils.setStatusBarLightModeCompatLollipop(activity2, false);
                } else if (AppCompatDelegate.getDefaultNightMode() == 1) {
                    CJPayImmersedStatusBarUtils.setStatusBarLightModeCompatLollipop(activity2, true);
                } else {
                    CJPayImmersedStatusBarUtils.setStatusBarLightModeCompatLollipop(activity2, true);
                }
            } else {
                ThemeInfo themeInfo = getThemeInfo();
                if (themeInfo != null) {
                    String str2 = themeInfo.themeType;
                    if ("light".equals(str2)) {
                        CJPayImmersedStatusBarUtils.setStatusBarLightModeCompatLollipop(activity2, true);
                    } else if ("dark".equals(str2)) {
                        CJPayImmersedStatusBarUtils.setStatusBarLightModeCompatLollipop(activity2, false);
                    } else if (THEME_TYPE_LARK.equals(str2)) {
                        CJPayImmersedStatusBarUtils.setStatusBarLightModeCompatLollipop(activity2, true);
                    } else {
                        CJPayImmersedStatusBarUtils.setStatusBarLightModeCompatLollipop(activity2, true);
                    }
                } else if (isDouYin()) {
                    CJPayImmersedStatusBarUtils.setStatusBarLightModeCompatLollipop(activity2, false);
                } else {
                    CJPayImmersedStatusBarUtils.setStatusBarLightModeCompatLollipop(activity2, true);
                }
            }
        } else {
            CJPayImmersedStatusBarUtils.setStatusBarLightModeCompatLollipop(activity2, true);
        }
        if (view != null) {
            view.setBackgroundColor(CJPayThemeUtils.getColor(activity2, ZeusTransformUtils.mapRes(R.attr.cj_pay_page_bg_color, "attr", "cj_pay_page_bg_color")));
        }
    }

    private boolean isDouYin() {
        String str = CJPayHostInfo.aid;
        return !TextUtils.isEmpty(str) && (CJPayBaseConstant.CJ_PAY_DOUYIN_1128.equals(str) || CJPayBaseConstant.CJ_PAY_DOUYIN_2329.equals(str));
    }

    public ThemeInfo getThemeInfo() {
        if (this.mThemeInfo == null) {
            this.mThemeInfo = getThemeInfoForSp();
        }
        return this.mThemeInfo;
    }

    private ThemeInfo getThemeInfoForSp() {
        String settingsInfo = CJPaySettingsManager.getInstance().getSettingsInfo("new_cjpay_theme_info");
        if (settingsInfo == null || settingsInfo.isEmpty()) {
            return new ThemeInfo();
        }
        try {
            ThemeInfo themeInfo = new ThemeInfo();
            JSONObject jSONObject = new JSONObject(settingsInfo);
            themeInfo.themeType = jSONObject.optString("theme_type");
            JSONObject optJSONObject = jSONObject.optJSONObject("button_info");
            ButtonInfo buttonInfo = new ButtonInfo();
            if (optJSONObject != null) {
                buttonInfo.startBgColor = optJSONObject.optString("start_bg_color");
                buttonInfo.endBgColor = optJSONObject.optString("end_bg_color");
                buttonInfo.disableStartBgColor = optJSONObject.optString("disable_start_color");
                buttonInfo.disableEndBgColor = optJSONObject.optString("disable_start_color");
                buttonInfo.textColor = optJSONObject.optString("text_color");
                buttonInfo.corner = optJSONObject.optString("corner");
                buttonInfo.disableAlpha = optJSONObject.optDouble("disable_alpha");
                themeInfo.buttonInfo = buttonInfo;
            }
            JSONObject optJSONObject2 = jSONObject.optJSONObject("checkbox_info");
            CheckBoxInfo checkBoxInfo = new CheckBoxInfo();
            if (optJSONObject2 != null) {
                checkBoxInfo.bgColor = optJSONObject2.optString("bg_color");
                themeInfo.checkBoxInfo = checkBoxInfo;
            }
            JSONObject optJSONObject3 = jSONObject.optJSONObject("link_text_info");
            LinkTextInfo linkTextInfo = new LinkTextInfo();
            if (optJSONObject3 != null) {
                linkTextInfo.textColor = optJSONObject3.optString("text_color");
                themeInfo.linkTextInfo = linkTextInfo;
            }
            JSONObject optJSONObject4 = jSONObject.optJSONObject("cursor_info");
            CursorInfo cursorInfo = new CursorInfo();
            if (optJSONObject4 != null) {
                cursorInfo.cursorColor = optJSONObject4.optString("cursor_color");
                themeInfo.cursorInfo = cursorInfo;
            }
            JSONObject optJSONObject5 = jSONObject.optJSONObject("agreement_text_info");
            AgreementTextInfo agreementTextInfo = new AgreementTextInfo();
            if (optJSONObject5 != null) {
                agreementTextInfo.textColor = optJSONObject5.optString("text_color");
                themeInfo.agreementTextInfo = agreementTextInfo;
            }
            JSONArray optJSONArray = jSONObject.optJSONArray("is_support_multiple_h5_path");
            if (optJSONArray != null && optJSONArray.length() > 0) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < optJSONArray.length(); i++) {
                    arrayList.add(optJSONArray.getString(i));
                }
                themeInfo.paths = arrayList;
            }
            return themeInfo;
        } catch (Exception unused) {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class ThemeInfo {
        public String themeType = "dark";
        public CheckBoxInfo checkBoxInfo = new CheckBoxInfo();
        public ButtonInfo buttonInfo = new ButtonInfo();
        public LinkTextInfo linkTextInfo = new LinkTextInfo();
        public AgreementTextInfo agreementTextInfo = new AgreementTextInfo();
        public CursorInfo cursorInfo = new CursorInfo();
        public List<String> paths = CJPayThemeManager.defaultMultipleThemeForH5Paths;

        public ThemeInfo() {
        }
    }

    public int getAgreementTextColor() {
        int parseColor = Color.parseColor("#155494");
        return (getThemeInfo() == null || getThemeInfo().agreementTextInfo == null || TextUtils.isEmpty(getThemeInfo().agreementTextInfo.textColor)) ? parseColor : Color.parseColor(getThemeInfo().agreementTextInfo.textColor);
    }

    public static boolean isSupportMultipleThemeForH5(String str) {
        String path = Uri.parse(str).getPath();
        if (getInstance().getThemeInfo() != null && getInstance().getThemeInfo().paths != null) {
            if (getInstance().getThemeInfo().paths.contains(path)) {
                return true;
            }
            return defaultMultipleThemeForH5Paths.contains(path);
        }
        return defaultMultipleThemeForH5Paths.contains(path);
    }

    public boolean isThemeLight(Context context) {
        return TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(this.mThemeMap.get(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getClass().getName()), CharSequence.class, "com.byted.broadcast.lite"), "light");
    }
}
