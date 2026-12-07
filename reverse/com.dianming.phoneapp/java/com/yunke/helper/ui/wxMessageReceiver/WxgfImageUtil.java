package com.yunke.helper.ui.wxMessageReceiver;
public final class WxgfImageUtil {
    public static final com.yunke.helper.ui.wxMessageReceiver.WxgfImageUtil a = None;
    private static final String b = "WxgfImageUtil";

    static WxgfImageUtil()
    {
        com.yunke.helper.ui.wxMessageReceiver.WxgfImageUtil.a = new com.yunke.helper.ui.wxMessageReceiver.WxgfImageUtil();
        return;
    }

    private WxgfImageUtil()
    {
        return;
    }

    public final byte[] a(byte[] p6)
    {
        String v0_10;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "raw");
        if (p6.length < 4) {
            v0_10 = "";
        } else {
            v0_10 = new String(p6, 0, 4, kotlin.text.Charsets.UTF_8);
        }
        String v6_5;
        if (!kotlin.text.StringsKt.contains$default(v0_10, "wxgf", 0, 2, 0)) {
            com.yunke.util.j.a("WxgfImageUtil", "普通图片，BitmapFactory 直接解码");
            try {
                String v6_2 = kotlin.Result.constructor-impl(android.graphics.BitmapFactory.decodeByteArray(p6, 0, p6.length));
            } catch (String v6_3) {
                v6_2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v6_3));
            }
            if (kotlin.Result.isFailure-impl(v6_2)) {
                v6_2 = 0;
            }
            v6_5 = ((android.graphics.Bitmap) v6_2);
        } else {
            com.yunke.util.j.a("WxgfImageUtil", "wxgf 加密图片，调用 MMWXGFUtil 解密");
            try {
                String v6_7 = kotlin.Result.constructor-impl(com.tencent.mm.MMWXGFUtil.wxgf2Bitmap(p6));
            } catch (String v6_8) {
                v6_7 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v6_8));
            }
            if (kotlin.Result.isFailure-impl(v6_7)) {
                v6_7 = 0;
            }
            v6_5 = ((android.graphics.Bitmap) v6_7);
        }
        if (v6_5 != null) {
            String v0_9 = new java.io.ByteArrayOutputStream();
            try {
                v6_5.compress(android.graphics.Bitmap$CompressFormat.JPEG, 90, v0_9);
                byte[] v4_1 = v0_9.toByteArray();
            } catch (String v0_11) {
                String v0_12 = v0_11.getMessage();
                StringBuilder v1_3 = new StringBuilder();
                v1_3.append("图片压缩为 JPEG 失败: ");
                v1_3.append(v0_12);
                com.yunke.util.j.c("WxgfImageUtil", v1_3.toString());
            } catch (String v0_15) {
                v6_5.recycle();
                throw v0_15;
            }
            v6_5.recycle();
            return v4_1;
        } else {
            com.yunke.util.j.c("WxgfImageUtil", "图片解码失败，bitmap 为 null");
            return 0;
        }
    }

    public final byte[] b(String p7, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "imagePath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "imageBase");
        if (p7.length() > 0) {
            String v0_10 = new java.io.File(p7);
            if ((!v0_10.exists()) || (v0_10.length() <= 0)) {
                String v0_2 = new StringBuilder();
                v0_2.append("图片文件不存在或为空: ");
                v0_2.append(p7);
                com.yunke.util.j.a("WxgfImageUtil", v0_2.toString());
            } else {
                p7 = kotlin.io.FilesKt.readBytes(v0_10);
                return p7;
            }
        }
        String v0_7 = 0;
        if (p8.length() > 0) {
            try {
                com.yunke.util.j.a("WxgfImageUtil", "图片文件---内联 base64");
                v0_7 = android.util.Base64.decode(p8, 0);
            } catch (String v7_6) {
                String v7_7 = v7_6.getMessage();
                StringBuilder v8_2 = new StringBuilder();
                v8_2.append("base64 解码失败: ");
                v8_2.append(v7_7);
                com.yunke.util.j.c("WxgfImageUtil", v8_2.toString());
            }
        }
        return v0_7;
    }
}
