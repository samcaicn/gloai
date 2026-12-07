package com.yunke.home.databinding;
public final class FragmentCreateDocumentAlBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btnSelectFile;
    public final android.widget.CheckBox cbToVector;
    public final androidx.constraintlayout.widget.ConstraintLayout clTags;
    public final androidx.constraintlayout.widget.ConstraintLayout clTitle;
    public final android.widget.EditText etTags;
    public final android.widget.EditText etTitle;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slBtn;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvFileLabel;
    public final android.widget.TextView tvFileLabelMust;
    public final android.widget.TextView tvFileName;
    public final android.widget.TextView tvFileTemp;
    public final android.widget.TextView tvFileTips;
    public final android.widget.TextView tvTagsLabel;
    public final android.widget.TextView tvTitleLabel;
    public final android.widget.TextView tvTitleLabelMust;

    private FragmentCreateDocumentAlBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.Button p2, android.widget.CheckBox p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, android.widget.EditText p6, android.widget.EditText p7, com.lihang.ShadowLayout p8, com.hjq.bar.TitleBar p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15, android.widget.TextView p16, android.widget.TextView p17)
    {
        this.rootView = p1;
        this.btnSelectFile = p2;
        this.cbToVector = p3;
        this.clTags = p4;
        this.clTitle = p5;
        this.etTags = p6;
        this.etTitle = p7;
        this.slBtn = p8;
        this.titleBar = p9;
        this.tvFileLabel = p10;
        this.tvFileLabelMust = p11;
        this.tvFileName = p12;
        this.tvFileTemp = p13;
        this.tvFileTips = p14;
        this.tvTagsLabel = p15;
        this.tvTitleLabel = p16;
        this.tvTitleLabelMust = p17;
        return;
    }

    public static com.yunke.home.databinding.FragmentCreateDocumentAlBinding bind(android.view.View p21)
    {
        int v1_0 = com.yunke.home.R$id.btn_select_file;
        android.widget.Button v5_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.cb_to_vector;
            android.widget.CheckBox v6_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.cl_tags;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.cl_title;
                    androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.et_tags;
                        android.widget.EditText v9_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.et_title;
                            android.widget.EditText v10_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.sl_btn;
                                com.lihang.ShadowLayout v11_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.title_bar;
                                    com.hjq.bar.TitleBar v12_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.tv_file_label;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.tv_file_label_must;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.tv_file_name;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.tvFileTemp;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.tvFileTips;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.home.R$id.tv_tags_label;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.home.R$id.tv_title_label;
                                                                android.widget.TextView v19_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.home.R$id.tv_title_label_must;
                                                                    android.widget.TextView v20_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                                    if (v20_1 != null) {
                                                                        return new com.yunke.home.databinding.FragmentCreateDocumentAlBinding(((androidx.constraintlayout.widget.ConstraintLayout) p21), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1);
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
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p21.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.FragmentCreateDocumentAlBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentCreateDocumentAlBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentCreateDocumentAlBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentCreateDocumentAlBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_create_document_al, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentCreateDocumentAlBinding.bind(v2_1);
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
