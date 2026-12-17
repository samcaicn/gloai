package com.bytedance.android.livesdk.widget;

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
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: LiveAlertDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u000eB\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0014J\b\u0010\r\u001a\u00020\nH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/widget/LiveAlertDialog;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "mBuilder", "Lcom/bytedance/android/livesdk/widget/LiveAlertDialog$Builder;", "(Landroid/content/Context;Lcom/bytedance/android/livesdk/widget/LiveAlertDialog$Builder;)V", "WIDTH", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "show", "Builder", "liveutility_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.widget.LiveAlertDialog, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveAlertDialog extends Dialog {
    private final int a;
    private final a b;

    private LiveAlertDialog(Context context, a aVar) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ZeusTransformUtils.mapRes(R.style.ttlive_live_dialog, "style", "ttlive_live_dialog"));
        this.b = aVar;
        this.a = 280;
    }

    public /* synthetic */ LiveAlertDialog(Context context, a aVar, kotlin.jvm.internal.g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), aVar);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_alert, "layout", "ttlive_dialog_alert"), (ViewGroup) null, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        setContentView(inflate);
        setCancelable(false);
        kotlin.jvm.internal.l.b(inflate, "view");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.title, "id", AppConstants.BUNDLE_TITLE)), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.b(textView, "view.title");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(this.b.getA(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.btn_left, "id", "btn_left")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.b(textView2, "view.btn_left");
        textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(this.b.getC(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.btn_right, "id", "btn_right")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.b(textView3, "view.btn_right");
        textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(this.b.getE(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        ((TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.btn_left, "id", "btn_left")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        ((TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.btn_right, "id", "btn_right")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: LiveAlertDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.widget.LiveAlertDialog$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DialogInterface.OnClickListener b = LiveAlertDialog.this.b.getB();
            if (b != null) {
                b.onClick((DialogInterface) ZeusTransformUtils.preCheckCast(LiveAlertDialog.this, DialogInterface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0);
            }
        }
    }

    /* compiled from: LiveAlertDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.widget.LiveAlertDialog$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DialogInterface.OnClickListener d = LiveAlertDialog.this.b.getD();
            if (d != null) {
                d.onClick((DialogInterface) ZeusTransformUtils.preCheckCast(LiveAlertDialog.this, DialogInterface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 1);
            }
        }
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        if (getWindow() != null) {
            Window window = getWindow();
            kotlin.jvm.internal.l.b(window, "window");
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a);
            attributes.height = -2;
            attributes.gravity = 17;
            Window window2 = getWindow();
            kotlin.jvm.internal.l.b(window2, "window");
            window2.setAttributes(attributes);
        }
    }

    /* compiled from: LiveAlertDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0006J\u0018\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0006J\u0010\u0010 \u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010\fJ\u0006\u0010\"\u001a\u00020#R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u0019\u0010\u0010¨\u0006$"}, d2 = {"Lcom/bytedance/android/livesdk/widget/LiveAlertDialog$Builder;", "", "mContext", "Landroid/content/Context;", "(Landroid/content/Context;)V", "mLeftClickListener", "Landroid/content/DialogInterface$OnClickListener;", "getMLeftClickListener", "()Landroid/content/DialogInterface$OnClickListener;", "setMLeftClickListener", "(Landroid/content/DialogInterface$OnClickListener;)V", "mLeftText", "", "getMLeftText", "()Ljava/lang/String;", "setMLeftText", "(Ljava/lang/String;)V", "mRightClickListener", "getMRightClickListener", "setMRightClickListener", "mRightText", "getMRightText", "setMRightText", "mTitle", "getMTitle", "setMTitle", "setLeftClickListener", "leftText", "leftClickListener", "setRightClickListener", "rightText", "rightClickListener", "setTitle", AppConstants.BUNDLE_TITLE, "show", "Lcom/bytedance/android/livesdk/widget/LiveAlertDialog;", "liveutility_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.widget.LiveAlertDialog$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private String a;
        private DialogInterface.OnClickListener b;
        private String c;
        private DialogInterface.OnClickListener d;
        private String e;
        private final Context LiveAlertDialog;

        public a(Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.d(context2, "mContext");
            this.LiveAlertDialog = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        /* renamed from: a, reason: from getter */
        public final String getA() {
            return this.a;
        }

        public final void a(String str) {
            this.a = str;
        }

        public final void a(DialogInterface.OnClickListener onClickListener) {
            this.b = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        /* renamed from: b, reason: from getter */
        public final DialogInterface.OnClickListener getB() {
            return this.b;
        }

        public final void b(String str) {
            this.c = str;
        }

        /* renamed from: c, reason: from getter */
        public final String getC() {
            return this.c;
        }

        public final void b(DialogInterface.OnClickListener onClickListener) {
            this.d = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        /* renamed from: d, reason: from getter */
        public final DialogInterface.OnClickListener getD() {
            return this.d;
        }

        public final void c(String str) {
            this.e = str;
        }

        /* renamed from: e, reason: from getter */
        public final String getE() {
            return this.e;
        }

        public final a d(String str) {
            this.a = str;
            return this;
        }

        public final a a(String str, DialogInterface.OnClickListener onClickListener) {
            DialogInterface.OnClickListener onClickListener2 = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.d(str, "leftText");
            this.b = onClickListener2;
            this.c = str;
            return this;
        }

        public final a b(String str, DialogInterface.OnClickListener onClickListener) {
            DialogInterface.OnClickListener onClickListener2 = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.d(str, "rightText");
            this.d = onClickListener2;
            this.e = str;
            return this;
        }

        public final LiveAlertDialog LiveAlertDialog() {
            LiveAlertDialog liveAlertDialog = new LiveAlertDialog(this.LiveAlertDialog, this, null);
            liveAlertDialog.show();
            return liveAlertDialog;
        }
    }
}
