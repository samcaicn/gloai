package com.yunke.versioncontrol.widget.holder;
public final synthetic class a implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic com.yunke.versioncontrol.widget.holder.AppHolder b;

    public synthetic a(com.yunke.versioncontrol.widget.holder.AppHolder p1, int p2)
    {
        this.a = p2;
        this.b = p1;
        return;
    }

    public final void run()
    {
        switch (this.a) {
            case 0:
                com.yunke.versioncontrol.widget.holder.AppHolder.b(this.b);
                return;
            default:
                com.yunke.versioncontrol.widget.holder.AppHolder.a(this.b);
                return;
        }
    }
}
