package com.yunke.helper.newScript.nodes;
public final class TiktokSelectNodes$HOME$1 implements com.yunke.helper.newScript.core.PageNode {
    private final String a;

    TiktokSelectNodes$HOME$1()
    {
        this.a = "抖音精选主页";
        return;
    }

    public Object a(kotlin.coroutines.Continuation p1)
    {
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public Object b(kotlin.coroutines.Continuation p11)
    {
        IllegalStateException v0_2;
        if (!(p11 instanceof com.yunke.helper.newScript.nodes.TiktokSelectNodes$HOME$1$a)) {
            v0_2 = new com.yunke.helper.newScript.nodes.TiktokSelectNodes$HOME$1$a(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.newScript.nodes.TiktokSelectNodes$HOME$1$a) p11);
            Object v1_2 = ((com.yunke.helper.newScript.nodes.TiktokSelectNodes$HOME$1$a) p11).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.nodes.TiktokSelectNodes$HOME$1$a) p11).d = (v1_2 - -2147483648);
            }
        }
        IllegalStateException v0_4;
        Boolean v11_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.BySelector v2_0 = v0_2.d;
        int v7 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            Boolean v11_4 = com.yunke.rpa.api.By.a.z("拍摄，按钮").d0("com.ss.android.yumme.video");
            v0_2.d = 1;
            v11_1 = v11_4.l0(300, v0_2);
            if (v11_1 != v1_1) {
                Boolean v11_5 = ((com.yunke.rpa.uni.UiObject) v11_1);
                com.yunke.rpa.uni.BySelector v2_4 = com.yunke.rpa.api.By.a.z("首页，按钮").d0("com.ss.android.yumme.video");
                v0_2.a = v11_5;
                v0_2.d = 2;
                IllegalStateException v0_3 = v2_4.l0(300, v0_2);
                if (v0_3 != v1_1) {
                    v0_4 = v11_5;
                    v11_1 = v0_3;
                } else {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_4 = ((com.yunke.rpa.uni.UiObject) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v11_1);
                }
            }
        }
        if ((v0_4 == null) || (((com.yunke.rpa.uni.UiObject) v11_1) == null)) {
            v7 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7);
    }

    public com.yunke.helper.newScript.core.PageNode c()
    {
        return 0;
    }

    public String getName()
    {
        return this.a;
    }
}
