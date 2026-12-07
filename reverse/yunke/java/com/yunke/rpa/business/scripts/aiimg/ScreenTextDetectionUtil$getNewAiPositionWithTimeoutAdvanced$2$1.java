package com.yunke.rpa.business.scripts.aiimg;
final class ScreenTextDetectionUtil$getNewAiPositionWithTimeoutAdvanced$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic android.graphics.Bitmap $bitmap;
    final synthetic String $companyCode;
    final synthetic String $findStr;
    final synthetic String $imageDescription;
    final synthetic boolean $needPopupCheck;
    final synthetic boolean $popupCheckFirst;
    final synthetic String $precomputedBase64;
    final synthetic com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion $queryRegion;
    final synthetic String $tag;
    final synthetic com.yunke.rpa.business.scripts.aiimg.TextMatchMode $textMatchMode;
    int label;

    public ScreenTextDetectionUtil$getNewAiPositionWithTimeoutAdvanced$2$1(String p1, android.graphics.Bitmap p2, String p3, String p4, com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion p5, boolean p6, String p7, boolean p8, com.yunke.rpa.business.scripts.aiimg.TextMatchMode p9, String p10, kotlin.coroutines.c p11)
    {
        this.$precomputedBase64 = p1;
        this.$bitmap = p2;
        this.$tag = p3;
        this.$findStr = p4;
        this.$queryRegion = p5;
        this.$needPopupCheck = p6;
        this.$imageDescription = p7;
        this.$popupCheckFirst = p8;
        this.$textMatchMode = p9;
        this.$companyCode = p10;
        super(2, p11);
        return;
    }

    public final kotlin.coroutines.c create(Object p13, kotlin.coroutines.c p14)
    {
        return new com.yunke.rpa.business.scripts.aiimg.ScreenTextDetectionUtil$getNewAiPositionWithTimeoutAdvanced$2$1(this.$precomputedBase64, this.$bitmap, this.$tag, this.$findStr, this.$queryRegion, this.$needPopupCheck, this.$imageDescription, this.$popupCheckFirst, this.$textMatchMode, this.$companyCode, p14);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.aiimg.ScreenTextDetectionUtil$getNewAiPositionWithTimeoutAdvanced$2$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p15)
    {
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_6 = this.label;
        try {
            if (v1_6 == null) {
                kotlin.e.b(p15);
                Object v15_8 = this.$precomputedBase64;
                if (v15_8 == null) {
                    v15_8 = ((String) com.yunke.rpa.business.scripts.aiimg.d.l(this.$bitmap, "ai图像识别").component1());
                }
                if (v15_8 != null) {
                    java.util.List v8_2 = kotlin.collections.n.e(new com.yunke.rpa.business.scripts.aiimg.model.AiVisionMessageModel("user", kotlin.collections.o.m(new com.yunke.rpa.business.scripts.aiimg.model.AiVisionContentModel[] {new com.yunke.rpa.business.scripts.aiimg.model.AiVisionContentModel("text", com.yunke.rpa.business.scripts.aiimg.d.g(this.$findStr, this.$queryRegion, this.$needPopupCheck, this.$imageDescription, this.$popupCheckFirst, this.$textMatchMode, this.$tag), 0, 4, 0), new com.yunke.rpa.business.scripts.aiimg.model.AiVisionContentModel("image_url", 0, new com.yunke.rpa.business.scripts.aiimg.model.AiVisionImageUrlModel(v15_8), 2, 0)}))));
                    com.yunke.rpa.business.scripts.aiimg.model.AiVisionContentItemModel v9_5 = new com.yunke.rpa.business.scripts.aiimg.model.AiVisionContentItemModel(0, 1, 0);
                    v9_5.setCompany_code(this.$companyCode);
                    com.yunke.rpa.business.scripts.aiimg.model.AiVisionRequestModel v6_4 = new com.yunke.rpa.business.scripts.aiimg.model.AiVisionRequestModel("qwen2.5-vl-instruct", v8_2, v9_5, 0, 8, 0);
                    Object v15_13 = timber.log.Timber.a.v(this.$tag);
                    String v1_9 = com.blankj.utilcode.util.i.g(v6_4);
                    Object[] v5_5 = new StringBuilder();
                    v5_5.append("新AI接口获取请求：");
                    v5_5.append(v1_9);
                    Object[] v5_6 = new Object[0];
                    v15_13.a(v5_5.toString(), v5_6);
                    this.label = 1;
                    p15 = ((com.yunke.rpa.data.g) com.yunke.rpa.business.scripts.aiimg.d.b.getValue()).a(v6_4, this);
                    if (p15 == v0_0) {
                        return v0_0;
                    }
                } else {
                    Object v15_18 = new Object[0];
                    timber.log.Timber.a.v(this.$tag).a("图片转换base64失败", v15_18);
                    return 0;
                }
            } else {
                if (v1_6 != 1) {
                    timber.log.Timber$b v14_5 = new IllegalStateException;
                    v14_5("call to \'resume\' before \'invoke\' with coroutine");
                    throw v14_5;
                } else {
                    kotlin.e.b(p15);
                }
            }
        } catch (Object[] v0_1) {
            Object v15_1 = v0_1;
            timber.log.Timber$b v14_2 = timber.log.Timber.a.v(this.$tag);
            Object v15_2 = v15_1.getMessage();
            Object[] v0_4 = new StringBuilder();
            v0_4.append("新AI接口请求失败，错误码：");
            v0_4.append(v15_2);
            Object[] v0_5 = new Object[0];
            v14_2.a(v0_4.toString(), v0_5);
            return 0;
        }
        Object[] v0_7 = timber.log.Timber.a.v(this.$tag);
        String v1_3 = com.blankj.utilcode.util.i.g(((com.yunke.rpa.business.scripts.aiimg.model.AiVisionResponseModel) p15));
        Object[] v2_1 = new StringBuilder();
        v2_1.append("新AI接口获取坐标成功：");
        v2_1.append(v1_3);
        Object[] v2_2 = new Object[0];
        v0_7.a(v2_1.toString(), v2_2);
        return ((com.yunke.rpa.business.scripts.aiimg.model.AiVisionResponseModel) p15);
    }
}
