package com.yunke.yunxiaozhi.widget;
 class CustomerSelectDialog$3 implements com.yunke.yunxiaozhi.data.ApiClient$JsonCallback {
    final synthetic com.yunke.yunxiaozhi.widget.CustomerSelectDialog this$0;
    final synthetic boolean val$refresh;
    final synthetic int val$reqSeq;
    final synthetic int val$reqTab;

    CustomerSelectDialog$3(com.yunke.yunxiaozhi.widget.CustomerSelectDialog p1, boolean p2, int p3, int p4)
    {
        this.this$0 = p1;
        this.val$refresh = p2;
        this.val$reqSeq = p3;
        this.val$reqTab = p4;
        return;
    }

    synthetic void lambda$onError$1$com-yunke-yunxiaozhi-widget-CustomerSelectDialog$3(int p2, int p3, String p4)
    {
        com.yunke.yunxiaozhi.widget.CustomerSelectDialog.access$700(this.this$0, p2, p3, p4);
        return;
    }

    synthetic void lambda$onSuccess$0$com-yunke-yunxiaozhi-widget-CustomerSelectDialog$3(boolean p2, int p3, int p4, org.json.JSONObject p5)
    {
        com.yunke.yunxiaozhi.widget.CustomerSelectDialog.access$800(this.this$0, p2, p3, p4, p5);
        return;
    }

    public void onError(String p5)
    {
        com.yunke.yunxiaozhi.widget.CustomerSelectDialog.access$300(this.this$0).post(new com.yunke.yunxiaozhi.widget.CustomerSelectDialog$3$$ExternalSyntheticLambda1(this, this.val$reqSeq, this.val$reqTab, p5));
        return;
    }

    public void onSuccess(org.json.JSONObject p9)
    {
        android.os.Handler v0_1 = com.yunke.yunxiaozhi.widget.CustomerSelectDialog.access$300(this.this$0);
        com.yunke.yunxiaozhi.widget.CustomerSelectDialog$3$$ExternalSyntheticLambda0 v7 = new com.yunke.yunxiaozhi.widget.CustomerSelectDialog$3$$ExternalSyntheticLambda0;
        v7(this, this.val$refresh, this.val$reqSeq, this.val$reqTab, p9);
        v0_1.post(v7);
        return;
    }
}
