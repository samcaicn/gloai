package com.yunke.helper.ui.materialHome;
final class MaterialAddLabelActivity$onClick$ids$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.ui.materialHome.MaterialAddLabelActivity$onClick$ids$1 a;

    static MaterialAddLabelActivity$onClick$ids$1()
    {
        com.yunke.helper.ui.materialHome.MaterialAddLabelActivity$onClick$ids$1.a = new com.yunke.helper.ui.materialHome.MaterialAddLabelActivity$onClick$ids$1();
        return;
    }

    MaterialAddLabelActivity$onClick$ids$1()
    {
        super(1);
        return;
    }

    public final CharSequence a(com.yunke.common.net.entity.WxzTreeEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        String v2_1 = p2.getId();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "it.id");
        return v2_1;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.common.net.entity.WxzTreeEntity) p1));
    }
}
