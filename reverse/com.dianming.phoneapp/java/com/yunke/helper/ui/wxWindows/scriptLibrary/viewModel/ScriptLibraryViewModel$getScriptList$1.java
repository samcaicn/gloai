package com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel;
final class ScriptLibraryViewModel$getScriptList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel b;

    ScriptLibraryViewModel$getScriptList$1(com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel$getScriptList$1(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel$getScriptList$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        int v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_2 = this.a;
        try {
            if (v1_2 == 0) {
                kotlin.ResultKt.throwOnFailure(p8);
                String v8_4 = ((String) this.b.n().getValue());
                if (v8_4 == null) {
                    v8_4 = "0";
                }
                int v1_1 = this.b;
                String v8_12 = new com.yunke.common.net.request.ScriptLibraryBody().setPageNum(this.b.getPageNum()).setPageSize(this.b.getPageSize()).setGroupId(v8_4).setKeyword(this.b.k());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_12, "ScriptLibraryBody()\n    …etKeyword(currentKeyword)");
                this.a = 1;
                p8 = com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel.a(v1_1, v8_12, this);
                if (p8 != v0_0) {
                    String v8_18;
                    if (((com.yunke.entity.DataEntity) p8) == null) {
                        v8_18 = 0;
                    } else {
                        String v8_17 = ((com.yunke.entity.YunkePageListCountEntity) ((com.yunke.entity.DataEntity) p8).getData());
                        if (v8_17 == null) {
                        } else {
                            v8_18 = v8_17.getPageList();
                        }
                    }
                    if (v8_18 == null) {
                        v8_18 = kotlin.collections.CollectionsKt.emptyList();
                    }
                    int v0_5 = this.b;
                    int v1_4 = new java.util.ArrayList();
                    StringBuilder v3_1 = v8_18.iterator();
                    while (v3_1.hasNext()) {
                        String v4_3 = v3_1.next();
                        java.util.Set v5_2 = ((com.yunke.common.net.entity.ScriptLibraryEntity) v4_3);
                        if ((v5_2.getId() != null) && (!com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel.c(v0_5).contains(v5_2.getId()))) {
                            v1_4.add(v4_3);
                        }
                    }
                    if (!v1_4.isEmpty()) {
                        com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel.b(this.b).addAll(v1_4);
                        int v0_9 = this.b;
                        StringBuilder v3_2 = v1_4.iterator();
                        while (v3_2.hasNext()) {
                            String v4_1 = ((com.yunke.common.net.entity.ScriptLibraryEntity) v3_2.next());
                            java.util.Set v5_0 = com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel.c(v0_9);
                            String v4_2 = v4_1.getId();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "it.id");
                            v5_0.add(v4_2);
                        }
                    }
                    this.b.u().setValue(v1_4);
                    com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel.f(this.b, v8_18);
                    String v8_20 = v8_18.size();
                    int v0_13 = v1_4.size();
                    int v1_6 = this.b.getPageNum();
                    StringBuilder v3_4 = new StringBuilder();
                    v3_4.append("---loadMore--returned=");
                    v3_4.append(v8_20);
                    v3_4.append("--newAdded=");
                    v3_4.append(v0_13);
                    v3_4.append("--pageNum=");
                    v3_4.append(v1_6);
                    com.yunke.util.j.c("ScriptLibrary", v3_4.toString());
                } else {
                    return v0_0;
                }
            } else {
                if (v1_2 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p8);
                }
            }
        } catch (String v8_5) {
            String v8_6 = v8_5.getMessage();
            int v0_2 = new StringBuilder();
            v0_2.append("---loadMore--异常--");
            v0_2.append(v8_6);
            com.yunke.util.j.c("ScriptLibrary", v0_2.toString());
            this.b.u().setValue(kotlin.collections.CollectionsKt.emptyList());
        }
        return kotlin.Unit.INSTANCE;
    }
}
