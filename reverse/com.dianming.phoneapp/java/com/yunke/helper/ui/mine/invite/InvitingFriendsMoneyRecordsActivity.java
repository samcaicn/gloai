package com.yunke.helper.ui.mine.invite;
public final class InvitingFriendsMoneyRecordsActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int d = 8;
    private com.yunke.helper.ui.databinding.ActivityInvitingFriendsMoneyRecordsBinding a;
    private com.yunke.helper.ui.mine.adapter.InvitingFriendsMoneyRecordsAdapter b;
    private final kotlin.Lazy c;

    static InvitingFriendsMoneyRecordsActivity()
    {
        return;
    }

    public InvitingFriendsMoneyRecordsActivity()
    {
        this.c = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.mine.viewmodel.InvitingFriendsMoneyRecordsViewModel), new com.yunke.helper.ui.mine.invite.InvitingFriendsMoneyRecordsActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.mine.invite.InvitingFriendsMoneyRecordsActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.mine.invite.InvitingFriendsMoneyRecordsActivity$special$$inlined$viewModels$default$3(0, this));
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.mine.invite.InvitingFriendsMoneyRecordsActivity p0)
    {
        com.yunke.helper.ui.mine.invite.InvitingFriendsMoneyRecordsActivity.N(p0);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.mine.invite.InvitingFriendsMoneyRecordsActivity p0)
    {
        com.yunke.helper.ui.mine.invite.InvitingFriendsMoneyRecordsActivity.P(p0);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityInvitingFriendsMoneyRecordsBinding L(com.yunke.helper.ui.mine.invite.InvitingFriendsMoneyRecordsActivity p0)
    {
        return p0.a;
    }

    private final com.yunke.helper.ui.mine.viewmodel.InvitingFriendsMoneyRecordsViewModel M()
    {
        return ((com.yunke.helper.ui.mine.viewmodel.InvitingFriendsMoneyRecordsViewModel) this.c.getValue());
    }

    private static final void N(com.yunke.helper.ui.mine.invite.InvitingFriendsMoneyRecordsActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.refresh();
        return;
    }

    private static final void P(com.yunke.helper.ui.mine.invite.InvitingFriendsMoneyRecordsActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.M().a(0);
        return;
    }

    private final void initLiveData()
    {
        this.M().c().observe(this, new com.yunke.helper.ui.mine.invite.InvitingFriendsMoneyRecordsActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.mine.invite.InvitingFriendsMoneyRecordsActivity$initLiveData$1(this)));
        return;
    }

    private final void initRv()
    {
        this.b = new com.yunke.helper.ui.mine.adapter.InvitingFriendsMoneyRecordsAdapter();
        com.yunke.view.PTRefresh v0_5 = this.a;
        com.yunke.helper.ui.databinding.ActivityInvitingFriendsMoneyRecordsBinding v2 = 0;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        com.yunke.view.PTRefresh v0_3 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        int v3_4 = androidx.core.content.ContextCompat.getDrawable(this, 2131232644);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_4);
        v0_3.setDrawable(v3_4);
        int v3_5 = this.a;
        if (v3_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_5 = 0;
        }
        v3_5.rv.addItemDecoration(v0_3);
        com.yunke.view.PTRefresh v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        com.yunke.view.PTRefresh v0_6 = v0_4.rv;
        int v3_7 = this.b;
        if (v3_7 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_7 = 0;
        }
        v0_6.setAdapter(v3_7);
        com.yunke.view.PTRefresh v0_7 = this.a;
        if (v0_7 != null) {
            v2 = v0_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.srlRefresh.setOnRefreshListener(new com.yunke.helper.ui.mine.invite.f(this));
        return;
    }

    public final void O(java.util.ArrayList p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "list");
        com.yunke.helper.ui.mine.adapter.InvitingFriendsMoneyRecordsAdapter v3 = 0;
        if (p8.isEmpty()) {
            if (this.M().getPageNum() != 1) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v0_5 = this.b;
                if (v0_5 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v0_5 = 0;
                }
                v0_5.getLoadMoreModule().loadMoreEnd(1);
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v0_7 = this.b;
                if (v0_7 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v0_7 = 0;
                }
                v0_7.setNewInstance(0);
                com.chad.library.adapter.base.module.BaseLoadMoreModule v0_8 = this.b;
                if (v0_8 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v0_8 = 0;
                }
                v0_8.setEmptyView(new com.yunke.helper.widget.EmptyRvView(this, 2131233173, "暂无提现记录"));
                com.chad.library.adapter.base.module.BaseLoadMoreModule v0_10 = this.b;
                if (v0_10 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v0_10 = 0;
                }
                v0_10.getLoadMoreModule().setEnableLoadMore(0);
            }
        } else {
            if (this.M().getPageNum() != 0) {
                if (p8.size() >= this.M().getPageSize()) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_15 = this.b;
                    if (v0_15 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_15 = 0;
                    }
                    v0_15.getLoadMoreModule().loadMoreComplete();
                } else {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_17 = this.b;
                    if (v0_17 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_17 = 0;
                    }
                    v0_17.getLoadMoreModule().loadMoreEnd(1);
                }
            } else {
                if (p8.size() >= this.M().getPageSize()) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_20 = this.b;
                    if (v0_20 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_20 = 0;
                    }
                    v0_20.getLoadMoreModule().setOnLoadMoreListener(new com.yunke.helper.ui.mine.invite.g(this));
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_22 = this.b;
                    if (v0_22 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_22 = 0;
                    }
                    v0_22.getLoadMoreModule().setAutoLoadMore(1);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_25 = this.b;
                    if (v0_25 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_25 = 0;
                    }
                    v0_25.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(1);
                }
            }
        }
        if (this.M().getPageNum() != 1) {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v0_2 = this.b;
            if (v0_2 != null) {
                v3 = v0_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v3.addData(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p8));
            return;
        } else {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v0_4 = this.b;
            if (v0_4 != null) {
                v3 = v0_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v3.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p8));
            return;
        }
    }

    protected void initView()
    {
        com.yunke.view.TitlebarUI v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.a(this, "提现记录");
        this.initRv();
        this.initLiveData();
        return;
    }

    protected void refresh()
    {
        this.M().a(1);
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityInvitingFriendsMoneyRecordsBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…ndsMoneyRecordsActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
