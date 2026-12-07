package com.yunke.helper.autoTask;
public final class AiTaskExecuteService$executeWechatMoments$2 implements com.yunke.service.DownloadResourcesCallBack {
    final synthetic String a;
    final synthetic com.yunke.common.net.entity.TaskEntity b;
    final synthetic com.yunke.helper.autoTask.AiTaskExecuteService c;
    final synthetic String d;

    AiTaskExecuteService$executeWechatMoments$2(String p1, com.yunke.common.net.entity.TaskEntity p2, com.yunke.helper.autoTask.AiTaskExecuteService p3, String p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public void a(String p4)
    {
        String v0_0 = this.a;
        com.yunke.common.net.entity.TaskEntity v1_2 = new StringBuilder();
        v1_2.append("图片下载失败: ");
        v1_2.append(p4);
        v1_2.append("，降级为纯文本 taskKey=");
        v1_2.append(v0_0);
        com.yunke.util.j.c("AiTaskExecuteService", v1_2.toString());
        com.yunke.helper.autoTask.AiTaskExecuteService.e(this.c, this.d, this.b);
        return;
    }

    public void b(java.util.ArrayList p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "data");
        String v0_3 = this.a;
        com.yunke.common.net.entity.TaskEntity v1_2 = new StringBuilder();
        v1_2.append("图片下载成功，开始发朋友圈 taskKey=");
        v1_2.append(v0_3);
        com.yunke.util.j.a("AiTaskExecuteService", v1_2.toString());
        String v0_2 = new java.util.ArrayList();
        com.yunke.helper.autoTask.AiTaskExecuteService v13_1 = p13.iterator();
        while (v13_1.hasNext()) {
            String v2_9 = ((com.yunke.common.net.entity.DownloadModel) v13_1.next()).getCopyFilePath();
            if (v2_9 != null) {
                v0_2.add(v2_9);
            }
        }
        java.util.ArrayList v3_1 = new java.util.ArrayList();
        com.yunke.helper.autoTask.AiTaskExecuteService v13_2 = v0_2.iterator();
        while (v13_2.hasNext()) {
            String v0_12 = v13_2.next();
            if (((String) v0_12).length() > 0) {
                v3_1.add(v0_12);
            }
        }
        if (v3_1.isEmpty()) {
            com.yunke.helper.autoTask.AiTaskExecuteService v13_4 = this.a;
            String v0_6 = new StringBuilder();
            v0_6.append("下载后本地路径为空，降级为纯文本 taskKey=");
            v0_6.append(v13_4);
            com.yunke.util.j.c("AiTaskExecuteService", v0_6.toString());
            com.yunke.helper.autoTask.AiTaskExecuteService.e(this.c, this.d, this.b);
            return;
        } else {
            this.b.setType(com.yunke.common.net.entity.MaterialTypeEnum.TYPE_PIC.getType());
            this.b.setContent(kotlin.collections.CollectionsKt.joinToString$default(v3_1, ",", 0, 0, 0, 0, 0, 62, 0));
            com.yunke.helper.autoTask.AiTaskExecuteService.d(this.c, this.d, 1, this.b);
            return;
        }
    }
}
