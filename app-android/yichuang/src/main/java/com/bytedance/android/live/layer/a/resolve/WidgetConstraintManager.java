package com.bytedance.android.live.layer.a.resolve;

import androidx.core.app.NotificationCompat;
import com.bytedance.android.live.layer.LayerContext;
import com.bytedance.android.live.layer.WidgetType;
import com.bytedance.android.live.layer.a.layout.LayoutManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: WidgetConstraintManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\nH\u0002J\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\nH\u0002J\u000e\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u001e\u0010\u0019\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u001bJ\u0006\u0010\u001c\u001a\u00020\u0012J\u001a\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\u0018\u0010!\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u00102\u0006\u0010#\u001a\u00020$H\u0016R \u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/bytedance/android/live/layer/core/resolve/WidgetConstraintManager;", "Lcom/bytedance/android/live/layer/LayerContext$EventObserver;", "Lcom/bytedance/android/live/layer/core/layout/LayoutManager$WidgetLayoutChangeObserver;", "layoutManager", "Lcom/bytedance/android/live/layer/core/layout/LayoutManager;", "(Lcom/bytedance/android/live/layer/core/layout/LayoutManager;)V", "eventConstraintMap", "", "Lcom/bytedance/android/live/layer/EventType;", "", "Lcom/bytedance/android/live/layer/initialization/WidgetConflictResolver;", "layerContext", "Lcom/bytedance/android/live/layer/LayerContext;", "getLayoutManager", "()Lcom/bytedance/android/live/layer/core/layout/LayoutManager;", "widgetConstraintMap", "Lcom/bytedance/android/live/layer/WidgetType;", "attachWidget", "", "descriptor", "Lcom/bytedance/android/live/layer/initialization/WidgetDescriptor;", "collectConstraintEvent", "resolver", "collectConstraintWidget", "detachWidget", "init", "widgetDescriptorList", "", "onDetached", "onEventChange", NotificationCompat.CATEGORY_EVENT, "any", "", "onLayoutChange", "source", "newConstraint", "Lcom/bytedance/android/live/layer/view/WidgetConstraint;", "liveutility_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.layer.a.c.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class WidgetConstraintManager {

    /* renamed from: a, reason: collision with root package name */
    private LayerContext f4359a;

    /* renamed from: b, reason: collision with root package name */
    private Map<WidgetType, List<Object>> f4360b;

    /* renamed from: c, reason: collision with root package name */
    private final LayoutManager f4361c;

    public final void a() {
        LayerContext layerContext = this.f4359a;
        if (layerContext != null) {
            layerContext.a();
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f4360b.keySet(), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            this.f4361c.a((WidgetType) ZeusTransformUtils.preCheckCast(it.next(), WidgetType.class, "com.byted.broadcast.lite"));
        }
    }
}
