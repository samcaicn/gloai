package com.bytedance.android.livehostapi.business.depend.miniapp;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: ReviewStatus.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livehostapi/business/depend/miniapp/ReviewStatus;", "", "TYPE", "", "(Ljava/lang/String;II)V", "getTYPE", "()I", "NO_REVIEW", "REVIEW_PASS", "REVIEW_REJECT", "REVIEW_UNKNOWN", "Companion", "hostapp-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public enum ReviewStatus {
    NO_REVIEW(-1),
    REVIEW_PASS(1),
    REVIEW_REJECT(2),
    REVIEW_UNKNOWN(0);


    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int TYPE;

    public static ReviewStatus valueOf(String str) {
        return (ReviewStatus) ZeusTransformUtils.preCheckCast(Enum.valueOf(ReviewStatus.class, str), ReviewStatus.class, "com.byted.broadcast.lite");
    }

    ReviewStatus(int i) {
        this.TYPE = i;
    }

    public final int getTYPE() {
        return this.TYPE;
    }

    /* compiled from: ReviewStatus.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livehostapi/business/depend/miniapp/ReviewStatus$Companion;", "", "()V", "from", "Lcom/bytedance/android/livehostapi/business/depend/miniapp/ReviewStatus;", "findValue", "", "hostapp-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final ReviewStatus from(int findValue) {
            for (ReviewStatus reviewStatus : ReviewStatus.values()) {
                if (findValue == reviewStatus.getTYPE()) {
                    return reviewStatus;
                }
            }
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new NoSuchElementException("Array contains no element matching the predicate."), Throwable.class, "com.byted.broadcast.lite"));
        }
    }
}
