package com.bytedance.android.livesdkapi.roomplayer;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveMetricsBuilder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/LiveMetricsBuilder;", "", "()V", "enterFromMerge", "Lcom/bytedance/android/livesdkapi/roomplayer/EnterFromMerge;", "enterMethod", "Lcom/bytedance/android/livesdkapi/roomplayer/EnterMethod;", "build", "Lcom/bytedance/android/livesdkapi/roomplayer/LiveMetricsParams;", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveMetricsBuilder {
    private EnterFromMerge enterFromMerge = EnterFromMerge.HOMEPAGE_HOT;
    private EnterMethod enterMethod = EnterMethod.LIVE_CELL;

    public final LiveMetricsBuilder enterFromMerge(EnterFromMerge enterFromMerge) {
        l.d(enterFromMerge, "enterFromMerge");
        ((LiveMetricsBuilder) ZeusTransformUtils.preCheckCast(this, LiveMetricsBuilder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).enterFromMerge = enterFromMerge;
        return (LiveMetricsBuilder) ZeusTransformUtils.preCheckCast(this, LiveMetricsBuilder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final LiveMetricsBuilder enterMethod(EnterMethod enterMethod) {
        l.d(enterMethod, "enterMethod");
        ((LiveMetricsBuilder) ZeusTransformUtils.preCheckCast(this, LiveMetricsBuilder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).enterMethod = enterMethod;
        return (LiveMetricsBuilder) ZeusTransformUtils.preCheckCast(this, LiveMetricsBuilder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final LiveMetricsParams build() {
        return new LiveMetricsParams(this.enterFromMerge, this.enterMethod);
    }
}
