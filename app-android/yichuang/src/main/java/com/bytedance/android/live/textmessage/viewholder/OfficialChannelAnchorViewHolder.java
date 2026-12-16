package com.bytedance.android.live.textmessage.viewholder;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.AuthenticationInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.textmessage.ui.NoMoreSpaceTextView;
import com.bytedance.android.live.textmessage.viewholder.config.TextConfig;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.cx;
import com.facebook.drawee.view.SimpleDraweeView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: OfficialChannelAnchorViewHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J(\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/live/textmessage/viewholder/OfficialChannelAnchorViewHolder;", "Lcom/bytedance/android/live/textmessage/viewholder/MessageViewHolder;", "itemView", "Landroid/view/View;", "isAnchor", "", "(Landroid/view/View;Z)V", "authenticationView", "Lcom/facebook/drawee/view/SimpleDraweeView;", "getAuthenticationView", "()Lcom/facebook/drawee/view/SimpleDraweeView;", "avatar", "getAvatar", "()Z", "nickName", "Landroid/widget/TextView;", "getNickName", "()Landroid/widget/TextView;", "textView", "getTextView", "bind", "", "model", "Lcom/bytedance/android/livesdk/chatroom/textmessage/AbsTextMessage;", "position", "", "textConfig", "Lcom/bytedance/android/live/textmessage/viewholder/config/TextConfig;", "Companion", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.textmessage.l.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class OfficialChannelAnchorViewHolder extends c {
    public static final a a = new a(null);
    private final SimpleDraweeView c;
    private final TextView d;
    private final SimpleDraweeView e;
    private final TextView f;

    @JvmStatic
    public static final TextView a(cx cxVar, View view, SimpleDraweeView simpleDraweeView, TextView textView, SimpleDraweeView simpleDraweeView2, TextView textView2) {
        return a.a(cxVar, view, simpleDraweeView, textView, simpleDraweeView2, textView2);
    }

    /* compiled from: OfficialChannelAnchorViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J@\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0007¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/live/textmessage/viewholder/OfficialChannelAnchorViewHolder$Companion;", "", "()V", "bind", "Landroid/widget/TextView;", "data", "Lcom/bytedance/android/livesdk/message/model/OfficialChannelForAnchorMessage;", "itemView", "Landroid/view/View;", "_avatar", "Lcom/facebook/drawee/view/SimpleDraweeView;", "_nickName", "_authenticationView", "_textView", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.textmessage.l.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v0, types: [android.widget.TextView] */
        /* JADX WARN: Type inference failed for: r7v1, types: [android.widget.TextView] */
        /* JADX WARN: Type inference failed for: r7v9, types: [com.bytedance.android.live.textmessage.ui.NoMoreSpaceTextView] */
        /* JADX WARN: Type inference failed for: r9v0, types: [android.widget.TextView] */
        /* JADX WARN: Type inference failed for: r9v1, types: [android.widget.TextView, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r9v6, types: [com.bytedance.android.live.textmessage.ui.NoMoreSpaceTextView] */
        @JvmStatic
        public final TextView a(cx cxVar, View view, SimpleDraweeView simpleDraweeView, TextView textView, SimpleDraweeView simpleDraweeView2, TextView textView2) {
            AuthenticationInfo authenticationInfo;
            l.d(cxVar, "data");
            l.d(view, "itemView");
            if (simpleDraweeView == null) {
                simpleDraweeView = (SimpleDraweeView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.avatar_view, "id", "avatar_view")), SimpleDraweeView.class, "com.byted.broadcast.lite");
            }
            if (textView == 0) {
                textView = (NoMoreSpaceTextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_nick_name, "id", "anchor_nick_name")), NoMoreSpaceTextView.class, "com.byted.broadcast.lite");
            }
            if (simpleDraweeView2 == null) {
                simpleDraweeView2 = (SimpleDraweeView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.authentication_view, "id", "authentication_view")), SimpleDraweeView.class, "com.byted.broadcast.lite");
            }
            if (textView2 == 0) {
                textView2 = (NoMoreSpaceTextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.content, "id", "content")), NoMoreSpaceTextView.class, "com.byted.broadcast.lite");
            }
            ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(simpleDraweeView, ImageView.class, "com.byted.broadcast.lite");
            User user = cxVar.e;
            com.bytedance.android.livesdk.chatroom.utils.l.b(imageView, user != null ? user.getAvatarThumb() : null);
            User user2 = cxVar.e;
            if (user2 != null && user2.isVerifyUser()) {
                ImageView imageView2 = (ImageView) ZeusTransformUtils.preCheckCast(simpleDraweeView2, ImageView.class, "com.byted.broadcast.lite");
                User user3 = cxVar.e;
                com.bytedance.android.livesdk.chatroom.utils.l.b(imageView2, (user3 == null || (authenticationInfo = user3.mAuthenticationInfo) == null) ? null : authenticationInfo.authenticationBadge);
            }
            if (textView != 0) {
                User user4 = cxVar.e;
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(user4 != null ? user4.getNickName() : null, CharSequence.class, "com.byted.broadcast.lite"));
            }
            if (textView2 != 0) {
                textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_official_channel_anchor_time, "string", "ttlive_official_channel_anchor_time"), new Object[]{60}), CharSequence.class, "com.byted.broadcast.lite"));
            }
            l.b((Object) textView2, "textView");
            return textView2;
        }
    }

    @Override // com.bytedance.android.live.textmessage.viewholder.c
    public void a(b<?> bVar, int i, TextConfig textConfig) {
        Object t = bVar != null ? bVar.t() : null;
        cx cxVar = (cx) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(t, cx.class) ? t : null, cx.class, "com.byted.broadcast.lite");
        if (cxVar != null) {
            a aVar = a;
            View view = this.itemView;
            l.b(view, "itemView");
            aVar.a(cxVar, view, this.c, this.d, this.e, this.f);
        }
    }
}
