package com.yunke.helper.ui.mine.invite;
public final class InviteBitmapHelper {
    public static final com.yunke.helper.ui.mine.invite.InviteBitmapHelper a;
    public static final int b;

    static InviteBitmapHelper()
    {
        com.yunke.helper.ui.mine.invite.InviteBitmapHelper.a = new com.yunke.helper.ui.mine.invite.InviteBitmapHelper();
        return;
    }

    private InviteBitmapHelper()
    {
        return;
    }

    public final android.graphics.Bitmap a(android.content.Context p13, String p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "mShareUrl");
        android.graphics.Canvas v1_6 = com.yunke.common.i.d().getUserId();
        if (!android.text.TextUtils.isEmpty(v1_6)) {
            int v5_0 = com.yunke.helper.ui.DpUtil.a(p13, 120);
            int v6 = com.yunke.helper.ui.DpUtil.a(p13, 120);
            try {
                int v4_1 = new StringBuilder();
                v4_1.append("---url---");
                v4_1.append(p14);
                v4_1.append("?inviterId=");
                v4_1.append(v1_6);
                com.yunke.util.LogUtils.a.c(v4_1.toString());
                float v2_6 = android.graphics.BitmapFactory.decodeStream(p13.getResources().getAssets().open("invite_pic6.png"));
                int v4_5 = new StringBuilder();
                v4_5.append(p14);
                v4_5.append("?inviterId=");
                v4_5.append(v1_6);
                android.graphics.Bitmap v14_1 = com.yunke.helper.vip.b.b(v4_5.toString(), v5_0, v6, "UTF-8", "H", "4", -16777216, -1);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v14_1, "null cannot be cast to non-null type android.graphics.Bitmap");
                android.graphics.Bitmap v14_2 = this.b(p13, v14_1, 10);
                android.graphics.Bitmap v0_4 = android.graphics.Bitmap.createBitmap(v2_6.getWidth(), v2_6.getHeight(), v2_6.getConfig());
                android.graphics.Canvas v1_5 = new android.graphics.Canvas(v0_4);
                v1_5.drawBitmap(v2_6, new android.graphics.Matrix(), 0);
                v1_5.drawBitmap(v14_2, ((float) ((v2_6.getWidth() - v5_0) / 2)), ((float) ((v2_6.getHeight() - v6) - com.yunke.helper.ui.DpUtil.a(p13, 50))), 0);
                return v0_4;
            } catch (Exception) {
                return 0;
            }
        } else {
            com.yunke.helper.util.f.a("用户id为空");
            return 0;
        }
    }

    public final android.graphics.Bitmap b(android.content.Context p6, android.graphics.Bitmap p7, int p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "bitmap");
        String v6_3 = com.yunke.helper.ui.DpUtil.a(p6, p8);
        android.graphics.Bitmap v8_1 = android.graphics.Bitmap.createBitmap(p7.getWidth(), p7.getHeight(), android.graphics.Bitmap$Config.ARGB_8888);
        android.graphics.Canvas v0_2 = new android.graphics.Canvas(v8_1);
        android.graphics.Paint v1_2 = new android.graphics.Paint();
        v1_2.setAntiAlias(1);
        v1_2.setShader(new android.graphics.BitmapShader(p7, android.graphics.Shader$TileMode.CLAMP, android.graphics.Shader$TileMode.CLAMP));
        v0_2.drawRoundRect(new android.graphics.RectF(0, 0, ((float) p7.getWidth()), ((float) p7.getHeight())), ((float) v6_3), ((float) v6_3), v1_2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "output");
        return v8_1;
    }

    public final String c(android.content.Context p9, android.graphics.Bitmap p10)
    {
        java.io.File v3_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "bitmap");
        java.io.File v3_4 = p9.getExternalCacheDir();
        if (v3_4 == null) {
            v3_0 = 0;
        } else {
            v3_0 = v3_4.getPath();
        }
        String v2_0 = new java.io.File(v3_0, "分享");
        if (!v2_0.exists()) {
            v2_0.mkdirs();
        }
        try {
            long v5_1 = System.currentTimeMillis();
            StringBuilder v7_1 = new StringBuilder();
            v7_1.append("wxz-share-");
            v7_1.append(v5_1);
            v7_1.append(".png");
            java.io.File v3_3 = new java.io.File(v2_0, v7_1.toString());
            String v2_3 = new java.io.FileOutputStream(v3_3);
            p10.compress(android.graphics.Bitmap$CompressFormat.PNG, 90, v2_3);
            v2_3.flush();
            v2_3.close();
            String v10_1 = p9.getContentResolver();
            String v2_5 = v3_3.getAbsolutePath();
            long v5_4 = System.currentTimeMillis();
            StringBuilder v7_3 = new StringBuilder();
            v7_3.append("wxz-share-");
            v7_3.append(v5_4);
            v7_3.append(".png");
            android.provider.MediaStore$Images$Media.insertImage(v10_1, v2_5, v7_3.toString(), 0);
            com.yunke.common.utils.m.D(p9, v3_3.getAbsolutePath());
            String v9_1 = v3_3.getAbsolutePath();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "file.absolutePath");
            return v9_1;
        } catch (Exception) {
            return "";
        }
    }
}
