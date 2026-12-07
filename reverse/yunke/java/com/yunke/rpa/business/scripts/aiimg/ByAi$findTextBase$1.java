package com.yunke.rpa.business.scripts.aiimg;
final class ByAi$findTextBase$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $clazz;
    final synthetic boolean $clickParent;
    final synthetic String $findStr;
    final synthetic String $imageDescription;
    final synthetic boolean $isText;
    final synthetic boolean $needAiImage;
    final synthetic boolean $needClick;
    final synthetic boolean $needPopupCheck;
    final synthetic boolean $needTryFindByClass;
    final synthetic boolean $needVerify;
    final synthetic com.yunke.rpa.model.UiObject $parentNode;
    final synthetic boolean $popupCheckFirst;
    final synthetic com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion $queryRegion;
    final synthetic com.yunke.rpa.business.scripts.aiimg.TextMatchMode $textMatchMode;
    final synthetic long $time;
    int label;

    public ByAi$findTextBase$1(String p1, String p2, com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion p3, boolean p4, long p5, boolean p7, boolean p8, boolean p9, boolean p10, boolean p11, boolean p12, String p13, com.yunke.rpa.model.UiObject p14, boolean p15, com.yunke.rpa.business.scripts.aiimg.TextMatchMode p16, kotlin.coroutines.c p17)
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
        super(2, p17);
        return;
    }

    public final kotlin.coroutines.c create(Object p19, kotlin.coroutines.c p20)
    {
        com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBase$1 v0_0 = this;
        return new com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBase$1(v0_0.$findStr, v0_0.$clazz, v0_0.$queryRegion, v0_0.$isText, v0_0.$time, v0_0.$needVerify, v0_0.$needPopupCheck, v0_0.$needTryFindByClass, v0_0.$needClick, v0_0.$popupCheckFirst, v0_0.$needAiImage, v0_0.$imageDescription, v0_0.$parentNode, v0_0.$clickParent, this.$textMatchMode, p20);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBase$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p21)
    {
        String v1_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.base.YKAppContext v2_0 = this.label;
        if (v2_0 == null) {
            kotlin.e.b(p21);
            com.yunke.base.YKAppContext v2_2 = v1_0;
            String v4_0 = this.$clazz;
            com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion v5_1 = this.$queryRegion;
            boolean v6_1 = this.$isText;
            long v7_1 = this.$time;
            boolean v9_1 = this.$needVerify;
            boolean v10_1 = this.$needPopupCheck;
            boolean v11_1 = this.$needTryFindByClass;
            boolean v12_1 = this.$needClick;
            boolean v13_1 = this.$popupCheckFirst;
            boolean v14_1 = this.$needAiImage;
            com.yunke.rpa.model.UiObject v16_0 = this.$findStr;
            String v15_1 = this.$imageDescription;
            String v3_0 = this.$parentNode;
            com.yunke.rpa.business.scripts.aiimg.TextMatchMode v18_0 = this.$clickParent;
            com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBase$1 v19_0 = this.$textMatchMode;
            this.label = 1;
            IllegalStateException v0_1 = v2_2;
            String v1_7 = com.yunke.rpa.business.scripts.aiimg.b.a.c(com.yunke.base.YKAppContext.Companion.getContext(), v16_0, v4_0, v5_1, v6_1, v7_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v3_0, v18_0, v19_0, this);
            if (v1_7 != v0_1) {
                return v1_7;
            } else {
                return v0_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.e.b(p21);
                return p21;
            }
        }
    }
}
