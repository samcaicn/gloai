package com.bytedance.android.live.pushstream.model;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: StreamErrorExtra.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/bytedance/android/live/pushstream/model/StreamErrorExtra;", "", "categoryCode", "", "errorCode", "exception", "Ljava/lang/Exception;", "(IILjava/lang/Exception;)V", "getCategoryCode", "()I", "getErrorCode", "getException", "()Ljava/lang/Exception;", "livepushstream-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.pushstream.d.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class StreamErrorExtra {
    private final int a;
    private final int b;
    private final Exception c;

    public StreamErrorExtra() {
        this(0, 0, null, 7, null);
    }

    public StreamErrorExtra(int i, int i2, Exception exc) {
        this.a = i;
        this.b = i2;
        this.c = exc;
    }

    public /* synthetic */ StreamErrorExtra(int i, int i2, Exception exc, int i3, g gVar) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? (Exception) ZeusTransformUtils.preCheckCast((Object) null, Exception.class, "com.byted.broadcast.lite") : exc);
    }
}
