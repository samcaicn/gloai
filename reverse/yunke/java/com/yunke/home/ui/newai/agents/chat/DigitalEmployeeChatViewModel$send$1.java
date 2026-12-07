package com.yunke.home.ui.newai.agents.chat;
final class DigitalEmployeeChatViewModel$send$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $input;
    int label;
    final synthetic com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatViewModel this$0;

    public DigitalEmployeeChatViewModel$send$1(com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatViewModel p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$input = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatViewModel$send$1(this.this$0, this.$input, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatViewModel$send$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        androidx.lifecycle.MutableLiveData v0_0 = kotlin.coroutines.intrinsics.a.e();
        java.util.ArrayList v1_3 = this.label;
        try {
            if (v1_3 == null) {
                kotlin.e.b(p8);
                Boolean v8_13 = com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatViewModel.d(this.this$0);
                java.util.ArrayList v1_4 = new com.yunke.home.model.request.DigitalEmployeeChatRequest(com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatViewModel.a(this.this$0), kotlin.text.StringsKt__StringsKt.T0(this.$input).toString(), com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatViewModel.c(this.this$0));
                this.label = 1;
                p8 = v8_13.e(v1_4, this);
                if (p8 != v0_0) {
                    com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatViewModel.h(this.this$0, ((com.yunke.home.model.response.DigitalEmployeeChatData) p8).getResponseId());
                    androidx.lifecycle.MutableLiveData v0_11 = ((java.util.List) com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatViewModel.g(this.this$0).getValue());
                    if (v0_11 == null) {
                        v0_11 = kotlin.collections.o.j();
                    }
                    androidx.lifecycle.MutableLiveData v0_12 = kotlin.collections.CollectionsKt___CollectionsKt.H0(v0_11);
                    if ((kotlin.collections.CollectionsKt___CollectionsKt.n0(v0_12) instanceof com.yunke.home.ui.newai.agents.chat.a$b)) {
                        v0_12.remove((v0_12.size() - 1));
                    }
                    v0_12.add(new com.yunke.home.ui.newai.agents.chat.a$a(((com.yunke.home.model.response.DigitalEmployeeChatData) p8).getText(), com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatViewModel.b(this.this$0).incrementAndGet()));
                    com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatViewModel.g(this.this$0).setValue(new java.util.ArrayList(v0_12));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_3 != 1) {
                    kotlin.l v7_6 = new IllegalStateException;
                    v7_6("call to \'resume\' before \'invoke\' with coroutine");
                    throw v7_6;
                } else {
                    kotlin.e.b(p8);
                }
            }
        } catch (Boolean v8_9) {
            long v4_5 = new Object[0];
            timber.log.Timber.a.t(v8_9, "digitalEmployeeChat failed", v4_5);
            androidx.lifecycle.MutableLiveData v0_15 = com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatViewModel.e(this.this$0);
            Boolean v8_10 = v8_9.getMessage();
            if (v8_10 == null) {
                v8_10 = "对话失败";
            }
            v0_15.setValue(v8_10);
            Boolean v8_15 = ((java.util.List) com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatViewModel.g(this.this$0).getValue());
            if (v8_15 == null) {
                v8_15 = kotlin.collections.o.j();
            }
            Boolean v8_16 = kotlin.collections.CollectionsKt___CollectionsKt.H0(v8_15);
            if ((kotlin.collections.CollectionsKt___CollectionsKt.n0(v8_16) instanceof com.yunke.home.ui.newai.agents.chat.a$b)) {
                v8_16.remove((v8_16.size() - 1));
            }
            com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatViewModel.g(this.this$0).setValue(new java.util.ArrayList(v8_16));
        } catch (Boolean v8_1) {
            com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatViewModel.f(this.this$0).setValue(d4.a.a(0));
            throw v8_1;
        }
        com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatViewModel.f(this.this$0).setValue(d4.a.a(0));
        return kotlin.l.a;
    }
}
