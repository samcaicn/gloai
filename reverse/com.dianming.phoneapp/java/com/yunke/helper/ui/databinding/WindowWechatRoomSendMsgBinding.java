package com.yunke.helper.ui.databinding;
public final class WindowWechatRoomSendMsgBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvSuspendClosed;

    private WindowWechatRoomSendMsgBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.recyclerview.widget.RecyclerView p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.recyclerView = p2;
        this.tvSuspendClosed = p3;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowWechatRoomSendMsgBinding bind(android.view.View p3)
    {
        com.yunke.helper.ui.databinding.WindowWechatRoomSendMsgBinding v0_0 = 2131364322;
        String v1_2 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131364322));
        if (v1_2 != null) {
            v0_0 = 2131365951;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131365951));
            if (v2_1 != null) {
                return new com.yunke.helper.ui.databinding.WindowWechatRoomSendMsgBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.WindowWechatRoomSendMsgBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowWechatRoomSendMsgBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowWechatRoomSendMsgBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowWechatRoomSendMsgBinding v2_1 = p2.inflate(2131560567, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowWechatRoomSendMsgBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView;
    }
}
