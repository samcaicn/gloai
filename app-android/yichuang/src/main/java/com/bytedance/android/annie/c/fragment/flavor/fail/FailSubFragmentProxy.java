package com.bytedance.android.annie.c.fragment.flavor.fail;

import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.annie.c.fragment.flavor.AbsSubFragmentProxy;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;

/* compiled from: FailSubFragmentProxy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b&\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0014\u001a\u00020\bH\u0016J\b\u0010\u0015\u001a\u00020\bH&J\u0014\u0010\u0016\u001a\u00020\u000f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ\b\u0010\u0018\u001a\u00020\u000fH\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/annie/container/fragment/flavor/fail/FailSubFragmentProxy;", "Lcom/bytedance/android/annie/container/fragment/flavor/AbsSubFragmentProxy;", "context", "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "(Landroid/content/Context;Landroid/view/ViewGroup;)V", "mFailView", "Landroid/view/View;", "getMFailView", "()Landroid/view/View;", "setMFailView", "(Landroid/view/View;)V", "mRetryHandler", "Lkotlin/Function0;", "", "getMRetryHandler", "()Lkotlin/jvm/functions/Function0;", "setMRetryHandler", "(Lkotlin/jvm/functions/Function0;)V", "createAndInsertView", "createView", "setRetryHandler", "handler", "showView", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.c.b.a.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class FailSubFragmentProxy extends AbsSubFragmentProxy {

    /* renamed from: a, reason: collision with root package name */
    private View f1280a;

    /* renamed from: b, reason: collision with root package name */
    private Function0<ab> f1281b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FailSubFragmentProxy(android.content.Context r3, android.view.ViewGroup r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.c.fragment.flavor.fail.FailSubFragmentProxy.<init>(android.content.Context, android.view.ViewGroup):void");
    }

    public final Function0<ab> f() {
        return this.f1281b;
    }

    public final void a(Function0<ab> function0) {
        Function0<ab> function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        l.d(function02, "handler");
        this.f1281b = function02;
    }

    @Override // com.bytedance.android.annie.c.fragment.flavor.AbsSubFragmentProxy
    public View a() {
        View findViewById;
        View a2 = super.a();
        this.f1280a = a2;
        if (a2 != null && (findViewById = a2.findViewById(ZeusTransformUtils.mapRes(R.id.web_retry, "id", "web_retry"))) != null) {
            findViewById.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new a(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FailSubFragmentProxy.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/annie/container/fragment/flavor/fail/FailSubFragmentProxy$createAndInsertView$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.b.a.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Function0<ab> f = FailSubFragmentProxy.this.f();
            if (f != null) {
            }
        }
    }

    @Override // com.bytedance.android.annie.c.fragment.flavor.AbsSubFragmentProxy
    public void d() {
        if (this.f1280a == null) {
            a();
        }
        super.d();
    }
}
