package com.bytedance.android.live.network;

import android.text.TextUtils;
import android.util.Pair;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: ICommonParamsInterceptor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface a {
    C0017a a(C0017a c0017a);

    void a(Map<String, String> map);

    /* compiled from: ICommonParamsInterceptor.java */
    /* renamed from: com.bytedance.android.live.network.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class C0017a {
        String a;
        List<com.bytedance.android.live.base.model.e> b;

        public C0017a(String str, List<com.bytedance.android.live.base.model.e> list) {
            List<com.bytedance.android.live.base.model.e> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            this.a = str;
            this.b = list2;
        }

        public String a() {
            return this.a;
        }

        public String b() {
            if (TextUtils.isEmpty(this.a)) {
                return "";
            }
            try {
                URI b = b(this.a);
                return b == null ? "" : b.getPath();
            } catch (Exception unused) {
                return "";
            }
        }

        public void a(String str) {
            this.a = str;
        }

        public List<com.bytedance.android.live.base.model.e> c() {
            return this.b;
        }

        private static URI b(String str) throws RuntimeException {
            if (str == null || str.isEmpty()) {
                return null;
            }
            try {
                try {
                    return new URI(str);
                } catch (URISyntaxException unused) {
                    return URI.create(str.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
                }
            } catch (Exception unused2) {
                return c(str);
            }
        }

        private static URI c(String str) throws RuntimeException {
            if (str == null || str.isEmpty()) {
                return null;
            }
            try {
                int indexOf = str.indexOf("?");
                if (indexOf > 0) {
                    str = str.substring(0, indexOf);
                }
                return URI.create(str);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* compiled from: ICommonParamsInterceptor.java */
    /* renamed from: com.bytedance.android.live.network.a$-CC, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public final /* synthetic */ class CC {
        public static String a(List<Pair<String, String>> list, String str) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            StringBuilder sb = new StringBuilder();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, "com.byted.broadcast.lite");
                String a = a((String) ZeusTransformUtils.preCheckCast(pair.first, String.class, "com.byted.broadcast.lite"), str);
                String str2 = (String) ZeusTransformUtils.preCheckCast(pair.second, String.class, "com.byted.broadcast.lite");
                String a2 = str2 != null ? a(str2, str) : "";
                if (sb.length() > 0) {
                    sb.append("&");
                }
                sb.append(a);
                sb.append("=");
                sb.append(a2);
            }
            return sb.toString();
        }

        public static String a(String str, String str2) {
            if (str2 == null) {
                str2 = "ISO-8859-1";
            }
            try {
                return URLEncoder.encode(str, str2);
            } catch (UnsupportedEncodingException e) {
                throw new IllegalArgumentException(e);
            }
        }
    }
}
