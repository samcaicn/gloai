package com.bytedance.android.live.saas.middleware;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ProxyUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001b\u0010\b\u001a\u0004\u0018\u0001H\t\"\u0004\b\u0000\u0010\t2\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0002\u0010\u000bR2\u0010\u0003\u001a&\u0012\u0004\u0012\u00020\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0004j\u0012\u0012\u0004\u0012\u00020\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/ProxyUtils;", "", "()V", "mCacheMaps", "Ljava/util/HashMap;", "", "Ljava/lang/ref/WeakReference;", "Lkotlin/collections/HashMap;", "get", "T", "className", "(Ljava/lang/String;)Ljava/lang/Object;", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ProxyUtils {
    public static final ProxyUtils INSTANCE = new ProxyUtils();
    private static final HashMap<String, WeakReference<?>> mCacheMaps = new HashMap<>();

    private ProxyUtils() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object] */
    public final synchronized <T> T get(String className) {
        T t;
        l.d(className, "className");
        t = null;
        try {
            HashMap<String, WeakReference<?>> hashMap = mCacheMaps;
            WeakReference weakReference = (WeakReference) ZeusTransformUtils.preCheckCast(hashMap.get(className), WeakReference.class, "com.byted.broadcast.lite");
            Object obj = weakReference != null ? weakReference.get() : null;
            boolean instanceOf = ZeusTransformUtils.instanceOf(obj, Object.class);
            ?? r2 = obj;
            if (!instanceOf) {
                r2 = 0;
            }
            if (r2 == 0) {
                r2 = ZeusTransformUtils.forName(className, "com.byted.broadcast.lite").newInstance();
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(className, new WeakReference(r2));
            }
            t = r2;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return t;
    }
}
