package com.yunke.yunxiaozhi.ui;
public class UserProfileActivity extends androidx.appcompat.app.AppCompatActivity {
    private static final String TAG = "UserProfile";
    private volatile okhttp3.Call avatarCall;
    private final java.util.concurrent.ExecutorService avatarExecutor;
    private android.widget.TextView avatarFallbackView;
    private com.yunke.yunxiaozhi.widget.CircleImageView avatarView;
    private android.widget.TextView companyView;
    private android.widget.TextView departmentView;
    private android.widget.TextView detailPhoneView;
    private com.yunke.yunxiaozhi.ui.EdgeSwipeBackHelper edgeSwipeBackHelper;
    private android.widget.TextView emailView;
    private android.widget.TextView nameView;
    private android.widget.TextView phoneView;
    private com.yunke.yunxiaozhi.model.UserProfile profile;

    public UserProfileActivity()
    {
        this.avatarExecutor = java.util.concurrent.Executors.newSingleThreadExecutor();
        return;
    }

    static synthetic com.yunke.yunxiaozhi.model.UserProfile access$000(com.yunke.yunxiaozhi.ui.UserProfileActivity p0)
    {
        return p0.profile;
    }

    static synthetic com.yunke.yunxiaozhi.model.UserProfile access$002(com.yunke.yunxiaozhi.ui.UserProfileActivity p0, com.yunke.yunxiaozhi.model.UserProfile p1)
    {
        p0.profile = p1;
        return p1;
    }

    static synthetic void access$100(com.yunke.yunxiaozhi.ui.UserProfileActivity p0)
    {
        p0.renderProfile();
        return;
    }

    private void bindCopyAction(android.view.View p2, int p3, com.yunke.yunxiaozhi.ui.UserProfileActivity$TextSupplier p4)
    {
        if (p2 != null) {
            p2.setOnClickListener(new com.yunke.yunxiaozhi.ui.UserProfileActivity$$ExternalSyntheticLambda7(this, p4, p3));
            return;
        } else {
            return;
        }
    }

    private static String displayValue(String p1, String p2)
    {
        if (android.text.TextUtils.isEmpty(p1)) {
            p1 = p2;
        }
        return p1;
    }

    private void downloadAvatar(String p3)
    {
        try {
            android.graphics.Bitmap v1_2;
            Throwable v3_5 = com.yunke.yunxiaozhi.data.ApiClient.client().newCall(new okhttp3.Request$Builder().url(p3).build());
            this.avatarCall = v3_5;
            Throwable v0_1 = v3_5.execute();
        } catch (Throwable v3_2) {
            com.yunke.yunxiaozhi.common.XzLog.e("UserProfile", "头像加载失败，使用字母头像", v3_2);
            return;
        }
        if ((!v0_1.isSuccessful()) || (v0_1.body() == null)) {
            v1_2 = 0;
        } else {
            Throwable v0_3 = v0_1.body().byteStream();
            try {
                v1_2 = android.graphics.BitmapFactory.decodeStream(v0_3);
            } catch (Throwable v3_1) {
                if (v0_3 != null) {
                    try {
                        v0_3.close();
                    } catch (Throwable v0_4) {
                        v3_1.addSuppressed(v0_4);
                    }
                }
                throw v3_1;
            }
            if (v0_3 != null) {
                v0_3.close();
            }
        }
        if ((v3_5 != this.avatarCall) || (v1_2 == null)) {
            return;
        } else {
            this.runOnUiThread(new com.yunke.yunxiaozhi.ui.UserProfileActivity$$ExternalSyntheticLambda6(this, v3_5, v1_2));
            return;
        }
    }

    private void loadAvatar(String p3)
    {
        com.yunke.yunxiaozhi.ui.UserProfileActivity$$ExternalSyntheticLambda0 v1_4;
        this.avatarCall = 0;
        this.avatarView.setImageDrawable(0);
        if (!android.text.TextUtils.isEmpty(p3)) {
            v1_4 = 4;
        } else {
            v1_4 = 0;
        }
        this.avatarFallbackView.setVisibility(v1_4);
        if (!android.text.TextUtils.isEmpty(p3)) {
            try {
                this.avatarExecutor.execute(new com.yunke.yunxiaozhi.ui.UserProfileActivity$$ExternalSyntheticLambda0(this, p3));
            } catch (java.util.concurrent.RejectedExecutionException) {
                com.yunke.yunxiaozhi.common.XzLog.i("UserProfile", "页面已关闭，跳过头像加载");
            }
            return;
        } else {
            return;
        }
    }

