package android.ss.com.vboost.a;

import android.ss.com.vboost.CapabilityType;
import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* compiled from: CapabilityInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f38a = "android.ss.com.vboost.a.a";

    /* renamed from: b, reason: collision with root package name */
    private final LinkedHashMap<String, String> f39b = new LinkedHashMap<>(64);

    private a() {
    }

    public static a a() {
        return new a();
    }

    public void a(String str, String str2) {
        if (str.indexOf(61) != -1 || str.indexOf(59) != -1 || str.indexOf(0) != -1) {
            android.ss.com.vboost.e.c.d(f38a, "Key \"" + str + "\" contains invalid character (= or ; or \\0)");
            return;
        }
        if (str2.indexOf(61) != -1 || str2.indexOf(59) != -1 || str2.indexOf(0) != -1) {
            android.ss.com.vboost.e.c.d(f38a, "Value \"" + str2 + "\" contains invalid character (= or ; or \\0)");
            return;
        }
        b(str, str2);
    }

    public void a(String str, int i) {
        b(str, Integer.toString(i));
    }

    private void b(String str, String str2) {
        this.f39b.remove(str);
        this.f39b.put(str, str2);
    }

    public String a(String str) {
        return (String) ZeusTransformUtils.preCheckCast(this.f39b.get(str), String.class, "com.byted.broadcast.lite");
    }

    public void a(CapabilityType capabilityType, List<c> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        String str = capabilityType.a() + "_limit_rule";
        if (list2 == null) {
            a(str, "(0:0:0,0:0,0:0)");
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list2.size(); i++) {
            c cVar = (c) ZeusTransformUtils.preCheckCast(list2.get(i), c.class, "com.byted.broadcast.lite");
            sb.append("(");
            sb.append(cVar.f43a ? "1" : "0");
            sb.append(":");
            sb.append(cVar.f44b);
            sb.append(":");
            sb.append(cVar.f45c);
            sb.append(",");
            sb.append(cVar.d ? "1" : "0");
            sb.append(":");
            sb.append(cVar.e);
            sb.append(",");
            sb.append(cVar.f ? "1" : "0");
            sb.append(":");
            sb.append(cVar.g);
            sb.append(")");
            if (i != list2.size() - 1) {
                sb.append(',');
            }
        }
        a(str, sb.toString());
    }

    public void a(d dVar) {
        if (dVar == null) {
            a("task_priority_limit_rule", "0,0,0");
            return;
        }
        a("task_priority_limit_rule", dVar.f46a + "," + dVar.f47b + "," + dVar.f48c);
    }

    private Set<CapabilityType> b(String str) {
        if (str == null) {
            return null;
        }
        TextUtils.SimpleStringSplitter simpleStringSplitter = new TextUtils.SimpleStringSplitter(',');
        simpleStringSplitter.setString(str);
        HashSet hashSet = new HashSet();
        Iterator it = simpleStringSplitter.iterator();
        while (it.hasNext()) {
            hashSet.add(CapabilityType.a(Integer.parseInt((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"))));
        }
        if (hashSet.size() == 0) {
            return null;
        }
        return hashSet;
    }

    public Set<CapabilityType> b() {
        return b(a("support_capability_set"));
    }

    public void a(Set<CapabilityType> set) {
        Set set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, "com.byted.broadcast.lite");
        StringBuilder sb = new StringBuilder();
        Iterator it = set2.iterator();
        while (it.hasNext()) {
            sb.append(((CapabilityType) ZeusTransformUtils.preCheckCast(it.next(), CapabilityType.class, "com.byted.broadcast.lite")).b());
            if (it.hasNext()) {
                sb.append(",");
            }
        }
        a("support_capability_set", sb.toString());
    }

    public void a(b bVar) {
        a("cpu_core_limit_by", bVar.ordinal());
    }
}
