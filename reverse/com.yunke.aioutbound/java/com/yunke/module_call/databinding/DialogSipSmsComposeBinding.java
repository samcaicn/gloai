package com.yunke.module_call.databinding;
public final class DialogSipSmsComposeBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView btnSend;
    public final android.widget.EditText etContent;
    public final android.widget.EditText etPhone;
    private final android.widget.LinearLayout rootView;

    private DialogSipSmsComposeBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.EditText p3, android.widget.EditText p4)
    {
        this.rootView = p1;
        this.btnSend = p2;
        this.etContent = p3;
        this.etPhone = p4;
        return;
    }

    public static com.yunke.module_call.databinding.DialogSipSmsComposeBinding bind(android.view.View p4)
    {
        com.yunke.module_call.databinding.DialogSipSmsComposeBinding v0_0 = com.yunke.module_call.R$id.btnSend;
        android.widget.TextView v1_1 = ((android.widget.TextView) ww4.a(v0_0, p4));
        if (v1_1 != null) {
            v0_0 = com.yunke.module_call.R$id.etContent;
            android.widget.EditText v2_1 = ((android.widget.EditText) ww4.a(v0_0, p4));
            if (v2_1 != null) {
                v0_0 = com.yunke.module_call.R$id.etPhone;
                android.widget.EditText v3_1 = ((android.widget.EditText) ww4.a(v0_0, p4));
                if (v3_1 != null) {
                    return new com.yunke.module_call.databinding.DialogSipSmsComposeBinding(((android.widget.LinearLayout) p4), v1_1, v2_1, v3_1);
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.module_call.databinding.DialogSipSmsComposeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.DialogSipSmsComposeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.DialogSipSmsComposeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.DialogSipSmsComposeBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.dialog_sip_sms_compose, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.DialogSipSmsComposeBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.LinearLayout getRoot()
    {
        return this.rootView;
    }
}
