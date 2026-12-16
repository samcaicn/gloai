package ms.bd.c;

import android.text.TextUtils;
import com.bytedance.mobsec.metasec.ml.MSConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class g0 {
    public static final int CLIENT_TYPE_BUSINESS = 1;
    public static final int CLIENT_TYPE_INHOUSE = 0;
    public static final int CLIENT_TYPE_UNKNOWN = -1;
    public static final int COLLECT_MODE_DEFAULT = 99999;
    public static final int COLLECT_MODE_FINANCE = 300;
    public static final int COLLECT_MODE_MINIMIZE = 5;
    public static final int COLLECT_MODE_ML_AL = 810;
    public static final int COLLECT_MODE_ML_MINIMIZE = 290;
    public static final int COLLECT_MODE_ML_TEEN = 280;
    public static final int OVREGION_TYPE_SG = 0;
    public static final int OVREGION_TYPE_UNKNOWN = -1;
    public static final int OVREGION_TYPE_VA = 1;
    protected String a = "";
    protected String b = "";
    protected String c = "";

    /* renamed from: d, reason: collision with root package name */
    protected String f1772d = "";

    /* renamed from: e, reason: collision with root package name */
    protected String f1773e = "";

    /* renamed from: f, reason: collision with root package name */
    protected String f1774f = "";

    /* renamed from: g, reason: collision with root package name */
    protected String f1775g = "";
    protected String h = "";
    protected String i = "";
    protected int j = -1;
    protected int k = -1;
    protected int l = COLLECT_MODE_DEFAULT;
    protected Map<String, String> m = new HashMap();
    protected Map<String, String> n = new HashMap();
    protected MSConfig.Builder.a o;
    protected String p;
    protected int q;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static abstract class a<T extends b> extends g0 implements b {
        public a(String str, String str2) {
            this(str, str2, g0.COLLECT_MODE_DEFAULT);
        }

        public a(String str, String str2, int i) {
            this.a = str;
            this.i = str2;
            this.l = i;
            if (TextUtils.isEmpty(str) || "0".equals(str) || TextUtils.isEmpty(str2)) {
                throw new IllegalArgumentException("appID or license must be set.");
            }
        }

        public a(String str, String str2, String str3) {
            this(str, str2, str3, g0.COLLECT_MODE_DEFAULT);
        }

        public a(String str, String str2, String str3, int i) {
            this.f1775g = str;
            this.h = str2;
            this.i = str3;
            this.l = i;
            if (TextUtils.isEmpty(str) || "0".equals(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
                throw new IllegalArgumentException("sdkID or license must be set.");
            }
        }

        public g0 a() {
            if (this.j != -1) {
                return this;
            }
            throw new IllegalArgumentException("MSConfig init error");
        }

        public T addAdvanceInfo0(String str, String str2) {
            this.n.put(str, str2);
            return this;
        }

        public T setBDDeviceID0(String str) {
            this.f1772d = str;
            return this;
        }

        public T setChannel0(String str) {
            this.b = str;
            return this;
        }

        public T setClientType0(int i) {
            this.j = i;
            return this;
        }

        public T setCustomInfo0(Map<String, String> map) {
            Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            if (map2 == null) {
                map2 = new HashMap<>();
            }
            this.m = map2;
            return this;
        }

        public T setDeviceID0(String str) {
            this.c = str;
            return this;
        }

        public T setFetchedDidInterface0(MSConfig.Builder.a aVar) {
            this.o = (MSConfig.Builder.a) ZeusTransformUtils.wrapperContextForParams(aVar, MSConfig.Builder.a.class, "com.byted.broadcast.lite");
            return this;
        }

        public T setInstallID0(String str) {
            this.f1773e = str;
            return this;
        }

        public T setMsComplianceScene0(MSConfig.Builder.b bVar) {
            m.a().a((MSConfig.Builder.b) ZeusTransformUtils.wrapperContextForParams(bVar, MSConfig.Builder.b.class, "com.byted.broadcast.lite"));
            return this;
        }

        public T setMsSettingConfig0(MSConfig.Builder.c cVar) {
            n.a().a((MSConfig.Builder.c) ZeusTransformUtils.wrapperContextForParams(cVar, MSConfig.Builder.c.class, "com.byted.broadcast.lite"));
            return this;
        }

        public T setOVRegionType0(int i) {
            this.k = i;
            return this;
        }

        public T setSecssionID0(String str) {
            this.f1774f = str;
            return this;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface b {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String a(Object obj) {
        return (obj == null || !ZeusTransformUtils.instanceOf(obj, String.class)) ? "" : ((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite")).trim();
    }

    public synchronized void setFetchedDid(String str) {
        this.p = str;
        this.q = 1;
    }
}
