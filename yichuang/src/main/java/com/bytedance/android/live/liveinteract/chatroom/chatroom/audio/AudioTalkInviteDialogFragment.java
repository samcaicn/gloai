package com.bytedance.android.live.liveinteract.chatroom.chatroom.audio;

import android.os.Bundle;
import android.view.View;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.adapter.AudioTalkGuestViewBinder;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.presenter.AudioTalkListInvitePresenter;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkGuestSearchBinder;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListContract;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListFragment;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.ListCallback;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.SearchCallback;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.SearchData;
import com.bytedance.android.live.liveinteract.plantform.a.h;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.livesdk.chatroom.g_.a_.o;
import com.bytedance.android.livesdk.common.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: AudioTalkInviteDialogFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Q\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\b\u0018\u0000 !2\u00020\u0001:\u0002!\"B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0019H\u0016J\b\u0010\u001d\u001a\u00020\u0019H\u0016J\u001a\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020 2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\fR\u0014\u0010\r\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/audio/AudioTalkInviteDialogFragment;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkInviteListFragment;", "()V", "adapterCallback", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/ListCallback;", "getAdapterCallback", "()Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/ListCallback;", "adapterSearchCallback", "com/bytedance/android/live/liveinteract/chatroom/chatroom/audio/AudioTalkInviteDialogFragment$adapterSearchCallback$1", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/audio/AudioTalkInviteDialogFragment$adapterSearchCallback$1;", "isAudio", "", "()Z", "isEqualOn", "isKtvOn", "mDataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "userCenter", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter;", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "getUserCenter", "()Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter;", "getScene", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onResume", "onViewCreated", "view", "Landroid/view/View;", "Companion", "InviteCallback", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AudioTalkInviteDialogFragment extends BaseTalkInviteListFragment {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4571a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private com.bytedance.ies.sdk.widgets.a f4572b;

    /* renamed from: c, reason: collision with root package name */
    private final h<d> f4573c;
    private final boolean d;
    private final boolean e;
    private final boolean f;
    private final ListCallback g;
    private final c h;
    private HashMap i;

    /* compiled from: AudioTalkInviteDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/audio/AudioTalkInviteDialogFragment$InviteCallback;", "", "onInviteFailed", "", "throwable", "", "onInviteSuccess", "result", "Lcom/bytedance/android/livesdk/chatroom/interact/model/LinkInviteResult;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface b {
        void a(o oVar);

        void a(Throwable th);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListFragment, com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListContract.b
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this.i;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListFragment, com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListContract.b
    public View _$_findCachedViewById(int i) {
        if (this.i == null) {
            this.i = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.i.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.i.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListFragment
    public int getScene() {
        return 5;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListFragment, com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListContract.b, com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* compiled from: AudioTalkInviteDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/audio/AudioTalkInviteDialogFragment$Companion;", "", "()V", "newInstance", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/audio/AudioTalkInviteDialogFragment;", "view", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/LinkDialogContract$View;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListFragment
    public h<d> getUserCenter() {
        return this.f4573c;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListFragment
    /* renamed from: isAudio, reason: from getter */
    public boolean getD() {
        return this.d;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListFragment
    /* renamed from: isKtvOn, reason: from getter */
    public boolean getE() {
        return this.e;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListFragment
    /* renamed from: isEqualOn, reason: from getter */
    public boolean getF() {
        return this.f;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListFragment
    /* renamed from: getAdapterCallback, reason: from getter */
    public ListCallback getG() {
        return this.g;
    }

    /* compiled from: AudioTalkInviteDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/bytedance/android/live/liveinteract/chatroom/chatroom/audio/AudioTalkInviteDialogFragment$adapterSearchCallback$1", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/SearchCallback;", "search", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c implements SearchCallback {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AudioTalkInviteDialogFragment f4576a;

        @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.SearchCallback
        public void search() {
            com.bytedance.ies.sdk.widgets.a aVar = this.f4576a.f4572b;
            if (aVar != null) {
                aVar.a("data_audio_talk_show_invite_list_or_search", true);
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListFragment, com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.mPresenter = (T) ZeusTransformUtils.preCheckCast(new AudioTalkListInvitePresenter(getRoom(), (BaseTalkInviteListContract.b) ZeusTransformUtils.preCheckCast(this, BaseTalkInviteListContract.b.class, "com.byted.broadcast.lite")), b.a.class, "com.byted.broadcast.lite");
        ((BaseTalkInviteListContract.a) ZeusTransformUtils.preCheckCast(this.mPresenter, BaseTalkInviteListContract.a.class, "com.byted.broadcast.lite")).attach((e) ZeusTransformUtils.preCheckCast(this, e.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListFragment, com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        me.a.a.e mAdapter = getMAdapter();
        if (mAdapter != null) {
            mAdapter.a(SearchData.class, (me.a.a.c) ZeusTransformUtils.preCheckCast(new BaseTalkGuestSearchBinder((SearchCallback) ZeusTransformUtils.preCheckCast(this.h, SearchCallback.class, "com.byted.broadcast.lite")), me.a.a.c.class, "com.byted.broadcast.lite"));
        }
        me.a.a.e mAdapter2 = getMAdapter();
        if (mAdapter2 != null) {
            mAdapter2.a(d.class, (me.a.a.c) ZeusTransformUtils.preCheckCast(new AudioTalkGuestViewBinder(getG(), 1), me.a.a.c.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ((BaseTalkInviteListContract.a) ZeusTransformUtils.preCheckCast(this.mPresenter, BaseTalkInviteListContract.a.class, "com.byted.broadcast.lite")).fetchList();
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        BaseTalkInviteListContract.a aVar = (BaseTalkInviteListContract.a) ZeusTransformUtils.preCheckCast(this.mPresenter, BaseTalkInviteListContract.a.class, "com.byted.broadcast.lite");
        if (aVar != null) {
            aVar.detach();
        }
    }
}
