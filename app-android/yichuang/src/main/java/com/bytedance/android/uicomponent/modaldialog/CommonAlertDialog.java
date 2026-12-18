package com.bytedance.android.uicomponent.modaldialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.uicomponent.modaldialog.viewbuilder.ActionViewBuilder;
import com.bytedance.android.uicomponent.modaldialog.viewbuilder.DefaultActionViewBuilder;
import com.bytedance.android.uicomponent.modaldialog.viewbuilder.StrongGuideActionViewBuilder;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: CommonAlertDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\b\u0016\u0018\u0000 \u00172\u00020\u0001:\u0002\u0016\u0017B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0014J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0012\u0010\u000f\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014J\b\u0010\u0012\u001a\u00020\rH\u0016J\u0010\u0010\u0013\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015R\u0010\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0004\n\u0002\b\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/uicomponent/modaldialog/CommonAlertDialog;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "mBuilder", "Lcom/bytedance/android/uicomponent/modaldialog/CommonAlertDialog$Builder;", "(Landroid/content/Context;Lcom/bytedance/android/uicomponent/modaldialog/CommonAlertDialog$Builder;)V", "WIDTH", "", "WIDTH$1", "view", "Landroid/view/View;", "buildActionView", "", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "show", "updateFirstActionText", FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.TEXT_MODEL, "", "Builder", "Companion", "uicomponent_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class CommonAlertDialog extends Dialog {
    public static final b a = new b(null);
    private final int b;
    private View c;
    private final a d;

    private CommonAlertDialog(Context context, a aVar) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ZeusTransformUtils.mapRes(R.style.uicomponent_custom_dialog, "style", "uicomponent_custom_dialog"));
        this.d = aVar;
        this.b = 280;
    }

    public /* synthetic */ CommonAlertDialog(Context context, a aVar, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), aVar);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), this.d.getI(), (ViewGroup) null, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(inflate, "LayoutInflater.from(cont…(mBuilder.layoutId, null)");
        this.c = inflate;
        if (inflate == null) {
            l.c("view");
        }
        setContentView(inflate);
        setCancelable(this.d.getF());
        setCanceledOnTouchOutside(this.d.getG());
        View view = this.c;
        if (view == null) {
            l.c("view");
        }
        b(view);
    }

    private final void b(View view) {
        Float k = this.d.getK();
        if (k != null) {
            float floatValue = ((Number) ZeusTransformUtils.preCheckCast(k, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue();
            LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.content_container, "id", "content_container")), LinearLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(linearLayout, "view.content_container");
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            if (layoutParams == null) {
                throw new u("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            }
            ((LinearLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, LinearLayout.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).topMargin = (int) com.bytedance.android.uicomponent.b_.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), floatValue);
        }
        if (this.d.getC() != null) {
            View c = this.d.getC();
            if (c != null) {
                ((LinearLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.content_container, "id", "content_container")), LinearLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).removeAllViews();
                if (c.getParent() != null) {
                    ViewParent parent = c.getParent();
                    if (!ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
                        parent = null;
                    }
                    ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (viewGroup != null) {
                        viewGroup.removeView(c);
                    }
                }
                ((LinearLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.content_container, "id", "content_container")), LinearLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).addView(c);
            }
        } else {
            String a2 = this.d.getA();
            if (a2 != null) {
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.title, "id", AppConstants.BUNDLE_TITLE)), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(textView, "view.title");
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            String b2 = this.d.getB();
            if (b2 != null) {
                TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.content, "id", "content")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(textView2, "view.content");
                textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(b2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
        a(view);
        if (this.d.getL()) {
            return;
        }
        View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.divider, "id", "divider"));
        l.b(findViewById, "view.divider");
        findViewById.setVisibility(4);
    }

    public void a(View view) {
        l.d(view, "view");
        List<Action> d = this.d.d();
        if (d != null) {
            ActionViewBuilder j = this.d.getJ();
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(context, "context");
            j.a(context, this, view, d);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        try {
            super.show();
            if (getWindow() != null) {
                Window window = getWindow();
                l.b(window, "window");
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = (int) com.bytedance.android.uicomponent.b_.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.b);
                attributes.height = -2;
                attributes.gravity = 17;
                Window window2 = getWindow();
                l.b(window2, "window");
                window2.setAttributes(attributes);
            }
        } catch (Throwable unused) {
        }
    }

    /* compiled from: CommonAlertDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u00102\u001a\u00020\u00002\u000e\u00103\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006J\u000e\u00104\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fJ\u000e\u00105\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u000fJ\u0010\u00106\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015J\u000e\u0010\u001d\u001a\u00020\u00002\u0006\u00107\u001a\u00020\u001aJ\u0010\u00108\u001a\u00020\u00002\b\u00109\u001a\u0004\u0018\u00010 J\u000e\u0010:\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\u000fJ\u000e\u0010;\u001a\u00020\u00002\u0006\u0010<\u001a\u00020\u000fJ\u000e\u0010=\u001a\u00020\u00002\u0006\u0010.\u001a\u00020\u000fJ\u0010\u0010>\u001a\u00020\u00002\b\u00100\u001a\u0004\u0018\u00010\u0015J\u0006\u0010?\u001a\u00020@R.\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\"\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0005\u001a\u0004\u0018\u00010\u0015@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\u0005\u001a\u0004\u0018\u00010 @BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u001e\u0010$\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0012R\u001e\u0010'\u001a\u00020&2\u0006\u0010\u0005\u001a\u00020&@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010*\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0012\"\u0004\b,\u0010-R\u001e\u0010.\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0012R\"\u00100\u001a\u0004\u0018\u00010\u00152\b\u0010\u0005\u001a\u0004\u0018\u00010\u0015@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0018¨\u0006A"}, d2 = {"Lcom/bytedance/android/uicomponent/modaldialog/CommonAlertDialog$Builder;", "", "mContext", "Landroid/content/Context;", "(Landroid/content/Context;)V", "<set-?>", "", "Lcom/bytedance/android/uicomponent/modaldialog/Action;", "actionList", "getActionList", "()Ljava/util/List;", "Lcom/bytedance/android/uicomponent/modaldialog/viewbuilder/ActionViewBuilder;", "actionViewBuilder", "getActionViewBuilder", "()Lcom/bytedance/android/uicomponent/modaldialog/viewbuilder/ActionViewBuilder;", "", "cancelable", "getCancelable", "()Z", "canceledOnTouchOutside", "getCanceledOnTouchOutside", "", "content", "getContent", "()Ljava/lang/String;", "contentMarginTop", "", "getContentMarginTop", "()Ljava/lang/Float;", "setContentMarginTop", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "Landroid/view/View;", "customView", "getCustomView", "()Landroid/view/View;", "hasMainAction", "getHasMainAction", "", "layoutId", "getLayoutId", "()I", "showDivider", "getShowDivider", "setShowDivider", "(Z)V", "strongGuide", "getStrongGuide", AppConstants.BUNDLE_TITLE, "getTitle", "setActionList", "list", "setCancelable", "setCanceledOnTouchOutside", "setContent", "marginInDip", "setCustomView", "view", "setHasMainAction", "setShowDividerAboveAction", "isShow", "setStrongGuide", "setTitle", "show", "Lcom/bytedance/android/uicomponent/modaldialog/CommonAlertDialog;", "uicomponent_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.uicomponent.a.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private String a;
        private String b;
        private View c;
        private List<Action> d;
        private boolean e;
        private boolean f;
        private boolean g;
        private boolean h;
        private int i;
        private ActionViewBuilder j;
        private Float k;
        private boolean l;
        private final Context m;

        public a(Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(context2, "mContext");
            this.m = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.e = true;
            this.f = true;
            this.g = true;
            this.i = ZeusTransformUtils.mapRes(R.layout.uicomponent_common_alert_dialog, "layout", "uicomponent_common_alert_dialog");
            this.j = (ActionViewBuilder) ZeusTransformUtils.preCheckCast(new DefaultActionViewBuilder(), ActionViewBuilder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.l = true;
        }

        /* renamed from: a, reason: from getter */
        public final String getA() {
            return this.a;
        }

        /* renamed from: b, reason: from getter */
        public final String getB() {
            return this.b;
        }

        /* renamed from: c, reason: from getter */
        public final View getC() {
            return this.c;
        }

        public final List<Action> d() {
            return this.d;
        }

        /* renamed from: e, reason: from getter */
        public final boolean getF() {
            return this.f;
        }

        /* renamed from: f, reason: from getter */
        public final boolean getG() {
            return this.g;
        }

        /* renamed from: g, reason: from getter */
        public final int getI() {
            return this.i;
        }

        /* renamed from: h, reason: from getter */
        public final ActionViewBuilder getJ() {
            return this.j;
        }

        /* renamed from: i, reason: from getter */
        public final Float getK() {
            return this.k;
        }

        /* renamed from: j, reason: from getter */
        public final boolean getL() {
            return this.l;
        }

        public final a a(String str) {
            this.a = str;
            return this;
        }

        public final a b(String str) {
            this.b = str;
            return this;
        }

        public final a a(View view) {
            this.c = view;
            return this;
        }

        public final a a(List<Action> list) {
            this.d = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public final a a(boolean z) {
            this.f = z;
            return this;
        }

        public final a b(boolean z) {
            this.g = z;
            return this;
        }

        public final a c(boolean z) {
            this.h = z;
            return this;
        }

        public final CommonAlertDialog k() {
            if (this.h) {
                this.i = ZeusTransformUtils.mapRes(R.layout.uicomponent_strong_guide_common_alert_dialog, "layout", "uicomponent_strong_guide_common_alert_dialog");
                this.j = (ActionViewBuilder) ZeusTransformUtils.preCheckCast(new StrongGuideActionViewBuilder(), ActionViewBuilder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            CommonAlertDialog commonAlertDialog = new CommonAlertDialog(this.m, this, null);
            commonAlertDialog.show();
            return commonAlertDialog;
        }
    }

    /* compiled from: CommonAlertDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/uicomponent/modaldialog/CommonAlertDialog$Companion;", "", "()V", "WIDTH", "", "uicomponent_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.uicomponent.a.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(g gVar) {
            this();
        }
    }
}
