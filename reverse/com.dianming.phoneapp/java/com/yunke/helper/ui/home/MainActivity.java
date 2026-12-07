package com.yunke.helper.ui.home;
public final class MainActivity extends com.yunke.helper.ui.base.BaseActivity implements android.view.View$OnClickListener {
    public static final com.yunke.helper.ui.home.MainActivity$Companion p;
    public static final int q;
    private static boolean r;
    private final kotlin.Lazy a;
    private final kotlin.Lazy b;
    private final kotlin.Lazy c;
    private com.yunke.helper.ui.databinding.ActivityMain2Binding d;
    private androidx.navigation.NavController e;
    private final int f;
    private boolean g;
    private com.lxj.xpopup.core.BasePopupView h;
    private androidx.appcompat.app.AlertDialog i;
    private androidx.appcompat.app.AlertDialog j;
    private boolean k;
    private String l;
    private android.content.BroadcastReceiver m;
    private boolean n;
    private com.yunke.helper.receiver.PageShowBroadcastReceiver o;

    static MainActivity()
    {
        com.yunke.helper.ui.home.MainActivity.p = new com.yunke.helper.ui.home.MainActivity$Companion(0);
        com.yunke.helper.ui.home.MainActivity.q = 8;
        com.yunke.helper.ui.home.MainActivity.r = 1;
        return;
    }

