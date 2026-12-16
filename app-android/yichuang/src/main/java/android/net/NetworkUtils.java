package android.net;

import android.net.DnsResolver;
import android.net.connectivity.android.net.TcpRepairWindow;
import android.net.connectivity.com.android.net.module.util.Inet4AddressUtils;
import android.system.ErrnoException;
import android.util.Log;
import android.util.Pair;
import java.io.FileDescriptor;
import java.math.BigInteger;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.Locale;
import java.util.TreeSet;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class NetworkUtils {
    private static final String TAG = "NetworkUtils";

    public static native void attachDropAllBPFFilter(FileDescriptor fileDescriptor) throws SocketException;

    @Deprecated
    public static native boolean bindProcessToNetworkForHostResolution(int i);

    private static native boolean bindProcessToNetworkHandle(long j);

    private static native int bindSocketToNetworkHandle(FileDescriptor fileDescriptor, long j);

    public static native void detachBPFFilter(FileDescriptor fileDescriptor) throws SocketException;

    private static native long getBoundNetworkHandleForProcess();

    public static native Network getDnsNetwork() throws ErrnoException;

    public static native TcpRepairWindow getTcpRepairWindow(FileDescriptor fileDescriptor) throws ErrnoException;

    public static native boolean isKernel64Bit();

    public static native boolean isKernelX86();

    public static native void resNetworkCancel(FileDescriptor fileDescriptor);

    private static native FileDescriptor resNetworkQuery(long j, String str, int i, int i2, int i3) throws ErrnoException;

    public static native DnsResolver.DnsResponse resNetworkResult(FileDescriptor fileDescriptor) throws ErrnoException;

    private static native FileDescriptor resNetworkSend(long j, byte[] bArr, int i, int i2) throws ErrnoException;

    public static native void setsockoptBytes(FileDescriptor fileDescriptor, int i, int i2, byte[] bArr) throws ErrnoException;

    static {
        System.loadLibrary("framework-connectivity-jni");
    }

    public static boolean bindProcessToNetwork(int netId) {
        return bindProcessToNetworkHandle(new Network(netId).getNetworkHandle());
    }

    public static int getBoundNetworkForProcess() {
        long netHandle = getBoundNetworkHandleForProcess();
        if (netHandle == 0) {
            return 0;
        }
        return Network.fromNetworkHandle(netHandle).getNetId();
    }

    public static int bindSocketToNetwork(FileDescriptor fd, int netId) {
        return bindSocketToNetworkHandle(fd, new Network(netId).getNetworkHandle());
    }

    public static boolean queryUserAccess(int uid, int netId) {
        return false;
    }

    public static FileDescriptor resNetworkSend(int netId, byte[] msg, int msglen, int flags) throws ErrnoException {
        return resNetworkSend(new Network(netId).getNetworkHandle(), msg, msglen, flags);
    }

    public static FileDescriptor resNetworkQuery(int netId, String dname, int nsClass, int nsType, int flags) throws ErrnoException {
        return resNetworkQuery(new Network(netId).getNetworkHandle(), dname, nsClass, nsType, flags);
    }

    @Deprecated
    public static InetAddress intToInetAddress(int hostAddress) {
        return Inet4AddressUtils.intToInet4AddressHTL(hostAddress);
    }

    @Deprecated
    public static int inetAddressToInt(Inet4Address inetAddr) throws IllegalArgumentException {
        return Inet4AddressUtils.inet4AddressToIntHTL(inetAddr);
    }

    @Deprecated
    public static int prefixLengthToNetmaskInt(int prefixLength) throws IllegalArgumentException {
        return Inet4AddressUtils.prefixLengthToV4NetmaskIntHTL(prefixLength);
    }

    public static int netmaskIntToPrefixLength(int netmask) {
        return Integer.bitCount(netmask);
    }

    @Deprecated
    public static int netmaskToPrefixLength(Inet4Address netmask) {
        return Inet4AddressUtils.netmaskToPrefixLength(netmask);
    }

    @Deprecated
    public static InetAddress numericToInetAddress(String addrString) throws IllegalArgumentException {
        return InetAddresses.parseNumericAddress(addrString);
    }

    public static int getImplicitNetmask(Inet4Address address) {
        return Inet4AddressUtils.getImplicitNetmask(address);
    }

    public static Pair<InetAddress, Integer> parseIpAndMask(String ipAndMaskString) {
        InetAddress address = null;
        int prefixLength = -1;
        try {
            String[] pieces = ipAndMaskString.split("/", 2);
            prefixLength = Integer.parseInt(pieces[1]);
            address = InetAddresses.parseNumericAddress(pieces[0]);
        } catch (ArrayIndexOutOfBoundsException e) {
        } catch (NumberFormatException e2) {
        } catch (IllegalArgumentException e3) {
        } catch (NullPointerException e4) {
        }
        if (address == null || prefixLength == -1) {
            throw new IllegalArgumentException("Invalid IP address and mask " + ipAndMaskString);
        }
        return new Pair<>(address, Integer.valueOf(prefixLength));
    }

    @Deprecated
    public static Pair<InetAddress, Integer> legacyParseIpAndMask(String ipAndMaskString) {
        String[] pieces;
        InetAddress address = null;
        int prefixLength = -1;
        try {
            pieces = ipAndMaskString.split("/", 2);
            prefixLength = Integer.parseInt(pieces[1]);
        } catch (ArrayIndexOutOfBoundsException e) {
        } catch (IllegalArgumentException e2) {
        } catch (NullPointerException e3) {
        } catch (NumberFormatException e4) {
        } catch (UnknownHostException e5) {
        }
        if (pieces[0] != null && !pieces[0].isEmpty()) {
            if (pieces[0].startsWith("[") && pieces[0].endsWith("]") && pieces[0].indexOf(58) != -1) {
                pieces[0] = pieces[0].substring(1, pieces[0].length() - 1);
            }
            address = InetAddresses.parseNumericAddress(pieces[0]);
            if (address == null || prefixLength == -1) {
                throw new IllegalArgumentException("Invalid IP address and mask " + ipAndMaskString);
            }
            return new Pair<>(address, Integer.valueOf(prefixLength));
        }
        byte[] bytes = new byte[16];
        bytes[15] = 1;
        return new Pair<>(Inet6Address.getByAddress("ip6-localhost", bytes, 0), Integer.valueOf(prefixLength));
    }

    public static InetAddress hexToInet6Address(String addrHexString) throws IllegalArgumentException {
        try {
            return numericToInetAddress(String.format(Locale.US, "%s:%s:%s:%s:%s:%s:%s:%s", addrHexString.substring(0, 4), addrHexString.substring(4, 8), addrHexString.substring(8, 12), addrHexString.substring(12, 16), addrHexString.substring(16, 20), addrHexString.substring(20, 24), addrHexString.substring(24, 28), addrHexString.substring(28, 32)));
        } catch (Exception e) {
            Log.e(TAG, "error in hexToInet6Address(" + addrHexString + "): " + e);
            throw new IllegalArgumentException(e);
        }
    }

    public static String trimV4AddrZeros(String addr) {
        return Inet4AddressUtils.trimAddressZeros(addr);
    }

    private static TreeSet<IpPrefix> deduplicatePrefixSet(TreeSet<IpPrefix> src) {
        TreeSet<IpPrefix> dst = new TreeSet<>(src.comparator());
        Iterator<IpPrefix> it = src.iterator();
        while (it.hasNext()) {
            IpPrefix newPrefix = it.next();
            Iterator<IpPrefix> it2 = dst.iterator();
            while (true) {
                if (it2.hasNext()) {
                    IpPrefix existingPrefix = it2.next();
                    if (existingPrefix.containsPrefix(newPrefix)) {
                        break;
                    }
                } else {
                    dst.add(newPrefix);
                    break;
                }
            }
        }
        return dst;
    }

    public static long routedIPv4AddressCount(TreeSet<IpPrefix> prefixes) {
        long routedIPCount = 0;
        Iterator<IpPrefix> it = deduplicatePrefixSet(prefixes).iterator();
        while (it.hasNext()) {
            IpPrefix prefix = it.next();
            if (!prefix.isIPv4()) {
                Log.wtf(TAG, "Non-IPv4 prefix in routedIPv4AddressCount");
            }
            int rank = 32 - prefix.getPrefixLength();
            routedIPCount += 1 << rank;
        }
        return routedIPCount;
    }

    public static BigInteger routedIPv6AddressCount(TreeSet<IpPrefix> prefixes) {
        BigInteger routedIPCount = BigInteger.ZERO;
        Iterator<IpPrefix> it = deduplicatePrefixSet(prefixes).iterator();
        while (it.hasNext()) {
            IpPrefix prefix = it.next();
            if (!prefix.isIPv6()) {
                Log.wtf(TAG, "Non-IPv6 prefix in routedIPv6AddressCount");
            }
            int rank = 128 - prefix.getPrefixLength();
            routedIPCount = routedIPCount.add(BigInteger.ONE.shiftLeft(rank));
        }
        return routedIPCount;
    }
}
