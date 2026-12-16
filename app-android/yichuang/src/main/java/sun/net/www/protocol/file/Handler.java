package sun.net.www.protocol.file;

import java.io.File;
import java.io.IOException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;
import sun.net.www.ParseUtil;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class Handler extends URLStreamHandler {
    private String getHost(URL url) {
        String host = url.getHost();
        if (host == null) {
            return String.EMPTY;
        }
        return host;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // java.net.URLStreamHandler
    public void parseURL(URL u, String spec, int start, int limit) {
        super.parseURL(u, spec.replace(File.separatorChar, '/'), start, limit);
    }

    @Override // java.net.URLStreamHandler
    public synchronized URLConnection openConnection(URL u) throws IOException {
        return openConnection(u, null);
    }

    @Override // java.net.URLStreamHandler
    public synchronized URLConnection openConnection(URL u, Proxy p) throws IOException {
        URLConnection uc;
        String host = u.getHost();
        if (host == null || host.equals(String.EMPTY) || host.equals("~") || host.equalsIgnoreCase("localhost")) {
            File file = new File(ParseUtil.decode(u.getPath()));
            return createFileURLConnection(u, file);
        }
        try {
            URL ru = new URL("ftp", host, u.getFile() + (u.getRef() == null ? String.EMPTY : "#" + u.getRef()));
            if (p != null) {
                uc = ru.openConnection(p);
            } else {
                uc = ru.openConnection();
            }
        } catch (IOException e) {
            uc = null;
        }
        if (uc != null) {
            return uc;
        }
        throw new IOException("Unable to connect to: " + u.toExternalForm());
    }

    protected URLConnection createFileURLConnection(URL u, File file) {
        return new FileURLConnection(u, file);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // java.net.URLStreamHandler
    public boolean hostsEqual(URL u1, URL u2) {
        String s1 = u1.getHost();
        String s2 = u2.getHost();
        if ("localhost".equalsIgnoreCase(s1) && (s2 == null || String.EMPTY.equals(s2))) {
            return true;
        }
        if ("localhost".equalsIgnoreCase(s2) && (s1 == null || String.EMPTY.equals(s1))) {
            return true;
        }
        return super.hostsEqual(u1, u2);
    }
}
