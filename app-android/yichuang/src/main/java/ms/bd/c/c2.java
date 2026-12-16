package ms.bd.c;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.mobsec.metasec.ml.MSManagerUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import ms.bd.c.d2;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class c2 implements d2.a {
    private final long a;
    private final Context b;
    private final g0 c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c2(g0 g0Var, Context context, long j) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Objects.requireNonNull(context2, "context could not be null");
        this.c = g0Var;
        this.b = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.a = j;
    }

    @Override // ms.bd.c.d2.a
    public Map<String, String> frameSign(String str, int i) {
        if (this.a == -1) {
            return Collections.emptyMap();
        }
        HashMap hashMap = new HashMap();
        if (str == null || str.length() == 0) {
            return Collections.emptyMap();
        }
        long j = this.a;
        int i2 = b.a;
        String[] strArr = (String[]) l.a(33554442, i, j, str, null);
        if ((strArr instanceof String[]) && strArr.length % 2 == 0) {
            for (int i3 = 0; i3 < strArr.length; i3 += 2) {
                String str2 = strArr[i3];
                String str3 = strArr[i3 + 1];
                if (str2 != null && str3 != null) {
                    hashMap.put(str2, str3);
                }
            }
        }
        return hashMap;
    }

    @Override // ms.bd.c.d2.a
    public Map<String, String> getFeatureHash(String str, byte[] bArr) {
        HashMap hashMap = new HashMap();
        if (str != null && str.length() != 0) {
            long j = this.a;
            int i = b.a;
            String[] strArr = (String[]) l.a(33554438, 0, j, str, bArr);
            if (strArr != null && strArr.length % 2 == 0) {
                for (int i2 = 0; i2 < strArr.length; i2 += 2) {
                    String str2 = strArr[i2];
                    String str3 = strArr[i2 + 1];
                    if (str2 != null && str3 != null) {
                        hashMap.put(str2, str3);
                    }
                }
            }
        }
        return hashMap;
    }

    @Override // ms.bd.c.d2.a
    public Map<String, String> getReportRaw(String str, int i, Map<String, String> map) {
        String str2;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (this.a != -1) {
            if (map2 == null || map2.size() <= 0) {
                str2 = "";
            } else {
                JSONArray jSONArray = new JSONArray();
                Iterator it = map2.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(entry.getKey(), CharSequence.class, "com.byted.broadcast.lite")) && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(entry.getValue(), CharSequence.class, "com.byted.broadcast.lite"))) {
                        jSONArray.put(entry.getKey());
                        jSONArray.put(entry.getValue());
                    }
                }
                str2 = jSONArray.toString();
            }
            String str3 = str2;
            long j = this.a;
            int i2 = b.a;
            Object a = l.a(33554440, i, j, str, str3);
            if (a instanceof Object[]) {
                Object[] objArr = (Object[]) a;
                if (objArr.length >= 2 && objArr[0] != null && objArr[1] != null) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(objArr[0].toString(), objArr[1].toString());
                    return hashMap;
                }
            }
        }
        return Collections.emptyMap();
    }

    @Override // ms.bd.c.d2.a
    public String getToken() {
        long j = this.a;
        if (j == -1) {
            return "";
        }
        int i = b.a;
        return (String) ZeusTransformUtils.preCheckCast(l.a(33554439, 0, j, null, null), String.class, "com.byted.broadcast.lite");
    }

    @Override // ms.bd.c.d2.a
    public void postEventMessage(MSManagerUtils.MSBusinessHelper mSBusinessHelper) {
        if (this.a != -1) {
            int i = b.a;
            l.a(33554443, 0, 0L, null, mSBusinessHelper);
        }
    }

    @Override // ms.bd.c.d2.a
    public void report(String str) {
        if (this.a == -1 || TextUtils.isEmpty(str)) {
            return;
        }
        long j = this.a;
        Context context = this.b;
        int i = b.a;
        l.a(33554433, 0, j, str, context);
    }

    @Override // ms.bd.c.d2.a
    public void setBDDeviceID(String str) {
        this.c.f1772d = str;
        long j = this.a;
        if (j != -1) {
            Context context = this.b;
            int i = b.a;
            l.a(33554437, 0, j, str, context);
        }
    }

    @Override // ms.bd.c.d2.a
    public void setCollectMode(int i) {
        long j = this.a;
        if (j != -1) {
            int i2 = b.a;
            l.a(33554441, i, j, null, null);
        }
    }

    @Override // ms.bd.c.d2.a
    public void setDeviceID(String str) {
        this.c.c = str;
        long j = this.a;
        if (j != -1) {
            Context context = this.b;
            int i = b.a;
            l.a(33554434, 0, j, str, context);
        }
    }

    @Override // ms.bd.c.d2.a
    public void setInstallID(String str) {
        this.c.f1773e = str;
        long j = this.a;
        if (j != -1) {
            Context context = this.b;
            int i = b.a;
            l.a(33554435, 0, j, str, context);
        }
    }

    @Override // ms.bd.c.d2.a
    public void setMsSettingConfig(String str) {
        if (this.a != -1) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if (str.contains("content")) {
                    str = new JSONObject(str).getString("content");
                }
                String str2 = str;
                long j = this.a;
                Context context = this.b;
                int i = b.a;
                l.a(33554447, 0, j, str2, context);
            } catch (Exception unused) {
            }
        }
    }

    @Override // ms.bd.c.d2.a
    public void setSessionID(String str) {
        this.c.f1774f = str;
        long j = this.a;
        if (j != -1) {
            Context context = this.b;
            int i = b.a;
            l.a(33554436, 0, j, str, context);
        }
    }
}
