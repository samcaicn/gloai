package com.bytedance.android.livesdk.config;

import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: OneKeyAuthDialogTitleConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/config/OneKeyAuth;", "", "button", "", "content", IHostAction.BUNDLE_TITLE, "Lcom/bytedance/android/livesdk/config/Title;", "(Ljava/lang/String;Ljava/lang/String;Lcom/bytedance/android/livesdk/config/Title;)V", "getButton", "()Ljava/lang/String;", "getContent", "getTitle", "()Lcom/bytedance/android/livesdk/config/Title;", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.config.ay, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class OneKeyAuth {

    @SerializedName("button")
    private final String a;

    @SerializedName("content")
    private final String b;

    @SerializedName(IHostAction.BUNDLE_TITLE)
    private final Title c;

    public OneKeyAuth() {
        this(null, null, null, 7, null);
    }

    public OneKeyAuth(String str, String str2, Title title) {
        kotlin.jvm.internal.l.d(str, "button");
        kotlin.jvm.internal.l.d(str2, "content");
        kotlin.jvm.internal.l.d(title, IHostAction.BUNDLE_TITLE);
        this.a = str;
        this.b = str2;
        this.c = title;
    }

    /* renamed from: a, reason: from getter */
    public final String getA() {
        return this.a;
    }

    /* renamed from: b, reason: from getter */
    public final String getB() {
        return this.b;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ OneKeyAuth(java.lang.String r24, java.lang.String r25, com.bytedance.android.livesdk.config.Title r26, int r27, kotlin.jvm.internal.g r28) {
        /*
            r23 = this;
            r0 = r27 & 1
            if (r0 == 0) goto L8
            java.lang.String r0 = "立即关联"
            goto La
        L8:
            r0 = r24
        La:
            r1 = r27 & 2
            if (r1 == 0) goto L12
            java.lang.String r1 = "关联当前手机号*所登录的抖音，或以此号注册抖音并关联"
            goto L14
        L12:
            r1 = r25
        L14:
            r2 = r27 & 4
            if (r2 == 0) goto L3c
            com.bytedance.android.livesdk.config.bi r2 = new com.bytedance.android.livesdk.config.bi
            r3 = r2
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 131071(0x1ffff, float:1.8367E-40)
            r22 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            r3 = r23
            goto L40
        L3c:
            r3 = r23
            r2 = r26
        L40:
            r3.<init>(r0, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.config.OneKeyAuth.<init>(java.lang.String, java.lang.String, com.bytedance.android.livesdk.config.bi, int, kotlin.jvm.internal.g):void");
    }

    /* renamed from: c, reason: from getter */
    public final Title getC() {
        return this.c;
    }
}
