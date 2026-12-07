package com.yunke.rpa.business.scripts.aiimg;
final class ByAi$findTextAndReturnString$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $clazz;
    final synthetic String $findStr;
    final synthetic String $imageDescription;
    final synthetic boolean $isText;
    final synthetic boolean $needAiImage;
    final synthetic boolean $needPopupCheck;
    final synthetic boolean $needTryFindByClass;
    final synthetic com.yunke.rpa.model.UiObject $parentNode;
    final synthetic boolean $popupCheckFirst;
    final synthetic com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion $queryRegion;
    final synthetic com.yunke.rpa.business.scripts.aiimg.TextMatchMode $textMatchMode;
    final synthetic long $time;
    int label;

    public ByAi$findTextAndReturnString$1(String p1, String p2, com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion p3, boolean p4, long p5, boolean p7, boolean p8, boolean p9, boolean p10, String p11, com.yunke.rpa.model.UiObject p12, com.yunke.rpa.business.scripts.aiimg.TextMatchMode p13, kotlin.coroutines.c p14)
    {
        this.$findStr = p1;
        this.$clazz = p2;
        this.$queryRegion = p3;
        this.$isText = p4;
        this.$time = p5;
        this.$needTryFindByClass = p7;
        this.$needAiImage = p8;
        this.$needPopupCheck = p9;
        this.$popupCheckFirst = p10;
        this.$imageDescription = p11;
        this.$parentNode = p12;
        this.$textMatchMode = p13;
        super(2, p14);
        return;
    }

    public final kotlin.coroutines.c create(Object p16, kotlin.coroutines.c p17)
    {
        return new com.yunke.rpa.business.scripts.aiimg.ByAi$findTextAndReturnString$1(this.$findStr, this.$clazz, this.$queryRegion, this.$isText, this.$time, this.$needTryFindByClass, this.$needAiImage, this.$needPopupCheck, this.$popupCheckFirst, this.$imageDescription, this.$parentNode, this.$textMatchMode, p17);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.aiimg.ByAi$findTextAndReturnString$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p18)
    {
        Object v15 = kotlin.coroutines.intrinsics.a.e();
        IllegalStateException v0_0 = this.label;
        if (v0_0 == null) {
            kotlin.e.b(p18);
            String v2_0 = this.$clazz;
            com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion v3_0 = this.$queryRegion;
            boolean v4_1 = this.$isText;
            long v5_1 = this.$time;
            boolean v7_1 = this.$needTryFindByClass;
            boolean v8_1 = this.$needAiImage;
            boolean v9_1 = this.$needPopupCheck;
            boolean v10_1 = this.$popupCheckFirst;
            String v11_1 = this.$imageDescription;
            com.yunke.rpa.model.UiObject v12_1 = this.$parentNode;
            String v16 = this.$findStr;
            com.yunke.rpa.business.scripts.aiimg.TextMatchMode v13_1 = this.$textMatchMode;
            this.label = 1;
            com.yunke.base.YKAppContext.Companion.getContext();
            IllegalStateException v0_1 = com.yunke.rpa.business.scripts.aiimg.b.a.e(v16, v2_0, v3_0, v4_1, v5_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, this);
            if (v0_1 != v15) {
                return v0_1;
            } else {
                return v15;
            }
        } else {
            if (v0_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.e.b(p18);
                return p18;
            }
        }
    }
}
