package com.yunke.helper.dialog;
public final class SnsTaskCommentContentDialog extends com.lxj.xpopup.core.BottomPopupView {
    public static final int A = 8;
    private com.yunke.helper.dialog.adapter.SnsTaskCommentContentAdapter w;
    private androidx.recyclerview.widget.RecyclerView x;
    private android.widget.LinearLayout y;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener z;

    static SnsTaskCommentContentDialog()
    {
        return;
    }

    public SnsTaskCommentContentDialog(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.z = new com.yunke.helper.dialog.SnsTaskCommentContentDialog$onItemChildClickListener$1(super);
        return;
    }

    public static synthetic void V(com.yunke.helper.dialog.SnsTaskCommentContentDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.SnsTaskCommentContentDialog.Z(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.dialog.adapter.SnsTaskCommentContentAdapter W(com.yunke.helper.dialog.SnsTaskCommentContentDialog p0)
    {
        return p0.w;
    }

    private final void X()
    {
        this.w = new com.yunke.helper.dialog.adapter.SnsTaskCommentContentAdapter();
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_5 = this.x;
        if (v0_5 != null) {
            v0_5.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.getContext()));
        }
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_3 = new androidx.recyclerview.widget.DividerItemDecoration(this.getContext(), 1);
        String v1_2 = androidx.core.content.ContextCompat.getDrawable(this.getContext(), 2131232653);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
        v0_3.setDrawable(v1_2);
        String v1_3 = this.x;
        if (v1_3 != null) {
            v1_3.addItemDecoration(v0_3);
        }
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_4 = this.x;
        com.yunke.helper.dialog.adapter.SnsTaskCommentContentAdapter v2_2 = 0;
        if (v0_4 != null) {
            int[] v3_0 = this.w;
            if (v3_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v3_0 = 0;
            }
            v0_4.setAdapter(v3_0);
        }
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_7 = new java.util.ArrayList();
        v0_7.add(new com.yunke.helper.dialog.adapter.CommentItem("", 0, 2, 0));
        int[] v3_3 = this.w;
        if (v3_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_3 = 0;
        }
        v3_3.setNewInstance(v0_7);
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_8 = this.w;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_8 = 0;
        }
        v0_8.addChildClickViewIds(new int[] {2131364598}));
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_9 = this.w;
        if (v0_9 != null) {
            v2_2 = v0_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v2_2.setOnItemChildClickListener(this.z);
        return;
    }

    private final void Y()
    {
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362203)).setOnClickListener(new com.yunke.helper.dialog.d3(this));
        return;
    }

    private static final void Z(com.yunke.helper.dialog.SnsTaskCommentContentDialog p6, android.view.View p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        int v7_3 = p6.w;
        com.yunke.helper.dialog.adapter.SnsTaskCommentContentAdapter v1 = 0;
        if (v7_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v7_3 = 0;
        }
        if (v7_3.getData().size() < 2) {
            int v7_2 = p6.w;
            if (v7_2 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v7_2 = 0;
            }
            int v7_4 = v7_2.getViewByPosition(0, 2131362946);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v7_4, "null cannot be cast to non-null type android.widget.EditText");
            int v7_5 = ((android.widget.EditText) v7_4);
            v7_5.clearFocus();
            com.yunke.helper.dialog.adapter.CommentItem v3_3 = p6.getContext().getSystemService("input_method");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_3, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((android.view.inputmethod.InputMethodManager) v3_3).hideSoftInputFromWindow(v7_5.getWindowToken(), 0);
            int v7_7 = p6.w;
            if (v7_7 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v7_7 = 0;
            }
            v7_7.getData().add(new com.yunke.helper.dialog.adapter.CommentItem("", 0, 2, 0));
            int v7_9 = p6.w;
            if (v7_9 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v7_9 = 0;
            }
            int v6_1 = p6.w;
            if (v6_1 != 0) {
                v1 = v6_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v7_9.notifyItemInserted((v1.getData().size() - 1));
            return;
        } else {
            com.yunke.common.util.a.b(p6.getContext(), "最多可设置两条评论内容");
            return;
        }
    }

    protected void J()
    {
        super.J();
        this.x = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(2131364389));
        this.y = ((android.widget.LinearLayout) this.findViewById(2131363967));
        this.X();
        this.Y();
        return;
    }

    protected int getImplLayoutId()
    {
        return 2131559136;
    }

    protected int getMaxHeight()
    {
        return ((int) (((float) com.lxj.xpopup.util.h.A(this.getContext())) * 1061997773));
    }

    protected int getMaxWidth()
    {
        return -1;
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener getOnItemChildClickListener()
    {
        return this.z;
    }

    public final void setOnItemChildClickListener(com.chad.library.adapter.base.listener.OnItemChildClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.z = p2;
        return;
    }
}
