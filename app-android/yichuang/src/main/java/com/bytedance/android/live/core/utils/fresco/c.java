package com.bytedance.android.live.core.utils.fresco;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import androidx.collection.ArrayMap;
import com.bytedance.android.live.core.monitor.f;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.config.z;
import com.bytedance.common.utility.Logger;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.bytex.pthread.base.PThreadExecutorsUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ImageNetworkRequestsMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c extends com.facebook.imagepipeline.h.a {

    /* renamed from: a, reason: collision with root package name */
    private static ExecutorService f3666a;

    /* renamed from: c, reason: collision with root package name */
    private int f3668c;

    /* renamed from: b, reason: collision with root package name */
    private final Map<String, List<String>> f3667b = new ArrayMap();
    private long d = -1;

    public void a(com.facebook.imagepipeline.k.c cVar) {
        this.f3668c++;
        cVar.a(this);
    }

    public void a(String str, String str2, Map<String, String> map) {
        super.a(str, str2, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
        List list = (List) ZeusTransformUtils.preCheckCast(this.f3667b.get(str), List.class, "com.byted.broadcast.lite");
        if (list != null) {
            list.add(str2);
        }
    }

    public void a(com.facebook.imagepipeline.k.b bVar, Object obj, String str, boolean z) {
        super.a(bVar, obj, str, z);
        this.f3667b.put(str, new LinkedList());
        if (this.d == -1) {
            this.d = SystemClock.elapsedRealtime();
        }
    }

    public void a(String str) {
        super.a(str);
        this.f3667b.remove(str);
    }

    public void a(final com.facebook.imagepipeline.k.b bVar, String str, final Throwable th, boolean z) {
        super.a(bVar, str, th, z);
        this.f3667b.remove(str);
        int i = this.f3668c - 1;
        this.f3668c = i;
        if (i == 0) {
            a();
            f3666a.submit(new Runnable() { // from class: com.bytedance.android.live.core.utils.fresco.-$$Lambda$c$7qm3_WMXzk5B1-B58DjLO6pkp9U
                @Override // java.lang.Runnable
                public final void run() {
                    c.a(th, bVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Throwable th, com.facebook.imagepipeline.k.b bVar) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (NetworkUtils.isNetworkAvailable(context)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errorDesc", th.toString());
                jSONObject.put("url", bVar.b());
                jSONObject.put("userId", ((com.bytedance.android.live.base.e.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.base.a_.a(com.bytedance.android.live.base.e.b.class), com.bytedance.android.live.base.e.b.class, "com.byted.broadcast.lite")).a());
                jSONObject.put("networkType", NetworkUtils.getNetworkAccessType(context));
                glide.a("hotsoon_image_load_log", "image_error", jSONObject);
            } catch (Exception e) {
                e.printStackTrace();
            }
            glide.c("hotsoon_image_load_error_rate", 1, jSONObject);
            com.bytedance.android.live.core.monitor.d.a(bVar.b().toString(), th.toString(), !((z) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_FRESCO_CONFIG_KEY.getValue(), z.class, "com.byted.broadcast.lite")).a);
        }
    }

    public void a(com.facebook.imagepipeline.k.b bVar, String str, boolean z) {
        super.a(bVar, str, z);
        List list = (List) ZeusTransformUtils.preCheckCast(this.f3667b.remove(str), List.class, "com.byted.broadcast.lite");
        final long j = -1;
        if (list != null && list.contains("NetworkFetchProducer")) {
            final Uri b2 = bVar.b();
            if (this.d > 0) {
                long elapsedRealtime = SystemClock.elapsedRealtime() - this.d;
                this.d = -1L;
                j = elapsedRealtime;
            }
            a();
            f3666a.submit(new Runnable() { // from class: com.bytedance.android.live.core.utils.fresco.-$$Lambda$c$3GCJC0ocRhl23FOb0MgelH6tjFI
                @Override // java.lang.Runnable
                public final void run() {
                    c.b(b2, j);
                }
            });
            return;
        }
        final Uri b3 = bVar.b();
        if (this.d > 0) {
            long elapsedRealtime2 = SystemClock.elapsedRealtime() - this.d;
            this.d = -1L;
            j = elapsedRealtime2;
        }
        a();
        a();
        f3666a.submit(new Runnable() { // from class: com.bytedance.android.live.core.utils.fresco.-$$Lambda$c$INkXkE9rJQYMvePwpv4BtRpVYz4
            @Override // java.lang.Runnable
            public final void run() {
                c.a(b3, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(Uri uri, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", uri);
        } catch (JSONException unused) {
        }
        glide.c("hotsoon_image_load_error_rate", 0, jSONObject);
        if (j > 0) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("duration", j);
                jSONObject2.put("url", uri);
            } catch (JSONException unused2) {
            }
            glide.a("hotsoon_image_load_duration", "hotsoon_image_load", jSONObject2);
            glide.a("hotsoon_image_load", "load_time", (float) j);
            if (Logger.debug()) {
                Logger.d("image_monitor", "no cache = " + uri + " duration = " + j);
            }
        }
        com.bytedance.android.live.core.monitor.d.a(uri.toString(), j, !((z) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_FRESCO_CONFIG_KEY.getValue(), z.class, "com.byted.broadcast.lite")).a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Uri uri, long j) {
        com.bytedance.android.live.core.monitor.d.b(uri.toString(), j, !((z) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_FRESCO_CONFIG_KEY.getValue(), z.class, "com.byted.broadcast.lite")).a);
    }

    private void a() {
        if (f3666a == null) {
            synchronized (c.class) {
                if (f3666a == null) {
                    f3666a = PThreadExecutorsUtils.newFixedThreadPool(1, new ThreadFactory() { // from class: com.bytedance.android.live.core.utils.fresco.-$$Lambda$c$-k8OoMk9HdRtPdEoLBM8jURaa6w
                        @Override // java.util.concurrent.ThreadFactory
                        public final Thread newThread(Runnable runnable) {
                            Thread a2;
                            a2 = c.a(runnable);
                            return a2;
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread a(Runnable runnable) {
        return new Thread((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"), "image-net-requests-monitor");
    }
}
