package com.yunke.helper.utils;
public final class AddMaterialNewsUtil$choosePhoto$2$1$1 implements com.luck.picture.lib.listener.OnResultCallbackListener {
    final synthetic kotlinx.coroutines.CancellableContinuation a;

    AddMaterialNewsUtil$choosePhoto$2$1$1(kotlinx.coroutines.CancellableContinuation p1)
    {
        this.a = p1;
        return;
    }

    public void onCancel()
    {
        if (this.a.isActive()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(kotlin.collections.CollectionsKt.emptyList()));
        }
        return;
    }

    public void onResult(java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "result");
        if (this.a.isActive()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(p3));
        }
        return;
    }
}
