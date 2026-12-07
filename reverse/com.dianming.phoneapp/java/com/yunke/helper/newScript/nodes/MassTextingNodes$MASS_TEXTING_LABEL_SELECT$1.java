package com.yunke.helper.newScript.nodes;
public final class MassTextingNodes$MASS_TEXTING_LABEL_SELECT$1 implements com.yunke.helper.newScript.core.PageNode {
    private final String a;

    MassTextingNodes$MASS_TEXTING_LABEL_SELECT$1()
    {
        this.a = "标签选择页";
        return;
    }

    public Object a(kotlin.coroutines.Continuation p1)
    {
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public Object b(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.newScript.nodes.MassTextingNodes$MASS_TEXTING_LABEL_SELECT$1$a)) {
            v0_2 = new com.yunke.helper.newScript.nodes.MassTextingNodes$MASS_TEXTING_LABEL_SELECT$1$a(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.newScript.nodes.MassTextingNodes$MASS_TEXTING_LABEL_SELECT$1$a) p7);
            Object v1_2 = ((com.yunke.helper.newScript.nodes.MassTextingNodes$MASS_TEXTING_LABEL_SELECT$1$a) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.nodes.MassTextingNodes$MASS_TEXTING_LABEL_SELECT$1$a) p7).c = (v1_2 - -2147483648);
            }
        }
        Boolean v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        int v3_0 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            Boolean v7_4 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("导入");
            v0_2.c = 1;
            v7_1 = v7_4.l0(500, v0_2);
            if (v7_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        if (((com.yunke.rpa.uni.UiObject) v7_1) == null) {
            v3_0 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_0);
    }

    public com.yunke.helper.newScript.core.PageNode c()
    {
        return com.yunke.helper.newScript.nodes.MassTextingNodes.a.c();
    }

    public String getName()
    {
        return this.a;
    }
}
