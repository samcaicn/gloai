package com.yunke.versioncontrol.activity;
 class QuestionFeedActivity$2$2$2 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.activity.QuestionFeedActivity$2$2 this$2;
    final synthetic String val$message;

    public QuestionFeedActivity$2$2$2(com.yunke.versioncontrol.activity.QuestionFeedActivity$2$2 p1, String p2)
    {
        this.this$2 = p1;
        this.val$message = p2;
        return;
    }

    public void run()
    {
        android.widget.Toast.makeText(this.this$2.this$1.this$0, this.val$message, 0).show();
        return;
    }
}
