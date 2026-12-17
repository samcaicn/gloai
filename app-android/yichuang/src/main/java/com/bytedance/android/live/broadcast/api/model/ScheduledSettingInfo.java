package com.bytedance.android.live.broadcast.api.model;

import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* compiled from: ScheduledSettingInfo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\"\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 .2\u00020\u0001:\u0001.BO\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\fJ\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\bHÆ\u0003JS\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010)\u001a\u00020\u00032\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020\u0006HÖ\u0001J\t\u0010-\u001a\u00020\bHÖ\u0001R\u001e\u0010\t\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\n\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u0010R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u0010R \u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014¨\u0006/"}, d2 = {"Lcom/bytedance/android/live/broadcast/api/model/ScheduledSettingInfo;", "Ljava/io/Serializable;", "masterSwitch", "", "profileSwitch", "pushSwitch", "", "anchorScheduledTime", "", "anchorScheduledDays", "noticeSwitchDisplay", "scheduledTimeWords", "(ZZILjava/lang/String;IILjava/lang/String;)V", "getAnchorScheduledDays", "()I", "setAnchorScheduledDays", "(I)V", "getAnchorScheduledTime", "()Ljava/lang/String;", "setAnchorScheduledTime", "(Ljava/lang/String;)V", "getMasterSwitch", "()Z", "setMasterSwitch", "(Z)V", "getNoticeSwitchDisplay", "setNoticeSwitchDisplay", "getProfileSwitch", "setProfileSwitch", "getPushSwitch", "setPushSwitch", "getScheduledTimeWords", "setScheduledTimeWords", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "toString", "Companion", "livebroadcast-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.broadcast.api.model.ScheduledSettingInfo, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* data */ class ScheduledSettingInfo implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public static final a f2380a = new a(null);

    /* renamed from: b, reason: collision with root package name and from toString */
    @SerializedName("scheduled_master_switch")
    private boolean masterSwitch;

    /* renamed from: c, reason: collision with root package name and from toString */
    @SerializedName("scheduled_profile_switch")
    private boolean profileSwitch;

    /* renamed from: d, reason: from toString */
    @SerializedName("scheduled_notice_switch")
    private int pushSwitch;

    /* renamed from: e, reason: from toString */
    @SerializedName("scheduled_time")
    private String anchorScheduledTime;

    /* renamed from: f, reason: from toString */
    @SerializedName("scheduled_days")
    private int anchorScheduledDays;

    /* renamed from: g, reason: from toString */
    @SerializedName("scheduled_notice_switch_display")
    private int noticeSwitchDisplay;

    /* renamed from: h, reason: from toString */
    @SerializedName("scheduled_time_text")
    private String scheduledTimeWords;

    public ScheduledSettingInfo() {
        this(false, false, 0, null, 0, 0, null, 127, null);
    }

    @JvmStatic
    public static final ScheduledSettingInfo a(ScheduledSettingInfo scheduledSettingInfo) {
        return f2380a.a(scheduledSettingInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, ScheduledSettingInfo.class)) {
            return false;
        }
        ScheduledSettingInfo scheduledSettingInfo = (ScheduledSettingInfo) ZeusTransformUtils.preCheckCast(other, ScheduledSettingInfo.class, "com.byted.broadcast.lite");
        return this.masterSwitch == scheduledSettingInfo.masterSwitch && this.profileSwitch == scheduledSettingInfo.profileSwitch && this.pushSwitch == scheduledSettingInfo.pushSwitch && kotlin.jvm.internal.l.a(this.anchorScheduledTime, scheduledSettingInfo.anchorScheduledTime) && this.anchorScheduledDays == scheduledSettingInfo.anchorScheduledDays && this.noticeSwitchDisplay == scheduledSettingInfo.noticeSwitchDisplay && kotlin.jvm.internal.l.a(this.scheduledTimeWords, scheduledSettingInfo.scheduledTimeWords);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    public int hashCode() {
        boolean z = this.masterSwitch;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        boolean z2 = this.profileSwitch;
        int i2 = (((i + (z2 ? 1 : z2 ? 1 : 0)) * 31) + this.pushSwitch) * 31;
        String str = this.anchorScheduledTime;
        int hashCode = (((((i2 + (str != null ? str.hashCode() : 0)) * 31) + this.anchorScheduledDays) * 31) + this.noticeSwitchDisplay) * 31;
        String str2 = this.scheduledTimeWords;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "ScheduledSettingInfo(masterSwitch=" + this.masterSwitch + ", profileSwitch=" + this.profileSwitch + ", pushSwitch=" + this.pushSwitch + ", anchorScheduledTime=" + this.anchorScheduledTime + ", anchorScheduledDays=" + this.anchorScheduledDays + ", noticeSwitchDisplay=" + this.noticeSwitchDisplay + ", scheduledTimeWords=" + this.scheduledTimeWords + ")";
    }

    public ScheduledSettingInfo(boolean z, boolean z2, int i, String str, int i2, int i3, String str2) {
        this.masterSwitch = z;
        this.profileSwitch = z2;
        this.pushSwitch = i;
        this.anchorScheduledTime = str;
        this.anchorScheduledDays = i2;
        this.noticeSwitchDisplay = i3;
        this.scheduledTimeWords = str2;
    }

    public final void a(boolean z) {
        this.masterSwitch = z;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getMasterSwitch() {
        return this.masterSwitch;
    }

    public final void b(boolean z) {
        this.profileSwitch = z;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getProfileSwitch() {
        return this.profileSwitch;
    }

    public final void a(int i) {
        this.pushSwitch = i;
    }

    /* renamed from: c, reason: from getter */
    public final int getPushSwitch() {
        return this.pushSwitch;
    }

    public /* synthetic */ ScheduledSettingInfo(boolean z, boolean z2, int i, String str, int i2, int i3, String str2, int i4, kotlin.jvm.internal.g gVar) {
        this((i4 & 1) != 0 ? false : z, (i4 & 2) != 0 ? false : z2, (i4 & 4) != 0 ? 0 : i, (i4 & 8) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str, (i4 & 16) != 0 ? 0 : i2, (i4 & 32) == 0 ? i3 : 0, (i4 & 64) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str2);
    }

    public final void a(String str) {
        this.anchorScheduledTime = str;
    }

    /* renamed from: d, reason: from getter */
    public final String getAnchorScheduledTime() {
        return this.anchorScheduledTime;
    }

    public final void b(int i) {
        this.anchorScheduledDays = i;
    }

    /* renamed from: e, reason: from getter */
    public final int getAnchorScheduledDays() {
        return this.anchorScheduledDays;
    }

    public final void c(int i) {
        this.noticeSwitchDisplay = i;
    }

    /* renamed from: f, reason: from getter */
    public final int getNoticeSwitchDisplay() {
        return this.noticeSwitchDisplay;
    }

    public final void b(String str) {
        this.scheduledTimeWords = str;
    }

    /* renamed from: g, reason: from getter */
    public final String getScheduledTimeWords() {
        return this.scheduledTimeWords;
    }

    /* compiled from: ScheduledSettingInfo.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/broadcast/api/model/ScheduledSettingInfo$Companion;", "", "()V", "from", "Lcom/bytedance/android/live/broadcast/api/model/ScheduledSettingInfo;", "info", "livebroadcast-api_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.broadcast.api.model.ScheduledSettingInfo$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        @JvmStatic
        public final ScheduledSettingInfo a(ScheduledSettingInfo scheduledSettingInfo) {
            ScheduledSettingInfo scheduledSettingInfo2 = new ScheduledSettingInfo(false, false, 0, null, 0, 0, null, 127, null);
            if (scheduledSettingInfo != null) {
                scheduledSettingInfo2.a(scheduledSettingInfo.getMasterSwitch());
                scheduledSettingInfo2.b(scheduledSettingInfo.getProfileSwitch());
                scheduledSettingInfo2.a(scheduledSettingInfo.getPushSwitch());
                scheduledSettingInfo2.a(scheduledSettingInfo.getAnchorScheduledTime());
                scheduledSettingInfo2.b(scheduledSettingInfo.getAnchorScheduledDays());
                scheduledSettingInfo2.b(scheduledSettingInfo.getScheduledTimeWords());
                scheduledSettingInfo2.c(scheduledSettingInfo.getNoticeSwitchDisplay());
            }
            return scheduledSettingInfo2;
        }
    }
}
