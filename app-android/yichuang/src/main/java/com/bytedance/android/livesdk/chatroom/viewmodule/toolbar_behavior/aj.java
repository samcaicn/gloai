package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.af;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.live.wallet.c;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IAnimatedButtonController;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.eventbus.SwitchScreenAndOpenRechargeEvent;
import com.bytedance.android.livesdkapi.view.IWebpAnimationView;
import com.bytedance.live.datacontext.DataContexts;
import com.bytedance.ies.sdk.widgets.a;
import com.facebook.imagepipeline.g.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* compiled from: ToolbarUserFirstRechargeBehavior.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class aj implements n.b, IWebpAnimationView {
    private Context a;
    private a b;
    private HSImageView c;
    private HSImageView d;
    private RoomContext e;
    private ImageModel f;
    private IAnimatedButtonController g;
    private DialogFragment h;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
        n.b.CC.$default$a(this, aVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(NewToolbarModel newToolbarModel) {
        n.b.CC.$default$a(this, newToolbarModel);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void b(boolean z) {
        n.b.CC.$default$b(this, z);
    }

    public void setStaticImage(Drawable drawable) {
    }

    public aj(Context context, a aVar) {
        this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.b = aVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar;
        FirstChargeCheck firstChargeCheck;
        if (this.a == null || (aVar = this.b) == null || (firstChargeCheck = (FirstChargeCheck) ZeusTransformUtils.preCheckCast(aVar.e("data_first_charge_in_room"), FirstChargeCheck.class, "com.byted.broadcast.lite")) == null || firstChargeCheck.getExtra() == null) {
            return;
        }
        int roomChargeType = firstChargeCheck.getExtra().getRoomChargeType();
        if (roomChargeType != 3) {
            if (roomChargeType == 4) {
                h.a().a("livesdk_bankcardicon_click", new Object[0]);
                if (((Boolean) ZeusTransformUtils.preCheckCast(this.b.b("need_change_direction_when_show_recharge", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    com.bytedance.android.livesdk.ak.a.a().a(new SwitchScreenAndOpenRechargeEvent(false));
                    return;
                }
                if (ZeusTransformUtils.instanceOf(this.a, FragmentActivity.class)) {
                    boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(this.b.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("key_bundle_is_anchor", booleanValue);
                    bundle.putString("KEY_CHARGE_REASON", "click");
                    this.h = ((IWalletService) ZeusTransformUtils.preCheckCast(e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite")).showRechargeDialog((FragmentActivity) ZeusTransformUtils.preCheckCast(this.a, FragmentActivity.class, "com.byted.broadcast.lite"), bundle, this.b, new c() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.aj.1
                    });
                    return;
                }
                return;
            }
            return;
        }
        h.a().a("livesdk_newbiepack_icon_click", new Object[0]);
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("key_bundle_orientation", ((Boolean) ZeusTransformUtils.preCheckCast(this.b.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        bundle2.putString("KEY_CHARGE_REASON", "click");
        bundle2.putString("KEY_REQUEST_PAGE", "live_detail");
        bundle2.putParcelable("key_bundle_first_charge_info", (Parcelable) ZeusTransformUtils.preCheckCast(this.b.e("data_first_charge_in_room"), Parcelable.class, "com.byted.broadcast.lite"));
        bundle2.putBoolean("key_bundle_is_anchor", ((Boolean) ZeusTransformUtils.preCheckCast(this.b.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        Room room = (Room) ZeusTransformUtils.preCheckCast(this.b.e("data_room"), Room.class, "com.byted.broadcast.lite");
        if (room != null) {
            bundle2.putLong("key_bundle_room_id", room.getId());
        }
        DialogFragment firstChargeDealFragment = ((IWalletService) ZeusTransformUtils.preCheckCast(e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite")).getFirstChargeDealFragment(this.a, bundle2);
        if (!ZeusTransformUtils.instanceOf(this.a, FragmentActivity.class) || firstChargeDealFragment == null) {
            return;
        }
        firstChargeDealFragment.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(this.a, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "FirstChargeDialogFragment");
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(View view, a aVar) {
        this.b = aVar;
        this.e = (RoomContext) ZeusTransformUtils.preCheckCast(j.a(Integer.valueOf(aVar.hashCode()), RoomContext.class), RoomContext.class, "com.byted.broadcast.lite");
        this.c = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.first_recharge_animated_icon, "id", "first_recharge_animated_icon")), HSImageView.class, "com.byted.broadcast.lite");
        this.d = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.first_recharge_animated_placeholder_icon, "id", "first_recharge_animated_placeholder_icon")), HSImageView.class, "com.byted.broadcast.lite");
        FirstChargeCheck firstChargeCheck = (FirstChargeCheck) ZeusTransformUtils.preCheckCast(this.b.e("data_first_charge_in_room"), FirstChargeCheck.class, "com.byted.broadcast.lite");
        if (firstChargeCheck != null) {
            a(firstChargeCheck);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void b(View view, a aVar) {
        IAnimatedButtonController iAnimatedButtonController = this.g;
        if (iAnimatedButtonController != null) {
            iAnimatedButtonController.dispose();
        }
        DialogFragment dialogFragment = this.h;
        if (dialogFragment != null && dialogFragment.getDialog() != null && this.h.getDialog().isShowing()) {
            this.h.dismiss();
        }
        a aVar2 = this.b;
        if (aVar2 != null) {
            aVar2.a("show_user_first_charge_icon", false);
            this.b.a("need_change_direction_when_show_recharge", false);
        }
    }

    private void a(FirstChargeCheck firstChargeCheck) {
        if (firstChargeCheck == null || firstChargeCheck.getExtra() == null || firstChargeCheck.getExtra().getRoomChargeBtnImg() == null) {
            return;
        }
        FirstChargeCheck.FirstChargeCheckExtra extra = firstChargeCheck.getExtra();
        this.f = extra.getRoomChargeBtnImg();
        IAnimatedButtonController iAnimatedButtonController = this.g;
        if (iAnimatedButtonController != null) {
            iAnimatedButtonController.dispose();
        }
        IAnimatedButtonController animatedButtonController = ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).getAnimatedButtonController(30L, 60L);
        this.g = animatedButtonController;
        animatedButtonController.a("first_charge");
        this.g.a(this.f);
        Room room = (Room) ZeusTransformUtils.preCheckCast(this.b.b("data_enter_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        this.g.a(room != null ? room.getId() : 0L);
        this.g.a(this);
        this.g.f();
        if (extra.getRoomChargeBtnStaticImg() != null && !af.a(extra.getRoomChargeBtnStaticImg().getUrls())) {
            l.a((ImageView) this.d, extra.getRoomChargeBtnStaticImg());
        }
        this.d.setVisibility(0);
        if (extra.getRoomChargeType() == 3) {
            h.a().a("livesdk_newbiepack_icon_show", new Object[0]);
        } else if (extra.getRoomChargeType() == 4) {
            h.a().a("livesdk_bankcardicon_show", new Object[0]);
        }
    }

    public void playAnimationOnce(ImageModel imageModel) {
        this.c.setController(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(l.c(imageModel)), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).a(new com.facebook.drawee.b.c<f>() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.aj.2
            public /* synthetic */ void onFinalImageSet(String str, @Nullable Object obj, @Nullable Animatable animatable) {
                a(str, (f) ZeusTransformUtils.preCheckCast(obj, glide.class, "com.byted.broadcast.lite"), (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite"));
            }

            public void a(String str, @Nullable f fVar, @Nullable Animatable animatable) {
                Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite");
                if (ZeusTransformUtils.instanceOf(animatable2, com.facebook.fresco.animation.b.a.class)) {
                    ((com.facebook.fresco.animation.b.a) ZeusTransformUtils.preCheckCast(animatable2, com.facebook.fresco.animation.b.a.class, "com.byted.broadcast.lite")).a(new com.facebook.fresco.animation.b.c(this, animatable2) { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.aj.2.1
                        final /* synthetic */ Animatable a;
                        final /* synthetic */ AnonymousClass2 b;
                        private int c;

                        {
                            Animatable animatable3 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable2, Animatable.class, "com.byted.broadcast.lite");
                            this.b = this;
                            this.a = animatable3;
                            this.c = -1;
                        }

                        public void onAnimationStart(com.facebook.fresco.animation.b.a aVar) {
                            aj.this.d.setVisibility(4);
                        }

                        public void onAnimationStop(com.facebook.fresco.animation.b.a aVar) {
                            aj.this.d.setVisibility(0);
                            aj.this.c.setController((com.facebook.drawee.g.a) null);
                        }

                        public void onAnimationFrame(com.facebook.fresco.animation.b.a aVar, int i) {
                            if (i < this.c) {
                                this.a.stop();
                            }
                            this.c = i;
                        }
                    });
                    animatable2.start();
                }
            }
        }), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j());
    }
}
