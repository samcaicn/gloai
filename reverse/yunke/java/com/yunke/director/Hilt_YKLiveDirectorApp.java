package com.yunke.director;
public abstract class Hilt_YKLiveDirectorApp extends com.yunke.base.YKAppContext implements a4.a {
    private final dagger.hilt.android.internal.managers.a componentManager;
    private boolean injected;

    public Hilt_YKLiveDirectorApp()
    {
        this.injected = 0;
        this.componentManager = new dagger.hilt.android.internal.managers.a(new com.yunke.director.Hilt_YKLiveDirectorApp$a(this));
        return;
    }

    public bridge synthetic a4.a componentManager()
    {
        return this.componentManager();
    }

    public final dagger.hilt.android.internal.managers.a componentManager()
    {
        return this.componentManager;
    }

    public final Object generatedComponent()
    {
        return this.componentManager().a();
    }

    public void hiltInternalInject()
    {
        if (!this.injected) {
            this.injected = 1;
            ((com.yunke.director.c) this.generatedComponent()).a(((com.yunke.director.YKLiveDirectorApp) a4.b.a(this)));
        }
        return;
    }

    public void onCreate()
    {
        this.hiltInternalInject();
        super.onCreate();
        return;
    }
}
