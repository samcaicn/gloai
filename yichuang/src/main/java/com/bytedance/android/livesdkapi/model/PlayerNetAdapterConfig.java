package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: PlayerNetAdapterConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0002\u0010\nR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0016\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdkapi/model/PlayerNetAdapterConfig;", "", "enable", "", "hurrySpeed", "", "hurryTime", "", "slowSpeed", "slowTime", "(ZFIFI)V", "getEnable", "()Z", "getHurrySpeed", "()F", "getHurryTime", "()I", "getSlowSpeed", "getSlowTime", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class PlayerNetAdapterConfig {

    @SerializedName("enable")
    private final boolean enable;

    @SerializedName("hurry_speed")
    private final float hurrySpeed;

    @SerializedName("hurry_time")
    private final int hurryTime;

    @SerializedName("slow_speed")
    private final float slowSpeed;

    @SerializedName("slow_time")
    private final int slowTime;

    public PlayerNetAdapterConfig() {
        this(false, 0.0f, 0, 0.0f, 0, 31, null);
    }

    public PlayerNetAdapterConfig(boolean z, float f, int i, float f2, int i2) {
        this.enable = z;
        this.hurrySpeed = f;
        this.hurryTime = i;
        this.slowSpeed = f2;
        this.slowTime = i2;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final float getHurrySpeed() {
        return this.hurrySpeed;
    }

    public final int getHurryTime() {
        return this.hurryTime;
    }

    public final float getSlowSpeed() {
        return this.slowSpeed;
    }

    public /* synthetic */ PlayerNetAdapterConfig(boolean z, float f, int i, float f2, int i2, int i3, g gVar) {
        this((i3 & 1) != 0 ? true : z, (i3 & 2) != 0 ? 1.1f : f, (i3 & 4) != 0 ? 7 : i, (i3 & 8) != 0 ? 0.9f : f2, (i3 & 16) != 0 ? 3 : i2);
    }

    public final int getSlowTime() {
        return this.slowTime;
    }
}
