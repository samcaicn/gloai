package java.net;

import java.io.IOException;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class URLStreamHandler {
    /* JADX INFO: Access modifiers changed from: protected */
    public abstract URLConnection openConnection(URL url) throws IOException;

    /* JADX INFO: Access modifiers changed from: protected */
    public URLConnection openConnection(URL u, Proxy p) throws IOException {
        throw new UnsupportedOperationException("Method not implemented.");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Failed to find 'out' block for switch in B:24:0x007e. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02b9 A[LOOP:1: B:72:0x02b0->B:74:0x02b9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02d6 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void parseURL(java.net.URL r27, java.lang.String r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 944
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: java.net.URLStreamHandler.parseURL(java.net.URL, java.lang.String, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getDefaultPort() {
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean equals(URL u1, URL u2) {
        return Objects.equals(u1.getRef(), u2.getRef()) && Objects.equals(u1.getQuery(), u2.getQuery()) && sameFile(u1, u2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int hashCode(URL u) {
        return Objects.hash(u.getRef(), u.getQuery(), u.getProtocol(), u.getFile(), u.getHost(), Integer.valueOf(u.getPort()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean sameFile(URL u1, URL u2) {
        if (u1.getProtocol() != u2.getProtocol() && (u1.getProtocol() == null || !u1.getProtocol().equalsIgnoreCase(u2.getProtocol()))) {
            return false;
        }
        if (u1.getFile() != u2.getFile() && (u1.getFile() == null || !u1.getFile().equals(u2.getFile()))) {
            return false;
        }
        int port1 = u1.getPort() != -1 ? u1.getPort() : u1.handler.getDefaultPort();
        int port2 = u2.getPort() != -1 ? u2.getPort() : u2.handler.getDefaultPort();
        return port1 == port2 && hostsEqual(u1, u2);
    }

    protected synchronized InetAddress getHostAddress(URL u) {
        if (u.hostAddress != null) {
            return u.hostAddress;
        }
        String host = u.getHost();
        if (host == null || host.equals(String.EMPTY)) {
            return null;
        }
        try {
            try {
                u.hostAddress = InetAddress.getByName(host);
                return u.hostAddress;
            } catch (UnknownHostException e) {
                return null;
            }
        } catch (SecurityException e2) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean hostsEqual(URL u1, URL u2) {
        if (u1.getHost() == null || u2.getHost() == null) {
            return u1.getHost() == null && u2.getHost() == null;
        }
        return u1.getHost().equalsIgnoreCase(u2.getHost());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String toExternalForm(URL u) {
        int len = u.getProtocol().length() + 1;
        if (u.getAuthority() != null && u.getAuthority().length() > 0) {
            len += u.getAuthority().length() + 2;
        }
        if (u.getPath() != null) {
            len += u.getPath().length();
        }
        if (u.getQuery() != null) {
            len += u.getQuery().length() + 1;
        }
        if (u.getRef() != null) {
            len += u.getRef().length() + 1;
        }
        StringBuilder result = new StringBuilder(len);
        result.append(u.getProtocol());
        result.append(":");
        if (u.getAuthority() != null) {
            result.append("//");
            result.append(u.getAuthority());
        }
        String fileAndQuery = u.getFile();
        if (fileAndQuery != null) {
            result.append(fileAndQuery);
        }
        if (u.getRef() != null) {
            result.append("#");
            result.append(u.getRef());
        }
        return result.toString();
    }

    protected void setURL(URL u, String protocol, String host, int port, String authority, String userInfo, String path, String query, String ref) {
        if (this != u.handler) {
            throw new SecurityException("handler for url different from this handler");
        }
        u.set(u.getProtocol(), host, port, authority, userInfo, path, query, ref);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Deprecated
    public void setURL(URL u, String protocol, String host, int port, String file, String ref) {
        String host2;
        String authority;
        String userInfo;
        String path;
        String query;
        if (host != null && host.length() != 0) {
            String authority2 = port == -1 ? host : host + ":" + port;
            int at = host.lastIndexOf(64);
            if (at == -1) {
                host2 = host;
                authority = authority2;
                userInfo = null;
            } else {
                String userInfo2 = host.substring(0, at);
                host2 = host.substring(at + 1);
                authority = authority2;
                userInfo = userInfo2;
            }
        } else {
            host2 = host;
            authority = null;
            userInfo = null;
        }
        if (file == null) {
            path = null;
            query = null;
        } else {
            int q = file.lastIndexOf(63);
            if (q != -1) {
                String query2 = file.substring(q + 1);
                String path2 = file.substring(0, q);
                path = path2;
                query = query2;
            } else {
                path = file;
                query = null;
            }
        }
        setURL(u, protocol, host2, port, authority, userInfo, path, query, ref);
    }
}
