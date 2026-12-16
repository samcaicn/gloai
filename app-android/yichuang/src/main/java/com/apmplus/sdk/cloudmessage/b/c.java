package com.apmplus.sdk.cloudmessage.b;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* compiled from: DefaultMultipartUtility.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class c extends a {
    private HttpURLConnection d;

    public c(String str, String str2) {
        this(str, str2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str, String str2, Map<String, String> map) {
        super(str2);
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        HttpURLConnection httpURLConnection = (HttpURLConnection) ZeusTransformUtils.preCheckCast(new URL(str).openConnection(), HttpURLConnection.class, "com.byted.broadcast.lite");
        this.d = httpURLConnection;
        com.bytedance.apm.common.utility.b.a(httpURLConnection);
        this.d.setUseCaches(false);
        this.d.setDoOutput(true);
        this.d.setDoInput(true);
        this.d.setRequestMethod("POST");
        this.d.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + this.f908a);
        if (map2 != null) {
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                this.d.setRequestProperty((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite"));
            }
        }
        this.f909b = new DataOutputStream(this.d.getOutputStream());
    }

    @Override // com.apmplus.sdk.cloudmessage.b.a, com.apmplus.sdk.cloudmessage.b.f
    public final d a() {
        super.a();
        ArrayList arrayList = new ArrayList();
        int responseCode = this.d.getResponseCode();
        if (responseCode == 200) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.d.getInputStream()));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                arrayList.add(readLine);
            }
            bufferedReader.close();
            this.d.disconnect();
            StringBuilder sb = new StringBuilder();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                sb.append((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"));
            }
            return new d(responseCode, sb.toString().getBytes());
        }
        throw new IOException("Server returned non-OK status: ".concat(String.valueOf(responseCode)));
    }
}
