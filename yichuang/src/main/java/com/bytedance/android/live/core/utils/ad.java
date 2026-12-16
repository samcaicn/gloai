package com.bytedance.android.live.core.utils;

import kotlin.Metadata;

/* compiled from: KotlinUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u001aP\u0010\t\u001a\u0004\u0018\u0001H\n\"\u0004\b\u0000\u0010\u000b\"\u0004\b\u0001\u0010\f\"\u0004\b\u0002\u0010\n2\b\u0010\r\u001a\u0004\u0018\u0001H\u000b2\b\u0010\u000e\u001a\u0004\u0018\u0001H\f2\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u0002H\u000b\u0012\u0004\u0012\u0002H\f\u0012\u0004\u0012\u0002H\n0\u0010H\u0086\b¢\u0006\u0002\u0010\u0011\u001af\u0010\t\u001a\u0004\u0018\u0001H\n\"\u0004\b\u0000\u0010\u000b\"\u0004\b\u0001\u0010\f\"\u0004\b\u0002\u0010\u0012\"\u0004\b\u0003\u0010\n2\b\u0010\r\u001a\u0004\u0018\u0001H\u000b2\b\u0010\u000e\u001a\u0004\u0018\u0001H\f2\b\u0010\u0013\u001a\u0004\u0018\u0001H\u00122\u001e\u0010\u000f\u001a\u001a\u0012\u0004\u0012\u0002H\u000b\u0012\u0004\u0012\u0002H\f\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\n0\u0014H\u0086\b¢\u0006\u0002\u0010\u0015\u001a!\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0002\"\b\b\u0000\u0010\u0001*\u00020\b*\u0004\u0018\u0001H\u0001¢\u0006\u0002\u0010\u0017\u001a\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u001a0\u0019\"\u0004\b\u0000\u0010\u001a*\b\u0012\u0004\u0012\u0002H\u001a0\u001b\u001a\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u001a0\u001d\"\u0004\b\u0000\u0010\u001a*\b\u0012\u0004\u0012\u0002H\u001a0\u001b\"#\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u001e"}, d2 = {"value", "T", "Lcom/bytedance/android/live/core/utils/functional/Optional;", "getValue", "(Lcom/bytedance/android/live/core/utils/functional/Optional;)Ljava/lang/Object;", "hexHashCode", "", "obj", "", "lets", "R", "T1", "T2", "x1", "x2", "block", "Lkotlin/Function2;", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "T3", "x3", "Lkotlin/Function3;", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Ljava/lang/Object;", "asOptional", "(Ljava/lang/Object;)Lcom/bytedance/android/live/core/utils/functional/Optional;", "valueIterable", "", "E", "Landroid/util/SparseArray;", "valueSequence", "Lkotlin/sequences/Sequence;", "livecore_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ad {
    public static final <T> T a(com.bytedance.android.live.core.utils.a.d<T> dVar) {
        kotlin.jvm.internal.l.d(dVar, "$this$value");
        return dVar.c(null);
    }

    public static final String a(Object obj) {
        String hexString = Integer.toHexString(obj != null ? obj.hashCode() : 0);
        kotlin.jvm.internal.l.b(hexString, "Integer.toHexString(obj?.hashCode() ?: 0)");
        return hexString;
    }
}
