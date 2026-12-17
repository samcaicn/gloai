package com.bytedance.android.live.liveinteract.chatroom.chatroom.audio;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.adapter.AudioTalkGuestViewBinder;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.presenter.AudioTalkListApplyPresenter;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListFragment;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.ListCallback;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomOperate;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: AudioTalkApplyDialogFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0002\u0004\u000e\u0018\u0000 \u00182\u00020\u0001:\u0002\u0018\u0019B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0011H\u0016J\u001a\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016R\u0010\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/audio/AudioTalkApplyDialogFragment;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkApplyListFragment;", "()V", "adapterCallback", "com/bytedance/android/live/liveinteract/chatroom/chatroom/audio/AudioTalkApplyDialogFragment$adapterCallback$1", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/audio/AudioTalkApplyDialogFragment$adapterCallback$1;", "mTabCallback", "Lcom/bytedance/android/live/liveinteract/plantform/base/Callback;", "", "getMTabCallback", "()Lcom/bytedance/android/live/liveinteract/plantform/base/Callback;", "setMTabCallback", "(Lcom/bytedance/android/live/liveinteract/plantform/base/Callback;)V", "permitCallback", "com/bytedance/android/live/liveinteract/chatroom/chatroom/audio/AudioTalkApplyDialogFragment$permitCallback$1", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/audio/AudioTalkApplyDialogFragment$permitCallback$1;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onViewCreated", "view", "Landroid/view/View;", "Companion", "PermitCallback", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AudioTalkApplyDialogFragment extends BaseTalkApplyListFragment {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4534a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private com.bytedance.android.live.liveinteract.plantform.a.a<Integer> f4535b;

    /* renamed from: c, reason: collision with root package name */
    private final c f4536c;
    private final e d;
    private HashMap e;

    /* compiled from: AudioTalkApplyDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0005H&¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/audio/AudioTalkApplyDialogFragment$PermitCallback;", "", "onPermitFailed", "", "userId", "", "e", "", "onPermitSuccess", "id", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface b {
        void a(String str);

        void a(String str, Throwable th);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListFragment, com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.b
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this.e;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListFragment, com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.b
    public View _$_findCachedViewById(int i) {
        if (this.e == null) {
            this.e = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.e.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.e.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListFragment, com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.b, com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* compiled from: AudioTalkApplyDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/audio/AudioTalkApplyDialogFragment$Companion;", "", "()V", "newInstance", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/audio/AudioTalkApplyDialogFragment;", "view", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/LinkDialogContract$View;", "callback", "Lcom/bytedance/android/live/liveinteract/plantform/base/Callback;", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public final com.bytedance.android.live.liveinteract.plantform.a.a<Integer> a() {
        return this.f4535b;
    }

    /* compiled from: AudioTalkApplyDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/live/liveinteract/chatroom/chatroom/audio/AudioTalkApplyDialogFragment$adapterCallback$1", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/ListCallback;", "accept", "", "linkPlayerInfo", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "invite", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c implements ListCallback {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AudioTalkApplyDialogFragment f4537a;

        @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.ListCallback
        public void invite(com.bytedance.android.live.liveinteract.plantform.model.d dVar) {
            l.d(dVar, "linkPlayerInfo");
        }

        @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.ListCallback
        public void accept(com.bytedance.android.live.liveinteract.plantform.model.d dVar) {
            User a2;
            l.d(dVar, "linkPlayerInfo");
            if (this.f4537a.isViewValid() && (a2 = dVar.a()) != null) {
                me.a.a.e mAdapter = this.f4537a.getMAdapter();
                if (mAdapter != null) {
                    mAdapter.notifyDataSetChanged();
                }
                if (!this.f4537a.getIsAnchor() && !((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().h()) {
                    if (((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().g()) {
                        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_admin_not_allow_operate_for_talk_room, "string", "ttlive_admin_not_allow_operate_for_talk_room"));
                    } else {
                        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_guest_not_allow_operate_for_talk_room, "string", "ttlive_guest_not_allow_operate_for_talk_room"));
                    }
                    com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.a(k.b);
                    return;
                }
                IAudioTalkService a3 = IAudioTalkService.f4577a.a();
                if (a3 != null) {
                    String id = a2.getId();
                    l.b(id, "user.id");
                    String id2 = a2.getId();
                    l.b(id2, "user.id");
                    a3.b(id, id2);
                }
                j jVar = j.a;
                String id3 = a2.getId();
                l.b(id3, "user.id");
                j.a(jVar, id3, this.f4537a.getIsAnchor() ? "anchor" : "administrator", (List) null, (String) null, false, 28, (Object) null);
            }
        }
    }

    /* compiled from: AudioTalkApplyDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0005H\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/live/liveinteract/chatroom/chatroom/audio/AudioTalkApplyDialogFragment$permitCallback$1", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/audio/AudioTalkApplyDialogFragment$PermitCallback;", "onPermitFailed", "", "userId", "", "e", "", "onPermitSuccess", "id", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e implements b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AudioTalkApplyDialogFragment f4539a;

        @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.AudioTalkApplyDialogFragment.b
        public void a(String str) {
            l.d(str, "id");
        }

        @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.AudioTalkApplyDialogFragment.b
        public void a(String str, Throwable th) {
            l.d(str, "userId");
            o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f4539a.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th, ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_list_permit_error, "string", "ttlive_live_interact_list_permit_error"));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListFragment, com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.mPresenter = (T) ZeusTransformUtils.preCheckCast(new AudioTalkListApplyPresenter(getRoom(), (BaseTalkApplyListContract.b) ZeusTransformUtils.preCheckCast(this, BaseTalkApplyListContract.b.class, "com.byted.broadcast.lite")), b.a.class, "com.byted.broadcast.lite");
        ((BaseTalkApplyListContract.a) ZeusTransformUtils.preCheckCast(this.mPresenter, BaseTalkApplyListContract.a.class, "com.byted.broadcast.lite")).attach((com.bytedance.android.livesdk.common.e) ZeusTransformUtils.preCheckCast(this, com.bytedance.android.livesdk.common.e.class, "com.byted.broadcast.lite"));
        IAudioTalkService a2 = IAudioTalkService.f4577a.a();
        if (a2 != null) {
            a2.a((b) ZeusTransformUtils.preCheckCast(this.d, b.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListFragment, com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        me.a.a.e mAdapter = getMAdapter();
        if (mAdapter != null) {
            mAdapter.a(com.bytedance.android.live.liveinteract.plantform.model.d.class, (me.a.a.c) ZeusTransformUtils.preCheckCast(new AudioTalkGuestViewBinder((ListCallback) ZeusTransformUtils.preCheckCast(this.f4536c, ListCallback.class, "com.byted.broadcast.lite"), 0), me.a.a.c.class, "com.byted.broadcast.lite"));
        }
        TextView mInviteTv = getMInviteTv();
        if (mInviteTv != null) {
            mInviteTv.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: AudioTalkApplyDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            com.bytedance.android.live.liveinteract.plantform.a.a<Integer> a2 = AudioTalkApplyDialogFragment.this.a();
            if (a2 != null) {
                a2.run(1);
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListFragment, com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        BaseTalkApplyListContract.a aVar = (BaseTalkApplyListContract.a) ZeusTransformUtils.preCheckCast(this.mPresenter, BaseTalkApplyListContract.a.class, "com.byted.broadcast.lite");
        if (aVar != null) {
            aVar.detach();
        }
        IAudioTalkService a2 = IAudioTalkService.f4577a.a();
        if (a2 != null) {
            a2.n();
        }
    }
}
