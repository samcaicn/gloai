package com.yunke.helper.vip;
public class c {
    public static String b = "";
    public static String c = "";
    public static String d = "";
    public static String e = "";
    public static final String f = "Sign=WXPay";
    private static com.yunke.helper.vip.c g;
    private com.tencent.mm.opensdk.openapi.IWXAPI a;

    private c()
    {
        return;
    }

    private static byte[] a(android.graphics.Bitmap p4)
    {
        java.io.ByteArrayOutputStream v0_0 = 0;
        int v1 = 100;
        while (v1 > 10) {
            v0_0 = new java.io.ByteArrayOutputStream();
            p4.compress(android.graphics.Bitmap$CompressFormat.JPEG, v1, v0_0);
            v1 -= 10;
            if (v0_0.size() < 32768) {
                break;
            }
        }
        p4.recycle();
        return v0_0.toByteArray();
    }

    private static String b(String p3)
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

    public static com.yunke.helper.vip.c d(android.content.Context p2)
    {
        if (com.yunke.helper.vip.c.g == null) {
            com.yunke.helper.vip.c v2_5 = new com.yunke.helper.vip.c();
            com.yunke.helper.vip.c.g = v2_5;
            v2_5.a = com.tencent.mm.opensdk.openapi.WXAPIFactory.createWXAPI(com.yunke.helper.UiApp.mContext, 0);
            com.yunke.helper.vip.c.g.a.registerApp(com.yunke.helper.vip.c.b);
        }
        return com.yunke.helper.vip.c.g;
    }

    public static boolean h(android.content.Context p2)
    {
        String v0_1 = com.tencent.mm.opensdk.openapi.WXAPIFactory.createWXAPI(p2, 0);
        v0_1.registerApp("wx0a85c1f6e0d438a7");
        if (!v0_1.isWXAppInstalled()) {
            com.yunke.common.util.a.b(p2, "微信未安装");
            return 0;
        } else {
            int v2_3 = new com.tencent.mm.opensdk.modelmsg.SendAuth$Req();
            v2_3.scope = "snsapi_userinfo";
            v2_3.state = "wechat_wxz_tx";
            v0_1.sendReq(v2_3);
            return 1;
        }
    }

    private void j(String p2, String p3, String p4, String p5, String p6, String p7)
    {
        if (this.a.isWXAppInstalled()) {
            com.tencent.mm.opensdk.modelpay.PayReq v0_3 = new com.tencent.mm.opensdk.modelpay.PayReq();
            v0_3.appId = p2;
            v0_3.partnerId = p3;
            v0_3.prepayId = p4;
            v0_3.packageValue = "Sign=WXPay";
            v0_3.nonceStr = p5;
            v0_3.timeStamp = p6;
            v0_3.sign = p7;
            this.a.sendReq(v0_3);
        }
        return;
    }

    private static void k()
    {
        com.yunke.common.net.d.witchNewWxz().r2(new com.yunke.common.net.request.StatsCountBody().setType(150).setCount(1)).enqueue(new com.yunke.helper.vip.c$b());
        return;
    }

    public byte[] c(android.graphics.Bitmap p7, long p8, boolean p10)
    {
        byte[] v8_2;
        new android.graphics.Canvas(p7);
        java.io.ByteArrayOutputStream v0_2 = new java.io.ByteArrayOutputStream();
        int v1_5 = android.graphics.Bitmap$CompressFormat.JPEG;
        int v2 = 100;
        p7.compress(v1_5, 100, v0_2);
        if (((long) v0_2.size()) > p8) {
            v0_2.reset();
            int v3_1 = 0;
            p7.compress(v1_5, 0, v0_2);
            if (((long) v0_2.size()) < p8) {
                int v1_2 = 0;
                while (v3_1 < v2) {
                    v1_2 = ((v3_1 + v2) / 2);
                    v0_2.reset();
                    p7.compress(android.graphics.Bitmap$CompressFormat.JPEG, v1_2, v0_2);
                    long v4_4 = ((long) v0_2.size()) cmp p8;
                    if (v4_4 == 0) {
                        break;
                    }
                    if (v4_4 <= 0) {
                        v3_1 = (v1_2 + 1);
                    } else {
                        v2 = (v1_2 - 1);
                    }
                }
                if (v2 == (v1_2 - 1)) {
                    v0_2.reset();
                    p7.compress(android.graphics.Bitmap$CompressFormat.JPEG, v3_1, v0_2);
                }
                v8_2 = v0_2.toByteArray();
            } else {
                v8_2 = v0_2.toByteArray();
            }
        } else {
            v8_2 = v0_2.toByteArray();
        }
        if ((p10) && (!p7.isRecycled())) {
            p7.recycle();
        }
        return v8_2;
    }

    public com.tencent.mm.opensdk.openapi.IWXAPI e()
    {
        return this.a;
    }

