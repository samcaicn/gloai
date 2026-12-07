package com.yunke.util;
 class AdbLog$YunkeLogThread extends java.lang.Thread {

    AdbLog$YunkeLogThread()
    {
        return;
    }

    private void closeBufferWritter(boolean p4, java.io.BufferedWriter p5)
    {
        try {
            if ((p5 == null) || (p4 == null)) {
                if (p5 != null) {
                    p5.close();
                }
            } else {
                try {
                    p5.flush();
                } catch (Exception v4_2) {
                    android.util.Log.e("YunkeLog", "YunkeLog.closeBufferWritter.closeBufferWriteer: flush written text caught exception -> ", v4_2);
                    if (p5 != null) {
                        p5.close();
                    }
                } catch (Exception v4_3) {
                    if (p5 != null) {
                        try {
                            p5.close();
                        } catch (Exception v5_1) {
                            android.util.Log.e("YunkeLog", "YunkeLog.closeBufferWritter.closeBufferWriteer: close file caught exception -> ", v5_1);
                        }
                    }
                    throw v4_3;
                }
            }
        } catch (Exception v4_1) {
            android.util.Log.e("YunkeLog", "YunkeLog.closeBufferWritter.closeBufferWriteer: close file caught exception -> ", v4_1);
        }
        return;
    }

    private Object[] createBufferWriter(String p10)
    {
        int v3_1;
        String v0_1 = new java.io.File(p10);
        long v1 = 0;
        if (!v0_1.exists()) {
            v3_1 = 0;
        } else {
            v3_1 = v0_1.length();
        }
        if (v3_1 < 209715200) {
            v1 = v3_1;
        } else {
            android.util.Log.d("YunkeLog", new StringBuilder().append("YunkeLog.createBufferWriter: current log exceeded the size limit.mCurLogFileIndex=").append(com.yunke.util.AdbLog.access$400()).toString());
            v0_1 = new java.io.File(new StringBuilder().append(com.yunke.util.AdbLog.access$000()).append("/yunke_log/adb_log/").append("yunke_adb_log").append("_").append(com.yunke.util.AdbLog.access$100(1)).append(".log").toString());
        }
        Exception v10_18;
        if (v0_1.exists()) {
            v10_18 = 1;
        } else {
            try {
                v0_1.createNewFile();
                v10_18 = 0;
            } catch (Exception v10_19) {
                android.util.Log.e("YunkeLog", "YunkeLog.createBufferWriter.run: create log file caught exception -> ", v10_19);
                return 0;
            }
            Exception v10_21 = new Object[2];
            v10_21[0] = new java.io.BufferedWriter(new java.io.FileWriter(v0_1, v10_18));
            v10_21[1] = new Long(v1);
            return v10_21;
        }
        try {
            v10_21 = new Object[2];
            v10_21[0] = new java.io.BufferedWriter(new java.io.FileWriter(v0_1, v10_18));
            v10_21[1] = new Long(v1);
            return v10_21;
        } catch (Exception v10_22) {
            android.util.Log.e("YunkeLog", "YunkeLog.createBufferWriter.run: create output buffer caught exception -> ", v10_22);
            return 0;
        }
    }

    public void run()
    {
        Exception v0_12 = new StringBuilder().append(com.yunke.util.AdbLog.access$000()).append("/yunke_log/adb_log/").append("yunke_adb_log").append("_").append(com.yunke.util.AdbLog.access$100(0)).append(".log").toString();
        android.util.Log.v("YunkeLog", new StringBuilder().append("YunkeLog.YunkeLogThread.run: logFilePathName=").append(v0_12).toString());
        Exception v0_13 = this.createBufferWriter(v0_12);
        if ((v0_13 != null) && (v0_13.length == 2)) {
            java.io.BufferedWriter v6_0 = ((java.io.BufferedWriter) v0_13[0]);
            long v10 = ((Long) v0_13[1]).longValue();
            while (com.yunke.util.AdbLog.hasLog()) {
                try {
                    Exception v0_18 = com.yunke.util.AdbLog.popLog();
                } catch (Exception v0_6) {
                    android.util.Log.e("YunkeLog", "YunkeLog.YunkeLogThread.run: write log caught exception -> ", v0_6);
                }
                if ((v0_18 != null) && (v0_18.length() > 0)) {
                    Exception v0_21 = new StringBuilder().append(v0_18).append("\r\n").toString();
                    v6_0.write(v0_21);
                    v10 += ((long) v0_21.length());
                    if (v10 >= 10485760) {
                        this.closeBufferWritter(1, v6_0);
                        com.yunke.util.AdbLog.access$300(1);
                        Exception v0_33 = new StringBuilder().append(com.yunke.util.AdbLog.access$000()).append("/yunke_log/adb_log/").append("yunke_adb_log").append("_").append(com.yunke.util.AdbLog.access$100(0)).append(".log").toString();
                        android.util.Log.d("YunkeLog", new StringBuilder().append("YunkeLog.YunkeLogThread.run: log size exceeded. create new log -> ").append(v0_33).toString());
                        Exception v0_3 = this.createBufferWriter(v0_33);
                        if (v0_3 != null) {
                            if (v0_3.length == 2) {
                                java.io.BufferedWriter v12_7 = ((java.io.BufferedWriter) v0_3[0]);
                                try {
                                    v10 = ((Long) v0_3[1]).longValue();
                                    v6_0 = v12_7;
                                } catch (Exception v0_6) {
                                    v6_0 = v12_7;
                                }
                            } else {
                            }
                        }
                        android.util.Log.e("YunkeLog", "YunkeLog.YunkeLogThread.run: failed to create next buffer writter.");
                        com.yunke.util.AdbLog.access$200();
                        return;
                    }
                }
            }
            this.closeBufferWritter(1, v6_0);
            com.yunke.util.AdbLog.access$200();
            return;
        } else {
            android.util.Log.e("YunkeLog", "YunkeLog.YunkeLogThread.run: failed to create buffer writter.");
            com.yunke.util.AdbLog.access$200();
            return;
        }
    }
}
