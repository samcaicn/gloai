package com.yunke.api.live.errlog;
final class ErrorLogUploadRepository$uploadError$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic String $errorText;
    final synthetic String $errorType;
    final synthetic kotlin.jvm.internal.Ref$ObjectRef $imageUrl;
    final synthetic com.yunke.api.live.model.LivePlatform $livePlatform;
    final synthetic String $taskRoomId;
    int label;
    final synthetic com.yunke.api.live.errlog.ErrorLogUploadRepository this$0;

    public ErrorLogUploadRepository$uploadError$2$1(com.yunke.api.live.errlog.ErrorLogUploadRepository p1, com.yunke.api.live.model.LivePlatform p2, kotlin.jvm.internal.Ref$ObjectRef p3, String p4, String p5, String p6, kotlin.coroutines.c p7)
    {
        this.this$0 = p1;
        this.$livePlatform = p2;
        this.$imageUrl = p3;
        this.$taskRoomId = p4;
        this.$errorType = p5;
        this.$errorText = p6;
        super(1, p7);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p9)
    {
        return new com.yunke.api.live.errlog.ErrorLogUploadRepository$uploadError$2$1(this.this$0, this.$livePlatform, this.$imageUrl, this.$taskRoomId, this.$errorType, this.$errorText, p9);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.api.live.errlog.ErrorLogUploadRepository$uploadError$2$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p13)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        Object v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p13);
            String v13_3 = com.yunke.api.live.errlog.ErrorLogUploadRepository.c(this.this$0);
            String v6 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).format(new java.util.Date());
            String v7 = this.$livePlatform.getNameStr();
            Object v1_3 = com.yunke.base.utils.j.a;
            String v3_3 = v1_3.b();
            Object v1_4 = v1_3.c();
            com.yunke.api.live.model.ErrorRequest v4_2 = new StringBuilder();
            v4_2.append(v3_3);
            v4_2.append("/");
            v4_2.append(v1_4);
            String v9 = v4_2.toString();
            String v11_1 = ((String) this.$imageUrl.element);
            String v5 = this.$taskRoomId;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v6);
            com.yunke.api.live.model.ErrorRequest v4_4 = new com.yunke.api.live.model.ErrorRequest(v5, v6, v7, this.$errorType, v9, this.$errorText, v11_1);
            this.label = 1;
            IllegalStateException v12_1 = v13_3.a(v4_4, this);
            if (v12_1 != v0) {
                return v12_1;
            } else {
                return v0;
            }
        } else {
            if (v1_2 != 1) {
                IllegalStateException v12_2 = new IllegalStateException;
                v12_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v12_2;
            } else {
                kotlin.e.b(p13);
                return p13;
            }
        }
    }
}
