package com.yunke.home.ui.digitalperson;
final class DigitalPersonViewModel$performPushOperation$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.response.HBScriptInfo $scriptInfo;
    int label;
    final synthetic com.yunke.home.ui.digitalperson.DigitalPersonViewModel this$0;

    public DigitalPersonViewModel$performPushOperation$1(com.yunke.home.ui.digitalperson.DigitalPersonViewModel p1, com.yunke.home.model.response.HBScriptInfo p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$scriptInfo = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.digitalperson.DigitalPersonViewModel$performPushOperation$1(this.this$0, this.$scriptInfo, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.digitalperson.DigitalPersonViewModel$performPushOperation$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        Integer v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_2 = this.label;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p8);
                androidx.lifecycle.MutableLiveData v8_1 = com.yunke.home.ui.digitalperson.DigitalPersonViewModel.c(this.this$0);
                String v1_1 = this.$scriptInfo.getId();
                this.label = 1;
                p8 = v8_1.h(v1_1, 1, this);
                if (p8 == v0_0) {
                    return v0_0;
                }
            } else {
                if (v1_2 != 1) {
                    kotlin.l v7_3 = new IllegalStateException;
                    v7_3("call to \'resume\' before \'invoke\' with coroutine");
                    throw v7_3;
                } else {
                    kotlin.e.b(p8);
                }
            }
        } catch (androidx.lifecycle.MutableLiveData v8_6) {
            String v1_3 = new Object[0];
            timber.log.Timber.a.t(v8_6, "推流操作异常", v1_3);
            Integer v0_3 = com.yunke.home.ui.digitalperson.DigitalPersonViewModel.g(this.this$0);
            String v1_4 = this.$scriptInfo;
            androidx.lifecycle.MutableLiveData v8_7 = v8_6.getMessage();
            StringBuilder v5_1 = new StringBuilder();
            v5_1.append("启动推流失败: ");
            v5_1.append(v8_7);
            v0_3.setValue(kotlin.f.a(v1_4, v5_1.toString()));
            this.this$0.R(1);
            return kotlin.l.a;
        }
        androidx.lifecycle.MutableLiveData v8_14;
        this.$scriptInfo.getExternal_room_info().setPush_status(3);
        Integer v0_7 = this.$scriptInfo.getExternal_room_info();
        androidx.lifecycle.MutableLiveData v8_11 = ((com.yunke.home.model.response.HBRoomManageResponse) p8).getRoom_id();
        if (v8_11 == null) {
            v8_14 = this.$scriptInfo.getExternal_room_info().getRoom_id();
        } else {
            v8_14 = v8_11.intValue();
        }
        v0_7.setRoom_id(v8_14);
        com.yunke.home.ui.digitalperson.DigitalPersonViewModel.g(this.this$0).setValue(kotlin.f.a(this.$scriptInfo, "推流已启动"));
        com.yunke.home.ui.digitalperson.DigitalPersonViewModel.h(this.this$0).setValue(d4.a.c(this.$scriptInfo.getId()));
        return kotlin.l.a;
    }
}
