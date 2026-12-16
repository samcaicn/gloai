package com.bytedance.android.monitorV2.event;

import com.bytedance.android.monitorV2.a.b;
import com.bytedance.android.monitorV2.entity.ContainerInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: CommonEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/monitorV2/event/CommonEvent;", "Lcom/bytedance/android/monitorV2/event/HybridEvent;", "eventType", "", "(Ljava/lang/String;)V", "containerInfo", "Lcom/bytedance/android/monitorV2/entity/ContainerInfo;", "getContainerInfo", "()Lcom/bytedance/android/monitorV2/entity/ContainerInfo;", "setContainerInfo", "(Lcom/bytedance/android/monitorV2/entity/ContainerInfo;)V", "jsInfo", "Lorg/json/JSONObject;", "getJsInfo", "()Lorg/json/JSONObject;", "setJsInfo", "(Lorg/json/JSONObject;)V", "nativeInfo", "Lcom/bytedance/android/monitorV2/base/BaseNativeInfo;", "getNativeInfo", "()Lcom/bytedance/android/monitorV2/base/BaseNativeInfo;", "setNativeInfo", "(Lcom/bytedance/android/monitorV2/base/BaseNativeInfo;)V", "com.bytedance.android.hybrid.monitor.base"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitorV2.f.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class CommonEvent extends HybridEvent {
    private b a;
    private ContainerInfo b;
    private JSONObject c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonEvent(String str) {
        super(str);
        l.d(str, "eventType");
    }

    /* renamed from: a, reason: from getter */
    public final b getA() {
        return this.a;
    }

    public final void a(b bVar) {
        this.a = bVar;
    }

    public final void a(ContainerInfo containerInfo) {
        this.b = containerInfo;
    }

    /* renamed from: b, reason: from getter */
    public final ContainerInfo getB() {
        return this.b;
    }

    public final void a(JSONObject jSONObject) {
        this.c = jSONObject;
    }

    /* renamed from: c, reason: from getter */
    public final JSONObject getC() {
        return this.c;
    }
}
