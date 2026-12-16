package com.bytedance.android.live.liveinteract.interact.audience.c.v2;

import android.os.Bundle;
import android.view.View;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.m;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListFragmentV2;
import com.bytedance.android.live.liveinteract.videotalk.presenter.VideoTalkListApplyPresenter;
import com.bytedance.android.livesdk.common.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: InteractAudienceApplyListFragmentV2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/liveinteract/interact/audience/fragment/v2/InteractAudienceApplyListFragmentV2;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkApplyListFragmentV2;", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onResume", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.interact.audience.c.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class InteractAudienceApplyListFragmentV2 extends BaseTalkApplyListFragmentV2 {

    /* renamed from: a, reason: collision with root package name */
    public static final a f5455a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private HashMap f5456b;

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListFragmentV2, com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.b
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this.f5456b;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListFragmentV2, com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.b
    public View _$_findCachedViewById(int i) {
        if (this.f5456b == null) {
            this.f5456b = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.f5456b.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f5456b.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListFragmentV2, com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.b, com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public static final /* synthetic */ void a(InteractAudienceApplyListFragmentV2 interactAudienceApplyListFragmentV2, m.b bVar) {
        interactAudienceApplyListFragmentV2.mDialog = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
    }

    /* compiled from: InteractAudienceApplyListFragmentV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007¨\u0006\r"}, d2 = {"Lcom/bytedance/android/live/liveinteract/interact/audience/fragment/v2/InteractAudienceApplyListFragmentV2$Companion;", "", "()V", "newInstance", "Lcom/bytedance/android/live/liveinteract/interact/audience/fragment/v2/InteractAudienceApplyListFragmentV2;", "view", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/LinkDialogContract$View;", "isVideo", "", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "dataLoadCallback", "Lcom/bytedance/android/live/liveinteract/interact/audience/fragment/v2/InteractAudienceListCallback;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.c.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        @JvmStatic
        public final InteractAudienceApplyListFragmentV2 a(m.b bVar, boolean z, com.bytedance.ies.sdk.widgets.a aVar, InteractAudienceListCallback interactAudienceListCallback) {
            m.b bVar2 = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
            InteractAudienceListCallback interactAudienceListCallback2 = (InteractAudienceListCallback) ZeusTransformUtils.wrapperContextForParams(interactAudienceListCallback, InteractAudienceListCallback.class, "com.byted.broadcast.lite");
            l.d(bVar2, "view");
            l.d(interactAudienceListCallback2, "dataLoadCallback");
            InteractAudienceApplyListFragmentV2 interactAudienceApplyListFragmentV2 = new InteractAudienceApplyListFragmentV2();
            InteractAudienceApplyListFragmentV2.a(interactAudienceApplyListFragmentV2, bVar2);
            interactAudienceApplyListFragmentV2.a(aVar);
            interactAudienceApplyListFragmentV2.a(interactAudienceListCallback2);
            interactAudienceApplyListFragmentV2.a(z);
            return interactAudienceApplyListFragmentV2;
        }
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        f();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListFragmentV2, com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.mPresenter = (T) ZeusTransformUtils.preCheckCast(new VideoTalkListApplyPresenter(getM(), (BaseTalkApplyListContract.b) ZeusTransformUtils.preCheckCast(this, BaseTalkApplyListContract.b.class, "com.byted.broadcast.lite")), b.a.class, "com.byted.broadcast.lite");
        ((BaseTalkApplyListContract.a) ZeusTransformUtils.preCheckCast(this.mPresenter, BaseTalkApplyListContract.a.class, "com.byted.broadcast.lite")).attach((e) ZeusTransformUtils.preCheckCast(this, e.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListFragmentV2, com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        BaseTalkApplyListContract.a aVar = (BaseTalkApplyListContract.a) ZeusTransformUtils.preCheckCast(this.mPresenter, BaseTalkApplyListContract.a.class, "com.byted.broadcast.lite");
        if (aVar != null) {
            aVar.detach();
        }
    }
}
