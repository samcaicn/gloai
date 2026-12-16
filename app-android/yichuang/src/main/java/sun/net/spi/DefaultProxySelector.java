package sun.net.spi;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.SocksConsts;
import java.net.URI;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;
import java.util.regex.Pattern;
import sun.net.NetProperties;
import sun.net.SocksProxy;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class DefaultProxySelector extends ProxySelector {
    private static final String SOCKS_PROXY_VERSION = "socksProxyVersion";
    static final String[][] props = {new String[]{"http", "http.proxy", "proxy", "socksProxy"}, new String[]{"https", "https.proxy", "proxy", "socksProxy"}, new String[]{"ftp", "ftp.proxy", "ftpProxy", "proxy", "socksProxy"}, new String[]{"gopher", "gopherProxy", "socksProxy"}, new String[]{"socket", "socksProxy"}};
    private static boolean hasSystemProxies = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class NonProxyInfo {
        final String defaultVal;
        String hostsSource;
        Pattern pattern;
        final String property;
        static final String defStringVal = "localhost|127.*|[::1]|0.0.0.0|[::0]";
        static NonProxyInfo ftpNonProxyInfo = new NonProxyInfo("ftp.nonProxyHosts", null, null, defStringVal);
        static NonProxyInfo httpNonProxyInfo = new NonProxyInfo("http.nonProxyHosts", null, null, defStringVal);
        static NonProxyInfo socksNonProxyInfo = new NonProxyInfo("socksNonProxyHosts", null, null, defStringVal);
        static NonProxyInfo httpsNonProxyInfo = new NonProxyInfo("https.nonProxyHosts", null, null, defStringVal);

        NonProxyInfo(String p, String s, Pattern pattern, String d) {
            this.property = p;
            this.hostsSource = s;
            this.pattern = pattern;
            this.defaultVal = d;
        }
    }

    @Override // java.net.ProxySelector
    public List<Proxy> select(URI uri) {
        String auth;
        if (uri == null) {
            throw new IllegalArgumentException("URI can't be null.");
        }
        final String protocol = uri.getScheme();
        String host = uri.getHost();
        if (host == null && (auth = uri.getAuthority()) != null) {
            int i = auth.indexOf(64);
            if (i >= 0) {
                auth = auth.substring(i + 1);
            }
            int i2 = auth.lastIndexOf(58);
            if (i2 >= 0) {
                auth = auth.substring(0, i2);
            }
            host = auth;
        }
        if (protocol == null || host == null) {
            throw new IllegalArgumentException("protocol = " + protocol + " host = " + host);
        }
        List<Proxy> proxyl = new ArrayList<>(1);
        NonProxyInfo pinfo = null;
        if ("http".equalsIgnoreCase(protocol)) {
            pinfo = NonProxyInfo.httpNonProxyInfo;
        } else if ("https".equalsIgnoreCase(protocol)) {
            pinfo = NonProxyInfo.httpsNonProxyInfo;
        } else if ("ftp".equalsIgnoreCase(protocol)) {
            pinfo = NonProxyInfo.ftpNonProxyInfo;
        } else if ("socket".equalsIgnoreCase(protocol)) {
            pinfo = NonProxyInfo.socksNonProxyInfo;
        }
        final NonProxyInfo nprop = pinfo;
        final String urlhost = host.toLowerCase();
        Proxy p = (Proxy) AccessController.doPrivileged(new PrivilegedAction<Proxy>() { // from class: sun.net.spi.DefaultProxySelector.1
            @Override // java.security.PrivilegedAction
            public Proxy run() {
                String phost = null;
                for (int i3 = 0; i3 < DefaultProxySelector.props.length; i3++) {
                    if (DefaultProxySelector.props[i3][0].equalsIgnoreCase(protocol)) {
                        int j = 1;
                        while (j < DefaultProxySelector.props[i3].length && ((phost = NetProperties.get(DefaultProxySelector.props[i3][j] + "Host")) == null || phost.length() == 0)) {
                            j++;
                        }
                        if (phost == null || phost.length() == 0) {
                            return Proxy.NO_PROXY;
                        }
                        if (nprop != null) {
                            String nphosts = NetProperties.get(nprop.property);
                            synchronized (nprop) {
                                if (nphosts == null) {
                                    if (nprop.defaultVal != null) {
                                        nphosts = nprop.defaultVal;
                                    } else {
                                        nprop.hostsSource = null;
                                        nprop.pattern = null;
                                    }
                                } else if (nphosts.length() != 0) {
                                    nphosts = nphosts + "|localhost|127.*|[::1]|0.0.0.0|[::0]";
                                }
                                if (nphosts != null && !nphosts.equals(nprop.hostsSource)) {
                                    nprop.pattern = DefaultProxySelector.toPattern(nphosts);
                                    nprop.hostsSource = nphosts;
                                }
                                if (DefaultProxySelector.shouldNotUseProxyFor(nprop.pattern, urlhost)) {
                                    return Proxy.NO_PROXY;
                                }
                            }
                        }
                        int pport = NetProperties.getInteger(DefaultProxySelector.props[i3][j] + "Port", 0).intValue();
                        if (pport == 0 && j < DefaultProxySelector.props[i3].length - 1) {
                            for (int k = 1; k < DefaultProxySelector.props[i3].length - 1; k++) {
                                if (k != j && pport == 0) {
                                    pport = NetProperties.getInteger(DefaultProxySelector.props[i3][k] + "Port", 0).intValue();
                                }
                            }
                        }
                        if (pport <= 0 || pport > 65535) {
                            System.out.println("proxy port out of range or not find ,use default");
                            if (j == DefaultProxySelector.props[i3].length - 1) {
                                pport = DefaultProxySelector.this.defaultPort("socket");
                            } else {
                                pport = DefaultProxySelector.this.defaultPort(protocol);
                            }
                        }
                        InetSocketAddress saddr = InetSocketAddress.createUnresolved(phost, pport);
                        if (j == DefaultProxySelector.props[i3].length - 1) {
                            int version = NetProperties.getInteger(DefaultProxySelector.SOCKS_PROXY_VERSION, 5).intValue();
                            return SocksProxy.create(saddr, version);
                        }
                        return new Proxy(Proxy.Type.HTTP, saddr);
                    }
                }
                return Proxy.NO_PROXY;
            }
        });
        proxyl.add(p);
        return proxyl;
    }

    @Override // java.net.ProxySelector
    public void connectFailed(URI uri, SocketAddress sa, IOException ioe) {
        if (uri == null || sa == null || ioe == null) {
            throw new IllegalArgumentException("Arguments can't be null.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int defaultPort(String protocol) {
        if ("http".equalsIgnoreCase(protocol)) {
            return 80;
        }
        if ("https".equalsIgnoreCase(protocol)) {
            return 443;
        }
        if ("ftp".equalsIgnoreCase(protocol)) {
            return 80;
        }
        if ("socket".equalsIgnoreCase(protocol)) {
            return SocksConsts.DEFAULT_PORT;
        }
        return "gopher".equalsIgnoreCase(protocol) ? 80 : -1;
    }

    static boolean shouldNotUseProxyFor(Pattern pattern, String urlhost) {
        if (pattern == null || urlhost.isEmpty()) {
            return false;
        }
        boolean matches = pattern.matcher(urlhost).matches();
        return matches;
    }

    static Pattern toPattern(String mask) {
        boolean disjunctionEmpty = true;
        StringJoiner joiner = new StringJoiner("|");
        for (String disjunct : mask.split("\\|")) {
            if (!disjunct.isEmpty()) {
                disjunctionEmpty = false;
                String regex = disjunctToRegex(disjunct.toLowerCase());
                joiner.add(regex);
            }
        }
        if (disjunctionEmpty) {
            return null;
        }
        return Pattern.compile(joiner.toString());
    }

    static String disjunctToRegex(String disjunct) {
        if (disjunct.startsWith("*")) {
            String regex = ".*" + Pattern.quote(disjunct.substring(1));
            return regex;
        }
        if (disjunct.endsWith("*")) {
            String regex2 = Pattern.quote(disjunct.substring(0, disjunct.length() - 1)) + ".*";
            return regex2;
        }
        String regex3 = Pattern.quote(disjunct);
        return regex3;
    }
}
