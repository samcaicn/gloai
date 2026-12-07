package com.yunke.home.ui.digitalperson;
final class DigitalPersonViewModel$getStreamInfo$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic j4.q $onProgress;
    final synthetic com.yunke.home.model.response.HBScriptInfo $scriptInfo;
    int label;
    final synthetic com.yunke.home.ui.digitalperson.DigitalPersonViewModel this$0;

    public DigitalPersonViewModel$getStreamInfo$1(com.yunke.home.model.response.HBScriptInfo p1, com.yunke.home.ui.digitalperson.DigitalPersonViewModel p2, j4.q p3, kotlin.coroutines.c p4)
    {
        this.$scriptInfo = p1;
        this.this$0 = p2;
        this.$onProgress = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.digitalperson.DigitalPersonViewModel$getStreamInfo$1(this.$scriptInfo, this.this$0, this.$onProgress, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.digitalperson.DigitalPersonViewModel$getStreamInfo$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        Boolean v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_2 = this.label;
        int v2 = 0;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p7);
                Integer v7_1 = this.$scriptInfo.getExternal_room_info().getRoom_id();
                if (v7_1 != null) {
                    String v1_1 = com.yunke.home.ui.digitalperson.DigitalPersonViewModel.c(this.this$0);
                    this.label = 1;
                    p7 = v1_1.f(v7_1, this);
                    if (p7 != v0_0) {
                        Integer v7_5 = ((com.yunke.home.model.response.DigitalStreamInfoData) p7);
                    } else {
                        return v0_0;
                    }
                } else {
                    Boolean v0_1 = new Object[0];
                    timber.log.Timber.a.r("getStreamInfo: roomId 无效", v0_1);
                    return kotlin.l.a;
                }
            } else {
                if (v1_2 != 1) {
                    kotlin.l v6_3 = new IllegalStateException;
                    v6_3("call to \'resume\' before \'invoke\' with coroutine");
                    throw v6_3;
                } else {
                    kotlin.e.b(p7);
                }
            }
        } catch (Integer v7_4) {
            timber.log.Timber.a.s(v7_4);
            v7_5 = 0;
        }
        if (v7_5 != null) {
            Boolean v0_3 = v7_5.getPush_status();
            String v1_4 = com.yunke.home.model.response.StreamPushStatus.INSTANCE.getStatusDescription(v0_3, v7_5.getRoom_id());
            this.$scriptInfo.getExternal_room_info().setRoom_id(v7_5.getRoom_id());
            this.$scriptInfo.getExternal_room_info().setPush_status(v7_5.getPush_status());
            kotlin.l v6_4 = this.$onProgress;
            Integer v7_7 = d4.a.c(v0_3);
            if (v0_3 != null) {
                v2 = 1;
            }
            v6_4.invoke(v7_7, v1_4, d4.a.a(v2));
        }
        return kotlin.l.a;
    }
}
