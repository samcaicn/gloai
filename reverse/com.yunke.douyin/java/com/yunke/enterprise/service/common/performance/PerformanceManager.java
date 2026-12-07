package com.yunke.enterprise.service.common.performance;
public class PerformanceManager {
    private static final String TAG = "PerformanceManager";

    public PerformanceManager()
    {
        return;
    }

    private static void collectBattery(com.yunke.enterprise.service.common.performance.UsageBuilder p5)
    {
        try {
            int v0_6 = com.yunke.enterprise.service.common.AppEnv.getContext().registerReceiver(0, new android.content.IntentFilter("android.intent.action.BATTERY_CHANGED"));
        } catch (String v5_1) {
            com.elvishew.xlog.XLog$Log.e("PerformanceManager", new StringBuilder("collectBattery error: ").append(v5_1.getMessage()).toString());
            return;
        }
        if (v0_6 == 0) {
            return;
        } else {
            int v0_2;
            int v1_0 = v0_6.getIntExtra("level", -1);
            int v3_1 = v0_6.getIntExtra("scale", -1);
            int v0_1 = v0_6.getIntExtra("status", -1);
            if (v0_1 == 2) {
                v0_2 = 1;
            } else {
                if (v0_1 != 5) {
                    v0_2 = 0;
                } else {
                }
            }
            if ((v1_0 < 0) || (v3_1 <= 0)) {
                return;
            } else {
                p5.setBattery(((int) (((float) (v1_0 * 100)) / ((float) v3_1))));
                p5.setCharging(v0_2);
                return;
            }
        }
    }

    private static void collectCpu(com.yunke.enterprise.service.common.performance.UsageBuilder p2)
    {
        try {
            p2.setCpu(((long) com.yunke.enterprise.service.common.manager.YkCpuInfoManager.collectSelfCpuRate(com.yunke.enterprise.service.common.manager.YkAppManager.getProcesses(com.yunke.enterprise.service.common.AppEnv.getContext(), com.yunke.enterprise.service.common.AppEnv.getPackageName()))));
        } catch (String v2_1) {
            com.elvishew.xlog.XLog$Log.e("PerformanceManager", new StringBuilder("collectCpu error: ").append(v2_1.getMessage()).toString());
        }
        return;
    }

    private static void collectMemory(com.yunke.enterprise.service.common.performance.UsageBuilder p4)
    {
        try {
            long v1_2;
            String v0_5 = com.yunke.enterprise.service.common.manager.YkMemoryManager.getAppsMemUsage(com.yunke.enterprise.service.common.AppEnv.getContext(), com.yunke.enterprise.service.common.AppEnv.getPackageName());
        } catch (String v4_1) {
            com.elvishew.xlog.XLog$Log.e("PerformanceManager", new StringBuilder("collectMemory error: ").append(v4_1.getMessage()).toString());
            return;
        }
        if (v0_5 == null) {
            v1_2 = 0;
        } else {
            v1_2 = v0_5.memory;
            p4.setPkg(v0_5.pkg);
            p4.setName(v0_5.name);
        }
        p4.setMemory(v1_2);
        return;
    }

    private static void collectNetwork(com.yunke.enterprise.service.common.performance.UsageBuilder p3)
    {
        try {
            String v0_8 = ((android.net.ConnectivityManager) com.yunke.enterprise.service.common.AppEnv.getContext().getSystemService("connectivity"));
        } catch (String v0_10) {
            com.elvishew.xlog.XLog$Log.e("PerformanceManager", new StringBuilder("collectNetwork error: ").append(v0_10.getMessage()).toString());
            p3.setNetwork("UNKNOWN");
            return;
        }
        if (v0_8 != null) {
            String v0_15 = v0_8.getActiveNetworkInfo();
            if (v0_15 != null) {
                if (v0_15.isConnected()) {
                    if (v0_15.getType() != 1) {
                        if (v0_15.getType() != 0) {
                            p3.setNetwork("OTHER");
                            return;
                        } else {
                            String v0_2 = v0_15.getSubtype();
                            if (v0_2 != 20) {
                                if (v0_2 != 13) {
                                    if (v0_2 != 15) {
                                        if ((v0_2 != 3) && ((v0_2 != 8) && ((v0_2 != 10) && ((v0_2 != 6) && (v0_2 != 5))))) {
                                            if (v0_2 != 12) {
                                                p3.setNetwork("2G");
                                                return;
                                            } else {
                                            }
                                        }
                                        p3.setNetwork("3G");
                                        return;
                                    } else {
                                    }
                                }
                                p3.setNetwork("4G");
                                return;
                            } else {
                                p3.setNetwork("5G");
                                return;
                            }
                        }
                    } else {
                        p3.setNetwork("WIFI");
                        return;
                    }
                } else {
                }
            }
            p3.setNetwork("NONE");
            return;
        } else {
            p3.setNetwork("NONE");
            return;
        }
    }

    private static void collectScreen(com.yunke.enterprise.service.common.performance.UsageBuilder p3)
    {
        try {
            String v0_8 = com.yunke.enterprise.service.common.manager.YkScreenManager.isScreenOn(com.yunke.enterprise.service.common.AppEnv.getContext());
            String v1_3 = com.yunke.enterprise.service.common.manager.YkScreenManager.inKeyguardRestrictedInputMode();
        } catch (String v0_3) {
            com.elvishew.xlog.XLog$Log.e("PerformanceManager", new StringBuilder("collectScreen error: ").append(v0_3.getMessage()).toString());
            p3.setScreen("UNKNOWN");
            return;
        }
        if (v0_8 != null) {
            if (v1_3 == null) {
                p3.setScreen("亮屏");
                return;
            } else {
                p3.setScreen("亮屏锁定");
                return;
            }
        } else {
            p3.setScreen("灭屏");
            return;
        }
    }

