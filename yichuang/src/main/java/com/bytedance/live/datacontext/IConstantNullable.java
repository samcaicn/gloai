package com.bytedance.live.datacontext;

import com.bytedance.live.datacontext.util.Optional;
import io.reactivex.Maybe;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;

/* compiled from: Constant.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00010\u0003J\u001c\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000b0\rH&R&\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u00058gX¦\u0004¢\u0006\f\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0004\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/bytedance/live/datacontext/IConstantNullable;", "T", "", "Lcom/bytedance/live/datacontext/IConstantMember;", "onValueSet", "Lio/reactivex/Maybe;", "Lcom/bytedance/live/datacontext/util/Optional;", "onValueSet$annotations", "()V", "()Lio/reactivex/Maybe;", "use", "", "action", "Lkotlin/Function1;", "datacontext_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.live.datacontext.IConstantNullable, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IConstantNullable<T> extends IConstantMember<T> {
    void a(Function1<? super T, ab> function1);

    Maybe<Optional<T>> e();
}
