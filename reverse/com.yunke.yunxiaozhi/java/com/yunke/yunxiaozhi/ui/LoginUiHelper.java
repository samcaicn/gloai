package com.yunke.yunxiaozhi.ui;
public final class LoginUiHelper {
    public static final String PHONE_REGEX = "^1\\d{10}$";

    private LoginUiHelper()
    {
        return;
    }

    public static void applyBottomSafeAreaInsets(android.view.View p2, boolean p3)
    {
        if (p2 != null) {
            androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(p2, new com.yunke.yunxiaozhi.ui.LoginUiHelper$$ExternalSyntheticLambda0(p3, p2.getPaddingBottom()));
            return;
        } else {
            return;
        }
    }

    public static void applyLightStatusBar(android.app.Activity p3)
    {
        androidx.core.view.WindowInsetsControllerCompat v3_1 = p3.getWindow();
        v3_1.clearFlags(67108864);
        v3_1.addFlags(-2147483648);
        v3_1.setStatusBarColor(0);
        android.view.View v1 = v3_1.getDecorView();
        v1.setSystemUiVisibility(9472);
        androidx.core.view.WindowCompat.setDecorFitsSystemWindows(v3_1, 0);
        androidx.core.view.WindowInsetsControllerCompat v3_2 = androidx.core.view.WindowCompat.getInsetsController(v3_1, v1);
        if (v3_2 != null) {
            v3_2.setAppearanceLightStatusBars(1);
        }
        return;
    }

    public static void applyStatusBarTopMargin(android.view.View p1, int p2)
    {
        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(p1, new com.yunke.yunxiaozhi.ui.LoginUiHelper$$ExternalSyntheticLambda1(Math.round((((float) p2) * p1.getResources().getDisplayMetrics().density))));
        return;
    }

    public static void applyStatusBarTopPadding(android.view.View p6, int p7)
    {
        if (p6 != null) {
            com.yunke.yunxiaozhi.ui.LoginUiHelper$$ExternalSyntheticLambda4 v7_2 = new com.yunke.yunxiaozhi.ui.LoginUiHelper$$ExternalSyntheticLambda4;
            v7_2(p6.getPaddingTop(), Math.round((((float) p7) * p6.getResources().getDisplayMetrics().density)), p6.getPaddingLeft(), p6.getPaddingRight(), p6.getPaddingBottom());
            androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(p6, v7_2);
            return;
        } else {
            return;
        }
    }

    public static void bindAgreementLinks(android.widget.TextView p2, int p3, String p4, String p5, String p6, String p7, String p8, Runnable p9, Runnable p10)
    {
        android.text.SpannableStringBuilder v0_1 = new android.text.SpannableStringBuilder();
        v0_1.append(p4);
        int v4_2 = v0_1.length();
        v0_1.append(p5);
        v0_1.setSpan(com.yunke.yunxiaozhi.ui.LoginUiHelper.noUnderlineLink(p3, p9), v4_2, v0_1.length(), 33);
        v0_1.append(p6);
        int v4_1 = v0_1.length();
        v0_1.append(p7);
        v0_1.setSpan(com.yunke.yunxiaozhi.ui.LoginUiHelper.noUnderlineLink(p3, p10), v4_1, v0_1.length(), 33);
        if (!android.text.TextUtils.isEmpty(p8)) {
            v0_1.append(p8);
        }
        p2.setText(v0_1);
        p2.setMovementMethod(android.text.method.LinkMovementMethod.getInstance());
        p2.setHighlightColor(0);
        return;
    }

    public static void bindClearButton(android.widget.EditText p1, android.view.View p2, Runnable p3)
    {
        com.yunke.yunxiaozhi.ui.LoginUiHelper$1 v0_2;
        if (p1.length() <= 0) {
            v0_2 = 8;
        } else {
            v0_2 = 0;
        }
        p2.setVisibility(v0_2);
        p2.setOnClickListener(new com.yunke.yunxiaozhi.ui.LoginUiHelper$$ExternalSyntheticLambda2(p1));
        p1.addTextChangedListener(new com.yunke.yunxiaozhi.ui.LoginUiHelper$1(p2, p3));
        return;
    }

    public static void bindPasswordToggle(android.widget.EditText p2, android.widget.ImageView p3)
    {
        boolean[] v0_1 = new boolean[1];
        v0_1[0] = 0;
        p3.setImageResource(com.yunke.yunxiaozhi.R$drawable.ic_login_eye_closed);
        p3.setOnClickListener(new com.yunke.yunxiaozhi.ui.LoginUiHelper$$ExternalSyntheticLambda3(v0_1, p2, p3));
        return;
    }

    public static String formatPhoneSpaced(String p4)
    {
        if ((!android.text.TextUtils.isEmpty(p4)) && (p4.length() == 11)) {
            return new StringBuilder().append(p4.substring(0, 3)).append(" ").append(p4.substring(3, 7)).append(" ").append(p4.substring(7)).toString();
        } else {
            if (p4 == null) {
                p4 = "";
            }
            return p4;
        }
    }

    public static String identityDomain(org.json.JSONObject p3)
    {
        if (p3 != null) {
            String v0_1 = p3.optString("ykPhoneDomain");
            boolean v1_2 = v0_1.indexOf("/yunkeCellPhone");
            if (v1_2) {
                v0_1 = v0_1.substring(0, v1_2);
            }
            String v3_2;
            if (android.text.TextUtils.isEmpty(v0_1)) {
                v3_2 = com.yunke.yunxiaozhi.data.HttpUrlNormalizer.normalize(p3.optString("domain"));
            } else {
                v3_2 = com.yunke.yunxiaozhi.data.HttpUrlNormalizer.normalize(v0_1);
            }
            return v3_2;
        } else {
            return "";
        }
    }

