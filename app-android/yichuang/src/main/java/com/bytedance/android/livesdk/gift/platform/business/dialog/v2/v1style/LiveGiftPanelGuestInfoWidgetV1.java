package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.v1style;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.chatroom.widget.AvatarIconView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r;
import com.bytedance.android.livesdk.gift.platform.business.res.ILiveGiftGuestInfoResInterpolator;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.g;
import kotlin.jvm.internal.l;

/* compiled from: LiveGiftPanelGuestInfoWidgetV1.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000bH\u0016J\b\u0010\u001b\u001a\u00020\u0018H\u0016J\b\u0010\u001c\u001a\u00020\u0018H\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/v1style/LiveGiftPanelGuestInfoWidgetV1;", "Lcom/bytedance/ies/sdk/widgets/LiveWidget;", "Landroid/view/View$OnClickListener;", "viewModel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;)V", "mAvatarIconView", "Lcom/bytedance/android/livesdk/chatroom/widget/AvatarIconView;", "mToUserName", "Landroid/widget/TextView;", "mUserProfileView", "Landroid/view/View;", "mUserRankView", "resInterpolator", "Lcom/bytedance/android/livesdk/gift/platform/business/res/ILiveGiftGuestInfoResInterpolator;", "getResInterpolator", "()Lcom/bytedance/android/livesdk/gift/platform/business/res/ILiveGiftGuestInfoResInterpolator;", "resInterpolator$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;", "getLayoutId", "", "initView", "", "onClick", v.a, "onCreate", "onDestroy", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveGiftPanelGuestInfoWidgetV1 extends LiveWidget implements View.OnClickListener {
    private AvatarIconView a;
    private TextView b;
    private View c;
    private View d;
    private final g e;
    private final r f;

    private final ILiveGiftGuestInfoResInterpolator a() {
        return (ILiveGiftGuestInfoResInterpolator) ZeusTransformUtils.preCheckCast(this.e.a(), ILiveGiftGuestInfoResInterpolator.class, "com.byted.broadcast.lite");
    }

    public int getLayoutId() {
        return a().i();
    }

    public void onCreate() {
        super.onCreate();
        b();
    }

    private final void b() {
        ViewGroup viewGroup = this.containerView;
        l.b(viewGroup, "containerView");
        viewGroup.setVisibility(0);
        this.a = (AvatarIconView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(a().a()), AvatarIconView.class, "com.byted.broadcast.lite");
        this.b = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(a().b()), TextView.class, "com.byted.broadcast.lite");
        this.c = this.contentView.findViewById(a().c());
        this.d = this.contentView.findViewById(a().d());
        User f = this.f.f();
        AvatarIconView avatarIconView = this.a;
        if (avatarIconView != null) {
            avatarIconView.setAvatar(f != null ? f.getAvatarThumb() : null);
        }
        TextView textView = this.b;
        if (textView != null) {
            int mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_gift_send_to, "string", "ttlive_gift_send_to");
            l.b(f, "toUser");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(mapRes, new Object[]{f.getNickName()}), CharSequence.class, "com.byted.broadcast.lite"));
        }
        AvatarIconView avatarIconView2 = this.a;
        if (avatarIconView2 != null) {
            avatarIconView2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        View view = this.c;
        if (view != null) {
            view.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        View view2 = this.d;
        if (view2 != null) {
            view2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        Object obj;
        l.d(v, v.a);
        if (v.getId() == a().a() || v.getId() == a().c()) {
            com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.d(), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
            com.bytedance.android.livesdk.ak.a.a().a(new UserProfileEvent(this.f.f(), "guest_connection"));
        } else if (v.getId() == a().d()) {
            com.bytedance.android.livesdk.chatroom.event.v vVar = new com.bytedance.android.livesdk.chatroom.event.v(6);
            User f = this.f.f();
            if (f == null || (obj = f.getId()) == null) {
                obj = 0;
            }
            vVar.b = obj;
            this.dataCenter.a("cmd_interact_state_change", vVar);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        this.f.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"));
    }
}
