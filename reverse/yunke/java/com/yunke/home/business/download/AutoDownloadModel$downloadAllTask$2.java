package com.yunke.home.business.download;
final class AutoDownloadModel$downloadAllTask$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.business.download.AutoDownloadModel this$0;

    public AutoDownloadModel$downloadAllTask$2(com.yunke.home.business.download.AutoDownloadModel p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.business.download.AutoDownloadModel$downloadAllTask$2(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.business.download.AutoDownloadModel$downloadAllTask$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            com.yunke.home.business.download.AutoDownloadModel v6_2 = new IllegalStateException;
            v6_2("call to \'resume\' before \'invoke\' with coroutine");
            throw v6_2;
        } else {
            kotlin.e.b(p7);
            java.util.Iterator v7_2 = com.yunke.home.business.download.AutoDownloadModel.b(this.this$0).getUnDownloadTaskDetailList(System.currentTimeMillis());
            if ((!v7_2.isEmpty()) && (!com.yunke.api.live.LiveConfig.a.y())) {
                com.yunke.home.business.download.oss.OSSDownloadManager.Companion.getInstance().e();
                com.yunke.home.business.download.AutoDownloadModel v6_1 = this.this$0;
                java.util.Iterator v7_3 = v7_2.iterator();
                while (v7_3.hasNext()) {
                    String v0_9 = ((com.yunke.home.model.db.livetask.LiveTaskDetailEntity) v7_3.next());
                    String v1_0 = v0_9.getTranscodeUrl();
                    if ((v1_0 != null) && ((v1_0.length() != 0) && ((!kotlin.text.t.F(v0_9.getTranscodeUrl(), "https://hlsflv-liveshow", 0, 2, 0)) && (!kotlin.text.t.F(v0_9.getTranscodeUrl(), "https://flv-digital", 0, 2, 0))))) {
                        com.yunke.home.business.download.AutoDownloadModel.a(v6_1, v0_9.getId(), v0_9.getTranscodeUrl());
                    }
                }
            }
            return kotlin.l.a;
        }
    }
}
