package com.yunke.enterprise.service.common.manager;
 class YkCpuInfoManager$CPUInfo$Builder {
    private String cpuAbi;
    int cpuCoreNum;
    private int maxFrequency;

    public YkCpuInfoManager$CPUInfo$Builder()
    {
        return;
    }

    public static bridge synthetic String a(com.yunke.enterprise.service.common.manager.YkCpuInfoManager$CPUInfo$Builder p0)
    {
        return p0.cpuAbi;
    }

    public static bridge synthetic int b(com.yunke.enterprise.service.common.manager.YkCpuInfoManager$CPUInfo$Builder p0)
    {
        return p0.maxFrequency;
    }

    public com.yunke.enterprise.service.common.manager.YkCpuInfoManager$CPUInfo build()
    {
        return new com.yunke.enterprise.service.common.manager.YkCpuInfoManager$CPUInfo(this);
    }

    public com.yunke.enterprise.service.common.manager.YkCpuInfoManager$CPUInfo$Builder cpuAbi(String p1)
    {
        this.cpuAbi = p1;
        return this;
    }

    public com.yunke.enterprise.service.common.manager.YkCpuInfoManager$CPUInfo$Builder cpuCoreNum(int p1)
    {
        this.cpuCoreNum = p1;
        return this;
    }

    public com.yunke.enterprise.service.common.manager.YkCpuInfoManager$CPUInfo$Builder maxFrequency(int p1)
    {
        this.maxFrequency = p1;
        return this;
    }
}
