package com.yunke.helper.utils;
public class CrashHandler implements java.lang.Thread$UncaughtExceptionHandler {
    private android.content.Context a;
    private Thread$UncaughtExceptionHandler b;

    public CrashHandler(android.content.Context p1)
    {
        this.a = p1;
        this.b = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
        return;
    }

    private String a()
    {
        String v0_0 = "未知错误";
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("=== 电池信息 ===\n");
        String v3_2 = this.a.registerReceiver(0, new android.content.IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (v3_2 == null) {
            v2_1.append("电池状态信息不可用\n");
            v2_1.append("\n");
            return v2_1.toString();
        } else {
            String v4_11 = v3_2.getIntExtra("level", -1);
            int v6_1 = v3_2.getIntExtra("scale", -1);
            if ((v4_11 < null) || (v6_1 <= 0)) {
                v2_1.append("电池电量: 无法获取\n");
            } else {
                String v4_15 = ((((float) v4_11) * 1120403456) / ((float) v6_1));
                v2_1.append("电池电量: ");
                v2_1.append(String.format("%.1f%%", new Object[] {Float.valueOf(v4_15)})));
                v2_1.append("\n");
            }
            String v4_20 = v3_2.getIntExtra("status", -1);
            v2_1.append("充电状态: ");
            v2_1.append(this.j(v4_20));
            v2_1.append("\n");
            String v4_23 = v3_2.getIntExtra("plugged", -1);
            v2_1.append("电源类型: ");
            v2_1.append(this.o(v4_23));
            v2_1.append("\n");
            String v4_26 = v3_2.getIntExtra("health", -1);
            v2_1.append("电池健康: ");
            v2_1.append(this.i(v4_26));
            v2_1.append("\n");
            String v4_30 = v3_2.getIntExtra("temperature", -1);
            if (v4_30 > null) {
                v2_1.append("电池温度: ");
                v2_1.append(String.format("%.1f°C", new Object[] {Float.valueOf((((float) v4_30) / 1092616192))})));
                v2_1.append("\n");
            }
            String v4_38 = v3_2.getIntExtra("voltage", -1);
            if (v4_38 > null) {
                v2_1.append("电池电压: ");
                v2_1.append(String.format("%.2fV", new Object[] {Float.valueOf((((float) v4_38) / 1148846080))})));
                v2_1.append("\n");
            }
            String v3_0 = v3_2.getStringExtra("technology");
            if ((v3_0 == null) || (v3_0.trim().isEmpty())) {
            } else {
                v2_1.append("电池技术: ");
                v2_1.append(v3_0);
                v2_1.append("\n");
            }
        }
    }

    private String b()
    {
        StringBuilder v1_1 = new StringBuilder();
        try {
            v1_1.append("=== 设备信息 ===\n");
            v1_1.append("设备品牌: ");
            String v2_0 = android.os.Build.BRAND;
            String v3_0 = "未知";
        } catch (String v2_3) {
            v1_1.append("设备信息收集失败: ");
            if (v2_3.getMessage() == null) {
                String v2_4 = "未知错误";
            } else {
                v2_4 = v2_3.getMessage();
            }
            v1_1.append(v2_4);
            v1_1.append("\n");
            return v1_1.toString();
        }
        if (v2_0 == null) {
            v2_0 = "未知";
        }
        v1_1.append(v2_0);
        v1_1.append("\n");
        v1_1.append("设备型号: ");
        String v2_6 = android.os.Build.MODEL;
        if (v2_6 == null) {
            v2_6 = "未知";
        } else {
        }
        v1_1.append(v2_6);
        v1_1.append("\n");
        v1_1.append("设备制造商: ");
        String v2_8 = android.os.Build.MANUFACTURER;
        if (v2_8 == null) {
            v2_8 = "未知";
        } else {
        }
        v1_1.append(v2_8);
        v1_1.append("\n");
        v1_1.append("设备产品名: ");
        String v2_10 = android.os.Build.PRODUCT;
        if (v2_10 == null) {
            v2_10 = "未知";
        } else {
        }
        v1_1.append(v2_10);
        v1_1.append("\n");
        v1_1.append("设备ID: ");
        String v2_13 = android.os.Build.ID;
        if (v2_13 == null) {
            v2_13 = "未知";
        } else {
        }
        v1_1.append(v2_13);
        v1_1.append("\n");
        v1_1.append("设备指纹: ");
        String v2_15 = android.os.Build.FINGERPRINT;
        if (v2_15 == null) {
            v2_15 = "未知";
        } else {
        }
        v1_1.append(v2_15);
        v1_1.append("\n");
        v1_1.append("硬件信息: ");
        String v2_18 = android.os.Build.HARDWARE;
        if (v2_18 == null) {
            v2_18 = "未知";
        } else {
        }
        v1_1.append(v2_18);
        v1_1.append("\n");
        v1_1.append("主板信息: ");
        String v2_20 = android.os.Build.BOARD;
        if (v2_20 == null) {
            v2_20 = "未知";
        } else {
        }
        v1_1.append(v2_20);
        v1_1.append("\n");
        v1_1.append("CPU架构: ");
        String v2_22 = android.os.Build.CPU_ABI;
        if (v2_22 == null) {
            v2_22 = "未知";
        } else {
        }
        v1_1.append(v2_22);
        v1_1.append("\n");
        v1_1.append("支持的CPU架构: ");
        String v2_24 = android.os.Build.SUPPORTED_ABIS;
        if ((v2_24 == null) || (v2_24.length <= 0)) {
            v1_1.append("无");
        } else {
            int v4_1 = v2_24.length;
            int v5 = 0;
            while (v5 < v4_1) {
                String v6_0 = v2_24[v5];
                if (v6_0 != null) {
                    v1_1.append(v6_0);
                    v1_1.append(" ");
                }
                v5++;
            }
        }
        v1_1.append("\n");
        v1_1.append("Android版本: ");
        String v2_28 = android.os.Build$VERSION.RELEASE;
        if (v2_28 == null) {
            v2_28 = "未知";
        } else {
        }
        v1_1.append(v2_28);
        v1_1.append("\n");
        v1_1.append("API级别: ");
        v1_1.append(android.os.Build$VERSION.SDK_INT);
        v1_1.append("\n");
        v1_1.append("安全补丁级别: ");
        String v2_2 = android.os.Build$VERSION.SECURITY_PATCH;
        if (v2_2 != null) {
            v3_0 = v2_2;
        }
        v1_1.append(v3_0);
        v1_1.append("\n");
        v1_1.append("\n");
        return v1_1.toString();
    }

    private String c()
    {
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("=== 内存和存储信息 ===\n");
        String v2_16 = ((android.app.ActivityManager) this.a.getSystemService("activity"));
        if (v2_16 == null) {
            v1_1.append("ActivityManager服务不可用\n");
        } else {
            String v3_18;
            String v3_11 = new android.app.ActivityManager$MemoryInfo();
            v2_16.getMemoryInfo(v3_11);
            v1_1.append("系统可用内存: ");
            v1_1.append(this.h(v3_11.availMem));
            v1_1.append("\n");
            v1_1.append("系统总内存: ");
            v1_1.append(this.h(v3_11.totalMem));
            v1_1.append("\n");
            v1_1.append("内存不足阈值: ");
            v1_1.append(this.h(v3_11.threshold));
            v1_1.append("\n");
            v1_1.append("系统内存不足: ");
            if (!v3_11.lowMemory) {
                v3_18 = "否";
            } else {
                v3_18 = "是";
            }
            v1_1.append(v3_18);
            v1_1.append("\n");
            try {
                String v2_9 = v2_16.getProcessMemoryInfo(new int[] {android.os.Process.myPid()}));
            } catch (String v2_11) {
                v1_1.append("应用内存信息获取失败: ");
                v1_1.append(v2_11.getMessage());
                v1_1.append("\n");
            }
            if ((v2_9 != null) && (v2_9.length > 0)) {
                String v2_10 = v2_9[0];
                if (v2_10 != null) {
                    v1_1.append("应用PSS内存: ");
                    v1_1.append(this.h((((long) v2_10.getTotalPss()) * 1024)));
                    v1_1.append("\n");
                    v1_1.append("应用私有内存: ");
                    v1_1.append(this.h((((long) v2_10.getTotalPrivateDirty()) * 1024)));
                    v1_1.append("\n");
                    v1_1.append("应用共享内存: ");
                    v1_1.append(this.h((((long) v2_10.getTotalSharedDirty()) * 1024)));
                    v1_1.append("\n");
                }
            }
        }
        try {
            String v2_0 = Runtime.getRuntime();
        } catch (String v2_1) {
            v1_1.append("JVM内存信息获取失败: ");
            v1_1.append(v2_1.getMessage());
            v1_1.append("\n");
            this.f(v1_1);
            v1_1.append("\n");
            return v1_1.toString();
        }
        if (v2_0 == null) {
        } else {
            v1_1.append("JVM最大内存: ");
            v1_1.append(this.h(v2_0.maxMemory()));
            v1_1.append("\n");
            v1_1.append("JVM总内存: ");
            v1_1.append(this.h(v2_0.totalMemory()));
            v1_1.append("\n");
            v1_1.append("JVM空闲内存: ");
            v1_1.append(this.h(v2_0.freeMemory()));
            v1_1.append("\n");
            v1_1.append("JVM已用内存: ");
            v1_1.append(this.h((v2_0.totalMemory() - v2_0.freeMemory())));
            v1_1.append("\n");
        }
    }

    private void d(StringBuilder p7)
    {
        String v0 = "未知错误";
        String v2_2 = ((android.telephony.TelephonyManager) this.a.getSystemService("phone"));
        if (v2_2 == null) {
            p7.append("TelephonyManager服务不可用\n");
            return;
        } else {
            try {
                String v3_0 = v2_2.getNetworkOperatorName();
                p7.append("运营商名称: ");
                String v4_1 = "未知";
            } catch (String v2_6) {
                p7.append("移动网络信息获取失败: ");
                if (v2_6.getMessage() == null) {
                    String v2_7 = "未知错误";
                } else {
                    v2_7 = v2_6.getMessage();
                }
                p7.append(v2_7);
                p7.append("\n");
                return;
            }
            if (v3_0 == null) {
                v3_0 = "未知";
            }
            p7.append(v3_0);
            p7.append("\n");
            String v3_1 = v2_2.getNetworkOperator();
            p7.append("运营商代码: ");
            if (v3_1 == null) {
                v3_1 = "未知";
            } else {
            }
            p7.append(v3_1);
            p7.append("\n");
            String v3_2 = v2_2.getSimOperatorName();
            p7.append("SIM卡运营商: ");
            if (v3_2 != null) {
                v4_1 = v3_2;
            }
            p7.append(v4_1);
            p7.append("\n");
            p7.append("SIM卡状态: ");
            p7.append(this.p(v2_2.getSimState()));
            p7.append("\n");
            p7.append("网络类型: ");
            p7.append(this.m(v2_2.getNetworkType()));
            p7.append("\n");
            p7.append("数据连接状态: ");
            p7.append(this.k(v2_2.getDataState()));
            p7.append("\n");
            p7.append("数据网络类型: ");
            p7.append(this.m(v2_2.getDataNetworkType()));
            p7.append("\n");
            return;
        }
    }

    private String e()
    {
        String v0_0 = "未知错误";
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("=== 网络状态信息 ===\n");
        int v3_0 = ((android.net.ConnectivityManager) this.a.getSystemService("connectivity"));
        if (v3_0 == 0) {
            v2_1.append("ConnectivityManager服务不可用\n");
        } else {
            int v3_5 = v3_0.getActiveNetworkInfo();
            if (v3_5 == 0) {
                v2_1.append("网络连接状态: 无网络连接\n");
            } else {
                int v4_5;
                v2_1.append("网络连接状态: ");
                if (!v3_5.isConnected()) {
                    v4_5 = "未连接";
                } else {
                    v4_5 = "已连接";
                }
                v2_1.append(v4_5);
                v2_1.append("\n");
                v2_1.append("网络类型: ");
                v2_1.append(this.n(v3_5.getType()));
                v2_1.append("\n");
                int v4_9 = v3_5.getSubtypeName();
                v2_1.append("网络子类型: ");
                int v5_1 = "未知";
                if (v4_9 == 0) {
                    v4_9 = "未知";
                }
                int v4_12;
                v2_1.append(v4_9);
                v2_1.append("\n");
                v2_1.append("网络状态: ");
                if (v3_5.getState() == null) {
                    v4_12 = "未知";
                } else {
                    v4_12 = v3_5.getState().toString();
                }
                v2_1.append(v4_12);
                v2_1.append("\n");
                v2_1.append("网络详细状态: ");
                if (v3_5.getDetailedState() != null) {
                    v5_1 = v3_5.getDetailedState().toString();
                }
                int v4_20;
                v2_1.append(v5_1);
                v2_1.append("\n");
                v2_1.append("网络可用: ");
                int v5_2 = "否";
                if (!v3_5.isAvailable()) {
                    v4_20 = "否";
                } else {
                    v4_20 = "是";
                }
                v2_1.append(v4_20);
                v2_1.append("\n");
                v2_1.append("网络漫游: ");
                if (v3_5.isRoaming()) {
                    v5_2 = "是";
                }
                v2_1.append(v5_2);
                v2_1.append("\n");
                if (v3_5.getType() == 1) {
                    this.g(v2_1);
                }
                if (v3_5.getType() == 0) {
                    this.d(v2_1);
                }
            }
        }
        v2_1.append("\n");
        return v2_1.toString();
    }

    private void f(StringBuilder p14)
    {
        String v1 = "未知错误";
        String v7_22 = android.os.Environment.getDataDirectory();
        if ((v7_22 == null) || (!v7_22.exists())) {
            p14.append("内部存储目录不可访问\n");
            String v7_24 = android.os.Environment.getExternalStorageState();
            if (!"mounted".equals(v7_24)) {
                p14.append("外部存储状态: ");
                if (v7_24 == null) {
                    v7_24 = "未知";
                } else {
                }
                p14.append(v7_24);
                p14.append("\n");
                return;
            } else {
                String v7_25 = android.os.Environment.getExternalStorageDirectory();
                if ((v7_25 == null) || (!v7_25.exists())) {
                    p14.append("外部存储目录不可访问\n");
                    return;
                } else {
                    android.os.StatFs v8_9 = new android.os.StatFs(v7_25.getPath());
                    long v9_5 = (v8_9.getBlockCountLong() * v8_9.getBlockSizeLong());
                    long v11_0 = (v8_9.getAvailableBlocksLong() * v8_9.getBlockSizeLong());
                    p14.append("外部存储总空间: ");
                    p14.append(this.h(v9_5));
                    p14.append("\n");
                    p14.append("外部存储可用空间: ");
                    p14.append(this.h(v11_0));
                    p14.append("\n");
                    if (v9_5 <= 0) {
                        p14.append("外部存储使用率: 无法计算\n");
                        return;
                    } else {
                        double v5_4 = ((((double) (v9_5 - v11_0)) * 4636737291354636288) / ((double) v9_5));
                        p14.append("外部存储使用率: ");
                        p14.append(String.format("%.1f%%", new Object[] {Double.valueOf(v5_4)})));
                        p14.append("\n");
                        return;
                    }
                }
            }
        } else {
            android.os.StatFs v8_1 = new android.os.StatFs(v7_22.getPath());
            long v9_1 = (v8_1.getBlockCountLong() * v8_1.getBlockSizeLong());
            long v11_3 = (v8_1.getAvailableBlocksLong() * v8_1.getBlockSizeLong());
            p14.append("内部存储总空间: ");
            p14.append(this.h(v9_1));
            p14.append("\n");
            p14.append("内部存储可用空间: ");
            p14.append(this.h(v11_3));
            p14.append("\n");
            if (v9_1 <= 0) {
                p14.append("内部存储使用率: 无法计算\n");
            } else {
                String v7_17 = ((((double) (v9_1 - v11_3)) * 4636737291354636288) / ((double) v9_1));
                p14.append("内部存储使用率: ");
                p14.append(String.format("%.1f%%", new Object[] {Double.valueOf(v7_17)})));
                p14.append("\n");
            }
        }
    }

    private void g(StringBuilder p7)
    {
        String v0 = "未知错误";
        int v2_11 = ((android.net.wifi.WifiManager) this.a.getApplicationContext().getSystemService("wifi"));
        if (v2_11 == 0) {
            p7.append("WifiManager服务不可用\n");
            return;
        } else {
            int v2_1 = v2_11.getConnectionInfo();
            if (v2_1 == 0) {
                p7.append("WiFi连接信息不可用\n");
                return;
            } else {
                String v3_0 = v2_1.getSSID();
                p7.append("WiFi SSID: ");
                String v4_1 = "未知";
                if (v3_0 == null) {
                    v3_0 = "未知";
                }
                p7.append(v3_0);
                p7.append("\n");
                String v3_1 = v2_1.getBSSID();
                p7.append("WiFi BSSID: ");
                if (v3_1 != null) {
                    v4_1 = v3_1;
                }
                p7.append(v4_1);
                p7.append("\n");
                p7.append("WiFi 信号强度: ");
                p7.append(v2_1.getRssi());
                p7.append(" dBm\n");
                p7.append("WiFi 连接速度: ");
                p7.append(v2_1.getLinkSpeed());
                p7.append(" Mbps\n");
                p7.append("WiFi 频率: ");
                p7.append(v2_1.getFrequency());
                p7.append(" MHz\n");
                p7.append("WiFi 网络ID: ");
                p7.append(v2_1.getNetworkId());
                p7.append("\n");
                return;
            }
        }
    }

    private String h(long p11)
    {
        try {
            if (p11 >= 0) {
                if (p11 >= 1024) {
                    String v0_2 = ((int) (Math.log(((double) p11)) / Math.log(4652218415073722368)));
                    if (v0_2 > 6) {
                        v0_2 = 6;
                    }
                    if (v0_2 < 1) {
                        v0_2 = 1;
                    }
                    String v4_4 = new StringBuilder();
                    v4_4.append("KMGTPE".charAt((v0_2 - 1)));
                    v4_4.append("");
                    return String.format("%.1f %sB", new Object[] {Double.valueOf((((double) p11) / Math.pow(4652218415073722368, ((double) v0_2)))), v4_4.toString()}));
                } else {
                    String v0_5 = new StringBuilder();
                    v0_5.append(p11);
                    v0_5.append(" B");
                    p11 = v0_5.toString();
                    return p11;
                }
            } else {
                p11 = "0 B";
                return "0 B";
            }
        } catch (Exception) {
            String v0_8 = new StringBuilder();
            v0_8.append(p11);
            v0_8.append(" B");
            return v0_8.toString();
        }
    }

    private String i(int p3)
    {
        switch (p3) {
            case 2:
                return "良好";
            case 3:
                return "过热";
            case 4:
                return "损坏";
            case 5:
                return "过压";
            case 6:
                return "未知故障";
            case 7:
                return "过冷";
            default:
                StringBuilder v0_1 = new StringBuilder();
                v0_1.append("未知(");
                v0_1.append(p3);
                v0_1.append(")");
                return v0_1.toString();
        }
    }

    private String j(int p3)
    {
        if (p3 == 1) {
            return "未知";
        } else {
            if (p3 == 2) {
                return "充电中";
            } else {
                if (p3 == 3) {
                    return "放电中";
                } else {
                    if (p3 == 4) {
                        return "未充电";
                    } else {
                        if (p3 == 5) {
                            return "已充满";
                        } else {
                            StringBuilder v0_4 = new StringBuilder();
                            v0_4.append("未知(");
                            v0_4.append(p3);
                            v0_4.append(")");
                            return v0_4.toString();
                        }
                    }
                }
            }
        }
    }

    private String k(int p2)
    {
        if (p2 == null) {
            return "断开";
        } else {
            if (p2 == 1) {
                return "连接中";
            } else {
                if (p2 == 2) {
                    return "已连接";
                } else {
                    if (p2 == 3) {
                        return "暂停";
                    } else {
                        return "未知";
                    }
                }
            }
        }
    }

    private String m(int p2)
    {
        if (p2 == 20) {
            return "5G";
        } else {
            switch (p2) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                    return "2G";
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                    return "3G";
                case 13:
                    return "4G";
                default:
                    return "未知";
            }
        }
    }

    private String n(int p3)
    {
        if (p3 == null) {
            return "移动网络";
        } else {
            if (p3 == 1) {
                return "WiFi";
            } else {
                if (p3 == 7) {
                    return "蓝牙";
                } else {
                    if (p3 == 9) {
                        return "以太网";
                    } else {
                        if (p3 == 17) {
                            return "VPN";
                        } else {
                            StringBuilder v0_3 = new StringBuilder();
                            v0_3.append("未知(");
                            v0_3.append(p3);
                            v0_3.append(")");
                            return v0_3.toString();
                        }
                    }
                }
            }
        }
    }

    private String o(int p3)
    {
        if (p3 == null) {
            return "电池";
        } else {
            if (p3 == 1) {
                return "交流电";
            } else {
                if (p3 == 2) {
                    return "USB";
                } else {
                    if (p3 == 4) {
                        return "无线充电";
                    } else {
                        StringBuilder v0_2 = new StringBuilder();
                        v0_2.append("未知(");
                        v0_2.append(p3);
                        v0_2.append(")");
                        return v0_2.toString();
                    }
                }
            }
        }
    }

    private String p(int p1)
    {
        switch (p1) {
            case 1:
                return "无SIM卡";
            case 2:
                return "需要PIN码";
            case 3:
                return "需要PUK码";
            case 4:
                return "网络锁定";
            case 5:
                return "就绪";
            case 6:
                return "未就绪";
            case 7:
                return "永久禁用";
            case 8:
                return "卡IO错误";
            case 9:
                return "卡受限";
            default:
                return "未知";
        }
    }

    private void q(Throwable p21)
    {
        String v2_0 = "==================== 崩溃报告结束 ====================\n";
        Class v3_0 = "=== 附加调试信息 ===\n";
        int v5_1 = "=== 异常堆栈信息 ===\n";
        int v6_2 = "=== 崩溃基本信息 ===\n";
        StringBuffer v13_1 = new StringBuffer();
        try {
            v13_1.append("=== 崩溃基本信息 ===\n");
            int v17 = "未知错误";
        } catch (String v0_26) {
            String v18 = "sqlite";
            Class v19 = com.yunke.helper.ui.mine.ProblemFeedbackActivity;
            v17 = 1;
            v13_1.append(v6_2);
            v13_1.append("基本信息收集失败: ");
            v6_2 = v0_26.getMessage();
            if (v6_2 == 0) {
                String v0_43 = v17;
            } else {
                v0_43 = v0_26.getMessage();
            }
            v13_1.append(v0_43);
            v13_1.append("\n\n");
            try {
                v13_1.append(this.b());
                try {
                    v13_1.append(this.c());
                    try {
                        v13_1.append(this.e());
                        try {
                            v13_1.append(this.a());
                            try {
                                v13_1.append(v5_1);
                                String v0_13 = new java.io.StringWriter();
                                v6_2 = new java.io.PrintWriter(v0_13);
                                p21.getClass();
                                String v7_0 = p21.getCause();
                            } catch (String v0_40) {
                                v2_0 = v18;
                                v3_0 = v19;
                                com.yunke.helper.utils.CrashLogUploadSyncManager.a.g(this.a, 1);
                                if (v13_1.length() <= 0) {
                                    String v4_4 = new StringBuilder();
                                    v4_4.append("崩溃发生，但信息收集完全失败。原始异常: ");
                                    v4_4.append(p21.toString());
                                    v4_4.append("\n");
                                    this.r(v4_4.toString());
                                } else {
                                    this.r(v13_1.toString());
                                }
                                String v4_8 = new android.content.Intent(this.a, v3_0);
                                v4_8.setFlags(268435456);
                                v4_8.putExtra(v2_0, v6_2);
                                this.a.startActivity(v4_8);
                                try {
                                    com.yunke.common.utils.a.b();
                                    com.blankj.utilcode.util.a.i();
                                } catch (Exception) {
                                }
                                android.os.Process.killProcess(android.os.Process.myPid());
                                throw v0_40;
                            }
                            while (v7_0 != null) {
                                v7_0 = v7_0.getCause();
                            }
                            v6_2.flush();
                            v6_2.close();
                            String v0_14 = v0_13.toString();
                            v6_2 = v0_14.contains("was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods");
                            try {
                                if (v0_14.contains("Room cannot verify the data integrity.")) {
                                    v6_2 = 1;
                                }
                            } catch (String v0_15) {
                                v13_1.append(v5_1);
                                v13_1.append("异常堆栈信息收集失败: ");
                                v5_1 = v0_15.getMessage();
                                if (v5_1 == 0) {
                                    String v0_16 = v17;
                                } else {
                                    v0_16 = v0_15.getMessage();
                                }
                                v13_1.append(v0_16);
                                v13_1.append("\n");
                                v13_1.append("原始异常: ");
                                v13_1.append(p21.toString());
                                v13_1.append("\n\n");
                                String v0_23;
                                v13_1.append(v3_0);
                                v13_1.append("错误类型: ");
                                v13_1.append(p21.getClass().getSimpleName());
                                v13_1.append("\n");
                                v13_1.append("错误消息: ");
                                if (p21.getMessage() == null) {
                                    v0_23 = "无";
                                } else {
                                    v0_23 = p21.getMessage();
                                }
                                String v0_25;
                                v13_1.append(v0_23);
                                v13_1.append("\n");
                                v13_1.append("数据库相关错误: ");
                                if (v6_2 == 0) {
                                    v0_25 = "否";
                                } else {
                                    v0_25 = "是";
                                }
                                v13_1.append(v0_25);
                                v13_1.append("\n");
                                v13_1.append("堆栈深度: ");
                                v13_1.append(p21.getStackTrace().length);
                                v13_1.append("\n");
                                v5_1 = "activity";
                                String v0_32 = ((android.app.ActivityManager) this.a.getSystemService("activity"));
                                if (v0_32 == null) {
                                    v13_1.append("任务栈信息获取失败: ActivityManager不可用\n");
                                    v13_1.append(v2_0);
                                    com.yunke.helper.utils.CrashLogUploadSyncManager.a.g(this.a, 1);
                                    if (v13_1.length() <= 0) {
                                        String v0_56 = new StringBuilder();
                                        v0_56.append("崩溃发生，但信息收集完全失败。原始异常: ");
                                        v0_56.append(p21.toString());
                                        v0_56.append("\n");
                                        this.r(v0_56.toString());
                                    } else {
                                        this.r(v13_1.toString());
                                    }
                                    String v0_60 = new android.content.Intent(this.a, v19);
                                    v0_60.setFlags(268435456);
                                    v0_60.putExtra(v18, v6_2);
                                    this.a.startActivity(v0_60);
                                    com.yunke.common.utils.a.b();
                                    com.blankj.utilcode.util.a.i();
                                    android.os.Process.killProcess(android.os.Process.myPid());
                                    return;
                                } else {
                                    v5_1 = 5;
                                    String v0_34 = v0_32.getRunningTasks(5);
                                    if (v0_34 != null) {
                                        v5_1 = v0_34.isEmpty();
                                        if (v5_1 == 0) {
                                            v13_1.append("当前任务栈: ");
                                            v5_1 = 0;
                                            while (v5_1 < Math.min(v0_34.size(), 3)) {
                                                String v7_12 = ((android.app.ActivityManager$RunningTaskInfo) v0_34.get(v5_1));
                                                if ((v7_12 != null) && (d3.b.a(v7_12) != null)) {
                                                    String v7_14 = d3.b.a(v7_12).getClassName();
                                                    if (v7_14 != null) {
                                                        v13_1.append(v7_14);
                                                        v13_1.append(" ");
                                                    }
                                                }
                                                v5_1++;
                                            }
                                            v13_1.append("\n");
                                        }
                                    }
                                    v13_1.append("当前任务栈: 无可用信息\n");
                                }
                            }
                            if (v0_14.contains("Migration didn\'t properly handle")) {
                                v6_2 = 1;
                            }
                            if (v0_14.contains("A migration from")) {
                                v6_2 = 1;
                            }
                            if (v0_14.contains("is less than last set version")) {
                                v6_2 = 1;
                            }
                            v13_1.append(v0_14);
                            v13_1.append("\n");
                        } catch (String v0_10) {
                            v13_1.append("=== 电池信息 ===\n");
                            v13_1.append("电池信息收集失败: ");
                            v6_2 = v0_10.getMessage();
                            if (v6_2 == 0) {
                                String v0_11 = v17;
                            } else {
                                v0_11 = v0_10.getMessage();
                            }
                            v13_1.append(v0_11);
                            v13_1.append("\n\n");
                        }
                    } catch (String v0_7) {
                        v13_1.append("=== 网络状态信息 ===\n");
                        v13_1.append("网络信息收集失败: ");
                        v6_2 = v0_7.getMessage();
                        if (v6_2 == 0) {
                            String v0_8 = v17;
                        } else {
                            v0_8 = v0_7.getMessage();
                        }
                        v13_1.append(v0_8);
                        v13_1.append("\n\n");
                    }
                } catch (String v0_4) {
                    v13_1.append("=== 内存和存储信息 ===\n");
                    v13_1.append("内存信息收集失败: ");
                    v6_2 = v0_4.getMessage();
                    if (v6_2 == 0) {
                        String v0_5 = v17;
                    } else {
                        v0_5 = v0_4.getMessage();
                    }
                    v13_1.append(v0_5);
                    v13_1.append("\n\n");
                }
            } catch (String v0_1) {
                v13_1.append("=== 设备信息 ===\n");
                v13_1.append("设备信息收集失败: ");
                v6_2 = v0_1.getMessage();
                if (v6_2 == 0) {
                    String v0_2 = v17;
                } else {
                    v0_2 = v0_1.getMessage();
                }
                v13_1.append(v0_2);
                v13_1.append("\n\n");
            }
        } catch (String v0_42) {
            v2_0 = v18;
            v3_0 = v19;
            v6_2 = 0;
            v13_1.append("崩溃信息收集过程中发生严重错误: ");
            if (v0_42.getMessage() == null) {
                int v11_2 = v17;
            } else {
                v11_2 = v0_42.getMessage();
            }
            v13_1.append(v11_2);
            v13_1.append("\n");
            v13_1.append("原始异常: ");
            v13_1.append(p21.toString());
            v13_1.append("\n");
            com.yunke.helper.utils.CrashLogUploadSyncManager.a.g(this.a, 1);
            if (v13_1.length() <= 0) {
                String v0_48 = new StringBuilder();
                v0_48.append("崩溃发生，但信息收集完全失败。原始异常: ");
                v0_48.append(p21.toString());
                v0_48.append("\n");
                this.r(v0_48.toString());
            } else {
                this.r(v13_1.toString());
            }
            String v0_52 = new android.content.Intent(this.a, v3_0);
            v0_52.setFlags(268435456);
            v0_52.putExtra(v2_0, v6_2);
            this.a.startActivity(v0_52);
            com.yunke.common.utils.a.b();
        } catch (String v0_40) {
            v2_0 = v18;
            v3_0 = v19;
            v6_2 = 0;
        } catch (String v0_42) {
            v6_2 = 0;
            v2_0 = v18;
            v3_0 = v19;
        } catch (Exception) {
        }
        int v14_2 = this.a.getPackageManager().getPackageInfo(this.a.getPackageName(), 1);
        if (v14_2 == 0) {
            v18 = "sqlite";
            v19 = com.yunke.helper.ui.mine.ProblemFeedbackActivity;
        } else {
            int v11_8 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new java.util.Date());
            String v15_6 = this.a.getPackageName();
            v18 = "sqlite";
            String v7_17 = new StringBuilder();
            v19 = com.yunke.helper.ui.mine.ProblemFeedbackActivity;
            v7_17.append(v14_2.versionName);
            v7_17.append("");
            String v7_18 = v7_17.toString();
            android.content.ComponentName v8_4 = new StringBuilder();
            v8_4.append(v14_2.versionCode);
            v8_4.append("");
            String v0_63 = v8_4.toString();
            v13_1.append("崩溃时间: ");
            v13_1.append(v11_8);
            v13_1.append("\n");
            v13_1.append("应用包名: ");
            v13_1.append(v15_6);
            v13_1.append("\n");
            v13_1.append("应用版本名: ");
            v13_1.append(v7_18);
            v13_1.append("\n");
            v13_1.append("应用版本号: ");
            v13_1.append(v0_63);
            v13_1.append("\n");
            v13_1.append("崩溃线程: ");
            v13_1.append(Thread.currentThread().getName());
            v13_1.append("\n");
            v13_1.append("崩溃线程ID: ");
            v13_1.append(Thread.currentThread().getId());
            v13_1.append("\n");
        }
        v13_1.append("\n");
    }

    private String r(String p5)
    {
        String v0_4 = new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date());
        String v1_8 = new StringBuilder();
        v1_8.append("yunke-helper-crash-");
        v1_8.append(v0_4);
        v1_8.append(".log");
        String v0_2 = v1_8.toString();
        if (android.os.Environment.getExternalStorageState().equals("mounted")) {
            String v1_3 = this.l();
            java.io.FileOutputStream v2_2 = new java.io.File(v1_3);
            if (!v2_2.exists()) {
                v2_2.mkdirs();
            }
            int v3_2 = new StringBuilder();
            v3_2.append(v1_3);
            v3_2.append(v0_2);
            java.io.FileOutputStream v2_4 = new java.io.FileOutputStream(v3_2.toString(), 1);
            v2_4.write(p5.getBytes());
            v2_4.flush();
            v2_4.close();
        }
        return v0_2;
    }

    public String l()
    {
        String v0_1 = new StringBuilder();
        v0_1.append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath());
        String v1_2 = java.io.File.separator;
        v0_1.append(v1_2);
        v0_1.append("Android");
        v0_1.append(v1_2);
        v0_1.append("yunke");
        v0_1.append(v1_2);
        v0_1.append("com.yunke.info");
        v0_1.append(v1_2);
        v0_1.append("yunke_helper_crash");
        v0_1.append(v1_2);
        return v0_1.toString();
    }

    public void uncaughtException(Thread p1, Throwable p2)
    {
        this.q(p2);
        return;
    }
}
