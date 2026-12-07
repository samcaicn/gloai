package com.yunke.login.databinding;
public final class DialogViewBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView dialogCancel;
    public final android.widget.TextView dialogConfirm;
    public final android.widget.TextView dialogContent;
    public final android.widget.TextView dialogTitle;
    public final android.widget.LinearLayout oneButton;
    private final android.widget.LinearLayout rootView;
    public final android.widget.LinearLayout twoButton;
    public final android.widget.Button updateVersion;

    private DialogViewBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.LinearLayout p6, android.widget.LinearLayout p7, android.widget.Button p8)
    {
        this.rootView = p1;
        this.dialogCancel = p2;
        this.dialogConfirm = p3;
        this.dialogContent = p4;
        this.dialogTitle = p5;
        this.oneButton = p6;
        this.twoButton = p7;
        this.updateVersion = p8;
        return;
    }

    public static com.yunke.login.databinding.DialogViewBinding bind(android.view.View p11)
    {
        int v0_0 = com.yunke.login.R$id.dialog_cancel;
        android.widget.TextView v4_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.login.R$id.dialog_confirm;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.login.R$id.dialog_content;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.login.R$id.dialog_title;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.login.R$id.one_button;
                        android.widget.LinearLayout v8_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.login.R$id.two_button;
                            android.widget.LinearLayout v9_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.login.R$id.update_version;
                                android.widget.Button v10_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                                if (v10_1 != null) {
                                    return new com.yunke.login.databinding.DialogViewBinding(((android.widget.LinearLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.login.databinding.DialogViewBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.login.databinding.DialogViewBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.login.databinding.DialogViewBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.login.databinding.DialogViewBinding v2_1 = p2.inflate(com.yunke.login.R$layout.dialog_view, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.login.databinding.DialogViewBinding.bind(v2_1);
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
