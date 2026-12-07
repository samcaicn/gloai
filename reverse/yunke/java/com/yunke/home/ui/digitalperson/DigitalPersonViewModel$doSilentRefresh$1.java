package com.yunke.home.ui.digitalperson;
final class DigitalPersonViewModel$doSilentRefresh$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.digitalperson.DigitalPersonViewModel this$0;

    public DigitalPersonViewModel$doSilentRefresh$1(com.yunke.home.ui.digitalperson.DigitalPersonViewModel p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.digitalperson.DigitalPersonViewModel$doSilentRefresh$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.digitalperson.DigitalPersonViewModel$doSilentRefresh$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        androidx.lifecycle.MutableLiveData v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p5);
                java.util.List v5_6 = com.yunke.home.ui.digitalperson.DigitalPersonViewModel.c(this.this$0);
                this.label = 1;
                p5 = v5_6.e(0, 1, 50, this);
                if (p5 != v0_0) {
                    java.util.List v5_3 = ((com.yunke.home.model.response.HBScriptListData) p5).getList();
                    if (v5_3 == null) {
                        v5_3 = kotlin.collections.o.j();
                    }
                    if (!com.yunke.home.ui.digitalperson.DigitalPersonViewModel.n(this.this$0)) {
                        com.yunke.home.ui.digitalperson.DigitalPersonViewModel.l(this.this$0).setValue(v5_3);
                        com.yunke.home.ui.digitalperson.DigitalPersonViewModel.a(this.this$0, v5_3);
                    } else {
                        return kotlin.l.a;
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 != 1) {
                    com.yunke.home.ui.digitalperson.DigitalPersonViewModel v4_1 = new IllegalStateException;
                    v4_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v4_1;
                } else {
                    kotlin.e.b(p5);
                }
            }
        } catch (com.yunke.home.ui.digitalperson.DigitalPersonViewModel v4_4) {
            androidx.lifecycle.MutableLiveData v0_6 = new Object[0];
            timber.log.Timber.a.t(v4_4, "silent list refresh failed", v0_6);
        }
        return kotlin.l.a;
    }
}
