package java.net;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import sun.util.logging.PlatformLogger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class CookieManager extends CookieHandler {
    private CookieStore cookieJar;
    private CookiePolicy policyCallback;

    public CookieManager() {
        this(null, null);
    }

    public CookieManager(CookieStore store, CookiePolicy cookiePolicy) {
        this.cookieJar = null;
        this.policyCallback = cookiePolicy == null ? CookiePolicy.ACCEPT_ORIGINAL_SERVER : cookiePolicy;
        if (store == null) {
            this.cookieJar = new InMemoryCookieStore();
        } else {
            this.cookieJar = store;
        }
    }

    public void setCookiePolicy(CookiePolicy cookiePolicy) {
        if (cookiePolicy != null) {
            this.policyCallback = cookiePolicy;
        }
    }

    public CookieStore getCookieStore() {
        return this.cookieJar;
    }

    @Override // java.net.CookieHandler
    public Map<String, List<String>> get(URI uri, Map<String, List<String>> requestHeaders) throws IOException {
        if (uri == null || requestHeaders == null) {
            throw new IllegalArgumentException("Argument is null");
        }
        if (this.cookieJar == null) {
            return Map.of();
        }
        boolean secureLink = "https".equalsIgnoreCase(uri.getScheme());
        List<HttpCookie> cookies = new ArrayList<>();
        for (HttpCookie cookie : this.cookieJar.get(uri)) {
            if (pathMatches(uri, cookie) && (secureLink || !cookie.getSecure())) {
                String ports = cookie.getPortlist();
                if (ports != null && !ports.isEmpty()) {
                    int port = uri.getPort();
                    if (port == -1) {
                        port = "https".equals(uri.getScheme()) ? 443 : 80;
                    }
                    if (isInPortList(ports, port)) {
                        cookies.add(cookie);
                    }
                } else {
                    cookies.add(cookie);
                }
            }
        }
        if (cookies.isEmpty()) {
            return Collections.emptyMap();
        }
        List<String> cookieHeader = sortByPath(cookies);
        return Map.of("Cookie", cookieHeader);
    }

    @Override // java.net.CookieHandler
    public void put(URI uri, Map<String, List<String>> responseHeaders) throws IOException {
        List<HttpCookie> cookies;
        if (uri == null || responseHeaders == null) {
            throw new IllegalArgumentException("Argument is null");
        }
        if (this.cookieJar == null) {
            return;
        }
        PlatformLogger logger = PlatformLogger.getLogger("java.net.CookieManager");
        for (String headerKey : responseHeaders.keySet()) {
            if (headerKey != null && (headerKey.equalsIgnoreCase("Set-Cookie2") || headerKey.equalsIgnoreCase("Set-Cookie"))) {
                for (String headerValue : responseHeaders.get(headerKey)) {
                    try {
                        cookies = HttpCookie.parse(headerValue);
                    } catch (IllegalArgumentException e) {
                        List<HttpCookie> cookies2 = Collections.emptyList();
                        if (logger.isLoggable(PlatformLogger.Level.SEVERE)) {
                            logger.severe("Invalid cookie for " + ((Object) uri) + ": " + headerValue);
                        }
                        cookies = cookies2;
                    }
                    for (HttpCookie cookie : cookies) {
                        try {
                            if (cookie.getPath() == null) {
                                String path = uri.getPath();
                                if (!path.endsWith("/")) {
                                    int i = path.lastIndexOf(47);
                                    if (i <= 0) {
                                        path = "/";
                                    } else {
                                        path = path.substring(0, i + 1);
                                    }
                                }
                                cookie.setPath(path);
                            } else if (!pathMatches(uri, cookie)) {
                            }
                            if (cookie.getDomain() == null) {
                                String host = uri.getHost();
                                if (host != null && !host.contains(".")) {
                                    host = host + ".local";
                                }
                                cookie.setDomain(host);
                            }
                            String ports = cookie.getPortlist();
                            if (ports != null) {
                                int port = uri.getPort();
                                if (port == -1) {
                                    port = "https".equals(uri.getScheme()) ? 443 : 80;
                                }
                                if (ports.isEmpty()) {
                                    cookie.setPortlist(String.EMPTY + port);
                                    if (shouldAcceptInternal(uri, cookie)) {
                                        this.cookieJar.add(uri, cookie);
                                    }
                                } else if (isInPortList(ports, port) && shouldAcceptInternal(uri, cookie)) {
                                    this.cookieJar.add(uri, cookie);
                                }
                            } else if (shouldAcceptInternal(uri, cookie)) {
                                this.cookieJar.add(uri, cookie);
                            }
                        } catch (IllegalArgumentException e2) {
                        }
                    }
                }
            }
        }
    }

    private boolean shouldAcceptInternal(URI uri, HttpCookie cookie) {
        try {
            return this.policyCallback.shouldAccept(uri, cookie);
        } catch (Exception e) {
            return false;
        }
    }

    private static boolean isInPortList(String lst, int port) {
        int val;
        int i = lst.indexOf(44);
        while (i > 0) {
            try {
                val = Integer.parseInt(lst.substring(0, i));
            } catch (NumberFormatException e) {
            }
            if (val == port) {
                return true;
            }
            lst = lst.substring(i + 1);
            i = lst.indexOf(44);
        }
        if (!lst.isEmpty()) {
            try {
                int val2 = Integer.parseInt(lst);
                if (val2 == port) {
                    return true;
                }
            } catch (NumberFormatException e2) {
            }
        }
        return false;
    }

    private static boolean pathMatches(URI uri, HttpCookie cookie) {
        return normalizePath(uri.getPath()).startsWith(normalizePath(cookie.getPath()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String normalizePath(String path) {
        if (path == null) {
            path = String.EMPTY;
        }
        if (!path.endsWith("/")) {
            return path + "/";
        }
        return path;
    }

    private List<String> sortByPath(List<HttpCookie> cookies) {
        Collections.sort(cookies, new CookiePathComparator());
        StringBuilder result = new StringBuilder();
        int minVersion = 1;
        for (HttpCookie cookie : cookies) {
            if (cookie.getVersion() < minVersion) {
                minVersion = cookie.getVersion();
            }
        }
        if (minVersion == 1) {
            result.append("$Version=\"1\"; ");
        }
        for (int i = 0; i < cookies.size(); i++) {
            if (i != 0) {
                result.append("; ");
            }
            result.append(cookies.get(i).toString());
        }
        List<String> cookieHeader = new ArrayList<>();
        cookieHeader.add(result.toString());
        return cookieHeader;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class CookiePathComparator implements Comparator<HttpCookie> {
        CookiePathComparator() {
        }

        @Override // java.util.Comparator
        public int compare(HttpCookie c1, HttpCookie c2) {
            if (c1 == c2) {
                return 0;
            }
            if (c1 == null) {
                return -1;
            }
            if (c2 == null) {
                return 1;
            }
            if (!c1.getName().equals(c2.getName())) {
                return 0;
            }
            String c1Path = CookieManager.normalizePath(c1.getPath());
            String c2Path = CookieManager.normalizePath(c2.getPath());
            if (c1Path.startsWith(c2Path)) {
                return -1;
            }
            if (!c2Path.startsWith(c1Path)) {
                return 0;
            }
            return 1;
        }
    }
}
