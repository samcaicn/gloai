package com.yunke.helper.newScript.nodes;
public final class TiktokNodes$PERSON_VIDEO_PAGE$1 implements com.yunke.helper.newScript.core.PageNode {
    private final String a;

    TiktokNodes$PERSON_VIDEO_PAGE$1()
    {
        this.a = "作品视频播放页";
        return;
    }

    public Object a(kotlin.coroutines.Continuation p1)
    {
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public Object b(kotlin.coroutines.Continuation p10)
    {
        IllegalStateException v0_2;
        if (!(p10 instanceof com.yunke.helper.newScript.nodes.TiktokNodes$PERSON_VIDEO_PAGE$1$a)) {
            v0_2 = new com.yunke.helper.newScript.nodes.TiktokNodes$PERSON_VIDEO_PAGE$1$a(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.newScript.nodes.TiktokNodes$PERSON_VIDEO_PAGE$1$a) p10);
            Object v1_2 = ((com.yunke.helper.newScript.nodes.TiktokNodes$PERSON_VIDEO_PAGE$1$a) p10).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.nodes.TiktokNodes$PERSON_VIDEO_PAGE$1$a) p10).d = (v1_2 - -2147483648);
            }
        }
        IllegalStateException v0_4;
        Boolean v10_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.BySelector v2_0 = v0_2.d;
        int v6 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            Boolean v10_4 = com.yunke.rpa.api.By.a.A("点赞").w0(1);
            v0_2.d = 1;
            v10_1 = v10_4.l0(300, v0_2);
            if (v10_1 != v1_1) {
                Boolean v10_5 = ((com.yunke.rpa.uni.UiObject) v10_1);
                com.yunke.rpa.uni.BySelector v2_4 = com.yunke.rpa.api.By.a.A("评论").w0(1);
                v0_2.a = v10_5;
                v0_2.d = 2;
                IllegalStateException v0_3 = v2_4.l0(300, v0_2);
                if (v0_3 != v1_1) {
                    v0_4 = v10_5;
                    v10_1 = v0_3;
                } else {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_4 = ((com.yunke.rpa.uni.UiObject) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v10_1);
                }
            }
        }
        if ((v0_4 == null) || (((com.yunke.rpa.uni.UiObject) v10_1) == null)) {
            v6 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v6);
    }

    public com.yunke.helper.newScript.core.PageNode c()
    {
        return com.yunke.helper.newScript.nodes.TiktokNodes.a.g();
    }

    public String getName()
    {
        return this.a;
    }
}
