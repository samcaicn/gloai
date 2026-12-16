package com.bytedance.android.live.browser.jsbridge.base;

import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: AbsCanIUseMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0004\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/base/CanIUseResultModel;", "Lcom/bytedance/android/live/browser/jsbridge/base/IResultModel;", "()V", "code", "Lcom/bytedance/android/live/browser/jsbridge/base/CanIUseResultModel$Code;", "getCode", "()Lcom/bytedance/android/live/browser/jsbridge/base/CanIUseResultModel$Code;", "setCode", "(Lcom/bytedance/android/live/browser/jsbridge/base/CanIUseResultModel$Code;)V", "isAvailable", "", "()Ljava/lang/Number;", "setAvailable", "(Ljava/lang/Number;)V", "Code", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.b.j, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CanIUseResultModel implements IResultModel {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("code")
    private a f2532a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("isAvailable")
    private Number f2533b;

    public final void a(a aVar) {
        this.f2532a = aVar;
    }

    public final void a(Number number) {
        this.f2533b = number;
    }

    /* compiled from: AbsCanIUseMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u000f\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\b\u001a\u00020\u0004H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/base/CanIUseResultModel$Code;", "", "Lcom/bytedance/android/live/browser/jsbridge/base/IResultCode;", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "getCode", "Success", "Failed", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.b.j$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum a implements IResultCode {
        Success(1),
        Failed(0);

        private final int d;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }

        a(int i) {
            this.d = i;
        }

        @Override // com.bytedance.android.live.browser.jsbridge.base.IResultCode
        /* renamed from: a, reason: from getter */
        public int getD() {
            return this.d;
        }
    }
}
