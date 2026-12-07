package com.yunke.home.ui.interactionbank.detail.keyword;
public final class TiktokChooseLabelDialogFragment extends com.lxj.xpopup.core.BottomPopupView implements com.yunke.home.ui.interactionbank.detail.keyword.d {
    public final int A;
    public androidx.recyclerview.widget.RecyclerView B;
    public java.util.List C;
    public String D;
    public com.yunke.home.ui.interactionbank.detail.keyword.f E;
    public final String F;
    public com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter w;
    public androidx.recyclerview.widget.ItemTouchHelper x;
    public boolean y;
    public boolean z;

    public TiktokChooseLabelDialogFragment(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.y = 1;
        super.A = 360;
        super.C = new java.util.ArrayList();
        super.D = "";
        super.F = "dialog";
        return;
    }

    public static synthetic boolean N(android.widget.EditText p0, com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment p1, int p2, android.view.View p3, android.widget.TextView p4, int p5, android.view.KeyEvent p6)
    {
        return com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment.o0(p0, p1, p2, p3, p4, p5, p6);
    }

    public static synthetic void O(com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment p0, com.chad.library.adapter4.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment.j0(p0, p1, p2, p3);
        return;
    }

    public static synthetic void P(com.chad.library.adapter4.BaseQuickAdapter p0, android.view.View p1, int p2)
    {
        com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment.k0(p0, p1, p2);
        return;
    }

    public static synthetic void Q(com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment p0, com.chad.library.adapter4.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment.i0(p0, p1, p2, p3);
        return;
    }

    public static synthetic void R(com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment p0, com.chad.library.adapter4.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment.l0(p0, p1, p2, p3);
        return;
    }

    public static synthetic void S(com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment p0, com.chad.library.adapter4.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment.g0(p0, p1, p2, p3);
        return;
    }

    public static synthetic void T(com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment p0, com.chad.library.adapter4.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment.n0(p0, p1, p2, p3);
        return;
    }

    public static synthetic void U(com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment.a0(p0, p1);
        return;
    }

    public static synthetic void V(com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment p0, com.chad.library.adapter4.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment.h0(p0, p1, p2, p3);
        return;
    }

