package com.yunke.home.ui.newai.document;
final class DocumentDetailFragment$subscribeData$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.newai.document.DocumentDetailFragment this$0;

    public DocumentDetailFragment$subscribeData$1(com.yunke.home.ui.newai.document.DocumentDetailFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.android.lib.base.data.Resource) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.android.lib.base.data.Resource p5)
    {
        int v1 = 0;
        if ((p5 instanceof p.d)) {
            int v0_7;
            if (!(p5 instanceof p.a)) {
                v0_7 = 0;
            } else {
                v0_7 = ((p.a) p5);
            }
            int v0_1;
            if (v0_7 == 0) {
                v0_1 = 0;
            } else {
                v0_1 = ((java.util.List) v0_7.c());
            }
            if ((v0_1 != 0) && (v0_1.size() >= com.yunke.home.ui.newai.document.DocumentDetailFragment.J(this.this$0))) {
                v1 = 1;
            }
        }
        com.yunke.home.ui.newai.document.DocumentDetailFragment v4_1 = this.this$0;
        kotlin.jvm.internal.Intrinsics.checkNotNull(p5);
        com.android.lib.base.ui.c.b(v4_1, p5, new com.yunke.home.ui.newai.document.DocumentDetailFragment$subscribeData$1$1(v1), 0);
        return;
    }
}
