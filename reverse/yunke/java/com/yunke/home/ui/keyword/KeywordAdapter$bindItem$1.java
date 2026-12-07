package com.yunke.home.ui.keyword;
final class KeywordAdapter$bindItem$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.model.db.table.KeywordEntity $item;
    final synthetic com.yunke.home.ui.keyword.KeywordAdapter this$0;

    public KeywordAdapter$bindItem$1(com.yunke.home.ui.keyword.KeywordAdapter p1, com.yunke.home.model.db.table.KeywordEntity p2)
    {
        this.this$0 = p1;
        this.$item = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((android.view.View) p1));
        return kotlin.l.a;
    }

    public final void invoke(android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        com.yunke.home.ui.keyword.KeywordAdapter.u(this.this$0).invoke(this.$item);
        return;
    }
}
