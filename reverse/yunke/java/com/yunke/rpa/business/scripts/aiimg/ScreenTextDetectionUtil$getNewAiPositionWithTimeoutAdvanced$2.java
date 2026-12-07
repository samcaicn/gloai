package com.yunke.rpa.business.scripts.aiimg;
final class ScreenTextDetectionUtil$getNewAiPositionWithTimeoutAdvanced$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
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

    public ScreenTextDetectionUtil$getNewAiPositionWithTimeoutAdvanced$2(String p1, android.graphics.Bitmap p2, String p3, String p4, com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion p5, boolean p6, String p7, boolean p8, com.yunke.rpa.business.scripts.aiimg.TextMatchMode p9, String p10, kotlin.coroutines.c p11)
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
        return new com.yunke.rpa.business.scripts.aiimg.ScreenTextDetectionUtil$getNewAiPositionWithTimeoutAdvanced$2(this.$precomputedBase64, this.$bitmap, this.$tag, this.$findStr, this.$queryRegion, this.$needPopupCheck, this.$imageDescription, this.$popupCheckFirst, this.$textMatchMode, this.$companyCode, p14);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.aiimg.ScreenTextDetectionUtil$getNewAiPositionWithTimeoutAdvanced$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p17)
    {
        String v1_0 = kotlin.coroutines.intrinsics.a.e();
        kotlinx.coroutines.h0 v2_0 = this.label;
        if (v2_0 == null) {
            kotlin.e.b(p17);
            kotlinx.coroutines.h0 v2_1 = kotlinx.coroutines.x0.b();
            com.yunke.rpa.business.scripts.aiimg.ScreenTextDetectionUtil$getNewAiPositionWithTimeoutAdvanced$2$1 v4_0 = new com.yunke.rpa.business.scripts.aiimg.ScreenTextDetectionUtil$getNewAiPositionWithTimeoutAdvanced$2$1(this.$precomputedBase64, this.$bitmap, this.$tag, this.$findStr, this.$queryRegion, this.$needPopupCheck, this.$imageDescription, this.$popupCheckFirst, this.$textMatchMode, this.$companyCode, 0);
            this.label = 1;
            IllegalStateException v0_1 = kotlinx.coroutines.g.e(v2_1, v4_0, this);
            if (v0_1 != v1_0) {
                return v0_1;
            } else {
                return v1_0;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.e.b(p17);
                return p17;
            }
        }
    }
}
