package com.yunke.live.business.upgrade;
final class AppDownloadManager$cancelAll$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public AppDownloadManager$cancelAll$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.live.business.upgrade.AppDownloadManager$cancelAll$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.upgrade.AppDownloadManager$cancelAll$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p1)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v0_6 = new IllegalStateException;
            v0_6("call to \'resume\' before \'invoke\' with coroutine");
            throw v0_6;
        } else {
            kotlin.e.b(p1);
            kotlin.l v0_3 = com.yunke.live.business.upgrade.AppDownloadManager.d().entrySet().iterator();
            while (v0_3.hasNext()) {
                ((com.sdk.android.download.internal.OSSAsyncTask) ((java.util.Map$Entry) v0_3.next()).getValue()).cancel();
            }
            com.yunke.live.business.upgrade.AppDownloadManager.d().clear();
            return kotlin.l.a;
        }
    }
}
