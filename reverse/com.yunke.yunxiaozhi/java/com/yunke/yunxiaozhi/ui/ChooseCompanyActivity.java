package com.yunke.yunxiaozhi.ui;
public class ChooseCompanyActivity extends androidx.appcompat.app.AppCompatActivity {
    private static final String EXTRA_ALL_IDENTITIES = "extra_all_identities";
    private static final String EXTRA_CREDENTIAL = "extra_credential";
    private static final String EXTRA_IDENTITIES = "extra_identities";
    private static final String EXTRA_MODE = "extra_mode";
    private static final String EXTRA_PASSWORD_MODE = "extra_password_mode";
    private static final String EXTRA_PHONE = "extra_phone";
    public static final int MODE_LOGIN = 0;
    public static final int MODE_SWITCH = 1;
    private static final String TAG = "选择企业";
    private org.json.JSONArray allIdentities;
    private android.widget.TextView btnConfirm;
    private final java.util.List checkViews;
    private String credential;
    private com.yunke.yunxiaozhi.ui.EdgeSwipeBackHelper edgeSwipeBackHelper;
    private final java.util.List items;
    private android.widget.LinearLayout llCompanyList;
    private int mode;
    private final java.util.List nameViews;
    private boolean passwordMode;
    private android.view.View pbLoading;
    private String phone;
    private boolean requesting;
    private final java.util.List rowViews;
    private int selectedIndex;
    private android.widget.TextView tvSwitchHint;
    private android.widget.TextView tvTitle;

    public ChooseCompanyActivity()
    {
        this.items = new java.util.ArrayList();
        this.rowViews = new java.util.ArrayList();
        this.nameViews = new java.util.ArrayList();
        this.checkViews = new java.util.ArrayList();
        this.mode = 0;
        this.selectedIndex = 0;
        this.requesting = 0;
        return;
    }

    static synthetic android.view.View access$000(com.yunke.yunxiaozhi.ui.ChooseCompanyActivity p0)
    {
        return p0.pbLoading;
    }

    static synthetic android.widget.TextView access$100(com.yunke.yunxiaozhi.ui.ChooseCompanyActivity p0)
    {
        return p0.btnConfirm;
    }

    static synthetic void access$200(com.yunke.yunxiaozhi.ui.ChooseCompanyActivity p0, String p1)
    {
        p0.parseJsonIntoItems(p1);
        return;
    }

    static synthetic int access$300(com.yunke.yunxiaozhi.ui.ChooseCompanyActivity p0)
    {
        return p0.findCurrentCompanyIndex();
    }

    static synthetic void access$400(com.yunke.yunxiaozhi.ui.ChooseCompanyActivity p0, int p1)
    {
        p0.showCompanyList(p1);
        return;
    }

    static synthetic void access$500(com.yunke.yunxiaozhi.ui.ChooseCompanyActivity p0)
    {
        p0.fallbackToLogin();
        return;
    }

