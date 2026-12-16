package com.android.ttcjpaysdk.base.service.bean;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONArray;

/* compiled from: ReuseHostDomain.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\"\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006¨\u0006\u0007"}, d2 = {"toStringList", "", "Lorg/json/JSONArray;", "list", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "base-service_release"}, k = 2, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ReuseHostDomainKt {
    public static final void toStringList(JSONArray jSONArray, ArrayList<String> arrayList) {
        l.d(jSONArray, "receiver$0");
        l.d(arrayList, "list");
        try {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(jSONArray.optString(i));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
