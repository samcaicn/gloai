package com.yunke.helper.utils;
public class b {

    public b()
    {
        return;
    }

    public static void a(android.content.Context p4, String p5)
    {
        if (android.os.Build$VERSION.SDK_INT < 29) {
            try {
                com.yunke.helper.utils.SingleMediaScanner v0_11 = new android.content.ContentValues();
                android.content.ContentResolver v1_3 = p4.getContentResolver();
                v0_11.put("_data", p5);
                v0_11.put("mime_type", "image/jpeg");
                v1_3.insert(android.provider.MediaStore$Images$Media.EXTERNAL_CONTENT_URI, v0_11);
                new com.yunke.helper.utils.SingleMediaScanner().a(p4, p5);
                return;
            } catch (Exception v4_1) {
                v4_1.getMessage();
            }
        } else {
            try {
                com.yunke.helper.utils.SingleMediaScanner v0_5 = new java.io.File(p5).getName();
                android.content.ContentResolver v1_2 = new android.content.ContentValues();
                v1_2.put("_display_name", v0_5);
                v1_2.put("relative_path", android.os.Environment.DIRECTORY_DCIM);
                p4.getContentResolver().insert(android.provider.MediaStore$Images$Media.EXTERNAL_CONTENT_URI, v1_2);
                new com.yunke.helper.utils.SingleMediaScanner().a(p4, p5);
            } catch (Exception v4_2) {
                v4_2.getMessage();
            }
        }
        return;
    }
}
