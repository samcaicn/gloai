package com.bytedance.android.uicomponent.modaldialog.viewbuilder;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.uicomponent.modaldialog.Action;
import com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.l;

/* compiled from: DefaultActionViewBuilder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J.\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002J.\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002J.\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016J\u0018\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0011H\u0002J\u0018\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0011H\u0002¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/uicomponent/modaldialog/viewbuilder/DefaultActionViewBuilder;", "Lcom/bytedance/android/uicomponent/modaldialog/viewbuilder/ActionViewBuilder;", "()V", "addHorizonActionView", "", "context", "Landroid/content/Context;", "dialog", "Lcom/bytedance/android/uicomponent/modaldialog/CommonAlertDialog;", "view", "Landroid/view/View;", "list", "", "Lcom/bytedance/android/uicomponent/modaldialog/Action;", "addVerticalActionView", "buildActionView", "commonConfigForVerticalAction", "Landroid/widget/TextView;", "setForceTypeface", "action", "textView", "uicomponent_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.uicomponent.modaldialog.Action.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class DefaultActionViewBuilder implements ActionViewBuilder {
    @Override // com.bytedance.android.uicomponent.modaldialog.viewbuilder.ActionViewBuilder
    public void a(Context context, CommonAlertDialog commonAlertDialog, View view, List<Action> list) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List<Action> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(context2, "context");
        l.d(commonAlertDialog, "dialog");
        l.d(view, "view");
        l.d(list2, "list");
        if (list2.isEmpty()) {
            return;
        }
        if (list2.size() == 2) {
            b(context2, commonAlertDialog, view, list2);
        } else {
            c(context2, commonAlertDialog, view, list2);
        }
    }

    private final void b(Context context, CommonAlertDialog commonAlertDialog, View view, List<Action> list) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.action_container, "id", "action_container")), LinearLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(linearLayout, "view.action_container");
        linearLayout.setOrientation(0);
        TextView textView = new TextView(context2);
        textView.setTextAppearance(context2, ZeusTransformUtils.mapRes(R.style.uicomponent_common_alert_dialog_normal_action, "style", "uicomponent_common_alert_dialog_normal_action"));
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(((Action) ZeusTransformUtils.preCheckCast(list2.get(0), Action.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        textView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new a(list2, commonAlertDialog), View.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        textView.setGravity(17);
        ((LinearLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.action_container, "id", "action_container")), LinearLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).addView((View) ZeusTransformUtils.preCheckCast(textView, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        View view2 = new View(context2);
        view2.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new LinearLayout.LayoutParams((int) Math.floor(ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDimension(ZeusTransformUtils.mapRes(R.dimen.uicomponent_common_alert_dialog_action_divider_width, "dimen", "uicomponent_common_alert_dialog_action_divider_width")) + 0.5d), (int) ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDimension(ZeusTransformUtils.mapRes(R.dimen.uicomponent_common_alert_dialog_action_height, "dimen", "uicomponent_common_alert_dialog_action_height"))), ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        view2.setBackgroundColor(ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getColor(ZeusTransformUtils.mapRes(R.color.ttlive_std_line_modal, "color", "ttlive_std_line_modal")));
        ((LinearLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.action_container, "id", "action_container")), LinearLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).addView(view2);
        TextView textView2 = new TextView(context2);
        textView2.setTextAppearance(context2, ZeusTransformUtils.mapRes(R.style.uicomponent_common_alert_dialog_main_action, "style", "uicomponent_common_alert_dialog_main_action"));
        textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(((Action) ZeusTransformUtils.preCheckCast(list2.get(1), Action.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        textView2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(list2, commonAlertDialog), View.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        textView2.setGravity(17);
        ((LinearLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.action_container, "id", "action_container")), LinearLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).addView((View) ZeusTransformUtils.preCheckCast(textView2, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, (int) ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDimension(ZeusTransformUtils.mapRes(R.dimen.uicomponent_common_alert_dialog_action_height, "dimen", "uicomponent_common_alert_dialog_action_height")), 1.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, (int) ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDimension(ZeusTransformUtils.mapRes(R.dimen.uicomponent_common_alert_dialog_action_height, "dimen", "uicomponent_common_alert_dialog_action_height")), 1.0f);
        textView.setPadding((int) ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDimension(ZeusTransformUtils.mapRes(R.dimen.uicomponent_common_alert_dialog_padding_left_right, "dimen", "uicomponent_common_alert_dialog_padding_left_right")), 0, (int) ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDimension(ZeusTransformUtils.mapRes(R.dimen.uicomponent_common_alert_dialog_padding_left_right, "dimen", "uicomponent_common_alert_dialog_padding_left_right")), 0);
        textView2.setPadding((int) ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDimension(ZeusTransformUtils.mapRes(R.dimen.uicomponent_common_alert_dialog_padding_left_right, "dimen", "uicomponent_common_alert_dialog_padding_left_right")), 0, (int) ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDimension(ZeusTransformUtils.mapRes(R.dimen.uicomponent_common_alert_dialog_padding_left_right, "dimen", "uicomponent_common_alert_dialog_padding_left_right")), 0);
        textView2.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        textView.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        a((Action) ZeusTransformUtils.preCheckCast(list2.get(0), Action.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), textView);
        a((Action) ZeusTransformUtils.preCheckCast(list2.get(1), Action.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), textView2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DefaultActionViewBuilder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.uicomponent.modaldialog.Action.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a implements View.OnClickListener {
        final /* synthetic */ List a;
        final /* synthetic */ CommonAlertDialog b;

        a(List list, CommonAlertDialog commonAlertDialog) {
            this.a = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.b = commonAlertDialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Action.a b = ((Action) ZeusTransformUtils.preCheckCast(this.a.get(0), Action.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getB();
            if (b != null) {
                b.onAction(this.b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DefaultActionViewBuilder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.uicomponent.modaldialog.Action.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements View.OnClickListener {
        final /* synthetic */ List a;
        final /* synthetic */ CommonAlertDialog b;

        b(List list, CommonAlertDialog commonAlertDialog) {
            this.a = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.b = commonAlertDialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Action.a b = ((Action) ZeusTransformUtils.preCheckCast(this.a.get(1), Action.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getB();
            if (b != null) {
                b.onAction(this.b);
            }
        }
    }

    private final void a(Action action, TextView textView) {
        Typeface d = action.getD();
        if (d != null) {
            textView.setTypeface(d);
        }
    }

    private final void c(Context context, CommonAlertDialog commonAlertDialog, View view, List<Action> list) {
        int mapRes;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.action_container, "id", "action_container")), LinearLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(linearLayout, "view.action_container");
        linearLayout.setOrientation(1);
        int size = ((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).size();
        for (int i = 0; i < size; i++) {
            TextView textView = new TextView(context2);
            if (i == 0) {
                mapRes = ZeusTransformUtils.mapRes(R.style.uicomponent_common_alert_dialog_main_action, "style", "uicomponent_common_alert_dialog_main_action");
            } else {
                mapRes = ZeusTransformUtils.mapRes(R.style.uicomponent_common_alert_dialog_normal_action, "style", "uicomponent_common_alert_dialog_normal_action");
            }
            textView.setTextAppearance(context2, mapRes);
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(((Action) ZeusTransformUtils.preCheckCast(list2.get(i), Action.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            textView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(list2, i, commonAlertDialog), View.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            a(context2, textView);
            ((LinearLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.action_container, "id", "action_container")), LinearLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).addView((View) ZeusTransformUtils.preCheckCast(textView, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            if (i != s.a(list2)) {
                View view2 = new View(context2);
                view2.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new LinearLayout.LayoutParams(-1, (int) Math.floor(ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDimension(ZeusTransformUtils.mapRes(R.dimen.uicomponent_common_alert_dialog_divider_height, "dimen", "uicomponent_common_alert_dialog_divider_height")) + 0.5d)), ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                view2.setBackgroundColor(ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getColor(ZeusTransformUtils.mapRes(R.color.ttlive_std_line_modal, "color", "ttlive_std_line_modal")));
                ((LinearLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.action_container, "id", "action_container")), LinearLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).addView(view2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DefaultActionViewBuilder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.uicomponent.modaldialog.Action.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c implements View.OnClickListener {
        final /* synthetic */ List a;
        final /* synthetic */ int b;
        final /* synthetic */ CommonAlertDialog c;

        c(List list, int i, CommonAlertDialog commonAlertDialog) {
            this.a = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.b = i;
            this.c = commonAlertDialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Action.a b = ((Action) ZeusTransformUtils.preCheckCast(this.a.get(this.b), Action.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getB();
            if (b != null) {
                b.onAction(this.c);
            }
            if (((Action) ZeusTransformUtils.preCheckCast(this.a.get(this.b), Action.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getC()) {
                this.c.dismiss();
            }
        }
    }

    private final void a(Context context, TextView textView) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDimension(ZeusTransformUtils.mapRes(R.dimen.uicomponent_common_alert_dialog_action_height, "dimen", "uicomponent_common_alert_dialog_action_height")));
        layoutParams.setMargins((int) ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDimension(ZeusTransformUtils.mapRes(R.dimen.uicomponent_common_alert_dialog_padding_left_right, "dimen", "uicomponent_common_alert_dialog_padding_left_right")), 0, (int) ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDimension(ZeusTransformUtils.mapRes(R.dimen.uicomponent_common_alert_dialog_padding_left_right, "dimen", "uicomponent_common_alert_dialog_padding_left_right")), 0);
        textView.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        textView.setGravity(17);
    }
}
