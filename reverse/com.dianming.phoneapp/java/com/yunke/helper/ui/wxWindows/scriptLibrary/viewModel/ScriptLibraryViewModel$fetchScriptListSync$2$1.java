package com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel;
public final class ScriptLibraryViewModel$fetchScriptListSync$2$1 extends com.yunke.net.a {
    final synthetic kotlinx.coroutines.CancellableContinuation a;

    ScriptLibraryViewModel$fetchScriptListSync$2$1(kotlinx.coroutines.CancellableContinuation p1)
    {
        this.a = p1;
        return;
    }

    public void onError(com.yunke.entity.DataEntity p2)
    {
        super.onError(p2);
        if (this.a.isActive()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(0));
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.onError(((com.yunke.entity.DataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        if (this.a.isActive()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(0));
        }
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p3)
    {
        if (this.a.isActive()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(p3));
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
