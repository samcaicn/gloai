package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.adapter;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.adapter.a;
import com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.live.liveinteract.videotalk.DiffCallBack;
import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiCoreInfo;
import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiView;
import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.EmojiAnimationListener;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.ui.LinkGuestSendGiftView;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.by;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* compiled from: LinkInRoomAudioGuestAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a, reason: collision with root package name */
    private List<d> f4885a;

    /* renamed from: b, reason: collision with root package name */
    private b f4886b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f4887c;

    /* compiled from: LinkInRoomAudioGuestAdapter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface b {
        void a(int i, boolean z);

        void a(int i, boolean z, User user);

        void a(d dVar);

        void a(by byVar);

        void b(d dVar);
    }

    public a(List<d> list, b bVar, boolean z) {
        List<d> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        this.f4885a = new ArrayList();
        this.f4885a = list2;
        this.f4886b = bVar2;
        this.f4887c = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new c(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_item_radio_interact_empty_stub, "layout", "ttlive_item_radio_interact_empty_stub"), viewGroup, false, "com.byted.broadcast.lite"));
        }
        return new C0116a(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_item_radio_interact_guest_stub_v2, "layout", "ttlive_item_radio_interact_guest_stub_v2"), viewGroup, false, "com.byted.broadcast.lite"));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        String d = ((d) ZeusTransformUtils.preCheckCast(this.f4885a.get(i), d.class, "com.byted.broadcast.lite")).d();
        return (TextUtils.isEmpty(d) || TextUtils.equals(d, "0")) ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (ZeusTransformUtils.instanceOf(viewHolder, c.class)) {
            ((c) ZeusTransformUtils.preCheckCast(viewHolder, c.class, "com.byted.broadcast.lite")).a(i);
        } else if (ZeusTransformUtils.instanceOf(viewHolder, C0116a.class)) {
            ((C0116a) ZeusTransformUtils.preCheckCast(viewHolder, C0116a.class, "com.byted.broadcast.lite")).a((d) ZeusTransformUtils.preCheckCast(this.f4885a.get(i), d.class, "com.byted.broadcast.lite"), i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0050 A[SYNTHETIC] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r8, int r9, java.util.List<java.lang.Object> r10) {
        /*
            r7 = this;
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r10, r0, r1)
            java.util.List r10 = (java.util.List) r10
            boolean r0 = com.bytedance.common.utility.Lists.isEmpty(r10)
            if (r0 != 0) goto La7
            java.lang.Class<com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a.a$c> r0 = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a.a.c.class
            boolean r0 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r8, r0)
            if (r0 == 0) goto L1a
            goto La7
        L1a:
            java.lang.Class<com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a.a$a> r0 = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.adapter.a.C0116a.class
            boolean r0 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r8, r0)
            if (r0 == 0) goto Laa
            java.lang.Class<com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a.a$a> r0 = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.adapter.a.C0116a.class
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r8, r0, r1)
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a.a$a r8 = (com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.adapter.a.C0116a) r8
            r0 = 0
            java.lang.Object r10 = r10.get(r0)
            java.lang.Class<android.os.Bundle> r2 = android.os.Bundle.class
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r10, r2, r1)
            android.os.Bundle r10 = (android.os.Bundle) r10
            java.util.List<com.bytedance.android.live.liveinteract.plantform.model.d> r2 = r7.f4885a
            java.lang.Object r9 = r2.get(r9)
            java.lang.Class<com.bytedance.android.live.liveinteract.plantform.model.d> r2 = com.bytedance.android.live.liveinteract.plantform.model.d.class
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r9, r2, r1)
            com.bytedance.android.live.liveinteract.plantform.model.d r9 = (com.bytedance.android.live.liveinteract.plantform.model.d) r9
            r8.a(r9)
            java.util.Set r9 = r10.keySet()
            java.util.Iterator r9 = r9.iterator()
        L50:
            boolean r2 = r9.hasNext()
            if (r2 == 0) goto Laa
            java.lang.Object r2 = r9.next()
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r1)
            java.lang.String r2 = (java.lang.String) r2
            r2.hashCode()
            r3 = -1
            int r4 = r2.hashCode()
            java.lang.String r5 = "silence_status"
            java.lang.String r6 = "fan_ticket"
            switch(r4) {
                case -1823813192: goto L87;
                case -656849637: goto L7c;
                case -39481008: goto L73;
                default: goto L72;
            }
        L72:
            goto L8f
        L73:
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L7a
            goto L8f
        L7a:
            r3 = 2
            goto L8f
        L7c:
            java.lang.String r4 = "avatar_medium"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L85
            goto L8f
        L85:
            r3 = 1
            goto L8f
        L87:
            boolean r2 = r2.equals(r6)
            if (r2 != 0) goto L8e
            goto L8f
        L8e:
            r3 = 0
        L8f:
            switch(r3) {
                case 0: goto L9f;
                case 1: goto L9b;
                case 2: goto L93;
                default: goto L92;
            }
        L92:
            goto L50
        L93:
            int r2 = r10.getInt(r5)
            r8.a(r2)
            goto L50
        L9b:
            r8.a()
            goto L50
        L9f:
            long r2 = r10.getLong(r6)
            r8.a(r2)
            goto L50
        La7:
            r7.onBindViewHolder(r8, r9)
        Laa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.adapter.a.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int, java.util.List):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f4885a.size();
    }

    public void a() {
        a(a((List<d>) new ArrayList(this.f4885a), false));
    }

    public void a(List<d> list) {
        List<d> a2 = a((List<d>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), true);
        DiffUtil.DiffResult calculateDiff = DiffUtil.calculateDiff(new DiffCallBack(this.f4885a, a2), true);
        this.f4885a = a2;
        calculateDiff.dispatchUpdatesTo(this);
    }

    private List<d> a(List<d> list, boolean z) {
        List<d> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        boolean z2 = ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().q(), Integer.class, "com.byted.broadcast.lite")).intValue() == 2;
        ListIterator<d> listIterator = list2.listIterator();
        while (true) {
            if (!listIterator.hasNext()) {
                break;
            }
            d dVar = (d) ZeusTransformUtils.preCheckCast(listIterator.next(), d.class, "com.byted.broadcast.lite");
            if (!z2 && dVar != null && dVar.a() != null && TextUtils.equals(dVar.a().getId(), ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b())) {
                listIterator.set(new d());
                if (z) {
                    g.b(dVar.a().getId(), ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().q(), Integer.class, "com.byted.broadcast.lite")).intValue());
                }
            }
        }
        return list2;
    }

    public List<d> b() {
        return this.f4885a;
    }

    public void a(Map<String, Boolean> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        for (int i = 0; i < this.f4885a.size(); i++) {
            d dVar = (d) ZeusTransformUtils.preCheckCast(this.f4885a.get(i), d.class, "com.byted.broadcast.lite");
            Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(map2.get(String.valueOf(dVar.d())), Boolean.class, "com.byted.broadcast.lite");
            if (!TextUtils.isEmpty(dVar.d()) && !TextUtils.equals(dVar.d(), "0") && bool != null && (!bool.booleanValue() || bool.booleanValue() != dVar.b())) {
                dVar.x = bool.booleanValue() ? 1 : 0;
                this.f4886b.a(i, dVar.b(), dVar.a());
            }
        }
    }

    public int a(String str) {
        for (int i = 0; i < this.f4885a.size(); i++) {
            d dVar = (d) ZeusTransformUtils.preCheckCast(this.f4885a.get(i), d.class, "com.byted.broadcast.lite");
            if (dVar != null && dVar.a() != null && TextUtils.equals(dVar.a().getId(), str)) {
                return i;
            }
        }
        return -1;
    }

    public int a(String str, long j) {
        for (int i = 0; i < this.f4885a.size(); i++) {
            d dVar = (d) ZeusTransformUtils.preCheckCast(this.f4885a.get(i), d.class, "com.byted.broadcast.lite");
            if (!TextUtils.isEmpty(dVar.d()) && !TextUtils.equals(dVar.d(), "0") && dVar.a() != null && TextUtils.equals(dVar.a().getId(), str)) {
                ((d) ZeusTransformUtils.preCheckCast(this.f4885a.get(i), d.class, "com.byted.broadcast.lite")).a(j);
                return i;
            }
        }
        return -1;
    }

    /* compiled from: LinkInRoomAudioGuestAdapter.java */
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class C0116a extends RecyclerView.ViewHolder {

        /* renamed from: a, reason: collision with root package name */
        d f4888a;

        /* renamed from: c, reason: collision with root package name */
        private ImageView f4890c;
        private TextView d;
        private View e;
        private HSImageView f;
        private LinkGuestSendGiftView g;
        private DynamicEmojiView h;

        C0116a(View view) {
            super(view);
            this.f4890c = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.guest_avatar, "id", "guest_avatar")), ImageView.class, "com.byted.broadcast.lite");
            this.d = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.guest_name, "id", "guest_name")), TextView.class, "com.byted.broadcast.lite");
            this.e = view.findViewById(ZeusTransformUtils.mapRes(R.id.guest_silence_bg, "id", "guest_silence_bg"));
            this.f = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.new_effet, "id", "new_effet")), HSImageView.class, "com.byted.broadcast.lite");
            this.g = (LinkGuestSendGiftView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.link_guest_fans_ticket_count, "id", "link_guest_fans_ticket_count")), LinkGuestSendGiftView.class, "com.byted.broadcast.lite");
            this.h = (DynamicEmojiView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.dynamic_emoji_view, "id", "dynamic_emoji_view")), DynamicEmojiView.class, "com.byted.broadcast.lite");
            UIUtils.setViewVisibility(this.f, 0);
            this.g.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a.-$$Lambda$a$a$tvvbx4HovRryDgtP8W5NWja2NgQ
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    a.C0116a.this.b(view2);
                }
            });
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a.-$$Lambda$a$a$2TXNRCVQo8_QzReWP1jv5oMm43s
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    a.C0116a.this.a(view2);
                }
            });
            this.h.setOnEmojiAnimationListener(new EmojiAnimationListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a.-$$Lambda$a$a$Q8e2Af8mMKARpT2YLxiCtGe8GFs
                public final void onEnd(DynamicEmojiCoreInfo dynamicEmojiCoreInfo) {
                    a.C0116a.this.b(dynamicEmojiCoreInfo);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(View view) {
            a.this.f4886b.b(this.f4888a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(View view) {
            a.this.f4886b.a(this.f4888a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(DynamicEmojiCoreInfo dynamicEmojiCoreInfo) {
            a.this.f4886b.a(a(dynamicEmojiCoreInfo));
        }

        public void a(d dVar, int i) {
            this.f4888a = dVar;
            User a2 = dVar.a();
            if (a2 != null) {
                l.b(this.f4890c, a2.getAvatarMedium());
                this.d.setText(d.b(a2.getRealNickName()));
            }
            a(dVar.d);
            this.g.setAllowSendGift(dVar.B);
            this.g.a(dVar.c());
        }

        public void a(d dVar) {
            this.f4888a = dVar;
        }

        public void a(long j) {
            d dVar = this.f4888a;
            if (dVar != null) {
                dVar.a(j);
            }
            this.g.a(j);
        }

        public void a(int i) {
            if (i != 0) {
                this.e.setVisibility(0);
            } else {
                this.e.setVisibility(8);
            }
        }

        public void a() {
            User a2 = this.f4888a.a();
            if (a2 != null) {
                l.b(this.f4890c, a2.getAvatarMedium());
            }
        }

        private void b() {
            String str = (String) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_AUDIO_INTERACT_AVATAR_EFFECT.getValue(), String.class, "com.byted.broadcast.lite");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f.setController(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(Uri.parse(str)).c(true), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j());
            this.f.setVisibility(0);
        }

        private void c() {
            this.f.setController(null);
            this.f.setVisibility(8);
        }

        public void a(boolean z) {
            if (z && this.f4888a.d == 0) {
                this.f.setVisibility(0);
                b();
            } else {
                c();
            }
        }

        public void a(by byVar) {
            this.h.consumeDynamicEmojiMessage(b(byVar));
        }

        public DynamicEmojiCoreInfo b(by byVar) {
            return new DynamicEmojiCoreInfo(byVar.a, byVar.c, byVar.d, byVar.baseMessage);
        }

        public by a(DynamicEmojiCoreInfo dynamicEmojiCoreInfo) {
            by byVar = new by();
            byVar.a = dynamicEmojiCoreInfo.getFromUser();
            byVar.c = dynamicEmojiCoreInfo.getDynamicEmoji();
            byVar.d = dynamicEmojiCoreInfo.getRandomEmojiImage();
            byVar.baseMessage = dynamicEmojiCoreInfo.getBaseMessage();
            return byVar;
        }
    }

    /* compiled from: LinkInRoomAudioGuestAdapter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class c extends RecyclerView.ViewHolder {

        /* renamed from: b, reason: collision with root package name */
        private TextView f4892b;

        /* renamed from: c, reason: collision with root package name */
        private int f4893c;
        private ImageView d;
        private TextView e;
        private LottieAnimationView f;

        c(View view) {
            super(view);
            this.f4892b = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.empty_num_tv, "id", "empty_num_tv")), TextView.class, "com.byted.broadcast.lite");
            this.d = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.add, "id", "add")), ImageView.class, "com.byted.broadcast.lite");
            this.e = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.link_text, "id", "link_text")), TextView.class, "com.byted.broadcast.lite");
            this.f = (LottieAnimationView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.link_guide_effect, "id", "link_guide_effect")), LottieAnimationView.class, "com.byted.broadcast.lite");
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a.-$$Lambda$a$c$B95BRNy2wJbqsu9_4LTPC7ntYJA
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    a.c.this.a(view2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(View view) {
            boolean z = this.f.isAnimating() && UIUtils.isViewVisible(this.f);
            b();
            if (a.this.f4885a == null || a.this.f4885a.size() == 0) {
                a.this.f4886b.a(this.f4893c, z);
                return;
            }
            if (a.this.f4887c) {
                a.this.f4886b.a(this.f4893c, z);
                return;
            }
            String b2 = ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b();
            Iterator it = a.this.f4885a.iterator();
            while (it.hasNext()) {
                d dVar = (d) ZeusTransformUtils.preCheckCast(it.next(), d.class, "com.byted.broadcast.lite");
                if (dVar.a() != null && TextUtils.equals(b2, dVar.a().getId()) && !((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().h()) {
                    return;
                }
            }
            a.this.f4886b.a(this.f4893c, z);
        }

        public void a(int i) {
            this.f4893c = i;
            if (a.this.f4887c) {
                this.e.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_radio_interact_invite_link, "string", "ttlive_live_radio_interact_invite_link"));
            }
            if (a.this.f4887c) {
                this.f4892b.setText(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_guest_stub, "string", "ttlive_live_interact_guest_stub"), Integer.valueOf(this.f4893c + 1)));
                UIUtils.setViewVisibility(this.f4892b, 0);
                UIUtils.setViewVisibility(this.d, 8);
            } else {
                UIUtils.setViewVisibility(this.d, 0);
                UIUtils.setViewVisibility(this.f4892b, 0);
                UIUtils.setText(this.f4892b, "");
            }
            UIUtils.setViewVisibility(this.f, 4);
        }

        public void a() {
            this.f.setAnimation("radio_guide_ripple.json");
            this.f.loop(true);
            this.f.playAnimation();
            UIUtils.setViewVisibility(this.f, 0);
            if (a.this.f4887c) {
                return;
            }
            this.e.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_radio_interact_guide, "string", "ttlive_live_radio_interact_guide"));
            this.f.addAnimatorListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a.a.c.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    c.this.e.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_radio_interact_waiting, "string", "ttlive_live_radio_interact_waiting"));
                }
            });
        }

        public void b() {
            if (this.f.isAnimating()) {
                this.f.cancelAnimation();
            }
            UIUtils.setViewVisibility(this.f, 4);
            if (a.this.f4887c) {
                return;
            }
            this.e.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_radio_interact_waiting, "string", "ttlive_live_radio_interact_waiting"));
        }
    }
}
