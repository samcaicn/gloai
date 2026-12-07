package com.yunke.home.ui.contactus;
final class ContactusFragment$onViewCreated$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.contactus.ContactusFragment this$0;

    public ContactusFragment$onViewCreated$2$1(com.yunke.home.ui.contactus.ContactusFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.contactus.ContactusFragment$onViewCreated$2$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.contactus.ContactusFragment$onViewCreated$2$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.ui.contactus.ContactusFragment$onViewCreated$2$1$success$1 v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p6);
            com.android.lib.base.utils.l v6_6 = kotlinx.coroutines.x0.b();
            com.yunke.home.ui.contactus.ContactusFragment$onViewCreated$2$1$success$1 v1_0 = new com.yunke.home.ui.contactus.ContactusFragment$onViewCreated$2$1$success$1(this.this$0, 0);
            this.label = 1;
            p6 = kotlinx.coroutines.g.e(v6_6, v1_0, this);
            if (p6 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                kotlin.l v5_1 = new IllegalStateException;
                v5_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_1;
            } else {
                kotlin.e.b(p6);
            }
        }
        if (!((Boolean) p6).booleanValue()) {
            kotlin.l v5_3 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v5_3, "保存失败");
            return kotlin.l.a;
        } else {
            kotlin.l v5_6 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_6, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v5_6, "保存成功");
            return kotlin.l.a;
        }
    }
}
