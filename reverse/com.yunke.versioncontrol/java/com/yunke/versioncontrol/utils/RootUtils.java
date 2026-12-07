package com.yunke.versioncontrol.utils;
public class RootUtils {
    private static String TAG = "RootUtils";
    private static com.yunke.versioncontrol.utils.RootUtils$RootMethod currentRootMethod;
    private static boolean hasInitialized;

    static RootUtils()
    {
        com.yunke.versioncontrol.utils.RootUtils.currentRootMethod = com.yunke.versioncontrol.utils.RootUtils$RootMethod.NONE;
        com.yunke.versioncontrol.utils.RootUtils.hasInitialized = 0;
        return;
    }

    public RootUtils()
    {
        return;
    }

    public static synthetic void a(String p0, String p1, StringBuilder p2)
    {
        com.yunke.versioncontrol.utils.RootUtils.lambda$execRootCommandInternal$0(p0, p1, p2);
        return;
    }

    public static synthetic void b(String p0, String p1, StringBuilder p2, Runnable p3, Runnable p4)
    {
        com.yunke.versioncontrol.utils.RootUtils.lambda$execRootCommandInternalWithCallback$1(p0, p1, p2, p3, p4);
        return;
    }

    public static android.graphics.Bitmap captureScreenshotDirect()
    {
        try {
            android.graphics.Bitmap v0_0 = com.yunke.versioncontrol.utils.RootUtils.extractDisplayBuffer();
        } catch (android.graphics.Bitmap v0_1) {
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.utils.RootUtils.TAG, "截屏失败", v0_1);
            return 0;
        }
        if (v0_0 == null) {
            android.graphics.Bitmap v0_3 = com.yunke.versioncontrol.utils.RootUtils.captureScreenshotToMemoryOptimized();
            if (v0_3 == null) {
                return com.yunke.versioncontrol.utils.RootUtils.captureScreenshotToMemory();
            } else {
                com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.RootUtils.TAG, "优化PNG截屏成功");
                return v0_3;
            }
        } else {
            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.RootUtils.TAG, "原始数据截屏成功");
            return v0_0;
        }
    }

    private static android.graphics.Bitmap captureScreenshotToMemory()
    {
        try {
            int v0_5 = com.yunke.versioncontrol.utils.RootUtils.execRootCommand("screencap -p | base64 -w 0");
        } catch (int v0_6) {
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.utils.RootUtils.TAG, "screencap内存方式失败", v0_6);
            return 0;
        }
        if (android.text.TextUtils.isEmpty(v0_5)) {
            return 0;
        } else {
            int v0_3 = android.util.Base64.decode(v0_5.trim(), 0);
            return android.graphics.BitmapFactory.decodeByteArray(v0_3, 0, v0_3.length);
        }
    }

    private static android.graphics.Bitmap captureScreenshotToMemoryOptimized()
    {
        try {
            android.graphics.Bitmap v0_8 = Runtime.getRuntime().exec(new String[] {"su", "-c", "timeout 2 screencap -p"}));
            int v1_0 = v0_8.getInputStream();
            String v2_1 = new java.io.ByteArrayOutputStream();
            byte[] v4 = new byte[32768];
        } catch (android.graphics.Bitmap v0_5) {
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.utils.RootUtils.TAG, "优化screencap失败", v0_5);
            return 0;
        }
        while(true) {
            int v6 = v1_0.read(v4, 0, 32768);
            if (v6 == -1) {
                break;
            }
            v2_1.write(v4, 0, v6);
        }
        android.graphics.Bitmap v0_1 = v0_8.waitFor();
        v1_0.close();
        if ((v0_1 != null) || (v2_1.size() <= 0)) {
            return 0;
        } else {
            android.graphics.Bitmap v0_3 = v2_1.toByteArray();
            return android.graphics.BitmapFactory.decodeByteArray(v0_3, 0, v0_3.length);
        }
    }

    private static boolean checkRootCommand(String p7)
    {
        String v1_11 = new StringBuilder("开始检测");
        v1_11.append(p7);
        v1_11.append("命令...");
        com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.RootUtils.TAG, v1_11.toString());
        int v0_2 = new StringBuilder("/system/bin/");
        v0_2.append(p7);
        int v0_3 = v0_2.toString();
        String v1_10 = org.bouncycastle.asn1.cmc.a.d("/system/xbin/", p7);
        String v2_15 = org.bouncycastle.asn1.cmc.a.d("/sbin/", p7);
        String v3_11 = org.bouncycastle.asn1.cmc.a.d("/data/local/bin/", p7);
        String v2_16 = 0;
        while (v2_16 < 5) {
            String v3_13 = new String[] {v0_3, v1_10, v2_15, v3_11, org.bouncycastle.asn1.cmc.a.d("/data/local/xbin/", p7)})[v2_16];
            if (!new java.io.File(v3_13).exists()) {
                v2_16++;
            } else {
                String v2_18 = new StringBuilder("找到");
                v2_18.append(p7);
                v2_18.append("文件: ");
                v2_18.append(v3_13);
                com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.RootUtils.TAG, v2_18.toString());
            }
            if (v3_13 != null) {
                if (new java.io.File(v3_13).canExecute()) {
                    String v2_22 = Runtime.getRuntime().exec(new String[] {p7, "-c", "id"}));
                    if (v2_22.waitFor(5, java.util.concurrent.TimeUnit.SECONDS)) {
                        String v3_18 = v2_22.exitValue();
                        String v5_1 = new StringBuilder();
                        v5_1.append(p7);
                        v5_1.append("测试退出码: ");
                        v5_1.append(v3_18);
                        com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.RootUtils.TAG, v5_1.toString());
                        if (v3_18 != 127) {
                            String v1_16 = new java.io.BufferedReader(new java.io.InputStreamReader(v2_22.getInputStream())).readLine();
                            String v3_22 = new StringBuilder();
                            v3_22.append(p7);
                            v3_22.append("测试输出: ");
                            v3_22.append(v1_16);
                            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.RootUtils.TAG, v3_22.toString());
                            if ((v1_16 == null) || (!v1_16.contains("uid=0"))) {
                                String v2_2 = new StringBuilder();
                                v2_2.append(p7);
                                v2_2.append("可用！(文件存在且可执行)");
                                com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.RootUtils.TAG, v2_2.toString());
                                return 1;
                            } else {
                                String v2_5 = new StringBuilder();
                                v2_5.append(p7);
                                v2_5.append("可用！(有root权限)");
                                com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.RootUtils.TAG, v2_5.toString());
                                return 1;
                            }
                        } else {
                            String v3_4 = new StringBuilder();
                            v3_4.append(p7);
                            v3_4.append("测试失败，退出码127（命令未找到）");
                            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.RootUtils.TAG, v3_4.toString());
                            return 0;
                        }
                    } else {
                        String v3_7 = new StringBuilder();
                        v3_7.append(p7);
                        v3_7.append("测试超时，但文件存在且可执行，认为可用");
                        com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.RootUtils.TAG, v3_7.toString());
                        v2_22.destroyForcibly();
                        return 1;
                    }
                } else {
                    String v2_10 = new StringBuilder();
                    v2_10.append(p7);
                    v2_10.append("文件不可执行");
                    com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.RootUtils.TAG, v2_10.toString());
                    return 0;
                }
            } else {
                String v2_12 = new StringBuilder();
                v2_12.append(p7);
                v2_12.append("文件不存在");
                com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.RootUtils.TAG, v2_12.toString());
                return 0;
            }
        }
        v3_13 = 0;
    }

    public static boolean checkRootMethod()
    {
        if (!com.yunke.versioncontrol.utils.RootUtils.hasInitialized) {
            com.yunke.versioncontrol.utils.RootUtils.initializeRootMethod();
        }
        if (com.yunke.versioncontrol.utils.RootUtils.currentRootMethod == com.yunke.versioncontrol.utils.RootUtils$RootMethod.NONE) {
            return 0;
        } else {
            return 1;
        }
    }

    public static String execRootCommand(String p3)
    {
        if (!com.yunke.versioncontrol.utils.RootUtils.hasInitialized) {
            com.yunke.versioncontrol.utils.RootUtils.initializeRootMethod();
        }
        if (com.yunke.versioncontrol.utils.RootUtils.currentRootMethod != com.yunke.versioncontrol.utils.RootUtils$RootMethod.NONE) {
            String v1_5 = new StringBuilder("使用");
            v1_5.append(com.yunke.versioncontrol.utils.RootUtils.currentRootMethod.getMethod());
            v1_5.append("执行命令: ");
            v1_5.append(p3);
            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.RootUtils.TAG, v1_5.toString());
            return com.yunke.versioncontrol.utils.RootUtils.execRootCommandInternal(com.yunke.versioncontrol.utils.RootUtils.currentRootMethod.getCommand(), p3);
        } else {
            String v1_2 = new StringBuilder("没有可用的root方法执行命令: ");
            v1_2.append(p3);
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.utils.RootUtils.TAG, v1_2.toString());
            return "错误：没有可用的root方法";
        }
    }

    public static declared_synchronized String execRootCommand(String p5, Runnable p6, Runnable p7)
    {
        if (!com.yunke.versioncontrol.utils.RootUtils.hasInitialized) {
            com.yunke.versioncontrol.utils.RootUtils.initializeRootMethod();
        }
        if (com.yunke.versioncontrol.utils.RootUtils.currentRootMethod != com.yunke.versioncontrol.utils.RootUtils$RootMethod.NONE) {
            StringBuilder v3_1 = new StringBuilder("使用");
            v3_1.append(com.yunke.versioncontrol.utils.RootUtils.currentRootMethod.getMethod());
            v3_1.append("执行命令: ");
            v3_1.append(p5);
            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.RootUtils.TAG, v3_1.toString());
            return com.yunke.versioncontrol.utils.RootUtils.execRootCommandInternalWithCallback(com.yunke.versioncontrol.utils.RootUtils.currentRootMethod.getCommand(), p5, p6, p7);
        } else {
            String v0_8 = new StringBuilder("没有可用的root方法执行命令: ");
            v0_8.append(p5);
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.utils.RootUtils.TAG, v0_8.toString());
            if (p7 != null) {
                p7.run();
            }
            return "错误：没有可用的root方法";
        }
    }

    private static String execRootCommandInternal(String p4, String p5)
    {
        StringBuilder v0_1 = new StringBuilder();
        StringBuilder v1_3 = new Thread(new androidx.emoji2.text.j(p4, p5, v0_1, 4));
        v1_3.start();
        try {
            v1_3.join();
        } catch (String v5_2) {
            v5_2.printStackTrace();
        }
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(p4.toUpperCase());
        v1_1.append("执行结果:");
        v1_1.append(v0_1.toString());
        com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.RootUtils.TAG, v1_1.toString());
        return v0_1.toString();
    }

    private static String execRootCommandInternalWithCallback(String p7, String p8, Runnable p9, Runnable p10)
    {
        StringBuilder v3_1 = new StringBuilder();
        Thread v6_1 = new Thread(new androidx.work.e(p7, p8, v3_1, p9, p10));
        v6_1.start();
        try {
            v6_1.join();
        } catch (InterruptedException v0_0) {
            v0_0.printStackTrace();
        }
        String v8_2 = new StringBuilder();
        v8_2.append(p7.toUpperCase());
        v8_2.append("执行结果:");
        v8_2.append(v3_1.toString());
        com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.RootUtils.TAG, v8_2.toString());
        return v3_1.toString();
    }

    public static String execShellCmd(String p0)
    {
        return com.yunke.versioncontrol.utils.RootUtils.execRootCommand(p0);
    }

    public static String execShellCmd(String p0, Runnable p1, Runnable p2)
    {
        return com.yunke.versioncontrol.utils.RootUtils.execRootCommand(p0, p1, p2);
    }

    private static android.graphics.Bitmap extractDisplayBuffer()
    {
        try {
            String v2_0 = Runtime.getRuntime().exec(new String[] {"su", "-c", "screencap"}));
            String v3_0 = v2_0.getInputStream();
            long v5_0 = new byte[16];
        } catch (String v0_2) {
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.utils.RootUtils.TAG, "原始数据截屏失败", v0_2);
            return 0;
        }
        if (v3_0.read(v5_0) == 16) {
            String v4_0 = 0;
            byte[] v8_0 = java.nio.ByteOrder.LITTLE_ENDIAN;
            int v7_2 = java.nio.ByteBuffer.wrap(v5_0, 0, 4).order(v8_0).getInt();
            int v9_2 = java.nio.ByteBuffer.wrap(v5_0, 4, 4).order(v8_0).getInt();
            long v5_3 = java.nio.ByteBuffer.wrap(v5_0, 8, 4).order(v8_0).getInt();
            byte[] v8_2 = new StringBuilder("屏幕: ");
            v8_2.append(v7_2);
            v8_2.append("x");
            v8_2.append(v9_2);
            v8_2.append(", 格式: ");
            v8_2.append(v5_3);
            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.RootUtils.TAG, v8_2.toString());
            if ((v7_2 > 0) && ((v9_2 > 0) && ((v7_2 < 4096) && (v9_2 < 4096)))) {
                long v5_7 = ((((long) v7_2) * ((long) v9_2)) * 4);
                String v1_5 = ((int) v5_7);
                byte[] v8_3 = new byte[v1_5];
                while(true) {
                    long v10_4 = ((long) v4_0) cmp v5_7;
                    if (v10_4 >= 0) {
                        break;
                    }
                    int v11_1 = v3_0.read(v8_3, v4_0, (v1_5 - v4_0));
                    if (v11_1 == -1) {
                        break;
                    }
                    v4_0 += v11_1;
                }
                v2_0.waitFor();
                v3_0.close();
                if (v10_4 < 0) {
                    String v1_7 = new StringBuilder();
                    v1_7.append("数据不完整，期望: ");
                    v1_7.append(v5_7);
                    v1_7.append(", 实际: ");
                    v1_7.append(v4_0);
                    com.elvishew.xlog.XLog$Log.w(com.yunke.versioncontrol.utils.RootUtils.TAG, v1_7.toString());
                } else {
                    String v1_10 = android.graphics.Bitmap.createBitmap(v7_2, v9_2, android.graphics.Bitmap$Config.ARGB_8888);
                    v1_10.copyPixelsFromBuffer(java.nio.ByteBuffer.wrap(v8_3));
                    String v3_6 = new StringBuilder();
                    v3_6.append("原始数据解析成功，尺寸: ");
                    v3_6.append(v7_2);
                    v3_6.append("x");
                    v3_6.append(v9_2);
                    com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.RootUtils.TAG, v3_6.toString());
                    return v1_10;
                }
            }
        }
        v2_0.destroy();
        return 0;
    }

    public static com.yunke.versioncontrol.utils.RootUtils$RootMethod getCurrentRootMethod()
    {
        if (!com.yunke.versioncontrol.utils.RootUtils.hasInitialized) {
            com.yunke.versioncontrol.utils.RootUtils.initializeRootMethod();
        }
        return com.yunke.versioncontrol.utils.RootUtils.currentRootMethod;
    }

    public static String getIMEIWithRootAccess()
    {
        try {
            String v0_7 = Runtime.getRuntime().exec("su");
            java.io.BufferedReader v1_4 = new java.io.DataOutputStream(v0_7.getOutputStream());
            v1_4.writeBytes("service call iphonesubinfo 1 s16 com.android.shell | awk -F \"\'\" \'{print $2}\' | sed \'1 d\' | tr -d \'.\' | awk \'{print}\' ORS=\n");
            v1_4.flush();
            v1_4.writeBytes("exit\n");
            v1_4.flush();
            v0_7.waitFor();
            java.io.BufferedReader v1_2 = new java.io.BufferedReader(new java.io.InputStreamReader(v0_7.getInputStream()));
            String v0_3 = new StringBuilder();
        } catch (String v0_5) {
            v0_5.printStackTrace();
            return 0;
        }
        while(true) {
            String v2_3 = v1_2.readLine();
            if (v2_3 == null) {
                break;
            }
            v0_3.append(v2_3);
        }
        return v0_3.toString();
    }

    public static int[] getScreenResolution()
    {
        try {
            int v1_4 = com.yunke.versioncontrol.utils.RootUtils.execRootCommand("wm size");
        } catch (int[] v0_6) {
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.utils.RootUtils.TAG, "获取屏幕分辨率失败", v0_6);
            return new int[] {1080, 1920});
        }
        if (!v1_4.contains("Physical size:")) {
            return new int[] {1080, 1920});
        } else {
            int[] v0_13 = v1_4.split("Physical size:");
            if (v0_13.length <= 1) {
                return new int[] {1080, 1920});
            } else {
                int[] v0_5 = v0_13[1].trim().split("\n")[0].split("x");
                if (v0_5.length != 2) {
                    return new int[] {1080, 1920});
                } else {
                    return new int[] {Integer.parseInt(v0_5[0].trim()), Integer.parseInt(v0_5[1].trim())});
                }
            }
        }
    }

    public static String getSystemProperty(String p7)
    {
        int v3 = 0;
        try {
            int v4_2 = Runtime.getRuntime();
            String v5_4 = new StringBuilder("getprop ");
            v5_4.append(p7);
            int v4_1 = new java.io.BufferedReader(new java.io.InputStreamReader(v4_2.exec(v5_4.toString()).getInputStream()), 1024);
            try {
                String v2_6 = v4_1.readLine();
                v4_1.close();
                try {
                    v4_1.close();
                    return v2_6;
                } catch (java.io.IOException v7_4) {
                    com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.RootUtils.TAG, "Exception while closing InputStream");
                    v7_4.printStackTrace();
                    return v2_6;
                }
            } catch (String v2_5) {
                StringBuilder v6_1 = new StringBuilder("Unable to read sysprop ");
                v6_1.append(p7);
                com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.RootUtils.TAG, v6_1.toString());
                v2_5.printStackTrace();
                if (v4_1 != 0) {
                    try {
                        v4_1.close();
                    } catch (java.io.IOException v7_3) {
                        com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.RootUtils.TAG, "Exception while closing InputStream");
                        v7_3.printStackTrace();
                    }
                }
                return 0;
            }
            v4_1.close();
            return v2_6;
        } catch (String v2_5) {
            v4_1 = 0;
        } catch (java.io.IOException v7_1) {
            if (v3 != 0) {
                try {
                    v3.close();
                } catch (java.io.IOException v1_1) {
                    com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.RootUtils.TAG, "Exception while closing InputStream");
                    v1_1.printStackTrace();
                }
            }
            throw v7_1;
        } catch (java.io.IOException v7_1) {
            v3 = v4_1;
        }
    }

    public static boolean goBack()
    {
        return com.yunke.versioncontrol.utils.RootUtils.performKeyEvent(4);
    }

    public static boolean goHome()
    {
        return com.yunke.versioncontrol.utils.RootUtils.performKeyEvent(3);
    }

    public static declared_synchronized void initializeRootMethod()
    {
        if (!com.yunke.versioncontrol.utils.RootUtils.hasInitialized) {
            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.RootUtils.TAG, "开始检测可用的root方法...");
            String v0_1 = new String[] {"klogd", "su"});
            String v3_1 = 0;
            while (v3_1 < 2) {
                if (!com.yunke.versioncontrol.utils.RootUtils.checkRootCommand(v0_1[v3_1])) {
                    v3_1++;
                } else {
                    com.yunke.versioncontrol.utils.RootUtils.currentRootMethod = new com.yunke.versioncontrol.utils.RootUtils$RootMethod[] {com.yunke.versioncontrol.utils.RootUtils$RootMethod.KLOGD, com.yunke.versioncontrol.utils.RootUtils$RootMethod.SU})[v3_1];
                    StringBuilder v4_4 = new StringBuilder();
                    v4_4.append("检测到");
                    v4_4.append(v0_1[v3_1]);
                    v4_4.append("可用");
                    com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.RootUtils.TAG, v4_4.toString());
                    break;
                }
            }
            if (com.yunke.versioncontrol.utils.RootUtils.currentRootMethod != com.yunke.versioncontrol.utils.RootUtils$RootMethod.NONE) {
                com.yunke.versioncontrol.utils.RootUtils.hasInitialized = 1;
                String v2_7 = new StringBuilder();
                v2_7.append("Root方法初始化完成：");
                v2_7.append(com.yunke.versioncontrol.utils.RootUtils.currentRootMethod.getMethod());
                com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.RootUtils.TAG, v2_7.toString());
                return;
            } else {
                com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.utils.RootUtils.TAG, "警告：没有检测到可用的root方法！");
                return;
            }
        } else {
            String v3_6 = new StringBuilder("Root方法已初始化：");
            v3_6.append(com.yunke.versioncontrol.utils.RootUtils.currentRootMethod.getMethod());
            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.RootUtils.TAG, v3_6.toString());
            return;
        }
    }

    public static boolean inputText(String p5)
    {
        try {
            String v2_3 = p5.replace(" ", "%s").replace("&", "\\&");
            StringBuilder v3_1 = new StringBuilder("input text \'");
            v3_1.append(v2_3);
            v3_1.append("\'");
            String v1_3 = com.yunke.versioncontrol.utils.RootUtils.execRootCommand(v3_1.toString());
            StringBuilder v3_3 = new StringBuilder("文本输入: ");
            v3_3.append(p5);
            v3_3.append(" 结果: ");
            v3_3.append(v1_3);
            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.RootUtils.TAG, v3_3.toString());
            return 1;
        } catch (int v5_4) {
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.utils.RootUtils.TAG, "文本输入失败", v5_4);
            return 0;
        }
    }

    private static synthetic void lambda$execRootCommandInternal$0(String p5, String p6, StringBuilder p7)
    {
        java.io.InputStream v3_5 = new StringBuilder();
        v3_5.append(p5.toUpperCase());
        v3_5.append("命令:");
        v3_5.append(p6);
        com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.RootUtils.TAG, v3_5.toString());
        Process v1_2 = Runtime.getRuntime().exec(p5.concat(" \n"));
        String v2_2 = v1_2.getOutputStream();
        java.io.InputStream v3_2 = new java.io.DataOutputStream(v2_2);
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append(p6);
        v4_1.append("\n");
        v3_2.writeBytes(v4_1.toString());
        v3_2.flush();
        v3_2.close();
        v2_2.close();
        Throwable v6_3 = new java.io.BufferedReader(new java.io.InputStreamReader(v1_2.getInputStream()));
        while(true) {
            String v2_5 = v6_3.readLine();
            if (v2_5 == null) {
                break;
            }
            p7.append(v2_5);
            p7.append("\n");
        }
        v6_3.close();
        v1_2.waitFor();
        return;
    }

    private static synthetic void lambda$execRootCommandInternalWithCallback$1(String p6, String p7, StringBuilder p8, Runnable p9, Runnable p10)
    {
        String v3_9 = new StringBuilder();
        v3_9.append(p6.toUpperCase());
        v3_9.append("命令:");
        v3_9.append(p7);
        com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.RootUtils.TAG, v3_9.toString());
        String v1_10 = Runtime.getRuntime().exec(p6.concat(" \n"));
        StringBuilder v2_2 = v1_10.getOutputStream();
        String v3_5 = new java.io.DataOutputStream(v2_2);
        String v4_1 = new StringBuilder();
        v4_1.append(p7);
        v4_1.append("\n");
        v3_5.writeBytes(v4_1.toString());
        v3_5.flush();
        v3_5.close();
        v2_2.close();
        StringBuilder v2_4 = new java.io.BufferedReader(new java.io.InputStreamReader(v1_10.getInputStream()));
        while(true) {
            String v3_10 = v2_4.readLine();
            if (v3_10 == null) {
                break;
            }
            p8.append(v3_10);
            p8.append("\n");
        }
        v2_4.close();
        StringBuilder v2_6 = new StringBuilder();
        String v3_12 = new java.io.BufferedReader(new java.io.InputStreamReader(v1_10.getErrorStream()));
        while(true) {
            String v4_6 = v3_12.readLine();
            if (v4_6 == null) {
                break;
            }
            v2_6.append(v4_6);
            v2_6.append("\n");
        }
        v3_12.close();
        int v0_1 = v1_10.waitFor();
        String v3_14 = new StringBuilder();
        v3_14.append(p6.toUpperCase());
        v3_14.append("执行完成，退出码:");
        v3_14.append(v0_1);
        com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.RootUtils.TAG, v3_14.toString());
        if (p8.length() > 0) {
            String v3_17 = new StringBuilder();
            v3_17.append(p6.toUpperCase());
            v3_17.append("标准输出:");
            v3_17.append(p8.toString());
            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.RootUtils.TAG, v3_17.toString());
        }
        if (v2_6.length() > 0) {
            String v3_20 = new StringBuilder();
            v3_20.append(p6.toUpperCase());
            v3_20.append("错误输出:");
            v3_20.append(v2_6.toString());
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.utils.RootUtils.TAG, v3_20.toString());
        }
        if ((p7.contains("pm install")) && (v0_1 != 0)) {
            String v1_3 = new StringBuilder();
            v1_3.append("pm install 失败，退出码: ");
            v1_3.append(v0_1);
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.utils.RootUtils.TAG, v1_3.toString());
            String v1_6 = new StringBuilder();
            v1_6.append("pm install 标准输出: ");
            v1_6.append(p8.toString());
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.utils.RootUtils.TAG, v1_6.toString());
            String v8_4 = new StringBuilder();
            v8_4.append("pm install 错误输出: ");
            v8_4.append(v2_6.toString());
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.utils.RootUtils.TAG, v8_4.toString());
        }
        if (v0_1 != 0) {
            if (p10 == null) {
                return;
            } else {
                p10.run();
                return;
            }
        } else {
            if (p9 == null) {
                return;
            } else {
                p9.run();
                return;
            }
        }
    }

    public static String[] listUserDirectories()
    {
        String[] v0_5 = com.yunke.versioncontrol.utils.RootUtils.execRootCommand("ls /data/user").split("\n");
        java.util.ArrayList v1_2 = new java.util.ArrayList();
        int v2 = v0_5.length;
        int v4 = 0;
        while (v4 < v2) {
            String v5_0 = v0_5[v4];
            if (!v5_0.trim().isEmpty()) {
                v1_2.add(v5_0.trim());
            }
            v4++;
        }
        String[] v0_1 = new String[0];
        return ((String[]) v1_2.toArray(v0_1));
    }

    public static boolean performKeyEvent(int p4)
    {
        try {
            String v1_3 = com.yunke.versioncontrol.utils.RootUtils.execRootCommand(String.format("input keyevent %d", new Object[] {Integer.valueOf(p4)})));
            StringBuilder v3_1 = new StringBuilder("按键操作: ");
            v3_1.append(p4);
            v3_1.append(" 结果: ");
            v3_1.append(v1_3);
            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.RootUtils.TAG, v3_1.toString());
            return 1;
        } catch (int v4_4) {
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.utils.RootUtils.TAG, "按键操作失败", v4_4);
            return 0;
        }
    }

    public static boolean performSwipe(int p7, int p8, int p9, int p10, int p11)
    {
        try {
            String v11_4 = com.yunke.versioncontrol.utils.RootUtils.execRootCommand(String.format("input swipe %d %d %d %d %d", new Object[] {Integer.valueOf(p7), Integer.valueOf(p8), Integer.valueOf(p9), Integer.valueOf(p10), Integer.valueOf(p11)})));
            StringBuilder v3_1 = new StringBuilder("滑动操作: (");
            v3_1.append(p7);
            v3_1.append(",");
            v3_1.append(p8);
            v3_1.append(") -> (");
            v3_1.append(p9);
            v3_1.append(",");
            v3_1.append(p10);
            v3_1.append(") 结果: ");
            v3_1.append(v11_4);
            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.RootUtils.TAG, v3_1.toString());
            return 1;
        } catch (int v7_5) {
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.utils.RootUtils.TAG, "滑动操作失败", v7_5);
            return 0;
        }
    }

    public static boolean performTap(int p4, int p5)
    {
        try {
            String v1_1 = com.yunke.versioncontrol.utils.RootUtils.execRootCommand(String.format("input tap %d %d", new Object[] {Integer.valueOf(p4), Integer.valueOf(p5)})));
            StringBuilder v3_1 = new StringBuilder("点击操作: (");
            v3_1.append(p4);
            v3_1.append(",");
            v3_1.append(p5);
            v3_1.append(") 结果: ");
            v3_1.append(v1_1);
            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.RootUtils.TAG, v3_1.toString());
            return 1;
        } catch (int v4_5) {
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.utils.RootUtils.TAG, "点击操作失败", v4_5);
            return 0;
        }
    }

    private static void sendBroadcast(android.content.Intent p0)
    {
        return;
    }

    public static boolean showRecentApps()
    {
        return com.yunke.versioncontrol.utils.RootUtils.performKeyEvent(187);
    }

    public static boolean wakeUpScreen()
    {
        try {
            String v1_2 = com.yunke.versioncontrol.utils.RootUtils.execRootCommand("input keyevent 26");
            StringBuilder v3_1 = new StringBuilder("唤醒屏幕结果: ");
            v3_1.append(v1_2);
            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.RootUtils.TAG, v3_1.toString());
            return 1;
        } catch (int v0_2) {
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.utils.RootUtils.TAG, "唤醒屏幕失败", v0_2);
            return 0;
        }
    }
}
