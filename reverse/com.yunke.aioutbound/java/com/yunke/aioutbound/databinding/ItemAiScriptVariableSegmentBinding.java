package com.yunke.aioutbound.databinding;
public final class ItemAiScriptVariableSegmentBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.TextView rootView;

    private ItemAiScriptVariableSegmentBinding(android.widget.TextView p1)
    {
        this.rootView = p1;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemAiScriptVariableSegmentBinding bind(android.view.View p1)
    {
        if (p1 == 0) {
            mv4.b("rootView");
            return 0;
        } else {
            return new com.yunke.aioutbound.databinding.ItemAiScriptVariableSegmentBinding(((android.widget.TextView) p1));
        }
    }

    public static com.yunke.aioutbound.databinding.ItemAiScriptVariableSegmentBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemAiScriptVariableSegmentBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemAiScriptVariableSegmentBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemAiScriptVariableSegmentBinding v2_1 = p2.inflate(ap3.item_ai_script_variable_segment, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemAiScriptVariableSegmentBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.TextView getRoot()
    {
        return this.rootView;
    }
}
