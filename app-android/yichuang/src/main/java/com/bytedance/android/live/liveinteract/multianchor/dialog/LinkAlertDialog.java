package com.bytedance.android.live.liveinteract.multianchor.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.utils.bs;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LinkAlertDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u000eB\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0014J\b\u0010\r\u001a\u00020\nH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/dialog/LinkAlertDialog;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "mBuilder", "Lcom/bytedance/android/live/liveinteract/multianchor/dialog/LinkAlertDialog$Builder;", "(Landroid/content/Context;Lcom/bytedance/android/live/liveinteract/multianchor/dialog/LinkAlertDialog$Builder;)V", "WIDTH", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "show", "Builder", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.MultiAnchorServiceContext.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LinkAlertDialog extends Dialog {

    /* renamed from: a, reason: collision with root package name */
    private final int f5577a;

    /* renamed from: b, reason: collision with root package name */
    private final a f5578b;

    private LinkAlertDialog(Context context, a aVar) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.style.ttlive_live_dialog, "style", "ttlive_live_dialog"));
        this.f5578b = aVar;
        this.f5577a = 280;
    }

    public /* synthetic */ LinkAlertDialog(Context context, a aVar, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), aVar);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_link_alert, "layout", "ttlive_dialog_link_alert"), (ViewGroup) null, "com.byted.broadcast.lite");
        setContentView(inflate);
        setCancelable(false);
        l.b(inflate, "view");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.title, "id", "title")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView, "view.title");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(this.f5578b.getF5579a(), CharSequence.class, "com.byted.broadcast.lite"));
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.message, "id", "message")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView2, "view.message");
        textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(this.f5578b.getF5580b(), CharSequence.class, "com.byted.broadcast.lite"));
        TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.btn_left, "id", "btn_left")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView3, "view.btn_left");
        textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(this.f5578b.getD(), CharSequence.class, "com.byted.broadcast.lite"));
        TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.btn_right, "id", "btn_right")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView4, "view.btn_right");
        textView4.setText((CharSequence) ZeusTransformUtils.preCheckCast(this.f5578b.getF(), CharSequence.class, "com.byted.broadcast.lite"));
        ((TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.btn_left, "id", "btn_left")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.btn_right, "id", "btn_right")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LinkAlertDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.MultiAnchorServiceContext.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DialogInterface.OnClickListener f5581c = LinkAlertDialog.this.f5578b.getF5581c();
            if (f5581c != null) {
                f5581c.onClick((DialogInterface) ZeusTransformUtils.preCheckCast(LinkAlertDialog.this, DialogInterface.class, "com.byted.broadcast.lite"), 0);
            }
        }
    }

    /* compiled from: LinkAlertDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.MultiAnchorServiceContext.e$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DialogInterface.OnClickListener e = LinkAlertDialog.this.f5578b.getE();
            if (e != null) {
                e.onClick((DialogInterface) ZeusTransformUtils.preCheckCast(LinkAlertDialog.this, DialogInterface.class, "com.byted.broadcast.lite"), 1);
            }
        }
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        if (getWindow() != null) {
            Window window = getWindow();
            l.b(window, "window");
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.f5577a);
            attributes.height = -2;
            attributes.gravity = 17;
            Window window2 = getWindow();
            l.b(window2, "window");
            window2.setAttributes(attributes);
        }
    }

    /* compiled from: LinkAlertDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u001d\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0006J\u0010\u0010 \u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010\fJ\u001a\u0010\"\u001a\u00020\u00002\b\u0010#\u001a\u0004\u0018\u00010\f2\b\u0010$\u001a\u0004\u0018\u00010\u0006J\u0010\u0010%\u001a\u00020\u00002\b\u0010&\u001a\u0004\u0018\u00010\fJ\u0006\u0010'\u001a\u00020(R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\nR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u0019\u0010\u0010R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010¨\u0006)"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/dialog/LinkAlertDialog$Builder;", "", "mContext", "Landroid/content/Context;", "(Landroid/content/Context;)V", "mLeftClickListener", "Landroid/content/DialogInterface$OnClickListener;", "getMLeftClickListener", "()Landroid/content/DialogInterface$OnClickListener;", "setMLeftClickListener", "(Landroid/content/DialogInterface$OnClickListener;)V", "mLeftText", "", "getMLeftText", "()Ljava/lang/String;", "setMLeftText", "(Ljava/lang/String;)V", "mMessage", "getMMessage", "setMMessage", "mRightClickListener", "getMRightClickListener", "setMRightClickListener", "mRightText", "getMRightText", "setMRightText", "mTitle", "getMTitle", "setMTitle", "setLeftClickListener", "leftText", "leftClickListener", "setMessage", "message", "setRightClickListener", "rightText", "rightClickListener", "setTitle", "title", "show", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.MultiAnchorServiceContext.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private String f5579a;

        /* renamed from: b, reason: collision with root package name */
        private String f5580b;

        /* renamed from: c, reason: collision with root package name */
        private DialogInterface.OnClickListener f5581c;
        private String d;
        private DialogInterface.OnClickListener e;
        private String f;
        private final Context g;

        public a(Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            l.d(context2, "mContext");
            this.g = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        }

        /* renamed from: a, reason: from getter */
        public final String getF5579a() {
            return this.f5579a;
        }

        /* renamed from: b, reason: from getter */
        public final String getF5580b() {
            return this.f5580b;
        }

        /* renamed from: c, reason: from getter */
        public final DialogInterface.OnClickListener getF5581c() {
            return this.f5581c;
        }

        /* renamed from: d, reason: from getter */
        public final String getD() {
            return this.d;
        }

        /* renamed from: e, reason: from getter */
        public final DialogInterface.OnClickListener getE() {
            return this.e;
        }

        /* renamed from: f, reason: from getter */
        public final String getF() {
            return this.f;
        }

        public final a a(String str) {
            this.f5579a = str;
            return this;
        }

        public final a b(String str) {
            this.f5580b = str;
            return this;
        }

        public final a a(String str, DialogInterface.OnClickListener onClickListener) {
            this.f5581c = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
            this.d = str;
            return this;
        }

        public final a b(String str, DialogInterface.OnClickListener onClickListener) {
            this.e = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
            this.f = str;
            return this;
        }

        public final void g() {
            new LinkAlertDialog(this.g, this, null).show();
        }
    }
}
