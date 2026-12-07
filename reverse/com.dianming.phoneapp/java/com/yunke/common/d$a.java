package com.yunke.common;
public class d$a {
    private static android.graphics.BitmapFactory$Options a;

    public d$a()
    {
        com.yunke.common.d$a.a.inSampleSize = 4;
        return;
    }

    public static android.graphics.BitmapFactory$Options a()
    {
        if (com.yunke.common.d$a.a == null) {
            com.yunke.common.d$a.a = new android.graphics.BitmapFactory$Options();
        }
        return com.yunke.common.d$a.a;
    }
}
