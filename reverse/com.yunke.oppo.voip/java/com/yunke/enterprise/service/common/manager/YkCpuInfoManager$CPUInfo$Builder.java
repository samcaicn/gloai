package com.yunke.enterprise.service.common.manager;
 class YkCpuInfoManager$CPUInfo$Builder {
    private String cpuAbi;
    int cpuCoreNum;
    private int maxFrequency;

    static bridge synthetic String -$$Nest$fgetcpuAbi(com.yunke.enterprise.service.common.manager.YkCpuInfoManager$CPUInfo$Builder p0)
    {
        return p0.cpuAbi;
    }

    static bridge synthetic int -$$Nest$fgetmaxFrequency(com.yunke.enterprise.service.common.manager.YkCpuInfoManager$CPUInfo$Builder p0)
    {
        return p0.maxFrequency;
    }

    YkCpuInfoManager$CPUInfo$Builder()
    {
        return;
    }

    com.yunke.enterprise.service.common.manager.YkCpuInfoManager$CPUInfo build()
    {
        return new com.yunke.enterprise.service.common.manager.YkCpuInfoManager$CPUInfo(this);
    }

    com.yunke.enterprise.service.common.manager.YkCpuInfoManager$CPUInfo$Builder cpuAbi(String p1)
    {
        this.cpuAbi = p1;
        return this;
    }

    com.yunke.enterprise.service.common.manager.YkCpuInfoManager$CPUInfo$Builder cpuCoreNum(int p1)
    {
        this.cpuCoreNum = p1;
        return this;
    }

    com.yunke.enterprise.service.common.manager.YkCpuInfoManager$CPUInfo$Builder maxFrequency(int p1)
    {
        this.maxFrequency = p1;
        return this;
    }
}
