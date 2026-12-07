package com.yunke.home.data;
final class LocalTaskFileRepository$copyFileTo$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $sourceFilePath;
    final synthetic String $targetFileLocal;
    int label;

    public LocalTaskFileRepository$copyFileTo$2(String p1, String p2, kotlin.coroutines.c p3)
    {
        this.$sourceFilePath = p1;
        this.$targetFileLocal = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.data.LocalTaskFileRepository$copyFileTo$2(this.$sourceFilePath, this.$targetFileLocal, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.LocalTaskFileRepository$copyFileTo$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            Boolean v6_6 = new IllegalStateException;
            v6_6("call to \'resume\' before \'invoke\' with coroutine");
            throw v6_6;
        } else {
            kotlin.e.b(p7);
            Throwable v1_1 = new java.io.File(this.$sourceFilePath);
            Throwable v2_2 = new java.io.File(this.$targetFileLocal);
            if (!v2_2.exists()) {
                Boolean v6_3 = v2_2.getParentFile();
                if (v6_3 != null) {
                    d4.a.a(v6_3.mkdirs());
                }
                Boolean v6_5 = timber.log.Timber.a;
                Object[] v4_1 = new StringBuilder();
                v4_1.append("mLauncher pasterMaterial=sourceFile$");
                v4_1.append(v1_1);
                v4_1.append(" ");
                String v5_1 = new Object[0];
                v6_5.a(v4_1.toString(), v5_1);
                Object[] v4_4 = new StringBuilder();
                v4_4.append("mLauncher pasterMaterial=destFile");
                v4_4.append(v2_2);
                v4_4.append(" ");
                Object[] v4_5 = new Object[0];
                v6_5.a(v4_4.toString(), v4_5);
                Boolean v6_7 = new java.io.FileInputStream;
                v6_7(v1_1);
                try {
                    Throwable v0_3 = new java.io.FileOutputStream(v2_2);
                    try {
                        kotlin.io.a.b(v6_7, v0_3, 0, 2, 0);
                    } catch (Throwable v1_4) {
                        try {
                            throw v1_4;
                        } catch (Throwable v2_4) {
                            kotlin.io.b.a(v0_3, v1_4);
                            throw v2_4;
                        }
                    }
                    kotlin.io.b.a(v0_3, 0);
                    kotlin.io.b.a(v6_7, 0);
                    return d4.a.a(1);
                } catch (Throwable v0_4) {
                    try {
                        throw v0_4;
                    } catch (Throwable v1_5) {
                        kotlin.io.b.a(v6_7, v0_4);
                        throw v1_5;
                    }
                }
            } else {
                return d4.a.a(1);
            }
        }
    }
}
