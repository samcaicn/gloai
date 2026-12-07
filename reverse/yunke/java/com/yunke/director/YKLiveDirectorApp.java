package com.yunke.director;
public final class YKLiveDirectorApp extends com.yunke.director.Hilt_YKLiveDirectorApp {
    private int startedActivityCount;

    public YKLiveDirectorApp()
    {
        return;
    }

    public static final synthetic int access$getStartedActivityCount$p(com.yunke.director.YKLiveDirectorApp p0)
    {
        return p0.startedActivityCount;
    }

    public static final synthetic void access$setStartedActivityCount$p(com.yunke.director.YKLiveDirectorApp p0, int p1)
    {
        p0.startedActivityCount = p1;
        return;
    }

    public void onCreate()
    {
        super.onCreate();
        this.registerActivityLifecycleCallbacks(new com.yunke.director.YKLiveDirectorApp$a(this));
        return;
    }
}
