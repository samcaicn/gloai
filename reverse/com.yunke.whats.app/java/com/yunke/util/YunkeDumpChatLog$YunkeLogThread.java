package com.yunke.util;
 class YunkeDumpChatLog$YunkeLogThread extends java.lang.Thread {

    YunkeDumpChatLog$YunkeLogThread()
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
                    android.util.Log.e("YunkeDumpChatLog", "YunkeDumpChatLog.YunkeLogThread.closeBufferWriteer: flush written text caught exception -> ", v4_2);
                    if (p5 != null) {
                        p5.close();
                    }
                } catch (Exception v4_3) {
                    if (p5 != null) {
                        try {
                            p5.close();
                        } catch (Exception v5_1) {
                            android.util.Log.e("YunkeDumpChatLog", "YunkeDumpChatLog.YunkeLogThread.closeBufferWriteer: close file caught exception -> ", v5_1);
                        }
                    }
                    throw v4_3;
                }
            }
        } catch (Exception v4_1) {
            android.util.Log.e("YunkeDumpChatLog", "YunkeDumpChatLog.YunkeLogThread.closeBufferWriteer: close file caught exception -> ", v4_1);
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
            android.util.Log.d("YunkeDumpChatLog", new StringBuilder().append("YunkeDumpChatLog.createBufferWriter: current log exceeded the size limit.mCurLogFileIndex=").append(com.yunke.util.YunkeDumpChatLog.access$400()).toString());
            v0_1 = new java.io.File(new StringBuilder().append(com.yunke.util.YunkeDumpChatLog.access$000()).append(com.yunke.util.YunkeDumpChatLog.getYunkeLogPath()).append("yunke_dump_chat_log").append("_").append(com.yunke.util.YunkeDumpChatLog.access$100(1)).append(".log").toString());
        }
        Exception v10_18;
        if (v0_1.exists()) {
            v10_18 = 1;
        } else {
            try {
                v0_1.createNewFile();
                v10_18 = 0;
            } catch (Exception v10_19) {
                android.util.Log.e("YunkeDumpChatLog", "YunkeDumpChatLog.YunkeLogThread.run: create log file caught exception -> ", v10_19);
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
            android.util.Log.e("YunkeDumpChatLog", "YunkeDumpChatLog.YunkeLogThread.run: create output buffer caught exception -> ", v10_22);
            return 0;
        }
    }

    public void run()
    {
        android.util.Log.v("YunkeDumpChatLog", "YunkeDumpChatLog.YunkeLogThread.run:");
        Exception v1_14 = this.createBufferWriter(new StringBuilder().append(com.yunke.util.YunkeDumpChatLog.access$000()).append(com.yunke.util.YunkeDumpChatLog.getYunkeLogPath()).append("yunke_dump_chat_log").append("_").append(com.yunke.util.YunkeDumpChatLog.access$100(0)).append(".log").toString());
        if ((v1_14 != null) && (v1_14.length == 2)) {
            java.io.BufferedWriter v6_0 = ((java.io.BufferedWriter) v1_14[0]);
            long v9 = ((Long) v1_14[1]).longValue();
            while (com.yunke.util.YunkeDumpChatLog.hasLog()) {
                try {
                    Exception v1_19 = com.yunke.util.YunkeDumpChatLog.popLog();
                } catch (Exception v1_4) {
                    android.util.Log.e("YunkeDumpChatLog", "YunkeDumpChatLog.YunkeLogThread.run: write log caught exception -> ", v1_4);
                }
                if ((v1_19 == null) || (v1_19.length() <= 0)) {
                    com.yunke.util.CommonTools.threadSleep(5000);
                } else {
                    Exception v1_22 = new StringBuilder().append(v1_19).append("\r\n").toString();
                    v6_0.write(v1_22);
                    v9 += ((long) v1_22.length());
                    if (v9 >= 10485760) {
                        this.closeBufferWritter(1, v6_0);
                        com.yunke.util.YunkeDumpChatLog.access$300(1);
                        Exception v1_34 = new StringBuilder().append(com.yunke.util.YunkeDumpChatLog.access$000()).append(com.yunke.util.YunkeDumpChatLog.getYunkeLogPath()).append("yunke_dump_chat_log").append("_").append(com.yunke.util.YunkeDumpChatLog.access$100(0)).append(".log").toString();
                        android.util.Log.d("YunkeDumpChatLog", new StringBuilder().append("YunkeDumpChatLog.YunkeLogThread.run: log size exceeded. create new log -> ").append(v1_34).toString());
                        Exception v1_1 = this.createBufferWriter(v1_34);
                        if (v1_1 != null) {
                            if (v1_1.length == 2) {
                                java.io.BufferedWriter v11_5 = ((java.io.BufferedWriter) v1_1[0]);
                                try {
                                    v9 = ((Long) v1_1[1]).longValue();
                                    v6_0 = v11_5;
                                } catch (Exception v1_4) {
                                    v6_0 = v11_5;
                                }
                            } else {
                            }
                        }
                        android.util.Log.e("YunkeDumpChatLog", "YunkeDumpChatLog.YunkeLogThread.run: failed to create next buffer writter.");
                        com.yunke.util.YunkeDumpChatLog.access$200();
                        return;
                    }
                }
            }
            this.closeBufferWritter(1, v6_0);
            com.yunke.util.YunkeDumpChatLog.access$200();
            return;
        } else {
            android.util.Log.e("YunkeDumpChatLog", "YunkeDumpChatLog.YunkeLogThread.run: failed to create buffer writter.");
            com.yunke.util.YunkeDumpChatLog.access$200();
            return;
        }
    }
}
