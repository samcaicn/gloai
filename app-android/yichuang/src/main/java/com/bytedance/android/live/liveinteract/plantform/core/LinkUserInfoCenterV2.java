package com.bytedance.android.live.liveinteract.plantform.core;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.multianchor.g.g;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAnchorApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.base.h;
import com.bytedance.android.live.liveinteract.plantform.model.UserType;
import com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.linker.LinkerLockPositionContent;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.ch;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.linker.CityEffect;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkMicAudienceEnterMessageExtra;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerEnterContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerLinkedListChangeContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateUserContent;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.aa;

/* compiled from: LinkUserInfoCenterV2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002\u0097\u0001B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u0002H\u0002J\u0016\u00109\u001a\u0002072\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00020\u001bH\u0016J\b\u0010;\u001a\u000207H\u0016J\u001e\u0010<\u001a\u00020\u00162\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00020>2\u0006\u0010?\u001a\u00020\u0002H\u0002J\b\u0010@\u001a\u000207H\u0016J\u000e\u0010A\u001a\u00020\u00162\u0006\u0010B\u001a\u00020\rJ\u001c\u0010C\u001a\u0004\u0018\u00010\u00022\u0006\u0010B\u001a\u00020\r2\b\u0010D\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010E\u001a\u00020\t2\b\u0010D\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010F\u001a\u00020\r2\b\u0010B\u001a\u0004\u0018\u00010\rH\u0016J\u000e\u0010G\u001a\b\u0012\u0004\u0012\u00020)0\u001aH\u0016J\b\u0010H\u001a\u00020\tH\u0016J\u001c\u0010I\u001a\u0004\u0018\u00010\u00022\u0006\u0010B\u001a\u00020\r2\b\u0010D\u001a\u0004\u0018\u00010\rH\u0016J\u000e\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0016J\u0010\u0010K\u001a\u00020\t2\u0006\u0010B\u001a\u00020\rH\u0016J\u000e\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00020>H\u0016J\b\u0010M\u001a\u00020\tH\u0016J\u000e\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00020>H\u0016J\u0010\u0010O\u001a\u0004\u0018\u00010P2\u0006\u0010D\u001a\u00020\rJ\u0012\u0010Q\u001a\u0004\u0018\u00010P2\u0006\u0010B\u001a\u00020\rH\u0016J\u0010\u0010R\u001a\u00020\r2\b\u0010D\u001a\u0004\u0018\u00010\rJ\u0014\u0010S\u001a\u0004\u0018\u00010P2\b\u0010D\u001a\u0004\u0018\u00010\rH\u0016J\u000e\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0016J\u0010\u0010U\u001a\u00020\t2\u0006\u0010V\u001a\u00020\tH\u0016J\u0010\u0010W\u001a\u00020\u00162\b\u0010D\u001a\u0004\u0018\u00010\rJ\u0018\u0010X\u001a\u00020\u00162\u0006\u0010Y\u001a\u00020\u00022\u0006\u0010Z\u001a\u00020\u0002H\u0002J\u001c\u0010[\u001a\u00020\u00162\b\u0010\\u001a\u0004\u0018\u00010\u00022\b\u0010]\u001a\u0004\u0018\u00010\u0002H\u0002J$\u0010[\u001a\u00020\u00162\u0006\u0010^\u001a\u00020\r2\b\u0010_\u001a\u0004\u0018\u00010\r2\b\u0010]\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010`\u001a\u00020\u0016H\u0016J\b\u0010a\u001a\u00020\u0016H\u0002J\u0010\u0010b\u001a\u00020\u00162\u0006\u0010c\u001a\u00020\rH\u0016J\b\u0010d\u001a\u00020!H\u0016J\u000e\u0010e\u001a\u0002072\u0006\u0010f\u001a\u00020\u0002J\u0010\u0010g\u001a\u0002072\u0006\u0010h\u001a\u00020iH\u0002J\b\u0010j\u001a\u000207H\u0002J\u0018\u0010k\u001a\u0002072\u0006\u0010B\u001a\u00020\r2\u0006\u0010l\u001a\u00020!H\u0002J\b\u0010m\u001a\u000207H\u0016J\b\u0010n\u001a\u000207H\u0016J\u0010\u0010o\u001a\u00020\u00162\u0006\u0010p\u001a\u00020qH\u0002J\u0010\u0010r\u001a\u00020\u00162\u0006\u0010p\u001a\u00020qH\u0002J\u0010\u0010s\u001a\u00020\u00162\u0006\u0010p\u001a\u00020qH\u0002J\u0010\u0010t\u001a\u00020\u00162\u0006\u0010p\u001a\u00020qH\u0002J\u0010\u0010u\u001a\u00020\u00162\u0006\u0010p\u001a\u00020qH\u0002J\u0010\u0010v\u001a\u0002072\u0006\u0010p\u001a\u00020wH\u0016J\u0012\u0010x\u001a\u0002072\b\u0010D\u001a\u0004\u0018\u00010\rH\u0016J\u0018\u0010y\u001a\u0002072\u0006\u0010z\u001a\u00020\t2\u0006\u0010{\u001a\u00020\rH\u0016J\u0010\u0010|\u001a\u0002072\u0006\u0010}\u001a\u00020\u0016H\u0016J\u0010\u0010~\u001a\u0002072\u0006\u0010}\u001a\u00020\u0016H\u0002J\b\u0010\u007f\u001a\u000207H\u0016J\u0011\u0010\u0080\u0001\u001a\u0002072\u0006\u0010c\u001a\u00020\rH\u0016J\u0017\u0010\u0081\u0001\u001a\u0002072\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00020\u001bH\u0016J\u0019\u0010\u0082\u0001\u001a\u0002072\u0006\u0010B\u001a\u00020\r2\u0006\u0010D\u001a\u00020\rH\u0002J\u0018\u0010\u0083\u0001\u001a\u0002072\r\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0002J\u000f\u0010\u0085\u0001\u001a\u0002072\u0006\u0010B\u001a\u00020\rJ\u001a\u0010\u0086\u0001\u001a\u0002072\u000f\u0010\u0087\u0001\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010\u001aH\u0016J\u0019\u0010\u0088\u0001\u001a\u0002072\u000e\u0010\u0089\u0001\u001a\t\u0012\u0005\u0012\u00030\u008a\u00010>H\u0002J#\u0010\u008b\u0001\u001a\u0002072\b\u0010\u008c\u0001\u001a\u00030\u008d\u00012\u000e\u0010\u0089\u0001\u001a\t\u0012\u0005\u0012\u00030\u008a\u00010>H\u0002J\u0019\u0010\u008e\u0001\u001a\u0002072\u000e\u0010\u0089\u0001\u001a\t\u0012\u0005\u0012\u00030\u008a\u00010>H\u0002J\u001b\u0010\u008f\u0001\u001a\u0002072\u0010\u0010\u0090\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u008a\u0001\u0018\u00010>H\u0002J\u001a\u0010\u0091\u0001\u001a\u0002072\u000f\u0010\u0092\u0001\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010>H\u0002J\t\u0010\u0093\u0001\u001a\u000207H\u0002J%\u0010\u0094\u0001\u001a\u0002072\u0007\u0010\u0095\u0001\u001a\u00020\r2\b\u0010D\u001a\u0004\u0018\u00010\r2\u0007\u0010\u0096\u0001\u001a\u00020\tH\u0016R\u000e\u0010\u000b\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020!0\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\"\u001a\n #*\u0004\u0018\u00010\u00160\u0016X\u0082\u0004¢\u0006\u0004\n\u0002\u0010$R\u000e\u0010%\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00100\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00102\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00104\u001a\b\u0012\u0004\u0012\u00020\t05X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0098\u0001"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/core/LinkUserInfoCenterV2;", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter;", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "mDataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "linkMicScene", "", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Lcom/bytedance/ies/sdk/widgets/DataCenter;I)V", "MAX_CACHE_SIZE", "TAG", "", "latestRefreshInfo", "Lcom/bytedance/android/live/liveinteract/plantform/core/LinkUserInfoCenterV2$RefreshInfo;", "getLatestRefreshInfo", "()Lcom/bytedance/android/live/liveinteract/plantform/core/LinkUserInfoCenterV2$RefreshInfo;", "setLatestRefreshInfo", "(Lcom/bytedance/android/live/liveinteract/plantform/core/LinkUserInfoCenterV2$RefreshInfo;)V", "mAnimationMap", "", "", "mCachedUserList", "Ljava/util/concurrent/CopyOnWriteArrayList;", "mCallbacks", "", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter$Callback;", "mGuestStateMap", "mInteractObserver", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "mInvitingTsMap", "", "mIsAnchor", "kotlin.jvm.PlatformType", "Ljava/lang/Boolean;", "mIsFetchingOnlineList", "mIsFetchingWaitingList", "mIsValid", "mLockList", "Lcom/bytedance/android/live/liveinteract/multianchor/model/LinkmicPositionItem;", "mMessageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "mOnlineUserList", "mReadUserList", "mSubscriptions", "Lio/reactivex/disposables/CompositeDisposable;", "mWaitingUserList", "maxPreOnlineCount", "preOnlineList", "selfHadBeenPreOnline", "supportLinkMicScene", "", "addCachedGuestInfo", "", "info", "addCallback", "callback", "attach", "containOnTargetUserList", "targetUserList", "", "player", "detach", "getAnimationState", "userId", "getGuestInfo", "interactId", "getGuestLinkType", "getInteractId", "getLockList", "getOnLineCount", "getOnlineGuestInfo", "getOnlineUserList", "getOnlineUserListPosition", "getPreOnlineList", "getPreOnlineListMaxCount", "getUnReadWaitingList", "getUser", "Lcom/bytedance/android/live/base/model/user/User;", "getUserById", "getUserId", "getUserbyInteractId", "getWaitingList", "getWindowStatus", "position", "isGuestForeground", "isPreOnlineUserSame", "user1", "user2", "isSamePerson", "a", "b", "aUserId", "aInteractId", "isSelfHadBeenPreOnline", "isSelfOnPreOnlineList", "isUserBeingInvited", "uid", "latestRefreshTime", "localUpdateOnlineList", "newGuestInfo", "logThrowable", "throwable", "", "notifyPreOnlineListChange", "onAnchorUpdate", "totalScore", "onEnterBackground", "onEnterForeground", "onLinkerEnter", "message", "Lcom/bytedance/android/livesdk/message/model/LinkerMessage;", "onLinkerLeave", "onLinkerLinkedListChange", "onLinkerUpdate", "onLockPositionChange", "onMessage", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "onUserLeave", "queryLinkList", "status", "reqSrc", "queryOnlineList", "isAttached", "queryWaitingList", "readAllWaitingList", "recordInvitingUserTimestamp", "removeCallback", "removeGuestInfo", "removeSelfOnAttach", "playerInfos", "setAnimationStateFinished", "setWindowStatusList", "lockedPositions", "updateAnimationState", "linkUsers", "Lcom/bytedance/android/live/liveinteract/multianchor/model/AnchorLinkUser;", "updateEnterMessage", "enterContent", "Lcom/bytedance/android/livesdkapi/depend/model/live/linker/LinkerEnterContent;", "updateOnlineList", "updatePreOnlineList", "inPreOnlineList", "updatePreOnlineListWithPlayInfo", "newPreOnlineList", "updateReadListAfterWaitingListChanged", "updateSelfSilenceStatus", "targetUserId", "silenceStatus", "RefreshInfo", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LinkUserInfoCenterV2 implements com.bytedance.android.live.liveinteract.plantform.base.h<com.bytedance.android.live.liveinteract.plantform.model.d>, com.ss.ugc.live.b.a.c_.g {
    private final String a;
    private final int b;
    private final CopyOnWriteArrayList<com.bytedance.android.live.liveinteract.plantform.model.d> c;
    private final CopyOnWriteArrayList<com.bytedance.android.live.liveinteract.multianchor.g.g> d;
    private CopyOnWriteArrayList<com.bytedance.android.live.liveinteract.plantform.model.d> e;
    private CopyOnWriteArrayList<com.bytedance.android.live.liveinteract.plantform.model.d> f;
    private final CopyOnWriteArrayList<com.bytedance.android.live.liveinteract.plantform.model.d> g;
    private final CopyOnWriteArrayList<com.bytedance.android.live.liveinteract.plantform.model.d> h;
    private final com.ss.ugc.live.b.a.c_.d i;
    private boolean j;
    private boolean k;
    private boolean l;
    private final List<h.b<com.bytedance.android.live.liveinteract.plantform.model.d>> m;
    private final CompositeDisposable n;
    private final Map<String, Boolean> o;
    private final Map<String, Long> p;
    private final Boolean q;
    private final Set<Integer> r;
    private RefreshInfo s;
    private int t;
    private boolean u;
    private Map<String, Boolean> v;
    private final Observer<com.bytedance.ies.sdk.widgets.d> w;
    private final Room x;
    private final a y;
    private final int z;

    /* compiled from: LinkUserInfoCenterV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "kvData", "Lcom/bytedance/ies/sdk/widgets/KVData;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.v$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Observer<com.bytedance.ies.sdk.widgets.d> {
        public static final b a = new b();

        b() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.ies.sdk.widgets.d dVar) {
            if (dVar == null || dVar.a() == null || dVar.b() == null) {
            }
        }
    }

    /* compiled from: LinkUserInfoCenterV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.v$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<com.bytedance.android.live.network.response.d<Void>> {
        public static final c a = new c();

        c() {
        }

        public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LinkUserInfoCenterV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.v$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Consumer<Throwable> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            kotlin.jvm.internal.l.d(th, "throwable");
            com.bytedance.android.live.core.b_.a.a(6, LinkUserInfoCenterV2.this.a, th.getStackTrace());
        }
    }

    /* compiled from: LinkUserInfoCenterV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.v$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e<T> implements Consumer<com.bytedance.android.live.network.response.d<Void>> {
        public static final e a = new e();

        e() {
        }

        public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LinkUserInfoCenterV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.v$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f<T> implements Consumer<Throwable> {
        f() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            kotlin.jvm.internal.l.d(th, "throwable");
            com.bytedance.android.live.core.b_.a.a(6, LinkUserInfoCenterV2.this.a, th.getStackTrace());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkUserInfoCenterV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/liveinteract/plantform/model/NewPlayerInfoListData;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.v$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g<T> implements Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.plantform.model.g>> {
        final /* synthetic */ boolean b;

        g(boolean z) {
            this.b = z;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.plantform.model.g> dVar) {
            ArrayList arrayList;
            kotlin.jvm.internal.l.d(dVar, "response");
            LinkUserInfoCenterV2.this.k = false;
            List<com.bytedance.android.live.liveinteract.multianchor.g.e> list = ((com.bytedance.android.live.liveinteract.plantform.model.g) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.liveinteract.plantform.model.g.class, "com.byted.broadcast.lite")).a;
            if (list == null || (arrayList = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(list, true)) == null) {
                arrayList = new ArrayList();
            }
            List list2 = (List) ZeusTransformUtils.preCheckCast(arrayList, List.class, "com.byted.broadcast.lite");
            List<com.bytedance.android.live.liveinteract.multianchor.g.g> list3 = ((com.bytedance.android.live.liveinteract.plantform.model.g) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.liveinteract.plantform.model.g.class, "com.byted.broadcast.lite")).b;
            LinkSlardarMonitor.a((List<? extends com.bytedance.android.live.liveinteract.plantform.model.d>) list2, this.b);
            LinkUserInfoCenterV2.b(LinkUserInfoCenterV2.this, ((com.bytedance.android.live.liveinteract.plantform.model.g) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.liveinteract.plantform.model.g.class, "com.byted.broadcast.lite")).f);
            if (Lists.isEmpty(list2)) {
                return;
            }
            if (this.b) {
                LinkUserInfoCenterV2.a(LinkUserInfoCenterV2.this, list2);
            }
            int size = LinkUserInfoCenterV2.this.c.size();
            for (int i = 0; i < size; i++) {
                com.bytedance.android.live.liveinteract.plantform.model.d dVar2 = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(LinkUserInfoCenterV2.this.c.get(i), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
                dVar2.w = true;
                Iterator it = list2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        com.bytedance.android.live.liveinteract.plantform.model.d dVar3 = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
                        if (LinkUserInfoCenterV2.this.b(dVar2, dVar3)) {
                            LinkUserInfoCenterV2.this.c.set(i, dVar3);
                            list2.remove(dVar3);
                            break;
                        }
                    }
                }
            }
            Iterator it2 = LinkUserInfoCenterV2.this.c.iterator();
            while (it2.hasNext()) {
                com.bytedance.android.live.liveinteract.plantform.model.d dVar4 = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it2.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
                if (dVar4.w) {
                    LinkUserInfoCenterV2.this.c.remove(dVar4);
                    LinkUserInfoCenterV2 linkUserInfoCenterV2 = LinkUserInfoCenterV2.this;
                    kotlin.jvm.internal.l.b(dVar4, "info");
                    linkUserInfoCenterV2.a(dVar4);
                }
            }
            LinkUserInfoCenterV2.this.c.addAll((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite"));
            LinkUserInfoCenterV2.this.d.clear();
            if (list3 != null) {
                LinkUserInfoCenterV2.this.d.addAll((Collection) ZeusTransformUtils.preCheckCast(list3, Collection.class, "com.byted.broadcast.lite"));
            }
            Iterator it3 = LinkUserInfoCenterV2.this.c.iterator();
            while (it3.hasNext()) {
                com.bytedance.android.live.liveinteract.plantform.model.d dVar5 = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it3.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
                Map map = LinkUserInfoCenterV2.this.o;
                kotlin.jvm.internal.l.b(dVar5, "info");
                String d = dVar5.d();
                kotlin.jvm.internal.l.b(d, "info.interactId");
                map.put(d, Boolean.valueOf(dVar5.i() == 0));
            }
            Iterator it4 = LinkUserInfoCenterV2.this.m.iterator();
            while (it4.hasNext()) {
                h.b bVar = (h.b) ZeusTransformUtils.preCheckCast(it4.next(), h.b.class, "com.byted.broadcast.lite");
                bVar.onOnlineListChanged((List) ZeusTransformUtils.preCheckCast(LinkUserInfoCenterV2.this.c, List.class, "com.byted.broadcast.lite"));
                bVar.onLockListChanged((List) ZeusTransformUtils.preCheckCast(LinkUserInfoCenterV2.this.d, List.class, "com.byted.broadcast.lite"));
            }
            LinkUserInfoCenterV2.this.a(new RefreshInfo(System.currentTimeMillis(), "listV2", dVar.logId, null, 8, null));
            com.bytedance.android.live.linkpk.d.h().q = LinkUserInfoCenterV2.this.i();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkUserInfoCenterV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.v$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h<T> implements Consumer<Throwable> {
        h() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            kotlin.jvm.internal.l.d(th, "throwable");
            LinkUserInfoCenterV2.this.a(th);
            LinkUserInfoCenterV2.this.k = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkUserInfoCenterV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/liveinteract/plantform/model/PlayerInfoListData;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.v$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i<T> implements Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.plantform.model.i>> {
        final /* synthetic */ boolean b;

        i(boolean z) {
            this.b = z;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.plantform.model.i> dVar) {
            kotlin.jvm.internal.l.d(dVar, "response");
            LinkUserInfoCenterV2.this.j = false;
            List<com.bytedance.android.live.liveinteract.plantform.model.d> list = ((com.bytedance.android.live.liveinteract.plantform.model.i) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.liveinteract.plantform.model.i.class, "com.byted.broadcast.lite")).a;
            int i = ((com.bytedance.android.live.liveinteract.plantform.model.i) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.liveinteract.plantform.model.i.class, "com.byted.broadcast.lite")).d;
            if (Lists.isEmpty(list)) {
                LinkUserInfoCenterV2.this.e.clear();
            } else {
                LinkUserInfoCenterV2.this.e.clear();
                LinkUserInfoCenterV2.this.e.addAll((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite"));
            }
            LinkSlardarMonitor.a(i, this.b, false);
            if (this.b) {
                LinkUserInfoCenterV2 linkUserInfoCenterV2 = LinkUserInfoCenterV2.this;
                LinkUserInfoCenterV2.a(linkUserInfoCenterV2, (List) ZeusTransformUtils.preCheckCast(linkUserInfoCenterV2.e, List.class, "com.byted.broadcast.lite"));
            }
            LinkUserInfoCenterV2.this.l();
            com.bytedance.android.live.linkpk.d.h().p = i;
            Iterator it = LinkUserInfoCenterV2.this.m.iterator();
            while (it.hasNext()) {
                ((h.b) ZeusTransformUtils.preCheckCast(it.next(), h.b.class, "com.byted.broadcast.lite")).onWaitingListChanged((List) ZeusTransformUtils.preCheckCast(LinkUserInfoCenterV2.this.e, List.class, "com.byted.broadcast.lite"), i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkUserInfoCenterV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.v$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j<T> implements Consumer<Throwable> {
        j() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            kotlin.jvm.internal.l.d(th, "throwable");
            LinkUserInfoCenterV2.this.a(th);
            LinkUserInfoCenterV2.this.j = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkUserInfoCenterV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "voidResponse", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.v$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class k<T> implements Consumer<com.bytedance.android.live.network.response.d<Void>> {
        public static final k a = new k();

        k() {
        }

        public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkUserInfoCenterV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.v$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class l<T> implements Consumer<Throwable> {
        public static final l a = new l();

        l() {
        }

        public final void a(Throwable th) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    public LinkUserInfoCenterV2(Room room, a aVar, int i2) {
        kotlin.jvm.internal.l.d(room, "mRoom");
        kotlin.jvm.internal.l.d(aVar, "mDataCenter");
        this.x = room;
        this.y = aVar;
        this.z = i2;
        this.a = "LinkUserInfoCenterV2";
        this.b = 5;
        this.c = new CopyOnWriteArrayList<>();
        this.d = new CopyOnWriteArrayList<>();
        this.e = new CopyOnWriteArrayList<>();
        this.f = new CopyOnWriteArrayList<>();
        this.g = new CopyOnWriteArrayList<>();
        this.h = new CopyOnWriteArrayList<>();
        this.i = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(aVar.e("data_message_manager"), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
        this.m = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.n = new CompositeDisposable();
        this.o = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        this.p = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        this.q = (Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite");
        this.r = SetsKt.setOf(new Integer[]{4, 5, 8, 9, 10, 12});
        this.v = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        this.w = (Observer) ZeusTransformUtils.preCheckCast(b.a, Observer.class, "com.byted.broadcast.lite");
    }

    public static final /* synthetic */ void a(LinkUserInfoCenterV2 linkUserInfoCenterV2, List list) {
        linkUserInfoCenterV2.f((List<com.bytedance.android.live.liveinteract.plantform.model.d>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    public static final /* synthetic */ void b(LinkUserInfoCenterV2 linkUserInfoCenterV2, List list) {
        linkUserInfoCenterV2.d((List<? extends com.bytedance.android.live.liveinteract.multianchor.g.e>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [com.bytedance.android.live.liveinteract.plantform.model.d, com.bytedance.android.live.liveinteract.plantform.a.h$c] */
    @Override // com.bytedance.android.live.liveinteract.plantform.base.h
    public /* synthetic */ com.bytedance.android.live.liveinteract.plantform.model.d a(String str, String str2) {
        return (h.c) ZeusTransformUtils.preCheckCast(d(str, str2), h.c.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [com.bytedance.android.live.liveinteract.plantform.model.d, com.bytedance.android.live.liveinteract.plantform.a.h$c] */
    @Override // com.bytedance.android.live.liveinteract.plantform.base.h
    public /* synthetic */ com.bytedance.android.live.liveinteract.plantform.model.d b(String str, String str2) {
        return (h.c) ZeusTransformUtils.preCheckCast(c(str, str2), h.c.class, "com.byted.broadcast.lite");
    }

    public final void a(RefreshInfo refreshInfo) {
        this.s = refreshInfo;
    }

    /* compiled from: LinkUserInfoCenterV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J5\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/core/LinkUserInfoCenterV2$RefreshInfo;", "", "timestamp", "", "from", "", "logId", "extra", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getExtra", "()Ljava/lang/String;", "getFrom", "getLogId", "getTimestamp", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.v$a, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* data */ class RefreshInfo {

        /* renamed from: a, reason: from toString */
        private final long timestamp;

        /* renamed from: b, reason: from toString */
        private final String from;

        /* renamed from: c, reason: from toString */
        private final String logId;

        /* renamed from: d, reason: from toString */
        private final String extra;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, RefreshInfo.class)) {
                return false;
            }
            RefreshInfo refreshInfo = (RefreshInfo) ZeusTransformUtils.preCheckCast(other, RefreshInfo.class, "com.byted.broadcast.lite");
            return this.timestamp == refreshInfo.timestamp && kotlin.jvm.internal.l.a(this.from, refreshInfo.from) && kotlin.jvm.internal.l.a(this.logId, refreshInfo.logId) && kotlin.jvm.internal.l.a(this.extra, refreshInfo.extra);
        }

        public int hashCode() {
            int hashCode = hashCode.hashCode(this.timestamp) * 31;
            String str = this.from;
            int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.logId;
            int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.extra;
            return hashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            return "RefreshInfo(timestamp=" + this.timestamp + ", from=" + this.from + ", logId=" + this.logId + ", extra=" + this.extra + ")";
        }

        public RefreshInfo(long j, String str, String str2, String str3) {
            kotlin.jvm.internal.l.d(str, "from");
            this.timestamp = j;
            this.from = str;
            this.logId = str2;
            this.extra = str3;
        }

        public /* synthetic */ RefreshInfo(long j, String str, String str2, String str3, int i, kotlin.jvm.internal.g gVar) {
            this(j, str, str2, (i & 8) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str3);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.h
    public void a() {
        com.ss.ugc.live.b.a.c_.d dVar = this.i;
        if (dVar != null) {
            dVar.a(MessageType.LINK_MIC.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
            this.i.a(MessageType.LINKER.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
            this.i.a(MessageType.LINK_MIC_SIGNAL.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
            this.i.a(MessageType.LINKER_CONTRIBUTE_MESSAGE.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
        this.y.b("cmd_interact_state_change", this.w);
        this.l = true;
        a(true);
        b(true);
        this.t = 0;
        this.u = false;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.h
    public void b() {
        this.l = false;
        this.y.c("cmd_interact_state_change", this.w);
        this.n.clear();
        this.c.clear();
        this.m.clear();
        this.p.clear();
        com.ss.ugc.live.b.a.c_.d dVar = this.i;
        if (dVar != null) {
            dVar.a((com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
        this.t = 0;
        this.u = false;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.h
    public void a(h.b<com.bytedance.android.live.liveinteract.plantform.model.d> bVar) {
        h.b<com.bytedance.android.live.liveinteract.plantform.model.d> bVar2 = (h.b) ZeusTransformUtils.wrapperContextForParams(bVar, h.b.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(bVar2, "callback");
        this.m.add(bVar2);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.h
    public void b(h.b<com.bytedance.android.live.liveinteract.plantform.model.d> bVar) {
        h.b bVar2 = (h.b) ZeusTransformUtils.wrapperContextForParams(bVar, h.b.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(bVar2, "callback");
        this.m.remove(bVar2);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.h
    public void g(String str) {
        kotlin.jvm.internal.l.d(str, "uid");
        if (((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() == 0) {
            return;
        }
        this.p.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.h
    public boolean f(String str) {
        kotlin.jvm.internal.l.d(str, "uid");
        Long l2 = (Long) ZeusTransformUtils.preCheckCast(this.p.get(str), Long.class, "com.byted.broadcast.lite");
        if (l2 == null) {
            return false;
        }
        if (SystemClock.elapsedRealtime() - l2.longValue() <= 10000) {
            return true;
        }
        this.p.remove(str);
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x01a0, code lost:
    
        if (r3.booleanValue() != false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00cc, code lost:
    
        if (r11.booleanValue() != false) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMessage(com.ss.ugc.live.b.a.a_.b r11) {
        /*
            Method dump skipped, instructions count: 1100
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2.onMessage(com.ss.ugc.live.b.a.a_.b):void");
    }

    private final boolean a(ch chVar) {
        LinkerLockPositionContent linkerLockPositionContent = chVar.q;
        kotlin.jvm.internal.l.b(linkerLockPositionContent, "message.mLockPositionContent");
        List<com.bytedance.android.live.liveinteract.multianchor.g.g> list = linkerLockPositionContent.lockedPositions;
        this.d.clear();
        if (list != null) {
            this.d.addAll((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite"));
        }
        Iterator<h.b<com.bytedance.android.live.liveinteract.plantform.model.d>> it = this.m.iterator();
        while (it.hasNext()) {
            ((h.b) ZeusTransformUtils.preCheckCast(it.next(), h.b.class, "com.byted.broadcast.lite")).onLockListChanged((List) ZeusTransformUtils.preCheckCast(this.d, List.class, "com.byted.broadcast.lite"));
        }
        return true;
    }

    private final boolean b(ch chVar) {
        String str;
        LinkMicAudienceEnterMessageExtra.UserInfo userInfo;
        LinkMicAudienceEnterMessageExtra.UserInfo userInfo2;
        if (chVar.h != null) {
            LinkerEnterContent linkerEnterContent = chVar.h;
            kotlin.jvm.internal.l.b(linkerEnterContent, "message.mEnter");
            LinkMicAudienceEnterMessageExtra b2 = chVar.b();
            List<? extends com.bytedance.android.live.liveinteract.multianchor.g.e> list = linkerEnterContent.mLinkUsers;
            d(linkerEnterContent.preOnlineUsers);
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite");
            if (!(collection == null || collection.isEmpty())) {
                a(linkerEnterContent, list);
                b(list);
                e(list);
                long messageId = chVar.getMessageId();
                if (b2 == null || (userInfo2 = b2.enterUser) == null || (str = userInfo2.userId) == null) {
                    str = "";
                }
                LinkSlardarMonitor.a(messageId, (r20 & 2) != 0 ? "" : str, (r20 & 4) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : linkerEnterContent.toString(), (r20 & 8) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : null, (r20 & 16) != 0 ? 0L : (b2 == null || (userInfo = b2.enterUser) == null) ? -1L : userInfo.fanTicket, (r20 & 32) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : null, (r20 & 64) != 0 ? (Integer) ZeusTransformUtils.preCheckCast((Object) null, Integer.class, "com.byted.broadcast.lite") : Integer.valueOf(list.size()), (r20 & 128) != 0 ? false : kotlin.jvm.internal.l.a(linkerEnterContent.mUserOpenId, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a()));
                return true;
            }
            if ((b2 != null ? b2.enterUser : null) != null) {
                LinkSlardarMonitor.a(chVar.getMessageId(), (r20 & 2) != 0 ? "" : null, (r20 & 4) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : linkerEnterContent.toString(), (r20 & 8) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : b2.enterUser.toString(), (r20 & 16) != 0 ? 0L : 0L, (r20 & 32) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : "enter linkerUsers invalid", (r20 & 64) != 0 ? (Integer) ZeusTransformUtils.preCheckCast((Object) null, Integer.class, "com.byted.broadcast.lite") : null, (r20 & 128) != 0 ? false : false);
            } else {
                LinkSlardarMonitor.a(chVar.getMessageId(), (r20 & 2) != 0 ? "" : null, (r20 & 4) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : linkerEnterContent.toString(), (r20 & 8) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : null, (r20 & 16) != 0 ? 0L : 0L, (r20 & 32) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : "enter linkerUsers and extra invalid", (r20 & 64) != 0 ? (Integer) ZeusTransformUtils.preCheckCast((Object) null, Integer.class, "com.byted.broadcast.lite") : null, (r20 & 128) != 0 ? false : false);
            }
            return false;
        }
        LinkSlardarMonitor.a(chVar.getMessageId(), (r20 & 2) != 0 ? "" : null, (r20 & 4) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : null, (r20 & 8) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : null, (r20 & 16) != 0 ? 0L : 0L, (r20 & 32) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : "enterContent is null", (r20 & 64) != 0 ? (Integer) ZeusTransformUtils.preCheckCast((Object) null, Integer.class, "com.byted.broadcast.lite") : null, (r20 & 128) != 0 ? false : false);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0121 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[LOOP:1: B:34:0x00dc->B:62:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean c(com.bytedance.android.livesdk.message.model.ch r20) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2.c(com.bytedance.android.livesdk.message.model.ch):boolean");
    }

    private final boolean d(ch chVar) {
        User a;
        int mcStatus;
        User a2;
        if (chVar.n != null) {
            LinkerUpdateUserContent linkerUpdateUserContent = chVar.n;
            kotlin.jvm.internal.l.b(linkerUpdateUserContent, "updateContent");
            if (linkerUpdateUserContent.isBackgroundStatusUpdate()) {
                return false;
            }
            List<? extends com.bytedance.android.live.liveinteract.multianchor.g.e> list = linkerUpdateUserContent.mLinkUsers;
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite");
            Object obj = null;
            if (!(collection == null || collection.isEmpty())) {
                b(list);
                e(list);
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.c, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(next, com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
                    if (kotlin.jvm.internal.l.a((dVar == null || (a2 = dVar.a()) == null) ? null : a2.getId(), linkerUpdateUserContent.toUserId)) {
                        obj = next;
                        break;
                    }
                }
                com.bytedance.android.live.liveinteract.plantform.model.d dVar2 = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
                if (linkerUpdateUserContent.isSilenceStatusUpdate() && dVar2 != null && dVar2.d != linkerUpdateUserContent.getSilenceStatus()) {
                    dVar2.d = linkerUpdateUserContent.getSilenceStatus();
                    long messageId = chVar.getMessageId();
                    String str = linkerUpdateUserContent.toUserId;
                    kotlin.jvm.internal.l.b(str, "updateContent.toUserId");
                    LinkSlardarMonitor.a(messageId, (r17 & 2) != 0 ? "" : str, "silence status is different", (r17 & 8) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : linkerUpdateUserContent.toString(), (r17 & 16) != 0 ? -1 : 0, (r17 & 32) != 0 ? (Integer) ZeusTransformUtils.preCheckCast((Object) null, Integer.class, "com.byted.broadcast.lite") : Integer.valueOf(list.size()), (r17 & 64) != 0 ? false : false);
                } else {
                    long messageId2 = chVar.getMessageId();
                    String str2 = linkerUpdateUserContent.toUserId;
                    kotlin.jvm.internal.l.b(str2, "updateContent.toUserId");
                    LinkSlardarMonitor.a(messageId2, str2, linkerUpdateUserContent.getSilenceStatus(), linkerUpdateUserContent.toString(), Integer.valueOf(list.size()));
                }
                if (dVar2 != null && linkerUpdateUserContent.isMcStatusUpdate() && (mcStatus = linkerUpdateUserContent.getMcStatus()) >= 0) {
                    dVar2.e(mcStatus);
                }
                return true;
            }
            Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(this.c, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                com.bytedance.android.live.liveinteract.plantform.model.d dVar3 = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(next2, com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
                if (kotlin.jvm.internal.l.a((dVar3 == null || (a = dVar3.a()) == null) ? null : a.getId(), linkerUpdateUserContent.toUserId)) {
                    obj = next2;
                    break;
                }
            }
            com.bytedance.android.live.liveinteract.plantform.model.d dVar4 = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            if (dVar4 == null) {
                long messageId3 = chVar.getMessageId();
                String str3 = linkerUpdateUserContent.toUserId;
                kotlin.jvm.internal.l.b(str3, "updateContent.toUserId");
                String linkerUpdateUserContent2 = linkerUpdateUserContent.toString();
                String str4 = linkerUpdateUserContent.toUserId;
                kotlin.jvm.internal.l.b(str4, "updateContent.toUserId");
                LinkSlardarMonitor.a(messageId3, (r17 & 2) != 0 ? "" : str3, "update user not found", (r17 & 8) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : linkerUpdateUserContent2, (r17 & 16) != 0 ? -1 : 0, (r17 & 32) != 0 ? (Integer) ZeusTransformUtils.preCheckCast((Object) null, Integer.class, "com.byted.broadcast.lite") : null, (r17 & 64) != 0 ? false : ((CharSequence) ZeusTransformUtils.preCheckCast(str4, CharSequence.class, "com.byted.broadcast.lite")).length() > 0);
                return false;
            }
            if (linkerUpdateUserContent.isSilenceStatusUpdate()) {
                int indexOf = this.c.indexOf(dVar4);
                com.bytedance.android.live.liveinteract.plantform.model.d j2 = dVar4.j();
                j2.d = linkerUpdateUserContent.getSilenceStatus();
                this.c.set(indexOf, j2);
                long messageId4 = chVar.getMessageId();
                String str5 = linkerUpdateUserContent.toUserId;
                kotlin.jvm.internal.l.b(str5, "updateContent.toUserId");
                LinkSlardarMonitor.a(messageId4, str5, linkerUpdateUserContent.getSilenceStatus(), linkerUpdateUserContent.toString(), (Integer) 0);
            }
            return true;
        }
        LinkSlardarMonitor.a(chVar.getMessageId(), (r17 & 2) != 0 ? "" : null, "update content is null", (r17 & 8) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : null, (r17 & 16) != 0 ? -1 : 0, (r17 & 32) != 0 ? (Integer) ZeusTransformUtils.preCheckCast((Object) null, Integer.class, "com.byted.broadcast.lite") : null, (r17 & 64) != 0 ? false : false);
        return false;
    }

    private final boolean e(ch chVar) {
        LinkerLinkedListChangeContent linkerLinkedListChangeContent = chVar.m;
        d(linkerLinkedListChangeContent.preOnlineUsers);
        List<? extends com.bytedance.android.live.liveinteract.multianchor.g.e> list = linkerLinkedListChangeContent != null ? linkerLinkedListChangeContent.mLinkUsers : null;
        LinkSlardarMonitor.a.a(chVar.getMessageId(), linkerLinkedListChangeContent != null ? linkerLinkedListChangeContent.toString() : null, list != null ? Integer.valueOf(list.size()) : null);
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite");
        if (collection == null || collection.isEmpty()) {
            return false;
        }
        b(list);
        e(list);
        return true;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.h
    public int e(String str) {
        Object obj;
        User a;
        kotlin.jvm.internal.l.d(str, "userId");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.c, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(next, com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            if (dVar != null && (a = dVar.a()) != null) {
                obj = a.getId();
            }
            if (kotlin.jvm.internal.l.a(obj, str)) {
                obj = next;
                break;
            }
        }
        com.bytedance.android.live.liveinteract.plantform.model.d dVar2 = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
        if (dVar2 != null) {
            return dVar2.c;
        }
        return -1;
    }

    private final void a(LinkerEnterContent linkerEnterContent, List<? extends com.bytedance.android.live.liveinteract.multianchor.g.e> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        CityEffect cityEffect = linkerEnterContent.mCityEffect;
        Object obj = null;
        List list3 = cityEffect != null ? cityEffect.showEffectUserIdList : null;
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.liveinteract.multianchor.g.e eVar = (com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite");
            User a = eVar.a();
            kotlin.jvm.internal.l.b(a, "it.user");
            if (kotlin.jvm.internal.l.a(a.getId(), linkerEnterContent.mUserOpenId)) {
                eVar.n = linkerEnterContent.mMatchEffect;
                eVar.q = true;
            }
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(list3, Collection.class, "com.byted.broadcast.lite");
            if (!(collection == null || collection.isEmpty())) {
                User a2 = eVar.a();
                kotlin.jvm.internal.l.b(a2, "it.user");
                if (list3.contains(a2.getId())) {
                    eVar.p = true;
                    eVar.o = linkerEnterContent.mCityEffect;
                }
            }
        }
        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            com.bytedance.android.live.liveinteract.multianchor.g.e eVar2 = (com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(next, com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite");
            String str = linkerEnterContent.mUserOpenId;
            User a3 = eVar2.a();
            kotlin.jvm.internal.l.b(a3, "it.user");
            if (kotlin.jvm.internal.l.a(str, a3.getId())) {
                obj = next;
                break;
            }
        }
        com.bytedance.android.live.liveinteract.multianchor.g.e eVar3 = (com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite");
        if (eVar3 != null) {
            eVar3.m = linkerEnterContent.mApplyType;
        }
    }

    private final void b(List<? extends com.bytedance.android.live.liveinteract.multianchor.g.e> list) {
        Object obj;
        User a;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        ArrayList arrayList = new ArrayList();
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.liveinteract.multianchor.g.e eVar = (com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite");
            Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(this.c, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
                User user = eVar.a;
                if (kotlin.jvm.internal.l.a(user != null ? user.getId() : null, (dVar == null || (a = dVar.a()) == null) ? null : a.getId())) {
                    break;
                }
            }
            com.bytedance.android.live.liveinteract.plantform.model.d dVar2 = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            if (dVar2 == null) {
                arrayList.add(com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(eVar, false, 1, (Object) null));
            } else {
                com.bytedance.android.live.liveinteract.plantform.model.d j2 = dVar2.j();
                kotlin.jvm.internal.l.b(j2, "newPlayerInfo");
                com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(j2, eVar, false, 2, (Object) null);
                arrayList.add(j2);
            }
        }
        this.c.clear();
        this.c.addAll((Collection) ZeusTransformUtils.preCheckCast(arrayList, Collection.class, "com.byted.broadcast.lite"));
    }

    private final void c(List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> list) {
        boolean z;
        boolean z2;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite")).u = true;
            }
            CopyOnWriteArrayList<com.bytedance.android.live.liveinteract.plantform.model.d> copyOnWriteArrayList = this.h;
            if (copyOnWriteArrayList.size() == list2.size()) {
                Iterator<com.bytedance.android.live.liveinteract.plantform.model.d> it2 = copyOnWriteArrayList.iterator();
                kotlin.jvm.internal.l.b(it2, "curList.iterator()");
                Iterator it3 = list2.iterator();
                while (it2.hasNext() && it3.hasNext()) {
                    com.bytedance.android.live.liveinteract.plantform.model.d next = it2.next();
                    kotlin.jvm.internal.l.b(next, "curIter.next()");
                    if (!a((com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(next, com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite"), (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it3.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite"))) {
                        z2 = false;
                        break;
                    }
                }
                z2 = true;
                z = !z2;
            } else {
                z = true;
            }
            if (z) {
                this.h.clear();
                this.h.addAll((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite"));
                boolean k2 = k();
                kotlin.jvm.internal.l.b(com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().h, "LinkPlayerState.inst().isPreOnline");
                if (!kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(r0.getValue(), Boolean.class, "com.byted.broadcast.lite"), Boolean.valueOf(k2))) {
                    MutableLiveData mutableLiveData = com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().h;
                    kotlin.jvm.internal.l.b(mutableLiveData, "LinkPlayerState.inst().isPreOnline");
                    mutableLiveData.setValue(Boolean.valueOf(k2));
                }
                if (k2) {
                    this.u = true;
                }
                if (this.h.size() > this.t) {
                    this.t = this.h.size();
                }
                j();
            }
        }
    }

    private final void d(List<? extends com.bytedance.android.live.liveinteract.multianchor.g.e> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 != null) {
            List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> list3 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                list3.add(com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite"), false, 1, (Object) null));
            }
            c(list3);
        }
    }

    private final void j() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.m, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((h.b) ZeusTransformUtils.preCheckCast(it.next(), h.b.class, "com.byted.broadcast.lite")).onPreOnlineListChanged((List) ZeusTransformUtils.preCheckCast(this.h, List.class, "com.byted.broadcast.lite"));
        }
    }

    private final boolean a(com.bytedance.android.live.liveinteract.plantform.model.d dVar, com.bytedance.android.live.liveinteract.plantform.model.d dVar2) {
        if (dVar.a() == null && dVar2.a() == null) {
            return true;
        }
        if (dVar.a() == null || dVar2.a() == null) {
            return false;
        }
        User a = dVar.a();
        kotlin.jvm.internal.l.b(a, "user1.user");
        String id = a.getId();
        User a2 = dVar2.a();
        kotlin.jvm.internal.l.b(a2, "user2.user");
        return kotlin.jvm.internal.l.a(id, a2.getId()) && dVar.v == dVar2.v;
    }

    private final boolean k() {
        User a;
        String b2 = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
        Iterator<com.bytedance.android.live.liveinteract.plantform.model.d> it = this.h.iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            if (kotlin.jvm.internal.l.a((dVar == null || (a = dVar.a()) == null) ? null : a.getId(), b2)) {
                return true;
            }
        }
        return false;
    }

    private final void e(List<? extends com.bytedance.android.live.liveinteract.multianchor.g.e> list) {
        String id;
        Object obj;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        Iterator<Map.Entry<String, Boolean>> it = this.v.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                com.bytedance.android.live.liveinteract.multianchor.g.e eVar = (com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(next, com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite");
                String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite");
                User a = eVar.a();
                if (kotlin.jvm.internal.l.a(str, a != null ? a.getId() : null)) {
                    obj = next;
                    break;
                }
            }
            if (((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite")) == null) {
                it.remove();
            }
        }
        Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it3.hasNext()) {
            User a2 = ((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(it3.next(), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite")).a();
            if (a2 != null && (id = a2.getId()) != null && !this.v.containsKey(id)) {
                this.v.put(id, Boolean.valueOf(((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).tryGetTargetUserType(id) == UserType.ANCHOR));
            }
        }
    }

    private final void a(String str, long j2) {
        Object b2 = this.y.b("data_online_changed_list", new ArrayList());
        kotlin.jvm.internal.l.b(b2, "mDataCenter.get(WidgetCo…HANGED_LIST, ArrayList())");
        List list = (List) ZeusTransformUtils.preCheckCast(b2, List.class, "com.byted.broadcast.lite");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            User a = dVar.a();
            if (a != null && kotlin.jvm.internal.l.a(a.getId(), str)) {
                dVar.a(j2);
            }
        }
        this.y.a("data_online_changed_list", new ArrayList((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite")));
    }

    private final void b(boolean z) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.n.add(((LinkAnchorApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite")).getAllList(this.x.getId(), this.x.getOwnerUserId(), 1, 0, false).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new i(z), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new j(), Consumer.class, "com.byted.broadcast.lite")));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.h
    public void a(boolean z) {
        if (this.k) {
            return;
        }
        this.k = true;
        this.n.add(((LinkAnchorApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite")).getLinkListV2(this.x.getId(), this.x.getOwnerUserId()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new g(z), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new h(), Consumer.class, "com.byted.broadcast.lite")));
    }

    private final void f(List<com.bytedance.android.live.liveinteract.plantform.model.d> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        SettingKey<Boolean> settingKey = LiveConfigSettingKeys.LINK_INTERACT_AUDIENCE_OPT_ENABLE;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LI…ERACT_AUDIENCE_OPT_ENABLE");
        if (((Boolean) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            Boolean bool = this.q;
            kotlin.jvm.internal.l.b(bool, "mIsAnchor");
            if (bool.booleanValue()) {
                return;
            }
            String b2 = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                com.bytedance.android.live.liveinteract.plantform.model.d dVar2 = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
                if (dVar2.a() != null) {
                    User a = dVar2.a();
                    kotlin.jvm.internal.l.b(a, "info.user");
                    if (kotlin.jvm.internal.l.a(b2, a.getId())) {
                        dVar = dVar2;
                        break;
                    }
                }
            }
            if (dVar != null) {
                com.bytedance.android.live.core.b_.a.e("ttlive_link", "removeSelfOnAttach " + dVar.f());
                this.n.add(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).leave(this.x.getId(), "optimize_first_enter_in_list").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(k.a, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(l.a, Consumer.class, "com.byted.broadcast.lite")));
                list2.remove(dVar);
            }
        }
    }

    public com.bytedance.android.live.liveinteract.plantform.model.d c(String str, String str2) {
        kotlin.jvm.internal.l.d(str, "userId");
        Iterator<com.bytedance.android.live.liveinteract.plantform.model.d> it = this.c.iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            if (a(str, str2, dVar)) {
                return dVar;
            }
        }
        return null;
    }

    private final void e(String str, String str2) {
        int size = this.c.size();
        for (int i2 = 0; i2 < size; i2++) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(this.c.get(i2), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            if (dVar != null) {
                if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite")) || !TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(dVar.d(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"))) {
                    if ((((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) && dVar.a() != null) {
                        User a = dVar.a();
                        if (kotlin.jvm.internal.l.a(a != null ? a.getId() : null, str)) {
                        }
                    }
                }
                this.c.remove(i2);
                a(dVar);
                return;
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.h
    public void a(String str) {
        Map<String, Boolean> map = this.o;
        Objects.requireNonNull(map, "null cannot be cast to non-null type kotlin.collections.MutableMap<K, V>");
        aa.g(map).remove(str);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.h
    public int i() {
        int i2 = 0;
        if (Lists.isEmpty((List) ZeusTransformUtils.preCheckCast(this.c, List.class, "com.byted.broadcast.lite"))) {
            return 0;
        }
        Iterator<com.bytedance.android.live.liveinteract.plantform.model.d> it = this.c.iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            if (dVar != null && dVar.h() != 1) {
                i2++;
            }
        }
        return i2;
    }

    public final boolean h(String str) {
        Map<String, Boolean> map = this.o;
        Objects.requireNonNull(map, "null cannot be cast to non-null type kotlin.collections.Map<K, *>");
        if (!map.containsKey(str)) {
            return true;
        }
        Map<String, Boolean> map2 = this.o;
        Objects.requireNonNull(map2, "null cannot be cast to non-null type kotlin.collections.Map<K, *>");
        if (map2.containsKey(str)) {
            Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(this.o.get(str), Boolean.class, "com.byted.broadcast.lite");
            if (bool != null ? bool.booleanValue() : false) {
                return true;
            }
        }
        return false;
    }

    public int i(String str) {
        com.bytedance.android.live.liveinteract.plantform.model.d d2 = d("", str);
        if (d2 != null) {
            return d2.g();
        }
        return 1;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.h
    public String d(String str) {
        com.bytedance.android.live.liveinteract.plantform.model.d d2;
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        if ((charSequence == null || charSequence.length() == 0) || (d2 = d(str, "")) == null || d2.a() == null) {
            return "";
        }
        String d3 = d2.d();
        kotlin.jvm.internal.l.b(d3, "info.interactId");
        return d3;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.h
    public void g() {
        com.bytedance.android.livesdk.message.f fVar = new com.bytedance.android.livesdk.message.f();
        fVar.i = 100101;
        fVar.e = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b().toString();
        fVar.g = com.bytedance.android.live.linkpk.d.h().d;
        fVar.b = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        fVar.c = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        fVar.d = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        ((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).sendSignalV1(this.x.getId(), GsonHelper.get().toJson(fVar), null).subscribeOn(Schedulers.io()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(c.a, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new d(), Consumer.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.h
    public void h() {
        com.bytedance.android.livesdk.message.f fVar = new com.bytedance.android.livesdk.message.f();
        fVar.i = 100102;
        fVar.e = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b().toString();
        fVar.g = com.bytedance.android.live.linkpk.d.h().d;
        fVar.b = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        fVar.c = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        fVar.d = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        ((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).sendSignalV1(this.x.getId(), GsonHelper.get().toJson(fVar), null).subscribeOn(Schedulers.io()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(e.a, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new f(), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.live.liveinteract.plantform.model.d dVar) {
        if (this.g.size() >= this.b) {
            this.g.remove(0);
        }
        this.g.add(dVar);
    }

    private final boolean a(String str, String str2, com.bytedance.android.live.liveinteract.plantform.model.d dVar) {
        if ((!(((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() == 0) || !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"))) && dVar != null && dVar.a() != null) {
            if (((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                User a = dVar.a();
                kotlin.jvm.internal.l.b(a, "b.user");
                if (kotlin.jvm.internal.l.a(a.getId(), str)) {
                    return true;
                }
            }
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite")) && TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(dVar.d(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean b(com.bytedance.android.live.liveinteract.plantform.model.d dVar, com.bytedance.android.live.liveinteract.plantform.model.d dVar2) {
        if (dVar == null || dVar.a() == null || dVar2 == null || dVar2.a() == null) {
            return false;
        }
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(dVar.d(), CharSequence.class, "com.byted.broadcast.lite")) || !TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(dVar.d(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(dVar2.d(), CharSequence.class, "com.byted.broadcast.lite"))) {
            User a = dVar.a();
            kotlin.jvm.internal.l.b(a, "a.user");
            String id = a.getId();
            kotlin.jvm.internal.l.b(id, "a.user.id");
            if (!(((CharSequence) ZeusTransformUtils.preCheckCast(id, CharSequence.class, "com.byted.broadcast.lite")).length() > 0)) {
                return false;
            }
            User a2 = dVar.a();
            kotlin.jvm.internal.l.b(a2, "a.user");
            String id2 = a2.getId();
            User a3 = dVar2.a();
            kotlin.jvm.internal.l.b(a3, "b.user");
            if (!kotlin.jvm.internal.l.a(id2, a3.getId())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Throwable th) {
        com.bytedance.android.live.core.b_.a.a(6, "ttlive_link", th.getStackTrace());
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.h
    public List<com.bytedance.android.live.liveinteract.plantform.model.d> c() {
        return (List) ZeusTransformUtils.preCheckCast(this.c, List.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.h
    public List<com.bytedance.android.live.liveinteract.plantform.model.d> d() {
        return (List) ZeusTransformUtils.preCheckCast(this.e, List.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.h
    public List<com.bytedance.android.live.liveinteract.plantform.model.d> e() {
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(this.e, Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        for (Object obj : iterable) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> list = (List) ZeusTransformUtils.preCheckCast(this.f, List.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(dVar, "it");
            if (!a(list, dVar)) {
                collection.add(obj);
            }
        }
        return (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.h
    public void f() {
        this.f.clear();
        this.f.addAll((Collection) ZeusTransformUtils.preCheckCast(this.e, Collection.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l() {
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(this.f, Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        for (Object obj : iterable) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> list = (List) ZeusTransformUtils.preCheckCast(this.e, List.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(dVar, "it");
            if (a(list, dVar)) {
                collection.add(obj);
            }
        }
        List list2 = (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite");
        this.f.clear();
        this.f.addAll((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite"));
    }

    private final boolean a(List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> list, com.bytedance.android.live.liveinteract.plantform.model.d dVar) {
        Iterator it = ((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            User a = ((com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite")).a();
            kotlin.jvm.internal.l.b(a, "it.user");
            String id = a.getId();
            User a2 = dVar.a();
            kotlin.jvm.internal.l.b(a2, "player.user");
            if (kotlin.jvm.internal.l.a(id, a2.getId())) {
                return true;
            }
        }
        return false;
    }

    public final void j(String str) {
        kotlin.jvm.internal.l.d(str, "userId");
        if (this.v.containsKey(str)) {
            this.v.put(str, true);
        }
    }

    public final boolean k(String str) {
        kotlin.jvm.internal.l.d(str, "userId");
        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(this.v.get(str), Boolean.class, "com.byted.broadcast.lite");
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.h
    public User b(String str) {
        Iterator<com.bytedance.android.live.liveinteract.plantform.model.d> it = this.c.iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            if (kotlin.jvm.internal.l.a(dVar != null ? dVar.d() : null, str)) {
                if (dVar != null) {
                    return dVar.a();
                }
                return null;
            }
        }
        Iterator<com.bytedance.android.live.liveinteract.plantform.model.d> it2 = this.e.iterator();
        while (it2.hasNext()) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar2 = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it2.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            if (kotlin.jvm.internal.l.a(dVar2 != null ? dVar2.d() : null, str)) {
                if (dVar2 != null) {
                    return dVar2.a();
                }
                return null;
            }
        }
        Iterator<com.bytedance.android.live.liveinteract.plantform.model.d> it3 = this.g.iterator();
        while (it3.hasNext()) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar3 = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it3.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            if (kotlin.jvm.internal.l.a(dVar3 != null ? dVar3.d() : null, str)) {
                if (dVar3 != null) {
                    return dVar3.a();
                }
                return null;
            }
        }
        return null;
    }

    public final String l(String str) {
        com.bytedance.android.live.liveinteract.plantform.model.d d2 = d("", str);
        if (d2 == null || d2.a() == null) {
            return "";
        }
        User a = d2.a();
        kotlin.jvm.internal.l.b(a, "info.user");
        String id = a.getId();
        kotlin.jvm.internal.l.b(id, "info.user.id");
        return id;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.h
    public User c(String str) {
        User a;
        User a2;
        User a3;
        User a4;
        kotlin.jvm.internal.l.d(str, "userId");
        Iterator<com.bytedance.android.live.liveinteract.plantform.model.d> it = this.c.iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            if (kotlin.jvm.internal.l.a((dVar == null || (a4 = dVar.a()) == null) ? null : a4.getId(), str)) {
                if (dVar != null) {
                    return dVar.a();
                }
                return null;
            }
        }
        Iterator<com.bytedance.android.live.liveinteract.plantform.model.d> it2 = this.e.iterator();
        while (it2.hasNext()) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar2 = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it2.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            if (kotlin.jvm.internal.l.a((dVar2 == null || (a3 = dVar2.a()) == null) ? null : a3.getId(), str)) {
                if (dVar2 != null) {
                    return dVar2.a();
                }
                return null;
            }
        }
        Iterator<com.bytedance.android.live.liveinteract.plantform.model.d> it3 = this.g.iterator();
        while (it3.hasNext()) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar3 = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it3.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            if (kotlin.jvm.internal.l.a((dVar3 == null || (a2 = dVar3.a()) == null) ? null : a2.getId(), str)) {
                if (dVar3 != null) {
                    return dVar3.a();
                }
                return null;
            }
        }
        Iterator<com.bytedance.android.live.liveinteract.plantform.model.d> it4 = this.h.iterator();
        while (it4.hasNext()) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar4 = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it4.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            if (kotlin.jvm.internal.l.a((dVar4 == null || (a = dVar4.a()) == null) ? null : a.getId(), str)) {
                return dVar4.a();
            }
        }
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.h
    public void a(String str, String str2, int i2) {
        kotlin.jvm.internal.l.d(str, "targetUserId");
        Iterator<com.bytedance.android.live.liveinteract.plantform.model.d> it = this.c.iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            if (a(str, str2, dVar)) {
                dVar.d = i2;
                return;
            }
        }
    }

    public com.bytedance.android.live.liveinteract.plantform.model.d d(String str, String str2) {
        kotlin.jvm.internal.l.d(str, "userId");
        Iterator<com.bytedance.android.live.liveinteract.plantform.model.d> it = this.c.iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            if (a(str, str2, dVar)) {
                return dVar;
            }
        }
        Iterator<com.bytedance.android.live.liveinteract.plantform.model.d> it2 = this.e.iterator();
        while (it2.hasNext()) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar2 = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it2.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            if (a(str, str2, dVar2)) {
                return dVar2;
            }
        }
        Iterator<com.bytedance.android.live.liveinteract.plantform.model.d> it3 = this.g.iterator();
        while (it3.hasNext()) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar3 = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it3.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            if (a(str, str2, dVar3)) {
                return dVar3;
            }
        }
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.h
    public int a(int i2) {
        Object obj;
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.d, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((com.bytedance.android.live.liveinteract.multianchor.g.g) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.liveinteract.multianchor.g.g.class, "com.byted.broadcast.lite")).a == i2) {
                break;
            }
        }
        com.bytedance.android.live.liveinteract.multianchor.g.g gVar = (com.bytedance.android.live.liveinteract.multianchor.g.g) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.liveinteract.multianchor.g.g.class, "com.byted.broadcast.lite");
        return gVar != null ? gVar.b : g.a.a.ordinal();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.h
    public void a(List<com.bytedance.android.live.liveinteract.multianchor.g.g> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.d.clear();
        if (list2 != null) {
            this.d.addAll((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite"));
        }
    }
}
