package com.yunke.enterprise.service.common.manager;
public class YkCpuInfoManager {
    private static final String TAG = "YkCpuInfoManager";

    public YkCpuInfoManager()
    {
        return;
    }

    public static int collectCpuAndroid7(java.util.List p9)
    {
        int v0 = 0;
        try {
            java.io.BufferedReader v2_0 = new java.io.BufferedReader(new java.io.InputStreamReader(Runtime.getRuntime().exec("top -n 1").getInputStream()), 500);
            int v1 = 0;
            try {
                do {
                    String v3_1 = v2_0.readLine();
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
                v9_1.printStackTrace();
                com.yunke.enterprise.service.common.IOUtils.closeQuietly(v1);
                return v0;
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
            v9_1.printStackTrace();
            com.yunke.enterprise.service.common.IOUtils.closeQuietly(v1);
            return v0;
        } catch (Throwable v9_2) {
        }
    }

    public static int getCPUCoreNum()
    {
        try {
            return new java.io.File("/sys/devices/system/cpu/").listFiles(new com.yunke.enterprise.service.common.manager.YkCpuInfoManager$1()).length;
        } catch (int v0_5) {
            v0_5.printStackTrace();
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
        StringBuilder v1_2 = com.yunke.enterprise.service.common.manager.YkCpuInfoManager.getCPUInfo();
        String v3 = "|";
        v0_1.append(v1_2.cpuAbi).append("|").append(v1_2.cpuCoreNum).append(v3).append(v1_2.maxFrequency).append(v3);
        return v0_1.toString();
    }

    public static int getCPUMaxFrequency()
    {
        int v0_0 = 0;
        Integer v1_0 = 0;
        try {
            int v2_1 = new java.io.FileReader(com.yunke.enterprise.service.common.AppEnv.getCPUMaxFrequencyPath());
            try {
                Integer v1_4 = new java.io.BufferedReader(v2_1, 128).readLine();
            } catch (Integer v1_1) {
                v1_1.printStackTrace();
                com.yunke.enterprise.service.common.IOUtils.closeQuietly(v2_1);
                return v0_0;
            }
            if (v1_4 != null) {
                v0_0 = Integer.valueOf(v1_4).intValue();
            }
            com.yunke.enterprise.service.common.IOUtils.closeQuietly(v2_1);
            return v0_0;
        } catch (int v2_2) {
            v2_1 = 0;
            v1_1 = v2_2;
            v1_1.printStackTrace();
            com.yunke.enterprise.service.common.IOUtils.closeQuietly(v2_1);
            return v0_0;
        } catch (int v0_1) {
            com.yunke.enterprise.service.common.IOUtils.closeQuietly(v1_0);
            throw v0_1;
        } catch (int v0_1) {
            v1_0 = v2_1;
        }
    }
}
