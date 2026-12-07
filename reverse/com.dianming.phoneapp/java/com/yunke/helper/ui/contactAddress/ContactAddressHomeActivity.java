package com.yunke.helper.ui.contactAddress;
public final class ContactAddressHomeActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int g = 8;
    private com.lxj.xpopup.impl.LoadingPopupView a;
    private com.yunke.helper.ui.databinding.ActivityContactAddressHomeBinding b;
    private final kotlin.Lazy c;
    private net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator d;
    private com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity$OnClickActivityListener e;
    private com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity$OnClickActivityListener f;

    static ContactAddressHomeActivity()
    {
        return;
    }

    public ContactAddressHomeActivity()
    {
        this.c = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.contactAddress.viewModel.ContactAddressViewModel), new com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity$special$$inlined$viewModels$default$3(0, this));
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityContactAddressHomeBinding J(com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity p0)
    {
        return p0.b;
    }

    public static final synthetic com.lxj.xpopup.impl.LoadingPopupView K(com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.contactAddress.viewModel.ContactAddressViewModel L(com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity p0)
    {
        return p0.Q();
    }

    public static final synthetic void M(com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity p0)
    {
        p0.S();
        return;
    }

    private final void N()
    {
        long v3 = com.yunke.common.utils.b0.f("key_contact_address_date", 0);
        if (v3 <= 0) {
            this.O();
            return;
        } else {
            if (com.blankj.utilcode.util.p1.J0(v3)) {
                com.yunke.util.LogUtils.a.c("当前是今天，忽略");
                return;
            } else {
                com.yunke.util.LogUtils.a.c("当前不是今天");
                this.O();
                return;
            }
        }
    }

    private final com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity$OnClickActivityListener P()
    {
        com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity$OnClickActivityListener v0_0 = this.b;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        if (v0_0.viewPager.getCurrentItem() != 0) {
            return this.f;
        } else {
            return this.e;
        }
    }

    private final com.yunke.helper.ui.contactAddress.viewModel.ContactAddressViewModel Q()
    {
        return ((com.yunke.helper.ui.contactAddress.viewModel.ContactAddressViewModel) this.c.getValue());
    }

    private final void R(java.util.List p5)
    {
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v0_1 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator(this);
        this.d = v0_1;
        v0_1.setFollowTouch(1);
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v0_2 = this.d;
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v3 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v0_2 = 0;
        }
        v0_2.setAdjustMode(1);
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v0_3 = this.d;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v0_3 = 0;
        }
        v0_3.setSkimOver(1);
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v0_4 = this.d;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v0_4 = 0;
        }
        v0_4.setScrollPivotX(1050253722);
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v0_5 = this.d;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v0_5 = 0;
        }
        v0_5.setAdapter(new com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity$initIndicator$1(p5, this));
        net.lucode.hackware.magicindicator.MagicIndicator v5_1 = this.d;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v5_1 = 0;
        }
        v5_1.o();
        net.lucode.hackware.magicindicator.MagicIndicator v5_2 = this.b;
        if (v5_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_2 = 0;
        }
        net.lucode.hackware.magicindicator.MagicIndicator v5_4 = v5_2.magicIndicator;
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v0_6 = this.d;
        if (v0_6 != null) {
            v3 = v0_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
        }
        v5_4.setNavigator(v3);
        return;
    }

    private final void S()
    {
        com.lxj.xpopup.impl.LoadingPopupView v0_0 = this.b;
        String v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.a(this, "手机通讯录");
        com.lxj.xpopup.impl.LoadingPopupView v0_2 = kotlin.collections.CollectionsKt.arrayListOf(new String[] {"未添加", "已添加"}));
        this.R(v0_2);
        this.T(v0_2);
        this.initLiveData();
        com.lxj.xpopup.impl.LoadingPopupView v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.clAll.setOnClickListener(this);
        com.lxj.xpopup.impl.LoadingPopupView v0_5 = this.b;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.tvRefresh.setOnClickListener(this);
        com.lxj.xpopup.impl.LoadingPopupView v0_7 = this.b;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.tvNext.setOnClickListener(this);
        com.lxj.xpopup.impl.LoadingPopupView v0_9 = this.b;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        com.lxj.xpopup.impl.LoadingPopupView v0_10 = v0_9.tvAllText;
        com.yunke.helper.ui.databinding.ActivityContactAddressHomeBinding v3_1 = this.b;
        if (v3_1 != null) {
            v1_0 = v3_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        String v1_3;
        if (!v1_0.checkbox.isChecked()) {
            v1_3 = "全选";
        } else {
            v1_3 = "取消全选";
        }
        v0_10.setText(v1_3);
        this.a = new com.lxj.xpopup.XPopup$Builder(this).N(Boolean.FALSE).B("正在加载中");
        this.N();
        return;
    }

    private final void T(java.util.List p5)
    {
        com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity$initViewPager$2 v0_0 = this.b;
        com.yunke.helper.ui.databinding.ActivityContactAddressHomeBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.viewPager.setAdapter(new com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity$initViewPager$1(this, p5));
        androidx.viewpager2.widget.ViewPager2 v5_1 = this.b;
        if (v5_1 != null) {
            v1 = v5_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.viewPager.registerOnPageChangeCallback(new com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity$initViewPager$2(this));
        return;
    }

    private final void initLiveData()
    {
        this.Q().f().observe(this, new com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity$initLiveData$1(this)));
        return;
    }

    public final void O()
    {
        int v0_0 = this.a;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
        v0_0.P();
        kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.GlobalScope.INSTANCE, 0, 0, new com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity$getContactData$1(this, 0), 3, 0);
        return;
    }

    public final void U(com.yunke.helper.ui.contactAddress.fragment.ContactAddressAddedFragment p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "wallpaperFragment");
        this.f = p2;
        return;
    }

    public final void V(com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "wallpaperFragment");
        this.e = p2;
        return;
    }

    protected void initView()
    {
        com.hjq.permissions.g0.a0(this).q(new String[] {"android.permission.READ_CONTACTS"})).s(new com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity$initView$1(this));
        return;
    }

    public void onClick(android.view.View p7)
    {
        boolean v7_4;
        int v0_0 = this.P();
        com.yunke.helper.ui.databinding.ActivityContactAddressHomeBinding v1_0 = 0;
        if (!p7) {
            v7_4 = 0;
        } else {
            v7_4 = Integer.valueOf(p7.getId());
        }
        String v2_0 = this.b;
        if (v2_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_0 = 0;
        }
        String v2_2 = v2_0.clAll.getId();
        if ((!v7_4) || (v7_4.intValue() != v2_2)) {
            String v2_11 = this.b;
            if (v2_11 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_11 = 0;
            }
            String v2_13 = v2_11.tvRefresh.getId();
            if ((!v7_4) || (v7_4.intValue() != v2_13)) {
                String v2_14 = this.b;
                if (v2_14 != null) {
                    v1_0 = v2_14;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                com.yunke.helper.ui.databinding.ActivityContactAddressHomeBinding v1_2 = v1_0.tvNext.getId();
                if ((v7_4) && ((v7_4.intValue() == v1_2) && (v0_0 != 0))) {
                    v0_0.b();
                }
            } else {
                boolean v7_10 = this.b;
                if (!v7_10) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v7_10 = 0;
                }
                if (v7_10.viewPager.getCurrentItem() != 0) {
                    com.yunke.helper.ui.contactAddress.viewModel.ContactAddressViewModel.h(this.Q(), 0, 1, 0);
                    return;
                } else {
                    this.O();
                    return;
                }
            }
        } else {
            boolean v7_1 = this.b;
            if (!v7_1) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v7_1 = 0;
            }
            boolean v7_2 = v7_1.checkbox;
            String v2_3 = this.b;
            if (v2_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_3 = 0;
            }
            v7_2.setChecked((v2_3.checkbox.isChecked() ^ 1));
            boolean v7_3 = this.b;
            if (!v7_3) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v7_3 = 0;
            }
            boolean v7_5 = v7_3.tvAllText;
            String v2_7 = this.b;
            if (v2_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_7 = 0;
            }
            String v2_10;
            if (!v2_7.checkbox.isChecked()) {
                v2_10 = "全选";
            } else {
                v2_10 = "取消全选";
            }
            v7_5.setText(v2_10);
            if (v0_0 != 0) {
                boolean v7_6 = this.b;
                if (v7_6) {
                    v1_0 = v7_6;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v0_0.c(v1_0.checkbox.isChecked());
                return;
            }
        }
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityContactAddressHomeBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…tactAddressHomeActivity))");
        this.b = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
