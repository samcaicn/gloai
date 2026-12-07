package com.yunke.helper.ui.web;
public final class WebActivity$AndroidInterface$download$1 implements retrofit2.Callback {
    final synthetic java.io.File a;
    final synthetic String b;
    final synthetic com.yunke.helper.ui.web.WebActivity$AndroidInterface c;

    WebActivity$AndroidInterface$download$1(java.io.File p1, String p2, com.yunke.helper.ui.web.WebActivity$AndroidInterface p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        com.yunke.helper.util.f.a("保存失败");
        return;
    }

    public void onResponse(retrofit2.Call p5, retrofit2.Response p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "response");
        try {
            if ((p6.isSuccessful()) && (p6.body() != null)) {
                String v5_2 = new java.io.File(this.a, this.b);
                com.yunke.helper.ui.web.WebActivity v0_3 = new java.io.FileOutputStream(v5_2);
                java.io.InputStream v6_1 = p6.body();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v6_1);
                java.io.InputStream v6_3 = ((okhttp3.ResponseBody) v6_1).byteStream();
                String v1_2 = new byte[1024];
                while(true) {
                    String v2_0 = v6_3.read(v1_2);
                    if (v2_0 == -1) {
                        break;
                    }
                    v0_3.write(v1_2, 0, v2_0);
                }
                v0_3.close();
                android.provider.MediaStore$Images$Media.insertImage(this.c.d().getContentResolver(), v5_2.getAbsolutePath(), this.b, 0);
                com.yunke.common.utils.m.D(this.c.d(), v5_2.getAbsolutePath());
                com.yunke.helper.util.f.a("成功保存到相册");
                v6_3.close();
            }
        } catch (Exception) {
        }
        return;
    }
}
