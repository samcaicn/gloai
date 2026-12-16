package com.bytedance.android.annie.bridge;

import com.bytedance.ies.web.jsbridge2.y;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;

/* compiled from: CachedMethodsManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0005J\u000e\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0005J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020\u0005R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/annie/bridge/CachedMethodsManager;", "", "()V", "owners", "", "Lcom/bytedance/ies/web/jsbridge2/JsBridge2;", "pools", "Lcom/bytedance/android/annie/bridge/Methods;", "cache", "", "clearCache", "hasCache", "", "isCached", "owner", "release", "request", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CachedMethodsManager {

    /* renamed from: b, reason: collision with root package name */
    private static Methods f993b;

    /* renamed from: a, reason: collision with root package name */
    public static final CachedMethodsManager f992a = new CachedMethodsManager();

    /* renamed from: c, reason: collision with root package name */
    private static final Set<y> f994c = (Set) ZeusTransformUtils.preCheckCast(new LinkedHashSet(), Set.class, "com.byted.broadcast.lite");

    private CachedMethodsManager() {
    }

    public final void a(y yVar) {
        kotlin.jvm.internal.l.d(yVar, "owner");
        f994c.remove(yVar);
    }

    public final Methods b(y yVar) {
        kotlin.jvm.internal.l.d(yVar, "owner");
        if (f993b == null) {
            return null;
        }
        f994c.add(yVar);
        return f993b;
    }
}