    public static synthetic void W(com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment p0, com.chad.library.adapter4.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment.m0(p0, p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter X(com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment p0)
    {
        return p0.w;
    }

    public static final void a0(com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.e0();
        p0.p();
        return;
    }

    public static final void g0(com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment p5, com.chad.library.adapter4.BaseQuickAdapter p6, android.view.View p7, int p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "view");
        StringBuilder v8_1 = "完成";
        if (kotlin.jvm.internal.Intrinsics.areEqual(((android.widget.TextView) p7).getText().toString(), "完成")) {
            v8_1 = "删除";
        }
        String v6_3 = kotlin.jvm.internal.Intrinsics.areEqual(v8_1, "删除");
        p5.y = v6_3;
        com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter v2 = 0;
        if (v6_3 == null) {
            String v6_4 = p5.w;
            if (v6_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v6_4 = 0;
            }
            int v3_0 = p5.E;
            if (v3_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("addView");
                v3_0 = 0;
            }
            v6_4.remove(v3_0);
        } else {
            String v6_5 = p5.w;
            if (v6_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v6_5 = 0;
            }
            int v4_0 = p5.w;
            if (v4_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v4_0 = 0;
            }
            int v3_2 = a3.j.a.a(v4_0.getItems());
            int v4_2 = p5.E;
            if (v4_2 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("addView");
                v4_2 = 0;
            }
            v6_5.add(v3_2, v4_2);
        }
        ((android.widget.TextView) p7).setText(v8_1);
        String v6_7 = p5.w;
        if (v6_7 != null) {
            v2 = v6_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v2.x(p5.y);
        if (!p5.y) {
            String v6_10 = p5.F;
            String v7_2 = p5.z;
            StringBuilder v8_4 = new StringBuilder();
            v8_4.append("--isModify--");
            v8_4.append(v7_2);
            android.util.Log.e(v6_10, v8_4.toString());
            if (!p5.z) {
                android.util.Log.e(p5.F, "--当前没有修改，无需改动");
            } else {
                p5.e0();
                p5.z = 0;
                return;
            }
        }
        return;
    }

    private final java.util.List getList()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        v0_1.add(new com.yunke.home.ui.interactionbank.detail.keyword.f(1, this.Y("已选关键词")));
        java.util.Iterator v1_0 = new com.yunke.home.ui.interactionbank.detail.keyword.f(3, this.Y("添加View¥¥##"));
        this.E = v1_0;
        if (this.y) {
            v0_1.add(v1_0);
        }
        java.util.Iterator v1_1 = this.C;
        if ((v1_1 != null) && (!v1_1.isEmpty())) {
            java.util.Iterator v1_5 = this.C.iterator();
            while (v1_5.hasNext()) {
                v0_1.add(new com.yunke.home.ui.interactionbank.detail.keyword.f(3, ((com.yunke.home.model.info.TokerTiktokLabelModel) v1_5.next())));
            }
        }
        v0_1.add(new com.yunke.home.ui.interactionbank.detail.keyword.f(2, this.Y("所有关键词")));
        return v0_1;
    }

    public static final void h0(com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment p7, com.chad.library.adapter4.BaseQuickAdapter p8, android.view.View p9, int p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "view");
        android.widget.EditText v8_2 = ((android.widget.EditText) androidx.core.view.ViewGroupKt.get(p8.getRecyclerView(), p10).findViewById(com.yunke.home.R$id.edit));
        com.yunke.home.model.info.TokerTiktokLabelModel v0_3 = v8_2.getText().toString();
        if (!android.text.TextUtils.isEmpty(v0_3)) {
            com.yunke.home.model.info.TokerTiktokLabelModel v0_5 = p7.Y(v0_3);
            int v1_1 = p7.w;
            if (v1_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v1_1 = 0;
            }
            v1_1.add((p10 + 1), new com.yunke.home.ui.interactionbank.detail.keyword.f(3, v0_5));
            p7.z = 1;
            int v7_1 = p7.w;
            if (v7_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v7_1 = 0;
            }
            v7_1.notifyDataSetChanged();
        }
        int v7_3 = p9.getContext().getSystemService("input_method");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v7_3, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((android.view.inputmethod.InputMethodManager) v7_3).hideSoftInputFromWindow(v8_2.getWindowToken(), 0);
        v8_2.setText(0);
        v8_2.clearFocus();
        return;
    }

