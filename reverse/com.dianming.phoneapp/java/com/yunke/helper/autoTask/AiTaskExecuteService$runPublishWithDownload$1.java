package com.yunke.helper.autoTask;
public final class AiTaskExecuteService$runPublishWithDownload$1 implements com.yunke.service.DownloadResourcesCallBack {
    final synthetic com.yunke.repository.model.PublishScriptPayload a;
    final synthetic com.yunke.helper.autoTask.AiTaskExecuteService b;
    final synthetic boolean c;

    AiTaskExecuteService$runPublishWithDownload$1(com.yunke.repository.model.PublishScriptPayload p1, com.yunke.helper.autoTask.AiTaskExecuteService p2, boolean p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(String p4)
    {
        String v0_2 = this.a.getTaskKey();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("媒体下载失败: ");
        v1_1.append(p4);
        v1_1.append(" taskKey=");
        v1_1.append(v0_2);
        com.yunke.util.j.c("AiTaskExecuteService", v1_1.toString());
        return;
    }

    public void b(java.util.ArrayList p3)
    {
        com.yunke.helper.autoTask.AiTaskExecuteService v3_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "data");
        com.yunke.helper.autoTask.AiTaskExecuteService v3_9 = ((com.yunke.common.net.entity.DownloadModel) kotlin.collections.CollectionsKt.firstOrNull(p3));
        if (v3_9 == null) {
            v3_2 = 0;
        } else {
            com.yunke.helper.autoTask.AiTaskExecuteService v3_10 = v3_9.getCopyFilePath();
            if (v3_10 == null) {
            } else {
                v3_2 = kotlin.text.StringsKt.trim(v3_10).toString();
            }
        }
        if (v3_2 == null) {
            v3_2 = "";
        }
        if (v3_2.length() != 0) {
            com.yunke.helper.autoTask.AiTaskExecuteService.f(this.b, this.a, this.c);
            return;
        } else {
            com.yunke.helper.autoTask.AiTaskExecuteService v3_6 = this.a.getTaskKey();
            com.yunke.repository.model.PublishScriptPayload v0_3 = new StringBuilder();
            v0_3.append("媒体下载后本地路径为空 taskKey=");
            v0_3.append(v3_6);
            com.yunke.util.j.c("AiTaskExecuteService", v0_3.toString());
            return;
        }
    }
}
