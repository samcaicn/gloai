package com.yunke.helper.ui.newMain;
public final class NewMainActivity extends com.yunke.helper.ui.base.BaseActivity {
    public static final com.yunke.helper.ui.newMain.NewMainActivity$Companion p = None;
    public static final int q = 0;
    private static final String r = "NewMainActivity";
    private static final kotlinx.coroutines.sync.Mutex s = None;
    private static final long t = 2500;
    private static final long u = 30000;
    private static boolean v;
    private final kotlin.Lazy a;
    private final kotlin.Lazy b;
    private final kotlin.Lazy c;
    private final kotlin.Lazy d;
    private com.yunke.helper.ui.databinding.ActivityNewMainBinding e;
    private long f;
    private final androidx.compose.runtime.MutableState g;
    private kotlin.jvm.functions.Function1 h;
    private final androidx.compose.runtime.MutableState i;
    private androidx.appcompat.app.AlertDialog j;
    private com.lxj.xpopup.core.BasePopupView k;
    private android.content.BroadcastReceiver l;
    private boolean m;
    private com.yunke.helper.receiver.PageShowBroadcastReceiver n;
    private boolean o;

    static NewMainActivity()
    {
        com.yunke.helper.ui.newMain.NewMainActivity.p = new com.yunke.helper.ui.newMain.NewMainActivity$Companion(0);
        com.yunke.helper.ui.newMain.NewMainActivity.q = 8;
        com.yunke.helper.ui.newMain.NewMainActivity.s = kotlinx.coroutines.sync.MutexKt.Mutex$default(0, 1, 0);
        com.yunke.helper.ui.newMain.NewMainActivity.v = 1;
        return;
    }

