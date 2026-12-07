package com.yunke.helper.ui.databinding;
public final class ActivityRgxTextBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btn;
    public final android.widget.Button btnCleanPatch;
    public final android.widget.Button btnLoadPatch;
    public final android.widget.Button btnRestartApp;
    public final android.widget.EditText etPatchPath;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvAppInfo;
    public final android.widget.TextView tvErrorLog;
    public final android.widget.TextView tvPatchInfo;

    private ActivityRgxTextBinding(android.widget.LinearLayout p1, android.widget.Button p2, android.widget.Button p3, android.widget.Button p4, android.widget.Button p5, android.widget.EditText p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.btn = p2;
        this.btnCleanPatch = p3;
        this.btnLoadPatch = p4;
        this.btnRestartApp = p5;
        this.etPatchPath = p6;
        this.tvAppInfo = p7;
        this.tvErrorLog = p8;
        this.tvPatchInfo = p9;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityRgxTextBinding bind(android.view.View p12)
    {
        int v0_0 = 2131361952;
        android.widget.Button v4_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131361952));
        if (v4_1 != null) {
            v0_0 = 2131361975;
            android.widget.Button v5_0 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131361975));
            if (v5_0 != null) {
                v0_0 = 2131361988;
                android.widget.Button v6_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131361988));
                if (v6_1 != null) {
                    v0_0 = 2131361996;
                    android.widget.Button v7_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131361996));
                    if (v7_1 != null) {
                        v0_0 = 2131363096;
                        android.widget.EditText v8_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131363096));
                        if (v8_1 != null) {
                            v0_0 = 2131365051;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365051));
                            if (v9_1 != null) {
                                v0_0 = 2131365319;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365319));
                                if (v10_1 != null) {
                                    v0_0 = 2131365672;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365672));
                                    if (v11_1 != null) {
                                        return new com.yunke.helper.ui.databinding.ActivityRgxTextBinding(((android.widget.LinearLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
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

    public static com.yunke.helper.ui.databinding.ActivityRgxTextBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityRgxTextBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityRgxTextBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityRgxTextBinding v2_1 = p2.inflate(2131558652, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityRgxTextBinding.bind(v2_1);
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
