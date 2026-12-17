package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.utils.bi;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveGiftFirstChargeWidget extends LiveRecyclableWidget implements View.OnClickListener, Observer<com.bytedance.ies.sdk.widgets.d> {
    private final r a;
    private HSImageView b;
    private AnimatorSet c;
    private LinearLayout d;
    private final CompositeDisposable e = new CompositeDisposable();

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public LiveGiftFirstChargeWidget(r rVar) {
        this.a = rVar;
    }

    public void a(Object[] objArr) {
        this.b = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.first_charge_tip, "id", "first_charge_tip")), HSImageView.class, "com.byted.broadcast.lite");
        this.d = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.first_charge_container, "id", "first_charge_container")), LinearLayout.class, "com.byted.broadcast.lite");
    }

    public void b(Object[] objArr) {
        if (this.dataCenter == null) {
            return;
        }
        this.b.setOnClickListener(this);
        this.d.setOnClickListener(this);
        b();
        this.a.a((LifecycleOwner) this, new Observer() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.-$$Lambda$LiveGiftFirstChargeWidget$cwuOApePV_g5_JrLbdoVmcjAsqg
            public final void onChanged(Object obj) {
                LiveGiftFirstChargeWidget.this.a((com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e) obj);
            }
        });
        this.dataCenter.a("data_first_charge_in_room", this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e eVar) {
        if (eVar != null && eVar.m()) {
            a(true);
        }
    }

    private void b() {
        if (this.dataCenter == null) {
            return;
        }
        User user = (User) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_user_in_room", (Object) null), User.class, "com.byted.broadcast.lite");
        Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        FirstChargeCheck firstChargeCheck = (FirstChargeCheck) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_first_charge_in_room", (Object) null), FirstChargeCheck.class, "com.byted.broadcast.lite");
        if (room == null || firstChargeCheck == null || firstChargeCheck.getExtra() == null) {
            return;
        }
        if (user != null || ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_DIALOG_SHOW_FIRST_RECHARGE_NOT_LOGIN, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            String a = a(firstChargeCheck);
            if (!TextUtils.equals((String) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.bI.getValue(), String.class, "com.byted.broadcast.lite"), a)) {
                com.bytedance.android.livesdk.ao.b.bJ.setValue(new ArrayList());
                com.bytedance.android.livesdk.ao.b.bI.setValue(a);
            }
            String str = (String) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.bH.getValue(), String.class, "com.byted.broadcast.lite");
            String valueOf = String.valueOf(Calendar.getInstance().get(5));
            if (!TextUtils.equals(str, valueOf)) {
                com.bytedance.android.livesdk.ao.b.bJ.setValue(new ArrayList());
                com.bytedance.android.livesdk.ao.b.bH.setValue(valueOf);
            }
            List<String> list = (List) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.bJ.getValue(), List.class, "com.byted.broadcast.lite");
            if (list == null || !(list.size() == 3 || list.contains(String.valueOf(room.getId())))) {
                if (list == null) {
                    list = new ArrayList<>();
                }
                list.add(String.valueOf(room.getId()));
                com.bytedance.android.livesdk.ao.b.bJ.setValue(list);
                b(firstChargeCheck);
            }
        }
    }

    private String a(FirstChargeCheck firstChargeCheck) {
        FirstChargeCheck.FirstChargeCheckExtra extra;
        List panelBottomDesc;
        StringBuilder sb = new StringBuilder();
        if (firstChargeCheck != null && firstChargeCheck.getExtra() != null && (panelBottomDesc = (extra = firstChargeCheck.getExtra()).getPanelBottomDesc()) != null && !panelBottomDesc.isEmpty()) {
            Iterator it = extra.getPanelBottomDesc().iterator();
            while (it.hasNext()) {
                FirstChargeCheck.FirstChargeCheckExtra.RichTextModel richTextModel = (FirstChargeCheck.FirstChargeCheckExtra.RichTextModel) ZeusTransformUtils.preCheckCast(it.next(), FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.class, "com.byted.broadcast.lite");
                if (richTextModel != null && !TextUtils.isEmpty(richTextModel.getText()) && (TextUtils.equals(richTextModel.getType(), "text") || TextUtils.equals(richTextModel.getType(), "rich_text"))) {
                    sb.append(richTextModel.getText());
                }
            }
        }
        return sb.toString();
    }

    private void b(FirstChargeCheck firstChargeCheck) {
        this.d.removeAllViews();
        c(firstChargeCheck);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveGiftFirstChargeWidget$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class AnonymousClass1 implements l.a {
        final /* synthetic */ FirstChargeCheck a;

        AnonymousClass1(FirstChargeCheck firstChargeCheck) {
            this.a = firstChargeCheck;
        }

        @Override // com.bytedance.android.livesdk.chatroom.utils.l.a
        public void a(Bitmap bitmap) {
            if (bitmap == null) {
                return;
            }
            LiveGiftFirstChargeWidget.this.a(this.a, bitmap);
            LiveGiftFirstChargeWidget.this.c = new AnimatorSet();
            LiveGiftFirstChargeWidget.this.d.clearAnimation();
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(LiveGiftFirstChargeWidget.this.d, "scaleX", 0.8f, 1.0f, 1.0f);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(LiveGiftFirstChargeWidget.this.d, "scaleY", 0.8f, 1.0f, 1.0f);
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(LiveGiftFirstChargeWidget.this.d, "alpha", 0.0f, 1.0f, 1.0f);
            LiveGiftFirstChargeWidget.this.d.setPivotX(an.b() - an.a(72.0f));
            LiveGiftFirstChargeWidget.this.d.setPivotY(bitmap.getHeight() / 2);
            LiveGiftFirstChargeWidget.this.c.setDuration(300L);
            LiveGiftFirstChargeWidget.this.c.play(ofFloat).with(ofFloat2).with(ofFloat3);
            LiveGiftFirstChargeWidget.this.c.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveGiftFirstChargeWidget.1.1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    UIUtils.setViewVisibility(LiveGiftFirstChargeWidget.this.d, 0);
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    LiveGiftFirstChargeWidget.this.e.add(Observable.timer(5000L, TimeUnit.MILLISECONDS).compose(com.bytedance.android.live.core.rxutils.j.a()).subscribe(new Consumer<Long>() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveGiftFirstChargeWidget.1.1.1
                        public /* synthetic */ void accept(Object obj) throws Exception {
                            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
                        }

                        public void a(Long l) throws Exception {
                            LiveGiftFirstChargeWidget.this.a(false);
                        }
                    }));
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    LiveGiftFirstChargeWidget.this.a(false);
                }
            });
            LiveGiftFirstChargeWidget.this.c.start();
            HashMap hashMap = new HashMap();
            hashMap.put("location_from", "recharge");
            hashMap.put("content", "supercard");
            com.bytedance.android.livesdk.log.h.a().a("livesdk_gift_bubble_show", hashMap, new Object[]{Room.class, s.class});
        }

        @Override // com.bytedance.android.livesdk.chatroom.utils.l.a
        public void a(Exception exc) {
            LiveGiftFirstChargeWidget.this.a(true);
        }
    }

    private void c(FirstChargeCheck firstChargeCheck) {
        com.bytedance.android.livesdk.chatroom.utils.l.a(this.d, firstChargeCheck.getExtra().getNewPanelBottomBgImg(), com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), new AnonymousClass1(firstChargeCheck));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(FirstChargeCheck firstChargeCheck, Bitmap bitmap) {
        if (bi.a(this.d, firstChargeCheck.getExtra().getPanelBottomDesc(), an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_bottom_first_charge_height, "dimen", "ttlive_gift_bottom_first_charge_height")), "#FFFFFF", 13)) {
            return;
        }
        ImageView imageView = new ImageView(this.context);
        imageView.setLayoutParams(new LinearLayout.LayoutParams((bitmap.getWidth() / bitmap.getHeight()) * an.a(32.0f), -1));
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageBitmap(bitmap);
        this.d.addView(imageView);
    }

    public void a_() {
        if (!this.e.isDisposed()) {
            this.e.dispose();
        }
        if (this.dataCenter != null) {
            this.dataCenter.a(this);
        }
        this.a.a((LifecycleOwner) this);
        a(true);
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_base_gift_first_charge_widget, "layout", "ttlive_base_gift_first_charge_widget");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        UIUtils.setViewVisibility(this.b, 8);
        UIUtils.setViewVisibility(this.d, 8);
        AnimatorSet animatorSet = this.c;
        if (animatorSet == null || !z) {
            return;
        }
        animatorSet.cancel();
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (dVar == null || dVar.b() == null || !"data_first_charge_in_room".equals(dVar.a())) {
            return;
        }
        b();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == ZeusTransformUtils.mapRes(R.id.first_charge_tip, "id", "first_charge_tip") || view.getId() == ZeusTransformUtils.mapRes(R.id.first_charge_container, "id", "first_charge_container")) {
            if (((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
                c();
            } else {
                com.bytedance.android.livesdk.gift.util.a.a(new GiftStateMachineConfig.b.g(1001));
            }
        }
    }

    private void c() {
        FirstChargeCheck firstChargeCheck = (FirstChargeCheck) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_first_charge_in_room", (Object) null), FirstChargeCheck.class, "com.byted.broadcast.lite");
        if (firstChargeCheck != null && firstChargeCheck.getExtra() != null) {
            String panelBottomSchemeUrl = firstChargeCheck.getExtra().getPanelBottomSchemeUrl();
            if (!TextUtils.isEmpty(panelBottomSchemeUrl)) {
                ((com.bytedance.android.livesdk.schema.interfaces.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.livesdk.schema.interfaces.b.class), com.bytedance.android.livesdk.schema.interfaces.b.class, "com.byted.broadcast.lite")).handle(this.context, panelBottomSchemeUrl);
                HashMap hashMap = new HashMap();
                hashMap.put("location_from", "recharge");
                com.bytedance.android.livesdk.log.h.a().a("livesdk_gift_bubble_click", hashMap, new Object[]{Room.class, s.class});
                return;
            }
        }
        com.bytedance.android.livesdk.gift.util.a.a(new GiftStateMachineConfig.b.i(null));
    }
}
