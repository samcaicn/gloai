package com.bytedance.android.livehostapi.foundation.depend;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: HostBoeParams.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u00002\u00020\u0001B/\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livehostapi/foundation/depend/HostBoeParams;", "", "boeEnable", "", "ppeEnable", "boeLane", "", "ppeLane", "(ZZLjava/lang/String;Ljava/lang/String;)V", "getBoeEnable", "()Z", "setBoeEnable", "(Z)V", "getBoeLane", "()Ljava/lang/String;", "setBoeLane", "(Ljava/lang/String;)V", "getPpeEnable", "setPpeEnable", "getPpeLane", "setPpeLane", "hostapp-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class HostBoeParams {
    private boolean boeEnable;
    private String boeLane;
    private boolean ppeEnable;
    private String ppeLane;

    public HostBoeParams() {
        this(false, false, null, null, 15, null);
    }

    public HostBoeParams(boolean z) {
        this(z, false, null, null, 14, null);
    }

    public HostBoeParams(boolean z, boolean z2) {
        this(z, z2, null, null, 12, null);
    }

    public HostBoeParams(boolean z, boolean z2, String str) {
        this(z, z2, str, null, 8, null);
    }

    public HostBoeParams(boolean z, boolean z2, String str, String str2) {
        l.d(str, "boeLane");
        l.d(str2, "ppeLane");
        this.boeEnable = z;
        this.ppeEnable = z2;
        this.boeLane = str;
        this.ppeLane = str2;
    }

    public final boolean getBoeEnable() {
        return this.boeEnable;
    }

    public final void setBoeEnable(boolean z) {
        this.boeEnable = z;
    }

    public final boolean getPpeEnable() {
        return this.ppeEnable;
    }

    public final void setPpeEnable(boolean z) {
        this.ppeEnable = z;
    }

    public final String getBoeLane() {
        return this.boeLane;
    }

    public final void setBoeLane(String str) {
        l.d(str, "<set-?>");
        this.boeLane = str;
    }

    public /* synthetic */ HostBoeParams(boolean z, boolean z2, String str, String str2, int i, g gVar) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? "prod" : str, (i & 8) != 0 ? "prod" : str2);
    }

    public final String getPpeLane() {
        return this.ppeLane;
    }

    public final void setPpeLane(String str) {
        l.d(str, "<set-?>");
        this.ppeLane = str;
    }
}
