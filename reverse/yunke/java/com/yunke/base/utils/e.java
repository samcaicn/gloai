package com.yunke.base.utils;
public abstract class e {

    public static final String a(android.graphics.Bitmap p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "<this>");
        try {
            timber.log.Timber$a v1_4 = new java.io.ByteArrayOutputStream();
            p4.compress(android.graphics.Bitmap$CompressFormat.JPEG, 80, v1_4);
            String v4_1 = android.util.Base64.encodeToString(v1_4.toByteArray(), 0);
            timber.log.Timber$a v1_1 = new StringBuilder();
            v1_1.append("data:image/jpeg;base64,");
            v1_1.append(v4_1);
            return v1_1.toString();
        } catch (String v4_3) {
            Object[] v0_2 = new Object[0];
            timber.log.Timber.a.t(v4_3, "Failed to convert bitmap to base64", v0_2);
            return "";
        }
    }
}
