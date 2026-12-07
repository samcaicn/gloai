package com.yunke.versioncontrol.activity;
 class SystemCheckUpdateActivity$2 extends H1.e {
    final synthetic com.yunke.versioncontrol.activity.SystemCheckUpdateActivity this$0;

    public SystemCheckUpdateActivity$2(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p1)
    {
        this.this$0 = p1;
        return;
    }

    public static synthetic void a(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity$2 p0)
    {
        p0.lambda$onResponse$0();
        return;
    }

    private synthetic void lambda$onResponse$0()
    {
        com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.access$1100(this.this$0);
        com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.access$1200(this.this$0);
        return;
    }

    public void onError(okhttp3.Call p1, Exception p2, int p3)
    {
        return;
    }

    public bridge synthetic void onResponse(Object p1, int p2)
    {
        this.onResponse(((String) p1), p2);
        return;
    }

    public void onResponse(String p12, int p13)
    {
        try {
            org.json.JSONObject v2_1 = new org.json.JSONObject(p12);
        } catch (Exception) {
            this.this$0.runOnUiThread(new com.yunke.versioncontrol.activity.b(this, 4));
            return;
        }
        if (v2_1.has("safety")) {
            String v12_1 = v2_1.getJSONObject("safety");
            com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.access$102(this.this$0, v12_1.optLong("versionCode", -1));
            com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.access$202(this.this$0, v12_1.optString("link", 0));
            com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.access$302(this.this$0, v12_1.optString("version", 0));
        }
        if (v2_1.has("bcr")) {
            String v12_4 = v2_1.getJSONObject("bcr");
            com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.access$402(this.this$0, v12_4.optLong("versionCode", -1));
            com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.access$502(this.this$0, v12_4.optString("link", 0));
            com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.access$602(this.this$0, v12_4.optString("version", 0));
        }
        if (!v2_1.has("magisk")) {
            this.this$0.runOnUiThread(new com.yunke.versioncontrol.activity.b(this, 4));
            return;
        } else {
            String v12_7 = v2_1.getJSONObject("magisk");
            com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.access$702(this.this$0, v12_7.optLong("versionCode", -1));
            com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.access$802(this.this$0, v12_7.optString("link", 0));
            com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.access$902(this.this$0, v12_7.optString("version", 0));
            com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.access$1002(this.this$0, v12_7.optString("note", 0));
            this.this$0.runOnUiThread(new com.yunke.versioncontrol.activity.b(this, 4));
            return;
        }
    }
}
