package com.yunke.base.network.environment;
public final class ReleaseEnvironmentProvider implements com.yunke.base.network.environment.a {
    public final kotlin.c a;

    public ReleaseEnvironmentProvider()
    {
        this.a = kotlin.d.a(com.yunke.base.network.environment.ReleaseEnvironmentProvider$environment$2.INSTANCE);
        return;
    }

    public com.yunke.base.model.ServerEnvironment a()
    {
        return this.b();
    }

    public final com.yunke.base.model.ServerEnvironment b()
    {
        return ((com.yunke.base.model.ServerEnvironment) this.a.getValue());
    }
}
