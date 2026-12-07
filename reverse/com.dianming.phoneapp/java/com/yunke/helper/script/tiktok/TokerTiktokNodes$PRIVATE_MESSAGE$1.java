package com.yunke.helper.script.tiktok;
public final class TokerTiktokNodes$PRIVATE_MESSAGE$1 implements com.yunke.helper.newScript.core.PageNode {
    private final String a;

    TokerTiktokNodes$PRIVATE_MESSAGE$1()
    {
        this.a = "私信页面";
        return;
    }

    public Object a(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.tiktok.TokerTiktokNodes$PRIVATE_MESSAGE$1$b)) {
            v0_2 = new com.yunke.helper.script.tiktok.TokerTiktokNodes$PRIVATE_MESSAGE$1$b(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.tiktok.TokerTiktokNodes$PRIVATE_MESSAGE$1$b) p7);
            Object v1_2 = ((com.yunke.helper.script.tiktok.TokerTiktokNodes$PRIVATE_MESSAGE$1$b) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.tiktok.TokerTiktokNodes$PRIVATE_MESSAGE$1$b) p7).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.tiktok.TokerTiktokNodes$PRIVATE_MESSAGE$1 v2_1;
        Object v7_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.tiktok.TokerTiktokNodes$PRIVATE_MESSAGE$1 v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            if (com.yunke.helper.script.util.TiktokScriptUtil.a.w()) {
                v0_2.a = this;
                v0_2.d = 1;
                if (kotlinx.coroutines.DelayKt.delay(1500, v0_2) != v1_1) {
                    v2_1 = this;
                    v0_2.a = 0;
                    v0_2.d = 2;
                    Object v7_8 = v2_1.b(v0_2);
                    if (v7_8 != v1_1) {
                        return v7_8;
                    }
                }
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.tiktok.TokerTiktokNodes$PRIVATE_MESSAGE$1) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                    return v7_1;
                }
            }
        }
        return v1_1;
    }

    public Object b(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.tiktok.TokerTiktokNodes$PRIVATE_MESSAGE$1$a)) {
            v0_2 = new com.yunke.helper.script.tiktok.TokerTiktokNodes$PRIVATE_MESSAGE$1$a(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.tiktok.TokerTiktokNodes$PRIVATE_MESSAGE$1$a) p7);
            Object v1_2 = ((com.yunke.helper.script.tiktok.TokerTiktokNodes$PRIVATE_MESSAGE$1$a) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.tiktok.TokerTiktokNodes$PRIVATE_MESSAGE$1$a) p7).c = (v1_2 - -2147483648);
            }
        }
        Boolean v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        int v3_0 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            Boolean v7_5 = com.yunke.rpa.api.By.a.q("EditText").r(v3_0).w0(v3_0);
            v0_2.c = 1;
            v7_1 = v7_5.l0(2000, v0_2);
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
        return com.yunke.helper.script.tiktok.TokerTiktokNodes.a.f();
    }

    public String getName()
    {
        return this.a;
    }
}
