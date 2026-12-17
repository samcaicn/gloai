package com.bytedance.live.datacontext;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* compiled from: Event.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J&\u0010\u0003\u001a\u00020\u00042\u001c\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00028\u0000`\bH&J,\u0010\t\u001a\u00020\u00042\"\u0010\u0005\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\n0\u0006j\b\u0012\u0004\u0012\u00028\u0000`\u000bH&J$\u0010\f\u001a\u00020\r2\u001a\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u0006j\b\u0012\u0004\u0012\u00028\u0000`\u000eH&J$\u0010\u000f\u001a\u00020\u00042\u001a\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u0006j\b\u0012\u0004\u0012\u00028\u0000`\u000eH&¨\u0006\u0010"}, d2 = {"Lcom/bytedance/live/datacontext/IInterceptorSet;", "T", "", "add", "", "interceptor", "Lkotlin/Function1;", "", "Lcom/bytedance/live/datacontext/SyncInterceptor;", "addAsync", "Lio/reactivex/Single;", "Lcom/bytedance/live/datacontext/AsyncInterceptor;", "count", "", "Lcom/bytedance/live/datacontext/Interceptor;", "remove", "datacontext_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.live.datacontext.IInterceptorSet, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IInterceptorSet<T> {
    void a(Function1<? super T, Boolean> function1);

    void b(Function1<? super T, ?> function1);
}