    private void confirmSelection()
    {
        if ((!this.requesting) && (!this.items.isEmpty())) {
            com.yunke.yunxiaozhi.ui.ChooseCompanyActivity$$ExternalSyntheticLambda2 v0_18 = this.selectedIndex;
            if ((v0_18 >= null) && (v0_18 < this.items.size())) {
                org.json.JSONObject v2_1 = ((org.json.JSONObject) this.items.get(this.selectedIndex));
                if ((this.mode != 1) || (!this.isCurrentIdentity(v2_1))) {
                    if (com.yunke.yunxiaozhi.common.NetworkUtils.isAvailable(this)) {
                        com.yunke.yunxiaozhi.ui.ChooseCompanyActivity$$ExternalSyntheticLambda2 v0_8;
                        if (this.mode != 1) {
                            v0_8 = com.yunke.yunxiaozhi.R$string.login_logging_in;
                        } else {
                            v0_8 = com.yunke.yunxiaozhi.R$string.switch_company_switching;
                        }
                        this.setConfirmRequesting(1, v0_8);
                        com.yunke.yunxiaozhi.ui.ChooseCompanyActivity$$ExternalSyntheticLambda1 v7_1 = new com.yunke.yunxiaozhi.ui.ChooseCompanyActivity$$ExternalSyntheticLambda1(this);
                        if (this.mode != 1) {
                            com.yunke.yunxiaozhi.ui.LoginSessionExecutor.execute(this, v2_1, this.phone, this.credential, this.passwordMode, this.allIdentities, v7_1);
                            return;
                        } else {
                            com.yunke.yunxiaozhi.ui.LoginSessionExecutor.switchSubjectDirect(this, v2_1, v7_1, new com.yunke.yunxiaozhi.ui.ChooseCompanyActivity$$ExternalSyntheticLambda2(this));
                            return;
                        }
                    } else {
                        com.yunke.yunxiaozhi.common.XzLog.toast(this, this.getString(com.yunke.yunxiaozhi.R$string.login_net_bad));
                        return;
                    }
                } else {
                    com.yunke.yunxiaozhi.common.XzLog.toast(this, this.getString(com.yunke.yunxiaozhi.R$string.switch_company_already_current));
                    this.finish();
                    return;
                }
            } else {
                com.yunke.yunxiaozhi.common.XzLog.toast(this, this.getString(com.yunke.yunxiaozhi.R$string.login_identity_select_required));
            }
        }
        return;
    }

    private void fallbackToLogin()
    {
        if ((!this.isFinishing()) && (!this.isDestroyed())) {
            this.startActivity(new android.content.Intent(this, com.yunke.yunxiaozhi.ui.LoginActivity));
            this.finish();
        }
        return;
    }

    private void fetchCompaniesWithoutPasswordOrLogin()
    {
        String v3 = com.yunke.yunxiaozhi.data.AuthStore.getUserId(this);
        String v4 = com.yunke.yunxiaozhi.data.AuthStore.getToken(this);
        if ((!android.text.TextUtils.isEmpty(this.phone)) && ((!android.text.TextUtils.isEmpty(v3)) && ((!android.text.TextUtils.isEmpty(v4)) && (com.yunke.yunxiaozhi.common.NetworkUtils.isAvailable(this))))) {
            this.pbLoading.setVisibility(0);
            this.llCompanyList.setVisibility(8);
            this.btnConfirm.setEnabled(0);
            com.yunke.yunxiaozhi.data.ApiClient.post(com.yunke.yunxiaozhi.data.AuthStore.getHttpUrl(this), "/usercenter/login/listUserByPhone", com.yunke.yunxiaozhi.data.LoginRequestFactory.listUserByPhone(this.phone), v3, v4, new com.yunke.yunxiaozhi.ui.ChooseCompanyActivity$1(this));
            return;
        } else {
            this.fallbackToLogin();
            return;
        }
    }

    private int findCurrentCompanyIndex()
    {
        int v1 = 0;
        while (v1 < this.items.size()) {
            if (!this.isCurrentIdentity(((org.json.JSONObject) this.items.get(v1)))) {
                v1++;
            } else {
                return v1;
            }
        }
        return 0;
    }

    private void initLoginMode()
    {
        this.tvTitle.setText(com.yunke.yunxiaozhi.R$string.login_identity_title);
        this.parseLoginExtras();
        if (!this.items.isEmpty()) {
            this.showCompanyList(0);
            return;
        } else {
            com.yunke.yunxiaozhi.common.XzLog.toast(this, this.getString(com.yunke.yunxiaozhi.R$string.login_identity_empty));
            this.finish();
            return;
        }
    }

    private void initSwitchMode()
    {
        this.tvTitle.setText(com.yunke.yunxiaozhi.R$string.switch_company_title);
        this.phone = com.yunke.yunxiaozhi.data.AuthStore.getPhone(this);
        this.parseJsonIntoItems(com.yunke.yunxiaozhi.data.AuthStore.getIdentitiesJson(this));
        if (this.items.isEmpty()) {
            this.fetchCompaniesWithoutPasswordOrLogin();
            return;
        } else {
            this.showCompanyList(this.findCurrentCompanyIndex());
            return;
        }
    }

