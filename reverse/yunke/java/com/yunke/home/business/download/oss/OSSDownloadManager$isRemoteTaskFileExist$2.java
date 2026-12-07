package com.yunke.home.business.download.oss;
final class OSSDownloadManager$isRemoteTaskFileExist$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $url;
    int label;

    public OSSDownloadManager$isRemoteTaskFileExist$2(String p1, kotlin.coroutines.c p2)
    {
        this.$url = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.business.download.oss.OSSDownloadManager$isRemoteTaskFileExist$2(this.$url, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.business.download.oss.OSSDownloadManager$isRemoteTaskFileExist$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v2_5 = new IllegalStateException;
            v2_5("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_5;
        } else {
            kotlin.e.b(p3);
            return d4.a.a(w.b.a(new java.io.File(com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), this.$url))));
        }
    }
}
