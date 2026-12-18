package com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.PkTagsContainerView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.fragment.i;
import com.bytedance.android.live.liveinteract.plantform.a.j;
import com.bytedance.android.live.liveinteract.plantform.core.BaseLinkOutListener;
import com.bytedance.android.live.liveinteract.plantform.core.LinkOutManager;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.chatroom.g_.a_.u;
import com.bytedance.android.livesdk.chatroom.model.interact.PkCancelDialogInfo;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.bytedance.android.livesdkapi.depend.model.live.BattleRivalTag;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.facebook.drawee.view.SimpleDraweeView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: PkCancelMatchDialogV2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 12\u00020\u0001:\u00011B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J\u0012\u0010\u001d\u001a\u00020\u00182\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0012\u0010 \u001a\u00020\u00182\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0012\u0010!\u001a\u00020\"2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J&\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010)\u001a\u00020\u0018H\u0016J\u001a\u0010*\u001a\u00020\u00182\u0006\u0010+\u001a\u00020$2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0012\u0010,\u001a\u00020\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002J\u0010\u0010-\u001a\u00020\u00182\u0006\u0010.\u001a\u00020/H\u0002J\u0012\u00100\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u00062"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/dialog/PkCancelMatchDialogV2;", "Lcom/bytedance/android/livesdk/LiveDialogFragment;", "()V", "baseLinkOutListener", "Lcom/bytedance/android/live/liveinteract/plantform/core/BaseLinkOutListener;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "linkOutManager", "Lcom/bytedance/android/live/liveinteract/plantform/core/LinkOutManager;", "mDataHolder", "Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder;", "pkCancelDialogInfo", "Lcom/bytedance/android/livesdk/chatroom/model/interact/PkCancelDialogInfo;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "initView", "", "isShowLocationIcon", "", "rivalExtraInfo", "Lcom/bytedance/android/livesdk/chatroom/interact/model/RivalExtraInfo;", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onCreate", "onCreateDialog", "Landroid/app/Dialog;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroy", "onViewCreated", "view", "setAudienceView", "setGenderView", "user", "Lcom/bytedance/android/live/base/model/user/User;", "setRivalExtraInfo", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PkCancelMatchDialogV2 extends h {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4611a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private com.bytedance.android.live.linkpk.c f4612b;

    /* renamed from: c, reason: collision with root package name */
    private k f4613c;
    private Room d;
    private com.bytedance.ies.sdk.widgets.a e;
    private final t f;
    private final e g;
    private HashMap h;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this.h;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View _$_findCachedViewById(int i) {
        if (this.h == null) {
            this.h = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.h.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.h.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* compiled from: PkCancelMatchDialogV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/dialog/PkCancelMatchDialogV2$Companion;", "", "()V", "INVITING_CIRCLE_ANIM_URL", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public PkCancelMatchDialogV2() {
        IService a2 = com.bytedance.android.live.m.e.a(m.class);
        l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        this.d = ((m) ZeusTransformUtils.preCheckCast(a2, m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        j a3 = j.e.a();
        this.f = a3 != null ? a3.h() : null;
        this.g = (e) ZeusTransformUtils.preCheckCast(new b(), e.class, "com.byted.broadcast.lite");
    }

    /* renamed from: a, reason: from getter */
    public final Room getD() {
        return this.d;
    }

    public final void a(com.bytedance.ies.sdk.widgets.a aVar) {
        this.e = aVar;
    }

    /* compiled from: PkCancelMatchDialogV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J0\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\u000f"}, d2 = {"com/bytedance/android/live/liveinteract/chatroom/chatroom/dialog/PkCancelMatchDialogV2$baseLinkOutListener$1", "Lcom/bytedance/android/live/liveinteract/plantform/core/BaseLinkOutListener;", "onCancelInviteFailed", "", "throwable", "", "startTime", "", "onCancelInviteSuccess", "channelId", "toRoomId", "secToUserId", "", "cancelType", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b extends e {
        public void a(Throwable th, long j) {
        }

        b() {
        }

        public void a(long j, long j2, String str, int i, long j3) {
            l.d(str, "secToUserId");
            Dialog dialog = PkCancelMatchDialogV2.this.getDialog();
            if (dialog != null) {
                dialog.dismiss();
            }
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_live_interact_dialog, "style", "ttlive_live_interact_dialog"));
        t tVar = this.f;
        if (tVar != null) {
            tVar.a((com.bytedance.android.live.liveinteract.plantform.core.ILinkOutListener) ZeusTransformUtils.preCheckCast(this.g, com.bytedance.android.live.liveinteract.plantform.core.ILinkOutListener.class, "com.byted.broadcast.lite"));
        }
    }

    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog onCreateDialog = super.onCreateDialog(savedInstanceState);
        onCreateDialog.setCanceledOnTouchOutside(true);
        return onCreateDialog;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Dialog dialog = getDialog();
        l.b(dialog, "dialog");
        Window window = dialog.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
            window.setBackgroundDrawable((Drawable) ZeusTransformUtils.preCheckCast(new ColorDrawable(0), Drawable.class, "com.byted.broadcast.lite"));
            window.setGravity(80);
        }
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        b();
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        l.d(inflater, "inflater");
        return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_pk_cancel_match_v2, "layout", "ttlive_dialog_pk_cancel_match_v2"), container, false, "com.byted.broadcast.lite");
    }

    private final void a(User user) {
        VHeadView vHeadView = (VHeadView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.gender_view, "id", "gender_view")), VHeadView.class, "com.byted.broadcast.lite");
        l.b(vHeadView, "gender_view");
        vHeadView.setVisibility(0);
        if (user.getGender() == 1) {
            ((VHeadView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.gender_view, "id", "gender_view")), VHeadView.class, "com.byted.broadcast.lite")).setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_gender_male_icon, "drawable", "ttlive_gender_male_icon"));
        } else {
            if (user.getGender() == 2) {
                ((VHeadView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.gender_view, "id", "gender_view")), VHeadView.class, "com.byted.broadcast.lite")).setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_gender_female_icon, "drawable", "ttlive_gender_female_icon"));
                return;
            }
            VHeadView vHeadView2 = (VHeadView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.gender_view, "id", "gender_view")), VHeadView.class, "com.byted.broadcast.lite");
            l.b(vHeadView2, "gender_view");
            vHeadView2.setVisibility(8);
        }
    }

    private final void a(Room room) {
        if (room != null) {
            ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.ttlive_audience_icon, "id", "ttlive_audience_icon")), ImageView.class, "com.byted.broadcast.lite");
            l.b(imageView, "ttlive_audience_icon");
            imageView.setVisibility(0);
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.ttlive_inviter_audience_number, "id", "ttlive_inviter_audience_number")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView, "ttlive_inviter_audience_number");
            textView.setVisibility(0);
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.ttlive_inviter_audience_number, "id", "ttlive_inviter_audience_number")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView2, "ttlive_inviter_audience_number");
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_user_list_audience_num, "string", "ttlive_interact_pk_user_list_audience_num"), com.bytedance.android.live.uikit.c.a.a(room.getUserCount())), CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    private final void a(u uVar) {
        if (b(uVar)) {
            ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.ttlive_location_icon, "id", "ttlive_location_icon")), ImageView.class, "com.byted.broadcast.lite");
            l.b(imageView, "ttlive_location_icon");
            imageView.setVisibility(0);
            ImageView imageView2 = (ImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.ic_fire_number, "id", "ic_fire_number")), ImageView.class, "com.byted.broadcast.lite");
            l.b(imageView2, "ic_fire_number");
            imageView2.setVisibility(8);
        } else {
            ImageView imageView3 = (ImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.ttlive_location_icon, "id", "ttlive_location_icon")), ImageView.class, "com.byted.broadcast.lite");
            l.b(imageView3, "ttlive_location_icon");
            imageView3.setVisibility(8);
            ImageView imageView4 = (ImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.ic_fire_number, "id", "ic_fire_number")), ImageView.class, "com.byted.broadcast.lite");
            l.b(imageView4, "ic_fire_number");
            imageView4.setVisibility(0);
        }
        if ((uVar != null ? uVar.a : null) != null) {
            String str = uVar.a;
            l.b(str, "rivalExtraInfo.text");
            if (((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_inviter_fire_number, "id", "tv_inviter_fire_number")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView, "tv_inviter_fire_number");
                textView.setVisibility(0);
                TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_inviter_fire_number, "id", "tv_inviter_fire_number")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView2, "tv_inviter_fire_number");
                textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(uVar.a, CharSequence.class, "com.byted.broadcast.lite"));
                return;
            }
        }
        ImageView imageView5 = (ImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.ic_fire_number, "id", "ic_fire_number")), ImageView.class, "com.byted.broadcast.lite");
        l.b(imageView5, "ic_fire_number");
        imageView5.setVisibility(8);
        TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_inviter_fire_number, "id", "tv_inviter_fire_number")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView3, "tv_inviter_fire_number");
        textView3.setVisibility(8);
    }

    private final boolean b(u uVar) {
        return uVar != null && (uVar.b == u.a.d.ordinal() || uVar.b == u.a.e.ordinal()) && uVar.a != null && uVar.a.length() > 0;
    }

    private final void b() {
        String c2;
        Room room;
        String ownerUserId;
        Room room2;
        com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
        this.f4612b = h;
        k kVar = h != null ? h.ao : null;
        this.f4613c = kVar;
        if (kVar != null) {
            com.bytedance.android.live.linkpk.c cVar = this.f4612b;
            User owner = (cVar == null || (room2 = cVar.am) == null) ? null : room2.getOwner();
            if (owner != null) {
                SimpleDraweeView simpleDraweeView = (HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.head_view, "id", "head_view")), HSImageView.class, "com.byted.broadcast.lite");
                ImageModel avatarThumb = owner.getAvatarThumb();
                HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.head_view, "id", "head_view")), HSImageView.class, "com.byted.broadcast.lite");
                l.b(hSImageView, "head_view");
                int width = hSImageView.getWidth();
                HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.head_view, "id", "head_view")), HSImageView.class, "com.byted.broadcast.lite");
                l.b(hSImageView2, "head_view");
                com.bytedance.android.livesdk.chatroom.utils.l.b(simpleDraweeView, avatarThumb, width, hSImageView2.getHeight(), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
                com.bytedance.android.live.liveinteract.plantform.utils.m.a((HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.head_view_anim, "id", "head_view_anim")), HSImageView.class, "com.byted.broadcast.lite"), "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_inviting_circle_anim.webp");
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_nick_name, "id", "tv_nick_name")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView, "tv_nick_name");
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(owner.getNickName(), CharSequence.class, "com.byted.broadcast.lite"));
                a(owner);
            } else {
                SimpleDraweeView simpleDraweeView2 = (HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.head_view, "id", "head_view")), HSImageView.class, "com.byted.broadcast.lite");
                ImageModel d = kVar.d();
                HSImageView hSImageView3 = (HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.head_view, "id", "head_view")), HSImageView.class, "com.byted.broadcast.lite");
                l.b(hSImageView3, "head_view");
                int width2 = hSImageView3.getWidth();
                HSImageView hSImageView4 = (HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.head_view, "id", "head_view")), HSImageView.class, "com.byted.broadcast.lite");
                l.b(hSImageView4, "head_view");
                com.bytedance.android.livesdk.chatroom.utils.l.b(simpleDraweeView2, d, width2, hSImageView4.getHeight(), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
                com.bytedance.android.live.liveinteract.plantform.utils.m.a((HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.head_view_anim, "id", "head_view_anim")), HSImageView.class, "com.byted.broadcast.lite"), "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_inviting_circle_anim.webp");
                TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_nick_name, "id", "tv_nick_name")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView2, "tv_nick_name");
                textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(kVar.e(), CharSequence.class, "com.byted.broadcast.lite"));
                VHeadView vHeadView = (VHeadView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.gender_view, "id", "gender_view")), VHeadView.class, "com.byted.broadcast.lite");
                l.b(vHeadView, "gender_view");
                vHeadView.setVisibility(8);
            }
            PkTagsContainerView pkTagsContainerView = (PkTagsContainerView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.usertags_container, "id", "usertags_container")), PkTagsContainerView.class, "com.byted.broadcast.lite");
            List<? extends BattleRivalTag> b2 = kVar.b();
            com.bytedance.android.live.linkpk.c cVar2 = this.f4612b;
            pkTagsContainerView.a(b2, true, cVar2 != null ? cVar2.am : null, 9, "invite_window");
            if (i.c()) {
                PkTagsContainerView pkTagsContainerView2 = (PkTagsContainerView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.roomtags_container, "id", "roomtags_container")), PkTagsContainerView.class, "com.byted.broadcast.lite");
                l.b(pkTagsContainerView2, "roomtags_container");
                pkTagsContainerView2.setVisibility(0);
                LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.layout_fire_number, "id", "layout_fire_number")), LinearLayout.class, "com.byted.broadcast.lite");
                l.b(linearLayout, "layout_fire_number");
                linearLayout.setVisibility(8);
                PkTagsContainerView pkTagsContainerView3 = (PkTagsContainerView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.roomtags_container, "id", "roomtags_container")), PkTagsContainerView.class, "com.byted.broadcast.lite");
                List<? extends BattleRivalTag> a2 = kVar.a();
                com.bytedance.android.live.linkpk.c cVar3 = this.f4612b;
                pkTagsContainerView3.a(a2, true, cVar3 != null ? cVar3.am : null, 11, "invite_window");
            } else {
                LinearLayout linearLayout2 = (LinearLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.layout_fire_number, "id", "layout_fire_number")), LinearLayout.class, "com.byted.broadcast.lite");
                l.b(linearLayout2, "layout_fire_number");
                linearLayout2.setVisibility(0);
                PkTagsContainerView pkTagsContainerView4 = (PkTagsContainerView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.roomtags_container, "id", "roomtags_container")), PkTagsContainerView.class, "com.byted.broadcast.lite");
                l.b(pkTagsContainerView4, "roomtags_container");
                pkTagsContainerView4.setVisibility(8);
                com.bytedance.android.live.linkpk.c cVar4 = this.f4612b;
                a(cVar4 != null ? cVar4.am : null);
                com.bytedance.android.live.linkpk.c cVar5 = this.f4612b;
                a(cVar5 != null ? cVar5.ae : null);
            }
        }
        k kVar2 = this.f4613c;
        if (kVar2 != null && (c2 = kVar2.c()) != null) {
            if (i.c()) {
                TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_recommend_reason, "id", "tv_recommend_reason")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView3, "tv_recommend_reason");
                textView3.setVisibility(0);
                TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_recommend_reason, "id", "tv_recommend_reason")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView4, "tv_recommend_reason");
                textView4.setText((CharSequence) ZeusTransformUtils.preCheckCast(c2, CharSequence.class, "com.byted.broadcast.lite"));
                HashMap hashMap = new HashMap();
                com.bytedance.android.live.linkpk.c cVar6 = this.f4612b;
                if (cVar6 != null && (room = cVar6.am) != null && (ownerUserId = room.getOwnerUserId()) != null) {
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("show_user_id", ownerUserId.toString());
                }
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("content", c2);
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("show_from", "invite_window");
                com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_recommend_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class});
            } else {
                TextView textView5 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_recommend_reason, "id", "tv_recommend_reason")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView5, "tv_recommend_reason");
                textView5.setVisibility(8);
            }
        }
        ((Button) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.bt_cancel_invite, "id", "bt_cancel_invite")), Button.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PkCancelMatchDialogV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            t tVar;
            String str;
            if (PkCancelMatchDialogV2.this.getD() == null) {
                return;
            }
            new com.bytedance.android.live.liveinteract.pk.b.c(true, PkCancelMatchDialogV2.this.getD(), com.bytedance.android.live.linkpk.c.h()).a("pop_window");
            if (com.bytedance.android.live.linkpk.c.h().N == 0) {
                com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
                Room room = h.am;
                if (room == null || (tVar = PkCancelMatchDialogV2.this.f) == null) {
                    return;
                }
                long j = h.f4368c;
                long id = room.getId();
                String ownerUserId = room.getOwnerUserId();
                l.b(ownerUserId, "it.ownerUserId");
                User owner = room.getOwner();
                if (owner == null || (str = owner.getSecUid()) == null) {
                    str = "";
                }
                tVar.a(j, id, ownerUserId, str, 0, "click_item_cancel");
                return;
            }
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.a.a().b();
            PkCancelMatchDialogV2.this.dismiss();
        }
    }

    public void onDestroy() {
        super.onDestroy();
        t tVar = this.f;
        if (tVar != null) {
            tVar.b((com.bytedance.android.live.liveinteract.plantform.core.ILinkOutListener) ZeusTransformUtils.preCheckCast(this.g, com.bytedance.android.live.liveinteract.plantform.core.ILinkOutListener.class, "com.byted.broadcast.lite"));
        }
    }
}
