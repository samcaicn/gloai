package com.yunke.util;
public class YunkeLog {
    private static final String LOG_TAG_LOCATION = "Location";
    private static final String LOG_TAG_MYDB_CALL = "MyDBCall";
    private static final String LOG_TAG_REUPLOAD = "Reupload";
    private static final String LOG_TAG_WEIXIN = "Weixin";
    private static com.yunke.util.YunkeLocationLog mYunkeLocationLog = None;
    private static String mYunkeLogHead = "yunke_log_encrypt/";
    private static Object mYunkeLogHeadLock;
    private static com.yunke.util.YunkeMyDBCallLog mYunkeMyDBCallLog;
    private static com.yunke.util.YunkeReuploadLog mYunkeReuploadLog;
    private static com.yunke.util.YunkeWeixinLog mYunkeWeixinLog;

    static YunkeLog()
    {
        com.yunke.util.YunkeLog.mYunkeLogHeadLock = new Object();
        return;
    }

    public YunkeLog()
    {
        return;
    }

    public static void d(String p1, String p2)
    {
        if (android.text.TextUtils.isEmpty(p1)) {
            p1 = "";
        }
        if (!p1.equalsIgnoreCase("MyDBCall")) {
            if (!p1.equalsIgnoreCase("Reupload")) {
                if (!p1.equalsIgnoreCase("Location")) {
                    if (!p1.equalsIgnoreCase("YunkeLogTest")) {
                        if (com.yunke.util.YunkeLog.mYunkeWeixinLog == null) {
                            com.yunke.util.YunkeLog.mYunkeWeixinLog = new com.yunke.util.YunkeWeixinLog();
                        }
                        com.yunke.util.YunkeLog.mYunkeWeixinLog.d(p1, p2);
                    } else {
                        com.yunke.util.YunkeLogTest.doTest(p2);
                    }
                } else {
                    if (com.yunke.util.YunkeLog.mYunkeLocationLog == null) {
                        com.yunke.util.YunkeLog.mYunkeLocationLog = new com.yunke.util.YunkeLocationLog();
                    }
                    com.yunke.util.YunkeLog.mYunkeLocationLog.d(p1, p2);
                }
            } else {
                if (com.yunke.util.YunkeLog.mYunkeReuploadLog == null) {
                    com.yunke.util.YunkeLog.mYunkeReuploadLog = new com.yunke.util.YunkeReuploadLog();
                }
                com.yunke.util.YunkeLog.mYunkeReuploadLog.d(p1, p2);
            }
        } else {
            if (com.yunke.util.YunkeLog.mYunkeMyDBCallLog == null) {
                com.yunke.util.YunkeLog.mYunkeMyDBCallLog = new com.yunke.util.YunkeMyDBCallLog();
            }
            com.yunke.util.YunkeLog.mYunkeMyDBCallLog.d(p1, p2);
        }
        return;
    }

    public static void e(String p1, String p2)
    {
        if (android.text.TextUtils.isEmpty(p1)) {
            p1 = "";
        }
        if (!p1.equalsIgnoreCase("MyDBCall")) {
            if (!p1.equalsIgnoreCase("Reupload")) {
                if (!p1.equalsIgnoreCase("Location")) {
                    if (!p1.equalsIgnoreCase("YunkeLogTest")) {
                        if (com.yunke.util.YunkeLog.mYunkeWeixinLog == null) {
                            com.yunke.util.YunkeLog.mYunkeWeixinLog = new com.yunke.util.YunkeWeixinLog();
                        }
                        com.yunke.util.YunkeLog.mYunkeWeixinLog.e(p1, p2);
                    } else {
                        com.yunke.util.YunkeLogTest.doTest(p2);
                    }
                } else {
                    if (com.yunke.util.YunkeLog.mYunkeLocationLog == null) {
                        com.yunke.util.YunkeLog.mYunkeLocationLog = new com.yunke.util.YunkeLocationLog();
                    }
                    com.yunke.util.YunkeLog.mYunkeLocationLog.e(p1, p2);
                }
            } else {
                if (com.yunke.util.YunkeLog.mYunkeReuploadLog == null) {
                    com.yunke.util.YunkeLog.mYunkeReuploadLog = new com.yunke.util.YunkeReuploadLog();
                }
                com.yunke.util.YunkeLog.mYunkeReuploadLog.e(p1, p2);
            }
        } else {
            if (com.yunke.util.YunkeLog.mYunkeMyDBCallLog == null) {
                com.yunke.util.YunkeLog.mYunkeMyDBCallLog = new com.yunke.util.YunkeMyDBCallLog();
            }
            com.yunke.util.YunkeLog.mYunkeMyDBCallLog.e(p1, p2);
        }
        return;
    }

