package com.yunke.helper.newScript.nodes;
public final class MassTextingNodes$MASS_TEXTING_SELECT_FRIEND$1 implements com.yunke.helper.newScript.core.PageNode {
    private final String a;

    MassTextingNodes$MASS_TEXTING_SELECT_FRIEND$1()
    {
        this.a = "群发选择好友页";
        return;
    }

    public Object a(kotlin.coroutines.Continuation p1)
    {
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public Object b(kotlin.coroutines.Continuation p8)
    {
        String v0_2;
        if (!(p8 instanceof com.yunke.helper.newScript.nodes.MassTextingNodes$MASS_TEXTING_SELECT_FRIEND$1$a)) {
            v0_2 = new com.yunke.helper.newScript.nodes.MassTextingNodes$MASS_TEXTING_SELECT_FRIEND$1$a(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.newScript.nodes.MassTextingNodes$MASS_TEXTING_SELECT_FRIEND$1$a) p8);
            Object v1_2 = ((com.yunke.helper.newScript.nodes.MassTextingNodes$MASS_TEXTING_SELECT_FRIEND$1$a) p8).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.nodes.MassTextingNodes$MASS_TEXTING_SELECT_FRIEND$1$a) p8).c = (v1_2 - -2147483648);
            }
        }
        Boolean v8_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        int v6 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            Boolean v8_3 = com.yunke.rpa.api.By.a.R0("从标签导入");
            v0_2.c = 1;
            v8_1 = v8_3.l0(500, v0_2);
            if (v8_1 != v1_1) {
                if (((com.yunke.rpa.uni.UiObject) v8_1) == null) {
                    Boolean v8_8 = com.yunke.rpa.api.By.a.q("android.widget.Button").r0("选中").w0(1);
                    v0_2.c = 2;
                    v8_1 = v8_8.l0(500, v0_2);
                    if (v8_1 == v1_1) {
                        return v1_1;
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v8_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v8_1);
                }
            }
        }
        if (((com.yunke.rpa.uni.UiObject) v8_1) == null) {
            v6 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v6);
    }

    public com.yunke.helper.newScript.core.PageNode c()
    {
        return com.yunke.helper.newScript.nodes.MassTextingNodes.a.a();
    }

    public String getName()
    {
        return this.a;
    }
}
