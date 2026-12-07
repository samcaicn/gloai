package com.yunke.home.ui;
final class MainActivity$showUpgradeDialog$1$download$2$onComplete$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $localFile;
    final synthetic com.yunke.home.model.response.VersionInfo $versionInfo;
    int label;
    final synthetic com.yunke.home.ui.MainActivity this$0;

    public MainActivity$showUpgradeDialog$1$download$2$onComplete$1(com.yunke.home.ui.MainActivity p1, String p2, com.yunke.home.model.response.VersionInfo p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$localFile = p2;
        this.$versionInfo = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.MainActivity$showUpgradeDialog$1$download$2$onComplete$1(this.this$0, this.$localFile, this.$versionInfo, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.MainActivity$showUpgradeDialog$1$download$2$onComplete$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v1_3 = new IllegalStateException;
            v1_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_3;
        } else {
            kotlin.e.b(p2);
            com.yunke.home.ui.MainActivity v2_1 = com.yunke.home.ui.MainActivity.o(this.this$0);
            if (v2_1 != null) {
                v2_1.U(this.$localFile);
            }
            com.yunke.home.ui.MainActivity.t(this.this$0, this.$versionInfo, this.$localFile);
            return kotlin.l.a;
        }
    }
}
