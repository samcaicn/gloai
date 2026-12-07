package com.yunke.aioutbound.databinding;
public final class ActivityImportDataFileBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout fileSelectLayout;
    public final com.yunke.aioutbound.databinding.LayoutPhoneFilterEntryBinding filterEntry;
    private final android.widget.FrameLayout rootView;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvFileHint;
    public final android.widget.TextView tvSelectFile;

    private ActivityImportDataFileBinding(android.widget.FrameLayout p1, android.widget.LinearLayout p2, com.yunke.aioutbound.databinding.LayoutPhoneFilterEntryBinding p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.fileSelectLayout = p2;
        this.filterEntry = p3;
        this.tvConfirm = p4;
        this.tvFileHint = p5;
        this.tvSelectFile = p6;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityImportDataFileBinding bind(android.view.View p9)
    {
        int v0_0 = jo3.fileSelectLayout;
        android.widget.LinearLayout v4_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p9));
        if (v4_1 != null) {
            v0_0 = jo3.filterEntry;
            android.view.View v1_4 = ww4.a(v0_0, p9);
            if (v1_4 != null) {
                com.yunke.aioutbound.databinding.LayoutPhoneFilterEntryBinding v5 = com.yunke.aioutbound.databinding.LayoutPhoneFilterEntryBinding.bind(v1_4);
                v0_0 = jo3.tvConfirm;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                if (v6_1 != null) {
                    v0_0 = jo3.tvFileHint;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvSelectFile;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                        if (v8_1 != null) {
                            return new com.yunke.aioutbound.databinding.ActivityImportDataFileBinding(((android.widget.FrameLayout) p9), v4_1, v5, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityImportDataFileBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityImportDataFileBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityImportDataFileBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityImportDataFileBinding v2_1 = p2.inflate(ap3.activity_import_data_file, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityImportDataFileBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.FrameLayout getRoot()
    {
        return this.rootView;
    }
}
