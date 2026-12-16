package l.m.b;

import kotlin.jvm.internal.Lambda;

/* compiled from: ReflectionFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class h {
    public String a(e eVar) {
        String obj = eVar.getClass().getGenericInterfaces()[0].toString();
        return obj.startsWith("kotlin.jvm.functions.") ? obj.substring(21) : obj;
    }

    public String b(Lambda lambda) {
        return a(lambda);
    }
}
