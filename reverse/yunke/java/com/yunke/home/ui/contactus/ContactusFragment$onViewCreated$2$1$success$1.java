package com.yunke.home.ui.contactus;
final class ContactusFragment$onViewCreated$2$1$success$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.contactus.ContactusFragment this$0;

    public ContactusFragment$onViewCreated$2$1$success$1(com.yunke.home.ui.contactus.ContactusFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.contactus.ContactusFragment$onViewCreated$2$1$success$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.contactus.ContactusFragment$onViewCreated$2$1$success$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            Boolean v1_4 = new IllegalStateException;
            v1_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_4;
        } else {
            kotlin.e.b(p2);
            try {
                a3.f.a(this.this$0.requireContext(), com.yunke.home.R$drawable.img_contact_qrcode);
                Boolean v1_2 = 1;
            } catch (Exception) {
                v1_2 = 0;
            }
            return d4.a.a(v1_2);
        }
    }
}
