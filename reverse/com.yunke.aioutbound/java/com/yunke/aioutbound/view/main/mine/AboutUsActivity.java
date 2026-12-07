package com.yunke.aioutbound.view.main.mine;
public final class AboutUsActivity extends com.yunke.module_base.view.activity.BaseListActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    private long lastVersionTapTime;
    private Runnable versionSingleClickRunnable;
    private int versionTapCount;
    private final android.os.Handler versionTapHandler;
    private final int versionTapTarget;
    private final long versionTapThresholdMs;

    public AboutUsActivity()
    {
        this.versionTapThresholdMs = 1000;
        this.versionTapTarget = 5;
        this.versionTapHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    public static final synthetic void access$performLogout(com.yunke.aioutbound.view.main.mine.AboutUsActivity p0)
    {
        p0.performLogout();
        return;
    }

    public static final synthetic com.yunke.aioutbound.view.main.mine.AboutUsViewModel access$viewModel(com.yunke.aioutbound.view.main.mine.AboutUsActivity p0)
    {
        return ((com.yunke.aioutbound.view.main.mine.AboutUsViewModel) p0.viewModel());
    }

    private final int executeShellCommand(String p4)
    {
        try {
            int v3_2 = Runtime.getRuntime().exec(new String[] {"klogd", "-c", p4})).waitFor();
            return v3_2;
        } catch (Exception v0_1) {
            int v3_0 = v3_2.getTAG();
            StringBuilder v1_1 = new StringBuilder("Error executing shell command: ");
            v1_1.append(p4);
            android.util.Log.e(v3_0, v1_1.toString(), v0_1);
            return -1;
        }
    }

    private final void grantHiddenPermissions()
    {
        new Thread(new r4(this, 1)).start();
        return;
    }

    private static final void grantHiddenPermissions$lambda$0(com.yunke.aioutbound.view.main.mine.AboutUsActivity p4)
    {
        int v0_3;
        int v0_4 = p4.getContext().getPackageName();
        u4 v1_4 = ee.i("pm grant ", v0_4, " android.permission.CAPTURE_AUDIO_OUTPUT");
        int v0_1 = ee.i("pm grant ", v0_4, " android.permission.MODIFY_PHONE_STATE");
        u4 v1_0 = p4.executeShellCommand(v1_4);
        int v0_2 = p4.executeShellCommand(v0_1);
        if ((v1_0 != null) || (v0_2 != 0)) {
            v0_3 = 0;
        } else {
            v0_3 = 1;
        }
        p4.runOnUiThread(new u4(v0_3, p4, 0));
        return;
    }

    private static final void grantHiddenPermissions$lambda$0$0(boolean p12, com.yunke.aioutbound.view.main.mine.AboutUsActivity p13)
    {
        if (p12 == 0) {
            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, p13.getContext(), p13.getString(com.yunke.lib_common.R$string.settings_hidden_fix_fail), 0, 4, 0);
            return;
        } else {
            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, p13.getContext(), p13.getString(com.yunke.lib_common.R$string.settings_hidden_fix_success), 0, 4, 0);
            return;
        }
    }

    private final void jumpToAgreementWeb(String p3, String p4)
    {
        android.content.Context v2_1 = this.getContext();
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putString("url", p3);
        v0_1.putString("title", p4);
        ee.z(v2_1, "/App/AgreementWebActivity", v0_1, v2_1);
        return;
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.main.mine.AboutUsActivity p0, java.util.ArrayList p1)
    {
        return com.yunke.aioutbound.view.main.mine.AboutUsActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    private static final void onItemClick$lambda$1(com.yunke.aioutbound.view.main.mine.AboutUsActivity p2)
    {
        void v2_1 = p2.onVersionSingleClick();
        v2_1.versionTapCount = 0;
        v2_1.lastVersionTapTime = 0;
        return;
    }

    private final void onVersionHiddenClick()
    {
        com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this.getContext(), this.getString(com.yunke.lib_common.R$string.settings_hidden_fix_start), 0, 4, 0);
        this.grantHiddenPermissions();
        return;
    }

    private final void onVersionSingleClick()
    {
        String v0_1 = ((com.yunke.aioutbound.view.main.mine.AboutUsViewModel) this.viewModel());
        if (v0_1 != null) {
            String v7_2 = this.getContext();
            v7_2.getClass();
            if (com.yunke.lib_http.account.AccountManage.INSTANCE.isNormalAppMode()) {
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_1), kotlinx.coroutines.Dispatchers.getIO(), 0, new x4(v7_2, v0_1, 0), 2, 0);
            } else {
                String v7_1 = v0_1.getTAG();
                v7_1.getClass();
                com.yunke.lib_common.util.LogUtil.i(v7_1, "工作机模式，跳过获取版本信息");
                return;
            }
        }
        return;
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.main.mine.AboutUsActivity p0)
    {
        return com.yunke.aioutbound.view.main.mine.AboutUsActivity.setListener$lambda$1(p0);
    }

    private final void performLogout()
    {
        com.yunke.lib_common.util.LogUtil.w("BleAccountManager", "clearAccount: 清除蓝牙账号信息");
        Exception v0_6 = com.yunke.lib_common.util.SharedManage.INSTANCE;
        v0_6.putString("key_ble_user_info", "");
        v0_6.putString("key_upgrade_ignored_version_codes", "");
        com.yunke.lib_common.util.LogUtil.w("js4", "已清除忽略版本列表");
        com.yunke.lib_http.account.AccountManage.INSTANCE.logout();
        try {
            this.stopService(new android.content.Intent(this, com.yunke.lib_call.service.CallingService));
        } catch (Exception v0_4) {
            v0_4.printStackTrace();
        }
        r22.V(this);
        try {
            b3.h();
        } catch (Exception v0_5) {
            v0_5.printStackTrace();
        }
        this.toLoginPage();
        return;
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.main.mine.AboutUsActivity p0)
    {
        return com.yunke.aioutbound.view.main.mine.AboutUsActivity.setLiveDataListener$lambda$3$0(p0);
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.view.main.mine.AboutUsActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.main.mine.AboutUsActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    public static synthetic kotlin.Unit s(com.yunke.aioutbound.view.main.mine.AboutUsActivity p0, com.yunke.module_api.bean.WHBAppVersionBean p1)
    {
        return com.yunke.aioutbound.view.main.mine.AboutUsActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.main.mine.AboutUsActivity p0)
    {
        p0.showLogoutConfirmDialog();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$1(com.yunke.aioutbound.view.main.mine.AboutUsActivity p3)
    {
        String v0_1 = p3.getContext().getString(com.yunke.lib_common.R$string.user_agreement_url);
        v0_1.getClass();
        String v1_0 = p3.getContext().getString(com.yunke.lib_common.R$string.user_agreement);
        v1_0.getClass();
        p3.jumpToAgreementWeb(v0_1, v1_0);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$2(com.yunke.aioutbound.view.main.mine.AboutUsActivity p3)
    {
        String v0_1 = p3.getContext().getString(com.yunke.lib_common.R$string.privacy_policy_url);
        v0_1.getClass();
        String v1_0 = p3.getContext().getString(com.yunke.lib_common.R$string.privacy_policy);
        v1_0.getClass();
        p3.jumpToAgreementWeb(v0_1, v1_0);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.main.mine.AboutUsActivity p0, java.util.ArrayList p1)
    {
        kotlin.Unit v0_1 = p0.getMAdapter();
        p1.getClass();
        v0_1.setList(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.main.mine.AboutUsActivity p2, com.yunke.module_api.bean.WHBAppVersionBean p3)
    {
        if (p3 != null) {
            com.yunke.aioutbound.view.window.VersionDialog v0_1 = new com.yunke.aioutbound.view.window.VersionDialog(p2);
            v0_1.d();
            v0_1.e(p3);
            v0_1.d = new xs3(p2, 2);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.main.mine.AboutUsActivity p1, String p2)
    {
        p2.getClass();
        if (p2.length() > 0) {
            qw4.d(p1, p2);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$3(com.yunke.aioutbound.view.main.mine.AboutUsActivity p2, Integer p3)
    {
        if (p3 != 0) {
            kw4.c(p2, p3.intValue(), new s4(p2, 1));
        } else {
            kw4.b();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$3$0(com.yunke.aioutbound.view.main.mine.AboutUsActivity p3)
    {
        androidx.lifecycle.MutableLiveData v3_4 = ((com.yunke.aioutbound.view.main.mine.AboutUsViewModel) p3.viewModel());
        if (v3_4 != null) {
            kotlinx.coroutines.Job v0 = v3_4.e;
            if (v0 != null) {
                kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0, 0, 1, 0);
            }
            v3_4.e = 0;
            v3_4.d.postValue(0);
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void showLogoutConfirmDialog()
    {
        com.yunke.module_base.view.dialog.MessageDialog v0_5 = new com.yunke.module_base.view.dialog.MessageDialog(this).onShow();
        v4 v1_9 = this.getString(com.yunke.lib_common.R$string.logout_confirm_title);
        v1_9.getClass();
        v0_5.setTitle(v1_9).setContent(this.getString(com.yunke.lib_common.R$string.logout_confirm_message)).setConfirm(this.getString(com.yunke.lib_common.R$string.confirm)).setCancel(this.getString(com.yunke.lib_common.R$string.cancel)).setOnClickListener(new v4(this));
        return;
    }

    public static synthetic void t(boolean p0, com.yunke.aioutbound.view.main.mine.AboutUsActivity p1)
    {
        com.yunke.aioutbound.view.main.mine.AboutUsActivity.grantHiddenPermissions$lambda$0$0(p0, p1);
        return;
    }

    private final void toLoginPage()
    {
        qe.a.e0();
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_4 = this.getContext();
        v0_4.getClass();
        com.alibaba.android.arouter.launcher.ARouter.getInstance().build("/App/LoginByCodeActivity").with(0).navigation(v0_4);
        com.yunke.lib_common.util.LogUtil.i("EVENT_LOGOUT", "发出退出广播 ");
        com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_logout").postLiveData(Boolean.TRUE);
        this.finish();
        return;
    }

    public static synthetic kotlin.Unit u(com.yunke.aioutbound.view.main.mine.AboutUsActivity p0)
    {
        return com.yunke.aioutbound.view.main.mine.AboutUsActivity.setListener$lambda$2(p0);
    }

    public static synthetic kotlin.Unit v(com.yunke.aioutbound.view.main.mine.AboutUsActivity p0, Integer p1)
    {
        return com.yunke.aioutbound.view.main.mine.AboutUsActivity.setLiveDataListener$lambda$3(p0, p1);
    }

    public static synthetic void w(com.yunke.aioutbound.view.main.mine.AboutUsActivity p0)
    {
        com.yunke.aioutbound.view.main.mine.AboutUsActivity.onItemClick$lambda$1(p0);
        return;
    }

    public static synthetic void x(com.yunke.aioutbound.view.main.mine.AboutUsActivity p0)
    {
        com.yunke.aioutbound.view.main.mine.AboutUsActivity.grantHiddenPermissions$lambda$0(p0);
        return;
    }

    public static synthetic kotlin.Unit y(com.yunke.aioutbound.view.main.mine.AboutUsActivity p0)
    {
        return com.yunke.aioutbound.view.main.mine.AboutUsActivity.setListener$lambda$0(p0);
    }

    public com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        return new com.yunke.aioutbound.view.main.mine.HelpCenterAdapter(this);
    }

    public androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityAboutUsBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public void initData()
    {
        super.initData();
        com.yunke.aioutbound.view.main.mine.AboutUsViewModel v0_5 = ((com.yunke.aioutbound.databinding.ActivityAboutUsBinding) this.viewBinding());
        if (v0_5 != null) {
            com.yunke.aioutbound.view.main.mine.AboutUsViewModel v0_10 = v0_5.tvLogout;
            if (v0_10 != null) {
                StringBuilder v2_1;
                if (!com.yunke.lib_http.account.AccountManage.INSTANCE.isPublicDomain()) {
                    v2_1 = 8;
                } else {
                    v2_1 = 0;
                }
                v0_10.setVisibility(v2_1);
            }
        }
        com.yunke.aioutbound.view.main.mine.AboutUsViewModel v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setMenuLayoutVisibility(8);
        }
        com.yunke.aioutbound.view.main.mine.AboutUsViewModel v0_2 = this.getToolBarView();
        if (v0_2 != null) {
            String v1_1 = this.getString(com.yunke.lib_common.R$string.about_us);
            v1_1.getClass();
            v0_2.setTitleText(v1_1);
        }
        com.yunke.aioutbound.view.main.mine.AboutUsViewModel v0_4 = ((com.yunke.aioutbound.databinding.ActivityAboutUsBinding) this.viewBinding());
        if (v0_4 != null) {
            com.yunke.aioutbound.view.main.mine.AboutUsViewModel v0_6 = v0_4.tvUserAgreement;
            if (v0_6 != null) {
                String v3_1 = this.getContext().getString(com.yunke.lib_common.R$string.user_agreement);
                StringBuilder v4_2 = new StringBuilder("《");
                v4_2.append(v3_1);
                v4_2.append("》");
                v0_6.setText(v4_2.toString());
            }
        }
        com.yunke.aioutbound.view.main.mine.AboutUsViewModel v0_8 = ((com.yunke.aioutbound.databinding.ActivityAboutUsBinding) this.viewBinding());
        if (v0_8 != null) {
            com.yunke.aioutbound.view.main.mine.AboutUsViewModel v0_9 = v0_8.tvPrivacyPolicy;
            if (v0_9 != null) {
                String v3_4 = this.getContext().getString(com.yunke.lib_common.R$string.privacy_policy);
                StringBuilder v4_5 = new StringBuilder("《");
                v4_5.append(v3_4);
                v4_5.append("》");
                v0_9.setText(v4_5.toString());
            }
        }
        com.yunke.aioutbound.view.main.mine.AboutUsViewModel v0_12 = ((com.yunke.aioutbound.databinding.ActivityAboutUsBinding) this.viewBinding());
        if (v0_12 != null) {
            com.yunke.aioutbound.view.main.mine.AboutUsViewModel v0_13 = v0_12.tvVersion;
            if (v0_13 != null) {
                String v1_6 = com.yunke.lib_common.util.AppUtil.INSTANCE.getVersionName(this);
                StringBuilder v2_4 = new StringBuilder("v");
                v2_4.append(v1_6);
                v0_13.setText(v2_4.toString());
            }
        }
        com.yunke.aioutbound.view.main.mine.AboutUsViewModel v0_15 = ((com.yunke.aioutbound.view.main.mine.AboutUsViewModel) this.viewModel());
        if (v0_15 != null) {
            v0_15.loadData(this);
        }
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onActivityResult(int p2, int p3, android.content.Intent p4)
    {
        super.onActivityResult(p2, p3, p4);
        if (p2 == 41217) {
            androidx.lifecycle.MutableLiveData v2_3 = ((com.yunke.aioutbound.view.main.mine.AboutUsViewModel) this.viewModel());
            if (v2_3 != null) {
                int v3_3 = v2_3.f;
                if (v3_3 != 0) {
                    if (!this.getPackageManager().canRequestPackageInstalls()) {
                        v2_3.f = 0;
                        v2_3.getToastLd().postValue(this.getString(com.yunke.lib_common.R$string.install_permission_denied));
                    } else {
                        v2_3.f = 0;
                        v2_3.b(this, v3_3);
                        return;
                    }
                }
            }
        }
        return;
    }

    public void onDestroy()
    {
        Runnable v0 = this.versionSingleClickRunnable;
        if (v0 != null) {
            this.versionTapHandler.removeCallbacks(v0);
        }
        super.onDestroy();
        return;
    }

    public bridge synthetic void onItemClick(android.view.View p1, int p2, Object p3)
    {
        this.onItemClick(p1, p2, ((u34) p3));
        return;
    }

    public void onItemClick(android.view.View p5, int p6, u34 p7)
    {
        p5.getClass();
        p7.getClass();
        if (kotlin.jvm.internal.Intrinsics.areEqual(p7.h(), this.getString(com.yunke.lib_common.R$string.version_code))) {
            r4 v5_1 = System.currentTimeMillis();
            if ((v5_1 - this.lastVersionTapTime) > this.versionTapThresholdMs) {
                this.versionTapCount = 1;
            } else {
                this.versionTapCount = (this.versionTapCount + 1);
            }
            this.lastVersionTapTime = v5_1;
            r4 v5_2 = this.versionSingleClickRunnable;
            if (v5_2 != null) {
                this.versionTapHandler.removeCallbacks(v5_2);
            }
            if (this.versionTapCount < this.versionTapTarget) {
                r4 v5_6 = new r4(this, 0);
                this.versionSingleClickRunnable = v5_6;
                this.versionTapHandler.postDelayed(v5_6, this.versionTapThresholdMs);
            } else {
                this.versionTapCount = 0;
                this.lastVersionTapTime = 0;
                this.onVersionHiddenClick();
                return;
            }
        }
        return;
    }

    public void setListener()
    {
        s4 v1_9;
        super.setListener();
        com.yunke.lib_common.listener.ViewClick v0 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        s4 v1_8 = ((com.yunke.aioutbound.databinding.ActivityAboutUsBinding) this.viewBinding());
        android.widget.TextView v2 = 0;
        if (v1_8 == null) {
            v1_9 = 0;
        } else {
            v1_9 = v1_8.tvLogout;
        }
        s4 v1_2;
        v0.setOnTouchListener(v1_9, new s4(this, 2));
        s4 v1_1 = ((com.yunke.aioutbound.databinding.ActivityAboutUsBinding) this.viewBinding());
        if (v1_1 == null) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.tvUserAgreement;
        }
        v0.setOnTouchListener(v1_2, new s4(this, 3));
        s4 v1_4 = ((com.yunke.aioutbound.databinding.ActivityAboutUsBinding) this.viewBinding());
        if (v1_4 != null) {
            v2 = v1_4.tvPrivacyPolicy;
        }
        v0.setOnTouchListener(v2, new s4(this, 0));
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_7 = ((com.yunke.aioutbound.view.main.mine.AboutUsViewModel) this.viewModel());
        if (v0_7 != null) {
            androidx.lifecycle.MutableLiveData v0_11 = v0_7.a;
            if (v0_11 != null) {
                v0_11.observe(this, new z(1, new t4(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.main.mine.AboutUsViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new z(1, new t4(this, 1)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_5 = ((com.yunke.aioutbound.view.main.mine.AboutUsViewModel) this.viewModel());
        if (v0_5 != null) {
            androidx.lifecycle.MutableLiveData v0_6 = v0_5.c;
            if (v0_6 != null) {
                v0_6.observe(this, new z(1, new t4(this, 2)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_9 = ((com.yunke.aioutbound.view.main.mine.AboutUsViewModel) this.viewModel());
        if (v0_9 != null) {
            androidx.lifecycle.MutableLiveData v0_10 = v0_9.d;
            if (v0_10 != null) {
                v0_10.observe(this, new z(1, new t4(this, 3)));
            }
        }
        return;
    }
}
