package com.yunke.helper.ui.home.frag;
public final class HomeAddressFragment extends com.yunke.helper.ui.base.BaseFragment implements android.view.View$OnClickListener {
    public static final int p = 8;
    private final kotlin.Lazy b;
    private com.yunke.helper.ui.databinding.FragmentAddressBinding c;
    private com.yunke.helper.ui.home.adapter.HomeAddressAdapter d;
    private android.view.View e;
    private android.view.View f;
    private android.view.View g;
    private android.widget.RelativeLayout h;
    private android.widget.CheckBox i;
    private com.just.agentweb.AgentWeb j;
    private Boolean k;
    private int l;
    private com.chad.library.adapter.base.listener.OnItemClickListener m;
    private android.view.View$OnClickListener n;
    private final com.yunke.helper.ui.home.frag.HomeAddressFragment$mWebViewClient$1 o;

    static HomeAddressFragment()
    {
        return;
    }

    public HomeAddressFragment()
    {
        com.yunke.helper.ui.home.frag.HomeAddressFragment$mWebViewClient$1 v0_7 = new com.yunke.helper.ui.home.frag.HomeAddressFragment$special$$inlined$viewModels$default$1(this);
        this.b = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.home.viewmodel.HomeAddressViewModel), new com.yunke.helper.ui.home.frag.HomeAddressFragment$special$$inlined$viewModels$default$2(v0_7), new com.yunke.helper.ui.home.frag.HomeAddressFragment$special$$inlined$viewModels$default$3(v0_7, this));
        this.k = Boolean.FALSE;
        this.m = new com.yunke.helper.ui.home.frag.s(this);
        this.n = new com.yunke.helper.ui.home.frag.t(this);
        this.o = new com.yunke.helper.ui.home.frag.HomeAddressFragment$mWebViewClient$1();
        return;
    }

    public static final synthetic void A(com.yunke.helper.ui.home.frag.HomeAddressFragment p0, Boolean p1)
    {
        p0.k = p1;
        return;
    }

    private final void B()
    {
        this.E().clTitle.setOnClickListener(this.n);
        this.E().tvSync.setOnClickListener(this.n);
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = this.e;
        android.view.View$OnClickListener v1_0 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("emptyView");
            v0_1 = 0;
        }
        ((android.widget.TextView) v0_1.findViewById(2131365956)).setOnClickListener(this.n);
        androidx.constraintlayout.widget.ConstraintLayout v0_6 = this.f;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("headerView");
            v0_6 = 0;
        }
        ((androidx.constraintlayout.widget.ConstraintLayout) v0_6.findViewById(2131362324)).setOnClickListener(this.n);
        androidx.constraintlayout.widget.ConstraintLayout v0_9 = this.f;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("headerView");
            v0_9 = 0;
        }
        ((androidx.constraintlayout.widget.ConstraintLayout) v0_9.findViewById(2131362644)).setOnClickListener(this.n);
        androidx.constraintlayout.widget.ConstraintLayout v0_12 = this.f;
        if (v0_12 != null) {
            v1_0 = v0_12;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("headerView");
        }
        ((androidx.constraintlayout.widget.ConstraintLayout) v1_0.findViewById(2131362286)).setOnClickListener(this.n);
        return;
    }

    private final void C(boolean p4)
    {
        this.I().l();
        this.I().k();
        this.E().slButton.setVisibility(0);
        this.I().b().observe(this.getViewLifecycleOwner(), new com.yunke.helper.ui.home.frag.HomeAddressFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.home.frag.HomeAddressFragment$bindLiveData$1(this, p4)));
        this.I().h().observe(this.getViewLifecycleOwner(), new com.yunke.helper.ui.home.frag.HomeAddressFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.home.frag.HomeAddressFragment$bindLiveData$2(this)));
        this.I().g().observe(this.getViewLifecycleOwner(), new com.yunke.helper.ui.home.frag.HomeAddressFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.home.frag.HomeAddressFragment$bindLiveData$3(this)));
        this.I().c().observe(this.getViewLifecycleOwner(), new com.yunke.helper.ui.home.frag.HomeAddressFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.home.frag.HomeAddressFragment$bindLiveData$4(this)));
        this.I().e().observe(this.getViewLifecycleOwner(), new com.yunke.helper.ui.home.frag.HomeAddressFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.home.frag.HomeAddressFragment$bindLiveData$5(this)));
        return;
    }

    private final void D()
    {
        String v3_1 = com.yunke.common.utils.b0.f("key_wechat_contacts_sync_time", 0);
        if (v3_1 <= 0) {
            this.E().clSync.setVisibility(8);
            return;
        } else {
            this.E().clSync.setVisibility(0);
            androidx.constraintlayout.widget.ConstraintLayout v0_4 = this.E().tvSyncTime;
            int v1_3 = com.yunke.common.utils.e.N(v3_1, "yyyy.MM.dd HH:mm:ss");
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("上次同步时间：");
            v2_1.append(v1_3);
            v0_4.setText(v2_1.toString());
            return;
        }
    }

    private final com.yunke.helper.ui.databinding.FragmentAddressBinding E()
    {
        com.yunke.helper.ui.databinding.FragmentAddressBinding v0 = this.c;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0);
        return v0;
    }

    private final java.util.ArrayList F()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.ArrayList v1_3 = com.yunke.common.utils.b0.h("key_wechat_contacts_new_friends", "");
        if (!android.text.TextUtils.isEmpty(v1_3)) {
            java.util.ArrayList v1_0 = new com.google.gson.Gson().fromJson(v1_3, new com.yunke.helper.ui.home.frag.HomeAddressFragment$getNewFriends$list$1().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "Gson().fromJson(firends,…yList<String>>() {}.type)");
            java.util.ArrayList v1_1 = ((java.util.ArrayList) v1_0);
            if (v1_1.size() > 0) {
                v0_1.addAll(v1_1);
            }
        }
        return v0_1;
    }

    private final com.just.agentweb.IAgentWebSettings H()
    {
        return new com.yunke.helper.ui.home.frag.HomeAddressFragment$getSettings$1();
    }

    private final com.yunke.helper.ui.home.viewmodel.HomeAddressViewModel I()
    {
        return ((com.yunke.helper.ui.home.viewmodel.HomeAddressViewModel) this.b.getValue());
    }

    private final void J()
    {
        this.E().include.xieyi.setOnClickListener(new com.yunke.helper.ui.home.frag.p(this));
        this.E().include.tvPrivacy.setOnClickListener(new com.yunke.helper.ui.home.frag.q(this));
        this.h = this.E().include.rlRemind;
        android.widget.TextView v0_8 = this.E().include.checkbox;
        this.i = v0_8;
        if (v0_8 != null) {
            v0_8.setChecked(0);
        }
        this.E().include.llBox.setOnClickListener(new com.yunke.helper.ui.home.frag.r(this));
        android.widget.TextView v0_13 = this.h;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_13);
        v0_13.setVisibility(8);
        android.widget.TextView v0_15 = this.E().tvBtnPermissions;
        boolean v1_7 = this.i;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_7);
        v0_15.setSelected(v1_7.isChecked());
        return;
    }

    private static final void K(com.yunke.helper.ui.home.frag.HomeAddressFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.S();
        return;
    }

    private static final void L(com.yunke.helper.ui.home.frag.HomeAddressFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.R();
        return;
    }

    private static final void M(com.yunke.helper.ui.home.frag.HomeAddressFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        android.widget.TextView v2_3 = p1.i;
        if (v2_3 != null) {
            int v0_2;
            if (v2_3 == null) {
                v0_2 = 0;
            } else {
                v0_2 = Boolean.valueOf(v2_3.isChecked());
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
            v2_3.setChecked((v0_2.booleanValue() ^ 1));
        }
        android.widget.TextView v2_2 = p1.E().tvBtnPermissions;
        boolean v1_1 = p1.i;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
        v2_2.setSelected(v1_1.isChecked());
        return;
    }

    private final void O()
    {
        this.j = com.just.agentweb.AgentWeb.with(this).setAgentWebParent(this.E().clWeb, -1, new android.widget.LinearLayout$LayoutParams(-1, -1)).closeIndicator().setAgentWebWebSettings(this.H()).setWebViewClient(this.o).setWebChromeClient(new com.just.agentweb.WebChromeClient()).setSecurityType(com.just.agentweb.AgentWeb$SecurityType.STRICT_CHECK).setMainFrameErrorView(2131558727, -1).setOpenOtherPageWays(com.just.agentweb.DefaultWebClient$OpenOtherPageWays.ASK).interceptUnkownUrl().createAgentWeb().ready().go("https://wxz.weitanzhen.com/website/address-book");
        return;
    }

    private static final void P(com.yunke.helper.ui.home.frag.HomeAddressFragment p6, android.view.View p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        android.content.Intent v7_17 = p7.getId();
        if (v7_17 != p6.E().tvSync.getId()) {
            if (v7_17 != 2131365956) {
                boolean v4_1 = 0;
                if (v7_17 != 2131362324) {
                    if (v7_17 != 2131362644) {
                        if (v7_17 == 2131362286) {
                            android.content.Intent v7_16 = new android.content.Intent();
                            v7_16.setClass(p6.requireActivity(), com.yunke.helper.ui.wxcontacts.AddressBookLabelSelectedActivity);
                            p6.startActivityForResult(v7_16, 1001);
                        }
                    } else {
                        android.content.Intent v7_18 = p6.f;
                        if (v7_18 != null) {
                            v4_1 = v7_18;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("headerView");
                        }
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(((android.widget.TextView) v4_1.findViewById(2131365928)).getText(), "0")) {
                            android.content.Intent v7_25 = new android.content.Intent();
                            v7_25.putExtra("type", 2);
                            v7_25.putExtra("labelName", "标星客户");
                            v7_25.setClass(p6.requireActivity(), com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity);
                            p6.startActivity(v7_25);
                            return;
                        }
                    }
                } else {
                    android.content.Intent v7_26 = p6.f;
                    if (v7_26 != null) {
                        v4_1 = v7_26;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("headerView");
                    }
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(((android.widget.TextView) v4_1.findViewById(2131365205)).getText(), "0")) {
                        android.content.Intent v7_33 = new android.content.Intent();
                        v7_33.putExtra("labelName", "客户列表");
                        v7_33.setClass(p6.requireActivity(), com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity);
                        p6.startActivity(v7_33);
                        return;
                    }
                }
            } else {
                if (com.yunke.helper.task.m4.L4(p6.requireActivity(), 0)) {
                    com.yunke.helper.task.data.b0.b(78, 99999);
                    return;
                }
            }
        } else {
            if (com.yunke.helper.f0.a()) {
                boolean v4_2 = com.yunke.common.utils.b0.f("key_wechat_contacts_sync_time", 0);
                if ((v4_2 <= 0) || ((new java.util.Date().getTime() - v4_2) >= 300000)) {
                    if (!com.yunke.helper.utils.k.f()) {
                        android.content.Intent v7_4 = com.yunke.rpa.capture.ScreenCaptureRequest.b.a();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v7_4);
                        if (v7_4.j()) {
                            p6.I().r();
                            return;
                        } else {
                            android.content.Intent v7_7 = new android.content.Intent(p6.requireActivity(), com.yunke.rpa.capture.ScreenCaptureRequestActivity);
                            androidx.fragment.app.FragmentActivity v0_3 = com.demon.corektx.ActivityResultApiKt.getActivityResult(p6);
                            if (v0_3 != null) {
                                v0_3.c(v7_7, 0, new com.yunke.helper.ui.home.frag.HomeAddressFragment$onClickListener$lambda$11$$inlined$forActivityResult$default$1(p6));
                                return;
                            }
                        }
                    } else {
                        android.content.Intent v7_11 = ((Integer) p6.I().b().getValue());
                        if ((v7_11 == null) || (v7_11.intValue() != 0)) {
                            p6.I().r();
                            return;
                        } else {
                            com.yunke.util.LogUtils.a.c("本地没数据，去全量同步");
                            p6.I().q(1);
                            return;
                        }
                    }
                } else {
                    com.yunke.helper.util.f.a("操作频繁，请稍后再试。");
                    return;
                }
            }
        }
        return;
    }

    private static final void Q(com.yunke.helper.ui.home.frag.HomeAddressFragment p2, com.chad.library.adapter.base.BaseQuickAdapter p3, android.view.View p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        androidx.fragment.app.FragmentActivity v3_4 = p2.d;
        if (v3_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_4 = 0;
        }
        androidx.fragment.app.FragmentActivity v3_3 = ((com.yunke.repository.db.table.WechatFriendLabelCountModel) v3_4.getData().get(p5)).getLabelName();
        if (!android.text.TextUtils.isEmpty(v3_3)) {
            android.content.Intent v4_1 = p2.requireActivity();
            Class v5_2 = new android.content.Intent();
            v5_2.setClass(p2.requireActivity(), com.yunke.helper.service.WeChatFriendsSyncService);
            v4_1.startService(v5_2);
            android.content.Intent v4_3 = new android.content.Intent();
            v4_3.putExtra("type", 3);
            v4_3.putExtra("labelName", v3_3);
            v4_3.setClass(p2.requireActivity(), com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity);
            p2.startActivity(v4_3);
            return;
        } else {
            androidx.fragment.app.FragmentActivity v3_8 = new android.content.Intent();
            v3_8.setClass(p2.requireActivity(), com.yunke.helper.ui.wxcontacts.AddressBookLabelSelectedActivity);
            p2.startActivityForResult(v3_8, 1001);
            return;
        }
    }

    private final void R()
    {
        com.yunke.common.module.web.WebActivity.N(this.requireActivity(), com.yunke.login.l0.B().providePrivacy());
        return;
    }

    private final void S()
    {
        com.yunke.common.module.web.WebActivity.N(this.requireActivity(), com.yunke.login.l0.B().provideUserAgreement());
        return;
    }

    public static synthetic void m(com.yunke.helper.ui.home.frag.HomeAddressFragment p0, android.view.View p1)
    {
        com.yunke.helper.ui.home.frag.HomeAddressFragment.M(p0, p1);
        return;
    }

    public static synthetic void n(com.yunke.helper.ui.home.frag.HomeAddressFragment p0, android.view.View p1)
    {
        com.yunke.helper.ui.home.frag.HomeAddressFragment.L(p0, p1);
        return;
    }

    public static synthetic void o(com.yunke.helper.ui.home.frag.HomeAddressFragment p0, android.view.View p1)
    {
        com.yunke.helper.ui.home.frag.HomeAddressFragment.K(p0, p1);
        return;
    }

    public static synthetic void p(com.yunke.helper.ui.home.frag.HomeAddressFragment p0, android.view.View p1)
    {
        com.yunke.helper.ui.home.frag.HomeAddressFragment.P(p0, p1);
        return;
    }

    public static synthetic void q(com.yunke.helper.ui.home.frag.HomeAddressFragment p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.home.frag.HomeAddressFragment.Q(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void r(com.yunke.helper.ui.home.frag.HomeAddressFragment p0)
    {
        p0.D();
        return;
    }

    public static final synthetic android.view.View s(com.yunke.helper.ui.home.frag.HomeAddressFragment p0)
    {
        return p0.e;
    }

    public static final synthetic int t(com.yunke.helper.ui.home.frag.HomeAddressFragment p0)
    {
        return p0.l;
    }

    public static final synthetic android.view.View u(com.yunke.helper.ui.home.frag.HomeAddressFragment p0)
    {
        return p0.f;
    }

    public static final synthetic com.yunke.helper.ui.home.adapter.HomeAddressAdapter v(com.yunke.helper.ui.home.frag.HomeAddressFragment p0)
    {
        return p0.d;
    }

    public static final synthetic Boolean w(com.yunke.helper.ui.home.frag.HomeAddressFragment p0)
    {
        return p0.k;
    }

    public static final synthetic java.util.ArrayList x(com.yunke.helper.ui.home.frag.HomeAddressFragment p0)
    {
        return p0.F();
    }

    public static final synthetic com.yunke.helper.ui.home.viewmodel.HomeAddressViewModel y(com.yunke.helper.ui.home.frag.HomeAddressFragment p0)
    {
        return p0.I();
    }

    public static final synthetic void z(com.yunke.helper.ui.home.frag.HomeAddressFragment p0, int p1)
    {
        p0.l = p1;
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemClickListener G()
    {
        return this.m;
    }

    public final void N()
    {
        Boolean v0_20 = android.view.LayoutInflater.from(this.requireActivity()).inflate(2131559598, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_20, "from(requireActivity()).…home_address_empty, null)");
        this.e = v0_20;
        Boolean v0_6 = android.view.LayoutInflater.from(this.requireActivity()).inflate(2131559599, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "from(requireActivity()).…ome_address_header, null)");
        this.f = v0_6;
        Boolean v0_9 = android.view.LayoutInflater.from(this.requireActivity()).inflate(2131558724, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "from(requireActivity()).…ss_empty_card_view, null)");
        this.g = v0_9;
        Boolean v0_12 = new com.yunke.helper.ui.home.adapter.HomeAddressAdapter();
        this.d = v0_12;
        v0_12.setOnItemClickListener(this.m);
        Boolean v0_13 = this.d;
        if (v0_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_13 = 0;
        }
        v0_13.setDiffCallback(new com.yunke.helper.ui.home.frag.HomeAddressFragment$DiffWechatFriendLabelCountModelCallBack());
        this.E().rvAddress.setHasFixedSize(1);
        Boolean v0_17 = new androidx.recyclerview.widget.GridLayoutManager(this.requireContext(), 2);
        v0_17.setSpanSizeLookup(new com.yunke.helper.ui.home.frag.HomeAddressFragment$initView$1(this));
        this.E().rvAddress.setLayoutManager(v0_17);
        this.E().rvAddress.addItemDecoration(new com.yunke.helper.utils.SpaceItemDecoration(15, 0));
        Boolean v0_22 = this.E().rvAddress;
        com.yunke.helper.ui.home.adapter.HomeAddressAdapter v3_10 = this.d;
        if (v3_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_10 = 0;
        }
        com.yunke.helper.ui.home.adapter.HomeAddressAdapter v3_11;
        v0_22.setAdapter(v3_10);
        Boolean v0_23 = this.d;
        if (v0_23 != null) {
            v3_11 = v0_23;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_11 = 0;
        }
        String v4_2;
        Boolean v0_24 = this.f;
        if (v0_24 != null) {
            v4_2 = v0_24;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("headerView");
            v4_2 = 0;
        }
        com.chad.library.adapter.base.BaseQuickAdapter.addHeaderView$default(v3_11, v4_2, 0, 0, 6, 0);
        this.E().tvSyncAddressBook.setOnClickListener(this);
        this.E().tvSyncFriend.setOnClickListener(this);
        this.E().tvBtnPermissions.setOnClickListener(this);
        this.k = Boolean.FALSE;
        return;
    }

    public void onActivityResult(int p1, int p2, android.content.Intent p3)
    {
        super.onActivityResult(p1, p2, p3);
        if (p2 == -1) {
            com.yunke.util.LogUtils.a.c("------111onActivityResult");
            this.I().k();
        }
        return;
    }

    public void onClick(android.view.View p7)
    {
        com.yunke.helper.ui.home.viewmodel.HomeAddressViewModel v7_1;
        if (p7 == null) {
            v7_1 = 0;
        } else {
            v7_1 = Integer.valueOf(p7.getId());
        }
        String v0_0 = this.E().tvSyncAddressBook.getId();
        if ((v7_1 == null) || (v7_1.intValue() != v0_0)) {
            int vtmp7 = this.E().tvSyncFriend.getId();
            if ((v7_1 == null) || (v7_1.intValue() != vtmp7)) {
                String v0_16 = this.E().tvBtnPermissions.getId();
                if ((v7_1 != null) && (v7_1.intValue() == v0_16)) {
                    if (this.E().tvBtnPermissions.isSelected()) {
                        if (com.yunke.common.utils.b0.n()) {
                            com.umeng.analytics.MobclickAgent.onEvent(this.requireActivity(), "TASK_HOME_ADDRESS_FUNCTION");
                            com.yunke.helper.ui.home.viewmodel.HomeAddressViewModel v7_8 = this.h;
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v7_8);
                            v7_8.setVisibility(8);
                            com.yunke.common.utils.b0.p("key_address_first_open", 0);
                            com.yunke.common.utils.b0.p("key_address_book_permissions", 1);
                            this.E().groupAddress.setVisibility(0);
                            this.E().clWeb.setVisibility(8);
                            this.E().clPermissions.setVisibility(8);
                            this.C(1);
                            this.B();
                            com.yunke.helper.OperationInfoService.a(this.requireActivity(), "141");
                        } else {
                            com.yunke.helper.ui.home.viewmodel.HomeAddressViewModel v7_19 = new com.lxj.xpopup.XPopup$Builder(this.getContext());
                            androidx.fragment.app.FragmentActivity v1_1 = this.requireActivity();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireActivity()");
                            v7_19.r(new com.yunke.helper.ui.wxcontacts.dialog.AddressVipDialog(v1_1)).P();
                            return;
                        }
                    } else {
                        com.yunke.helper.ui.home.viewmodel.HomeAddressViewModel v7_22 = this.h;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v7_22);
                        v7_22.setVisibility(0);
                        return;
                    }
                }
            } else {
                com.yunke.util.j.c("wxz", "--------binding.tvSyncFriend.id");
                if (com.yunke.helper.f0.a()) {
                    if (!com.yunke.helper.utils.k.f()) {
                        this.startActivity(new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.wxcontacts.AddressBookSynchronousFriendsActivity));
                        return;
                    } else {
                        long v4_0 = com.yunke.common.utils.b0.f("key_wechat_contacts_sync_time", 0);
                        if ((v4_0 <= 0) || ((new java.util.Date().getTime() - v4_0) >= 300000)) {
                            com.yunke.helper.ui.home.viewmodel.HomeAddressViewModel v7_38 = ((Integer) this.I().b().getValue());
                            if ((v7_38 == null) || (v7_38.intValue() != 0)) {
                                com.yunke.util.j.c("wxz", "------，去同步----11111");
                                this.I().r();
                                return;
                            } else {
                                com.yunke.util.LogUtils.a.c("本地没数据，去全量同步");
                                com.yunke.util.j.c("wxz", "本地没数据，去全量同步----111111");
                                this.I().q(1);
                                return;
                            }
                        } else {
                            com.yunke.helper.util.f.a("操作频繁，请稍后再试。");
                            com.yunke.util.j.c("wxz", "--------binding.tvSyncFriend.id--操作频繁，请稍后再试。");
                            return;
                        }
                    }
                }
            }
            return;
        } else {
            this.startActivity(new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.wxcontacts.AddressBookImportActivity));
            return;
        }
    }

    public void onCreate(android.os.Bundle p4)
    {
        super.onCreate(p4);
        this.requireActivity().getWindow().addFlags(-2147483648);
        this.requireActivity().getWindow().setStatusBarColor(this.getResources().getColor(2131100721, 0));
        this.requireActivity().getWindow().getDecorView().setSystemUiVisibility(8192);
        return;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        com.yunke.util.LogUtils.a.c("---1111onCreateView");
        this.c = com.yunke.helper.ui.databinding.FragmentAddressBinding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
        androidx.constraintlayout.widget.ConstraintLayout v1_3 = this.E().getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "binding.root");
        return v1_3;
    }

    public void onDestroy()
    {
        com.yunke.util.LogUtils.a.c("onDestroy");
        com.just.agentweb.WebLifeCycle v0_1 = this.j;
        if (v0_1 != null) {
            com.just.agentweb.WebLifeCycle v0_2 = v0_1.getWebLifeCycle();
            if (v0_2 != null) {
                v0_2.onDestroy();
            }
        }
        super.onDestroy();
        return;
    }

    public void onDestroyView()
    {
        com.yunke.util.LogUtils.a.c("onDestroyView");
        this.I().g().setValue(Integer.valueOf(0));
        super.onDestroyView();
        return;
    }

    public void onPause()
    {
        com.yunke.util.LogUtils.a.c("onPause");
        com.just.agentweb.WebLifeCycle v0_1 = this.j;
        if (v0_1 != null) {
            com.just.agentweb.WebLifeCycle v0_2 = v0_1.getWebLifeCycle();
            if (v0_2 != null) {
                v0_2.onPause();
            }
        }
        super.onPause();
        return;
    }

    public void onResume()
    {
        boolean v0_0 = this.j;
        if (v0_0) {
            boolean v0_2 = v0_0.getWebLifeCycle();
            if (v0_2) {
                v0_2.onResume();
            }
        }
        boolean v0_5 = this.E().include.checkbox;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "binding.include.checkbox");
        v0_5.setChecked(0);
        this.E().tvBtnPermissions.setSelected(v0_5.isChecked());
        super.onResume();
        return;
    }

    public void onViewCreated(android.view.View p3, android.os.Bundle p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        com.yunke.util.LogUtils.a.c("---1111onViewCreated");
        super.onViewCreated(p3, p4);
        if (com.yunke.common.net.PrivateDomainAddress.a.a()) {
            androidx.constraintlayout.widget.ConstraintLayout v3_2 = com.yunke.common.utils.b0.b("key_address_first_open", 1);
            boolean v4_2 = com.yunke.common.utils.b0.b("key_address_book_permissions", 1);
            this.N();
            this.J();
            if ((v3_2 == null) && ((v4_2) && (com.yunke.common.utils.b0.n()))) {
                this.E().groupAddress.setVisibility(0);
                this.E().clPermissions.setVisibility(8);
                this.E().clWeb.setVisibility(8);
                this.C(0);
                this.B();
                return;
            } else {
                this.O();
                this.E().groupAddress.setVisibility(8);
                this.E().clPermissions.setVisibility(0);
                this.E().clWeb.setVisibility(0);
                return;
            }
        } else {
            com.yunke.util.j.d("当前私有部署，不可以用通讯录");
            com.yunke.common.util.a.b(this.requireContext(), "功能适配中");
            return;
        }
    }

    public final void setOnItemClickListener(com.chad.library.adapter.base.listener.OnItemClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.m = p2;
        return;
    }
}
