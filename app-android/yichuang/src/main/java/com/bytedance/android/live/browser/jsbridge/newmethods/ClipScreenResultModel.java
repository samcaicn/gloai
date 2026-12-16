package com.bytedance.android.live.browser.jsbridge.newmethods;

import androidx.core.app.NotificationCompat;
import com.bytedance.android.live.browser.jsbridge.base.IResultCode;
import com.bytedance.android.live.browser.jsbridge.base.IResultModel;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: AbsClipScreenMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002\u000f\u0010B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/ClipScreenResultModel;", "Lcom/bytedance/android/live/browser/jsbridge/base/IResultModel;", "()V", "code", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/ClipScreenResultModel$Code;", "getCode", "()Lcom/bytedance/android/live/browser/jsbridge/newmethods/ClipScreenResultModel$Code;", "setCode", "(Lcom/bytedance/android/live/browser/jsbridge/newmethods/ClipScreenResultModel$Code;)V", "data", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/ClipScreenResultModel$ClipScreenData;", "getData", "()Lcom/bytedance/android/live/browser/jsbridge/newmethods/ClipScreenResultModel$ClipScreenData;", "setData", "(Lcom/bytedance/android/live/browser/jsbridge/newmethods/ClipScreenResultModel$ClipScreenData;)V", "ClipScreenData", "Code", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.p, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ClipScreenResultModel implements IResultModel {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("code")
    private b f3016a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("data")
    private a f3017b;

    public final void a(b bVar) {
        this.f3016a = bVar;
    }

    /* renamed from: a, reason: from getter */
    public final a getF3017b() {
        return this.f3017b;
    }

    public final void a(a aVar) {
        this.f3017b = aVar;
    }

    /* compiled from: AbsClipScreenMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u000f\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\b\u001a\u00020\u0004H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/ClipScreenResultModel$Code;", "", "Lcom/bytedance/android/live/browser/jsbridge/base/IResultCode;", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "getCode", "Success", "Failed", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.p$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum b implements IResultCode {
        Success(1),
        Failed(0);

        private final int d;

        public static b valueOf(String str) {
            return (b) ZeusTransformUtils.preCheckCast(Enum.valueOf(b.class, str), b.class, "com.byted.broadcast.lite");
        }

        b(int i) {
            this.d = i;
        }

        @Override // com.bytedance.android.live.browser.jsbridge.base.IResultCode
        /* renamed from: a, reason: from getter */
        public int getD() {
            return this.d;
        }
    }

    /* compiled from: AbsClipScreenMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/ClipScreenResultModel$ClipScreenData;", "", "()V", "local_url", "", "getLocal_url", "()Ljava/lang/String;", "setLocal_url", "(Ljava/lang/String;)V", NotificationCompat.CATEGORY_STATUS, "", "getStatus", "()Ljava/lang/Integer;", "setStatus", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "Companion", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.p$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final C0092a f3018a = new C0092a(null);

        /* renamed from: b, reason: collision with root package name */
        @SerializedName("local_url")
        private String f3019b;

        /* renamed from: c, reason: collision with root package name */
        @SerializedName(NotificationCompat.CATEGORY_STATUS)
        private Integer f3020c;

        /* compiled from: AbsClipScreenMethod.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/ClipScreenResultModel$ClipScreenData$Companion;", "", "()V", "FAILED", "", "NOT_AUTHORIZED", "SUCCESS", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.p$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class C0092a {
            private C0092a() {
            }

            public /* synthetic */ C0092a(kotlin.jvm.internal.g gVar) {
                this();
            }
        }

        public final void a(String str) {
            this.f3019b = str;
        }

        public final void a(Integer num) {
            this.f3020c = num;
        }
    }
}
