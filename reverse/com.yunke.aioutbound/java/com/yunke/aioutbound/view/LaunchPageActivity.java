package com.yunke.aioutbound.view;
public final class LaunchPageActivity extends com.yunke.module_base.view.activity.BaseAppCompatActivity {
    public static final synthetic int c;
    public kotlinx.coroutines.Job a;
    public boolean b;

    public LaunchPageActivity()
    {
        return;
    }

    public final void h()
    {
        if (!this.b) {
            this.b = 1;
            android.content.Context v0_2 = this.getContext();
            v0_2.getClass();
            com.alibaba.android.arouter.launcher.ARouter.getInstance().build("/App/LoginByCodeActivity").with(0).navigation(v0_2);
            this.finish();
            return;
        } else {
            return;
        }
    }

    public final void i()
    {
        if (!this.b) {
            this.b = 1;
            android.content.Context v0_2 = this.getContext();
            v0_2.getClass();
            com.alibaba.android.arouter.launcher.ARouter.getInstance().build("/App/MainActivity").with(0).navigation(v0_2);
            this.finish();
            return;
        } else {
            return;
        }
    }

    public final void initData()
    {
        kotlinx.coroutines.Job v0_0 = this.getTAG();
        v0_0.getClass();
        int v1_2 = com.yunke.lib_http.account.AccountManage.INSTANCE;
        s12.w("判断是否登录，isNormalAppMode=", " userId=", v1_2.getUserId(), v0_0, v1_2.isNormalAppMode());
        if (!v1_2.isNormalAppMode()) {
            v1_2.getYkAccount();
            if (v1_2.getUserId().length() <= 0) {
                int v1_0 = this.getApplicationContext();
                v1_0.getClass();
                com.yunke.lib_http.account.AccountReadySync.INSTANCE.start(v1_0);
                this.j();
                kotlinx.coroutines.Job v0_5 = this.a;
                if (v0_5 != null) {
                    kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_5, 0, 1, 0);
                }
                this.a = kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new i42(this, 0), 3, 0);
                return;
            } else {
                this.i();
                return;
            }
        } else {
            if (v1_2.getUserId().length() <= 0) {
                this.h();
                return;
            } else {
                this.i();
                return;
            }
        }
    }

    public final boolean isDefaultTitle()
    {
        return 0;
    }

    public final void j()
    {
        android.widget.Button v3_3 = ((com.yunke.aioutbound.databinding.ActivityLaunchPageBinding) this.viewBinding());
        if (v3_3 != null) {
            v3_3.progressBar.setVisibility(0);
            v3_3.tvWaitingTitle.setText(com.yunke.lib_common.R$string.launch_sync_workbench_title);
            v3_3.tvWaitingHint.setVisibility(0);
            v3_3.tvErrorMessage.setVisibility(8);
            v3_3.btnRetry.setVisibility(8);
            v3_3.btnGoLogin.setVisibility(8);
        }
        return;
    }

    public final void k(String p4)
    {
        if (!this.b) {
            int v0_4 = com.yunke.lib_http.account.AccountManage.INSTANCE;
            if (!v0_4.isNormalAppMode()) {
                if (v0_4.getUserId().length() == 0) {
                    v0_4.getYkAccount();
                }
                if (v0_4.getUserId().length() > 0) {
                    int v0_3 = this.getTAG();
                    v0_3.getClass();
                    int v1_1 = new StringBuilder("[");
                    v1_1.append(p4);
                    v1_1.append("] 已获取工作台登录信息，进入主页");
                    com.yunke.lib_common.util.LogUtil.w(v0_3, v1_1.toString());
                    kotlinx.coroutines.Job v4_3 = this.a;
                    if (v4_3 != null) {
                        kotlinx.coroutines.Job$DefaultImpls.cancel$default(v4_3, 0, 1, 0);
                    }
                    this.i();
                }
            }
        }
        return;
    }

    public final void onDestroy()
    {
        kotlinx.coroutines.Job v0 = this.a;
        if (v0 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0, 0, 1, 0);
        }
        this.a = 0;
        super.onDestroy();
        return;
    }

    public final void setListener()
    {
        com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_login_info_ready").observe(this, new e50(13, new bv0(this, 21)));
        android.widget.Button v0_2 = ((com.yunke.aioutbound.databinding.ActivityLaunchPageBinding) this.viewBinding());
        if (v0_2 != null) {
            android.widget.Button v0_3 = v0_2.btnRetry;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new h42(this, 0));
            }
        }
        android.widget.Button v0_5 = ((com.yunke.aioutbound.databinding.ActivityLaunchPageBinding) this.viewBinding());
        if (v0_5 != null) {
            android.widget.Button v0_6 = v0_5.btnGoLogin;
            if (v0_6 != null) {
                v0_6.setOnClickListener(new h42(this, 1));
            }
        }
        return;
    }
}
