package com.yunke.home.data;
final class LocalTaskFileRepository$copyLocalFile$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $localFilePath;
    final synthetic String $type;
    int label;

    public LocalTaskFileRepository$copyLocalFile$2(String p1, String p2, kotlin.coroutines.c p3)
    {
        this.$localFilePath = p1;
        this.$type = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.data.LocalTaskFileRepository$copyLocalFile$2(this.$localFilePath, this.$type, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.LocalTaskFileRepository$copyLocalFile$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            String v5_5 = new IllegalStateException;
            v5_5("call to \'resume\' before \'invoke\' with coroutine");
            throw v5_5;
        } else {
            kotlin.e.b(p6);
            Throwable v6_1 = new java.io.File(this.$localFilePath);
            int v2_1 = com.yunke.base.YKAppContext.Companion.getContext();
            String v5_1 = this.$type;
            int v3_0 = v6_1.getName();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "getName(...)");
            Throwable v0_2 = new java.io.File(com.yunke.home.data.LocalTaskFileRepository$Companion.access$buildFilePath(com.yunke.home.data.LocalTaskFileRepository.Companion, v2_1, v5_1, v3_0));
            if (!v0_2.exists()) {
                String v5_4 = v0_2.getParentFile();
                if (v5_4 != null) {
                    d4.a.a(v5_4.mkdirs());
                }
                String v5_7 = timber.log.Timber.a;
                Throwable v1_2 = new StringBuilder();
                v1_2.append("mLauncher pasterMaterial=sourceFile$");
                v1_2.append(v6_1);
                v1_2.append(" ");
                String v4_1 = new Object[0];
                v5_7.a(v1_2.toString(), v4_1);
                Throwable v1_5 = new StringBuilder();
                v1_5.append("mLauncher pasterMaterial=destFile");
                v1_5.append(v0_2);
                v1_5.append(" ");
                int v2_4 = new Object[0];
                v5_7.a(v1_5.toString(), v2_4);
                String v5_8 = new java.io.FileInputStream;
                v5_8(v6_1);
                try {
                    Throwable v6_4 = new java.io.FileOutputStream(v0_2);
                    try {
                        kotlin.io.a.b(v5_8, v6_4, 0, 2, 0);
                    } catch (Throwable v0_3) {
                        try {
                            throw v0_3;
                        } catch (Throwable v1_8) {
                            kotlin.io.b.a(v6_4, v0_3);
                            throw v1_8;
                        }
                    }
                    kotlin.io.b.a(v6_4, 0);
                    kotlin.io.b.a(v5_8, 0);
                    v5_8 = v0_2.getAbsolutePath();
                    return v5_8;
                } catch (Throwable v6_5) {
                    try {
                        throw v6_5;
                    } catch (Throwable v0_4) {
                        kotlin.io.b.a(v5_8, v6_5);
                        throw v0_4;
                    }
                }
            } else {
                return v0_2.getAbsolutePath();
            }
        }
    }
}
