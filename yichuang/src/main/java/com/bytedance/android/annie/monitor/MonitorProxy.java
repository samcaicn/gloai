package com.bytedance.android.annie.monitor;

import android.os.Bundle;
import android.view.View;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.annie.api.monitor.ICommonLifecycle;
import com.bytedance.android.annie.api.resource.AnnieResType;
import com.bytedance.android.annie.service.monitor.MonitorInjectHelper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: MonitorProxy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\"\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\nH\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016J\b\u0010\u0013\u001a\u00020\bH\u0016J6\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\f2\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aH\u0016J\u0010\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\bH\u0016J\b\u0010 \u001a\u00020\bH\u0016J\"\u0010!\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u000eH\u0016J\b\u0010%\u001a\u00020\bH\u0016J\b\u0010&\u001a\u00020\bH\u0016J\u001e\u0010'\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\n2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000e0)H\u0016J\b\u0010*\u001a\u00020\bH\u0016J\b\u0010+\u001a\u00020\bH\u0016J\u0018\u0010,\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u000eH\u0016J\b\u0010-\u001a\u00020\bH\u0016J\u0012\u0010.\u001a\u00020\b2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\b\u00101\u001a\u00020\bH\u0016J\u0018\u00102\u001a\u00020\b2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u000eH\u0016J\b\u00103\u001a\u00020\bH\u0016J&\u00104\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\b\u00105\u001a\u0004\u0018\u00010\u000eH\u0016J\u001a\u00106\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u00107\u001a\u00020\u001eH\u0016J\u0012\u00108\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u00109\u001a\u00020\bH\u0016J\b\u0010:\u001a\u00020\bH\u0016J\b\u0010;\u001a\u00020\bH\u0016J\b\u0010<\u001a\u00020\bH\u0016J \u0010=\u001a\u00020\b2\u0006\u0010>\u001a\u00020\u000e2\u0006\u0010?\u001a\u00020\u000e2\u0006\u0010@\u001a\u00020\u001eH\u0016J\u0010\u0010A\u001a\u00020\b2\u0006\u00107\u001a\u00020\u001eH\u0016J\u0018\u0010A\u001a\u00020\b2\u0006\u00107\u001a\u00020\u001e2\u0006\u0010B\u001a\u00020\u000eH\u0016J\b\u0010C\u001a\u00020\bH\u0016J\b\u0010D\u001a\u00020\bH\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/bytedance/android/annie/monitor/MonitorProxy;", "Lcom/bytedance/android/annie/api/monitor/CommonLifecycle;", "mBusinessListener", "Lcom/bytedance/android/annie/api/monitor/ICommonLifecycle;", "(Lcom/bytedance/android/annie/api/monitor/ICommonLifecycle;)V", "mDefaultListeners", "", "onAttachView", "", "view", "Landroid/view/View;", "hybridType", "Lcom/bytedance/android/annie/api/card/IHybridComponent$HybridType;", "pageType", "", "onBeforeCreateRenderData", "hybridView", "onBeforeGlobalPropsInitialize", "onBeforeInitialPropsInitialize", "onBeforeJsbRegister", "onBeforeLoadRequest", "url", "resType", "Lcom/bytedance/android/annie/api/resource/AnnieResType;", "type", "extraParam", "", "", "onBeforeLynxEnvInitialize", "coldInit", "", "onBeforeOpenContainer", "onCardLoadStart", "onContainerError", "errorCode", "", "errorMessage", "onContainerInitEnd", "onContainerInitStart", "onCreateRenderData", "stateKeys", "", "onEngineLoadEnd", "onEngineLoadStart", "onFallback", "onGlobalPropsInitialized", "onInit", "bundle", "Landroid/os/Bundle;", "onInitialPropsInitialized", "onInnerFallback", "onJsbRegistered", "onLoadFail", "reason", "onLoadStart", "isOffline", "onLoadSuccess", "onLynxEnvInitialized", "onPrepareComponentEnd", "onPrepareComponentStart", "onPrepareInitDataEnd", "onPrepareInitDataStart", "scheme", "fallbackUrl", "isFallback", "onPrepareTemplateEnd", "resFrom", "onPrepareTemplateStart", "onRelease", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.f.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class MonitorProxy extends CommonLifecycle {

    /* renamed from: a, reason: collision with root package name */
    private List<? extends CommonLifecycle> f1451a;

    /* renamed from: b, reason: collision with root package name */
    private final ICommonLifecycle f1452b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MonitorProxy() {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.monitor.MonitorProxy.<init>():void");
    }

    public MonitorProxy(ICommonLifecycle iCommonLifecycle) {
        this.f1452b = (ICommonLifecycle) ZeusTransformUtils.wrapperContextForParams(iCommonLifecycle, ICommonLifecycle.class, "com.byted.broadcast.lite");
        this.f1451a = MonitorInjectHelper.f1728a.a();
    }

    public /* synthetic */ MonitorProxy(ICommonLifecycle iCommonLifecycle, int i, g gVar) {
        this((i & 1) != 0 ? (ICommonLifecycle) ZeusTransformUtils.preCheckCast((Object) null, ICommonLifecycle.class, "com.byted.broadcast.lite") : (ICommonLifecycle) ZeusTransformUtils.wrapperContextForParams(iCommonLifecycle, ICommonLifecycle.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a(Bundle bundle) {
        ICommonLifecycle iCommonLifecycle = this.f1452b;
        if (iCommonLifecycle != null) {
            iCommonLifecycle.a(bundle);
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1451a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) ZeusTransformUtils.preCheckCast(it.next(), CommonLifecycle.class, "com.byted.broadcast.lite")).a(bundle);
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a() {
        ICommonLifecycle iCommonLifecycle = this.f1452b;
        if (iCommonLifecycle != null) {
            iCommonLifecycle.a();
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1451a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) ZeusTransformUtils.preCheckCast(it.next(), CommonLifecycle.class, "com.byted.broadcast.lite")).a();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void b() {
        ICommonLifecycle iCommonLifecycle = this.f1452b;
        if (iCommonLifecycle != null) {
            iCommonLifecycle.b();
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1451a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) ZeusTransformUtils.preCheckCast(it.next(), CommonLifecycle.class, "com.byted.broadcast.lite")).b();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void c() {
        ICommonLifecycle iCommonLifecycle = this.f1452b;
        if (iCommonLifecycle != null) {
            iCommonLifecycle.c();
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1451a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) ZeusTransformUtils.preCheckCast(it.next(), CommonLifecycle.class, "com.byted.broadcast.lite")).c();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a(View view) {
        l.d(view, "hybridView");
        ICommonLifecycle iCommonLifecycle = this.f1452b;
        if (iCommonLifecycle != null) {
            iCommonLifecycle.a(view);
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1451a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) ZeusTransformUtils.preCheckCast(it.next(), CommonLifecycle.class, "com.byted.broadcast.lite")).a(view);
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a(View view, Set<String> set) {
        Set<String> set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, "com.byted.broadcast.lite");
        l.d(view, "hybridView");
        l.d(set2, "stateKeys");
        ICommonLifecycle iCommonLifecycle = this.f1452b;
        if (iCommonLifecycle != null) {
            iCommonLifecycle.a(view, set2);
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1451a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) ZeusTransformUtils.preCheckCast(it.next(), CommonLifecycle.class, "com.byted.broadcast.lite")).a(view, set2);
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void e() {
        ICommonLifecycle iCommonLifecycle = this.f1452b;
        if (iCommonLifecycle != null) {
            iCommonLifecycle.e();
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1451a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) ZeusTransformUtils.preCheckCast(it.next(), CommonLifecycle.class, "com.byted.broadcast.lite")).e();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void f() {
        ICommonLifecycle iCommonLifecycle = this.f1452b;
        if (iCommonLifecycle != null) {
            iCommonLifecycle.f();
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1451a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) ZeusTransformUtils.preCheckCast(it.next(), CommonLifecycle.class, "com.byted.broadcast.lite")).f();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a(String str, String str2, boolean z) {
        l.d(str, "scheme");
        l.d(str2, "fallbackUrl");
        ICommonLifecycle iCommonLifecycle = this.f1452b;
        if (iCommonLifecycle != null) {
            iCommonLifecycle.a(str, str2, z);
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1451a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) ZeusTransformUtils.preCheckCast(it.next(), CommonLifecycle.class, "com.byted.broadcast.lite")).a(str, str2, z);
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void d() {
        ICommonLifecycle iCommonLifecycle = this.f1452b;
        if (iCommonLifecycle != null) {
            iCommonLifecycle.d();
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1451a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) ZeusTransformUtils.preCheckCast(it.next(), CommonLifecycle.class, "com.byted.broadcast.lite")).d();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a(boolean z) {
        ICommonLifecycle iCommonLifecycle = this.f1452b;
        if (iCommonLifecycle != null) {
            iCommonLifecycle.a(z);
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1451a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) ZeusTransformUtils.preCheckCast(it.next(), CommonLifecycle.class, "com.byted.broadcast.lite")).a(z);
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void g() {
        ICommonLifecycle iCommonLifecycle = this.f1452b;
        if (iCommonLifecycle != null) {
            iCommonLifecycle.g();
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1451a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) ZeusTransformUtils.preCheckCast(it.next(), CommonLifecycle.class, "com.byted.broadcast.lite")).g();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void h() {
        ICommonLifecycle iCommonLifecycle = this.f1452b;
        if (iCommonLifecycle != null) {
            iCommonLifecycle.h();
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1451a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) ZeusTransformUtils.preCheckCast(it.next(), CommonLifecycle.class, "com.byted.broadcast.lite")).h();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void i() {
        ICommonLifecycle iCommonLifecycle = this.f1452b;
        if (iCommonLifecycle != null) {
            iCommonLifecycle.i();
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1451a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) ZeusTransformUtils.preCheckCast(it.next(), CommonLifecycle.class, "com.byted.broadcast.lite")).i();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void j() {
        ICommonLifecycle iCommonLifecycle = this.f1452b;
        if (iCommonLifecycle != null) {
            iCommonLifecycle.j();
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1451a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) ZeusTransformUtils.preCheckCast(it.next(), CommonLifecycle.class, "com.byted.broadcast.lite")).j();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void k() {
        ICommonLifecycle iCommonLifecycle = this.f1452b;
        if (iCommonLifecycle != null) {
            iCommonLifecycle.k();
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1451a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) ZeusTransformUtils.preCheckCast(it.next(), CommonLifecycle.class, "com.byted.broadcast.lite")).k();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void l() {
        ICommonLifecycle iCommonLifecycle = this.f1452b;
        if (iCommonLifecycle != null) {
            iCommonLifecycle.l();
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1451a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) ZeusTransformUtils.preCheckCast(it.next(), CommonLifecycle.class, "com.byted.broadcast.lite")).l();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void m() {
        ICommonLifecycle iCommonLifecycle = this.f1452b;
        if (iCommonLifecycle != null) {
            iCommonLifecycle.m();
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1451a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) ZeusTransformUtils.preCheckCast(it.next(), CommonLifecycle.class, "com.byted.broadcast.lite")).m();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a(View view, IHybridComponent.b bVar, String str) {
        l.d(view, "view");
        l.d(bVar, "hybridType");
        ICommonLifecycle iCommonLifecycle = this.f1452b;
        if (iCommonLifecycle != null) {
            iCommonLifecycle.a(view, bVar, str);
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1451a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) ZeusTransformUtils.preCheckCast(it.next(), CommonLifecycle.class, "com.byted.broadcast.lite")).a(view, bVar, str);
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void q() {
        ICommonLifecycle iCommonLifecycle = this.f1452b;
        if (iCommonLifecycle != null) {
            iCommonLifecycle.q();
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1451a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) ZeusTransformUtils.preCheckCast(it.next(), CommonLifecycle.class, "com.byted.broadcast.lite")).q();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void b(boolean z) {
        ICommonLifecycle iCommonLifecycle = this.f1452b;
        if (iCommonLifecycle != null) {
            iCommonLifecycle.b(z);
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1451a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) ZeusTransformUtils.preCheckCast(it.next(), CommonLifecycle.class, "com.byted.broadcast.lite")).b(z);
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a(View view, int i, String str) {
        l.d(str, "errorMessage");
        ICommonLifecycle iCommonLifecycle = this.f1452b;
        if (iCommonLifecycle != null) {
            iCommonLifecycle.a(view, i, str);
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1451a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) ZeusTransformUtils.preCheckCast(it.next(), CommonLifecycle.class, "com.byted.broadcast.lite")).a(view, i, str);
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a(View view, boolean z) {
        ICommonLifecycle iCommonLifecycle = this.f1452b;
        if (iCommonLifecycle != null) {
            iCommonLifecycle.a(view, z);
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1451a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) ZeusTransformUtils.preCheckCast(it.next(), CommonLifecycle.class, "com.byted.broadcast.lite")).a(view, z);
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void b(View view) {
        ICommonLifecycle iCommonLifecycle = this.f1452b;
        if (iCommonLifecycle != null) {
            iCommonLifecycle.b(view);
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1451a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) ZeusTransformUtils.preCheckCast(it.next(), CommonLifecycle.class, "com.byted.broadcast.lite")).b(view);
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a(int i, String str) {
        l.d(str, "errorMessage");
        ICommonLifecycle iCommonLifecycle = this.f1452b;
        if (iCommonLifecycle != null) {
            iCommonLifecycle.a(i, str);
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1451a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) ZeusTransformUtils.preCheckCast(it.next(), CommonLifecycle.class, "com.byted.broadcast.lite")).a(i, str);
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public boolean b(int i, String str) {
        l.d(str, "errorMessage");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1451a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) ZeusTransformUtils.preCheckCast(it.next(), CommonLifecycle.class, "com.byted.broadcast.lite")).b(i, str);
        }
        ICommonLifecycle iCommonLifecycle = this.f1452b;
        return iCommonLifecycle != null ? iCommonLifecycle.b(i, str) : super.b(i, str);
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void r() {
        ICommonLifecycle iCommonLifecycle = this.f1452b;
        if (iCommonLifecycle != null) {
            iCommonLifecycle.r();
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1451a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) ZeusTransformUtils.preCheckCast(it.next(), CommonLifecycle.class, "com.byted.broadcast.lite")).r();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a(View view, String str, String str2) {
        ICommonLifecycle iCommonLifecycle = this.f1452b;
        if (iCommonLifecycle != null) {
            iCommonLifecycle.a(view, str, str2);
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1451a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) ZeusTransformUtils.preCheckCast(it.next(), CommonLifecycle.class, "com.byted.broadcast.lite")).a(view, str, str2);
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a(String str, AnnieResType annieResType, IHybridComponent.b bVar, Map<String, Object> map) {
        Map<String, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(str, "url");
        l.d(annieResType, "resType");
        l.d(bVar, "type");
        ICommonLifecycle iCommonLifecycle = this.f1452b;
        if (iCommonLifecycle != null) {
            iCommonLifecycle.a(str, annieResType, bVar, map2);
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1451a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) ZeusTransformUtils.preCheckCast(it.next(), CommonLifecycle.class, "com.byted.broadcast.lite")).a(str, annieResType, bVar, map2);
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a(boolean z, String str) {
        l.d(str, "resFrom");
        ICommonLifecycle iCommonLifecycle = this.f1452b;
        if (iCommonLifecycle != null) {
            iCommonLifecycle.a(z, str);
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1451a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) ZeusTransformUtils.preCheckCast(it.next(), CommonLifecycle.class, "com.byted.broadcast.lite")).a(z, str);
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void n() {
        ICommonLifecycle iCommonLifecycle = this.f1452b;
        if (iCommonLifecycle != null) {
            iCommonLifecycle.n();
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1451a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) ZeusTransformUtils.preCheckCast(it.next(), CommonLifecycle.class, "com.byted.broadcast.lite")).n();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void o() {
        ICommonLifecycle iCommonLifecycle = this.f1452b;
        if (iCommonLifecycle != null) {
            iCommonLifecycle.o();
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1451a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) ZeusTransformUtils.preCheckCast(it.next(), CommonLifecycle.class, "com.byted.broadcast.lite")).o();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void p() {
        ICommonLifecycle iCommonLifecycle = this.f1452b;
        if (iCommonLifecycle != null) {
            iCommonLifecycle.p();
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1451a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) ZeusTransformUtils.preCheckCast(it.next(), CommonLifecycle.class, "com.byted.broadcast.lite")).p();
        }
    }
}
