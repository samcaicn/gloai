package com.bytedance.framwork.core.sdkmonitor;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.openbroadcast.plugin.NetWorkUtilsHook;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.frameworks.core.encrypt.RequestEncryptUtils;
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
public class g {
    public static boolean a(Context context) {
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

    public static byte[] a(String str, String str2, boolean z) throws Throwable {
        if (TextUtils.isDigitsOnly(str)) {
            return null;
        }
        return a(str, null, str2, null, "GET", false, z).b();
    }

    public static com.bytedance.services.apm.api.c a(String str, byte[] bArr, String str2, String str3, String str4, boolean z, boolean z2) throws Throwable {
        HttpURLConnection httpURLConnection;
        URL url;
        byte[] a;
        DataOutputStream dataOutputStream;
        InputStream inputStream = null;
        try {
            LinkedList linkedList = new LinkedList();
            if (z2) {
                url = new URL(RequestEncryptUtils.tryEncryptRequest(str, linkedList));
            } else {
                url = new URL(str);
            }
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) ZeusTransformUtils.preCheckCast(url.openConnection(), HttpURLConnection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (z2) {
                try {
                    if (!linkedList.isEmpty()) {
                        Iterator it = linkedList.iterator();
                        while (it.hasNext()) {
                            Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            if (pair != null) {
                                httpURLConnection2.setRequestProperty((String) ZeusTransformUtils.preCheckCast(pair.first, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(pair.second, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                            }
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    httpURLConnection = httpURLConnection2;
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        com.bytedance.a.a.c.a(inputStream);
                        if (httpURLConnection != null) {
                            try {
                                httpURLConnection.disconnect();
                            } catch (Exception unused) {
                            }
                        }
                        throw th3;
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
                        com.bytedance.a.a.c.a(dataOutputStream);
                    } catch (Throwable th4) {
                        th = th4;
                        com.bytedance.a.a.c.a(dataOutputStream);
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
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
                                a = a(gZIPInputStream);
                                com.bytedance.a.a.c.a(gZIPInputStream);
                            } catch (Throwable th6) {
                                th = th6;
                                inputStream = gZIPInputStream;
                                com.bytedance.a.a.c.a(inputStream);
                                throw th;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                        }
                    } else {
                        a = a(inputStream2);
                    }
                    Map<String, List<String>> headerFields = httpURLConnection2.getHeaderFields();
                    HashMap hashMap = new HashMap();
                    Iterator<String> it2 = headerFields.keySet().iterator();
                    while (it2.hasNext()) {
                        String str5 = (String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        List list = (List) ZeusTransformUtils.preCheckCast(headerFields.get(str5), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        if (list != null && !com.bytedance.framwork.core.e.c.d.a(list)) {
                            hashMap.put(str5, list.get(0));
                        }
                    }
                    com.bytedance.services.apm.api.c cVar = new com.bytedance.services.apm.api.c(responseCode, hashMap, a);
                    com.bytedance.a.a.c.a(inputStream2);
                    if (httpURLConnection2 != null) {
                        try {
                            httpURLConnection2.disconnect();
                        } catch (Exception unused2) {
                        }
                    }
                    return cVar;
                } catch (Throwable th8) {
                    th = th8;
                    inputStream = inputStream2;
                    Throwable th22 = th;
                    httpURLConnection = httpURLConnection2;
                    th = th22;
                    throw th;
                }
            }
            throw new d(responseCode, httpURLConnection2.getResponseMessage());
        } catch (Throwable th9) {
            th = th9;
            httpURLConnection = null;
        }
    }

    public static byte[] a(InputStream inputStream) throws IOException {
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

    public static byte[] a(byte[] bArr, Map<String, String> map) throws IOException {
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
}
