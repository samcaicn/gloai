package com.yunke.enterprise.service.common.performance;
public class UsageBuilder {
    private long cpu;
    private long memory;
    private String name;
    private String pkg;
    private String time;
    private long traffic;

    public UsageBuilder()
    {
        return;
    }

    public com.yunke.enterprise.service.common.performance.Usage build()
    {
        com.yunke.enterprise.service.common.performance.Usage v10 = new com.yunke.enterprise.service.common.performance.Usage;
        v10(this.time, this.name, this.pkg, this.cpu, this.memory, this.traffic);
        return v10;
    }

    public com.yunke.enterprise.service.common.performance.UsageBuilder setCpu(long p1)
    {
        this.cpu = p1;
        return this;
    }

    public com.yunke.enterprise.service.common.performance.UsageBuilder setMemory(long p1)
    {
        this.memory = p1;
        return this;
    }

    public com.yunke.enterprise.service.common.performance.UsageBuilder setName(String p1)
    {
        this.name = p1;
        return this;
    }

    public com.yunke.enterprise.service.common.performance.UsageBuilder setPkg(String p1)
    {
        this.pkg = p1;
        return this;
    }

    public com.yunke.enterprise.service.common.performance.UsageBuilder setTime(String p1)
    {
        this.time = p1;
        return this;
    }

    public com.yunke.enterprise.service.common.performance.UsageBuilder setTraffic(long p1)
    {
        this.traffic = p1;
        return this;
    }
}
