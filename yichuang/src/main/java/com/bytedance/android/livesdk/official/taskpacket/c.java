package com.bytedance.android.livesdk.official.taskpacket;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.customize.IInternalFollowTool;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.config.ak;
import com.bytedance.android.livesdk.log.model.j;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.model.u;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.user.b;
import com.bytedance.android.livesdk.user.e;
import com.bytedance.android.livesdk.user.f;
import com.bytedance.android.livesdk.user.g;
import com.bytedance.android.livesdk.utils.LiveTypeUtils;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;

/* compiled from: PickProfileDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c extends com.bytedance.android.livesdk.common.c implements View.OnClickListener {
    private TextView a;
    private Room b;
    private User c;
    private boolean d;
    private boolean e;
    private Activity f;
    private boolean g;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public c(android.app.Activity r3, com.bytedance.android.livesdkapi.depend.model.live.Room r4, boolean r5) {
        /*
            r2 = this;
            java.lang.Class<android.app.Activity> r0 = android.app.Activity.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.app.Activity r3 = (android.app.Activity) r3
            r0 = 1
            r2.<init>(r3, r0)
            r0 = 0
            r2.d = r0
            r2.e = r0
            r2.g = r0
            android.app.Activity r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext2Activity(r3, r1)
            r2.f = r3
            r2.b = r4
            com.bytedance.android.live.base.model.user.User r3 = r4.getOwner()
            r2.c = r3
            r2.g = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.official.taskpacket.c.<init>(android.app.Activity, com.bytedance.android.livesdkapi.depend.model.live.Room, boolean):void");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == ZeusTransformUtils.mapRes(R.id.follow, "id", "follow")) {
            a();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_pick_follow, "layout", "ttlive_dialog_pick_follow"));
        ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.avatar, "id", "avatar")), ImageView.class, "com.byted.broadcast.lite");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.name, "id", "name")), TextView.class, "com.byted.broadcast.lite");
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.follow, "id", "follow")), TextView.class, "com.byted.broadcast.lite");
        this.a = textView2;
        textView2.setOnClickListener(this);
        l.b(imageView, this.c.getAvatarThumbByRoomAuth(this.b.mRoomAuthStatus), ZeusTransformUtils.mapRes(R.drawable.ttlive_img_avatar_empty, "drawable", "ttlive_img_avatar_empty"));
        textView.setText(this.c.getNickNameByRoomAuth(this.b.mRoomAuthStatus));
        UIUtils.setViewVisibility(findViewById(ZeusTransformUtils.mapRes(R.id.douyin_official_pick_top, "id", "douyin_official_pick_top")), this.g ? 0 : 8);
    }

    private void a() {
        if (!TTLiveSDKContext.getHostService().g().d()) {
            Bundle bundle = new Bundle();
            bundle.putString("enter_from", "live_detail");
            bundle.putString("action_type", "follow");
            bundle.putString("source", "live");
            bundle.putString("v1_source", "follow");
            TTLiveSDKContext.getHostService().g().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), LoginParams.a().setMsg(com.bytedance.android.live.core.setting.c.a()).setImageUrl(com.bytedance.android.live.core.setting.c.b()).setEnterFrom("live_detail").setActionType("follow").setSource("follow").setFromType(-1).build()).subscribe(new g());
            return;
        }
        if (this.d) {
            return;
        }
        IInternalFollowTool iInternalFollowTool = (IInternalFollowTool) ZeusTransformUtils.preCheckCast(e.a(IInternalFollowTool.class), IInternalFollowTool.class, "com.byted.broadcast.lite");
        iInternalFollowTool.makeFollowByRoom((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.b, new Function1() { // from class: com.bytedance.android.livesdk.official.taskpacket.-$$Lambda$c$Grwhhqc9L0yPjiS4HAIO5iR3N0g
            public final Object invoke(Object obj) {
                com.bytedance.android.livesdk.user.b a;
                a = c.this.a((Boolean) obj);
                return a;
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<FollowPair>(this, iInternalFollowTool) { // from class: com.bytedance.android.livesdk.official.taskpacket.c.1
            final /* synthetic */ IInternalFollowTool a;
            final /* synthetic */ c b;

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
                if (this.b.e) {
                    this.a.showToastWithFollowStateSyncCheck((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.b.b, followPair);
                    this.b.d = false;
                    if (this.a.shouldTreatAsFollowed(this.b.b, followPair)) {
                        this.b.a.setText(ZeusTransformUtils.mapRes(R.string.ttlive_has_followed, "string", "ttlive_has_followed"));
                    }
                    this.b.dismiss();
                }
            }

            public void onError(Throwable th) {
                if (this.b.e) {
                    this.b.d = false;
                    o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th);
                }
            }
        });
        this.d = true;
        long intValue = ((Integer) ZeusTransformUtils.preCheckCast(ak.C.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        HashMap hashMap = new HashMap();
        hashMap.put("follow_notice_duration", String.valueOf(intValue));
        hashMap.put("growth_deepevent", String.valueOf(1));
        hashMap.put("live_type", ar.a.a(this.b.getStreamType()));
        hashMap.putAll(ar.a.a(this.b));
        hashMap.put("is_gaming", ((IBroadcastService) ZeusTransformUtils.preCheckCast(e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).isPlayingGame() ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        h.a().a("livesdk_follow", hashMap, new Object[]{new com.bytedance.android.livesdk.u.c.e("live_follow_popup", this.c.getId()), new s().b("live_interact").a("live_detail"), Room.class, u.class, j.a()});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.bytedance.android.livesdk.user.b a(Boolean bool) {
        return ((e.b) ZeusTransformUtils.preCheckCast(((e.b) ZeusTransformUtils.preCheckCast(((e.b) ZeusTransformUtils.preCheckCast(((e.b) ZeusTransformUtils.preCheckCast(((e.b) ZeusTransformUtils.preCheckCast(((e.b) ZeusTransformUtils.preCheckCast(((e.b) ZeusTransformUtils.preCheckCast(((e.b) ZeusTransformUtils.preCheckCast(((b.a) ZeusTransformUtils.preCheckCast(f.-CC.o().a(this.c.getId()), b.a.class, "com.byted.broadcast.lite")).c(this.b.getRequestId()), e.b.class, "com.byted.broadcast.lite")).d("live_detail"), e.b.class, "com.byted.broadcast.lite")).e("live_follow_popup"), e.b.class, "com.byted.broadcast.lite")).a(this.b.getId()), e.b.class, "com.byted.broadcast.lite")).a(this.f), e.b.class, "com.byted.broadcast.lite")).f("live_detail"), e.b.class, "com.byted.broadcast.lite")).g("follow"), e.b.class, "com.byted.broadcast.lite")).a(bool.booleanValue()), e.b.class, "com.byted.broadcast.lite")).d();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.e = false;
        super.onDetachedFromWindow();
    }
}
