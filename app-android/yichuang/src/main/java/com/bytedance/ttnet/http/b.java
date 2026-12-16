package com.bytedance.ttnet.http;

import com.bytedance.frameworks.baselib.network.http.RequestHandler;
import com.bytedance.frameworks.baselib.network.http.util.URIUtils;
import java.net.HttpURLConnection;
import java.net.URI;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class a implements RequestHandler {
        final /* synthetic */ String a;
        final /* synthetic */ HttpURLConnection b;

        a(String str, HttpURLConnection httpURLConnection) {
            this.a = str;
            this.b = httpURLConnection;
        }

        @Override // com.bytedance.frameworks.baselib.network.http.RequestHandler
        public void abort() {
            try {
                HttpURLConnection httpURLConnection = this.b;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
            } catch (Throwable unused) {
            }
        }

        @Override // com.bytedance.frameworks.baselib.network.http.RequestHandler
        public URI getURI() {
            try {
                return URIUtils.safeCreateUri(this.a);
            } catch (RuntimeException unused) {
                return null;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x0230, code lost:
    
        r1.disconnect();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(java.lang.String r11, java.util.Map<java.lang.String, java.lang.String> r12, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r13, com.bytedance.ttnet.http.a r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 603
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ttnet.http.b.a(java.lang.String, java.util.Map, java.util.Map, com.bytedance.ttnet.http.a):java.lang.String");
    }
}
