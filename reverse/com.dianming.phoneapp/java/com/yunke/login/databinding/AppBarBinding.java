package com.yunke.login.databinding;
public final class AppBarBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView NamedEditor;
    public final com.google.android.material.appbar.AppBarLayout appbar;
    public final android.widget.ImageView classMember;
    private final com.google.android.material.appbar.AppBarLayout rootView;
    public final androidx.appcompat.widget.Toolbar toolbar;
    public final android.widget.TextView toolbarTitle;

    private AppBarBinding(com.google.android.material.appbar.AppBarLayout p1, android.widget.TextView p2, com.google.android.material.appbar.AppBarLayout p3, android.widget.ImageView p4, androidx.appcompat.widget.Toolbar p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.NamedEditor = p2;
        this.appbar = p3;
        this.classMember = p4;
        this.toolbar = p5;
        this.toolbarTitle = p6;
        return;
    }

    public static com.yunke.login.databinding.AppBarBinding bind(android.view.View p9)
    {
        int v0_0 = com.yunke.login.R$id.Named_editor;
        android.widget.TextView v4_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.login.R$id.class_member;
            android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
            if (v6_1 != null) {
                v0_0 = com.yunke.login.R$id.toolbar;
                androidx.appcompat.widget.Toolbar v7_1 = ((androidx.appcompat.widget.Toolbar) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                if (v7_1 != null) {
                    v0_0 = com.yunke.login.R$id.toolbar_title;
                    android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                    if (v8_1 != null) {
                        return new com.yunke.login.databinding.AppBarBinding(((com.google.android.material.appbar.AppBarLayout) p9), v4_1, ((com.google.android.material.appbar.AppBarLayout) p9), v6_1, v7_1, v8_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.login.databinding.AppBarBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.login.databinding.AppBarBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.login.databinding.AppBarBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.login.databinding.AppBarBinding v2_1 = p2.inflate(com.yunke.login.R$layout.app_bar, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.login.databinding.AppBarBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public com.google.android.material.appbar.AppBarLayout getRoot()
    {
        return this.rootView;
    }
}
