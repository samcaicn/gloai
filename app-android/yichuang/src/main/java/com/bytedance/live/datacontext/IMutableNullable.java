package com.bytedance.live.datacontext;

import com.bytedance.live.datacontext.util.Optional;
import io.reactivex.Observable;
import kotlin.Metadata;

/* compiled from: Mutable.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00010\u0003R&\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u00058gX¦\u0004¢\u0006\f\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0004\u0010\t¨\u0006\n"}, d2 = {"Lcom/bytedance/live/datacontext/IMutableNullable;", "T", "", "Lcom/bytedance/live/datacontext/IMutableMember;", "onValueChanged", "Lio/reactivex/Observable;", "Lcom/bytedance/live/datacontext/util/Optional;", "onValueChanged$annotations", "()V", "()Lio/reactivex/Observable;", "datacontext_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.live.datacontext.IMutableNullable, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IMutableNullable<T> extends IMutableMember<T> {
    Observable<Optional<T>> b();
}
