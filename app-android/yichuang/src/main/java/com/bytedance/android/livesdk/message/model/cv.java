package com.bytedance.android.livesdk.message.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: NotifyHighlightInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class cv {

    @SerializedName("high_light_color")
    public String a;

    @SerializedName("contents")
    public List<com.bytedance.android.livesdk.chatroom.model.ai> b;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.CharSequence a() {
        /*
            r7 = this;
            java.util.List<com.bytedance.android.livesdk.chatroom.model.ai> r0 = r7.b
            if (r0 == 0) goto L70
            int r0 = r0.size()
            r1 = 1
            if (r0 >= r1) goto Lc
            goto L70
        Lc:
            r0 = -1
            r2 = 0
            java.lang.String r3 = r7.a
            if (r3 == 0) goto L1f
            int r0 = android.graphics.Color.parseColor(r3)     // Catch: java.lang.IllegalArgumentException -> L17
            goto L20
        L17:
            r1 = move-exception
            java.lang.String r1 = r1.toString()
            com.bytedance.common.utility.Logger.e(r1)
        L1f:
            r1 = 0
        L20:
            android.text.SpannableStringBuilder r2 = new android.text.SpannableStringBuilder
            r2.<init>()
            android.text.style.ForegroundColorSpan r3 = new android.text.style.ForegroundColorSpan
            r3.<init>(r0)
            java.util.List<com.bytedance.android.livesdk.chatroom.model.ai> r0 = r7.b
            java.util.Iterator r0 = r0.iterator()
        L30:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L6f
            java.lang.Object r4 = r0.next()
            java.lang.Class<com.bytedance.android.livesdk.chatroom.model.ai> r5 = com.bytedance.android.livesdk.chatroom.model.ai.class
            java.lang.String r6 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r6)
            com.bytedance.android.livesdk.chatroom.model.ai r4 = (com.bytedance.android.livesdk.chatroom.model.ai) r4
            if (r4 == 0) goto L30
            java.lang.String r5 = r4.a
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 == 0) goto L4f
            goto L30
        L4f:
            java.lang.String r5 = r4.a
            r2.append(r5)
            if (r1 == 0) goto L30
            boolean r5 = r4.b
            if (r5 == 0) goto L30
            java.lang.String r4 = r4.a
            int r4 = r4.length()
            int r5 = r2.length()
            int r5 = r5 - r4
            int r4 = r2.length()
            r6 = 33
            r2.setSpan(r3, r5, r4, r6)
            goto L30
        L6f:
            return r2
        L70:
            java.lang.String r0 = ""
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.message.model.cv.a():java.lang.CharSequence");
    }
}
