package com.yunke.helper.script.aiimg;
final class ByAi$findTextBase$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic String $clazz;
    final synthetic boolean $clickParent;
    final synthetic com.yunke.helper.ui.UiTestActivity$ClickStrategy $clickStrategy;
    final synthetic String $findStr;
    final synthetic boolean $hideCancelWindow;
    final synthetic String $imageDescription;
    final synthetic boolean $isQW;
    final synthetic boolean $isText;
    final synthetic boolean $isWx;
    final synthetic boolean $needAiImage;
    final synthetic boolean $needClick;
    final synthetic boolean $needPopupCheck;
    final synthetic boolean $needTryFindByClass;
    final synthetic boolean $needVerify;
    final synthetic String $page;
    final synthetic com.yunke.rpa.uni.UiObject $parentNode;
    final synthetic boolean $popupCheckFirst;
    final synthetic com.yunke.repository.model.ScreenQueryRegion $queryRegion;
    final synthetic boolean $saveClickPoint;
    final synthetic com.yunke.rpa.ai.TextMatchMode $textMatchMode;
    final synthetic long $time;
    int label;

    ByAi$findTextBase$1(String p1, String p2, com.yunke.repository.model.ScreenQueryRegion p3, boolean p4, long p5, boolean p7, boolean p8, boolean p9, boolean p10, boolean p11, boolean p12, String p13, com.yunke.rpa.uni.UiObject p14, boolean p15, com.yunke.rpa.ai.TextMatchMode p16, boolean p17, boolean p18, com.yunke.helper.ui.UiTestActivity$ClickStrategy p19, boolean p20, String p21, boolean p22, kotlin.coroutines.Continuation p23)
    {
        this.$findStr = p1;
        this.$clazz = p2;
        this.$queryRegion = p3;
        this.$isText = p4;
        this.$time = p5;
        this.$needVerify = p7;
        this.$needPopupCheck = p8;
        this.$needTryFindByClass = p9;
        this.$needClick = p10;
        this.$popupCheckFirst = p11;
        this.$needAiImage = p12;
        this.$imageDescription = p13;
        this.$parentNode = p14;
        this.$clickParent = p15;
        this.$textMatchMode = p16;
        this.$isWx = p17;
        this.$isQW = p18;
        this.$clickStrategy = p19;
        this.$saveClickPoint = p20;
        this.$page = p21;
        this.$hideCancelWindow = p22;
        super(2, p23);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p26, kotlin.coroutines.Continuation p27)
    {
        com.yunke.helper.script.aiimg.ByAi$findTextBase$1 v0 = this;
        return new com.yunke.helper.script.aiimg.ByAi$findTextBase$1(this.$findStr, this.$clazz, this.$queryRegion, this.$isText, this.$time, this.$needVerify, this.$needPopupCheck, this.$needTryFindByClass, this.$needClick, this.$popupCheckFirst, this.$needAiImage, this.$imageDescription, this.$parentNode, v0.$clickParent, v0.$textMatchMode, v0.$isWx, v0.$isQW, v0.$clickStrategy, v0.$saveClickPoint, v0.$page, v0.$hideCancelWindow, p27);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.aiimg.ByAi$findTextBase$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p27)
    {
        IllegalStateException v1_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_1 = this.label;
        if (v2_1 == null) {
            kotlin.ResultKt.throwOnFailure(p27);
            String v2_0 = this.$findStr;
            com.yunke.repository.model.ScreenQueryRegion v4_0 = this.$queryRegion;
            boolean v5_1 = this.$isText;
            long v6_1 = this.$time;
            boolean v8_1 = this.$needVerify;
            boolean v9_1 = this.$needPopupCheck;
            boolean v10_1 = this.$needTryFindByClass;
            boolean v11_1 = this.$needClick;
            boolean v12_1 = this.$popupCheckFirst;
            boolean v13_1 = this.$needAiImage;
            boolean v16_0 = v1_0;
            String v14_1 = this.$imageDescription;
            com.yunke.rpa.ai.TextMatchMode v17_0 = this.$clazz;
            com.yunke.rpa.uni.UiObject v15_1 = this.$parentNode;
            String v3_0 = this.$clickParent;
            boolean v19_0 = this.$textMatchMode;
            com.yunke.helper.ui.UiTestActivity$ClickStrategy v20_0 = this.$isWx;
            boolean v21_0 = this.$isQW;
            String v22_0 = this.$clickStrategy;
            boolean v23_0 = this.$saveClickPoint;
            com.yunke.helper.script.aiimg.ByAi$findTextBase$1 v24_0 = this.$page;
            boolean v25 = this.$hideCancelWindow;
            this.label = 1;
            Object v0_1 = v16_0;
            IllegalStateException v1_10 = com.yunke.helper.script.aiimg.ByAi.INSTANCE.findTextBaseSuspend(v2_0, v17_0, v4_0, v5_1, v6_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v3_0, v19_0, v20_0, v21_0, v22_0, v23_0, v24_0, v25, this);
            if (v1_10 != v0_1) {
                return v1_10;
            } else {
                return v0_1;
            }
        } else {
            if (v2_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p27);
                return p27;
            }
        }
    }
}
