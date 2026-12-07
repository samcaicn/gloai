package com.yunke.lib_common.util;
public final class NetworkQualityMonitor {
    private static final long ALERT_COOLDOWN_MS = 3600000;
    private static final int CONSECUTIVE_POOR_THRESHOLD = 3;
    public static final com.yunke.lib_common.util.NetworkQualityMonitor INSTANCE = None;
    private static final long PING_INTERVAL = 5000;
    private static final String TAG = "NetworkQualityMonitor";
    private static final kotlinx.coroutines.flow.MutableStateFlow _networkQuality;
    private static final kotlinx.coroutines.flow.MutableSharedFlow _poorQualityAlert;
    private static android.content.Context appContext;
    private static int consecutivePoorCount;
    private static long lastAlertTimeMs;
    private static boolean lastLatencyNormal;
    private static android.net.ConnectivityManager$NetworkCallback networkCallback;
    private static final kotlinx.coroutines.flow.StateFlow networkQuality;
    private static kotlinx.coroutines.Job pingJob;
    private static final kotlinx.coroutines.flow.SharedFlow poorQualityAlert;
    private static kotlinx.coroutines.CoroutineScope scope;

    static NetworkQualityMonitor()
    {
        com.yunke.lib_common.util.NetworkQualityMonitor.INSTANCE = new com.yunke.lib_common.util.NetworkQualityMonitor();
        kotlinx.coroutines.flow.SharedFlow v0_2 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(new com.yunke.lib_common.util.NetworkQualityInfo(0, 0, 0, 0, 0, 31, 0));
        com.yunke.lib_common.util.NetworkQualityMonitor._networkQuality = v0_2;
        com.yunke.lib_common.util.NetworkQualityMonitor.networkQuality = kotlinx.coroutines.flow.FlowKt.asStateFlow(v0_2);
        kotlinx.coroutines.flow.SharedFlow v0_5 = kotlinx.coroutines.flow.SharedFlowKt.MutableSharedFlow$default(0, 1, 0, 5, 0);
        com.yunke.lib_common.util.NetworkQualityMonitor._poorQualityAlert = v0_5;
        com.yunke.lib_common.util.NetworkQualityMonitor.poorQualityAlert = kotlinx.coroutines.flow.FlowKt.asSharedFlow(v0_5);
        com.yunke.lib_common.util.NetworkQualityMonitor.lastLatencyNormal = 1;
        return;
    }

    private NetworkQualityMonitor()
    {
        return;
    }

    public static final synthetic kotlinx.coroutines.CoroutineScope access$getScope$p()
    {
        return com.yunke.lib_common.util.NetworkQualityMonitor.scope;
    }

    public static final synthetic kotlinx.coroutines.flow.MutableStateFlow access$get_networkQuality$p()
    {
        return com.yunke.lib_common.util.NetworkQualityMonitor._networkQuality;
    }

    public static final synthetic void access$updateNetworkQuality(com.yunke.lib_common.util.NetworkQualityMonitor p0)
    {
        p0.updateNetworkQuality();
        return;
    }

