package android.net.connectivity.android.net;

import android.net.Network;
import android.net.QosFilter;
import android.net.QosSocketInfo;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.FileDescriptor;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class QosSocketFilter extends QosFilter {
    private static final String TAG = QosSocketFilter.class.getSimpleName();
    private final QosSocketInfo mQosSocketInfo;

    public QosSocketFilter(QosSocketInfo qosSocketInfo) {
        Objects.requireNonNull(qosSocketInfo, "qosSocketInfo must be non-null");
        this.mQosSocketInfo = qosSocketInfo;
    }

    public QosSocketInfo getQosSocketInfo() {
        return this.mQosSocketInfo;
    }

    @Override // android.net.QosFilter
    public int validate() {
        InetSocketAddress sa = getLocalAddressFromFileDescriptor();
        if (sa == null) {
            return 2;
        }
        if (sa.getAddress().isAnyLocalAddress() && sa.getPort() == 0) {
            return 2;
        }
        if (!sa.equals(this.mQosSocketInfo.getLocalSocketAddress())) {
            return 4;
        }
        if (this.mQosSocketInfo.getRemoteSocketAddress() != null) {
            InetSocketAddress da = getRemoteAddressFromFileDescriptor();
            if (da == null) {
                return 5;
            }
            if (!da.equals(this.mQosSocketInfo.getRemoteSocketAddress())) {
                return 6;
            }
            return 0;
        }
        return 0;
    }

    private InetSocketAddress getLocalAddressFromFileDescriptor() {
        ParcelFileDescriptor parcelFileDescriptor = this.mQosSocketInfo.getParcelFileDescriptor();
        FileDescriptor fd = parcelFileDescriptor.getFileDescriptor();
        try {
            SocketAddress address = Os.getsockname(fd);
            if (!(address instanceof InetSocketAddress)) {
                return null;
            }
            return (InetSocketAddress) address;
        } catch (ErrnoException e) {
            Log.e(TAG, "getAddressFromFileDescriptor: getLocalAddress exception", e);
            return null;
        }
    }

    private InetSocketAddress getRemoteAddressFromFileDescriptor() {
        ParcelFileDescriptor parcelFileDescriptor = this.mQosSocketInfo.getParcelFileDescriptor();
        FileDescriptor fd = parcelFileDescriptor.getFileDescriptor();
        try {
            SocketAddress address = Os.getpeername(fd);
            if (!(address instanceof InetSocketAddress)) {
                return null;
            }
            return (InetSocketAddress) address;
        } catch (ErrnoException e) {
            Log.e(TAG, "getAddressFromFileDescriptor: getRemoteAddress exception", e);
            return null;
        }
    }

    @Override // android.net.QosFilter
    public Network getNetwork() {
        return this.mQosSocketInfo.getNetwork();
    }

    @Override // android.net.QosFilter
    public boolean matchesLocalAddress(InetAddress address, int startPort, int endPort) {
        if (this.mQosSocketInfo.getLocalSocketAddress() == null) {
            return false;
        }
        return matchesAddress(this.mQosSocketInfo.getLocalSocketAddress(), address, startPort, endPort);
    }

    @Override // android.net.QosFilter
    public boolean matchesRemoteAddress(InetAddress address, int startPort, int endPort) {
        if (this.mQosSocketInfo.getRemoteSocketAddress() == null) {
            return false;
        }
        return matchesAddress(this.mQosSocketInfo.getRemoteSocketAddress(), address, startPort, endPort);
    }

    @Override // android.net.QosFilter
    public boolean matchesProtocol(int protocol) {
        if (this.mQosSocketInfo.getSocketType() != OsConstants.SOCK_STREAM || protocol != OsConstants.IPPROTO_TCP) {
            if (this.mQosSocketInfo.getSocketType() == OsConstants.SOCK_DGRAM && protocol == OsConstants.IPPROTO_UDP) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean matchesAddress(InetSocketAddress filterSocketAddress, InetAddress address, int startPort, int endPort) {
        return startPort <= filterSocketAddress.getPort() && endPort >= filterSocketAddress.getPort() && (address.isAnyLocalAddress() || filterSocketAddress.getAddress().equals(address));
    }
}
