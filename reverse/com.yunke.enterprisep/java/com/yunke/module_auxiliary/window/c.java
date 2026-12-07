package com.yunke.module_auxiliary.window;
public final synthetic class c implements android.widget.CompoundButton$OnCheckedChangeListener {
    public final synthetic com.yunke.module_auxiliary.window.DragFloatingWindow a;
    public final synthetic com.yunke.module_auxiliary.databinding.WindowDragFloatingBinding b;

    public synthetic c(com.yunke.module_auxiliary.window.DragFloatingWindow p1, com.yunke.module_auxiliary.databinding.WindowDragFloatingBinding p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void onCheckedChanged(android.widget.CompoundButton p3, boolean p4)
    {
        com.yunke.module_auxiliary.window.DragFloatingWindow.d(this.a, this.b, p3, p4);
        return;
    }
}
