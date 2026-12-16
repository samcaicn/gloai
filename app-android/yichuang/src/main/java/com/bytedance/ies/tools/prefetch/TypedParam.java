package com.bytedance.ies.tools.prefetch;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: RequestConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\rB\u000f\b\u0002\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0002\u0010\u0004J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016R\u0016\u0010\u0003\u001a\u00028\u0000X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0005\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/bytedance/ies/tools/prefetch/TypedParam;", "T", "", "value", "(Ljava/lang/Object;)V", "getValue$prefetch_release", "()Ljava/lang/Object;", "Ljava/lang/Object;", "equals", "", "other", "hashCode", "", "WithSpecifiedType", "Lcom/bytedance/ies/tools/prefetch/StaticParam;", "Lcom/bytedance/ies/tools/prefetch/ParameterizedParam;", "Lcom/bytedance/ies/tools/prefetch/VariableParam;", "Lcom/bytedance/ies/tools/prefetch/PathParam;", "Lcom/bytedance/ies/tools/prefetch/NestedParam;", "prefetch_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.ies.c.a.ai, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class TypedParam<T> {
    private final T a;

    /* compiled from: RequestConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/bytedance/ies/tools/prefetch/TypedParam$WithSpecifiedType;", "", "dataType", "", "getDataType", "()Ljava/lang/String;", "prefetch_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ies.c.a.ai$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        String a();
    }

    private TypedParam(T t) {
        this.a = t;
    }

    public /* synthetic */ TypedParam(Object obj, g gVar) {
        this(obj);
    }

    public final T b() {
        return this.a;
    }

    public boolean equals(Object other) {
        if (((TypedParam) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(other, TypedParam.class) ? null : other, TypedParam.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || (!l.a(((TypedParam) ZeusTransformUtils.preCheckCast(other, TypedParam.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getClass(), getClass()))) {
            return false;
        }
        return l.a(this.a, ((TypedParam) ZeusTransformUtils.preCheckCast(other, TypedParam.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a);
    }

    public int hashCode() {
        T t = this.a;
        if (t != null) {
            return t.hashCode();
        }
        return 0;
    }
}
