package com.yunke.rpa.business.newinteraction;
final class NewInteractionService$remoteRuleChangeManager$1 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.rpa.business.newinteraction.c this$0;

    public NewInteractionService$remoteRuleChangeManager$1(com.yunke.rpa.business.newinteraction.c p1)
    {
        this.this$0 = p1;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.l.a;
    }

    public final void invoke()
    {
        com.yunke.api.rpa.model.CommonInteractionRule v0_1 = this.this$0.d;
        v0_1.getClass();
        timber.log.Timber$a v1 = timber.log.Timber.a;
        int v3_0 = new Object[0];
        v1.a("规则变更", v3_0);
        com.yunke.api.rpa.model.CommonInteractionRule v0_9 = v0_1.j;
        if (v0_9 != null) {
            com.yunke.api.rpa.model.CommonInteractionRule v6_0 = v0_9.e;
            if (v6_0 != null) {
                kotlinx.coroutines.u1$a.b(v6_0, 0, 1, 0);
            }
            com.yunke.api.rpa.model.CommonInteractionRule v6_1 = v0_9.d;
            if (v6_1 != null) {
                kotlinx.coroutines.u1$a.b(v6_1, 0, 1, 0);
            }
            com.yunke.api.rpa.model.CommonInteractionRule v6_3 = v0_9.c.getDurationRule();
            if (v6_3 != null) {
                v0_9.b(v6_3);
            }
            com.yunke.api.rpa.model.CommonInteractionRule v6_5 = v0_9.c.getBeforeCloseRule();
            if (v6_5 != null) {
                v0_9.a(v6_5);
            }
        }
        com.yunke.rpa.business.newinteraction.producer.k v7_2 = this.this$0.c;
        v7_2.getClass();
        com.yunke.api.rpa.model.CommonInteractionRule v0_2 = new Object[0];
        v1.a("规则变更", v0_2);
        com.yunke.rpa.business.newinteraction.producer.k v7_3 = v7_2.i;
        if (v7_3 != null) {
            com.yunke.api.rpa.model.CommonInteractionRule v0_3 = v7_3.e;
            if (v0_3 != null) {
                kotlinx.coroutines.u1$a.b(v0_3, 0, 1, 0);
            }
            com.yunke.api.rpa.model.CommonInteractionRule v0_4 = v7_3.d;
            if (v0_4 != null) {
                kotlinx.coroutines.u1$a.b(v0_4, 0, 1, 0);
            }
            com.yunke.api.rpa.model.CommonInteractionRule v0_6 = v7_3.c.getDurationRule();
            if (v0_6 != null) {
                v7_3.b(v0_6);
            }
            com.yunke.api.rpa.model.CommonInteractionRule v0_8 = v7_3.c.getBeforeCloseRule();
            if (v0_8 != null) {
                v7_3.a(v0_8);
            }
        }
        return;
    }
}
