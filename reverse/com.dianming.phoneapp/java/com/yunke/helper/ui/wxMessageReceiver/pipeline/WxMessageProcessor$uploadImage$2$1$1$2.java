package com.yunke.helper.ui.wxMessageReceiver.pipeline;
public final class WxMessageProcessor$uploadImage$2$1$1$2 extends com.yunke.net.a {
    final synthetic kotlinx.coroutines.CancellableContinuation a;
    final synthetic com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor b;

    WxMessageProcessor$uploadImage$2$1$1$2(kotlinx.coroutines.CancellableContinuation p1, com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p2)
    {
        super.onError(p2);
        com.yunke.util.j.c(com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor.b(this.b), "图片上传接口报错");
        if (this.a.isActive()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(0));
        }
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p3)
    {
        Object v3_1;
        if (p3 == null) {
            v3_1 = 0;
        } else {
            Object v3_5 = p3.getData();
            if (v3_5 == null) {
            } else {
                Object v3_10 = ((com.yunke.common.net.entity.UploadProbeEntity) kotlin.collections.CollectionsKt.firstOrNull(v3_5));
                if (v3_10 == null) {
                } else {
                    v3_1 = v3_10.getUrl();
                }
            }
        }
        if ((v3_1 != null) && (v3_1.length() != 0)) {
            if (this.a.isActive()) {
                this.a.resumeWith(kotlin.Result.constructor-impl(v3_1));
                return;
            }
        } else {
            com.yunke.util.j.c(com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor.b(this.b), "图片上传返回空数据");
            if (this.a.isActive()) {
                this.a.resumeWith(kotlin.Result.constructor-impl(0));
            }
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p3, Throwable p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "t");
        super.onFailure(p3, p4);
        kotlinx.coroutines.CancellableContinuation v3_5 = com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor.b(this.b);
        Object v4_4 = p4.getMessage();
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("图片上传网络失败: ");
        v0_2.append(v4_4);
        com.yunke.util.j.c(v3_5, v0_2.toString());
        if (this.a.isActive()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(0));
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
