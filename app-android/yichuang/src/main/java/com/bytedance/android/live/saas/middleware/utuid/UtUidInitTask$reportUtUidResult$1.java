package com.bytedance.android.live.saas.middleware.utuid;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: UtUidInitTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "ste", "Ljava/lang/StackTraceElement;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
final class UtUidInitTask$reportUtUidResult$1 extends m implements Function1<StackTraceElement, CharSequence> {
    public static final UtUidInitTask$reportUtUidResult$1 INSTANCE = new UtUidInitTask$reportUtUidResult$1();

    UtUidInitTask$reportUtUidResult$1() {
        super(1);
    }

    public /* synthetic */ Object invoke(Object obj) {
        return invoke((StackTraceElement) ZeusTransformUtils.preCheckCast(obj, StackTraceElement.class, "com.byted.broadcast.lite"));
    }

    public final CharSequence invoke(StackTraceElement stackTraceElement) {
        l.b(stackTraceElement, "ste");
        if (stackTraceElement.isNativeMethod()) {
            return (CharSequence) ZeusTransformUtils.preCheckCast("at " + stackTraceElement.getMethodName() + " (Native Method)", CharSequence.class, "com.byted.broadcast.lite");
        }
        return (CharSequence) ZeusTransformUtils.preCheckCast("at " + stackTraceElement.getMethodName() + " (" + stackTraceElement.getFileName() + ':' + stackTraceElement.getLineNumber() + ')', CharSequence.class, "com.byted.broadcast.lite");
    }
}
