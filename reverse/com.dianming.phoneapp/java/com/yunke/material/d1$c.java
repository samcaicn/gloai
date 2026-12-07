package com.yunke.material;
 class d1$c implements com.yunke.service.DownloadResourcesCallBack {
    final synthetic com.yunke.material.d1 a;

    d1$c(com.yunke.material.d1 p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p1)
    {
        return;
    }

    public void b(java.util.ArrayList p15)
    {
        if ((p15 != null) && (p15.size() > 0)) {
            int v0_1 = 0;
            if (!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.DownloadModel) p15.get(0)).getFilePath())) {
                if (com.yunke.material.d1.b(this.a) != 1) {
                    String v1_3 = this.a;
                    android.app.Activity v3_0 = v1_3.b;
                    String v1_5 = com.yunke.material.d1.a(v1_3).getContent();
                    String v15_3 = ((com.yunke.common.net.entity.DownloadModel) p15.get(0)).getFilePath();
                    if (com.yunke.material.d1.a(this.a).getIsAutoTran() == 1) {
                        v0_1 = 1;
                    }
                    com.yunke.helper.task.m4.h2(v3_0, v1_5, v15_3, v0_1, 1);
                } else {
                    int v7;
                    String v1_6 = this.a;
                    android.app.Activity v3_1 = v1_6.b;
                    int v4_3 = com.yunke.material.d1.a(v1_6).getContent();
                    String v5 = ((com.yunke.common.net.entity.DownloadModel) p15.get(0)).getFilePath();
                    String v6 = com.yunke.material.d1.a(this.a).getVideoUrl();
                    if (com.yunke.material.d1.a(this.a).getIsAutoTran() != 1) {
                        v7 = 0;
                    } else {
                        v7 = 1;
                    }
                    com.yunke.helper.task.m4.f2(v3_1, v4_3, v5, v6, v7, "", 1, 0, 0, 1, 0);
                    return;
                }
            }
        }
        return;
    }
}
