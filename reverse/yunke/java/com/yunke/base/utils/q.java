package com.yunke.base.utils;
public final class q {
    public static final com.yunke.base.utils.q a;

    static q()
    {
        com.yunke.base.utils.q.a = new com.yunke.base.utils.q();
        return;
    }

    private q()
    {
        return;
    }

    public static synthetic float b(com.yunke.base.utils.q p0, int p1, int p2, String p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = "ai图像识别";
        }
        return p0.a(p1, p2, p3);
    }

    public final float a(int p1, int p2, String p3)
    {
        if (((float) p2) > 1148846080) {
            return (((float) p2) / 1148846080);
        } else {
            float v0_4 = timber.log.Timber.a.v("ScreenCapture");
            String v1_2 = new StringBuilder();
            v1_2.append("原始图片高度");
            v1_2.append(p2);
            v1_2.append("已经满足要求，不需要缩放");
            Object[] v2_3 = new Object[0];
            v0_4.a(v1_2.toString(), v2_3);
            return 1065353216;
        }
    }

    public final android.graphics.Bitmap c(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        if (!com.yunke.base.utils.DeviceBrandUtil.a.k()) {
            try {
                android.graphics.Bitmap v3_1 = p3.getContentResolver().call(android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider"), "captureScreenBitmap", 0, 0);
            } catch (Throwable) {
                return 0;
            }
            if (v3_1 == null) {
                return 0;
            } else {
                android.graphics.Bitmap v3_3 = ((android.graphics.Bitmap) v3_1.getParcelable("bitmap"));
                if (v3_3 == null) {
                    return 0;
                } else {
                    return v3_3;
                }
            }
        } else {
            return com.yunke.base.utils.RootUtils.d();
        }
    }

    public final android.graphics.Bitmap d(int p2, int p3)
    {
        android.graphics.Bitmap v1_0 = 0;
        if ((p2 > 0) && (p3 > 0)) {
            if (com.yunke.base.utils.DeviceBrandUtil.a.k()) {
                android.graphics.Bitmap v0_2 = com.yunke.base.utils.RootUtils.d();
                if (v0_2 != null) {
                    if ((v0_2.getWidth() != p2) || (v0_2.getHeight() != p3)) {
                        v1_0 = android.graphics.Bitmap.createScaledBitmap(v0_2, p2, p3, 1);
                        if (v1_0 != v0_2) {
                            v0_2.recycle();
                        }
                    } else {
                        return v0_2;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        }
        return v1_0;
    }

    public final String e(android.graphics.Bitmap p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "bitmap");
        String v2_2 = new java.io.ByteArrayOutputStream;
        v2_2();
        p3.compress(android.graphics.Bitmap$CompressFormat.PNG, 70, v2_2);
        String v2_1 = android.util.Base64.encodeToString(v2_2.toByteArray(), 2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "encodeToString(...)");
        return v2_1;
    }

    public final kotlin.Pair f(android.graphics.Bitmap p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "originalBitmap");
        try {
            Throwable v9_1 = com.yunke.base.utils.q.b(this, p10.getWidth(), p10.getHeight(), 0, 4, 0);
        } catch (Throwable v0_13) {
            Throwable v9_4 = v0_13;
            Throwable v10_6 = timber.log.Timber.a.v("ScreenCapture");
            Throwable v0_15 = v9_4.getMessage();
            java.io.ByteArrayOutputStream v3_8 = new StringBuilder();
            v3_8.append("图片转换base64异常：");
            v3_8.append(v0_15);
            java.io.ByteArrayOutputStream v3_10 = new Object[0];
            v10_6.a(v3_8.toString(), v3_10);
            v9_4.printStackTrace();
            Throwable v9_5 = new kotlin.Pair;
            v9_5(0, Float.valueOf(1065353216));
            return v9_5;
        }
        if (v9_1 != 1065353216) {
            p10 = android.graphics.Bitmap.createScaledBitmap(p10, ((int) (((float) p10.getWidth()) / v9_1)), ((int) (((float) p10.getHeight()) / v9_1)), 1);
        } else {
        }
        java.io.ByteArrayOutputStream v3_6 = new java.io.ByteArrayOutputStream();
        try {
            p10.compress(android.graphics.Bitmap$CompressFormat.JPEG, 60, v3_6);
            Throwable v10_2 = android.util.Base64.encodeToString(v3_6.toByteArray(), 2);
            Throwable v0_8 = new StringBuilder();
            v0_8.append("data:image/jpeg;base64,");
            v0_8.append(v10_2);
            Throwable v0_10 = new kotlin.Pair(v0_8.toString(), Float.valueOf(v9_1));
        } catch (Throwable v0_11) {
            Throwable v9_3 = v0_11;
            try {
                throw v9_3;
            } catch (Throwable v0_12) {
                Throwable v10_4 = v0_12;
                kotlin.io.b.a(v3_6, v9_3);
                throw v10_4;
            }
        }
        kotlin.io.b.a(v3_6, 0);
        return v0_10;
    }
}
