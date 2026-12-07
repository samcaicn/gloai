package com.yunke.helper.ui.web;
public final class ProbeWebActivity$AndroidInterface {
    public static final int b = 8;
    private final com.yunke.helper.ui.web.ProbeWebActivity a;

    static ProbeWebActivity$AndroidInterface()
    {
        return;
    }

    public ProbeWebActivity$AndroidInterface(com.yunke.helper.ui.web.ProbeWebActivity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "activity");
        this.a = p2;
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.web.ProbeWebActivity$AndroidInterface p0, String p1)
    {
        com.yunke.helper.ui.web.ProbeWebActivity$AndroidInterface.h(p0, p1);
        return;
    }

    private final void b(android.content.Context p4, java.util.List p5, String p6)
    {
        android.content.Intent v0_1 = new android.content.Intent();
        v0_1.setClassName(p4.getPackageName(), "com.yunke.helper.ui.ArticleShareFriendActivity");
        v0_1.putExtra("extra_mass_send_material_list", new com.google.gson.Gson().toJson(p5));
        v0_1.putExtra("title", p6);
        p4.startActivity(v0_1);
        return;
    }

    private final void c(android.content.Context p4, java.util.List p5, String p6)
    {
        android.content.Intent v0_1 = new android.content.Intent();
        v0_1.setClassName(p4.getPackageName(), "com.yunke.helper.ui.ArticleShareGroupActivity");
        v0_1.putExtra("extra_mass_send_material_list", new com.google.gson.Gson().toJson(p5));
        v0_1.putExtra("title", p6);
        p4.startActivity(v0_1);
        return;
    }

    private final void d(String p3, String p4, String p5, String p6, int p7)
    {
        boolean v0_1 = new com.tencent.mm.opensdk.modelmsg.WXWebpageObject();
        v0_1.webpageUrl = p4;
        String v4_2 = new com.tencent.mm.opensdk.modelmsg.WXMediaMessage(v0_1);
        if (android.text.TextUtils.isEmpty(p5)) {
            p5 = " ";
        }
        v4_2.title = p5;
        if (android.text.TextUtils.isEmpty(p6)) {
            p6 = " ";
        }
        v4_2.description = p6;
        if (!android.text.TextUtils.isEmpty(p3)) {
            byte[] v3_3 = com.bumptech.glide.b.I(this.a).O(p3).c1(120, 120).get();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "with(activity).load(link…nloadOnly(120, 120).get()");
            byte[] v3_4 = ((java.io.File) v3_3);
            if (v3_4.exists()) {
                v3_4.length();
                byte[] v3_6 = android.graphics.BitmapFactory.decodeFile(v3_4.getAbsolutePath());
                com.tencent.mm.opensdk.openapi.IWXAPI v5_6 = android.graphics.Bitmap.createScaledBitmap(v3_6, 120, 120, 1);
                v3_6.recycle();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_6, "thumbBmp");
                v4_2.thumbData = this.e(v5_6, 1);
            }
        }
        String v4_3;
        byte[] v3_10 = new com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req();
        v3_10.transaction = this.f("webpage");
        v3_10.message = v4_2;
        if (p7 != 1) {
            v4_3 = 0;
        } else {
            v4_3 = 1;
        }
        v3_10.scene = v4_3;
        String v4_6 = com.yunke.helper.a0.n().p().s0(1);
        com.tencent.mm.opensdk.openapi.IWXAPI v5_10 = com.tencent.mm.opensdk.openapi.WXAPIFactory.createWXAPI(this.a, v4_6, 1);
        v5_10.registerApp(v4_6);
        v5_10.sendReq(v3_10);
        return;
    }

    private final String f(String p4)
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

    private static final void h(com.yunke.helper.ui.web.ProbeWebActivity$AndroidInterface p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$str");
        android.widget.Toast.makeText(p1.a, p2, 0).show();
        return;
    }

    public final byte[] e(android.graphics.Bitmap p8, boolean p9)
    {
        int v0_1;
        int v1_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "bmp");
        if (p8.getHeight() <= p8.getWidth()) {
            v0_1 = p8.getHeight();
            v1_0 = p8.getHeight();
        } else {
            v0_1 = p8.getWidth();
            v1_0 = p8.getWidth();
        }
        android.graphics.Bitmap v2_1 = android.graphics.Bitmap.createBitmap(v0_1, v1_0, android.graphics.Bitmap$Config.RGB_565);
        android.graphics.Canvas v3_1 = new android.graphics.Canvas(v2_1);
        while(true) {
            v3_1.drawBitmap(p8, new android.graphics.Rect(0, 0, v0_1, v1_0), new android.graphics.Rect(0, 0, v0_1, v1_0), 0);
            if (p9) {
                p8.recycle();
            }
            int v0_5 = new java.io.ByteArrayOutputStream();
            v2_1.compress(android.graphics.Bitmap$CompressFormat.JPEG, 100, v0_5);
            v2_1.recycle();
            int v1_2 = v0_5.toByteArray();
            try {
                v0_5.close();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "arrayOfByte");
                return v1_2;
            } catch (Exception) {
                v0_1 = p8.getHeight();
                v1_0 = p8.getHeight();
            }
        }
    }

    public final void finish()
    {
        this.a.finish();
        return;
    }

    public final com.yunke.helper.ui.web.ProbeWebActivity g()
    {
        return this.a;
    }

    public final void share(String p7, String p8, String p9, String p10, int p11)
    {
        if ((p11 == 1) || (p11 == 4)) {
            this.d(p7, p8, p9, p10, p11);
            return;
        } else {
            com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean v0_2 = new com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean();
            v0_2.setImagePath(p7);
            v0_2.setTitle(p9);
            v0_2.setRemark(p8);
            v0_2.setContent(p10);
            v0_2.setType(2);
            java.util.ArrayList v8_2 = new java.util.ArrayList();
            v8_2.add(v0_2);
            if (p11 == 2) {
                if (p9 == null) {
                    p9 = "";
                }
                this.b(this.a, v8_2, p9);
                return;
            } else {
                if (p11 == 3) {
                    if (p9 == null) {
                        p9 = "";
                    }
                    this.c(this.a, v8_2, p9);
                    return;
                } else {
                    return;
                }
            }
        }
    }

    public final void startSearchNickName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "nickName");
        com.yunke.helper.task.m4.p4(this.a, p2);
        return;
    }

    public final void toast(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "str");
        new android.os.Handler(android.os.Looper.getMainLooper()).post(new com.yunke.helper.ui.web.b(this, p3));
        return;
    }
}
