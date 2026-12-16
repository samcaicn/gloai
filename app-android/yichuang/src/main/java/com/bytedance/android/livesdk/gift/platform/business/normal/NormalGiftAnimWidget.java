package com.bytedance.android.livesdk.gift.platform.business.normal;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.event.ag;
import com.bytedance.android.livesdk.chatroom.event.o;
import com.bytedance.android.livesdk.gift.model.c;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.normal.a.a;
import com.bytedance.android.livesdk.gift.platform.business.normal.e.b;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.NormalGiftAnimationView;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.message.model.bb;
import com.bytedance.android.livesdk.message.model.bj;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.bytedance.ies.sdk.widgets.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class NormalGiftAnimWidget extends LiveRecyclableWidget implements Observer<d>, com.bytedance.android.livesdk.gift.platform.business.normal.listener.d {
    private NormalGiftAnimationView a;
    private Room c;
    private int d;
    private boolean e = false;
    private a b = new a();

    @Override // com.bytedance.android.livesdk.gift.platform.business.normal.listener.d
    public void a(b bVar) {
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
    }

    public void a(d dVar) {
        NormalGiftAnimationView normalGiftAnimationView;
        if (dVar == null || TextUtils.isEmpty(dVar.a())) {
            return;
        }
        String a = dVar.a();
        a.hashCode();
        char c = 65535;
        switch (a.hashCode()) {
            case -2104158356:
                if (a.equals("data_xt_landscape_tab_change")) {
                    c = 0;
                    break;
                }
                break;
            case -2034855137:
                if (a.equals("cmd_normal_gift_layout_bottom_margin_update")) {
                    c = 1;
                    break;
                }
                break;
            case -1349952138:
                if (a.equals("data_hiboard_showing")) {
                    c = 2;
                    break;
                }
                break;
            case -1203988366:
                if (a.equals("data_room_gift_status")) {
                    c = 3;
                    break;
                }
                break;
            case -763908145:
                if (a.equals("cmd_clear_gift_message")) {
                    c = 4;
                    break;
                }
                break;
            case -708170936:
                if (a.equals("cmd_normal_gift_layout_height_update")) {
                    c = 5;
                    break;
                }
                break;
            case 294674590:
                if (a.equals("data_keyboard_status_douyin")) {
                    c = 6;
                    break;
                }
                break;
            case 309908432:
                if (a.equals("data_media_introduction_showing")) {
                    c = 7;
                    break;
                }
                break;
            case 333436001:
                if (a.equals("cmd_gift_dialog_switch")) {
                    c = '\b';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                if (((Integer) ZeusTransformUtils.preCheckCast(dVar.b(), Integer.class, "com.byted.broadcast.lite")).intValue() != 0) {
                    UIUtils.setViewVisibility(this.contentView, 8);
                    return;
                } else {
                    UIUtils.setViewVisibility(this.contentView, 0);
                    return;
                }
            case 1:
                a((bj) ZeusTransformUtils.preCheckCast(dVar.b(), bj.class, "com.byted.broadcast.lite"));
                return;
            case 2:
                UIUtils.setViewVisibility(this.containerView, ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 8 : 0);
                return;
            case 3:
                Room room = this.c;
                if (room == null || room.getRoomAuthStatus() == null) {
                    return;
                }
                UIUtils.setViewVisibility(this.containerView, this.c.getRoomAuthStatus().enableGift ? 0 : 8);
                return;
            case 4:
                if (!isViewValid() || (normalGiftAnimationView = this.a) == null) {
                    return;
                }
                normalGiftAnimationView.b();
                return;
            case 5:
                a(((Integer) ZeusTransformUtils.preCheckCast(dVar.b(), Integer.class, "com.byted.broadcast.lite")).intValue());
                return;
            case 6:
                if (dVar.b() != null) {
                    UIUtils.setViewVisibility(this.containerView, ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 8 : 0);
                    return;
                }
                return;
            case 7:
                if (this.c.isMediaRoom() && this.c.getRoomAuthStatus() != null && this.c.getRoomAuthStatus().enableGift) {
                    UIUtils.setViewVisibility(this.contentView, ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 4 : 0);
                    return;
                }
                return;
            case '\b':
                a((o) ZeusTransformUtils.preCheckCast(dVar.b(), o.class, "com.byted.broadcast.lite"));
                return;
            default:
                return;
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_widget_native_anim, "layout", "ttlive_widget_native_anim");
    }

    public void a(Object... objArr) {
        this.a = (NormalGiftAnimationView) ZeusTransformUtils.preCheckCast(this.contentView, NormalGiftAnimationView.class, "com.byted.broadcast.lite");
    }

    public void b(Object... objArr) {
        this.a.setNormalGiftEventListener(this);
        this.a.a();
        this.c = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.dataCenter.a("data_xt_landscape_tab_change", this).b("data_keyboard_status_douyin", this).a("cmd_normal_gift_layout_height_update", this, true).a("cmd_gift_dialog_switch", this).a("cmd_normal_gift_layout_bottom_margin_update", this, true).a("data_room_gift_status", this).a("data_hiboard_showing", this).a("data_media_introduction_showing", this).b("data_keyboard_status_douyin", this);
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_NORMAL_GIFT_NEED_RESET_VISIBILITY, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            c();
        }
        Room room = this.c;
        if (room == null || room.getRoomAuthStatus() == null || this.c.getRoomAuthStatus().enableGift) {
            return;
        }
        UIUtils.setViewVisibility(this.containerView, 8);
    }

    private void c() {
        if (ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getConfiguration().orientation == 1) {
            UIUtils.setViewVisibility(this.contentView, ((Integer) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_xt_landscape_tab_change", 0), Integer.class, "com.byted.broadcast.lite")).intValue() != 0 ? 8 : 0);
        } else {
            UIUtils.setViewVisibility(this.contentView, 0);
        }
    }

    public void a_() {
        if (this.dataCenter != null) {
            this.dataCenter.a(this);
        }
    }

    public void a(bb bbVar) {
        c findGiftById;
        NormalGiftAnimationView normalGiftAnimationView;
        Room room;
        if (bbVar != null && bbVar.u() && bbVar.t()) {
            return;
        }
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_NORMAL_GIFT_ENABLE_LANDSCAPE_ANIM_IN_MEDIA, true), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && this.dataCenter != null) {
            boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            boolean booleanValue2 = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            Room room2 = this.c;
            if (room2 != null && room2.isMediaRoom() && !booleanValue && !booleanValue2) {
                return;
            }
        }
        if (bbVar.s() != null) {
            findGiftById = bbVar.s();
        } else {
            findGiftById = GiftManager.inst().findGiftById(bbVar.g());
        }
        if (findGiftById == null || (normalGiftAnimationView = this.a) == null || (room = this.c) == null) {
            return;
        }
        normalGiftAnimationView.a(this.b, bbVar, findGiftById, room.getOwner());
    }

    public void b() {
        NormalGiftAnimationView normalGiftAnimationView;
        if (!isViewValid() || (normalGiftAnimationView = this.a) == null) {
            return;
        }
        normalGiftAnimationView.b();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.normal.listener.d
    public void a(String str) {
        if (TextUtils.isEmpty(str) || this.dataCenter == null) {
            return;
        }
        Room room = this.c;
        if (room != null && room.isStar()) {
            Logger.d("NormalGiftAnimWidget", "skip user profile event in star room.");
            return;
        }
        Room room2 = this.c;
        if (room2 == null || !room2.isKoiRoom()) {
            this.dataCenter.a("cmd_show_user_profile", new UserProfileEvent(str));
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.normal.listener.d
    public void b(bb bbVar) {
        if (bbVar == null || this.dataCenter == null) {
            return;
        }
        this.dataCenter.a("cmd_show_special_group_gift", bbVar);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.normal.listener.d
    public void a(User user, String str, long j, bb bbVar, int i) {
        ag agVar = new ag(user, str, j);
        agVar.a(i);
        if (bbVar != null) {
            agVar.a(bbVar.getBaseMessage());
            agVar.d(bbVar.h());
            agVar.a(bbVar.d());
        }
        c findGiftById = GiftManager.inst().findGiftById(j);
        if (findGiftById == null || findGiftById.getType() != 8) {
            if (findGiftById != null) {
                agVar.b(findGiftById.e());
            }
            agVar.c(bbVar.p());
            agVar.a(bbVar.t());
            if (this.dataCenter == null) {
                return;
            }
            this.dataCenter.a("data_normal_gift_end_event", agVar);
        }
    }

    private void a(o oVar) {
        if (!isViewValid() || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        this.e = oVar.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.contentView.getLayoutParams(), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
        int i = oVar.b;
        if (oVar.a) {
            if (layoutParams.bottomMargin >= i) {
                return;
            }
        } else {
            int i2 = this.d;
            if (i2 == 0) {
                i2 = (int) ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_anim_widget_padding_bottom, "dimen", "ttlive_gift_anim_widget_padding_bottom"));
            }
            i = i2;
        }
        ObjectAnimator.ofFloat(this.contentView, "translationY", layoutParams.bottomMargin - i).setDuration(300L).start();
    }

    private void a(bj bjVar) {
        if (!isViewValid() || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null || bjVar == null) {
            return;
        }
        int a = bjVar.a();
        this.d = a;
        if (this.e) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.contentView.getLayoutParams(), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
        layoutParams.bottomMargin = a;
        this.contentView.setLayoutParams(layoutParams);
    }

    private void a(int i) {
        if (!isViewValid() || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.contentView.getLayoutParams(), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
        layoutParams.height = i;
        this.contentView.setLayoutParams(layoutParams);
    }
}
