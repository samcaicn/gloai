package com.bytedance.android.livesdk.chatroom.barrage.viewholder;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.ae;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livesdk.chatroom.barrage.setting.a;
import com.bytedance.android.livesdk.chatroom.event.GiftDanmakuEvent;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.model.BarrageSettingFont;
import com.bytedance.common.utility.UIUtils;
import com.ss.ugc.live.barrage.barrage.AbsBarrage;
import com.ss.ugc.live.barrage.barrage.ViewWrapperBarrage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;

/* compiled from: GiftDanmakuViewHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J*\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u001dH\u0007J\u0018\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020 H\u0007R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/barrage/viewholder/GiftDanmakuViewHolder;", "", "itemView", "Landroid/view/View;", "config", "Lcom/ss/ugc/live/barrage/barrage/AbsBarrage$Config;", "(Landroid/view/View;Lcom/ss/ugc/live/barrage/barrage/AbsBarrage$Config;)V", "getConfig", "()Lcom/ss/ugc/live/barrage/barrage/AbsBarrage$Config;", "giftBarrageLayout", "giftContentLayout", "giftGroupCountLayout", "getItemView", "()Landroid/view/View;", "ivGiftIcon", "Landroid/widget/ImageView;", "tvGiftComboCount", "Landroid/widget/TextView;", "tvGiftComboPrefix", "tvGiftDescription", "tvGiftGroupCount", "tvGiftGroupCountPrefix", "bindBarrage", "", "giftDanmaku", "Lcom/bytedance/android/livesdk/chatroom/event/GiftDanmakuEvent;", "barrage", "Lcom/ss/ugc/live/barrage/barrage/ViewWrapperBarrage;", "action", "Lkotlin/Function0;", "bindView", "danmakuSettingConfig", "Lcom/bytedance/android/livesdk/chatroom/barrage/setting/DanmakuSettingConfig;", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.barrage.d.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GiftDanmakuViewHolder {
    private final View a;
    private final ImageView b;
    private final TextView c;
    private final TextView d;
    private final View e;
    private final TextView f;
    private final View g;
    private final TextView h;
    private final TextView i;
    private final View j;
    private final a.b k;

    public GiftDanmakuViewHolder(View view, a.b bVar) {
        l.d(view, "itemView");
        l.d(bVar, "config");
        this.j = view;
        this.k = bVar;
        RelativeLayout relativeLayout = (RelativeLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.gift_content_layout, "id", "gift_content_layout")), RelativeLayout.class, "com.byted.broadcast.lite");
        l.b(relativeLayout, "itemView.gift_content_layout");
        this.a = (View) ZeusTransformUtils.preCheckCast(relativeLayout, View.class, "com.byted.broadcast.lite");
        ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_gift_icon, "id", "iv_gift_icon")), ImageView.class, "com.byted.broadcast.lite");
        l.b(imageView, "itemView.iv_gift_icon");
        this.b = imageView;
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_gift_description, "id", "tv_gift_description")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView, "itemView.tv_gift_description");
        this.c = textView;
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_gift_combo_count, "id", "tv_gift_combo_count")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView2, "itemView.tv_gift_combo_count");
        this.d = textView2;
        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.gift_group_count_layout, "id", "gift_group_count_layout")), LinearLayout.class, "com.byted.broadcast.lite");
        l.b(linearLayout, "itemView.gift_group_count_layout");
        this.e = (View) ZeusTransformUtils.preCheckCast(linearLayout, View.class, "com.byted.broadcast.lite");
        TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_gift_group_count, "id", "tv_gift_group_count")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView3, "itemView.tv_gift_group_count");
        this.f = textView3;
        FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.gift_barrage_layout, "id", "gift_barrage_layout")), FrameLayout.class, "com.byted.broadcast.lite");
        l.b(frameLayout, "itemView.gift_barrage_layout");
        this.g = (View) ZeusTransformUtils.preCheckCast(frameLayout, View.class, "com.byted.broadcast.lite");
        TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_gift_combo_prefix, "id", "tv_gift_combo_prefix")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView4, "itemView.tv_gift_combo_prefix");
        this.h = textView4;
        TextView textView5 = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_gift_group_count_prefix, "id", "tv_gift_group_count_prefix")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView5, "itemView.tv_gift_group_count_prefix");
        this.i = textView5;
    }

    /* renamed from: a, reason: from getter */
    public final View getJ() {
        return this.j;
    }

    /* renamed from: b, reason: from getter */
    public final a.b getK() {
        return this.k;
    }

    public final GiftDanmakuViewHolder a(GiftDanmakuEvent giftDanmakuEvent, com.bytedance.android.livesdk.chatroom.barrage.setting.a aVar) {
        int a2;
        l.d(giftDanmakuEvent, "giftDanmaku");
        l.d(aVar, "danmakuSettingConfig");
        this.a.setBackgroundResource(giftDanmakuEvent.getF());
        this.c.setText((CharSequence) ZeusTransformUtils.preCheckCast(giftDanmakuEvent.getE(), CharSequence.class, "com.byted.broadcast.lite"));
        this.d.setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(giftDanmakuEvent.getH()) + " ", CharSequence.class, "com.byted.broadcast.lite"));
        if (giftDanmakuEvent.getG() <= 1) {
            UIUtils.setViewVisibility(this.e, 8);
        } else {
            UIUtils.setViewVisibility(this.e, 0);
            this.f.setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(giftDanmakuEvent.getG()), CharSequence.class, "com.byted.broadcast.lite"));
        }
        this.a.setAlpha(aVar.e() / 100.0f);
        View view = this.e;
        a.C0055a b = aVar.b();
        l.b(b, "danmakuSettingConfig.curBarrageAttrs");
        ae.b(view, b.g());
        View view2 = (View) ZeusTransformUtils.preCheckCast(this.b, View.class, "com.byted.broadcast.lite");
        a.C0055a b2 = aVar.b();
        l.b(b2, "danmakuSettingConfig.curBarrageAttrs");
        ae.b(view2, b2.b());
        View view3 = (View) ZeusTransformUtils.preCheckCast(this.b, View.class, "com.byted.broadcast.lite");
        a.C0055a b3 = aVar.b();
        l.b(b3, "danmakuSettingConfig.curBarrageAttrs");
        ae.a(view3, b3.b());
        View view4 = this.a;
        a.C0055a b4 = aVar.b();
        l.b(b4, "danmakuSettingConfig.curBarrageAttrs");
        view4.setPadding(b4.b(), -3, -3, -3);
        this.b.setAlpha(aVar.e() / 100.0f);
        this.e.setAlpha(aVar.e() / 100.0f);
        View view5 = this.a;
        a.C0055a b5 = aVar.b();
        l.b(b5, "danmakuSettingConfig.curBarrageAttrs");
        ae.b(view5, b5.c());
        TextView textView = this.c;
        l.b(aVar.b(), "danmakuSettingConfig.curBarrageAttrs");
        textView.setTextSize(0, r0.d());
        TextView textView2 = this.h;
        l.b(aVar.b(), "danmakuSettingConfig.curBarrageAttrs");
        textView2.setTextSize(0, r0.e());
        TextView textView3 = this.d;
        l.b(aVar.b(), "danmakuSettingConfig.curBarrageAttrs");
        textView3.setTextSize(0, r0.f());
        TextView textView4 = this.i;
        l.b(aVar.b(), "danmakuSettingConfig.curBarrageAttrs");
        textView4.setTextSize(0, r0.h());
        TextView textView5 = this.f;
        l.b(aVar.b(), "danmakuSettingConfig.curBarrageAttrs");
        textView5.setTextSize(0, r0.h());
        BarrageSettingFont d = aVar.d();
        if (d != null) {
            int i = e.a[d.ordinal()];
            if (i == 1) {
                a2 = an.a(15.0f);
            } else if (i == 2) {
                a2 = an.a(12.0f);
            } else if (i == 3) {
                a2 = an.a(9.0f);
            }
            ae.d(this.e, a2);
            return this;
        }
        a2 = an.a(9.0f);
        ae.d(this.e, a2);
        return this;
    }

    public static /* synthetic */ void a(GiftDanmakuViewHolder giftDanmakuViewHolder, GiftDanmakuEvent giftDanmakuEvent, g gVar, Function0 function0, int i, Object obj) {
        Function0<ab> function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        if ((i & 4) != 0) {
            function02 = (Function0) ZeusTransformUtils.preCheckCast((Object) null, Function0.class, "com.byted.broadcast.lite");
        }
        giftDanmakuViewHolder.a(giftDanmakuEvent, gVar, function02);
    }

    public final void a(GiftDanmakuEvent giftDanmakuEvent, g gVar, Function0<ab> function0) {
        Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        l.d(giftDanmakuEvent, "giftDanmaku");
        l.d(gVar, "barrage");
        ((IHostFrescoHelper) ZeusTransformUtils.preCheckCast(e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite")).loadFirstAvailableImageBitmap(giftDanmakuEvent.getD(), (IHostFrescoHelper.GetBitmapCallBack) ZeusTransformUtils.preCheckCast(new a(this, gVar, function02), IHostFrescoHelper.GetBitmapCallBack.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: GiftDanmakuViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/chatroom/barrage/viewholder/GiftDanmakuViewHolder$bindBarrage$1", "Lcom/bytedance/android/livehostapi/foundation/IHostFrescoHelper$GetBitmapCallBack;", "fail", "", "failObject", "Lcom/bytedance/android/livehostapi/foundation/IHostFrescoHelper$BitmapDataSource;", "onNewResultImpl", "bitmap", "Landroid/graphics/Bitmap;", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.barrage.d.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements IHostFrescoHelper.GetBitmapCallBack {
        final /* synthetic */ GiftDanmakuViewHolder a;
        final /* synthetic */ g b;
        final /* synthetic */ Function0 c;

        @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
        public void fail(IHostFrescoHelper.BitmapDataSource failObject) {
        }

        a(GiftDanmakuViewHolder giftDanmakuViewHolder, g gVar, Function0 function0) {
            Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
            this.a = giftDanmakuViewHolder;
            this.b = gVar;
            this.c = function02;
        }

        @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
        public void onNewResultImpl(Bitmap bitmap) {
            Bitmap a;
            if (bitmap == null || bitmap.isRecycled() || (a = com.bytedance.android.livesdk.gift.effect.c.a.a.a(bitmap)) == null || a.isRecycled()) {
                return;
            }
            this.a.b.setImageBitmap(a);
            this.b.s();
            this.b.t();
            Function0 function0 = this.c;
            if (function0 != null) {
            }
        }
    }
}
