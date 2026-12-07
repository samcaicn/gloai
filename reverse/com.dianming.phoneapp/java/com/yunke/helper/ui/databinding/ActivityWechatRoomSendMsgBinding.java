package com.yunke.helper.ui.databinding;
public final class ActivityWechatRoomSendMsgBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvStatus;

    private ActivityWechatRoomSendMsgBinding(android.widget.LinearLayout p1, androidx.recyclerview.widget.RecyclerView p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.recyclerView = p2;
        this.tvStatus = p3;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityWechatRoomSendMsgBinding bind(android.view.View p3)
    {
        com.yunke.helper.ui.databinding.ActivityWechatRoomSendMsgBinding v0_0 = 2131364322;
        String v1_2 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131364322));
        if (v1_2 != null) {
            v0_0 = 2131365944;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131365944));
            if (v2_1 != null) {
                return new com.yunke.helper.ui.databinding.ActivityWechatRoomSendMsgBinding(((android.widget.LinearLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityWechatRoomSendMsgBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityWechatRoomSendMsgBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityWechatRoomSendMsgBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityWechatRoomSendMsgBinding v2_1 = p2.inflate(2131558701, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityWechatRoomSendMsgBinding.bind(v2_1);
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
