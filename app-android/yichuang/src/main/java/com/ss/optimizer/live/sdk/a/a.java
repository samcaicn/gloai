package com.ss.optimizer.live.sdk.a;

import android.text.TextUtils;
import android.util.Pair;
import com.ss.android.common.util.NetworkUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.List;
import org.json.JSONObject;

/* compiled from: HttpApi.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {
    private final String a;
    private final b b;
    private final List<Pair<String, String>> c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(c cVar) {
        this.a = cVar.b;
        this.b = cVar.c;
        this.c = cVar.f1039d;
    }

    public JSONObject a(String str) throws Exception {
        return b(str);
    }

    public JSONObject a(String str, Object obj) throws Exception {
        return b(str, obj);
    }

    private JSONObject b(String str) throws Exception {
        return new JSONObject(this.b.a(a(this.a + str, this.c)));
    }

    private JSONObject b(String str, Object obj) throws Exception {
        return new JSONObject(this.b.a(a(this.a + str, this.c), obj.toString().getBytes("UTF-8"), "gzip", NetworkUtils.CONTENT_TYPE_JSON));
    }

    private static String a(String str, List<Pair<String, String>> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        if (str.indexOf(63) < 0) {
            if (list2.size() > 0) {
                sb.append("?");
            }
        } else {
            sb.append("&");
        }
        for (int i = 0; i < list2.size(); i++) {
            if (i > 0) {
                sb.append("&");
            }
            Pair pair = (Pair) ZeusTransformUtils.preCheckCast(list2.get(i), Pair.class, "com.byted.broadcast.lite");
            sb.append((String) ZeusTransformUtils.preCheckCast(pair.first, String.class, "com.byted.broadcast.lite"));
            sb.append('=');
            sb.append(a((String) ZeusTransformUtils.preCheckCast(pair.second, String.class, "com.byted.broadcast.lite"), "UTF-8"));
        }
        return sb.toString();
    }

    private static String a(String str, String str2) {
        try {
            return URLEncoder.encode(str, str2);
        } catch (UnsupportedEncodingException e2) {
            throw new IllegalArgumentException(e2);
        }
    }
}
