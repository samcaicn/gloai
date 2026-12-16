package android.net.http;

import android.net.http.UrlResponseInfoWrapper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.BiFunction;
import java.util.function.Function;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class UrlResponseInfoWrapper extends UrlResponseInfo {
    private final android.net.connectivity.org.chromium.net.UrlResponseInfo backend;

    public UrlResponseInfoWrapper(android.net.connectivity.org.chromium.net.UrlResponseInfo backend) {
        this.backend = backend;
    }

    @Override // android.net.http.UrlResponseInfo
    public String getUrl() {
        return this.backend.getUrl();
    }

    @Override // android.net.http.UrlResponseInfo
    public List<String> getUrlChain() {
        return this.backend.getUrlChain();
    }

    @Override // android.net.http.UrlResponseInfo
    public int getHttpStatusCode() {
        return this.backend.getHttpStatusCode();
    }

    @Override // android.net.http.UrlResponseInfo
    public String getHttpStatusText() {
        return this.backend.getHttpStatusText();
    }

    @Override // android.net.http.UrlResponseInfo
    public HeaderBlock getHeaders() {
        return new HeaderBlockImpl(this.backend.getAllHeadersAsList());
    }

    @Override // android.net.http.UrlResponseInfo
    public boolean wasCached() {
        return this.backend.wasCached();
    }

    @Override // android.net.http.UrlResponseInfo
    public String getNegotiatedProtocol() {
        return this.backend.getNegotiatedProtocol();
    }

    @Override // android.net.http.UrlResponseInfo
    public long getReceivedByteCount() {
        return this.backend.getReceivedByteCount();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    private static class HeaderBlockImpl extends HeaderBlock {
        private final List<Map.Entry<String, String>> mAllHeadersList;
        private Map<String, List<String>> mHeadersMap;

        public HeaderBlockImpl(List<Map.Entry<String, String>> allHeadersList) {
            this.mAllHeadersList = Collections.unmodifiableList(allHeadersList);
        }

        @Override // android.net.http.HeaderBlock
        public List<Map.Entry<String, String>> getAsList() {
            return this.mAllHeadersList;
        }

        @Override // android.net.http.HeaderBlock
        public Map<String, List<String>> getAsMap() {
            if (this.mHeadersMap != null) {
                return this.mHeadersMap;
            }
            Map<String, List<String>> map = new TreeMap<>((Comparator<? super String>) String.CASE_INSENSITIVE_ORDER);
            for (Map.Entry<String, String> entry : this.mAllHeadersList) {
                List<String> values = map.computeIfAbsent(entry.getKey(), new Function() { // from class: android.net.http.UrlResponseInfoWrapper$HeaderBlockImpl$$ExternalSyntheticLambda0
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return UrlResponseInfoWrapper.HeaderBlockImpl.lambda$getAsMap$0((String) obj);
                    }
                });
                values.add(entry.getValue());
            }
            map.replaceAll(new BiFunction() { // from class: android.net.http.UrlResponseInfoWrapper$HeaderBlockImpl$$ExternalSyntheticLambda1
                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    List unmodifiableList;
                    unmodifiableList = Collections.unmodifiableList((List) obj2);
                    return unmodifiableList;
                }
            });
            this.mHeadersMap = Collections.unmodifiableMap(map);
            return this.mHeadersMap;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ List lambda$getAsMap$0(String key) {
            return new ArrayList();
        }
    }
}
