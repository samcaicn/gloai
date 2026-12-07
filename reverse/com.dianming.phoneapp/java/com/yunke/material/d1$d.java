package com.yunke.material;
 class d1$d implements com.yunke.service.DownloadResourcesCallBack {
    final synthetic com.yunke.material.d1 a;

    d1$d(com.yunke.material.d1 p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p1)
    {
        return;
    }

    public void b(java.util.ArrayList p14)
    {
        int v1 = 0;
        if (com.yunke.material.d1.b(this.a) != 1) {
            if (com.yunke.material.d1.b(this.a) == 0) {
                java.util.LinkedList v0_2 = new java.util.LinkedList();
                String v14_1 = p14.iterator();
                while (v14_1.hasNext()) {
                    v0_2.add(new java.io.File(((com.yunke.common.net.entity.DownloadModel) v14_1.next()).getFilePath()));
                }
                String v14_2 = this.a;
                android.app.Activity v3_1 = v14_2.b;
                String v14_4 = com.yunke.material.d1.a(v14_2).getContent();
                if (com.yunke.material.d1.a(this.a).getIsAutoTran() == 1) {
                    v1 = 1;
                }
                com.yunke.helper.task.m4.V1(v3_1, v14_4, v0_2, v1);
            }
            return;
        } else {
            int v6;
            java.util.LinkedList v0_4 = this.a;
            android.app.Activity v3_5 = v0_4.b;
            int v4_5 = com.yunke.material.d1.a(v0_4).getContent();
            int v5 = p14.size();
            if (com.yunke.material.d1.a(this.a).getIsAutoTran() != 1) {
                v6 = 0;
            } else {
                v6 = 1;
            }
            com.yunke.helper.task.m4.c2(v3_5, v4_5, v5, v6, "", 1, 0, 0, 1, 0);
            return;
        }
    }
}
