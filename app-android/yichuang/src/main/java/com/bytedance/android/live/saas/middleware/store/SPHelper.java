package com.bytedance.android.live.saas.middleware.store;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.e.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;

/* compiled from: SPHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u0000 $2\u00020\u0001:\u0001$B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\u0001H\u0016J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0014\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u0003\u0018\u00010\u0012H\u0016J\u001a\u0010\u0013\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00020\rH\u0016J\u001a\u0010\u0015\u001a\u00020\u00162\b\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00020\u0016H\u0016J\u001a\u0010\u0017\u001a\u00020\u00182\b\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00020\u0018H\u0016J\u001a\u0010\u0019\u001a\u00020\u001a2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00020\u001aH\u0016J\u001a\u0010\u001b\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00020\u0003H\u0016J(\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u001d2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001eH\u0016J\u001c\u0010\u001f\u001a\u00020\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u001c\u0010\"\u001a\u00020\u00102\b\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u0012\u0010#\u001a\u00020\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0016R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006%"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/store/SPHelper;", "Lcom/bytedance/android/live/saas/middleware/store/IMiddlewareSharedPref;", "tableName", "", "(Ljava/lang/String;)V", "mSp", "Lcom/bytedance/ies/utility/SharedPrefHelper;", "getMSp", "()Lcom/bytedance/ies/utility/SharedPrefHelper;", "mSp$delegate", "Lkotlin/Lazy;", "clear", "contains", "", "key", "end", "", "getAll", "", "getBoolean", "defaultValue", "getFloat", "", "getInt", "", "getLong", "", "getString", "getStringSet", "", "", "put", "any", "", "putEnd", "remove", "Companion", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class SPHelper implements IMiddlewareSharedPref {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final g defaultSpHelper$delegate = h.a((Function0) ZeusTransformUtils.preCheckCast(SPHelper$Companion$defaultSpHelper$2.INSTANCE, Function0.class, "com.byted.broadcast.lite"));
    private final g mSp$delegate;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SPHelper() {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.saas.middleware.store.SPHelper.<init>():void");
    }

    private final a getMSp() {
        return (a) ZeusTransformUtils.preCheckCast(this.mSp$delegate.a(), a.class, "com.byted.broadcast.lite");
    }

    public SPHelper(String str) {
        l.d(str, "tableName");
        this.mSp$delegate = h.a((Function0) ZeusTransformUtils.preCheckCast(new SPHelper$mSp$2(str), Function0.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ SPHelper(String str, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? "" : str);
    }

    /* compiled from: SPHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/store/SPHelper$Companion;", "", "()V", "defaultSpHelper", "Lcom/bytedance/android/live/saas/middleware/store/SPHelper;", "getDefaultSpHelper", "()Lcom/bytedance/android/live/saas/middleware/store/SPHelper;", "defaultSpHelper$delegate", "Lkotlin/Lazy;", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Companion {
        public final SPHelper getDefaultSpHelper() {
            g gVar = SPHelper.defaultSpHelper$delegate;
            Companion companion = SPHelper.INSTANCE;
            return (SPHelper) ZeusTransformUtils.preCheckCast(gVar.a(), SPHelper.class, "com.byted.broadcast.lite");
        }

        private Companion() {
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IMiddlewareSharedPref
    public IMiddlewareSharedPref put(String key, Object any) {
        if (key != null && any != null) {
            getMSp().a(key, any);
        }
        return (IMiddlewareSharedPref) ZeusTransformUtils.preCheckCast(this, IMiddlewareSharedPref.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IMiddlewareSharedPref
    public void putEnd(String key, Object any) {
        if (key == null || any == null) {
            return;
        }
        getMSp().b(key, any);
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IMiddlewareSharedPref
    public IMiddlewareSharedPref remove(String key) {
        if (key != null) {
            getMSp().a(key);
        }
        return (IMiddlewareSharedPref) ZeusTransformUtils.preCheckCast(this, IMiddlewareSharedPref.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IMiddlewareSharedPref
    public IMiddlewareSharedPref clear() {
        getMSp().a();
        return (IMiddlewareSharedPref) ZeusTransformUtils.preCheckCast(this, IMiddlewareSharedPref.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IMiddlewareSharedPref
    public boolean contains(String key) {
        if (key != null) {
            return getMSp().b(key);
        }
        return false;
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IMiddlewareSharedPref
    public void end() {
        getMSp().c();
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IMiddlewareSharedPref
    public String getString(String key, String defaultValue) {
        l.d(defaultValue, "defaultValue");
        String a = getMSp().a(key, defaultValue);
        l.b(a, "mSp.getString(key, defaultValue)");
        return a;
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IMiddlewareSharedPref
    public int getInt(String key, int defaultValue) {
        return getMSp().a(key, defaultValue);
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IMiddlewareSharedPref
    public boolean getBoolean(String key, boolean defaultValue) {
        return getMSp().a(key, defaultValue);
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IMiddlewareSharedPref
    public float getFloat(String key, float defaultValue) {
        return getMSp().a(key, defaultValue);
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IMiddlewareSharedPref
    public long getLong(String key, long defaultValue) {
        return getMSp().a(key, defaultValue);
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IMiddlewareSharedPref
    public Set<String> getStringSet(String key, Set<String> defaultValue) {
        Set<String> a = getMSp().a(key, (Set) ZeusTransformUtils.wrapperContextForParams(defaultValue, Set.class, "com.byted.broadcast.lite"));
        return a != null ? a : (Set) ZeusTransformUtils.preCheckCast(new LinkedHashSet(), Set.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IMiddlewareSharedPref
    public Map<String, ?> getAll() {
        return getMSp().d();
    }
}
