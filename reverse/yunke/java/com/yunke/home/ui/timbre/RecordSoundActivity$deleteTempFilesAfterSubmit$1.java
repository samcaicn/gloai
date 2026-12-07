package com.yunke.home.ui.timbre;
final class RecordSoundActivity$deleteTempFilesAfterSubmit$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $copiedPath;
    final synthetic java.io.File $recordedFile;
    int label;

    public RecordSoundActivity$deleteTempFilesAfterSubmit$1(String p1, java.io.File p2, kotlin.coroutines.c p3)
    {
        this.$copiedPath = p1;
        this.$recordedFile = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.timbre.RecordSoundActivity$deleteTempFilesAfterSubmit$1(this.$copiedPath, this.$recordedFile, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.timbre.RecordSoundActivity$deleteTempFilesAfterSubmit$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v2_2 = new IllegalStateException;
            v2_2("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_2;
        } else {
            kotlin.e.b(p3);
            boolean v3_5 = this.$copiedPath;
            kotlin.l v0_1 = 0;
            try {
                if (v3_5) {
                    int v1_1 = new java.io.File(v3_5);
                    if (!v1_1.exists()) {
                        v1_1 = 0;
                    } else {
                    }
                    if (v1_1 != 0) {
                        d4.a.a(v1_1.delete());
                    }
                }
            } catch (Exception) {
            }
            kotlin.l v2_1 = this.$recordedFile;
            try {
                if (v2_1 != null) {
                    if (v2_1.exists()) {
                        v0_1 = v2_1;
                    }
                    if (v0_1 != null) {
                        v0_1.delete();
                    }
                }
            } catch (Exception) {
            }
            return kotlin.l.a;
        }
    }
}
