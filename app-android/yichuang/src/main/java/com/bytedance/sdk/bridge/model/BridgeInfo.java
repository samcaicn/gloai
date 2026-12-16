package com.bytedance.sdk.bridge.model;

import androidx.lifecycle.Lifecycle;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.bridge.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: BridgeInfo.kt */
@Metadata(bv = {1, 0, 2}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\f\"\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/bytedance/sdk/bridge/model/BridgeInfo;", "", "subscriber", "birdgeMethodinfo", "Lcom/bytedance/sdk/bridge/BridgeMethodInfo;", "isActive", "", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "(Ljava/lang/Object;Lcom/bytedance/sdk/bridge/BridgeMethodInfo;ZLandroid/arch/lifecycle/Lifecycle;)V", "getBirdgeMethodinfo", "()Lcom/bytedance/sdk/bridge/BridgeMethodInfo;", "()Z", "setActive", "(Z)V", "getLifecycle", "()Landroid/arch/lifecycle/Lifecycle;", "getSubscriber", "()Ljava/lang/Object;", "bridge_release"}, k = 1, mv = {1, 1, 10})
/* renamed from: com.bytedance.sdk.bridge.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class BridgeInfo {
    private final Object a;
    private final f b;
    private boolean c;
    private final Lifecycle d;

    public BridgeInfo(Object obj, f fVar, boolean z, Lifecycle lifecycle) {
        l.d(obj, "subscriber");
        l.d(fVar, "birdgeMethodinfo");
        this.a = obj;
        this.b = fVar;
        this.c = z;
        this.d = lifecycle;
    }

    public /* synthetic */ BridgeInfo(Object obj, f fVar, boolean z, Lifecycle lifecycle, int i, g gVar) {
        this(obj, fVar, (i & 4) != 0 ? true : z, (i & 8) != 0 ? (Lifecycle) ZeusTransformUtils.preCheckCast((Object) null, Lifecycle.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : lifecycle);
    }

    /* renamed from: a, reason: from getter */
    public final Object getA() {
        return this.a;
    }

    public final void a(boolean z) {
        this.c = z;
    }

    /* renamed from: b, reason: from getter */
    public final f getB() {
        return this.b;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getC() {
        return this.c;
    }

    /* renamed from: d, reason: from getter */
    public final Lifecycle getD() {
        return this.d;
    }
}
