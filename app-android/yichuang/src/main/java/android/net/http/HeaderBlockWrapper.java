package android.net.http;

import android.net.connectivity.org.chromium.net.UrlResponseInfo;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class HeaderBlockWrapper extends HeaderBlock {
    private final UrlResponseInfo.HeaderBlock backend;

    public HeaderBlockWrapper(UrlResponseInfo.HeaderBlock backend) {
        this.backend = backend;
    }

    @Override // android.net.http.HeaderBlock
    public List<Map.Entry<String, String>> getAsList() {
        return this.backend.getAsList();
    }

    @Override // android.net.http.HeaderBlock
    public Map<String, List<String>> getAsMap() {
        return this.backend.getAsMap();
    }
}
