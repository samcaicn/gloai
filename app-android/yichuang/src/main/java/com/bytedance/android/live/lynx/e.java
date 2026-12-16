package com.bytedance.android.live.lynx;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LynxService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0003\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"stacktraceString", "", "", "livehybrid-impl_release"}, k = 2, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class e {
    public static final String a(Throwable th) {
        l.d(th, "$this$stacktraceString");
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter((Writer) ZeusTransformUtils.preCheckCast(stringWriter, Writer.class, "com.byted.broadcast.lite")));
        String stringWriter2 = stringWriter.toString();
        l.b(stringWriter2, "StringWriter()\n    .also…er(it)) }\n    .toString()");
        return stringWriter2;
    }
}
