package com.yunke.versioncontrol;
public final synthetic class b implements org.jdeferred.DoneCallback {
    public final synthetic com.yunke.versioncontrol.MainActivity a;

    public synthetic b(com.yunke.versioncontrol.MainActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void onDone(Object p2)
    {
        com.yunke.versioncontrol.MainActivity.g(this.a, ((Void) p2));
        return;
    }
}
