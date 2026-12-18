package com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a;

import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor;
import com.bytedance.android.livesdkapi.base.Observer;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LinkPlayerState.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a extends com.bytedance.android.livesdk.c_.a.a<Integer> {
    private static a i;

    /* renamed from: a, reason: collision with root package name */
    public long f4411a;

    /* renamed from: b, reason: collision with root package name */
    public long f4412b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f4413c;
    public int d;
    public Sticker e;
    public String f;
    public int g;
    private long j;
    private boolean k = false;
    private boolean l = false;
    private boolean m = false;
    private boolean n = false;
    public final MutableLiveData<Boolean> h = new MutableLiveData<>();

    public /* synthetic */ void a(Object obj) {
        a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
    }

    private a() {
        this.v = 0;
    }

    public static a a() {
        if (i == null) {
            a aVar = new a();
            i = aVar;
            aVar.h.setValue(false);
        }
        return i;
    }

    public void a(Observer<Integer> observer) {
        Observer observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite");
        if (Looper.myLooper() != Looper.getMainLooper()) {
            g.a("removeObserver", a(Thread.currentThread().getStackTrace()));
        } else {
            super.a(observer2);
        }
    }

    public void a(Integer num) {
        if (num == null || num.intValue() < 0 || num.intValue() > 2) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            g.a("postValue", a(Thread.currentThread().getStackTrace()));
            return;
        }
        if (num.intValue() != 2) {
            this.k = false;
            this.l = false;
            this.m = false;
        }
        super.a(num);
    }

    public void a(boolean z) {
        this.m = z;
    }

    public void b() {
        this.n = true;
    }

    private String a(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr == null || stackTraceElementArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            sb.append(" at ");
            sb.append(stackTraceElement);
            sb.append("\n");
        }
        return sb.toString();
    }

    public void a(long j) {
        if (j > this.j) {
            this.j = j;
        }
    }

    public boolean c() {
        return ((Integer) ZeusTransformUtils.preCheckCast(this.v, Integer.class, "com.byted.broadcast.lite")).intValue() == 1;
    }

    public boolean d() {
        return ((Integer) ZeusTransformUtils.preCheckCast(this.v, Integer.class, "com.byted.broadcast.lite")).intValue() == 0;
    }

    public boolean e() {
        return this.l;
    }

    public boolean f() {
        return this.m;
    }

    public boolean g() {
        return this.n;
    }

    public boolean h() {
        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(this.h.getValue(), Boolean.class, "com.byted.broadcast.lite");
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public void i() {
        this.v = 0;
        this.k = false;
        this.l = false;
        this.j = 0L;
        this.f4411a = 0L;
        this.f4412b = 0L;
        this.f4413c = false;
        this.d = 0;
        this.e = null;
        this.f = null;
        this.n = false;
        this.h.setValue(false);
        this.m = false;
    }
}