    private void loadUserInfo()
    {
        String v3 = com.yunke.yunxiaozhi.data.AuthStore.getUserId(this);
        String v4 = com.yunke.yunxiaozhi.data.AuthStore.getToken(this);
        if ((!android.text.TextUtils.isEmpty(v3)) && (!android.text.TextUtils.isEmpty(v4))) {
            com.yunke.yunxiaozhi.data.ApiClient.post(com.yunke.yunxiaozhi.data.AuthStore.getHttpUrl(this), "/usercenter/user/userInfo", java.util.Collections.singletonMap("userId", v3), v3, v4, new com.yunke.yunxiaozhi.ui.UserProfileActivity$1(this));
        }
        return;
    }

    private void renderProfile()
    {
        String v0_7 = com.yunke.yunxiaozhi.ui.UserProfileActivity.displayValue(this.profile.name, this.getString(com.yunke.yunxiaozhi.R$string.user_profile_unknown_user));
        int v3 = 0;
        this.avatarFallbackView.setText(v0_7.substring(0, 1).toUpperCase(java.util.Locale.ROOT));
        this.nameView.setText(v0_7);
        this.phoneView.setText(com.yunke.yunxiaozhi.ui.UserProfileActivity.displayValue(this.profile.phone, ""));
        if (android.text.TextUtils.isEmpty(this.profile.phone)) {
            v3 = 8;
        }
        this.phoneView.setVisibility(v3);
        this.companyView.setText(com.yunke.yunxiaozhi.ui.UserProfileActivity.displayValue(this.profile.company, this.getString(com.yunke.yunxiaozhi.R$string.user_profile_empty)));
        this.departmentView.setText(com.yunke.yunxiaozhi.ui.UserProfileActivity.displayValue(this.profile.department, this.getString(com.yunke.yunxiaozhi.R$string.user_profile_empty)));
        this.detailPhoneView.setText(com.yunke.yunxiaozhi.ui.UserProfileActivity.displayValue(this.profile.phone, this.getString(com.yunke.yunxiaozhi.R$string.user_profile_empty)));
        this.emailView.setText(com.yunke.yunxiaozhi.ui.UserProfileActivity.displayValue(this.profile.email, this.getString(com.yunke.yunxiaozhi.R$string.user_profile_empty)));
        this.loadAvatar(this.profile.avatarUrl);
        return;
    }

    private String resolveCachedCompanyName()
    {
        String v0_0 = com.yunke.yunxiaozhi.data.AuthStore.getIdentitiesJson(this);
        String v1_1 = com.yunke.yunxiaozhi.data.AuthStore.getCompanyCode(this);
        if ((!android.text.TextUtils.isEmpty(v0_0)) && (!android.text.TextUtils.isEmpty(v1_1))) {
            try {
                String v2_1 = new org.json.JSONArray(v0_0);
                String v0_1 = 0;
            } catch (String v0_2) {
                com.yunke.yunxiaozhi.common.XzLog.e("UserProfile", "解析本地企业缓存失败", v0_2);
            }
            while (v0_1 < v2_1.length()) {
                org.json.JSONObject v4_1 = v2_1.optJSONObject(v0_1);
                if ((v4_1 == null) || (!android.text.TextUtils.equals(v1_1, v4_1.optString("companyCode")))) {
                    v0_1++;
                } else {
                    return v4_1.optString("company", "");
                }
            }
        }
        return "";
    }

    public boolean dispatchTouchEvent(android.view.MotionEvent p2)
    {
        boolean v0_0 = this.edgeSwipeBackHelper;
        if ((!v0_0) || (!v0_0.handleDispatchTouchEvent(p2))) {
            return super.dispatchTouchEvent(p2);
        } else {
            return 1;
        }
    }

    synthetic void lambda$bindCopyAction$5$com-yunke-yunxiaozhi-ui-UserProfileActivity(com.yunke.yunxiaozhi.ui.UserProfileActivity$TextSupplier p2, int p3, android.view.View p4)
    {
        String v2_1 = p2.get();
        if (!android.text.TextUtils.isEmpty(v2_1)) {
            Object[] v4_5 = ((android.content.ClipboardManager) this.getSystemService("clipboard"));
            if (v4_5 != null) {
                String v3_1 = this.getString(p3);
                v4_5.setPrimaryClip(android.content.ClipData.newPlainText(v3_1, v2_1));
                Object[] v4_1 = new Object[1];
                v4_1[0] = v3_1;
                com.yunke.yunxiaozhi.common.XzLog.toast(this, this.getString(com.yunke.yunxiaozhi.R$string.user_profile_copied, v4_1));
            }
            return;
        } else {
            return;
        }
    }

