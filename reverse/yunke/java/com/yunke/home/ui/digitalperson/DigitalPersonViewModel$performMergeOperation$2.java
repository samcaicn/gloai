package com.yunke.home.ui.digitalperson;
final class DigitalPersonViewModel$performMergeOperation$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic j4.l $onCarouselStarted;
    final synthetic j4.p $onProgress;
    final synthetic com.yunke.home.model.response.HBScriptInfo $scriptInfo;
    int label;
    final synthetic com.yunke.home.ui.digitalperson.DigitalPersonViewModel this$0;

    public DigitalPersonViewModel$performMergeOperation$2(com.yunke.home.ui.digitalperson.DigitalPersonViewModel p1, com.yunke.home.model.response.HBScriptInfo p2, j4.l p3, j4.p p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$scriptInfo = p2;
        this.$onCarouselStarted = p3;
        this.$onProgress = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.ui.digitalperson.DigitalPersonViewModel$performMergeOperation$2(this.this$0, this.$scriptInfo, this.$onCarouselStarted, this.$onProgress, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.digitalperson.DigitalPersonViewModel$performMergeOperation$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p13)
    {
        kotlin.Pair v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_6 = this.label;
        try {
            if (v1_6 == null) {
                kotlin.e.b(p13);
                com.yunke.home.ui.digitalperson.DigitalPersonViewModel v13_1 = com.yunke.home.ui.digitalperson.DigitalPersonViewModel.c(this.this$0);
                String v1_3 = this.$scriptInfo.getId();
                this.label = 1;
                p13 = v13_1.j(v1_3, 1, this);
                if (p13 == v0_0) {
                    return v0_0;
                }
            } else {
                if (v1_6 != 1) {
                    kotlin.l v12_3 = new IllegalStateException;
                    v12_3("call to \'resume\' before \'invoke\' with coroutine");
                    throw v12_3;
                } else {
                    kotlin.e.b(p13);
                }
            }
        } catch (kotlin.Pair v0_11) {
            com.yunke.home.ui.digitalperson.DigitalPersonViewModel v13_17 = v0_11;
            timber.log.Timber.a.s(v13_17);
            kotlin.Pair v0_14 = com.yunke.home.ui.digitalperson.DigitalPersonViewModel.g(this.this$0);
            String v1_7 = this.$scriptInfo;
            com.yunke.home.ui.digitalperson.DigitalPersonViewModel v13_18 = v13_17.getMessage();
            com.yunke.home.ui.digitalperson.DigitalPersonViewModel v5_1 = new StringBuilder();
            v5_1.append("操作失败: ");
            v5_1.append(v13_18);
            v0_14.setValue(kotlin.f.a(v1_7, v5_1.toString()));
            this.this$0.R(1);
            return kotlin.l.a;
        }
        if (!((com.yunke.base.model.HttpResult10000) p13).isSuccess()) {
            kotlin.Pair v0_17 = com.yunke.home.ui.digitalperson.DigitalPersonViewModel.g(this.this$0);
            String v1_8 = this.$scriptInfo;
            com.yunke.home.ui.digitalperson.DigitalPersonViewModel v13_22 = ((com.yunke.base.model.HttpResult10000) p13).getMessage();
            com.yunke.home.ui.digitalperson.DigitalPersonViewModel v5_3 = new StringBuilder();
            v5_3.append("启动合成失败: ");
            v5_3.append(v13_22);
            v0_17.setValue(kotlin.f.a(v1_8, v5_3.toString()));
            this.this$0.R(1);
        } else {
            com.yunke.home.ui.digitalperson.DigitalPersonViewModel v13_29;
            com.yunke.home.ui.digitalperson.DigitalPersonViewModel v13_28 = ((com.yunke.home.model.response.HBRoomManageResponse) ((com.yunke.base.model.HttpResult10000) p13).getData()).getRoom_id();
            if (v13_28 == null) {
                v13_29 = 0;
            } else {
                v13_29 = v13_28.intValue();
            }
            if (v13_29 != null) {
                com.yunke.home.ui.digitalperson.DigitalPersonViewModel.g(this.this$0).setValue(kotlin.f.a(this.$scriptInfo, "合成任务已启动"));
                this.$scriptInfo.getExternal_room_info().setRoom_id(v13_29);
                this.$onProgress.invoke(this.$scriptInfo, d4.a.a(0));
                com.yunke.home.ui.digitalperson.DigitalPersonViewModel v5_5 = this.this$0;
                com.yunke.home.model.response.HBScriptInfo v6_1 = this.$scriptInfo;
                com.yunke.home.ui.digitalperson.DigitalPersonViewModel.M(v5_5, v6_1, 0, new com.yunke.home.ui.digitalperson.DigitalPersonViewModel$performMergeOperation$2$1(v6_1, this.$onProgress, v5_5), 2, 0);
            } else {
                if (!com.yunke.home.ui.digitalperson.DigitalPersonViewModel.m(this.this$0, this.$scriptInfo)) {
                    com.yunke.home.ui.digitalperson.DigitalPersonViewModel.g(this.this$0).setValue(kotlin.f.a(this.$scriptInfo, "启动合成失败: 未获取到房间ID"));
                    this.this$0.R(1);
                } else {
                    com.yunke.home.ui.digitalperson.DigitalPersonViewModel.g(this.this$0).setValue(kotlin.f.a(this.$scriptInfo, "脚本生成中"));
                    this.$onCarouselStarted.invoke(this.$scriptInfo);
                }
                this = kotlin.l.a;
                return this;
            }
        }
        return kotlin.l.a;
    }
}
