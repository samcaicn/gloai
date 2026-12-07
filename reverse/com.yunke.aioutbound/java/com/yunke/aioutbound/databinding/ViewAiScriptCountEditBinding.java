package com.yunke.aioutbound.databinding;
public final class ViewAiScriptCountEditBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView btnPauseAudition;
    public final android.widget.TextView btnPauseEntry;
    public final android.widget.EditText etInput;
    public final androidx.constraintlayout.widget.Group pauseChipToolbar;
    private final android.view.View rootView;
    public final android.widget.TextView tvCounter;

    private ViewAiScriptCountEditBinding(android.view.View p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.EditText p4, androidx.constraintlayout.widget.Group p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.btnPauseAudition = p2;
        this.btnPauseEntry = p3;
        this.etInput = p4;
        this.pauseChipToolbar = p5;
        this.tvCounter = p6;
        return;
    }

    public static com.yunke.aioutbound.databinding.ViewAiScriptCountEditBinding bind(android.view.View p9)
    {
        int v0_0 = jo3.btnPauseAudition;
        android.widget.TextView v4_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
        if (v4_1 != null) {
            v0_0 = jo3.btnPauseEntry;
            android.widget.TextView v5_0 = ((android.widget.TextView) ww4.a(v0_0, p9));
            if (v5_0 != null) {
                v0_0 = jo3.etInput;
                android.widget.EditText v6_1 = ((android.widget.EditText) ww4.a(v0_0, p9));
                if (v6_1 != null) {
                    v0_0 = jo3.pauseChipToolbar;
                    androidx.constraintlayout.widget.Group v7_1 = ((androidx.constraintlayout.widget.Group) ww4.a(v0_0, p9));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvCounter;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                        if (v8_1 != null) {
                            return new com.yunke.aioutbound.databinding.ViewAiScriptCountEditBinding(p9, v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ViewAiScriptCountEditBinding inflate(android.view.LayoutInflater p1, android.view.ViewGroup p2)
    {
        if (p2 == null) {
            mv4.b("parent");
            return 0;
        } else {
            p1.inflate(ap3.view_ai_script_count_edit, p2);
            return com.yunke.aioutbound.databinding.ViewAiScriptCountEditBinding.bind(p2);
        }
    }

    public android.view.View getRoot()
    {
        return this.rootView;
    }
}
