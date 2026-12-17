package com.bytedance.android.live.textmessage.viewholder;

import android.content.Context;
import android.graphics.Color;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.textmessage.ui.NoMoreSpaceTextView;
import com.bytedance.android.live.textmessage.viewholder.config.TextConfig;
import com.bytedance.android.live.uikit.layout.WrapLineFlowLayout;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.dx;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.facebook.drawee.view.SimpleDraweeView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: RoomIntroViewHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 +2\u00020\u0001:\u0002+,B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u001f\u001a\u00020 H\u0016J(\u0010!\u001a\u00020 2\f\u0010\"\u001a\b\u0012\u0002\b\u0003\u0018\u00010#2\u0006\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\b\u0010(\u001a\u00020 H\u0016J\b\u0010)\u001a\u00020 H\u0002J\u0006\u0010*\u001a\u00020 R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u001a\u0010\f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u000b\"\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006-"}, d2 = {"Lcom/bytedance/android/live/textmessage/viewholder/RoomIntroViewHolder;", "Lcom/bytedance/android/live/textmessage/viewholder/MessageViewHolder;", "itemView", "Landroid/view/View;", "isAnchor", "", "(Landroid/view/View;Z)V", "avatar", "Lcom/facebook/drawee/view/SimpleDraweeView;", "getAvatar", "()Lcom/facebook/drawee/view/SimpleDraweeView;", "()Z", "isUnload", "setUnload", "(Z)V", "tagsLayout", "Lcom/bytedance/android/live/uikit/layout/WrapLineFlowLayout;", "getTagsLayout", "()Lcom/bytedance/android/live/uikit/layout/WrapLineFlowLayout;", "textAnchor", "Landroid/widget/TextView;", "getTextAnchor", "()Landroid/widget/TextView;", "textView", "getTextView", "whenShow", "", "getWhenShow", "()J", "setWhenShow", "(J)V", "attachToWindow", "", "bind", "model", "Lcom/bytedance/android/livesdk/chatroom/textmessage/AbsTextMessage;", "position", "", "textConfig", "Lcom/bytedance/android/live/textmessage/viewholder/config/TextConfig;", "detachFromWindow", "logShow", "onUnload", "Companion", "PinnedParam", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.textmessage.l.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RoomIntroViewHolder extends c {
    public static final a a = new a(null);
    private final SimpleDraweeView c;
    private final WrapLineFlowLayout d;
    private final TextView e;
    private final TextView f;
    private long g;
    private boolean h;
    private final boolean i;

    @JvmStatic
    public static final void a(dx dxVar, View view, SimpleDraweeView simpleDraweeView, WrapLineFlowLayout wrapLineFlowLayout, TextView textView, TextView textView2, TextConfig textConfig, boolean z) {
        a.a(dxVar, view, simpleDraweeView, wrapLineFlowLayout, textView, textView2, textConfig, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoomIntroViewHolder(View view, boolean z) {
        super(view);
        l.d(view, "itemView");
        this.i = z;
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.avatar_view, "id", "avatar_view")), SimpleDraweeView.class, "com.byted.broadcast.lite");
        l.b(simpleDraweeView, "itemView.avatar_view");
        this.c = simpleDraweeView;
        WrapLineFlowLayout wrapLineFlowLayout = (WrapLineFlowLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tags_layout, "id", "tags_layout")), WrapLineFlowLayout.class, "com.byted.broadcast.lite");
        l.b(wrapLineFlowLayout, "itemView.tags_layout");
        this.d = wrapLineFlowLayout;
        NoMoreSpaceTextView noMoreSpaceTextView = (NoMoreSpaceTextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.text_view, "id", "text_view")), NoMoreSpaceTextView.class, "com.byted.broadcast.lite");
        l.b(noMoreSpaceTextView, "itemView.text_view");
        this.e = (TextView) ZeusTransformUtils.preCheckCast(noMoreSpaceTextView, TextView.class, "com.byted.broadcast.lite");
        NoMoreSpaceTextView noMoreSpaceTextView2 = (NoMoreSpaceTextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.text_anchor, "id", "text_anchor")), NoMoreSpaceTextView.class, "com.byted.broadcast.lite");
        l.b(noMoreSpaceTextView2, "itemView.text_anchor");
        this.f = (TextView) ZeusTransformUtils.preCheckCast(noMoreSpaceTextView2, TextView.class, "com.byted.broadcast.lite");
    }

    /* compiled from: RoomIntroViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JR\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0016H\u0007¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/live/textmessage/viewholder/RoomIntroViewHolder$Companion;", "", "()V", "bind", "", "data", "Lcom/bytedance/android/livesdk/message/model/RoomIntroMessage;", "itemView", "Landroid/view/View;", "_avatar", "Lcom/facebook/drawee/view/SimpleDraweeView;", "_tagsLayout", "Lcom/bytedance/android/live/uikit/layout/WrapLineFlowLayout;", "_textView", "Landroid/widget/TextView;", "_textAnchor", "textConfig", "Lcom/bytedance/android/live/textmessage/viewholder/config/TextConfig;", "isAnchor", "", "logDuration", "duration", "", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.textmessage.l.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        @JvmStatic
        public final void a(long j) {
            Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("duration", String.valueOf(j / 1000));
            h.a().a("livesdk_room_detail_audience_show_duration", map, new Object[]{Room.class, s.class});
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r9v4, types: [com.bytedance.android.live.textmessage.ui.NoMoreSpaceTextView] */
        @JvmStatic
        public final void a(dx dxVar, View view, SimpleDraweeView simpleDraweeView, WrapLineFlowLayout wrapLineFlowLayout, TextView textView, TextView textView2, TextConfig textConfig, boolean z) {
            ImageModel avatarThumb;
            l.d(dxVar, "data");
            l.d(view, "itemView");
            SimpleDraweeView simpleDraweeView2 = simpleDraweeView != null ? simpleDraweeView : (SimpleDraweeView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.avatar_view, "id", "avatar_view")), SimpleDraweeView.class, "com.byted.broadcast.lite");
            WrapLineFlowLayout wrapLineFlowLayout2 = wrapLineFlowLayout != null ? wrapLineFlowLayout : (WrapLineFlowLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tags_layout, "id", "tags_layout")), WrapLineFlowLayout.class, "com.byted.broadcast.lite");
            TextView textView3 = textView != null ? textView : (NoMoreSpaceTextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.text_view, "id", "text_view")), NoMoreSpaceTextView.class, "com.byted.broadcast.lite");
            Object obj = textView2 != null ? textView2 : (NoMoreSpaceTextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.text_anchor, "id", "text_anchor")), NoMoreSpaceTextView.class, "com.byted.broadcast.lite");
            User user = dxVar.a;
            if (user != null && (avatarThumb = user.getAvatarThumb()) != null) {
                com.bytedance.android.livesdk.chatroom.utils.l.b((ImageView) ZeusTransformUtils.preCheckCast(simpleDraweeView2, ImageView.class, "com.byted.broadcast.lite"), avatarThumb);
            }
            if (dxVar.d == null || dxVar.d.isEmpty()) {
                if (ZeusTransformUtils.instanceOf(view, ConstraintLayout.class)) {
                    ConstraintSet constraintSet = new ConstraintSet();
                    constraintSet.clone((ConstraintLayout) ZeusTransformUtils.preCheckCast(view, ConstraintLayout.class, "com.byted.broadcast.lite"));
                    constraintSet.connect(ZeusTransformUtils.mapRes(R.id.text_view, "id", "text_view"), 6, ZeusTransformUtils.mapRes(R.id.tags_layout, "id", "tags_layout"), 6);
                    constraintSet.connect(ZeusTransformUtils.mapRes(R.id.text_view, "id", "text_view"), 7, ZeusTransformUtils.mapRes(R.id.root_layout, "id", "root_layout"), 7);
                    constraintSet.applyTo((ConstraintLayout) ZeusTransformUtils.preCheckCast(view, ConstraintLayout.class, "com.byted.broadcast.lite"));
                    l.b(textView3, "textView");
                    ViewGroup.LayoutParams layoutParams = textView3.getLayoutParams();
                    if (layoutParams == null) {
                        throw new u("null cannot be cast to non-null type android.support.constraint.ConstraintLayout.LayoutParams");
                    }
                    ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ConstraintLayout.LayoutParams.class, "com.byted.broadcast.lite");
                    layoutParams2.topMargin = 0;
                    textView3.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                }
            } else {
                wrapLineFlowLayout2.removeAllViews();
                List<String> list = dxVar.d;
                l.b(list, "data.label");
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                    TextView textView4 = new TextView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                    textView4.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_room_bg_tag_room_intro, "drawable", "ttlive_room_bg_tag_room_intro"));
                    textView4.setTextColor(Color.parseColor("#E6FFFFFF"));
                    textView4.setTextSize(1, 12.0f);
                    textView4.setLayoutParams(new ViewGroup.LayoutParams(-2, an.a(19.0f)));
                    textView4.setPadding(an.a(4.0f), 0, an.a(4.0f), 0);
                    textView4.setGravity(17);
                    textView4.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
                    wrapLineFlowLayout2.addView((View) ZeusTransformUtils.preCheckCast(textView4, View.class, "com.byted.broadcast.lite"));
                }
            }
            if (textConfig != null) {
                l.b(textView3, "textView");
                textConfig.a(textView3);
            }
            l.b(textView3, "textView");
            textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(dxVar.c, CharSequence.class, "com.byted.broadcast.lite"));
            if (z) {
                l.b(obj, "textAnchor");
                ay.c((View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite"));
            }
        }
    }

    @Override // com.bytedance.android.live.textmessage.viewholder.c
    public void a(b<?> bVar, int i, TextConfig textConfig) {
        if (!ZeusTransformUtils.instanceOf(bVar, com.bytedance.android.live.textmessage.model.u.class) || ((com.bytedance.android.live.textmessage.model.u) ZeusTransformUtils.preCheckCast(bVar, com.bytedance.android.live.textmessage.model.u.class, "com.byted.broadcast.lite")).t() == null) {
            return;
        }
        dx dxVar = (dx) ZeusTransformUtils.preCheckCast(((com.bytedance.android.live.textmessage.model.u) ZeusTransformUtils.preCheckCast(bVar, com.bytedance.android.live.textmessage.model.u.class, "com.byted.broadcast.lite")).t(), dx.class, "com.byted.broadcast.lite");
        a aVar = a;
        l.b(dxVar, "message");
        View view = this.itemView;
        l.b(view, "itemView");
        aVar.a(dxVar, view, this.c, this.d, this.e, this.f, textConfig, this.i);
        boolean z = true;
        if (1 != dxVar.b) {
            SettingKey<Integer> settingKey = LiveSettingKeys.LIVE_ROOM_INTRO_MESSAGE_STYLE;
            l.b(settingKey, "LiveSettingKeys.LIVE_ROOM_INTRO_MESSAGE_STYLE");
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
            if (num == null || 1 != num.intValue()) {
                z = false;
            }
        }
        View view2 = this.itemView;
        l.b(view2, "itemView");
        view2.setTag(new PinnedParam(z, SystemClock.elapsedRealtime()));
    }

    @Override // com.bytedance.android.live.textmessage.viewholder.c
    public void a() {
        super.a();
        this.g = SystemClock.elapsedRealtime();
        View view = this.itemView;
        l.b(view, "itemView");
        Object tag = view.getTag();
        if (tag == null) {
            throw new u("null cannot be cast to non-null type com.bytedance.android.live.textmessage.viewholder.RoomIntroViewHolder.PinnedParam");
        }
        ((PinnedParam) ZeusTransformUtils.preCheckCast(tag, PinnedParam.class, "com.byted.broadcast.lite")).a(this.g);
        d();
    }

    @Override // com.bytedance.android.live.textmessage.viewholder.c
    public void b() {
        if (this.h) {
            return;
        }
        a.a(SystemClock.elapsedRealtime() - this.g);
    }

    private final void d() {
        h.a().a("livesdk_room_detail_audience_show", (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
    }

    /* compiled from: RoomIntroViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/live/textmessage/viewholder/RoomIntroViewHolder$PinnedParam;", "", "needPinned", "", "whenShow", "", "(ZJ)V", "getNeedPinned", "()Z", "getWhenShow", "()J", "setWhenShow", "(J)V", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.textmessage.l.e$b, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* data */ class PinnedParam {

        /* renamed from: a, reason: from toString */
        private final boolean needPinned;

        /* renamed from: b, reason: from toString */
        private long whenShow;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, PinnedParam.class)) {
                return false;
            }
            PinnedParam pinnedParam = (PinnedParam) ZeusTransformUtils.preCheckCast(other, PinnedParam.class, "com.byted.broadcast.lite");
            return this.needPinned == pinnedParam.needPinned && this.whenShow == pinnedParam.whenShow;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        public int hashCode() {
            boolean z = this.needPinned;
            var r0 = z;
            if (z) {
                r0 = 1;
            }
            return (r0 * 31) + hashCode.hashCode(this.whenShow);
        }

        public String toString() {
            return "PinnedParam(needPinned=" + this.needPinned + ", whenShow=" + this.whenShow + ")";
        }

        public PinnedParam(boolean z, long j) {
            this.needPinned = z;
            this.whenShow = j;
        }

        public final void a(long j) {
            this.whenShow = j;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getNeedPinned() {
            return this.needPinned;
        }

        /* renamed from: b, reason: from getter */
        public final long getWhenShow() {
            return this.whenShow;
        }
    }

    public final void c() {
        this.h = true;
        a.a(SystemClock.elapsedRealtime() - this.g);
    }
}
