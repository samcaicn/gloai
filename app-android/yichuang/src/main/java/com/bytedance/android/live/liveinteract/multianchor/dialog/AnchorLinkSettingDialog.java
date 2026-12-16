package com.bytedance.android.live.liveinteract.multianchor.dialog;

import android.content.Context;
import android.os.Bundle;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Switch;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAnchorApi;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.bg;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.SingleTransformer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: AnchorLinkSettingDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020%H\u0002J\b\u0010&\u001a\u00020%H\u0002J\b\u0010'\u001a\u00020%H\u0016J\u0012\u0010(\u001a\u00020%2\b\u0010)\u001a\u0004\u0018\u00010*H\u0014J\b\u0010+\u001a\u00020%H\u0016R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0019\u0010\r\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0012\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0019\u0010\u0014\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0019\u0010\u0016\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006-"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/dialog/AnchorLinkSettingDialog;", "Lcom/bytedance/android/livesdk/widget/CommonBottomDialog;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "context", "Landroid/content/Context;", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Landroid/content/Context;)V", "allowSendGift", "", "getAllowSendGift", "()Z", "setAllowSendGift", "(Z)V", "animationBgIn", "Landroid/view/animation/Animation;", "kotlin.jvm.PlatformType", "getAnimationBgIn", "()Landroid/view/animation/Animation;", "animationBgOut", "getAnimationBgOut", "animationIn", "getAnimationIn", "animationOut", "getAnimationOut", "mCompositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "getMCompositeDisposable", "()Lio/reactivex/disposables/CompositeDisposable;", "setMCompositeDisposable", "(Lio/reactivex/disposables/CompositeDisposable;)V", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "getLayoutId", "", "goIn", "", "goOut", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDetachedFromWindow", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.c.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnchorLinkSettingDialog extends com.bytedance.android.livesdk.widget.c {

    /* renamed from: a, reason: collision with root package name */
    public static final a f5553a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private CompositeDisposable f5554b;

    /* renamed from: c, reason: collision with root package name */
    private final Animation f5555c;
    private final Animation d;
    private final Animation e;
    private final Animation f;
    private boolean g;
    private Room h;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AnchorLinkSettingDialog(com.bytedance.android.livesdkapi.depend.model.live.Room r3, android.content.Context r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.String r0 = "room"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r4)
            r2.h = r3
            io.reactivex.disposables.CompositeDisposable r3 = new io.reactivex.disposables.CompositeDisposable
            r3.<init>()
            r2.f5554b = r3
            int r3 = com.byted.broadcast.lite.R.anim.ttlive_anchor_link_bottom_dialog_bg_in
            java.lang.String r0 = "anim"
            java.lang.String r1 = "ttlive_anchor_link_bottom_dialog_bg_in"
            int r3 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r3, r0, r1)
            android.view.animation.Animation r3 = android.view.animation.AnimationUtils.loadAnimation(r4, r3)
            r2.f5555c = r3
            int r3 = com.byted.broadcast.lite.R.anim.ttlive_anchor_link_bottom_dialog_bg_out
            java.lang.String r1 = "ttlive_anchor_link_bottom_dialog_bg_out"
            int r3 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r3, r0, r1)
            android.view.animation.Animation r3 = android.view.animation.AnimationUtils.loadAnimation(r4, r3)
            r2.d = r3
            int r3 = com.byted.broadcast.lite.R.anim.ttlive_anchor_link_bottom_dialog_in
            java.lang.String r1 = "ttlive_anchor_link_bottom_dialog_in"
            int r3 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r3, r0, r1)
            android.view.animation.Animation r3 = android.view.animation.AnimationUtils.loadAnimation(r4, r3)
            r2.e = r3
            int r3 = com.byted.broadcast.lite.R.anim.ttlive_anchor_link_bottom_dialog_out
            java.lang.String r1 = "ttlive_anchor_link_bottom_dialog_out"
            int r3 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r3, r0, r1)
            android.view.animation.Animation r3 = android.view.animation.AnimationUtils.loadAnimation(r4, r3)
            r2.f = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.multianchor.dialog.AnchorLinkSettingDialog.<init>(com.bytedance.android.livesdkapi.depend.model.live.Room, android.content.Context):void");
    }

    /* renamed from: c, reason: from getter */
    public final Room getH() {
        return this.h;
    }

    /* renamed from: a, reason: from getter */
    public final CompositeDisposable getF5554b() {
        return this.f5554b;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getG() {
        return this.g;
    }

    /* compiled from: AnchorLinkSettingDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/dialog/AnchorLinkSettingDialog$Companion;", "", "()V", "EFFECT_FIELD_SWITCH_ALLOW_SEND_GIFT_TO_OTHERS", "", "EFFECT_FIELD_SWITCH_APPLY_LINK", "EFFECT_FIELD_SWITCH_APPLY_MULTI_LINK", "EFFECT_FIELD_SWITCH_APPLY_UNFOLLOWED_LINK", "TAG", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.c.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        String str;
        super.onCreate(savedInstanceState);
        SettingKey settingKey = LiveConfigSettingKeys.SEND_GIFT_TO_OTHER_ANCHORS_SETTING;
        l.b(settingKey, "LiveConfigSettingKeys.SE…_TO_OTHER_ANCHORS_SETTING");
        if (((bg) ZeusTransformUtils.preCheckCast(settingKey.getValue(), bg.class, "com.byted.broadcast.lite")).a) {
            SettingKey settingKey2 = LiveConfigSettingKeys.SEND_GIFT_TO_OTHER_ANCHORS_SETTING;
            l.b(settingKey2, "LiveConfigSettingKeys.SE…_TO_OTHER_ANCHORS_SETTING");
            if (((bg) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), bg.class, "com.byted.broadcast.lite")).c) {
                this.g = true;
            }
        }
        com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.eJ;
        l.b(cVar, "LivePluginProperties.ANCHOR_LINK_IS_TURN_ON");
        if (!((Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            Switch r1 = (Switch) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.switch_apply_link_invitations, "id", "switch_apply_link_invitations")), Switch.class, "com.byted.broadcast.lite");
            l.b(r1, "switch_apply_link_invitations");
            r1.setChecked(false);
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.fl_reveive_multi_link_invite, "id", "fl_reveive_multi_link_invite")), FrameLayout.class, "com.byted.broadcast.lite");
            l.b(frameLayout, "fl_reveive_multi_link_invite");
            frameLayout.setVisibility(8);
            FrameLayout frameLayout2 = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.fl_reveive_unfollow_link_invite, "id", "fl_reveive_unfollow_link_invite")), FrameLayout.class, "com.byted.broadcast.lite");
            l.b(frameLayout2, "fl_reveive_unfollow_link_invite");
            frameLayout2.setVisibility(8);
            FrameLayout frameLayout3 = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.fl_allow_gift_to_other_anchors, "id", "fl_allow_gift_to_other_anchors")), FrameLayout.class, "com.byted.broadcast.lite");
            l.b(frameLayout3, "fl_allow_gift_to_other_anchors");
            frameLayout3.setVisibility(8);
            Switch r12 = (Switch) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.switch_apply_multi_link_invitations, "id", "switch_apply_multi_link_invitations")), Switch.class, "com.byted.broadcast.lite");
            l.b(r12, "switch_apply_multi_link_invitations");
            com.bytedance.android.livesdk.ao.c cVar2 = com.bytedance.android.livesdk.ao.b.eK;
            l.b(cVar2, "LivePluginProperties.ANC…LINK_ACCEPT_MULTI_LINKMIC");
            Object value = cVar2.getValue();
            l.b(value, "LivePluginProperties.ANC…CCEPT_MULTI_LINKMIC.value");
            r12.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            Switch r13 = (Switch) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.switch_apply_unfollow_link_invitations, "id", "switch_apply_unfollow_link_invitations")), Switch.class, "com.byted.broadcast.lite");
            l.b(r13, "switch_apply_unfollow_link_invitations");
            com.bytedance.android.livesdk.ao.c cVar3 = com.bytedance.android.livesdk.ao.b.eL;
            l.b(cVar3, "LivePluginProperties.ANC…CCEPT_NOT_FOLLOWER_INVITE");
            Object value2 = cVar3.getValue();
            l.b(value2, "LivePluginProperties.ANC…NOT_FOLLOWER_INVITE.value");
            r13.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(value2, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            Switch r14 = (Switch) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.switch_allow_gift_to_other_anchors, "id", "switch_allow_gift_to_other_anchors")), Switch.class, "com.byted.broadcast.lite");
            l.b(r14, "switch_allow_gift_to_other_anchors");
            com.bytedance.android.livesdk.ao.c cVar4 = com.bytedance.android.livesdk.ao.b.eC;
            l.b(cVar4, "LivePluginProperties.ANC…PPORT_SEND_GIFT_TO_LINKER");
            Object value3 = cVar4.getValue();
            l.b(value3, "LivePluginProperties.ANC…SEND_GIFT_TO_LINKER.value");
            r14.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(value3, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            str = "switch_apply_link_invitations";
        } else {
            SettingKey settingKey3 = LiveConfigSettingKeys.SEND_GIFT_TO_OTHER_ANCHORS_SETTING;
            l.b(settingKey3, "LiveConfigSettingKeys.SE…_TO_OTHER_ANCHORS_SETTING");
            if (((bg) ZeusTransformUtils.preCheckCast(settingKey3.getValue(), bg.class, "com.byted.broadcast.lite")).a) {
                SettingKey settingKey4 = LiveConfigSettingKeys.SEND_GIFT_TO_OTHER_ANCHORS_SETTING;
                l.b(settingKey4, "LiveConfigSettingKeys.SE…_TO_OTHER_ANCHORS_SETTING");
                if (((bg) ZeusTransformUtils.preCheckCast(settingKey4.getValue(), bg.class, "com.byted.broadcast.lite")).c) {
                    str = "switch_apply_link_invitations";
                    Switch r15 = (Switch) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.switch_apply_link_invitations, "id", str)), Switch.class, "com.byted.broadcast.lite");
                    l.b(r15, str);
                    r15.setChecked(true);
                    Switch r16 = (Switch) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.switch_apply_multi_link_invitations, "id", "switch_apply_multi_link_invitations")), Switch.class, "com.byted.broadcast.lite");
                    l.b(r16, "switch_apply_multi_link_invitations");
                    com.bytedance.android.livesdk.ao.c cVar5 = com.bytedance.android.livesdk.ao.b.eK;
                    l.b(cVar5, "LivePluginProperties.ANC…LINK_ACCEPT_MULTI_LINKMIC");
                    Object value4 = cVar5.getValue();
                    l.b(value4, "LivePluginProperties.ANC…CCEPT_MULTI_LINKMIC.value");
                    r16.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(value4, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
                    Switch r17 = (Switch) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.switch_apply_unfollow_link_invitations, "id", "switch_apply_unfollow_link_invitations")), Switch.class, "com.byted.broadcast.lite");
                    l.b(r17, "switch_apply_unfollow_link_invitations");
                    com.bytedance.android.livesdk.ao.c cVar6 = com.bytedance.android.livesdk.ao.b.eL;
                    l.b(cVar6, "LivePluginProperties.ANC…CCEPT_NOT_FOLLOWER_INVITE");
                    Object value5 = cVar6.getValue();
                    l.b(value5, "LivePluginProperties.ANC…NOT_FOLLOWER_INVITE.value");
                    r17.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(value5, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
                    Switch r18 = (Switch) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.switch_allow_gift_to_other_anchors, "id", "switch_allow_gift_to_other_anchors")), Switch.class, "com.byted.broadcast.lite");
                    l.b(r18, "switch_allow_gift_to_other_anchors");
                    com.bytedance.android.livesdk.ao.c cVar7 = com.bytedance.android.livesdk.ao.b.eC;
                    l.b(cVar7, "LivePluginProperties.ANC…PPORT_SEND_GIFT_TO_LINKER");
                    Object value6 = cVar7.getValue();
                    l.b(value6, "LivePluginProperties.ANC…SEND_GIFT_TO_LINKER.value");
                    r18.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(value6, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
                }
            }
            str = "switch_apply_link_invitations";
            Switch r19 = (Switch) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.switch_apply_link_invitations, "id", str)), Switch.class, "com.byted.broadcast.lite");
            l.b(r19, str);
            r19.setChecked(true);
            FrameLayout frameLayout4 = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.fl_allow_gift_to_other_anchors, "id", "fl_allow_gift_to_other_anchors")), FrameLayout.class, "com.byted.broadcast.lite");
            l.b(frameLayout4, "fl_allow_gift_to_other_anchors");
            frameLayout4.setVisibility(8);
            Switch r110 = (Switch) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.switch_apply_multi_link_invitations, "id", "switch_apply_multi_link_invitations")), Switch.class, "com.byted.broadcast.lite");
            l.b(r110, "switch_apply_multi_link_invitations");
            com.bytedance.android.livesdk.ao.c cVar8 = com.bytedance.android.livesdk.ao.b.eK;
            l.b(cVar8, "LivePluginProperties.ANC…LINK_ACCEPT_MULTI_LINKMIC");
            Object value7 = cVar8.getValue();
            l.b(value7, "LivePluginProperties.ANC…CCEPT_MULTI_LINKMIC.value");
            r110.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(value7, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            Switch r111 = (Switch) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.switch_apply_unfollow_link_invitations, "id", "switch_apply_unfollow_link_invitations")), Switch.class, "com.byted.broadcast.lite");
            l.b(r111, "switch_apply_unfollow_link_invitations");
            com.bytedance.android.livesdk.ao.c cVar9 = com.bytedance.android.livesdk.ao.b.eL;
            l.b(cVar9, "LivePluginProperties.ANC…CCEPT_NOT_FOLLOWER_INVITE");
            Object value8 = cVar9.getValue();
            l.b(value8, "LivePluginProperties.ANC…NOT_FOLLOWER_INVITE.value");
            r111.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(value8, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            Switch r112 = (Switch) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.switch_allow_gift_to_other_anchors, "id", "switch_allow_gift_to_other_anchors")), Switch.class, "com.byted.broadcast.lite");
            l.b(r112, "switch_allow_gift_to_other_anchors");
            com.bytedance.android.livesdk.ao.c cVar10 = com.bytedance.android.livesdk.ao.b.eC;
            l.b(cVar10, "LivePluginProperties.ANC…PPORT_SEND_GIFT_TO_LINKER");
            Object value9 = cVar10.getValue();
            l.b(value9, "LivePluginProperties.ANC…SEND_GIFT_TO_LINKER.value");
            r112.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(value9, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        }
        ((Switch) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.switch_apply_link_invitations, "id", str)), Switch.class, "com.byted.broadcast.lite")).setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) ZeusTransformUtils.preCheckCast(new c(), CompoundButton.OnCheckedChangeListener.class, "com.byted.broadcast.lite"));
        ((Switch) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.switch_apply_multi_link_invitations, "id", "switch_apply_multi_link_invitations")), Switch.class, "com.byted.broadcast.lite")).setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) ZeusTransformUtils.preCheckCast(new d(), CompoundButton.OnCheckedChangeListener.class, "com.byted.broadcast.lite"));
        ((Switch) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.switch_apply_unfollow_link_invitations, "id", "switch_apply_unfollow_link_invitations")), Switch.class, "com.byted.broadcast.lite")).setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) ZeusTransformUtils.preCheckCast(new e(), CompoundButton.OnCheckedChangeListener.class, "com.byted.broadcast.lite"));
        ((Switch) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.switch_allow_gift_to_other_anchors, "id", "switch_allow_gift_to_other_anchors")), Switch.class, "com.byted.broadcast.lite")).setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) ZeusTransformUtils.preCheckCast(new f(), CompoundButton.OnCheckedChangeListener.class, "com.byted.broadcast.lite"));
        e();
        findViewById(ZeusTransformUtils.mapRes(R.id.outside, "id", "outside")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new g(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: AnchorLinkSettingDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "buttonView", "Landroid/widget/CompoundButton;", "kotlin.jvm.PlatformType", "isChecked", "", "onCheckedChanged"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.c.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c implements CompoundButton.OnCheckedChangeListener {
        c() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, final boolean z) {
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(AnchorLinkSettingDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.fl_reveive_multi_link_invite, "id", "fl_reveive_multi_link_invite")), FrameLayout.class, "com.byted.broadcast.lite");
            l.b(frameLayout, "fl_reveive_multi_link_invite");
            frameLayout.setVisibility(z ? 0 : 8);
            FrameLayout frameLayout2 = (FrameLayout) ZeusTransformUtils.preCheckCast(AnchorLinkSettingDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.fl_reveive_unfollow_link_invite, "id", "fl_reveive_unfollow_link_invite")), FrameLayout.class, "com.byted.broadcast.lite");
            l.b(frameLayout2, "fl_reveive_unfollow_link_invite");
            frameLayout2.setVisibility(z ? 0 : 8);
            if (AnchorLinkSettingDialog.this.getG()) {
                FrameLayout frameLayout3 = (FrameLayout) ZeusTransformUtils.preCheckCast(AnchorLinkSettingDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.fl_allow_gift_to_other_anchors, "id", "fl_allow_gift_to_other_anchors")), FrameLayout.class, "com.byted.broadcast.lite");
                l.b(frameLayout3, "fl_allow_gift_to_other_anchors");
                frameLayout3.setVisibility(z ? 0 : 8);
            }
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_turn_on", Boolean.valueOf(z));
            LinkAnchorApi linkAnchorApi = (LinkAnchorApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite");
            long id = AnchorLinkSettingDialog.this.getH().getId();
            User owner = AnchorLinkSettingDialog.this.getH().getOwner();
            l.b(owner, "room.owner");
            AnchorLinkSettingDialog.this.getF5554b().add(linkAnchorApi.updateAnchorLinkSetting(id, owner.getId(), 0, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<com.bytedance.android.live.network.response.d<Void>>() { // from class: com.bytedance.android.live.liveinteract.multianchor.c.c.c.1
                public /* synthetic */ void accept(Object obj) {
                    a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
                }

                public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
                    com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.eJ;
                    l.b(cVar, "LivePluginProperties.ANCHOR_LINK_IS_TURN_ON");
                    cVar.setValue(Boolean.valueOf(z));
                }
            }, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Throwable>() { // from class: com.bytedance.android.live.liveinteract.multianchor.c.c.c.2
                public /* synthetic */ void accept(Object obj) {
                    a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
                }

                public final void a(Throwable th) {
                    com.bytedance.android.live.core.b.a.b("AnchorLinkSettingDialog", th);
                }
            }, Consumer.class, "com.byted.broadcast.lite")));
        }
    }

    /* compiled from: AnchorLinkSettingDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "buttonView", "Landroid/widget/CompoundButton;", "kotlin.jvm.PlatformType", "isChecked", "", "onCheckedChanged"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.c.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d implements CompoundButton.OnCheckedChangeListener {
        d() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, final boolean z) {
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("accept_multi_linkmic", Boolean.valueOf(z));
            LinkAnchorApi linkAnchorApi = (LinkAnchorApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite");
            long id = AnchorLinkSettingDialog.this.getH().getId();
            User owner = AnchorLinkSettingDialog.this.getH().getOwner();
            l.b(owner, "room.owner");
            AnchorLinkSettingDialog.this.getF5554b().add(linkAnchorApi.updateAnchorLinkSetting(id, owner.getId(), 1, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<com.bytedance.android.live.network.response.d<Void>>() { // from class: com.bytedance.android.live.liveinteract.multianchor.c.c.d.1
                public /* synthetic */ void accept(Object obj) {
                    a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
                }

                public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
                    com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.eK;
                    l.b(cVar, "LivePluginProperties.ANC…LINK_ACCEPT_MULTI_LINKMIC");
                    cVar.setValue(Boolean.valueOf(z));
                }
            }, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Throwable>() { // from class: com.bytedance.android.live.liveinteract.multianchor.c.c.d.2
                public /* synthetic */ void accept(Object obj) {
                    a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
                }

                public final void a(Throwable th) {
                    com.bytedance.android.live.core.b.a.b("AnchorLinkSettingDialog", th);
                }
            }, Consumer.class, "com.byted.broadcast.lite")));
        }
    }

    /* compiled from: AnchorLinkSettingDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "buttonView", "Landroid/widget/CompoundButton;", "kotlin.jvm.PlatformType", "isChecked", "", "onCheckedChanged"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.c.c$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class e implements CompoundButton.OnCheckedChangeListener {
        e() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, final boolean z) {
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("accept_not_follower_invite", Boolean.valueOf(z));
            LinkAnchorApi linkAnchorApi = (LinkAnchorApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite");
            long id = AnchorLinkSettingDialog.this.getH().getId();
            User owner = AnchorLinkSettingDialog.this.getH().getOwner();
            l.b(owner, "room.owner");
            AnchorLinkSettingDialog.this.getF5554b().add(linkAnchorApi.updateAnchorLinkSetting(id, owner.getId(), 2, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<com.bytedance.android.live.network.response.d<Void>>() { // from class: com.bytedance.android.live.liveinteract.multianchor.c.c.e.1
                public /* synthetic */ void accept(Object obj) {
                    a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
                }

                public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
                    com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.eL;
                    l.b(cVar, "LivePluginProperties.ANC…CCEPT_NOT_FOLLOWER_INVITE");
                    cVar.setValue(Boolean.valueOf(z));
                }
            }, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Throwable>() { // from class: com.bytedance.android.live.liveinteract.multianchor.c.c.e.2
                public /* synthetic */ void accept(Object obj) {
                    a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
                }

                public final void a(Throwable th) {
                    com.bytedance.android.live.core.b.a.b("AnchorLinkSettingDialog", th);
                }
            }, Consumer.class, "com.byted.broadcast.lite")));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnchorLinkSettingDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "buttonView", "Landroid/widget/CompoundButton;", "kotlin.jvm.PlatformType", "isChecked", "", "onCheckedChanged"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.c.c$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class f implements CompoundButton.OnCheckedChangeListener {
        f() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, final boolean z) {
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("allow_gift_to_other_anchors", Boolean.valueOf(z));
            LinkAnchorApi linkAnchorApi = (LinkAnchorApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite");
            long id = AnchorLinkSettingDialog.this.getH().getId();
            User owner = AnchorLinkSettingDialog.this.getH().getOwner();
            l.b(owner, "room.owner");
            AnchorLinkSettingDialog.this.getF5554b().add(linkAnchorApi.updateAnchorLinkSetting(id, owner.getId(), 3, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<com.bytedance.android.live.network.response.d<Void>>() { // from class: com.bytedance.android.live.liveinteract.multianchor.c.c.f.1
                public /* synthetic */ void accept(Object obj) {
                    a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
                }

                public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
                    com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.eC;
                    l.b(cVar, "LivePluginProperties.ANC…PPORT_SEND_GIFT_TO_LINKER");
                    cVar.setValue(Boolean.valueOf(z));
                    if (com.bytedance.android.live.m.e.a(IGiftService.class) == null) {
                        return;
                    }
                    HashMap hashMap2 = new HashMap();
                    Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite");
                    String ownerUserId = AnchorLinkSettingDialog.this.getH().getOwnerUserId();
                    l.b(ownerUserId, "room.ownerUserId");
                    map.put("anchor_id", ownerUserId);
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("room_id", String.valueOf(AnchorLinkSettingDialog.this.getH().getId()));
                    Object systemService = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(AnchorLinkSettingDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSystemService("window");
                    if (systemService == null) {
                        throw new u("null cannot be cast to non-null type android.view.WindowManager");
                    }
                    WindowManager windowManager = (WindowManager) ZeusTransformUtils.preCheckCast(systemService, WindowManager.class, "com.byted.broadcast.lite");
                    if (windowManager != null) {
                        Display defaultDisplay = windowManager.getDefaultDisplay();
                        int rotation = defaultDisplay != null ? defaultDisplay.getRotation() : 0;
                        ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("room_orientation", rotation == 0 || rotation == 2 ? "0" : "1");
                    }
                    String changeMode2String = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).changeMode2String(64);
                    Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite");
                    l.b(changeMode2String, "giftScene");
                    map2.put("send_gift_scene", changeMode2String);
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("gift_guest_switch_type", z ? "on" : "off");
                    h.a().a("gift_guest_switch", (Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite"), new Object[]{s.class, Room.class});
                }
            }, Consumer.class, "com.byted.broadcast.lite")));
        }
    }

    /* compiled from: AnchorLinkSettingDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.c.c$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AnchorLinkSettingDialog.this.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void d() {
        Animation animation = this.f;
        l.b(animation, "animationOut");
        animation.setDuration(250L);
        Animation animation2 = this.f;
        if (animation2 != null) {
            ((LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.bottom_content, "id", "bottom_content")), LinearLayout.class, "com.byted.broadcast.lite")).startAnimation(animation2);
        }
        this.f.setAnimationListener((Animation.AnimationListener) ZeusTransformUtils.preCheckCast(new b(), Animation.AnimationListener.class, "com.byted.broadcast.lite"));
        Animation animation3 = this.d;
        if (animation3 != null) {
            findViewById(ZeusTransformUtils.mapRes(R.id.outside, "id", "outside")).startAnimation(animation3);
        }
    }

    /* compiled from: AnchorLinkSettingDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/live/liveinteract/multianchor/dialog/AnchorLinkSettingDialog$goOut$2", "Landroid/view/animation/Animation$AnimationListener;", "onAnimationEnd", "", "animation", "Landroid/view/animation/Animation;", "onAnimationRepeat", "onAnimationStart", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.c.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements Animation.AnimationListener {
        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }

        b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            AnchorLinkSettingDialog.this.dismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void e() {
        Animation animation = this.e;
        l.b(animation, "animationIn");
        animation.setDuration(250L);
        Animation animation2 = this.e;
        if (animation2 != null) {
            ((LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.bottom_content, "id", "bottom_content")), LinearLayout.class, "com.byted.broadcast.lite")).startAnimation(animation2);
        }
        Animation animation3 = this.f5555c;
        if (animation3 != null) {
            findViewById(ZeusTransformUtils.mapRes(R.id.outside, "id", "outside")).startAnimation(animation3);
        }
        Animation animation4 = this.f5555c;
        l.b(animation4, "animationBgIn");
        animation4.setFillAfter(true);
    }

    public void onBackPressed() {
        d();
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f5554b.dispose();
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_anchor_link_setting, "layout", "ttlive_dialog_anchor_link_setting");
    }
}