    private boolean isCurrentIdentity(org.json.JSONObject p7)
    {
        int v0 = 0;
        if (p7) {
            String v1 = com.yunke.yunxiaozhi.data.AuthStore.getUserId(this);
            String v2_2 = com.yunke.yunxiaozhi.data.AuthStore.getCompanyCode(this);
            String v3_1 = p7.optString("userId");
            boolean v7_1 = p7.optString("companyCode");
            if ((android.text.TextUtils.isEmpty(v2_2)) || (android.text.TextUtils.isEmpty(v7_1))) {
                if ((!android.text.TextUtils.isEmpty(v1)) && (android.text.TextUtils.equals(v1, v3_1))) {
                    v0 = 1;
                }
                return v0;
            } else {
                if (android.text.TextUtils.equals(v2_2, v7_1)) {
                    if ((!"personal".equals(v7_1)) || ((android.text.TextUtils.isEmpty(v1)) || ((android.text.TextUtils.isEmpty(v3_1)) || (android.text.TextUtils.equals(v1, v3_1))))) {
                        v0 = 1;
                    }
                    return v0;
                } else {
                    return 0;
                }
            }
        } else {
            return 0;
        }
    }

    public static android.content.Intent newIntent(android.content.Context p6, org.json.JSONArray p7, String p8, String p9, boolean p10)
    {
        return com.yunke.yunxiaozhi.ui.ChooseCompanyActivity.newIntent(p6, p7, p7, p8, p9, p10);
    }

    public static android.content.Intent newIntent(android.content.Context p2, org.json.JSONArray p3, org.json.JSONArray p4, String p5, String p6, boolean p7)
    {
        String v3_1;
        android.content.Intent v0_1 = new android.content.Intent(p2, com.yunke.yunxiaozhi.ui.ChooseCompanyActivity);
        v0_1.putExtra("extra_mode", 0);
        String v2_1 = "[]";
        if (p3 == null) {
            v3_1 = "[]";
        } else {
            v3_1 = p3.toString();
        }
        v0_1.putExtra("extra_identities", v3_1);
        if (p4 != null) {
            v2_1 = p4.toString();
        }
        v0_1.putExtra("extra_all_identities", v2_1);
        v0_1.putExtra("extra_phone", p5);
        v0_1.putExtra("extra_credential", p6);
        v0_1.putExtra("extra_password_mode", p7);
        return v0_1;
    }

    public static android.content.Intent newSwitchIntent(android.content.Context p2)
    {
        android.content.Intent v0_1 = new android.content.Intent(p2, com.yunke.yunxiaozhi.ui.ChooseCompanyActivity);
        v0_1.putExtra("extra_mode", 1);
        return v0_1;
    }

    private void parseJsonIntoItems(String p4)
    {
        this.items.clear();
        if (!android.text.TextUtils.isEmpty(p4)) {
            try {
                String v0_4 = new org.json.JSONArray(p4);
                int v4_2 = 0;
            } catch (int v4_1) {
                com.yunke.yunxiaozhi.common.XzLog.e("选择企业", "解析企业列表失败", v4_1);
                return;
            }
            while (v4_2 < v0_4.length()) {
                org.json.JSONObject v1_0 = v0_4.optJSONObject(v4_2);
                if (v1_0 != null) {
                    this.items.add(v1_0);
                }
                v4_2++;
            }
            return;
        } else {
            return;
        }
    }

    private void parseLoginExtras()
    {
        Exception v0_0 = this.getIntent();
        if (v0_0 != null) {
            this.phone = v0_0.getStringExtra("extra_phone");
            this.credential = v0_0.getStringExtra("extra_credential");
            this.passwordMode = v0_0.getBooleanExtra("extra_password_mode", 0);
            this.parseJsonIntoItems(v0_0.getStringExtra("extra_identities"));
            Exception v0_1 = v0_0.getStringExtra("extra_all_identities");
            if (!android.text.TextUtils.isEmpty(v0_1)) {
                try {
                    this.allIdentities = new org.json.JSONArray(v0_1);
                } catch (Exception v0_2) {
                    com.yunke.yunxiaozhi.common.XzLog.e("选择企业", "解析完整身份列表失败", v0_2);
                }
            }
            return;
        } else {
            return;
        }
    }

