package com.yunke.rpa.util;
public class RootUtils {
    public static com.yunke.rpa.util.RootUtils$RootMethod a;
    public static boolean b;

    static RootUtils()
    {
        com.yunke.rpa.util.RootUtils.a = com.yunke.rpa.util.RootUtils$RootMethod.NONE;
        com.yunke.rpa.util.RootUtils.b = 0;
        return;
    }

    public RootUtils()
    {
        return;
    }

    public static synthetic void a(String p6, String p7, StringBuilder p8)
    {
        Process v2_2 = timber.log.Timber.f("RootUtils");
        String v3_9 = new StringBuilder();
        v3_9.append(p6.toUpperCase());
        v3_9.append("命令:");
        v3_9.append(p7);
        java.io.InputStream v4_0 = new Object[0];
        v2_2.a(v3_9.toString(), v4_0);
        Process v2_0 = Runtime.getRuntime();
        String v3_2 = new StringBuilder();
        v3_2.append(p6);
        v3_2.append(" \n");
        Process v2_1 = v2_0.exec(v3_2.toString());
        String v3_4 = v2_1.getOutputStream();
        java.io.InputStream v4_3 = new java.io.DataOutputStream(v3_4);
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append(p7);
        v5_1.append("\n");
        v4_3.writeBytes(v5_1.toString());
        v4_3.flush();
        v4_3.close();
        v3_4.close();
        Object[] v7_4 = new java.io.BufferedReader(new java.io.InputStreamReader(v2_1.getInputStream()));
        while(true) {
            String v3_8 = v7_4.readLine();
            if (v3_8 == null) {
                break;
            }
            p8.append(v3_8);
        }
        v7_4.close();
        v2_1.waitFor();
        return;
    }

