package com.yunke.versioncontrol.utils;
 class AppLogUpdateUtils$3 implements B1.a {
    final synthetic String val$srcFile;
    final synthetic String val$zipFile;

    public AppLogUpdateUtils$3(String p1, String p2)
    {
        this.val$zipFile = p1;
        this.val$srcFile = p2;
        return;
    }

    public void onFinish(boolean p8)
    {
        if (p8 == null) {
            String v8_1 = com.yunke.versioncontrol.utils.AppLogUpdateUtils.access$100();
            String v0_4 = new StringBuilder("压缩失败，压缩文件===");
            v0_4.append(this.val$zipFile);
            v0_4.append(" 源文件===");
            v0_4.append(this.val$srcFile);
            com.elvishew.xlog.XLog$Log.e(v8_1, v0_4.toString());
            return;
        } else {
            String v0_2 = new java.io.File(this.val$zipFile);
            String v1_2 = com.yunke.versioncontrol.utils.AppLogUpdateUtils.access$100();
            StringBuilder v2_1 = new StringBuilder("压缩成功上传==");
            v2_1.append(p8);
            v2_1.append("  压缩文件===");
            v2_1.append(v0_2);
            v2_1.append(" 文件大小===");
            v2_1.append((v0_2.length() / 1024));
            v2_1.append("kb");
            com.elvishew.xlog.XLog$Log.e(v1_2, v2_1.toString());
            if (v0_2.exists()) {
                com.yunke.versioncontrol.utils.AppLogUpdateUtils.netReq = 0;
                String v8_9 = new StringBuilder("日志_");
                v8_9.append(v0_2.getName());
                com.yunke.versioncontrol.utils.AppLogUpdateUtils.updateLog("1", v8_9.toString(), "1", v0_2.getAbsolutePath());
            }
            return;
        }
    }

    public void onProgress(int p1)
    {
        return;
    }

    public void onStart()
    {
        return;
    }
}
