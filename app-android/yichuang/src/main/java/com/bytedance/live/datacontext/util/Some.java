package com.bytedance.live.datacontext.util;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: Optional.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0002\u0010\u0005J\u000e\u0010\f\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\nJ\u001e\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0004\u001a\u00028\u0000HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\bR\u0013\u0010\u0004\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/bytedance/live/datacontext/util/Some;", "T", "", "Lcom/bytedance/live/datacontext/util/Optional;", "value", "(Ljava/lang/Object;)V", "isPresent", "", "()Z", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "copy", "(Ljava/lang/Object;)Lcom/bytedance/live/datacontext/util/Some;", "equals", "other", "hashCode", "", "toString", "", "datacontext_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.c.a.a.d, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* data */ class Some<T> extends Optional<T> {
    private final boolean a;

    /* renamed from: b, reason: from toString */
    private final T value;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (ZeusTransformUtils.instanceOf(other, Some.class)) {
            return l.a(this.value, ((Some) ZeusTransformUtils.preCheckCast(other, Some.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).value);
        }
        return false;
    }

    public int hashCode() {
        T t = this.value;
        if (t != null) {
            return t.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "Some(value=" + this.value + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Some(T t) {
        super(null);
        l.d(t, "value");
        this.value = t;
        this.a = true;
    }

    public final T a() {
        return this.value;
    }
}
