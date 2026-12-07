package com.yunke.helper.floating;
public final class PanelDescriptor$createViewModel$1 implements androidx.lifecycle.ViewModelProvider$Factory {
    final synthetic kotlin.jvm.functions.Function1 a;
    final synthetic androidx.lifecycle.ViewModelStoreOwner b;

    PanelDescriptor$createViewModel$1(kotlin.jvm.functions.Function1 p1, androidx.lifecycle.ViewModelStoreOwner p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public androidx.lifecycle.ViewModel create(Class p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "modelClass");
        androidx.lifecycle.ViewModel v2_2 = this.a.invoke(this.b);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_2, "null cannot be cast to non-null type T of com.yunke.helper.floating.PanelDescriptor.createViewModel.<no name provided>.create");
        return ((androidx.lifecycle.ViewModel) v2_2);
    }
}
