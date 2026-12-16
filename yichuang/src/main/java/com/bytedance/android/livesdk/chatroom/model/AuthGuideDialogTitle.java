package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: GuideBarResponseItem.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/model/AuthGuideDialogTitle;", "", "defaultTitle", "", "justAdTitle", "excitationTitle", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDefaultTitle", "()Ljava/lang/String;", "getExcitationTitle", "getJustAdTitle", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.model.g, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class AuthGuideDialogTitle {

    /* renamed from: a, reason: from toString */
    @SerializedName(IHostAction.IBeautyValueChangeService.GENDER_MALE)
    private final String defaultTitle;

    /* renamed from: b, reason: from toString */
    @SerializedName(IHostAction.IBeautyValueChangeService.GENDER_FEMALE)
    private final String justAdTitle;

    /* renamed from: c, reason: from toString */
    @SerializedName(IHostAction.IBeautyValueChangeService.GENDER_ALL)
    private final String excitationTitle;

    public AuthGuideDialogTitle() {
        this(null, null, null, 7, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, AuthGuideDialogTitle.class)) {
            return false;
        }
        AuthGuideDialogTitle authGuideDialogTitle = (AuthGuideDialogTitle) ZeusTransformUtils.preCheckCast(other, AuthGuideDialogTitle.class, "com.byted.broadcast.lite");
        return kotlin.jvm.internal.l.a(this.defaultTitle, authGuideDialogTitle.defaultTitle) && kotlin.jvm.internal.l.a(this.justAdTitle, authGuideDialogTitle.justAdTitle) && kotlin.jvm.internal.l.a(this.excitationTitle, authGuideDialogTitle.excitationTitle);
    }

    public int hashCode() {
        String str = this.defaultTitle;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.justAdTitle;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.excitationTitle;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "AuthGuideDialogTitle(defaultTitle=" + this.defaultTitle + ", justAdTitle=" + this.justAdTitle + ", excitationTitle=" + this.excitationTitle + ")";
    }

    public AuthGuideDialogTitle(String str, String str2, String str3) {
        kotlin.jvm.internal.l.d(str, "defaultTitle");
        kotlin.jvm.internal.l.d(str2, "justAdTitle");
        kotlin.jvm.internal.l.d(str3, "excitationTitle");
        this.defaultTitle = str;
        this.justAdTitle = str2;
        this.excitationTitle = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ AuthGuideDialogTitle(java.lang.String r2, java.lang.String r3, java.lang.String r4, int r5, kotlin.jvm.internal.g r6) {
        /*
            r1 = this;
            r6 = r5 & 1
            java.lang.String r0 = "string"
            if (r6 == 0) goto L18
            int r2 = com.byted.broadcast.lite.R.string.ttlive_silent_auth_guide_title_default
            java.lang.String r6 = "ttlive_silent_auth_guide_title_default"
            int r2 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r2, r0, r6)
            java.lang.String r2 = com.bytedance.android.live.core.utils.an.a(r2)
            java.lang.String r6 = "ResUtil.getString(R.stri…auth_guide_title_default)"
            kotlin.jvm.internal.l.b(r2, r6)
        L18:
            r6 = r5 & 2
            if (r6 == 0) goto L2e
            int r3 = com.byted.broadcast.lite.R.string.ttlive_silent_auth_guide_title_just_ad
            java.lang.String r6 = "ttlive_silent_auth_guide_title_just_ad"
            int r3 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r3, r0, r6)
            java.lang.String r3 = com.bytedance.android.live.core.utils.an.a(r3)
            java.lang.String r6 = "ResUtil.getString(R.stri…auth_guide_title_just_ad)"
            kotlin.jvm.internal.l.b(r3, r6)
        L2e:
            r5 = r5 & 4
            if (r5 == 0) goto L44
            int r4 = com.byted.broadcast.lite.R.string.ttlive_silent_auth_guide_title_excitation
            java.lang.String r5 = "ttlive_silent_auth_guide_title_excitation"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r0, r5)
            java.lang.String r4 = com.bytedance.android.live.core.utils.an.a(r4)
            java.lang.String r5 = "ResUtil.getString(R.stri…h_guide_title_excitation)"
            kotlin.jvm.internal.l.b(r4, r5)
        L44:
            r1.<init>(r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.model.AuthGuideDialogTitle.<init>(java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.g):void");
    }

    /* renamed from: a, reason: from getter */
    public final String getDefaultTitle() {
        return this.defaultTitle;
    }

    /* renamed from: b, reason: from getter */
    public final String getJustAdTitle() {
        return this.justAdTitle;
    }

    /* renamed from: c, reason: from getter */
    public final String getExcitationTitle() {
        return this.excitationTitle;
    }
}
