package com.yunke.helper.ui.newMain.material.model;
final class MaterialUiModelsKt$toRecommendRow$moments$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.ui.newMain.material.model.MaterialUiModelsKt$toRecommendRow$moments$2 a;

    static MaterialUiModelsKt$toRecommendRow$moments$2()
    {
        com.yunke.helper.ui.newMain.material.model.MaterialUiModelsKt$toRecommendRow$moments$2.a = new com.yunke.helper.ui.newMain.material.model.MaterialUiModelsKt$toRecommendRow$moments$2();
        return;
    }

    MaterialUiModelsKt$toRecommendRow$moments$2()
    {
        super(1);
        return;
    }

    public final CharSequence a(com.yunke.common.net.entity.phrasery.NewPhraseryMsgEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        String v2_1 = p2.getContent();
        if (v2_1 == null) {
            v2_1 = "";
        }
        return v2_1;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.common.net.entity.phrasery.NewPhraseryMsgEntity) p1));
    }
}
