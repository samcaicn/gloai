package com.yunke.helper.ui.weworkMessageReceiver;
public final class WeworkMediaUploader$uploadPart$2$url$1$1$2 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo a;
    final synthetic String b;
    final synthetic long c;
    final synthetic kotlinx.coroutines.CancellableContinuation d;

    WeworkMediaUploader$uploadPart$2$url$1$1$2(com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo p1, String p2, long p3, kotlinx.coroutines.CancellableContinuation p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p5;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p3)
    {
        super.onError(p3);
        kotlinx.coroutines.CancellableContinuation v3_6 = this.a.N();
        Object v0_4 = new StringBuilder();
        v0_4.append("上传接口报错: dedupKey=");
        v0_4.append(v3_6);
        com.yunke.util.j.c("WeworkMediaUploader", v0_4.toString());
        if (this.d.isActive()) {
            this.d.resumeWith(kotlin.Result.constructor-impl(0));
        }
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p9)
    {
        Object v9_1;
        if (p9 == null) {
            v9_1 = 0;
        } else {
            Object v9_2 = p9.getData();
            if (v9_2 == null) {
            } else {
                Object v9_10 = ((com.yunke.common.net.entity.UploadProbeEntity) kotlin.collections.CollectionsKt.firstOrNull(v9_2));
                if (v9_10 == null) {
                } else {
                    v9_1 = v9_10.getUrl();
                }
            }
        }
        if ((v9_1 != null) && (v9_1.length() != 0)) {
            kotlinx.coroutines.CancellableContinuation v0_2 = this.a.Z();
            String v2_2 = this.a.N();
            String v3_0 = this.b;
            long v4 = this.c;
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append("上传成功: category=");
            v6_1.append(v0_2);
            v6_1.append(", dedupKey=");
            v6_1.append(v2_2);
            v6_1.append(", name=");
            v6_1.append(v3_0);
            v6_1.append(", size=");
            v6_1.append(v4);
            v6_1.append(", url=");
            v6_1.append(v9_1);
            com.yunke.util.j.c("WeworkMediaUploader", v6_1.toString());
            if (this.d.isActive()) {
                this.d.resumeWith(kotlin.Result.constructor-impl(v9_1));
                return;
            }
        } else {
            Object v9_5 = this.a.N();
            String v2_4 = new StringBuilder();
            v2_4.append("上传返回空数据: dedupKey=");
            v2_4.append(v9_5);
            com.yunke.util.j.c("WeworkMediaUploader", v2_4.toString());
            if (this.d.isActive()) {
                this.d.resumeWith(kotlin.Result.constructor-impl(0));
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
        kotlinx.coroutines.CancellableContinuation v3_7 = this.a.N();
        Object v4_4 = p4.getMessage();
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("上传网络失败: dedupKey=");
        v0_2.append(v3_7);
        v0_2.append(", ");
        v0_2.append(v4_4);
        com.yunke.util.j.c("WeworkMediaUploader", v0_2.toString());
        if (this.d.isActive()) {
            this.d.resumeWith(kotlin.Result.constructor-impl(0));
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
