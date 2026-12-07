package com.yunke.enterprise.service.common.manager;
public class YkCpuInfoManager {
    private static final int CLK_TCK = 100;
    private static final String TAG = "YkCpuInfoManager";
    private static long sLastProcessCpuTime;
    private static long sLastTimestamp;
    private static long sLastTotalCpuTime;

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
        } catch (Throwable v9_1) {
            StringBuilder v3_4 = new StringBuilder();
            v3_4.append("collectCpuAndroid7 error: ");
            v3_4.append(v9_1.getMessage());
            com.elvishew.xlog.XLog$Log.e("YkCpuInfoManager", v3_4.toString());
            com.yunke.enterprise.service.common.IOUtils.closeQuietly(v1);
            return v0;
        } catch (Throwable v9_2) {
            com.yunke.enterprise.service.common.IOUtils.closeQuietly(v1);
            throw v9_2;
        }
        do {
            StringBuilder v3_1 = v2_0.readLine();
            if (v3_1 == null) {
                com.yunke.enterprise.service.common.IOUtils.closeQuietly(v2_0);
                return v1;
            } else {
                java.util.Iterator v4_2 = p9.iterator();
            }
        } while(!v4_2.hasNext());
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
    }

    public static int collectSelfCpuRate(java.util.List p18)
    {
        long v1_2 = new java.util.HashSet();
        v1_2.add(Integer.valueOf(android.os.Process.myPid()));
        if ((p18 != null) && (!p18.isEmpty())) {
            v1_2.addAll(p18);
        }
        long v0_2 = new java.util.ArrayList(v1_2);
        long v1_1 = com.yunke.enterprise.service.common.manager.YkCpuInfoManager.readAppProcessCpuTime(v0_2);
        long v3 = com.yunke.enterprise.service.common.manager.YkCpuInfoManager.readTotalCpuTime();
        long v5 = android.os.SystemClock.elapsedRealtime();
        long v7_1 = new StringBuilder("collectSelfCpuRate pids=");
        v7_1.append(v0_2);
        v7_1.append(" processTime=");
        v7_1.append(v1_1);
        v7_1.append(" totalTime=");
        v7_1.append(v3);
        com.elvishew.xlog.XLog$Log.d("YkCpuInfoManager", v7_1.toString());
        int v9 = 0;
        if (v1_1 > 0) {
            long v10_0 = com.yunke.enterprise.service.common.manager.YkCpuInfoManager.sLastProcessCpuTime;
            if (v10_0 > 0) {
                long v12_0 = com.yunke.enterprise.service.common.manager.YkCpuInfoManager.sLastTimestamp;
                if (v12_0 > 0) {
                    long v10_1 = (v1_1 - v10_0);
                    long v12_1 = (v5 - v12_0);
                    if ((v12_1 > 0) && (v10_1 >= 0)) {
                        long v10_3;
                        if (v3 <= 0) {
                            v10_3 = ((v10_1 * 100000) / (v12_1 * 100));
                        } else {
                            long v16_0 = com.yunke.enterprise.service.common.manager.YkCpuInfoManager.sLastTotalCpuTime;
                            if (v16_0 <= 0) {
                            } else {
                                long v12_3 = (v3 - v16_0);
                                if (v12_3 <= 0) {
                                    com.yunke.enterprise.service.common.manager.YkCpuInfoManager.sLastProcessCpuTime = v1_1;
                                    com.yunke.enterprise.service.common.manager.YkCpuInfoManager.sLastTimestamp = v5;
                                    if (v3 > 0) {
                                        com.yunke.enterprise.service.common.manager.YkCpuInfoManager.sLastTotalCpuTime = v3;
                                    }
                                    return v9;
                                } else {
                                    v10_3 = ((v10_1 * 100) / v12_3);
                                }
                            }
                        }
                        v9 = ((int) v10_3);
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
            return new java.io.File("/sys/devices/system/cpu/").listFiles(new com.yunke.enterprise.service.common.manager.YkCpuInfoManager$1()).length;
        } catch (int v0_7) {
            String v1_2 = new StringBuilder("getCPUCoreNum error: ");
            v1_2.append(v0_7.getMessage());
            com.elvishew.xlog.XLog$Log.e("YkCpuInfoManager", v1_2.toString());
            return 0;
        }
    }

    public static com.yunke.enterprise.service.common.manager.YkCpuInfoManager$CPUInfo getCPUInfo()
    {
        return new com.yunke.enterprise.service.common.manager.YkCpuInfoManager$CPUInfo$Builder().cpuAbi(com.yunke.enterprise.service.common.AppEnv.getCPUABI()).cpuCoreNum(com.yunke.enterprise.service.common.manager.YkCpuInfoManager.getCPUCoreNum()).maxFrequency(com.yunke.enterprise.service.common.manager.YkCpuInfoManager.getCPUMaxFrequency()).build();
    }

    public static String getCPUInfoStr()
    {
        String v0_1 = new StringBuilder();
        int v1_1 = com.yunke.enterprise.service.common.manager.YkCpuInfoManager.getCPUInfo();
        v0_1.append(v1_1.cpuAbi);
        v0_1.append("|");
        v0_1.append(v1_1.cpuCoreNum);
        v0_1.append("|");
        return org.bouncycastle.asn1.cmc.a.g(v0_1, v1_1.maxFrequency, "|");
    }

    public static int getCPUMaxFrequency()
    {
        int v1 = 0;
        Integer v2_4 = 0;
        try {
            int v3_0 = new java.io.FileReader(com.yunke.enterprise.service.common.AppEnv.getCPUMaxFrequencyPath());
            try {
                Integer v2_3 = new java.io.BufferedReader(v3_0, 128).readLine();
            } catch (Integer v2_0) {
                StringBuilder v5_1 = new StringBuilder("getCPUMaxFrequency error: ");
                v5_1.append(v2_0.getMessage());
                com.elvishew.xlog.XLog$Log.e("YkCpuInfoManager", v5_1.toString());
                com.yunke.enterprise.service.common.IOUtils.closeQuietly(v3_0);
                return 0;
            }
            if (v2_3 != null) {
                v1 = Integer.valueOf(v2_3).intValue();
            }
            com.yunke.enterprise.service.common.IOUtils.closeQuietly(v3_0);
            return v1;
        } catch (int v3_2) {
            v3_0 = 0;
            v2_0 = v3_2;
            v5_1 = new StringBuilder("getCPUMaxFrequency error: ");
            v5_1.append(v2_0.getMessage());
            com.elvishew.xlog.XLog$Log.e("YkCpuInfoManager", v5_1.toString());
            com.yunke.enterprise.service.common.IOUtils.closeQuietly(v3_0);
            return 0;
        } catch (Throwable v0_3) {
            com.yunke.enterprise.service.common.IOUtils.closeQuietly(v2_4);
            throw v0_3;
        } catch (Throwable v0_3) {
            v2_4 = v3_0;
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
        long v0 = "readSingleProcessCpuTime error for pid ";
        int v4_4 = 0;
        try {
            StringBuilder v7_1 = new StringBuilder("/proc/");
            v7_1.append(p8);
            v7_1.append("/stat");
            String v5_0 = new java.io.BufferedReader(new java.io.FileReader(v7_1.toString()), 256);
            try {
                String v1_4 = v5_0.readLine();
            } catch (String v1_3) {
                v4_4 = v5_0;
                long v6_6 = new StringBuilder(v0);
                v6_6.append(p8);
                v6_6.append(": ");
                v6_6.append(v1_3.getMessage());
                com.elvishew.xlog.XLog$Log.e("YkCpuInfoManager", v6_6.toString());
                com.yunke.enterprise.service.common.IOUtils.closeQuietly(v4_4);
                return -1;
            } catch (Throwable v8_1) {
                v4_4 = v5_0;
                com.yunke.enterprise.service.common.IOUtils.closeQuietly(v4_4);
                throw v8_1;
            }
            if (v1_4 == null) {
                com.yunke.enterprise.service.common.IOUtils.closeQuietly(v5_0);
                return -1;
            } else {
                int v4_1 = v1_4.lastIndexOf(41);
                if (v4_1 >= 0) {
                    String v1_6 = v1_4.substring((v4_1 + 2)).split("\\s+");
                    if (v1_6.length >= 13) {
                        long v6_2 = Long.parseLong(v1_6[11]);
                        v0 = Long.parseLong(v1_6[12]);
                        long v6_3 = (v6_2 + v0);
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
        } catch (String v1_3) {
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
                long v3_3 = new StringBuilder();
                v3_3.append("readTotalCpuTime error: ");
                v3_3.append(v0_2.getMessage());
                com.elvishew.xlog.XLog$Log.w("YkCpuInfoManager", v3_3.toString());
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
