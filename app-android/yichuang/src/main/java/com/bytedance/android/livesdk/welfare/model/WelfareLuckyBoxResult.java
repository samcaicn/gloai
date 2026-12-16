package com.bytedance.android.livesdk.welfare.model;

import com.bytedance.android.livesdk.welfare.c;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: WelfareLuckyBoxResult.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\u0018\u0000 &2\u00020\u0001:\u0001&B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\"\u001a\u00020\u0004J\u0006\u0010#\u001a\u00020\u0004J\u0006\u0010$\u001a\u00020\u0004J\u0006\u0010%\u001a\u00020\u0004R&\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001e\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0019\u001a\u00020\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\u001f\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\u000f¨\u0006'"}, d2 = {"Lcom/bytedance/android/livesdk/welfare/model/WelfareLuckyBoxResult;", "", "()V", "value", "", "hasCompleteTask", "getHasCompleteTask", "()Z", "setHasCompleteTask", "(Z)V", "lastGetCompleteTime", "", "getLastGetCompleteTime", "()J", "setLastGetCompleteTime", "(J)V", "requiredDuration", "getRequiredDuration", "setRequiredDuration", ILiveRoomPlayFragment.ENTER_ROOM_SCHEME, "", "getSchema", "()Ljava/lang/String;", "setSchema", "(Ljava/lang/String;)V", "status", "", "getStatus", "()I", "setStatus", "(I)V", "watchDuration", "getWatchDuration", "setWatchDuration", "canRush", "isComplete", "isNotStart", "isRunning", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.welfare.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class WelfareLuckyBoxResult {
    public static final a a = new a(null);

    @SerializedName("watch_duration")
    private long b;

    @SerializedName("required_duration")
    private long c;

    @SerializedName("status")
    private int d;

    @SerializedName(AppConstants.KEY_OPEN_URL)
    private String e = "";
    private boolean f;
    private long g;

    /* compiled from: WelfareLuckyBoxResult.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/welfare/model/WelfareLuckyBoxResult$Companion;", "", "()V", "STATE_COMPLETE", "", "STATE_NOT_START", "STATE_RUNNING", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.welfare.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* renamed from: a, reason: from getter */
    public final long getB() {
        return this.b;
    }

    /* renamed from: b, reason: from getter */
    public final long getC() {
        return this.c;
    }

    public final void a(int i) {
        this.d = i;
    }

    /* renamed from: c, reason: from getter */
    public final String getE() {
        return this.e;
    }

    public final void a(boolean z) {
        this.f = z;
        this.g = z ? System.currentTimeMillis() : 0L;
    }

    public final boolean d() {
        return this.f && c.a(this.g, System.currentTimeMillis());
    }

    public final boolean e() {
        return this.d == 2;
    }

    public final boolean f() {
        return this.d == 0;
    }

    public final boolean g() {
        return this.d == 1;
    }

    public final boolean h() {
        return g() && this.b >= this.c;
    }
}
