package com.bytedance.android.live.browser.container;

import com.bytedance.android.live.container.ILiveHybridContainer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.k;

/* compiled from: HybridContainerManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0007J\u0006\u0010\u0011\u001a\u00020\u0005J\u0006\u0010\u0012\u001a\u00020\u000eJ\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u0005J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u0005J\u000e\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005RC\u0010\u0003\u001a*\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0004j\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006`\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/live/browser/container/HybridContainerManager;", "", "()V", "containerMap", "Ljava/util/HashMap;", "", "Ljava/lang/ref/WeakReference;", "Lcom/bytedance/android/live/container/ILiveHybridContainer;", "Lkotlin/collections/HashMap;", "getContainerMap", "()Ljava/util/HashMap;", "containerMap$delegate", "Lkotlin/Lazy;", "addContainer", "", "containerId", "container", "buildContainerId", "clear", "closeContainerById", "", "getContainerById", "removeContainer", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class HybridContainerManager {

    /* renamed from: a, reason: collision with root package name */
    public static final HybridContainerManager f2404a = new HybridContainerManager();

    /* renamed from: b, reason: collision with root package name */
    private static final g f2405b = h.a(k.c, (Function0) ZeusTransformUtils.preCheckCast(a.f2406a, Function0.class, "com.byted.broadcast.lite"));

    private final HashMap<String, WeakReference<ILiveHybridContainer>> b() {
        return (HashMap) ZeusTransformUtils.preCheckCast(f2405b.a(), HashMap.class, "com.byted.broadcast.lite");
    }

    private HybridContainerManager() {
    }

    /* compiled from: HybridContainerManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a*\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001j\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003`\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "Ljava/util/HashMap;", "", "Ljava/lang/ref/WeakReference;", "Lcom/bytedance/android/live/container/ILiveHybridContainer;", "Lkotlin/collections/HashMap;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a extends m implements Function0<HashMap<String, WeakReference<ILiveHybridContainer>>> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f2406a = new a();

        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HashMap<String, WeakReference<ILiveHybridContainer>> invoke() {
            return new HashMap<>();
        }
    }

    public final void a(String str, ILiveHybridContainer iLiveHybridContainer) {
        ILiveHybridContainer iLiveHybridContainer2 = (ILiveHybridContainer) ZeusTransformUtils.wrapperContextForParams(iLiveHybridContainer, ILiveHybridContainer.class, "com.byted.broadcast.lite");
        l.d(str, "containerId");
        l.d(iLiveHybridContainer2, "container");
        if (b().containsKey(str)) {
            return;
        }
        ((Map) ZeusTransformUtils.preCheckCast(b(), Map.class, "com.byted.broadcast.lite")).put(str, new WeakReference(iLiveHybridContainer2));
    }

    public final void a(String str) {
        l.d(str, "containerId");
        b().remove(str);
    }

    public final boolean b(String str) {
        ILiveHybridContainer iLiveHybridContainer;
        l.d(str, "containerId");
        WeakReference weakReference = (WeakReference) ZeusTransformUtils.preCheckCast(b().get(str), WeakReference.class, "com.byted.broadcast.lite");
        if (weakReference == null || (iLiveHybridContainer = (ILiveHybridContainer) ZeusTransformUtils.preCheckCast(weakReference.get(), ILiveHybridContainer.class, "com.byted.broadcast.lite")) == null) {
            return false;
        }
        iLiveHybridContainer.j();
        return true;
    }

    public final String a() {
        String uuid = UUID.randomUUID().toString();
        l.b(uuid, "UUID.randomUUID().toString()");
        return uuid;
    }
}
