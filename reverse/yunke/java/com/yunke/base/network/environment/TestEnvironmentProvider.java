package com.yunke.base.network.environment;
public final class TestEnvironmentProvider implements com.yunke.base.network.environment.a {
    public final kotlin.c a;

    public TestEnvironmentProvider()
    {
        this.a = kotlin.d.a(com.yunke.base.network.environment.TestEnvironmentProvider$environment$2.INSTANCE);
        return;
    }

    private final com.yunke.base.model.ServerEnvironment b()
    {
        return ((com.yunke.base.model.ServerEnvironment) this.a.getValue());
    }

    public com.yunke.base.model.ServerEnvironment a()
    {
        return this.b();
    }
}
