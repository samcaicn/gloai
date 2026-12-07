package com.yunke.director;
public class Hilt_YKLiveDirectorApp$a implements dagger.hilt.android.internal.managers.b {
    public final synthetic com.yunke.director.Hilt_YKLiveDirectorApp a;

    public Hilt_YKLiveDirectorApp$a(com.yunke.director.Hilt_YKLiveDirectorApp p1)
    {
        this.a = p1;
        return;
    }

    public Object get()
    {
        return com.yunke.director.a.a().a(new dagger.hilt.android.internal.modules.ApplicationContextModule(this.a)).b();
    }
}
