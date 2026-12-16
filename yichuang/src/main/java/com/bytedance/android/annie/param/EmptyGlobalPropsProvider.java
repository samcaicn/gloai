package com.bytedance.android.annie.param;

import com.bytedance.android.annie.param.IGlobalPropsProvider;
import kotlin.Metadata;

/* compiled from: GlobalPropsCache.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/annie/param/EmptyGlobalPropsProvider;", "Lcom/bytedance/android/annie/param/IGlobalPropsProvider;", "()V", "get", "Lcom/bytedance/android/annie/param/GlobalPropsParams;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.g.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class EmptyGlobalPropsProvider implements IGlobalPropsProvider {

    /* renamed from: a, reason: collision with root package name */
    public static final EmptyGlobalPropsProvider f1460a = new EmptyGlobalPropsProvider();

    private EmptyGlobalPropsProvider() {
    }

    @Override // com.bytedance.android.annie.param.IGlobalPropsProvider
    public void a(long j, String str, boolean z) {
        IGlobalPropsProvider.a.a(this, j, str, z);
    }

    @Override // com.bytedance.android.annie.param.IGlobalPropsProvider
    public GlobalPropsParams a() {
        return new GlobalPropsParams(null, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0.0f, 0.0f, 0.0f, 0, 0, 0.0f, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, 0.0f, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, null, null, null, null, false, -1, -1, 127, null);
    }
}
