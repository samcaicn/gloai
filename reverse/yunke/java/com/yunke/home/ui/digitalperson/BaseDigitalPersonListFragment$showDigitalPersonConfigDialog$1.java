package com.yunke.home.ui.digitalperson;
final class BaseDigitalPersonListFragment$showDigitalPersonConfigDialog$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment this$0;

    public BaseDigitalPersonListFragment$showDigitalPersonConfigDialog$1(com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment$showDigitalPersonConfigDialog$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment$showDigitalPersonConfigDialog$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        Boolean v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment$showDigitalPersonConfigDialog$1$dialog$1 v1_0 = this.label;
        String v2 = 0;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p7);
                com.yunke.home.ui.dialog.DigitalPersonConfigDialog v7_7 = this.this$0.S();
                this.label = 1;
                p7 = v7_7.B(this);
                if (p7 != v0_0) {
                    if (((com.yunke.api.home.model.HBXBindInfo) p7) != null) {
                        v2 = ((com.yunke.api.home.model.HBXBindInfo) p7).getUk();
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v6_1 = new IllegalStateException;
                    v6_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v6_1;
                } else {
                    kotlin.e.b(p7);
                }
            }
        } catch (com.yunke.home.ui.dialog.DigitalPersonConfigDialog v7_3) {
            com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment$showDigitalPersonConfigDialog$1$dialog$1 v1_2 = new Object[0];
            timber.log.Timber.a.t(v7_3, "load digital person config failed", v1_2);
        }
        Boolean v0_3 = this.this$0.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "requireContext(...)");
        new y1.a$a(this.this$0.requireContext()).n(1).j(d4.a.a(1)).d(new com.yunke.home.ui.dialog.DigitalPersonConfigDialog(v0_3, v2, new com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment$showDigitalPersonConfigDialog$1$dialog$1(this.this$0), new com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment$showDigitalPersonConfigDialog$1$dialog$2(this.this$0))).J();
        return kotlin.l.a;
    }
}
