package com.yunke.home.business.download;
final class TaskDownloadManager$start$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.business.download.TaskDownloadManager this$0;

    public TaskDownloadManager$start$1(com.yunke.home.business.download.TaskDownloadManager p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.business.download.TaskDownloadManager$start$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.business.download.TaskDownloadManager$start$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.business.download.TaskDownloadManager$start$1$a v1_3 = this.label;
        if (v1_3 == null) {
            kotlin.e.b(p6);
            String v6_3 = kotlinx.coroutines.flow.e.m(new com.yunke.home.business.download.TaskDownloadManager$start$1$invokeSuspend$$inlined$filter$1(com.android.sdk.net.NetContext.Companion.get().networkMonitor().isNetworkConnectFlow()), 800);
            com.yunke.home.business.download.TaskDownloadManager$start$1$a v1_4 = new com.yunke.home.business.download.TaskDownloadManager$start$1$a(this.this$0);
            this.label = 1;
            if (v6_3.collect(v1_4, this) == v0) {
                return v0;
            }
        } else {
            if (v1_3 != 1) {
                kotlin.l v5_2 = new IllegalStateException;
                v5_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_2;
            } else {
                kotlin.e.b(p6);
            }
        }
        return kotlin.l.a;
    }
}
