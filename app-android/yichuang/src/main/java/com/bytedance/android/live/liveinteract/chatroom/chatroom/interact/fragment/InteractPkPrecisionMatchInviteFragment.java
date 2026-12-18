package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.fragment;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.live.RoomStats;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.j;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.InteractDialogPkPrecisionMatchInviteContract;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.m;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.InteractDialogPkPrecisionMatchInvitePresenter;
import com.bytedance.android.livesdk.message.model.bt;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.BattlePrecisionMatch;
import com.bytedance.android.livesdkapi.depend.model.live.BattlePrecisionMatcher;
import com.bytedance.android.livesdkapi.depend.model.live.BattleRivalTag;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.ugc.live.b.a.c_.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.ObservableTransformer;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: InteractPkPrecisionMatchInviteFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\u0018\u0000 H2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001HB\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\u0006\u0010 \u001a\u00020\bJ\b\u0010!\u001a\u00020\u001fH\u0016J\b\u0010\"\u001a\u00020\bH\u0016J\u0010\u0010#\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u001fH\u0002J\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0002J\u0018\u0010)\u001a\u00020&2\u0006\u0010$\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020+H\u0002J\u0012\u0010,\u001a\u00020&2\b\u0010$\u001a\u0004\u0018\u00010\u001fH\u0016J&\u0010-\u001a\u0004\u0018\u00010\u001f2\u0006\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u0001012\b\u00102\u001a\u0004\u0018\u000103H\u0016J\u0012\u00104\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u000105H\u0016J\u0010\u00106\u001a\u00020&2\u0006\u00107\u001a\u000208H\u0016J\u0010\u00109\u001a\u00020&2\u0006\u0010:\u001a\u00020\u0014H\u0016J\u001a\u0010;\u001a\u00020&2\u0006\u0010$\u001a\u00020\u001f2\b\u00102\u001a\u0004\u0018\u000103H\u0016J\u0010\u0010<\u001a\u00020&2\u0006\u0010=\u001a\u00020>H\u0002J\u0016\u0010?\u001a\u00020&2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020>0AH\u0002J\u0010\u0010B\u001a\u00020&2\u0006\u0010C\u001a\u00020\u000bH\u0002J\u0010\u0010D\u001a\u00020&2\u0006\u0010E\u001a\u00020\u0014H\u0002J\u0010\u0010F\u001a\u00020&2\u0006\u0010G\u001a\u00020\u000fH\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchInviteFragment;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/InteractDialogPkPrecisionMatchInviteContract$View;", "Landroid/view/View$OnClickListener;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "()V", "mDataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "mMatchReason", "", "mMatcherList", "Ljava/util/ArrayList;", "Lcom/bytedance/android/livesdkapi/depend/model/live/BattlePrecisionMatcher;", "Lkotlin/collections/ArrayList;", "mOppoMatcher", "mPrecisionMatchId", "", "mSelfMatcher", "mSelfRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "mType", "", "mWaitSeconds", "messageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "presenter", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/presenter/InteractDialogPkPrecisionMatchInvitePresenter;", "sponsorId", "tagsContainerLeftWidth", "getHeight", "", "getLeftButtonView", "Landroid/view/View;", "getMatchState", "getRightButtonView", "getTitle", "getWidth", "view", "handleUpdateMessage", "", "message", "Lcom/bytedance/android/livesdk/message/model/LinkMicBattlePrecisionMatchMessage;", "loadBackground", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "onClick", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onMessage", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "onReplyFailed", "throwable", "", "onReplySucceed", "responseType", "onViewCreated", "setTag", "tag", "Lcom/bytedance/android/livesdkapi/depend/model/live/BattleRivalTag;", "setTags", "tagList", "", "updateOppoInfo", "matcher", "updateOppoStatus", NotificationCompat.CATEGORY_STATUS, "updateTime", "time", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.k, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class InteractPkPrecisionMatchInviteFragment extends InteractDialogPkPrecisionMatchInviteContract.b implements View.OnClickListener, g {

    /* renamed from: a, reason: collision with root package name */
    public static final a f5000a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private com.bytedance.ies.sdk.widgets.a f5001b;

    /* renamed from: c, reason: collision with root package name */
    private InteractDialogPkPrecisionMatchInvitePresenter f5002c;
    private int d = 1;
    private String e = "";
    private ArrayList<BattlePrecisionMatcher> f = new ArrayList<>();
    private String g;
    private long h;
    private long i;
    private int j;
    private Room k;
    private BattlePrecisionMatcher l;
    private BattlePrecisionMatcher m;
    private com.ss.ugc.live.b.a.c_.d n;
    private HashMap o;

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.InteractDialogPkPrecisionMatchInviteContract.b
    public void a() {
        HashMap hashMap = this.o;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.InteractDialogPkPrecisionMatchInviteContract.b
    public View b(int i) {
        if (this.o == null) {
            this.o = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.o.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.o.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public String getTitle() {
        return "";
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.InteractDialogPkPrecisionMatchInviteContract.b, com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InteractPkPrecisionMatchInviteFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "bitmap", "Landroid/graphics/Bitmap;", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.k$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c<T> implements Consumer<Bitmap> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f5004a;

        c(View view) {
            this.f5004a = view;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Bitmap) ZeusTransformUtils.preCheckCast(obj, Bitmap.class, "com.byted.broadcast.lite"));
        }

        public final void a(Bitmap bitmap) {
            this.f5004a.setBackground((Drawable) ZeusTransformUtils.preCheckCast(new BitmapDrawable(bitmap), Drawable.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InteractPkPrecisionMatchInviteFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.k$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d<T> implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        public static final d f5005a = new d();

        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            l.d(th, "throwable");
            th.printStackTrace();
        }
    }

    public static final /* synthetic */ void a(InteractPkPrecisionMatchInviteFragment interactPkPrecisionMatchInviteFragment, m.b bVar) {
        interactPkPrecisionMatchInviteFragment.mDialog = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
    }

    /* compiled from: InteractPkPrecisionMatchInviteFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchInviteFragment$Companion;", "", "()V", "PK_PRECISION_MATCH_INVITE_START_DIALOG_HEIGHT", "", "PK_PRECISION_MATCH_INVITE_WAITING_DIALOG_HEIGHT", "PK_PRECISION_MATCH_WAITING_WAVE_FAST_ANIM", "", "PK_PRECISION_MATCH_WAITING_WAVE_SLOW_ANIM", "TAG", "TAG_MARGIN", "TYPE_MATCH_START", "", "TYPE_MATCH_WAITING", "USER_GENDER_FEMALE", "USER_GENDER_MALE", "newInstance", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchInviteFragment;", "view", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/LinkDialogContract$View;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "type", "message", "Lcom/bytedance/android/livesdk/message/model/LinkMicBattlePrecisionMatchMessage;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.k$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final InteractPkPrecisionMatchInviteFragment a(m.b bVar, com.bytedance.ies.sdk.widgets.a aVar, int i, bt btVar) {
            User owner;
            BattlePrecisionMatch battlePrecisionMatch;
            m.b bVar2 = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
            l.d(aVar, "dataCenter");
            InteractPkPrecisionMatchInviteFragment interactPkPrecisionMatchInviteFragment = new InteractPkPrecisionMatchInviteFragment();
            interactPkPrecisionMatchInviteFragment.setPresenter((b.a) ZeusTransformUtils.preCheckCast(new InteractDialogPkPrecisionMatchInvitePresenter((InteractDialogPkPrecisionMatchInviteContract.b) ZeusTransformUtils.preCheckCast(interactPkPrecisionMatchInviteFragment, InteractDialogPkPrecisionMatchInviteContract.b.class, "com.byted.broadcast.lite")), b.a.class, "com.byted.broadcast.lite"));
            interactPkPrecisionMatchInviteFragment.f5002c = new InteractDialogPkPrecisionMatchInvitePresenter((InteractDialogPkPrecisionMatchInviteContract.b) ZeusTransformUtils.preCheckCast(interactPkPrecisionMatchInviteFragment, InteractDialogPkPrecisionMatchInviteContract.b.class, "com.byted.broadcast.lite"));
            InteractPkPrecisionMatchInviteFragment.a(interactPkPrecisionMatchInviteFragment, bVar2);
            interactPkPrecisionMatchInviteFragment.f5001b = aVar;
            interactPkPrecisionMatchInviteFragment.d = i;
            if (i == 1) {
                if (btVar != null && (battlePrecisionMatch = btVar.a) != null) {
                    String str = battlePrecisionMatch.sponsorId;
                    l.b(str, "it.sponsorId");
                    interactPkPrecisionMatchInviteFragment.e = str;
                    interactPkPrecisionMatchInviteFragment.mDataHolder.aO = battlePrecisionMatch.sponsorId;
                    interactPkPrecisionMatchInviteFragment.f.clear();
                    interactPkPrecisionMatchInviteFragment.f.addAll((Collection) ZeusTransformUtils.preCheckCast(battlePrecisionMatch.matcherList, Collection.class, "com.byted.broadcast.lite"));
                    interactPkPrecisionMatchInviteFragment.mDataHolder.aP.clear();
                    List<BattlePrecisionMatcher> list = interactPkPrecisionMatchInviteFragment.mDataHolder.aP;
                    List list2 = battlePrecisionMatch.matcherList;
                    l.b(list2, "it.matcherList");
                    list.addAll((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite"));
                    interactPkPrecisionMatchInviteFragment.g = battlePrecisionMatch.matchReason;
                    interactPkPrecisionMatchInviteFragment.mDataHolder.aR = battlePrecisionMatch.matchReason;
                    interactPkPrecisionMatchInviteFragment.h = battlePrecisionMatch.waitSeconds;
                    interactPkPrecisionMatchInviteFragment.mDataHolder.aS = battlePrecisionMatch.waitSeconds;
                    interactPkPrecisionMatchInviteFragment.i = battlePrecisionMatch.precisionMatchId;
                    interactPkPrecisionMatchInviteFragment.mDataHolder.aT = battlePrecisionMatch.precisionMatchId;
                }
            } else if (i == 2) {
                String str2 = interactPkPrecisionMatchInviteFragment.mDataHolder.aO;
                l.b(str2, "fragment.mDataHolder.precisionMatchSponsorId");
                interactPkPrecisionMatchInviteFragment.e = str2;
                interactPkPrecisionMatchInviteFragment.g = interactPkPrecisionMatchInviteFragment.mDataHolder.aR;
                interactPkPrecisionMatchInviteFragment.f.clear();
                interactPkPrecisionMatchInviteFragment.f.addAll((Collection) ZeusTransformUtils.preCheckCast(interactPkPrecisionMatchInviteFragment.mDataHolder.aP, Collection.class, "com.byted.broadcast.lite"));
                interactPkPrecisionMatchInviteFragment.h = interactPkPrecisionMatchInviteFragment.mDataHolder.aS;
                interactPkPrecisionMatchInviteFragment.i = interactPkPrecisionMatchInviteFragment.mDataHolder.aT;
            }
            com.bytedance.ies.sdk.widgets.a aVar2 = interactPkPrecisionMatchInviteFragment.f5001b;
            interactPkPrecisionMatchInviteFragment.k = aVar2 != null ? (Room) ZeusTransformUtils.preCheckCast(aVar2.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite") : null;
            if (interactPkPrecisionMatchInviteFragment.k != null) {
                Iterator it = interactPkPrecisionMatchInviteFragment.f.iterator();
                while (it.hasNext()) {
                    BattlePrecisionMatcher battlePrecisionMatcher = (BattlePrecisionMatcher) ZeusTransformUtils.preCheckCast(it.next(), BattlePrecisionMatcher.class, "com.byted.broadcast.lite");
                    String str3 = battlePrecisionMatcher.userId;
                    Room room = interactPkPrecisionMatchInviteFragment.k;
                    if (l.a(str3, (room == null || (owner = room.getOwner()) == null) ? null : owner.getId())) {
                        interactPkPrecisionMatchInviteFragment.l = battlePrecisionMatcher;
                    } else {
                        interactPkPrecisionMatchInviteFragment.m = battlePrecisionMatcher;
                        interactPkPrecisionMatchInviteFragment.mDataHolder.aQ = battlePrecisionMatcher;
                    }
                }
            }
            return interactPkPrecisionMatchInviteFragment;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        l.d(inflater, "inflater");
        return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_interact_pk_precision_match_invite, "layout", "ttlive_fragment_interact_pk_precision_match_invite"), container, false, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        User owner;
        l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        com.bytedance.ies.sdk.widgets.a aVar = this.f5001b;
        ImageModel imageModel = null;
        com.ss.ugc.live.b.a.c_.d dVar = aVar != null ? (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(aVar.e("data_message_manager"), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite") : null;
        this.n = dVar;
        if (dVar != null) {
            dVar.a(MessageType.LINK_MIC_BATTLE_PRECISION_MATCH.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
        }
        VHeadView vHeadView = (VHeadView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.self_head_view, "id", "self_head_view")), VHeadView.class, "com.byted.broadcast.lite");
        Room room = this.k;
        if (room != null && (owner = room.getOwner()) != null) {
            imageModel = owner.getAvatarThumb();
        }
        com.bytedance.android.livesdk.chatroom.utils.l.b(vHeadView, imageModel);
        BattlePrecisionMatcher battlePrecisionMatcher = this.m;
        if (battlePrecisionMatcher != null) {
            a(battlePrecisionMatcher);
            c(battlePrecisionMatcher.status);
        }
        InteractDialogPkPrecisionMatchInvitePresenter interactDialogPkPrecisionMatchInvitePresenter = this.f5002c;
        if (interactDialogPkPrecisionMatchInvitePresenter != null) {
            interactDialogPkPrecisionMatchInvitePresenter.a(this.h);
        }
        BattlePrecisionMatcher battlePrecisionMatcher2 = this.l;
        if (battlePrecisionMatcher2 != null && battlePrecisionMatcher2.status == BattlePrecisionMatcher.Status.StatusReady.ordinal()) {
            LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.ll_button, "id", "ll_button")), LinearLayout.class, "com.byted.broadcast.lite");
            l.b(linearLayout, "ll_button");
            linearLayout.setVisibility(8);
            LinearLayout linearLayout2 = (LinearLayout) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.ll_goto_settings, "id", "ll_goto_settings")), LinearLayout.class, "com.byted.broadcast.lite");
            l.b(linearLayout2, "ll_goto_settings");
            linearLayout2.setVisibility(8);
        } else {
            LinearLayout linearLayout3 = (LinearLayout) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.ll_button, "id", "ll_button")), LinearLayout.class, "com.byted.broadcast.lite");
            l.b(linearLayout3, "ll_button");
            linearLayout3.setVisibility(0);
            LinearLayout linearLayout4 = (LinearLayout) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.ll_goto_settings, "id", "ll_goto_settings")), LinearLayout.class, "com.byted.broadcast.lite");
            l.b(linearLayout4, "ll_goto_settings");
            linearLayout4.setVisibility(0);
        }
        ((TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.tv_reject, "id", "tv_reject")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.tv_accept, "id", "tv_accept")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((LinearLayout) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.ll_goto_settings, "id", "ll_goto_settings")), LinearLayout.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        this.mDialog.a(true);
        HashMap hashMap = new HashMap();
        hashMap.put("show_from", this.d == 1 ? "system" : "icon_click");
        hashMap.put("state", b());
        h.a().a("livesdk_pk_match_bell_window_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
    }

    private final void c(int i) {
        if (i == BattlePrecisionMatcher.Status.StatusRejected.ordinal()) {
            this.mDialog.dismiss();
            return;
        }
        if (i == BattlePrecisionMatcher.Status.StatusReady.ordinal()) {
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.oppo_anim, "id", "oppo_anim")), HSImageView.class, "com.byted.broadcast.lite");
            if (hSImageView != null) {
                com.bytedance.android.live.liveinteract.plantform.utils.m.a((SimpleDraweeView) ZeusTransformUtils.preCheckCast(hSImageView, SimpleDraweeView.class, "com.byted.broadcast.lite"), "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_precision_match_waiting_wave_fast.webp");
            }
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.tv_status, "id", "tv_status")), TextView.class, "com.byted.broadcast.lite");
            if (textView != null) {
                textView.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_pk_precision_match_status_accept, "drawable", "ttlive_bg_pk_precision_match_status_accept"));
            }
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.tv_status, "id", "tv_status")), TextView.class, "com.byted.broadcast.lite");
            if (textView2 != null) {
                textView2.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_precision_match_dialog_status_accept_text, "color", "ttlive_pk_precision_match_dialog_status_accept_text")));
            }
            TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.tv_status, "id", "tv_status")), TextView.class, "com.byted.broadcast.lite");
            if (textView3 != null) {
                textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_precision_match_dialog_status_accept, "string", "ttlive_interact_pk_precision_match_dialog_status_accept")), CharSequence.class, "com.byted.broadcast.lite"));
            }
            BattlePrecisionMatcher battlePrecisionMatcher = this.l;
            if (battlePrecisionMatcher == null || battlePrecisionMatcher.status != BattlePrecisionMatcher.Status.StatusReady.ordinal()) {
                return;
            }
            this.mDialog.dismiss();
            return;
        }
        HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.oppo_anim, "id", "oppo_anim")), HSImageView.class, "com.byted.broadcast.lite");
        if (hSImageView2 != null) {
            com.bytedance.android.live.liveinteract.plantform.utils.m.a((SimpleDraweeView) ZeusTransformUtils.preCheckCast(hSImageView2, SimpleDraweeView.class, "com.byted.broadcast.lite"), "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_precision_match_waiting_wave_slow.webp");
        }
        TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.tv_status, "id", "tv_status")), TextView.class, "com.byted.broadcast.lite");
        if (textView4 != null) {
            textView4.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_pk_precision_match_status_waiting, "drawable", "ttlive_bg_pk_precision_match_status_waiting"));
        }
        TextView textView5 = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.tv_status, "id", "tv_status")), TextView.class, "com.byted.broadcast.lite");
        if (textView5 != null) {
            textView5.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_precision_match_dialog_status_waiting_text, "color", "ttlive_pk_precision_match_dialog_status_waiting_text")));
        }
        TextView textView6 = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.tv_status, "id", "tv_status")), TextView.class, "com.byted.broadcast.lite");
        if (textView6 != null) {
            textView6.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_precision_match_dialog_status_waiting, "string", "ttlive_interact_pk_precision_match_dialog_status_waiting")), CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    private final void a(BattlePrecisionMatcher battlePrecisionMatcher) {
        RoomStats stats;
        VHeadView vHeadView = (VHeadView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.oppo_head_view, "id", "oppo_head_view")), VHeadView.class, "com.byted.broadcast.lite");
        Room room = battlePrecisionMatcher.room;
        l.b(room, "matcher.room");
        User owner = room.getOwner();
        l.b(owner, "matcher.room.owner");
        com.bytedance.android.livesdk.chatroom.utils.l.b(vHeadView, owner.getAvatarThumb());
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.tv_oppo_nick_name, "id", "tv_oppo_nick_name")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView, "tv_oppo_nick_name");
        Room room2 = battlePrecisionMatcher.room;
        l.b(room2, "matcher.room");
        User owner2 = room2.getOwner();
        l.b(owner2, "matcher.room.owner");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(owner2.getNickName(), CharSequence.class, "com.byted.broadcast.lite"));
        Room room3 = battlePrecisionMatcher.room;
        l.b(room3, "matcher.room");
        User owner3 = room3.getOwner();
        l.b(owner3, "matcher.room.owner");
        int gender = owner3.getGender();
        if (gender == 1) {
            ((VHeadView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.view_gender, "id", "view_gender")), VHeadView.class, "com.byted.broadcast.lite")).setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_gender_male_icon, "drawable", "ttlive_gender_male_icon"));
            VHeadView vHeadView2 = (VHeadView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.view_gender, "id", "view_gender")), VHeadView.class, "com.byted.broadcast.lite");
            l.b(vHeadView2, "view_gender");
            vHeadView2.setVisibility(0);
        } else if (gender == 2) {
            ((VHeadView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.view_gender, "id", "view_gender")), VHeadView.class, "com.byted.broadcast.lite")).setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_gender_female_icon, "drawable", "ttlive_gender_female_icon"));
            VHeadView vHeadView3 = (VHeadView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.view_gender, "id", "view_gender")), VHeadView.class, "com.byted.broadcast.lite");
            l.b(vHeadView3, "view_gender");
            vHeadView3.setVisibility(0);
        } else {
            VHeadView vHeadView4 = (VHeadView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.view_gender, "id", "view_gender")), VHeadView.class, "com.byted.broadcast.lite");
            l.b(vHeadView4, "view_gender");
            vHeadView4.setVisibility(8);
        }
        List<? extends BattleRivalTag> list = battlePrecisionMatcher.tagList;
        l.b(list, "matcher.tagList");
        a(list);
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.tv_oppo_audience_number, "id", "tv_oppo_audience_number")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView2, "tv_oppo_audience_number");
        int mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_precision_match_dialog_audience_number, "string", "ttlive_interact_pk_precision_match_dialog_audience_number");
        Room room4 = battlePrecisionMatcher.room;
        l.b(room4, "matcher.room");
        textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(mapRes, Integer.valueOf(room4.getUserCount())), CharSequence.class, "com.byted.broadcast.lite"));
        Room room5 = battlePrecisionMatcher.room;
        if (room5 == null || (stats = room5.getStats()) == null) {
            return;
        }
        String b2 = j.b(stats.getTicket());
        TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.tv_oppo_fan_ticket, "id", "tv_oppo_fan_ticket")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView3, "tv_oppo_fan_ticket");
        textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_precision_match_dialog_fan_ticket_number, "string", "ttlive_interact_pk_precision_match_dialog_fan_ticket_number"), b2), CharSequence.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.InteractDialogPkPrecisionMatchInviteContract.b
    public void a(long j) {
        if (this.mStatusViewValid) {
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.tv_accept, "id", "tv_accept")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView, "tv_accept");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_precision_match_dialog_accept, "string", "ttlive_interact_pk_precision_match_dialog_accept"), Long.valueOf(j)), CharSequence.class, "com.byted.broadcast.lite"));
            if (j == 0) {
                HashMap hashMap = new HashMap();
                hashMap.put("state", b());
                hashMap.put("click_content", "1");
                hashMap.put("is_auto_over", "1");
                BattlePrecisionMatcher battlePrecisionMatcher = this.m;
                hashMap.put("right_user_id", String.valueOf(battlePrecisionMatcher != null ? battlePrecisionMatcher.userId : null));
                h.a().a("livesdk_pk_match_bell_window_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
                this.mDialog.dismiss();
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.InteractDialogPkPrecisionMatchInviteContract.b
    public void a(int i) {
        if (i == 2) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_precision_match_dialog_click_reject, "string", "ttlive_interact_pk_precision_match_dialog_click_reject"));
            this.mDataHolder.aN = false;
            this.mDataHolder.m();
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.d.a().b();
        } else if (i == 1) {
            this.mDataHolder.aN = true;
        }
        this.mDialog.dismiss();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.InteractDialogPkPrecisionMatchInviteContract.b
    public void a(Throwable th) {
        l.d(th, "throwable");
        this.mDialog.dismiss();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public float getHeight() {
        BattlePrecisionMatcher battlePrecisionMatcher = this.l;
        return (battlePrecisionMatcher == null || battlePrecisionMatcher.status != BattlePrecisionMatcher.Status.StatusReady.ordinal()) ? 216.0f : 120.0f;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public View getLeftButtonView() {
        LayoutInflater from = LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        int mapRes = ZeusTransformUtils.mapRes(R.layout.ttlive_view_pk_precision_match_invite_left_tips, "layout", "ttlive_view_pk_precision_match_invite_left_tips");
        View view = getView();
        if (view == null) {
            throw new u("null cannot be cast to non-null type android.view.ViewGroup");
        }
        View inflate = ZeusTransformUtils.inflate(from, mapRes, (ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, "com.byted.broadcast.lite"), false, "com.byted.broadcast.lite");
        l.b(inflate, "LayoutInflater.from(cont…view as ViewGroup, false)");
        BattlePrecisionMatcher battlePrecisionMatcher = this.l;
        if (battlePrecisionMatcher != null && battlePrecisionMatcher.status == BattlePrecisionMatcher.Status.StatusReady.ordinal()) {
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_tips, "id", "tv_tips")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView, "leftView.tv_tips");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_precision_match_waiting_dialog_title, "string", "ttlive_interact_pk_precision_match_waiting_dialog_title")), CharSequence.class, "com.byted.broadcast.lite"));
        } else {
            String str = this.g;
            if (str == null) {
                str = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_precision_match_start_dialog_title_match_reason_default, "string", "ttlive_interact_pk_precision_match_start_dialog_title_match_reason_default"));
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_precision_match_start_dialog_title, "string", "ttlive_interact_pk_precision_match_start_dialog_title"), str), CharSequence.class, "com.byted.broadcast.lite"));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_precision_match_dialog_title_red, "color", "ttlive_pk_precision_match_dialog_title_red"))), 6, str.length() + 6, 33);
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_tips, "id", "tv_tips")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView2, "leftView.tv_tips");
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(spannableStringBuilder, CharSequence.class, "com.byted.broadcast.lite"));
        }
        return inflate;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public View getRightButtonView() {
        LayoutInflater from = LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        int mapRes = ZeusTransformUtils.mapRes(R.layout.ttlive_view_pk_precision_match_invite_right_tips, "layout", "ttlive_view_pk_precision_match_invite_right_tips");
        View view = getView();
        if (view == null) {
            throw new u("null cannot be cast to non-null type android.view.ViewGroup");
        }
        View inflate = ZeusTransformUtils.inflate(from, mapRes, (ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, "com.byted.broadcast.lite"), false, "com.byted.broadcast.lite");
        l.b(inflate, "LayoutInflater.from(cont…view as ViewGroup, false)");
        inflate.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        BattlePrecisionMatcher battlePrecisionMatcher = this.l;
        inflate.setVisibility((battlePrecisionMatcher == null || battlePrecisionMatcher.status != BattlePrecisionMatcher.Status.StatusReady.ordinal()) ? 8 : 0);
        return inflate;
    }

    /* compiled from: InteractPkPrecisionMatchInviteFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.k$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            HashMap hashMap = new HashMap();
            hashMap.put("state", InteractPkPrecisionMatchInviteFragment.this.b());
            hashMap.put("click_content", "0");
            hashMap.put("is_auto_over", "0");
            BattlePrecisionMatcher battlePrecisionMatcher = InteractPkPrecisionMatchInviteFragment.this.m;
            hashMap.put("right_user_id", String.valueOf(battlePrecisionMatcher != null ? battlePrecisionMatcher.userId : null));
            h.a().a("livesdk_pk_match_bell_window_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
            InteractDialogPkPrecisionMatchInvitePresenter interactDialogPkPrecisionMatchInvitePresenter = InteractPkPrecisionMatchInviteFragment.this.f5002c;
            if (interactDialogPkPrecisionMatchInvitePresenter != null) {
                interactDialogPkPrecisionMatchInvitePresenter.a(2, InteractPkPrecisionMatchInviteFragment.this.i);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view != null) {
            if (l.a(view, (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.tv_reject, "id", "tv_reject")), TextView.class, "com.byted.broadcast.lite"))) {
                HashMap hashMap = new HashMap();
                hashMap.put("state", b());
                hashMap.put("click_content", "2");
                hashMap.put("is_auto_over", "0");
                BattlePrecisionMatcher battlePrecisionMatcher = this.m;
                hashMap.put("right_user_id", String.valueOf(battlePrecisionMatcher != null ? battlePrecisionMatcher.userId : null));
                h.a().a("livesdk_pk_match_bell_window_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
                InteractDialogPkPrecisionMatchInvitePresenter interactDialogPkPrecisionMatchInvitePresenter = this.f5002c;
                if (interactDialogPkPrecisionMatchInvitePresenter != null) {
                    interactDialogPkPrecisionMatchInvitePresenter.a(2, this.i);
                    return;
                }
                return;
            }
            if (l.a(view, (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.tv_accept, "id", "tv_accept")), TextView.class, "com.byted.broadcast.lite"))) {
                HashMap hashMap2 = new HashMap();
                hashMap2.put("state", b());
                hashMap2.put("click_content", "1");
                hashMap2.put("is_auto_over", "0");
                BattlePrecisionMatcher battlePrecisionMatcher2 = this.m;
                hashMap2.put("right_user_id", String.valueOf(battlePrecisionMatcher2 != null ? battlePrecisionMatcher2.userId : null));
                h.a().a("livesdk_pk_match_bell_window_click", (Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
                this.mDataHolder.N = 3;
                InteractDialogPkPrecisionMatchInvitePresenter interactDialogPkPrecisionMatchInvitePresenter2 = this.f5002c;
                if (interactDialogPkPrecisionMatchInvitePresenter2 != null) {
                    interactDialogPkPrecisionMatchInvitePresenter2.a(1, this.i);
                    return;
                }
                return;
            }
            if (l.a(view, (LinearLayout) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.ll_goto_settings, "id", "ll_goto_settings")), LinearLayout.class, "com.byted.broadcast.lite"))) {
                InteractDialogPkPrecisionMatchInvitePresenter interactDialogPkPrecisionMatchInvitePresenter3 = this.f5002c;
                if (interactDialogPkPrecisionMatchInvitePresenter3 != null) {
                    interactDialogPkPrecisionMatchInvitePresenter3.a(2, this.i);
                }
                this.mDialog.dismiss();
                com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a a2 = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a.a(this.f5001b, (LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite")).a(false);
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                if (context == null) {
                    throw new u("null cannot be cast to non-null type android.support.v4.app.FragmentActivity");
                }
                a2.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(context, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "InteractPkPrecisionMatchInviteFragment");
            }
        }
    }

    private final void a(List<? extends BattleRivalTag> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        ((LinearLayout) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.tags_container, "id", "tags_container")), LinearLayout.class, "com.byted.broadcast.lite")).removeAllViews();
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite");
        if (collection == null || collection.isEmpty()) {
            return;
        }
        ((LinearLayout) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.tags_container, "id", "tags_container")), LinearLayout.class, "com.byted.broadcast.lite")).post((Runnable) ZeusTransformUtils.preCheckCast(new e(this, list2), Runnable.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InteractPkPrecisionMatchInviteFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.k$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InteractPkPrecisionMatchInviteFragment f5006a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f5007b;

        e(InteractPkPrecisionMatchInviteFragment interactPkPrecisionMatchInviteFragment, List list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            this.f5006a = interactPkPrecisionMatchInviteFragment;
            this.f5007b = list2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            InteractPkPrecisionMatchInviteFragment interactPkPrecisionMatchInviteFragment = this.f5006a;
            LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(interactPkPrecisionMatchInviteFragment.b(ZeusTransformUtils.mapRes(R.id.tags_container, "id", "tags_container")), LinearLayout.class, "com.byted.broadcast.lite");
            l.b(linearLayout, "tags_container");
            interactPkPrecisionMatchInviteFragment.j = interactPkPrecisionMatchInviteFragment.a((View) ZeusTransformUtils.preCheckCast(linearLayout, View.class, "com.byted.broadcast.lite"));
            Iterator it = this.f5007b.iterator();
            while (it.hasNext()) {
                this.f5006a.a((BattleRivalTag) ZeusTransformUtils.preCheckCast(it.next(), BattleRivalTag.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int a(View view) {
        if (view.getWidth() == 0) {
            view.measure(0, 0);
            return view.getMeasuredWidth();
        }
        return view.getWidth();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(BattleRivalTag battleRivalTag) {
        View findViewById;
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_item_interact_pk_user_tag, "layout", "ttlive_item_interact_pk_user_tag"), (LinearLayout) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.tags_container, "id", "tags_container")), LinearLayout.class, "com.byted.broadcast.lite"), false, "com.byted.broadcast.lite");
        l.b(inflate, "tagView");
        ImageModel imageModel = battleRivalTag.backgroundImage;
        l.b(imageModel, "tag.backgroundImage");
        a(inflate, imageModel);
        if (battleRivalTag.iconImage != null) {
            View findViewById2 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.ic_tag, "id", "ic_tag"));
            l.b(findViewById2, "tagView.findViewById<View>(R.id.ic_tag)");
            findViewById2.setVisibility(0);
            View findViewById3 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.ic_tag, "id", "ic_tag"));
            l.b(findViewById3, "tagView.findViewById(R.id.ic_tag)");
            ImageModel imageModel2 = battleRivalTag.iconImage;
            l.b(imageModel2, "tag.iconImage");
            a(findViewById3, imageModel2);
        }
        View findViewById4 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_tag, "id", "tv_tag"));
        l.b(findViewById4, "tagView.findViewById<View>(R.id.tv_tag)");
        findViewById4.setVisibility(0);
        View findViewById5 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_tag, "id", "tv_tag"));
        if (findViewById5 == null) {
            throw new u("null cannot be cast to non-null type android.widget.TextView");
        }
        ((TextView) ZeusTransformUtils.preCheckCast(findViewById5, TextView.class, "com.byted.broadcast.lite")).setText((CharSequence) ZeusTransformUtils.preCheckCast(battleRivalTag.content, CharSequence.class, "com.byted.broadcast.lite"));
        try {
            findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_tag, "id", "tv_tag"));
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (findViewById == null) {
            throw new u("null cannot be cast to non-null type android.widget.TextView");
        }
        ((TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite")).setTextColor(Color.parseColor(battleRivalTag.fontColor));
        if (a(inflate) + an.a(5.0f) < this.j) {
            ((LinearLayout) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.tags_container, "id", "tags_container")), LinearLayout.class, "com.byted.broadcast.lite")).addView(inflate);
            this.j -= a(inflate) + an.a(5.0f);
        }
    }

    private final void a(View view, ImageModel imageModel) {
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.chatroom.utils.l.a(imageModel).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).as((ObservableConverter) ZeusTransformUtils.preCheckCast(autoDispose(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new c(view), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(d.f5005a, Consumer.class, "com.byted.broadcast.lite"));
    }

    private final void a(bt btVar) {
        User owner;
        this.f.clear();
        this.f.addAll((Collection) ZeusTransformUtils.preCheckCast(btVar.a.matcherList, Collection.class, "com.byted.broadcast.lite"));
        this.mDataHolder.aP.clear();
        List<BattlePrecisionMatcher> list = this.mDataHolder.aP;
        List list2 = btVar.a.matcherList;
        l.b(list2, "message.precisionMatch.matcherList");
        list.addAll((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite"));
        if (this.k != null) {
            Iterator<BattlePrecisionMatcher> it = this.f.iterator();
            while (it.hasNext()) {
                BattlePrecisionMatcher battlePrecisionMatcher = (BattlePrecisionMatcher) ZeusTransformUtils.preCheckCast(it.next(), BattlePrecisionMatcher.class, "com.byted.broadcast.lite");
                String str = battlePrecisionMatcher.userId;
                Room room = this.k;
                if (l.a(str, (room == null || (owner = room.getOwner()) == null) ? null : owner.getId())) {
                    this.l = battlePrecisionMatcher;
                } else {
                    this.m = battlePrecisionMatcher;
                    this.mDataHolder.aQ = battlePrecisionMatcher;
                }
            }
        }
        BattlePrecisionMatcher battlePrecisionMatcher2 = this.m;
        if (battlePrecisionMatcher2 != null) {
            c(battlePrecisionMatcher2.status);
        }
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar2, bt.class)) {
            a((bt) ZeusTransformUtils.preCheckCast(bVar2, bt.class, "com.byted.broadcast.lite"));
        }
    }

    public final String b() {
        BattlePrecisionMatcher battlePrecisionMatcher;
        BattlePrecisionMatcher battlePrecisionMatcher2;
        BattlePrecisionMatcher battlePrecisionMatcher3 = this.l;
        if (battlePrecisionMatcher3 != null && battlePrecisionMatcher3.status == BattlePrecisionMatcher.Status.StatusReady.ordinal() && ((battlePrecisionMatcher2 = this.m) == null || battlePrecisionMatcher2.status != BattlePrecisionMatcher.Status.StatusReady.ordinal())) {
            return "1";
        }
        BattlePrecisionMatcher battlePrecisionMatcher4 = this.l;
        return ((battlePrecisionMatcher4 == null || battlePrecisionMatcher4.status != BattlePrecisionMatcher.Status.StatusReady.ordinal()) && (battlePrecisionMatcher = this.m) != null && battlePrecisionMatcher.status == BattlePrecisionMatcher.Status.StatusReady.ordinal()) ? "2" : "0";
    }
}
