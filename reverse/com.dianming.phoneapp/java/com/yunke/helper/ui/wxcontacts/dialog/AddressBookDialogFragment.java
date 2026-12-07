package com.yunke.helper.ui.wxcontacts.dialog;
public final class AddressBookDialogFragment extends androidx.fragment.app.DialogFragment {
    public static final int e = 8;
    private com.yunke.helper.ui.databinding.FragmentAddressBookBottomDialogBinding a;
    private com.yunke.helper.ui.wxcontacts.adapter.AddressBookDialogAdapter b;
    private com.yunke.helper.ui.wxcontacts.dialog.AddressBookDialogFragment$OnSelectListener c;
    private com.chad.library.adapter.base.listener.OnItemClickListener d;

    static AddressBookDialogFragment()
    {
        return;
    }

    public AddressBookDialogFragment()
    {
        this.d = new com.yunke.helper.ui.wxcontacts.dialog.e(this);
        return;
    }

    public static synthetic void m(com.yunke.helper.ui.wxcontacts.dialog.AddressBookDialogFragment p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.wxcontacts.dialog.AddressBookDialogFragment.t(p0, p1, p2, p3);
        return;
    }

    private final int n(java.util.List p6, String p7)
    {
        int v0 = p6.size();
        int v2 = 0;
        while (v2 < v0) {
            if (!(p6.get(v2) instanceof com.yunke.common.net.entity.SalesProgressEntity)) {
                if ((p6.get(v2) instanceof com.yunke.common.net.entity.ContactResultsEntity)) {
                    boolean v3_6 = p6.get(v2);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v3_6, "null cannot be cast to non-null type com.yunke.common.net.entity.ContactResultsEntity");
                    if (kotlin.jvm.internal.Intrinsics.areEqual(p7, ((com.yunke.common.net.entity.ContactResultsEntity) v3_6).getName())) {
                        return v2;
                    }
                }
                v2++;
            } else {
                boolean v3_0 = p6.get(v2);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_0, "null cannot be cast to non-null type com.yunke.common.net.entity.SalesProgressEntity");
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p7, ((com.yunke.common.net.entity.SalesProgressEntity) v3_0).getName())) {
                }
            }
            return v2;
        }
        return 0;
    }

    private final void p()
    {
        int v0_9 = this.requireArguments().getInt("type", 0);
        com.yunke.common.net.entity.ContactResultsEntity v1_0 = this.requireArguments().getString("selected", "");
        java.util.ArrayList v2_1 = new java.util.ArrayList();
        if (v0_9 != 1) {
            int v0_3 = new com.google.gson.Gson().fromJson(com.yunke.common.utils.b0.h("key_address_book_contact_results", ""), com.yunke.common.net.entity.ContactResultsEntity[]);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "Gson().fromJson(\n       …:class.java\n            )");
            int v0_5 = kotlin.collections.ArraysKt.toMutableList(((Object[]) v0_3));
            if ((v1_0 != null) && (!android.text.TextUtils.isEmpty(v1_0))) {
                ((com.yunke.common.net.entity.ContactResultsEntity) v0_5.get(this.n(kotlin.collections.CollectionsKt.toMutableList(v0_5), v1_0))).setFlag(1);
            }
            v2_1.addAll(v0_5);
        } else {
            int v0_8 = new com.google.gson.Gson().fromJson(com.yunke.common.utils.b0.h("key_address_book_sales_progress", ""), com.yunke.common.net.entity.SalesProgressEntity[]);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "Gson().fromJson(\n       …:class.java\n            )");
            int v0_11 = kotlin.collections.ArraysKt.toMutableList(((Object[]) v0_8));
            if ((v1_0 != null) && (!android.text.TextUtils.isEmpty(v1_0))) {
                ((com.yunke.common.net.entity.SalesProgressEntity) v0_11.get(this.n(kotlin.collections.CollectionsKt.toMutableList(v0_11), v1_0))).setFlag(1);
            }
            v2_1.addAll(v0_11);
        }
        int v0_12 = this.b;
        if (v0_12 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_12 = 0;
        }
        v0_12.setNewInstance(v2_1);
        return;
    }

    private final void q()
    {
        androidx.recyclerview.widget.RecyclerView v0_1 = new com.yunke.helper.ui.wxcontacts.adapter.AddressBookDialogAdapter();
        this.b = v0_1;
        v0_1.setOnItemClickListener(this.d);
        androidx.recyclerview.widget.RecyclerView v0_2 = this.b;
        com.yunke.helper.ui.wxcontacts.adapter.AddressBookDialogAdapter v2 = 0;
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
        androidx.recyclerview.widget.RecyclerView v0_5 = new androidx.recyclerview.widget.DividerItemDecoration(this.requireActivity(), 1);
        androidx.recyclerview.widget.LinearLayoutManager v4_3 = androidx.core.content.ContextCompat.getDrawable(this.requireActivity(), 2131232646);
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
        com.yunke.helper.ui.wxcontacts.adapter.AddressBookDialogAdapter v3_1 = this.b;
        if (v3_1 != null) {
            v2 = v3_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_9.setAdapter(v2);
        return;
    }

    public static synthetic com.yunke.helper.ui.wxcontacts.dialog.AddressBookDialogFragment s(com.yunke.helper.ui.wxcontacts.dialog.AddressBookDialogFragment p0, int p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.r(p1, p2);
    }

    private static final void t(com.yunke.helper.ui.wxcontacts.dialog.AddressBookDialogFragment p2, com.chad.library.adapter.base.BaseQuickAdapter p3, android.view.View p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "<anonymous parameter 1>");
        if (p2.c != null) {
            String v3_2 = p2.b;
            if (v3_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v3_2 = 0;
            }
            String v3_4 = v3_2.getData().get(p5);
            if (!(v3_4 instanceof com.yunke.common.net.entity.SalesProgressEntity)) {
                if ((v3_4 instanceof com.yunke.common.net.entity.ContactResultsEntity)) {
                    com.yunke.helper.ui.wxcontacts.dialog.AddressBookDialogFragment$OnSelectListener v4_3 = p2.c;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_3);
                    String v3_5 = ((com.yunke.common.net.entity.ContactResultsEntity) v3_4);
                    String v1_0 = v3_5.getId();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "item.id");
                    String v3_6 = v3_5.getName();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "item.name");
                    v4_3.a(0, v1_0, v3_6);
                }
            } else {
                com.yunke.helper.ui.wxcontacts.dialog.AddressBookDialogFragment$OnSelectListener v4_4 = p2.c;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_4);
                String v3_7 = ((com.yunke.common.net.entity.SalesProgressEntity) v3_4);
                String v1_1 = v3_7.getId();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "item.id");
                String v3_9 = v3_7.getName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_9, "item.name");
                v4_4.a(1, v1_1, v3_9);
            }
            p2.dismiss();
        }
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemClickListener o()
    {
        return this.d;
    }

    public android.app.Dialog onCreateDialog(android.os.Bundle p6)
    {
        android.app.Dialog v6_1 = super.onCreateDialog(p6);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "super.onCreateDialog(savedInstanceState)");
        android.view.Window v0_5 = v6_1.getWindow();
        if (v0_5 != null) {
            v0_5.setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
        }
        android.view.WindowManager$LayoutParams v2_0 = 0;
        v6_1.addContentView(android.view.LayoutInflater.from(this.requireActivity()).inflate(2131559168, 0), new android.view.ViewGroup$LayoutParams(-1, -2));
        android.view.Window v0_4 = v6_1.getWindow();
        if (v0_4 != null) {
            v2_0 = v0_4.getAttributes();
        }
        if (v2_0 != null) {
            v2_0.width = -1;
        }
        if (v2_0 != null) {
            v2_0.height = -2;
        }
        if (v0_4 != null) {
            v0_4.setAttributes(v2_0);
        }
        if (v0_4 != null) {
            v0_4.setGravity(80);
        }
        return v6_1;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = com.yunke.helper.ui.databinding.FragmentAddressBookBottomDialogBinding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "inflate(LayoutInflater.from(requireActivity()))");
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
        this.q();
        this.p();
        return;
    }

    public final com.yunke.helper.ui.wxcontacts.dialog.AddressBookDialogFragment r(int p4, String p5)
    {
        com.yunke.helper.ui.wxcontacts.dialog.AddressBookDialogFragment v0_1 = new com.yunke.helper.ui.wxcontacts.dialog.AddressBookDialogFragment();
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putInt("type", p4);
        v1_1.putString("selected", p5);
        v0_1.setArguments(v1_1);
        return v0_1;
    }

    public final void setOnItemClickListener(com.chad.library.adapter.base.listener.OnItemClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.d = p2;
        return;
    }

    public final com.yunke.helper.ui.wxcontacts.dialog.AddressBookDialogFragment u(com.yunke.helper.ui.wxcontacts.dialog.AddressBookDialogFragment$OnSelectListener p1)
    {
        this.c = p1;
        return this;
    }
}
