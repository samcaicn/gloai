package com.yunke.rpa.capture;
public final class ScreenCaptureService$saveWechatHead$1 extends com.yunke.net.a {
    final synthetic java.io.File a;
    final synthetic com.yunke.rpa.capture.ScreenCaptureService b;
    final synthetic String c;
    final synthetic String d;
    final synthetic int e;
    final synthetic int f;
    final synthetic String g;
    final synthetic String h;
    final synthetic String i;
    final synthetic int j;

    ScreenCaptureService$saveWechatHead$1(java.io.File p1, com.yunke.rpa.capture.ScreenCaptureService p2, String p3, String p4, int p5, int p6, String p7, String p8, String p9, int p10)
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

    public void onSuccess(com.yunke.entity.YunkeDataEntity p11)
    {
        java.io.File v11_4;
        if (p11 == null) {
            v11_4 = 0;
        } else {
            java.io.File v11_3 = ((com.yunke.common.net.entity.FileEntity) p11.getData());
            if (v11_3 == null) {
            } else {
                v11_4 = v11_3.getFilePath();
            }
        }
        String v8 = v11_4;
        com.yunke.rpa.capture.ScreenCaptureService v0_1 = new StringBuilder();
        v0_1.append("url地址:");
        v0_1.append(v8);
        com.yunke.util.LogUtils.a.c(v0_1.toString());
        if (v8 != null) {
            com.yunke.rpa.capture.ScreenCaptureService.a(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, v8, this.j);
        }
        this.a.delete();
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
