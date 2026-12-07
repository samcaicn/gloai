package com.yunke.helper.service;
public final class TransferCallbackService extends android.app.IntentService {
    public static final int a;

    static TransferCallbackService()
    {
        return;
    }

    public TransferCallbackService()
    {
        super("javaClass");
        return;
    }

    public static synthetic void a(com.yunke.helper.service.TransferCallbackService p0, CharSequence p1)
    {
        com.yunke.helper.service.TransferCallbackService.m(p0, p1);
        return;
    }

    private final byte[] b(android.graphics.Bitmap p5)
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

    private final String d(String p4)
    {
        if (p4 != null) {
            long v0_1 = System.currentTimeMillis();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append(p4);
            v2_1.append(v0_1);
            return v2_1.toString();
        } else {
            return String.valueOf(System.currentTimeMillis());
        }
    }

    private final void e(String p5, String p6, String p7, String p8)
    {
        com.tencent.mm.opensdk.openapi.IWXAPI v2 = com.tencent.mm.opensdk.openapi.WXAPIFactory.createWXAPI(this, "wx0a85c1f6e0d438a7", 1);
        v2.registerApp("wx0a85c1f6e0d438a7");
        com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req v0_2 = new com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req();
        String v3_2 = new com.tencent.mm.opensdk.modelmsg.WXMusicObject();
        v3_2.musicDataUrl = p5;
        v3_2.musicLowBandDataUrl = p5;
        v3_2.musicLowBandUrl = p8;
        int v5_2 = new com.tencent.mm.opensdk.modelmsg.WXMediaMessage();
        v5_2.mediaObject = v3_2;
        if (android.text.TextUtils.isEmpty(p6)) {
            p6 = "";
        }
        v5_2.title = p6;
        if (android.text.TextUtils.isEmpty(p7)) {
            p7 = "";
        }
        v5_2.description = p7;
        String v6_3 = android.graphics.BitmapFactory.decodeResource(this.getResources(), 2131233240);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "thumb");
        v5_2.thumbData = this.c(v6_3, 1);
        v0_2.transaction = this.d("music");
        v0_2.message = v5_2;
        v0_2.scene = 2;
        v2.sendReq(v0_2);
        return;
    }

    private final void f(java.util.List p9)
    {
        if ((p9 != null) && (!p9.isEmpty())) {
            android.content.Intent v0_2 = new android.content.Intent();
            v0_2.setComponent(new android.content.ComponentName("com.tencent.mm", "com.tencent.mm.ui.tools.ShareImgUI"));
            v0_2.setAction("android.intent.action.SEND_MULTIPLE");
            v0_2.setType("image/*");
            java.util.ArrayList v1_3 = new java.util.ArrayList();
            int v2_1 = com.yunke.util.GsonUtils.a.d(p9);
            String v3_1 = new StringBuilder();
            v3_1.append("-----------分享好友-图片  fileName=");
            v3_1.append(v2_1);
            com.yunke.util.j.c("wxz", v3_1.toString());
            String v9_1 = p9.iterator();
            while (v9_1.hasNext()) {
                int v2_7 = ((String) v9_1.next());
                StringBuilder v5_2 = new java.io.File(v2_7).exists();
                StringBuilder v6_1 = new StringBuilder();
                v6_1.append("-----------分享好友-图片  filePath=");
                v6_1.append(v2_7);
                v6_1.append(" ");
                v6_1.append(v5_2);
                com.yunke.util.j.c("wxz", v6_1.toString());
                try {
                    int v2_9 = android.net.Uri.fromFile(new java.io.File(v2_7));
                } catch (Exception) {
                    v2_9 = 0;
                }
                StringBuilder v5_7 = new StringBuilder();
                v5_7.append("-----------分享好友-图片  uri=");
                v5_7.append(v2_9);
                com.yunke.util.j.c("wxz", v5_7.toString());
                if (v2_9 != 0) {
                    v1_3.add(v2_9);
                }
            }
            String v9_3 = com.yunke.util.GsonUtils.a.d(v1_3);
            int v2_5 = new StringBuilder();
            v2_5.append("-----------分享好友-图片  uri=");
            v2_5.append(v9_3);
            com.yunke.util.j.c("wxz", v2_5.toString());
            v0_2.putParcelableArrayListExtra("android.intent.extra.STREAM", v1_3);
            this.startActivity(v0_2);
        }
        return;
    }

    private final void g(String p6)
    {
        if (!android.text.TextUtils.isEmpty(p6)) {
            android.content.Intent v0_2 = new android.content.Intent();
            v0_2.setComponent(new android.content.ComponentName("com.tencent.mm", "com.tencent.mm.ui.tools.ShareImgUI"));
            v0_2.setAction("android.intent.action.SEND");
            v0_2.setFlags(185073665);
            v0_2.setType("video/*");
            try {
                String v3_1 = new StringBuilder();
                v3_1.append("-----------分享好友-视频 videoPath=");
                v3_1.append(p6);
                v3_1.append(" uri=");
                v3_1.append(0);
                com.yunke.util.j.c("wxz", v3_1.toString());
            } catch (Exception) {
            }
            v0_2.putExtra("android.intent.extra.STREAM", android.net.Uri.fromFile(new java.io.File(p6)));
            this.startActivity(v0_2);
        }
        return;
    }

    private final void h(String p4, int p5)
    {
        com.tencent.mm.opensdk.modelmsg.WXMediaMessage v4_1 = android.graphics.BitmapFactory.decodeFile(p4);
        if (v4_1 != null) {
            com.tencent.mm.opensdk.openapi.IWXAPI v0_1 = com.tencent.mm.opensdk.openapi.WXAPIFactory.createWXAPI(this, "wx0a85c1f6e0d438a7", 1);
            v0_1.registerApp("wx0a85c1f6e0d438a7");
            com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req v1_4 = new com.tencent.mm.opensdk.modelmsg.WXImageObject(v4_1);
            com.tencent.mm.opensdk.modelmsg.WXMediaMessage v4_3 = new com.tencent.mm.opensdk.modelmsg.WXMediaMessage();
            v4_3.mediaObject = v1_4;
            com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req v1_1 = new com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req();
            v1_1.transaction = this.d("img");
            v1_1.message = v4_3;
            v1_1.scene = p5;
            v0_1.sendReq(v1_1);
        }
        return;
    }

    private final void i(String p7, String p8)
    {
        com.tencent.mm.opensdk.openapi.IWXAPI v2 = com.tencent.mm.opensdk.openapi.WXAPIFactory.createWXAPI(this, "wx0a85c1f6e0d438a7", 1);
        v2.registerApp("wx0a85c1f6e0d438a7");
        String v0_10 = new com.tencent.mm.opensdk.modelmsg.WXMiniProgramObject();
        v0_10.webpageUrl = "http://www.qq.com";
        v0_10.miniprogramType = 0;
        v0_10.userName = "gh_2678a3e42754";
        String v4_2 = new StringBuilder();
        v4_2.append("pages/task/index?taskKey=");
        v4_2.append(p7);
        v0_10.path = v4_2.toString();
        String v7_3 = new com.tencent.mm.opensdk.modelmsg.WXMediaMessage(v0_10);
        String v4_3 = "邀请您执行任务得奖励";
        if (!android.text.TextUtils.isEmpty(p8)) {
            String v0_3 = new StringBuilder();
            v0_3.append(p8);
            v0_3.append("邀请您执行任务得奖励");
            v4_3 = v0_3.toString();
        }
        v7_3.title = v4_3;
        v7_3.description = "";
        String v8_3 = android.graphics.BitmapFactory.decodeResource(this.getResources(), 2131232352);
        String v0_6 = android.graphics.Bitmap.createScaledBitmap(v8_3, 325, 325, 1);
        v8_3.recycle();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "thumbBmp");
        v7_3.thumbData = this.c(v0_6, 1);
        String v8_7 = new com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req();
        v8_7.transaction = this.d("miniProgram");
        v8_7.message = v7_3;
        v8_7.scene = 0;
        v2.sendReq(v8_7);
        com.yunke.util.j.c("wxz", "中转服务 分享相关 小程序执行完成 ");
        return;
    }

    private final void j(String p7, String p8, String p9, String p10, boolean p11, int p12)
    {
        com.tencent.mm.opensdk.openapi.IWXAPI v2 = com.tencent.mm.opensdk.openapi.WXAPIFactory.createWXAPI(this, "wx0a85c1f6e0d438a7", 1);
        v2.registerApp("wx0a85c1f6e0d438a7");
        int v0_4 = new com.tencent.mm.opensdk.modelmsg.WXWebpageObject();
        v0_4.webpageUrl = p7;
        com.tencent.mm.opensdk.modelmsg.WXMediaMessage v7_2 = new com.tencent.mm.opensdk.modelmsg.WXMediaMessage(v0_4);
        if (android.text.TextUtils.isEmpty(p8)) {
            p8 = " ";
        }
        v7_2.title = p8;
        if (android.text.TextUtils.isEmpty(p9)) {
            p9 = " ";
        }
        v7_2.description = p9;
        if (android.text.TextUtils.isEmpty(p10)) {
            if (p11 != 0) {
                byte[] v8_4 = android.graphics.BitmapFactory.decodeResource(this.getResources(), 2131232459);
                android.graphics.Bitmap v10_2 = android.graphics.Bitmap.createScaledBitmap(v8_4, 120, 120, 1);
                v8_4.recycle();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_2, "thumbBmp");
                v7_2.thumbData = this.b(v10_2);
            }
        } else {
            byte[] v8_7 = new java.io.File(p10);
            android.graphics.Bitmap v10_3 = v8_7.exists();
            int v11_2 = new StringBuilder();
            v11_2.append("中转服务 分享相关 图片分享 share_type=4 缩略图存在");
            v11_2.append(v10_3);
            v11_2.append("  ");
            com.yunke.util.j.c("wxz", v11_2.toString());
            if (v8_7.exists()) {
                int v11_5;
                byte[] v8_9 = android.graphics.BitmapFactory.decodeFile(v8_7.getPath());
                if (v8_9 == null) {
                    v11_5 = 0;
                } else {
                    v11_5 = 1;
                }
                StringBuilder v4_1 = new StringBuilder();
                v4_1.append("中转服务 分享相关 图片分享 share_type=4  bitmap");
                v4_1.append(v11_5);
                v4_1.append("  ");
                com.yunke.util.j.c("wxz", v4_1.toString());
                if (v8_9 != null) {
                    android.graphics.Bitmap v10_6 = android.graphics.Bitmap.createScaledBitmap(v8_9, 120, 120, 1);
                    v8_9.recycle();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_6, "thumbBmp");
                    v7_2.thumbData = this.b(v10_6);
                }
            }
        }
        byte[] v8_12 = new com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req();
        v8_12.transaction = this.d("webpage");
        v8_12.message = v7_2;
        v8_12.scene = p12;
        v2.sendReq(v8_12);
        return;
    }

    private final void k(String p3, String p4, int p5)
    {
        com.tencent.mm.opensdk.openapi.IWXAPI v4_1 = com.tencent.mm.opensdk.openapi.WXAPIFactory.createWXAPI(this, "wx0a85c1f6e0d438a7", 1);
        v4_1.registerApp("wx0a85c1f6e0d438a7");
        String v0_4 = new com.tencent.mm.opensdk.modelmsg.WXTextObject();
        v0_4.text = p3;
        com.tencent.mm.opensdk.modelmsg.WXMediaMessage v1_1 = new com.tencent.mm.opensdk.modelmsg.WXMediaMessage();
        v1_1.mediaObject = v0_4;
        v1_1.description = p3;
        com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req v3_2 = new com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req();
        v3_2.transaction = this.d("text");
        v3_2.message = v1_1;
        v3_2.scene = p5;
        v4_1.sendReq(v3_2);
        return;
    }

    private final void l(CharSequence p3)
    {
        new android.os.Handler(android.os.Looper.getMainLooper()).post(new com.yunke.helper.service.h(this, p3));
        return;
    }

    private static final void m(com.yunke.helper.service.TransferCallbackService p1, CharSequence p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$text");
        android.widget.Toast.makeText(p1, p2, 1).show();
        return;
    }

    private final void n(String p4, String p5, String p6, String p7, String p8)
    {
        com.tencent.mm.opensdk.openapi.IWXAPI v0_1 = com.tencent.mm.opensdk.openapi.WXAPIFactory.createWXAPI(this, "wx0a85c1f6e0d438a7", 1);
        v0_1.registerApp("wx0a85c1f6e0d438a7");
        com.tencent.mm.opensdk.modelpay.PayReq v2_1 = new com.tencent.mm.opensdk.modelpay.PayReq();
        v2_1.appId = "wx0a85c1f6e0d438a7";
        v2_1.partnerId = p4;
        v2_1.prepayId = p5;
        v2_1.packageValue = "Sign=WXPay";
        v2_1.nonceStr = p6;
        v2_1.timeStamp = p7;
        v2_1.sign = p8;
        v0_1.sendReq(v2_1);
        return;
    }

    public final byte[] c(android.graphics.Bitmap p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "bmp");
        java.io.ByteArrayOutputStream v0_2 = new java.io.ByteArrayOutputStream();
        p4.compress(android.graphics.Bitmap$CompressFormat.PNG, 100, v0_2);
        if (p5) {
            p4.recycle();
        }
        byte[] v4_1 = v0_2.toByteArray();
        try {
            v0_2.close();
        } catch (Exception) {
        }
        return v4_1;
    }

    protected void onHandleIntent(android.content.Intent p17)
    {
        if (p17 == null) {
            com.yunke.util.j.c("wxz", "-------中转服务 空");
            return;
        } else {
            com.yunke.util.j.c("wxz", "-------中转服务 intent 非空");
            int v2_11 = p17.getExtras();
            if (v2_11 == 0) {
                com.yunke.util.j.c("wxz", "-------中转服务 bundle 空");
                return;
            } else {
                com.yunke.util.j.c("wxz", "-------中转服务 bundle 非空");
                if (v2_11.getInt("type", -1) == 2) {
                    String v3_8 = v2_11.getInt("share_type", 0);
                    java.util.ArrayList v6_7 = new StringBuilder();
                    v6_7.append("中转服务 分享相关 ");
                    v6_7.append(v3_8);
                    com.yunke.util.j.c("wxz", v6_7.toString());
                    switch (v3_8) {
                        case 1:
                            StringBuilder v5_11 = v2_11.getString("text");
                            String v7_12 = v2_11.getString("description");
                            int v2_7 = v2_11.getInt("scene", -1);
                            StringBuilder v4_21 = new StringBuilder();
                            v4_21.append("中转服务 文本分享 share_type=");
                            v4_21.append(v3_8);
                            v4_21.append("  text=");
                            v4_21.append(v5_11);
                            v4_21.append(" description=");
                            v4_21.append(v7_12);
                            v4_21.append(" scene=");
                            v4_21.append(v2_7);
                            void v0_5 = this.l(v4_21.toString());
                            StringBuilder v4_24 = new StringBuilder();
                            v4_24.append("中转服务 分享相关 文本分享 share_type=");
                            v4_24.append(v3_8);
                            v4_24.append("  text=");
                            v4_24.append(v5_11);
                            v4_24.append(" description=");
                            v4_24.append(v7_12);
                            v4_24.append(" scene=");
                            v4_24.append(v2_7);
                            com.yunke.util.j.c("wxz", v4_24.toString());
                            v0_5.k(v5_11, v7_12, v2_7);
                            return;
                        case 2:
                            StringBuilder v4_16 = v2_11.getString("desc");
                            int v2_5 = v2_11.getStringArrayList("images");
                            StringBuilder v5_7 = com.yunke.util.GsonUtils.a;
                            java.util.ArrayList v6_6 = v5_7.d(v2_5);
                            String v7_9 = new StringBuilder();
                            v7_9.append("中转服务 图片分享 share_type=");
                            v7_9.append(v3_8);
                            v7_9.append("  desc=");
                            v7_9.append(v4_16);
                            v7_9.append(" video_path=");
                            v7_9.append(v6_6);
                            v7_9.append(" ");
                            void v0_4 = this.l(v7_9.toString());
                            StringBuilder v4_19 = v5_7.d(v2_5);
                            StringBuilder v5_9 = new StringBuilder();
                            v5_9.append("中转服务 图片分享 share_type=");
                            v5_9.append(v3_8);
                            v5_9.append("  images=");
                            v5_9.append(v4_19);
                            com.yunke.util.j.c("wxz", v5_9.toString());
                            v0_4.f(v2_5);
                            return;
                        case 3:
                            int v2_4 = v2_11.getString("video_path");
                            StringBuilder v4_11 = new StringBuilder();
                            v4_11.append("中转服务 视频分享 share_type=");
                            v4_11.append(v3_8);
                            v4_11.append("  video_path=");
                            v4_11.append(v2_4);
                            v4_11.append(" ");
                            void v0_3 = this.l(v4_11.toString());
                            StringBuilder v4_14 = new StringBuilder();
                            v4_14.append("中转服务 分享相关 视频分享 share_type=");
                            v4_14.append(v3_8);
                            v4_14.append("  video_path=");
                            v4_14.append(v2_4);
                            v4_14.append(" ");
                            com.yunke.util.j.c("wxz", v4_14.toString());
                            v0_3.g(v2_4);
                            return;
                        case 4:
                            String v7_7 = v2_11.getString("link_url");
                            String v8_4 = v2_11.getString("link_title");
                            String v11_1 = v2_11.getString("link_desc");
                            String v12_2 = v2_11.getString("link_thumb");
                            StringBuilder v5_2 = v2_11.getBoolean("red_envelopes", 0);
                            int v2_2 = v2_11.getInt("scene", -1);
                            StringBuilder v4_4 = new StringBuilder();
                            v4_4.append("中转服务 文本分享 share_type=");
                            v4_4.append(v3_8);
                            v4_4.append("  link_url=");
                            v4_4.append(v7_7);
                            v4_4.append(" link_title=");
                            v4_4.append(v8_4);
                            v4_4.append(" link_desc=");
                            v4_4.append(v11_1);
                            v4_4.append(" link_thumb=");
                            v4_4.append(v12_2);
                            v4_4.append(" red_envelopes=");
                            v4_4.append(v5_2);
                            v4_4.append(" scene=");
                            v4_4.append(v2_2);
                            void v0_2 = this.l(v4_4.toString());
                            StringBuilder v4_7 = new StringBuilder();
                            v4_7.append("中转服务 分享相关 链接分享 share_type=");
                            v4_7.append(v3_8);
                            v4_7.append("  link_url=");
                            v4_7.append(v7_7);
                            v4_7.append(" link_title=");
                            v4_7.append(v8_4);
                            v4_7.append(" link_desc=");
                            v4_7.append(v11_1);
                            v4_7.append(" link_thumb=");
                            v4_7.append(v12_2);
                            v4_7.append(" scene=");
                            v4_7.append(v2_2);
                            com.yunke.util.j.c("wxz", v4_7.toString());
                            v0_2.j(v7_7, v8_4, v11_1, v12_2, v5_2, v2_2);
                            return;
                        case 5:
                            StringBuilder v4_1 = v2_11.getString("collection_path");
                            StringBuilder v5_1 = v2_11.getString("collection_title");
                            java.util.ArrayList v6_1 = v2_11.getString("collection_desc");
                            int v2_1 = v2_11.getString("collection_html_path");
                            String v7_2 = new StringBuilder();
                            v7_2.append("中转服务 小程序 share_type=");
                            v7_2.append(v3_8);
                            v7_2.append("  collection_path=");
                            v7_2.append(v4_1);
                            v7_2.append(" collection_title=");
                            v7_2.append(v5_1);
                            v7_2.append(" collection_desc=");
                            v7_2.append(v6_1);
                            v7_2.append(" collection_html_path=");
                            v7_2.append(v2_1);
                            v7_2.append(" ");
                            void v0_1 = this.l(v7_2.toString());
                            String v7_5 = new StringBuilder();
                            v7_5.append("中转服务 分享相关 小程序 share_type=");
                            v7_5.append(v3_8);
                            v7_5.append("  collection_path=");
                            v7_5.append(v4_1);
                            v7_5.append(" collection_title=");
                            v7_5.append(v5_1);
                            v7_5.append(" collection_desc=");
                            v7_5.append(v6_1);
                            v7_5.append(" collection_html_path=");
                            v7_5.append(v2_1);
                            v7_5.append(" ");
                            com.yunke.util.j.c("wxz", v7_5.toString());
                            v0_1.e(v4_1, v5_1, v6_1, v2_1);
                            return;
                        case 6:
                            StringBuilder v4_31 = v2_11.getString("task_key");
                            int v2_10 = v2_11.getString("name");
                            StringBuilder v5_14 = new StringBuilder();
                            v5_14.append("中转服务 小程序 task_key=");
                            v5_14.append(v3_8);
                            v5_14.append("  task_key=");
                            v5_14.append(v4_31);
                            v5_14.append(" name=");
                            v5_14.append(v2_10);
                            void v0_7 = this.l(v5_14.toString());
                            StringBuilder v5_17 = new StringBuilder();
                            v5_17.append("中转服务 分享相关 收藏 share_type=");
                            v5_17.append(v3_8);
                            v5_17.append("  task_key=");
                            v5_17.append(v4_31);
                            v5_17.append(" name=");
                            v5_17.append(v2_10);
                            v5_17.append(" ");
                            com.yunke.util.j.c("wxz", v5_17.toString());
                            v0_7.i(v4_31, v2_10);
                            return;
                        case 7:
                            java.util.ArrayList v6_11 = v2_11.getStringArrayList("images");
                            int v2_8 = v2_11.getInt("scene", -1);
                            StringBuilder v4_26 = com.yunke.util.GsonUtils.a.d(v6_11);
                            String v7_15 = new StringBuilder();
                            v7_15.append("中转服务 图片分享 task_key=");
                            v7_15.append(v3_8);
                            v7_15.append("  images=");
                            v7_15.append(v4_26);
                            v7_15.append(" ");
                            void v0_6 = this.l(v7_15.toString());
                            StringBuilder v4_29 = new StringBuilder();
                            v4_29.append("中转服务 分享相关 图片分享 share_type=");
                            v4_29.append(v3_8);
                            v4_29.append("  images=");
                            v4_29.append(v6_11);
                            v4_29.append(" ");
                            com.yunke.util.j.c("wxz", v4_29.toString());
                            if ((v6_11 != null) && (v6_11.size() > 0)) {
                                v0_6.h(((String) v6_11.get(0)), v2_8);
                            }
                            break;
                        default:
                    }
                }
                return;
            }
        }
    }
}
