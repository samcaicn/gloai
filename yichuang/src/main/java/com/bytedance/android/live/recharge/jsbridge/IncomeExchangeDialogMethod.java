package com.bytedance.android.live.recharge.jsbridge;

import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.recharge.api.IExchangeResultListener;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.web.jsbridge2.e;
import com.bytedance.ies.web.jsbridge2.g;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.w;

/* compiled from: IncomeExchangeDialogMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \u000e2\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0003\u000e\u000f\u0010B\u0005¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0096\u0002J\b\u0010\n\u001a\u00020\u0006H\u0014J\u0012\u0010\u000b\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/live/recharge/jsbridge/IncomeExchangeDialogMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "Lcom/bytedance/android/live/recharge/jsbridge/IncomeExchangeDialogMethod$Params;", "Lcom/bytedance/android/live/recharge/jsbridge/IncomeExchangeDialogMethod$Result;", "()V", "invoke", "", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onTerminate", "showExchangeFailToast", "mToast", "", "Companion", "Params", "Result", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.recharge.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class IncomeExchangeDialogMethod extends e<b, c> {
    public static final a a = new a(null);

    public void onTerminate() {
    }

    public /* synthetic */ void invoke(Object obj, g gVar) {
        a((b) ZeusTransformUtils.preCheckCast(obj, b.class, "com.byted.broadcast.lite"), gVar);
    }

    /* compiled from: IncomeExchangeDialogMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/recharge/jsbridge/IncomeExchangeDialogMethod$Companion;", "", "()V", "RESULT_EXCHANGE_CANCEL", "", "RESULT_EXCHANGE_ERROR", "RESULT_EXCHANGE_SUCCESS", "TYPE_FANS_CLUB", "", "TYPE_LOTTERY", "TYPE_RED_PACKET", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.b.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.bytedance.android.live.recharge.jsbridge.IncomeExchangeDialogMethod.b r11, com.bytedance.ies.web.jsbridge2.g r12) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.recharge.jsbridge.IncomeExchangeDialogMethod.a(com.bytedance.android.live.recharge.b.a$b, com.bytedance.ies.web.jsbridge2.g):void");
    }

    /* compiled from: IncomeExchangeDialogMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0012\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/live/recharge/jsbridge/IncomeExchangeDialogMethod$invoke$1", "Lcom/bytedance/android/live/recharge/api/IExchangeResultListener;", "onExchangeCancel", "", "onExchangeError", "throwable", "", "onExchangeSuccess", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.b.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements IExchangeResultListener {
        final /* synthetic */ w.d b;

        d(w.d dVar) {
            this.b = dVar;
        }

        @Override // com.bytedance.android.live.recharge.api.IExchangeResultListener
        public void a() {
            IncomeExchangeDialogMethod.this.finishWithResult(new c(1));
        }

        @Override // com.bytedance.android.live.recharge.api.IExchangeResultListener
        public void b() {
            IncomeExchangeDialogMethod.this.finishWithResult(new c(2));
            IncomeExchangeDialogMethod.this.a((String) ZeusTransformUtils.preCheckCast(this.b.a, String.class, "com.byted.broadcast.lite"));
        }

        @Override // com.bytedance.android.live.recharge.api.IExchangeResultListener
        public void a(Throwable th) {
            IncomeExchangeDialogMethod.this.finishWithResult(new c(3));
            if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.core.d.a_.class)) {
                this.b.a = ((com.bytedance.android.live.core.d.a) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.core.d.a_.class, "com.byted.broadcast.lite")).c();
            }
            IncomeExchangeDialogMethod.this.a((String) ZeusTransformUtils.preCheckCast(this.b.a, String.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        au.a(str);
    }

    /* compiled from: IncomeExchangeDialogMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/live/recharge/jsbridge/IncomeExchangeDialogMethod$Params;", "", "()V", "diamond", "", "getDiamond", "()Ljava/lang/Long;", "setDiamond", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "topImage", "", "getTopImage", "()Ljava/lang/String;", "setTopImage", "(Ljava/lang/String;)V", "type", "getType", "setType", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.b.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b {

        @SerializedName("diamond")
        private Long a;

        @SerializedName("type")
        private String b;

        @SerializedName("topImage")
        private String c;

        /* renamed from: a, reason: from getter */
        public final Long getA() {
            return this.a;
        }

        /* renamed from: getType, reason: from getter */
        public final String getB() {
            return this.b;
        }

        /* renamed from: b, reason: from getter */
        public final String getC() {
            return this.c;
        }
    }

    /* compiled from: IncomeExchangeDialogMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R \u0010\u0002\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/recharge/jsbridge/IncomeExchangeDialogMethod$Result;", "", "result", "", "(I)V", "", "getResult", "()Ljava/lang/String;", "setResult", "(Ljava/lang/String;)V", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.b.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c {

        @SerializedName("result")
        private String a;

        public c(int i) {
            this.a = String.valueOf(i);
        }

        public final void setResult(String str) {
            this.a = str;
        }
    }
}
