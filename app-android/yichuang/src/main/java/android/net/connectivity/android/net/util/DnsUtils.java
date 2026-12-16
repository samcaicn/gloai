package android.net.connectivity.android.net.util;

import android.net.InetAddresses;
import android.net.Network;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.FileDescriptor;
import java.io.IOException;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import libcore.io.IoUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class DnsUtils {
    private static final int CHAR_BIT = 8;
    public static final int IPV6_ADDR_SCOPE_GLOBAL = 14;
    public static final int IPV6_ADDR_SCOPE_LINKLOCAL = 2;
    public static final int IPV6_ADDR_SCOPE_NODELOCAL = 1;
    public static final int IPV6_ADDR_SCOPE_SITELOCAL = 5;
    private static final String TAG = "DnsUtils";
    private static final Comparator<SortableAddress> sRfc6724Comparator = new Rfc6724Comparator();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class Rfc6724Comparator implements Comparator<SortableAddress> {
        @Override // java.util.Comparator
        public int compare(SortableAddress span1, SortableAddress span2) {
            if (span1.hasSrcAddr != span2.hasSrcAddr) {
                return span2.hasSrcAddr - span1.hasSrcAddr;
            }
            if (span1.scopeMatch != span2.scopeMatch) {
                return span2.scopeMatch - span1.scopeMatch;
            }
            if (span1.labelMatch != span2.labelMatch) {
                return span2.labelMatch - span1.labelMatch;
            }
            if (span1.precedence != span2.precedence) {
                return span2.precedence - span1.precedence;
            }
            if (span1.scope != span2.scope) {
                return span1.scope - span2.scope;
            }
            if (span1.prefixMatchLen != span2.prefixMatchLen) {
                return span2.prefixMatchLen - span1.prefixMatchLen;
            }
            return 0;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class SortableAddress {
        public final InetAddress address;
        public final int hasSrcAddr;
        public final int label;
        public final int labelMatch;
        public final int precedence;
        public final int prefixMatchLen;
        public final int scope;
        public final int scopeMatch;

        public SortableAddress(InetAddress addr, InetAddress srcAddr) {
            this.address = addr;
            this.hasSrcAddr = srcAddr != null ? 1 : 0;
            this.label = DnsUtils.findLabel(addr);
            this.scope = DnsUtils.findScope(addr);
            this.precedence = DnsUtils.findPrecedence(addr);
            this.labelMatch = (srcAddr == null || this.label != DnsUtils.findLabel(srcAddr)) ? 0 : 1;
            this.scopeMatch = (srcAddr == null || this.scope != DnsUtils.findScope(srcAddr)) ? 0 : 1;
            if (DnsUtils.isIpv6Address(addr) && DnsUtils.isIpv6Address(srcAddr)) {
                this.prefixMatchLen = DnsUtils.compareIpv6PrefixMatchLen(srcAddr, addr);
            } else {
                this.prefixMatchLen = 0;
            }
        }
    }

    public static List<InetAddress> rfc6724Sort(Network network, List<InetAddress> answers) {
        ArrayList<SortableAddress> sortableAnswerList = new ArrayList<>();
        for (InetAddress addr : answers) {
            sortableAnswerList.add(new SortableAddress(addr, findSrcAddress(network, addr)));
        }
        Collections.sort(sortableAnswerList, sRfc6724Comparator);
        List<InetAddress> sortedAnswers = new ArrayList<>();
        Iterator<SortableAddress> it = sortableAnswerList.iterator();
        while (it.hasNext()) {
            SortableAddress ans = it.next();
            sortedAnswers.add(ans.address);
        }
        return sortedAnswers;
    }

    private static InetAddress findSrcAddress(Network network, InetAddress addr) {
        int domain;
        if (isIpv4Address(addr)) {
            domain = OsConstants.AF_INET;
        } else {
            if (!isIpv6Address(addr)) {
                return null;
            }
            domain = OsConstants.AF_INET6;
        }
        try {
            FileDescriptor socket = Os.socket(domain, OsConstants.SOCK_DGRAM, OsConstants.IPPROTO_UDP);
            if (network != null) {
                try {
                    network.bindSocket(socket);
                } catch (ErrnoException | IOException e) {
                    return null;
                } finally {
                    IoUtils.closeQuietly(socket);
                }
            }
            Os.connect(socket, new InetSocketAddress(addr, 0));
            return ((InetSocketAddress) Os.getsockname(socket)).getAddress();
        } catch (ErrnoException e2) {
            Log.e(TAG, "findSrcAddress:" + e2.toString());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int findLabel(InetAddress addr) {
        if (isIpv4Address(addr)) {
            return 4;
        }
        if (!isIpv6Address(addr)) {
            return 1;
        }
        if (addr.isLoopbackAddress()) {
            return 0;
        }
        if (isIpv6Address6To4(addr)) {
            return 2;
        }
        if (isIpv6AddressTeredo(addr)) {
            return 5;
        }
        if (isIpv6AddressULA(addr)) {
            return 13;
        }
        if (((Inet6Address) addr).isIPv4CompatibleAddress()) {
            return 3;
        }
        if (addr.isSiteLocalAddress()) {
            return 11;
        }
        return isIpv6Address6Bone(addr) ? 12 : 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isIpv6Address(InetAddress addr) {
        return addr instanceof Inet6Address;
    }

    private static boolean isIpv4Address(InetAddress addr) {
        return addr instanceof Inet4Address;
    }

    private static boolean isIpv6Address6To4(InetAddress addr) {
        if (!isIpv6Address(addr)) {
            return false;
        }
        byte[] byteAddr = addr.getAddress();
        return byteAddr[0] == 32 && byteAddr[1] == 2;
    }

    private static boolean isIpv6AddressTeredo(InetAddress addr) {
        if (!isIpv6Address(addr)) {
            return false;
        }
        byte[] byteAddr = addr.getAddress();
        return byteAddr[0] == 32 && byteAddr[1] == 1 && byteAddr[2] == 0 && byteAddr[3] == 0;
    }

    private static boolean isIpv6AddressULA(InetAddress addr) {
        return isIpv6Address(addr) && (addr.getAddress()[0] & 254) == 252;
    }

    private static boolean isIpv6Address6Bone(InetAddress addr) {
        if (!isIpv6Address(addr)) {
            return false;
        }
        byte[] byteAddr = addr.getAddress();
        return byteAddr[0] == 63 && byteAddr[1] == -2;
    }

    private static int getIpv6MulticastScope(InetAddress addr) {
        if (isIpv6Address(addr)) {
            return addr.getAddress()[1] & 15;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int findScope(InetAddress addr) {
        if (isIpv6Address(addr)) {
            if (addr.isMulticastAddress()) {
                return getIpv6MulticastScope(addr);
            }
            if (addr.isLoopbackAddress() || addr.isLinkLocalAddress()) {
                return 2;
            }
            return addr.isSiteLocalAddress() ? 5 : 14;
        }
        if (isIpv4Address(addr)) {
            return (addr.isLoopbackAddress() || addr.isLinkLocalAddress()) ? 2 : 14;
        }
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int findPrecedence(InetAddress addr) {
        if (isIpv4Address(addr)) {
            return 35;
        }
        if (!isIpv6Address(addr)) {
            return 1;
        }
        if (addr.isLoopbackAddress()) {
            return 50;
        }
        if (isIpv6Address6To4(addr)) {
            return 30;
        }
        if (isIpv6AddressTeredo(addr)) {
            return 5;
        }
        if (isIpv6AddressULA(addr)) {
            return 3;
        }
        return (((Inet6Address) addr).isIPv4CompatibleAddress() || addr.isSiteLocalAddress() || isIpv6Address6Bone(addr)) ? 1 : 40;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int compareIpv6PrefixMatchLen(InetAddress srcAddr, InetAddress dstAddr) {
        byte[] srcByte = srcAddr.getAddress();
        byte[] dstByte = dstAddr.getAddress();
        if (srcByte.length != dstByte.length) {
            return 0;
        }
        for (int i = 0; i < dstByte.length; i++) {
            if (srcByte[i] != dstByte[i]) {
                int x = (srcByte[i] & 255) ^ (dstByte[i] & 255);
                return (i * 8) + (Integer.numberOfLeadingZeros(x) - 24);
            }
        }
        int i2 = dstByte.length;
        return i2 * 8;
    }

    public static boolean haveIpv4(Network network) {
        SocketAddress addrIpv4 = new InetSocketAddress(InetAddresses.parseNumericAddress("8.8.8.8"), 0);
        return checkConnectivity(network, OsConstants.AF_INET, addrIpv4);
    }

    public static boolean haveIpv6(Network network) {
        SocketAddress addrIpv6 = new InetSocketAddress(InetAddresses.parseNumericAddress("2000::"), 0);
        return checkConnectivity(network, OsConstants.AF_INET6, addrIpv6);
    }

    private static boolean checkConnectivity(Network network, int domain, SocketAddress addr) {
        try {
            FileDescriptor socket = Os.socket(domain, OsConstants.SOCK_DGRAM, OsConstants.IPPROTO_UDP);
            if (network != null) {
                try {
                    network.bindSocket(socket);
                } catch (ErrnoException | IOException e) {
                    IoUtils.closeQuietly(socket);
                    return false;
                } catch (Throwable th) {
                    IoUtils.closeQuietly(socket);
                    throw th;
                }
            }
            Os.connect(socket, addr);
            IoUtils.closeQuietly(socket);
            return true;
        } catch (ErrnoException e2) {
            return false;
        }
    }
}
