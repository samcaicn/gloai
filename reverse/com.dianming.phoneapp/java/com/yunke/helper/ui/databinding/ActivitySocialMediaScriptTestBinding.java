package com.yunke.helper.ui.databinding;
public final class ActivitySocialMediaScriptTestBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btnRunBilibili;
    public final android.widget.Button btnRunDzdp;
    public final android.widget.Button btnRunGzh;
    public final android.widget.CheckBox cbIsCollect;
    public final android.widget.CheckBox cbIsComment;
    public final android.widget.CheckBox cbIsLike;
    public final android.widget.EditText etCommentContent;
    public final android.widget.EditText etExecuteCount;
    public final android.widget.EditText etFilterContent;
    public final android.widget.EditText etPostIndex;
    public final android.widget.EditText etSubjectContent;
    private final android.widget.ScrollView rootView;

    private ActivitySocialMediaScriptTestBinding(android.widget.ScrollView p1, android.widget.Button p2, android.widget.Button p3, android.widget.Button p4, android.widget.CheckBox p5, android.widget.CheckBox p6, android.widget.CheckBox p7, android.widget.EditText p8, android.widget.EditText p9, android.widget.EditText p10, android.widget.EditText p11, android.widget.EditText p12)
    {
        this.rootView = p1;
        this.btnRunBilibili = p2;
        this.btnRunDzdp = p3;
        this.btnRunGzh = p4;
        this.cbIsCollect = p5;
        this.cbIsComment = p6;
        this.cbIsLike = p7;
        this.etCommentContent = p8;
        this.etExecuteCount = p9;
        this.etFilterContent = p10;
        this.etPostIndex = p11;
        this.etSubjectContent = p12;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivitySocialMediaScriptTestBinding bind(android.view.View p15)
    {
        int v0_0 = 2131361997;
        android.widget.Button v4_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131361997));
        if (v4_1 != null) {
            v0_0 = 2131361998;
            android.widget.Button v5_0 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131361998));
            if (v5_0 != null) {
                v0_0 = 2131361999;
                android.widget.Button v6_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131361999));
                if (v6_1 != null) {
                    v0_0 = 2131362046;
                    android.widget.CheckBox v7_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131362046));
                    if (v7_1 != null) {
                        v0_0 = 2131362047;
                        android.widget.CheckBox v8_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131362047));
                        if (v8_1 != null) {
                            v0_0 = 2131362048;
                            android.widget.CheckBox v9_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131362048));
                            if (v9_1 != null) {
                                v0_0 = 2131363049;
                                android.widget.EditText v10_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131363049));
                                if (v10_1 != null) {
                                    v0_0 = 2131363064;
                                    android.widget.EditText v11_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131363064));
                                    if (v11_1 != null) {
                                        v0_0 = 2131363066;
                                        android.widget.EditText v12_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131363066));
                                        if (v12_1 != null) {
                                            v0_0 = 2131363098;
                                            android.widget.EditText v13_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131363098));
                                            if (v13_1 != null) {
                                                v0_0 = 2131363111;
                                                android.widget.EditText v14_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131363111));
                                                if (v14_1 != null) {
                                                    return new com.yunke.helper.ui.databinding.ActivitySocialMediaScriptTestBinding(((android.widget.ScrollView) p15), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p15.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivitySocialMediaScriptTestBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivitySocialMediaScriptTestBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivitySocialMediaScriptTestBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivitySocialMediaScriptTestBinding v2_1 = p2.inflate(2131558666, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivitySocialMediaScriptTestBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.ScrollView getRoot()
    {
        return this.rootView;
    }
}
