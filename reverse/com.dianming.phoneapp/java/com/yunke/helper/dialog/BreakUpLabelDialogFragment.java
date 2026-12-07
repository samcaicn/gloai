package com.yunke.helper.dialog;
public final class BreakUpLabelDialogFragment extends androidx.fragment.app.DialogFragment implements android.view.View$OnClickListener, com.chad.library.adapter.base.listener.OnItemClickListener {
    public static final int e = 8;
    private com.yunke.helper.ui.databinding.DialogBreakUpLabelBinding a;
    private com.yunke.helper.dialog.adapter.BreakUpLabelAdapter b;
    private com.yunke.helper.dialog.BreakUpLabelDialogFragment$OnSelectedListener c;
    private java.util.ArrayList d;

    static BreakUpLabelDialogFragment()
    {
        return;
    }

    public BreakUpLabelDialogFragment()
    {
        return;
    }

    public static final synthetic void m(com.yunke.helper.dialog.BreakUpLabelDialogFragment p0)
    {
        p0.o();
        return;
    }

    public static final synthetic void n(com.yunke.helper.dialog.BreakUpLabelDialogFragment p0, String p1)
    {
        p0.s(p1);
        return;
    }

    private final void o()
    {
        com.yunke.helper.dialog.adapter.BreakUpLabelAdapter v0_0 = this.a;
        java.util.ArrayList v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.ivLableSearchCancel.setVisibility(4);
        com.yunke.helper.dialog.adapter.BreakUpLabelAdapter v0_1 = new androidx.transition.AutoTransition();
        v0_1.setDuration(200);
        v0_1.setOrdering(1);
        com.yunke.helper.ui.databinding.DialogBreakUpLabelBinding v3_2 = this.a;
        if (v3_2 != null) {
            v1_0 = v3_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        androidx.transition.TransitionManager.beginDelayedTransition(v1_0.getRoot(), v0_1);
        com.yunke.helper.dialog.adapter.BreakUpLabelAdapter v0_2 = this.b;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
        v0_2.setNewInstance(this.d);
        com.yunke.helper.dialog.adapter.BreakUpLabelAdapter v0_3 = this.b;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3);
        v0_3.notifyDataSetChanged();
        return;
    }

