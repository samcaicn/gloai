package com.bytedance.framwork.core.d;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.openbroadcast.plugin.NetWorkUtilsHook;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* compiled from: MonitorNetUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class j {
    private static b a;

    /* compiled from: MonitorNetUtil.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface b {
        String a(String str, byte[] bArr);
    }

    /* compiled from: MonitorNetUtil.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum a {
        NONE(0),
        GZIP(1),
        DEFLATER(2);

        final int d;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        a(int i) {
            this.d = i;
        }
    }

    /* compiled from: MonitorNetUtil.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum c {
        NONE(0),
        MOBILE(1),
        MOBILE_2G(2),
        MOBILE_3G(3),
        WIFI(4),
        MOBILE_4G(5);

        final int g;

        public static c valueOf(String str) {
            return (c) ZeusTransformUtils.preCheckCast(Enum.valueOf(c.class, str), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        c(int i) {
            this.g = i;
        }

        public int a() {
            return this.g;
        }
    }

    public static c a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            NetworkInfo activeNetworkInfo = NetWorkUtilsHook.getActiveNetworkInfo((ConnectivityManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("connectivity"), ConnectivityManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                int type = activeNetworkInfo.getType();
                if (1 == type) {
                    return c.WIFI;
                }
                if (type == 0) {
                    switch (((TelephonyManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("phone"), TelephonyManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getNetworkType()) {
                        case 3:
                        case 5:
                        case 6:
                        case 8:
                        case 9:
                        case 10:
                        case 12:
                        case 14:
                        case 15:
                            return c.MOBILE_3G;
                        case 4:
                        case 7:
                        case 11:
                        default:
                            return c.MOBILE;
                        case 13:
                            return c.MOBILE_4G;
                    }
                }
                return c.MOBILE;
            }
            return c.NONE;
        } catch (Throwable unused) {
            return c.MOBILE;
        }
    }

    public static boolean b(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null) {
            return false;
        }
        try {
            NetworkInfo activeNetworkInfo = NetWorkUtilsHook.getActiveNetworkInfo((ConnectivityManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("connectivity"), ConnectivityManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isConnected();
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static com.bytedance.framwork.core.a.a a(String str, byte[] bArr, String str2, String str3, String str4, boolean z, boolean z2, Map<String, String> map) {
        HttpURLConnection httpURLConnection;
        byte[] a2;
        DataOutputStream dataOutputStream;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        InputStream inputStream = null;
        try {
            b bVar = a;
            if (bVar != null) {
                str = bVar.a(str, bArr);
            }
            LinkedList linkedList = new LinkedList();
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) ZeusTransformUtils.preCheckCast(new URL(str).openConnection(), HttpURLConnection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            try {
                com.bytedance.apm.common.utility.b.a(httpURLConnection2);
                if (z2 && !linkedList.isEmpty()) {
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        if (pair != null) {
                            httpURLConnection2.setRequestProperty((String) ZeusTransformUtils.preCheckCast(pair.first, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(pair.second, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                        }
                    }
                }
                if (z) {
                    httpURLConnection2.setDoOutput(true);
                } else {
                    httpURLConnection2.setDoOutput(false);
                }
                if (str2 != null) {
                    httpURLConnection2.setRequestProperty(UrlUtils.CONTENT_TYPE, str2);
                }
                if (str3 != null) {
                    httpURLConnection2.setRequestProperty("Content-Encoding", str3);
                }
                httpURLConnection2.setRequestProperty("Accept-Encoding", "gzip");
                httpURLConnection2.setRequestProperty("Version-Code", "1");
                if (map2 != null && !map2.isEmpty()) {
                    Iterator it2 = map2.entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        String str5 = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        String str6 = (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        if (!TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
                            httpURLConnection2.setRequestProperty(str5, str6);
                        }
                    }
                }
                if (str4 == null) {
                    throw new IllegalArgumentException("request method is not null");
                }
                httpURLConnection2.setRequestMethod(str4);
                if (bArr != null && bArr.length > 0) {
                    try {
                        dataOutputStream = new DataOutputStream(httpURLConnection2.getOutputStream());
                        try {
                            dataOutputStream.write(bArr);
                            dataOutputStream.flush();
                            e.a(dataOutputStream);
                        } catch (Throwable th) {
                            th = th;
                            e.a(dataOutputStream);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        dataOutputStream = null;
                    }
                }
                int responseCode = httpURLConnection2.getResponseCode();
                if (responseCode == 200) {
                    InputStream inputStream2 = httpURLConnection2.getInputStream();
                    try {
                        String contentEncoding = httpURLConnection2.getContentEncoding();
                        if (!TextUtils.isEmpty(contentEncoding) && contentEncoding.equalsIgnoreCase("gzip")) {
                            try {
                                GZIPInputStream gZIPInputStream = new GZIPInputStream(inputStream2);
                                try {
                                    a2 = a(gZIPInputStream);
                                    e.a(gZIPInputStream);
                                } catch (Throwable th3) {
                                    th = th3;
                                    inputStream = gZIPInputStream;
                                    e.a(inputStream);
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } else {
                            a2 = a(inputStream2);
                        }
                        Map<String, List<String>> headerFields = httpURLConnection2.getHeaderFields();
                        HashMap hashMap = new HashMap();
                        Iterator<String> it3 = headerFields.keySet().iterator();
                        while (it3.hasNext()) {
                            String str7 = (String) ZeusTransformUtils.preCheckCast(it3.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            List list = (List) ZeusTransformUtils.preCheckCast(headerFields.get(str7), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            if (list != null && !g.a(list)) {
                                hashMap.put(str7, list.get(0));
                            }
                        }
                        com.bytedance.framwork.core.a.a aVar = new com.bytedance.framwork.core.a.a(responseCode, hashMap, a2);
                        e.a(inputStream2);
                        if (httpURLConnection2 != null) {
                            try {
                                httpURLConnection2.disconnect();
                            } catch (Exception unused) {
                            }
                        }
                        return aVar;
                    } catch (Throwable th5) {
                        th = th5;
                        inputStream = inputStream2;
                        Throwable th6 = th;
                        httpURLConnection = httpURLConnection2;
                        th = th6;
                        try {
                            throw th;
                        } catch (Throwable th7) {
                            e.a(inputStream);
                            if (httpURLConnection != null) {
                                try {
                                    httpURLConnection.disconnect();
                                } catch (Exception unused2) {
                                }
                            }
                            throw th7;
                        }
                    }
                }
                throw new d(responseCode, httpURLConnection2.getResponseMessage());
            } catch (Throwable th8) {
                th = th8;
            }
        } catch (Throwable th9) {
            th = th9;
            httpURLConnection = null;
        }
    }

    public static byte[] a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int read = inputStream.read(bArr);
            if (-1 == read) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
        if (inputStream != null) {
            inputStream.close();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static byte[] a(byte[] bArr, Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bArr.length <= 128) {
            return bArr;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        try {
            try {
                gZIPOutputStream.write(bArr);
                gZIPOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                map2.put("Content-Encoding", "gzip");
                return byteArray;
            } catch (IOException e) {
                throw e;
            }
        } catch (Throwable th) {
            gZIPOutputStream.close();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.framwork.core.a.a a(java.lang.String r8, byte[] r9, com.bytedance.framwork.core.d.j.a r10, java.lang.String r11, boolean r12, java.util.Map<java.lang.String, java.lang.String> r13) {
        /*
            java.lang.Class<java.util.Map> r0 = java.util.Map.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r13 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r13, r0, r1)
            r7 = r13
            java.util.Map r7 = (java.util.Map) r7
            r13 = 0
            if (r8 != 0) goto Lf
            return r13
        Lf:
            r0 = 0
            if (r9 != 0) goto L14
            byte[] r9 = new byte[r0]
        L14:
            int r1 = r9.length
            com.bytedance.framwork.core.d.j$a r2 = com.bytedance.framwork.core.d.j.a.GZIP
            r3 = 128(0x80, float:1.794E-43)
            r4 = 8192(0x2000, float:1.14794E-41)
            if (r2 != r10) goto L3a
            if (r1 <= r3) goto L3a
            java.io.ByteArrayOutputStream r10 = new java.io.ByteArrayOutputStream
            r10.<init>(r4)
            java.util.zip.GZIPOutputStream r0 = new java.util.zip.GZIPOutputStream
            r0.<init>(r10)
            r0.write(r9)     // Catch: java.lang.Throwable -> L36
            r0.close()
            byte[] r9 = r10.toByteArray()
            java.lang.String r10 = "gzip"
            goto L69
        L36:
            r0.close()
            return r13
        L3a:
            com.bytedance.framwork.core.d.j$a r2 = com.bytedance.framwork.core.d.j.a.DEFLATER
            if (r2 != r10) goto L6c
            if (r1 <= r3) goto L6c
            java.io.ByteArrayOutputStream r10 = new java.io.ByteArrayOutputStream
            r10.<init>(r4)
            java.util.zip.Deflater r13 = new java.util.zip.Deflater
            r13.<init>()
            r13.setInput(r9)
            r13.finish()
            byte[] r9 = new byte[r4]
        L52:
            boolean r1 = r13.finished()
            if (r1 != 0) goto L60
            int r1 = r13.deflate(r9)
            r10.write(r9, r0, r1)
            goto L52
        L60:
            r13.end()
            byte[] r9 = r10.toByteArray()
            java.lang.String r10 = "deflate"
        L69:
            r1 = r9
            r3 = r10
            goto L6e
        L6c:
            r1 = r9
            r3 = r13
        L6e:
            if (r12 == 0) goto L98
            int r9 = r1.length
            byte[] r9 = com.bytedance.applog.encryptor.EncryptorUtil.encrypt(r1, r9)
            if (r9 == 0) goto L8d
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r8)
            java.lang.String r8 = "&tt_data=a"
            r10.append(r8)
            java.lang.String r8 = r10.toString()
            java.lang.String r11 = "application/octet-stream;tt-data=a"
            r0 = r8
            r1 = r9
            goto L8e
        L8d:
            r0 = r8
        L8e:
            r2 = r11
            r5 = 1
            r6 = 1
            java.lang.String r4 = "POST"
            com.bytedance.framwork.core.a.a r8 = a(r0, r1, r2, r3, r4, r5, r6, r7)
            return r8
        L98:
            r5 = 1
            r6 = 0
            java.lang.String r4 = "POST"
            r0 = r8
            r2 = r11
            com.bytedance.framwork.core.a.a r8 = a(r0, r1, r2, r3, r4, r5, r6, r7)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.framwork.core.d.j.a(java.lang.String, byte[], com.bytedance.framwork.core.d.j$a, java.lang.String, boolean, java.util.Map):com.bytedance.framwork.core.a.a");
    }
}