    private void renderList(int p13)
    {
        int v0_0 = android.view.LayoutInflater.from(this);
        this.llCompanyList.removeAllViews();
        this.rowViews.clear();
        this.nameViews.clear();
        this.checkViews.clear();
        int v2 = 0;
        while (v2 < this.items.size()) {
            android.widget.LinearLayout v3_4 = ((org.json.JSONObject) this.items.get(v2));
            android.view.View v4_1 = v0_0.inflate(com.yunke.yunxiaozhi.R$layout.item_choose_company, this.llCompanyList, 0);
            android.view.View v5_2 = v4_1.findViewById(com.yunke.yunxiaozhi.R$id.row_company);
            android.widget.TextView v6_2 = ((android.widget.TextView) v4_1.findViewById(com.yunke.yunxiaozhi.R$id.tv_company_name));
            android.widget.TextView v7_2 = ((android.widget.TextView) v4_1.findViewById(com.yunke.yunxiaozhi.R$id.tv_current_tag));
            android.widget.ImageView v8_2 = ((android.widget.ImageView) v4_1.findViewById(com.yunke.yunxiaozhi.R$id.iv_selected));
            int v9_1 = v3_4.optString("companyCode");
            String v10_1 = v3_4.optString("company");
            if (("personal".equals(v9_1)) && (android.text.TextUtils.isEmpty(v10_1))) {
                v10_1 = this.getString(com.yunke.yunxiaozhi.R$string.login_personal_identity);
            }
            android.widget.LinearLayout v3_6;
            v6_2.setText(v10_1);
            if ((this.mode != 1) || (!this.isCurrentIdentity(v3_4))) {
                v3_6 = 8;
            } else {
                v3_6 = 0;
            }
            v7_2.setVisibility(v3_6);
            v5_2.setOnClickListener(new com.yunke.yunxiaozhi.ui.ChooseCompanyActivity$$ExternalSyntheticLambda0(this, v2));
            this.rowViews.add(v5_2);
            this.nameViews.add(v6_2);
            this.checkViews.add(v8_2);
            this.llCompanyList.addView(v4_1);
            v2++;
        }
        if ((p13 < 0) || (p13 >= this.items.size())) {
            p13 = 0;
        }
        this.selectIndex(p13);
        return;
    }

    private void selectIndex(int p7)
    {
        this.selectedIndex = p7;
        int v7_2 = androidx.core.content.ContextCompat.getColor(this, com.yunke.yunxiaozhi.R$color.login_link_blue);
        int v0_1 = androidx.core.content.ContextCompat.getColor(this, com.yunke.yunxiaozhi.R$color.login_title_dark);
        int v2 = 0;
        while (v2 < this.items.size()) {
            int v3_2;
            if (v2 != this.selectedIndex) {
                v3_2 = 0;
            } else {
                v3_2 = 1;
            }
            int v5_0;
            Object vtmp4 = this.nameViews.get(v2);
            if (v3_2 == 0) {
                v5_0 = v0_1;
            } else {
                v5_0 = v7_2;
            }
            int v5_1;
            ((android.widget.TextView) vtmp4).setTextColor(v5_0);
            Object vtmp5 = this.checkViews.get(v2);
            if (v3_2 == 0) {
                v5_1 = com.yunke.yunxiaozhi.R$drawable.ic_login_check_off;
            } else {
                v5_1 = com.yunke.yunxiaozhi.R$drawable.ic_login_check_on;
            }
            ((android.widget.ImageView) vtmp5).setImageResource(v5_1);
            if (v2 < this.rowViews.size()) {
                int v3_3;
                Object vtmp7 = this.rowViews.get(v2);
                if (v3_2 == 0) {
                    v3_3 = 0;
                } else {
                    v3_3 = 220036095;
                }
                ((android.view.View) vtmp7).setBackgroundColor(v3_3);
            }
            v2++;
        }
        return;
    }

