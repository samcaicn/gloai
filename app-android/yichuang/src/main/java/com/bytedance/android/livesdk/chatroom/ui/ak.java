package com.bytedance.android.livesdk.chatroom.ui;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.customize.IInternalFollowTool;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.user.b;
import com.bytedance.android.livesdk.user.e;
import com.bytedance.android.livesdk.user.f;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;

/* compiled from: RemindFollowDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ak extends com.bytedance.android.livesdk.common.c implements View.OnClickListener {
    public static final String a = "ak";
    private TextView b;
    private Room c;
    private User d;
    private boolean e;
    private boolean f;
    private Activity g;
    private String h;
    private com.bytedance.ies.sdk.widgets.a i;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ak(android.app.Activity r3, boolean r4, com.bytedance.android.livesdkapi.depend.model.live.Room r5, java.lang.String r6) {
        /*
            r2 = this;
            java.lang.Class<android.app.Activity> r0 = android.app.Activity.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.app.Activity r3 = (android.app.Activity) r3
            r2.<init>(r3, r4)
            r4 = 0
            r2.e = r4
            r2.f = r4
            android.app.Activity r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext2Activity(r3, r1)
            r2.g = r3
            r2.c = r5
            com.bytedance.android.live.base.model.user.User r3 = r5.getOwner()
            r2.d = r3
            r2.h = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.ak.<init>(android.app.Activity, boolean, com.bytedance.android.livesdkapi.depend.model.live.Room, java.lang.String):void");
    }

    public void a(com.bytedance.ies.sdk.widgets.a aVar) {
        this.i = aVar;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        Window window;
        super.onCreate(bundle);
        setContentView(ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_remind_follow, "layout", "ttlive_dialog_remind_follow"));
        if (com.bytedance.android.livesdk.utils.b.a.a(this.i.b("data_is_portrait", true) != null ? ((Boolean) ZeusTransformUtils.preCheckCast(this.i.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue() : true) && (window = getWindow()) != null) {
            window.setDimAmount(0.0f);
            window.setGravity(8388693);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.verticalMargin = com.bytedance.android.live.core.utils.an.a(20.0f) / bs.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            attributes.horizontalMargin = com.bytedance.android.live.core.utils.an.a(34.0f) / bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            window.setAttributes(attributes);
        }
        ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.avatar, "id", "avatar")), ImageView.class, "com.byted.broadcast.lite");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.name, "id", "name")), TextView.class, "com.byted.broadcast.lite");
        ((HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.anchor_level, "id", "anchor_level")), HSImageView.class, "com.byted.broadcast.lite")).setVisibility(8);
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.description, "id", "description")), TextView.class, "com.byted.broadcast.lite");
        TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.follow, "id", "follow")), TextView.class, "com.byted.broadcast.lite");
        this.b = textView3;
        textView3.setOnClickListener(this);
        com.bytedance.android.livesdk.chatroom.utils.l.b(imageView, this.d.getAvatarThumbByRoomAuth(this.c.mRoomAuthStatus), ZeusTransformUtils.mapRes(R.drawable.ttlive_img_avatar_empty, "drawable", "ttlive_img_avatar_empty"));
        textView.setText(this.d.getNickNameByRoomAuth(this.c.mRoomAuthStatus));
        textView2.setText(ZeusTransformUtils.mapRes(R.string.ttlive_follow_broadcaster_tip, "string", "ttlive_follow_broadcaster_tip"));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == ZeusTransformUtils.mapRes(R.id.follow, "id", "follow")) {
            a();
        }
    }

    private void a() {
        if (!TTLiveSDKContext.getHostService().g().d()) {
            Bundle bundle = new Bundle();
            bundle.putString("enter_from", "live_detail");
            bundle.putString("action_type", "follow");
            bundle.putString("source", "live");
            bundle.putString("v1_source", "follow");
            TTLiveSDKContext.getHostService().g().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), LoginParams.a().setMsg(com.bytedance.android.live.core.setting.c.a()).setImageUrl(com.bytedance.android.live.core.setting.c.b()).setEnterFrom("live_detail").setActionType("follow").setSource("follow").setFromType(-1).build()).subscribe(new com.bytedance.android.livesdk.user.g());
            return;
        }
        if (this.e) {
            return;
        }
        IInternalFollowTool iInternalFollowTool = (IInternalFollowTool) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInternalFollowTool.class), IInternalFollowTool.class, "com.byted.broadcast.lite");
        iInternalFollowTool.makeFollowByRoom((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.c, new Function1() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$ak$BXL8HpyPgpT-MD3ZEXteySj_bzs
            public final Object invoke(Object obj) {
                com.bytedance.android.livesdk.user.b a2;
                a2 = ak.this.a((Boolean) obj);
                return a2;
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<FollowPair>(this, iInternalFollowTool) { // from class: com.bytedance.android.livesdk.chatroom.ui.ak.1
            final /* synthetic */ IInternalFollowTool a;
            final /* synthetic */ ak b;

            public void onComplete() {
            }

            public void onSubscribe(Disposable disposable) {
            }

            {
                IInternalFollowTool iInternalFollowTool2 = (IInternalFollowTool) ZeusTransformUtils.wrapperContextForParams(iInternalFollowTool, IInternalFollowTool.class, "com.byted.broadcast.lite");
                this.b = this;
                this.a = iInternalFollowTool2;
            }

            public /* synthetic */ void onNext(Object obj) {
                a((FollowPair) ZeusTransformUtils.preCheckCast(obj, FollowPair.class, "com.byted.broadcast.lite"));
            }

            public void a(FollowPair followPair) {
                if (this.b.f) {
                    this.a.showToastWithFollowStateSyncCheck((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.b.c, followPair);
                    this.b.e = false;
                    if (this.a.shouldTreatAsFollowed(this.b.c, followPair)) {
                        this.b.b.setText(ZeusTransformUtils.mapRes(R.string.ttlive_has_followed, "string", "ttlive_has_followed"));
                    }
                    this.b.dismiss();
                }
            }

            public void onError(Throwable th) {
                if (this.b.f) {
                    this.b.e = false;
                    com.bytedance.android.live.core.utils.o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th);
                }
            }
        });
        this.e = true;
        long intValue = ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.config.ak.C.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        HashMap hashMap = new HashMap();
        hashMap.put("follow_notice_duration", String.valueOf(intValue));
        hashMap.put("growth_deepevent", String.valueOf(1));
        hashMap.put("live_type", com.bytedance.android.livesdk.utils.ar.a.a(this.c.getStreamType()));
        hashMap.putAll(com.bytedance.android.livesdk.utils.ar.a.a(this.c));
        hashMap.put("is_gaming", ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).isPlayingGame() ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        com.bytedance.android.livesdk.u.h.a().a("livesdk_follow", hashMap, new Object[]{com.bytedance.android.livesdk.u.c.p.class, new com.bytedance.android.livesdk.u.c.e("live_follow_popup", this.d.getId()), new com.bytedance.android.livesdk.u.c.s().b("live_interact").a("live_detail"), Room.class, com.bytedance.android.livesdk.u.c.u.class, com.bytedance.android.livesdk.u.c.j.a()});
        com.bytedance.android.livesdk.u.c.a(this.i, "follow", this.c.getOwnerUserId(), String.valueOf(this.c.getId()));
        if (com.bytedance.android.live.core.feed.a.d().a(Long.valueOf(this.c.getId()))) {
            com.bytedance.android.livesdk.u.c.a(this.i, "draw_ad", "click", this.c.getOwnerUserId(), String.valueOf(this.c.getId()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.bytedance.android.livesdk.user.b a(Boolean bool) {
        return ((e.b) ZeusTransformUtils.preCheckCast(((e.b) ZeusTransformUtils.preCheckCast(((e.b) ZeusTransformUtils.preCheckCast(((e.b) ZeusTransformUtils.preCheckCast(((e.b) ZeusTransformUtils.preCheckCast(((e.b) ZeusTransformUtils.preCheckCast(((e.b) ZeusTransformUtils.preCheckCast(((e.b) ZeusTransformUtils.preCheckCast(((b.a) ZeusTransformUtils.preCheckCast(f.-CC.o().a(this.d.getId()), b.a.class, "com.byted.broadcast.lite")).c(this.c.getRequestId()), e.b.class, "com.byted.broadcast.lite")).d("live_detail"), e.b.class, "com.byted.broadcast.lite")).e("live_follow_popup"), e.b.class, "com.byted.broadcast.lite")).a(this.c.getId()), e.b.class, "com.byted.broadcast.lite")).a(this.g), e.b.class, "com.byted.broadcast.lite")).f("live_detail"), e.b.class, "com.byted.broadcast.lite")).g("follow"), e.b.class, "com.byted.broadcast.lite")).a(bool.booleanValue()), e.b.class, "com.byted.broadcast.lite")).d();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f = true;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.f = false;
        super.onDetachedFromWindow();
    }
}
