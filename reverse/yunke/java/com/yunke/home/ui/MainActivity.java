package com.yunke.home.ui;
public final class MainActivity extends com.android.lib.base.activity.BaseActivity {
    public static final com.yunke.home.ui.MainActivity$Companion Companion;
    public final kotlin.c a;
    public androidx.fragment.app.Fragment b;
    public com.lxj.xpopup.core.BasePopupView c;
    public com.yunke.home.model.response.VersionInfo d;
    public com.yunke.home.ui.dialog.UpgradeDialog e;
    public com.yunke.home.ui.MainActivity$b f;
    public com.yunke.home.ui.MainActivity$a g;
    public com.lxj.xpopup.core.BasePopupView h;
    public boolean i;

    static MainActivity()
    {
        com.yunke.home.ui.MainActivity.Companion = new com.yunke.home.ui.MainActivity$Companion(0);
        return;
    }

    public MainActivity()
    {
        this.a = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.MainViewModel), new com.yunke.home.ui.MainActivity$special$$inlined$viewModels$default$2(this), new com.yunke.home.ui.MainActivity$special$$inlined$viewModels$default$1(this), new com.yunke.home.ui.MainActivity$special$$inlined$viewModels$default$3(0, this));
        return;
    }

    private final void G()
    {
        this.z().z().observe(this, new com.yunke.home.ui.MainActivity$c(new com.yunke.home.ui.MainActivity$subscribe$1(this)));
        this.z().w().observe(this, new com.yunke.home.ui.MainActivity$c(new com.yunke.home.ui.MainActivity$subscribe$2(this)));
        this.z().D().observe(this, new com.yunke.home.ui.MainActivity$c(new com.yunke.home.ui.MainActivity$subscribe$3(this)));
        return;
    }

    public static final synthetic androidx.fragment.app.Fragment n(com.yunke.home.ui.MainActivity p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.home.ui.dialog.UpgradeDialog o(com.yunke.home.ui.MainActivity p0)
    {
        return p0.e;
    }

    public static final synthetic com.lxj.xpopup.core.BasePopupView p(com.yunke.home.ui.MainActivity p0)
    {
        return p0.h;
    }

    public static final synthetic com.lxj.xpopup.core.BasePopupView q(com.yunke.home.ui.MainActivity p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.home.model.response.VersionInfo r(com.yunke.home.ui.MainActivity p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.home.ui.MainViewModel s(com.yunke.home.ui.MainActivity p0)
    {
        return p0.z();
    }

    public static final synthetic void t(com.yunke.home.ui.MainActivity p0, com.yunke.home.model.response.VersionInfo p1, String p2)
    {
        p0.A(p1, p2);
        return;
    }

    public static final synthetic void u(com.yunke.home.ui.MainActivity p0)
    {
        p0.D();
        return;
    }

    public static final synthetic void v(com.yunke.home.ui.MainActivity p0, androidx.fragment.app.Fragment p1)
    {
        p0.b = p1;
        return;
    }

    public static final synthetic void w(com.yunke.home.ui.MainActivity p0, com.yunke.home.model.response.VersionInfo p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void x(com.yunke.home.ui.MainActivity p0, String p1)
    {
        p0.E(p1);
        return;
    }

    public static final synthetic void y(com.yunke.home.ui.MainActivity p0, com.yunke.home.model.response.VersionInfo p1)
    {
        p0.F(p1);
        return;
    }

    public final void A(com.yunke.home.model.response.VersionInfo p9, String p10)
    {
        com.yunke.base.utils.k v0_0 = this.c;
        if (v0_0 != null) {
            v0_0.p();
        }
        androidx.lifecycle.LifecycleCoroutineScope v2_1 = Boolean.FALSE;
        int v3_0 = 0;
        this.h = new y1.a$a(this).i(v2_1).p(v2_1).h(0).n(1).o(v3_0).k(v3_0).j(v2_1).d(new com.yunke.home.ui.dialog.InstallingDialog(this)).J();
        com.yunke.base.utils.k.a.a(com.yunke.base.YKAppContext.Companion.getContext(), p10);
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.MainActivity$realInstallApk$1(p9, this, 0), 3, 0);
        return;
    }

    public final void B()
    {
        if (this.g == null) {
            this.g = new com.yunke.home.ui.MainActivity$a(this);
        }
        try {
            androidx.core.content.ContextCompat.registerReceiver(this, this.g, new android.content.IntentFilter("com.yunke.livem.action.ACCOUNT_BLOCKED"), 4);
            return;
        } catch (Throwable v3_1) {
            timber.log.Timber.a.s(v3_1);
            return;
        }
    }

    public final void C()
    {
        if (this.f != null) {
            try {
                Throwable v0_9 = androidx.localbroadcastmanager.content.LocalBroadcastManager.getInstance(com.yunke.base.YKAppContext.Companion.getContext());
                timber.log.Timber$a v1_3 = this.f;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_3);
                v0_9.unregisterReceiver(v1_3);
            } catch (Throwable v0_1) {
                timber.log.Timber.a.s(v0_1);
            }
        } else {
            this.f = new com.yunke.home.ui.MainActivity$b(this);
        }
        Throwable v0_7 = androidx.localbroadcastmanager.content.LocalBroadcastManager.getInstance(com.yunke.base.YKAppContext.Companion.getContext());
        com.yunke.home.ui.MainActivity$b v3_1 = this.f;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1);
        v0_7.registerReceiver(v3_1, new android.content.IntentFilter("com.yunke.startLive"));
        return;
    }

    public final void D()
    {
        if (!this.i) {
            String[] v0_10 = kotlin.collections.o.m(new String[] {"android.permission.CAMERA", "android.permission.RECORD_AUDIO"}));
            int v1_3 = new java.util.ArrayList();
            String[] v0_1 = v0_10.iterator();
            while (v0_1.hasNext()) {
                String v2_4 = v0_1.next();
                if (androidx.core.content.ContextCompat.checkSelfPermission(this, ((String) v2_4)) != 0) {
                    v1_3.add(v2_4);
                }
            }
            if (!v1_3.isEmpty()) {
                this.i = 1;
                String v2_2 = new StringBuilder();
                v2_2.append("申请运行时权限: ");
                v2_2.append(v1_3);
                Object[] v4 = new Object[0];
                timber.log.Timber.a.k(v2_2.toString(), v4);
                String[] v0_6 = new String[0];
                androidx.core.app.ActivityCompat.requestPermissions(this, ((String[]) v1_3.toArray(v0_6)), 1001);
                return;
            }
        }
        return;
    }

    public final void E(String p14)
    {
        y1.a$a v0_3 = new y1.a$a(this).n(1).j(Boolean.TRUE);
        String v3 = this.getString(com.yunke.home.R$string.login_account_living_title);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3, "getString(...)");
        String v7 = this.getString(com.yunke.home.R$string.text_ok);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7, "getString(...)");
        v0_3.d(new com.yunke.home.ui.dialog.CommonDialog(this, v3, p14, 0, 0, v7, 0, 0, 0, 464, 0)).J();
        return;
    }

    public final void F(com.yunke.home.model.response.VersionInfo p4)
    {
        this.e = new com.yunke.home.ui.dialog.UpgradeDialog(this, p4, new com.yunke.home.ui.MainActivity$showUpgradeDialog$1(this, p4));
        com.yunke.home.ui.dialog.UpgradeDialog v0_3 = Boolean.FALSE;
        this.c = new y1.a$a(this).i(v0_3).p(v0_3).h(0).n(1).o(int v1_1).k(0).j(v0_3).d(this.e).J();
        return;
    }

    public Integer layout()
    {
        return Integer.valueOf(com.yunke.base.R$layout.app_base_activity);
    }

    public bridge synthetic Object layout()
    {
        return this.layout();
    }

    public void onDestroy()
    {
        Throwable v0_0 = this.h;
        if (v0_0 != null) {
            v0_0.p();
        }
        Throwable v0_4 = this.c;
        if (v0_4 != null) {
            v0_4.p();
        }
        com.yunke.home.model.AppDownloadManager.INSTANCE.cancelAll();
        Throwable v0_6 = this.f;
        if (v0_6 != null) {
            try {
                androidx.localbroadcastmanager.content.LocalBroadcastManager.getInstance(com.yunke.base.YKAppContext.Companion.getContext()).unregisterReceiver(v0_6);
            } catch (Throwable v0_1) {
                timber.log.Timber.a.s(v0_1);
            }
        }
        Throwable v0_2 = this.g;
        if (v0_2 != null) {
            try {
                this.unregisterReceiver(v0_2);
            } catch (Throwable v0_3) {
                timber.log.Timber.a.s(v0_3);
            }
        }
        super.onDestroy();
        return;
    }

    public void onResume()
    {
        super.onResume();
        com.yunke.home.ui.MainViewModel.G(this.z(), 0, 1, 0);
        return;
    }

    public void setupViews(android.os.Bundle p3)
    {
        com.gyf.immersionbar.i.m0(this).f0(1, 1045220557).E();
        this.G();
        this.C();
        this.B();
        if (com.yunke.base.utils.DeviceBrandUtil.a.i()) {
            com.yunke.base.utils.WorkPhonePermissionsUtil.a.a(this);
        }
        return;
    }

    public final com.yunke.home.ui.MainViewModel z()
    {
        return ((com.yunke.home.ui.MainViewModel) this.a.getValue());
    }
}
