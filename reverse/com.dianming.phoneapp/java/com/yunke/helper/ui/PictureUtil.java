package com.yunke.helper.ui;
public class PictureUtil {

    public PictureUtil()
    {
        return;
    }

    public static synthetic void a(android.app.Activity p4, android.graphics.Bitmap p5)
    {
        String v1_2 = com.yunke.common.utils.b0.h("key_share_img_path", "");
        if (!android.text.TextUtils.isEmpty(v1_2)) {
            com.yunke.helper.ui.PictureUtil.c(p4, v1_2);
        }
        String v1_4 = new StringBuilder();
        v1_4.append(p4.getExternalCacheDir());
        v1_4.append("/share_img_");
        v1_4.append(System.currentTimeMillis());
        v1_4.append(".jpg");
        String v1_1 = v1_4.toString();
        com.yunke.common.utils.b0.s("key_share_img_path", v1_1);
        String v0_2 = new java.io.File(v1_1);
        if (v0_2.exists()) {
            v0_2.delete();
        }
        try {
            String v0_4 = new java.io.BufferedOutputStream(new java.io.FileOutputStream(v0_2));
            p5.compress(android.graphics.Bitmap$CompressFormat.JPEG, 100, v0_4);
            v0_4.flush();
            v0_4.close();
            com.yunke.helper.ui.PictureUtil.d(p4, v1_1, System.currentTimeMillis());
            return;
        } catch (String v4_1) {
            StringBuilder v5_2 = new StringBuilder();
            v5_2.append("保存图片失败，");
            v5_2.append(v4_1.getMessage());
            com.yunke.helper.util.f.a(v5_2.toString());
            return;
        }
    }

    public static synthetic void b(Throwable p2)
    {
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("保存图片失败，");
        v0_1.append(p2.getMessage());
        com.yunke.helper.util.f.a(v0_1.toString());
        return;
    }

    private static void c(android.content.Context p2, String p3)
    {
        try {
            p2.getContentResolver().delete(android.provider.MediaStore$Images$Media.EXTERNAL_CONTENT_URI, "_data=?", new String[] {p3}));
        } catch (Exception) {
        }
        return;
    }

    private static void d(android.content.Context p5, String p6, long p7)
    {
        try {
            android.content.ContentValues v0_1 = new android.content.ContentValues();
            android.content.ContentResolver v5_1 = p5.getContentResolver();
            v0_1.put("_data", p6);
            v0_1.put("datetaken", Long.valueOf(p7));
            v0_1.put("date_added", Long.valueOf((p7 / 1000)));
            v0_1.put("date_modified", Long.valueOf((p7 / 1000)));
            v0_1.put("mime_type", "image/jpeg");
            v5_1.insert(android.provider.MediaStore$Images$Media.EXTERNAL_CONTENT_URI, v0_1);
        } catch (Exception) {
        }
        return;
    }

    public static void e(android.app.Activity p2, android.graphics.Bitmap p3)
    {
        com.yunke.helper.w0.a().c(new com.yunke.helper.ui.o5(p2, p3)).b(new com.yunke.helper.ui.p5());
        return;
    }
}
