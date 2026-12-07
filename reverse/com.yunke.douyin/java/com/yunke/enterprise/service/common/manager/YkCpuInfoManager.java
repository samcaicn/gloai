package com.yunke.enterprise.service.common.manager;
public class YkCpuInfoManager {
    private static final int CLK_TCK = 100;
    private static final String TAG = "YkCpuInfoManager";
    private static long sLastProcessCpuTime;
    private static long sLastTimestamp;
    private static long sLastTotalCpuTime;

    static YkCpuInfoManager()
    {
        return;
    }

    public YkCpuInfoManager()
    {
        return;
    }

    public static int collectCpuAndroid7(java.util.List p9)
    {
        int v0 = 0;
        try {
            String v2_0 = new java.io.BufferedReader(new java.io.InputStreamReader(Runtime.getRuntime().exec("top -n 1").getInputStream()), 500);
            int v1 = 0;
            try {
                do {
                    StringBuilder v3_1 = v2_0.readLine();
                } while(!java.util.Iterator v4_2.hasNext());
                int v6_1;
                int v5_3 = ((Integer) v4_2.next()).intValue();
                if (v3_1.length() < 7) {
                    v6_1 = v3_1;
                } else {
                    v6_1 = v3_1.substring(0, 6).replace(" ", "");
                }
                if (v6_1.equals(String.valueOf(v5_3))) {
                    int v5_8 = v3_1.split("%")[0];
                    v1 += Integer.parseInt(v5_8.substring((v5_8.length() - 3)).trim());
                    while (v4_2.hasNext()) {
                    }
                } else {
                }
            } catch (Throwable v9_1) {
                v0 = v1;
                v1 = v2_0;
                com.elvishew.xlog.XLog$Log.e("YkCpuInfoManager", new StringBuilder().append("collectCpuAndroid7 error: ").append(v9_1.getMessage()).toString());
                com.yunke.enterprise.service.common.IOUtils.closeQuietly(v1);
                v1 = v0;
                return v1;
            } catch (Throwable v9_2) {
                v1 = v2_0;
                com.yunke.enterprise.service.common.IOUtils.closeQuietly(v1);
                throw v9_2;
            }
            if (v3_1 == null) {
                com.yunke.enterprise.service.common.IOUtils.closeQuietly(v2_0);
                return v1;
            } else {
                v4_2 = p9.iterator();
            }
        } catch (Throwable v9_1) {
        } catch (Throwable v9_2) {
        }
    }

    public static int collectSelfCpuRate(java.util.List p18)
    {
        long v1_2 = new java.util.HashSet();
        v1_2.add(Integer.valueOf(android.os.Process.myPid()));
        if ((p18 != null) && (!p18.isEmpty())) {
            v1_2.addAll(p18);
        }
        int v0_2 = new java.util.ArrayList(v1_2);
        long v1_1 = com.yunke.enterprise.service.common.manager.YkCpuInfoManager.readAppProcessCpuTime(v0_2);
        long v3 = com.yunke.enterprise.service.common.manager.YkCpuInfoManager.readTotalCpuTime();
        long v5 = android.os.SystemClock.elapsedRealtime();
        com.elvishew.xlog.XLog$Log.d("YkCpuInfoManager", new StringBuilder("collectSelfCpuRate pids=").append(v0_2).append(" processTime=").append(v1_1).append(" totalTime=").append(v3).toString());
        int v9 = 0;
        if (v1_1 > 0) {
            long v10_0 = com.yunke.enterprise.service.common.manager.YkCpuInfoManager.sLastProcessCpuTime;
            if (v10_0 > 0) {
                long v12_0 = com.yunke.enterprise.service.common.manager.YkCpuInfoManager.sLastTimestamp;
                if (v12_0 > 0) {
                    long v10_1 = (v1_1 - v10_0);
                    long v12_1 = (v5 - v12_0);
                    if ((v12_1 > 0) && (v10_1 >= 0)) {
                        if (v3 > 0) {
                            long v16_0 = com.yunke.enterprise.service.common.manager.YkCpuInfoManager.sLastTotalCpuTime;
                            if (v16_0 > 0) {
                                long v12_3 = (v3 - v16_0);
                                if (v12_3 <= 0) {
                                    com.yunke.enterprise.service.common.manager.YkCpuInfoManager.sLastProcessCpuTime = v1_1;
                                    com.yunke.enterprise.service.common.manager.YkCpuInfoManager.sLastTimestamp = v5;
                                    if (v3 > 0) {
                                        com.yunke.enterprise.service.common.manager.YkCpuInfoManager.sLastTotalCpuTime = v3;
                                    }
                                    return v9;
                                } else {
                                    v9 = ((int) ((v10_1 * 100) / v12_3));
                                }
                            }
                        }
                        v9 = ((int) ((v10_1 * 100000) / (v12_1 * 100)));
                    }
                }
            }
        } else {
            return 0;
        }
    }

    public static int getCPUCoreNum()
    {
        try {
            int v0_5 = new java.io.File("/sys/devices/system/cpu/").listFiles(new com.yunke.enterprise.service.common.manager.YkCpuInfoManager$1()).length;
        } catch (int v0_7) {
            com.elvishew.xlog.XLog$Log.e("YkCpuInfoManager", new StringBuilder("getCPUCoreNum error: ").append(v0_7.getMessage()).toString());
            v0_5 = 0;
        }
        return v0_5;
    }

    public static com.yunke.enterprise.service.common.manager.YkCpuInfoManager$CPUInfo getCPUInfo()
    {
        return new com.yunke.enterprise.service.common.manager.YkCpuInfoManager$CPUInfo$Builder().cpuAbi(com.yunke.enterprise.service.common.AppEnv.getCPUABI()).cpuCoreNum(com.yunke.enterprise.service.common.manager.YkCpuInfoManager.getCPUCoreNum()).maxFrequency(com.yunke.enterprise.service.common.manager.YkCpuInfoManager.getCPUMaxFrequency()).build();
    }

