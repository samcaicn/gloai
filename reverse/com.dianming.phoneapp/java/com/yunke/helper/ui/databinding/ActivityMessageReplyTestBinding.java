package com.yunke.helper.ui.databinding;
public final class ActivityMessageReplyTestBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btnAddMessage;
    public final android.widget.Button btnClearMessages;
    public final android.widget.Button btnSend;
    public final android.widget.EditText etDelaySeconds;
    public final android.widget.EditText etMsgContent;
    public final android.widget.EditText etThirdFriendId;
    public final android.widget.EditText etThirdFriendNickname;
    public final android.widget.EditText etThirdUserId;
    public final android.widget.EditText etThirdUserNickname;
    private final android.widget.ScrollView rootView;
    public final androidx.recyclerview.widget.RecyclerView rvMessages;
    public final android.widget.Spinner spinnerMsgType;
    public final android.widget.TextView tvJsonPreview;

    private ActivityMessageReplyTestBinding(android.widget.ScrollView p1, android.widget.Button p2, android.widget.Button p3, android.widget.Button p4, android.widget.EditText p5, android.widget.EditText p6, android.widget.EditText p7, android.widget.EditText p8, android.widget.EditText p9, android.widget.EditText p10, androidx.recyclerview.widget.RecyclerView p11, android.widget.Spinner p12, android.widget.TextView p13)
    {
        this.rootView = p1;
        this.btnAddMessage = p2;
        this.btnClearMessages = p3;
        this.btnSend = p4;
        this.etDelaySeconds = p5;
        this.etMsgContent = p6;
        this.etThirdFriendId = p7;
        this.etThirdFriendNickname = p8;
        this.etThirdUserId = p9;
        this.etThirdUserNickname = p10;
        this.rvMessages = p11;
        this.spinnerMsgType = p12;
        this.tvJsonPreview = p13;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityMessageReplyTestBinding bind(android.view.View p17)
    {
        int v1_0 = 2131361967;
        android.widget.Button v5_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131361967));
        if (v5_1 != null) {
            v1_0 = 2131361976;
            android.widget.Button v6_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131361976));
            if (v6_1 != null) {
                v1_0 = 2131362001;
                android.widget.Button v7_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362001));
                if (v7_1 != null) {
                    v1_0 = 2131363057;
                    android.widget.EditText v8_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363057));
                    if (v8_1 != null) {
                        v1_0 = 2131363092;
                        android.widget.EditText v9_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363092));
                        if (v9_1 != null) {
                            v1_0 = 2131363112;
                            android.widget.EditText v10_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363112));
                            if (v10_1 != null) {
                                v1_0 = 2131363113;
                                android.widget.EditText v11_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363113));
                                if (v11_1 != null) {
                                    v1_0 = 2131363114;
                                    android.widget.EditText v12_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363114));
                                    if (v12_1 != null) {
                                        v1_0 = 2131363115;
                                        android.widget.EditText v13_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363115));
                                        if (v13_1 != null) {
                                            v1_0 = 2131364416;
                                            androidx.recyclerview.widget.RecyclerView v14_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364416));
                                            if (v14_1 != null) {
                                                v1_0 = 2131364684;
                                                android.widget.Spinner v15_1 = ((android.widget.Spinner) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364684));
                                                if (v15_1 != null) {
                                                    v1_0 = 2131365436;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365436));
                                                    if (v16_1 != null) {
                                                        return new com.yunke.helper.ui.databinding.ActivityMessageReplyTestBinding(((android.widget.ScrollView) p17), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p17.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityMessageReplyTestBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityMessageReplyTestBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityMessageReplyTestBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityMessageReplyTestBinding v2_1 = p2.inflate(2131558610, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityMessageReplyTestBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.ScrollView getRoot()
    {
        return this.rootView;
    }
}
