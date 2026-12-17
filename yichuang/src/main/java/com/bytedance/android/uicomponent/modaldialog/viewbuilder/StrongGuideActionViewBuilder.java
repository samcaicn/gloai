package com.bytedance.android.uicomponent.modaldialog.viewbuilder;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.uicomponent.button.UIButton;
import com.bytedance.android.uicomponent.modaldialog.Action;
import com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: StrongGuideActionViewBuilder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J.\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002J.\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/uicomponent/modaldialog/viewbuilder/StrongGuideActionViewBuilder;", "Lcom/bytedance/android/uicomponent/modaldialog/viewbuilder/ActionViewBuilder;", "()V", "addVerticalActionView", "", "context", "Landroid/content/Context;", "dialog", "Lcom/bytedance/android/uicomponent/modaldialog/CommonAlertDialog;", "view", "Landroid/view/View;", "list", "", "Lcom/bytedance/android/uicomponent/modaldialog/Action;", "buildActionView", "uicomponent_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.uicomponent.modaldialog.Action.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class StrongGuideActionViewBuilder implements ActionViewBuilder {
    @Override // com.bytedance.android.uicomponent.modaldialog.viewbuilder.ActionViewBuilder
    public void a(Context context, CommonAlertDialog commonAlertDialog, View view, List<Action> list) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List<Action> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(context2, "context");
        l.d(commonAlertDialog, "dialog");
        l.d(view, "view");
        l.d(list2, "list");
        b(context2, commonAlertDialog, view, list2);
    }

    private final void b(Context context, CommonAlertDialog commonAlertDialog, View view, List<Action> list) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.action_container, "id", "action_container")), LinearLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(linearLayout, "view.action_container");
        linearLayout.setOrientation(1);
        UIButton uIButton = (UIButton) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.main_action_btn, "id", "main_action_btn")), UIButton.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Action action = (Action) ZeusTransformUtils.preCheckCast(list2.get(0), Action.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(uIButton, "mainActionBtn");
        uIButton.setText((CharSequence) ZeusTransformUtils.preCheckCast(action.getA(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        uIButton.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new a(action, commonAlertDialog), View.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.sub_action_btn, "id", "sub_action_btn")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        textView.setTextAppearance(context2, ZeusTransformUtils.mapRes(R.style.uicomponent_common_alert_dialog_main_action, "style", "uicomponent_common_alert_dialog_main_action"));
        Action action2 = (Action) ZeusTransformUtils.preCheckCast(list2.get(1), Action.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(textView, "subActionBtn");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(action2.getA(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        textView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(action2, commonAlertDialog), View.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StrongGuideActionViewBuilder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.uicomponent.modaldialog.Action.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a implements View.OnClickListener {
        final /* synthetic */ Action a;
        final /* synthetic */ CommonAlertDialog b;

        a(Action action, CommonAlertDialog commonAlertDialog) {
            this.a = action;
            this.b = commonAlertDialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Action.a b = this.a.getB();
            if (b != null) {
                b.onAction(this.b);
            }
            this.b.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StrongGuideActionViewBuilder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.uicomponent.modaldialog.Action.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements View.OnClickListener {
        final /* synthetic */ Action a;
        final /* synthetic */ CommonAlertDialog b;

        b(Action action, CommonAlertDialog commonAlertDialog) {
            this.a = action;
            this.b = commonAlertDialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Action.a b = this.a.getB();
            if (b != null) {
                b.onAction(this.b);
            }
        }
    }
}
