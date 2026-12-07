package com.yunke.home.model;
final class AppDownloadManager$deleteAllFile$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public AppDownloadManager$deleteAllFile$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.home.model.AppDownloadManager$deleteAllFile$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.model.AppDownloadManager$deleteAllFile$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v2_6 = new IllegalStateException;
            v2_6("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_6;
        } else {
            kotlin.e.b(p3);
            kotlin.l v2_3 = com.yunke.home.model.AppDownloadManager.access$getDownloadTaskMap$p().entrySet().iterator();
            while (v2_3.hasNext()) {
                ((com.sdk.android.download.internal.OSSAsyncTask) ((java.util.Map$Entry) v2_3.next()).getValue()).cancel();
            }
            com.yunke.home.model.AppDownloadManager.access$getDownloadTaskMap$p().clear();
            kotlin.l v2_5 = new java.io.File;
            int v3_2 = com.yunke.home.model.AppDownloadManager.INSTANCE;
            v2_5(com.yunke.home.model.AppDownloadManager.access$getCheckPointFilePath(v3_2));
            if (w.b.a(v2_5)) {
                v2_5.delete();
            }
            kotlin.l v2_7 = com.yunke.home.model.AppDownloadManager.access$getDownloadDir(v3_2);
            if (v2_7.isDirectory()) {
                kotlin.l v2_8 = v2_7.listFiles();
                if (v2_8 != null) {
                    int v3_4 = v2_8.length;
                    int v0_2 = 0;
                    while (v0_2 < v3_4) {
                        v2_8[v0_2].delete();
                        v0_2++;
                    }
                }
            }
            return kotlin.l.a;
        }
    }
}