    public static boolean isValidResetPassword(String p9)
    {
        int v1 = 0;
        if ((!android.text.TextUtils.isEmpty(p9)) && ((p9.length() >= 8) && (!p9.contains(" ")))) {
            int v0_2 = 0;
            int v2_0 = 0;
            int v3 = 0;
            int v4 = 0;
            int v5 = 0;
            while (v0_2 < p9.length()) {
                char v6_1 = p9.charAt(v0_2);
                if ((v6_1 < 97) || (v6_1 > 122)) {
                    if ((v6_1 < 65) || (v6_1 > 90)) {
                        if ((v6_1 < 48) || (v6_1 > 57)) {
                            v5 = 1;
                        } else {
                            v4 = 1;
                        }
                    } else {
                        v3 = 1;
                    }
                } else {
                    v2_0 = 1;
                }
                v0_2++;
            }
            if ((((v2_0 + v3) + v4) + v5) >= 3) {
                v1 = 1;
            }
        }
        return v1;
    }

    static synthetic androidx.core.view.WindowInsetsCompat lambda$applyBottomSafeAreaInsets$2(boolean p2, int p3, android.view.View p4, androidx.core.view.WindowInsetsCompat p5)
    {
        int v2_3;
        int v0_0 = androidx.core.view.WindowInsetsCompat$Type.navigationBars();
        if (p2 == 0) {
            v2_3 = 0;
        } else {
            v2_3 = androidx.core.view.WindowInsetsCompat$Type.ime();
        }
        int v3_1 = (p3 + p5.getInsets((v2_3 | v0_0)).bottom);
        if (p4.getPaddingBottom() != v3_1) {
            p4.setPadding(p4.getPaddingLeft(), p4.getPaddingTop(), p4.getPaddingRight(), v3_1);
        }
        return p5;
    }

    static synthetic androidx.core.view.WindowInsetsCompat lambda$applyStatusBarTopMargin$0(int p3, android.view.View p4, androidx.core.view.WindowInsetsCompat p5)
    {
        androidx.core.graphics.Insets vtmp3 = p5.getInsets((androidx.core.view.WindowInsetsCompat$Type.statusBars() | androidx.core.view.WindowInsetsCompat$Type.displayCutout()));
        android.view.ViewGroup$MarginLayoutParams v1_0 = ((android.view.ViewGroup$MarginLayoutParams) p4.getLayoutParams());
        if (v1_0 != null) {
            int v0_1 = (vtmp3.top + p3);
            if (v1_0.topMargin != v0_1) {
                v1_0.topMargin = v0_1;
                p4.setLayoutParams(v1_0);
            }
        }
        return p5;
    }

    static synthetic androidx.core.view.WindowInsetsCompat lambda$applyStatusBarTopPadding$1(int p2, int p3, int p4, int p5, int p6, android.view.View p7, androidx.core.view.WindowInsetsCompat p8)
    {
        int v2_2 = ((p2 + p8.getInsets((androidx.core.view.WindowInsetsCompat$Type.statusBars() | androidx.core.view.WindowInsetsCompat$Type.displayCutout())).top) + p3);
        if (p7.getPaddingTop() != v2_2) {
            p7.setPadding(p4, v2_2, p5, p6);
        }
        return p8;
    }

    static synthetic void lambda$bindClearButton$3(android.widget.EditText p0, android.view.View p1)
    {
        p0.setText("");
        p0.requestFocus();
        return;
    }

    static synthetic void lambda$bindPasswordToggle$4(boolean[] p1, android.widget.EditText p2, android.widget.ImageView p3, android.view.View p4)
    {
        android.text.method.PasswordTransformationMethod v0_2;
        p4 = 0;
        android.text.method.PasswordTransformationMethod v0_1 = (p1[0] ^ 1);
        p1[0] = v0_1;
        if (v0_1 == null) {
            v0_2 = android.text.method.PasswordTransformationMethod.getInstance();
        } else {
            v0_2 = android.text.method.HideReturnsTransformationMethod.getInstance();
        }
        android.text.Editable v1_2;
        p2.setTransformationMethod(v0_2);
        if (p1[0] == null) {
            v1_2 = com.yunke.yunxiaozhi.R$drawable.ic_login_eye_closed;
        } else {
            v1_2 = com.yunke.yunxiaozhi.R$drawable.ic_login_eye_open;
        }
        p3.setImageResource(v1_2);
        if (p2.getText() != null) {
            p4 = p2.getText().length();
        }
        p2.setSelection(p4);
        return;
    }

    private static android.text.style.ClickableSpan noUnderlineLink(int p1, Runnable p2)
    {
        return new com.yunke.yunxiaozhi.ui.LoginUiHelper$2(p2, p1);
    }

    public static String optMessage(org.json.JSONObject p2, String p3)
    {
        if (p2 != null) {
            boolean v0_2 = p2.optString("message");
            if (android.text.TextUtils.isEmpty(v0_2)) {
                String v2_1 = p2.optString("msg");
                if (!android.text.TextUtils.isEmpty(v2_1)) {
                    p3 = v2_1;
                }
                return p3;
            } else {
                return v0_2;
            }
        } else {
            return p3;
        }
    }
}
