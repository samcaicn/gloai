package com.bytedance.android.live.liveinteract.interact.audience.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.LinkMicDistributionModeChecker;
import com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAbConfig;
import com.bytedance.android.live.liveinteract.interact.audience.log.InteractAudienceGuestLog;
import com.bytedance.android.live.liveinteract.plantform.a.e;
import com.bytedance.android.live.liveinteract.plantform.a.g;
import com.bytedance.android.live.liveinteract.plantform.camera.ISwitchCameraManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.widget.LiveAlertDialog;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.live.datacontext.IMutableNonNull;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: InteractAudienceGuestApplyDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0012\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/live/liveinteract/interact/audience/dialog/InteractAudienceGuestApplyDialog;", "Lcom/bytedance/android/livesdk/widget/CommonBottomDialog;", "context", "Landroid/content/Context;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Landroid/content/Context;Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "getLayoutId", "", "onAttachedToWindow", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class InteractAudienceGuestApplyDialog extends com.bytedance.android.livesdk.widget.CommonBottomDialog {

    /* renamed from: a, reason: collision with root package name */
    private com.bytedance.ies.sdk.widgets.a f5429a;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public InteractAudienceGuestApplyDialog(android.content.Context r3, com.bytedance.ies.sdk.widgets.a r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3)
            r2.f5429a = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.interact.audience.dialog.InteractAudienceGuestApplyDialog.<init>(android.content.Context, com.bytedance.ies.sdk.widgets.a):void");
    }

    /* renamed from: a, reason: from getter */
    public final com.bytedance.ies.sdk.widgets.a getF5429a() {
        return this.f5429a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        com.bytedance.android.live.linkpk.d h = com.bytedance.android.live.linkpk.d.h();
        l.b(h, "LinkInRoomDataHolder.inst()");
        String b2 = h.b();
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().q(), Integer.class, "com.byted.broadcast.lite");
        if (num != null && num.intValue() == 0) {
            if (InteractAudienceAbConfig.f5377a.a()) {
                LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.apply, "id", "apply")), LinearLayout.class, "com.byted.broadcast.lite");
                l.b(linearLayout, "apply");
                linearLayout.setVisibility(0);
                LinearLayout linearLayout2 = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.apply_old, "id", "apply_old")), LinearLayout.class, "com.byted.broadcast.lite");
                l.b(linearLayout2, "apply_old");
                linearLayout2.setVisibility(8);
            } else {
                LinearLayout linearLayout3 = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.apply, "id", "apply")), LinearLayout.class, "com.byted.broadcast.lite");
                l.b(linearLayout3, "apply");
                linearLayout3.setVisibility(8);
                LinearLayout linearLayout4 = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.apply_old, "id", "apply_old")), LinearLayout.class, "com.byted.broadcast.lite");
                l.b(linearLayout4, "apply_old");
                linearLayout4.setVisibility(0);
            }
            LinearLayout linearLayout5 = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.disconnect_cantainer, "id", "disconnect_cantainer")), LinearLayout.class, "com.byted.broadcast.lite");
            l.b(linearLayout5, "disconnect_cantainer");
            linearLayout5.setVisibility(8);
            LinearLayout linearLayout6 = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.camera_container, "id", "camera_container")), LinearLayout.class, "com.byted.broadcast.lite");
            l.b(linearLayout6, "camera_container");
            linearLayout6.setVisibility(8);
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_setting, "id", "tv_setting")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView, "tv_setting");
            textView.setVisibility(8);
        } else {
            LinearLayout linearLayout7 = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.apply, "id", "apply")), LinearLayout.class, "com.byted.broadcast.lite");
            l.b(linearLayout7, "apply");
            linearLayout7.setVisibility(8);
            LinearLayout linearLayout8 = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.disconnect_cantainer, "id", "disconnect_cantainer")), LinearLayout.class, "com.byted.broadcast.lite");
            l.b(linearLayout8, "disconnect_cantainer");
            linearLayout8.setVisibility(0);
            if (LinkMicDistributionModeChecker.f4579a.b()) {
                TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_setting, "id", "tv_setting")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView2, "tv_setting");
                textView2.setVisibility(0);
                ((TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_setting, "id", "tv_setting")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new a(), View.OnClickListener.class, "com.byted.broadcast.lite"));
            } else {
                TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_setting, "id", "tv_setting")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView3, "tv_setting");
                textView3.setVisibility(8);
            }
            com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a a2 = com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a();
            l.b(a2, "LinkPlayerState.inst()");
            Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(a2.q(), Integer.class, "com.byted.broadcast.lite");
            if (num2 != null && 2 == num2.intValue()) {
                LinearLayout linearLayout9 = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.camera_container, "id", "camera_container")), LinearLayout.class, "com.byted.broadcast.lite");
                l.b(linearLayout9, "camera_container");
                linearLayout9.setVisibility(0);
            } else {
                LinearLayout linearLayout10 = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.camera_container, "id", "camera_container")), LinearLayout.class, "com.byted.broadcast.lite");
                l.b(linearLayout10, "camera_container");
                linearLayout10.setVisibility(8);
            }
            com.bytedance.android.live.liveinteract.plantform.camera.ISwitchCameraManager a3 = com.bytedance.android.live.liveinteract.plantform.camera.ISwitchCameraManager.a.a();
            if (a3 != null && a3.a(b2)) {
                TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.camera, "id", "camera")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView4, "camera");
                textView4.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_close_camera, "string", "ttlive_interact_close_camera")), CharSequence.class, "com.byted.broadcast.lite"));
            } else {
                TextView textView5 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.camera, "id", "camera")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView5, "camera");
                textView5.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_open_camera, "string", "ttlive_interact_open_camera")), CharSequence.class, "com.byted.broadcast.lite"));
            }
        }
        ((LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.camera_container, "id", "camera_container")), LinearLayout.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(b2), View.OnClickListener.class, "com.byted.broadcast.lite"));
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a a4 = com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a();
        l.b(a4, "LinkPlayerState.inst()");
        Integer num3 = (Integer) ZeusTransformUtils.preCheckCast(a4.q(), Integer.class, "com.byted.broadcast.lite");
        String a5 = (num3 != null && num3.intValue() == 1) ? an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_audience_cancel_apply, "string", "ttlive_interact_audience_cancel_apply")) : an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_disconnect, "string", "ttlive_live_interact_disconnect"));
        TextView textView6 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.disconnect, "id", "disconnect")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView6, "disconnect");
        textView6.setText((CharSequence) ZeusTransformUtils.preCheckCast(a5, CharSequence.class, "com.byted.broadcast.lite"));
        ((LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.apply, "id", "apply")), LinearLayout.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.open_audio, "id", "open_audio")), LinearLayout.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.open_video, "id", "open_video")), LinearLayout.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.disconnect, "id", "disconnect")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new f(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.cancel, "id", "cancel")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new g(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        Window window = getWindow();
        if (window != null) {
            window.addFlags(2);
            window.setDimAmount(0.6f);
        }
    }

    /* compiled from: InteractAudienceGuestApplyDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            com.bytedance.android.live.liveinteract.widget.widget.a.a.a();
            com.bytedance.ies.sdk.widgets.a f5429a = InteractAudienceGuestApplyDialog.this.getF5429a();
            if (f5429a != null) {
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(InteractAudienceGuestApplyDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                l.b(context, "context");
                new com.bytedance.android.live.liveinteract.widget.widget.a(context, f5429a, false, "", 2).show();
                InteractAudienceGuestApplyDialog.this.dismiss();
            }
        }
    }

    /* compiled from: InteractAudienceGuestApplyDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b implements View.OnClickListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f5432b;

        b(String str) {
            this.f5432b = str;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            w a2;
            i a3 = i.a.a(i.b, (com.bytedance.ies.sdk.widgets.a) null, 0L, 3, (Object) null);
            Room room = (a3 == null || (a2 = a3.a()) == null) ? null : (Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite");
            if (room != null && TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(room.getPcOpenCamera()), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("1", CharSequence.class, "com.byted.broadcast.lite")) && room.getStreamType() == LiveMode.THIRD_PARTY) {
                StreamUrlExtra streamUrlExtraSafely = room.getStreamUrlExtraSafely();
                l.b(streamUrlExtraSafely, "it.streamUrlExtraSafely");
                int width = streamUrlExtraSafely.getWidth();
                StreamUrlExtra streamUrlExtraSafely2 = room.getStreamUrlExtraSafely();
                l.b(streamUrlExtraSafely2, "it.streamUrlExtraSafely");
                if (width > streamUrlExtraSafely2.getHeight()) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_pc_landscape_interact_reject, "string", "ttlive_pc_landscape_interact_reject"));
                    return;
                }
            }
            com.bytedance.android.live.liveinteract.plantform.camera.ISwitchCameraManager a4 = com.bytedance.android.live.liveinteract.plantform.camera.ISwitchCameraManager.a.a();
            if (a4 != null) {
                c.b.a(a4, !a4.a(this.f5432b), false, false, false, (com.bytedance.android.live.liveinteract.plantform.b.a) null, 28, (Object) null);
                InteractAudienceGuestApplyDialog.this.dismiss();
            }
        }
    }

    /* compiled from: InteractAudienceGuestApplyDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            IService a2 = com.bytedance.android.live.m.e.a(IInteractService.class);
            if (a2 == null) {
                l.a();
            }
            if (((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).isMatching()) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_interact_reject, "string", "ttlive_pk_interact_reject"));
                return;
            }
            com.bytedance.android.live.liveinteract.plantform.a.g s = g.-CC.s();
            int i = (s == null || !s.p()) ? 2 : 1;
            com.bytedance.android.live.liveinteract.plantform.a.e a3 = com.bytedance.android.live.liveinteract.plantform.a.e.b.a();
            if (a3 != null) {
                a3.a(i, com.bytedance.android.live.liveinteract.plantform.c.a.c, "audience_apply_dialog_click");
            }
            InteractAudienceGuestApplyDialog.this.dismiss();
        }
    }

    /* compiled from: InteractAudienceGuestApplyDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            IService a2 = com.bytedance.android.live.m.e.a(IInteractService.class);
            if (a2 == null) {
                l.a();
            }
            if (((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).isMatching()) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_interact_reject, "string", "ttlive_pk_interact_reject"));
                return;
            }
            com.bytedance.android.live.liveinteract.plantform.a.e a3 = com.bytedance.android.live.liveinteract.plantform.a.e.b.a();
            if (a3 != null) {
                a3.a(2, com.bytedance.android.live.liveinteract.plantform.c.a.c, "audience_apply_dialog_click");
            }
            InteractAudienceGuestApplyDialog.this.dismiss();
        }
    }

    /* compiled from: InteractAudienceGuestApplyDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog.c$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            w a2;
            i a3 = i.a.a(i.b, (com.bytedance.ies.sdk.widgets.a) null, 0L, 3, (Object) null);
            Room room = (a3 == null || (a2 = a3.a()) == null) ? null : (Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite");
            if (room != null && TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(room.getPcOpenCamera()), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("1", CharSequence.class, "com.byted.broadcast.lite")) && room.getStreamType() == LiveMode.THIRD_PARTY) {
                StreamUrlExtra streamUrlExtraSafely = room.getStreamUrlExtraSafely();
                l.b(streamUrlExtraSafely, "it.streamUrlExtraSafely");
                int width = streamUrlExtraSafely.getWidth();
                StreamUrlExtra streamUrlExtraSafely2 = room.getStreamUrlExtraSafely();
                l.b(streamUrlExtraSafely2, "it.streamUrlExtraSafely");
                if (width > streamUrlExtraSafely2.getHeight()) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_pc_landscape_interact_reject, "string", "ttlive_pc_landscape_interact_reject"));
                    return;
                }
            }
            IService a4 = com.bytedance.android.live.m.e.a(IInteractService.class);
            if (a4 == null) {
                l.a();
            }
            if (((IInteractService) ZeusTransformUtils.preCheckCast(a4, IInteractService.class, "com.byted.broadcast.lite")).isMatching()) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_interact_reject, "string", "ttlive_pk_interact_reject"));
                return;
            }
            com.bytedance.android.live.liveinteract.plantform.a.e a5 = com.bytedance.android.live.liveinteract.plantform.a.e.b.a();
            if (a5 != null) {
                a5.a(1, com.bytedance.android.live.liveinteract.plantform.c.a.c, "audience_apply_dialog_click");
            }
            InteractAudienceGuestApplyDialog.this.dismiss();
        }
    }

    /* compiled from: InteractAudienceGuestApplyDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog.c$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class f implements View.OnClickListener {
        f() {
        }

        /* compiled from: InteractAudienceGuestApplyDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onClick"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog.c$f$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class b implements DialogInterface.OnClickListener {

            /* renamed from: a, reason: collision with root package name */
            public static final b f5438a = new b();

            b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
                com.bytedance.android.live.liveinteract.plantform.a.e a2 = com.bytedance.android.live.liveinteract.plantform.a.e.b.a();
                if (a2 != null) {
                    e.b.a(a2, (String) null, 1, (Object) null);
                }
                InteractAudienceGuestLog interactAudienceGuestLog = InteractAudienceGuestLog.f5494a;
                String str = com.bytedance.android.live.linkpk.d.h().t;
                l.b(str, "LinkInRoomDataHolder.inst().breakPage");
                interactAudienceGuestLog.a(str);
            }
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String a2;
            Room room;
            DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(b.f5438a, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
            DialogInterface.OnClickListener onClickListener2 = (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(a.f5437a, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
            com.bytedance.ies.sdk.widgets.a f5429a = InteractAudienceGuestApplyDialog.this.getF5429a();
            User owner = (f5429a == null || (room = (Room) ZeusTransformUtils.preCheckCast(f5429a.e("data_room"), Room.class, "com.byted.broadcast.lite")) == null) ? null : room.getOwner();
            com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a a3 = com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a();
            l.b(a3, "LinkPlayerState.inst()");
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(a3.q(), Integer.class, "com.byted.broadcast.lite");
            if (num != null && num.intValue() == 1) {
                a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_audience_be_really_cancel_apply, "string", "ttlive_interact_audience_be_really_cancel_apply"));
            } else {
                int mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_interact_audience_close_confirm, "string", "ttlive_interact_audience_close_confirm");
                Object[] objArr = new Object[1];
                objArr[0] = owner != null ? owner.getNickName() : null;
                a2 = an.a(mapRes, objArr);
            }
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(InteractAudienceGuestApplyDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context, "context");
            f.a d = new f.a(context).d(a2);
            String a4 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_disconnect, "string", "ttlive_disconnect"));
            l.b(a4, "ResUtil.getString(R.string.ttlive_disconnect)");
            f.a b2 = d.b(a4, onClickListener);
            String a5 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel"));
            l.b(a5, "ResUtil.getString(R.string.ttlive_cancel)");
            b2.a(a5, onClickListener2).f();
            InteractAudienceGuestApplyDialog.this.dismiss();
        }

        /* compiled from: InteractAudienceGuestApplyDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onClick"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog.c$f$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class a implements DialogInterface.OnClickListener {

            /* renamed from: a, reason: collision with root package name */
            public static final a f5437a = new a();

            a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
            }
        }
    }

    /* compiled from: InteractAudienceGuestApplyDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog.c$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            InteractAudienceGuestApplyDialog.this.dismiss();
        }
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_interact_inroom_guest, "layout", "ttlive_dialog_interact_inroom_guest");
    }
}
