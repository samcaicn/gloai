package com.bytedance.android.livesdk.preview.video;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.livesdk.utils.aj;
import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.drawee.backends.pipeline.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: VideoTalkGuestAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001e2\u00020\u0001:\u0003\u001e\u001f B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016J\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0016J\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u0005H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010¨\u0006!"}, d2 = {"Lcom/bytedance/android/livesdk/preview/video/VideoTalkGuestAdapter;", "Lcom/bytedance/android/livesdk/preview/video/BasePreviewAdapter;", "mContext", "Landroid/content/Context;", "mHolderType", "", "viewholderHeight", "viewholderWidth", "(Landroid/content/Context;III)V", "getMContext", "()Landroid/content/Context;", "setMContext", "(Landroid/content/Context;)V", "getMHolderType", "()I", "setMHolderType", "(I)V", "getViewholderHeight", "setViewholderHeight", "getViewholderWidth", "setViewholderWidth", "generateEmptyList", "", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "getLayoutId", "viewType", "getViewHolder", "Lcom/bytedance/android/livesdk/preview/video/BasePreviewViewHolder;", "view", "Landroid/view/View;", "Companion", "EmptyStubViewHolder", "GuestViewHolder", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.preview.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class VideoTalkGuestAdapter extends BasePreviewAdapter {
    public static final a b = new a(null);
    private Context c;
    private int d;
    private int e;
    private int f;

    /* compiled from: VideoTalkGuestAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/preview/video/VideoTalkGuestAdapter$Companion;", "", "()V", "BIG_HOLDER_TYPE", "", "GRID_SMALL_HOLDER_TYPE", "MAX_GUEST_SIZE", "RADIO_EFFECT_URL_DOUYIN", "", "TAG", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.a.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoTalkGuestAdapter(Context context, int i, int i2, int i3) {
        super(i2, i3);
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(context2, "mContext");
        this.c = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = i;
        this.e = i2;
        this.f = i3;
    }

    @Override // com.bytedance.android.livesdk.preview.video.BasePreviewAdapter
    public BasePreviewViewHolder a(View view, int i) {
        l.d(view, "view");
        if (i == 0) {
            return (BasePreviewViewHolder) ZeusTransformUtils.preCheckCast(new b(view), BasePreviewViewHolder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return (BasePreviewViewHolder) ZeusTransformUtils.preCheckCast(new c(this.c, view), BasePreviewViewHolder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdk.preview.video.BasePreviewAdapter
    public int a(int i) {
        if (i == 0) {
            return ZeusTransformUtils.mapRes(R.layout.ttlive_preview_item_video_talkroom_window_empty_stub, "layout", "ttlive_preview_item_video_talkroom_window_empty_stub");
        }
        return ZeusTransformUtils.mapRes(R.layout.ttlive_preview_item_video_talkroom_window_guest_stub, "layout", "ttlive_preview_item_video_talkroom_window_guest_stub");
    }

    @Override // com.bytedance.android.livesdk.preview.video.BasePreviewAdapter
    public List<d> b() {
        List<d> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        for (int i = 0; i < 6; i++) {
            d dVar = new d();
            dVar.a("-1");
            list.add(dVar);
        }
        return list;
    }

    /* compiled from: VideoTalkGuestAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000fH\u0016J\u000e\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001eJ\b\u0010\u001f\u001a\u00020\u001aH\u0002J\b\u0010 \u001a\u00020\u001aH\u0002R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/bytedance/android/livesdk/preview/video/VideoTalkGuestAdapter$GuestViewHolder;", "Lcom/bytedance/android/livesdk/preview/video/BasePreviewViewHolder;", "mContext", "Landroid/content/Context;", "itemView", "Landroid/view/View;", "(Landroid/content/Context;Landroid/view/View;)V", "getMContext", "()Landroid/content/Context;", "setMContext", "(Landroid/content/Context;)V", "mGuestAvatar", "Lcom/bytedance/android/live/core/widget/HSImageView;", "mGuestBg", "mGuestInfo", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "getMGuestInfo", "()Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "setMGuestInfo", "(Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;)V", "mGuestName", "Landroid/widget/TextView;", "mRadioEffect", "mRadioEffectBg", "Landroid/widget/ImageView;", "bind", "", "guestInfo", "onTalkStateChanged", "isTalking", "", "startAudioAnimation", "stopAudioAnimation", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.a.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c extends BasePreviewViewHolder {
        private final HSImageView a;
        private final HSImageView b;
        private final TextView c;
        private final ImageView d;
        private HSImageView e;
        private d f;
        private Context g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, View view) {
            super(view);
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(context2, "mContext");
            l.d(view, "itemView");
            this.g = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.guest_bg, "id", "guest_bg"));
            l.b(findViewById, "itemView.findViewById(R.id.guest_bg)");
            this.a = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById, HSImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            View findViewById2 = view.findViewById(ZeusTransformUtils.mapRes(R.id.guest_avatar, "id", "guest_avatar"));
            l.b(findViewById2, "itemView.findViewById(R.id.guest_avatar)");
            this.b = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById2, HSImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            View findViewById3 = view.findViewById(ZeusTransformUtils.mapRes(R.id.guest_name, "id", "guest_name"));
            l.b(findViewById3, "itemView.findViewById(R.id.guest_name)");
            this.c = (TextView) ZeusTransformUtils.preCheckCast(findViewById3, TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            View findViewById4 = view.findViewById(ZeusTransformUtils.mapRes(R.id.radio_effect_bg, "id", "radio_effect_bg"));
            l.b(findViewById4, "itemView.findViewById(R.id.radio_effect_bg)");
            this.d = (ImageView) ZeusTransformUtils.preCheckCast(findViewById4, ImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            View findViewById5 = view.findViewById(ZeusTransformUtils.mapRes(R.id.radio_effect, "id", "radio_effect"));
            l.b(findViewById5, "itemView.findViewById(R.id.radio_effect)");
            this.e = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById5, HSImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            com.facebook.drawee.b.a j = ((e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().b(Uri.parse("http://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/big_party_radio_effect.webp")).c(true), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).o();
            l.b(j, "Fresco.newDraweeControll…                 .build()");
            this.e.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(j, com.facebook.drawee.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        private final void a() {
            this.e.setVisibility(0);
            this.d.setVisibility(0);
        }

        private final void b() {
            this.e.setVisibility(8);
            this.d.setVisibility(8);
        }

        public final void a(boolean z) {
            d dVar;
            if (z && (dVar = this.f) != null && dVar.d == 0) {
                a();
            } else {
                b();
            }
        }

        @Override // com.bytedance.android.livesdk.preview.video.BasePreviewViewHolder
        public void a(d dVar) {
            User a;
            User a2;
            User a3;
            this.f = dVar;
            String str = null;
            com.bytedance.android.livesdk.chatroom.utils.l.a(this.a, (dVar == null || (a3 = dVar.a()) == null) ? null : a3.getAvatarMedium(), 90, 90, (com.facebook.imagepipeline.k.d) ZeusTransformUtils.preCheckCast(new aj(15), com.facebook.imagepipeline.k.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            com.bytedance.android.livesdk.chatroom.utils.l.a(this.b, (dVar == null || (a2 = dVar.a()) == null) ? null : a2.getAvatarMedium());
            TextView textView = this.c;
            if (dVar != null && (a = dVar.a()) != null) {
                str = a.getNickName();
            }
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(d.b(str), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* compiled from: VideoTalkGuestAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/preview/video/VideoTalkGuestAdapter$EmptyStubViewHolder;", "Lcom/bytedance/android/livesdk/preview/video/BasePreviewViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "bind", "", PlayerMonitorEvent.LEVEL_INFO, "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.a.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b extends BasePreviewViewHolder {
        @Override // com.bytedance.android.livesdk.preview.video.BasePreviewViewHolder
        public void a(d dVar) {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(view);
            l.d(view, "itemView");
        }
    }
}
