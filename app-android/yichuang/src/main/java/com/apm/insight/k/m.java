package com.apm.insight.k;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class m extends b {
    private final HttpURLConnection f;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public m(java.lang.String r4, java.lang.String r5, java.util.Map<java.lang.String, java.lang.String> r6, boolean r7) {
        /*
            r3 = this;
            java.lang.Class<java.util.Map> r0 = java.util.Map.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            java.util.Map r6 = (java.util.Map) r6
            r3.<init>(r4, r5, r6, r7)
            java.net.URL r5 = new java.net.URL
            r5.<init>(r4)
            java.net.URLConnection r4 = r5.openConnection()
            java.lang.Class<java.net.HttpURLConnection> r5 = java.net.HttpURLConnection.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            java.net.HttpURLConnection r4 = (java.net.HttpURLConnection) r4
            r3.f = r4
            com.bytedance.apm.common.utility.b.a(r4)
            r5 = 0
            r4.setUseCaches(r5)
            r5 = 1
            r4.setDoOutput(r5)
            r4.setDoInput(r5)
            java.lang.String r5 = "POST"
            r4.setRequestMethod(r5)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r0 = "multipart/form-data; boundary="
            r5.append(r0)
            java.lang.String r0 = r3.f662a
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            java.lang.String r0 = "Content-Type"
            r4.setRequestProperty(r0, r5)
            if (r6 == 0) goto L85
            java.util.Set r4 = r6.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L55:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L85
            java.lang.Object r5 = r4.next()
            java.lang.Class<java.util.Map$Entry> r6 = java.util.Map.Entry.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r1)
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.net.HttpURLConnection r6 = r3.f
            java.lang.Object r0 = r5.getKey()
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r5 = r5.getValue()
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r2, r1)
            java.lang.String r5 = (java.lang.String) r5
            r6.setRequestProperty(r0, r5)
            goto L55
        L85:
            if (r7 == 0) goto L9e
            java.net.HttpURLConnection r4 = r3.f
            java.lang.String r5 = "Content-Encoding"
            java.lang.String r6 = "gzip"
            r4.setRequestProperty(r5, r6)
            com.apm.insight.k.q r4 = new com.apm.insight.k.q
            java.net.HttpURLConnection r5 = r3.f
            java.io.OutputStream r5 = r5.getOutputStream()
            r4.<init>(r5)
            r3.e = r4
            goto Lab
        L9e:
            com.apm.insight.k.g r4 = new com.apm.insight.k.g
            java.net.HttpURLConnection r5 = r3.f
            java.io.OutputStream r5 = r5.getOutputStream()
            r4.<init>(r5)
            r3.d = r4
        Lab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.k.m.<init>(java.lang.String, java.lang.String, java.util.Map, boolean):void");
    }

    @Override // com.apm.insight.k.b, com.apm.insight.k.j
    public String a() {
        super.a();
        ArrayList arrayList = new ArrayList();
        int responseCode = this.f.getResponseCode();
        if (responseCode != 200) {
            throw new IOException("Server returned non-OK status: " + responseCode);
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.f.getInputStream()));
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                break;
            }
            arrayList.add(readLine);
        }
        bufferedReader.close();
        this.f.disconnect();
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb.append((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"));
        }
        return sb.toString();
    }
}