    private static void collectStorage(com.yunke.enterprise.service.common.performance.UsageBuilder p5)
    {
        try {
            String v0_4 = new android.os.StatFs(android.os.Environment.getDataDirectory().getPath());
            p5.setStorageAvail((v0_4.getAvailableBlocksLong() * v0_4.getBlockSizeLong()));
        } catch (String v5_1) {
            com.elvishew.xlog.XLog$Log.e("PerformanceManager", new StringBuilder("collectStorage error: ").append(v5_1.getMessage()).toString());
        }
        return;
    }

    private static void collectSystemLoad(com.yunke.enterprise.service.common.performance.UsageBuilder p6)
    {
        String v2_2 = 0;
        try {
            StringBuilder v3_3 = new java.io.BufferedReader(new java.io.FileReader("/proc/loadavg"), 64);
            try {
                String v2_0 = v3_3.readLine();
            } catch (Throwable v6_1) {
                v2_2 = v3_3;
                try {
                    com.elvishew.xlog.XLog$Log.w("PerformanceManager", new StringBuilder("collectSystemLoad error: ").append(v6_1.getMessage()).toString());
                    com.yunke.enterprise.service.common.IOUtils.closeQuietly(v2_2);
                } catch (Throwable v6_5) {
                    com.yunke.enterprise.service.common.IOUtils.closeQuietly(v2_2);
                    throw v6_5;
                }
                return;
            }
            if (v2_0 != null) {
                String v2_1 = v2_0.split("\\s+");
                if (v2_1.length >= 3) {
                    p6.setSystemLoad(new StringBuilder().append(v2_1[0]).append("/").append(v2_1[1]).append("/").append(v2_1[2]).toString());
                }
            }
            com.yunke.enterprise.service.common.IOUtils.closeQuietly(v3_3);
            return;
        } catch (Throwable v6_1) {
        }
    }

    private static void collectThreadCount(com.yunke.enterprise.service.common.performance.UsageBuilder p4)
    {
        int v0_0 = 0;
        try {
            String v1_2 = new java.io.BufferedReader(new java.io.FileReader("/proc/self/status"), 256);
            try {
                do {
                    int v0_4 = v1_2.readLine();
                } while(!v0_4.startsWith("Threads:"));
                p4.setThreadCount(Integer.parseInt(v0_4.substring(8).trim()));
                com.yunke.enterprise.service.common.IOUtils.closeQuietly(v1_2);
                return;
            } catch (Throwable v4_1) {
                v0_0 = v1_2;
                try {
                    com.elvishew.xlog.XLog$Log.e("PerformanceManager", new StringBuilder().append("collectThreadCount error: ").append(v4_1.getMessage()).toString());
                    com.yunke.enterprise.service.common.IOUtils.closeQuietly(v0_0);
                } catch (Throwable v4_5) {
                    com.yunke.enterprise.service.common.IOUtils.closeQuietly(v0_0);
                    throw v4_5;
                }
                return;
            }
            if (v0_4 == 0) {
                com.yunke.enterprise.service.common.IOUtils.closeQuietly(v1_2);
                return;
            } else {
                if (v0_4.startsWith("Threads:")) {
                }
            }
            p4.setThreadCount(Integer.parseInt(v0_4.substring(8).trim()));
            com.yunke.enterprise.service.common.IOUtils.closeQuietly(v1_2);
            return;
        } catch (Throwable v4_1) {
        }
    }

    private static void collectTraffic(com.yunke.enterprise.service.common.performance.UsageBuilder p3)
    {
        try {
            long v0_10 = com.yunke.enterprise.service.common.AppEnv.getContext().getPackageManager().getPackageInfo(com.yunke.enterprise.service.common.AppEnv.getPackageName(), 128);
            int v1_0 = new java.util.ArrayList();
            v1_0.add(v0_10);
            long v0_2 = com.yunke.enterprise.service.common.net.YkTrafficManager.getAppsCellData(com.yunke.enterprise.service.common.AppEnv.getContext(), v1_0);
        } catch (String v3_1) {
            com.elvishew.xlog.XLog$Log.e("PerformanceManager", new StringBuilder("collectTraffic error: ").append(v3_1.getMessage()).toString());
            return;
        }
        if ((v0_2 == 0) || (v0_2.isEmpty())) {
            return;
        } else {
            p3.setTraffic(((com.yunke.enterprise.service.common.net.YkTrafficManager$TrafficUsage) v0_2.get(0)).traffic);
            return;
        }
    }

    public static void collectUsageInfo()
    {
        String v0_1 = new com.yunke.enterprise.service.common.performance.UsageBuilder();
        com.yunke.enterprise.service.common.performance.PerformanceManager.collectMemory(v0_1);
        com.yunke.enterprise.service.common.performance.PerformanceManager.collectCpu(v0_1);
        com.yunke.enterprise.service.common.performance.PerformanceManager.collectTraffic(v0_1);
        com.yunke.enterprise.service.common.performance.PerformanceManager.collectNetwork(v0_1);
        com.yunke.enterprise.service.common.performance.PerformanceManager.collectBattery(v0_1);
        com.yunke.enterprise.service.common.performance.PerformanceManager.collectScreen(v0_1);
        com.yunke.enterprise.service.common.performance.PerformanceManager.collectStorage(v0_1);
        com.yunke.enterprise.service.common.performance.PerformanceManager.collectThreadCount(v0_1);
        com.yunke.enterprise.service.common.performance.PerformanceManager.collectSystemLoad(v0_1);
        com.elvishew.xlog.XLog$Log.i("PerformanceManager", new StringBuilder("collectUsageInfo: ").append(v0_1.build()).toString());
        return;
    }
}
