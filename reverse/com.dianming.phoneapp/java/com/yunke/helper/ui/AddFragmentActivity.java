package com.yunke.helper.ui;
public final class AddFragmentActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int b = 8;
    private com.yunke.helper.ui.databinding.ActivityFragemntAddBinding a;

    static AddFragmentActivity()
    {
        return;
    }

    public AddFragmentActivity()
    {
        return;
    }

    protected void initView()
    {
        androidx.fragment.app.FragmentTransaction v0_6 = this.getIntent().getStringExtra("title");
        androidx.fragment.app.FragmentTransaction v1_0 = this.getIntent().getStringExtra("fragment");
        if (v1_0 == null) {
            v1_0 = "";
        }
        int v2_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityFragemntAddBinding v3 = 0;
        if (v2_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_0 = 0;
        }
        int v5_1;
        if (!android.text.TextUtils.isEmpty(v0_6)) {
            v5_1 = 0;
        } else {
            v5_1 = 8;
        }
        v2_0.titleBar.setVisibility(v5_1);
        int v2_2 = this.a;
        if (v2_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_2 = 0;
        }
        androidx.fragment.app.FragmentTransaction v0_8;
        v2_2.titleBar.a(this, String.valueOf(v0_6));
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_0, "address")) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_0, "browsing")) {
                v0_8 = new com.yunke.helper.ui.home.frag.HomeAddressFragment();
            } else {
                v0_8 = new com.yunke.helper.ui.home.frag.BrowseMsgFragment();
            }
        } else {
            v0_8 = new com.yunke.helper.ui.home.frag.HomeAddressFragment();
        }
        androidx.fragment.app.FragmentTransaction v1_3 = this.getSupportFragmentManager().beginTransaction();
        int v2_4 = this.a;
        if (v2_4 != 0) {
            v3 = v2_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_3.replace(v3.fragment.getId(), v0_8).commitAllowingStateLoss();
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityFragemntAddBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…his@AddFragmentActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
