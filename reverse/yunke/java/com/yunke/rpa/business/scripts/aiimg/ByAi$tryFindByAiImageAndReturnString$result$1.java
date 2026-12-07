package com.yunke.rpa.business.scripts.aiimg;
final class ByAi$tryFindByAiImageAndReturnString$result$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic android.content.Context $context;
    final synthetic String $findStr;
    final synthetic String $imageDescription;
    final synthetic boolean $needPopupCheck;
    final synthetic boolean $popupCheckFirst;
    final synthetic com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion $queryRegion;
    final synthetic com.yunke.rpa.business.scripts.aiimg.TextMatchMode $textMatchMode;
    int label;

    public ByAi$tryFindByAiImageAndReturnString$result$1(android.content.Context p1, String p2, com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion p3, boolean p4, boolean p5, String p6, com.yunke.rpa.business.scripts.aiimg.TextMatchMode p7, kotlin.coroutines.c p8)
    {
        this.$context = p1;
        this.$findStr = p2;
        this.$queryRegion = p3;
        this.$needPopupCheck = p4;
        this.$popupCheckFirst = p5;
        this.$imageDescription = p6;
        this.$textMatchMode = p7;
        super(2, p8);
        return;
    }

    public final kotlin.coroutines.c create(Object p10, kotlin.coroutines.c p11)
    {
        return new com.yunke.rpa.business.scripts.aiimg.ByAi$tryFindByAiImageAndReturnString$result$1(this.$context, this.$findStr, this.$queryRegion, this.$needPopupCheck, this.$popupCheckFirst, this.$imageDescription, this.$textMatchMode, p11);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.aiimg.ByAi$tryFindByAiImageAndReturnString$result$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.business.scripts.aiimg.b v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p11);
            android.content.Context v2_1 = this.$context;
            String v3 = this.$findStr;
            com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion v4 = this.$queryRegion;
            boolean v5 = this.$needPopupCheck;
            boolean v6 = this.$popupCheckFirst;
            String v7 = this.$imageDescription;
            com.yunke.rpa.business.scripts.aiimg.TextMatchMode v8 = this.$textMatchMode;
            this.label = 1;
            IllegalStateException v10_1 = com.yunke.rpa.business.scripts.aiimg.b.a.b(v2_1, v3, v4, v5, v6, v7, v8, this);
            if (v10_1 != v0) {
                return v10_1;
            } else {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                IllegalStateException v10_2 = new IllegalStateException;
                v10_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v10_2;
            } else {
                kotlin.e.b(p11);
                return p11;
            }
        }
    }
}
