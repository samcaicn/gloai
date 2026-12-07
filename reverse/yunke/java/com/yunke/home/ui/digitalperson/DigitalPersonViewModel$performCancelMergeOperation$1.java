package com.yunke.home.ui.digitalperson;
final class DigitalPersonViewModel$performCancelMergeOperation$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.response.HBScriptInfo $scriptInfo;
    int label;
    final synthetic com.yunke.home.ui.digitalperson.DigitalPersonViewModel this$0;

    public DigitalPersonViewModel$performCancelMergeOperation$1(com.yunke.home.ui.digitalperson.DigitalPersonViewModel p1, com.yunke.home.model.response.HBScriptInfo p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$scriptInfo = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.digitalperson.DigitalPersonViewModel$performCancelMergeOperation$1(this.this$0, this.$scriptInfo, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.digitalperson.DigitalPersonViewModel$performCancelMergeOperation$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        androidx.lifecycle.MutableLiveData v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.model.response.HBScriptInfo v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p6);
                com.yunke.home.ui.digitalperson.DigitalPersonViewModel v6_14 = com.yunke.home.ui.digitalperson.DigitalPersonViewModel.c(this.this$0);
                com.yunke.home.model.response.HBScriptInfo v1_0 = this.$scriptInfo.getId();
                this.label = 1;
                p6 = v6_14.l(v1_0, this);
                if (p6 != v0_0) {
                    if (!((com.yunke.base.model.HttpResult10000) p6).isSuccess()) {
                        androidx.lifecycle.MutableLiveData v0_3 = com.yunke.home.ui.digitalperson.DigitalPersonViewModel.g(this.this$0);
                        com.yunke.home.model.response.HBScriptInfo v1_2 = this.$scriptInfo;
                        com.yunke.home.ui.digitalperson.DigitalPersonViewModel v6_3 = ((com.yunke.base.model.HttpResult10000) p6).getMessage();
                        StringBuilder v3_1 = new StringBuilder();
                        v3_1.append("取消合流失败: ");
                        v3_1.append(v6_3);
                        v0_3.setValue(kotlin.f.a(v1_2, v3_1.toString()));
                        this.this$0.R(1);
                    } else {
                        com.yunke.home.ui.digitalperson.DigitalPersonViewModel.g(this.this$0).setValue(kotlin.f.a(this.$scriptInfo, "已取消合流"));
                        com.yunke.home.ui.digitalperson.DigitalPersonViewModel.h(this.this$0).setValue(d4.a.c(this.$scriptInfo.getId()));
                    }
                } else {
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
        } catch (com.yunke.home.ui.digitalperson.DigitalPersonViewModel v6_12) {
            com.yunke.home.model.response.HBScriptInfo v1_5 = new Object[0];
            timber.log.Timber.a.t(v6_12, "取消合流操作异常", v1_5);
            androidx.lifecycle.MutableLiveData v0_11 = com.yunke.home.ui.digitalperson.DigitalPersonViewModel.g(this.this$0);
            com.yunke.home.model.response.HBScriptInfo v1_6 = this.$scriptInfo;
            com.yunke.home.ui.digitalperson.DigitalPersonViewModel v6_13 = v6_12.getMessage();
            StringBuilder v3_4 = new StringBuilder();
            v3_4.append("操作失败: ");
            v3_4.append(v6_13);
            v0_11.setValue(kotlin.f.a(v1_6, v3_4.toString()));
            this.this$0.R(1);
        }
        return kotlin.l.a;
    }
}
