package com.bytedance.android.livesdk.welfare.model;

import com.bytedance.android.monitor.lynx.jsb.LynxMonitorModule;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: WelfareLuckyBoxStateResult.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0013B\u0005¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdk/welfare/model/WelfareLuckyBoxStateResult;", "", "()V", "data", "Lcom/bytedance/android/livesdk/welfare/model/WelfareLuckyBoxStateResult$Data;", "getData", "()Lcom/bytedance/android/livesdk/welfare/model/WelfareLuckyBoxStateResult$Data;", LynxMonitorModule.ERROR_CODE, "", "getErrorCode", "()I", "setErrorCode", "(I)V", "errorTips", "", "getErrorTips", "()Ljava/lang/String;", "setErrorTips", "(Ljava/lang/String;)V", "Data", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.welfare.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class WelfareLuckyBoxStateResult {

    @SerializedName("err_no")
    private int a;

    @SerializedName("err_tips")
    private String b;

    @SerializedName("data")
    private final a c;

    /* renamed from: a, reason: from getter */
    public final a getC() {
        return this.c;
    }

    /* compiled from: WelfareLuckyBoxStateResult.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u00020\u00048\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/welfare/model/WelfareLuckyBoxStateResult$Data;", "", "()V", "isCompleted", "", "()Z", "setCompleted", "(Z)V", "isOpenRedPacket", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.welfare.a.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {

        @SerializedName("is_completed")
        private boolean a;

        @SerializedName("is_open_redpack")
        private final boolean b;

        /* renamed from: a, reason: from getter */
        public final boolean getA() {
            return this.a;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getB() {
            return this.b;
        }
    }
}
