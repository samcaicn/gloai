package com.yunke.helper.utils;
public final class AddMaterialNewsUtil$upDateFile$2$1$2 extends com.yunke.net.a {
    final synthetic java.util.List a;
    final synthetic kotlinx.coroutines.CancellableContinuation b;

    AddMaterialNewsUtil$upDateFile$2$1$2(java.util.List p1, kotlinx.coroutines.CancellableContinuation p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p3)
    {
        kotlinx.coroutines.CancellableContinuation v3_4;
        super.onError(p3);
        if (p3 == null) {
            v3_4 = 0;
        } else {
            v3_4 = p3.getMessage();
        }
        if (v3_4 == null) {
            v3_4 = "上传失败，请稍后重试";
        }
        com.yunke.helper.utils.AddMaterialNewsUtil.a.h(v3_4);
        if (!this.b.isCompleted()) {
            this.b.resumeWith(kotlin.Result.constructor-impl(0));
        }
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p7)
    {
        if (p7 == null) {
            com.yunke.helper.utils.AddMaterialNewsUtil.a.h("上传异常");
            if (!this.b.isCompleted()) {
                this.b.resumeWith(kotlin.Result.constructor-impl(0));
            }
        } else {
            Object v0_2 = p7.getData();
            if ((v0_2 == null) || ((v0_2.isEmpty() ^ 1) != 1)) {
            } else {
                Object v0_5 = this.a.iterator();
                while (v0_5.hasNext()) {
                    com.yunke.common.net.entity.MaterialMsgsEntity v1_2 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v0_5.next());
                    if ((kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getType(), "2")) || ((kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getType(), "3")) || ((kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getType(), "5")) || (kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getType(), "6"))))) {
                        boolean v2_9 = p7.getData().iterator();
                        while (v2_9.hasNext()) {
                            String v3_6 = ((com.yunke.common.net.entity.UploadProbeEntity) v2_9.next());
                            if (kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getFileName(), v3_6.getOriginName())) {
                                v1_2.setContent(v3_6.getUrl());
                            }
                        }
                    }
                }
                if (!this.b.isCompleted()) {
                    this.b.resumeWith(kotlin.Result.constructor-impl(this.a));
                    return;
                }
            }
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.helper.utils.AddMaterialNewsUtil.a.h("网络异常");
        if (!this.b.isCompleted()) {
            this.b.resumeWith(kotlin.Result.constructor-impl(0));
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
