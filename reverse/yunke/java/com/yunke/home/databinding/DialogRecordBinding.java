package com.yunke.home.databinding;
public final class DialogRecordBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.home.view.RecordView contentLayout;
    public final android.widget.FrameLayout rootView;
    private final android.widget.FrameLayout rootView_;

    private DialogRecordBinding(android.widget.FrameLayout p1, com.yunke.home.view.RecordView p2, android.widget.FrameLayout p3)
    {
        this.rootView_ = p1;
        this.contentLayout = p2;
        this.rootView = p3;
        return;
    }

    public static com.yunke.home.databinding.DialogRecordBinding bind(android.view.View p2)
    {
        NullPointerException v0_0 = com.yunke.home.R$id.contentLayout;
        String v1_2 = ((com.yunke.home.view.RecordView) androidx.viewbinding.ViewBindings.findChildViewById(p2, v0_0));
        if (v1_2 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p2.getResources().getResourceName(v0_0)));
        } else {
            return new com.yunke.home.databinding.DialogRecordBinding(((android.widget.FrameLayout) p2), v1_2, ((android.widget.FrameLayout) p2));
        }
    }

    public static com.yunke.home.databinding.DialogRecordBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogRecordBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogRecordBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogRecordBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_record, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogRecordBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.FrameLayout getRoot()
    {
        return this.rootView_;
    }
}
