package com.yunke.versioncontrol.utils;
 class AppLogUpdateUtils$2 extends H1.e {
    final synthetic String val$function;
    final synthetic String val$level;
    final synthetic String val$systemFile;
    final synthetic String val$type;

    public AppLogUpdateUtils$2(String p1, String p2, String p3, String p4)
    {
        this.val$type = p1;
        this.val$function = p2;
        this.val$level = p3;
        this.val$systemFile = p4;
        return;
    }

    public void onError(okhttp3.Call p2, Exception p3, int p4)
    {
        if (com.yunke.versioncontrol.utils.AppLogUpdateUtils.netReq < 3) {
            com.yunke.versioncontrol.utils.AppLogUpdateUtils.updateLog(this.val$type, this.val$function, this.val$level, this.val$systemFile);
        }
        com.yunke.versioncontrol.utils.AppLogUpdateUtils.netReq = (com.yunke.versioncontrol.utils.AppLogUpdateUtils.netReq + 1);
        return;
    }

    public bridge synthetic void onResponse(Object p1, int p2)
    {
        this.onResponse(((String) p1), p2);
        return;
    }

    public void onResponse(String p4, int p5)
    {
        if (!android.text.TextUtils.isEmpty(p4)) {
            String v0_2 = com.yunke.versioncontrol.utils.AppLogUpdateUtils.access$100();
            String v1_2 = new StringBuilder("SendLog onResponse: ");
            v1_2.append(p4);
            v1_2.append(" id : ");
            v1_2.append(p5);
            com.elvishew.xlog.XLog$Log.d(v0_2, v1_2.toString());
            String v5_3 = new org.json.JSONObject(p4);
            v5_3.optString("message");
            if (v5_3.optInt("code") != 10000) {
                if (com.yunke.versioncontrol.utils.AppLogUpdateUtils.netReq < 3) {
                    com.yunke.versioncontrol.utils.AppLogUpdateUtils.updateLog(this.val$type, this.val$function, this.val$level, this.val$systemFile);
                }
                com.yunke.versioncontrol.utils.AppLogUpdateUtils.netReq = (com.yunke.versioncontrol.utils.AppLogUpdateUtils.netReq + 1);
                return;
            } else {
                com.yunke.versioncontrol.utils.FileUtils.deleteFile(this.val$systemFile);
                return;
            }
        }
        return;
    }
}
