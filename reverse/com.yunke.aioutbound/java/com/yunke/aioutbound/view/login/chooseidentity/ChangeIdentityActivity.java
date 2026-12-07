package com.yunke.aioutbound.view.login.chooseidentity;
public final class ChangeIdentityActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    public static final me0 Companion = None;
    private static final String TAG = "ChangeIdentityActivity";
    private hg4 adapter;
    private String currentCompanyCode;

    static ChangeIdentityActivity()
    {
        com.yunke.aioutbound.view.login.chooseidentity.ChangeIdentityActivity.Companion = new me0();
        return;
    }

    public ChangeIdentityActivity()
    {
        this.currentCompanyCode = "";
        return;
    }

    private final void handleCompanyList(java.util.List p6)
    {
        if (!p6.isEmpty()) {
            java.util.ArrayList v0_3 = ((Iterable) p6).iterator();
            do {
                Object v1_0;
                String v2 = 0;
                if (!v0_3.hasNext()) {
                    v1_0 = 0;
                    break;
                } else {
                    v1_0 = v0_3.next();
                }
            } while(!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.module_api.bean.CompanyConfigBean) v1_0).getCompanyCode(), this.currentCompanyCode));
            Object v1_1 = ((com.yunke.module_api.bean.CompanyConfigBean) v1_0);
            if (v1_1 != null) {
                this.showCurrentCompany(v1_1);
            }
            java.util.ArrayList v0_2 = new java.util.ArrayList();
            java.util.Iterator v6_1 = ((Iterable) p6).iterator();
            while (v6_1.hasNext()) {
                Object v1_3 = v6_1.next();
                if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.module_api.bean.CompanyConfigBean) v1_3).getCompanyCode(), this.currentCompanyCode)) {
                    v0_2.add(v1_3);
                }
            }
            String v5_1 = this.adapter;
            if (v5_1 != null) {
                v2 = v5_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
            }
            v2.getClass();
            v2.b = v0_2;
            v2.notifyDataSetChanged();
            return;
        } else {
            return;
        }
    }

    private static final kotlin.Unit initData$lambda$0(com.yunke.aioutbound.view.login.chooseidentity.ChangeIdentityActivity p0, java.util.List p1)
    {
        p1.getClass();
        p0.handleCompanyList(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit initData$lambda$1(com.yunke.aioutbound.view.login.chooseidentity.ChangeIdentityActivity p6, Boolean p7)
    {
        if (p7.booleanValue()) {
            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, p6, p6.getString(com.yunke.lib_common.R$string.switch_enterprise_success), 0, 4, 0);
            p6.setResult(-1);
            com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_check_account").postLiveData(Boolean.TRUE);
            p6.finish();
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void initRecyclerView()
    {
        this.adapter = new hg4(new le0(this, 2));
        androidx.recyclerview.widget.RecyclerView v0_4 = ((com.yunke.aioutbound.databinding.ActivityChangeIdentityBinding) this.viewBinding());
        if (v0_4 != null) {
            androidx.recyclerview.widget.RecyclerView v0_1 = v0_4.rv;
            if (v0_1 != null) {
                v0_1.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
                int v1_3 = this.adapter;
                if (v1_3 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    v1_3 = 0;
                }
                v0_1.setAdapter(v1_3);
                ee.x(com.yunke.lib_common.util.DisplayUtil.dip2px(this, 1092616192), 0, com.yunke.lib_common.util.DisplayUtil.dip2px(this, 1092616192), 0, v0_1);
            }
        }
        return;
    }

    private static final kotlin.Unit initRecyclerView$lambda$0(com.yunke.aioutbound.view.login.chooseidentity.ChangeIdentityActivity p0, com.yunke.module_api.bean.CompanyConfigBean p1)
    {
        p1.getClass();
        p0.onSwitchCompanyClick(p1);
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic void l(com.yunke.aioutbound.view.login.chooseidentity.ChangeIdentityActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.chooseidentity.ChangeIdentityActivity.setListener$lambda$0(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit m(com.yunke.aioutbound.view.login.chooseidentity.ChangeIdentityActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.login.chooseidentity.ChangeIdentityActivity.initData$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit n(com.yunke.aioutbound.view.login.chooseidentity.ChangeIdentityActivity p0, com.yunke.module_api.bean.CompanyConfigBean p1)
    {
        return com.yunke.aioutbound.view.login.chooseidentity.ChangeIdentityActivity.initRecyclerView$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.login.chooseidentity.ChangeIdentityActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.login.chooseidentity.ChangeIdentityActivity.initData$lambda$1(p0, p1);
    }

    private final void onSwitchCompanyClick(com.yunke.module_api.bean.CompanyConfigBean p14)
    {
        if (!p14.isDisAllowLogin()) {
            int v13_4 = p14.getCompanyCode();
            String v0_1 = p14.getUserId();
            if ((v13_4 != 0) && (!kotlin.text.StringsKt.isBlank(v13_4))) {
                if (!kotlin.text.StringsKt.isBlank(v0_1)) {
                    String v14_1 = p14.getYkPhoneHost();
                    if ((v14_1 != null) && (v14_1.length() != 0)) {
                        com.yunke.aioutbound.view.login.chooseidentity.ChangeIdentityViewModel v2_1 = ((com.yunke.aioutbound.view.login.chooseidentity.ChangeIdentityViewModel) this.viewModel());
                        if (v2_1 != null) {
                            v0_1.getClass();
                            android.content.Context v1_4 = v2_1.getContext();
                            v1_4.getClass();
                            if (com.yunke.lib_common.util.NetworkManager.INSTANCE.isNetworkAvailable(v1_4)) {
                                pe0 v3_3 = new pe0(v13_4, v0_1, 0);
                                u v4_2 = new u(6, v2_1, v14_1);
                                j0 v5_1 = new j0(v2_1, 18);
                                String v7_0 = v1_4.getString(com.yunke.lib_common.R$string.switch_enterprise_switching);
                                v7_0.getClass();
                                com.yunke.module_base.vm.BaseViewModel.httpRequest$default(v2_1, v3_3, v4_2, v5_1, 1, v7_0, 0, 0, 96, 0);
                            } else {
                                v2_1.getToastLd().postValue(v1_4.getString(com.yunke.lib_common.R$string.login_network_error));
                                return;
                            }
                        }
                        return;
                    } else {
                        com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this, this.getString(com.yunke.lib_common.R$string.switch_enterprise_server_empty), 0, 4, 0);
                        return;
                    }
                } else {
                    com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this, this.getString(com.yunke.lib_common.R$string.switch_enterprise_user_id_empty), 0, 4, 0);
                    return;
                }
            } else {
                com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this, this.getString(com.yunke.lib_common.R$string.switch_enterprise_code_empty), 0, 4, 0);
                return;
            }
        } else {
            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this, this.getString(com.yunke.lib_common.R$string.switch_enterprise_bound_work_phone), 0, 4, 0);
            return;
        }
    }

    private static final void setListener$lambda$0(com.yunke.aioutbound.view.login.chooseidentity.ChangeIdentityActivity p0, android.view.View p1)
    {
        p0.finish();
        return;
    }

    private final void showCurrentCompany(com.yunke.module_api.bean.CompanyConfigBean p4)
    {
        com.yunke.aioutbound.databinding.ActivityChangeIdentityBinding v0_1 = ((com.yunke.aioutbound.databinding.ActivityChangeIdentityBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.TextView v1 = v0_1.tvName;
            String v2_0 = p4.getCompany();
            if (v2_0 == null) {
                v2_0 = this.getString(com.yunke.lib_common.R$string.switch_enterprise_name_not_set);
                v2_0.getClass();
            }
            v1.setText(v2_0);
            ((com.bumptech.glide.RequestBuilder) com.bumptech.glide.Glide.with(this).load(p4.getHeadUrl()).error(ep3.ic_work_head)).into(v0_1.circleImageView);
        }
        return;
    }

    public void initData()
    {
        this.currentCompanyCode = com.yunke.lib_http.account.AccountManage.INSTANCE.getCompany();
        this.initRecyclerView();
        String v0_11 = ((com.yunke.aioutbound.view.login.chooseidentity.ChangeIdentityViewModel) this.viewModel());
        if (v0_11 != null) {
            v0_11.loadData(this);
        }
        String v0_2 = ((com.yunke.aioutbound.view.login.chooseidentity.ChangeIdentityViewModel) this.viewModel());
        if (v0_2 != null) {
            String v0_3 = v0_2.a;
            if (v0_3 != null) {
                v0_3.observe(this, new z(8, new le0(this, 0)));
            }
        }
        String v0_6 = ((com.yunke.aioutbound.view.login.chooseidentity.ChangeIdentityViewModel) this.viewModel());
        if (v0_6 != null) {
            String v0_7 = v0_6.b;
            if (v0_7 != null) {
                v0_7.observe(this, new z(8, new le0(this, 1)));
            }
        }
        androidx.lifecycle.MutableLiveData v8_2 = ((com.yunke.aioutbound.view.login.chooseidentity.ChangeIdentityViewModel) this.viewModel());
        if (v8_2 != null) {
            String v0_8 = v8_2.getContext();
            v0_8.getClass();
            if (com.yunke.lib_common.util.NetworkManager.INSTANCE.isNetworkAvailable(v0_8)) {
                String v1_4 = v0_8.getString(com.yunke.lib_common.R$string.switch_enterprise_loading);
                v1_4.getClass();
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v8_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new oe0(v8_2, v1_4, v0_8, 0), 2, 0);
            } else {
                v8_2.getToastLd().postValue(v0_8.getString(com.yunke.lib_common.R$string.login_network_error));
                return;
            }
        }
        return;
    }

    public void setListener()
    {
        android.widget.ImageButton v0_1 = ((com.yunke.aioutbound.databinding.ActivityChangeIdentityBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.ImageButton v0_2 = v0_1.ibBack;
            if (v0_2 != null) {
                v0_2.setOnClickListener(new i(this, 12));
            }
        }
        return;
    }
}
