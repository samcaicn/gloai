package com.yunke.helper.ui.materialHome.viewModel;
public final class HomeMsgViewModel extends androidx.lifecycle.ViewModel {
    public static final int k = 8;
    private final kotlinx.coroutines.flow.MutableStateFlow a;
    private final kotlinx.coroutines.flow.StateFlow b;
    private final kotlinx.coroutines.channels.Channel c;
    private final kotlinx.coroutines.flow.Flow d;
    private volatile java.util.Set e;
    private final kotlinx.coroutines.flow.Flow f;
    private final int g;
    private final kotlinx.coroutines.flow.MutableStateFlow h;
    private final kotlinx.coroutines.flow.StateFlow i;
    private volatile boolean j;

    static HomeMsgViewModel()
    {
        return;
    }

    public HomeMsgViewModel()
    {
        com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$pagedList$1 v5_1 = com.yunke.login.l0.A().x();
        int v6_2 = com.yunke.common.utils.b0.h("key_wechat_head_url", "");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_2, "getString(SP.KEY_WECHAT_HEAD_URL, \"\")");
        kotlinx.coroutines.flow.StateFlow v0_2 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(new com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState(0, 0, 0, 0, v5_1, v6_2, com.yunke.helper.utils.k.f(), 15, 0));
        this.a = v0_2;
        this.b = kotlinx.coroutines.flow.FlowKt.asStateFlow(v0_2);
        kotlinx.coroutines.flow.StateFlow v0_5 = kotlinx.coroutines.channels.ChannelKt.Channel$default(-2, 0, 0, 6, 0);
        this.c = v0_5;
        this.d = kotlinx.coroutines.flow.FlowKt.receiveAsFlow(v0_5);
        kotlinx.coroutines.flow.StateFlow v0_9 = java.util.Collections.synchronizedSet(new java.util.HashSet());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "synchronizedSet(HashSet())");
        this.e = v0_9;
        this.f = androidx.paging.CachedPagingDataKt.cachedIn(new androidx.paging.Pager(new androidx.paging.PagingConfig(10, 0, 0, 10, 0, 0, 50, 0), 0, new com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$pagedList$1(this), 2, 0).getFlow(), androidx.lifecycle.ViewModelKt.getViewModelScope(this));
        this.g = 10;
        kotlinx.coroutines.flow.StateFlow v0_15 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(Integer.valueOf(0));
        this.h = v0_15;
        this.i = kotlinx.coroutines.flow.FlowKt.asStateFlow(v0_15);
        this.i();
        this.k();
        return;
    }

    public static final synthetic int a(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel p0)
    {
        return p0.g;
    }

    public static final synthetic void b(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel p0)
    {
        p0.k();
        return;
    }

    public static final synthetic java.util.Set c(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel p0)
    {
        return p0.e;
    }

    public static final synthetic kotlinx.coroutines.channels.Channel d(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel p0)
    {
        return p0.c;
    }

    public static final synthetic kotlinx.coroutines.flow.MutableStateFlow e(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic void f(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel p0, boolean p1)
    {
        p0.j = p1;
        return;
    }

    private final void g()
    {
        kotlinx.coroutines.flow.MutableStateFlow v0 = this.a;
        do {
            boolean v1_0 = v0.getValue();
        } while(!v0.compareAndSet(v1_0, com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState.i(((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState) v1_0), new com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$ReadPatch(0, 1, 1, 0), 0, 0, 0, 0, 0, 0, 122, 0)));
        this.o(0);
        return;
    }

    private final void h(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel p9)
    {
        this.p(p9.l());
        this.o(p9.l());
        if (p9.q() == 1) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$clickMsg$1(this, p9, 0), 3, 0);
        }
        return;
    }

    private final void i()
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$getArticleStats$1(this, 0), 3, 0);
        return;
    }

    private final void k()
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$getReadCount$1(this, 0), 3, 0);
        return;
    }

    private final void o(String p7)
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$markRead$1(p7, this, 0), 3, 0);
        return;
    }

    private final void p(String p13)
    {
        kotlinx.coroutines.flow.MutableStateFlow v0 = this.a;
        do {
            boolean v1_0 = v0.getValue();
            com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState v2_2 = ((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState) v1_0);
        } while(!v0.compareAndSet(v1_0, com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState.i(v2_2, com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$ReadPatch.d(v2_2.l(), kotlin.collections.SetsKt.plus(v2_2.l().f(), p13), 0, 2, 0), 0, 0, 0, 0, 0, 0, 126, 0)));
        return;
    }

    private final void s()
    {
        boolean v0_2 = java.util.Collections.synchronizedSet(new java.util.HashSet());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "synchronizedSet(HashSet())");
        this.e = v0_2;
        this.j = 0;
        this.k();
        Integer v1_0 = this.a;
        do {
            kotlinx.coroutines.flow.MutableStateFlow v2_0 = v1_0.getValue();
        } while(!v1_0.compareAndSet(v2_0, com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState.i(((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState) v2_0), new com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$ReadPatch(0, 0, 3, 0), kotlin.collections.CollectionsKt.emptyList(), 0, 0, 0, 0, 0, 124, 0)));
        kotlinx.coroutines.flow.MutableStateFlow v2_2 = this.h;
        do {
            boolean v0_3 = v2_2.getValue();
        } while(!v2_2.compareAndSet(v0_3, Integer.valueOf((((Number) v0_3).intValue() + 1))));
        return;
    }

    public final kotlinx.coroutines.flow.Flow j()
    {
        return this.f;
    }

    public final kotlinx.coroutines.flow.StateFlow l()
    {
        return this.i;
    }

    public final kotlinx.coroutines.flow.Flow m()
    {
        return this.d;
    }

    public final kotlinx.coroutines.flow.StateFlow n()
    {
        return this.b;
    }

    public final void q(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$Intent p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "intent");
        if (!(p9 instanceof com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$Intent$Refresh)) {
            if (!(p9 instanceof com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$Intent$ClickMsg)) {
                if (!(p9 instanceof com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$Intent$ClearUnread)) {
                    if (!(p9 instanceof com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$Intent$HeadClick)) {
                        if ((p9 instanceof com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$Intent$OpenBrowseMsg)) {
                            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$onIntent$2(this, 0), 3, 0);
                        }
                    } else {
                        if (!((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState) this.a.getValue()).p()) {
                            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$onIntent$1(this, 0), 3, 0);
                            return;
                        }
                    }
                    return;
                } else {
                    this.g();
                    return;
                }
            } else {
                this.h(((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$Intent$ClickMsg) p9).d());
                return;
            }
        } else {
            this.s();
            return;
        }
    }

    public final void r()
    {
        this.k();
        if (this.j) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$onPageResume$1(this, 0), 3, 0);
            return;
        } else {
            return;
        }
    }
}