    synthetic void lambda$downloadAvatar$7$com-yunke-yunxiaozhi-ui-UserProfileActivity(okhttp3.Call p2, android.graphics.Bitmap p3)
    {
        if ((!this.isFinishing()) && ((!this.isDestroyed()) && (p2 == this.avatarCall))) {
            this.avatarView.setImageBitmap(p3);
            this.avatarFallbackView.setVisibility(4);
        }
        return;
    }

    synthetic void lambda$loadAvatar$6$com-yunke-yunxiaozhi-ui-UserProfileActivity(String p1)
    {
        this.downloadAvatar(p1);
        return;
    }

    synthetic void lambda$onCreate$0$com-yunke-yunxiaozhi-ui-UserProfileActivity(android.view.View p1)
    {
        this.finish();
        return;
    }

    synthetic String lambda$onCreate$1$com-yunke-yunxiaozhi-ui-UserProfileActivity()
    {
        return this.profile.company;
    }

    synthetic String lambda$onCreate$2$com-yunke-yunxiaozhi-ui-UserProfileActivity()
    {
        return this.profile.department;
    }

    synthetic String lambda$onCreate$3$com-yunke-yunxiaozhi-ui-UserProfileActivity()
    {
        return this.profile.phone;
    }

    synthetic String lambda$onCreate$4$com-yunke-yunxiaozhi-ui-UserProfileActivity()
    {
        return this.profile.email;
    }

    protected void onCreate(android.os.Bundle p3)
    {
        super.onCreate(p3);
        com.yunke.yunxiaozhi.ui.LoginUiHelper.applyLightStatusBar(this);
        this.setContentView(com.yunke.yunxiaozhi.R$layout.activity_user_profile);
        com.yunke.yunxiaozhi.ui.LoginUiHelper.applyStatusBarTopPadding(this.findViewById(com.yunke.yunxiaozhi.R$id.toolbar_user_profile), 0);
        com.yunke.yunxiaozhi.ui.LoginUiHelper.applyBottomSafeAreaInsets(this.findViewById(com.yunke.yunxiaozhi.R$id.scroll_user_profile), 0);
        this.edgeSwipeBackHelper = com.yunke.yunxiaozhi.ui.EdgeSwipeBackHelper.attach(this);
        this.avatarFallbackView = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.tv_user_profile_avatar_fallback));
        this.avatarView = ((com.yunke.yunxiaozhi.widget.CircleImageView) this.findViewById(com.yunke.yunxiaozhi.R$id.iv_user_profile_avatar));
        this.nameView = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.tv_user_profile_name));
        this.phoneView = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.tv_user_profile_phone));
        this.companyView = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.tv_user_profile_company));
        this.departmentView = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.tv_user_profile_department));
        this.detailPhoneView = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.tv_user_profile_detail_phone));
        this.emailView = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.tv_user_profile_email));
        this.findViewById(com.yunke.yunxiaozhi.R$id.iv_user_profile_back).setOnClickListener(new com.yunke.yunxiaozhi.ui.UserProfileActivity$$ExternalSyntheticLambda1(this));
        this.bindCopyAction(this.findViewById(com.yunke.yunxiaozhi.R$id.row_profile_company), com.yunke.yunxiaozhi.R$string.user_profile_company, new com.yunke.yunxiaozhi.ui.UserProfileActivity$$ExternalSyntheticLambda2(this));
        this.bindCopyAction(this.findViewById(com.yunke.yunxiaozhi.R$id.row_profile_department), com.yunke.yunxiaozhi.R$string.user_profile_department, new com.yunke.yunxiaozhi.ui.UserProfileActivity$$ExternalSyntheticLambda3(this));
        this.bindCopyAction(this.findViewById(com.yunke.yunxiaozhi.R$id.row_profile_phone), com.yunke.yunxiaozhi.R$string.user_profile_phone, new com.yunke.yunxiaozhi.ui.UserProfileActivity$$ExternalSyntheticLambda4(this));
        this.bindCopyAction(this.findViewById(com.yunke.yunxiaozhi.R$id.row_profile_email), com.yunke.yunxiaozhi.R$string.user_profile_email, new com.yunke.yunxiaozhi.ui.UserProfileActivity$$ExternalSyntheticLambda5(this));
        this.profile = com.yunke.yunxiaozhi.model.UserProfile.local(com.yunke.yunxiaozhi.data.AuthStore.getName(this), com.yunke.yunxiaozhi.data.AuthStore.getPhone(this), this.resolveCachedCompanyName());
        this.renderProfile();
        this.loadUserInfo();
        return;
    }

    protected void onDestroy()
    {
        this.avatarCall = 0;
        this.avatarExecutor.shutdownNow();
        super.onDestroy();
        return;
    }
}
