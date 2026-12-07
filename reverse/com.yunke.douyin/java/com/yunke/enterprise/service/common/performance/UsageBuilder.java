package com.yunke.enterprise.service.common.performance;
public class UsageBuilder {
    private int battery;
    private boolean charging;
    private long cpu;
    private long memory;
    private String name;
    private String network;
    private String pkg;
    private String screen;
    private long storageAvail;
    private String systemLoad;
    private int threadCount;
    private String time;
    private long traffic;

    public UsageBuilder()
    {
        return;
    }

    public com.yunke.enterprise.service.common.performance.Usage build()
    {
        com.yunke.enterprise.service.common.performance.Usage v19 = new com.yunke.enterprise.service.common.performance.Usage;
        v19(this.time, this.name, this.pkg, this.cpu, this.memory, this.traffic, this.network, this.battery, this.charging, this.screen, this.storageAvail, this.threadCount, this.systemLoad);
        return v19;
    }

    public com.yunke.enterprise.service.common.performance.UsageBuilder setBattery(int p1)
    {
        this.battery = p1;
        return this;
    }

    public com.yunke.enterprise.service.common.performance.UsageBuilder setCharging(boolean p1)
    {
        this.charging = p1;
        return this;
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

    public com.yunke.enterprise.service.common.performance.UsageBuilder setNetwork(String p1)
    {
        this.network = p1;
        return this;
    }

    public com.yunke.enterprise.service.common.performance.UsageBuilder setPkg(String p1)
    {
        this.pkg = p1;
        return this;
    }

    public com.yunke.enterprise.service.common.performance.UsageBuilder setScreen(String p1)
    {
        this.screen = p1;
        return this;
    }

    public com.yunke.enterprise.service.common.performance.UsageBuilder setStorageAvail(long p1)
    {
        this.storageAvail = p1;
        return this;
    }

    public com.yunke.enterprise.service.common.performance.UsageBuilder setSystemLoad(String p1)
    {
        this.systemLoad = p1;
        return this;
    }

    public com.yunke.enterprise.service.common.performance.UsageBuilder setThreadCount(int p1)
    {
        this.threadCount = p1;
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
