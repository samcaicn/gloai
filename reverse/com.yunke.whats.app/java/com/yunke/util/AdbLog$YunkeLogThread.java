package com.yunke.util;
 class AdbLog$YunkeLogThread extends java.lang.Thread {

    AdbLog$YunkeLogThread()
    {
        return;
    }

    private void closeBufferWritter(boolean p1, java.io.BufferedWriter p2)
    {
        try {
            if ((p2 == null) || (p1 == null)) {
                if (p2 != null) {
                    p2.close();
                }
            } else {
                try {
                    p2.flush();
                } catch (Exception) {
                    if (p2 != null) {
                    }
                } catch (Throwable v1_1) {
                    try {
                        if (p2 != null) {
                            p2.close();
                        }
                    } catch (Exception) {
                    }
                    throw v1_1;
                }
            }
        } catch (Exception) {
        }
        return;
    }

    private Object[] createBufferWriter(String p9)
    {
        int v3_1;
        Long v0_1 = new java.io.File(p9);
        long v1 = 0;
        if (!v0_1.exists()) {
            v3_1 = 0;
        } else {
            v3_1 = v0_1.length();
        }
        if (v3_1 < 209715200) {
            v1 = v3_1;
        } else {
            v0_1 = new java.io.File(new StringBuilder().append(com.yunke.util.AdbLog.access$000()).append("/yunke_log/adb_log/").append("yunke_adb_log").append("_").append(com.yunke.util.AdbLog.access$100(1)).append(".log").toString());
        }
        Object[] v9_13;
        if (v0_1.exists()) {
            v9_13 = 1;
        } else {
            try {
                v0_1.createNewFile();
                v9_13 = 0;
            } catch (Exception) {
                return 0;
            }
            Object[] v9_15 = new Object[2];
            v9_15[0] = new java.io.BufferedWriter(new java.io.FileWriter(v0_1, v9_13));
            v9_15[1] = new Long(v1);
            return v9_15;
        }
        try {
            v9_15 = new Object[2];
            v9_15[0] = new java.io.BufferedWriter(new java.io.FileWriter(v0_1, v9_13));
            v9_15[1] = new Long(v1);
            return v9_15;
        } catch (Exception) {
            return 0;
        }
    }

    public void run()
    {
        Long v0_7 = this.createBufferWriter(new StringBuilder().append(com.yunke.util.AdbLog.access$000()).append("/yunke_log/adb_log/").append("yunke_adb_log").append("_").append(com.yunke.util.AdbLog.access$100(0)).append(".log").toString());
        if ((v0_7 != null) && (v0_7.length == 2)) {
            java.io.BufferedWriter v6_0 = ((java.io.BufferedWriter) v0_7[0]);
            long v9 = ((Long) v0_7[1]).longValue();
            while (com.yunke.util.AdbLog.hasLog()) {
                Long v0_11 = com.yunke.util.AdbLog.popLog();
                if ((v0_11 != null) && (v0_11.length() > 0)) {
                    Long v0_15 = new StringBuilder().append(v0_11).append("\r\n").toString();
                    v6_0.write(v0_15);
                    v9 += ((long) v0_15.length());
                    if (v9 >= 10485760) {
                        this.closeBufferWritter(1, v6_0);
                        com.yunke.util.AdbLog.access$300(1);
                        Long v0_28 = this.createBufferWriter(new StringBuilder().append(com.yunke.util.AdbLog.access$000()).append("/yunke_log/adb_log/").append("yunke_adb_log").append("_").append(com.yunke.util.AdbLog.access$100(0)).append(".log").toString());
                        if (v0_28 != null) {
                            if (v0_28.length == 2) {
                                java.io.BufferedWriter v11_10 = ((java.io.BufferedWriter) v0_28[0]);
                                try {
                                    v9 = ((Long) v0_28[1]).longValue();
                                } catch (Exception) {
                                }
                                v6_0 = v11_10;
                            } else {
                            }
                        }
                        com.yunke.util.AdbLog.access$200();
                        return;
                    }
                }
            }
            this.closeBufferWritter(1, v6_0);
            com.yunke.util.AdbLog.access$200();
            return;
        } else {
            com.yunke.util.AdbLog.access$200();
            return;
        }
    }
}
