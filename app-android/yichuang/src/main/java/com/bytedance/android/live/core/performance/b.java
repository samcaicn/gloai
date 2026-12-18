package com.bytedance.android.live.core.performance;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import android.view.Choreographer;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.monitor.f;
import com.bytedance.android.live.core.performance.BaseSampler;
import com.bytedance.android.live.core.performance.c;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PerformanceMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b {
    private static Handler f;

    /* renamed from: a, reason: collision with root package name */
    private boolean f3378a = false;

    /* renamed from: b, reason: collision with root package name */
    private int f3379b = 300;

    /* renamed from: c, reason: collision with root package name */
    private final int f3380c = 3000;
    private ConcurrentHashMap<String, BaseSampler> e = new ConcurrentHashMap<>();
    private static b d = new b();
    private static Handler g = new Handler(Looper.getMainLooper());

    private b() {
    }

    public static b a() {
        return d;
    }

    public void a(boolean z, int i) {
        this.f3378a = z;
        this.f3379b = i;
        HandlerThread handlerThread = new HandlerThread("monitor-performance", 10);
        handlerThread.start();
        f = new Handler(handlerThread.getLooper());
    }

    public void a(String str, LifecycleOwner lifecycleOwner, Context context) {
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        a(str, lifecycleOwner2.getLifecycle(), (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    public void a(String str, Lifecycle lifecycle, Context context) {
        a(str, lifecycle, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), -1);
    }

    public void a(final String str, final Lifecycle lifecycle, Context context, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (this.f3378a) {
            if (TextUtils.equals(str, c.a.CreateLive.name())) {
                lifecycle = null;
            }
            String str2 = str + "-mem";
            if (i == -1) {
                i = this.f3379b;
            }
            final MemSampler memSampler = new MemSampler(i, 3000);
            this.e.put(str2, memSampler);
            if (lifecycle != null) {
                lifecycle.addObserver(memSampler);
            }
            memSampler.a(f, context2, new BaseSampler.a() { // from class: com.bytedance.android.live.core.performance.b.1
                @Override // com.bytedance.android.live.core.performance.BaseSampler.a
                public void a(ArrayList arrayList, HashMap<String, String> hashMap) {
                    b.this.a(arrayList, str, "mem", hashMap);
                    b.this.a(lifecycle, memSampler);
                }

                @Override // com.bytedance.android.live.core.performance.BaseSampler.a
                public void a() {
                    b.this.a(lifecycle, memSampler);
                }
            });
        }
    }

    public void a(String str, final HashMap<String, String> hashMap) {
        if (this.f3378a) {
            Iterator<String> it = this.e.keySet().iterator();
            while (it.hasNext()) {
                final String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                if (str2.contains(str)) {
                    glide.post(new Runnable() { // from class: com.bytedance.android.live.core.performance.-$$Lambda$b$PTw_0xw2C6yyjBlZU0goCzAi6to
                        @Override // java.lang.Runnable
                        public final void run() {
                            b.this.b(str2, hashMap);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(String str, HashMap hashMap) {
        BaseSampler baseSampler = (BaseSampler) ZeusTransformUtils.preCheckCast(this.e.get(str), BaseSampler.class, "com.byted.broadcast.lite");
        if (baseSampler != null) {
            baseSampler.a((HashMap<String, String>) hashMap);
        }
        this.e.remove(str);
    }

    public void a(String str) {
        a(str, (HashMap<String, String>) null);
    }

    public void b(String str) {
        if (this.f3378a) {
            Iterator<String> it = this.e.keySet().iterator();
            while (it.hasNext()) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                if (str2.contains(str)) {
                    ((BaseSampler) ZeusTransformUtils.preCheckCast(this.e.get(str2), BaseSampler.class, "com.byted.broadcast.lite")).a();
                    this.e.remove(str2);
                }
            }
        }
    }

    public void b(String str, LifecycleOwner lifecycleOwner, Context context) {
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        b(str, lifecycleOwner2.getLifecycle(), (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    public void b(String str, Lifecycle lifecycle, Context context) {
        b(str, lifecycle, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), -1);
    }

    public void b(final String str, final Lifecycle lifecycle, Context context, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (this.f3378a) {
            if (TextUtils.equals(str, c.a.CreateLive.name())) {
                lifecycle = null;
            }
            String str2 = str + "-cpu";
            if (i == -1) {
                i = this.f3379b;
            }
            final CpuSampler cpuSampler = new CpuSampler(i, 3000);
            this.e.put(str2, cpuSampler);
            if (lifecycle != null) {
                lifecycle.addObserver(cpuSampler);
            }
            cpuSampler.a(f, context2, new BaseSampler.a() { // from class: com.bytedance.android.live.core.performance.b.2
                @Override // com.bytedance.android.live.core.performance.BaseSampler.a
                public void a(ArrayList arrayList, HashMap<String, String> hashMap) {
                    if (b.this.a((ArrayList<Double>) arrayList) != 0.0d) {
                        b.this.a(arrayList, str, "cpu", hashMap);
                    }
                    b.this.a(lifecycle, cpuSampler);
                }

                @Override // com.bytedance.android.live.core.performance.BaseSampler.a
                public void a() {
                    b.this.a(lifecycle, cpuSampler);
                }
            });
        }
    }

    public void a(final String str, LifecycleOwner lifecycleOwner, Context context, int i) {
        final LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        final Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (this.f3378a && FpsSampler.d()) {
            if (i == 0) {
                a(str);
                return;
            }
            final String str2 = str + "-fps";
            g.post(new Runnable() { // from class: com.bytedance.android.live.core.performance.-$$Lambda$b$z9LdPoJqLkFr-uwYREmpN0w2Z5c
                @Override // java.lang.Runnable
                public final void run() {
                    b.this.a(str2, lifecycleOwner2, context2, str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, LifecycleOwner lifecycleOwner, Context context, String str2) {
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        FpsSampler fpsSampler = new FpsSampler(Choreographer.getInstance(), this.f3379b, 3000);
        this.e.put(str, fpsSampler);
        lifecycleOwner2.getLifecycle().addObserver(fpsSampler);
        fpsSampler.b();
        fpsSampler.a(f, context2, new BaseSampler.a(this, str2, lifecycleOwner2, fpsSampler) { // from class: com.bytedance.android.live.core.performance.b.3

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f3387a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ LifecycleOwner f3388b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ FpsSampler f3389c;
            final /* synthetic */ b d;

            {
                LifecycleOwner lifecycleOwner3 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner2, LifecycleOwner.class, "com.byted.broadcast.lite");
                this.d = this;
                this.f3388b = lifecycleOwner3;
                this.f3389c = fpsSampler;
            }

            @Override // com.bytedance.android.live.core.performance.BaseSampler.a
            public void a(ArrayList arrayList, HashMap<String, String> hashMap) {
                this.d.a(arrayList, this.f3387a, "fps", hashMap);
                this.d.a(this.f3388b.getLifecycle(), this.f3389c);
            }

            @Override // com.bytedance.android.live.core.performance.BaseSampler.a
            public void a() {
                this.d.a(this.f3388b.getLifecycle(), this.f3389c);
            }
        });
    }

    private JSONObject a(ArrayList arrayList, String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            synchronized (arrayList) {
                if (!TextUtils.isEmpty(str)) {
                    c.a(jSONObject, "biz", str);
                }
                if (arrayList != null && arrayList.size() != 0) {
                    if (TextUtils.equals("mem", str2)) {
                        if (arrayList.size() == 1) {
                            c.a(jSONObject, "mem", (JSONObject) ZeusTransformUtils.preCheckCast(arrayList.get(0), JSONObject.class, "com.byted.broadcast.lite"));
                        } else {
                            JSONObject jSONObject2 = new JSONObject();
                            JSONObject jSONObject3 = (JSONObject) ZeusTransformUtils.preCheckCast(arrayList.get(0), JSONObject.class, "com.byted.broadcast.lite");
                            for (int i = 0; i < jSONObject3.names().length(); i++) {
                                try {
                                    String string = jSONObject3.names().getString(i);
                                    ArrayList<Double> arrayList2 = new ArrayList<>();
                                    Iterator it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        arrayList2.add(Double.valueOf(((JSONObject) ZeusTransformUtils.preCheckCast(it.next(), JSONObject.class, "com.byted.broadcast.lite")).optInt(string, 0)));
                                    }
                                    jSONObject2.put(string, a(arrayList2));
                                } catch (JSONException e) {
                                    com.bytedance.android.live.core.b_.a.b("PerformanceMonitor", e);
                                }
                            }
                            c.a(jSONObject, str2, jSONObject2);
                        }
                    } else if (TextUtils.equals("cpu", str2) || TextUtils.equals("fps", str2)) {
                        c.a(jSONObject, str2, a((ArrayList<Double>) arrayList));
                    }
                    return jSONObject;
                }
                return jSONObject;
            }
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ArrayList arrayList, String str, String str2, HashMap<String, String> hashMap) {
        JSONObject a2 = a(arrayList, str, str2);
        if (hashMap != null) {
            c.a(a2, "extra", GsonHelper.get().toJson(hashMap));
        }
        glide.b(c.a(str), 0, a2);
        Logger.d("PerformanceMonitor", "monitor:" + a2.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public double a(ArrayList<Double> arrayList) {
        double d2 = 0.0d;
        if (arrayList.isEmpty()) {
            return 0.0d;
        }
        Iterator<Double> it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            Double d3 = (Double) ZeusTransformUtils.preCheckCast(it.next(), Double.class, "com.byted.broadcast.lite");
            if (d3 != null) {
                d2 += d3.doubleValue();
            } else {
                i++;
            }
        }
        return d2 / (arrayList.size() - i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final Lifecycle lifecycle, final BaseSampler baseSampler) {
        g.post(new Runnable() { // from class: com.bytedance.android.live.core.performance.b.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Lifecycle lifecycle2 = lifecycle;
                    if (lifecycle2 != null) {
                        lifecycle2.removeObserver(baseSampler);
                    }
                } catch (Throwable th) {
                    Logger.e("PerformanceMonitor", th.getMessage());
                }
            }
        });
    }

    public void c(String str, Lifecycle lifecycle, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        b(str, lifecycle, context2);
        a(str, lifecycle, context2);
    }
}
