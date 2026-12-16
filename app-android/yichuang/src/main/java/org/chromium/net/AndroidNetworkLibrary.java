package org.chromium.net;

import WV.A10;
import WV.AbstractC0721ah;
import WV.HU;
import WV.K2;
import WV.L1;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.TrafficStats;
import android.net.TransportInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.security.NetworkSecurityPolicy;
import android.telephony.TelephonyManager;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.URLConnection;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Locale;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AndroidNetworkLibrary {
    public static Boolean a;
    public static Boolean b;

    public static DnsStatus a(Network network) {
        ConnectivityManager connectivityManager;
        boolean z;
        if (a == null) {
            if (K2.a(AbstractC0721ah.a, "android.permission.ACCESS_NETWORK_STATE", Process.myPid(), Process.myUid()) == 0) {
                z = true;
            } else {
                z = false;
            }
            a = Boolean.valueOf(z);
        }
        if (a.booleanValue() && (connectivityManager = (ConnectivityManager) AbstractC0721ah.a.getSystemService("connectivity")) != null) {
            if (network == null) {
                network = connectivityManager.getActiveNetwork();
            }
            if (network != null) {
                try {
                    LinkProperties linkProperties = connectivityManager.getLinkProperties(network);
                    if (linkProperties != null) {
                        return new DnsStatus(linkProperties.getDnsServers(), linkProperties.isPrivateDnsActive(), linkProperties.getPrivateDnsServerName(), linkProperties.getDomains());
                    }
                    return null;
                } catch (RuntimeException unused) {
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public static void addTestRootCertificate(byte[] bArr) {
        X509Certificate c = A10.c(bArr);
        synchronized (A10.j) {
            A10.f();
            KeyStore keyStore = A10.e;
            keyStore.setCertificateEntry("root_cert_" + Integer.toString(keyStore.size()), c);
            A10.f();
            A10.d = A10.d(A10.e);
        }
    }

    public static WifiInfo b() {
        TransportInfo transportInfo;
        if (c()) {
            if (Build.VERSION.SDK_INT >= 31) {
                ConnectivityManager connectivityManager = (ConnectivityManager) AbstractC0721ah.a.getSystemService("connectivity");
                for (Network network : connectivityManager.getAllNetworks()) {
                    NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                    if (networkCapabilities != null && networkCapabilities.hasTransport(1) && (transportInfo = networkCapabilities.getTransportInfo()) != null && (transportInfo instanceof WifiInfo)) {
                        return (WifiInfo) transportInfo;
                    }
                }
                return null;
            }
            return ((WifiManager) AbstractC0721ah.a.getSystemService("wifi")).getConnectionInfo();
        }
        Intent c = AbstractC0721ah.c(AbstractC0721ah.a, null, new IntentFilter("android.net.wifi.STATE_CHANGE"));
        if (c == null) {
            return null;
        }
        return (WifiInfo) c.getParcelableExtra("wifiInfo");
    }

    public static boolean c() {
        boolean z;
        if (b == null) {
            if (K2.a(AbstractC0721ah.a, "android.permission.ACCESS_WIFI_STATE", Process.myPid(), Process.myUid()) == 0) {
                z = true;
            } else {
                z = false;
            }
            b = Boolean.valueOf(z);
        }
        return b.booleanValue();
    }

    public static void clearTestRootCertificates() {
        synchronized (A10.j) {
            A10.f();
            try {
                A10.e.load(null);
                A10.f();
                A10.d = A10.d(A10.e);
            } catch (IOException unused) {
            }
        }
    }

    public static DnsStatus getCurrentDnsStatus() {
        return a(null);
    }

    public static DnsStatus getDnsStatusForNetwork(long j) {
        try {
            return a(Network.fromNetworkHandle(j));
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static boolean getIsCaptivePortal() {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManager = (ConnectivityManager) AbstractC0721ah.a.getSystemService("connectivity");
        if (connectivityManager == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null || !networkCapabilities.hasCapability(17)) {
            return false;
        }
        return true;
    }

    public static boolean getIsRoaming() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) AbstractC0721ah.a.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            return false;
        }
        return activeNetworkInfo.isRoaming();
    }

    public static String getMimeTypeFromExtension(String str) {
        return URLConnection.guessContentTypeFromName("foo." + str);
    }

    public static String getNetworkOperator() {
        TelephonyManager telephonyManager = (TelephonyManager) AbstractC0721ah.a.getSystemService("phone");
        if (telephonyManager == null) {
            return "";
        }
        return telephonyManager.getNetworkOperator();
    }

    public static byte[][] getUserAddedRoots() {
        ArrayList arrayList = new ArrayList();
        Object obj = A10.j;
        synchronized (obj) {
            try {
                synchronized (obj) {
                    A10.e();
                }
            } catch (KeyStoreException | NoSuchAlgorithmException | CertificateException unused) {
                return new byte[0];
            }
        }
        KeyStore keyStore = A10.f;
        if (keyStore == null) {
            return new byte[0];
        }
        try {
            Enumeration<String> aliases = keyStore.aliases();
            while (aliases.hasMoreElements()) {
                String nextElement = aliases.nextElement();
                if (nextElement.startsWith("user:")) {
                    try {
                        Certificate certificate = A10.f.getCertificate(nextElement);
                        if (!(certificate instanceof X509Certificate)) {
                            Log.w("cr_X509Util", "alias: " + nextElement + " is not a X509 Cert, skipping");
                        } else {
                            arrayList.add(((X509Certificate) certificate).getEncoded());
                        }
                    } catch (KeyStoreException e) {
                        Log.e("cr_X509Util", String.format(Locale.US, "Error reading cert with alias %s, error: %s", nextElement), e);
                    } catch (CertificateEncodingException e2) {
                        Log.e("cr_X509Util", String.format(Locale.US, "Error encoding cert with alias %s, error: %s", nextElement), e2);
                    }
                }
            }
            return (byte[][]) arrayList.toArray(new byte[0]);
        } catch (KeyStoreException e3) {
            Log.e("cr_X509Util", "Error reading cert aliases: %s", e3);
            return new byte[0];
        }
    }

    public static String getWifiSSID() {
        String ssid;
        WifiInfo b2 = b();
        if (b2 != null && (ssid = b2.getSSID()) != null && !ssid.equals("<unknown ssid>")) {
            return ssid;
        }
        return "";
    }

    public static int getWifiSignalLevel(int i) {
        int intExtra;
        int calculateSignalLevel;
        Context context = AbstractC0721ah.a;
        if (context == null || context.getContentResolver() == null) {
            return -1;
        }
        if (c()) {
            WifiInfo b2 = b();
            if (b2 == null) {
                return -1;
            }
            intExtra = b2.getRssi();
        } else {
            try {
                Intent c = AbstractC0721ah.c(AbstractC0721ah.a, null, new IntentFilter("android.net.wifi.RSSI_CHANGED"));
                if (c == null) {
                    return -1;
                }
                intExtra = c.getIntExtra("newRssi", Integer.MIN_VALUE);
            } catch (IllegalArgumentException unused) {
            }
        }
        if (intExtra == Integer.MIN_VALUE || (calculateSignalLevel = WifiManager.calculateSignalLevel(intExtra, i)) < 0 || calculateSignalLevel >= i) {
            return -1;
        }
        return calculateSignalLevel;
    }

    public static boolean haveOnlyLoopbackAddresses() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces == null) {
                return false;
            }
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface nextElement = networkInterfaces.nextElement();
                try {
                    if (nextElement.isUp() && !nextElement.isLoopback()) {
                        return false;
                    }
                } catch (SocketException unused) {
                }
            }
            return true;
        } catch (Exception e) {
            Log.w("AndroidNetworkLibrary", "could not get network interfaces: ".concat(String.valueOf(e)));
            return false;
        }
    }

    public static boolean isCleartextPermitted(String str) {
        try {
            return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
        } catch (IllegalArgumentException unused) {
            return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted();
        }
    }

    public static boolean reportBadDefaultNetwork() {
        ConnectivityManager connectivityManager = (ConnectivityManager) AbstractC0721ah.a.getSystemService("connectivity");
        if (connectivityManager == null) {
            return false;
        }
        connectivityManager.reportNetworkConnectivity(null, false);
        return true;
    }

    public static void tagSocket(int i, int i2, int i3) {
        int threadStatsTag = TrafficStats.getThreadStatsTag();
        if (i3 != threadStatsTag) {
            TrafficStats.setThreadStatsTag(i3);
        }
        if (i2 != -1) {
            try {
                HU.a.invoke(null, Integer.valueOf(i2));
            } catch (IllegalAccessException e) {
                throw new RuntimeException("TrafficStats.setThreadStatsUid failed", e);
            } catch (InvocationTargetException e2) {
                throw new RuntimeException("TrafficStats.setThreadStatsUid failed", e2);
            }
        }
        ParcelFileDescriptor adoptFd = ParcelFileDescriptor.adoptFd(i);
        L1 l1 = new L1(adoptFd.getFileDescriptor());
        TrafficStats.tagSocket(l1);
        l1.close();
        adoptFd.detachFd();
        if (i3 != threadStatsTag) {
            TrafficStats.setThreadStatsTag(threadStatsTag);
        }
        if (i2 != -1) {
            try {
                HU.b.invoke(null, null);
            } catch (IllegalAccessException e3) {
                throw new RuntimeException("TrafficStats.clearThreadStatsUid failed", e3);
            } catch (InvocationTargetException e4) {
                throw new RuntimeException("TrafficStats.clearThreadStatsUid failed", e4);
            }
        }
    }

    public static AndroidCertVerifyResult verifyServerCertificates(byte[][] bArr, String str, String str2, byte[] bArr2, byte[] bArr3) {
        try {
            return A10.i(bArr, str, str2, bArr2, bArr3);
        } catch (IllegalArgumentException unused) {
            return new AndroidCertVerifyResult(-1);
        } catch (KeyStoreException unused2) {
            return new AndroidCertVerifyResult(-1);
        } catch (NoSuchAlgorithmException unused3) {
            return new AndroidCertVerifyResult(-1);
        }
    }
}