    public NewMainActivity()
    {
        this.a = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.home.viewmodel.MainViewModel), new com.yunke.helper.ui.newMain.NewMainActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.newMain.NewMainActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.newMain.NewMainActivity$special$$inlined$viewModels$default$3(0, this));
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.home.viewmodel.MainShareViewModel), new com.yunke.helper.ui.newMain.NewMainActivity$special$$inlined$viewModels$default$5(this), new com.yunke.helper.ui.newMain.NewMainActivity$special$$inlined$viewModels$default$4(this), new com.yunke.helper.ui.newMain.NewMainActivity$special$$inlined$viewModels$default$6(0, this));
        this.c = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel), new com.yunke.helper.ui.newMain.NewMainActivity$special$$inlined$viewModels$default$8(this), new com.yunke.helper.ui.newMain.NewMainActivity$special$$inlined$viewModels$default$7(this), new com.yunke.helper.ui.newMain.NewMainActivity$special$$inlined$viewModels$default$9(0, this));
        this.d = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel), new com.yunke.helper.ui.newMain.NewMainActivity$special$$inlined$viewModels$default$11(this), new com.yunke.helper.ui.newMain.NewMainActivity$special$$inlined$viewModels$default$10(this), new com.yunke.helper.ui.newMain.NewMainActivity$special$$inlined$viewModels$default$12(0, this));
        this.g = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, 0, 2, 0);
        this.i = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(com.yunke.helper.ui.newMain.screen.NewMainTab.d, 0, 2, 0);
        return;
    }

    private final void A0()
    {
        try {
            com.yunke.helper.rgx.TinkerManager.getInstance().forceRestartApp(com.yunke.helper.UiApp.mContext);
        } catch (Exception) {
        }
        return;
    }

    private final void B0()
    {
        com.hjq.permissions.g0.a0(this).q(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"})).s(new com.yunke.helper.ui.newMain.NewMainActivity$setExternalPermissions$1());
        return;
    }

    private final void C0(com.yunke.helper.ui.newMain.screen.NewMainTab p2)
    {
        this.i.setValue(p2);
        return;
    }

    private final void D0(boolean p2)
    {
        this.g.setValue(Boolean.valueOf(p2));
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
        this.l = new com.yunke.helper.ui.newMain.NewMainActivity$setupRestartDialogReceiver$1(this);
        return;
    }

    private final void G0(com.yunke.common.net.entity.VipInfoEntity p8)
    {
        com.yunke.helper.ui.newMain.NewMainActivity$showAppVipDialog$1 v1_0 = "";
        int v2_6 = com.yunke.common.utils.b0.h("KEY_APP_VIP_TYPE_DIALOG", "");
        int v3_0 = com.yunke.helper.utils.DateTimeFormatterUtil.a;
        String v4 = v3_0.h();
        if ((!android.text.TextUtils.isEmpty(v2_6)) && (kotlin.jvm.internal.Intrinsics.areEqual(v2_6, v4))) {
            if (kotlin.jvm.internal.Intrinsics.areEqual("0", p8.getIsVip())) {
                this.H0();
            }
        } else {
            if ((!android.text.TextUtils.isEmpty(p8.getDeadLine())) || (!kotlin.jvm.internal.Intrinsics.areEqual("0", p8.getIsVip()))) {
                int v2_5 = p8.getDeadLine();
                if (v2_5 != 0) {
                    v1_0 = v2_5;
                }
                com.yunke.helper.ui.newMain.NewMainActivity$showAppVipDialog$1 v1_1 = com.yunke.common.utils.e.e(v1_0);
                if (!android.text.TextUtils.isEmpty(v1_1)) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "vipTime");
                    com.yunke.helper.ui.newMain.NewMainActivity$showAppVipDialog$1 v1_3 = ((int) v3_0.k(v1_1));
                    int v2_9 = v3_0.l(v1_3);
                    if (v2_9 == 3) {
                    } else {
                        com.yunke.common.utils.b0.s("KEY_APP_VIP_TYPE_DIALOG", v4);
                        com.yunke.helper.dialog.AppVipToastDialog v0_1 = 1;
                        com.lxj.xpopup.core.BasePopupView v8_5 = new com.lxj.xpopup.XPopup$Builder(this).V(1);
                        if (v2_9 != 1) {
                            v0_1 = 0;
                        }
                        v8_5.M(Boolean.valueOf(v0_1)).N(Boolean.FALSE).r(new com.yunke.helper.dialog.AppVipToastDialog(this, v1_3, v2_9).Z(new com.yunke.helper.ui.newMain.NewMainActivity$showAppVipDialog$1(v2_9, this))).P();
                        return;
                    }
                }
            } else {
                com.yunke.common.utils.b0.s("KEY_APP_VIP_TYPE_DIALOG", v4);
                this.H0();
                return;
            }
        }
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.newMain.NewMainActivity p0)
    {
        com.yunke.helper.ui.newMain.NewMainActivity.x0(p0);
        return;
    }

    private final void J0(com.yunke.helper.ui.newMain.screen.NewMainTab p9)
    {
        androidx.fragment.app.FragmentManager v0 = this.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0, "supportFragmentManager");
        androidx.fragment.app.FragmentTransaction v1_1 = v0.beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "fm.beginTransaction()");
        com.yunke.helper.ui.newMain.screen.NewMainTab[] v2_1 = com.yunke.helper.ui.newMain.screen.NewMainTab.values();
        int v3 = v2_1.length;
        int v4 = 0;
        while (v4 < v3) {
            String v5_0 = v2_1[v4];
            int v6_1 = v0.findFragmentByTag(this.K0(v5_0));
            if (v5_0 != p9) {
                if (v6_1 != 0) {
                    v1_1.hide(v6_1);
                }
            } else {
                androidx.fragment.app.Fragment v7;
                if (v6_1 != 0) {
                    v7 = v6_1;
                } else {
                    v7 = v5_0.b();
                }
                if (v6_1 == 0) {
                    v1_1.add(2131364173, v7, this.K0(v5_0));
                }
                v1_1.show(v7);
            }
            v4++;
        }
        v1_1.commit();
        this.C0(p9);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.newMain.NewMainActivity p0)
    {
        com.yunke.helper.ui.newMain.NewMainActivity.e0(p0);
        return;
    }

    private final String K0(com.yunke.helper.ui.newMain.screen.NewMainTab p3)
    {
        String v3_1 = p3.name();
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("new_tab_");
        v0_1.append(v3_1);
        return v0_1.toString();
    }

    public static final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel L(com.yunke.helper.ui.newMain.NewMainActivity p0)
    {
        return p0.n0();
    }

    private final void L0()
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

    public static final synthetic com.lxj.xpopup.core.BasePopupView M(com.yunke.helper.ui.newMain.NewMainActivity p0)
    {
        return p0.k;
    }

    public static final synthetic kotlinx.coroutines.sync.Mutex N()
    {
        return com.yunke.helper.ui.newMain.NewMainActivity.s;
    }

    public static final synthetic void O(com.yunke.helper.ui.newMain.NewMainActivity p0)
    {
        p0.o0();
        return;
    }

    public static final synthetic com.yunke.helper.ui.newMain.screen.NewMainTab P(com.yunke.helper.ui.newMain.NewMainActivity p0)
    {
        return p0.q0();
    }

    public static final synthetic com.yunke.helper.ui.home.viewmodel.MainShareViewModel Q(com.yunke.helper.ui.newMain.NewMainActivity p0)
    {
        return p0.r0();
    }

    public static final synthetic kotlin.jvm.functions.Function1 R(com.yunke.helper.ui.newMain.NewMainActivity p0)
    {
        return p0.h;
    }

    public static final synthetic boolean S(com.yunke.helper.ui.newMain.NewMainActivity p0)
    {
        return p0.s0();
    }

    public static final synthetic com.yunke.helper.ui.home.viewmodel.MainViewModel T(com.yunke.helper.ui.newMain.NewMainActivity p0)
    {
        return p0.t0();
    }

    public static final synthetic boolean U()
    {
        return com.yunke.helper.ui.newMain.NewMainActivity.v;
    }

    public static final synthetic void V(com.yunke.helper.ui.newMain.NewMainActivity p0, com.yunke.helper.ui.newMain.screen.NewMainTab p1)
    {
        p0.y0(p1);
        return;
    }

    public static final synthetic void W(com.yunke.helper.ui.newMain.NewMainActivity p0)
    {
        p0.A0();
        return;
    }

    public static final synthetic void X(boolean p0)
    {
        com.yunke.helper.ui.newMain.NewMainActivity.v = p0;
        return;
    }

    public static final synthetic void Y(com.yunke.helper.ui.newMain.NewMainActivity p0, com.lxj.xpopup.core.BasePopupView p1)
    {
        p0.k = p1;
        return;
    }

    public static final synthetic void Z(com.yunke.helper.ui.newMain.NewMainActivity p0, boolean p1)
    {
        p0.D0(p1);
        return;
    }

    public static final synthetic void a0(com.yunke.helper.ui.newMain.NewMainActivity p0, com.yunke.common.net.entity.VipInfoEntity p1)
    {
        p0.G0(p1);
        return;
    }

    public static final synthetic void b0(com.yunke.helper.ui.newMain.NewMainActivity p0, com.yunke.helper.ui.newMain.screen.NewMainTab p1)
    {
        p0.J0(p1);
        return;
    }

    private final void c0()
    {
        this.r0().P().observe(this, new com.yunke.helper.ui.newMain.NewMainActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.newMain.NewMainActivity$bindLiveData$1(this)));
        this.t0().w().observe(this, new com.yunke.helper.ui.newMain.NewMainActivity$sam$androidx_lifecycle_Observer$0(com.yunke.helper.ui.newMain.NewMainActivity$bindLiveData$2.a));
        return;
    }

    private final void d0()
    {
        androidx.appcompat.app.AlertDialog v0_0 = this.m0();
        if (v0_0 == null) {
            String v1_4 = this.j;
            if (v1_4 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_4);
                if (v1_4.isShowing()) {
                    if (v0_0 == 2) {
                        this.j = new com.yunke.view.dialog.MainWechatInitHighDialog(this, "版本提示", "当前微信版本未兼容，请联系管理员").show();
                    }
                    return;
                }
            }
            com.yunke.helper.WxIdConfigService.i(this);
            this.j = new com.yunke.view.dialog.SelectOpenServiceDialog(this, "检测新版本", "点击检查更新按钮，查看是否适配。", "检查更新").e(new com.yunke.helper.ui.newMain.a(this)).show();
            return;
        }
    }

    private static final void e0(com.yunke.helper.ui.newMain.NewMainActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.task.m4.R4(p1);
        return;
    }

    private final void f0()
    {
        com.yunke.common.utils.b0.s("key_wechat_auth_user_info", "");
        return;
    }

    private final void g0()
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

    private final int h0(Object p5)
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
                                                v0_0 += this.h0(((android.os.Bundle) p5).get(((String) v1_11.next())));
                                            }
                                        }
                                        return v0_0;
                                    } else {
                                        int v0_5 = kotlin.collections.ArraysKt.firstOrNull(((Object[]) p5));
                                        if (v0_5 != 0) {
                                            v2_0 = this.h0(v0_5);
                                        }
                                        return (((Object[]) p5).length * v2_0);
                                    }
                                } else {
                                    int v0_8 = kotlin.collections.CollectionsKt.firstOrNull(((java.util.List) p5));
                                    if (v0_8 != 0) {
                                        v2_0 = this.h0(v0_8);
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

    private final java.util.Map i0(android.os.Bundle p9)
    {
        java.util.LinkedHashMap v1_1 = new java.util.LinkedHashMap();
        try {
            StringBuilder v2_3 = p9.keySet().iterator();
        } catch (String v9_1) {
            String v9_2 = v9_1.getMessage();
            StringBuilder v2_2 = new StringBuilder();
            v2_2.append("Error finding large objects: ");
            v2_2.append(v9_2);
            com.yunke.util.j.c("NewMainActivity", v2_2.toString());
            return v1_1;
        }
        while (v2_3.hasNext()) {
            String v3_1 = ((String) v2_3.next());
            String v4_0 = p9.get(v3_1);
            int v5_0 = this.h0(v4_0);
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
                com.yunke.util.j.a("NewMainActivity", v6_4.toString());
            }
        }
        return v1_1;
    }

    private final com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel j0()
    {
        return ((com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel) this.c.getValue());
    }

    private final void k0()
    {
        com.yunke.common.net.d.witchNewWxz().O1().enqueue(new com.yunke.helper.ui.newMain.NewMainActivity$getHidSetting$1());
        return;
    }

    private final void l0()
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

    private final int m0()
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

    private final com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel n0()
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel) this.d.getValue());
    }

    private final void o0()
    {
        com.yunke.common.net.d.with().n1().enqueue(new com.yunke.helper.ui.newMain.NewMainActivity$getOldgetOprateLimit$1(this));
        return;
    }

    private final void p0()
    {
        boolean v3_0 = com.yunke.common.utils.b0.f("key_frequency_switch", 0);
        if ((v3_0 <= 0) || (!com.blankj.utilcode.util.p1.J0(v3_0))) {
            com.yunke.common.utils.b0.r("key_frequency_switch", 0);
            com.yunke.common.net.d.witchNewWxz().f3().enqueue(new com.yunke.helper.ui.newMain.NewMainActivity$getOprateLimit$1(this));
            return;
        } else {
            com.yunke.util.LogUtils.a.c("---这个人是激进模式，并且今天已经获取过了");
            return;
        }
    }

    private final com.yunke.helper.ui.newMain.screen.NewMainTab q0()
    {
        return ((com.yunke.helper.ui.newMain.screen.NewMainTab) this.i.getValue());
    }

    private final com.yunke.helper.ui.home.viewmodel.MainShareViewModel r0()
    {
        return ((com.yunke.helper.ui.home.viewmodel.MainShareViewModel) this.b.getValue());
    }

    private final boolean s0()
    {
        return ((Boolean) this.g.getValue()).booleanValue();
    }

    private final com.yunke.helper.ui.home.viewmodel.MainViewModel t0()
    {
        return ((com.yunke.helper.ui.home.viewmodel.MainViewModel) this.a.getValue());
    }

    private final void u0(android.os.Bundle p5)
    {
        try {
            StringBuilder v1_1 = p5.keySet();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "outState.keySet()");
            StringBuilder v1_4 = kotlin.collections.CollectionsKt.toList(v1_1);
            String v2_3 = new StringBuilder();
            v2_3.append("All keys in bundle: ");
            v2_3.append(v1_4);
            com.yunke.util.j.c("NewMainActivity", v2_3.toString());
            p5.clear();
            com.yunke.util.j.c("NewMainActivity", "Cleared bundle and saved minimal state");
            return;
        } catch (String v5_2) {
            String v5_3 = v5_2.getMessage();
            StringBuilder v1_3 = new StringBuilder();
            v1_3.append("Error handling too large bundle: ");
            v1_3.append(v5_3);
            com.yunke.util.j.c("NewMainActivity", v1_3.toString());
            return;
        }
    }

    private final void v0()
    {
        androidx.compose.ui.platform.ComposeView v0_0 = this.e;
        androidx.compose.runtime.internal.ComposableLambda v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.composeBottomBar.setContent(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-1199173656, 1, new com.yunke.helper.ui.newMain.NewMainActivity$initBottomBar$1(this)));
        androidx.compose.ui.platform.ComposeView v0_1 = this.e;
        if (v0_1 != null) {
            v1_0 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.composeTaskOverlay.setContent(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-2046423777, 1, new com.yunke.helper.ui.newMain.NewMainActivity$initBottomBar$2(this)));
        return;
    }

    private final void w0(android.content.Context p3)
    {
        if (com.yunke.common.utils.b0.b("key_privacy_agreement", 0)) {
            com.yunke.material.f0.b().e(p3, new com.yunke.helper.ui.newMain.NewMainActivity$materialInterfaceIni$1(p3));
            return;
        } else {
            return;
        }
    }

    private static final void x0(com.yunke.helper.ui.newMain.NewMainActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.z0();
        return;
    }

    private final void y0(com.yunke.helper.ui.newMain.screen.NewMainTab p2)
    {
        if (p2 != this.q0()) {
            this.J0(p2);
            return;
        } else {
            return;
        }
    }

    private final void z0()
    {
        if (this.getLifecycle().getCurrentState().isAtLeast(androidx.lifecycle.Lifecycle$State.STARTED)) {
            androidx.fragment.app.FragmentManager v0_3 = this.getSupportFragmentManager();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "supportFragmentManager");
            androidx.fragment.app.FragmentTransaction v1_1 = com.yunke.helper.ui.newMain.screen.NewMainTab.values();
            int v3 = 0;
            int v4_0 = 0;
            while (v4_0 < v1_1.length) {
                if (v0_3.findFragmentByTag(this.K0(v1_1[v4_0])) == null) {
                    androidx.fragment.app.FragmentTransaction v1_2 = v0_3.beginTransaction();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "fm.beginTransaction()");
                    com.yunke.helper.ui.newMain.screen.NewMainTab[] v2_2 = com.yunke.helper.ui.newMain.screen.NewMainTab.values();
                    int v4_1 = v2_2.length;
                    while (v3 < v4_1) {
                        String v5_3 = v2_2[v3];
                        if ((v5_3 != this.q0()) && (v0_3.findFragmentByTag(this.K0(v5_3)) == null)) {
                            androidx.fragment.app.Fragment v6_3 = v5_3.b();
                            v1_2.add(2131364173, v6_3, this.K0(v5_3));
                            v1_2.hide(v6_3);
                        }
                        v3++;
                    }
                    v1_2.commitAllowingStateLoss();
                    break;
                } else {
                    v4_0++;
                }
            }
            return;
        } else {
            return;
        }
    }

    public final void H0()
    {
        com.yunke.helper.dialog.UnauthorizedPermissionsDialog v1_2 = Boolean.FALSE;
        new com.lxj.xpopup.XPopup$Builder(this).N(v1_2).M(v1_2).Z(1).r(new com.yunke.helper.dialog.UnauthorizedPermissionsDialog(this)).P();
        return;
    }

    public final void I0(kotlin.jvm.functions.Function1 p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "onTaskType");
        this.h = p2;
        this.D0(1);
        return;
    }

    public void onBackPressed()
    {
        com.yunke.helper.ui.newMain.screen.NewMainTab v1 = com.yunke.helper.ui.newMain.screen.NewMainTab.d;
        if (this.q0() == v1) {
            super.onBackPressed();
            return;
        } else {
            this.J0(v1);
            return;
        }
    }

    protected void onCreate(android.os.Bundle p6)
    {
        super.onCreate(p6);
        com.yunke.helper.ui.newMain.NewMainActivity.v = 1;
        String v0_0 = com.yunke.helper.ui.databinding.ActivityNewMainBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "inflate(LayoutInflater.from(this))");
        this.e = v0_0;
        String v2_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        String v0_4;
        this.setContentView(v0_0.getRoot());
        this.J0(com.yunke.helper.ui.newMain.screen.NewMainTab.d);
        this.v0();
        String v0_3 = this.getIntent();
        if (v0_3 == null) {
            v0_4 = 0;
        } else {
            v0_4 = v0_3.getStringExtra("tab");
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(v0_4, "hosting")) {
            this.J0(com.yunke.helper.ui.newMain.screen.NewMainTab.f);
        }
        String v0_7 = this.e;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.getRoot().postDelayed(new com.yunke.helper.ui.newMain.b(this), 2500);
        this.w0(this);
        this.c0();
        this.p0();
        this.f0();
        String v0_10 = com.yunke.util.WorkPhonePermissionsUtil.a;
        v0_10.d(this);
        v0_10.b(this);
        v0_10.c(this);
        v0_10.e(this);
        this.t0().G(this);
        String v0_12 = this.getIntent();
        if ((v0_12 != null) && (v0_12.getBooleanExtra("permission", 0) == 1)) {
            this.B0();
        }
        String v0_14 = this.getIntent();
        if ((v0_14 != null) && (v0_14.getBooleanExtra("function", 0) == 1)) {
            com.yunke.helper.StartActivityUtil v6_5 = this.getIntent();
            if (v6_5 != null) {
                v2_0 = v6_5.getStringExtra("functionName");
            }
            if ((!android.text.TextUtils.isEmpty(v2_0)) && (v2_0 != null)) {
                new com.yunke.helper.StartActivityUtil().a(this, v2_0);
            }
        }
        com.yunke.util.b.f();
        this.F0();
        com.yunke.helper.autoTask.AiOpenUtil.a.c();
        try {
            String v0_17 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_17, "mContext");
            com.yunke.repository.db.AppDB.Companion.get(v0_17).getMessageReplyDao().deleteMessagesOlderThanStatus(720, 5);
        } catch (Exception) {
        }
        if (!com.yunke.common.net.PrivateDomainAddress.a.b()) {
            com.yunke.helper.service.FloatWindowRefreshService.k(com.yunke.helper.UiApp.mContext);
        }
        return;
    }

    protected void onDestroy()
    {
        int v0_0 = this.j;
        if (v0_0 != 0) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
            v0_0.dismiss();
        }
        if ((this.m) && (this.l != null)) {
            int v0_4 = androidx.localbroadcastmanager.content.LocalBroadcastManager.getInstance(this);
            int v1_0 = this.l;
            if (v1_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("restartDialogReceiver");
                v1_0 = 0;
            }
            v0_4.unregisterReceiver(v1_0);
            this.m = 0;
        }
        super.onDestroy();
        return;
    }

    protected void onNewIntent(android.content.Intent p8)
    {
        String v4_0;
        super.onNewIntent(p8);
        int v2_0 = 0;
        if (p8 == null) {
            v4_0 = 0;
        } else {
            v4_0 = Integer.valueOf(p8.getIntExtra("pushType", 0));
        }
        Boolean v0_1;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("---------NewMainActivity onNewIntent intent=");
        v5_1.append(v4_0);
        com.yunke.util.LogUtils.a.c(v5_1.toString());
        if (p8 == null) {
            v0_1 = 0;
        } else {
            v0_1 = p8.getStringExtra("tab");
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(v0_1, "hosting")) {
            this.J0(com.yunke.helper.ui.newMain.screen.NewMainTab.f);
        }
        if (p8 != null) {
            v2_0 = Integer.valueOf(p8.getIntExtra("pushType", 0));
        }
        if ((v2_0 == 0) || (v2_0.intValue() != 1)) {
            if ((v2_0 != 0) && (v2_0.intValue() == 2)) {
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
        this.d0();
        this.L0();
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.r0().N().getValue(), Boolean.TRUE)) {
            this.t0().q();
        }
        this.t0().r();
        this.t0().z();
        this.t0().o();
        this.t0().E(this);
        if (!com.yunke.helper.ui.FloatWindowUtil.Q().f0()) {
            com.yunke.helper.task.m4.M1(this);
        }
        int v0_9 = new android.content.Intent(this, com.yunke.helper.service.BackgroundRefreshService);
        v0_9.putExtra("configType", 1);
        this.startService(v0_9);
        this.r0().getVipInfo();
        this.r0().b0();
        this.r0().L();
        this.r0().W();
        this.l0();
        this.k0();
        this.p0();
        this.E0();
        com.yunke.helper.script.Script.a.x(0);
        kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getDefault()), 0, 0, new com.yunke.helper.ui.newMain.NewMainActivity$onResume$2(0), 3, 0);
        this.t0().v();
        com.yunke.helper.autoTask.AiOpenUtil.a.b(this);
        if (!this.m) {
            long v1_10 = androidx.localbroadcastmanager.content.LocalBroadcastManager.getInstance(this);
            long v3_4 = this.l;
            if (v3_4 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("restartDialogReceiver");
                v3_4 = 0;
            }
            v1_10.registerReceiver(v3_4, new android.content.IntentFilter("com.yunke.helper.ACTION_SHOW_RESTART_DIALOG"));
            this.m = 1;
        }
        this.j0().getFineTuneWelcomeSetting();
        this.g0();
        com.yunke.helper.ui.notificationAuto.NotificationUtil.INSTANCE.refreshNotificationReply(this);
        com.yunke.helper.utils.CrashLogUploadSyncManager.a.e(this);
        com.yunke.helper.jq.JQAiUtils.a.c();
        com.yunke.helper.appwidget.glance.worker.WidgetRefreshScheduler.INSTANCE.enqueueImmediateThrottled(this);
        if (com.yunke.helper.appwidget.glance.WidgetGate.INSTANCE.isWidgetEnabled()) {
            long v1_3 = android.os.SystemClock.elapsedRealtime();
            if ((v1_3 - this.f) > 30000) {
                this.f = v1_3;
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.helper.ui.newMain.NewMainActivity$onResume$3(this, 0), 3, 0);
            }
        }
        return;
    }

    protected void onSaveInstanceState(android.os.Bundle p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "outState");
        super.onSaveInstanceState(p8);
        String v1_4 = this.i0(p8);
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
            com.yunke.util.j.c("NewMainActivity", v5_1.toString());
        }
        String v1_1 = v1_4.size();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("onSaveInstanceState: removed ");
        v2_1.append(v1_1);
        v2_1.append(" large objects");
        com.yunke.util.j.c("NewMainActivity", v2_1.toString());
        return;
    }

    protected void onStart()
    {
        super.onStart();
        if (this.n == null) {
            this.n = new com.yunke.helper.receiver.PageShowBroadcastReceiver();
        }
        this.registerReceiver(this.n, new android.content.IntentFilter("com.yunke.home_to_scriptlibraryhomeactivity"));
        this.o = 1;
        return;
    }

    protected void onStop()
    {
        if (this.o) {
            this.unregisterReceiver(this.n);
            this.o = 0;
        }
        super.onStop();
        return;
    }
}
