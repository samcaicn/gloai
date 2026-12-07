package com.yunke.helper.service;
public final class WxgVoiceTaskService extends android.app.IntentService {
    public static final int a;

    static WxgVoiceTaskService()
    {
        return;
    }

    public WxgVoiceTaskService()
    {
        super(com.yunke.helper.service.WxgVoiceTaskService.getName());
        return;
    }

    public final void a(android.content.Context p6, com.yunke.common.net.entity.WxgVoiceTaskEntity p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "wxgVoiceTaskEntity");
        java.util.ArrayList v0_4 = p7.getAnswerInfo();
        if ((v0_4 != null) && (v0_4.length() != 0)) {
            java.util.ArrayList v0_2 = new java.util.ArrayList();
            v0_2.add(new com.yunke.common.net.entity.DownloadModel(p7.getAnswerInfo(), "voice"));
            if (v0_2.isEmpty()) {
                com.yunke.util.j.d("---没有获取到下载内容--结束");
                com.yunke.helper.script.Script.a.U(0);
                return;
            } else {
                com.yunke.service.DownloadResourcesService.e.e(p6, v0_2, new com.yunke.helper.service.WxgVoiceTaskService$downloadAndStartTask$1(p7, this));
                return;
            }
        } else {
            com.yunke.util.j.d("---当前下载链接有问题，直接结束");
            com.yunke.helper.script.Script.a.U(0);
            return;
        }
    }

    public final void b()
    {
        com.yunke.util.j.d("---getNewVoiceTask---");
        com.yunke.helper.script.Script.a.U(1);
        com.yunke.common.net.d.F().o(new com.yunke.common.net.request.EmptyBody()).enqueue(new com.yunke.helper.service.WxgVoiceTaskService$getNewVoiceTask$1(this));
        return;
    }

    public final void c(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "bodyString");
        com.yunke.util.j.d("---pushVoiceTaskLog---");
        if (p3.length() != 0) {
            com.yunke.common.net.d.F().q(((com.yunke.common.net.request.WxgVoiceResultBody) com.yunke.util.GsonUtils.a.a(p3, com.yunke.common.net.request.WxgVoiceResultBody))).enqueue(new com.yunke.helper.service.WxgVoiceTaskService$pushVoiceTaskLog$1(this));
            return;
        } else {
            return;
        }
    }

    protected void onHandleIntent(android.content.Intent p4)
    {
        com.yunke.util.LogUtils.a.c("-----WxgVoiceTaskService-----");
        if (p4 != null) {
            int v0_13 = p4.getStringExtra("type");
            String v1_8 = new StringBuilder();
            v1_8.append("---SERVICE--启动成功--当前type--");
            v1_8.append(v0_13);
            com.yunke.util.j.d(v1_8.toString());
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_13, "pull")) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(v0_13, "push")) {
                    com.yunke.helper.script.Script v4_1 = p4.getStringExtra("body");
                    int v0_4 = new StringBuilder();
                    v0_4.append("---传递的body：");
                    v0_4.append(v4_1);
                    com.yunke.util.j.d(v0_4.toString());
                    if (android.text.TextUtils.isEmpty(v4_1)) {
                        com.yunke.helper.script.Script.a.T(0);
                    } else {
                        this.c(String.valueOf(v4_1));
                        return;
                    }
                }
            } else {
                com.yunke.helper.script.Script v4_4 = com.yunke.helper.script.Script.a;
                if (!v4_4.p()) {
                    com.yunke.helper.ui.automaticHosting.AutomaticHostingHelper.a.k(this);
                    this.b();
                    return;
                } else {
                    com.yunke.util.j.d("---当前语音正在执行，不去获取接口---");
                    com.yunke.helper.script.Script v4_6 = v4_4.o();
                    int v0_12 = new StringBuilder();
                    v0_12.append("---另一个状态--");
                    v0_12.append(v4_6);
                    com.yunke.util.j.d(v0_12.toString());
                    return;
                }
            }
        }
        return;
    }
}
