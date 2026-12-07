package com.yunke.helper.ui.wxcontacts.dialog;
public final class AddressBookMoveLabelsDialogFragment extends androidx.fragment.app.DialogFragment {
    public static final int e = 8;
    private com.yunke.helper.ui.databinding.FragmentAddressBookMoveDialogBinding a;
    private com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelsDialogAdapter b;
    private com.yunke.helper.ui.wxcontacts.dialog.AddressBookMoveLabelsDialogFragment$OnClickListener c;
    private com.chad.library.adapter.base.listener.OnItemClickListener d;

    static AddressBookMoveLabelsDialogFragment()
    {
        return;
    }

    public AddressBookMoveLabelsDialogFragment()
    {
        this.d = new com.yunke.helper.ui.wxcontacts.dialog.h(this);
        return;
    }

    public static synthetic void m(com.yunke.helper.ui.wxcontacts.dialog.AddressBookMoveLabelsDialogFragment p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.wxcontacts.dialog.AddressBookMoveLabelsDialogFragment.t(p0, p1, p2, p3);
        return;
    }

    public static synthetic void n(com.yunke.helper.ui.wxcontacts.dialog.AddressBookMoveLabelsDialogFragment p0, java.util.ArrayList p1, android.view.View p2)
    {
        com.yunke.helper.ui.wxcontacts.dialog.AddressBookMoveLabelsDialogFragment.q(p0, p1, p2);
        return;
    }

    private final void p()
    {
        android.widget.TextView v0_2 = ((java.util.Collection) new com.google.gson.Gson().fromJson(this.requireArguments().getString("list", ""), new com.yunke.helper.ui.wxcontacts.dialog.AddressBookMoveLabelsDialogFragment$initData$fromJson$1().getType()));
        com.yunke.helper.ui.wxcontacts.dialog.i v2_2 = new StringBuilder();
        v2_2.append("------");
        v2_2.append(v0_2);
        com.yunke.util.LogUtils.a.c(v2_2.toString());
        java.util.ArrayList v1_3 = new java.util.ArrayList();
        android.widget.TextView v0_3 = v0_2.iterator();
        while (v0_3.hasNext()) {
            com.yunke.helper.ui.wxcontacts.dialog.i v2_10 = ((String) v0_3.next());
            com.yunke.helper.ui.wxcontacts.Entity.AddressBookLabelsEntity v3_2 = new com.yunke.helper.ui.wxcontacts.Entity.AddressBookLabelsEntity();
            v3_2.c(v2_10);
            v3_2.d(0);
            v1_3.add(v3_2);
        }
        android.widget.TextView v0_4 = this.b;
        com.yunke.helper.ui.wxcontacts.dialog.i v2_6 = 0;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_4 = 0;
        }
        v0_4.setNewInstance(v1_3);
        android.widget.TextView v0_6 = this.a;
        if (v0_6 != null) {
            v2_6 = v0_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2_6.tvBtn.setOnClickListener(new com.yunke.helper.ui.wxcontacts.dialog.i(this, v1_3));
        return;
    }

    private static final void q(com.yunke.helper.ui.wxcontacts.dialog.AddressBookMoveLabelsDialogFragment p3, java.util.ArrayList p4, android.view.View p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$list");
        if (p3.c == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mListener");
        }
        java.util.ArrayList v5_4 = new java.util.ArrayList();
        int v4_1 = p4.iterator();
        while (v4_1.hasNext()) {
            String v1_2 = ((com.yunke.helper.ui.wxcontacts.Entity.AddressBookLabelsEntity) v4_1.next());
            if (v1_2.b()) {
                v5_4.add(v1_2.a());
            }
        }
        int v4_2 = p3.c;
        if (v4_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mListener");
            v4_2 = 0;
        }
        v4_2.a(v5_4);
        p3.dismiss();
        return;
    }

