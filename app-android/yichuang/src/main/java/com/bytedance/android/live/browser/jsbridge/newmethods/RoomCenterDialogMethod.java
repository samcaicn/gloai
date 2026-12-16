package com.bytedance.android.live.browser.jsbridge.newmethods;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.chatroom.ui.al;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: RoomCenterDialogMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \r2\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0003\r\u000e\u000fB\u0005¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0094\u0002J\b\u0010\f\u001a\u00020\bH\u0014R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/RoomCenterDialogMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/RoomCenterDialogMethod$Params;", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/RoomCenterDialogMethod$Result;", "()V", "alertDialog", "Landroid/app/Dialog;", "invoke", "", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onTerminate", "Companion", "Params", "Result", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.bc, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class RoomCenterDialogMethod extends com.bytedance.ies.web.jsbridge2.e<b, c> {

    /* renamed from: a, reason: collision with root package name */
    public static final a f2921a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private Dialog f2922b;

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((b) ZeusTransformUtils.preCheckCast(obj, b.class, "com.byted.broadcast.lite"), gVar);
    }

    /* compiled from: RoomCenterDialogMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/RoomCenterDialogMethod$Companion;", "", "()V", "CANCEL", "", "CONFIRM", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.bc$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public void a(b bVar, com.bytedance.ies.web.jsbridge2.g gVar) {
        kotlin.jvm.internal.l.d(bVar, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        int i = TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(bVar.getD(), CharSequence.class, "com.byted.broadcast.lite")) ? 1 : 2;
        al.a a2 = new al.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), i).c(ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_room_center_jsb_layout, "layout", "ttlive_dialog_room_center_jsb_layout")).a(false);
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(bVar.getF2923a(), CharSequence.class, "com.byted.broadcast.lite"))) {
            try {
                byte[] decode = Base64.decode(bVar.getF2923a(), 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(context, "context.context");
                a2.a((Drawable) ZeusTransformUtils.preCheckCast(new BitmapDrawable(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite"), decodeByteArray), Drawable.class, "com.byted.broadcast.lite"), (View.OnClickListener) null);
            } catch (Exception unused) {
                a2.a((Drawable) null, (View.OnClickListener) null);
            }
        } else {
            a2.a(com.bytedance.android.live.core.utils.an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_notice, "drawable", "ttlive_ic_notice")), (View.OnClickListener) null);
        }
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(bVar.getF2924b(), CharSequence.class, "com.byted.broadcast.lite"))) {
            a2.a((CharSequence) ZeusTransformUtils.preCheckCast(bVar.getF2924b(), CharSequence.class, "com.byted.broadcast.lite"));
        }
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(bVar.getF2925c(), CharSequence.class, "com.byted.broadcast.lite"))) {
            a2.b((CharSequence) ZeusTransformUtils.preCheckCast(bVar.getF2925c(), CharSequence.class, "com.byted.broadcast.lite"));
        }
        if (i == 1) {
            a2.a((CharSequence) ZeusTransformUtils.preCheckCast(TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(bVar.getE(), CharSequence.class, "com.byted.broadcast.lite")) ? com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel")) : bVar.getE(), CharSequence.class, "com.byted.broadcast.lite"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new d(), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite"));
        } else {
            a2.b((CharSequence) ZeusTransformUtils.preCheckCast(TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(bVar.getE(), CharSequence.class, "com.byted.broadcast.lite")) ? com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel")) : bVar.getE(), CharSequence.class, "com.byted.broadcast.lite"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new e(), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite"));
            a2.c((CharSequence) ZeusTransformUtils.preCheckCast(TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(bVar.getD(), CharSequence.class, "com.byted.broadcast.lite")) ? com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_ok, "string", "ttlive_ok")) : bVar.getD(), CharSequence.class, "com.byted.broadcast.lite"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new f(), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).b(ZeusTransformUtils.mapRes(R.style.ttlive_live_notice_dialog_confirm_button, "style", "ttlive_live_notice_dialog_confirm_button"));
        }
        Dialog dialog = (Dialog) ZeusTransformUtils.preCheckCast(a2.a(), Dialog.class, "com.byted.broadcast.lite");
        this.f2922b = dialog;
        if (dialog != null) {
            dialog.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RoomCenterDialogMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.bc$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d implements DialogInterface.OnClickListener {
        d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            if (dialogInterface2 != null) {
                dialogInterface2.dismiss();
            }
            RoomCenterDialogMethod.this.finishWithResult(new c("cancel"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RoomCenterDialogMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.bc$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e implements DialogInterface.OnClickListener {
        e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            if (dialogInterface2 != null) {
                dialogInterface2.dismiss();
            }
            RoomCenterDialogMethod.this.finishWithResult(new c("cancel"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RoomCenterDialogMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.bc$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class f implements DialogInterface.OnClickListener {
        f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            if (dialogInterface2 != null) {
                dialogInterface2.dismiss();
            }
            RoomCenterDialogMethod.this.finishWithResult(new c("confirm"));
        }
    }

    public void onTerminate() {
        Dialog dialog = this.f2922b;
        if (dialog != null) {
            dialog.dismiss();
        }
        this.f2922b = (Dialog) ZeusTransformUtils.preCheckCast((Object) null, Dialog.class, "com.byted.broadcast.lite");
    }

    /* compiled from: RoomCenterDialogMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR \u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR \u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR \u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/RoomCenterDialogMethod$Params;", "", "()V", "base64Img", "", "getBase64Img", "()Ljava/lang/String;", "setBase64Img", "(Ljava/lang/String;)V", "cancelText", "getCancelText", "setCancelText", "confirmText", "getConfirmText", "setConfirmText", "message", "getMessage", "setMessage", "title", "getTitle", "setTitle", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.bc$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("img")
        private String f2923a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName("title")
        private String f2924b;

        /* renamed from: c, reason: collision with root package name */
        @SerializedName("message")
        private String f2925c;

        @SerializedName("confirmText")
        private String d;

        @SerializedName("cancelText")
        private String e;

        /* renamed from: a, reason: from getter */
        public final String getF2923a() {
            return this.f2923a;
        }

        /* renamed from: b, reason: from getter */
        public final String getF2924b() {
            return this.f2924b;
        }

        /* renamed from: c, reason: from getter */
        public final String getF2925c() {
            return this.f2925c;
        }

        /* renamed from: d, reason: from getter */
        public final String getD() {
            return this.d;
        }

        /* renamed from: e, reason: from getter */
        public final String getE() {
            return this.e;
        }
    }

    /* compiled from: RoomCenterDialogMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0004¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/RoomCenterDialogMethod$Result;", "", "result", "", "(Ljava/lang/String;)V", "click", "getClick", "()Ljava/lang/String;", "setClick", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.bc$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("clicked")
        private String f2926a;

        public c(String str) {
            kotlin.jvm.internal.l.d(str, "result");
            this.f2926a = str;
        }
    }
}
