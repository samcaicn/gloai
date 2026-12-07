package com.yunke.helper.ui.databinding;
public final class ViewTaskDetailsMaterialBinding implements androidx.viewbinding.ViewBinding {
    private final android.view.View rootView;
    public final com.yunke.material.ui.MaterialAllView vMaterial;

    private ViewTaskDetailsMaterialBinding(android.view.View p1, com.yunke.material.ui.MaterialAllView p2)
    {
        this.rootView = p1;
        this.vMaterial = p2;
        return;
    }

    public static com.yunke.helper.ui.databinding.ViewTaskDetailsMaterialBinding bind(android.view.View p2)
    {
        String v1_2 = ((com.yunke.material.ui.MaterialAllView) androidx.viewbinding.ViewBindings.findChildViewById(p2, 2131366271));
        if (v1_2 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p2.getResources().getResourceName(2131366271)));
        } else {
            return new com.yunke.helper.ui.databinding.ViewTaskDetailsMaterialBinding(p2, v1_2);
        }
    }

    public static com.yunke.helper.ui.databinding.ViewTaskDetailsMaterialBinding inflate(android.view.LayoutInflater p1, android.view.ViewGroup p2)
    {
        if (p2 == null) {
            throw new NullPointerException("parent");
        } else {
            p1.inflate(2131560478, p2);
            return com.yunke.helper.ui.databinding.ViewTaskDetailsMaterialBinding.bind(p2);
        }
    }

    public android.view.View getRoot()
    {
        return this.rootView;
    }
}
