package com.bytedance.android.annie.api.monitor;

import android.os.Bundle;
import android.view.View;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.resource.AnnieResType;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: CommonLifecycle.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0006H\u0016J\b\u0010\r\u001a\u00020\u0004H\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016J\b\u0010\u000f\u001a\u00020\u0004H\u0016J6\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\b2\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0016J\u0010\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0004H\u0016J\b\u0010\u001c\u001a\u00020\u0004H\u0016J\"\u0010\u001d\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\nH\u0016J\b\u0010!\u001a\u00020\u0004H\u0016J\b\u0010\"\u001a\u00020\u0004H\u0016J\u001e\u0010#\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00062\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\n0%H\u0016J\b\u0010&\u001a\u00020\u0004H\u0016J\b\u0010'\u001a\u00020\u0004H\u0016J\u0018\u0010(\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\nH\u0016J\b\u0010)\u001a\u00020\u0004H\u0016J\u0012\u0010*\u001a\u00020\u00042\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\b\u0010-\u001a\u00020\u0004H\u0016J\u0018\u0010.\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\nH\u0016J\b\u0010/\u001a\u00020\u0004H\u0016J&\u00100\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\n2\b\u00101\u001a\u0004\u0018\u00010\nH\u0016J\u001a\u00102\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u00103\u001a\u00020\u001aH\u0016J\u0012\u00104\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u00105\u001a\u00020\u0004H\u0016J\b\u00106\u001a\u00020\u0004H\u0016J\b\u00107\u001a\u00020\u0004H\u0016J\b\u00108\u001a\u00020\u0004H\u0016J \u00109\u001a\u00020\u00042\u0006\u0010:\u001a\u00020\n2\u0006\u0010;\u001a\u00020\n2\u0006\u0010<\u001a\u00020\u001aH\u0016J\u0010\u0010=\u001a\u00020\u00042\u0006\u00103\u001a\u00020\u001aH\u0016J\u0018\u0010=\u001a\u00020\u00042\u0006\u00103\u001a\u00020\u001a2\u0006\u0010>\u001a\u00020\nH\u0016J\b\u0010?\u001a\u00020\u0004H\u0016J\b\u0010@\u001a\u00020\u0004H\u0016¨\u0006A"}, d2 = {"Lcom/bytedance/android/annie/api/monitor/CommonLifecycle;", "Lcom/bytedance/android/annie/api/monitor/ICommonLifecycle;", "()V", "onAttachView", "", "view", "Landroid/view/View;", "hybridType", "Lcom/bytedance/android/annie/api/card/IHybridComponent$HybridType;", "pageType", "", "onBeforeCreateRenderData", "hybridView", "onBeforeGlobalPropsInitialize", "onBeforeInitialPropsInitialize", "onBeforeJsbRegister", "onBeforeLoadRequest", "url", "resType", "Lcom/bytedance/android/annie/api/resource/AnnieResType;", "type", "extraParam", "", "", "onBeforeLynxEnvInitialize", "coldInit", "", "onBeforeOpenContainer", "onCardLoadStart", "onContainerError", "errorCode", "", "errorMessage", "onContainerInitEnd", "onContainerInitStart", "onCreateRenderData", "stateKeys", "", "onEngineLoadEnd", "onEngineLoadStart", "onFallback", "onGlobalPropsInitialized", "onInit", "bundle", "Landroid/os/Bundle;", "onInitialPropsInitialized", "onInnerFallback", "onJsbRegistered", "onLoadFail", "reason", "onLoadStart", "isOffline", "onLoadSuccess", "onLynxEnvInitialized", "onPrepareComponentEnd", "onPrepareComponentStart", "onPrepareInitDataEnd", "onPrepareInitDataStart", "scheme", "fallbackUrl", "isFallback", "onPrepareTemplateEnd", "resFrom", "onPrepareTemplateStart", "onRelease", "annie-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.a.e.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CommonLifecycle implements ICommonLifecycle {
    @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a() {
    }

    @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a(int i, String str) {
        l.d(str, "errorMessage");
    }

    @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a(Bundle bundle) {
    }

    @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a(View view) {
        l.d(view, "hybridView");
    }

    @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a(View view, int i, String str) {
        l.d(str, "errorMessage");
    }

    @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a(View view, IHybridComponent.b bVar, String str) {
        l.d(view, "view");
        l.d(bVar, "hybridType");
    }

    @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a(View view, String str, String str2) {
    }

    @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a(View view, Set<String> set) {
        Set set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, "com.byted.broadcast.lite");
        l.d(view, "hybridView");
        l.d(set2, "stateKeys");
    }

    @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a(View view, boolean z) {
    }

    @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a(String str, AnnieResType annieResType, IHybridComponent.b bVar, Map<String, Object> map) {
        l.d(str, "url");
        l.d(annieResType, "resType");
        l.d(bVar, "type");
    }

    @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a(String str, String str2, boolean z) {
        l.d(str, "scheme");
        l.d(str2, "fallbackUrl");
    }

    @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a(boolean z) {
    }

    @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void a(boolean z, String str) {
        l.d(str, "resFrom");
    }

    @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void b() {
    }

    @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void b(View view) {
    }

    @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void b(boolean z) {
    }

    @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public boolean b(int i, String str) {
        l.d(str, "errorMessage");
        return false;
    }

    @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void c() {
    }

    @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void d() {
    }

    @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void e() {
    }

    @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void f() {
    }

    @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void g() {
    }

    @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void h() {
    }

    @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void i() {
    }

    @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void j() {
    }

    @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void k() {
    }

    @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void l() {
    }

    @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void m() {
    }

    @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void n() {
    }

    @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void o() {
    }

    @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void p() {
    }

    @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void q() {
    }

    @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
    public void r() {
    }
}
