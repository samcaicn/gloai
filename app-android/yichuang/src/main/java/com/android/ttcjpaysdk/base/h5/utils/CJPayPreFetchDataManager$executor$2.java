package com.android.ttcjpaysdk.base.h5.utils;

import com.ss.android.ugc.bytex.pthread.base.PThreadExecutorsUtils;
import com.ss.android.ugc.bytex.thread_rename.base.DefaultThreadFactory;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;

/* compiled from: CJPayPreFetchDataManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class CJPayPreFetchDataManager$executor$2 extends m implements Function0<ExecutorService> {
    public static final CJPayPreFetchDataManager$executor$2 INSTANCE = new CJPayPreFetchDataManager$executor$2();

    CJPayPreFetchDataManager$executor$2() {
        super(0);
    }

    public final ExecutorService invoke() {
        return PThreadExecutorsUtils.newCachedThreadPool(new DefaultThreadFactory("CJPayPreFetchDataManager$executor$2"));
    }
}
