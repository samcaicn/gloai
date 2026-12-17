package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.ao.b;
import com.bytedance.android.livesdk.ao.c;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.j;
import com.bytedance.android.livesdk.interactivity.api.comment.audio.ILiveAudioCommentDialog;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.a;
import com.bytedance.ies.sdk.widgets.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.g;
import kotlin.jvm.internal.l;

/* compiled from: ToolbarAudioCommentBehavior.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\u0006\u0010\u0018\u001a\u00020\bJ\u0012\u0010\u0019\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u0016J\u0012\u0010\u001b\u001a\u00020\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u000eH\u0016J\u0018\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\fH\u0016J\u0018\u0010 \u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar_behavior/ToolbarAudioCommentBehavior;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "mAudioEnabled", "", "mCurrentBroadcastMode", "", "mDataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "mIconView", "Landroid/view/View;", "mItemView", "mSettingDialog", "Lcom/bytedance/android/livesdk/interactivity/api/comment/audio/ILiveAudioCommentDialog;", "getMSettingDialog", "()Lcom/bytedance/android/livesdk/interactivity/api/comment/audio/ILiveAudioCommentDialog;", "mSettingDialog$delegate", "Lkotlin/Lazy;", "checkAudioEnable", "", "dismissMoreDialog", "onChanged", "data", "onClick", v.a, "onLoad", "view", "dataCenter", "onUnload", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarAudioCommentBehavior implements Observer<d>, n.b {
    private a a;
    private View b;
    private View c;
    private boolean d;
    private String e;
    private final g f;

    private final ILiveAudioCommentDialog b() {
        return (ILiveAudioCommentDialog) ZeusTransformUtils.preCheckCast(this.f.a(), ILiveAudioCommentDialog.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
        n.b.CC.$default$a(this, aVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(NewToolbarModel newToolbarModel) {
        n.b.CC.$default$a(this, newToolbarModel);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void b(boolean z) {
        n.b.CC.$default$b(this, z);
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(View view, a aVar) {
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        n.b.CC.$default$a(this, view, aVar);
        this.b = view;
        this.c = view.findViewById(ZeusTransformUtils.mapRes(R.id.icon, "id", "icon"));
        this.a = aVar.a("data_link_state", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        c();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void b(View view, a aVar) {
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        n.b.CC.$default$b(this, view, aVar);
        aVar.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        this.a = (a) ZeusTransformUtils.preCheckCast((Object) null, a.class, "com.byted.broadcast.lite");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        c<Boolean> cVar = b.cg;
        l.b(cVar, "LivePluginProperties.RED…T_HAS_SHOWN_AUDIO_COMMENT");
        cVar.setValue(true);
        al.a().a(ToolbarButton.MORE, (com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a) ZeusTransformUtils.preCheckCast(new j(false), com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a.class, "com.byted.broadcast.lite"));
        if (!this.d) {
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.e, CharSequence.class, "com.byted.broadcast.lite"))) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_audio_comment_close, "string", "ttlive_audio_comment_close"));
                return;
            } else {
                au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_audio_comment_close_with_case, "string", "ttlive_audio_comment_close_with_case"), new Object[]{this.e}));
                return;
            }
        }
        ILiveAudioCommentDialog b = b();
        b.a(this.a);
        b.a();
        h.a().a("livesdk_anchor_audio_comment_click", new Object[]{Room.class});
    }

    public void a(d dVar) {
        if (dVar == null || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(dVar.a(), CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        Object b = dVar.b();
        if (!ZeusTransformUtils.instanceOf(b, Object.class)) {
            b = null;
        }
        if (b == null) {
            return;
        }
        String a = dVar.a();
        if (a.hashCode() == 872172481 && a.equals("data_link_state")) {
            c();
        }
    }

    private final void c() {
        a aVar = this.a;
        if (aVar == null) {
            return;
        }
        if (aVar == null) {
            l.a();
        }
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(aVar.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite");
        a aVar2 = this.a;
        if (aVar2 == null) {
            l.a();
        }
        Object e = aVar2.e("data_room");
        if (!ZeusTransformUtils.instanceOf(e, Room.class)) {
            e = null;
        }
        Room room = (Room) ZeusTransformUtils.preCheckCast(e, Room.class, "com.byted.broadcast.lite");
        boolean z = room != null ? room.isScreenshot : false;
        l.b(num, "linkState");
        com.bytedance.android.live.liveinteract.api.l.b(num.intValue(), 8);
        this.d = false;
        if (com.bytedance.android.live.liveinteract.api.l.b(num.intValue(), 8)) {
            String a = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_audio_comment_audience_link, "string", "ttlive_audio_comment_audience_link"));
            l.b(a, "ResUtil.getString(R.stri…io_comment_audience_link)");
            this.e = a;
        } else if (z) {
            String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_audio_comment_record, "string", "ttlive_audio_comment_record"));
            l.b(a2, "ResUtil.getString(R.stri…ive_audio_comment_record)");
            this.e = a2;
        }
        View view = this.c;
        if (view != null) {
            view.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audio_comment_broadcast_close, "drawable", "ttlive_ic_audio_comment_broadcast_close"));
        }
        View view2 = this.b;
        if (view2 != null) {
            view2.setAlpha(0.4f);
        }
    }

    /* renamed from: a, reason: from getter */
    public final boolean getD() {
        return this.d;
    }
}
