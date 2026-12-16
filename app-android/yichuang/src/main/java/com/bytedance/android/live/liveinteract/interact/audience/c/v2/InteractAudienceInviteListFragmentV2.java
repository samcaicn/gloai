package com.bytedance.android.live.liveinteract.interact.audience.c.v2;

import android.os.Bundle;
import android.view.View;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.m;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListContract;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListFragmentV2;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.live.liveinteract.videotalk.presenter.VideoTalkListInvitePresenter;
import com.bytedance.android.livesdk.common.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;

/* compiled from: InteractAudienceInviteListFragmentV2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0011H\u0016J\b\u0010\u0015\u001a\u00020\u0011H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR#\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/live/liveinteract/interact/audience/fragment/v2/InteractAudienceInviteListFragmentV2;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkInviteListFragmentV2;", "()V", "mDataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "getMDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setMDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "userCenter", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter;", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "getUserCenter", "()Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter;", "userCenter$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onResume", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.interact.audience.c.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class InteractAudienceInviteListFragmentV2 extends BaseTalkInviteListFragmentV2 {

    /* renamed from: a, reason: collision with root package name */
    public static final a f5461a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private com.bytedance.ies.sdk.widgets.a f5462b;

    /* renamed from: c, reason: collision with root package name */
    private final g f5463c = h.a((Function0) ZeusTransformUtils.preCheckCast(b.f5464a, Function0.class, "com.byted.broadcast.lite"));
    private HashMap d;

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListFragmentV2, com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListContract.b
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this.d;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListFragmentV2, com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListContract.b
    public View _$_findCachedViewById(int i) {
        if (this.d == null) {
            this.d = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.d.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.d.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListFragmentV2, com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListContract.b, com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public static final /* synthetic */ void a(InteractAudienceInviteListFragmentV2 interactAudienceInviteListFragmentV2, m.b bVar) {
        interactAudienceInviteListFragmentV2.mDialog = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
    }

    /* compiled from: InteractAudienceInviteListFragmentV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007¨\u0006\r"}, d2 = {"Lcom/bytedance/android/live/liveinteract/interact/audience/fragment/v2/InteractAudienceInviteListFragmentV2$Companion;", "", "()V", "newInstance", "Lcom/bytedance/android/live/liveinteract/interact/audience/fragment/v2/InteractAudienceInviteListFragmentV2;", "view", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/LinkDialogContract$View;", "isVideo", "", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "dataLoadCallback", "Lcom/bytedance/android/live/liveinteract/interact/audience/fragment/v2/InteractAudienceListCallback;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.c.a.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        @JvmStatic
        public final InteractAudienceInviteListFragmentV2 a(m.b bVar, boolean z, com.bytedance.ies.sdk.widgets.a aVar, InteractAudienceListCallback interactAudienceListCallback) {
            m.b bVar2 = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
            InteractAudienceListCallback interactAudienceListCallback2 = (InteractAudienceListCallback) ZeusTransformUtils.wrapperContextForParams(interactAudienceListCallback, InteractAudienceListCallback.class, "com.byted.broadcast.lite");
            l.d(bVar2, "view");
            l.d(interactAudienceListCallback2, "dataLoadCallback");
            InteractAudienceInviteListFragmentV2 interactAudienceInviteListFragmentV2 = new InteractAudienceInviteListFragmentV2();
            InteractAudienceInviteListFragmentV2.a(interactAudienceInviteListFragmentV2, bVar2);
            interactAudienceInviteListFragmentV2.a(aVar);
            interactAudienceInviteListFragmentV2.a(interactAudienceListCallback2);
            interactAudienceInviteListFragmentV2.a(z);
            return interactAudienceInviteListFragmentV2;
        }
    }

    public final void a(com.bytedance.ies.sdk.widgets.a aVar) {
        this.f5462b = aVar;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListFragmentV2, com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.mPresenter = (T) ZeusTransformUtils.preCheckCast(new VideoTalkListInvitePresenter(getE(), (BaseTalkInviteListContract.b) ZeusTransformUtils.preCheckCast(this, BaseTalkInviteListContract.b.class, "com.byted.broadcast.lite")), b.a.class, "com.byted.broadcast.lite");
        ((BaseTalkInviteListContract.a) ZeusTransformUtils.preCheckCast(this.mPresenter, BaseTalkInviteListContract.a.class, "com.byted.broadcast.lite")).attach((e) ZeusTransformUtils.preCheckCast(this, e.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        b();
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        BaseTalkInviteListContract.a aVar = (BaseTalkInviteListContract.a) ZeusTransformUtils.preCheckCast(this.mPresenter, BaseTalkInviteListContract.a.class, "com.byted.broadcast.lite");
        if (aVar != null) {
            aVar.detach();
        }
    }

    /* compiled from: InteractAudienceInviteListFragmentV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter;", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.c.a.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b extends kotlin.jvm.internal.m implements Function0<com.bytedance.android.live.liveinteract.plantform.a.h<d>> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f5464a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.bytedance.android.live.liveinteract.plantform.a.h<d> invoke() {
            return com.bytedance.android.live.liveinteract.chatroom.chatroom.util.b.b();
        }
    }
}
