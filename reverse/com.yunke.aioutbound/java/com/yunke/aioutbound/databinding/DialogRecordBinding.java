package com.yunke.aioutbound.databinding;
public final class DialogRecordBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.aioutbound.view.RecordView contentLayout;
    public final android.widget.FrameLayout rootView;
    private final android.widget.FrameLayout rootView_;

    private DialogRecordBinding(android.widget.FrameLayout p1, com.yunke.aioutbound.view.RecordView p2, android.widget.FrameLayout p3)
    {
        this.rootView_ = p1;
        this.contentLayout = p2;
        this.rootView = p3;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogRecordBinding bind(android.view.View p2)
    {
        String v0_0 = jo3.contentLayout;
        com.yunke.aioutbound.view.RecordView v1_1 = ((com.yunke.aioutbound.view.RecordView) ww4.a(v0_0, p2));
        if (v1_1 == null) {
            mv4.b("Missing required view with ID: ".concat(p2.getResources().getResourceName(v0_0)));
            return 0;
        } else {
            return new com.yunke.aioutbound.databinding.DialogRecordBinding(((android.widget.FrameLayout) p2), v1_1, ((android.widget.FrameLayout) p2));
        }
    }

    public static com.yunke.aioutbound.databinding.DialogRecordBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogRecordBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogRecordBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogRecordBinding v2_1 = p2.inflate(ap3.dialog_record, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogRecordBinding.bind(v2_1);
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
