package com.android.ttcjpaysdk.base.service.bean;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: ReuseHostDomain.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \t2\u00020\u0001:\u0001\tB3\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0006j\b\u0012\u0004\u0012\u00020\u0003`\u0007¢\u0006\u0002\u0010\bR\u0012\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0006j\b\u0012\u0004\u0012\u00020\u0003`\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/android/ttcjpaysdk/base/service/bean/ReuseHostDomain;", "", "bd_host_domain", "", "integrated_host_domain", "h5_path_list", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V", "Companion", "base-service_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ReuseHostDomain {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public String bd_host_domain;
    public ArrayList<String> h5_path_list;
    public String integrated_host_domain;

    public ReuseHostDomain() {
        this(null, null, null, 7, null);
    }

    @JvmStatic
    public static final ReuseHostDomain fromJson(String str) {
        return INSTANCE.fromJson(str);
    }

    public ReuseHostDomain(String str, String str2, ArrayList<String> arrayList) {
        l.d(str, "bd_host_domain");
        l.d(str2, "integrated_host_domain");
        l.d(arrayList, "h5_path_list");
        this.bd_host_domain = str;
        this.integrated_host_domain = str2;
        this.h5_path_list = arrayList;
    }

    public /* synthetic */ ReuseHostDomain(String str, String str2, ArrayList arrayList, int i, g gVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? new ArrayList() : arrayList);
    }

    /* compiled from: ReuseHostDomain.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/android/ttcjpaysdk/base/service/bean/ReuseHostDomain$Companion;", "", "()V", "fromJson", "Lcom/android/ttcjpaysdk/base/service/bean/ReuseHostDomain;", "jsonString", "", "base-service_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        @JvmStatic
        public final ReuseHostDomain fromJson(String jsonString) {
            l.d(jsonString, "jsonString");
            ReuseHostDomain reuseHostDomain = new ReuseHostDomain(null, null, null, 7, null);
            try {
                JSONObject jSONObject = new JSONObject(jsonString);
                String optString = jSONObject.optString("bd_host_domain");
                l.b(optString, "optString(\"bd_host_domain\")");
                reuseHostDomain.bd_host_domain = optString;
                String optString2 = jSONObject.optString("integrated_host_domain");
                l.b(optString2, "optString(\"integrated_host_domain\")");
                reuseHostDomain.integrated_host_domain = optString2;
                JSONArray optJSONArray = jSONObject.optJSONArray("h5_path_list");
                l.b(optJSONArray, "pathArray");
                ReuseHostDomainKt.toStringList(optJSONArray, reuseHostDomain.h5_path_list);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return reuseHostDomain;
        }
    }
}
