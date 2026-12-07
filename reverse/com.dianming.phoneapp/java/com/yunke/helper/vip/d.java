package com.yunke.helper.vip;
public class d {
    private static com.yunke.helper.vip.d b;
    private com.tencent.mm.opensdk.openapi.IWXAPI a;

    public d()
    {
        return;
    }

    private static String a(String p3)
    {
        if (p3 != null) {
            StringBuilder v0_2 = new StringBuilder();
            v0_2.append(p3);
            v0_2.append(System.currentTimeMillis());
            return v0_2.toString();
        } else {
            return String.valueOf(System.currentTimeMillis());
        }
    }

    public static com.yunke.helper.vip.d b(android.content.Context p2)
    {
        if (com.yunke.helper.vip.d.b == null) {
            com.yunke.helper.vip.d v2_5 = new com.yunke.helper.vip.d();
            com.yunke.helper.vip.d.b = v2_5;
            v2_5.a = com.tencent.mm.opensdk.openapi.WXAPIFactory.createWXAPI(com.yunke.helper.UiApp.mContext, 0);
            com.yunke.helper.vip.d.b.a.registerApp("wx0a85c1f6e0d438a7");
        }
        return com.yunke.helper.vip.d.b;
    }

    private static void c()
    {
        com.yunke.common.net.d.witchNewWxz().r2(new com.yunke.common.net.request.StatsCountBody().setType(150).setCount(1)).enqueue(new com.yunke.helper.vip.d$d());
        return;
    }