    private final com.yunke.lib_common.util.NetworkQuality determineQuality(String p1, int p2, long p3)
    {
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(p1, "WiFi")) || (p2 == 0)) {
            if (p3 >= 0) {
                if (p3 >= 50) {
                    if (p3 >= 100) {
                        if (p3 >= 200) {
                            return com.yunke.lib_common.util.NetworkQuality.POOR;
                        } else {
                            return com.yunke.lib_common.util.NetworkQuality.FAIR;
                        }
                    } else {
                        return com.yunke.lib_common.util.NetworkQuality.GOOD;
                    }
                } else {
                    return com.yunke.lib_common.util.NetworkQuality.EXCELLENT;
                }
            } else {
                return com.yunke.lib_common.util.NetworkQuality.POOR;
            }
        } else {
            if (p2 <= -50) {
                if (p2 <= -65) {
                    if (p2 <= -75) {
                        return com.yunke.lib_common.util.NetworkQuality.POOR;
                    } else {
                        return com.yunke.lib_common.util.NetworkQuality.FAIR;
                    }
                } else {
                    return com.yunke.lib_common.util.NetworkQuality.GOOD;
                }
            } else {
                return com.yunke.lib_common.util.NetworkQuality.EXCELLENT;
            }
        }
    }

    private final String getLocalIpAddress()
    {
        try {
            String v0_0 = java.net.NetworkInterface.getNetworkInterfaces();
        } catch (Exception) {
            return "";
        }
        if (v0_0 != null) {
            String v0_2 = kotlin.collections.CollectionsKt.iterator(v0_0);
            while (v0_2.hasNext()) {
                java.util.Iterator v1_2 = ((java.net.NetworkInterface) v0_2.next()).getInetAddresses();
                v1_2.getClass();
                java.util.Iterator v1_3 = kotlin.collections.CollectionsKt.iterator(v1_2);
                while (v1_3.hasNext()) {
                    java.net.Inet4Address v2_2 = ((java.net.InetAddress) v1_3.next());
                    if ((!v2_2.isLoopbackAddress()) && ((v2_2 instanceof java.net.Inet4Address))) {
                        String v0_1 = ((java.net.Inet4Address) v2_2).getHostAddress();
                        if (v0_1 != null) {
                            return v0_1;
                        } else {
                            return "";
                        }
                    }
                }
            }
            return "";
        } else {
            return "";
        }
    }

    private final String getMobileNetworkType(android.content.Context p2)
    {
        this = "Mobile";
        try {
            int v2_3;
            int v2_2 = p2.getSystemService("phone");
        } catch (Exception) {
            return this;
        }
        if (!(v2_2 instanceof android.telephony.TelephonyManager)) {
            v2_3 = 0;
        } else {
            v2_3 = ((android.telephony.TelephonyManager) v2_2);
        }
        if (v2_3 != 0) {
            int v2_1 = v2_3.getDataNetworkType();
            if (v2_1 != 12) {
                if (v2_1 == 13) {
                    this = "4G";
                    return "4G";
                } else {
                    if (v2_1 != 15) {
                        if (v2_1 == 20) {
                            this = "5G";
                            return "5G";
                        } else {
                            switch (v2_1) {
                                case 1:
                                case 2:
                                case 4:
                                case 7:
                                    this = "2G";
                                    return "2G";
                                case 3:
                                case 5:
                                case 6:
                                case 8:
                                case 9:
                                case 10:
                                    break;
                                case 3:
                                case 5:
                                case 6:
                                case 8:
                                case 9:
                                case 10:
                                    break;
                                case 3:
                                case 5:
                                case 6:
                                case 8:
                                case 9:
                                case 10:
                                    break;
                                case 3:
                                case 5:
                                case 6:
                                case 8:
                                case 9:
                                case 10:
                                    break;
                                case 3:
                                case 5:
                                case 6:
                                case 8:
                                case 9:
                                case 10:
                                    break;
                                case 3:
                                case 5:
                                case 6:
                                case 8:
                                case 9:
                                case 10:
                                    break;
                                default:
                                    return "Mobile";
                            }
                        }
                    }
                }
            }
            this = "3G";
            return this;
        } else {
            return "Mobile";
        }
    }

    private final String getNetworkType(android.content.Context p4)
    {
        try {
            android.net.NetworkCapabilities v1_3;
            android.net.NetworkCapabilities v1_2 = p4.getSystemService("connectivity");
        } catch (Exception) {
            return "";
        }
        if (!(v1_2 instanceof android.net.ConnectivityManager)) {
            v1_3 = 0;
        } else {
            v1_3 = ((android.net.ConnectivityManager) v1_2);
        }
        if (v1_3 != null) {
            boolean v2_0 = v1_3.getActiveNetwork();
            if (v2_0) {
                android.net.NetworkCapabilities v1_1 = v1_3.getNetworkCapabilities(v2_0);
                if (v1_1 != null) {
                    if (!v1_1.hasTransport(1)) {
                        if (!v1_1.hasTransport(0)) {
                            if (!v1_1.hasTransport(3)) {
                                return "Other";
                            } else {
                                return "Ethernet";
                            }
                        } else {
                            return this.getMobileNetworkType(p4);
                        }
                    } else {
                        return "WiFi";
                    }
                } else {
                    return "";
                }
            } else {
                return "";
            }
        } else {
            return "";
        }
    }

    private final int getWifiSignal(android.content.Context p2)
    {
        this = 0;
        try {
            android.net.wifi.WifiInfo v2_4;
            android.net.wifi.WifiInfo v2_3 = p2.getApplicationContext().getSystemService("wifi");
        } catch (Exception) {
            return this;
        }
        if (!(v2_3 instanceof android.net.wifi.WifiManager)) {
            v2_4 = 0;
        } else {
            v2_4 = ((android.net.wifi.WifiManager) v2_3);
        }
        if (v2_4 != null) {
            android.net.wifi.WifiInfo v2_1 = v2_4.getConnectionInfo();
            if ((v2_1 == null) || (v2_1.getRssi() == 0)) {
                return this;
            } else {
                this = v2_1.getRssi();
                return this;
            }
        } else {
            return 0;
        }
    }

    private final long measureLatency()
    {
        try {
            long v2 = System.currentTimeMillis();
            int v6_2 = Runtime.getRuntime().exec("/system/bin/ping -c 1 -W 2 223.5.5.5").waitFor();
            long v4_0 = System.currentTimeMillis();
        } catch (Exception) {
            return -1;
        }
        if (v6_2 != 0) {
            return -1;
        } else {
            return (v4_0 - v2);
        }
    }

    private final void registerNetworkCallback()
    {
        String v3_0 = com.yunke.lib_common.util.NetworkQualityMonitor.appContext;
        if (v3_0 != null) {
            String v3_4;
            String v3_3 = v3_0.getSystemService("connectivity");
            if (!(v3_3 instanceof android.net.ConnectivityManager)) {
                v3_4 = 0;
            } else {
                v3_4 = ((android.net.ConnectivityManager) v3_3);
            }
            if (v3_4 != null) {
                String v0_1 = new com.yunke.lib_common.util.NetworkQualityMonitor$registerNetworkCallback$callback$1();
                com.yunke.lib_common.util.NetworkQualityMonitor.networkCallback = v0_1;
                try {
                    v3_4.registerNetworkCallback(new android.net.NetworkRequest$Builder().addCapability(12).build(), v0_1);
                    return;
                } catch (String v3_1) {
                    ec4.n("registerNetworkCallback failed: ", v3_1.getMessage(), "NetworkQualityMonitor");
                    return;
                }
            }
        }
        return;
    }

    private final void startPingLoop()
    {
        kotlinx.coroutines.CoroutineScope v0 = com.yunke.lib_common.util.NetworkQualityMonitor.scope;
        this = 0;
        if (v0 != null) {
            this = kotlinx.coroutines.BuildersKt.launch$default(v0, 0, 0, new com.yunke.lib_common.util.NetworkQualityMonitor$startPingLoop$1(0), 3, 0);
        }
        com.yunke.lib_common.util.NetworkQualityMonitor.pingJob = this;
        return;
    }

    private final void unregisterNetworkCallback()
    {
        String v3_0 = com.yunke.lib_common.util.NetworkQualityMonitor.appContext;
        if (v3_0 != null) {
            String v0_1 = com.yunke.lib_common.util.NetworkQualityMonitor.networkCallback;
            if (v0_1 != null) {
                String v3_1;
                String v3_4 = v3_0.getSystemService("connectivity");
                if (!(v3_4 instanceof android.net.ConnectivityManager)) {
                    v3_1 = 0;
                } else {
                    v3_1 = ((android.net.ConnectivityManager) v3_4);
                }
                if (v3_1 == null) {
                    com.yunke.lib_common.util.NetworkQualityMonitor.networkCallback = 0;
                    return;
                } else {
                    v3_1.unregisterNetworkCallback(v0_1);
                    com.yunke.lib_common.util.NetworkQualityMonitor.networkCallback = 0;
                    return;
                }
            }
        }
        return;
    }

    private final void updateNetworkQuality()
    {
        int v0_0 = com.yunke.lib_common.util.NetworkQualityMonitor.appContext;
        if (v0_0 != 0) {
            long v2_1 = this.getNetworkType(v0_0);
            if (v2_1.length() != 0) {
                kotlinx.coroutines.flow.MutableSharedFlow v4_0;
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_1, "WiFi")) {
                    v4_0 = 0;
                } else {
                    v4_0 = this.getWifiSignal(v0_0);
                }
                int v9_4;
                int v5_0 = this.measureLatency();
                com.yunke.lib_common.util.NetworkQualityInfo v1_1 = new com.yunke.lib_common.util.NetworkQualityInfo(v2_1, this.determineQuality(v2_1, v4_0, v5_0), v4_0, v5_0, this.getLocalIpAddress());
                com.yunke.lib_common.util.NetworkQualityMonitor._networkQuality.setValue(v1_1);
                if ((v5_0 >= 0) && (v5_0 < 200)) {
                    v9_4 = 0;
                } else {
                    v9_4 = 1;
                }
                if (v9_4 == 0) {
                    com.yunke.lib_common.util.NetworkQualityMonitor.consecutivePoorCount = 0;
                } else {
                    com.yunke.lib_common.util.NetworkQualityMonitor.consecutivePoorCount = (com.yunke.lib_common.util.NetworkQualityMonitor.consecutivePoorCount + 1);
                    long v2_5 = System.currentTimeMillis();
                    if ((com.yunke.lib_common.util.NetworkQualityMonitor.consecutivePoorCount >= 3) && ((v2_5 - com.yunke.lib_common.util.NetworkQualityMonitor.lastAlertTimeMs) >= 3600000)) {
                        com.yunke.lib_common.util.NetworkQualityMonitor._poorQualityAlert.tryEmit(v1_1);
                        com.yunke.lib_common.util.NetworkQualityMonitor.lastAlertTimeMs = v2_5;
                    }
                }
                com.yunke.lib_common.util.NetworkQualityMonitor.lastLatencyNormal = (v9_4 ^ 1);
                return;
            } else {
                com.yunke.lib_common.util.NetworkQualityMonitor._networkQuality.setValue(new com.yunke.lib_common.util.NetworkQualityInfo("", com.yunke.lib_common.util.NetworkQuality.NO_NETWORK, 0, -1, ""));
                return;
            }
        } else {
            return;
        }
    }

    public final kotlinx.coroutines.flow.StateFlow getNetworkQuality()
    {
        return com.yunke.lib_common.util.NetworkQualityMonitor.networkQuality;
    }

    public final kotlinx.coroutines.flow.SharedFlow getPoorQualityAlert()
    {
        return com.yunke.lib_common.util.NetworkQualityMonitor.poorQualityAlert;
    }

    public final void start(android.content.Context p8)
    {
        p8.getClass();
        if (com.yunke.lib_common.util.NetworkQualityMonitor.scope == null) {
            com.yunke.lib_common.util.NetworkQualityMonitor.appContext = p8.getApplicationContext();
            com.yunke.lib_common.util.NetworkQualityMonitor.scope = ax3.y(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0));
            this.registerNetworkCallback();
            this.startPingLoop();
            kotlinx.coroutines.CoroutineScope v1 = com.yunke.lib_common.util.NetworkQualityMonitor.scope;
            if (v1 != null) {
                kotlinx.coroutines.BuildersKt.launch$default(v1, 0, 0, new com.yunke.lib_common.util.NetworkQualityMonitor$start$1(0), 3, 0);
            }
        }
        return;
    }

    public final void stop()
    {
        this.unregisterNetworkCallback();
        int v2_1 = com.yunke.lib_common.util.NetworkQualityMonitor.pingJob;
        if (v2_1 != 0) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v2_1, 0, 1, 0);
        }
        com.yunke.lib_common.util.NetworkQualityMonitor.pingJob = 0;
        int v2_3 = com.yunke.lib_common.util.NetworkQualityMonitor.scope;
        if (v2_3 != 0) {
            kotlinx.coroutines.CoroutineScopeKt.cancel$default(v2_3, 0, 1, 0);
        }
        com.yunke.lib_common.util.NetworkQualityMonitor.scope = 0;
        com.yunke.lib_common.util.NetworkQualityMonitor.appContext = 0;
        com.yunke.lib_common.util.NetworkQualityMonitor.lastLatencyNormal = 1;
        com.yunke.lib_common.util.NetworkQualityMonitor.consecutivePoorCount = 0;
        com.yunke.lib_common.util.NetworkQualityMonitor.lastAlertTimeMs = 0;
        return;
    }
}
