package android.net;

import android.annotation.SystemApi;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import java.io.FileDescriptor;
import java.io.IOException;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import libcore.io.IoUtils;
import libcore.net.http.Dns;
import libcore.net.http.HttpURLConnectionFactory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class Network implements Parcelable {
    public static final Parcelable.Creator<Network> CREATOR;
    private static final long HANDLE_MAGIC = 3405697037L;
    private static final int HANDLE_MAGIC_SIZE = 32;
    private static final int USE_LOCAL_NAMESERVERS_FLAG = Integer.MIN_VALUE;
    private static final boolean httpKeepAlive = Boolean.parseBoolean(System.getProperty("http.keepAlive", "true"));
    private static final long httpKeepAliveDurationMs;
    private static final int httpMaxConnections;
    private final Object mLock;
    private volatile NetworkBoundSocketFactory mNetworkBoundSocketFactory;
    private final transient boolean mPrivateDnsBypass;
    private HttpURLConnectionFactory mUrlConnectionFactory;
    public final int netId;

    static {
        httpMaxConnections = httpKeepAlive ? Integer.parseInt(System.getProperty("http.maxConnections", "5")) : 0;
        httpKeepAliveDurationMs = Long.parseLong(System.getProperty("http.keepAliveDuration", "300000"));
        CREATOR = new Parcelable.Creator<Network>() { // from class: android.net.Network.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Network createFromParcel(Parcel in) {
                int netId = in.readInt();
                return new Network(netId);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Network[] newArray(int size) {
                return new Network[size];
            }
        };
    }

    public Network(int netId) {
        this(netId, false);
    }

    public Network(int netId, boolean privateDnsBypass) {
        this.mNetworkBoundSocketFactory = null;
        this.mLock = new Object();
        this.netId = netId;
        this.mPrivateDnsBypass = privateDnsBypass;
    }

    @SystemApi
    public Network(Network that) {
        this(that.netId, that.mPrivateDnsBypass);
    }

    public InetAddress[] getAllByName(String host) throws UnknownHostException {
        return InetAddress.getAllByNameOnNet(host, getNetIdForResolv());
    }

    public InetAddress getByName(String host) throws UnknownHostException {
        return InetAddress.getByNameOnNet(host, getNetIdForResolv());
    }

    @SystemApi
    public Network getPrivateDnsBypassingCopy() {
        return new Network(this.netId, true);
    }

    @SystemApi
    public int getNetId() {
        return this.netId;
    }

    public int getNetIdForResolv() {
        if (this.mPrivateDnsBypass) {
            return Integer.MIN_VALUE | this.netId;
        }
        return this.netId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public class NetworkBoundSocketFactory extends SocketFactory {
        private NetworkBoundSocketFactory() {
        }

        private Socket connectToHost(String host, int port, SocketAddress localAddress) throws IOException {
            InetAddress[] hostAddresses = Network.this.getAllByName(host);
            for (int i = 0; i < hostAddresses.length; i++) {
                try {
                    Socket socket = createSocket();
                    boolean failed = true;
                    if (localAddress != null) {
                        try {
                            socket.bind(localAddress);
                        } finally {
                            if (failed) {
                                IoUtils.closeQuietly(socket);
                            }
                        }
                    }
                    socket.connect(new InetSocketAddress(hostAddresses[i], port));
                    failed = false;
                    return socket;
                } catch (IOException e) {
                    if (i == hostAddresses.length - 1) {
                        throw e;
                    }
                }
            }
            throw new UnknownHostException(host);
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(String host, int port, InetAddress localHost, int localPort) throws IOException {
            return connectToHost(host, port, new InetSocketAddress(localHost, localPort));
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(InetAddress address, int port, InetAddress localAddress, int localPort) throws IOException {
            Socket socket = createSocket();
            boolean failed = true;
            try {
                socket.bind(new InetSocketAddress(localAddress, localPort));
                socket.connect(new InetSocketAddress(address, port));
                failed = false;
                return socket;
            } finally {
                if (failed) {
                    IoUtils.closeQuietly(socket);
                }
            }
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(InetAddress host, int port) throws IOException {
            Socket socket = createSocket();
            boolean failed = true;
            try {
                socket.connect(new InetSocketAddress(host, port));
                failed = false;
                return socket;
            } finally {
                if (failed) {
                    IoUtils.closeQuietly(socket);
                }
            }
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(String host, int port) throws IOException {
            return connectToHost(host, port, null);
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket() throws IOException {
            Socket socket = new Socket();
            boolean failed = true;
            try {
                Network.this.bindSocket(socket);
                failed = false;
                return socket;
            } finally {
                if (failed) {
                    IoUtils.closeQuietly(socket);
                }
            }
        }
    }

    public SocketFactory getSocketFactory() {
        if (this.mNetworkBoundSocketFactory == null) {
            synchronized (this.mLock) {
                if (this.mNetworkBoundSocketFactory == null) {
                    this.mNetworkBoundSocketFactory = new NetworkBoundSocketFactory();
                }
            }
        }
        return this.mNetworkBoundSocketFactory;
    }

    private static HttpURLConnectionFactory createUrlConnectionFactory(Dns dnsLookup) {
        HttpURLConnectionFactory urlConnectionFactory = HttpURLConnectionFactory.createInstance();
        urlConnectionFactory.setDns(dnsLookup);
        urlConnectionFactory.setNewConnectionPool(httpMaxConnections, httpKeepAliveDurationMs, TimeUnit.MILLISECONDS);
        return urlConnectionFactory;
    }

    public URLConnection openConnection(URL url) throws IOException {
        java.net.Proxy proxy;
        ConnectivityManager cm = ConnectivityManager.getInstanceOrNull();
        if (cm == null) {
            throw new IOException("No ConnectivityManager yet constructed, please construct one");
        }
        ProxyInfo proxyInfo = cm.getProxyForNetwork(this);
        if (proxyInfo != null) {
            proxy = proxyInfo.makeProxy();
        } else {
            proxy = java.net.Proxy.NO_PROXY;
        }
        return openConnection(url, proxy);
    }

    public URLConnection openConnection(URL url, java.net.Proxy proxy) throws IOException {
        HttpURLConnectionFactory urlConnectionFactory;
        if (proxy == null) {
            throw new IllegalArgumentException("proxy is null");
        }
        synchronized (this.mLock) {
            if (this.mUrlConnectionFactory == null) {
                Dns dnsLookup = new Dns() { // from class: android.net.Network$$ExternalSyntheticLambda0
                    public final List lookup(String str) {
                        List lambda$openConnection$0;
                        lambda$openConnection$0 = Network.this.lambda$openConnection$0(str);
                        return lambda$openConnection$0;
                    }
                };
                this.mUrlConnectionFactory = createUrlConnectionFactory(dnsLookup);
            }
            urlConnectionFactory = this.mUrlConnectionFactory;
        }
        SocketFactory socketFactory = getSocketFactory();
        return urlConnectionFactory.openConnection(url, socketFactory, proxy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$openConnection$0(String hostname) throws UnknownHostException {
        return Arrays.asList(getAllByName(hostname));
    }

    public void bindSocket(DatagramSocket socket) throws IOException {
        socket.getReuseAddress();
        ParcelFileDescriptor pfd = ParcelFileDescriptor.fromDatagramSocket(socket);
        try {
            bindSocket(pfd.getFileDescriptor());
            if (pfd != null) {
                pfd.close();
            }
        } catch (Throwable th) {
            if (pfd != null) {
                try {
                    pfd.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public void bindSocket(Socket socket) throws IOException {
        socket.getReuseAddress();
        ParcelFileDescriptor pfd = ParcelFileDescriptor.fromSocket(socket);
        try {
            bindSocket(pfd.getFileDescriptor());
            if (pfd != null) {
                pfd.close();
            }
        } catch (Throwable th) {
            if (pfd != null) {
                try {
                    pfd.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public void bindSocket(FileDescriptor fd) throws IOException {
        InetAddress inetPeer;
        try {
            SocketAddress peer = Os.getpeername(fd);
            inetPeer = ((InetSocketAddress) peer).getAddress();
        } catch (ErrnoException e) {
            if (e.errno != OsConstants.ENOTCONN) {
                throw e.rethrowAsSocketException();
            }
        } catch (ClassCastException e2) {
            throw new SocketException("Only AF_INET/AF_INET6 sockets supported");
        }
        if (!inetPeer.isAnyLocalAddress()) {
            throw new SocketException("Socket is connected");
        }
        int err = NetworkUtils.bindSocketToNetwork(fd, this.netId);
        if (err != 0) {
            throw new ErrnoException("Binding socket to network " + this.netId, -err).rethrowAsSocketException();
        }
    }

    public static Network fromNetworkHandle(long networkHandle) {
        if (networkHandle == 0) {
            throw new IllegalArgumentException("Network.fromNetworkHandle refusing to instantiate NETID_UNSET Network.");
        }
        if ((4294967295L & networkHandle) != HANDLE_MAGIC) {
            throw new IllegalArgumentException("Value passed to fromNetworkHandle() is not a network handle.");
        }
        int netIdForResolv = (int) (networkHandle >>> 32);
        return new Network(Integer.MAX_VALUE & netIdForResolv, (Integer.MIN_VALUE & netIdForResolv) != 0);
    }

    public long getNetworkHandle() {
        if (this.netId == 0) {
            return 0L;
        }
        return (getNetIdForResolv() << 32) | HANDLE_MAGIC;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.netId);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Network)) {
            return false;
        }
        Network other = (Network) obj;
        return this.netId == other.netId;
    }

    public int hashCode() {
        return this.netId * 11;
    }

    public String toString() {
        return Integer.toString(this.netId);
    }
}
