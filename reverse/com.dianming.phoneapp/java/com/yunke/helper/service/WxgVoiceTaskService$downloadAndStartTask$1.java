package com.yunke.helper.service;
public final class WxgVoiceTaskService$downloadAndStartTask$1 implements com.yunke.service.DownloadResourcesCallBack {
    final synthetic com.yunke.common.net.entity.WxgVoiceTaskEntity a;
    final synthetic com.yunke.helper.service.WxgVoiceTaskService b;

    WxgVoiceTaskService$downloadAndStartTask$1(com.yunke.common.net.entity.WxgVoiceTaskEntity p1, com.yunke.helper.service.WxgVoiceTaskService p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(String p3)
    {
        int v0_1 = new StringBuilder();
        v0_1.append("---语音关键词匹配，下载失败");
        v0_1.append(p3);
        com.yunke.util.j.d(v0_1.toString());
        com.yunke.helper.script.Script.a.U(0);
        return;
    }

    public void b(java.util.ArrayList p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "data");
        String v1_10 = ((com.yunke.common.net.entity.DownloadModel) p6.get(0)).getFilePath();
        String v2_1 = ((com.yunke.common.net.entity.DownloadModel) p6.get(0)).getVoiceDuration();
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("---下载成功--去执行任务---");
        v3_1.append(v1_10);
        v3_1.append("---");
        v3_1.append(v2_1);
        com.yunke.util.j.d(v3_1.toString());
        this.a.setVoicePath(((com.yunke.common.net.entity.DownloadModel) p6.get(0)).getFilePath());
        this.a.setVoiceDuration(((com.yunke.common.net.entity.DownloadModel) p6.get(0)).getVoiceDuration());
        com.yunke.helper.script.util.WechatScriptUtil.a.R(this.b, "", this.a.getFriendWechatId());
        com.yunke.helper.script.Script.a.N(new com.yunke.helper.service.WxgVoiceTaskService$downloadAndStartTask$1$a(this.a), "发送语音内容");
        return;
    }
}
