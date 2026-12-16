package com.bytedance.android.livesdk.welfare.model;

import com.bytedance.android.monitor.lynx.jsb.LynxMonitorModule;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: WelfareLuckyBoxUploadResult.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000f\u001a\u00020\u0010R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/welfare/model/WelfareLuckyBoxUploadResult;", "", "()V", LynxMonitorModule.ERROR_CODE, "", "getErrorCode", "()I", "setErrorCode", "(I)V", "errorTips", "", "getErrorTips", "()Ljava/lang/String;", "setErrorTips", "(Ljava/lang/String;)V", "isSuccess", "", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.welfare.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class WelfareLuckyBoxUploadResult {

    @SerializedName("err_no")
    private int a;

    @SerializedName("err_tips")
    private String b;

    public final boolean a() {
        int i = this.a;
        return i == 0 || i == 10006;
    }
}
