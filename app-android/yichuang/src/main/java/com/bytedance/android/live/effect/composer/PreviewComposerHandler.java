package com.bytedance.android.live.effect.composer;

import com.bytedance.android.live.effect.api.b;
import com.bytedance.android.live.effect.base.a.a;
import com.bytedance.android.live.effect.view.IEffectPreviewListener;
import com.bytedance.android.livesdk.ao.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: PreviewComposerHandler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001f\u0010\u0005\u001a\u00020\u00062\u0010\u0010\u0007\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\bH\u0016¢\u0006\u0002\u0010\nJ1\u0010\u000b\u001a\u00020\u00062\u0010\u0010\u0007\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\b2\u0010\u0010\f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\bH\u0016¢\u0006\u0002\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u00062\u0010\u0010\u0007\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\bH\u0016¢\u0006\u0002\u0010\nJ\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0016J\u001b\u0010\u0012\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0002\u0010\nJ)\u0010\u0013\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0002\u0010\rJ \u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0006H\u0016J\b\u0010\u001d\u001a\u00020\u0006H\u0016J\u0018\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/bytedance/android/live/effect/composer/PreviewComposerHandler;", "Lcom/bytedance/android/live/effect/api/ComposerHandler;", "startLiveParamsListener", "Lcom/bytedance/android/live/effect/view/IEffectPreviewListener;", "(Lcom/bytedance/android/live/effect/view/IEffectPreviewListener;)V", "composerAddNodes", "", "nodePaths", "", "", "([Ljava/lang/String;)I", "composerAddNodesWithExtra", "extra", "([Ljava/lang/String;[Ljava/lang/String;)I", "composerRemoveNodes", "composerSetMode", "mode", "orderType", "composerSetNodes", "composerSetNodesWithExtra", "composerUpdateNode", "path", "nodeTag", "nodeValue", "", "enableMockFace", "enable", "", "hide", "resetFilter", "show", "showWithoutFace", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.d.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PreviewComposerHandler implements b {

    /* renamed from: a, reason: collision with root package name */
    private final IEffectPreviewListener f3965a;

    @Override // com.bytedance.android.live.effect.api.b
    public int a(boolean z) {
        return -1;
    }

    public PreviewComposerHandler(IEffectPreviewListener iEffectPreviewListener) {
        IEffectPreviewListener iEffectPreviewListener2 = (IEffectPreviewListener) ZeusTransformUtils.wrapperContextForParams(iEffectPreviewListener, IEffectPreviewListener.class, "com.byted.broadcast.lite");
        l.d(iEffectPreviewListener2, "startLiveParamsListener");
        this.f3965a = iEffectPreviewListener2;
    }

    @Override // com.bytedance.android.live.effect.api.b
    public int c(String[] strArr) {
        Integer a2 = this.f3965a.a(strArr);
        if (a2 != null) {
            return a2.intValue();
        }
        return 0;
    }

    @Override // com.bytedance.android.live.effect.api.b
    public int b(String[] strArr) {
        Integer b2 = this.f3965a.b(strArr);
        if (b2 != null) {
            return b2.intValue();
        }
        return 0;
    }

    @Override // com.bytedance.android.live.effect.api.b
    public int a() {
        if (this.f3965a.a()) {
            IEffectPreviewListener iEffectPreviewListener = this.f3965a;
            c<Integer> cVar = a.f3844a;
            l.b(cVar, "LivePluginProperties.LIVE_FILTER_ID");
            Object value = cVar.getValue();
            l.b(value, "LivePluginProperties.LIVE_FILTER_ID.value");
            iEffectPreviewListener.a(((Number) ZeusTransformUtils.preCheckCast(value, Number.class, "com.byted.broadcast.lite")).intValue());
        }
        return 1;
    }

    @Override // com.bytedance.android.live.effect.api.b
    public int a(String[] strArr) {
        l.d(strArr, "nodePaths");
        Integer c2 = this.f3965a.c(strArr);
        if (c2 != null) {
            return c2.intValue();
        }
        return 0;
    }

    @Override // com.bytedance.android.live.effect.api.b
    public int a(int i, int i2) {
        Integer a2 = this.f3965a.a(i, i2);
        if (a2 != null) {
            return a2.intValue();
        }
        return 0;
    }

    @Override // com.bytedance.android.live.effect.api.b
    public int b() {
        Integer a2 = this.f3965a.a("");
        if (a2 != null) {
            return a2.intValue();
        }
        return 0;
    }
}
