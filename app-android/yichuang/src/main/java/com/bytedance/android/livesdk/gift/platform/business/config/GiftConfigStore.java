package com.bytedance.android.livesdk.gift.platform.business.config;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: GiftConfigStore.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u000b\u001a\u00020\u0000\"\b\b\u0000\u0010\f*\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\f0\u00052\u0006\u0010\u000e\u001a\u00020\u0006J!\u0010\u000f\u001a\u00020\u0000\"\u0004\b\u0000\u0010\u00102\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u0002H\u0010¢\u0006\u0002\u0010\u0013J!\u0010\u0014\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u00102\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0015\u001a\u0002H\u0010¢\u0006\u0002\u0010\u0016J#\u0010\u0017\u001a\u0002H\f\"\b\b\u0000\u0010\f*\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\f0\u0005¢\u0006\u0002\u0010\u0018J\u0006\u0010\u0019\u001a\u00020\u0000R\u001e\u0010\u0003\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R.\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bj\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0001`\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/config/GiftConfigStore;", "", "()V", "strategyMap", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/lang/Class;", "Lcom/bytedance/android/livesdk/gift/platform/business/config/IGiftStrategy;", "valueMap", "Ljava/util/HashMap;", "Lcom/bytedance/android/livesdk/gift/platform/business/config/GiftConfigKey;", "Lkotlin/collections/HashMap;", "configStrategy", "T", "clazz", "strategy", "configValue", "V", "key", "value", "(Lcom/bytedance/android/livesdk/gift/platform/business/config/GiftConfigKey;Ljava/lang/Object;)Lcom/bytedance/android/livesdk/gift/platform/business/config/GiftConfigStore;", "getConfig", "default", "(Lcom/bytedance/android/livesdk/gift/platform/business/config/GiftConfigKey;Ljava/lang/Object;)Ljava/lang/Object;", "getStrategy", "(Ljava/lang/Class;)Lcom/bytedance/android/livesdk/gift/platform/business/config/IGiftStrategy;", "instance", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.a.j, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GiftConfigStore {
    private final HashMap<GiftConfigKey, Object> a = new HashMap<>();
    private final ConcurrentHashMap<Class<?>, IGiftStrategy> b = new ConcurrentHashMap<>();

    public final <V> GiftConfigStore a(GiftConfigKey giftConfigKey, V v) {
        l.d(giftConfigKey, "key");
        ((Map) ZeusTransformUtils.preCheckCast(this.a, Map.class, "com.byted.broadcast.lite")).put(giftConfigKey, v);
        return this;
    }

    public final <T extends IGiftStrategy> GiftConfigStore a(Class<T> cls, IGiftStrategy iGiftStrategy) {
        IGiftStrategy iGiftStrategy2 = (IGiftStrategy) ZeusTransformUtils.wrapperContextForParams(iGiftStrategy, IGiftStrategy.class, "com.byted.broadcast.lite");
        l.d(cls, "clazz");
        l.d(iGiftStrategy2, "strategy");
        ((Map) ZeusTransformUtils.preCheckCast(this.b, Map.class, "com.byted.broadcast.lite")).put(cls, iGiftStrategy2);
        return this;
    }

    public final <V> V b(GiftConfigKey giftConfigKey, V v) {
        l.d(giftConfigKey, "key");
        Object obj = this.a.get(giftConfigKey);
        if (!ZeusTransformUtils.instanceOf(obj, Object.class)) {
            obj = null;
        }
        return obj != null ? (V) obj : v;
    }

    public final <T extends IGiftStrategy> T a(Class<T> cls) {
        Object putIfAbsent;
        l.d(cls, "clazz");
        ConcurrentMap concurrentMap = (ConcurrentMap) ZeusTransformUtils.preCheckCast(this.b, ConcurrentMap.class, "com.byted.broadcast.lite");
        Object obj = concurrentMap.get(cls);
        if (obj == null && (putIfAbsent = concurrentMap.putIfAbsent(cls, (obj = (IGiftStrategy) ZeusTransformUtils.preCheckCast(cls.newInstance(), IGiftStrategy.class, "com.byted.broadcast.lite")))) != null) {
            obj = putIfAbsent;
        }
        if (obj != null) {
            return (T) ZeusTransformUtils.preCheckCast(obj, IGiftStrategy.class, "com.byted.broadcast.lite");
        }
        throw new u("null cannot be cast to non-null type T");
    }
}
