package com.bytedance.android.live.browser.jsbridge.event;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;

/* compiled from: OpenEffectPanelEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/event/OpenEffectPanelEvent;", "", "highLightArray", "", "", "(Ljava/util/List;)V", "getHighLightArray", "()Ljava/util/List;", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.event.OpenEffectPanelEvent, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class OpenEffectPanelEvent {

    /* renamed from: a, reason: collision with root package name */
    private final List<String> f2635a;

    public OpenEffectPanelEvent(List<String> list) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(list2, "highLightArray");
        this.f2635a = list2;
    }

    public final List<String> a() {
        return this.f2635a;
    }
}
