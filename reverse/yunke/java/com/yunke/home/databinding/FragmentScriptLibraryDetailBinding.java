package com.yunke.home.databinding;
public final class FragmentScriptLibraryDetailBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView btnDelete;
    public final android.widget.EditText etContent;
    public final android.widget.EditText etTitle;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.hjq.bar.TitleBar titleBar;

    private FragmentScriptLibraryDetailBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, android.widget.EditText p3, android.widget.EditText p4, com.hjq.bar.TitleBar p5)
    {
        this.rootView = p1;
        this.btnDelete = p2;
        this.etContent = p3;
        this.etTitle = p4;
        this.titleBar = p5;
        return;
    }

    public static com.yunke.home.databinding.FragmentScriptLibraryDetailBinding bind(android.view.View p8)
    {
        int v0_0 = com.yunke.home.R$id.btn_delete;
        android.widget.TextView v4_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.et_content;
            android.widget.EditText v5_0 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.et_title;
                android.widget.EditText v6_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.title_bar;
                    com.hjq.bar.TitleBar v7_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                    if (v7_1 != null) {
                        return new com.yunke.home.databinding.FragmentScriptLibraryDetailBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.FragmentScriptLibraryDetailBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentScriptLibraryDetailBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentScriptLibraryDetailBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentScriptLibraryDetailBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_script_library_detail, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentScriptLibraryDetailBinding.bind(v2_1);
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