    public static final void i0(com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment p4, com.chad.library.adapter4.BaseQuickAdapter p5, android.view.View p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "view");
        if (p4.y) {
            String v5_1 = p4.w;
            Integer v0_1 = 0;
            if (v5_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v5_1 = 0;
            }
            String v5_4;
            String v5_3 = ((com.yunke.home.ui.interactionbank.detail.keyword.f) v5_1.getItem(p7));
            if (v5_3 == null) {
                v5_4 = 0;
            } else {
                v5_4 = v5_3.a();
            }
            int v1_0 = p4.F;
            boolean v2_0 = com.android.sdk.net.core.json.GsonUtils.gson();
            java.util.List v3_0 = p4.w;
            if (v3_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v3_0 = 0;
            }
            android.util.Log.e(v1_0, v2_0.toJson(v3_0.getItems()));
            boolean v2_2 = p4.w;
            if (!v2_2) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v2_2 = 0;
            }
            int v1_2 = a3.j.a.b(v2_2.getItems());
            if ((p4.y) && ((v5_4 == null) || (v5_4.isSort() != 0))) {
                String v5_6 = p4.F;
                String v6_2 = new StringBuilder();
                v6_2.append("otherFirstPosition:");
                v6_2.append(v1_2);
                android.util.Log.e(v5_6, v6_2.toString());
                p4.d0(p7, v1_2);
                return;
            } else {
                String v5_7 = p4.F;
                int v4_1 = p4.w;
                if (v4_1 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_1 = 0;
                }
                int v4_3 = ((com.yunke.home.ui.interactionbank.detail.keyword.f) v4_1.getItem(p7));
                if (v4_3 != 0) {
                    int v4_4 = v4_3.a();
                    if (v4_4 != 0) {
                        v0_1 = Integer.valueOf(v4_4.isSort());
                    }
                }
                int v4_7 = new StringBuilder();
                v4_7.append("-------");
                v4_7.append(v0_1);
                android.util.Log.e(v5_7, v4_7.toString());
                return;
            }
        } else {
            p5.removeAt(p7);
            return;
        }
    }

    public static final void j0(com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment p2, com.chad.library.adapter4.BaseQuickAdapter p3, android.view.View p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "view");
        if (p2.y) {
            int v3_1 = p2.w;
            java.util.List v4_1 = 0;
            if (v3_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v3_1 = 0;
            }
            int v3_3 = ((com.yunke.home.ui.interactionbank.detail.keyword.f) v3_1.getItem(p5));
            if (v3_3 != 0) {
                int v3_4 = v3_3.a();
                if ((v3_4 != 0) && (v3_4.isSort() == 0)) {
                    return;
                }
            }
            com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter v1 = p2.w;
            if (v1 != null) {
                v4_1 = v1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            p2.c0(p5, a3.j.a.b(v4_1.getItems()));
            return;
        } else {
            p3.removeAt(p5);
            return;
        }
    }

    public static final void k0(com.chad.library.adapter4.BaseQuickAdapter p0, android.view.View p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "view");
        return;
    }

    public static final void l0(com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment p1, com.chad.library.adapter4.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        if (!p1.y) {
            p2.removeAt(p4);
        }
        return;
    }

    public static final void m0(com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment p1, com.chad.library.adapter4.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        if (!p1.y) {
            p2.removeAt(p4);
        }
        return;
    }

    public static final void n0(com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment p1, com.chad.library.adapter4.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        android.util.Log.e(p1.F, "-----edit11111-------");
        android.widget.EditText v2_2 = p1.w;
        if (v2_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v2_2 = 0;
        }
        android.widget.EditText v2_6 = ((android.widget.EditText) androidx.core.view.ViewGroupKt.get(v2_2.getRecyclerView(), p4).findViewById(com.yunke.home.R$id.edit));
        v2_6.requestFocus();
        v2_6.setOnEditorActionListener(new com.yunke.home.ui.interactionbank.detail.keyword.p(v2_6, p1, p4, p3));
        return;
    }

    public static final boolean o0(android.widget.EditText p5, com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment p6, int p7, android.view.View p8, android.widget.TextView p9, int p10, android.view.KeyEvent p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "$view");
        if (p10 != 4) {
            return 0;
        } else {
            com.yunke.home.model.info.TokerTiktokLabelModel v9_1 = p5.getText().toString();
            if (!android.text.TextUtils.isEmpty(v9_1)) {
                int v10_2 = p6.F;
                String v2_1 = new StringBuilder();
                v2_1.append("inputContent:");
                v2_1.append(v9_1);
                android.util.Log.e(v10_2, v2_1.toString());
                com.yunke.home.model.info.TokerTiktokLabelModel v9_3 = p6.Y(v9_1);
                int v10_3 = p6.w;
                if (v10_3 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v10_3 = 0;
                }
                v10_3.add((p7 + 1), new com.yunke.home.ui.interactionbank.detail.keyword.f(3, v9_3));
                p6.z = 1;
                int v6_1 = p6.w;
                if (v6_1 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v6_1 = 0;
                }
                v6_1.notifyDataSetChanged();
            }
            int v6_3 = p8.getContext().getSystemService("input_method");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v6_3, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((android.view.inputmethod.InputMethodManager) v6_3).hideSoftInputFromWindow(p5.getWindowToken(), 0);
            p5.setText(0);
            p5.clearFocus();
            return 1;
        }
    }

    public void D()
    {
        super.D();
        ((android.widget.ImageView) this.findViewById(com.yunke.home.R$id.iv_closed)).setOnClickListener(new com.yunke.home.ui.interactionbank.detail.keyword.g(this));
        this.B = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(com.yunke.home.R$id.rv));
        this.Z();
        return;
    }

    public final com.yunke.home.model.info.TokerTiktokLabelModel Y(String p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "name");
        com.yunke.home.model.info.TokerTiktokLabelModel v0_0 = new com.yunke.home.model.info.TokerTiktokLabelModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
        v0_0.setName(p14);
        v0_0.setSort(1);
        return v0_0;
    }

    public final void Z()
    {
        com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter v0_2 = new com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter(this.y);
        this.w = v0_2;
        v0_2.setAnimationEnable(1);
        com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter v0_1 = new androidx.recyclerview.widget.GridLayoutManager(this.getContext(), 3);
        androidx.recyclerview.widget.RecyclerView v1_1 = this.B;
        if (v1_1 != null) {
            v1_1.setLayoutManager(v0_1);
        }
        androidx.recyclerview.widget.RecyclerView v1_2 = this.B;
        com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter v2_0 = 0;
        if (v1_2 != null) {
            int v4_0 = this.w;
            if (v4_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v4_0 = 0;
            }
            v1_2.setAdapter(v4_0);
        }
        v0_1.setSpanSizeLookup(new com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment$initRv$1(this));
        com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter v0_3 = this.B;
        if (v0_3 != null) {
            v0_3.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(13, 0));
        }
        this.x = new androidx.recyclerview.widget.ItemTouchHelper(new com.yunke.home.ui.interactionbank.detail.keyword.ItemDragHelperCallBack(this));
        com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter v0_6 = this.w;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_6 = 0;
        }
        v0_6.setOnChannelDragListener(this);
        com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter v0_7 = this.x;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_7);
        androidx.recyclerview.widget.RecyclerView v1_10 = this.B;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_10);
        v0_7.attachToRecyclerView(v1_10);
        this.f0();
        com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter v0_8 = this.w;
        if (v0_8 != null) {
            v2_0 = v0_8;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v2_0.submitList(this.getList());
        return;
    }

    public void b(androidx.recyclerview.widget.RecyclerView$ViewHolder p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "baseViewHolder");
        android.util.Log.e(this.F, "onStarDrag-----");
        this.z = 1;
        androidx.recyclerview.widget.ItemTouchHelper v2_1 = this.x;
        if (v2_1 != null) {
            v2_1.startDrag(p3);
        }
        return;
    }

    public final void b0(int p4, int p5)
    {
        String v0 = this.F;
        String v1_2 = new StringBuilder();
        v1_2.append("onMove-----starPos");
        v1_2.append(p4);
        v1_2.append("=---endPos");
        v1_2.append(p5);
        android.util.Log.e(v0, v1_2.toString());
        int v3_1 = this.w;
        if (v3_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_1 = 0;
        }
        v3_1.move(p4, p5);
        return;
    }

    public boolean c(int p4)
    {
        String v0 = this.F;
        String v1_1 = new StringBuilder();
        v1_1.append("canMove:");
        v1_1.append(p4);
        android.util.Log.e(v0, v1_1.toString());
        boolean v3_2 = this.w;
        if (!v3_2) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_2 = 0;
        }
        return v3_2.w(p4);
    }

    public void c0(int p3, int p4)
    {
        android.util.Log.e(this.F, "移动到我的频道-----");
        this.z = 1;
        com.yunke.home.ui.interactionbank.detail.keyword.f v0_4 = this.w;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_4 = 0;
        }
        com.yunke.home.ui.interactionbank.detail.keyword.f v0_2 = ((com.yunke.home.ui.interactionbank.detail.keyword.f) v0_4.getItem(p3));
        if (v0_2 != null) {
            v0_2.c(3);
        }
        this.b0(p3, p4);
        return;
    }

    public void d(int p4, int p5)
    {
        android.util.Log.e(this.F, "我的频道之间移动-----");
        int v0_9 = this.w;
        String v2 = 0;
        if (v0_9 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_9 = 0;
        }
        int v0_2 = ((com.yunke.home.ui.interactionbank.detail.keyword.f) v0_9.getItem(p4));
        if (v0_2 != 0) {
            int v0_3 = v0_2.a();
            if ((v0_3 != 0) && (v0_3.isSort() == 0)) {
                return;
            }
        }
        int v0_5 = this.w;
        if (v0_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_5 = 0;
        }
        int v0_7 = ((com.yunke.home.ui.interactionbank.detail.keyword.f) v0_5.getItem(p5));
        if (v0_7 != 0) {
            int v0_8 = v0_7.a();
            if (v0_8 != 0) {
                v2 = v0_8.getName();
            }
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v2, "添加View¥¥##")) {
            this.z = 1;
            if ((p4 >= 0) && (p5 >= 0)) {
                this.b0(p4, p5);
            }
        }
        return;
    }

    public void d0(int p3, int p4)
    {
        android.util.Log.e(this.F, "移动到推荐频道-----");
        this.z = 1;
        com.yunke.home.ui.interactionbank.detail.keyword.f v0_4 = this.w;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_4 = 0;
        }
        com.yunke.home.ui.interactionbank.detail.keyword.f v0_2 = ((com.yunke.home.ui.interactionbank.detail.keyword.f) v0_4.getItem(p3));
        if (v0_2 != null) {
            v0_2.c(4);
        }
        this.b0(p3, p4);
        return;
    }

    public final void e0()
    {
        java.util.List v1_0 = this.w;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_0 = 0;
        }
        a3.j.a.c(v1_0.getItems(), this.D);
        return;
    }

    public final void f0()
    {
        int v0_0 = this.w;
        com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter v1 = 0;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_0 = 0;
        }
        v0_0.addOnItemChildClickListener(com.yunke.home.R$id.tv_edit, new com.yunke.home.ui.interactionbank.detail.keyword.h(this));
        int v0_1 = this.w;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_1 = 0;
        }
        v0_1.addOnItemChildClickListener(com.yunke.home.R$id.iv_add_msg, new com.yunke.home.ui.interactionbank.detail.keyword.i(this));
        int v0_2 = this.w;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_2 = 0;
        }
        v0_2.addOnItemChildClickListener(com.yunke.home.R$id.item, new com.yunke.home.ui.interactionbank.detail.keyword.j(this));
        int v0_3 = this.w;
        if (v0_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_3 = 0;
        }
        v0_3.addOnItemChildClickListener(com.yunke.home.R$id.cl_other, new com.yunke.home.ui.interactionbank.detail.keyword.k(this));
        int v0_4 = this.w;
        if (v0_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_4 = 0;
        }
        v0_4.addOnItemChildClickListener(com.yunke.home.R$id.iv_remove, new com.yunke.home.ui.interactionbank.detail.keyword.l());
        int v0_5 = this.w;
        if (v0_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_5 = 0;
        }
        v0_5.addOnItemChildClickListener(com.yunke.home.R$id.iv_del, new com.yunke.home.ui.interactionbank.detail.keyword.m(this));
        int v0_6 = this.w;
        if (v0_6 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_6 = 0;
        }
        v0_6.addOnItemChildClickListener(com.yunke.home.R$id.iv_other_del, new com.yunke.home.ui.interactionbank.detail.keyword.n(this));
        int v0_7 = this.w;
        if (v0_7 != 0) {
            v1 = v0_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v1.addOnItemChildClickListener(com.yunke.home.R$id.edit, new com.yunke.home.ui.interactionbank.detail.keyword.o(this));
        return;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_tiktok_choose_label;
    }

    public int getMaxHeight()
    {
        return ((int) (((float) com.lxj.xpopup.util.e.q(this.getContext())) * 1061997773));
    }

    public int getMaxWidth()
    {
        return -1;
    }

    public final String getTypeStr()
    {
        return this.D;
    }

    public final void setTypeStr(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.D = p2;
        return;
    }
}
