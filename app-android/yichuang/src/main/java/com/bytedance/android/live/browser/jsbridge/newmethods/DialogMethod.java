package com.bytedance.android.live.browser.jsbridge.newmethods;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import com.bytedance.android.livesdk.widget.j;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.w;

/* compiled from: DialogMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0017\u0018B\u0005¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0094\u0002J\b\u0010\n\u001a\u00020\u0006H\u0014J\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\fH\u0002JB\u0010\r\u001a\u00020\u0006*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00060\u0015H\u0002¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/DialogMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/DialogMethod$Params;", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/DialogMethod$Result;", "()V", "invoke", "", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onTerminate", "showConfirmDialog", "Landroid/content/Context;", "addButton", "Lcom/bytedance/android/livesdk/widget/LiveDialog$Builder;", "which", "", "buttonText", "", "buttonTextColor", "onClick", "Lkotlin/Function2;", "Landroid/content/DialogInterface;", "Params", "Result", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.u, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class DialogMethod extends com.bytedance.ies.web.jsbridge2.e<Params, Result> {
    public void onTerminate() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DialogMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/content/DialogInterface;", "<anonymous parameter 1>", "", "invoke", "com/bytedance/android/live/browser/jsbridge/newmethods/DialogMethod$showConfirmDialog$dlg$1$4"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.u$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c extends kotlin.jvm.internal.m implements Function2<DialogInterface, Integer, kotlin.ab> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Params f3043b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ w.d f3044c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Params params, w.d dVar) {
            super(2);
            this.f3043b = params;
            this.f3044c = dVar;
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((DialogInterface) ZeusTransformUtils.preCheckCast(obj, DialogInterface.class, "com.byted.broadcast.lite"), ((Number) ZeusTransformUtils.preCheckCast(obj2, Number.class, "com.byted.broadcast.lite")).intValue());
            return kotlin.ab.a;
        }

        public final void a(DialogInterface dialogInterface, int i) {
            kotlin.jvm.internal.l.d((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite"), "<anonymous parameter 0>");
            DialogMethod.this.finishWithResult(new Result(1, "right"));
            ((Function0) ZeusTransformUtils.preCheckCast(this.f3044c.a, Function0.class, "com.byted.broadcast.lite")).invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DialogMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/content/DialogInterface;", "<anonymous parameter 1>", "", "invoke", "com/bytedance/android/live/browser/jsbridge/newmethods/DialogMethod$showConfirmDialog$dlg$1$5"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.u$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d extends kotlin.jvm.internal.m implements Function2<DialogInterface, Integer, kotlin.ab> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Params f3046b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ w.d f3047c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Params params, w.d dVar) {
            super(2);
            this.f3046b = params;
            this.f3047c = dVar;
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((DialogInterface) ZeusTransformUtils.preCheckCast(obj, DialogInterface.class, "com.byted.broadcast.lite"), ((Number) ZeusTransformUtils.preCheckCast(obj2, Number.class, "com.byted.broadcast.lite")).intValue());
            return kotlin.ab.a;
        }

        public final void a(DialogInterface dialogInterface, int i) {
            kotlin.jvm.internal.l.d((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite"), "<anonymous parameter 0>");
            DialogMethod.this.finishWithResult(new Result(1, "left"));
            ((Function0) ZeusTransformUtils.preCheckCast(this.f3047c.a, Function0.class, "com.byted.broadcast.lite")).invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DialogMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.u$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.bytedance.android.livesdk.widget.j f3048a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(com.bytedance.android.livesdk.widget.j jVar) {
            super(0);
            this.f3048a = jVar;
        }

        public /* synthetic */ Object invoke() {
            a();
            return kotlin.ab.a;
        }

        public final void a() {
            com.bytedance.android.livesdk.widget.j jVar = this.f3048a;
            if (jVar != null) {
                jVar.dismiss();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DialogMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.u$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class f extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {

        /* renamed from: a, reason: collision with root package name */
        public static final f f3049a = new f();

        f() {
            super(0);
        }

        public final void a() {
        }

        public /* synthetic */ Object invoke() {
            a();
            return kotlin.ab.a;
        }
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((Params) ZeusTransformUtils.preCheckCast(obj, Params.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(Params params, com.bytedance.ies.web.jsbridge2.g gVar) {
        kotlin.jvm.internal.l.d(params, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        try {
            String type = params.getType();
            if (type.hashCode() == 951117504 && type.equals("confirm")) {
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(context, "context.context");
                a(params, context);
            }
            finishWithFailure();
        } catch (Throwable th) {
            finishWithFailure();
            com.bytedance.android.livesdk.u.j.b().a(5, th.getStackTrace());
        }
    }

    private final void a(Params params, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        w.d dVar = new w.d();
        dVar.a = (Function0) ZeusTransformUtils.preCheckCast(f.f3049a, Function0.class, "com.byted.broadcast.lite");
        j.a aVar = new j.a(context2, 4);
        String title = params.getTitle();
        if (title != null) {
            aVar.a((CharSequence) ZeusTransformUtils.preCheckCast(title, CharSequence.class, "com.byted.broadcast.lite"));
        }
        String text = params.getText();
        if (text != null) {
            aVar.b((CharSequence) ZeusTransformUtils.preCheckCast(text, CharSequence.class, "com.byted.broadcast.lite"));
        }
        Float cornerRadius = params.getCornerRadius();
        if (cornerRadius != null) {
            aVar.a(((Number) ZeusTransformUtils.preCheckCast(cornerRadius, Number.class, "com.byted.broadcast.lite")).floatValue());
        }
        aVar.a(false);
        a(aVar, 0, params.getRightButtonText(), params.getRightButtonTextColor(), (Function2) ZeusTransformUtils.preCheckCast(new c(params, dVar), Function2.class, "com.byted.broadcast.lite"));
        a(aVar, 1, params.getLeftButtonText(), params.getLeftButtonTextColor(), (Function2) ZeusTransformUtils.preCheckCast(new d(params, dVar), Function2.class, "com.byted.broadcast.lite"));
        dVar.a = (Function0) ZeusTransformUtils.preCheckCast(new e(aVar.b()), Function0.class, "com.byted.broadcast.lite");
    }

    private final void a(j.a aVar, int i, String str, String str2, Function2<? super DialogInterface, ? super Integer, kotlin.ab> function2) {
        Function2 function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        if (str != null) {
            if (((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                SpannableString spannableString = new SpannableString((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
                if (str2 != null) {
                    spannableString.setSpan(new ForegroundColorSpan(Color.parseColor(str2)), 0, spannableString.length(), 33);
                }
                CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(spannableString, CharSequence.class, "com.byted.broadcast.lite");
                if (function22 != null) {
                    function22 = new v(function22);
                }
                aVar.a(i, charSequence, (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(function22, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* compiled from: DialogMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u000eJl\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006("}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/DialogMethod$Params;", "", "type", "", "title", "text", "leftButtonText", "leftButtonTextColor", "rightButtonText", "rightButtonTextColor", "cornerRadius", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;)V", "getCornerRadius", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getLeftButtonText", "()Ljava/lang/String;", "getLeftButtonTextColor", "getRightButtonText", "getRightButtonTextColor", "getText", "getTitle", "getType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;)Lcom/bytedance/android/live/browser/jsbridge/newmethods/DialogMethod$Params;", "equals", "", "other", "hashCode", "", "toString", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.u$a, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final /* data */ class Params {

        /* renamed from: a, reason: collision with root package name and from toString */
        @SerializedName("type")
        private final String type;

        /* renamed from: b, reason: collision with root package name and from toString */
        @SerializedName("title")
        private final String title;

        /* renamed from: c, reason: collision with root package name and from toString */
        @SerializedName("text")
        private final String text;

        /* renamed from: d, reason: from toString */
        @SerializedName("left_button_text")
        private final String leftButtonText;

        /* renamed from: e, reason: from toString */
        @SerializedName("left_button_text_color")
        private final String leftButtonTextColor;

        /* renamed from: f, reason: from toString */
        @SerializedName("right_button_text")
        private final String rightButtonText;

        /* renamed from: g, reason: from toString */
        @SerializedName("right_button_text_color")
        private final String rightButtonTextColor;

        /* renamed from: h, reason: from toString */
        @SerializedName("corner_radius")
        private final Float cornerRadius;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, Params.class)) {
                return false;
            }
            Params params = (Params) ZeusTransformUtils.preCheckCast(other, Params.class, "com.byted.broadcast.lite");
            return kotlin.jvm.internal.l.a(this.type, params.type) && kotlin.jvm.internal.l.a(this.title, params.title) && kotlin.jvm.internal.l.a(this.text, params.text) && kotlin.jvm.internal.l.a(this.leftButtonText, params.leftButtonText) && kotlin.jvm.internal.l.a(this.leftButtonTextColor, params.leftButtonTextColor) && kotlin.jvm.internal.l.a(this.rightButtonText, params.rightButtonText) && kotlin.jvm.internal.l.a(this.rightButtonTextColor, params.rightButtonTextColor) && kotlin.jvm.internal.l.a(this.cornerRadius, params.cornerRadius);
        }

        public int hashCode() {
            String str = this.type;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.title;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.text;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.leftButtonText;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.leftButtonTextColor;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.rightButtonText;
            int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.rightButtonTextColor;
            int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
            Float f = this.cornerRadius;
            return hashCode7 + (f != null ? f.hashCode() : 0);
        }

        public String toString() {
            return "Params(type=" + this.type + ", title=" + this.title + ", text=" + this.text + ", leftButtonText=" + this.leftButtonText + ", leftButtonTextColor=" + this.leftButtonTextColor + ", rightButtonText=" + this.rightButtonText + ", rightButtonTextColor=" + this.rightButtonTextColor + ", cornerRadius=" + this.cornerRadius + ")";
        }

        public final String getType() {
            return this.type;
        }

        /* renamed from: a, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: c, reason: from getter */
        public final String getLeftButtonText() {
            return this.leftButtonText;
        }

        /* renamed from: d, reason: from getter */
        public final String getLeftButtonTextColor() {
            return this.leftButtonTextColor;
        }

        /* renamed from: e, reason: from getter */
        public final String getRightButtonText() {
            return this.rightButtonText;
        }

        /* renamed from: f, reason: from getter */
        public final String getRightButtonTextColor() {
            return this.rightButtonTextColor;
        }

        /* renamed from: g, reason: from getter */
        public final Float getCornerRadius() {
            return this.cornerRadius;
        }
    }

    /* compiled from: DialogMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/DialogMethod$Result;", "", "code", "", "action", "", "(ILjava/lang/String;)V", "getAction", "()Ljava/lang/String;", "getCode", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.u$b, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final /* data */ class Result {

        /* renamed from: a, reason: collision with root package name and from toString */
        @SerializedName("code")
        private final int code;

        /* renamed from: b, reason: collision with root package name and from toString */
        @SerializedName("action")
        private final String action;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, Result.class)) {
                return false;
            }
            Result result = (Result) ZeusTransformUtils.preCheckCast(other, Result.class, "com.byted.broadcast.lite");
            return this.code == result.code && kotlin.jvm.internal.l.a(this.action, result.action);
        }

        public int hashCode() {
            int i = this.code * 31;
            String str = this.action;
            return i + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "Result(code=" + this.code + ", action=" + this.action + ")";
        }

        public Result(int i, String str) {
            kotlin.jvm.internal.l.d(str, "action");
            this.code = i;
            this.action = str;
        }
    }
}
