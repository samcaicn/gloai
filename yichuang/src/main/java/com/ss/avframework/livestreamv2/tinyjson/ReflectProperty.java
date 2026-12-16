package com.ss.avframework.livestreamv2.tinyjson;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: definition.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/ss/avframework/livestreamv2/tinyjson/ReflectProperty;", "", "serialized", "Lcom/ss/avframework/livestreamv2/tinyjson/Serialized;", "reflectType", "Lcom/ss/avframework/livestreamv2/tinyjson/ReflectType;", "(Lcom/ss/avframework/livestreamv2/tinyjson/Serialized;Lcom/ss/avframework/livestreamv2/tinyjson/ReflectType;)V", "getReflectType", "()Lcom/ss/avframework/livestreamv2/tinyjson/ReflectType;", "getSerialized", "()Lcom/ss/avframework/livestreamv2/tinyjson/Serialized;", "velive_release"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.ss.avframework.livestreamv2.tinyjson.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class ReflectProperty {
    private final Serialized a;
    private final ReflectType b;

    public ReflectProperty(Serialized serialized, ReflectType reflectType) {
        Serialized serialized2 = (Serialized) ZeusTransformUtils.wrapperContextForParams(serialized, Serialized.class, "com.byted.broadcast.lite");
        l.e(reflectType, "reflectType");
        this.a = serialized2;
        this.b = reflectType;
    }

    /* renamed from: a, reason: from getter */
    public final Serialized getA() {
        return this.a;
    }

    /* renamed from: b, reason: from getter */
    public final ReflectType getB() {
        return this.b;
    }
}
