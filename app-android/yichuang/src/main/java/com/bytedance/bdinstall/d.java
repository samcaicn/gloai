package com.bytedance.bdinstall;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Api.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d {
    private static final String[] a = {Api.KEY_AID, Api.KEY_APP_VERSION, "tt_data", Api.KEY_DEVICE_ID, "bd_did"};

    /* JADX INFO: Access modifiers changed from: package-private */
    public static JSONObject a(ae aeVar, String str, JSONObject jSONObject, boolean z, z zVar, boolean z2) {
        String str2;
        ae aeVar2 = (ae) ZeusTransformUtils.wrapperContextForParams(aeVar, ae.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        z zVar2 = (z) ZeusTransformUtils.wrapperContextForParams(zVar, z.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        HashMap<String, String> a2 = a(z, z2);
        try {
            byte[] b = b(jSONObject.toString(), z, zVar2);
            if (b != null && z) {
                str = str + "&tt_data=a";
            }
            str2 = aeVar2.post(str, b, a2);
        } catch (Exception e) {
            q.b("Register#doRegister http error = ", e);
            e.printStackTrace();
            str2 = null;
        }
        if (str2 == null) {
            return null;
        }
        try {
            return new JSONObject(str2);
        } catch (JSONException e2) {
            q.b("Register#doRegister parse json error " + str2 + ", ", e2);
            e2.printStackTrace();
            return null;
        }
    }

    private static String a(String str, boolean z, z zVar) {
        z zVar2 = (z) ZeusTransformUtils.wrapperContextForParams(zVar, z.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        Uri parse = Uri.parse(str);
        String query = parse.getQuery();
        ArrayList arrayList = new ArrayList();
        for (String str2 : a) {
            String queryParameter = parse.getQueryParameter(str2);
            if (!TextUtils.isEmpty(queryParameter)) {
                arrayList.add(new Pair(str2, queryParameter));
            }
        }
        Uri.Builder buildUpon = parse.buildUpon();
        buildUpon.clearQuery();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            buildUpon.appendQueryParameter((String) ZeusTransformUtils.preCheckCast(pair.first, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(pair.second, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        buildUpon.appendQueryParameter("tt_info", new String(Base64.encode(b(query, z, zVar2), 8)));
        return buildUpon.build().toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(ae aeVar, String str, boolean z, z zVar, boolean z2) {
        String str2;
        ae aeVar2 = (ae) ZeusTransformUtils.wrapperContextForParams(aeVar, ae.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        z zVar2 = (z) ZeusTransformUtils.wrapperContextForParams(zVar, z.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        StringBuilder sb = new StringBuilder(str);
        HashMap<String, String> a2 = a(z2);
        JSONObject jSONObject = null;
        try {
            str2 = aeVar2.get(a(sb.toString(), z, zVar2), a2);
        } catch (Exception e) {
            q.b("Register#active http error = ", e);
            e.printStackTrace();
            str2 = null;
        }
        if (str2 != null) {
            try {
                jSONObject = new JSONObject(str2);
            } catch (JSONException e2) {
                q.b("Register#active parse json error " + str2 + ", ", e2);
                e2.printStackTrace();
            }
        }
        return jSONObject != null && "success".equals(jSONObject.optString("message", ""));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static HashMap<String, String> a(final boolean z) {
        HashMap<String, String> hashMap = new HashMap<>();
        try {
            Pair buildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.bdinstall.d.1
            });
            if (buildBDNetworkTag != null) {
                hashMap.put(buildBDNetworkTag.first, buildBDNetworkTag.second);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return hashMap;
    }

    private static byte[] b(String str, boolean z, z zVar) {
        byte[] byteArray;
        z zVar2 = (z) ZeusTransformUtils.wrapperContextForParams(zVar, z.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        GZIPOutputStream gZIPOutputStream = null;
        try {
            try {
                if (z) {
                    GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(byteArrayOutputStream);
                    try {
                        gZIPOutputStream2.write(str.getBytes("UTF-8"));
                        gZIPOutputStream = gZIPOutputStream2;
                    } catch (Throwable th) {
                        th = th;
                        gZIPOutputStream = gZIPOutputStream2;
                        try {
                            q.a(th);
                            if (gZIPOutputStream != null) {
                                gZIPOutputStream.close();
                            }
                            byteArray = byteArrayOutputStream.toByteArray();
                            return !z ? byteArray : byteArray;
                        } catch (Throwable th2) {
                            if (gZIPOutputStream != null) {
                                try {
                                    gZIPOutputStream.close();
                                } catch (IOException e) {
                                    q.a(e);
                                }
                            }
                            throw th2;
                        }
                    }
                } else {
                    byteArrayOutputStream.write(str.getBytes("UTF-8"));
                }
            } catch (Throwable th3) {
                th = th3;
            }
            if (gZIPOutputStream != null) {
                gZIPOutputStream.close();
            }
        } catch (IOException e2) {
            q.a(e2);
        }
        byteArray = byteArrayOutputStream.toByteArray();
        if (!z && zVar2 != null) {
            return zVar2.encrypt(byteArray, byteArray.length);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(StringBuilder sb, String str, String str2) {
        if (sb == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        if (sb.toString().indexOf(63) < 0) {
            sb.append("?");
        } else {
            sb.append("&");
        }
        sb.append(str);
        sb.append("=");
        sb.append(Uri.encode(str2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static HashMap<String, String> a(boolean z, final boolean z2) {
        HashMap<String, String> hashMap = new HashMap<>(2);
        if (z) {
            hashMap.put(UrlUtils.CONTENT_TYPE, "application/octet-stream;tt-data=a");
        } else {
            hashMap.put(UrlUtils.CONTENT_TYPE, "application/json; charset=utf-8");
        }
        try {
            Pair buildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.bdinstall.d.2
            });
            if (buildBDNetworkTag != null) {
                hashMap.put(buildBDNetworkTag.first, buildBDNetworkTag.second);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return hashMap;
    }
}
