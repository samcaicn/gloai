package com.yunke.helper.ui.wxcontacts.frag;
public final class CustomerLabelFragment extends com.yunke.helper.ui.base.BaseFragment implements android.view.View$OnClickListener {
    public static final int g = 8;
    private com.yunke.helper.ui.databinding.AddressBookCustomerLabelFragmentBinding b;
    private final kotlin.Lazy c;
    private final kotlin.Lazy d;
    private com.zhy.view.flowlayout.b e;
    private com.zhy.view.flowlayout.b f;

    static CustomerLabelFragment()
    {
        return;
    }

    public CustomerLabelFragment()
    {
        this.c = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookCustomerDetailsViewModel), new com.yunke.helper.ui.wxcontacts.frag.CustomerLabelFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.helper.ui.wxcontacts.frag.CustomerLabelFragment$special$$inlined$activityViewModels$default$2(this));
        kotlin.Lazy v0_2 = new com.yunke.helper.ui.wxcontacts.frag.CustomerLabelFragment$special$$inlined$viewModels$default$1(this);
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.wxcontacts.viewmodel.CustomerLabelViewModel), new com.yunke.helper.ui.wxcontacts.frag.CustomerLabelFragment$special$$inlined$viewModels$default$2(v0_2), new com.yunke.helper.ui.wxcontacts.frag.CustomerLabelFragment$special$$inlined$viewModels$default$3(v0_2, this));
        return;
    }

    public static final synthetic void m(com.yunke.helper.ui.wxcontacts.frag.CustomerLabelFragment p0, java.util.List p1)
    {
        p0.r(p1);
        return;
    }

    public static final synthetic void n(com.yunke.helper.ui.wxcontacts.frag.CustomerLabelFragment p0, java.util.List p1)
    {
        p0.s(p1);
        return;
    }

    private final void o()
    {
        this.q().l().observe(this.getViewLifecycleOwner(), new com.yunke.helper.ui.wxcontacts.frag.CustomerLabelFragment$bindLiveData$1(this));
        this.q().k().observe(this.getViewLifecycleOwner(), new com.yunke.helper.ui.wxcontacts.frag.CustomerLabelFragment$bindLiveData$2(this));
        return;
    }

    private final com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookCustomerDetailsViewModel q()
    {
        return ((com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookCustomerDetailsViewModel) this.c.getValue());
    }

    private final void r(java.util.List p5)
    {
        com.yunke.helper.ui.databinding.AddressBookCustomerLabelFragmentBinding v1 = 0;
        if (p5.isEmpty()) {
            com.zhy.view.flowlayout.TagFlowLayout v5_3 = this.b;
            if (v5_3 != null) {
                v1 = v5_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1.clHelperLabel.setVisibility(8);
            return;
        } else {
            com.zhy.view.flowlayout.b v0_2 = this.b;
            if (v0_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_2 = 0;
            }
            v0_2.clHelperLabel.setVisibility(0);
            this.f = new com.yunke.helper.ui.wxcontacts.frag.CustomerLabelFragment$initCustomerLabel$1(p5, this);
            com.zhy.view.flowlayout.TagFlowLayout v5_1 = this.b;
            if (v5_1 != null) {
                v1 = v5_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1.helperLable.setAdapter(this.f);
            return;
        }
    }

    private final void s(java.util.List p5)
    {
        com.yunke.helper.ui.databinding.AddressBookCustomerLabelFragmentBinding v1 = 0;
        if (p5.isEmpty()) {
            com.zhy.view.flowlayout.TagFlowLayout v5_3 = this.b;
            if (v5_3 != null) {
                v1 = v5_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1.clWechatLabel.setVisibility(8);
            return;
        } else {
            com.zhy.view.flowlayout.b v0_2 = this.b;
            if (v0_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_2 = 0;
            }
            v0_2.clWechatLabel.setVisibility(0);
            this.e = new com.yunke.helper.ui.wxcontacts.frag.CustomerLabelFragment$initWechatLabel$1(p5, this);
            com.zhy.view.flowlayout.TagFlowLayout v5_1 = this.b;
            if (v5_1 != null) {
                v1 = v5_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1.wechatLable.setAdapter(this.e);
            return;
        }
    }

    public void onClick(android.view.View p8)
    {
        androidx.fragment.app.FragmentActivity v8_1;
        android.content.Intent v0_0 = 0;
        if (p8 == null) {
            v8_1 = 0;
        } else {
            v8_1 = Integer.valueOf(p8.getId());
        }
        String v1_0 = this.b;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        String v1_2 = v1_0.clHelperEdit.getId();
        if ((v8_1 == null) || (v8_1.intValue() != v1_2)) {
            String v1_6 = this.b;
            if (v1_6 != null) {
                v0_0 = v1_6;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            android.content.Intent v0_4 = v0_0.clWechatEdit.getId();
            if ((v8_1 != null) && (v8_1.intValue() == v0_4)) {
                androidx.fragment.app.FragmentActivity v8_8 = this.q().f();
                android.content.Intent v0_6 = new android.content.Intent();
                v0_6.putExtra("title", "微信标签");
                v0_6.putExtra("friendWxid", v8_8);
                v0_6.setClass(this.requireActivity(), com.yunke.helper.ui.wxcontacts.AddressBookCustomerLabelsModifyActivity);
                this.startActivity(v0_6);
            }
            return;
        } else {
            androidx.fragment.app.FragmentActivity v8_3 = this.q().f();
            android.content.Intent v0_2 = new android.content.Intent();
            String v1_3 = com.blankj.utilcode.util.h.l();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append(v1_3);
            v2_1.append("标签");
            v0_2.putExtra("title", v2_1.toString());
            v0_2.putExtra("friendWxid", v8_3);
            v0_2.setClass(this.requireActivity(), com.yunke.helper.ui.wxcontacts.AddressBookCustomerLabelsModifyActivity);
            this.startActivity(v0_2);
            return;
        }
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = com.yunke.helper.ui.databinding.AddressBookCustomerLabelFragmentBinding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "inflate(LayoutInflater.from(requireActivity()))");
        this.b = v1_2;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v1_3 = v1_2.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "binding.root");
        return v1_3;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.o();
        android.widget.TextView v2_6 = this.b;
        String v3_1 = 0;
        if (v2_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_6 = 0;
        }
        v2_6.clHelperEdit.setOnClickListener(this);
        android.widget.TextView v2_2 = this.b;
        if (v2_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_2 = 0;
        }
        v2_2.clWechatEdit.setOnClickListener(this);
        android.widget.TextView v2_4 = this.b;
        if (v2_4 != null) {
            v3_1 = v2_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        android.widget.TextView v2_5 = v3_1.tvHelperLabelTitle;
        String v3_2 = com.blankj.utilcode.util.h.l();
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append(v3_2);
        v0_2.append("客户标签");
        v2_5.setText(v0_2.toString());
        return;
    }

    public final com.yunke.helper.ui.wxcontacts.viewmodel.CustomerLabelViewModel p()
    {
        return ((com.yunke.helper.ui.wxcontacts.viewmodel.CustomerLabelViewModel) this.d.getValue());
    }
}