    public void d(android.app.Activity p10, String p11, int p12, int p13)
    {
        com.yunke.helper.task.m4.Y1(p10, p11, p12, 1, "", 1, 0, 1, 0);
        if (p13 > null) {
            if (p13 != 150) {
                com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(p13).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()).toString()).setForward("1")).enqueue(new com.yunke.helper.vip.d$c(this));
            } else {
                com.yunke.helper.vip.d.c();
                return;
            }
        }
        return;
    }

    public void e(android.app.Activity p3, android.graphics.Bitmap p4, int p5)
    {
        if (!android.text.TextUtils.isEmpty("wx0a85c1f6e0d438a7")) {
            com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req v0_4 = new com.tencent.mm.opensdk.modelmsg.WXImageObject(p4);
            com.tencent.mm.opensdk.openapi.IWXAPI v4_4 = new com.tencent.mm.opensdk.modelmsg.WXMediaMessage();
            v4_4.mediaObject = v0_4;
            com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req v0_1 = new com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req();
            v0_1.transaction = com.yunke.helper.vip.d.a("img");
            v0_1.message = v4_4;
            v0_1.scene = 1;
            this.a.sendReq(v0_1);
            com.yunke.helper.task.m4.F4(p3, p5);
            return;
        } else {
            com.yunke.helper.util.f.a("微信appid为空");
            return;
        }
    }

    public void f(android.content.Context p2, String p3, String p4, String p5, String p6)
    {
        if (!android.text.TextUtils.isEmpty("wx0a85c1f6e0d438a7")) {
            com.tencent.mm.opensdk.modelmsg.WXMusicObject v0_3 = new com.tencent.mm.opensdk.modelmsg.WXMusicObject();
            v0_3.musicDataUrl = p3;
            v0_3.musicLowBandDataUrl = p3;
            v0_3.musicLowBandUrl = p6;
            com.tencent.mm.opensdk.openapi.IWXAPI v3_1 = new com.tencent.mm.opensdk.modelmsg.WXMediaMessage();
            v3_1.mediaObject = v0_3;
            v3_1.title = p4;
            v3_1.description = p5;
            v3_1.thumbData = i3.e.a(android.graphics.BitmapFactory.decodeResource(p2.getResources(), 2131233240), 1);
            com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req v2_5 = new com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req();
            v2_5.transaction = com.yunke.helper.vip.d.a("music");
            v2_5.message = v3_1;
            v2_5.scene = 2;
            this.a.sendReq(v2_5);
            return;
        } else {
            com.yunke.helper.util.f.a("微信appid为空");
            return;
        }
    }

    public void g(android.content.Context p3, android.graphics.Bitmap p4, String p5)
    {
        if (!android.text.TextUtils.isEmpty("wx0a85c1f6e0d438a7")) {
            com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req v0_4 = new com.tencent.mm.opensdk.modelmsg.WXImageObject(p4);
            com.tencent.mm.opensdk.openapi.IWXAPI v4_4 = new com.tencent.mm.opensdk.modelmsg.WXMediaMessage();
            v4_4.mediaObject = v0_4;
            com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req v0_1 = new com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req();
            v0_1.transaction = com.yunke.helper.vip.d.a("img");
            v0_1.message = v4_4;
            v0_1.scene = 0;
            this.a.sendReq(v0_1);
            com.yunke.helper.task.m4.H4(p3, p5);
            return;
        } else {
            com.yunke.helper.util.f.a("微信appid为空");
            return;
        }
    }

    public void h(android.content.Context p3, android.graphics.Bitmap p4, String p5, int p6)
    {
        if (!android.text.TextUtils.isEmpty("wx0a85c1f6e0d438a7")) {
            com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req v0_4 = new com.tencent.mm.opensdk.modelmsg.WXImageObject(p4);
            com.yunke.helper.vip.d$b v4_11 = new com.tencent.mm.opensdk.modelmsg.WXMediaMessage();
            v4_11.mediaObject = v0_4;
            com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req v0_1 = new com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req();
            v0_1.transaction = com.yunke.helper.vip.d.a("img");
            v0_1.message = v4_11;
            v0_1.scene = 0;
            this.a.sendReq(v0_1);
            com.yunke.helper.task.m4.H4(p3, p5);
            if (p6 > null) {
                if (p6 != 150) {
                    com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(p6).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()).toString()).setForward("1")).enqueue(new com.yunke.helper.vip.d$b(this));
                } else {
                    com.yunke.helper.vip.d.c();
                    return;
                }
            }
            return;
        } else {
            com.yunke.helper.util.f.a("微信appid为空");
            return;
        }
    }

    public void i(android.content.Context p3, android.graphics.Bitmap p4, String p5)
    {
        if (!android.text.TextUtils.isEmpty("wx0a85c1f6e0d438a7")) {
            com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req v0_4 = new com.tencent.mm.opensdk.modelmsg.WXImageObject(p4);
            com.tencent.mm.opensdk.openapi.IWXAPI v4_4 = new com.tencent.mm.opensdk.modelmsg.WXMediaMessage();
            v4_4.mediaObject = v0_4;
            com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req v0_1 = new com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req();
            v0_1.transaction = com.yunke.helper.vip.d.a("img");
            v0_1.message = v4_4;
            v0_1.scene = 1;
            this.a.sendReq(v0_1);
            com.yunke.helper.task.m4.I4(p3, p5);
            return;
        } else {
            com.yunke.helper.util.f.a("微信appid为空");
            return;
        }
    }

    public void j(android.content.Context p3, android.graphics.Bitmap p4, String p5, int p6)
    {
        if (!android.text.TextUtils.isEmpty("wx0a85c1f6e0d438a7")) {
            com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req v0_4 = new com.tencent.mm.opensdk.modelmsg.WXImageObject(p4);
            com.yunke.helper.vip.d$a v4_11 = new com.tencent.mm.opensdk.modelmsg.WXMediaMessage();
            v4_11.mediaObject = v0_4;
            com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req v0_1 = new com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req();
            v0_1.transaction = com.yunke.helper.vip.d.a("img");
            v0_1.message = v4_11;
            v0_1.scene = 1;
            this.a.sendReq(v0_1);
            com.yunke.helper.task.m4.I4(p3, p5);
            if (p6 > null) {
                if (p6 != 150) {
                    com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(p6).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()).toString()).setForward("1")).enqueue(new com.yunke.helper.vip.d$a(this));
                } else {
                    com.yunke.helper.vip.d.c();
                    return;
                }
            }
            return;
        } else {
            com.yunke.helper.util.f.a("微信appid为空");
            return;
        }
    }

    public void k(android.content.Context p3, android.graphics.Bitmap p4, String p5)
    {
        if (!android.text.TextUtils.isEmpty("wx0a85c1f6e0d438a7")) {
            com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req v0_4 = new com.tencent.mm.opensdk.modelmsg.WXImageObject(p4);
            com.tencent.mm.opensdk.openapi.IWXAPI v4_4 = new com.tencent.mm.opensdk.modelmsg.WXMediaMessage();
            v4_4.mediaObject = v0_4;
            com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req v0_1 = new com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req();
            v0_1.transaction = com.yunke.helper.vip.d.a("img");
            v0_1.message = v4_4;
            v0_1.scene = 1;
            this.a.sendReq(v0_1);
            com.yunke.helper.task.m4.H4(p3, p5);
            return;
        } else {
            com.yunke.helper.util.f.a("微信appid为空");
            return;
        }
    }
}
