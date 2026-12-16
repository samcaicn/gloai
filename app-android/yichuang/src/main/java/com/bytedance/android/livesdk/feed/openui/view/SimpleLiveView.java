package com.bytedance.android.livesdk.feed.openui.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.utils.x;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.feed.openui.LiveCoverConfigExtend;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.utils.u;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomIntentBuilder;
import com.bytedance.android.livesdkapi.depend.model.live.ExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.android.livesdkapi.feed.model.LiveCoverConfig;
import com.bytedance.android.livesdkapi.view.LiveCircleView;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: SimpleLiveView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0007H\u0002J9\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u001bJ9\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u001dJH\u0010\u001e\u001a\u00020\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010\n2\u0006\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002J\b\u0010(\u001a\u00020\u0012H\u0002J\b\u0010)\u001a\u00020\u0012H\u0002J\b\u0010*\u001a\u00020\u0012H\u0002J\b\u0010+\u001a\u00020\u0012H\u0014J\b\u0010,\u001a\u00020\u0012H\u0014J\u0006\u0010-\u001a\u00020\u0012R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/bytedance/android/livesdk/feed/openui/view/SimpleLiveView;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "enterFromMerge", "", "hasLabel", "", "isViewValid", "liveFeedUrl", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "adjustNameLayout", "", "labelWidth", "bindRank", "rankItem", "Lcom/bytedance/android/live/base/model/rank/FeedRankItem;", "feedUrl", "liveCoverConfig", "Lcom/bytedance/android/livesdkapi/feed/model/LiveCoverConfig;", "position", "(Lcom/bytedance/android/live/base/model/rank/FeedRankItem;Ljava/lang/String;Ljava/lang/String;Lcom/bytedance/android/livesdkapi/feed/model/LiveCoverConfig;Ljava/lang/Integer;)V", "bindRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Ljava/lang/String;Ljava/lang/String;Lcom/bytedance/android/livesdkapi/feed/model/LiveCoverConfig;Ljava/lang/Integer;)V", "bindUser", "user", "Lcom/bytedance/android/live/base/model/user/User;", "contentLabel", "Lcom/bytedance/android/live/base/model/ImageModel;", IHostAction.BUNDLE_TITLE, "enableRank", "rank", "", "count", "enterRoom", "initView", "logLiveShow", "onAttachedToWindow", "onDetachedFromWindow", "onShow", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class SimpleLiveView extends RelativeLayout {
    private Room a;
    private String b;
    private boolean c;
    private boolean d;
    private String e;
    private HashMap f;

    public SimpleLiveView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 4, null);
    }

    public View a(int i) {
        if (this.f == null) {
            this.f = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.f.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public /* synthetic */ SimpleLiveView(Context context, AttributeSet attributeSet, int i, int i2, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SimpleLiveView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3, r4, r5)
            java.lang.String r3 = "unknown"
            r2.b = r3
            java.lang.String r3 = ""
            r2.e = r3
            r2.b()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.openui.view.SimpleLiveView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private final void b() {
        ZeusTransformUtils.inflate((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.layout.ttlive_feed_item_simple_live, "layout", "ttlive_feed_item_simple_live"), (ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
    }

    public final void a(com.bytedance.android.live.base.model.rank.a aVar, String str, String str2, LiveCoverConfig liveCoverConfig, Integer num) {
        l.d(aVar, "rankItem");
        l.d(str, "feedUrl");
        User user = aVar.a;
        this.e = str;
        this.a = aVar.a();
        com.bytedance.android.live.base.model.rank.c cVar = aVar.f;
        String a2 = com.bytedance.android.livesdk.feed.p.b.a(cVar != null ? cVar.d : 0L);
        if (str2 == null) {
            str2 = "unknown";
        }
        this.b = str2;
        com.bytedance.android.live.base.model.rank.c cVar2 = aVar.f;
        ImageModel imageModel = cVar2 != null ? cVar2.g : null;
        com.bytedance.android.live.base.model.rank.c cVar3 = aVar.f;
        String str3 = cVar3 != null ? cVar3.c : null;
        long j = aVar.c;
        l.b(a2, "count");
        a(user, imageModel, str3, true, j, a2, liveCoverConfig);
    }

    public final void a(Room room, String str, String str2, LiveCoverConfig liveCoverConfig, Integer num) {
        String title;
        l.d(room, "room");
        l.d(str, "feedUrl");
        this.a = room;
        this.e = str;
        if (str2 == null) {
            str2 = "unknown";
        }
        this.b = str2;
        User owner = room.getOwner();
        if (room.isMediaRoom()) {
            User owner2 = room.getOwner();
            title = owner2 != null ? owner2.getRealNickName() : null;
        } else {
            title = room.getTitle();
        }
        String a2 = u.a(room);
        ImageModel imageModel = room.contentLabel;
        l.b(a2, "userCountStr");
        a(owner, imageModel, title, false, 0L, a2, liveCoverConfig);
    }

    private final void a(User user, ImageModel imageModel, String str, boolean z, long j, String str2, LiveCoverConfig liveCoverConfig) {
        if (user == null) {
            return;
        }
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_anchor_name, "id", "tv_anchor_name")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView, "tv_anchor_name");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(user.getNickName(), CharSequence.class, "com.byted.broadcast.lite"));
        if (user.getAvatarThumb() == null) {
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_avatar, "id", "iv_avatar")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView, "iv_avatar");
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context, "context");
            hSImageView.setBackground(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getDrawable(ZeusTransformUtils.mapRes(R.drawable.ttlive_img_avatar_empty, "drawable", "ttlive_img_avatar_empty")));
        } else {
            HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_avatar, "id", "iv_avatar")), HSImageView.class, "com.byted.broadcast.lite");
            ImageModel avatarThumb = user.getAvatarThumb();
            HSImageView hSImageView3 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_avatar, "id", "iv_avatar")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView3, "iv_avatar");
            int width = hSImageView3.getWidth();
            HSImageView hSImageView4 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_avatar, "id", "iv_avatar")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView4, "iv_avatar");
            com.bytedance.android.livesdk.chatroom.utils.l.b(hSImageView2, avatarThumb, width, hSImageView4.getHeight(), ZeusTransformUtils.mapRes(R.drawable.ttlive_img_avatar_empty, "drawable", "ttlive_img_avatar_empty"));
        }
        if (imageModel != null && (liveCoverConfig == null || liveCoverConfig.getEnableContentLabel())) {
            this.d = true;
            UIUtils.setViewVisibility((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_content_label, "id", "iv_content_label")), HSImageView.class, "com.byted.broadcast.lite"), 0);
            x.a(imageModel).a((z.a) ZeusTransformUtils.preCheckCast(new a(), z.a.class, "com.byted.broadcast.lite")).a((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_content_label, "id", "iv_content_label")), HSImageView.class, "com.byted.broadcast.lite"));
        } else {
            this.d = false;
            UIUtils.setViewVisibility((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_content_label, "id", "iv_content_label")), HSImageView.class, "com.byted.broadcast.lite"), 8);
            post((Runnable) ZeusTransformUtils.preCheckCast(new b(), Runnable.class, "com.byted.broadcast.lite"));
        }
        if (liveCoverConfig != null && ZeusTransformUtils.instanceOf(liveCoverConfig, LiveCoverConfigExtend.class)) {
            LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.live_tag_layout, "id", "live_tag_layout")), LinearLayout.class, "com.byted.broadcast.lite");
            l.b(linearLayout, "live_tag_layout");
            if (ZeusTransformUtils.instanceOf(linearLayout.getBackground(), GradientDrawable.class)) {
                LinearLayout linearLayout2 = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.live_tag_layout, "id", "live_tag_layout")), LinearLayout.class, "com.byted.broadcast.lite");
                l.b(linearLayout2, "live_tag_layout");
                Drawable background = linearLayout2.getBackground();
                if (background == null) {
                    throw new kotlin.u("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                }
                GradientDrawable gradientDrawable = (GradientDrawable) ZeusTransformUtils.preCheckCast(background, GradientDrawable.class, "com.byted.broadcast.lite");
                Integer a2 = ((LiveCoverConfigExtend) ZeusTransformUtils.preCheckCast(liveCoverConfig, LiveCoverConfigExtend.class, "com.byted.broadcast.lite")).getA();
                if (a2 != null) {
                    int intValue = ((Number) ZeusTransformUtils.preCheckCast(a2, Number.class, "com.byted.broadcast.lite")).intValue();
                    gradientDrawable.setColor(intValue);
                    ((LiveCircleView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_live_circle, "id", "iv_live_circle")), LiveCircleView.class, "com.byted.broadcast.lite")).setColors(intValue, intValue);
                }
            }
            if (((LiveCoverConfigExtend) ZeusTransformUtils.preCheckCast(liveCoverConfig, LiveCoverConfigExtend.class, "com.byted.broadcast.lite")).getI()) {
                View a3 = a(ZeusTransformUtils.mapRes(R.id.iv_douyin_label, "id", "iv_douyin_label"));
                l.b(a3, "iv_douyin_label");
                ay.a(a3, true);
                LinearLayout linearLayout3 = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.live_tag_layout, "id", "live_tag_layout")), LinearLayout.class, "com.byted.broadcast.lite");
                l.b(linearLayout3, "live_tag_layout");
                linearLayout3.getLayoutParams().width = an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_feed_douyin_label_layout_width, "dimen", "ttlive_feed_douyin_label_layout_width"));
            } else {
                View a4 = a(ZeusTransformUtils.mapRes(R.id.iv_douyin_label, "id", "iv_douyin_label"));
                l.b(a4, "iv_douyin_label");
                ay.a(a4, false);
                LinearLayout linearLayout4 = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.live_tag_layout, "id", "live_tag_layout")), LinearLayout.class, "com.byted.broadcast.lite");
                l.b(linearLayout4, "live_tag_layout");
                linearLayout4.getLayoutParams().width = an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_feed_none_douyin_label_layout_width, "dimen", "ttlive_feed_none_douyin_label_layout_width"));
            }
        }
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_room_title, "id", "tv_room_title")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView2, "tv_room_title");
        textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        if (liveCoverConfig != null && ZeusTransformUtils.instanceOf(liveCoverConfig, LiveCoverConfigExtend.class)) {
            if (((LiveCoverConfigExtend) ZeusTransformUtils.preCheckCast(liveCoverConfig, LiveCoverConfigExtend.class, "com.byted.broadcast.lite")).getH()) {
                TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_rank_num, "id", "tv_rank_num")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView3, "tv_rank_num");
                textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(j), CharSequence.class, "com.byted.broadcast.lite"));
                TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_rank_num, "id", "tv_rank_num")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView4, "tv_rank_num");
                textView4.setVisibility(0);
                if (j < 4) {
                    ((TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_rank_num, "id", "tv_rank_num")), TextView.class, "com.byted.broadcast.lite")).setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_feed_open_d2_71, "color", "ttlive_feed_open_d2_71")));
                } else {
                    ((TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_rank_num, "id", "tv_rank_num")), TextView.class, "com.byted.broadcast.lite")).setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_feed_open_d2_72, "color", "ttlive_feed_open_d2_72")));
                }
            } else {
                TextView textView5 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_rank_num, "id", "tv_rank_num")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView5, "tv_rank_num");
                textView5.setVisibility(8);
            }
        }
        TextView textView6 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_audience_count, "id", "tv_audience_count")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView6, "tv_audience_count");
        textView6.setText((CharSequence) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_feed_people, "string", "ttlive_feed_people"), str2), CharSequence.class, "com.byted.broadcast.lite"));
        setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: SimpleLiveView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J(\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u000f"}, d2 = {"com/bytedance/android/livesdk/feed/openui/view/SimpleLiveView$bindUser$1", "Lcom/bytedance/android/live/core/utils/ImageUtil$ImageLoadListener;", "onLoadFailed", "", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "e", "Ljava/lang/Exception;", "onLoadStarted", "onLoadSuccess", "width", "", "height", "fromNetwork", "", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements z.a {
        public void a(ImageModel imageModel) {
            l.d(imageModel, "imageModel");
        }

        public void a(ImageModel imageModel, Exception exc) {
            l.d(imageModel, "imageModel");
            l.d(exc, "e");
        }

        a() {
        }

        public void a(ImageModel imageModel, int i, int i2, boolean z) {
            l.d(imageModel, "imageModel");
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(SimpleLiveView.this.a(ZeusTransformUtils.mapRes(R.id.iv_content_label, "id", "iv_content_label")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView, "iv_content_label");
            ViewGroup.LayoutParams layoutParams = hSImageView.getLayoutParams();
            l.b(layoutParams, "iv_content_label.layoutParams");
            layoutParams.width = (int) (layoutParams.height * (i / i2));
            HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(SimpleLiveView.this.a(ZeusTransformUtils.mapRes(R.id.iv_content_label, "id", "iv_content_label")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView2, "iv_content_label");
            hSImageView2.setLayoutParams(layoutParams);
            SimpleLiveView.this.post((Runnable) ZeusTransformUtils.preCheckCast(new RunnableC0105a(layoutParams), Runnable.class, "com.byted.broadcast.lite"));
        }

        /* compiled from: SimpleLiveView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.feed.openui.view.SimpleLiveView$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class RunnableC0105a implements Runnable {
            final /* synthetic */ ViewGroup.LayoutParams b;

            RunnableC0105a(ViewGroup.LayoutParams layoutParams) {
                this.b = layoutParams;
            }

            @Override // java.lang.Runnable
            public final void run() {
                SimpleLiveView.this.a(true, this.b.width);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SimpleLiveView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            SimpleLiveView.this.a(false, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SimpleLiveView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SimpleLiveView.this.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z, int i) {
        if (this.c) {
            RelativeLayout relativeLayout = (RelativeLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.view_name_container, "id", "view_name_container")), RelativeLayout.class, "com.byted.broadcast.lite");
            l.b(relativeLayout, "view_name_container");
            int measuredWidth = relativeLayout.getMeasuredWidth();
            if (z) {
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_anchor_name, "id", "tv_anchor_name")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView, "tv_anchor_name");
                textView.setMaxWidth((measuredWidth - i) - an.a(8.0f));
            } else {
                TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_anchor_name, "id", "tv_anchor_name")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView2, "tv_anchor_name");
                textView2.setMaxWidth(measuredWidth);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        Bundle bundle = new Bundle();
        Room room = this.a;
        bundle.putString(DefaultLivePlayerActivity.LOG_PB, room != null ? room.getLog_pb() : null);
        Room room2 = this.a;
        bundle.putString("request_id", room2 != null ? room2.getRequestId() : null);
        bundle.putString("enter_from_merge", this.b);
        bundle.putString("enter_method", "main_tab");
        Room room3 = this.a;
        bundle.putString("anchor_id", room3 != null ? room3.getOwnerUserId() : null);
        bundle.putString("live.intent.extra.EXTRA_LIVE_FEED_URL_NEW", this.e);
        Bundle buildBundle = LiveRoomIntentBuilder.buildBundle((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.a, "homepage_hot", bundle);
        if (buildBundle == null || TTLiveSDK.hostService() == null || TTLiveSDK.hostService().action() == null) {
            return;
        }
        buildBundle.putAll(ArgumentsBuilder.buildRoomArgs(this.a));
        if (buildBundle.get("live.intent.extra.USER_ID") == null) {
            Room room4 = this.a;
            buildBundle.putString("live.intent.extra.USER_ID", room4 != null ? room4.getOwnerUserId() : null);
        }
        com.bytedance.android.livesdk.feed.log.b.a().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), bundle);
        IHostAction action = TTLiveSDK.hostService().action();
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        Room room5 = this.a;
        action.startLive(context, room5 != null ? room5.getId() : 0L, buildBundle);
    }

    public final void a() {
        d();
    }

    private final void d() {
        String str;
        String str2;
        Room room;
        ExtraInfo extraInfo;
        ExtraInfo extraInfo2;
        String log_pb;
        Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("enter_from_merge", this.b);
        map.put("enter_method", "main_tab");
        Room room2 = this.a;
        String str3 = "";
        if (room2 == null || (str = room2.getOwnerUserId()) == null) {
            str = "";
        }
        map.put("anchor_id", str);
        Room room3 = this.a;
        map.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room3 != null ? Long.valueOf(room3.getId()) : null));
        map.put("action_type", "click");
        Room room4 = this.a;
        if (room4 == null || (str2 = room4.getRequestId()) == null) {
            str2 = "";
        }
        map.put("request_id", str2);
        Room room5 = this.a;
        if (room5 != null && (log_pb = room5.getLog_pb()) != null) {
            str3 = log_pb;
        }
        map.put(DefaultLivePlayerActivity.LOG_PB, str3);
        Room room6 = this.a;
        if ((room6 != null ? room6.extra : null) != null && ((room = this.a) == null || (extraInfo2 = room.extra) == null || extraInfo2.xiguaUid != 0)) {
            Room room7 = this.a;
            String valueOf = String.valueOf((room7 == null || (extraInfo = room7.extra) == null) ? null : Long.valueOf(extraInfo.xiguaUid));
            l.b(valueOf, "java.lang.String.valueOf(room?.extra?.xiguaUid)");
            map.put("xg_uid", valueOf);
        }
        Room room8 = this.a;
        if (room8 == null || room8.appId != 0) {
            Room room9 = this.a;
            String valueOf2 = String.valueOf(room9 != null ? Long.valueOf(room9.appId) : null);
            l.b(valueOf2, "java.lang.String.valueOf(room?.appId)");
            map.put("anchor_aid", valueOf2);
        }
        com.bytedance.android.livesdk.feed.log.b.a().a("livesdk_live_show", map);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c = false;
        removeCallbacks((Runnable) ZeusTransformUtils.preCheckCast(new d(), Runnable.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: SimpleLiveView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            SimpleLiveView simpleLiveView = SimpleLiveView.this;
            boolean z = simpleLiveView.d;
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(SimpleLiveView.this.a(ZeusTransformUtils.mapRes(R.id.iv_content_label, "id", "iv_content_label")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView, "iv_content_label");
            simpleLiveView.a(z, hSImageView.getMeasuredWidth());
        }
    }
}
