package com.bytedance.android.livesdk.chatroom.h_.ablity;

import android.os.SystemClock;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.service.ILiveAudienceSDKService;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.e.n;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.o;
import kotlin.p;

/* compiled from: WarmingUpBeforeEnterMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0006\u001a\u00020\u0007J,\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e0\rH\u0003J\u001c\u0010\u000f\u001a\u00020\u00102\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e0\rH\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/methodchannel/ablity/WarmingUpBeforeEnterMethod;", "", "()V", "classLoader", "Ljava/lang/ClassLoader;", "kotlin.jvm.PlatformType", "invoke", "", "loadClass", "Ljava/lang/Class;", "fullName", "", "timeCost", "", "", "printStatistic", "", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.h_.a.j, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class WarmingUpBeforeEnterMethod {
    public static final a a = new a(null);
    private final ClassLoader b = getClass().getClassLoader();

    public static final /* synthetic */ Class a(WarmingUpBeforeEnterMethod warmingUpBeforeEnterMethod, String str, Map map) {
        return warmingUpBeforeEnterMethod.a(str, (Map<String, Long>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
    }

    public static final /* synthetic */ void a(WarmingUpBeforeEnterMethod warmingUpBeforeEnterMethod, Map map) {
        warmingUpBeforeEnterMethod.a((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
    }

    public final boolean a() {
        long uptimeMillis = SystemClock.uptimeMillis();
        TTExecutors.getCPUThreadPool().submit((Runnable) ZeusTransformUtils.preCheckCast(new b(this, ((ILiveAudienceSDKService) ZeusTransformUtils.preCheckCast(e.a(ILiveAudienceSDKService.class), ILiveAudienceSDKService.class, "com.byted.broadcast.lite")).needPreLoadingClasses(), (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite"), uptimeMillis), Runnable.class, "com.byted.broadcast.lite"));
        return false;
    }

    /* compiled from: WarmingUpBeforeEnterMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.h_.a.j$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements Runnable {
        final /* synthetic */ WarmingUpBeforeEnterMethod a;
        final /* synthetic */ List b;
        final /* synthetic */ Map c;
        final /* synthetic */ long d;

        b(WarmingUpBeforeEnterMethod warmingUpBeforeEnterMethod, List list, Map map, long j) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            this.a = warmingUpBeforeEnterMethod;
            this.b = list2;
            this.c = map2;
            this.d = j;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Field[] declaredFields;
            com.bytedance.android.live.core.b_.a.c("WarmingUpBeforeEnterMethod", "start in " + Thread.currentThread());
            List list = this.b;
            l.b(list, "classes");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                Class cls = (Class) ZeusTransformUtils.preCheckCast(it.next(), Class.class, "com.byted.broadcast.lite");
                WarmingUpBeforeEnterMethod warmingUpBeforeEnterMethod = this.a;
                l.b(cls, "it");
                Class a = WarmingUpBeforeEnterMethod.a(warmingUpBeforeEnterMethod, cls.getCanonicalName(), this.c);
                if (a != null && (declaredFields = a.getDeclaredFields()) != null) {
                    for (Field field : declaredFields) {
                        l.b(field, "field");
                        Class<?> type = field.getType();
                        l.b(type, "field.type");
                        String canonicalName = type.getCanonicalName();
                        if (canonicalName != null && !this.c.containsKey(canonicalName) && !n.b(canonicalName, "android", false, 2, (Object) null) && !n.b(canonicalName, "java", false, 2, (Object) null)) {
                            Class<?> type2 = field.getType();
                            l.b(type2, "field.type");
                            if (!type2.isPrimitive()) {
                                WarmingUpBeforeEnterMethod.a(this.a, canonicalName, this.c);
                            }
                        }
                    }
                }
            }
            com.bytedance.android.live.core.b_.a.c("WarmingUpBeforeEnterMethod", "yao, warming up: " + this.c.size() + " classes, " + (SystemClock.uptimeMillis() - this.d) + "ms in total");
            WarmingUpBeforeEnterMethod.a(this.a, this.c);
        }
    }

    private final Class<?> a(String str, Map<String, Long> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Class<?> cls = (Class) ZeusTransformUtils.preCheckCast((Object) null, Class.class, "com.byted.broadcast.lite");
        if (this.b == null || str == null) {
            return cls;
        }
        try {
            o.a aVar = o.a;
            long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            cls = this.b.loadClass(str);
            map2.put(str, Long.valueOf((SystemClock.elapsedRealtimeNanos() - elapsedRealtimeNanos) / 1000));
            o.f(ab.a);
            return cls;
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            o.f(p.a(th));
            return cls;
        }
    }

    private final void a(Map<String, Long> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        double s = s.s((Iterable) ZeusTransformUtils.preCheckCast(map2.values(), Iterable.class, "com.byted.broadcast.lite"));
        Map map3 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        Iterator it = map2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            if (((Number) ZeusTransformUtils.preCheckCast(entry.getValue(), Number.class, "com.byted.broadcast.lite")).doubleValue() > s / ((double) 2)) {
                map3.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it2 = map3.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.core.b_.a.a("WarmingUpBeforeEnterMethod", "Load " + ((String) ZeusTransformUtils.preCheckCast(entry2.getKey(), String.class, "com.byted.broadcast.lite")) + " cost " + ((Number) ZeusTransformUtils.preCheckCast(entry2.getValue(), Number.class, "com.byted.broadcast.lite")).longValue() + " us");
        }
    }

    /* compiled from: WarmingUpBeforeEnterMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/methodchannel/ablity/WarmingUpBeforeEnterMethod$Companion;", "", "()V", "TAG", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.h_.a.j$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}
