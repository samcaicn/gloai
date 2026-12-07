package com.yunke.home.data.checker;
public abstract class BaseChecker {
    public final int a;
    public com.yunke.home.data.checker.BaseChecker b;

    public BaseChecker(int p1)
    {
        this.a = p1;
        return;
    }

    public abstract Object a(android.content.Context p0, com.yunke.home.data.checker.a p1, kotlin.coroutines.c p2);

    public final Object b(android.content.Context p7, com.yunke.home.data.checker.a p8, java.util.List p9, kotlin.coroutines.c p10)
    {
        com.yunke.home.data.checker.BaseChecker$getDefaultState$1 v0_2;
        if (!(p10 instanceof com.yunke.home.data.checker.BaseChecker$getDefaultState$1)) {
            v0_2 = new com.yunke.home.data.checker.BaseChecker$getDefaultState$1(this, p10);
        } else {
            v0_2 = ((com.yunke.home.data.checker.BaseChecker$getDefaultState$1) p10);
            Object v1_2 = ((com.yunke.home.data.checker.BaseChecker$getDefaultState$1) p10).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.data.checker.BaseChecker$getDefaultState$1) p10).label = (v1_2 - -2147483648);
            }
        }
        java.util.List v2_1;
        java.util.List v10_3;
        java.util.List v10_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        java.util.List v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v10_1);
            v0_2.L$0 = this;
            v0_2.L$1 = p7;
            v0_2.L$2 = p8;
            v0_2.L$3 = p9;
            v0_2.L$4 = p9;
            v0_2.label = 1;
            java.util.List v10_2 = this.a(p7, p8, v0_2);
            if (v10_2 != v1_1) {
                v2_1 = v10_2;
                v10_3 = p9;
                p9.add(v2_1);
                kotlin.l v6_4 = this.b;
                if (v6_4 == null) {
                    return kotlin.l.a;
                } else {
                    v0_2.L$0 = 0;
                    v0_2.L$1 = 0;
                    v0_2.L$2 = 0;
                    v0_2.L$3 = 0;
                    v0_2.L$4 = 0;
                    v0_2.label = 2;
                    if (v6_4.b(p7, p8, v10_3, v0_2) == v1_1) {
                        return v1_1;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                p9 = ((java.util.List) v0_2.L$4);
                kotlin.l v6_3 = ((java.util.List) v0_2.L$3);
                p8 = ((com.yunke.home.data.checker.a) v0_2.L$2);
                p7 = ((android.content.Context) v0_2.L$1);
                java.util.List v2_3 = ((com.yunke.home.data.checker.BaseChecker) v0_2.L$0);
                kotlin.e.b(v10_1);
                v10_3 = v6_3;
                this = v2_3;
                v2_1 = v10_1;
            } else {
                if (v2_0 != 2) {
                    kotlin.l v6_7 = new IllegalStateException;
                    v6_7("call to \'resume\' before \'invoke\' with coroutine");
                    throw v6_7;
                } else {
                    kotlin.e.b(v10_1);
                }
            }
        }
        return kotlin.l.a;
    }

    public final int c()
    {
        return this.a;
    }

    public final com.yunke.home.data.checker.BaseChecker d()
    {
        return this.b;
    }

    public final boolean e(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "url");
        boolean v2_2 = new java.io.File;
        v2_2(com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), p3));
        return w.b.a(v2_2);
    }

    public abstract Object f(android.content.Context p0, com.yunke.home.data.checker.a p1, java.util.List p2, kotlin.coroutines.c p3);

    public final void g(com.yunke.home.data.checker.BaseChecker p1)
    {
        this.b = p1;
        return;
    }
}