    public static boolean b(String p8)
    {
        int v1_2 = timber.log.Timber.f("RootUtils");
        timber.log.Timber$b v2_14 = new StringBuilder();
        v2_14.append("开始检测");
        v2_14.append(p8);
        v2_14.append("命令...");
        String v4_3 = new Object[0];
        v1_2.a(v2_14.toString(), v4_3);
        int v1_1 = new StringBuilder();
        v1_1.append("/system/bin/");
        v1_1.append(p8);
        int v1_5 = v1_1.toString();
        timber.log.Timber$b v2_11 = new StringBuilder();
        v2_11.append("/system/xbin/");
        v2_11.append(p8);
        timber.log.Timber$b v2_12 = v2_11.toString();
        String v4_19 = new StringBuilder();
        v4_19.append("/sbin/");
        v4_19.append(p8);
        String v4_20 = v4_19.toString();
        Object[] v5_18 = new StringBuilder();
        v5_18.append("/data/local/bin/");
        v5_18.append(p8);
        Object[] v5_19 = v5_18.toString();
        Object[] v6_9 = new StringBuilder();
        v6_9.append("/data/local/xbin/");
        v6_9.append(p8);
        Object[] v6_10 = v6_9.toString();
        timber.log.Timber$b v2_15 = 0;
        while (v2_15 < 5) {
            String v4_22 = new String[] {v1_5, v2_12, v4_20, v5_19, v6_10})[v2_15];
            if (!new java.io.File(v4_22).exists()) {
                v2_15++;
            } else {
                int v1_11 = timber.log.Timber.f("RootUtils");
                timber.log.Timber$b v2_17 = new StringBuilder();
                v2_17.append("找到");
                v2_17.append(p8);
                v2_17.append("文件: ");
                v2_17.append(v4_22);
                Object[] v5_25 = new Object[0];
                v1_11.a(v2_17.toString(), v5_25);
            }
            if (v4_22 != null) {
                if (new java.io.File(v4_22).canExecute()) {
                    timber.log.Timber$b v2_20 = Runtime.getRuntime().exec(new String[] {p8, "-c", "id"}));
                    if (v2_20.waitFor(5, java.util.concurrent.TimeUnit.SECONDS)) {
                        String v4_27 = v2_20.exitValue();
                        Object[] v5_0 = timber.log.Timber.f("RootUtils");
                        Object[] v6_1 = new StringBuilder();
                        v6_1.append(p8);
                        v6_1.append("测试退出码: ");
                        v6_1.append(v4_27);
                        Object[] v7_1 = new Object[0];
                        v5_0.a(v6_1.toString(), v7_1);
                        if (v4_27 != 127) {
                            timber.log.Timber$b v2_2 = new java.io.BufferedReader(new java.io.InputStreamReader(v2_20.getInputStream())).readLine();
                            String v4_2 = timber.log.Timber.f("RootUtils");
                            Object[] v5_5 = new StringBuilder();
                            v5_5.append(p8);
                            v5_5.append("测试输出: ");
                            v5_5.append(v2_2);
                            Object[] v6_4 = new Object[0];
                            v4_2.a(v5_5.toString(), v6_4);
                            if ((v2_2 == null) || (!v2_2.contains("uid=0"))) {
                                timber.log.Timber$b v2_4 = timber.log.Timber.f("RootUtils");
                                String v4_6 = new StringBuilder();
                                v4_6.append(p8);
                                v4_6.append("可用！(文件存在且可执行)");
                                Object[] v5_8 = new Object[0];
                                v2_4.a(v4_6.toString(), v5_8);
                                return 1;
                            } else {
                                timber.log.Timber$b v2_5 = timber.log.Timber.f("RootUtils");
                                String v4_9 = new StringBuilder();
                                v4_9.append(p8);
                                v4_9.append("可用！(有root权限)");
                                Object[] v5_10 = new Object[0];
                                v2_5.a(v4_9.toString(), v5_10);
                                return 1;
                            }
                        } else {
                            timber.log.Timber$b v2_6 = timber.log.Timber.f("RootUtils");
                            String v4_12 = new StringBuilder();
                            v4_12.append(p8);
                            v4_12.append("测试失败，退出码127（命令未找到）");
                            Object[] v5_12 = new Object[0];
                            v2_6.a(v4_12.toString(), v5_12);
                            return 0;
                        }
                    } else {
                        String v4_14 = timber.log.Timber.f("RootUtils");
                        Object[] v5_14 = new StringBuilder();
                        v5_14.append(p8);
                        v5_14.append("测试超时，但文件存在且可执行，认为可用");
                        Object[] v6_6 = new Object[0];
                        v4_14.a(v5_14.toString(), v6_6);
                        v2_20.destroyForcibly();
                        return 1;
                    }
                } else {
                    timber.log.Timber$b v0_2 = timber.log.Timber.f("RootUtils");
                    int v1_4 = new StringBuilder();
                    v1_4.append(p8);
                    v1_4.append("文件不可执行");
                    int v1_6 = new Object[0];
                    v0_2.a(v1_4.toString(), v1_6);
                    return 0;
                }
            } else {
                timber.log.Timber$b v0_3 = timber.log.Timber.f("RootUtils");
                int v1_8 = new StringBuilder();
                v1_8.append(p8);
                v1_8.append("文件不存在");
                int v1_9 = new Object[0];
                v0_3.a(v1_8.toString(), v1_9);
                return 0;
            }
        }
        v4_22 = 0;
    }

    public static String c(String p4)
    {
        if (!com.yunke.rpa.util.RootUtils.b) {
            com.yunke.rpa.util.RootUtils.f();
        }
        if (com.yunke.rpa.util.RootUtils.a != com.yunke.rpa.util.RootUtils$RootMethod.NONE) {
            String v0_5 = timber.log.Timber.f("RootUtils");
            String v1_1 = new StringBuilder();
            v1_1.append("使用");
            v1_1.append(com.yunke.rpa.util.RootUtils.a.getMethod());
            v1_1.append("执行命令: ");
            v1_1.append(p4);
            Object[] v2_0 = new Object[0];
            v0_5.a(v1_1.toString(), v2_0);
            return com.yunke.rpa.util.RootUtils.d(com.yunke.rpa.util.RootUtils.a.getCommand(), p4);
        } else {
            String v0_4 = timber.log.Timber.f("RootUtils");
            String v1_4 = new StringBuilder();
            v1_4.append("没有可用的root方法执行命令: ");
            v1_4.append(p4);
            String v1_6 = new Object[0];
            v0_4.r(v1_4.toString(), v1_6);
            return "错误：没有可用的root方法";
        }
    }

    public static String d(String p3, String p4)
    {
        StringBuilder v0_1 = new StringBuilder();
        Object[] v1_6 = new Thread(new com.yunke.rpa.util.e(p3, p4, v0_1));
        v1_6.start();
        try {
            v1_6.join();
        } catch (Object[] v1_7) {
            v1_7.printStackTrace();
        }
        if (!p4.contains("screencap")) {
            timber.log.Timber$b v4_3 = timber.log.Timber.f("RootUtils");
            Object[] v1_2 = new StringBuilder();
            v1_2.append(p3.toUpperCase());
            v1_2.append("执行结果:");
            v1_2.append(v0_1.toString());
            Object[] v1_5 = new Object[0];
            v4_3.a(v1_2.toString(), v1_5);
        }
        return v0_1.toString();
    }

    public static com.yunke.rpa.util.RootUtils$RootMethod e()
    {
        if (!com.yunke.rpa.util.RootUtils.b) {
            com.yunke.rpa.util.RootUtils.f();
        }
        return com.yunke.rpa.util.RootUtils.a;
    }

    public static declared_synchronized void f()
    {
        if (!com.yunke.rpa.util.RootUtils.b) {
            String v4_9 = new Object[0];
            timber.log.Timber.f("RootUtils").a("开始检测可用的root方法...", v4_9);
            timber.log.Timber$b v1_2 = new String[] {"klogd", "su"});
            String v4_1 = 0;
            while (v4_1 < 2) {
                if (!com.yunke.rpa.util.RootUtils.b(v1_2[v4_1])) {
                    v4_1++;
                } else {
                    com.yunke.rpa.util.RootUtils.a = new com.yunke.rpa.util.RootUtils$RootMethod[] {com.yunke.rpa.util.RootUtils$RootMethod.KLOGD, com.yunke.rpa.util.RootUtils$RootMethod.SU})[v4_1];
                    String v3_5 = timber.log.Timber.f("RootUtils");
                    StringBuilder v5_4 = new StringBuilder();
                    v5_4.append("检测到");
                    v5_4.append(v1_2[v4_1]);
                    v5_4.append("可用");
                    String v4_2 = new Object[0];
                    v3_5.a(v5_4.toString(), v4_2);
                    break;
                }
            }
            if (com.yunke.rpa.util.RootUtils.a == com.yunke.rpa.util.RootUtils$RootMethod.NONE) {
                String v4_3 = new Object[0];
                timber.log.Timber.f("RootUtils").r("警告：没有检测到可用的root方法！", v4_3);
            }
            com.yunke.rpa.util.RootUtils.b = 1;
            timber.log.Timber$b v1_13 = timber.log.Timber.f("RootUtils");
            String v3_9 = new StringBuilder();
            v3_9.append("Root方法初始化完成：");
            v3_9.append(com.yunke.rpa.util.RootUtils.a.getMethod());
            Object[] v2_1 = new Object[0];
            v1_13.a(v3_9.toString(), v2_1);
            return;
        } else {
            timber.log.Timber$b v1_16 = timber.log.Timber.f("RootUtils");
            String v3_13 = new StringBuilder();
            v3_13.append("Root方法已初始化：");
            v3_13.append(com.yunke.rpa.util.RootUtils.a.getMethod());
            Object[] v2_2 = new Object[0];
            v1_16.a(v3_13.toString(), v2_2);
            return;
        }
    }
}
