package com.ss.android.ugc.bytex.pthread.base.convergence.dredge;

import android.util.Log;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.ranges.RangesKt;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\fH\u0016R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/ss/android/ugc/bytex/pthread/base/convergence/dredge/IntervalDredgeAbility;", "Lcom/ss/android/ugc/bytex/pthread/base/convergence/dredge/IDredgeAbility;", "mExecutor", "Ljava/util/concurrent/ThreadPoolExecutor;", "mPeriod", "", "(Ljava/util/concurrent/ThreadPoolExecutor;I)V", "mBlockFlag", "mExpectAcceptCount", "", "mOffset", "dredge", "", "prepare", "Companion", "threadpool-plugin-base_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class IntervalDredgeAbility implements IDredgeAbility {
    public static final int DEFAULT_OBSERVATION_PERIOD = 1023;
    private int mBlockFlag;
    private final ThreadPoolExecutor mExecutor;
    private long mExpectAcceptCount;
    private int mOffset;
    private final int mPeriod;

    public IntervalDredgeAbility(ThreadPoolExecutor mExecutor, int i) {
        l.d(mExecutor, "mExecutor");
        this.mExecutor = mExecutor;
        this.mPeriod = i;
    }

    public /* synthetic */ IntervalDredgeAbility(ThreadPoolExecutor threadPoolExecutor, int i, int i2, g gVar) {
        this(threadPoolExecutor, (i2 & 2) != 0 ? 1023 : i);
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeAbility
    public boolean dredge() {
        int size = this.mExecutor.getQueue().size();
        long j = size;
        long taskCount = this.mExecutor.getTaskCount() - j;
        int i = taskCount < this.mExpectAcceptCount ? 1 : 0;
        int i2 = (this.mBlockFlag << 1) + i;
        Log.d("Dredge", "dredge: " + i2 + ":  " + size);
        long coerceAtLeast = RangesKt.coerceAtLeast(this.mExpectAcceptCount - taskCount, 0L);
        int corePoolSize = this.mExecutor.getCorePoolSize();
        if (i != 0) {
            int coerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceAtMost(((int) (coerceAtLeast / corePoolSize)) + 1, 5), this.mExecutor.getMaximumPoolSize() - corePoolSize);
            if (coerceAtMost > 0) {
                this.mOffset += coerceAtMost;
                this.mExecutor.setCorePoolSize(corePoolSize + coerceAtMost);
            }
        } else {
            int i3 = this.mOffset;
            if (i3 > 0 && (this.mPeriod & i2) == 0) {
                this.mOffset = i3 - 1;
                ThreadPoolExecutor threadPoolExecutor = this.mExecutor;
                threadPoolExecutor.setCorePoolSize(threadPoolExecutor.getCorePoolSize() - 1);
            }
        }
        this.mExpectAcceptCount = taskCount + j;
        if (i2 != 0) {
            return (i == 0 && this.mOffset == 0) ? false : true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeAbility
    public boolean prepare() {
        if (this.mExecutor.getQueue().size() == 0) {
            return false;
        }
        Log.d("Dredge", "prepare");
        this.mExpectAcceptCount = this.mExecutor.getTaskCount();
        return true;
    }
}
