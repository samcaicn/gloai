package com.bytedance.android.live.liveinteract.chatroom.chatroom.ui;

import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.log.model.i;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: LinkInRoomMuteView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\n\u0018\u0000 $2\u00020\u0001:\u0002$%B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u001e\u0010\u0019\u001a\u00020\u001a2\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u001aH\u0002J\u000e\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\fJ\u001e\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\u000eJ\u001a\u0010 \u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\f2\b\b\u0002\u0010!\u001a\u00020\fH\u0007J\u000e\u0010\"\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u0014R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/ui/LinkInRoomMuteView;", "Landroidx/appcompat/widget/AppCompatImageView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "anchor", "", "anchorId", "", "dataHolder", "Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder;", "isInit", "mute", "muteStateChangeListener", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/ui/LinkInRoomMuteView$MuteStateChangeListener;", "pkMuteCheckDialog", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/PkMuteCheckDialogFragment;", "roomId", "", "addLogExtra", "", "map", "", "init", "setAnchorAndInit", "setDataHolder", "setMute", "seiUpdateEnd", "setMuteStateChangeListener", "listener", "Companion", "MuteStateChangeListener", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LinkInRoomMuteView extends AppCompatImageView {

    /* renamed from: a, reason: collision with root package name */
    public static final a f5246a = new a(null);
    private static final int j = ZeusTransformUtils.mapRes(R.drawable.ttlive_pk_no_mute_icon, "drawable", "ttlive_pk_no_mute_icon");
    private static final int k = ZeusTransformUtils.mapRes(R.drawable.ttlive_pk_mute_icon, "drawable", "ttlive_pk_mute_icon");

    /* renamed from: b, reason: collision with root package name */
    private boolean f5247b;

    /* renamed from: c, reason: collision with root package name */
    private b f5248c;
    private boolean d;
    private com.bytedance.android.live.liveinteract.chatroom.chatroom.d e;
    private com.bytedance.android.live.linkpk.c f;
    private long g;
    private String h;
    private boolean i;

    /* compiled from: LinkInRoomMuteView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/ui/LinkInRoomMuteView$MuteStateChangeListener;", "", "muteStateChange", "", "mute", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface b {
        void a(boolean z);
    }

    public final void setMute(boolean z) {
        a(this, z, false, 2, null);
    }

    public static final /* synthetic */ void a(LinkInRoomMuteView linkInRoomMuteView, Map map) {
        linkInRoomMuteView.a((Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LinkInRoomMuteView(android.content.Context r3, android.util.AttributeSet r4) {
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
            r2.<init>(r3, r4)
            java.lang.String r3 = ""
            r2.h = r3
            r2.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.LinkInRoomMuteView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private final void a() {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "context");
        setImageDrawable(ay.a(context, j));
        setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkInRoomMuteView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "v", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            User user;
            User user2;
            String str = null;
            if (!LinkInRoomMuteView.this.d) {
                if (LinkInRoomMuteView.this.f5247b) {
                    User user3 = (User) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.linkpk.c.h().b("data_guest_user", null), User.class, "com.byted.broadcast.lite");
                    au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_anchor_link_has_muted_xxx_audience, "string", "ttlive_interact_anchor_link_has_muted_xxx_audience"), user3 != null ? user3.getNickName() : an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_link_mute_confirm_dialog_top_tip_default_guest, "string", "ttlive_interact_link_mute_confirm_dialog_top_tip_default_guest"))));
                    return;
                } else {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_only_anchor_can_mute, "string", "ttlive_interact_only_anchor_can_mute"));
                    return;
                }
            }
            HashMap hashMap = new HashMap();
            LinkInRoomMuteView.a(LinkInRoomMuteView.this, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("mute_type", LinkInRoomMuteView.this.f5247b ? "open" : ILivePushWrapper.ClickTypeWrapper.CLOSE);
            h.a().a("livesdk_pk_mute_button_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{s.class, Room.class});
            if (!LinkInRoomMuteView.this.f5247b) {
                if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LinkInRoomMuteView.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
                    com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.bF;
                    l.b(cVar, "LivePluginProperties.LIV…ONFIRM_DIALOG_SHOULD_SHOW");
                    Object value = cVar.getValue();
                    l.b(value, "LivePluginProperties.LIV…_DIALOG_SHOULD_SHOW.value");
                    if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                        if (LinkInRoomMuteView.this.e != null) {
                            com.bytedance.android.live.liveinteract.chatroom.chatroom.d dVar = LinkInRoomMuteView.this.e;
                            if (dVar != null) {
                                dVar.dismiss();
                            }
                            LinkInRoomMuteView.this.e = (com.bytedance.android.live.liveinteract.chatroom.chatroom.d) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.live.liveinteract.chatroom.chatroom.d_.class, "com.byted.broadcast.lite");
                        }
                        LinkInRoomMuteView.this.e = new com.bytedance.android.live.liveinteract.chatroom.chatroom.d();
                        com.bytedance.android.live.liveinteract.chatroom.chatroom.d dVar2 = LinkInRoomMuteView.this.e;
                        if (dVar2 == null) {
                            l.a();
                        }
                        dVar2.a((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.LinkInRoomMuteView.c.1
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                User user4;
                                HashMap hashMap2 = new HashMap();
                                LinkInRoomMuteView.a(LinkInRoomMuteView.this, (Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite"));
                                ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("action_type", "click");
                                ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("click_content", ILivePushWrapper.ClickTypeWrapper.CLOSE);
                                Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite");
                                com.bytedance.android.livesdk.ao.c cVar2 = com.bytedance.android.livesdk.ao.b.bF;
                                l.b(cVar2, "LivePluginProperties.LIV…ONFIRM_DIALOG_SHOULD_SHOW");
                                Object value2 = cVar2.getValue();
                                l.b(value2, "LivePluginProperties.LIV…_DIALOG_SHOULD_SHOW.value");
                                map.put("is_mention_again", ((Boolean) ZeusTransformUtils.preCheckCast(value2, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "0" : "1");
                                i iVar = new i();
                                if (com.bytedance.android.live.linkpk.c.h().N == 0) {
                                    iVar.a(com.bytedance.android.live.linkpk.c.h().g);
                                }
                                h.a().a("livesdk_connection_mute_window", (Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite"), new Object[]{iVar, s.class, Room.class});
                                String str2 = null;
                                LinkInRoomMuteView.a(LinkInRoomMuteView.this, !LinkInRoomMuteView.this.f5247b, false, 2, null);
                                int mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_interact_anchor_link_has_muted_xxx_anchor, "string", "ttlive_interact_anchor_link_has_muted_xxx_anchor");
                                Object[] objArr = new Object[1];
                                com.bytedance.android.live.linkpk.c cVar3 = LinkInRoomMuteView.this.f;
                                if (cVar3 != null && (user4 = cVar3.av) != null) {
                                    str2 = user4.getNickName();
                                }
                                objArr[0] = str2;
                                au.a(an.a(mapRes, objArr));
                                if (LinkInRoomMuteView.this.e != null) {
                                    com.bytedance.android.live.liveinteract.chatroom.chatroom.d dVar3 = LinkInRoomMuteView.this.e;
                                    if (dVar3 == null) {
                                        l.a();
                                    }
                                    dVar3.dismiss();
                                }
                            }
                        }, View.OnClickListener.class, "com.byted.broadcast.lite"));
                        com.bytedance.android.live.liveinteract.chatroom.chatroom.d dVar3 = LinkInRoomMuteView.this.e;
                        if (dVar3 != null) {
                            com.bytedance.android.live.linkpk.c cVar2 = LinkInRoomMuteView.this.f;
                            if (cVar2 != null && (user2 = cVar2.av) != null) {
                                str = user2.getNickName();
                            }
                            dVar3.f4658a = str;
                        }
                        com.bytedance.android.live.liveinteract.chatroom.chatroom.d dVar4 = LinkInRoomMuteView.this.e;
                        if (dVar4 == null) {
                            l.a();
                        }
                        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LinkInRoomMuteView.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                        if (context == null) {
                            throw new u("null cannot be cast to non-null type android.support.v4.app.FragmentActivity");
                        }
                        dVar4.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(context, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "");
                        return;
                    }
                }
                LinkInRoomMuteView.a(LinkInRoomMuteView.this, !r10.f5247b, false, 2, null);
                int mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_interact_anchor_link_has_muted_xxx_anchor, "string", "ttlive_interact_anchor_link_has_muted_xxx_anchor");
                Object[] objArr = new Object[1];
                com.bytedance.android.live.linkpk.c cVar3 = LinkInRoomMuteView.this.f;
                if (cVar3 != null && (user = cVar3.av) != null) {
                    str = user.getNickName();
                }
                objArr[0] = str;
                au.a(an.a(mapRes, objArr));
                return;
            }
            LinkInRoomMuteView.a(LinkInRoomMuteView.this, false, false, 2, null);
        }
    }

    private final void a(Map<String, String> map) {
        com.bytedance.android.live.linkpk.c cVar;
        String str;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (map2 == null || (cVar = this.f) == null) {
            return;
        }
        if (cVar.j == 0) {
            str = "anchor";
        } else if (cVar.N == 0) {
            str = "manual_pk";
        } else {
            str = cVar.N == 1 ? "random_pk" : "";
        }
        map2.put("pk_time", String.valueOf(cVar.j));
        map2.put("anchor_id", this.h);
        map2.put("pk_id", String.valueOf(cVar.d) + "");
        map2.put("connection_type", str);
        map2.put("anchor_cnt", "2");
        map2.put("right_user_id", cVar.e.toString() + "");
        if (cVar.j != 0) {
            map2.put("is_oncemore", com.bytedance.android.live.linkpk.c.h().S ? "1" : "0");
        }
        long j2 = this.g;
        if (j2 != -1) {
            map2.put("room_id", String.valueOf(j2));
        }
    }

    public final void setAnchorAndInit(boolean anchor) {
        this.i = true;
        this.d = anchor;
        if (!anchor) {
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this, View.class, "com.byted.broadcast.lite"), 8);
        } else {
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this, View.class, "com.byted.broadcast.lite"), 0);
        }
    }

    public final void a(com.bytedance.android.live.linkpk.c cVar, long j2, String str) {
        l.d(cVar, "dataHolder");
        l.d(str, "anchorId");
        this.f = cVar;
        this.g = j2;
        this.h = str;
    }

    public final void setMuteStateChangeListener(b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        l.d(bVar2, "listener");
        this.f5248c = bVar2;
    }

    public static /* synthetic */ void a(LinkInRoomMuteView linkInRoomMuteView, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        linkInRoomMuteView.a(z, z2);
    }

    public final void a(boolean z, boolean z2) {
        if (this.i && this.f5247b != z) {
            this.f5247b = z;
            if (this.d) {
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                l.b(context, "context");
                setImageDrawable(ay.a(context, z ? k : j));
            } else if (z) {
                UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this, View.class, "com.byted.broadcast.lite"), 0);
                Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                l.b(context2, "context");
                setImageDrawable(ay.a(context2, k));
            } else {
                UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this, View.class, "com.byted.broadcast.lite"), 8);
            }
            if (z && !this.d && z2) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_anchor_mute, "string", "ttlive_interact_anchor_mute"));
            }
            b bVar = this.f5248c;
            if (bVar != null) {
                bVar.a(z);
            }
        }
    }

    /* compiled from: LinkInRoomMuteView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/ui/LinkInRoomMuteView$Companion;", "", "()V", "MUTE_DRAWABLE", "", "NO_MUTE_DRAWABLE", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}
