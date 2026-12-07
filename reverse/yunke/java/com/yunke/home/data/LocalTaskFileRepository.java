package com.yunke.home.data;
public final class LocalTaskFileRepository {
    public static final com.yunke.home.data.LocalTaskFileRepository$Companion Companion;

    static LocalTaskFileRepository()
    {
        com.yunke.home.data.LocalTaskFileRepository.Companion = new com.yunke.home.data.LocalTaskFileRepository$Companion(0);
        return;
    }

    public LocalTaskFileRepository()
    {
        return;
    }

    public final Object a(String p3, String p4, kotlin.coroutines.c p5)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.LocalTaskFileRepository$copyFileTo$2(p3, p4, 0), p5);
    }

    public final Object b(String p5, String p6, kotlin.coroutines.c p7)
    {
        com.yunke.home.data.LocalTaskFileRepository$copyLocalFile$1 v0_2;
        if (!(p7 instanceof com.yunke.home.data.LocalTaskFileRepository$copyLocalFile$1)) {
            v0_2 = new com.yunke.home.data.LocalTaskFileRepository$copyLocalFile$1(this, p7);
        } else {
            v0_2 = ((com.yunke.home.data.LocalTaskFileRepository$copyLocalFile$1) p7);
            com.yunke.home.data.LocalTaskFileRepository$copyLocalFile$2 v1_4 = ((com.yunke.home.data.LocalTaskFileRepository$copyLocalFile$1) p7).label;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.data.LocalTaskFileRepository$copyLocalFile$1) p7).label = (v1_4 - -2147483648);
            }
        }
        IllegalStateException v4_1 = v0_2.result;
        Object v7_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.data.LocalTaskFileRepository$copyLocalFile$2 v1_1 = v0_2.label;
        if (v1_1 == null) {
            kotlin.e.b(v4_1);
            IllegalStateException v4_2 = kotlinx.coroutines.x0.b();
            com.yunke.home.data.LocalTaskFileRepository$copyLocalFile$2 v1_3 = new com.yunke.home.data.LocalTaskFileRepository$copyLocalFile$2(p6, p5, 0);
            v0_2.label = 1;
            v4_1 = kotlinx.coroutines.g.e(v4_2, v1_3, v0_2);
            if (v4_1 == v7_1) {
                return v7_1;
            }
        } else {
            if (v1_1 != 1) {
                IllegalStateException v4_3 = new IllegalStateException;
                v4_3("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_3;
            } else {
                kotlin.e.b(v4_1);
            }
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "withContext(...)");
        return v4_1;
    }

    public final Object c(String p3, String p4, String p5, kotlin.coroutines.c p6)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.LocalTaskFileRepository$downloadFile$2(p3, p5, p4, 0), p6);
    }
}
