package com.bytedance.android.live.layer;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: WidgetType.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/layer/WidgetType;", "", "widgetDescriptorClass", "", "(Ljava/lang/String;)V", "equals", "", "other", "hashCode", "", "toString", "liveutility_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.layer.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class WidgetType {

    /* renamed from: a, reason: collision with root package name */
    private final String f4362a;

    public boolean equals(Object other) {
        return ZeusTransformUtils.instanceOf(other, WidgetType.class) && l.a(((WidgetType) ZeusTransformUtils.preCheckCast(other, WidgetType.class, "com.byted.broadcast.lite")).f4362a, this.f4362a);
    }

    public int hashCode() {
        return this.f4362a.hashCode();
    }

    /* renamed from: toString, reason: from getter */
    public String getF4362a() {
        return this.f4362a;
    }
}
