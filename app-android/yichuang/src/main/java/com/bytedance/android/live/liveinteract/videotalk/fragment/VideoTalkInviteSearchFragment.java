package com.bytedance.android.live.liveinteract.videotalk.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteSearchContract;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteSearchFragment;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.ListCallback;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.b;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.m;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAdminService;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService;
import com.bytedance.android.live.liveinteract.plantform.base.h;
import com.bytedance.android.live.liveinteract.plantform.core.AnchorLinkManager;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomOperate;
import com.bytedance.android.live.liveinteract.videotalk.adapter.VideoTalkGuestViewBinder;
import com.bytedance.android.live.liveinteract.videotalk.presenter.VideoTalkInviteSearchPresenter;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.ae;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.g;
import me.a.a.c;
import me.a.a.e;

/* compiled from: VideoTalkInviteSearchFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0004\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\u001a\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016R\u0010\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkInviteSearchFragment;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkInviteSearchFragment;", "()V", "adapterCallback", "com/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkInviteSearchFragment$adapterCallback$1", "Lcom/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkInviteSearchFragment$adapterCallback$1;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onViewCreated", "view", "Landroid/view/View;", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoTalkInviteSearchFragment extends l {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private HashMap _$_findViewCache;
    private final VideoTalkInviteSearchFragment$adapterCallback$1 adapterCallback = new s() { // from class: com.bytedance.android.live.liveinteract.videotalk.fragment.VideoTalkInviteSearchFragment$adapterCallback$1
        public void accept(d dVar) {
            kotlin.jvm.internal.l.d(dVar, "linkPlayerInfo");
        }

        public void invite(d dVar) {
            AnchorLinkManager anchorLinkManager;
            h<d> linkUserInfoCenter;
            List<d> c;
            kotlin.jvm.internal.l.d(dVar, "linkPlayerInfo");
            User a = dVar.a();
            if (a != null) {
                IVideoTalkAnchorService a2 = IVideoTalkAnchorService.a.a();
                if (a2 != null && (linkUserInfoCenter = a2.getLinkUserInfoCenter()) != null && (c = linkUserInfoCenter.c()) != null) {
                    Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(c, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it.hasNext()) {
                        d dVar2 = (d) ZeusTransformUtils.preCheckCast(it.next(), d.class, "com.byted.broadcast.lite");
                        String id = a.getId();
                        kotlin.jvm.internal.l.b(dVar2, "onlineUser");
                        User a3 = dVar2.a();
                        kotlin.jvm.internal.l.b(a3, "onlineUser.user");
                        kotlin.jvm.internal.l.a(id, a3.getId());
                    }
                }
                Room room = VideoTalkInviteSearchFragment.this.getRoom();
                if (room != null) {
                    e mAdapter = VideoTalkInviteSearchFragment.this.getMAdapter();
                    if (mAdapter != null) {
                        mAdapter.notifyDataSetChanged();
                    }
                    if (VideoTalkInviteSearchFragment.this.getMIsAnchor()) {
                        IVideoTalkAnchorService a4 = IVideoTalkAnchorService.a.a();
                        if (a4 != null && (anchorLinkManager = a4.getAnchorLinkManager()) != null) {
                            long id2 = room.getId();
                            String id3 = a.getId();
                            kotlin.jvm.internal.l.b(id3, "it.id");
                            String id4 = a.getId();
                            kotlin.jvm.internal.l.b(id4, "it.id");
                            anchorLinkManager.a(id2, id3, id4, 16);
                        }
                    } else if (((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().h()) {
                        IVideoTalkAdminService a5 = IVideoTalkAdminService.a.a();
                        if (a5 != null) {
                            long id5 = room.getId();
                            String id6 = a.getId();
                            kotlin.jvm.internal.l.b(id6, "it.id");
                            String id7 = a.getId();
                            kotlin.jvm.internal.l.b(id7, "it.id");
                            a5.invite(id5, id6, id7, 16);
                        }
                    } else {
                        if (((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().g()) {
                            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_admin_not_allow_operate_for_talk_room, "string", "ttlive_admin_not_allow_operate_for_talk_room"));
                        } else {
                            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_guest_not_allow_operate_for_talk_room, "string", "ttlive_guest_not_allow_operate_for_talk_room"));
                        }
                        LinkSlardarMonitor.a(TalkRoomOperate.INVITE);
                    }
                }
                String str = VideoTalkInviteSearchFragment.this.getMIsAnchor() ? "anchor" : "administrator";
                String id8 = a.getId();
                kotlin.jvm.internal.l.b(id8, "it.id");
                TalkRoomLogUtils.a(str, id8, "search", (Boolean) null, 8, (Object) null);
            }
        }
    };

    @JvmStatic
    public static final VideoTalkInviteSearchFragment newInstance(m.b bVar, a aVar) {
        return INSTANCE.newInstance((m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite"), aVar);
    }

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this._$_findViewCache.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public static final /* synthetic */ void access$setMDialog$p(VideoTalkInviteSearchFragment videoTalkInviteSearchFragment, m.b bVar) {
        videoTalkInviteSearchFragment.mDialog = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
    }

    /* compiled from: VideoTalkInviteSearchFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkInviteSearchFragment$Companion;", "", "()V", "newInstance", "Lcom/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkInviteSearchFragment;", "dialog", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/LinkDialogContract$View;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        @JvmStatic
        public final VideoTalkInviteSearchFragment newInstance(m.b bVar, a aVar) {
            m.b bVar2 = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(bVar2, "dialog");
            VideoTalkInviteSearchFragment videoTalkInviteSearchFragment = new VideoTalkInviteSearchFragment();
            videoTalkInviteSearchFragment.setMDataCenter(aVar);
            VideoTalkInviteSearchFragment.access$setMDialog$p(videoTalkInviteSearchFragment, bVar2);
            return videoTalkInviteSearchFragment;
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.mPresenter = (b.a) ZeusTransformUtils.preCheckCast(new VideoTalkInviteSearchPresenter(getRoom(), (k.b) ZeusTransformUtils.preCheckCast(this, k.b.class, "com.byted.broadcast.lite")), b.a.class, "com.byted.broadcast.lite");
        ((k.a) ZeusTransformUtils.preCheckCast(this.mPresenter, k.a.class, "com.byted.broadcast.lite")).attach((com.bytedance.android.livesdk.common.e) ZeusTransformUtils.preCheckCast(this, com.bytedance.android.livesdk.common.e.class, "com.byted.broadcast.lite"));
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        TextView mCloseTv = getMCloseTv();
        if (mCloseTv != null) {
            mCloseTv.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.fragment.VideoTalkInviteSearchFragment$onViewCreated$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    VideoTalkInviteSearchFragment.this.getList().clear();
                    e mAdapter = VideoTalkInviteSearchFragment.this.getMAdapter();
                    if (mAdapter != null) {
                        mAdapter.notifyDataSetChanged();
                    }
                    EditText mEditText = VideoTalkInviteSearchFragment.this.getMEditText();
                    if (mEditText != null) {
                        mEditText.setText((CharSequence) ZeusTransformUtils.preCheckCast("", CharSequence.class, "com.byted.broadcast.lite"));
                    }
                    ae.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoTalkInviteSearchFragment.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), VideoTalkInviteSearchFragment.this.getMEditText());
                    a mDataCenter = VideoTalkInviteSearchFragment.this.getMDataCenter();
                    if (mDataCenter != null) {
                        mDataCenter.a("data_video_talk_show_invite_list_or_search", false);
                    }
                }
            }, View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        e mAdapter = getMAdapter();
        if (mAdapter != null) {
            mAdapter.a(d.class, (c) ZeusTransformUtils.preCheckCast(new VideoTalkGuestViewBinder((s) ZeusTransformUtils.preCheckCast(this.adapterCallback, s.class, "com.byted.broadcast.lite"), 1), c.class, "com.byted.broadcast.lite"));
        }
    }

    public void onDestroy() {
        super.onDestroy();
        ((k.a) ZeusTransformUtils.preCheckCast(this.mPresenter, k.a.class, "com.byted.broadcast.lite")).detach();
    }
}
