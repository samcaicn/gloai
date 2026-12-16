package org.apache.http.client.protocol;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.Header;
import org.apache.http.HttpException;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.ProtocolException;
import org.apache.http.client.CookieStore;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.client.params.HttpClientParams;
import org.apache.http.conn.ManagedClientConnection;
import org.apache.http.cookie.Cookie;
import org.apache.http.cookie.CookieOrigin;
import org.apache.http.cookie.CookieSpec;
import org.apache.http.cookie.CookieSpecRegistry;
import org.apache.http.protocol.ExecutionContext;
import org.apache.http.protocol.HttpContext;

@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_18_039.dex */
public class RequestAddCookies implements HttpRequestInterceptor {
    private final Log log = LogFactory.getLog(getClass());

    @Override // org.apache.http.HttpRequestInterceptor
    public void process(HttpRequest request, HttpContext context) throws HttpException, IOException {
        URI requestURI;
        Header header;
        CookieStore cookieStore;
        CookieSpecRegistry registry;
        RequestAddCookies requestAddCookies = this;
        if (request == null) {
            throw new IllegalArgumentException("HTTP request may not be null");
        }
        if (context == null) {
            throw new IllegalArgumentException("HTTP context may not be null");
        }
        CookieStore cookieStore2 = (CookieStore) context.getAttribute(ClientContext.COOKIE_STORE);
        if (cookieStore2 == null) {
            requestAddCookies.log.info("Cookie store not available in HTTP context");
            return;
        }
        CookieSpecRegistry registry2 = (CookieSpecRegistry) context.getAttribute(ClientContext.COOKIESPEC_REGISTRY);
        if (registry2 == null) {
            requestAddCookies.log.info("CookieSpec registry not available in HTTP context");
            return;
        }
        HttpHost targetHost = (HttpHost) context.getAttribute(ExecutionContext.HTTP_TARGET_HOST);
        if (targetHost == null) {
            throw new IllegalStateException("Target host not specified in HTTP context");
        }
        ManagedClientConnection conn = (ManagedClientConnection) context.getAttribute(ExecutionContext.HTTP_CONNECTION);
        if (conn == null) {
            throw new IllegalStateException("Client connection not specified in HTTP context");
        }
        String policy = HttpClientParams.getCookiePolicy(request.getParams());
        if (requestAddCookies.log.isDebugEnabled()) {
            requestAddCookies.log.debug("CookieSpec selected: " + policy);
        }
        if (request instanceof HttpUriRequest) {
            requestURI = ((HttpUriRequest) request).getURI();
        } else {
            try {
                requestURI = new URI(request.getRequestLine().getUri());
            } catch (URISyntaxException ex) {
                throw new ProtocolException("Invalid request URI: " + request.getRequestLine().getUri(), ex);
            }
        }
        String hostName = targetHost.getHostName();
        int port = targetHost.getPort();
        if (port < 0) {
            port = conn.getRemotePort();
        }
        CookieOrigin cookieOrigin = new CookieOrigin(hostName, port, requestURI.getPath(), conn.isSecure());
        CookieSpec cookieSpec = registry2.getCookieSpec(policy, request.getParams());
        List<Cookie> cookies = new ArrayList<>(cookieStore2.getCookies());
        List<Cookie> matchedCookies = new ArrayList<>();
        for (Cookie cookie : cookies) {
            URI requestURI2 = requestURI;
            if (!cookieSpec.match(cookie, cookieOrigin)) {
                cookieStore = cookieStore2;
                registry = registry2;
            } else {
                cookieStore = cookieStore2;
                if (!requestAddCookies.log.isDebugEnabled()) {
                    registry = registry2;
                } else {
                    registry = registry2;
                    requestAddCookies.log.debug("Cookie " + cookie + " match " + cookieOrigin);
                }
                matchedCookies.add(cookie);
            }
            requestAddCookies = this;
            cookieStore2 = cookieStore;
            requestURI = requestURI2;
            registry2 = registry;
        }
        if (!matchedCookies.isEmpty()) {
            List<Header> headers = cookieSpec.formatCookies(matchedCookies);
            Iterator<Header> it = headers.iterator();
            while (it.hasNext()) {
                request.addHeader(it.next());
            }
        }
        int ver = cookieSpec.getVersion();
        if (ver > 0) {
            boolean needVersionHeader = false;
            Iterator<Cookie> it2 = matchedCookies.iterator();
            while (it2.hasNext()) {
                if (ver != it2.next().getVersion()) {
                    needVersionHeader = true;
                }
            }
            if (needVersionHeader && (header = cookieSpec.getVersionHeader()) != null) {
                request.addHeader(header);
            }
        }
        context.setAttribute(ClientContext.COOKIE_SPEC, cookieSpec);
        context.setAttribute(ClientContext.COOKIE_ORIGIN, cookieOrigin);
    }
}