    public void f(String p12)
    {
        if (!android.text.TextUtils.isEmpty(com.yunke.helper.vip.c.b)) {
            String v0_6 = new java.util.TreeMap();
            String v8 = java.util.UUID.randomUUID().toString().replace("-", "");
            String v9 = String.valueOf((System.currentTimeMillis() / 1000));
            v0_6.put("appid", com.yunke.helper.vip.c.b);
            v0_6.put("partnerid", com.yunke.helper.vip.c.d);
            v0_6.put("prepayid", p12);
            v0_6.put("package", "Sign=WXPay");
            v0_6.put("noncestr", v8);
            v0_6.put("timestamp", v9);
            StringBuilder v1_9 = new StringBuilder();
            java.util.Iterator v2_5 = v0_6.keySet().iterator();
            while (v2_5.hasNext()) {
                String v3_4 = ((String) v2_5.next());
                v1_9.append(v3_4);
                v1_9.append("=");
                v1_9.append(v0_6.get(v3_4));
                v1_9.append("&");
            }
            v1_9.append("key=");
            v1_9.append(com.yunke.helper.vip.c.e);
            this.j(com.yunke.helper.vip.c.b, com.yunke.helper.vip.c.d, p12, v8, v9, com.yunke.common.utils.r.a(v1_9.toString()).toUpperCase());
            return;
        } else {
            com.yunke.helper.util.f.a("微信appid为空");
            return;
        }
    }

    public void g(String p1, String p2, String p3, String p4, String p5, String p6)
    {
        this.j(p1, p2, p3, p4, p5, p6);
        return;
    }

    public void i()
    {
        if (!android.text.TextUtils.isEmpty(com.yunke.helper.vip.c.b)) {
            if (this.a.isWXAppInstalled()) {
                com.tencent.mm.opensdk.modelmsg.SendAuth$Req v0_6 = new com.tencent.mm.opensdk.modelmsg.SendAuth$Req();
                v0_6.scope = "snsapi_userinfo";
                this.a.sendReq(v0_6);
            }
            return;
        } else {
            com.yunke.helper.util.f.a("微信appid为空");
            return;
        }
    }

    public void l(android.app.Activity p10, String p11, int p12, int p13)
    {
        com.yunke.helper.task.m4.Y1(p10, p11, p12, 1, "", 1, 0, 1, 0);
        if (p13 > null) {
            if (p13 != 150) {
                com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(p13).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()).toString()).setForward("1")).enqueue(new com.yunke.helper.vip.c$a(this));
            } else {
                com.yunke.helper.vip.c.k();
                return;
            }
        }
        return;
    }

    public void m(android.content.Context p5, String p6)
    {
        String v0_3;
        String v0_1 = new com.tencent.mm.opensdk.modelmsg.WXMiniProgramObject();
        v0_1.webpageUrl = "http://www.qq.com";
        v0_1.miniprogramType = 0;
        v0_1.userName = "gh_2678a3e42754";
        int v2_7 = new StringBuilder();
        v2_7.append("pages/task/index?taskKey=");
        v2_7.append(p6);
        v0_1.path = v2_7.toString();
        com.tencent.mm.opensdk.openapi.IWXAPI v6_3 = new com.tencent.mm.opensdk.modelmsg.WXMediaMessage(v0_1);
        String v0_2 = com.yunke.login.m1.a();
        if (android.text.TextUtils.isEmpty(v0_2.getName())) {
            v0_3 = v0_2.getPhone();
        } else {
            v0_3 = v0_2.getName();
        }
        int v2_3 = new StringBuilder();
        v2_3.append(v0_3);
        v2_3.append("邀请你执行任务得奖励");
        v6_3.title = v2_3.toString();
        v6_3.description = "";
        com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req v5_2 = android.graphics.BitmapFactory.decodeResource(p5.getResources(), 2131232352);
        String v0_9 = android.graphics.Bitmap.createScaledBitmap(v5_2, 325, 325, 1);
        v5_2.recycle();
        v6_3.thumbData = i3.e.a(v0_9, 1);
        com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req v5_5 = new com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req();
        v5_5.transaction = com.yunke.helper.vip.c.b("miniProgram");
        v5_5.message = v6_3;
        v5_5.scene = 0;
        this.a.sendReq(v5_5);
        return;
    }

    public void n(android.content.Context p3, android.graphics.Bitmap p4, String p5)
    {
        if (!android.text.TextUtils.isEmpty("wx0a85c1f6e0d438a7")) {
            com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req v0_4 = new com.tencent.mm.opensdk.modelmsg.WXImageObject(p4);
            com.tencent.mm.opensdk.openapi.IWXAPI v4_4 = new com.tencent.mm.opensdk.modelmsg.WXMediaMessage();
            v4_4.mediaObject = v0_4;
            com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req v0_1 = new com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req();
            v0_1.transaction = com.yunke.helper.vip.c.b("img");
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

    public void o(android.content.Context p3, String p4, String p5, android.graphics.Bitmap p6, String p7)
    {
        com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req v3_1 = new com.tencent.mm.opensdk.modelmsg.WXMiniProgramObject();
        v3_1.webpageUrl = "http://www.qq.com";
        v3_1.miniprogramType = 0;
        v3_1.userName = "gh_2678a3e42754";
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("pages/red-envelope/draw/index?redEnvelopeId=");
        v0_2.append(p7);
        v3_1.path = v0_2.toString();
        com.tencent.mm.opensdk.modelmsg.WXMediaMessage v7_3 = new com.tencent.mm.opensdk.modelmsg.WXMediaMessage(v3_1);
        v7_3.title = p4;
        v7_3.thumbData = i3.e.a(p6, 1);
        com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req v3_5 = new com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req();
        v3_5.transaction = com.yunke.helper.vip.c.b("miniProgram");
        v3_5.message = v7_3;
        v3_5.scene = 0;
        this.a.sendReq(v3_5);
        return;
    }
}
