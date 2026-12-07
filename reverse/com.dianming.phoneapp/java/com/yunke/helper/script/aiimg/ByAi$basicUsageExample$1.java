package com.yunke.helper.script.aiimg;
final class ByAi$basicUsageExample$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic android.content.Context $context;
    final synthetic String $findStr;
    int label;

    ByAi$basicUsageExample$1(String p1, android.content.Context p2, kotlin.coroutines.Continuation p3)
    {
        this.$findStr = p1;
        this.$context = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.script.aiimg.ByAi$basicUsageExample$1(this.$findStr, this.$context, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.aiimg.ByAi$basicUsageExample$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p14)
    {
        String v0_2;
        Object v12 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v0_1 = this.label;
        try {
            if (v0_1 == null) {
                kotlin.ResultKt.throwOnFailure(p14);
                String v8 = com.yunke.login.l0.D().getCompanyCode();
                StringBuilder v3_0 = this.$findStr;
                String v2_1 = this.$context;
                String v6 = com.yunke.helper.script.Script.a.n();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8, "companyCode");
                this.label = 1;
                v0_2 = com.yunke.rpa.ai.ScreenTextDetectionUtil.findTextOnScreen$default(com.yunke.rpa.ai.ScreenTextDetectionUtil.INSTANCE, v3_0, v2_1, 0, 0, 0, v6, 0, v8, this, 92, 0);
                if (v0_2 != v12) {
                    String v0_5 = ((java.util.List) v0_2);
                    if ((v0_5 == null) || (v0_5.isEmpty())) {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "未找到指定文字");
                    } else {
                        String v0_9 = ((com.yunke.repository.model.TextNetItemModel) v0_5.get(0));
                        if (v0_9 != null) {
                            String v1_7 = com.yunke.helper.script.Script.a.n();
                            String v2_2 = v0_9.getContent();
                            String v0_10 = v0_9.getBbox();
                            StringBuilder v3_3 = new StringBuilder();
                            v3_3.append("找到文字：");
                            v3_3.append(v2_2);
                            v3_3.append("，坐标：");
                            v3_3.append(v0_10);
                            com.yunke.util.j.a(v1_7, v3_3.toString());
                        }
                    }
                } else {
                    return v12;
                }
            } else {
                if (v0_1 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p14);
                    v0_2 = p14;
                }
            }
        } catch (String v0_13) {
            String v1_9 = com.yunke.helper.script.Script.a.n();
            String v0_14 = v0_13.getMessage();
            String v2_5 = new StringBuilder();
            v2_5.append("查找文字异常：");
            v2_5.append(v0_14);
            com.yunke.util.j.c(v1_9, v2_5.toString());
        }
        return kotlin.Unit.INSTANCE;
    }
}
