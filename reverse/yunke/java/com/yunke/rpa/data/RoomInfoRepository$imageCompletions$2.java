package com.yunke.rpa.data;
final class RoomInfoRepository$imageCompletions$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic android.graphics.Bitmap $bitmap;
    final synthetic String $promptText;
    int label;
    final synthetic com.yunke.rpa.data.h this$0;

    public RoomInfoRepository$imageCompletions$2(android.graphics.Bitmap p1, String p2, com.yunke.rpa.data.h p3, kotlin.coroutines.c p4)
    {
        this.$bitmap = p1;
        this.$promptText = p2;
        this.this$0 = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.rpa.data.RoomInfoRepository$imageCompletions$2(this.$bitmap, this.$promptText, this.this$0, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.data.RoomInfoRepository$imageCompletions$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p14)
    {
        boolean v0_0 = kotlin.coroutines.intrinsics.a.e();
        java.util.List v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p14);
                Object v14_15;
                if (this.$bitmap.getWidth() > 1000) {
                    Object v14_20 = Math.min((1148846080 / ((float) this.$bitmap.getWidth())), (1148846080 / ((float) this.$bitmap.getHeight())));
                    v14_15 = android.graphics.Bitmap.createScaledBitmap(this.$bitmap, ((int) (((float) this.$bitmap.getWidth()) * v14_20)), ((int) (((float) this.$bitmap.getHeight()) * v14_20)), 1);
                } else {
                    if (this.$bitmap.getHeight() <= 1000) {
                        v14_15 = this.$bitmap;
                    } else {
                    }
                }
                java.util.List v1_9 = com.yunke.base.utils.e.a(v14_15);
                if (v1_9.length() != 0) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v14_15, this.$bitmap)) {
                        v14_15.recycle();
                    }
                    com.yunke.rpa.business.scripts.aiimg.model.AiVisionRequestModel v4_12 = this.$promptText;
                    if (v4_12.length() == 0) {
                        v4_12 = "返回图片中的数据，输出要求：\n1. 只返回标准 JSON，无任何其他文本\n2. 格式必须合法，可直接被 JSON.parse 解析\n3. 字段名使用英文双引号";
                    }
                    Object v14_27;
                    java.util.List v6_3 = kotlin.collections.n.e(new com.yunke.rpa.business.scripts.aiimg.model.AiVisionMessageModel("user", kotlin.collections.o.m(new com.yunke.rpa.business.scripts.aiimg.model.AiVisionContentModel[] {new com.yunke.rpa.business.scripts.aiimg.model.AiVisionContentModel("text", v4_12, 0, 4, 0), new com.yunke.rpa.business.scripts.aiimg.model.AiVisionContentModel("image_url", 0, new com.yunke.rpa.business.scripts.aiimg.model.AiVisionImageUrlModel(v1_9), 2, 0)}))));
                    com.yunke.rpa.business.scripts.aiimg.model.AiVisionContentItemModel v7_4 = new com.yunke.rpa.business.scripts.aiimg.model.AiVisionContentItemModel(0, 1, 0);
                    Object v14_25 = com.yunke.base.data.d.a.l();
                    if (v14_25 == null) {
                        v14_27 = "";
                    } else {
                        v14_27 = v14_25.getCompany();
                        if (v14_27 == null) {
                        }
                    }
                    v7_4.setCompany_code(v14_27);
                    com.yunke.rpa.business.scripts.aiimg.model.AiVisionRequestModel v4_0 = new com.yunke.rpa.business.scripts.aiimg.model.AiVisionRequestModel("qwen2.5-vl-instruct", v6_3, v7_4, 0, 8, 0);
                    Object v14_4 = ((com.yunke.rpa.data.c) this.this$0.a.getValue());
                    this.label = 1;
                    p14 = v14_4.b(v4_0, this);
                    if (p14 == v0_0) {
                        return v0_0;
                    }
                } else {
                    return 0;
                }
            } else {
                if (v1_1 != 1) {
                    String v13_1 = new IllegalStateException;
                    v13_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v13_1;
                } else {
                    kotlin.e.b(p14);
                }
            }
        } catch (boolean v0_3) {
            timber.log.Timber.a.s(v0_3);
            return 0;
        }
        boolean v0_1;
        if (((com.yunke.rpa.business.scripts.aiimg.model.AiVisionResponseModel) p14) == null) {
            v0_1 = 0;
        } else {
            v0_1 = ((com.yunke.rpa.business.scripts.aiimg.model.AiVisionResponseModel) p14).getChoices();
        }
        if (v0_1) {
            if (!v0_1.isEmpty()) {
                Object v14_12;
                kotlin.jvm.internal.Intrinsics.checkNotNull(((com.yunke.rpa.business.scripts.aiimg.model.AiVisionResponseModel) p14));
                Object v14_10 = ((com.yunke.rpa.business.scripts.aiimg.model.AiVisionChoiceModel) kotlin.collections.CollectionsKt___CollectionsKt.d0(((com.yunke.rpa.business.scripts.aiimg.model.AiVisionResponseModel) p14).getChoices()));
                if (v14_10 == null) {
                    v14_12 = 0;
                } else {
                    Object v14_11 = v14_10.getMessage();
                    if (v14_11 == null) {
                    } else {
                        v14_12 = v14_11.getContent();
                    }
                }
                this.this$0.getClass();
                return com.yunke.rpa.data.h.r(v14_12);
            } else {
            }
        }
        return 0;
    }
}
