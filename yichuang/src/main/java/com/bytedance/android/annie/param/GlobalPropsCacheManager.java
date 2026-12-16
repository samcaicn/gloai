package com.bytedance.android.annie.param;

import com.bytedance.android.annie.service.setting.a;
import com.bytedance.android.annie.service.setting.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: GlobalPropsCache.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004H\u0096\u0001J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0096\u0001J\t\u0010\u0007\u001a\u00020\bH\u0096\u0001J#\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\bH\u0096\u0001J\t\u0010\u000f\u001a\u00020\u0004H\u0096\u0001¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/annie/param/GlobalPropsCacheManager;", "Lcom/bytedance/android/annie/param/IGlobalPropsProvider;", "()V", "clear", "", "get", "Lcom/bytedance/android/annie/param/GlobalPropsParams;", "hasCache", "", "report", "duration", "", "url", "", "useCache", "tryPrepareCacheOnBackground", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.g.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class GlobalPropsCacheManager implements IGlobalPropsProvider {

    /* renamed from: a, reason: collision with root package name */
    public static final GlobalPropsCacheManager f1463a = new GlobalPropsCacheManager();

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ IGlobalPropsProvider f1464b;

    @Override // com.bytedance.android.annie.param.IGlobalPropsProvider
    public GlobalPropsParams a() {
        return this.f1464b.a();
    }

    @Override // com.bytedance.android.annie.param.IGlobalPropsProvider
    public void a(long j, String str, boolean z) {
        this.f1464b.a(j, str, z);
    }

    private GlobalPropsCacheManager() {
        IGlobalPropsProvider iGlobalPropsProvider;
        d<Boolean> dVar = a.P;
        l.b(dVar, "AnnieConfigSettingKeys.GLOBAL_PROPS_PARAM_OPT");
        Boolean a2 = dVar.a();
        l.b(a2, "AnnieConfigSettingKeys.G…BAL_PROPS_PARAM_OPT.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(a2, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            iGlobalPropsProvider = (IGlobalPropsProvider) ZeusTransformUtils.preCheckCast(GlobalPropsCache.f1461a, IGlobalPropsProvider.class, "com.byted.broadcast.lite");
        } else {
            iGlobalPropsProvider = (IGlobalPropsProvider) ZeusTransformUtils.preCheckCast(EmptyGlobalPropsProvider.f1460a, IGlobalPropsProvider.class, "com.byted.broadcast.lite");
        }
        this.f1464b = iGlobalPropsProvider;
    }
}
