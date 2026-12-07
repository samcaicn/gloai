package com.yunke.util;
 class YunkeLogLog$YunkeLogThread extends java.lang.Thread {

    YunkeLogLog$YunkeLogThread()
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
                    android.util.Log.e("YunkeLog", "YunkeLog.YunkeLogThread.closeBufferWriteer: flush written text caught exception -> ", v4_2);
                    if (p5 != null) {
                        p5.close();
                    }
                } catch (Exception v4_3) {
                    if (p5 != null) {
                        try {
                            p5.close();
                        } catch (Exception v5_1) {
                            android.util.Log.e("YunkeLog", "YunkeLog.YunkeLogThread.closeBufferWriteer: close file caught exception -> ", v5_1);
                        }
                    }
                    throw v4_3;
                }
            }
        } catch (Exception v4_1) {
            android.util.Log.e("YunkeLog", "YunkeLog.YunkeLogThread.closeBufferWriteer: close file caught exception -> ", v4_1);
        }
        return;
    }

    private Object[] createBufferWriter(String p10)
    {
        int v3_3;
        String v0_1 = new java.io.File(p10);
        boolean v1 = 0;
        if (!v0_1.exists()) {
            v3_3 = 0;
        } else {
            v3_3 = v0_1.length();
        }
        if (v3_3 < 314572800) {
            v1 = v3_3;
        } else {
            android.util.Log.d("YunkeLog", new StringBuilder().append("YunkeLog.createBufferWriter: current log exceeded the size limit.mCurLogFileIndex=").append(com.yunke.util.YunkeLogLog.access$600()).toString());
            Exception v10_7 = com.yunke.util.YunkeLogLog.access$000();
            if (!v10_7.endsWith("/")) {
                v10_7 = new StringBuilder().append(v10_7).append("/").toString();
            }
            v0_1 = new java.io.File(new StringBuilder().append(v10_7).append(com.yunke.util.YunkeLogLog.getYunkeLogPath()).append("yunke_log").append("_").append(com.yunke.util.YunkeLogLog.access$100(1)).append(".log").toString());
        }
        Exception v10_19;
        if (v0_1.exists()) {
            v10_19 = 1;
        } else {
            try {
                v0_1.createNewFile();
                v10_19 = 0;
            } catch (Exception v10_20) {
                android.util.Log.e("YunkeLog", "YunkeLog.YunkeLogThread.run: create log file caught exception -> ", v10_20);
                return 0;
            }
            Exception v10_22 = new Object[2];
            v10_22[0] = new java.io.BufferedWriter(new java.io.FileWriter(v0_1, v10_19));
            v10_22[1] = new Long(v1);
            return v10_22;
        }
        try {
            v10_22 = new Object[2];
            v10_22[0] = new java.io.BufferedWriter(new java.io.FileWriter(v0_1, v10_19));
            v10_22[1] = new Long(v1);
            return v10_22;
        } catch (Exception v10_23) {
            android.util.Log.e("YunkeLog", "YunkeLog.YunkeLogThread.run: create output buffer caught exception -> ", v10_23);
            return 0;
        }
    }

    public void run()
    {
        android.util.Log.v("YunkeLog", "YunkeLog.YunkeLogThread.run:");
        Exception v1_16 = com.yunke.util.YunkeLogLog.access$000();
        if (!v1_16.endsWith("/")) {
            v1_16 = new StringBuilder().append(v1_16).append("/").toString();
        }
        Exception v1_24 = this.createBufferWriter(new StringBuilder().append(v1_16).append(com.yunke.util.YunkeLogLog.getYunkeLogPath()).append("yunke_log").append("_").append(com.yunke.util.YunkeLogLog.access$100(0)).append(".log").toString());
        if ((v1_24 != null) && (v1_24.length == 2)) {
            java.io.BufferedWriter v7_0 = ((java.io.BufferedWriter) v1_24[0]);
            long v10 = ((Long) v1_24[1]).longValue();
            while (com.yunke.util.YunkeLogLog.access$300()) {
                try {
                    Exception v1_28 = com.yunke.util.YunkeLogLog.access$400();
                } catch (Exception v1_13) {
                    android.util.Log.e("YunkeLog", "YunkeLog.YunkeLogThread.run: write log caught exception -> ", v1_13);
                }
                if ((v1_28 == null) || (v1_28.length() <= 0)) {
                    com.yunke.util.CommonTools.threadSleep(100);
                } else {
                    Exception v1_31 = new StringBuilder().append(v1_28).append("\r\n").toString();
                    v7_0.write(v1_31);
                    v10 += ((long) v1_31.length());
                    if (v10 >= 10485760) {
                        this.closeBufferWritter(1, v7_0);
                        com.yunke.util.YunkeLogLog.access$500(1);
                        Exception v1_34 = com.yunke.util.YunkeLogLog.access$000();
                        if (!v1_34.endsWith("/")) {
                            v1_34 = new StringBuilder().append(v1_34).append("/").toString();
                        }
                        Exception v1_7 = new StringBuilder().append(v1_34).append(com.yunke.util.YunkeLogLog.getYunkeLogPath()).append("yunke_log").append("_").append(com.yunke.util.YunkeLogLog.access$100(0)).append(".log").toString();
                        android.util.Log.d("YunkeLog", new StringBuilder().append("YunkeLog.YunkeLogThread.run: log size exceeded. create new log -> ").append(v1_7).toString());
                        Exception v1_9 = this.createBufferWriter(v1_7);
                        if (v1_9 != null) {
                            if (v1_9.length == 2) {
                                java.io.BufferedWriter v12_11 = ((java.io.BufferedWriter) v1_9[0]);
                                try {
                                    v10 = ((Long) v1_9[1]).longValue();
                                    v7_0 = v12_11;
                                } catch (Exception v1_13) {
                                    v7_0 = v12_11;
                                }
                            } else {
                            }
                        }
                        android.util.Log.e("YunkeLog", "YunkeLog.YunkeLogThread.run: failed to create next buffer writter.");
                        com.yunke.util.YunkeLogLog.access$200();
                        return;
                    }
                }
            }
            this.closeBufferWritter(1, v7_0);
            com.yunke.util.YunkeLogLog.access$200();
            return;
        } else {
            android.util.Log.e("YunkeLog", "YunkeLog.YunkeLogThread.run: failed to create buffer writter.");
            com.yunke.util.YunkeLogLog.access$200();
            return;
        }
    }
}
