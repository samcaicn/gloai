package com.yunke.helper.ui.notificationAuto;
public final class AutoVoiceDataUtil$downloadAndStartTask$1 implements com.yunke.service.DownloadResourcesCallBack {
    final synthetic android.content.Context a;

    AutoVoiceDataUtil$downloadAndStartTask$1(android.content.Context p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        int v0_1 = new StringBuilder();
        v0_1.append("---语音关键词匹配，下载失败");
        v0_1.append(p3);
        com.yunke.util.j.d(v0_1.toString());
        com.yunke.helper.task.TaskId.get().voiceForwarding = 0;
        return;
    }

    public void b(java.util.ArrayList p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "data");
        android.app.Application v0_2 = com.yunke.util.GsonUtils.a;
        String v1_3 = v0_2.d(p5);
        StringBuilder v2_3 = new StringBuilder();
        v2_3.append("---语音关键词匹配，下载成功-----");
        v2_3.append(v1_3);
        com.yunke.util.j.d(v2_3.toString());
        String v1_1 = com.yunke.util.LogUtils.a;
        android.app.Application v0_1 = v0_2.d(p5);
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("下载成功---");
        v2_1.append(v0_1);
        v1_1.c(v2_1.toString());
        if (((com.yunke.common.net.entity.DownloadModel) p5.get(0)).getVoiceDuration() > 0) {
            android.app.Application v0_5 = this.a;
            if (v0_5 == null) {
                v0_5 = com.yunke.helper.UiApp.mContext;
            }
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "context ?: UiApp.mContext");
            com.yunke.helper.ui.automaticHosting.AutomaticHostingHelper.a.k(v0_5);
            return;
        } else {
            v1_1.c("当前语音文件异常}");
            return;
        }
    }
}
