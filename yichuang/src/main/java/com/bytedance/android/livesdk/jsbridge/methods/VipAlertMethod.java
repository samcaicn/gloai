package com.bytedance.android.livesdk.jsbridge.methods;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.ui.al;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: VipAlertMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0002\r\u000eB\u0005¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0096\u0002J\b\u0010\f\u001a\u00020\bH\u0014R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/jsbridge/methods/VipAlertMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "Lcom/bytedance/android/livesdk/jsbridge/methods/VipAlertMethod$Params;", "Lcom/bytedance/android/livesdk/jsbridge/methods/VipAlertMethod$Result;", "()V", "alertDialog", "Landroid/app/Dialog;", "invoke", "", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onTerminate", "Params", "Result", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.jsbridge.methods.an, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VipAlertMethod extends com.bytedance.ies.web.jsbridge2.e<a, b> {
    private Dialog a;

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(a aVar, com.bytedance.ies.web.jsbridge2.g gVar) {
        kotlin.jvm.internal.l.d(aVar, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        al.a aVar2 = new al.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 2);
        aVar2.c(ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_vip_room_center_layout, "layout", "ttlive_dialog_vip_room_center_layout"));
        aVar2.a(false);
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(aVar.getA(), CharSequence.class, "com.byted.broadcast.lite"))) {
            aVar2.a((CharSequence) ZeusTransformUtils.preCheckCast(aVar.getA(), CharSequence.class, "com.byted.broadcast.lite"));
        }
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(aVar.getB(), CharSequence.class, "com.byted.broadcast.lite"))) {
            aVar2.b((CharSequence) ZeusTransformUtils.preCheckCast(aVar.getB(), CharSequence.class, "com.byted.broadcast.lite"));
        }
        aVar2.b((CharSequence) ZeusTransformUtils.preCheckCast(TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(aVar.getD(), CharSequence.class, "com.byted.broadcast.lite")) ? com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel")) : aVar.getD(), CharSequence.class, "com.byted.broadcast.lite"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite"));
        aVar2.c((CharSequence) ZeusTransformUtils.preCheckCast(TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(aVar.getC(), CharSequence.class, "com.byted.broadcast.lite")) ? com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_ok, "string", "ttlive_ok")) : aVar.getC(), CharSequence.class, "com.byted.broadcast.lite"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new d(), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite"));
        Dialog dialog = (Dialog) ZeusTransformUtils.preCheckCast(aVar2.a(), Dialog.class, "com.byted.broadcast.lite");
        this.a = dialog;
        if (dialog != null) {
            dialog.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VipAlertMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "which", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.an$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements DialogInterface.OnClickListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            if (dialogInterface2 != null) {
                dialogInterface2.dismiss();
            }
            VipAlertMethod.this.finishWithResult(new b(false));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VipAlertMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "which", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.an$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements DialogInterface.OnClickListener {
        d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            if (dialogInterface2 != null) {
                dialogInterface2.dismiss();
            }
            VipAlertMethod.this.finishWithResult(new b(true));
        }
    }

    public void onTerminate() {
        Dialog dialog = this.a;
        if (dialog != null) {
            if (dialog == null) {
                kotlin.jvm.internal.l.a();
            }
            dialog.dismiss();
        }
        this.a = (Dialog) ZeusTransformUtils.preCheckCast((Object) null, Dialog.class, "com.byted.broadcast.lite");
    }

    /* compiled from: VipAlertMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR \u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR \u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/jsbridge/methods/VipAlertMethod$Params;", "", "()V", "cancelText", "", "getCancelText", "()Ljava/lang/String;", "setCancelText", "(Ljava/lang/String;)V", "confirmText", "getConfirmText", "setConfirmText", "content", "getContent", "setContent", IHostAction.BUNDLE_TITLE, "getTitle", "setTitle", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.an$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {

        @SerializedName(IHostAction.BUNDLE_TITLE)
        private String a;

        @SerializedName("message")
        private String b;

        @SerializedName("confirm_title")
        private String c;

        @SerializedName("cancel_title")
        private String d;

        /* renamed from: a, reason: from getter */
        public final String getA() {
            return this.a;
        }

        /* renamed from: b, reason: from getter */
        public final String getB() {
            return this.b;
        }

        /* renamed from: c, reason: from getter */
        public final String getC() {
            return this.c;
        }

        /* renamed from: d, reason: from getter */
        public final String getD() {
            return this.d;
        }
    }

    /* compiled from: VipAlertMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u000bB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/jsbridge/methods/VipAlertMethod$Result;", "", "confirm", "", "(Z)V", "data", "Lcom/bytedance/android/livesdk/jsbridge/methods/VipAlertMethod$Result$Data;", "getData", "()Lcom/bytedance/android/livesdk/jsbridge/methods/VipAlertMethod$Result$Data;", "setData", "(Lcom/bytedance/android/livesdk/jsbridge/methods/VipAlertMethod$Result$Data;)V", "Data", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.an$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b {

        @SerializedName("data")
        private a a;

        public b(boolean z) {
            this.a = new a(z);
        }

        /* compiled from: VipAlertMethod.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/jsbridge/methods/VipAlertMethod$Result$Data;", "", "confirm", "", "(Z)V", "action", "", "getAction", "()Ljava/lang/String;", "setAction", "(Ljava/lang/String;)V", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.an$b$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a {

            @SerializedName("action")
            private String a;

            public a(boolean z) {
                this.a = z ? "confirm" : "cancel";
            }
        }
    }
}