    public static void e(String p1, String p2, Exception p3)
    {
        if (android.text.TextUtils.isEmpty(p1)) {
            p1 = "";
        }
        if (!p1.equalsIgnoreCase("MyDBCall")) {
            if (!p1.equalsIgnoreCase("Reupload")) {
                if (!p1.equalsIgnoreCase("Location")) {
                    if (!p1.equalsIgnoreCase("YunkeLogTest")) {
                        if (com.yunke.util.YunkeLog.mYunkeWeixinLog == null) {
                            com.yunke.util.YunkeLog.mYunkeWeixinLog = new com.yunke.util.YunkeWeixinLog();
                        }
                        com.yunke.util.YunkeLog.mYunkeWeixinLog.e(p1, p2, p3);
                    } else {
                        com.yunke.util.YunkeLogTest.doTest(p2);
                    }
                } else {
                    if (com.yunke.util.YunkeLog.mYunkeLocationLog == null) {
                        com.yunke.util.YunkeLog.mYunkeLocationLog = new com.yunke.util.YunkeLocationLog();
                    }
                    com.yunke.util.YunkeLog.mYunkeLocationLog.e(p1, p2, p3);
                }
            } else {
                if (com.yunke.util.YunkeLog.mYunkeReuploadLog == null) {
                    com.yunke.util.YunkeLog.mYunkeReuploadLog = new com.yunke.util.YunkeReuploadLog();
                }
                com.yunke.util.YunkeLog.mYunkeReuploadLog.e(p1, p2, p3);
            }
        } else {
            if (com.yunke.util.YunkeLog.mYunkeMyDBCallLog == null) {
                com.yunke.util.YunkeLog.mYunkeMyDBCallLog = new com.yunke.util.YunkeMyDBCallLog();
            }
            com.yunke.util.YunkeLog.mYunkeMyDBCallLog.e(p1, p2, p3);
        }
        return;
    }

    public static String getYunkeLogPath(String p1)
    {
        if (android.text.TextUtils.isEmpty(p1)) {
            p1 = "";
        }
        if (!p1.equalsIgnoreCase("MyDBCall")) {
            if (!p1.equalsIgnoreCase("Reupload")) {
                if (!p1.equalsIgnoreCase("Location")) {
                    if (com.yunke.util.YunkeLog.mYunkeWeixinLog == null) {
                        com.yunke.util.YunkeLog.mYunkeWeixinLog = new com.yunke.util.YunkeWeixinLog();
                    }
                    return com.yunke.util.YunkeLog.mYunkeWeixinLog.getYunkeLogPath();
                } else {
                    if (com.yunke.util.YunkeLog.mYunkeLocationLog == null) {
                        com.yunke.util.YunkeLog.mYunkeLocationLog = new com.yunke.util.YunkeLocationLog();
                    }
                    return com.yunke.util.YunkeLog.mYunkeLocationLog.getYunkeLogPath();
                }
            } else {
                if (com.yunke.util.YunkeLog.mYunkeReuploadLog == null) {
                    com.yunke.util.YunkeLog.mYunkeReuploadLog = new com.yunke.util.YunkeReuploadLog();
                }
                return com.yunke.util.YunkeLog.mYunkeReuploadLog.getYunkeLogPath();
            }
        } else {
            if (com.yunke.util.YunkeLog.mYunkeMyDBCallLog == null) {
                com.yunke.util.YunkeLog.mYunkeMyDBCallLog = new com.yunke.util.YunkeMyDBCallLog();
            }
            return com.yunke.util.YunkeLog.mYunkeMyDBCallLog.getYunkeLogPath();
        }
    }

