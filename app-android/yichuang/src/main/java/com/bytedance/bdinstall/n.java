package com.bytedance.bdinstall;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: DefaultClient.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class n implements ae {
    private static final String[] a = {"GET", "POST"};

    @Override // com.bytedance.bdinstall.ae
    public String get(String str, Map<String, String> map) throws Exception {
        return a(0, str, (HashMap) ZeusTransformUtils.preCheckCast((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), null);
    }

    @Override // com.bytedance.bdinstall.ae
    public String post(String str, byte[] bArr, Map<String, String> map) throws Exception {
        return a(1, str, (HashMap) ZeusTransformUtils.preCheckCast((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), bArr);
    }

    @Override // com.bytedance.bdinstall.ae
    public String post(String str, byte[] bArr, String str2) throws Exception {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(str2)) {
            hashMap.put(UrlUtils.CONTENT_TYPE, str2);
        }
        return post(str, bArr, hashMap);
    }

    @Override // com.bytedance.bdinstall.ae
    public String post(String str, List<Pair<String, String>> list) throws Exception {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        JSONObject jSONObject = new JSONObject();
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                jSONObject.put((String) ZeusTransformUtils.preCheckCast(pair.first, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), pair.second);
            }
        }
        return post(str, jSONObject.toString().getBytes(), "application/json; charset=utf-8");
    }

    @Override // com.bytedance.bdinstall.ae
    public byte[] postStream(String str, byte[] bArr, Map<String, String> map) throws aq {
        return a(1, str, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), bArr, 1).c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DefaultClient.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        int a;
        String b;
        byte[] c;

        a(int i) {
            this.a = i;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:81:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x024c A[Catch: all -> 0x0255, TRY_ENTER, TryCatch #2 {all -> 0x0255, blocks: (B:79:0x0234, B:82:0x024c, B:83:0x0254), top: B:78:0x0234 }] */
    /* JADX WARN: Type inference failed for: r12v18, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.bytedance.bdinstall.n.a a(int r9, java.lang.String r10, java.util.Map<java.lang.String, java.lang.String> r11, byte[] r12, int r13) throws com.bytedance.bdinstall.aq {
        /*
            Method dump skipped, instructions count: 611
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdinstall.n.a(int, java.lang.String, java.util.Map, byte[], int):com.bytedance.bdinstall.n$a");
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0224 A[Catch: all -> 0x022d, TRY_ENTER, TryCatch #7 {all -> 0x022d, blocks: (B:87:0x01f2, B:96:0x0224, B:97:0x022c), top: B:86:0x01f2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(int r9, java.lang.String r10, java.util.HashMap<java.lang.String, java.lang.String> r11, byte[] r12) throws com.bytedance.bdinstall.aq {
        /*
            Method dump skipped, instructions count: 571
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdinstall.n.a(int, java.lang.String, java.util.HashMap, byte[]):java.lang.String");
    }
}
