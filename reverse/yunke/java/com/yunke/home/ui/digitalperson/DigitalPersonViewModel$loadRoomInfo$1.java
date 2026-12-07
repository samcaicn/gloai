package com.yunke.home.ui.digitalperson;
final class DigitalPersonViewModel$loadRoomInfo$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.digitalperson.DigitalPersonViewModel this$0;

    public DigitalPersonViewModel$loadRoomInfo$1(com.yunke.home.ui.digitalperson.DigitalPersonViewModel p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.digitalperson.DigitalPersonViewModel$loadRoomInfo$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.digitalperson.DigitalPersonViewModel$loadRoomInfo$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p4);
                com.android.lib.base.data.Resource v4_7 = com.yunke.home.ui.digitalperson.DigitalPersonViewModel.c(this.this$0);
                this.label = 1;
                p4 = v4_7.c(this);
                if (p4 != v0_0) {
                    com.yunke.home.ui.digitalperson.DigitalPersonViewModel.i(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(((com.yunke.home.model.response.HBRoomInfo) p4)));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v3_1 = new IllegalStateException;
                    v3_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v3_1;
                } else {
                    kotlin.e.b(p4);
                }
            }
        } catch (com.android.lib.base.data.Resource v4_2) {
            Object[] v1_2 = new Object[0];
            timber.log.Timber.a.t(v4_2, "获取房间信息异常", v1_2);
            com.yunke.home.ui.digitalperson.DigitalPersonViewModel.i(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v4_2));
        }
        return kotlin.l.a;
    }
}
