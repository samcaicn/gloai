package com.bytedance.android.livesdk.broadcast.lottery.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.m;
import kotlin.u;

/* compiled from: BroadcastInputDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001BR\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012#\u0010\n\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u000b¢\u0006\u0002\u0010\u0010J\b\u0010\u001f\u001a\u00020 H\u0002J\b\u0010!\u001a\u00020 H\u0016J\u0012\u0010\"\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010$H\u0014J\b\u0010%\u001a\u00020 H\u0014R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0018\u0010\u0014R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u001a\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\n\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/lottery/dialog/BroadcastInputDialog;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "inputType", "", "hint", "", "content", "maxLength", "onConfirm", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "input", "", "(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;ILkotlin/jvm/functions/Function1;)V", "clearBtn", "Landroid/view/View;", "getClearBtn", "()Landroid/view/View;", "clearBtn$delegate", "Lkotlin/Lazy;", "confirmBtn", "getConfirmBtn", "confirmBtn$delegate", "inputView", "Landroid/widget/EditText;", "getInputView", "()Landroid/widget/EditText;", "inputView$delegate", "confirm", "", "dismiss", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onStart", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class BroadcastInputDialog extends Dialog {
    private final kotlin.g a;
    private final kotlin.g b;
    private final kotlin.g c;
    private final int d;
    private final String e;
    private final String f;
    private final int g;
    private final Function1<String, Boolean> h;

    /* JADX INFO: Access modifiers changed from: private */
    public final EditText a() {
        return (EditText) ZeusTransformUtils.preCheckCast(this.a.a(), EditText.class, "com.byted.broadcast.lite");
    }

    private final View b() {
        return (View) ZeusTransformUtils.preCheckCast(this.b.a(), View.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View c() {
        return (View) ZeusTransformUtils.preCheckCast(this.c.a(), View.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BroadcastInputDialog(android.content.Context r5, int r6, java.lang.String r7, java.lang.String r8, int r9, kotlin.jvm.functions.Function1<? super java.lang.String, java.lang.Boolean> r10) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            java.lang.Class<kotlin.jvm.functions.Function1> r0 = kotlin.jvm.functions.Function1.class
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r10, r0, r1)
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r5, r0)
            java.lang.String r0 = "hint"
            kotlin.jvm.internal.l.d(r7, r0)
            java.lang.String r0 = "content"
            kotlin.jvm.internal.l.d(r8, r0)
            java.lang.String r0 = "onConfirm"
            kotlin.jvm.internal.l.d(r10, r0)
            int r0 = com.byted.broadcast.lite.R.style.ttlive_dislike_bottom_dialog_no_dim
            java.lang.String r2 = "style"
            java.lang.String r3 = "ttlive_dislike_bottom_dialog_no_dim"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r2, r3)
            r4.<init>(r5, r0)
            r4.d = r6
            r4.e = r7
            r4.f = r8
            r4.g = r9
            r4.h = r10
            com.bytedance.android.livesdk.broadcast.d.a_.b$c r5 = new com.bytedance.android.livesdk.broadcast.d.a_.b$c
            r5.<init>()
            java.lang.Class<kotlin.jvm.functions.Function0> r6 = kotlin.jvm.functions.Function0.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r1)
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            kotlin.g r5 = kotlin.h.a(r5)
            r4.a = r5
            com.bytedance.android.livesdk.broadcast.d.a_.b$b r5 = new com.bytedance.android.livesdk.broadcast.d.a_.b$b
            r5.<init>()
            java.lang.Class<kotlin.jvm.functions.Function0> r6 = kotlin.jvm.functions.Function0.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r1)
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            kotlin.g r5 = kotlin.h.a(r5)
            r4.b = r5
            com.bytedance.android.livesdk.broadcast.d.a_.b$a r5 = new com.bytedance.android.livesdk.broadcast.d.a_.b$a
            r5.<init>()
            java.lang.Class<kotlin.jvm.functions.Function0> r6 = kotlin.jvm.functions.Function0.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r1)
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            kotlin.g r5 = kotlin.h.a(r5)
            r4.c = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.lottery.dialog.BroadcastInputDialog.<init>(android.content.Context, int, java.lang.String, java.lang.String, int, kotlin.jvm.functions.Function1):void");
    }

    /* compiled from: BroadcastInputDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/widget/EditText;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends m implements Function0<EditText> {
        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final EditText invoke() {
            return (EditText) ZeusTransformUtils.preCheckCast(BroadcastInputDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.input, "id", "input")), EditText.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: BroadcastInputDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/view/View;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function0<View> {
        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final View invoke() {
            return BroadcastInputDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.confirm, "id", "confirm"));
        }
    }

    /* compiled from: BroadcastInputDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/view/View;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a extends m implements Function0<View> {
        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final View invoke() {
            return BroadcastInputDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.clear, "id", "clear"));
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(ZeusTransformUtils.mapRes(R.layout.ttlive_layout_broadcast_input_dialog, "layout", "ttlive_layout_broadcast_input_dialog"));
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setLayout(-1, -2);
        }
        a().setInputType(this.d);
        a().setHint((CharSequence) ZeusTransformUtils.preCheckCast(this.e, CharSequence.class, "com.byted.broadcast.lite"));
        a().addTextChangedListener((TextWatcher) ZeusTransformUtils.preCheckCast(new d(), TextWatcher.class, "com.byted.broadcast.lite"));
        a().setText((CharSequence) ZeusTransformUtils.preCheckCast(this.f, CharSequence.class, "com.byted.broadcast.lite"));
        a().setFilters(new InputFilter[]{(InputFilter) ZeusTransformUtils.preCheckCast(new InputFilter.LengthFilter(this.g), InputFilter.class, "com.byted.broadcast.lite")});
        b().setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        c().setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new f(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: BroadcastInputDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"com/bytedance/android/livesdk/broadcast/lottery/dialog/BroadcastInputDialog$onCreate$2", "Landroid/text/TextWatcher;", "afterTextChanged", "", "s", "Landroid/text/Editable;", "beforeTextChanged", "", "start", "", "count", "after", "onTextChanged", "before", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }

        d() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast((Editable) ZeusTransformUtils.wrapperContextForParams(s, Editable.class, "com.byted.broadcast.lite"), CharSequence.class, "com.byted.broadcast.lite");
            if (charSequence == null || charSequence.length() == 0) {
                ay.a(BroadcastInputDialog.this.c());
            } else {
                ay.c(BroadcastInputDialog.this.c());
            }
        }
    }

    /* compiled from: BroadcastInputDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BroadcastInputDialog.this.d();
        }
    }

    /* compiled from: BroadcastInputDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.b$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BroadcastInputDialog.this.a().setText((CharSequence) ZeusTransformUtils.preCheckCast("", CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        a().postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new g(), Runnable.class, "com.byted.broadcast.lite"), 150L);
    }

    /* compiled from: BroadcastInputDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.b$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            BroadcastInputDialog.this.a().requestFocus();
            EditText a = BroadcastInputDialog.this.a();
            Editable text = BroadcastInputDialog.this.a().getText();
            a.setSelection(text != null ? text.length() : 0);
            Object systemService = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(BroadcastInputDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSystemService("input_method");
            if (systemService != null) {
                ((InputMethodManager) ZeusTransformUtils.preCheckCast(systemService, InputMethodManager.class, "com.byted.broadcast.lite")).showSoftInput((View) ZeusTransformUtils.preCheckCast(BroadcastInputDialog.this.a(), View.class, "com.byted.broadcast.lite"), 1);
                return;
            }
            throw new u("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        Function1<String, Boolean> function1 = this.h;
        Editable text = a().getText();
        if (((Boolean) ZeusTransformUtils.preCheckCast(function1.invoke(text != null ? text.toString() : null), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            dismiss();
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Object systemService = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSystemService("input_method");
        if (systemService == null) {
            throw new u("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        }
        ((InputMethodManager) ZeusTransformUtils.preCheckCast(systemService, InputMethodManager.class, "com.byted.broadcast.lite")).hideSoftInputFromWindow(a().getWindowToken(), 0);
        super.dismiss();
    }
}