    public static String getmYunkeLogHead()
    {
        try {
            return com.yunke.util.YunkeLog.mYunkeLogHead;
        } catch (Throwable v1_1) {
            throw v1_1;
        }
    }

    public static void i(String p1, String p2)
    {
        if (android.text.TextUtils.isEmpty(p1)) {
            p1 = "";
        }
        if (!p1.equalsIgnoreCase("MyDBCall")) {
            if (!p1.equalsIgnoreCase("Reupload")) {
                if (!p1.equalsIgnoreCase("Location")) {
                    if (!p1.equalsIgnoreCase("YunkeLogTest")) {
                        if (com.yunke.util.YunkeLog.mYunkeWeixinLog == null) {
                            com.yunke.util.YunkeLog.mYunkeWeixinLog = new com.yunke.util.YunkeWeixinLog();
                        }
                        com.yunke.util.YunkeLog.mYunkeWeixinLog.i(p1, p2);
                    } else {
                        com.yunke.util.YunkeLogTest.doTest(p2);
                    }
                } else {
                    if (com.yunke.util.YunkeLog.mYunkeLocationLog == null) {
                        com.yunke.util.YunkeLog.mYunkeLocationLog = new com.yunke.util.YunkeLocationLog();
                    }
                    com.yunke.util.YunkeLog.mYunkeLocationLog.i(p1, p2);
                }
            } else {
                if (com.yunke.util.YunkeLog.mYunkeReuploadLog == null) {
                    com.yunke.util.YunkeLog.mYunkeReuploadLog = new com.yunke.util.YunkeReuploadLog();
                }
                com.yunke.util.YunkeLog.mYunkeReuploadLog.i(p1, p2);
            }
        } else {
            if (com.yunke.util.YunkeLog.mYunkeMyDBCallLog == null) {
                com.yunke.util.YunkeLog.mYunkeMyDBCallLog = new com.yunke.util.YunkeMyDBCallLog();
            }
            com.yunke.util.YunkeLog.mYunkeMyDBCallLog.i(p1, p2);
        }
        return;
    }

    public static void setmYunkeLogHead(String p3)
    {
        try {
            if (!p3.startsWith("/")) {
                p3 = new StringBuilder().append("/").append(p3).toString();
            }
        } catch (String v3_4) {
            throw v3_4;
        }
        if (!p3.endsWith("/")) {
            p3 = new StringBuilder().append(p3).append("/").toString();
        }
        com.yunke.util.YunkeLog.mYunkeLogHead = p3;
        return;
    }

    public static void v(String p1, String p2)
    {
        if (android.text.TextUtils.isEmpty(p1)) {
            p1 = "";
        }
        if (!p1.equalsIgnoreCase("MyDBCall")) {
            if (!p1.equalsIgnoreCase("Reupload")) {
                if (!p1.equalsIgnoreCase("Location")) {
                    if (!p1.equalsIgnoreCase("YunkeLogTest")) {
                        if (com.yunke.util.YunkeLog.mYunkeWeixinLog == null) {
                            com.yunke.util.YunkeLog.mYunkeWeixinLog = new com.yunke.util.YunkeWeixinLog();
                        }
                        com.yunke.util.YunkeLog.mYunkeWeixinLog.v(p1, p2);
                    } else {
                        com.yunke.util.YunkeLogTest.doTest(p2);
                    }
                } else {
                    if (com.yunke.util.YunkeLog.mYunkeLocationLog == null) {
                        com.yunke.util.YunkeLog.mYunkeLocationLog = new com.yunke.util.YunkeLocationLog();
                    }
                    com.yunke.util.YunkeLog.mYunkeLocationLog.v(p1, p2);
                }
            } else {
                if (com.yunke.util.YunkeLog.mYunkeReuploadLog == null) {
                    com.yunke.util.YunkeLog.mYunkeReuploadLog = new com.yunke.util.YunkeReuploadLog();
                }
                com.yunke.util.YunkeLog.mYunkeReuploadLog.v(p1, p2);
            }
        } else {
            if (com.yunke.util.YunkeLog.mYunkeMyDBCallLog == null) {
                com.yunke.util.YunkeLog.mYunkeMyDBCallLog = new com.yunke.util.YunkeMyDBCallLog();
            }
            com.yunke.util.YunkeLog.mYunkeMyDBCallLog.v(p1, p2);
        }
        return;
    }

