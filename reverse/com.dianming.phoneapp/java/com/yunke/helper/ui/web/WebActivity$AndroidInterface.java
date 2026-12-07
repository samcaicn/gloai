package com.yunke.helper.ui.web;
public final class WebActivity$AndroidInterface {
    public static final int b = 8;
    private final com.yunke.helper.ui.web.WebActivity a;

    static WebActivity$AndroidInterface()
    {
        return;
    }

    public WebActivity$AndroidInterface(com.yunke.helper.ui.web.WebActivity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "activity");
        this.a = p2;
        return;
    }

    private final byte[] a(android.graphics.Bitmap p5)
    {
        java.io.ByteArrayOutputStream v0_0 = 0;
        int v1 = 100;
        while (v1 > 10) {
            v0_0 = new java.io.ByteArrayOutputStream();
            p5.compress(android.graphics.Bitmap$CompressFormat.JPEG, v1, v0_0);
            v1 -= 10;
            if (v0_0.size() < 32768) {
                break;
            }
        }
        p5.recycle();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
        return v0_0.toByteArray();
    }

    private final String b(String p4)
    {
        long v0 = System.currentTimeMillis();
        if (p4 != null) {
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append(p4);
            v2_1.append(v0);
            return v2_1.toString();
        } else {
            return String.valueOf(v0);
        }
    }

    private final void c(String p4, String p5)
    {
        com.yunke.helper.ui.web.WebActivity$AndroidInterface$download$1 v1_6;
        com.yunke.helper.ui.web.WebActivity$AndroidInterface$download$1 v1_5 = this.a.getExternalCacheDir();
        if (v1_5 == null) {
            v1_6 = 0;
        } else {
            v1_6 = v1_5.getPath();
        }
        java.io.File v0_1 = new java.io.File(v1_6, "QRCode");
        if (!v0_1.exists()) {
            v0_1.mkdirs();
        }
        com.yunke.common.net.d.with().downloadFile(p4).enqueue(new com.yunke.helper.ui.web.WebActivity$AndroidInterface$download$1(v0_1, p5, this));
        return;
    }

    private final void f()
    {
        com.yunke.common.net.d.witchNewWxz().S0(new com.yunke.common.net.request.probe.ArticleDetailsBody().setForwardType(2)).enqueue(new com.yunke.helper.ui.web.WebActivity$AndroidInterface$showDialg$1(this));
        return;
    }

    public final com.yunke.helper.ui.web.WebActivity d()
    {
        return this.a;
    }

    public final void dowloadImage(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "url");
        this.c(p2, "qrcode.png");
        return;
    }

    public final void e(String p2, String p3, String p4, String p5, int p6)
    {
        com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req v2_1 = new com.tencent.mm.opensdk.modelmsg.WXWebpageObject();
        v2_1.webpageUrl = p3;
        String v3_2 = new com.tencent.mm.opensdk.modelmsg.WXMediaMessage(v2_1);
        if (android.text.TextUtils.isEmpty(p4)) {
            p4 = " ";
        }
        v3_2.title = p4;
        if (android.text.TextUtils.isEmpty(p5)) {
            p5 = " ";
        }
        v3_2.description = p5;
        com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req v2_5 = android.graphics.BitmapFactory.decodeResource(this.a.getResources(), 2131233162);
        com.tencent.mm.opensdk.openapi.IWXAPI v4_3 = android.graphics.Bitmap.createScaledBitmap(v2_5, 120, 120, 1);
        v2_5.recycle();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "thumbBmp");
        v3_2.thumbData = this.a(v4_3);
        com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req v2_9 = new com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req();
        v2_9.transaction = this.b("webpage");
        v2_9.message = v3_2;
        v2_9.scene = p6;
        String v3_5 = com.yunke.helper.a0.n().p().s0(1);
        com.tencent.mm.opensdk.openapi.IWXAPI v4_7 = com.tencent.mm.opensdk.openapi.WXAPIFactory.createWXAPI(this.a, v3_5, 1);
        v4_7.registerApp(v3_5);
        v4_7.sendReq(v2_9);
        return;
    }

    public final void finish()
    {
        this.a.finish();
        return;
    }

    public final void openBrowser(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "url");
        if (!android.text.TextUtils.isEmpty(p4)) {
            android.content.Intent v1_1 = new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse(p4));
            if (v1_1.resolveActivity(this.a.getPackageManager()) != null) {
                this.a.startActivity(v1_1);
            }
            com.blankj.utilcode.util.v.b(p4);
            com.yunke.helper.util.f.a("链接已复制到粘贴板，如遇异常请手动打开浏览器访问");
            return;
        } else {
            com.yunke.helper.util.f.a("获取地址失败，请稍后再试～");
            return;
        }
    }

    public final void payVip(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "type");
        com.yunke.helper.ui.web.WebActivity v1 = this.a;
        android.content.Intent v2_1 = new android.content.Intent();
        v2_1.putExtra("type", p4);
        v2_1.setClass(this.a, com.yunke.helper.ui.web.PayVipWebView);
        v1.startActivity(v2_1);
        this.a.finish();
        return;
    }

    public final void share()
    {
        this.f();
        return;
    }
}
