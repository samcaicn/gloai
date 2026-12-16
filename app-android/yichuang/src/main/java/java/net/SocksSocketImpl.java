package java.net;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.sql.Types;
import sun.security.action.GetPropertyAction;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class SocksSocketImpl extends PlainSocketImpl implements SocksConsts {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private boolean applicationSetProxy;
    private InputStream cmdIn;
    private OutputStream cmdOut;
    private Socket cmdsock;
    private InetSocketAddress external_address;
    private String server;
    private int serverPort;
    private boolean useV4;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SocksSocketImpl() {
        this.server = null;
        this.serverPort = SocksConsts.DEFAULT_PORT;
        this.useV4 = false;
        this.cmdsock = null;
        this.cmdIn = null;
        this.cmdOut = null;
    }

    SocksSocketImpl(String server, int port) {
        this.server = null;
        int i = SocksConsts.DEFAULT_PORT;
        this.serverPort = SocksConsts.DEFAULT_PORT;
        this.useV4 = false;
        this.cmdsock = null;
        this.cmdIn = null;
        this.cmdOut = null;
        this.server = server;
        this.serverPort = port != -1 ? port : i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SocksSocketImpl(Proxy proxy) {
        this.server = null;
        this.serverPort = SocksConsts.DEFAULT_PORT;
        this.useV4 = false;
        this.cmdsock = null;
        this.cmdIn = null;
        this.cmdOut = null;
        SocketAddress a = proxy.address();
        if (a instanceof InetSocketAddress) {
            InetSocketAddress ad = (InetSocketAddress) a;
            this.server = ad.getHostString();
            this.serverPort = ad.getPort();
        }
    }

    void setV4() {
        this.useV4 = true;
    }

    private synchronized void privilegedConnect(final String host, final int port, final int timeout) throws IOException {
        try {
            AccessController.doPrivileged(new PrivilegedExceptionAction<Void>() { // from class: java.net.SocksSocketImpl.1
                @Override // java.security.PrivilegedExceptionAction
                public Void run() throws IOException {
                    SocksSocketImpl.this.superConnectServer(host, port, timeout);
                    SocksSocketImpl.this.cmdIn = SocksSocketImpl.this.getInputStream();
                    SocksSocketImpl.this.cmdOut = SocksSocketImpl.this.getOutputStream();
                    return null;
                }
            });
        } catch (PrivilegedActionException pae) {
            throw ((IOException) pae.getException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void superConnectServer(String host, int port, int timeout) throws IOException {
        super.connect(new InetSocketAddress(host, port), timeout);
    }

    private static int remainingMillis(long deadlineMillis) throws IOException {
        if (deadlineMillis == 0) {
            return 0;
        }
        long remaining = deadlineMillis - System.currentTimeMillis();
        if (remaining > 0) {
            return (int) remaining;
        }
        throw new SocketTimeoutException();
    }

    private int readSocksReply(InputStream in, byte[] data) throws IOException {
        return readSocksReply(in, data, 0L);
    }

    private int readSocksReply(InputStream in, byte[] data, long deadlineMillis) throws IOException {
        int len = data.length;
        int received = 0;
        while (received < len) {
            try {
                int count = ((SocketInputStream) in).read(data, received, len - received, remainingMillis(deadlineMillis));
                if (count < 0) {
                    throw new SocketException("Malformed reply from SOCKS server");
                }
                received += count;
            } catch (SocketTimeoutException e) {
                throw new SocketTimeoutException("Connect timed out");
            }
        }
        return received;
    }

    private boolean authenticate(byte method, InputStream in, BufferedOutputStream out) throws IOException {
        return authenticate(method, in, out, 0L);
    }

    private boolean authenticate(byte method, InputStream in, BufferedOutputStream out, long deadlineMillis) throws IOException {
        String userName;
        if (method == 0) {
            return true;
        }
        if (method != 2) {
            return false;
        }
        String password = null;
        final InetAddress addr = InetAddress.getByName(this.server);
        PasswordAuthentication pw = (PasswordAuthentication) AccessController.doPrivileged(new PrivilegedAction<PasswordAuthentication>() { // from class: java.net.SocksSocketImpl.2
            @Override // java.security.PrivilegedAction
            public PasswordAuthentication run() {
                return Authenticator.requestPasswordAuthentication(SocksSocketImpl.this.server, addr, SocksSocketImpl.this.serverPort, "SOCKS5", "SOCKS authentication", null);
            }
        });
        if (pw != null) {
            userName = pw.getUserName();
            password = new String(pw.getPassword());
        } else {
            userName = (String) AccessController.doPrivileged(new GetPropertyAction("user.name"));
        }
        if (userName == null) {
            return false;
        }
        out.write(1);
        out.write(userName.length());
        try {
            out.write(userName.getBytes("ISO-8859-1"));
        } catch (UnsupportedEncodingException e) {
        }
        if (password != null) {
            out.write(password.length());
            try {
                out.write(password.getBytes("ISO-8859-1"));
            } catch (UnsupportedEncodingException e2) {
            }
        } else {
            out.write(0);
        }
        out.flush();
        byte[] data = new byte[2];
        int i = readSocksReply(in, data, deadlineMillis);
        if (i == 2 && data[1] == 0) {
            return true;
        }
        out.close();
        in.close();
        return false;
    }

    private void connectV4(InputStream in, OutputStream out, InetSocketAddress endpoint, long deadlineMillis) throws IOException {
        if (!(endpoint.getAddress() instanceof Inet4Address)) {
            throw new SocketException("SOCKS V4 requires IPv4 only addresses");
        }
        out.write(4);
        out.write(1);
        out.write((endpoint.getPort() >> 8) & 255);
        out.write((endpoint.getPort() >> 0) & 255);
        out.write(endpoint.getAddress().getAddress());
        String userName = getUserName();
        try {
            out.write(userName.getBytes("ISO-8859-1"));
        } catch (UnsupportedEncodingException e) {
        }
        out.write(0);
        out.flush();
        byte[] data = new byte[8];
        int n = readSocksReply(in, data, deadlineMillis);
        if (n != 8) {
            throw new SocketException("Reply from SOCKS server has bad length: " + n);
        }
        if (data[0] != 0 && data[0] != 4) {
            throw new SocketException("Reply from SOCKS server has bad version");
        }
        SocketException ex = null;
        switch (data[1]) {
            case 90:
                this.external_address = endpoint;
                break;
            case Types.DATE /* 91 */:
                ex = new SocketException("SOCKS request rejected");
                break;
            case Types.TIME /* 92 */:
                ex = new SocketException("SOCKS server couldn't reach destination");
                break;
            case Types.TIMESTAMP /* 93 */:
                ex = new SocketException("SOCKS authentication failed");
                break;
            default:
                ex = new SocketException("Reply from SOCKS server contains bad status");
                break;
        }
        if (ex != null) {
            in.close();
            out.close();
            throw ex;
        }
    }

    @Override // java.net.AbstractPlainSocketImpl, java.net.SocketImpl
    protected void connect(SocketAddress endpoint, int timeout) throws IOException {
        long deadlineMillis;
        if (timeout == 0) {
            deadlineMillis = 0;
        } else {
            long deadlineMillis2 = System.currentTimeMillis();
            long finish = deadlineMillis2 + timeout;
            deadlineMillis = finish < 0 ? Long.MAX_VALUE : finish;
        }
        SecurityManager security = System.getSecurityManager();
        if (endpoint == null || !(endpoint instanceof InetSocketAddress)) {
            throw new IllegalArgumentException("Unsupported address type");
        }
        InetSocketAddress epoint = (InetSocketAddress) endpoint;
        if (security != null) {
            if (epoint.isUnresolved()) {
                security.checkConnect(epoint.getHostName(), epoint.getPort());
            } else {
                security.checkConnect(epoint.getAddress().getHostAddress(), epoint.getPort());
            }
        }
        if (this.server == null) {
            super.connect(epoint, remainingMillis(deadlineMillis));
            return;
        }
        try {
            privilegedConnect(this.server, this.serverPort, remainingMillis(deadlineMillis));
            BufferedOutputStream out = new BufferedOutputStream(this.cmdOut, 512);
            InputStream in = this.cmdIn;
            if (this.useV4) {
                if (epoint.isUnresolved()) {
                    throw new UnknownHostException(epoint.toString());
                }
                connectV4(in, out, epoint, deadlineMillis);
                return;
            }
            out.write(5);
            out.write(2);
            out.write(0);
            out.write(2);
            out.flush();
            byte[] data = new byte[2];
            int i = readSocksReply(in, data, deadlineMillis);
            if (i == 2 && data[0] == 5) {
                if (data[1] == -1) {
                    throw new SocketException("SOCKS : No acceptable methods");
                }
                if (!authenticate(data[1], in, out, deadlineMillis)) {
                    throw new SocketException("SOCKS : authentication failed");
                }
                out.write(5);
                out.write(1);
                out.write(0);
                if (epoint.isUnresolved()) {
                    out.write(3);
                    out.write(epoint.getHostName().length());
                    try {
                        out.write(epoint.getHostName().getBytes("ISO-8859-1"));
                    } catch (UnsupportedEncodingException e) {
                    }
                    out.write((epoint.getPort() >> 8) & 255);
                    out.write((epoint.getPort() >> 0) & 255);
                } else if (epoint.getAddress() instanceof Inet6Address) {
                    out.write(4);
                    out.write(epoint.getAddress().getAddress());
                    out.write((epoint.getPort() >> 8) & 255);
                    out.write((epoint.getPort() >> 0) & 255);
                } else {
                    out.write(1);
                    out.write(epoint.getAddress().getAddress());
                    out.write((epoint.getPort() >> 8) & 255);
                    out.write((epoint.getPort() >> 0) & 255);
                }
                out.flush();
                byte[] data2 = new byte[4];
                int i2 = readSocksReply(in, data2, deadlineMillis);
                if (i2 != 4) {
                    throw new SocketException("Reply from SOCKS server has bad length");
                }
                SocketException ex = null;
                switch (data2[1]) {
                    case 0:
                        switch (data2[3]) {
                            case 1:
                                byte[] addr = new byte[4];
                                int i3 = readSocksReply(in, addr, deadlineMillis);
                                if (i3 != 4) {
                                    throw new SocketException("Reply from SOCKS server badly formatted");
                                }
                                int i4 = readSocksReply(in, new byte[2], deadlineMillis);
                                if (i4 != 2) {
                                    throw new SocketException("Reply from SOCKS server badly formatted");
                                }
                                break;
                            case 2:
                            default:
                                ex = new SocketException("Reply from SOCKS server contains wrong code");
                                break;
                            case 3:
                                byte[] lenByte = new byte[1];
                                int i5 = readSocksReply(in, lenByte, deadlineMillis);
                                if (i5 != 1) {
                                    throw new SocketException("Reply from SOCKS server badly formatted");
                                }
                                int len = lenByte[0] & 255;
                                byte[] host = new byte[len];
                                int i6 = readSocksReply(in, host, deadlineMillis);
                                if (i6 != len) {
                                    throw new SocketException("Reply from SOCKS server badly formatted");
                                }
                                int i7 = readSocksReply(in, new byte[2], deadlineMillis);
                                if (i7 != 2) {
                                    throw new SocketException("Reply from SOCKS server badly formatted");
                                }
                                break;
                            case 4:
                                byte[] addr2 = new byte[16];
                                int i8 = readSocksReply(in, addr2, deadlineMillis);
                                if (i8 != 16) {
                                    throw new SocketException("Reply from SOCKS server badly formatted");
                                }
                                int i9 = readSocksReply(in, new byte[2], deadlineMillis);
                                if (i9 != 2) {
                                    throw new SocketException("Reply from SOCKS server badly formatted");
                                }
                                break;
                        }
                    case 1:
                        ex = new SocketException("SOCKS server general failure");
                        break;
                    case 2:
                        ex = new SocketException("SOCKS: Connection not allowed by ruleset");
                        break;
                    case 3:
                        ex = new SocketException("SOCKS: Network unreachable");
                        break;
                    case 4:
                        ex = new SocketException("SOCKS: Host unreachable");
                        break;
                    case 5:
                        ex = new SocketException("SOCKS: Connection refused");
                        break;
                    case 6:
                        ex = new SocketException("SOCKS: TTL expired");
                        break;
                    case 7:
                        ex = new SocketException("SOCKS: Command not supported");
                        break;
                    case 8:
                        ex = new SocketException("SOCKS: address type not supported");
                        break;
                }
                if (ex != null) {
                    in.close();
                    out.close();
                    throw ex;
                }
                this.external_address = epoint;
                return;
            }
            if (epoint.isUnresolved()) {
                throw new UnknownHostException(epoint.toString());
            }
            connectV4(in, out, epoint, deadlineMillis);
        } catch (IOException e2) {
            throw new SocketException(e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // java.net.SocketImpl
    public InetAddress getInetAddress() {
        if (this.external_address != null) {
            return this.external_address.getAddress();
        }
        return super.getInetAddress();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // java.net.SocketImpl
    public int getPort() {
        if (this.external_address != null) {
            return this.external_address.getPort();
        }
        return super.getPort();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // java.net.SocketImpl
    public int getLocalPort() {
        if (this.socket != null) {
            return super.getLocalPort();
        }
        if (this.external_address != null) {
            return this.external_address.getPort();
        }
        return super.getLocalPort();
    }

    @Override // java.net.AbstractPlainSocketImpl, java.net.SocketImpl
    protected void close() throws IOException {
        if (this.cmdsock != null) {
            this.cmdsock.close();
        }
        this.cmdsock = null;
        super.close();
    }

    private String getUserName() {
        if (this.applicationSetProxy) {
            try {
                String userName = System.getProperty("user.name");
                return userName;
            } catch (SecurityException e) {
                return String.EMPTY;
            }
        }
        String userName2 = (String) AccessController.doPrivileged(new GetPropertyAction("user.name"));
        return userName2;
    }
}
