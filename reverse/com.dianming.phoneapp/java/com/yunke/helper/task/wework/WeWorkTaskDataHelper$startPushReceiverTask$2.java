package com.yunke.helper.task.wework;
public final class WeWorkTaskDataHelper$startPushReceiverTask$2 implements com.yunke.service.DownloadResourcesCallBack {
    final synthetic android.content.Context a;
    final synthetic kotlin.jvm.internal.Ref$ObjectRef b;
    final synthetic kotlin.jvm.internal.Ref$ObjectRef c;
    final synthetic java.util.ArrayList d;
    final synthetic String e;
    final synthetic String f;
    final synthetic int g;
    final synthetic kotlin.jvm.internal.Ref$BooleanRef h;
    final synthetic String i;
    final synthetic kotlin.jvm.internal.Ref$BooleanRef j;

    WeWorkTaskDataHelper$startPushReceiverTask$2(android.content.Context p1, kotlin.jvm.internal.Ref$ObjectRef p2, kotlin.jvm.internal.Ref$ObjectRef p3, java.util.ArrayList p4, String p5, String p6, int p7, kotlin.jvm.internal.Ref$BooleanRef p8, String p9, kotlin.jvm.internal.Ref$BooleanRef p10)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        this.h = p8;
        this.i = p9;
        this.j = p10;
        return;
    }

    public void a(String p3)
    {
        String v0_1 = new StringBuilder();
        v0_1.append("-------下载失败2222 ");
        if (p3 == null) {
            p3 = "msg为空";
        }
        v0_1.append(p3);
        com.yunke.util.j.c("wxz", v0_1.toString());
        com.yunke.helper.util.f.a("下载失败!");
        return;
    }

    public void b(java.util.ArrayList p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "data");
        com.yunke.util.j.d("---下载成功------");
        if (!com.yunke.helper.task.m4.e5(com.blankj.utilcode.util.a.x(this.a), ((String) this.b.element), ((String) this.c.element), this.d.size(), this.e, this.f, this.g, this.h.element, this.i, this.j.element)) {
            com.yunke.util.j.d("---执行失败111------");
            return;
        } else {
            com.yunke.util.j.d("---执行成功111------");
            return;
        }
    }
}