    private final void r()
    {
        androidx.recyclerview.widget.RecyclerView v0_1 = new com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelsDialogAdapter();
        this.b = v0_1;
        v0_1.setOnItemClickListener(this.d);
        androidx.recyclerview.widget.RecyclerView v0_2 = this.b;
        com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelsDialogAdapter v2 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_2 = 0;
        }
        v0_2.setAnimationEnable(1);
        androidx.recyclerview.widget.RecyclerView v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_3 = 0;
        }
        v0_3.setAnimationWithDefault(com.chad.library.adapter.base.BaseQuickAdapter$AnimationType.AlphaIn);
        androidx.recyclerview.widget.RecyclerView v0_5 = new androidx.recyclerview.widget.DividerItemDecoration(this.requireContext(), 1);
        androidx.recyclerview.widget.LinearLayoutManager v4_3 = androidx.core.content.ContextCompat.getDrawable(this.requireContext(), 2131232645);
        if (v4_3 != null) {
            v0_5.setDrawable(v4_3);
        }
        androidx.recyclerview.widget.LinearLayoutManager v4_4 = this.a;
        if (v4_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_4 = 0;
        }
        v4_4.rv.addItemDecoration(v0_5);
        androidx.recyclerview.widget.RecyclerView v0_6 = this.a;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.getContext(), 1, 0));
        androidx.recyclerview.widget.RecyclerView v0_8 = this.a;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_9 = v0_8.rv;
        com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelsDialogAdapter v3_1 = this.b;
        if (v3_1 != null) {
            v2 = v3_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_9.setAdapter(v2);
        return;
    }

    private static final void t(com.yunke.helper.ui.wxcontacts.dialog.AddressBookMoveLabelsDialogFragment p1, com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        com.yunke.helper.ui.wxcontacts.Entity.AddressBookLabelsEntity v2_1 = p1.b;
        com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelsDialogAdapter v3_1 = 0;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v2_1 = 0;
        }
        com.yunke.helper.ui.wxcontacts.Entity.AddressBookLabelsEntity v2_3 = ((com.yunke.helper.ui.wxcontacts.Entity.AddressBookLabelsEntity) v2_1.getItem(p4));
        v2_3.d((v2_3.b() ^ 1));
        com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelsDialogAdapter v1_1 = p1.b;
        if (v1_1 != null) {
            v3_1 = v1_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v3_1.notifyDataSetChanged();
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemClickListener o()
    {
        return this.d;
    }

    public android.app.Dialog onCreateDialog(android.os.Bundle p7)
    {
        android.app.Dialog v7_1 = super.onCreateDialog(p7);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "super.onCreateDialog(savedInstanceState)");
        android.view.Window v0_5 = v7_1.getWindow();
        if (v0_5 != null) {
            v0_5.setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
        }
        android.view.WindowManager$LayoutParams v2_0 = 0;
        v7_1.addContentView(android.view.LayoutInflater.from(this.requireActivity()).inflate(2131559170, 0), new android.view.ViewGroup$LayoutParams(-1, com.yunke.helper.ui.DpUtil.a(this.getContext(), 600)));
        android.view.Window v0_4 = v7_1.getWindow();
        if (v0_4 != null) {
            v2_0 = v0_4.getAttributes();
        }
        if (v2_0 != null) {
            v2_0.width = -1;
        }
        if (v2_0 != null) {
            v2_0.height = com.yunke.helper.ui.DpUtil.a(this.getContext(), 600);
        }
        if (v0_4 != null) {
            v0_4.setAttributes(v2_0);
        }
        if (v0_4 != null) {
            v0_4.setGravity(80);
        }
        return v7_1;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = com.yunke.helper.ui.databinding.FragmentAddressBookMoveDialogBinding.inflate(android.view.LayoutInflater.from(this.requireContext()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "inflate(LayoutInflater.from(requireContext()))");
        this.a = v1_2;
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
        this.r();
        this.p();
        return;
    }

    public final com.yunke.helper.ui.wxcontacts.dialog.AddressBookMoveLabelsDialogFragment s(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "list");
        com.yunke.helper.ui.wxcontacts.dialog.AddressBookMoveLabelsDialogFragment v1_1 = new com.yunke.helper.ui.wxcontacts.dialog.AddressBookMoveLabelsDialogFragment();
        android.os.Bundle v2_1 = new android.os.Bundle();
        v2_1.putString("list", p4);
        v1_1.setArguments(v2_1);
        return v1_1;
    }

    public final void setOnItemClickListener(com.chad.library.adapter.base.listener.OnItemClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.d = p2;
        return;
    }

    public final com.yunke.helper.ui.wxcontacts.dialog.AddressBookMoveLabelsDialogFragment u(com.yunke.helper.ui.wxcontacts.dialog.AddressBookMoveLabelsDialogFragment$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "clickListener");
        this.c = p2;
        return this;
    }
}
