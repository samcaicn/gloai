package com.bytedance.android.livesdk.ap.core;

import android.text.SpannableString;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ITextRenderEngine.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/textrender/core/ToLoadSpan;", "", "spannable", "Landroid/text/SpannableString;", "asyncInfos", "", "Lcom/bytedance/android/livesdk/textrender/core/AsyncPieceInfo;", "(Landroid/text/SpannableString;Ljava/util/List;)V", "getAsyncInfos", "()Ljava/util/List;", "getSpannable", "()Landroid/text/SpannableString;", "livemessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.ap.a.q, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToLoadSpan {
    private final SpannableString a;
    private final List<AsyncPieceInfo> b;

    public ToLoadSpan(SpannableString spannableString, List<AsyncPieceInfo> list) {
        List<AsyncPieceInfo> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(spannableString, "spannable");
        l.d(list2, "asyncInfos");
        this.a = spannableString;
        this.b = list2;
    }

    /* renamed from: a, reason: from getter */
    public final SpannableString getA() {
        return this.a;
    }

    public final List<AsyncPieceInfo> b() {
        return this.b;
    }
}
