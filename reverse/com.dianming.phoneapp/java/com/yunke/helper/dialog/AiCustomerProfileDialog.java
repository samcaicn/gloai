package com.yunke.helper.dialog;
public final class AiCustomerProfileDialog extends com.lxj.xpopup.core.BottomPopupView {
    public static final int B = 8;
    private int A;
    private com.yunke.helper.dialog.adapter.AiCustomerProfileContentAdapter w;
    private androidx.recyclerview.widget.RecyclerView x;
    private final String y;
    private int z;

    static AiCustomerProfileDialog()
    {
        return;
    }

    public AiCustomerProfileDialog(android.content.Context p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        super(p2);
        super.y = p3;
        super.z = 1;
        super.A = 10;
        return;
    }

    public static synthetic void V(com.yunke.helper.dialog.AiCustomerProfileDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.AiCustomerProfileDialog.a0(p0, p1);
        return;
    }

    public static synthetic void W(com.yunke.helper.dialog.AiCustomerProfileDialog p0)
    {
        com.yunke.helper.dialog.AiCustomerProfileDialog.setRv$lambda$1(p0);
        return;
    }

    public static synthetic void Y(com.yunke.helper.dialog.AiCustomerProfileDialog p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.X(p1);
        return;
    }

    private final void Z()
    {
        this.w = new com.yunke.helper.dialog.adapter.AiCustomerProfileContentAdapter();
        androidx.recyclerview.widget.RecyclerView v0_5 = this.x;
        if (v0_5 != null) {
            v0_5.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.getContext()));
        }
        androidx.recyclerview.widget.RecyclerView v0_3 = new androidx.recyclerview.widget.DividerItemDecoration(this.getContext(), 1);
        int v1_2 = androidx.core.content.ContextCompat.getDrawable(this.getContext(), 2131232653);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
        v0_3.setDrawable(v1_2);
        int v1_3 = this.x;
        if (v1_3 != 0) {
            v1_3.addItemDecoration(v0_3);
        }
        androidx.recyclerview.widget.RecyclerView v0_4 = this.x;
        if (v0_4 != null) {
            int v1_4 = this.w;
            if (v1_4 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v1_4 = 0;
            }
            v0_4.setAdapter(v1_4);
            return;
        } else {
            return;
        }
    }

    private static final void a0(com.yunke.helper.dialog.AiCustomerProfileDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.t();
        return;
    }

    private static final void setRv$lambda$1(com.yunke.helper.dialog.AiCustomerProfileDialog p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.X(0);
        return;
    }

    protected void J()
    {
        super.J();
        this.x = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(2131364389));
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362294)).setOnClickListener(new com.yunke.helper.dialog.i(this));
        this.Z();
        this.X(1);
        return;
    }

    public final void X(boolean p3)
    {
        if (p3 == null) {
            this.z = (this.z + 1);
        } else {
            this.z = 1;
        }
        com.yunke.common.net.d.witchNewWxz().O(new com.yunke.common.net.request.PageIdBody().id(this.y).pageNum(this.z).pageSize(this.A)).enqueue(new com.yunke.helper.dialog.AiCustomerProfileDialog$getContentList$1(this));
        return;
    }

    protected int getImplLayoutId()
    {
        return 2131559080;
    }

    protected int getMaxHeight()
    {
        return ((int) (((float) com.lxj.xpopup.util.h.A(this.getContext())) * 1061997773));
    }

    protected int getMaxWidth()
    {
        return -1;
    }

    public final int getPageNum()
    {
        return this.z;
    }

    public final int getPageSize()
    {
        return this.A;
    }

    public final void setPageNum(int p1)
    {
        this.z = p1;
        return;
    }

    public final void setPageSize(int p1)
    {
        this.A = p1;
        return;
    }

    public final void setRv(java.util.ArrayList p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "pageList");
        com.yunke.helper.dialog.adapter.AiCustomerProfileContentAdapter v0_3 = com.yunke.util.LogUtils.a;
        com.chad.library.adapter.base.module.BaseLoadMoreModule v1_9 = com.blankj.utilcode.util.k0.v(p8);
        com.yunke.helper.dialog.h v2_2 = new StringBuilder();
        v2_2.append("-----setRv----");
        v2_2.append(v1_9);
        v0_3.c(v2_2.toString());
        com.yunke.helper.dialog.adapter.AiCustomerProfileContentAdapter v5 = 0;
        if (p8.isEmpty()) {
            v0_3.c("--444---");
            if (this.z != 1) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v1_5 = this.w;
                if (v1_5 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v1_5 = 0;
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v1_5.getLoadMoreModule(), 0, 1, 0);
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v1_7 = this.w;
                if (v1_7 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v1_7 = 0;
                }
                v1_7.setNewInstance(0);
                com.chad.library.adapter.base.module.BaseLoadMoreModule v1_8 = this.w;
                if (v1_8 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v1_8 = 0;
                }
                v1_8.getLoadMoreModule().setEnableLoadMore(0);
            }
        } else {
            v0_3.c("---111---");
            if (this.z != 1) {
                v0_3.c("--333---");
                if (p8.size() >= 10) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v1_15 = this.w;
                    if (v1_15 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v1_15 = 0;
                    }
                    v1_15.getLoadMoreModule().loadMoreComplete();
                } else {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v1_17 = this.w;
                    if (v1_17 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v1_17 = 0;
                    }
                    com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v1_17.getLoadMoreModule(), 0, 1, 0);
                }
            } else {
                v0_3.c("---222---");
                if (p8.size() >= this.A) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v1_21 = this.w;
                    if (v1_21 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v1_21 = 0;
                    }
                    v1_21.getLoadMoreModule().setOnLoadMoreListener(new com.yunke.helper.dialog.h(this));
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v1_23 = this.w;
                    if (v1_23 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v1_23 = 0;
                    }
                    v1_23.getLoadMoreModule().setAutoLoadMore(1);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v1_25 = this.w;
                    if (v1_25 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v1_25 = 0;
                    }
                    v1_25.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(1);
                }
            }
        }
        if (this.z != 1) {
            v0_3.c("--666---");
            com.yunke.helper.dialog.adapter.AiCustomerProfileContentAdapter v0_1 = this.w;
            if (v0_1 != null) {
                v5 = v0_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v5.addData(p8);
            return;
        } else {
            v0_3.c("--555---");
            com.yunke.helper.dialog.adapter.AiCustomerProfileContentAdapter v0_2 = this.w;
            if (v0_2 != null) {
                v5 = v0_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v5.setNewInstance(p8);
            return;
        }
    }
}
