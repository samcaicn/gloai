package com.bytedance.android.annie.api.bridge;

import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.ies.web.jsbridge2.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: FragmentStateFulProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\u0010\b\u0000\u0010\u0001*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00022\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\"\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H&J\u0010\u0010\u0013\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002H\u0016J\u0010\u0010\u0014\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002H&R\u001e\u0010\u0006\u001a\u0004\u0018\u00018\u0000X\u0084\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/annie/api/bridge/FragmentStateFulProvider;", "T", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "Lcom/bytedance/android/annie/api/container/HybridFragment$ILifeCycleListener;", "()V", "mRealMethod", "getMRealMethod", "()Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "setMRealMethod", "(Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;)V", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "onActivityResult", "", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "provideMethod", "provideRealMethod", "annie-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.a.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class FragmentStateFulProvider<T extends e<?, ?>> implements HybridFragment.b, e.b {

    /* renamed from: a, reason: collision with root package name */
    private T f944a;

    public abstract e<?, ?> b();

    public final T a() {
        return this.f944a;
    }

    public e<?, ?> provideMethod() {
        e<?, ?> b2 = b();
        this.f944a = !ZeusTransformUtils.instanceOf(b2, e.class) ? null : (T) b2;
        return b2;
    }
}
