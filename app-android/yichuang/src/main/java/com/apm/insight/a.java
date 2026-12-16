package com.apm.insight;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private Map<CrashType, List<AttachUserData>> f517a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private Map<CrashType, List<AttachUserData>> f518b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private Map<String, String> f519c = new HashMap();
    private ICrashFilter d = null;

    private void c(CrashType crashType, AttachUserData attachUserData) {
        List<AttachUserData> list;
        AttachUserData attachUserData2 = (AttachUserData) ZeusTransformUtils.wrapperContextForParams(attachUserData, AttachUserData.class, "com.byted.broadcast.lite");
        if (this.f517a.get(crashType) == null) {
            list = new ArrayList<>();
            this.f517a.put(crashType, list);
        } else {
            list = (List) ZeusTransformUtils.preCheckCast(this.f517a.get(crashType), List.class, "com.byted.broadcast.lite");
        }
        list.add(attachUserData2);
    }

    private void d(CrashType crashType, AttachUserData attachUserData) {
        List<AttachUserData> list;
        AttachUserData attachUserData2 = (AttachUserData) ZeusTransformUtils.wrapperContextForParams(attachUserData, AttachUserData.class, "com.byted.broadcast.lite");
        if (this.f518b.get(crashType) == null) {
            list = new ArrayList<>();
            this.f518b.put(crashType, list);
        } else {
            list = (List) ZeusTransformUtils.preCheckCast(this.f518b.get(crashType), List.class, "com.byted.broadcast.lite");
        }
        list.add(attachUserData2);
    }

    private void e(CrashType crashType, AttachUserData attachUserData) {
        AttachUserData attachUserData2 = (AttachUserData) ZeusTransformUtils.wrapperContextForParams(attachUserData, AttachUserData.class, "com.byted.broadcast.lite");
        List list = (List) ZeusTransformUtils.preCheckCast(this.f517a.get(crashType), List.class, "com.byted.broadcast.lite");
        if (list != null) {
            list.remove(attachUserData2);
        }
    }

    private void f(CrashType crashType, AttachUserData attachUserData) {
        AttachUserData attachUserData2 = (AttachUserData) ZeusTransformUtils.wrapperContextForParams(attachUserData, AttachUserData.class, "com.byted.broadcast.lite");
        List list = (List) ZeusTransformUtils.preCheckCast(this.f518b.get(crashType), List.class, "com.byted.broadcast.lite");
        if (list != null) {
            list.remove(attachUserData2);
        }
    }

    public List<AttachUserData> a(CrashType crashType) {
        return (List) ZeusTransformUtils.preCheckCast(this.f517a.get(crashType), List.class, "com.byted.broadcast.lite");
    }

    public Map<String, String> a() {
        return this.f519c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(AttachUserData attachUserData, CrashType crashType) {
        AttachUserData attachUserData2 = (AttachUserData) ZeusTransformUtils.wrapperContextForParams(attachUserData, AttachUserData.class, "com.byted.broadcast.lite");
        if (crashType == CrashType.ALL) {
            c(CrashType.LAUNCH, attachUserData2);
            c(CrashType.JAVA, attachUserData2);
            c(CrashType.CUSTOM_JAVA, attachUserData2);
            c(CrashType.NATIVE, attachUserData2);
            c(CrashType.ANR, attachUserData2);
            crashType = CrashType.DART;
        }
        c(crashType, attachUserData2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(CrashType crashType, AttachUserData attachUserData) {
        AttachUserData attachUserData2 = (AttachUserData) ZeusTransformUtils.wrapperContextForParams(attachUserData, AttachUserData.class, "com.byted.broadcast.lite");
        if (crashType == CrashType.ALL) {
            e(CrashType.LAUNCH, attachUserData2);
            e(CrashType.JAVA, attachUserData2);
            e(CrashType.CUSTOM_JAVA, attachUserData2);
            e(CrashType.NATIVE, attachUserData2);
            e(CrashType.ANR, attachUserData2);
            crashType = CrashType.DART;
        }
        e(crashType, attachUserData2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(ICrashFilter iCrashFilter) {
        this.d = (ICrashFilter) ZeusTransformUtils.wrapperContextForParams(iCrashFilter, ICrashFilter.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Map<? extends String, ? extends String> map) {
        this.f519c.putAll((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
    }

    public ICrashFilter b() {
        return this.d;
    }

    public List<AttachUserData> b(CrashType crashType) {
        return (List) ZeusTransformUtils.preCheckCast(this.f518b.get(crashType), List.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(AttachUserData attachUserData, CrashType crashType) {
        AttachUserData attachUserData2 = (AttachUserData) ZeusTransformUtils.wrapperContextForParams(attachUserData, AttachUserData.class, "com.byted.broadcast.lite");
        if (crashType == CrashType.ALL) {
            d(CrashType.LAUNCH, attachUserData2);
            d(CrashType.JAVA, attachUserData2);
            d(CrashType.CUSTOM_JAVA, attachUserData2);
            d(CrashType.NATIVE, attachUserData2);
            d(CrashType.ANR, attachUserData2);
            crashType = CrashType.DART;
        }
        d(crashType, attachUserData2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(CrashType crashType, AttachUserData attachUserData) {
        AttachUserData attachUserData2 = (AttachUserData) ZeusTransformUtils.wrapperContextForParams(attachUserData, AttachUserData.class, "com.byted.broadcast.lite");
        if (crashType == CrashType.ALL) {
            f(CrashType.LAUNCH, attachUserData2);
            f(CrashType.JAVA, attachUserData2);
            f(CrashType.CUSTOM_JAVA, attachUserData2);
            f(CrashType.NATIVE, attachUserData2);
            f(CrashType.ANR, attachUserData2);
            crashType = CrashType.DART;
        }
        f(crashType, attachUserData2);
    }
}
