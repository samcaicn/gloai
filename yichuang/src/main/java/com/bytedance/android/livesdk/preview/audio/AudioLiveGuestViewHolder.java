package com.bytedance.android.livesdk.preview.audio;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.n;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.lighten.a.k;
import com.bytedance.lighten.a.p;
import com.bytedance.lighten.loader.SmartImageView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.z;
import kotlin.u;

/* compiled from: AudioLiveGuestViewHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\nJ\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J\u000e\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0017J\b\u0010\u0018\u001a\u00020\u000fH\u0002J\b\u0010\u0019\u001a\u00020\u000fH\u0002J\b\u0010\u001a\u001a\u00020\u000fH\u0002J\b\u0010\u001b\u001a\u00020\u000fH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/livesdk/preview/audio/AudioLiveGuestViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "mAddGuestView", "Landroid/widget/ImageView;", "mGuestAvatar", "Lcom/bytedance/lighten/loader/SmartImageView;", "mGuestInfo", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "mGuestName", "Landroid/widget/TextView;", "mNewEffect", "bind", "", PlayerMonitorEvent.LEVEL_INFO, "convertUrlModel", "Lcom/bytedance/lighten/core/converter/BaseImageUrlModel;", "model", "Lcom/bytedance/android/live/base/model/ImageModel;", "onTalkStateChanged", "isTalking", "", "showEmptyView", "showGuestView", "startAudioAnimation", "stopAudioAnimation", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.preview.audio.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class AudioLiveGuestViewHolder extends RecyclerView.ViewHolder {
    public static final a a = new a(null);
    private com.bytedance.android.live.liveinteract.plantform.model.d b;
    private final SmartImageView c;
    private final ImageView d;
    private final TextView e;
    private SmartImageView f;

    /* compiled from: AudioLiveGuestViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/preview/audio/AudioLiveGuestViewHolder$Companion;", "", "()V", "TAG", "", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.audio.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioLiveGuestViewHolder(View view) {
        super(view);
        l.d(view, "itemView");
        this.c = (SmartImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.audio_guest_avatar, "id", "audio_guest_avatar")), SmartImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.audio_guest_add, "id", "audio_guest_add")), ImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.e = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.audio_guest_title, "id", "audio_guest_title")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.new_effet, "id", "new_effet"));
        l.b(findViewById, "itemView.findViewById(R.id.new_effet)");
        this.f = (SmartImageView) ZeusTransformUtils.preCheckCast(findViewById, SmartImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void a(com.bytedance.android.live.liveinteract.plantform.model.d dVar) {
        this.b = dVar;
        if (dVar != null) {
            String d = dVar.d();
            l.b(d, "info.interactId");
            if (Integer.parseInt(d) > 0) {
                b();
                return;
            }
        }
        a();
    }

    private final void a() {
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        TextView textView = this.e;
        if (textView != null) {
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast("加入连线", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        SmartImageView smartImageView = this.c;
        if (smartImageView != null) {
            p.a(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_audio_default_avatar, "drawable", "ttlive_bg_audio_default_avatar")).a("AudioLiveGuestViewHolder").a((k) ZeusTransformUtils.preCheckCast(smartImageView, k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
        }
    }

    private final void b() {
        User a2;
        User a3;
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        com.bytedance.android.live.liveinteract.plantform.model.d dVar = this.b;
        ImageModel imageModel = null;
        String nickName = (dVar == null || (a3 = dVar.a()) == null) ? null : a3.getNickName();
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(nickName, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            nickName = "加入连线";
        }
        TextView textView = this.e;
        if (textView != null) {
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(nickName, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        SmartImageView smartImageView = this.c;
        if (smartImageView != null) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar2 = this.b;
            if (dVar2 != null && (a2 = dVar2.a()) != null) {
                imageModel = a2.getAvatarMedium();
            }
            p.a(a(imageModel)).a("AudioLiveGuestViewHolder").a((k) ZeusTransformUtils.preCheckCast(smartImageView, k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
        }
        ViewGroup.LayoutParams layoutParams = this.f.getLayoutParams();
        if (layoutParams == null) {
            throw new u("null cannot be cast to non-null type android.support.constraint.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ConstraintLayout.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        layoutParams2.width = ay.b(94);
        layoutParams2.height = ay.b(55);
        layoutParams2.topMargin = ay.b(6);
        this.f.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private final com.bytedance.lighten.a.a_.a a(ImageModel imageModel) {
        if (imageModel == null) {
            return new com.bytedance.lighten.a.a_.a(s.a());
        }
        return new com.bytedance.lighten.a.a_.a(imageModel.getUrls());
    }

    public final void a(boolean z) {
        com.bytedance.android.live.liveinteract.plantform.model.d dVar;
        if (z && (dVar = this.b) != null && dVar.d == 0) {
            c();
        } else {
            d();
        }
    }

    private final void c() {
        com.facebook.drawee.b.a j = ((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a((String) ZeusTransformUtils.preCheckCast(n.a("key_ttlive_sdk_setting", "live_audio_interact_avatar_effect", (Type) ZeusTransformUtils.preCheckCast(z.a.getClass(), Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/live_audio_interact_effect.webp"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c(true), com.facebook.drawee.backends.pipeline.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).o();
        l.b(j, "Fresco.newDraweeControll…\n                .build()");
        this.f.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(j, com.facebook.drawee.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.f.setVisibility(0);
    }

    private final void d() {
        this.f.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast((Object) null, com.facebook.drawee.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.f.setVisibility(8);
    }
}
