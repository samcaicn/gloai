package f.d.b.w;

import androidx.annotation.NonNull;
import com.apm.insight.CrashInfoCallback;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.IOOMCallback;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class d {
    public final List<ICrashCallback> a = new CopyOnWriteArrayList();
    public final List<ICrashCallback> b = new CopyOnWriteArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final List<ICrashCallback> f992c = new CopyOnWriteArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final List<ICrashCallback> f993d = new CopyOnWriteArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final List<IOOMCallback> f994e = new CopyOnWriteArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final List<CrashInfoCallback> f995f = new CopyOnWriteArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[CrashType.values().length];
            a = iArr;
            try {
                iArr[CrashType.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[CrashType.ANR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[CrashType.JAVA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[CrashType.LAUNCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[CrashType.NATIVE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @NonNull
    public List<IOOMCallback> a() {
        return this.f994e;
    }

    public void b(CrashInfoCallback crashInfoCallback) {
        if (this.f995f.contains(crashInfoCallback)) {
            return;
        }
        this.f995f.add(crashInfoCallback);
    }

    public void c(ICrashCallback iCrashCallback, CrashType crashType) {
        List<ICrashCallback> list;
        int i = a.a[crashType.ordinal()];
        if (i == 1) {
            this.a.add(iCrashCallback);
            this.b.add(iCrashCallback);
            this.f992c.add(iCrashCallback);
        } else if (i != 2) {
            if (i == 3) {
                list = this.b;
            } else if (i == 4) {
                list = this.a;
            } else if (i != 5) {
                return;
            } else {
                list = this.f992c;
            }
            list.add(iCrashCallback);
        }
        list = this.f993d;
        list.add(iCrashCallback);
    }

    public void d(IOOMCallback iOOMCallback) {
        this.f994e.add(iOOMCallback);
    }

    @NonNull
    public List<ICrashCallback> e() {
        return this.a;
    }

    public void f(ICrashCallback iCrashCallback, CrashType crashType) {
        List<ICrashCallback> list;
        int i = a.a[crashType.ordinal()];
        if (i == 1) {
            this.a.remove(iCrashCallback);
            this.b.remove(iCrashCallback);
            this.f992c.remove(iCrashCallback);
        } else if (i != 2) {
            if (i == 3) {
                list = this.b;
            } else if (i == 4) {
                list = this.a;
            } else if (i != 5) {
                return;
            } else {
                list = this.f992c;
            }
            list.remove(iCrashCallback);
        }
        list = this.f993d;
        list.remove(iCrashCallback);
    }

    public void g(IOOMCallback iOOMCallback) {
        this.f994e.remove(iOOMCallback);
    }

    @NonNull
    public List<ICrashCallback> h() {
        return this.b;
    }

    @NonNull
    public List<ICrashCallback> i() {
        return this.f992c;
    }

    @NonNull
    public List<ICrashCallback> j() {
        return this.f993d;
    }

    @NonNull
    public List<CrashInfoCallback> k() {
        return this.f995f;
    }
}
