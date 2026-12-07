package com.yunke.yunxiaozhi.widget;
 class CustomerSelectDialog$2 implements android.text.TextWatcher {
    final synthetic com.yunke.yunxiaozhi.widget.CustomerSelectDialog this$0;

    CustomerSelectDialog$2(com.yunke.yunxiaozhi.widget.CustomerSelectDialog p1)
    {
        this.this$0 = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p4)
    {
        long v1_0;
        android.os.Handler v4_3 = p4.toString().trim();
        Runnable v0_8 = com.yunke.yunxiaozhi.widget.CustomerSelectDialog.access$100(this.this$0);
        if (!android.text.TextUtils.isEmpty(v4_3)) {
            v1_0 = 0;
        } else {
            v1_0 = 8;
        }
        v0_8.setVisibility(v1_0);
        if (com.yunke.yunxiaozhi.widget.CustomerSelectDialog.access$200(this.this$0) != null) {
            com.yunke.yunxiaozhi.widget.CustomerSelectDialog.access$300(this.this$0).removeCallbacks(com.yunke.yunxiaozhi.widget.CustomerSelectDialog.access$200(this.this$0));
        }
        com.yunke.yunxiaozhi.widget.CustomerSelectDialog.access$202(this.this$0, new com.yunke.yunxiaozhi.widget.CustomerSelectDialog$2$$ExternalSyntheticLambda0(this, v4_3));
        com.yunke.yunxiaozhi.widget.CustomerSelectDialog.access$300(this.this$0).postDelayed(com.yunke.yunxiaozhi.widget.CustomerSelectDialog.access$200(this.this$0), 500);
        return;
    }

    public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }

    synthetic void lambda$afterTextChanged$0$com-yunke-yunxiaozhi-widget-CustomerSelectDialog$2(String p2)
    {
        com.yunke.yunxiaozhi.widget.CustomerSelectDialog.access$402(this.this$0, p2);
        com.yunke.yunxiaozhi.widget.CustomerSelectDialog.access$502(this.this$0, 1);
        com.yunke.yunxiaozhi.widget.CustomerSelectDialog.access$600(this.this$0, 1);
        return;
    }

    public void onTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }
}
