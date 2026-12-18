package com.bytedance.android.live.liveinteract.videotalk.emoji;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.c_.b;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.LinkCommonBottomDialog;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkGuestService;
import com.bytedance.android.live.liveinteract.plantform.camera.ISwitchCallback;
import com.bytedance.android.live.liveinteract.plantform.camera.ISwitchCameraManager;
import com.bytedance.android.live.liveinteract.plantform.model.h;
import com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiPresenter;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.SendTalkRoomEmojiResponse;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomDynamicEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomEmojiListResponse;
import com.bytedance.android.live.liveinteract.voicechat.emoji.panel.ChatRoomPanelItem;
import com.bytedance.android.live.liveinteract.voicechat.emoji.panel.ChatRoomPanelItemAdapter;
import com.bytedance.android.live.liveinteract.voicechat.emoji.panel.PanelActionProvider;
import com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger;
import com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchViewModel;
import com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchWidget;
import com.bytedance.android.live.liveinteract.widget.widget.VideoFriendPairDialog;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.ao.c;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdk.chatroom.ui.RtlViewPagerShower;
import com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.by;
import com.bytedance.android.livesdk.widget.LiveAlertDialog;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.android.livesdkapi.base.Observer;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.StringUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: DynamicEmojiDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\u0018\u0000 z2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001zB'\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0002\u0010\fJ\b\u00108\u001a\u000209H\u0002J\b\u0010:\u001a\u000209H\u0016J\b\u0010;\u001a\u00020\nH\u0002J\b\u0010<\u001a\u000209H\u0016J\b\u0010=\u001a\u000209H\u0016J\b\u0010>\u001a\u000209H\u0016J\b\u0010?\u001a\u000209H\u0016J\b\u0010@\u001a\u00020\u000eH\u0016J\u0010\u0010A\u001a\n\u0012\u0004\u0012\u00020C\u0018\u00010BH\u0002J\u0018\u0010D\u001a\u0004\u0018\u0001002\u0006\u0010E\u001a\u00020\n2\u0006\u0010F\u001a\u00020\nJ\b\u0010G\u001a\u000209H\u0002J\b\u0010H\u001a\u000209H\u0002J\b\u0010I\u001a\u000209H\u0002J\b\u0010J\u001a\u000209H\u0002J\b\u0010K\u001a\u000209H\u0002J\b\u0010L\u001a\u000209H\u0002J\b\u0010M\u001a\u00020\nH\u0002J\u0012\u0010N\u001a\u0002092\b\u0010O\u001a\u0004\u0018\u00010PH\u0014J\u0010\u0010Q\u001a\u0002092\u0006\u0010R\u001a\u00020CH\u0016J\u0018\u0010S\u001a\u0002092\u0006\u0010T\u001a\u00020\n2\u0006\u0010U\u001a\u00020\u000eH\u0002J\u0010\u0010V\u001a\u0002092\u0006\u0010W\u001a\u00020XH\u0016J\u0010\u0010Y\u001a\u0002092\u0006\u0010Z\u001a\u00020[H\u0016J\u0010\u0010\\u001a\u0002092\u0006\u0010W\u001a\u00020XH\u0016J\u0010\u0010]\u001a\u0002092\u0006\u0010Z\u001a\u00020^H\u0016J\u0018\u0010_\u001a\u0002092\u0006\u0010`\u001a\u0002022\u0006\u0010W\u001a\u00020XH\u0016J\u0010\u0010a\u001a\u0002092\u0006\u0010`\u001a\u000202H\u0016J\u0018\u0010b\u001a\u0002092\u0006\u0010`\u001a\u0002022\u0006\u0010W\u001a\u00020XH\u0016J\u0010\u0010c\u001a\u0002092\u0006\u0010`\u001a\u000202H\u0016J\u000e\u0010d\u001a\u00020\u00002\u0006\u0010e\u001a\u00020\u000eJ\b\u0010E\u001a\u000209H\u0016J\b\u0010f\u001a\u000209H\u0016J\u0010\u0010g\u001a\u0002092\u0006\u0010h\u001a\u00020\nH\u0002J\b\u0010i\u001a\u000209H\u0016J\u0010\u0010j\u001a\u0002092\u0006\u0010k\u001a\u00020\u000eH\u0002J\u0010\u0010l\u001a\u0002092\u0006\u0010U\u001a\u00020\u000eH\u0002J\b\u0010m\u001a\u000209H\u0016J\b\u0010n\u001a\u000209H\u0016J\u0010\u0010n\u001a\u0002092\u0006\u0010o\u001a\u00020\nH\u0016J\u0010\u0010p\u001a\u00020\n2\u0006\u0010W\u001a\u00020XH\u0002J\b\u0010q\u001a\u000209H\u0016J\u0016\u0010r\u001a\u0002092\f\u0010s\u001a\b\u0012\u0004\u0012\u00020C0BH\u0002J\u0010\u0010t\u001a\u0002092\u0006\u0010u\u001a\u00020[H\u0002J\u0010\u0010v\u001a\u0002092\u0006\u0010w\u001a\u00020\u000eH\u0002J\b\u0010x\u001a\u000209H\u0002J\u0016\u0010y\u001a\u00020\u00002\u0006\u0010E\u001a\u00020\n2\u0006\u0010F\u001a\u00020\nR\u000e\u0010\r\u001a\u00020\u000eX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082D¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010!\u001a\u00020\"X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010.\u001a\b\u0012\u0004\u0012\u0002000/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u00105\u001a\n 6*\u0004\u0018\u00010202X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006{"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/emoji/DynamicEmojiDialog;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/dialog/LinkCommonBottomDialog;", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/DynamicEmojiPresenter$IView;", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/DynamicEmojiClickListener;", "Lcom/bytedance/android/live/liveinteract/voicechat/emoji/panel/PanelActionProvider;", "context", "Landroid/content/Context;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "showExtraButton", "", "showPreOnlineApplyBtn", "(Landroid/content/Context;Lcom/bytedance/ies/sdk/widgets/DataCenter;ZZ)V", "DYNAMIC_EMOJI_PAGE_COLUMN", "", "DYNAMIC_EMOJI_PAGE_ROW", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "mAdapter", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/DynamicEmojiAdapter;", "getMAdapter", "()Lcom/bytedance/android/live/liveinteract/videotalk/emoji/DynamicEmojiAdapter;", "setMAdapter", "(Lcom/bytedance/android/live/liveinteract/videotalk/emoji/DynamicEmojiAdapter;)V", "mCurPosition", "mIsAnchor", "mIsSilenced", "mLinkStateObserver", "Lcom/bytedance/android/livesdkapi/base/Observer;", "mPageColumnCount", "mPageItemCount", "mPageNum", "mPageRowCount", "mPresenter", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/DynamicEmojiPresenter;", "getMPresenter", "()Lcom/bytedance/android/live/liveinteract/videotalk/emoji/DynamicEmojiPresenter;", "setMPresenter", "(Lcom/bytedance/android/live/liveinteract/videotalk/emoji/DynamicEmojiPresenter;)V", "mProgressDialog", "Lcom/bytedance/android/livesdk/widget/LiveDialog;", "mRoomId", "", "mTotalPages", "panelItemAdapter", "Lcom/bytedance/android/live/liveinteract/voicechat/emoji/panel/ChatRoomPanelItemAdapter;", "panelItems", "", "Lcom/bytedance/android/live/liveinteract/voicechat/emoji/panel/ChatRoomPanelItem;", "requestPage", "", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "sendEmojiLimitDesc", "kotlin.jvm.PlatformType", "sendEmojiLimitTime", "attachSnapHelper", "", "cameraOperation", "canShowZhuEntrance", "disconnect", "dismiss", "dismissDialog", "fastMatch", "getLayoutId", "getLocalDynamicEmojiList", "", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/model/TalkRoomDynamicEmoji;", "getZhufenGameItem", "show", "isAnchor", "hideProgressDialog", "initEmojiData", "initExtraOperationButton", "initHorizontalList", "initPageParams", "initView", "isKtvOn", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onEmojiClick", "emoji", "onFinishKtv", "containFeedback", "disconnectSource", "onGetDynamicEmojiListFailure", "throwable", "", "onGetDynamicEmojiListSuccess", "response", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/model/TalkRoomEmojiListResponse;", "onSendDynamicEmojiFailure", "onSendDynamicEmojiSuccess", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/model/SendTalkRoomEmojiResponse;", "onSilenceFailed", "toUserId", "onSilenceSuccess", "onUnSilenceFailed", "onUnSilenceSuccess", "setDisconnectVisible", "visibility", "showBeautyDialog", "showEmptyListTips", "isEmpty", "showPairDialog", "showProgressDialog", "text", "showVideoTalkDisconnectDialog", "silence", "switchCamera", "openCamera", "tryShowServerToast", "unSilence", "updateEmojiData", "emojiList", "updateLocalCache", "emojiListResponse", "updatePage", "curPosition", "updatePreOnlineApplyBtn", "updateZhufenGame", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DynamicEmojiDialog extends a implements DynamicEmojiClickListener, DynamicEmojiPresenter.IView, PanelActionProvider {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static long sendEmojiLastTime;
    private final int DYNAMIC_EMOJI_PAGE_COLUMN;
    private final int DYNAMIC_EMOJI_PAGE_ROW;
    private final com.bytedance.ies.sdk.widgets.a dataCenter;
    public DynamicEmojiAdapter mAdapter;
    private int mCurPosition;
    private boolean mIsAnchor;
    private boolean mIsSilenced;
    private final Observer<Integer> mLinkStateObserver;
    private int mPageColumnCount;
    private int mPageItemCount;
    private int mPageNum;
    private int mPageRowCount;
    public DynamicEmojiPresenter mPresenter;
    private j mProgressDialog;
    private long mRoomId;
    private int mTotalPages;
    private ChatRoomPanelItemAdapter panelItemAdapter;
    private List<ChatRoomPanelItem> panelItems;
    private String requestPage;
    private Room room;
    private String sendEmojiLimitDesc;
    private long sendEmojiLimitTime;
    private final boolean showExtraButton;
    private final boolean showPreOnlineApplyBtn;

    private final boolean canShowZhuEntrance() {
        return false;
    }

    private final boolean isKtvOn() {
        return false;
    }

    private final void updatePreOnlineApplyBtn() {
    }

    public final ChatRoomPanelItem getZhufenGameItem(boolean z, boolean z2) {
        return null;
    }

    public void follow() {
        PanelActionProvider.a.e(this);
    }

    public final com.bytedance.ies.sdk.widgets.a getDataCenter() {
        return this.dataCenter;
    }

    public void sendGift() {
        PanelActionProvider.a.b(this);
    }

    public void setKtvHost() {
        PanelActionProvider.a.c(this);
    }

    public void showProfile() {
        PanelActionProvider.a.a(this);
    }

    public void unFollow() {
        PanelActionProvider.a.f(this);
    }

    public void unsetKtvHost() {
        PanelActionProvider.a.d(this);
    }

    public /* synthetic */ DynamicEmojiDialog(Context context, com.bytedance.ies.sdk.widgets.a aVar, boolean z, boolean z2, int i, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), aVar, z, (i & 8) != 0 ? false : z2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DynamicEmojiDialog(android.content.Context r3, com.bytedance.ies.sdk.widgets.a r4, boolean r5, boolean r6) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "dataCenter"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r3)
            r2.dataCenter = r4
            r2.showExtraButton = r5
            r2.showPreOnlineApplyBtn = r6
            r3 = 2
            r2.DYNAMIC_EMOJI_PAGE_ROW = r3
            r3 = 6
            r2.DYNAMIC_EMOJI_PAGE_COLUMN = r3
            r3 = 1000(0x3e8, double:4.94E-321)
            r2.sendEmojiLimitTime = r3
            int r3 = com.byted.broadcast.lite.R.string.ttlive_talk_room_emoji_send_limit_tip
            java.lang.String r4 = "string"
            java.lang.String r5 = "ttlive_talk_room_emoji_send_limit_tip"
            int r3 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r3, r4, r5)
            java.lang.String r3 = com.bytedance.android.live.core.utils.an.a(r3)
            r2.sendEmojiLimitDesc = r3
            java.lang.String r3 = ""
            r2.requestPage = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.Class<java.util.List> r4 = java.util.List.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            java.util.List r3 = (java.util.List) r3
            r2.panelItems = r3
            com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiDialog$mLinkStateObserver$1 r3 = new com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiDialog$mLinkStateObserver$1
            r3.<init>()
            java.lang.Class<com.bytedance.android.livesdkapi.base.Observer> r4 = com.bytedance.android.livesdkapi.base.Observer.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            com.bytedance.android.livesdkapi.base.Observer r3 = (com.bytedance.android.livesdkapi.base.Observer) r3
            r2.mLinkStateObserver = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiDialog.<init>(android.content.Context, com.bytedance.ies.sdk.widgets.a, boolean, boolean):void");
    }

    /* compiled from: DynamicEmojiDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J.\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0010R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/emoji/DynamicEmojiDialog$Companion;", "", "()V", "sendEmojiLastTime", "", "getSendEmojiLastTime", "()J", "setSendEmojiLastTime", "(J)V", "newInstance", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/DynamicEmojiDialog;", "context", "Landroid/content/Context;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "showExtraButton", "", "requestPage", "", "showPreOnlineApplyBtn", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final DynamicEmojiDialog newInstance(Context context, com.bytedance.ies.sdk.widgets.a aVar, boolean z, String str) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            l.d(context2, "context");
            l.d(aVar, "dataCenter");
            l.d(str, "requestPage");
            return ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).newInstance(context2, aVar, z, str, false);
        }

        public final DynamicEmojiDialog newInstance(Context context, com.bytedance.ies.sdk.widgets.a aVar, boolean z, String str, boolean z2) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            l.d(context2, "context");
            l.d(aVar, "dataCenter");
            l.d(str, "requestPage");
            DynamicEmojiDialog dynamicEmojiDialog = new DynamicEmojiDialog(context2, aVar, z, z2);
            dynamicEmojiDialog.requestPage = str;
            return dynamicEmojiDialog;
        }

        public final long getSendEmojiLastTime() {
            return DynamicEmojiDialog.sendEmojiLastTime;
        }

        public final void setSendEmojiLastTime(long j) {
            DynamicEmojiDialog.sendEmojiLastTime = j;
        }
    }

    public final DynamicEmojiAdapter getMAdapter() {
        DynamicEmojiAdapter dynamicEmojiAdapter = this.mAdapter;
        if (dynamicEmojiAdapter == null) {
            l.c("mAdapter");
        }
        return dynamicEmojiAdapter;
    }

    public final void setMAdapter(DynamicEmojiAdapter dynamicEmojiAdapter) {
        l.d(dynamicEmojiAdapter, "<set-?>");
        this.mAdapter = dynamicEmojiAdapter;
    }

    public final DynamicEmojiPresenter getMPresenter() {
        DynamicEmojiPresenter dynamicEmojiPresenter = this.mPresenter;
        if (dynamicEmojiPresenter == null) {
            l.c("mPresenter");
        }
        return dynamicEmojiPresenter;
    }

    public final void setMPresenter(DynamicEmojiPresenter dynamicEmojiPresenter) {
        l.d(dynamicEmojiPresenter, "<set-?>");
        this.mPresenter = dynamicEmojiPresenter;
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_dynamic_emoji, "layout", "ttlive_dialog_dynamic_emoji");
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        IService a = e.a(m.class);
        l.b(a, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(a, m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        this.mRoomId = currentRoom != null ? currentRoom.getId() : 0L;
        Object b = this.dataCenter.b("data_is_anchor", false);
        l.b(b, "dataCenter.get(WidgetCon…nt.DATA_IS_ANCHOR, false)");
        this.mIsAnchor = ((Boolean) ZeusTransformUtils.preCheckCast(b, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        Object b2 = this.dataCenter.b("data_self_is_silenced", false);
        l.b(b2, "dataCenter.get(WidgetCon…_SELF_IS_SILENCED, false)");
        this.mIsSilenced = ((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        this.room = aVar != null ? (Room) ZeusTransformUtils.preCheckCast(aVar.e("data_room"), Room.class, "com.byted.broadcast.lite") : null;
        DynamicEmojiPresenter dynamicEmojiPresenter = new DynamicEmojiPresenter(this.mIsAnchor, this.dataCenter);
        this.mPresenter = dynamicEmojiPresenter;
        if (dynamicEmojiPresenter == null) {
            l.c("mPresenter");
        }
        dynamicEmojiPresenter.attachView((com.bytedance.ies.a.a) ZeusTransformUtils.preCheckCast(this, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"));
        initPageParams();
        updateZhufenGame(canShowZhuEntrance(), this.mIsAnchor);
        initView();
        initEmojiData();
        initExtraOperationButton();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void show() {
        super.show();
        TalkRoomLogUtils.a(this.mIsAnchor, this.requestPage, isKtvOn(), true);
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().b(this.mLinkStateObserver);
        if (this.showPreOnlineApplyBtn) {
            ((TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.title, "id", IHostAction.BUNDLE_TITLE)), TextView.class, "com.byted.broadcast.lite")).setText(ZeusTransformUtils.mapRes(R.string.ttlive_talk_room_emoji_dialog_title, "string", "ttlive_talk_room_emoji_dialog_title"));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final DynamicEmojiDialog updateZhufenGame(boolean show, boolean isAnchor) {
        if (show) {
            ChatRoomPanelItem zhufenGameItem = getZhufenGameItem(canShowZhuEntrance(), this.mIsAnchor);
            if (zhufenGameItem != null) {
                this.panelItems.add(0, zhufenGameItem);
            }
            if (!this.showExtraButton) {
                initHorizontalList();
            }
            View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.guide_line, "id", "guide_line"));
            l.b(findViewById, "guide_line");
            findViewById.setVisibility(0);
        }
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.title, "id", IHostAction.BUNDLE_TITLE)), TextView.class, "com.byted.broadcast.lite");
        if (textView != null) {
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_talk_room_emoji_dialog_interact_title, "string", "ttlive_talk_room_emoji_dialog_interact_title")), CharSequence.class, "com.byted.broadcast.lite"));
        }
        if (this.panelItems.size() == 0) {
            RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.talk_room_action_list, "id", "talk_room_action_list")), RecyclerView.class, "com.byted.broadcast.lite");
            l.b(recyclerView, "talk_room_action_list");
            recyclerView.setVisibility(8);
            View findViewById2 = findViewById(ZeusTransformUtils.mapRes(R.id.guide_line, "id", "guide_line"));
            l.b(findViewById2, "guide_line");
            findViewById2.setVisibility(8);
        }
        return this;
    }

    public void dismiss() {
        DynamicEmojiPresenter dynamicEmojiPresenter = this.mPresenter;
        if (dynamicEmojiPresenter == null) {
            l.c("mPresenter");
        }
        dynamicEmojiPresenter.detachView();
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a(this.mLinkStateObserver);
        com.bytedance.android.live.core.b_.a.d("ttlive_link", "self panel dismissed");
        super.dismiss();
    }

    private final void initPageParams() {
        int i = this.DYNAMIC_EMOJI_PAGE_ROW;
        this.mPageRowCount = i;
        int i2 = this.DYNAMIC_EMOJI_PAGE_COLUMN;
        this.mPageColumnCount = i2;
        this.mPageItemCount = i * i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initView() {
        DouyinLoadingLayout douyinLoadingLayout = (DouyinLoadingLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.list_loading_webp_view, "id", "list_loading_webp_view")), DouyinLoadingLayout.class, "com.byted.broadcast.lite");
        l.b(douyinLoadingLayout, "list_loading_webp_view");
        douyinLoadingLayout.setVisibility(0);
        IService a = e.a(IInteractService.class);
        l.b(a, "ServiceManager.getServic…eractService::class.java)");
        DynamicEmojiAdapter dynamicEmojiAdapter = new DynamicEmojiAdapter(this.DYNAMIC_EMOJI_PAGE_ROW, this.DYNAMIC_EMOJI_PAGE_COLUMN, this.mIsAnchor, this.requestPage, ((IInteractService) ZeusTransformUtils.preCheckCast(a, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene());
        this.mAdapter = dynamicEmojiAdapter;
        if (dynamicEmojiAdapter == null) {
            l.c("mAdapter");
        }
        dynamicEmojiAdapter.setOnEmojiClickListener((DynamicEmojiClickListener) ZeusTransformUtils.preCheckCast(this, DynamicEmojiClickListener.class, "com.byted.broadcast.lite"));
        SSGridLayoutManager sSGridLayoutManager = new SSGridLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.mPageRowCount, 0, false);
        RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.talk_room_emoji_list, "id", "talk_room_emoji_list")), RecyclerView.class, "com.byted.broadcast.lite");
        l.b(recyclerView, "talk_room_emoji_list");
        DynamicEmojiAdapter dynamicEmojiAdapter2 = this.mAdapter;
        if (dynamicEmojiAdapter2 == null) {
            l.c("mAdapter");
        }
        recyclerView.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(dynamicEmojiAdapter2, RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
        RecyclerView recyclerView2 = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.talk_room_emoji_list, "id", "talk_room_emoji_list")), RecyclerView.class, "com.byted.broadcast.lite");
        l.b(recyclerView2, "talk_room_emoji_list");
        recyclerView2.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(sSGridLayoutManager, RecyclerView.LayoutManager.class, "com.byted.broadcast.lite"));
        ((RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.talk_room_emoji_list, "id", "talk_room_emoji_list")), RecyclerView.class, "com.byted.broadcast.lite")).setHasFixedSize(true);
        ((RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.talk_room_emoji_list, "id", "talk_room_emoji_list")), RecyclerView.class, "com.byted.broadcast.lite")).setItemViewCacheSize(this.mPageItemCount * 2);
        attachSnapHelper();
        ((RtlViewPagerShower) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.pager_bottom_shower, "id", "pager_bottom_shower")), RtlViewPagerShower.class, "com.byted.broadcast.lite")).setMargin(an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_pager_shower_margin, "dimen", "ttlive_pager_shower_margin")));
        ((RtlViewPagerShower) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.pager_bottom_shower, "id", "pager_bottom_shower")), RtlViewPagerShower.class, "com.byted.broadcast.lite")).a(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_dynamic_emoji_panel_dot_normal, "drawable", "ttlive_dynamic_emoji_panel_dot_normal")), an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_dynamic_emoji_panel_dot_selected, "drawable", "ttlive_dynamic_emoji_panel_dot_selected")));
        updatePreOnlineApplyBtn();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final DynamicEmojiDialog setDisconnectVisible(int visibility) {
        if (visibility == 0) {
            View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.divider, "id", "divider"));
            l.b(findViewById, "divider");
            findViewById.setVisibility(8);
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_disconnect, "id", "tv_disconnect")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView, "tv_disconnect");
            textView.setVisibility(0);
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.title, "id", IHostAction.BUNDLE_TITLE)), TextView.class, "com.byted.broadcast.lite");
            l.b(textView2, IHostAction.BUNDLE_TITLE);
            ViewGroup.LayoutParams layoutParams = textView2.getLayoutParams();
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(layoutParams, FrameLayout.LayoutParams.class) ? layoutParams : null, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
            if (layoutParams2 != null) {
                layoutParams2.gravity = 8388627;
                TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.title, "id", IHostAction.BUNDLE_TITLE)), TextView.class, "com.byted.broadcast.lite");
                l.b(textView3, IHostAction.BUNDLE_TITLE);
                textView3.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            }
        } else {
            View findViewById2 = findViewById(ZeusTransformUtils.mapRes(R.id.divider, "id", "divider"));
            l.b(findViewById2, "divider");
            findViewById2.setVisibility(8);
            TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_disconnect, "id", "tv_disconnect")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView4, "tv_disconnect");
            textView4.setVisibility(8);
            TextView textView5 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.title, "id", IHostAction.BUNDLE_TITLE)), TextView.class, "com.byted.broadcast.lite");
            l.b(textView5, IHostAction.BUNDLE_TITLE);
            ViewGroup.LayoutParams layoutParams3 = textView5.getLayoutParams();
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(layoutParams3, FrameLayout.LayoutParams.class) ? layoutParams3 : null, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
            if (layoutParams4 != null) {
                layoutParams4.gravity = 17;
                TextView textView6 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.title, "id", IHostAction.BUNDLE_TITLE)), TextView.class, "com.byted.broadcast.lite");
                l.b(textView6, IHostAction.BUNDLE_TITLE);
                textView6.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams4, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            }
        }
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x0277, code lost:
    
        if (((com.bytedance.android.live.liveinteract.api.IInteractService) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, com.bytedance.android.live.liveinteract.api.IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene() != 10) goto L102;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initExtraOperationButton() {
        /*
            Method dump skipped, instructions count: 799
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiDialog.initExtraOperationButton():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initHorizontalList() {
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(this.panelItems, Collection.class, "com.byted.broadcast.lite");
        if (collection == null || collection.isEmpty()) {
            RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.talk_room_action_list, "id", "talk_room_action_list")), RecyclerView.class, "com.byted.broadcast.lite");
            l.b(recyclerView, "talk_room_action_list");
            recyclerView.setVisibility(8);
        } else {
            this.panelItemAdapter = new ChatRoomPanelItemAdapter(this.panelItems);
            RecyclerView recyclerView2 = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.talk_room_action_list, "id", "talk_room_action_list")), RecyclerView.class, "com.byted.broadcast.lite");
            l.b(recyclerView2, "talk_room_action_list");
            recyclerView2.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new LinearLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 0, false), RecyclerView.LayoutManager.class, "com.byted.broadcast.lite"));
            RecyclerView recyclerView3 = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.talk_room_action_list, "id", "talk_room_action_list")), RecyclerView.class, "com.byted.broadcast.lite");
            l.b(recyclerView3, "talk_room_action_list");
            recyclerView3.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(this.panelItemAdapter, RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
            ((RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.talk_room_action_list, "id", "talk_room_action_list")), RecyclerView.class, "com.byted.broadcast.lite")).setHasFixedSize(true);
            RecyclerView recyclerView4 = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.talk_room_action_list, "id", "talk_room_action_list")), RecyclerView.class, "com.byted.broadcast.lite");
            l.b(recyclerView4, "talk_room_action_list");
            recyclerView4.setVisibility(0);
        }
        ((TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_disconnect, "id", "tv_disconnect")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiDialog$initHorizontalList$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DynamicEmojiDialog.this.disconnect();
            }
        }, View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.panel.PanelActionProvider
    public void fastMatch() {
        final ChatMatchViewModel chatMatchViewModel = (ChatMatchViewModel) ZeusTransformUtils.preCheckCast(com.bytedance.live.datacontext.DataContexts.a(ChatMatchWidget.a, ChatMatchViewModel.class), ChatMatchViewModel.class, "com.byted.broadcast.lite");
        if (chatMatchViewModel != null) {
            Room room = this.room;
            if (room != null) {
                ChatMatchLogger.a(new ChatMatchLogger(room), false, 1, null);
            }
            if (l.a((Boolean) ZeusTransformUtils.preCheckCast(chatMatchViewModel.b().getValue(), Boolean.class, "com.byted.broadcast.lite"), true)) {
                ChatMatchViewModel.a(chatMatchViewModel, false, 1, (Object) null);
                dismiss();
                return;
            }
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context, "context");
            glide.a aVar = new glide.a(context);
            aVar.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_match_confirm_dialog, "string", "ttlive_interact_match_confirm_dialog")));
            aVar.b(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel")));
            aVar.a((DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiDialog$fastMatch$1$2$1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
                    if (dialogInterface2 != null) {
                        dialogInterface2.dismiss();
                    }
                }
            }, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite"));
            aVar.c(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_match_go, "string", "ttlive_interact_match_go")));
            aVar.b((DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiDialog$fastMatch$$inlined$apply$lambda$1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    Room room2;
                    DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
                    room2 = this.room;
                    if (room2 != null) {
                        ChatMatchViewModel.a(ChatMatchViewModel.this, room2, false, 0, 6, null);
                    }
                    ChatMatchViewModel.a(ChatMatchViewModel.this, false, 1, (Object) null);
                    if (dialogInterface2 != null) {
                        dialogInterface2.dismiss();
                    }
                    this.dismiss();
                }
            }, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite"));
            aVar.f();
        }
    }

    public void cameraOperation() {
        dismiss();
    }

    public void switchCamera() {
        dismiss();
    }

    private final void initEmojiData() {
        DynamicEmojiPresenter dynamicEmojiPresenter = this.mPresenter;
        if (dynamicEmojiPresenter == null) {
            l.c("mPresenter");
        }
        dynamicEmojiPresenter.getDynamicEmojiList(this.mRoomId);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void updateEmojiData(List<? extends TalkRoomDynamicEmoji> emojiList) {
        List<? extends TalkRoomDynamicEmoji> list = (List) ZeusTransformUtils.wrapperContextForParams(emojiList, List.class, "com.byted.broadcast.lite");
        DynamicEmojiAdapter dynamicEmojiAdapter = this.mAdapter;
        if (dynamicEmojiAdapter == null) {
            l.c("mAdapter");
        }
        dynamicEmojiAdapter.setEmojiListWithDiffUpdate(list);
        this.mTotalPages = (list.size() / this.mPageItemCount) + (list.size() % this.mPageItemCount > 0 ? 1 : 0);
        ((RtlViewPagerShower) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.pager_bottom_shower, "id", "pager_bottom_shower")), RtlViewPagerShower.class, "com.byted.broadcast.lite")).a(this.mTotalPages, this.mPageNum);
        RtlViewPagerShower rtlViewPagerShower = (RtlViewPagerShower) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.pager_bottom_shower, "id", "pager_bottom_shower")), RtlViewPagerShower.class, "com.byted.broadcast.lite");
        l.b(rtlViewPagerShower, "pager_bottom_shower");
        rtlViewPagerShower.setVisibility(this.mTotalPages == 1 ? 4 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiDialog$attachSnapHelper$snapHelper$1] */
    private final void attachSnapHelper() {
        var r0 = new com.bytedance.android.livesdk.widget.CommonBottomDialog.a() { // from class: com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiDialog$attachSnapHelper$snapHelper$1
            public int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int velocityX, int velocityY) {
                int i;
                int i2;
                DynamicEmojiDialog.this.mCurPosition = super.findTargetSnapPosition(layoutManager, velocityX, velocityY);
                DynamicEmojiDialog dynamicEmojiDialog = DynamicEmojiDialog.this;
                i = dynamicEmojiDialog.mCurPosition;
                dynamicEmojiDialog.updatePage(i);
                i2 = DynamicEmojiDialog.this.mCurPosition;
                return i2;
            }

            public View findSnapView(RecyclerView.LayoutManager layoutManager) {
                int i;
                View findSnapView = super.findSnapView(layoutManager);
                if (findSnapView == null) {
                    return null;
                }
                DynamicEmojiDialog.this.mCurPosition = layoutManager != null ? layoutManager.getPosition(findSnapView) : 0;
                DynamicEmojiDialog dynamicEmojiDialog = DynamicEmojiDialog.this;
                i = dynamicEmojiDialog.mCurPosition;
                dynamicEmojiDialog.updatePage(i);
                return findSnapView;
            }
        };
        r0.setRow(this.mPageRowCount).setColumn(this.mPageColumnCount);
        r0.attachToRecyclerView((RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.talk_room_emoji_list, "id", "talk_room_emoji_list")), RecyclerView.class, "com.byted.broadcast.lite"));
        ((RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.talk_room_emoji_list, "id", "talk_room_emoji_list")), RecyclerView.class, "com.byted.broadcast.lite")).addOnScrollListener((RecyclerView.OnScrollListener) ZeusTransformUtils.preCheckCast(new RecyclerView.OnScrollListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiDialog$attachSnapHelper$1
            public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
                int i;
                l.d(recyclerView, "recyclerView");
                if (newState == 0) {
                    return;
                }
                DynamicEmojiDialog dynamicEmojiDialog = DynamicEmojiDialog.this;
                i = dynamicEmojiDialog.mCurPosition;
                dynamicEmojiDialog.updatePage(i);
                super.onScrollStateChanged(recyclerView, newState);
            }
        }, RecyclerView.OnScrollListener.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void updatePage(int curPosition) {
        int i = curPosition / this.mPageItemCount;
        if (i < 0 || i >= this.mTotalPages) {
            return;
        }
        this.mPageNum = i;
        ((RtlViewPagerShower) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.pager_bottom_shower, "id", "pager_bottom_shower")), RtlViewPagerShower.class, "com.byted.broadcast.lite")).a(this.mPageNum);
    }

    private final List<TalkRoomDynamicEmoji> getLocalDynamicEmojiList() {
        String str = (String) ZeusTransformUtils.preCheckCast(new c("dynamic_emoji_list", "").getValue(), String.class, "com.byted.broadcast.lite");
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        return ((TalkRoomEmojiListResponse) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(str, TalkRoomEmojiListResponse.class), TalkRoomEmojiListResponse.class, "com.byted.broadcast.lite")).emojiList;
    }

    private final void updateLocalCache(TalkRoomEmojiListResponse emojiListResponse) {
        new c("dynamic_emoji_list", "").setValue(GsonHelper.get().toJson(emojiListResponse));
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.panel.PanelActionProvider
    public void silence() {
        IService a = e.a(IInteractService.class);
        l.b(a, "ServiceManager.getServic…eractService::class.java)");
        if (com.bytedance.android.live.liveinteract.api.l.b(((IInteractService) ZeusTransformUtils.preCheckCast(a, IInteractService.class, "com.byted.broadcast.lite")).getLinkMode(), 32)) {
            TalkRoomLogUtils.a(this.requestPage, (Integer) null, (List) null, 6, (Object) null);
            showProgressDialog(ZeusTransformUtils.mapRes(R.string.ttlive_live_radio_interact_silence, "string", "ttlive_live_radio_interact_silence"));
            DynamicEmojiPresenter dynamicEmojiPresenter = this.mPresenter;
            if (dynamicEmojiPresenter == null) {
                l.c("mPresenter");
            }
            long j = this.mRoomId;
            String b = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
            l.b(b, "ServiceManager.getServic…ava).user().currentUserId");
            dynamicEmojiPresenter.silence(j, b);
            return;
        }
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_anchor_no_guest_link, "string", "ttlive_live_interact_anchor_no_guest_link"));
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.panel.PanelActionProvider
    public void unSilence() {
        TalkRoomLogUtils.a(this.requestPage, (Boolean) false, (List) null, 4, (Object) null);
        showProgressDialog(ZeusTransformUtils.mapRes(R.string.ttlive_live_radio_interact_unsilence, "string", "ttlive_live_radio_interact_unsilence"));
        DynamicEmojiPresenter dynamicEmojiPresenter = this.mPresenter;
        if (dynamicEmojiPresenter == null) {
            l.c("mPresenter");
        }
        long j = this.mRoomId;
        String b = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
        l.b(b, "ServiceManager.getServic…ava).user().currentUserId");
        dynamicEmojiPresenter.unSilence(j, b);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x008d  */
    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.panel.PanelActionProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void disconnect() {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiDialog.disconnect():void");
    }

    private final void onFinishKtv(boolean containFeedback, int disconnectSource) {
        IService a = e.a(IInteractService.class);
        l.b(a, "ServiceManager.getServic…eractService::class.java)");
        com.bytedance.android.live.liveinteract.api.l.b(((IInteractService) ZeusTransformUtils.preCheckCast(a, IInteractService.class, "com.byted.broadcast.lite")).getLinkMode(), 8);
    }

    private final void showVideoTalkDisconnectDialog(final int disconnectSource) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "context");
        glide.a d = new glide.a(context).d(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_radio_interact_audience_disconnect_confirm, "string", "ttlive_live_radio_interact_audience_disconnect_confirm")));
        String a = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_confirm_kick_out, "string", "ttlive_live_interact_confirm_kick_out"));
        l.b(a, "ResUtil.getString(R.stri…nteract_confirm_kick_out)");
        glide.a b = d.b(a, (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiDialog$showVideoTalkDisconnectDialog$1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
                IVideoTalkGuestService a2 = IVideoTalkGuestService.b.a();
                if (a2 != null) {
                    a2.disconnect(disconnectSource, true);
                }
            }
        }, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite"));
        String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel"));
        l.b(a2, "ResUtil.getString(R.string.ttlive_cancel)");
        b.a(a2, (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiDialog$showVideoTalkDisconnectDialog$2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
            }
        }, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).f();
    }

    private final void showProgressDialog(int text) {
        if (this.mProgressDialog == null) {
            this.mProgressDialog = new j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 2).c(text).a(false).a();
        }
        j jVar = this.mProgressDialog;
        if (jVar == null || jVar.isShowing()) {
            return;
        }
        jVar.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideProgressDialog() {
        j jVar = this.mProgressDialog;
        if (jVar == null || !jVar.isShowing()) {
            return;
        }
        jVar.dismiss();
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiClickListener
    public void onEmojiClick(TalkRoomDynamicEmoji emoji) {
        l.d(emoji, "emoji");
        if (System.currentTimeMillis() - sendEmojiLastTime < this.sendEmojiLimitTime) {
            au.a(this.sendEmojiLimitDesc);
            return;
        }
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a a = com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a();
        l.b(a, "LinkPlayerState.inst()");
        if (a.e()) {
            return;
        }
        IService a2 = e.a(m.class);
        l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(a2, m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null) {
            DynamicEmojiPresenter dynamicEmojiPresenter = this.mPresenter;
            if (dynamicEmojiPresenter == null) {
                l.c("mPresenter");
            }
            l.b(currentRoom, "it");
            dynamicEmojiPresenter.sendDynamicEmoji(currentRoom.getId(), emoji.emojiId);
            sendEmojiLastTime = System.currentTimeMillis();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showEmptyListTips(boolean isEmpty) {
        if (isEmpty) {
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.empty_list_tips, "id", "empty_list_tips")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView, "empty_list_tips");
            textView.setVisibility(0);
            RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.talk_room_emoji_list, "id", "talk_room_emoji_list")), RecyclerView.class, "com.byted.broadcast.lite");
            l.b(recyclerView, "talk_room_emoji_list");
            recyclerView.setVisibility(8);
            RtlViewPagerShower rtlViewPagerShower = (RtlViewPagerShower) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.pager_bottom_shower, "id", "pager_bottom_shower")), RtlViewPagerShower.class, "com.byted.broadcast.lite");
            l.b(rtlViewPagerShower, "pager_bottom_shower");
            rtlViewPagerShower.setVisibility(8);
            return;
        }
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.empty_list_tips, "id", "empty_list_tips")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView2, "empty_list_tips");
        textView2.setVisibility(8);
        RecyclerView recyclerView2 = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.talk_room_emoji_list, "id", "talk_room_emoji_list")), RecyclerView.class, "com.byted.broadcast.lite");
        l.b(recyclerView2, "talk_room_emoji_list");
        recyclerView2.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiPresenter.IView
    public void onGetDynamicEmojiListSuccess(TalkRoomEmojiListResponse response) {
        l.d(response, "response");
        DouyinLoadingLayout douyinLoadingLayout = (DouyinLoadingLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.list_loading_webp_view, "id", "list_loading_webp_view")), DouyinLoadingLayout.class, "com.byted.broadcast.lite");
        l.b(douyinLoadingLayout, "list_loading_webp_view");
        douyinLoadingLayout.setVisibility(8);
        if (!Lists.isEmpty(response.emojiList)) {
            showEmptyListTips(false);
            List<TalkRoomDynamicEmoji> list = response.emojiList;
            l.b(list, "response.emojiList");
            updateEmojiData(list);
            updateLocalCache(response);
        } else {
            showEmptyListTips(true);
        }
        this.sendEmojiLimitTime = response.sendLimitTime > ((long) 1000) ? response.sendLimitTime : 1000L;
        String str = response.sendLimitDesc;
        if (str != null) {
            this.sendEmojiLimitDesc = str;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiPresenter.IView
    public void onGetDynamicEmojiListFailure(Throwable throwable) {
        l.d(throwable, "throwable");
        DouyinLoadingLayout douyinLoadingLayout = (DouyinLoadingLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.list_loading_webp_view, "id", "list_loading_webp_view")), DouyinLoadingLayout.class, "com.byted.broadcast.lite");
        l.b(douyinLoadingLayout, "list_loading_webp_view");
        douyinLoadingLayout.setVisibility(8);
        List<TalkRoomDynamicEmoji> localDynamicEmojiList = getLocalDynamicEmojiList();
        if (localDynamicEmojiList != null) {
            updateEmojiData(localDynamicEmojiList);
        }
        DynamicEmojiAdapter dynamicEmojiAdapter = this.mAdapter;
        if (dynamicEmojiAdapter == null) {
            l.c("mAdapter");
        }
        if (dynamicEmojiAdapter.getItemCount() == 0) {
            showEmptyListTips(true);
        }
        LinkSlardarMonitor.d(throwable);
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiPresenter.IView
    public void onSendDynamicEmojiSuccess(SendTalkRoomEmojiResponse response) {
        l.d(response, "response");
        dismiss();
        IService a = e.a(IInteractService.class);
        l.b(a, "ServiceManager.getServic…eractService::class.java)");
        int currentScene = ((IInteractService) ZeusTransformUtils.preCheckCast(a, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene();
        boolean z = this.mIsAnchor;
        String str = this.requestPage;
        TalkRoomDynamicEmoji talkRoomDynamicEmoji = response.emojiMessage.c;
        l.b(talkRoomDynamicEmoji, "response.emojiMessage.dynamicEmoji");
        TalkRoomLogUtils.a(z, str, currentScene, talkRoomDynamicEmoji, (String) null, (Boolean) null, 48, (Object) null);
        by byVar = response.emojiMessage;
        l.b(byVar, "response.emojiMessage");
        long messageId = byVar.getMessageId();
        TalkRoomDynamicEmoji talkRoomDynamicEmoji2 = response.emojiMessage.c;
        l.b(talkRoomDynamicEmoji2, "response.emojiMessage.dynamicEmoji");
        LinkSlardarMonitor.a(messageId, talkRoomDynamicEmoji2);
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiPresenter.IView
    public void onSendDynamicEmojiFailure(Throwable throwable) {
        l.d(throwable, "throwable");
        if (!tryShowServerToast(throwable)) {
            o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), throwable);
            dismiss();
        }
        LinkSlardarMonitor.e(throwable);
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiPresenter.IView
    public void onSilenceSuccess(String toUserId) {
        l.d(toUserId, "toUserId");
        hideProgressDialog();
        dismiss();
        this.mIsSilenced = true;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiPresenter.IView
    public void onSilenceFailed(String toUserId, Throwable throwable) {
        l.d(toUserId, "toUserId");
        l.d(throwable, "throwable");
        tryShowServerToast(throwable);
        hideProgressDialog();
        dismiss();
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiPresenter.IView
    public void onUnSilenceSuccess(String toUserId) {
        l.d(toUserId, "toUserId");
        hideProgressDialog();
        dismiss();
        this.mIsSilenced = false;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiPresenter.IView
    public void onUnSilenceFailed(String toUserId, Throwable throwable) {
        l.d(toUserId, "toUserId");
        l.d(throwable, "throwable");
        tryShowServerToast(throwable);
        hideProgressDialog();
        dismiss();
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.panel.PanelActionProvider
    public void dismissDialog() {
        dismiss();
    }

    private final boolean tryShowServerToast(Throwable throwable) {
        if (!ZeusTransformUtils.instanceOf(throwable, b.class) || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(((b) ZeusTransformUtils.preCheckCast(throwable, b.class, "com.byted.broadcast.lite")).c(), CharSequence.class, "com.byted.broadcast.lite"))) {
            return false;
        }
        au.a(((b) ZeusTransformUtils.preCheckCast(throwable, b.class, "com.byted.broadcast.lite")).c());
        return true;
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.panel.PanelActionProvider
    public void switchCamera(boolean openCamera) {
        PanelActionProvider.a.a(this, openCamera);
        showProgressDialog(ZeusTransformUtils.mapRes(R.string.load_status_loading, "string", "load_status_loading"));
        ISwitchCameraManager a = ISwitchCameraManager.a.a();
        if (a != null) {
            a.a(openCamera, false, false, false, (ISwitchCallback) ZeusTransformUtils.preCheckCast(new ISwitchCallback() { // from class: com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiDialog$switchCamera$1
                @Override // com.bytedance.android.live.liveinteract.plantform.camera.ISwitchCallback
                public void onSuccess() {
                    DynamicEmojiDialog.this.hideProgressDialog();
                    DynamicEmojiDialog.this.dismissDialog();
                }

                @Override // com.bytedance.android.live.liveinteract.plantform.camera.ISwitchCallback
                public void onError(Exception error) {
                    l.d(error, "error");
                    DynamicEmojiDialog.this.hideProgressDialog();
                }
            }, ISwitchCallback.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.panel.PanelActionProvider
    public void showPairDialog() {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "context");
        new VideoFriendPairDialog(context, this.dataCenter, this.showExtraButton, this.requestPage, 1, (VideoFriendPairDialog.a) ZeusTransformUtils.preCheckCast(new VideoFriendPairDialog.a() { // from class: com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiDialog$showPairDialog$videoFriendPairDialog$1
            @Override // com.bytedance.android.live.liveinteract.widget.widget.VideoFriendPairDialog.a
            public void onOpenPairSuccess(h hVar) {
                l.d(hVar, "pairUser");
                DynamicEmojiDialog.this.dismiss();
            }
        }, VideoFriendPairDialog.a.class, "com.byted.broadcast.lite")).show();
    }

    public void showBeautyDialog() {
        if (this.mIsAnchor) {
            IVideoTalkAnchorService a = IVideoTalkAnchorService.a.a();
            if (a != null) {
                a.showBeautyDialog();
                return;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(this.dataCenter.br, Fragment.class)) {
            LifecycleOwner lifecycleOwner = this.dataCenter.br;
            if (!ZeusTransformUtils.instanceOf(lifecycleOwner, Fragment.class)) {
                lifecycleOwner = null;
            }
            Fragment fragment = (Fragment) ZeusTransformUtils.preCheckCast(lifecycleOwner, Fragment.class, "com.byted.broadcast.lite");
            Context context = fragment != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(fragment.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null;
            r2 = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(context, FragmentActivity.class) ? context : null, FragmentActivity.class, "com.byted.broadcast.lite");
        } else if (ZeusTransformUtils.instanceOf(this.dataCenter.br, FragmentActivity.class)) {
            Context context2 = this.dataCenter.br;
            r2 = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(context2, FragmentActivity.class) ? context2 : null, FragmentActivity.class, "com.byted.broadcast.lite");
        }
        if (r2 == null) {
            com.bytedance.android.live.core.b_.a.e("", "fragmentActivity is null context:" + this.dataCenter.br.getClass());
            return;
        }
        dismissDialog();
    }
}
