package com.yunke.module_auxiliary.window;
public final synthetic class a implements android.view.View$OnLayoutChangeListener {
    public final synthetic android.widget.TextView a;
    public final synthetic Runnable b;

    public synthetic a(android.widget.TextView p1, androidx.constraintlayout.motion.widget.a p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void onLayoutChange(android.view.View p13, int p14, int p15, int p16, int p17, int p18, int p19, int p20, int p21)
    {
        com.yunke.module_auxiliary.window.DragFloatHeaderAdapter.b(this.a, this.b, p13, p14, p15, p16, p17, p18, p19, p20, p21);
        return;
    }
}