    public static String getCPUInfoStr()
    {
        String v0_1 = new StringBuilder();
        StringBuilder v1_2 = com.yunke.enterprise.service.common.manager.YkCpuInfoManager.getCPUInfo();
        String v3 = "|";
        v0_1.append(v1_2.cpuAbi).append("|").append(v1_2.cpuCoreNum).append(v3).append(v1_2.maxFrequency).append(v3);
        return v0_1.toString();
    }

    public static int getCPUMaxFrequency()
    {
        int v1 = 0;
        Integer v2_5 = 0;
        try {
            int v3_0 = new java.io.FileReader(com.yunke.enterprise.service.common.AppEnv.getCPUMaxFrequencyPath());
            try {
                Integer v2_3 = new java.io.BufferedReader(v3_0, 128).readLine();
            } catch (Integer v2_0) {
                com.elvishew.xlog.XLog$Log.e("YkCpuInfoManager", new StringBuilder("getCPUMaxFrequency error: ").append(v2_0.getMessage()).toString());
                com.yunke.enterprise.service.common.IOUtils.closeQuietly(v3_0);
                return v1;
            }
            if (v2_3 == null) {
            } else {
                v1 = Integer.valueOf(v2_3).intValue();
            }
        } catch (int v3_2) {
            v3_0 = 0;
            v2_0 = v3_2;
        } catch (Throwable v0_4) {
            com.yunke.enterprise.service.common.IOUtils.closeQuietly(v2_5);
            throw v0_4;
        } catch (Throwable v0_4) {
            v2_5 = v3_0;
        }
    }

    private static long readAppProcessCpuTime(java.util.List p7)
    {
        java.util.Iterator v7_1 = p7.iterator();
        long v2 = 0;
        while (v7_1.hasNext()) {
            long v4_2 = com.yunke.enterprise.service.common.manager.YkCpuInfoManager.readSingleProcessCpuTime(((Integer) v7_1.next()).intValue());
            if (v4_2 >= 0) {
                v2 += v4_2;
            }
        }
        return v2;
    }

    private static long readSingleProcessCpuTime(int p8)
    {
        long v0_0 = "readSingleProcessCpuTime error for pid ";
        int v4_3 = 0;
        try {
            String v5_0 = new java.io.BufferedReader(new java.io.FileReader(new StringBuilder("/proc/").append(p8).append("/stat").toString()), 256);
            try {
                String v1_5 = v5_0.readLine();
            } catch (String v1_4) {
                v4_3 = v5_0;
                com.elvishew.xlog.XLog$Log.e("YkCpuInfoManager", new StringBuilder(v0_0).append(p8).append(": ").append(v1_4.getMessage()).toString());
                com.yunke.enterprise.service.common.IOUtils.closeQuietly(v4_3);
                return -1;
            } catch (Throwable v8_1) {
                v4_3 = v5_0;
                com.yunke.enterprise.service.common.IOUtils.closeQuietly(v4_3);
                throw v8_1;
            }
            if (v1_5 == null) {
                com.yunke.enterprise.service.common.IOUtils.closeQuietly(v5_0);
                return -1;
            } else {
                int v4_1 = v1_5.lastIndexOf(41);
                if (v4_1 >= 0) {
                    String v1_7 = v1_5.substring((v4_1 + 2)).split("\\s+");
                    if (v1_7.length >= 13) {
                        long v6_2 = Long.parseLong(v1_7[11]);
                        v0_0 = Long.parseLong(v1_7[12]);
                        long v6_3 = (v6_2 + v0_0);
                        com.yunke.enterprise.service.common.IOUtils.closeQuietly(v5_0);
                        return v6_3;
                    } else {
                        com.yunke.enterprise.service.common.IOUtils.closeQuietly(v5_0);
                        return -1;
                    }
                } else {
                    com.yunke.enterprise.service.common.IOUtils.closeQuietly(v5_0);
                    return -1;
                }
            }
        } catch (String v1_4) {
        } catch (Throwable v8_1) {
        }
    }

    private static long readTotalCpuTime()
    {
        try {
            Exception v1_2 = new java.io.BufferedReader(new java.io.FileReader("/proc/stat"), 256);
            try {
                long v0_3 = v1_2.readLine();
            } catch (long v0_2) {
                com.elvishew.xlog.XLog$Log.w("YkCpuInfoManager", new StringBuilder().append("readTotalCpuTime error: ").append(v0_2.getMessage()).toString());
                com.yunke.enterprise.service.common.IOUtils.closeQuietly(v1_2);
                return -1;
            }
            if ((v0_3 == 0) || (!v0_3.startsWith("cpu "))) {
            } else {
                long v0_6 = v0_3.substring(5).trim().split("\\s+");
                int v2_5 = v0_6.length;
                long v3_1 = 0;
                int v5 = 0;
                while (v5 < v2_5) {
                    long v6_0 = v0_6[v5];
                    if (!v6_0.isEmpty()) {
                        v3_1 += Long.parseLong(v6_0);
                    }
                    v5++;
                }
                com.yunke.enterprise.service.common.IOUtils.closeQuietly(v1_2);
                return v3_1;
            }
        } catch (Exception v1_1) {
            v1_2 = 0;
            v0_2 = v1_1;
        } catch (Exception v1_3) {
            v1_2 = 0;
            long v0_1 = v1_3;
            com.yunke.enterprise.service.common.IOUtils.closeQuietly(v1_2);
            throw v0_1;
        } catch (long v0_1) {
        }
    }
}
