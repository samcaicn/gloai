package com.yunke.helper.ui.databinding;
public final class GlancePreviewMaterialBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.LinearLayout rootView;

    private GlancePreviewMaterialBinding(android.widget.LinearLayout p1)
    {
        this.rootView = p1;
        return;
    }

    public static com.yunke.helper.ui.databinding.GlancePreviewMaterialBinding bind(android.view.View p1)
    {
        if (p1 == null) {
            throw new NullPointerException("rootView");
        } else {
            return new com.yunke.helper.ui.databinding.GlancePreviewMaterialBinding(((android.widget.LinearLayout) p1));
        }
    }

    public static com.yunke.helper.ui.databinding.GlancePreviewMaterialBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.GlancePreviewMaterialBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.GlancePreviewMaterialBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.GlancePreviewMaterialBinding v2_1 = p2.inflate(2131559356, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.GlancePreviewMaterialBinding.bind(v2_1);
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
