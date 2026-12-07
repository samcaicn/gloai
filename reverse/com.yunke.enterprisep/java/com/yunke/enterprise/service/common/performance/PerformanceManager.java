package com.yunke.enterprise.service.common.performance;
public class PerformanceManager {
    private static final String TAG = "PerformanceManager";

    public PerformanceManager()
    {
        return;
    }

    private static void collectCpu(com.yunke.enterprise.service.common.performance.UsageBuilder p2)
    {
        p2.setCpu(((long) com.yunke.enterprise.service.common.manager.YkCpuInfoManager.collectCpuAndroid7(com.yunke.enterprise.service.common.manager.YkAppManager.getProcesses(com.yunke.enterprise.service.common.AppEnv.getContext(), com.yunke.enterprise.service.common.AppEnv.getPackageName()))));
        return;
    }

    private static void collectMemory(com.yunke.enterprise.service.common.performance.UsageBuilder p4)
    {
        long v1_1;
        String v0_2 = com.yunke.enterprise.service.common.manager.YkMemoryManager.getAppsMemUsage(com.yunke.enterprise.service.common.AppEnv.getContext(), com.yunke.enterprise.service.common.AppEnv.getPackageName());
        if (v0_2 == null) {
            v1_1 = 0;
        } else {
            v1_1 = v0_2.memory;
            p4.setPkg(v0_2.pkg);
            p4.setName(v0_2.name);
        }
        p4.setMemory(v1_1);
        return;
    }

    private static void collectTraffic(com.yunke.enterprise.service.common.performance.UsageBuilder p3)
    {
        try {
            long v0_8 = com.yunke.enterprise.service.common.AppEnv.getContext().getPackageManager().getPackageInfo(com.yunke.enterprise.service.common.AppEnv.getPackageName(), 128);
            int v1_0 = new java.util.ArrayList();
            v1_0.add(v0_8);
            long v0_2 = com.yunke.enterprise.service.common.traffic.YkTrafficManager.getAppsCellData(com.yunke.enterprise.service.common.AppEnv.getContext(), v1_0);
        } catch (Throwable v3_1) {
            com.elvishew.xlog.XLog$Log.e("PerformanceManager", "collectTraffic cause error: ", v3_1);
            return;
        }
        if ((v0_2 == 0) || (v0_2.isEmpty())) {
            return;
        } else {
            p3.setTraffic(((com.yunke.enterprise.service.common.traffic.YkTrafficManager$TrafficUsage) v0_2.get(0)).traffic);
            return;
        }
    }

    public static void collectUsageInfo()
    {
        try {
            String v2_2 = new com.yunke.enterprise.service.common.performance.UsageBuilder();
            com.yunke.enterprise.service.common.performance.PerformanceManager.collectMemory(v2_2);
            com.yunke.enterprise.service.common.performance.PerformanceManager.collectTraffic(v2_2);
            String v2_3 = v2_2.build();
            StringBuilder v3_1 = new StringBuilder("collectUsageInfo: ");
            v3_1.append(v2_3);
            com.elvishew.xlog.XLog$Log.i("PerformanceManager", v3_1.toString());
        } catch (Throwable v1_2) {
            com.elvishew.xlog.XLog$Log.e("PerformanceManager", "getInfo cause error: ", v1_2);
        }
        return;
    }
}
