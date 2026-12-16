package com.apm.insight.runtime;

import com.apm.insight.CrashInfoCallback;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.IOOMCallback;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private final List<ICrashCallback> f831a = new CopyOnWriteArrayList();

    /* renamed from: b, reason: collision with root package name */
    private final List<ICrashCallback> f832b = new CopyOnWriteArrayList();

    /* renamed from: c, reason: collision with root package name */
    private final List<ICrashCallback> f833c = new CopyOnWriteArrayList();
    private final List<ICrashCallback> d = new CopyOnWriteArrayList();
    private final List<IOOMCallback> e = new CopyOnWriteArrayList();
    private final List<CrashInfoCallback> f = new CopyOnWriteArrayList();

    /* renamed from: com.apm.insight.runtime.c$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f834a;

        static {
            int[] iArr = new int[CrashType.values().length];
            f834a = iArr;
            try {
                iArr[CrashType.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f834a[CrashType.ANR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f834a[CrashType.JAVA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f834a[CrashType.LAUNCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f834a[CrashType.NATIVE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public List<IOOMCallback> a() {
        return this.e;
    }

    public void a(CrashInfoCallback crashInfoCallback) {
        if (this.f.contains(crashInfoCallback)) {
            return;
        }
        this.f.add(crashInfoCallback);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(ICrashCallback iCrashCallback, CrashType crashType) {
        List<ICrashCallback> list;
        ICrashCallback iCrashCallback2 = (ICrashCallback) ZeusTransformUtils.wrapperContextForParams(iCrashCallback, ICrashCallback.class, "com.byted.broadcast.lite");
        int i = AnonymousClass1.f834a[crashType.ordinal()];
        if (i == 1) {
            this.f831a.add(iCrashCallback2);
            this.f832b.add(iCrashCallback2);
            this.f833c.add(iCrashCallback2);
        } else if (i != 2) {
            if (i == 3) {
                list = this.f832b;
            } else if (i == 4) {
                list = this.f831a;
            } else if (i != 5) {
                return;
            } else {
                list = this.f833c;
            }
            list.add(iCrashCallback2);
        }
        list = this.d;
        list.add(iCrashCallback2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(IOOMCallback iOOMCallback) {
        this.e.add((IOOMCallback) ZeusTransformUtils.wrapperContextForParams(iOOMCallback, IOOMCallback.class, "com.byted.broadcast.lite"));
    }

    public List<ICrashCallback> b() {
        return this.f831a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(ICrashCallback iCrashCallback, CrashType crashType) {
        List<ICrashCallback> list;
        ICrashCallback iCrashCallback2 = (ICrashCallback) ZeusTransformUtils.wrapperContextForParams(iCrashCallback, ICrashCallback.class, "com.byted.broadcast.lite");
        int i = AnonymousClass1.f834a[crashType.ordinal()];
        if (i == 1) {
            this.f831a.remove(iCrashCallback2);
            this.f832b.remove(iCrashCallback2);
            this.f833c.remove(iCrashCallback2);
        } else if (i != 2) {
            if (i == 3) {
                list = this.f832b;
            } else if (i == 4) {
                list = this.f831a;
            } else if (i != 5) {
                return;
            } else {
                list = this.f833c;
            }
            list.remove(iCrashCallback2);
        }
        list = this.d;
        list.remove(iCrashCallback2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(IOOMCallback iOOMCallback) {
        this.e.remove((IOOMCallback) ZeusTransformUtils.wrapperContextForParams(iOOMCallback, IOOMCallback.class, "com.byted.broadcast.lite"));
    }

    public List<ICrashCallback> c() {
        return this.f832b;
    }

    public List<ICrashCallback> d() {
        return this.f833c;
    }

    public List<ICrashCallback> e() {
        return this.d;
    }

    public List<CrashInfoCallback> f() {
        return this.f;
    }
}