    public static void w(String p1, String p2)
    {
        if (android.text.TextUtils.isEmpty(p1)) {
            p1 = "";
        }
        if (!p1.equalsIgnoreCase("MyDBCall")) {
            if (!p1.equalsIgnoreCase("Reupload")) {
                if (!p1.equalsIgnoreCase("Location")) {
                    if (!p1.equalsIgnoreCase("YunkeLogTest")) {
                        if (com.yunke.util.YunkeLog.mYunkeWeixinLog == null) {
                            com.yunke.util.YunkeLog.mYunkeWeixinLog = new com.yunke.util.YunkeWeixinLog();
                        }
                        com.yunke.util.YunkeLog.mYunkeWeixinLog.w(p1, p2);
                    } else {
                        com.yunke.util.YunkeLogTest.doTest(p2);
                    }
                } else {
                    if (com.yunke.util.YunkeLog.mYunkeLocationLog == null) {
                        com.yunke.util.YunkeLog.mYunkeLocationLog = new com.yunke.util.YunkeLocationLog();
                    }
                    com.yunke.util.YunkeLog.mYunkeLocationLog.w(p1, p2);
                }
            } else {
                if (com.yunke.util.YunkeLog.mYunkeReuploadLog == null) {
                    com.yunke.util.YunkeLog.mYunkeReuploadLog = new com.yunke.util.YunkeReuploadLog();
                }
                com.yunke.util.YunkeLog.mYunkeReuploadLog.w(p1, p2);
            }
        } else {
            if (com.yunke.util.YunkeLog.mYunkeMyDBCallLog == null) {
                com.yunke.util.YunkeLog.mYunkeMyDBCallLog = new com.yunke.util.YunkeMyDBCallLog();
            }
            com.yunke.util.YunkeLog.mYunkeMyDBCallLog.w(p1, p2);
        }
        return;
    }

    public static void wtf(String p1, String p2)
    {
        if (android.text.TextUtils.isEmpty(p1)) {
            p1 = "";
        }
        if (!p1.equalsIgnoreCase("MyDBCall")) {
            if (!p1.equalsIgnoreCase("Reupload")) {
                if (!p1.equalsIgnoreCase("Location")) {
                    if (!p1.equalsIgnoreCase("YunkeLogTest")) {
                        if (com.yunke.util.YunkeLog.mYunkeWeixinLog == null) {
                            com.yunke.util.YunkeLog.mYunkeWeixinLog = new com.yunke.util.YunkeWeixinLog();
                        }
                        com.yunke.util.YunkeLog.mYunkeWeixinLog.wtf(p1, p2);
                    } else {
                        com.yunke.util.YunkeLogTest.doTest(p2);
                    }
                } else {
                    if (com.yunke.util.YunkeLog.mYunkeLocationLog == null) {
                        com.yunke.util.YunkeLog.mYunkeLocationLog = new com.yunke.util.YunkeLocationLog();
                    }
                    com.yunke.util.YunkeLog.mYunkeLocationLog.wtf(p1, p2);
                }
            } else {
                if (com.yunke.util.YunkeLog.mYunkeReuploadLog == null) {
                    com.yunke.util.YunkeLog.mYunkeReuploadLog = new com.yunke.util.YunkeReuploadLog();
                }
                com.yunke.util.YunkeLog.mYunkeReuploadLog.wtf(p1, p2);
            }
        } else {
            if (com.yunke.util.YunkeLog.mYunkeMyDBCallLog == null) {
                com.yunke.util.YunkeLog.mYunkeMyDBCallLog = new com.yunke.util.YunkeMyDBCallLog();
            }
            com.yunke.util.YunkeLog.mYunkeMyDBCallLog.wtf(p1, p2);
        }
        return;
    }
}
