package com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel;
final class ScriptLibraryViewModel$searchKeys$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic java.util.List b;
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel c;

    ScriptLibraryViewModel$searchKeys$1(java.util.List p1, com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel$searchKeys$1(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel$searchKeys$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p7)
    {
        java.util.List v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.List v1_0 = this.a;
        java.util.List v2 = 0;
        try {
            if (v1_0 == null) {
                kotlin.ResultKt.throwOnFailure(p7);
                if ((this.b.isEmpty()) || (this.c.k().length() <= 0)) {
                    if (this.c.k().length() <= 0) {
                        com.yunke.util.j.c("ScriptLibrary", "---searchKeys--分支=关键字为空，显示空");
                        this.c.u().setValue(0);
                    } else {
                        com.yunke.util.j.c("ScriptLibrary", "---searchKeys--分支=本地未命中+仅keyword");
                        androidx.lifecycle.MutableLiveData v7_12 = this.c;
                        this.a = 2;
                        if (com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel.d(v7_12, this) != v0_0) {
                        }
                    }
                } else {
                    com.yunke.util.j.c("ScriptLibrary", "---searchKeys--分支=本地命中+并发补全");
                    androidx.lifecycle.MutableLiveData v7_15 = this.c;
                    java.util.List v1_1 = this.b;
                    this.a = 1;
                    if (com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel.e(v7_15, v1_1, this) != v0_0) {
                    } else {
                    }
                }
                return v0_0;
            } else {
                if ((v1_0 != 1) && (v1_0 != 2)) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p7);
                }
            }
        } catch (androidx.lifecycle.MutableLiveData v7_19) {
            androidx.lifecycle.MutableLiveData v7_20 = v7_19.getMessage();
            java.util.List v0_3 = new StringBuilder();
            v0_3.append("---searchKeys--异常--");
            v0_3.append(v7_20);
            com.yunke.util.j.c("ScriptLibrary", v0_3.toString());
            androidx.lifecycle.MutableLiveData v7_23 = this.c.u();
            if (!com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel.b(this.c).isEmpty()) {
                v2 = kotlin.collections.CollectionsKt.toList(com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel.b(this.c));
            }
            v7_23.setValue(v2);
        }
        return kotlin.Unit.INSTANCE;
    }
}
