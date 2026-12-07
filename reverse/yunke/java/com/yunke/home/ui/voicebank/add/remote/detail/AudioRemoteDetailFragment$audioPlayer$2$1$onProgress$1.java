package com.yunke.home.ui.voicebank.add.remote.detail;
final class AudioRemoteDetailFragment$audioPlayer$2$1$onProgress$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $percent;
    int label;
    final synthetic com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailFragment this$0;

    public AudioRemoteDetailFragment$audioPlayer$2$1$onProgress$1(com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailFragment p1, int p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$percent = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailFragment$audioPlayer$2$1$onProgress$1(this.this$0, this.$percent, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailFragment$audioPlayer$2$1$onProgress$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v1_3 = new IllegalStateException;
            v1_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_3;
        } else {
            kotlin.e.b(p2);
            com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailFragment.z(this.this$0).C(this.$percent);
            return kotlin.l.a;
        }
    }
}