    private void setConfirmRequesting(boolean p2, int p3)
    {
        this.requesting = p2;
        if ((!this.isFinishing()) && (!this.isDestroyed())) {
            android.widget.TextView v2_1;
            if (p2 == null) {
                v2_1 = 1065353216;
            } else {
                v2_1 = 1061158912;
            }
            this.btnConfirm.setAlpha(v2_1);
            this.btnConfirm.setText(p3);
        }
        return;
    }

    private void showCompanyList(int p6)
    {
        int v1_0 = 8;
        this.pbLoading.setVisibility(8);
        this.llCompanyList.setVisibility(0);
        if ((this.mode == 1) && (this.items.size() <= 1)) {
            v1_0 = 0;
        }
        this.tvSwitchHint.setVisibility(v1_0);
        this.btnConfirm.setEnabled(1);
        this.btnConfirm.setText(com.yunke.yunxiaozhi.R$string.login_confirm);
        this.renderList(p6);
        return;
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

    synthetic void lambda$confirmSelection$3$com-yunke-yunxiaozhi-ui-ChooseCompanyActivity()
    {
        this.setConfirmRequesting(0, com.yunke.yunxiaozhi.R$string.login_confirm);
        return;
    }

    synthetic void lambda$confirmSelection$4$com-yunke-yunxiaozhi-ui-ChooseCompanyActivity()
    {
        com.yunke.yunxiaozhi.ui.AuthSessionNavigator.navigateOnAuthExpired(this, this.getString(com.yunke.yunxiaozhi.R$string.switch_company_need_relogin));
        return;
    }

    synthetic void lambda$onCreate$0$com-yunke-yunxiaozhi-ui-ChooseCompanyActivity(android.view.View p1)
    {
        this.finish();
        return;
    }

    synthetic void lambda$onCreate$1$com-yunke-yunxiaozhi-ui-ChooseCompanyActivity(android.view.View p1)
    {
        this.confirmSelection();
        return;
    }

    synthetic void lambda$renderList$2$com-yunke-yunxiaozhi-ui-ChooseCompanyActivity(int p1, android.view.View p2)
    {
        this.selectIndex(p1);
        return;
    }

    protected void onCreate(android.os.Bundle p3)
    {
        super.onCreate(p3);
        com.yunke.yunxiaozhi.ui.LoginUiHelper.applyLightStatusBar(this);
        this.setContentView(com.yunke.yunxiaozhi.R$layout.activity_choose_company);
        int v0 = 0;
        com.yunke.yunxiaozhi.ui.LoginUiHelper.applyStatusBarTopMargin(this.findViewById(com.yunke.yunxiaozhi.R$id.layout_choose_toolbar), 0);
        com.yunke.yunxiaozhi.ui.LoginUiHelper.applyBottomSafeAreaInsets(this.findViewById(16908290), 0);
        this.edgeSwipeBackHelper = com.yunke.yunxiaozhi.ui.EdgeSwipeBackHelper.attach(this);
        this.findViewById(com.yunke.yunxiaozhi.R$id.iv_back).setOnClickListener(new com.yunke.yunxiaozhi.ui.ChooseCompanyActivity$$ExternalSyntheticLambda3(this));
        this.tvTitle = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.tv_title));
        this.llCompanyList = ((android.widget.LinearLayout) this.findViewById(com.yunke.yunxiaozhi.R$id.ll_company_list));
        this.tvSwitchHint = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.tv_switch_hint));
        this.pbLoading = this.findViewById(com.yunke.yunxiaozhi.R$id.pb_loading);
        int v3_20 = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.btn_confirm_company));
        this.btnConfirm = v3_20;
        v3_20.setOnClickListener(new com.yunke.yunxiaozhi.ui.ChooseCompanyActivity$$ExternalSyntheticLambda4(this));
        if (this.getIntent() != null) {
            v0 = this.getIntent().getIntExtra("extra_mode", 0);
        }
        this.mode = v0;
        if (v0 != 1) {
            this.initLoginMode();
        } else {
            this.initSwitchMode();
        }
        return;
    }
}
