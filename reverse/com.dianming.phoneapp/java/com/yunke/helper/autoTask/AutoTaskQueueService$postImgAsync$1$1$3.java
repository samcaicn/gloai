package com.yunke.helper.autoTask;
public final class AutoTaskQueueService$postImgAsync$1$1$3 extends com.yunke.net.a {
    final synthetic java.io.File a;
    final synthetic String b;
    final synthetic java.io.File c;
    final synthetic java.util.List d;
    final synthetic kotlin.jvm.internal.Ref$IntRef e;
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService f;
    final synthetic java.util.List g;
    final synthetic int h;

    AutoTaskQueueService$postImgAsync$1$1$3(java.io.File p1, String p2, java.io.File p3, java.util.List p4, kotlin.jvm.internal.Ref$IntRef p5, com.yunke.helper.autoTask.AutoTaskQueueService p6, java.util.List p7, int p8)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        this.h = p8;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p6)
    {
        java.io.File v6_8;
        super.onError(p6);
        if (p6 == null) {
            v6_8 = 0;
        } else {
            v6_8 = p6.getMessage();
        }
        com.yunke.helper.autoTask.AutoTaskQueueService v1_2 = new StringBuilder();
        v1_2.append("文件上传失败onError: ");
        v1_2.append(v6_8);
        com.yunke.util.j.c("AutoTaskQueueService", v1_2.toString());
        if ((this.c.exists()) && (!kotlin.jvm.internal.Intrinsics.areEqual(this.c, this.a))) {
            this.c.delete();
        }
        java.io.File v6_7 = this.d;
        Throwable v0_2 = this.e;
        com.yunke.helper.autoTask.AutoTaskQueueService v1_0 = this.f;
        java.util.List v2_0 = this.g;
        int v3 = this.h;
        try {
            int v4_1 = (v0_2.element + 1);
            v0_2.element = v4_1;
            com.yunke.helper.autoTask.AutoTaskQueueService.a(v1_0, v2_0, v6_7, v3, v4_1);
            return;
        } catch (Throwable v0_3) {
            throw v0_3;
        }
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p5, Throwable p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "t");
        super.onFailure(p5, p6);
        Throwable v6_5 = p6.getMessage();
        com.yunke.helper.autoTask.AutoTaskQueueService v0_4 = new StringBuilder();
        v0_4.append("文件上传失败onFailure: ");
        v0_4.append(v6_5);
        com.yunke.util.j.c("AutoTaskQueueService", v0_4.toString());
        if ((this.c.exists()) && (!kotlin.jvm.internal.Intrinsics.areEqual(this.c, this.a))) {
            this.c.delete();
        }
        java.io.File v5_6 = this.d;
        Throwable v6_3 = this.e;
        com.yunke.helper.autoTask.AutoTaskQueueService v0_2 = this.f;
        java.util.List v1_1 = this.g;
        int v2 = this.h;
        try {
            int v3_1 = (v6_3.element + 1);
            v6_3.element = v3_1;
            com.yunke.helper.autoTask.AutoTaskQueueService.a(v0_2, v1_1, v5_6, v2, v3_1);
            return;
        } catch (Throwable v6_4) {
            throw v6_4;
        }
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p6)
    {
        String v6_12;
        if (p6 == null) {
            v6_12 = 0;
        } else {
            String v6_6 = ((com.yunke.common.net.entity.FileEntity) p6.getData());
            if (v6_6 == null) {
            } else {
                v6_12 = v6_6.getFilePath();
            }
        }
        StringBuilder v1_0 = new StringBuilder();
        v1_0.append("文件上传成功: ");
        v1_0.append(v6_12);
        com.yunke.util.j.a("AutoTaskQueueService", v1_0.toString());
        if (!this.a.delete()) {
            Throwable v0_0 = this.b;
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("原始文件删除失败: ");
            v1_2.append(v0_0);
            com.yunke.util.j.c("AutoTaskQueueService", v1_2.toString());
        } else {
            Throwable v0_2 = this.b;
            StringBuilder v1_4 = new StringBuilder();
            v1_4.append("原始文件删除成功: ");
            v1_4.append(v0_2);
            com.yunke.util.j.a("AutoTaskQueueService", v1_4.toString());
        }
        if ((this.c.exists()) && (!kotlin.jvm.internal.Intrinsics.areEqual(this.c, this.a))) {
            if (!this.c.delete()) {
                Throwable v0_6 = this.c.getAbsolutePath();
                StringBuilder v1_6 = new StringBuilder();
                v1_6.append("压缩文件删除失败: ");
                v1_6.append(v0_6);
                com.yunke.util.j.c("AutoTaskQueueService", v1_6.toString());
            } else {
                Throwable v0_9 = this.c.getAbsolutePath();
                StringBuilder v1_8 = new StringBuilder();
                v1_8.append("压缩文件删除成功: ");
                v1_8.append(v0_9);
                com.yunke.util.j.a("AutoTaskQueueService", v1_8.toString());
            }
        }
        String v6_17 = this.d;
        StringBuilder v1_9 = this.e;
        String v2_5 = this.f;
        java.util.List v3 = this.g;
        int v4 = this.h;
        try {
            v6_17.add(this.b);
            Throwable v0_14 = (v1_9.element + 1);
            v1_9.element = v0_14;
            com.yunke.helper.autoTask.AutoTaskQueueService.a(v2_5, v3, v6_17, v4, v0_14);
            return;
        } catch (Throwable v0_15) {
            throw v0_15;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
