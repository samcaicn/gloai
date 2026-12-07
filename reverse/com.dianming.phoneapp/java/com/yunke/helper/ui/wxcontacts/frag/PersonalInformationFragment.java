package com.yunke.helper.ui.wxcontacts.frag;
public final class PersonalInformationFragment extends com.yunke.helper.ui.base.BaseFragment implements android.view.View$OnClickListener {
    public static final int e = 8;
    private com.yunke.helper.ui.databinding.AddressBookPersonalInformationFragmentBinding b;
    private com.yunke.repository.db.table.WechatFriendInformationModel c;
    private final kotlin.Lazy d;

    static PersonalInformationFragment()
    {
        return;
    }

    public PersonalInformationFragment()
    {
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookCustomerDetailsViewModel), new com.yunke.helper.ui.wxcontacts.frag.PersonalInformationFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.helper.ui.wxcontacts.frag.PersonalInformationFragment$special$$inlined$activityViewModels$default$2(this));
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.AddressBookPersonalInformationFragmentBinding m(com.yunke.helper.ui.wxcontacts.frag.PersonalInformationFragment p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookCustomerDetailsViewModel n(com.yunke.helper.ui.wxcontacts.frag.PersonalInformationFragment p0)
    {
        return p0.p();
    }

    private final void o()
    {
        this.p().l().observe(this.getViewLifecycleOwner(), new com.yunke.helper.ui.wxcontacts.frag.PersonalInformationFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.wxcontacts.frag.PersonalInformationFragment$bindLiveDate$1(this)));
        this.p().m().observe(this.getViewLifecycleOwner(), new com.yunke.helper.ui.wxcontacts.frag.PersonalInformationFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.wxcontacts.frag.PersonalInformationFragment$bindLiveDate$2(this)));
        this.p().d().observe(this.getViewLifecycleOwner(), new com.yunke.helper.ui.wxcontacts.frag.PersonalInformationFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.wxcontacts.frag.PersonalInformationFragment$bindLiveDate$3(this)));
        android.widget.TextView v0_6 = this.b;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.tvGroupName.setText(this.p().j());
        return;
    }

    private final com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookCustomerDetailsViewModel p()
    {
        return ((com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookCustomerDetailsViewModel) this.d.getValue());
    }

    public void onClick(android.view.View p1)
    {
        return;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = com.yunke.helper.ui.databinding.AddressBookPersonalInformationFragmentBinding.inflate(android.view.LayoutInflater.from(this.requireContext()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "inflate(LayoutInflater.from(requireContext()))");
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
        return;
    }

    public final String q(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "phone");
        if (!android.text.TextUtils.isEmpty(p4)) {
            if (p4.length() >= 5) {
                if (p4.length() > 7) {
                    if (p4.length() > 7) {
                        p4 = new kotlin.text.Regex("(\\d{3})\\d{4}(\\d)").replace(p4, "$1****$2");
                    }
                } else {
                    return new kotlin.text.Regex("(\\d{1})\\d{4}(\\d)").replace(p4, "$1****$2");
                }
            }
            return p4;
        } else {
            return "";
        }
    }
}
