package com.yunke.helper.ui.wxcontacts.frag;
public final class FollowInformationFragment extends com.yunke.helper.ui.base.BaseFragment {
    public static final int i = 8;
    public com.yunke.helper.ui.databinding.AddressBookFollowInformationFragmentBinding b;
    private final kotlin.Lazy c;
    private final kotlin.Lazy d;
    private com.yunke.repository.db.table.WechatFriendInformationModel e;
    private android.webkit.WebView f;
    private final android.os.Handler g;
    private android.view.View$OnClickListener h;

    static FollowInformationFragment()
    {
        return;
    }

    public FollowInformationFragment()
    {
        this.c = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookCustomerDetailsViewModel), new com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment$special$$inlined$activityViewModels$default$2(this));
        com.yunke.helper.ui.wxcontacts.frag.a v0_2 = new com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment$special$$inlined$viewModels$default$1(this);
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.wxcontacts.viewmodel.FollowInformationViewModel), new com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment$special$$inlined$viewModels$default$2(v0_2), new com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment$special$$inlined$viewModels$default$3(v0_2, this));
        this.g = new android.os.Handler();
        this.h = new com.yunke.helper.ui.wxcontacts.frag.a(this);
        return;
    }

    public static synthetic void m(com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment p0, android.view.View p1)
    {
        com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment.y(p0, p1);
        return;
    }

    public static final synthetic com.yunke.repository.db.table.WechatFriendInformationModel n(com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment p0)
    {
        return p0.e;
    }

    public static final synthetic com.yunke.helper.ui.wxcontacts.viewmodel.FollowInformationViewModel o(com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment p0)
    {
        return p0.v();
    }

    public static final synthetic void p(com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment p0, com.yunke.repository.db.table.WechatFriendInformationModel p1)
    {
        p0.e = p1;
        return;
    }

    private final void q()
    {
        this.s().clSalesProgress.setOnClickListener(this.h);
        this.s().clContactResult.setOnClickListener(this.h);
        this.s().clRemark.setOnClickListener(this.h);
        return;
    }

    private final void r()
    {
        this.t().l().observe(this.getViewLifecycleOwner(), new com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment$bindLiveDate$1(this)));
        this.v().a().observe(this.getViewLifecycleOwner(), new com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment$bindLiveDate$2(this)));
        return;
    }

    private final com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookCustomerDetailsViewModel t()
    {
        return ((com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookCustomerDetailsViewModel) this.c.getValue());
    }

    private final com.yunke.helper.ui.wxcontacts.viewmodel.FollowInformationViewModel v()
    {
        return ((com.yunke.helper.ui.wxcontacts.viewmodel.FollowInformationViewModel) this.d.getValue());
    }

    private final void w()
    {
        android.webkit.WebView v0_5 = this.s().web;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "binding.web");
        this.f = v0_5;
        this.s().web.getSettings().setJavaScriptEnabled(1);
        this.s().web.getSettings().setDomStorageEnabled(1);
        this.s().web.addJavascriptInterface(this, "App");
        this.s().web.setWebViewClient(new com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment$initView$1(this));
        this.s().web.setWebChromeClient(new com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment$initView$2());
        return;
    }

    private static final void y(com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment p4, android.view.View p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        com.yunke.helper.ui.wxcontacts.dialog.AddressBookDialogFragment v5_4 = p5.getId();
        int v1_0 = 0;
        if (v5_4 != p4.s().clSalesProgress.getId()) {
            if (v5_4 != p4.s().clContactResult.getId()) {
                if (v5_4 == p4.s().clRemark.getId()) {
                    new com.yunke.helper.ui.wxcontacts.dialog.AddressBookEditDialogFragment().o().r(new com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment$onClickListener$1$3(p4)).show(p4.getChildFragmentManager(), "");
                }
                return;
            } else {
                com.yunke.helper.ui.wxcontacts.dialog.AddressBookDialogFragment v5_7 = new com.yunke.helper.ui.wxcontacts.dialog.AddressBookDialogFragment();
                com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment$onClickListener$1$2 v0_9 = p4.e;
                if (v0_9 != null) {
                    v1_0 = v0_9;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mData");
                }
                v5_7.r(1, v1_0.getContactResultsStr()).u(new com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment$onClickListener$1$2(p4)).show(p4.getChildFragmentManager(), "");
                return;
            }
        } else {
            com.yunke.helper.ui.wxcontacts.dialog.AddressBookDialogFragment v5_11 = new com.yunke.helper.ui.wxcontacts.dialog.AddressBookDialogFragment();
            com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment$onClickListener$1$2 v0_14 = p4.e;
            if (v0_14 != null) {
                v1_0 = v0_14;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mData");
            }
            v5_11.r(0, v1_0.getSalesProgressStr()).u(new com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment$onClickListener$1$1(p4)).show(p4.getChildFragmentManager(), "");
            return;
        }
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        androidx.core.widget.NestedScrollView v1_5 = com.yunke.helper.ui.databinding.AddressBookFollowInformationFragmentBinding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "inflate(LayoutInflater.from(requireActivity()))");
        this.z(v1_5);
        androidx.core.widget.NestedScrollView v1_2 = this.s().getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "binding.root");
        return v1_2;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.w();
        this.r();
        this.q();
        return;
    }

    public final void resize(float p1, float p2)
    {
        return;
    }

    public final com.yunke.helper.ui.databinding.AddressBookFollowInformationFragmentBinding s()
    {
        int v0_0 = this.b;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            return 0;
        } else {
            return v0_0;
        }
    }

    public final android.os.Handler u()
    {
        return this.g;
    }

    public final com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment x()
    {
        com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment v0_1 = new com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment();
        v0_1.setArguments(new android.os.Bundle());
        return v0_1;
    }

    public final void z(com.yunke.helper.ui.databinding.AddressBookFollowInformationFragmentBinding p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.b = p2;
        return;
    }
}
