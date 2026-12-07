package com.yunke.material;
 class d1$b implements com.yunke.service.DownloadResourcesCallBack {
    final synthetic com.yunke.material.d1 a;

    d1$b(com.yunke.material.d1 p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p1)
    {
        return;
    }

    public void b(java.util.ArrayList p13)
    {
        if ((p13 != 0) && ((p13.size() > 0) && (!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.DownloadModel) p13.get(0)).getFilePath())))) {
            int v13_2 = this.a;
            android.app.Activity v1 = v13_2.b;
            String v2 = com.yunke.material.d1.a(v13_2).getImagePath();
            String v3 = com.yunke.material.d1.a(this.a).getLinkUrl();
            String v4 = com.yunke.material.d1.a(this.a).getTitle();
            String v5 = com.yunke.material.d1.a(this.a).getRemark();
            int v6 = com.yunke.material.d1.b(this.a);
            int v7 = 1;
            if (com.yunke.material.d1.a(this.a).getIsAutoTran() != 1) {
                v7 = 0;
            }
            com.yunke.helper.task.m4.X1(v1, v2, v3, v4, v5, v6, v7, "", 1, 0, 0);
        }
        return;
    }
}
