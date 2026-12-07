package com.yunke.util;
 class YunkeLogBase$YunkeLogThread extends java.lang.Thread {
    final synthetic com.yunke.util.YunkeLogBase this$0;

    YunkeLogBase$YunkeLogThread(com.yunke.util.YunkeLogBase p1)
    {
        this.this$0 = p1;
        return;
    }

    private void closeBufferWritter(boolean p5, java.io.BufferedWriter p6)
    {
        if ((p6 == null) || (p5 == null)) {
            if (p6 != null) {
                try {
                    p6.close();
                } catch (Exception v5_2) {
                    Exception v6_3 = new StringBuilder();
                    com.yunke.util.YunkeLogLog.e("YunkeLog", v6_3.append("YunkeLog.YunkeLogThread.closeBufferWriteer: close file caught exception -> ").append(this.this$0.getYunkeLogPath()).toString(), v5_2);
                }
            }
        } else {
            try {
                p6.flush();
            } catch (Exception v5_3) {
                com.yunke.util.YunkeLogLog.e("YunkeLog", new StringBuilder().append("YunkeLog.YunkeLogThread.closeBufferWriteer: flush written text caught exception -> ").append(this.this$0.getYunkeLogPath()).toString(), v5_3);
                if (p6 != null) {
                    try {
                        p6.close();
                    } catch (Exception v5_2) {
                        v6_3 = new StringBuilder();
                    }
                }
            } catch (Exception v5_1) {
                if (p6 != null) {
                    try {
                        p6.close();
                    } catch (Exception v6_1) {
                        com.yunke.util.YunkeLogLog.e("YunkeLog", new StringBuilder().append("YunkeLog.YunkeLogThread.closeBufferWriteer: close file caught exception -> ").append(this.this$0.getYunkeLogPath()).toString(), v6_1);
                    }
                }
                throw v5_1;
            }
        }
        return;
    }

    private Object[] createBufferWriter(String p10)
    {
        int v3_2;
        String v0_1 = new java.io.File(p10);
        String v1_3 = 0;
        if (!v0_1.exists()) {
            v3_2 = 0;
        } else {
            v3_2 = v0_1.length();
        }
        if (v3_2 < 314572800) {
            v1_3 = v3_2;
        } else {
            com.yunke.util.YunkeLogLog.d("YunkeLog", new StringBuilder().append("YunkeLog.createBufferWriter: current log exceeded the size limit.mCurLogFileIndex=").append(com.yunke.util.YunkeLogBase.access$600(this.this$0)).append(" ").append(this.this$0.getYunkeLogPath()).toString());
            v0_1 = new java.io.File(new StringBuilder().append(com.yunke.util.YunkeLogBase.access$000()).append(this.this$0.getYunkeLogPath()).append("yunke_log").append("_").append(com.yunke.util.YunkeLogBase.access$100(this.this$0, 1)).append(".log").toString());
        }
        Exception v10_20;
        if (v0_1.exists()) {
            v10_20 = 1;
        } else {
            try {
                v0_1.createNewFile();
                v10_20 = 0;
            } catch (Exception v10_21) {
                com.yunke.util.YunkeLogLog.e("YunkeLog", new StringBuilder().append("YunkeLog.YunkeLogThread.run: create log file caught exception -> ").append(this.this$0.getYunkeLogPath()).toString(), v10_21);
                return 0;
            }
            Exception v10_23 = new Object[2];
            v10_23[0] = new java.io.BufferedWriter(new java.io.FileWriter(v0_1, v10_20));
            v10_23[1] = new Long(v1_3);
            return v10_23;
        }
        try {
            v10_23 = new Object[2];
            v10_23[0] = new java.io.BufferedWriter(new java.io.FileWriter(v0_1, v10_20));
            v10_23[1] = new Long(v1_3);
            return v10_23;
        } catch (Exception v10_24) {
            com.yunke.util.YunkeLogLog.e("YunkeLog", new StringBuilder().append("YunkeLog.YunkeLogThread.run: create output buffer caught exception -> ").append(this.this$0.getYunkeLogPath()).toString(), v10_24);
            return 0;
        }
    }

    public void run()
    {
        com.yunke.util.YunkeLogLog.v("YunkeLog", new StringBuilder().append("YunkeLog.YunkeLogThread.run: ").append(this.this$0.getYunkeLogPath()).toString());
        Exception v0_36 = this.createBufferWriter(new StringBuilder().append(com.yunke.util.YunkeLogBase.access$000()).append(this.this$0.getYunkeLogPath()).append("yunke_log").append("_").append(com.yunke.util.YunkeLogBase.access$100(this.this$0, 0)).append(".log").toString());
        if ((v0_36 != null) && (v0_36.length == 2)) {
            java.io.BufferedWriter v6_0 = ((java.io.BufferedWriter) v0_36[0]);
            long v9 = ((Long) v0_36[1]).longValue();
            while (com.yunke.util.YunkeLogBase.access$300(this.this$0)) {
                try {
                    Exception v0_43 = com.yunke.util.YunkeLogBase.access$400(this.this$0);
                } catch (Exception v0_19) {
                    com.yunke.util.YunkeLogLog.e("YunkeLog", new StringBuilder().append("YunkeLog.YunkeLogThread.run: write log caught exception -> ").append(this.this$0.getYunkeLogPath()).toString(), v0_19);
                }
                if ((v0_43 == null) || (v0_43.length() <= 0)) {
                    com.yunke.util.YunkeLogLog.e("YunkeLog", new StringBuilder().append("YunkeLog.YunkeLogThread.run: no log left ").append(this.this$0.getYunkeLogPath()).toString());
                    com.yunke.util.CommonTools.threadSleep(100);
                } else {
                    Exception v0_52 = new StringBuilder().append(v0_43).append("\r\n").toString();
                    v6_0.write(v0_52);
                    v9 += ((long) v0_52.length());
                    if (v9 >= 10485760) {
                        this.closeBufferWritter(1, v6_0);
                        com.yunke.util.YunkeLogBase.access$500(this.this$0);
                        Exception v0_13 = new StringBuilder().append(com.yunke.util.YunkeLogBase.access$000()).append(this.this$0.getYunkeLogPath()).append("yunke_log").append("_").append(com.yunke.util.YunkeLogBase.access$100(this.this$0, 1)).append(".log").toString();
                        com.yunke.util.YunkeLogLog.d("YunkeLog", new StringBuilder().append("YunkeLog.YunkeLogThread.run: log size exceeded. create new log -> ").append(v0_13).append(" ").append(this.this$0.getYunkeLogPath()).toString());
                        Exception v0_15 = this.createBufferWriter(v0_13);
                        if (v0_15 != null) {
                            if (v0_15.length == 2) {
                                java.io.BufferedWriter v11_14 = ((java.io.BufferedWriter) v0_15[0]);
                                try {
                                    v9 = ((Long) v0_15[1]).longValue();
                                    v6_0 = v11_14;
                                } catch (Exception v0_19) {
                                    v6_0 = v11_14;
                                }
                            } else {
                            }
                        }
                        com.yunke.util.YunkeLogLog.e("YunkeLog", new StringBuilder().append("YunkeLog.YunkeLogThread.run: failed to create next buffer writter. ").append(this.this$0.getYunkeLogPath()).toString());
                        com.yunke.util.YunkeLogBase.access$200(this.this$0);
                        return;
                    }
                }
            }
            this.closeBufferWritter(1, v6_0);
            com.yunke.util.YunkeLogBase.access$200(this.this$0);
            return;
        } else {
            com.yunke.util.YunkeLogLog.e("YunkeLog", "YunkeLog.YunkeLogThread.run: failed to create buffer writter.");
            com.yunke.util.YunkeLogBase.access$200(this.this$0);
            return;
        }
    }
}
