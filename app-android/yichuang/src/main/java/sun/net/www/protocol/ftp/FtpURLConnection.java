package sun.net.www.protocol.ftp;

import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketPermission;
import java.net.URI;
import java.net.URL;
import java.net.UnknownHostException;
import java.security.AccessController;
import java.security.Permission;
import java.security.PrivilegedAction;
import java.util.Iterator;
import java.util.StringTokenizer;
import libcore.net.NetworkSecurityPolicy;
import sun.net.ftp.FtpClient;
import sun.net.ftp.FtpLoginException;
import sun.net.ftp.FtpProtocolException;
import sun.net.www.ParseUtil;
import sun.net.www.URLConnection;
import sun.security.action.GetPropertyAction;
import sun.security.util.SecurityConstants;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class FtpURLConnection extends URLConnection {
    static final int ASCII = 1;
    static final int BIN = 2;
    static final int DIR = 3;
    static final int NONE = 0;
    private int connectTimeout;
    String filename;
    FtpClient ftp;
    String fullpath;
    String host;
    private Proxy instProxy;
    InputStream is;
    OutputStream os;
    String password;
    String pathname;
    Permission permission;
    int port;
    private int readTimeout;
    int type;
    String user;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    protected class FtpInputStream extends FilterInputStream {
        FtpClient ftp;

        FtpInputStream(FtpClient cl, InputStream fd) {
            super(new BufferedInputStream(fd));
            this.ftp = cl;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            if (this.ftp != null) {
                this.ftp.close();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    protected class FtpOutputStream extends FilterOutputStream {
        FtpClient ftp;

        FtpOutputStream(FtpClient cl, OutputStream fd) {
            super(fd);
            this.ftp = cl;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            if (this.ftp != null) {
                this.ftp.close();
            }
        }
    }

    public FtpURLConnection(URL url) throws IOException {
        this(url, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FtpURLConnection(URL url, Proxy p) throws IOException {
        super(url);
        this.is = null;
        this.os = null;
        this.ftp = null;
        this.type = 0;
        this.connectTimeout = -1;
        this.readTimeout = -1;
        this.instProxy = p;
        this.host = url.getHost();
        this.port = url.getPort();
        String userInfo = url.getUserInfo();
        if (!NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted()) {
            throw new IOException("Cleartext traffic not permitted: " + url.getProtocol() + "://" + this.host + (url.getPort() >= 0 ? ":" + url.getPort() : String.EMPTY));
        }
        if (userInfo != null) {
            int delimiter = userInfo.indexOf(58);
            if (delimiter != -1) {
                this.user = ParseUtil.decode(userInfo.substring(0, delimiter));
                this.password = ParseUtil.decode(userInfo.substring(delimiter + 1));
            } else {
                this.user = ParseUtil.decode(userInfo);
                this.password = null;
            }
        }
    }

    private void setTimeouts() {
        if (this.ftp != null) {
            if (this.connectTimeout >= 0) {
                this.ftp.setConnectTimeout(this.connectTimeout);
            }
            if (this.readTimeout >= 0) {
                this.ftp.setReadTimeout(this.readTimeout);
            }
        }
    }

    @Override // java.net.URLConnection
    public synchronized void connect() throws IOException {
        if (this.connected) {
            return;
        }
        Proxy p = null;
        if (this.instProxy == null) {
            ProxySelector sel = (ProxySelector) AccessController.doPrivileged(new PrivilegedAction<ProxySelector>() { // from class: sun.net.www.protocol.ftp.FtpURLConnection.1
                @Override // java.security.PrivilegedAction
                public ProxySelector run() {
                    return ProxySelector.getDefault();
                }
            });
            if (sel != null) {
                URI uri = ParseUtil.toURI(this.url);
                Iterator<Proxy> it = sel.select(uri).iterator();
                while (it.hasNext() && (p = it.next()) != null && p != Proxy.NO_PROXY && p.type() != Proxy.Type.SOCKS) {
                    if (p.type() == Proxy.Type.HTTP && (p.address() instanceof InetSocketAddress)) {
                        sel.connectFailed(uri, p.address(), new IOException("FTP connections over HTTP proxy not supported"));
                    }
                    sel.connectFailed(uri, p.address(), new IOException("Wrong proxy type"));
                }
            }
        } else {
            p = this.instProxy;
        }
        if (this.user == null) {
            this.user = "anonymous";
            String vers = (String) AccessController.doPrivileged(new GetPropertyAction("java.version"));
            this.password = (String) AccessController.doPrivileged(new GetPropertyAction("ftp.protocol.user", "Java" + vers + "@"));
        }
        try {
            try {
                this.ftp = FtpClient.create();
                if (p != null) {
                    this.ftp.setProxy(p);
                }
                setTimeouts();
                if (this.port != -1) {
                    this.ftp.connect(new InetSocketAddress(this.host, this.port));
                } else {
                    this.ftp.connect(new InetSocketAddress(this.host, FtpClient.defaultPort()));
                }
                try {
                    this.ftp.login(this.user, this.password == null ? null : this.password.toCharArray());
                    this.connected = true;
                } catch (FtpProtocolException e) {
                    this.ftp.close();
                    throw new FtpLoginException("Invalid username/password");
                }
            } catch (FtpProtocolException fe) {
                throw new IOException(fe);
            }
        } catch (UnknownHostException e2) {
            throw e2;
        }
    }

    private void decodePath(String path) {
        int i = path.indexOf(";type=");
        if (i >= 0) {
            String s1 = path.substring(i + 6, path.length());
            if ("i".equalsIgnoreCase(s1)) {
                this.type = 2;
            }
            if ("a".equalsIgnoreCase(s1)) {
                this.type = 1;
            }
            if ("d".equalsIgnoreCase(s1)) {
                this.type = 3;
            }
            path = path.substring(0, i);
        }
        if (path != null && path.length() > 1 && path.charAt(0) == '/') {
            path = path.substring(1);
        }
        if (path == null || path.length() == 0) {
            path = "./";
        }
        if (path.endsWith("/")) {
            this.pathname = path.substring(0, path.length() - 1);
            this.filename = null;
        } else {
            int i2 = path.lastIndexOf(47);
            if (i2 > 0) {
                this.filename = path.substring(i2 + 1, path.length());
                this.filename = ParseUtil.decode(this.filename);
                this.pathname = path.substring(0, i2);
            } else {
                this.filename = ParseUtil.decode(path);
                this.pathname = null;
            }
        }
        if (this.pathname == null) {
            this.fullpath = this.filename;
        } else {
            this.fullpath = this.pathname + "/" + (this.filename != null ? this.filename : String.EMPTY);
        }
    }

    private void cd(String path) throws FtpProtocolException, IOException {
        if (path == null || path.isEmpty()) {
            return;
        }
        if (path.indexOf(47) == -1) {
            this.ftp.changeDirectory(ParseUtil.decode(path));
            return;
        }
        StringTokenizer token = new StringTokenizer(path, "/");
        while (token.hasMoreTokens()) {
            this.ftp.changeDirectory(ParseUtil.decode(token.nextToken()));
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:11|(2:12|13)|(9:18|(1:20)(1:43)|21|22|23|(3:25|(1:27)|28)|(1:31)(3:34|(1:38)|(1:40))|32|33)|44|(1:46)(1:47)|22|23|(0)|(0)(0)|32|33) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c3, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c4, code lost:
    
        r0.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a1 A[Catch: Exception -> 0x00c3, FtpProtocolException -> 0x00f2, FileNotFoundException -> 0x00f9, TryCatch #4 {Exception -> 0x00c3, blocks: (B:23:0x008c, B:25:0x00a1, B:27:0x00ae, B:28:0x00b9), top: B:22:0x008c, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c9 A[Catch: FtpProtocolException -> 0x00f2, FileNotFoundException -> 0x00f9, TryCatch #4 {FileNotFoundException -> 0x00f9, FtpProtocolException -> 0x00f2, blocks: (B:13:0x0023, B:15:0x0030, B:18:0x0036, B:20:0x003b, B:21:0x0046, B:23:0x008c, B:25:0x00a1, B:27:0x00ae, B:28:0x00b9, B:31:0x00c9, B:34:0x00d0, B:36:0x00dd, B:38:0x00e5, B:40:0x00ee, B:42:0x00c4, B:43:0x0041, B:44:0x005d, B:46:0x006b, B:47:0x007b), top: B:12:0x0023, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d0 A[Catch: FtpProtocolException -> 0x00f2, FileNotFoundException -> 0x00f9, TryCatch #4 {FileNotFoundException -> 0x00f9, FtpProtocolException -> 0x00f2, blocks: (B:13:0x0023, B:15:0x0030, B:18:0x0036, B:20:0x003b, B:21:0x0046, B:23:0x008c, B:25:0x00a1, B:27:0x00ae, B:28:0x00b9, B:31:0x00c9, B:34:0x00d0, B:36:0x00dd, B:38:0x00e5, B:40:0x00ee, B:42:0x00c4, B:43:0x0041, B:44:0x005d, B:46:0x006b, B:47:0x007b), top: B:12:0x0023, inners: #4 }] */
    @Override // java.net.URLConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.io.InputStream getInputStream() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sun.net.www.protocol.ftp.FtpURLConnection.getInputStream():java.io.InputStream");
    }

    @Override // java.net.URLConnection
    public OutputStream getOutputStream() throws IOException {
        if (!this.connected) {
            connect();
        }
        if (this.is != null) {
            throw new IOException("Already opened for input");
        }
        if (this.os != null) {
            return this.os;
        }
        decodePath(this.url.getPath());
        if (this.filename == null || this.filename.length() == 0) {
            throw new IOException("illegal filename for a PUT");
        }
        try {
            if (this.pathname != null) {
                cd(this.pathname);
            }
            if (this.type == 1) {
                this.ftp.setAsciiType();
            } else {
                this.ftp.setBinaryType();
            }
            this.os = new FtpOutputStream(this.ftp, this.ftp.putFileStream(this.filename, false));
            return this.os;
        } catch (FtpProtocolException e) {
            throw new IOException(e);
        }
    }

    String guessContentTypeFromFilename(String fname) {
        return guessContentTypeFromName(fname);
    }

    @Override // java.net.URLConnection
    public Permission getPermission() {
        if (this.permission == null) {
            int urlport = this.url.getPort();
            String urlhost = this.host + ":" + (urlport < 0 ? FtpClient.defaultPort() : urlport);
            this.permission = new SocketPermission(urlhost, SecurityConstants.SOCKET_CONNECT_ACTION);
        }
        return this.permission;
    }

    @Override // sun.net.www.URLConnection, java.net.URLConnection
    public void setRequestProperty(String key, String value) {
        super.setRequestProperty(key, value);
        if ("type".equals(key)) {
            if ("i".equalsIgnoreCase(value)) {
                this.type = 2;
            } else if ("a".equalsIgnoreCase(value)) {
                this.type = 1;
            } else {
                if ("d".equalsIgnoreCase(value)) {
                    this.type = 3;
                    return;
                }
                throw new IllegalArgumentException("Value of '" + key + "' request property was '" + value + "' when it must be either 'i', 'a' or 'd'");
            }
        }
    }

    @Override // sun.net.www.URLConnection, java.net.URLConnection
    public String getRequestProperty(String key) {
        String value = super.getRequestProperty(key);
        if (value == null && "type".equals(key)) {
            return this.type == 1 ? "a" : this.type == 3 ? "d" : "i";
        }
        return value;
    }

    @Override // java.net.URLConnection
    public void setConnectTimeout(int timeout) {
        if (timeout < 0) {
            throw new IllegalArgumentException("timeouts can't be negative");
        }
        this.connectTimeout = timeout;
    }

    @Override // java.net.URLConnection
    public int getConnectTimeout() {
        if (this.connectTimeout < 0) {
            return 0;
        }
        return this.connectTimeout;
    }

    @Override // java.net.URLConnection
    public void setReadTimeout(int timeout) {
        if (timeout < 0) {
            throw new IllegalArgumentException("timeouts can't be negative");
        }
        this.readTimeout = timeout;
    }

    @Override // java.net.URLConnection
    public int getReadTimeout() {
        if (this.readTimeout < 0) {
            return 0;
        }
        return this.readTimeout;
    }
}
