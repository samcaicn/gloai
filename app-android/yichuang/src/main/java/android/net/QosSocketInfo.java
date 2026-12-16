package android.net;

import android.annotation.SystemApi;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.system.OsConstants;
import java.io.IOException;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Objects;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class QosSocketInfo implements Parcelable {
    public static final Parcelable.Creator<QosSocketInfo> CREATOR = new Parcelable.Creator<QosSocketInfo>() { // from class: android.net.QosSocketInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public QosSocketInfo createFromParcel(Parcel in) {
            return new QosSocketInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public QosSocketInfo[] newArray(int size) {
            return new QosSocketInfo[size];
        }
    };
    private final InetSocketAddress mLocalSocketAddress;
    private final Network mNetwork;
    private final ParcelFileDescriptor mParcelFileDescriptor;
    private final InetSocketAddress mRemoteSocketAddress;
    private final int mSocketType;

    public Network getNetwork() {
        return this.mNetwork;
    }

    public ParcelFileDescriptor getParcelFileDescriptor() {
        return this.mParcelFileDescriptor;
    }

    public InetSocketAddress getLocalSocketAddress() {
        return this.mLocalSocketAddress;
    }

    public InetSocketAddress getRemoteSocketAddress() {
        return this.mRemoteSocketAddress;
    }

    public int getSocketType() {
        return this.mSocketType;
    }

    public QosSocketInfo(Network network, Socket socket) throws IOException {
        Objects.requireNonNull(socket, "socket cannot be null");
        this.mNetwork = (Network) Objects.requireNonNull(network, "network cannot be null");
        this.mParcelFileDescriptor = ParcelFileDescriptor.fromSocket(socket);
        this.mLocalSocketAddress = new InetSocketAddress(socket.getLocalAddress(), socket.getLocalPort());
        this.mSocketType = OsConstants.SOCK_STREAM;
        if (socket.isConnected()) {
            this.mRemoteSocketAddress = (InetSocketAddress) socket.getRemoteSocketAddress();
        } else {
            this.mRemoteSocketAddress = null;
        }
    }

    public QosSocketInfo(Network network, DatagramSocket socket) throws IOException {
        Objects.requireNonNull(socket, "socket cannot be null");
        this.mNetwork = (Network) Objects.requireNonNull(network, "network cannot be null");
        this.mParcelFileDescriptor = ParcelFileDescriptor.fromDatagramSocket(socket);
        this.mLocalSocketAddress = new InetSocketAddress(socket.getLocalAddress(), socket.getLocalPort());
        this.mSocketType = OsConstants.SOCK_DGRAM;
        if (socket.isConnected()) {
            this.mRemoteSocketAddress = (InetSocketAddress) socket.getRemoteSocketAddress();
        } else {
            this.mRemoteSocketAddress = null;
        }
    }

    private QosSocketInfo(Parcel in) {
        this.mNetwork = (Network) Objects.requireNonNull(Network.CREATOR.createFromParcel(in));
        boolean withFd = in.readBoolean();
        if (withFd) {
            this.mParcelFileDescriptor = (ParcelFileDescriptor) ParcelFileDescriptor.CREATOR.createFromParcel(in);
        } else {
            this.mParcelFileDescriptor = null;
        }
        this.mLocalSocketAddress = readSocketAddress(in);
        this.mRemoteSocketAddress = readSocketAddress(in);
        this.mSocketType = in.readInt();
    }

    private InetSocketAddress readSocketAddress(Parcel in) {
        byte[] addrBytes = in.createByteArray();
        if (addrBytes == null) {
            return null;
        }
        int port = in.readInt();
        try {
            return new InetSocketAddress(InetAddress.getByAddress(addrBytes), port);
        } catch (UnknownHostException e) {
            throw new RuntimeException("UnknownHostException on numeric address", e);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        writeToParcelInternal(dest, flags, true);
    }

    public void writeToParcelWithoutFd(Parcel dest, int flags) {
        writeToParcelInternal(dest, flags, false);
    }

    private void writeToParcelInternal(Parcel dest, int flags, boolean includeFd) {
        this.mNetwork.writeToParcel(dest, 0);
        if (includeFd) {
            dest.writeBoolean(true);
            this.mParcelFileDescriptor.writeToParcel(dest, 0);
        } else {
            dest.writeBoolean(false);
        }
        dest.writeByteArray(this.mLocalSocketAddress.getAddress().getAddress());
        dest.writeInt(this.mLocalSocketAddress.getPort());
        if (this.mRemoteSocketAddress == null) {
            dest.writeByteArray(null);
        } else {
            dest.writeByteArray(this.mRemoteSocketAddress.getAddress().getAddress());
            dest.writeInt(this.mRemoteSocketAddress.getPort());
        }
        dest.writeInt(this.mSocketType);
    }
}
