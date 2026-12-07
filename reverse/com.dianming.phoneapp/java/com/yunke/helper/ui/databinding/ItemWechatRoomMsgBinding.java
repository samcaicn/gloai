package com.yunke.helper.ui.databinding;
public final class ItemWechatRoomMsgBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvContentReply;
    public final android.widget.TextView tvIsSend;
    public final android.widget.TextView tvIsSendBtn;
    public final android.widget.TextView tvRoomName;
    public final android.widget.TextView tvSenderId;
    public final android.widget.TextView tvSenderName;
    public final android.widget.TextView tvTime;

    private ItemWechatRoomMsgBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.tvContent = p2;
        this.tvContentReply = p3;
        this.tvIsSend = p4;
        this.tvIsSendBtn = p5;
        this.tvRoomName = p6;
        this.tvSenderId = p7;
        this.tvSenderName = p8;
        this.tvTime = p9;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemWechatRoomMsgBinding bind(android.view.View p12)
    {
        int v0_0 = 2131365207;
        android.widget.TextView v4_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365207));
        if (v4_1 != null) {
            v0_0 = 2131365215;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365215));
            if (v5_0 != null) {
                v0_0 = 2131365433;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365433));
                if (v6_1 != null) {
                    v0_0 = 2131365434;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365434));
                    if (v7_1 != null) {
                        v0_0 = 2131365804;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365804));
                        if (v8_1 != null) {
                            v0_0 = 2131365859;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365859));
                            if (v9_1 != null) {
                                v0_0 = 2131365860;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365860));
                                if (v10_1 != null) {
                                    v0_0 = 2131366034;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131366034));
                                    if (v11_1 != null) {
                                        return new com.yunke.helper.ui.databinding.ItemWechatRoomMsgBinding(((android.widget.LinearLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemWechatRoomMsgBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemWechatRoomMsgBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemWechatRoomMsgBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemWechatRoomMsgBinding v2_1 = p2.inflate(2131559740, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemWechatRoomMsgBinding.bind(v2_1);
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