    private final void p()
    {
        androidx.recyclerview.widget.RecyclerView v0_1 = new com.yunke.helper.dialog.adapter.BreakUpLabelAdapter();
        this.b = v0_1;
        v0_1.setOnItemClickListener(this);
        androidx.recyclerview.widget.RecyclerView v0_5 = this.a;
        com.yunke.helper.dialog.adapter.BreakUpLabelAdapter v1_0 = 0;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.getContext(), 1, 0));
        androidx.recyclerview.widget.RecyclerView v0_3 = this.a;
        if (v0_3 != null) {
            v1_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.rv.setAdapter(this.b);
        return;
    }

    private final void s(String p9)
    {
        java.util.ArrayList v0_0 = this.a;
        com.yunke.helper.ui.databinding.DialogBreakUpLabelBinding v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.ivLableSearchCancel.setVisibility(0);
        java.util.ArrayList v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.rv.setVisibility(4);
        java.util.ArrayList v0_4 = new androidx.transition.AutoTransition();
        v0_4.setDuration(200);
        v0_4.setOrdering(1);
        java.util.Iterator v4_3 = this.a;
        if (v4_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_3 = 0;
        }
        androidx.transition.TransitionManager.beginDelayedTransition(v4_3.getRoot(), v0_4);
        java.util.ArrayList v0_6 = new java.util.ArrayList();
        java.util.Iterator v4_5 = this.d;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_5);
        java.util.Iterator v4_6 = v4_5.iterator();
        while (v4_6.hasNext()) {
            com.yunke.helper.task.data.LabelEntity v5_2 = ((com.yunke.helper.task.data.LabelEntity) v4_6.next());
            if (!android.text.TextUtils.isEmpty(v5_2.getLabelName())) {
                boolean v6_2 = v5_2.getLabelName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_2, "entity.labelName");
                if (kotlin.text.StringsKt.contains$default(v6_2, p9, 0, 2, 0)) {
                    v0_6.add(v5_2);
                }
            }
        }
        androidx.recyclerview.widget.RecyclerView v9_1 = this.b;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v9_1);
        v9_1.setNewInstance(v0_6);
        androidx.recyclerview.widget.RecyclerView v9_2 = this.b;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v9_2);
        v9_2.notifyDataSetChanged();
        androidx.recyclerview.widget.RecyclerView v9_3 = this.a;
        if (v9_3 != null) {
            v2 = v9_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.rv.setVisibility(0);
        return;
    }

    public void onClick(android.view.View p6)
    {
        com.yunke.helper.dialog.BreakUpLabelDialogFragment$OnSelectedListener v6_1;
        String v0_0 = 0;
        if (p6 == null) {
            v6_1 = 0;
        } else {
            v6_1 = Integer.valueOf(p6.getId());
        }
        String v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        String v1_2 = v1_0.cancel.getId();
        if ((v6_1 == null) || (v6_1.intValue() != v1_2)) {
            String v1_3 = this.a;
            if (v1_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_3 = 0;
            }
            String v1_5 = v1_3.btn.getId();
            if ((v6_1 == null) || (v6_1.intValue() != v1_5)) {
                String v1_6 = this.a;
                if (v1_6 != null) {
                    v0_0 = v1_6;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                String v0_2 = v0_0.ok.getId();
                if ((v6_1 != null) && (v6_1.intValue() == v0_2)) {
                    com.yunke.helper.dialog.BreakUpLabelDialogFragment$OnSelectedListener v6_5 = this.b;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v6_5);
                    com.yunke.helper.dialog.BreakUpLabelDialogFragment$OnSelectedListener v6_7 = v6_5.getData().iterator();
                    String v0_3 = "";
                    String v1_7 = "";
                    while (v6_7.hasNext()) {
                        com.yunke.helper.task.data.LabelEntity v2_2 = ((com.yunke.helper.task.data.LabelEntity) v6_7.next());
                        boolean v3_2 = v2_2.getFlag();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "datum.flag");
                        if (v3_2.booleanValue()) {
                            v1_7 = v2_2.getLabelName();
                        }
                    }
                    com.yunke.helper.dialog.BreakUpLabelDialogFragment$OnSelectedListener v6_8 = this.c;
                    if (v6_8 != null) {
                        if (v1_7 != null) {
                            v0_3 = v1_7;
                        }
                        v6_8.a(v0_3);
                    }
                    this.dismiss();
                }
                return;
            } else {
                com.yunke.helper.dialog.BreakUpLabelDialogFragment$OnSelectedListener v6_2 = this.c;
                if (v6_2 != null) {
                    v6_2.b();
                }
                this.dismiss();
                return;
            }
        } else {
            this.dismiss();
            return;
        }
    }

    public android.app.Dialog onCreateDialog(android.os.Bundle p5)
    {
        android.app.Dialog v5_1 = super.onCreateDialog(p5);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "super.onCreateDialog(savedInstanceState)");
        android.view.Window v0_5 = v5_1.getWindow();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_5);
        v0_5.setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
        v5_1.addContentView(android.view.LayoutInflater.from(this.getActivity()).inflate(2131559091, 0, 0), new android.view.ViewGroup$LayoutParams(-1, -2));
        android.view.Window v0_4 = v5_1.getWindow();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_4);
        int v1_3 = v0_4.getAttributes();
        v1_3.width = -1;
        v1_3.height = -2;
        v1_3.height = ((com.yunke.common.utils.e0.b(this.getContext()) * 3) / 4);
        v1_3.dimAmount = 1053609165;
        v0_4.setSoftInputMode(18);
        v0_4.setAttributes(v1_3);
        v0_4.setGravity(80);
        return v5_1;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        android.widget.LinearLayout v1_2 = com.yunke.helper.ui.databinding.DialogBreakUpLabelBinding.inflate(android.view.LayoutInflater.from(this.getContext()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "inflate(LayoutInflater.from(context))");
        this.a = v1_2;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        return v1_2.getRoot();
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p3, android.view.View p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "view");
        com.yunke.helper.dialog.adapter.BreakUpLabelAdapter v3_4 = this.b;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_4);
        com.yunke.helper.dialog.adapter.BreakUpLabelAdapter v3_1 = ((com.yunke.helper.task.data.LabelEntity) v3_4.getData().get(p5));
        java.util.Iterator v4_1 = this.b;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_1);
        java.util.Iterator v4_3 = v4_1.getData().iterator();
        while (v4_3.hasNext()) {
            com.yunke.helper.task.data.LabelEntity v5_3 = ((com.yunke.helper.task.data.LabelEntity) v4_3.next());
            v5_3.setFlag(Boolean.valueOf(kotlin.jvm.internal.Intrinsics.areEqual(v3_1.getLabelName(), v5_3.getLabelName())));
        }
        com.yunke.helper.dialog.adapter.BreakUpLabelAdapter v3_3 = this.b;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_3);
        v3_3.notifyDataSetChanged();
        return;
    }

    public void onViewCreated(android.view.View p7, android.os.Bundle p8)
    {
        android.widget.EditText v7_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "view");
        super.onViewCreated(p7, p8);
        android.widget.EditText v7_2 = this.getArguments();
        com.yunke.helper.dialog.BreakUpLabelDialogFragment$onViewCreated$1 v8_1 = 0;
        if (v7_2 == null) {
            v7_1 = 0;
        } else {
            v7_1 = v7_2.getString("name");
        }
        java.util.Iterator v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.btn.setOnClickListener(this);
        java.util.Iterator v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.cancel.setOnClickListener(this);
        java.util.Iterator v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.ok.setOnClickListener(this);
        this.p();
        this.d = new java.util.ArrayList();
        java.util.Iterator v0_10 = com.yunke.common.utils.b0.h("key_wechat_only_labels", "");
        if (!android.text.TextUtils.isEmpty(v0_10)) {
            java.util.Iterator v0_12 = ((java.util.List) new com.google.gson.Gson().fromJson(v0_10, new com.yunke.helper.dialog.BreakUpLabelDialogFragment$onViewCreated$list$1().getType()));
            if ((v0_12 != null) && (!v0_12.isEmpty())) {
                java.util.Iterator v0_13 = v0_12.iterator();
                while (v0_13.hasNext()) {
                    com.yunke.helper.task.data.LabelEntity v2_7 = ((com.yunke.helper.task.data.LabelEntity) v0_13.next());
                    v2_7.setFlag(Boolean.valueOf(kotlin.text.StringsKt.equals$default(v7_1, v2_7.getLabelName(), 0, 2, 0)));
                    java.util.ArrayList v3_6 = this.d;
                    if (v3_6 != null) {
                        v3_6.add(v2_7);
                    }
                }
            }
        }
        android.widget.EditText v7_3 = this.b;
        if (v7_3 != null) {
            v7_3.setNewInstance(this.d);
        }
        android.widget.EditText v7_4 = this.a;
        if (v7_4 != null) {
            v8_1 = v7_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v8_1.etSearch.addTextChangedListener(new com.yunke.helper.dialog.BreakUpLabelDialogFragment$onViewCreated$1(this));
        return;
    }

    public final com.yunke.helper.dialog.BreakUpLabelDialogFragment q(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putString("name", p3);
        com.yunke.helper.dialog.BreakUpLabelDialogFragment v3_2 = new com.yunke.helper.dialog.BreakUpLabelDialogFragment();
        v3_2.setArguments(v1_1);
        return v3_2;
    }

    public final com.yunke.helper.dialog.BreakUpLabelDialogFragment r(com.yunke.helper.dialog.BreakUpLabelDialogFragment$OnSelectedListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.c = p2;
        return this;
    }
}
