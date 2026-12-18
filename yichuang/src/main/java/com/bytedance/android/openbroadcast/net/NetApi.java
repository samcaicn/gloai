package com.bytedance.android.openbroadcast.net;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.util.Arrays;
import java.util.Map;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class NetApi {
    private static final int BUFFER_SIZE = 1024;
    private static final String HEADER_CONTENT_TYPE = "Content-Type";
    private static final String PROTOCOL_CHARSET = "utf-8";
    private static final int TIMEOUT = 5000;

    public static String request(boolean z, String str, Map<String, String> map, Map<String, String> map2) {
        return request(z, str, map, (map2 == null || map2.isEmpty()) ? null : new JSONObject(map2).toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b6, code lost:
    
        if (r4 != null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c8, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b8, code lost:
    
        r4.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c5, code lost:
    
        if (r4 == null) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String request(boolean r3, java.lang.String r4, java.util.Map<java.lang.String, java.lang.String> r5, java.lang.String r6) {
        /*
            boolean r0 = com.bytedance.android.live.base.f.a_.a(r6)
            r1 = 0
            if (r0 == 0) goto L9
            r6 = r1
            goto Ld
        L9:
            byte[] r6 = r6.getBytes()
        Ld:
            if (r5 != 0) goto L14
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
        L14:
            com.bytedance.android.openbroadcast.net.c r0 = com.bytedance.android.openbroadcast.net.SecTools.a
            r0.a(r3, r4, r5, r6)
            java.net.URL r0 = new java.net.URL     // Catch: java.lang.Throwable -> Lbe java.lang.Exception -> Lc0
            r0.<init>(r4)     // Catch: java.lang.Throwable -> Lbe java.lang.Exception -> Lc0
            javax.net.ssl.X509TrustManager r4 = systemDefaultTrustManager()     // Catch: java.lang.Throwable -> Lbe java.lang.Exception -> Lc0
            javax.net.ssl.SSLSocketFactory r4 = systemDefaultSslSocketFactory(r4)     // Catch: java.lang.Throwable -> Lbe java.lang.Exception -> Lc0
            javax.net.ssl.HttpsURLConnection.setDefaultSSLSocketFactory(r4)     // Catch: java.lang.Throwable -> Lbe java.lang.Exception -> Lc0
            java.net.URLConnection r4 = r0.openConnection()     // Catch: java.lang.Throwable -> Lbe java.lang.Exception -> Lc0
            javax.net.ssl.HttpsURLConnection r4 = (javax.net.ssl.HttpsURLConnection) r4     // Catch: java.lang.Throwable -> Lbe java.lang.Exception -> Lc0
            java.util.Set r5 = r5.entrySet()     // Catch: java.lang.Exception -> Lbc java.lang.Throwable -> Lc9
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Exception -> Lbc java.lang.Throwable -> Lc9
        L37:
            boolean r0 = r5.hasNext()     // Catch: java.lang.Exception -> Lbc java.lang.Throwable -> Lc9
            if (r0 == 0) goto L53
            java.lang.Object r0 = r5.next()     // Catch: java.lang.Exception -> Lbc java.lang.Throwable -> Lc9
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Exception -> Lbc java.lang.Throwable -> Lc9
            java.lang.Object r2 = r0.getKey()     // Catch: java.lang.Exception -> Lbc java.lang.Throwable -> Lc9
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> Lbc java.lang.Throwable -> Lc9
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Exception -> Lbc java.lang.Throwable -> Lc9
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> Lbc java.lang.Throwable -> Lc9
            r4.setRequestProperty(r2, r0)     // Catch: java.lang.Exception -> Lbc java.lang.Throwable -> Lc9
            goto L37
        L53:
            r5 = 5000(0x1388, float:7.006E-42)
            r4.setConnectTimeout(r5)     // Catch: java.lang.Exception -> Lbc java.lang.Throwable -> Lc9
            com.bytedance.android.openbroadcast.net.a r5 = com.bytedance.android.openbroadcast.net.a.a     // Catch: java.lang.Exception -> Lbc java.lang.Throwable -> Lc9
            r4.setHostnameVerifier(r5)     // Catch: java.lang.Exception -> Lbc java.lang.Throwable -> Lc9
            if (r3 == 0) goto L84
            if (r6 == 0) goto L7e
            int r3 = r6.length     // Catch: java.lang.Exception -> Lbc java.lang.Throwable -> Lc9
            if (r3 == 0) goto L7e
            r3 = 1
            r4.setDoOutput(r3)     // Catch: java.lang.Exception -> Lbc java.lang.Throwable -> Lc9
            int r3 = r6.length     // Catch: java.lang.Exception -> Lbc java.lang.Throwable -> Lc9
            r4.setFixedLengthStreamingMode(r3)     // Catch: java.lang.Exception -> Lbc java.lang.Throwable -> Lc9
            java.io.BufferedOutputStream r3 = new java.io.BufferedOutputStream     // Catch: java.lang.Exception -> Lbc java.lang.Throwable -> Lc9
            java.io.OutputStream r5 = r4.getOutputStream()     // Catch: java.lang.Exception -> Lbc java.lang.Throwable -> Lc9
            r3.<init>(r5)     // Catch: java.lang.Exception -> Lbc java.lang.Throwable -> Lc9
            r3.write(r6)     // Catch: java.lang.Exception -> Lbc java.lang.Throwable -> Lc9
            r3.flush()     // Catch: java.lang.Exception -> Lbc java.lang.Throwable -> Lc9
            r3.close()     // Catch: java.lang.Exception -> Lbc java.lang.Throwable -> Lc9
        L7e:
            java.lang.String r3 = "POST"
            r4.setRequestMethod(r3)     // Catch: java.lang.Exception -> Lbc java.lang.Throwable -> Lc9
            goto L89
        L84:
            java.lang.String r3 = "GET"
            r4.setRequestMethod(r3)     // Catch: java.lang.Exception -> Lbc java.lang.Throwable -> Lc9
        L89:
            int r3 = r4.getResponseCode()     // Catch: java.lang.Exception -> Lbc java.lang.Throwable -> Lc9
            r5 = 200(0xc8, float:2.8E-43)
            if (r3 < r5) goto Lb6
            r5 = 300(0x12c, float:4.2E-43)
            if (r3 >= r5) goto Lb6
            java.lang.String r3 = "Content-Type"
            java.lang.String r3 = r4.getHeaderField(r3)     // Catch: java.lang.Exception -> Lbc java.lang.Throwable -> Lc9
            java.lang.String r5 = "utf-8"
            java.lang.String r3 = parseCharset(r3, r5)     // Catch: java.lang.Exception -> Lbc java.lang.Throwable -> Lc9
            java.lang.String r5 = new java.lang.String     // Catch: java.lang.Exception -> Lbc java.lang.Throwable -> Lc9
            java.io.InputStream r6 = r4.getInputStream()     // Catch: java.lang.Exception -> Lbc java.lang.Throwable -> Lc9
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r6 = inputStreamToByteArray(r6, r0)     // Catch: java.lang.Exception -> Lbc java.lang.Throwable -> Lc9
            r5.<init>(r6, r3)     // Catch: java.lang.Exception -> Lbc java.lang.Throwable -> Lc9
            if (r4 == 0) goto Lb5
            r4.disconnect()     // Catch: java.lang.Exception -> Lb5
        Lb5:
            return r5
        Lb6:
            if (r4 == 0) goto Lc8
        Lb8:
            r4.disconnect()     // Catch: java.lang.Exception -> Lc8
            goto Lc8
        Lbc:
            r3 = move-exception
            goto Lc2
        Lbe:
            r3 = move-exception
            goto Lcb
        Lc0:
            r3 = move-exception
            r4 = r1
        Lc2:
            r3.printStackTrace()     // Catch: java.lang.Throwable -> Lc9
            if (r4 == 0) goto Lc8
            goto Lb8
        Lc8:
            return r1
        Lc9:
            r3 = move-exception
            r1 = r4
        Lcb:
            if (r1 == 0) goto Ld0
            r1.disconnect()     // Catch: java.lang.Exception -> Ld0
        Ld0:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.openbroadcast.net.NetApi.request(boolean, java.lang.String, java.util.Map, java.lang.String):java.lang.String");
    }

    private static byte[] inputStreamToByteArray(InputStream inputStream, int i) throws IOException {
        if (inputStream == null) {
            return null;
        }
        if (i < 1) {
            i = 1;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[i];
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                byteArrayOutputStream.write(bArr, 0, read);
            } else {
                byteArrayOutputStream.close();
                inputStream.close();
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    private static String parseCharset(String str, String str2) {
        if (str != null) {
            String[] split = str.split(";", 0);
            for (int i = 1; i < split.length; i++) {
                String[] split2 = split[i].trim().split("=", 0);
                if (split2.length == 2 && split2[0].equals("charset")) {
                    return split2[1];
                }
            }
        }
        return str2;
    }

    private static SSLSocketFactory systemDefaultSslSocketFactory(X509TrustManager x509TrustManager) throws IOException {
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, new TrustManager[]{x509TrustManager}, null);
            return sSLContext.getSocketFactory();
        } catch (GeneralSecurityException e) {
            throw new IOException("No System TLS", e);
        }
    }

    private static X509TrustManager systemDefaultTrustManager() throws IOException {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            if (trustManagers.length != 1 || !(trustManagers[0] instanceof X509TrustManager)) {
                throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
            }
            return (X509TrustManager) trustManagers[0];
        } catch (GeneralSecurityException e) {
            throw new IOException("No System TLS", e);
        }
    }

    private byte[] getBody(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return jSONObject.toString().getBytes(PROTOCOL_CHARSET);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return null;
        }
    }
}
