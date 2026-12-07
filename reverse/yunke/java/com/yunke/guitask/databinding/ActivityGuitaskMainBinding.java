package com.yunke.guitask.databinding;
public final class ActivityGuitaskMainBinding implements androidx.viewbinding.ViewBinding {
    public final com.google.android.material.button.MaterialButton btnProcessTask;
    public final com.google.android.material.textfield.TextInputEditText etTaskDescription;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.google.android.material.textfield.TextInputLayout tilTaskDescription;

    private ActivityGuitaskMainBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.google.android.material.button.MaterialButton p2, com.google.android.material.textfield.TextInputEditText p3, com.google.android.material.textfield.TextInputLayout p4)
    {
        this.rootView = p1;
        this.btnProcessTask = p2;
        this.etTaskDescription = p3;
        this.tilTaskDescription = p4;
        return;
    }

    public static com.yunke.guitask.databinding.ActivityGuitaskMainBinding bind(android.view.View p4)
    {
        com.yunke.guitask.databinding.ActivityGuitaskMainBinding v0_0 = com.yunke.guitask.R$id.btnProcessTask;
        String v1_2 = ((com.google.android.material.button.MaterialButton) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.guitask.R$id.etTaskDescription;
            com.google.android.material.textfield.TextInputEditText v2_1 = ((com.google.android.material.textfield.TextInputEditText) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
            if (v2_1 != null) {
                v0_0 = com.yunke.guitask.R$id.tilTaskDescription;
                com.google.android.material.textfield.TextInputLayout v3_1 = ((com.google.android.material.textfield.TextInputLayout) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
                if (v3_1 != null) {
                    return new com.yunke.guitask.databinding.ActivityGuitaskMainBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.guitask.databinding.ActivityGuitaskMainBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.guitask.databinding.ActivityGuitaskMainBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.guitask.databinding.ActivityGuitaskMainBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.guitask.databinding.ActivityGuitaskMainBinding v2_1 = p2.inflate(com.yunke.guitask.R$layout.activity_guitask_main, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.guitask.databinding.ActivityGuitaskMainBinding.bind(v2_1);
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