    public MainActivity()
    {
        this.a = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.home.viewmodel.MainViewModel), new com.yunke.helper.ui.home.MainActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.home.MainActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.home.MainActivity$special$$inlined$viewModels$default$3(0, this));
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.home.viewmodel.MainShareViewModel), new com.yunke.helper.ui.home.MainActivity$special$$inlined$viewModels$default$5(this), new com.yunke.helper.ui.home.MainActivity$special$$inlined$viewModels$default$4(this), new com.yunke.helper.ui.home.MainActivity$special$$inlined$viewModels$default$6(0, this));
        this.c = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel), new com.yunke.helper.ui.home.MainActivity$special$$inlined$viewModels$default$8(this), new com.yunke.helper.ui.home.MainActivity$special$$inlined$viewModels$default$7(this), new com.yunke.helper.ui.home.MainActivity$special$$inlined$viewModels$default$9(0, this));
        this.f = 1002;
        this.l = "";
        return;
    }

    private static final void A0(com.yunke.helper.ui.home.MainActivity p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.B0(p2).x0(p2);
        return;
    }

    private final void B0(int p7)
    {
        boolean v0_0 = this.d;
        if (!v0_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        Boolean[] v2 = new Boolean[5];
        int v4_6 = 0;
        while(true) {
            Boolean v5_0 = 1;
            if (v4_6 >= 5) {
                break;
            }
            if (v4_6 != p7) {
                v5_0 = 0;
            }
            v2[v4_6] = Boolean.valueOf(v5_0);
            v4_6++;
        }
        v0_0.ivHome.setSelected(v2[0].booleanValue());
        v0_0.tvHome.setSelected(v2[0].booleanValue());
        v0_0.ivCl.setSelected(v2[1].booleanValue());
        v0_0.tvCl.setSelected(v2[1].booleanValue());
        v0_0.ivC.setSelected(v2[2].booleanValue());
        v0_0.tvC.setSelected(v2[2].booleanValue());
        v0_0.ivCr.setSelected(v2[3].booleanValue());
        v0_0.tvCr.setSelected(v2[3].booleanValue());
        v0_0.ivMine.setSelected(v2[4].booleanValue());
        v0_0.tvMine.setSelected(v2[4].booleanValue());
        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.l.b(0);
        return;
    }

    private final void C0()
    {
        com.hjq.permissions.g0.a0(this).q(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"})).s(new com.yunke.helper.ui.home.MainActivity$setExternalPermissions$1());
        return;
    }

    private final void E0()
    {
        if ((com.yunke.login.l0.A().x()) && ((com.yunke.helper.utils.k.d(this)) && (!android.text.TextUtils.isEmpty(com.yunke.common.utils.b0.h("key_miui_imei", ""))))) {
            com.umeng.analytics.MobclickAgent.onProfileSignIn(com.yunke.common.utils.b0.h("key_miui_imei", ""));
        }
        return;
    }

    private final void F0()
    {
        androidx.navigation.NavController v0_3;
        androidx.navigation.NavController v0_2 = this.getSupportFragmentManager().findFragmentById(2131364154);
        if (!(v0_2 instanceof androidx.navigation.fragment.NavHostFragment)) {
            v0_3 = 0;
        } else {
            v0_3 = ((androidx.navigation.fragment.NavHostFragment) v0_2);
        }
        if (v0_3 != null) {
            androidx.navigation.NavController v0_1 = v0_3.getNavController();
            if (v0_1 != null) {
                this.e = v0_1;
            }
        }
        return;
    }

    private final void G0()
    {
        this.m = new com.yunke.helper.ui.home.MainActivity$setupRestartDialogReceiver$1(this);
        return;
    }

    private final void H0(com.yunke.common.net.entity.VipInfoEntity p8)
    {
        com.yunke.helper.ui.home.MainActivity$showAppVipDialog$1 v1_0 = "";
        int v2_6 = com.yunke.common.utils.b0.h("KEY_APP_VIP_TYPE_DIALOG", "");
        int v3_0 = com.yunke.helper.utils.DateTimeFormatterUtil.a;
        String v4 = v3_0.h();
        if ((!android.text.TextUtils.isEmpty(v2_6)) && (kotlin.jvm.internal.Intrinsics.areEqual(v2_6, v4))) {
            if (kotlin.jvm.internal.Intrinsics.areEqual("0", p8.getIsVip())) {
                this.K0();
            }
        } else {
            if ((!android.text.TextUtils.isEmpty(p8.getDeadLine())) || (!kotlin.jvm.internal.Intrinsics.areEqual("0", p8.getIsVip()))) {
                int v2_5 = p8.getDeadLine();
                if (v2_5 != 0) {
                    v1_0 = v2_5;
                }
                com.yunke.helper.ui.home.MainActivity$showAppVipDialog$1 v1_1 = com.yunke.common.utils.e.e(v1_0);
                if (!android.text.TextUtils.isEmpty(v1_1)) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "vipTime");
                    com.yunke.helper.ui.home.MainActivity$showAppVipDialog$1 v1_3 = ((int) v3_0.k(v1_1));
                    int v2_9 = v3_0.l(v1_3);
                    if (v2_9 == 3) {
                    } else {
                        com.yunke.common.utils.b0.s("KEY_APP_VIP_TYPE_DIALOG", v4);
                        com.yunke.helper.dialog.AppVipToastDialog v0_1 = 1;
                        com.lxj.xpopup.core.BasePopupView v8_5 = new com.lxj.xpopup.XPopup$Builder(this).V(1);
                        if (v2_9 != 1) {
                            v0_1 = 0;
                        }
                        v8_5.M(Boolean.valueOf(v0_1)).N(Boolean.FALSE).r(new com.yunke.helper.dialog.AppVipToastDialog(this, v1_3, v2_9).Z(new com.yunke.helper.ui.home.MainActivity$showAppVipDialog$1(v2_9, this))).P();
                        return;
                    }
                }
            } else {
                com.yunke.common.utils.b0.s("KEY_APP_VIP_TYPE_DIALOG", v4);
                this.K0();
                return;
            }
        }
        return;
    }

    private final void I0()
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual("工具箱", com.blankj.utilcode.util.h.l())) {
            this.getWindow().getDecorView().post(new com.yunke.helper.ui.home.h(this));
            return;
        } else {
            return;
        }
    }

    public static synthetic void J(com.yunke.helper.ui.home.MainActivity p0)
    {
        com.yunke.helper.ui.home.MainActivity.b0(p0);
        return;
    }

    private static final void J0(com.yunke.helper.ui.home.MainActivity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        retrofit2.Call v0_5 = p5.getSystemService("clipboard");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_5, "null cannot be cast to non-null type android.content.ClipboardManager");
        retrofit2.Call v0_9 = ((android.content.ClipboardManager) v0_5).getPrimaryClip();
        if ((v0_9 != null) && (v0_9.getItemCount() > 0)) {
            retrofit2.Call v0_1 = v0_9.getItemAt(0);
            if ((v0_1 != null) && (v0_1.getText() != null)) {
                retrofit2.Call v0_4 = v0_1.getText().toString();
                if ((kotlin.text.StringsKt.startsWith$default(v0_4, "http", 0, 2, 0)) && (!kotlin.jvm.internal.Intrinsics.areEqual(v0_4, "https://s.yk-m.cn/wxz/PpXmZq"))) {
                    com.yunke.common.net.d.witchNewWxz().l2(new com.yunke.common.net.request.probe.ParseArticleBody().setOriginUrl(v0_4)).enqueue(new com.yunke.helper.ui.home.MainActivity$showArticle$1$1(p5));
                }
            }
        }
        return;
    }

    public static synthetic void K(com.yunke.common.net.entity.UpdateAppEntity p0, String p1, com.yunke.helper.ui.home.MainActivity p2)
    {
        com.yunke.helper.ui.home.MainActivity.v0(p0, p1, p2);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.home.MainActivity p0)
    {
        com.yunke.helper.ui.home.MainActivity.J0(p0);
        return;
    }

    private final void L0()
    {
        return;
    }

    public static synthetic void M(com.yunke.helper.ui.home.MainActivity p0, int p1)
    {
        com.yunke.helper.ui.home.MainActivity.A0(p0, p1);
        return;
    }

    private final void M0()
    {
        android.content.Intent v0_0 = com.yunke.common.net.PrivateDomainAddress.a;
        if (!v0_0.a()) {
            Class v1_6 = com.yunke.common.net.d.h();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "getWxzBaseUrl()");
            if (!v0_0.w(v1_6, "lizihang.com")) {
                Class v1_1 = com.yunke.common.net.d.h();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getWxzBaseUrl()");
                if (!v0_0.w(v1_1, "yoncsp.cn")) {
                    return;
                }
            }
        }
        if (!android.text.TextUtils.isEmpty(com.yunke.common.i.d().getUserId())) {
            android.content.Intent v0_7 = com.yunke.repository.db.AppDB.Companion.get(this).getTaskTimeoutRetryModel();
            Class v1_4 = com.yunke.common.i.d().getUserId();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "getUser().userId");
            android.content.Intent v0_8 = v0_7.taskTimeoutRetryQueryAll(v1_4, 1, 0);
            if ((v0_8 != null) && (!v0_8.isEmpty())) {
                this.startService(new android.content.Intent(this, com.yunke.helper.service.TaskTimeoutRetryService));
            }
        }
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityMain2Binding N(com.yunke.helper.ui.home.MainActivity p0)
    {
        return p0.d;
    }

    private final void N0()
    {
        String v0_0 = this.j;
        if (v0_0 == null) {
            if (this.j != null) {
                com.yunke.util.LogUtils.a.c("----- xxoo 更新不满足");
                return;
            }
        } else {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
            if (v0_0.isShowing()) {
            }
        }
        String v0_1 = com.yunke.common.utils.y.g(this);
        int v1_0 = v0_1.e();
        if (v1_0 == 0) {
            v1_0 = "";
        } else {
            if (v1_0.length() <= 0) {
                v1_0 = 0;
            } else {
            }
            if (v1_0 == 0) {
            }
        }
        String v0_2 = v0_1.a();
        com.yunke.helper.ui.home.viewmodel.MainShareViewModel v2_1 = com.yunke.util.LogUtils.a;
        int v3_1 = new StringBuilder();
        v3_1.append("----- xxoo imei=");
        v3_1.append(v1_0);
        v2_1.c(v3_1.toString());
        v2_1.c("----- xxoo 去调接口更新了");
        com.yunke.helper.ui.home.viewmodel.MainShareViewModel v2_2 = this.r0();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "version");
        v2_2.c(v1_0, v0_2, this.k0(), 1);
        return;
    }

    public static final synthetic com.lxj.xpopup.core.BasePopupView O(com.yunke.helper.ui.home.MainActivity p0)
    {
        return p0.h;
    }

    private final void O0(String p2)
    {
        com.yunke.helper.ui.home.MainActivity$updateLoading$mAppUpdater$1 v0_1 = new com.king.app.updater.UpdateConfig();
        v0_1.o0(p2);
        new com.king.app.updater.a(this, v0_1).d(com.king.app.updater.http.c.b()).e(new com.yunke.helper.ui.home.MainActivity$updateLoading$mAppUpdater$1(this)).f();
        return;
    }

    public static final synthetic androidx.appcompat.app.AlertDialog P(com.yunke.helper.ui.home.MainActivity p0)
    {
        return p0.j;
    }

    private final void P0(long p4, long p6)
    {
        androidx.appcompat.app.AlertDialog v0 = this.j;
        if ((v0 != null) && (p4 > 0)) {
            int v4_2 = ((int) (((((float) p4) * 1065353216) / ((float) p6)) * 1120403456));
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0);
            com.google.android.material.progressindicator.LinearProgressIndicator v5_3 = ((android.widget.TextView) v0.findViewById(2131365721));
            if (v5_3 != null) {
                int v6_2 = new StringBuilder();
                v6_2.append("下载中");
                v6_2.append(v4_2);
                v6_2.append("%");
                v5_3.setText(v6_2.toString());
            }
            com.google.android.material.progressindicator.LinearProgressIndicator v5_4 = this.j;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v5_4);
            com.google.android.material.progressindicator.LinearProgressIndicator v5_6 = ((com.google.android.material.progressindicator.LinearProgressIndicator) v5_4.findViewById(2131363920));
            if (v5_6 != null) {
                v5_6.setProgress(v4_2);
            }
        }
        return;
    }

    public static final synthetic com.yunke.helper.ui.home.viewmodel.MainShareViewModel Q(com.yunke.helper.ui.home.MainActivity p0)
    {
        return p0.r0();
    }

    public static final synthetic void R(com.yunke.helper.ui.home.MainActivity p0, com.yunke.common.net.entity.UpdateAppEntity p1)
    {
        p0.u0(p1);
        return;
    }

    public static final synthetic boolean S()
    {
        return com.yunke.helper.ui.home.MainActivity.r;
    }

    public static final synthetic void T(com.yunke.helper.ui.home.MainActivity p0)
    {
        p0.y0();
        return;
    }

    public static final synthetic void U(boolean p0)
    {
        com.yunke.helper.ui.home.MainActivity.r = p0;
        return;
    }

    public static final synthetic void V(com.yunke.helper.ui.home.MainActivity p0, com.lxj.xpopup.core.BasePopupView p1)
    {
        p0.h = p1;
        return;
    }

    public static final synthetic void W(com.yunke.helper.ui.home.MainActivity p0, com.yunke.common.net.entity.VipInfoEntity p1)
    {
        p0.H0(p1);
        return;
    }

    public static final synthetic void X(com.yunke.helper.ui.home.MainActivity p0, long p1, long p3)
    {
        p0.P0(p1, p3);
        return;
    }

    private final void Y()
    {
        return;
    }

    private final void Z()
    {
        com.jeremyliao.liveeventbus.LiveEventBus.get("home_msg_state_refresh").observe(this, new com.yunke.helper.ui.home.MainActivity$bindLiveData$1(this));
        this.r0().C().observe(this, new com.yunke.helper.ui.home.MainActivity$sam$androidx_lifecycle_Observer$0(com.yunke.helper.ui.home.MainActivity$bindLiveData$2.a));
        this.r0().S().observe(this, new com.yunke.helper.ui.home.MainActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.home.MainActivity$bindLiveData$3(this)));
        this.r0().P().observe(this, new com.yunke.helper.ui.home.MainActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.home.MainActivity$bindLiveData$4(this)));
        this.s0().w().observe(this, new com.yunke.helper.ui.home.MainActivity$sam$androidx_lifecycle_Observer$0(com.yunke.helper.ui.home.MainActivity$bindLiveData$5.a));
        this.s0().t().observe(this, new com.yunke.helper.ui.home.MainActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.home.MainActivity$bindLiveData$6(this)));
        this.r0().M().observe(this, new com.yunke.helper.ui.home.MainActivity$bindLiveData$7(this));
        return;
    }

    private final void a0()
    {
        androidx.appcompat.app.AlertDialog v0_0 = this.n0();
        if (v0_0 == null) {
            String v1_4 = this.i;
            if (v1_4 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_4);
                if (v1_4.isShowing()) {
                    if (v0_0 == 2) {
                        this.i = new com.yunke.view.dialog.MainWechatInitHighDialog(this, "版本提示", "当前微信版本未兼容，请联系管理员").show();
                    }
                    return;
                }
            }
            com.yunke.helper.WxIdConfigService.i(this);
            this.i = new com.yunke.view.dialog.SelectOpenServiceDialog(this, "检测新版本", "点击检查更新按钮，查看是否适配。", "检查更新").e(new com.yunke.helper.ui.home.i(this)).show();
            return;
        }
    }

    private static final void b0(com.yunke.helper.ui.home.MainActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.task.m4.R4(p1);
        return;
    }

    private final void c0()
    {
        this.s0().m().observe(this, new com.yunke.helper.ui.home.MainActivity$sam$androidx_lifecycle_Observer$0(com.yunke.helper.ui.home.MainActivity$checkAppConfig$1.a));
        return;
    }

    private final void e0()
    {
        com.yunke.common.utils.b0.s("key_wechat_auth_user_info", "");
        return;
    }

    private final void f0()
    {
        try {
            long v0_0 = java.util.Calendar.getInstance();
            v0_0.set(11, 0);
            v0_0.set(12, 0);
            v0_0.set(13, 0);
            v0_0.set(14, 0);
            long v0_1 = v0_0.getTimeInMillis();
            android.app.Application v3 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3, "mContext");
            com.yunke.repository.db.AppDB.Companion.get(v3).getNotificationMessageDao().deleteOldUnmanagedMessages(v0_1);
        } catch (Exception) {
        }
        return;
    }

    private final int g0(Object p5)
    {
        int v0_0 = 0;
        if (p5 != 0) {
            if (!(p5 instanceof String)) {
                if (!(p5 instanceof byte[])) {
                    if (!(p5 instanceof android.graphics.Bitmap)) {
                        if (!(p5 instanceof int[])) {
                            if (!(p5 instanceof long[])) {
                                int v2_0 = 100;
                                if (!(p5 instanceof java.util.ArrayList)) {
                                    if (!(p5 instanceof Object[])) {
                                        if (!(p5 instanceof android.os.Bundle)) {
                                            if (!(p5 instanceof android.os.Parcelable)) {
                                                if (!(p5 instanceof java.io.Serializable)) {
                                                    return 100;
                                                } else {
                                                    try {
                                                        int v0_4 = new java.io.ByteArrayOutputStream();
                                                        java.io.ObjectOutputStream v1_6 = new java.io.ObjectOutputStream(v0_4);
                                                        v1_6.writeObject(p5);
                                                        v1_6.close();
                                                        int v5_1 = v0_4.size();
                                                    } catch (Exception) {
                                                        v5_1 = 5000;
                                                    }
                                                    v0_0 = v5_1;
                                                }
                                            } else {
                                                return 1024;
                                            }
                                        } else {
                                            try {
                                                java.io.ObjectOutputStream v1_11 = ((android.os.Bundle) p5).keySet().iterator();
                                            } catch (Exception) {
                                                v0_0 = 10000;
                                            }
                                            while (v1_11.hasNext()) {
                                                v0_0 += this.g0(((android.os.Bundle) p5).get(((String) v1_11.next())));
                                            }
                                        }
                                        return v0_0;
                                    } else {
                                        int v0_5 = kotlin.collections.ArraysKt.firstOrNull(((Object[]) p5));
                                        if (v0_5 != 0) {
                                            v2_0 = this.g0(v0_5);
                                        }
                                        return (((Object[]) p5).length * v2_0);
                                    }
                                } else {
                                    int v0_8 = kotlin.collections.CollectionsKt.firstOrNull(((java.util.List) p5));
                                    if (v0_8 != 0) {
                                        v2_0 = this.g0(v0_8);
                                    }
                                    return (((java.util.ArrayList) p5).size() * v2_0);
                                }
                            } else {
                                return (((long[]) p5).length * 8);
                            }
                        } else {
                            return (((int[]) p5).length * 4);
                        }
                    } else {
                        return ((android.graphics.Bitmap) p5).getByteCount();
                    }
                } else {
                    return ((byte[]) p5).length;
                }
            } else {
                return (((String) p5).length() * 2);
            }
        } else {
            return 0;
        }
    }

    private final java.util.Map h0(android.os.Bundle p9)
    {
        java.util.LinkedHashMap v1_1 = new java.util.LinkedHashMap();
        try {
            StringBuilder v2_3 = p9.keySet().iterator();
        } catch (String v9_1) {
            String v9_2 = v9_1.getMessage();
            StringBuilder v2_2 = new StringBuilder();
            v2_2.append("Error finding large objects: ");
            v2_2.append(v9_2);
            com.yunke.util.j.c("MainActivity", v2_2.toString());
            return v1_1;
        }
        while (v2_3.hasNext()) {
            String v3_1 = ((String) v2_3.next());
            String v4_0 = p9.get(v3_1);
            int v5_0 = this.g0(v4_0);
            if (v5_0 > 102400) {
                String v4_1;
                StringBuilder v6_1 = Integer.valueOf(v5_0);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "key");
                v1_1.put(v3_1, v6_1);
                if (v4_0 == null) {
                    v4_1 = 0;
                } else {
                    v4_1 = v4_0.getClass().getSimpleName();
                }
                int v5_3 = (v5_0 / 1024);
                StringBuilder v6_4 = new StringBuilder();
                v6_4.append("Large object found - key: ");
                v6_4.append(v3_1);
                v6_4.append(", type: ");
                v6_4.append(v4_1);
                v6_4.append(", size: ");
                v6_4.append(v5_3);
                v6_4.append("KB");
                com.yunke.util.j.a("MainActivity", v6_4.toString());
            }
        }
        return v1_1;
    }

    private final com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel i0()
    {
        return ((com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel) this.c.getValue());
    }

    private final int j0()
    {
        int v0_0 = this.d;
        com.yunke.helper.ui.databinding.ActivityMain2Binding v1 = 0;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        if (!v0_0.tvHome.isSelected()) {
            int v0_1 = this.d;
            if (v0_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_1 = 0;
            }
            if (!v0_1.tvCl.isSelected()) {
                int v0_4 = this.d;
                if (v0_4 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_4 = 0;
                }
                if (!v0_4.tvC.isSelected()) {
                    int v0_7 = this.d;
                    if (v0_7 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_7 = 0;
                    }
                    if (!v0_7.tvCr.isSelected()) {
                        int v0_10 = this.d;
                        if (v0_10 != 0) {
                            v1 = v0_10;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        if (!v1.tvMine.isSelected()) {
                            return 0;
                        } else {
                            return 4;
                        }
                    } else {
                        return 3;
                    }
                } else {
                    return 2;
                }
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    private final int k0()
    {
        try {
            return this.getPackageManager().getPackageInfo(this.getPackageName(), 16384).versionCode;
        } catch (android.content.pm.PackageManager$NameNotFoundException) {
            return -1;
        }
    }

    private final void l0()
    {
        com.yunke.common.net.d.witchNewWxz().O1().enqueue(new com.yunke.helper.ui.home.MainActivity$getHidSetting$1());
        return;
    }

    private final void m0()
    {
        try {
            android.database.Cursor v1_0 = this.getContentResolver().query(android.net.Uri.parse("content://com.yunke.enterprisep.contentprovider/phone/config"), new String[] {"HIDE_PHONE"}), 0, 0, 0);
        } catch (Exception) {
            return;
        }
        if ((v1_0 == null) || (!v1_0.moveToNext())) {
            return;
        } else {
            com.yunke.common.utils.b0.q("key_hide_phone_setting", v1_0.getInt(v1_0.getColumnIndex("HIDE_PHONE")));
            v1_0.close();
            return;
        }
    }

    private final int n0()
    {
        int v0_5 = com.yunke.common.utils.b0.h("key_wechat_high_version_file", "");
        if (!android.text.TextUtils.isEmpty(v0_5)) {
            int v0_2 = ((com.yunke.common.net.entity.WechatInitVersionEntity) new com.google.gson.Gson().fromJson(v0_5, com.yunke.common.net.entity.WechatInitVersionEntity));
            if (v0_2 != 0) {
                String v2_1 = new StringBuilder();
                v2_1.append("getHighType:  ");
                v2_1.append(v0_2);
                com.yunke.util.LogUtils.a.c(v2_1.toString());
                return v0_2.getInitType();
            }
        }
        return 1;
    }

    private final void q0()
    {
        boolean v3_0 = com.yunke.common.utils.b0.f("key_frequency_switch", 0);
        if ((v3_0 <= 0) || (!com.blankj.utilcode.util.p1.J0(v3_0))) {
            com.yunke.common.utils.b0.r("key_frequency_switch", 0);
            com.yunke.common.net.d.witchNewWxz().f3().enqueue(new com.yunke.helper.ui.home.MainActivity$getOprateLimit$1(this));
            return;
        } else {
            com.yunke.util.LogUtils.a.c("---这个人是激进模式，并且今天已经获取过了");
            return;
        }
    }

    private final com.yunke.helper.ui.home.viewmodel.MainShareViewModel r0()
    {
        return ((com.yunke.helper.ui.home.viewmodel.MainShareViewModel) this.b.getValue());
    }

    private final void t0(android.os.Bundle p5)
    {
        try {
            StringBuilder v1_2 = p5.keySet();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "outState.keySet()");
            StringBuilder v1_6 = kotlin.collections.CollectionsKt.toList(v1_2);
            String v2_5 = new StringBuilder();
            v2_5.append("All keys in bundle: ");
            v2_5.append(v1_6);
            com.yunke.util.j.c("MainActivity", v2_5.toString());
            p5.clear();
            p5.putInt("selected_tab", this.j0());
            p5.putBoolean("is_from_main", com.yunke.helper.ui.home.MainActivity.r);
            com.yunke.util.j.c("MainActivity", "Cleared bundle and saved minimal state");
            return;
        } catch (String v5_2) {
            String v5_3 = v5_2.getMessage();
            StringBuilder v1_5 = new StringBuilder();
            v1_5.append("Error handling too large bundle: ");
            v1_5.append(v5_3);
            com.yunke.util.j.c("MainActivity", v1_5.toString());
            return;
        }
    }

    private final void u0(com.yunke.common.net.entity.UpdateAppEntity p8)
    {
        if (p8.getData() != null) {
            String v0_1;
            if (android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.UpdateEntity) p8.getData()).getDesc())) {
                v0_1 = "";
            } else {
                com.yunke.common.SelectUpdateAppDialog v1_0 = ((com.yunke.common.net.entity.UpdateEntity) p8.getData()).getDesc();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "updateResponse.data.desc");
                v0_1 = kotlin.text.StringsKt.replace$default(v1_0, "<br>", "\n", 0, 4, 0);
            }
            com.yunke.common.SelectUpdateAppDialog v1_1 = this.k0();
            if (((com.yunke.common.net.entity.UpdateEntity) p8.getData()).getUpdate() != null) {
                com.yunke.helper.ui.home.j v2_6 = ((com.yunke.common.net.entity.UpdateEntity) p8.getData()).getUpdate();
                if ((v2_6 != null) && ((v2_6.intValue() == 2) && ((v1_1 < ((com.yunke.common.net.entity.UpdateEntity) p8.getData()).getVersionCode()) && (!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.UpdateEntity) p8.getData()).getUrl()))))) {
                    com.yunke.helper.ui.home.j v2_11;
                    if (((com.yunke.common.net.entity.UpdateEntity) p8.getData()).getForce() == null) {
                        v2_11 = 0;
                    } else {
                        com.yunke.common.SelectUpdateAppDialog v1_11 = ((com.yunke.common.net.entity.UpdateEntity) p8.getData()).getForce();
                        if (v1_11 != null) {
                            v2_11 = 1;
                            if (v1_11.intValue() != 1) {
                            }
                        }
                    }
                    this.g = v2_11;
                    com.yunke.helper.ui.home.j v2_14 = ((com.yunke.common.net.entity.UpdateEntity) p8.getData()).getVersion();
                    String v3_3 = new StringBuilder();
                    v3_3.append("V");
                    v3_3.append(v2_14);
                    com.yunke.helper.ui.home.j v2_15 = v3_3.toString();
                    String v3_5 = new StringBuilder();
                    v3_5.append("更新内容：\n");
                    v3_5.append(v0_1);
                    this.j = new com.yunke.common.SelectUpdateAppDialog(this, v2_15, v3_5.toString(), this.g).e(new com.yunke.helper.ui.home.j(p8, v0_1, this)).show();
                }
            }
        }
        return;
    }

    private static final void v0(com.yunke.common.net.entity.UpdateAppEntity p3, String p4, com.yunke.helper.ui.home.MainActivity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$updateResponse");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$finalDesc");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        com.yunke.common.utils.b0.s("json_update_cache", new com.google.gson.Gson().toJson(new com.yunke.common.net.entity.UpdateCacheEntity().url(((com.yunke.common.net.entity.UpdateEntity) p3.getData()).getUrl()).desc(p4)));
        if (com.yunke.common.utils.p.a(p5, p5, p5.f)) {
            String v3_3 = ((com.yunke.common.net.entity.UpdateEntity) p3.getData()).getUrl();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "updateResponse.data.url");
            p5.O0(v3_3);
        }
        return;
    }

    private final void w0(android.content.Context p3)
    {
        if (com.yunke.common.utils.b0.b("key_privacy_agreement", 0)) {
            com.yunke.material.f0.b().e(p3, new com.yunke.helper.ui.home.MainActivity$materialInterfaceIni$1(p3));
            return;
        } else {
            return;
        }
    }

    private final void x0(int p5)
    {
        androidx.navigation.NavController v1_0 = 0;
        if (p5 == null) {
            androidx.navigation.NavController v3_8 = this.e;
            if (v3_8 != null) {
                v1_0 = v3_8;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("navController");
            }
            v1_0.navigate(2131364166);
        } else {
            if (p5 == 1) {
                androidx.navigation.NavController v3_1 = this.e;
                if (v3_1 != null) {
                    v1_0 = v3_1;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("navController");
                }
                v1_0.navigate(2131364167);
            } else {
                if (p5 == 2) {
                    androidx.navigation.NavController v3_3 = this.e;
                    if (v3_3 != null) {
                        v1_0 = v3_3;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("navController");
                    }
                    v1_0.navigate(2131364165);
                } else {
                    if (p5 == 3) {
                        androidx.navigation.NavController v3_5 = this.e;
                        if (v3_5 != null) {
                            v1_0 = v3_5;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("navController");
                        }
                        v1_0.navigate(2131364168);
                    } else {
                        if (p5 == 4) {
                            androidx.navigation.NavController v3_7 = this.e;
                            if (v3_7 != null) {
                                v1_0 = v3_7;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("navController");
                            }
                            v1_0.navigate(2131364169);
                        }
                    }
                }
            }
        }
        androidx.navigation.NavController v1_4 = new StringBuilder();
        v1_4.append("Navigated to tab: ");
        v1_4.append(p5);
        com.yunke.util.j.c("MainActivity", v1_4.toString());
        return;
    }

    private final void y0()
    {
        try {
            com.yunke.helper.rgx.TinkerManager.getInstance().forceRestartApp(com.yunke.helper.UiApp.mContext);
        } catch (Exception) {
        }
        return;
    }

    private final void z0(android.os.Bundle p6)
    {
        StringBuilder v1_3 = p6.getInt("selected_tab", -1);
        String v6_4 = p6.getBoolean("is_from_main", 1);
        if (v1_3 == -1) {
            return;
        } else {
            androidx.constraintlayout.widget.ConstraintLayout v2_1 = new StringBuilder();
            v2_1.append("Restored state - selectedTab: ");
            v2_1.append(v1_3);
            v2_1.append(", isFromMain: ");
            v2_1.append(v6_4);
            com.yunke.util.j.c("MainActivity", v2_1.toString());
            androidx.constraintlayout.widget.ConstraintLayout v2_4 = this.d;
            if (v2_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_4 = 0;
            }
            v2_4.getRoot().post(new com.yunke.helper.ui.home.g(this, v1_3));
            com.yunke.helper.ui.home.MainActivity.r = v6_4;
            return;
        }
    }

    public final void D0(androidx.appcompat.app.AlertDialog p1)
    {
        this.i = p1;
        return;
    }

    public final void K0()
    {
        com.yunke.helper.dialog.UnauthorizedPermissionsDialog v1_2 = Boolean.FALSE;
        new com.lxj.xpopup.XPopup$Builder(this).N(v1_2).M(v1_2).Z(1).r(new com.yunke.helper.dialog.UnauthorizedPermissionsDialog(this)).P();
        return;
    }

    public final void d0()
    {
        android.content.ClipboardManager v1_1 = this.getSystemService("clipboard");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1, "null cannot be cast to non-null type android.content.ClipboardManager");
        android.content.ClipboardManager v1_2 = ((android.content.ClipboardManager) v1_1);
        try {
            android.content.ClipData v2_1 = v1_2.getPrimaryClip();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
            v1_2.setPrimaryClip(v2_1);
            v1_2.setPrimaryClip(android.content.ClipData.newPlainText("", ""));
        } catch (Exception) {
        }
        return;
    }

    public final void initView()
    {
        int v0_0 = this.e;
        com.yunke.helper.ui.databinding.ActivityMain2Binding v1 = 0;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("navController");
            v0_0 = 0;
        }
        v0_0.setGraph(2131820544);
        int v0_1 = this.d;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.clHome.setOnClickListener(this);
        int v0_3 = this.d;
        if (v0_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.clMine.setOnClickListener(this);
        int v0_5 = this.d;
        if (v0_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.clC.setOnClickListener(this);
        int v0_7 = this.d;
        if (v0_7 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.clCl.setOnClickListener(this);
        int v0_10 = this.d;
        if (v0_10 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.clCr.setOnClickListener(this);
        int v0_12 = this.d;
        if (v0_12 != 0) {
            v1 = v0_12;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.ivAi.setOnClickListener(this);
        this.B0(0);
        return;
    }

    public final androidx.appcompat.app.AlertDialog o0()
    {
        return this.i;
    }

    protected void onActivityResult(int p2, int p3, android.content.Intent p4)
    {
        super.onActivityResult(p2, p3, p4);
        Class v4_1 = com.yunke.util.LogUtils.a;
        v4_1.c("------000onActivityResult");
        if ((p2 == this.f) && (p3 == -1)) {
            v4_1.c("requestCode == REQUEST_OPEN_INSTALL_PERMISSION && resultCode == RESULT_OK");
            com.yunke.common.net.entity.UpdateCacheEntity v2_2 = com.yunke.common.utils.b0.h("json_update_cache", 0);
            if (!android.text.TextUtils.isEmpty(v2_2)) {
                new com.google.gson.Gson().fromJson(v2_2, com.yunke.common.net.entity.UpdateCacheEntity);
            }
        }
        return;
    }

    public void onClick(android.view.View p6)
    {
        int v6_16;
        androidx.navigation.NavController v0 = 0;
        if (p6 == 0) {
            v6_16 = 0;
        } else {
            v6_16 = Integer.valueOf(p6.getId());
        }
        int v1_1 = this.d;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        int v1_7 = v1_1.clHome.getId();
        if ((v6_16 == 0) || (v6_16.intValue() != v1_7)) {
            int v1_10 = this.d;
            if (v1_10 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_10 = 0;
            }
            int v1_12 = v1_10.clCl.getId();
            if ((v6_16 == 0) || (v6_16.intValue() != v1_12)) {
                int v1_13 = this.d;
                if (v1_13 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_13 = 0;
                }
                int v1_15 = v1_13.clC.getId();
                if ((v6_16 == 0) || (v6_16.intValue() != v1_15)) {
                    int v1_16 = this.d;
                    if (v1_16 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_16 = 0;
                    }
                    int v1_18 = v1_16.ivAi.getId();
                    if ((v6_16 == 0) || (v6_16.intValue() != v1_18)) {
                        int v1_0 = this.d;
                        if (v1_0 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_0 = 0;
                        }
                        int v1_3 = v1_0.clCr.getId();
                        if ((v6_16 == 0) || (v6_16.intValue() != v1_3)) {
                            int v1_5 = this.d;
                            if (v1_5 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v1_5 = 0;
                            }
                            int v1_8 = v1_5.clMine.getId();
                            if ((v6_16 == 0) || (v6_16.intValue() != v1_8)) {
                                return;
                            } else {
                                int v6_10 = this.d;
                                if (v6_10 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v6_10 = 0;
                                }
                                if (v6_10.tvMine.isSelected()) {
                                    return;
                                } else {
                                    this.B0(4);
                                    int v6_14 = this.e;
                                    if (v6_14 != 0) {
                                        v0 = v6_14;
                                    } else {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("navController");
                                    }
                                    v0.navigate(2131364169);
                                    return;
                                }
                            }
                        } else {
                            int v6_3 = this.d;
                            if (v6_3 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v6_3 = 0;
                            }
                            if (v6_3.tvCr.isSelected()) {
                                return;
                            } else {
                                this.B0(3);
                                int v6_7 = this.e;
                                if (v6_7 != 0) {
                                    v0 = v6_7;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("navController");
                                }
                                v0.navigate(2131364168);
                                return;
                            }
                        }
                    }
                }
                int v6_31 = this.d;
                if (v6_31 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v6_31 = 0;
                }
                if (!v6_31.tvC.isSelected()) {
                    this.B0(2);
                    int v6_1 = this.e;
                    if (v6_1 != 0) {
                        v0 = v6_1;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("navController");
                    }
                    v0.navigate(2131364165);
                    return;
                }
            } else {
                int v6_25 = this.d;
                if (v6_25 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v6_25 = 0;
                }
                if (!v6_25.tvCl.isSelected()) {
                    this.B0(1);
                    int v6_29 = this.e;
                    if (v6_29 != 0) {
                        v0 = v6_29;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("navController");
                    }
                    v0.navigate(2131364167);
                    return;
                }
            }
        } else {
            com.yunke.util.LogUtils.a.c("---binding.clHome---");
            int v6_18 = this.d;
            if (v6_18 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_18 = 0;
            }
            if (!v6_18.tvHome.isSelected()) {
                this.B0(0);
                int v6_22 = this.e;
                if (v6_22 != 0) {
                    v0 = v6_22;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("navController");
                }
                v0.navigate(2131364166);
                return;
            }
        }
        return;
    }

    protected void onCreate(android.os.Bundle p9)
    {
        super.onCreate(p9);
        com.yunke.util.j.c("MainActivity", "------MainActivity onCreate");
        Boolean v0_7 = com.yunke.helper.ui.databinding.ActivityMain2Binding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "inflate(LayoutInflater.from(this@MainActivity))");
        this.d = v0_7;
        com.jeremyliao.liveeventbus.core.Observable v1_0 = 0;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        this.setContentView(v0_7.getRoot());
        if (p9 != null) {
            this.z0(p9);
        }
        if (!android.text.TextUtils.isEmpty(com.yunke.common.utils.b0.h("KEY_TEST_PHONE", ""))) {
            com.yunke.helper.u0.a = 1;
            com.yunke.util.j.a("", "测试账号进入的");
        }
        com.jeremyliao.liveeventbus.core.Observable v9_34;
        com.jeremyliao.liveeventbus.core.Observable v9_32 = this.getIntent();
        if ((v9_32 == null) || (v9_32.getBooleanExtra("isFromGetDetails", 0) != 1)) {
            v9_34 = 0;
        } else {
            v9_34 = 1;
        }
        com.jeremyliao.liveeventbus.core.Observable v9_36;
        this.k = v9_34;
        com.jeremyliao.liveeventbus.core.Observable v9_35 = this.getIntent();
        if (v9_35 == null) {
            v9_36 = 0;
        } else {
            v9_36 = v9_35.getStringExtra("widgetModel");
        }
        int v3_4;
        this.l = String.valueOf(v9_36);
        this.F0();
        this.initView();
        this.w0(this);
        this.Z();
        this.Y();
        this.q0();
        this.e0();
        com.jeremyliao.liveeventbus.core.Observable v9_38 = com.yunke.util.WorkPhonePermissionsUtil.a;
        v9_38.d(this);
        v9_38.b(this);
        v9_38.c(this);
        v9_38.e(this);
        int v3_3 = this.getIntent();
        if (v3_3 == 0) {
            v3_4 = 0;
        } else {
            v3_4 = Integer.valueOf(v3_3.getIntExtra("pushType", 0));
        }
        String v4_3 = new StringBuilder();
        v4_3.append("---------onCreate intent=");
        v4_3.append(v3_4);
        com.yunke.util.LogUtils.a.c(v4_3.toString());
        this.s0().G(this);
        com.jeremyliao.liveeventbus.core.Observable v9_41 = this.getIntent();
        if ((v9_41 != null) && (v9_41.getBooleanExtra("permission", 0) == 1)) {
            this.C0();
        }
        com.jeremyliao.liveeventbus.core.Observable v9_43 = this.getIntent();
        if ((v9_43 != null) && (v9_43.getBooleanExtra("function", 0) == 1)) {
            com.jeremyliao.liveeventbus.core.Observable v9_2;
            com.jeremyliao.liveeventbus.core.Observable v9_1 = this.getIntent();
            if (v9_1 == null) {
                v9_2 = 0;
            } else {
                v9_2 = v9_1.getStringExtra("functionName");
            }
            if ((!android.text.TextUtils.isEmpty(v9_2)) && (v9_2 != null)) {
                new com.yunke.helper.StartActivityUtil().a(this, v9_2);
            }
        }
        if (this.k) {
            this.B0(2);
            com.jeremyliao.liveeventbus.core.Observable v9_4 = this.e;
            if (v9_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("navController");
                v9_4 = 0;
            }
            v9_4.navigate(2131364165);
        }
        com.yunke.util.b.f();
        com.yunke.helper.ui.home.MainActivity.r = 1;
        if (!android.text.TextUtils.isEmpty(this.l)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual("179", this.l)) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual("182", this.l)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual("183", this.l)) {
                        this.B0(2);
                        com.jeremyliao.liveeventbus.core.Observable v9_13 = this.e;
                        if (v9_13 != null) {
                            v1_0 = v9_13;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("navController");
                        }
                        v1_0.navigate(2131364165);
                        com.jeremyliao.liveeventbus.LiveEventBus.get("HOME_WIDGET_TO_OPEN_AI").postDelay(Boolean.FALSE, 2500);
                    }
                } else {
                    this.B0(2);
                    com.jeremyliao.liveeventbus.core.Observable v9_15 = this.e;
                    if (v9_15 != null) {
                        v1_0 = v9_15;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("navController");
                    }
                    v1_0.navigate(2131364165);
                    com.jeremyliao.liveeventbus.LiveEventBus.get("HOME_WIDGET_TO_OPEN_AI").postDelay(Boolean.TRUE, 2500);
                }
            } else {
                this.B0(4);
                com.jeremyliao.liveeventbus.core.Observable v9_18 = this.e;
                if (v9_18 != null) {
                    v1_0 = v9_18;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("navController");
                }
                v1_0.navigate(2131364169);
            }
        }
        this.s0().p();
        this.c0();
        this.G0();
        com.yunke.helper.autoTask.AiOpenUtil.a.c();
        try {
            Boolean v0_11 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_11, "mContext");
            com.yunke.repository.db.AppDB.Companion.get(v0_11).getMessageReplyDao().deleteMessagesOlderThanStatus(720, 5);
        } catch (Exception) {
        }
        if (!com.yunke.common.net.PrivateDomainAddress.a.b()) {
            com.yunke.helper.service.FloatWindowRefreshService.k(com.yunke.helper.UiApp.mContext);
        }
        return;
    }

    protected void onDestroy()
    {
        super.onDestroy();
        androidx.localbroadcastmanager.content.LocalBroadcastManager v0_0 = this.i;
        if (v0_0 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
            v0_0.dismiss();
        }
        androidx.localbroadcastmanager.content.LocalBroadcastManager v0_1 = androidx.localbroadcastmanager.content.LocalBroadcastManager.getInstance(this);
        int v1_0 = this.m;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("restartDialogReceiver");
            v1_0 = 0;
        }
        v0_1.unregisterReceiver(v1_0);
        return;
    }

    protected void onNewIntent(android.content.Intent p8)
    {
        String v4_0;
        super.onNewIntent(p8);
        String v1_0 = 0;
        if (p8 == null) {
            v4_0 = 0;
        } else {
            v4_0 = Integer.valueOf(p8.getIntExtra("pushType", 0));
        }
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("---------onNewIntent intent=");
        v5_1.append(v4_0);
        com.yunke.util.LogUtils.a.c(v5_1.toString());
        if (p8 != null) {
            v1_0 = Integer.valueOf(p8.getIntExtra("pushType", 0));
        }
        if ((v1_0 == null) || (v1_0.intValue() != 1)) {
            if ((v1_0 != null) && (v1_0.intValue() == 2)) {
                com.jeremyliao.liveeventbus.core.Observable v8_3 = p8.getIntExtra("messageType", 0);
                if (v8_3 == 1) {
                    com.jeremyliao.liveeventbus.LiveEventBus.get("push_msg_sys_refresh").post(Boolean.TRUE);
                } else {
                    if (v8_3 == 2) {
                        com.jeremyliao.liveeventbus.LiveEventBus.get("push_msg_browse_refresh").post(Boolean.TRUE);
                        return;
                    }
                }
            }
            return;
        } else {
            com.jeremyliao.liveeventbus.LiveEventBus.get("push_msg_task_refresh").post(Boolean.TRUE);
            return;
        }
    }

    protected void onResume()
    {
        super.onResume();
        com.yunke.util.LogUtils.a.c("------MainActivity onResume");
        if (!com.yunke.helper.utils.k.d(this)) {
            com.yunke.util.j.a("当前非工作手机-----", "-----当前非工作手机，去更新");
            this.N0();
        }
        this.a0();
        this.M0();
        this.I0();
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.r0().N().getValue(), Boolean.TRUE)) {
            this.s0().q();
        }
        this.s0().F();
        this.s0().s();
        this.s0().z();
        this.s0().o();
        this.s0().E(this);
        if (!com.yunke.helper.ui.FloatWindowUtil.Q().f0()) {
            com.yunke.helper.task.m4.M1(this);
        }
        String v0_26 = new android.content.Intent(this, com.yunke.helper.service.BackgroundRefreshService);
        v0_26.putExtra("configType", 1);
        this.startService(v0_26);
        this.r0().getVipInfo();
        this.r0().b0();
        this.r0().L();
        this.r0().W();
        this.m0();
        this.l0();
        this.q0();
        this.E0();
        com.yunke.helper.script.Script.a.x(0);
        com.yunke.helper.ui.workmanager.MqttScheduler.a.d(1);
        this.s0().n();
        this.s0().v();
        com.yunke.helper.autoTask.AiOpenUtil.a.b(this);
        String v2_0 = 0;
        if (com.yunke.helper.u0.a(0)) {
            String v0_38 = this.d;
            if (v0_38 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_38 = 0;
            }
            v0_38.clC.setVisibility(8);
            String v0_40 = this.d;
            if (v0_40 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_40 = 0;
            }
            v0_40.ivAi.setVisibility(8);
            String v0_2 = this.d;
            if (v0_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_2 = 0;
            }
            v0_2.clCr.setVisibility(8);
            String v0_4 = this.d;
            if (v0_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_4 = 0;
            }
            v0_4.ivBottomBgTv.setVisibility(0);
            com.yunke.common.utils.b0.p("fl_main_window", 0);
        }
        String v0_7 = androidx.localbroadcastmanager.content.LocalBroadcastManager.getInstance(this);
        android.content.IntentFilter v1_0 = this.m;
        if (v1_0 != null) {
            v2_0 = v1_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("restartDialogReceiver");
        }
        v0_7.registerReceiver(v2_0, new android.content.IntentFilter("com.yunke.helper.ACTION_SHOW_RESTART_DIALOG"));
        this.i0().getFineTuneWelcomeSetting();
        this.f0();
        com.yunke.helper.ui.notificationAuto.NotificationUtil.INSTANCE.refreshNotificationReply(this);
        com.yunke.helper.utils.CrashLogUploadSyncManager.a.e(this);
        this.L0();
        com.yunke.helper.jq.JQAiUtils.a.c();
        return;
    }

    protected void onSaveInstanceState(android.os.Bundle p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "outState");
        super.onSaveInstanceState(p8);
        String v1_4 = this.h0(p8);
        StringBuilder v2_7 = v1_4.entrySet().iterator();
        while (v2_7.hasNext()) {
            String v3_3 = ((java.util.Map$Entry) v2_7.next());
            String v4_1 = ((String) v3_3.getKey());
            String v3_6 = ((Number) v3_3.getValue()).intValue();
            p8.remove(v4_1);
            String v3_7 = (v3_6 / 1024);
            StringBuilder v5_1 = new StringBuilder();
            v5_1.append("Removed key: ");
            v5_1.append(v4_1);
            v5_1.append(", estimated size: ");
            v5_1.append(v3_7);
            v5_1.append("KB");
            com.yunke.util.j.c("MainActivity", v5_1.toString());
        }
        String v1_1 = v1_4.size();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("onSaveInstanceState: removed ");
        v2_1.append(v1_1);
        v2_1.append(" large objects");
        com.yunke.util.j.c("MainActivity", v2_1.toString());
        return;
    }

    protected void onStart()
    {
        super.onStart();
        if (this.o == null) {
            this.o = new com.yunke.helper.receiver.PageShowBroadcastReceiver();
        }
        this.registerReceiver(this.o, new android.content.IntentFilter("com.yunke.home_to_scriptlibraryhomeactivity"));
        com.yunke.util.j.c("onStart-----", "onStart");
        return;
    }

    protected void onStop()
    {
        if (this.n) {
            this.unregisterReceiver(this.o);
            this.n = 0;
        }
        super.onStop();
        return;
    }

    public final void p0()
    {
        com.yunke.common.net.d.with().n1().enqueue(new com.yunke.helper.ui.home.MainActivity$getOldgetOprateLimit$1(this));
        return;
    }

    public final com.yunke.helper.ui.home.viewmodel.MainViewModel s0()
    {
        return ((com.yunke.helper.ui.home.viewmodel.MainViewModel) this.a.getValue());
    }
}
