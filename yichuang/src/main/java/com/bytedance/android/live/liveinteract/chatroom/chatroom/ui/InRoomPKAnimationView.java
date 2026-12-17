package com.bytedance.android.live.liveinteract.chatroom.chatroom.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.resources.AssetsModel;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.f;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.g;
import com.bytedance.android.livesdk.utils.e;
import com.bytedance.common.utility.UIUtils;
import com.facebook.drawee.backends.pipeline.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class InRoomPKAnimationView extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    private View f5242a;

    /* renamed from: b, reason: collision with root package name */
    private HSImageView f5243b;

    /* renamed from: c, reason: collision with root package name */
    private TextView f5244c;
    private View d;
    private HSImageView e;
    private TextView f;
    private Disposable g;
    private HSImageView h;
    private int i;

    public InRoomPKAnimationView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
        b();
    }

    private void b() {
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_inroom_pk_animation, "layout", "ttlive_view_inroom_pk_animation"), this, true, "com.byted.broadcast.lite");
        this.f5242a = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.group_left, "id", "group_left"));
        this.f5243b = (HSImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.head_left, "id", "head_left")), HSImageView.class, "com.byted.broadcast.lite");
        this.f5244c = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_title_left, "id", "tv_title_left")), TextView.class, "com.byted.broadcast.lite");
        this.d = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.group_right, "id", "group_right"));
        this.e = (HSImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.head_right, "id", "head_right")), HSImageView.class, "com.byted.broadcast.lite");
        this.f = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_title_right, "id", "tv_title_right")), TextView.class, "com.byted.broadcast.lite");
        this.h = (HSImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.iv_animation, "id", "iv_animation")), HSImageView.class, "com.byted.broadcast.lite");
        int screenWidth = (int) ((UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) / 2) + UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 30.0f));
        this.i = screenWidth;
        UIUtils.updateLayout(this.f5242a, screenWidth, -3);
        UIUtils.updateLayoutMargin(this.f5242a, -this.i, -3, -3, -3);
        UIUtils.updateLayout(this.d, this.i, -3);
        UIUtils.updateLayoutMargin(this.d, -3, -3, -this.i, -3);
    }

    public void a(String str, ImageModel imageModel) {
        TextView textView = this.f5244c;
        if (textView != null) {
            textView.setText(str);
        }
        l.a(this.f5243b, imageModel, ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"), -340459, UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 1.0f), (z.a) null);
    }

    public void b(String str, ImageModel imageModel) {
        TextView textView = this.f;
        if (textView != null) {
            textView.setText(str);
        }
        l.a(this.e, imageModel, ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"), -340459, UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 1.0f), (z.a) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final Uri uri) {
        setVisibility(0);
        ValueAnimator ofInt = ValueAnimator.ofInt(-this.i, 0);
        ofInt.setDuration(375L);
        ofInt.setInterpolator(new AccelerateInterpolator(2.0f));
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.-$$Lambda$InRoomPKAnimationView$ou4IaSDHh7FWr_YZ2RSXZAA4E6A
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                InRoomPKAnimationView.this.a(valueAnimator);
            }
        });
        ofInt.start();
        Observable.timer(300L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.-$$Lambda$InRoomPKAnimationView$Sfe7ZgDOa5oocAs3e74PfFutBis
            public final void accept(Object obj) {
                InRoomPKAnimationView.this.a(uri, (Long) obj);
            }
        });
        this.g = Observable.timer(1525L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.-$$Lambda$InRoomPKAnimationView$NuEL1TbLarnVn5ixV9zA3W56tu4
            public final void accept(Object obj) {
                InRoomPKAnimationView.this.a((Long) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.-$$Lambda$lWHeFLNpgoRF5Mc-qX9gHqhQJaQ
            public final void accept(Object obj) {
                ((Throwable) obj).printStackTrace();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ValueAnimator valueAnimator) {
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        UIUtils.updateLayoutMargin(this.d, -3, -3, intValue, -3);
        UIUtils.updateLayoutMargin(this.f5242a, intValue, -3, -3, -3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Uri uri, Long l) throws Exception {
        this.h.setController(((e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(uri).c(true), e.class, "com.byted.broadcast.lite")).j());
        this.h.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l) throws Exception {
        setVisibility(8);
    }

    public void a() {
        f assetsManager;
        g gVar = new g() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.InRoomPKAnimationView.1
            public void a(Throwable th) {
            }

            public void a(long j, String str) {
                e.b a2 = com.bytedance.android.livesdk.utils.e.a(str);
                String a3 = a2 != null ? a2.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(InRoomPKAnimationView.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) : null;
                if (TextUtils.isEmpty(a3)) {
                    return;
                }
                InRoomPKAnimationView.this.a(new Uri.Builder().scheme("file").path(a3).build());
            }
        };
        long b2 = LiveSettingKeys.ASSET_ANIM_ID_MAP.getValue() == null ? 0L : ((com.bytedance.android.livesdk.ITobTaskMgrProxy.b) ZeusTransformUtils.preCheckCast(LiveSettingKeys.ASSET_ANIM_ID_MAP.getValue(), com.bytedance.android.livesdk.ITobTaskMgrProxy.b.class, "com.byted.broadcast.lite")).b();
        if (com.bytedance.android.live.m.e.a(IGiftService.class) == null || (assetsManager = ((IGiftService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).getAssetsManager()) == null) {
            return;
        }
        AssetsModel c2 = assetsManager.c(b2);
        if (c2 == null) {
            com.bytedance.android.livesdk.u.e.a("资源列表中找不到这个PK特效", String.valueOf(b2));
        } else if (c2.getResourceType() != 6) {
            com.bytedance.android.livesdk.u.e.a("获取到的特效资源不是PK特效", String.valueOf(b2));
        } else {
            assetsManager.a(b2, gVar, 4);
        }
    }
}
