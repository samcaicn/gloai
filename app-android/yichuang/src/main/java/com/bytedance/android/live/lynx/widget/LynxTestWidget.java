package com.bytedance.android.live.lynx.widget;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.l;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: LynxTestWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001%B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\u0012\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J\b\u0010\u0015\u001a\u00020\rH\u0016J\b\u0010\u0016\u001a\u00020\u0011H\u0002J\b\u0010\u0017\u001a\u00020\u0011H\u0002J\"\u0010\u0018\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u001f\u0010\u001c\u001a\u00020\u00112\u0010\u0010\u001d\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001f\u0018\u00010\u001eH\u0016¢\u0006\u0002\u0010 J\u001f\u0010!\u001a\u00020\u00112\u0010\u0010\u001d\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001f\u0018\u00010\u001eH\u0016¢\u0006\u0002\u0010 J\b\u0010\"\u001a\u00020\u0011H\u0016J\b\u0010#\u001a\u00020\u0011H\u0002J\b\u0010$\u001a\u00020\u0011H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0018\u00010\tR\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/bytedance/android/live/lynx/widget/LynxTestWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "()V", "btnClearGecko", "Landroid/view/View;", "btnGetVersions", "btnScan", "btnUpdateGecko", "inputDialog", "Lcom/bytedance/android/live/lynx/widget/LynxTestWidget$InputDialog;", "lynxDialog", "Landroidx/fragment/app/DialogFragment;", "requestCode", "", "tvVersions", "Landroid/widget/TextView;", "clearGecko", "", "consume", "str", "", "getLayoutId", "getVersions", "input", "onActivityResult", "resultCode", "data", "Landroid/content/Intent;", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "scan", "updateGecko", "InputDialog", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LynxTestWidget extends LiveRecyclableWidget {
    private int a;
    private View b;
    private View c;
    private View d;
    private View e;
    private TextView f;
    private a g;
    private DialogFragment h;

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_lynx_widget_test, "layout", "ttlive_lynx_widget_test");
    }

    public void a(Object[] objArr) {
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.btn_scan, "id", "btn_scan"));
        findViewById.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        findViewById.setOnLongClickListener((View.OnLongClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnLongClickListener.class, "com.byted.broadcast.lite"));
        this.b = findViewById;
        View findViewById2 = findViewById(ZeusTransformUtils.mapRes(R.id.btn_clear_gecko, "id", "btn_clear_gecko"));
        findViewById2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        this.c = findViewById2;
        View findViewById3 = findViewById(ZeusTransformUtils.mapRes(R.id.btn_update_gecko, "id", "btn_update_gecko"));
        findViewById3.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        this.d = findViewById3;
        View findViewById4 = findViewById(ZeusTransformUtils.mapRes(R.id.btn_get_versions, "id", "btn_get_versions"));
        findViewById4.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new f(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        this.e = findViewById4;
        this.f = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_versions, "id", "tv_versions")), TextView.class, "com.byted.broadcast.lite");
    }

    /* compiled from: LynxTestWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/live/lynx/widget/LynxTestWidget$onInit$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LynxTestWidget.this.b();
        }
    }

    /* compiled from: LynxTestWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onLongClick", "com/bytedance/android/live/lynx/widget/LynxTestWidget$onInit$1$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements View.OnLongClickListener {
        c() {
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            LynxTestWidget.this.c();
            return true;
        }
    }

    /* compiled from: LynxTestWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/live/lynx/widget/LynxTestWidget$onInit$2$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LynxTestWidget.this.d();
        }
    }

    /* compiled from: LynxTestWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/live/lynx/widget/LynxTestWidget$onInit$3$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LynxTestWidget.this.e();
        }
    }

    /* compiled from: LynxTestWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/live/lynx/widget/LynxTestWidget$onInit$4$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LynxTestWidget.this.f();
        }
    }

    public void b(Object[] objArr) {
        this.a++;
        this.contentView.setBackgroundColor(Color.parseColor("#00000000"));
    }

    public void a_() {
        a aVar = this.g;
        if (aVar != null) {
            aVar.dismiss();
        }
        DialogFragment dialogFragment = this.h;
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        String stringExtra;
        if (requestCode != this.a || data == null || (stringExtra = data.getStringExtra(IHostAction.BUNDLE_URL)) == null) {
            return;
        }
        a(stringExtra);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        Context context = this.context;
        l.b(context, "context");
        a aVar = new a(this, context);
        aVar.show();
        this.g = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        ZeusTransformUtils.startActivityForResult(this, ((IHostAction) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostAction.class), IHostAction.class, "com.byted.broadcast.lite")).getScanQRIntent(this.context), this.a, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        ((IHostAction) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostAction.class), IHostAction.class, "com.byted.broadcast.lite")).clearGeckoFiles();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        ((IHostAction) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostAction.class), IHostAction.class, "com.byted.broadcast.lite")).updateGeckoForAll();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        TextView textView = this.f;
        if (textView != null) {
            IService a2 = com.bytedance.android.live.m.e.a(IHostAction.class);
            l.b(a2, "ServiceManager.getService(IHostAction::class.java)");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(((IHostAction) ZeusTransformUtils.preCheckCast(a2, IHostAction.class, "com.byted.broadcast.lite")).getGeckoVersionsString(), CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        if (str != null) {
            if (!(n.b(str, "http", false, 2, (Object) null) || n.b(str, "https", false, 2, (Object) null) || !((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).actionHandler().handle(this.context, str))) {
                str = null;
            }
            if (str != null) {
                if (n.b(str, "sslocal://lynxview?", false, 2, (Object) null)) {
                    str = Uri.parse(str).getQueryParameter("compile_path");
                }
                String str2 = str;
                if (str2 != null) {
                    com.bytedance.android.live.browser.webview.b.d a2 = IBrowserService.b.a((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite"), str2, (String) null, (JSONObject) null, 4, (Object) null).a();
                    LiveDialogFragment.Companion companion = LiveDialogFragment.INSTANCE;
                    Context context = this.context;
                    if (context == null) {
                        throw new u("null cannot be cast to non-null type android.support.v4.app.FragmentActivity");
                    }
                    companion.a((FragmentActivity) ZeusTransformUtils.preCheckCast(context, FragmentActivity.class, "com.byted.broadcast.lite"), (DialogFragment) ZeusTransformUtils.preCheckCast(a2, DialogFragment.class, "com.byted.broadcast.lite"));
                    this.h = (DialogFragment) ZeusTransformUtils.preCheckCast(a2, DialogFragment.class, "com.byted.broadcast.lite");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LynxTestWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/lynx/widget/LynxTestWidget$InputDialog;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "(Lcom/bytedance/android/live/lynx/widget/LynxTestWidget;Landroid/content/Context;)V", "editText", "Landroid/widget/EditText;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public final class a extends Dialog {
        final /* synthetic */ LynxTestWidget a;
        private EditText b;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public a(com.bytedance.android.live.lynx.widget.LynxTestWidget r3, android.content.Context r4) {
            /*
                r2 = this;
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                android.content.Context r4 = (android.content.Context) r4
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.d(r4, r0)
                r2.a = r3
                r2.<init>(r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.lynx.widget.LynxTestWidget.a.<init>(com.bytedance.android.live.lynx.widget.LynxTestWidget, android.content.Context):void");
        }

        @Override // android.app.Dialog
        public void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            LinearLayout linearLayout = new LinearLayout((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            linearLayout.setOrientation(1);
            EditText editText = new EditText((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(linearLayout.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            this.b = editText;
            linearLayout.addView((View) ZeusTransformUtils.preCheckCast(editText, View.class, "com.byted.broadcast.lite"));
            Button button = new Button((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(linearLayout.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            button.setText(ZeusTransformUtils.mapRes(R.string.ttlive_confirm, "string", "ttlive_confirm"));
            button.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new ViewOnClickListenerC0014a(), View.OnClickListener.class, "com.byted.broadcast.lite"));
            linearLayout.addView((View) ZeusTransformUtils.preCheckCast(button, View.class, "com.byted.broadcast.lite"));
            setContentView((View) ZeusTransformUtils.preCheckCast(linearLayout, View.class, "com.byted.broadcast.lite"));
        }

        /* compiled from: LynxTestWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/live/lynx/widget/LynxTestWidget$InputDialog$onCreate$1$2$1", "com/bytedance/android/live/lynx/widget/LynxTestWidget$InputDialog$$special$$inlined$apply$lambda$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.widget.LynxTestWidget$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class ViewOnClickListenerC0014a implements View.OnClickListener {
            ViewOnClickListenerC0014a() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Editable text;
                LynxTestWidget lynxTestWidget = a.this.a;
                EditText editText = a.this.b;
                lynxTestWidget.a((editText == null || (text = editText.getText()) == null) ? null : text.toString());
                a.this.dismiss();
            }
        }
    }
}
