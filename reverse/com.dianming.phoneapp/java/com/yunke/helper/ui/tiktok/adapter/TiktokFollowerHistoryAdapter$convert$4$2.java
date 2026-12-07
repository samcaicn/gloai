package com.yunke.helper.ui.tiktok.adapter;
final class TiktokFollowerHistoryAdapter$convert$4$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic java.util.List a;

    TiktokFollowerHistoryAdapter$convert$4$2(java.util.List p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final CharSequence invoke(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "element");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(kotlin.collections.CollectionsKt.last(this.a), p2)) {
            p2 = String.valueOf(p2);
        }
        return p2;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((String) p1));
    }
}
