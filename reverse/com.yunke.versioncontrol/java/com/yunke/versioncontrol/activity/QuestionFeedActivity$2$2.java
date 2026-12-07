package com.yunke.versioncontrol.activity;
 class QuestionFeedActivity$2$2 extends H1.e {
    final synthetic com.yunke.versioncontrol.activity.QuestionFeedActivity$2 this$1;

    public QuestionFeedActivity$2$2(com.yunke.versioncontrol.activity.QuestionFeedActivity$2 p1)
    {
        this.this$1 = p1;
        return;
    }

    public void onError(okhttp3.Call p1, Exception p2, int p3)
    {
        com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.activity.QuestionFeedActivity.access$200(), p2.toString());
        com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.activity.QuestionFeedActivity$2$2$1(this));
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
            int v0_3 = com.yunke.versioncontrol.activity.QuestionFeedActivity.access$200();
            StringBuilder v1_1 = new StringBuilder("FeedBack onResponse: ");
            v1_1.append(p4);
            v1_1.append(" id : ");
            v1_1.append(p5);
            com.elvishew.xlog.XLog$Log.d(v0_3, v1_1.toString());
            String v5_3 = new org.json.JSONObject(p4);
            String v4_2 = v5_3.optString("message");
            if (v5_3.optInt("code") == 10000) {
                com.yunke.versioncontrol.utils.AppLogUpdateUtils.zipAndUpdate();
                this.this$1.this$0.finish();
            }
            com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.activity.QuestionFeedActivity$2$2$2(this, v4_2));
            return;
        }
        return;
    }
}
