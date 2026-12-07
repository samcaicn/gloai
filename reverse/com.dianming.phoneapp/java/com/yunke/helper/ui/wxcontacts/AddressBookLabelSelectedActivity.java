package com.yunke.helper.ui.wxcontacts;
public final class AddressBookLabelSelectedActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener, com.yunke.view.TitlebarUI$a {
    public static final int e = 8;
    private com.yunke.helper.ui.databinding.ActivityAddressBookLabelSelectedBinding a;
    private com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter b;
    private final kotlin.Lazy c;
    private boolean d;

    static AddressBookLabelSelectedActivity()
    {
        return;
    }

    public AddressBookLabelSelectedActivity()
    {
        this.c = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookLabelViewModel), new com.yunke.helper.ui.wxcontacts.AddressBookLabelSelectedActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.wxcontacts.AddressBookLabelSelectedActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.wxcontacts.AddressBookLabelSelectedActivity$special$$inlined$viewModels$default$3(0, this));
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityAddressBookLabelSelectedBinding J(com.yunke.helper.ui.wxcontacts.AddressBookLabelSelectedActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter K(com.yunke.helper.ui.wxcontacts.AddressBookLabelSelectedActivity p0)
    {
        return p0.b;
    }

    public static final synthetic void L(com.yunke.helper.ui.wxcontacts.AddressBookLabelSelectedActivity p0, com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter p1)
    {
        p0.b = p1;
        return;
    }

    private final void M()
    {
        this.N().b();
        this.N().c().observe(this, new com.yunke.helper.ui.wxcontacts.AddressBookLabelSelectedActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.wxcontacts.AddressBookLabelSelectedActivity$bindLiveData$1(this)));
        return;
    }

    private final com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookLabelViewModel N()
    {
        return ((com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookLabelViewModel) this.c.getValue());
    }

    protected void initView()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityAddressBookLabelSelectedBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.a(this, "标签列表");
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.titleBar.setTitleClickListener(this);
        this.M();
        androidx.constraintlayout.widget.ConstraintLayout v0_3 = this.a;
        if (v0_3 != null) {
            v1 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.clSelect.setOnClickListener(this);
        return;
    }

    public void onBackPressed()
    {
        this.setResult(-1);
        super.onBackPressed();
        return;
    }

    public void onClick(android.view.View p4)
    {
        com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookLabelViewModel v4_3;
        boolean v0_0 = 0;
        if (p4 == null) {
            v4_3 = 0;
        } else {
            v4_3 = Integer.valueOf(p4.getId());
        }
        String v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        String v1_2 = v1_0.clSelect.getId();
        if ((v4_3 != null) && (v4_3.intValue() == v1_2)) {
            this.d = (this.d ^ 1);
            com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookLabelViewModel v4_5 = this.a;
            if (v4_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_5 = 0;
            }
            String v1_4;
            if (!this.d) {
                v1_4 = "编辑";
            } else {
                v1_4 = "完成";
            }
            v4_5.tvSelectText.setText(v1_4);
            if (!this.d) {
                com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookLabelViewModel v4_8 = this.b;
                if (v4_8 != null) {
                    v0_0 = v4_8.r();
                }
                if ((v0_0) && (v0_0.size() > 0)) {
                    this.N().e(v0_0);
                }
            }
            com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookLabelViewModel v4_12 = this.b;
            if (v4_12 != null) {
                v4_12.u(this.d);
            }
        }
        return;
    }

    public void onTitleLeftClick(android.view.View p1)
    {
        this.setResult(-1);
        this.finish();
        return;
    }

    public void onTitleRightClick(android.view.View p1)
    {
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityAddressBookLabelSelectedBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.from(this))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
