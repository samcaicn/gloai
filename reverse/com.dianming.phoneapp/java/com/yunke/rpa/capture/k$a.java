package com.yunke.rpa.capture;
 class k$a implements android.accessibilityservice.AccessibilityService$TakeScreenshotCallback {
    final synthetic java.io.File a;
    final synthetic com.yunke.rpa.capture.k b;

    k$a(com.yunke.rpa.capture.k p1, java.io.File p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onFailure(int p3)
    {
        String v0_1 = new StringBuilder();
        v0_1.append("AccessibilityService====SCREENSHOTFailed");
        v0_1.append(p3);
        com.yunke.util.j.a("ImageUtils", v0_1.toString());
        return;
    }

    public void onSuccess(android.accessibilityservice.AccessibilityService$ScreenshotResult p8)
    {
        com.yunke.util.j.a("ImageUtils", "AccessibilityService====SCREENSHOTSuccess1");
        StringBuilder v3_7 = com.yunke.rpa.capture.h.a(p8);
        String v8_8 = com.yunke.rpa.capture.i.a(p8);
        if ((v3_7.getWidth() <= 0) || ((v3_7.getHeight() <= 0) || (v8_8 == null))) {
            return;
        } else {
            android.graphics.Bitmap$CompressFormat v5_0;
            String v8_1 = com.yunke.rpa.capture.j.a(v3_7, v8_8);
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("AccessibilityService====");
            if (v8_1 == null) {
                v5_0 = 0;
            } else {
                v5_0 = 1;
            }
            v3_1.append(v5_0);
            com.yunke.util.j.a("ImageUtils", v3_1.toString());
            if (v8_1 != null) {
                android.graphics.Bitmap$CompressFormat v5_2;
                String v8_2 = v8_1.copy(android.graphics.Bitmap$Config.ARGB_8888, 1);
                StringBuilder v3_4 = this.a;
                if (android.os.Build$VERSION.SDK_INT < 30) {
                    v5_2 = android.graphics.Bitmap$CompressFormat.WEBP;
                } else {
                    v5_2 = com.yunke.helper.script.i.a();
                }
                String v8_3 = com.blankj.utilcode.util.l0.u0(v8_2, v3_4, v5_2);
                StringBuilder v3_6 = new StringBuilder();
                v3_6.append("AccessibilityService====");
                v3_6.append(1);
                v3_6.append(v8_3);
                com.yunke.util.j.a("ImageUtils", v3_6.toString());
                return;
            } else {
                return;
            }
        }
    }
}
