package com.yunke.whats4b;
public class UploadLogService extends android.app.Service {
    private final android.os.Handler mHandler;
    private Runnable runnable;

    public UploadLogService()
    {
        this.runnable = 0;
        this.mHandler = new com.yunke.whats4b.UploadLogService$1(this);
        return;
    }

    private void removeRunnable()
    {
        try {
            Exception v0_0 = this.runnable;
        } catch (Exception v0_1) {
            com.yunke.util.YunkeLog.e("ADB_LOG", new StringBuilder().append("removeRunnable caught > ").append(v0_1.toString()).toString(), v0_1);
            return;
        }
        if (v0_0 == null) {
            return;
        } else {
            this.mHandler.removeCallbacks(v0_0);
            return;
        }
    }

    private void sendEndBroadcast()
    {
        android.content.Intent v0_1 = new android.content.Intent("com.yunke.adb.log.end");
        if (android.os.Build$VERSION.SDK_INT >= 26) {
            v0_1.setPackage("com.yunke.enterprisep");
        }
        this.sendBroadcastAsUser(v0_1, android.os.Process.myUserHandle());
        return;
    }

    public void execRootCmd1()
    {
        StringBuilder v3_9 = 0;
        try {
            int v4_0 = Runtime.getRuntime().exec("su");
            try {
                String v5_5 = new java.io.DataOutputStream(v4_0.getOutputStream());
                try {
                    int v6_0 = new java.io.DataInputStream(v4_0.getInputStream());
                    try {
                        v5_5.writeBytes(new StringBuilder().append("logcat -d").append("\n").toString());
                        v5_5.flush();
                        v5_5.writeBytes("exit\n");
                        v5_5.flush();
                    } catch (Exception v2_1) {
                        v3_9 = v5_5;
                        try {
                            com.yunke.util.YunkeLog.e("ADB_LOG", new StringBuilder().append("UploadLogService execRootCmd1 caught exception -> ").append(v2_1.toString()).toString(), v2_1);
                        } catch (Exception v2_3) {
                            if (v3_9 != null) {
                                try {
                                    v3_9.close();
                                } catch (StringBuilder v3_19) {
                                    com.yunke.util.YunkeLog.e("ADB_LOG", new StringBuilder().append("UploadLogService execRootCmd1 caught exception -> ").append(v3_19.toString()).toString(), v3_19);
                                }
                            }
                            if (v6_0 != 0) {
                                try {
                                    v6_0.close();
                                } catch (StringBuilder v3_0) {
                                    com.yunke.util.YunkeLog.e("ADB_LOG", new StringBuilder().append("UploadLogService execRootCmd1 caught exception -> ").append(v3_0.toString()).toString(), v3_0);
                                }
                            }
                            v4_0.destroy();
                            throw v2_3;
                        }
                        if (v3_9 != null) {
                            try {
                                v3_9.close();
                            } catch (Exception v2_0) {
                                com.yunke.util.YunkeLog.e("ADB_LOG", new StringBuilder().append("UploadLogService execRootCmd1 caught exception -> ").append(v2_0.toString()).toString(), v2_0);
                            }
                        }
                        if (v6_0 == 0) {
                            v4_0.destroy();
                            return;
                        } else {
                            try {
                                v6_0.close();
                            } catch (Exception v2_2) {
                                StringBuilder v3_7 = new StringBuilder();
                                com.yunke.util.YunkeLog.e("ADB_LOG", v3_7.append("UploadLogService execRootCmd1 caught exception -> ").append(v2_2.toString()).toString(), v2_2);
                            }
                            v4_0.destroy();
                            return;
                        }
                    } catch (Exception v2_3) {
                        v3_9 = v5_5;
                    }
                    while(true) {
                        Exception v2_9 = v6_0.readLine();
                        if (v2_9 == null) {
                            break;
                        }
                        com.yunke.util.AdbLog.v("ADB_LOG", v2_9);
                    }
                    v4_0.waitFor();
                    try {
                        v5_5.close();
                        try {
                            v6_0.close();
                        } catch (Exception v2_2) {
                            v3_7 = new StringBuilder();
                        }
                        v4_0.destroy();
                        return;
                    } catch (Exception v2_10) {
                        com.yunke.util.YunkeLog.e("ADB_LOG", new StringBuilder().append("UploadLogService execRootCmd1 caught exception -> ").append(v2_10.toString()).toString(), v2_10);
                    }
                } catch (Exception v2_1) {
                    v6_0 = 0;
                } catch (Exception v2_3) {
                    v6_0 = 0;
                }
            } catch (Exception v2_1) {
                v6_0 = 0;
            } catch (Exception v2_3) {
                v6_0 = 0;
            }
        } catch (Exception v2_1) {
            v4_0 = 0;
            v6_0 = 0;
        } catch (Exception v2_3) {
            v4_0 = 0;
            v6_0 = 0;
        }
    }

    public android.os.IBinder onBind(android.content.Intent p1)
    {
        return 0;
    }

    public void onCreate()
    {
        super.onCreate();
        com.yunke.util.YunkeLog.v("ADB_LOG", "adb log start");
        if (this.runnable == null) {
            this.runnable = new com.yunke.whats4b.UploadLogService$2(this);
        }
        this.mHandler.sendEmptyMessageDelayed(1, 180000);
        this.mHandler.post(this.runnable);
        return;
    }

    public void onDestroy()
    {
        super.onDestroy();
        com.yunke.util.YunkeLog.v("ADB_LOG", "adb log end");
        this.removeRunnable();
        this.sendEndBroadcast();
        this.stopSelf();
        return;
    }

    public void onStart(android.content.Intent p1, int p2)
    {
        super.onStart(p1, p2);
        return;
    }
}
