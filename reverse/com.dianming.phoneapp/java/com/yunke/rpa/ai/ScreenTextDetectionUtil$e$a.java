package com.yunke.rpa.ai;
final class ScreenTextDetectionUtil$e$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;
    final synthetic String c;
    final synthetic String d;
    final synthetic com.yunke.repository.model.ScreenQueryRegion e;
    final synthetic boolean f;
    final synthetic String g;
    final synthetic boolean h;
    final synthetic com.yunke.rpa.ai.TextMatchMode i;
    final synthetic String j;

    ScreenTextDetectionUtil$e$a(String p1, String p2, String p3, com.yunke.repository.model.ScreenQueryRegion p4, boolean p5, String p6, boolean p7, com.yunke.rpa.ai.TextMatchMode p8, String p9, kotlin.coroutines.Continuation p10)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        this.f = p5;
        this.g = p6;
        this.h = p7;
        this.i = p8;
        this.j = p9;
        super(2, p10);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p12, kotlin.coroutines.Continuation p13)
    {
        return new com.yunke.rpa.ai.ScreenTextDetectionUtil$e$a(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, p13);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.rpa.ai.ScreenTextDetectionUtil$e$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p12)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p12);
            StringBuilder v1_3 = com.yunke.rpa.ai.ScreenTextDetectionUtil.INSTANCE;
            String v12_1 = com.yunke.rpa.ai.ScreenTextDetectionUtil.convertImageToBase64$default(v1_3, this.b, 0, 2, 0);
            if (v12_1 != null) {
                java.util.List v4_3 = kotlin.collections.CollectionsKt.listOf(new com.yunke.repository.model.AiVisionMessageModel("user", kotlin.collections.CollectionsKt.listOf(new com.yunke.repository.model.AiVisionContentModel[] {new com.yunke.repository.model.AiVisionContentModel("text", com.yunke.rpa.ai.ScreenTextDetectionUtil.access$buildQueryPrompt(v1_3, this.d, this.e, this.f, this.g, this.h, this.i, this.c), 0, 4, 0), new com.yunke.repository.model.AiVisionContentModel("image_url", 0, new com.yunke.repository.model.AiVisionImageUrlModel(v12_1), 2, 0)}))));
                com.yunke.repository.model.AiVisionContentItemModel v5_3 = new com.yunke.repository.model.AiVisionContentItemModel(0, 1, 0);
                v5_3.setCompany_code(this.j);
                String v12_10 = com.yunke.common.net.d.witchNewWxz().x("Bearer yk-Kqgo7oWlai8Gdh04nXLFJCqHNlh7UsSsPgCXxKAhQ82TWMdIzh5HyRpo9LwgeWyHqUqsQg2eOcmCMppMZ7MGe6R8gt3HY4rzULtl0TQwl9fcZcJC6xKbKXXLmZHa", new com.yunke.repository.model.AiVisionRequestModel("qwen2.5-vl-instruct", v4_3, v5_3, 0, 8, 0)).execute();
                if (!v12_10.isSuccessful()) {
                    String v0_7 = this.c;
                    String v12_11 = v12_10.code();
                    StringBuilder v1_2 = new StringBuilder();
                    v1_2.append("新AI接口请求失败，错误码：");
                    v1_2.append(v12_11);
                    com.yunke.util.j.a(v0_7, v1_2.toString());
                    return 0;
                } else {
                    String v12_14 = ((com.yunke.repository.model.AiVisionResponseModel) v12_10.body());
                    String v0_8 = this.c;
                    StringBuilder v1_5 = com.yunke.util.GsonUtils.a.d(v12_14);
                    String v2_7 = new StringBuilder();
                    v2_7.append("新AI接口获取坐标成功：");
                    v2_7.append(v1_5);
                    com.yunke.util.j.a(v0_8, v2_7.toString());
                    return v12_14;
                }
            } else {
                com.yunke.util.j.a(this.c, "图片转换base64失败");
                return 0;
            }
        }
    }
}
