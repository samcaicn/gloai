package com.bytedance.android.live.recharge.exchange;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.recharge.exchange.adapter.ExchangeInputAdapter;
import com.bytedance.android.live.recharge.exchange.adapter.ExchangeItemAdapter;
import com.bytedance.android.live.recharge.exchange.adapter.OnDealSelectedListener;
import com.bytedance.android.live.recharge.exchange.dialog.ExchangePayDialog;
import com.bytedance.android.live.recharge.exchange.dialog.ExchangePayDialogNew;
import com.bytedance.android.live.recharge.exchange.model.StateBean;
import com.bytedance.android.live.recharge.exchange.util.ExchangeUtils;
import com.bytedance.android.live.recharge.exchange.util.LiveCashExchangeLogHelper;
import com.bytedance.android.live.recharge.model.ExchangeInfo;
import com.bytedance.android.live.recharge.util.LiveRechargeUtils;
import com.bytedance.android.live.recharge.view.keyboard.LiveRechargeKeyBoardView;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdk.chatroom.ui.al;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.bh;
import com.bytedance.android.livesdkapi.depend.model.ChargeDeal;
import com.bytedance.android.livesdkapi.eventbus.HorizontalPlayEvent;
import com.bytedance.android.livesdkapi.setting.HostSettingKey;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* compiled from: CashExchangeFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 s2\u00020\u00012\u00020\u0002:\u0001sB\u0005¢\u0006\u0002\u0010\u0003J\b\u0010A\u001a\u00020BH\u0002J\b\u0010C\u001a\u00020BH\u0002J\u0012\u0010D\u001a\u00020B2\b\u0010E\u001a\u0004\u0018\u00010FH\u0016J\b\u0010G\u001a\u00020BH\u0002J\u0018\u0010H\u001a\u00020B2\u000e\u0010I\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010JH\u0002J\u0012\u0010K\u001a\u00020B2\b\u0010E\u001a\u0004\u0018\u00010FH\u0016J&\u0010L\u001a\u0004\u0018\u00010\n2\u0006\u0010M\u001a\u00020N2\b\u0010O\u001a\u0004\u0018\u00010P2\b\u0010E\u001a\u0004\u0018\u00010FH\u0016J\b\u0010Q\u001a\u00020BH\u0016J\u0010\u0010R\u001a\u00020B2\u0006\u0010S\u001a\u000206H\u0016J\b\u0010T\u001a\u00020BH\u0016J\u0017\u0010U\u001a\u00020B2\b\u0010V\u001a\u0004\u0018\u00010WH\u0002¢\u0006\u0002\u0010XJ\u0017\u0010Y\u001a\u00020B2\b\u0010V\u001a\u0004\u0018\u00010WH\u0002¢\u0006\u0002\u0010XJ\u0012\u0010Z\u001a\u00020B2\b\u0010[\u001a\u0004\u0018\u00010\\H\u0002J\b\u0010]\u001a\u00020BH\u0002J\b\u0010^\u001a\u00020BH\u0002J\u0012\u0010_\u001a\u00020B2\b\u0010`\u001a\u0004\u0018\u00010aH\u0002J\u001a\u0010b\u001a\u00020B2\u0006\u0010c\u001a\u00020\n2\b\u0010E\u001a\u0004\u0018\u00010FH\u0016J\b\u0010d\u001a\u00020BH\u0002J\b\u0010e\u001a\u00020BH\u0002J\b\u0010f\u001a\u00020\u0005H\u0002J\b\u0010g\u001a\u00020BH\u0002J\u0018\u0010h\u001a\u00020B2\u0006\u0010V\u001a\u00020W2\u0006\u0010i\u001a\u00020WH\u0002J\u0010\u0010j\u001a\u00020B2\u0006\u0010k\u001a\u00020\u0005H\u0002J\u0017\u0010l\u001a\u00020B2\b\u0010V\u001a\u0004\u0018\u00010WH\u0002¢\u0006\u0002\u0010XJ\u0012\u0010m\u001a\u00020B2\b\u0010n\u001a\u0004\u0018\u00010oH\u0002J!\u0010p\u001a\u00020B2\b\u0010V\u001a\u0004\u0018\u00010W2\b\u0010q\u001a\u0004\u0018\u00010WH\u0002¢\u0006\u0002\u0010rR\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u000106X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00109\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010:\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010;\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020=X\u0082.¢\u0006\u0002\n\u0000R\u0012\u0010>\u001a\u0004\u0018\u00010?X\u0082\u000e¢\u0006\u0004\n\u0002\u0010@¨\u0006t"}, d2 = {"Lcom/bytedance/android/live/recharge/exchange/CashExchangeFragment;", "Lcom/bytedance/android/livesdk/LiveDialogFragment;", "Lcom/bytedance/android/live/recharge/exchange/adapter/OnDealSelectedListener;", "()V", "mAuthorizationStatus", "", "Ljava/lang/Boolean;", "mAuthorizeUndoRightTipTv", "Landroid/widget/TextView;", "mBalanceContainer", "Landroid/view/View;", "mBalanceImageTip", "Landroid/widget/ImageView;", "mBalanceImageTipContainer", "mBalanceImageTipContainerNew", "mBalanceImageTipNew", "mBalanceText", "mBalanceTipsLeft", "mBalanceTipsRight", "mContentView", "mContext", "Landroid/content/Context;", "mCustomInputClearImage", "mCustomInputView", "Landroid/widget/EditText;", "mDoubi", "mExchangeInputAdapter", "Lcom/bytedance/android/live/recharge/exchange/adapter/ExchangeInputAdapter;", "mExchangeItemAdapter", "Lcom/bytedance/android/live/recharge/exchange/adapter/ExchangeItemAdapter;", "mExchangeTipDialog", "Landroid/app/Dialog;", "mInputContainer", "mKeyBoardView", "Lcom/bytedance/android/live/recharge/view/keyboard/LiveRechargeKeyBoardView;", "mLoadingStatusView", "Lcom/bytedance/android/live/uikit/recyclerview/LoadingStatusView;", "mPayButton", "Landroid/widget/Button;", "mPayDialog", "Lcom/bytedance/android/live/recharge/exchange/dialog/ExchangePayDialog;", "mPayDialogNew", "Lcom/bytedance/android/live/recharge/exchange/dialog/ExchangePayDialogNew;", "mProgressDialog", "mProtocolText", "mProtocolTextNew", "mRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "mRequestPage", "", "mRoomContext", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "mRootView", "mSelectedDeal", "Lcom/bytedance/android/livesdkapi/depend/model/ChargeDeal;", "mSetting", "mTitle", "mTitleBackView", "mTopViewBlock", "mTotalInputButton", "mViewModel", "Lcom/bytedance/android/live/recharge/exchange/ExchangeViewModel;", "recyclerViewHeight", "", "Ljava/lang/Integer;", "initEvents", "", "initViews", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onAuthorizeStatusChange", "onChargeDealsLoaded", "chargeDeals", "", "onCreate", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onCustomDealSelected", "onDealSelected", "chargeDeal", "onDestroy", "onInputDiamond", "diamond", "", "(Ljava/lang/Long;)V", "onInputDiamondDone", "onPayError", "throwable", "", "onPaySuccess", "onPaying", "onStateChange", "stateBean", "Lcom/bytedance/android/live/recharge/exchange/model/StateBean;", "onViewCreated", "view", "setupInputView", "setupProtocolView", "showAuthorityDialogIfNeed", "showCashExchangeIntroDialog", "startExchange", "givingCount", "translateKeyBoardView", "show", "updateBalanceContainerNew", "updateExchangeInfo", "info", "Lcom/bytedance/android/live/recharge/model/ExchangeInfo;", "updatePayButton", "reward", "(Ljava/lang/Long;Ljava/lang/Long;)V", "Companion", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.recharge.exchange.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CashExchangeFragment extends LiveDialogFragment implements OnDealSelectedListener {
    public static final a a = new a(null);
    private ImageView A;
    private TextView B;
    private TextView C;
    private View D;
    private View E;
    private TextView F;
    private ImageView G;
    private ExchangePayDialogNew H;
    private ExchangePayDialog I;
    private Dialog K;
    private ExchangeItemAdapter L;
    private ExchangeInputAdapter M;
    private Boolean N;
    private HashMap O;
    private ExchangeViewModel b;
    private Context c;
    private View d;
    private RoomContext f;
    private View g;
    private View h;
    private View i;
    private TextView j;
    private TextView k;
    private ImageView l;
    private View m;
    private RecyclerView n;
    private Button o;
    private View p;
    private TextView q;
    private EditText r;
    private ImageView s;
    private TextView t;
    private LiveRechargeKeyBoardView u;
    private LoadingStatusView v;
    private Dialog w;
    private ChargeDeal x;
    private TextView y;
    private ImageView z;
    private String e = "live_detail";
    private Integer J = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements View.OnClickListener {
        public static final e a = new e();

        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this.O;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public View _$_findCachedViewById(int i2) {
        if (this.O == null) {
            this.O = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.O.get(Integer.valueOf(i2)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i2);
        this.O.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "data", "", "Lcom/bytedance/android/livesdkapi/depend/model/ChargeDeal;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Observer<List<? extends ChargeDeal>> {
        b() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((List) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite"));
        }

        public final void a(List<? extends ChargeDeal> list) {
            CashExchangeFragment.a(CashExchangeFragment.this, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "state", "Lcom/bytedance/android/live/recharge/exchange/model/StateBean;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.a$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h<T> implements Observer<StateBean> {
        h() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((StateBean) ZeusTransformUtils.preCheckCast(obj, StateBean.class, "com.byted.broadcast.lite"));
        }

        public final void a(StateBean stateBean) {
            CashExchangeFragment.this.a(stateBean);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "info", "Lcom/bytedance/android/live/recharge/model/ExchangeInfo;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.a$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i<T> implements Observer<ExchangeInfo> {
        i() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((ExchangeInfo) ZeusTransformUtils.preCheckCast(obj, ExchangeInfo.class, "com.byted.broadcast.lite"));
        }

        public final void a(ExchangeInfo exchangeInfo) {
            CashExchangeFragment.this.a(exchangeInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "diamond", "", "onChanged", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.a$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j<T> implements Observer<Long> {
        j() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            CashExchangeFragment.this.b(l);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "diamond", "", "onChanged", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.a$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class k<T> implements Observer<Long> {
        k() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            CashExchangeFragment.this.c(l);
        }
    }

    public static final /* synthetic */ void a(CashExchangeFragment cashExchangeFragment, Context context) {
        cashExchangeFragment.c = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
    }

    public static final /* synthetic */ void a(CashExchangeFragment cashExchangeFragment, List list) {
        cashExchangeFragment.a((List<? extends ChargeDeal>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    public static final /* synthetic */ ExchangeViewModel d(CashExchangeFragment cashExchangeFragment) {
        ExchangeViewModel exchangeViewModel = cashExchangeFragment.b;
        if (exchangeViewModel == null) {
            kotlin.jvm.internal.l.c("mViewModel");
        }
        return exchangeViewModel;
    }

    /* compiled from: CashExchangeFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/live/recharge/exchange/CashExchangeFragment$Companion;", "", "()V", "CASH_EXCHANGE_RATE_10", "", "KEYBOARD_DONE_LABEL_WRAP", "KEYBOARD_HEIGHT", "", "newInstance", "Lcom/bytedance/android/livesdk/LiveDialogFragment;", "context", "Landroid/content/Context;", "bundle", "Landroid/os/Bundle;", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final LiveDialogFragment a(Context context, Bundle bundle) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(context2, "context");
            kotlin.jvm.internal.l.d(bundle, "bundle");
            CashExchangeFragment cashExchangeFragment = new CashExchangeFragment();
            CashExchangeFragment.a(cashExchangeFragment, context2);
            cashExchangeFragment.setArguments(bundle);
            String string = bundle.getString("KEY_REQUEST_PAGE", "live_detail");
            kotlin.jvm.internal.l.b(string, "bundle.getString(IRechar…UEST_PAGE, \"live_detail\")");
            cashExchangeFragment.e = string;
            return (LiveDialogFragment) ZeusTransformUtils.preCheckCast(cashExchangeFragment, LiveDialogFragment.class, "com.byted.broadcast.lite");
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onCreate(Bundle savedInstanceState) {
        int i2;
        String str;
        com.bytedance.live.datacontext.IMutableNonNull<Boolean> c2;
        Boolean bool;
        super.onCreate(savedInstanceState);
        com.bytedance.live.datacontext.DataContext a2 = com.bytedance.live.datacontext.DataContexts.a(RoomContext.class);
        if (!ZeusTransformUtils.instanceOf(a2, RoomContext.class)) {
            a2 = null;
        }
        RoomContext roomContext = (RoomContext) ZeusTransformUtils.preCheckCast((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast((RoomContext) ZeusTransformUtils.preCheckCast(a2, RoomContext.class, "com.byted.broadcast.lite"), com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), RoomContext.class, "com.byted.broadcast.lite");
        this.f = roomContext;
        setVertical((roomContext == null || (c2 = roomContext.c()) == null || (bool = (Boolean) ZeusTransformUtils.preCheckCast(c2.a(), Boolean.class, "com.byted.broadcast.lite")) == null) ? false : bool.booleanValue());
        if (getIsVertical()) {
            i2 = R.style.ttlive_CommonBottomDialog;
            str = "ttlive_CommonBottomDialog";
        } else {
            i2 = R.style.ttlive_CommonRightDialog;
            str = "ttlive_CommonRightDialog";
        }
        setStyle(1, ZeusTransformUtils.mapRes(i2, "style", str));
        ViewModel viewModel = ViewModelProviders.of((Fragment) ZeusTransformUtils.preCheckCast(this, Fragment.class, "com.byted.broadcast.lite")).get(ExchangeViewModel.class);
        kotlin.jvm.internal.l.b(viewModel, "ViewModelProviders.of(th…ngeViewModel::class.java)");
        this.b = (ExchangeViewModel) ZeusTransformUtils.preCheckCast(viewModel, ExchangeViewModel.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.di;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.INC…BALANCE_VISIBLE_AUTHORITY");
        this.N = (Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, "com.byted.broadcast.lite");
        if (getIsVertical()) {
            return;
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context != null) {
            ExchangeViewModel exchangeViewModel = this.b;
            if (exchangeViewModel == null) {
                kotlin.jvm.internal.l.c("mViewModel");
            }
            kotlin.jvm.internal.l.b(context, "it");
            exchangeViewModel.a(context);
        }
        com.bytedance.android.livesdk.ak.a.a().a(new HorizontalPlayEvent(1));
        setOnDismissListener(null);
        dismiss();
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.d(inflater, "inflater");
        View inflate = ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_layout_dialog_cash_exchange, "layout", "ttlive_layout_dialog_cash_exchange"), container, false, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(inflate, "inflater.inflate(R.layou…change, container, false)");
        this.d = inflate;
        if (inflate == null) {
            kotlin.jvm.internal.l.c("mRootView");
        }
        return inflate;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        getDialog().setCanceledOnTouchOutside(true);
        Dialog dialog = getDialog();
        kotlin.jvm.internal.l.b(dialog, "dialog");
        Window window = dialog.getWindow();
        if (window != null) {
            if (getIsVertical()) {
                window.setGravity(80);
                window.setLayout(-1, -2);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = an.b();
                attributes.height = an.a() - an.c();
                window.setAttributes(attributes);
                View view = getView();
                if (view != null) {
                    kotlin.jvm.internal.l.b(view, "view");
                    if (ZeusTransformUtils.instanceOf(view.getLayoutParams(), ViewGroup.MarginLayoutParams.class)) {
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if (layoutParams == null) {
                            throw new kotlin.u("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
                        marginLayoutParams.height = an.a() - an.c();
                        view.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(marginLayoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                        return;
                    }
                    return;
                }
                return;
            }
            int a2 = an.a();
            WindowManager.LayoutParams attributes2 = window.getAttributes();
            attributes2.gravity = 8388693;
            window.setLayout(a2, a2);
            window.setAttributes(attributes2);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        b();
        d();
    }

    private final void b() {
        ExchangePayDialog exchangePayDialog;
        ExchangePayDialogNew exchangePayDialogNew;
        Dialog dialog;
        View view = this.d;
        if (view == null) {
            kotlin.jvm.internal.l.c("mRootView");
        }
        this.g = view.findViewById(ZeusTransformUtils.mapRes(R.id.top_block, "id", "top_block"));
        View view2 = this.d;
        if (view2 == null) {
            kotlin.jvm.internal.l.c("mRootView");
        }
        this.h = view2.findViewById(ZeusTransformUtils.mapRes(R.id.content_view, "id", "content_view"));
        View view3 = this.d;
        if (view3 == null) {
            kotlin.jvm.internal.l.c("mRootView");
        }
        this.i = view3.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_iv_back, "id", "ttlive_iv_back"));
        View view4 = this.d;
        if (view4 == null) {
            kotlin.jvm.internal.l.c("mRootView");
        }
        this.j = (TextView) ZeusTransformUtils.preCheckCast(view4.findViewById(ZeusTransformUtils.mapRes(R.id.tv_diamond_balance, "id", "tv_diamond_balance")), TextView.class, "com.byted.broadcast.lite");
        View view5 = this.d;
        if (view5 == null) {
            kotlin.jvm.internal.l.c("mRootView");
        }
        this.k = (TextView) ZeusTransformUtils.preCheckCast(view5.findViewById(ZeusTransformUtils.mapRes(R.id.diamond_balance_tips_authorize, "id", "diamond_balance_tips_authorize")), TextView.class, "com.byted.broadcast.lite");
        View view6 = this.d;
        if (view6 == null) {
            kotlin.jvm.internal.l.c("mRootView");
        }
        this.l = (ImageView) ZeusTransformUtils.preCheckCast(view6.findViewById(ZeusTransformUtils.mapRes(R.id.iv_balance_tip, "id", "iv_balance_tip")), ImageView.class, "com.byted.broadcast.lite");
        View view7 = this.d;
        if (view7 == null) {
            kotlin.jvm.internal.l.c("mRootView");
        }
        this.m = view7.findViewById(ZeusTransformUtils.mapRes(R.id.iv_balance_tip_container, "id", "iv_balance_tip_container"));
        View view8 = this.d;
        if (view8 == null) {
            kotlin.jvm.internal.l.c("mRootView");
        }
        this.n = (RecyclerView) ZeusTransformUtils.preCheckCast(view8.findViewById(ZeusTransformUtils.mapRes(R.id.deal_list, "id", "deal_list")), RecyclerView.class, "com.byted.broadcast.lite");
        View view9 = this.d;
        if (view9 == null) {
            kotlin.jvm.internal.l.c("mRootView");
        }
        this.p = view9.findViewById(ZeusTransformUtils.mapRes(R.id.input_container, "id", "input_container"));
        View view10 = this.d;
        if (view10 == null) {
            kotlin.jvm.internal.l.c("mRootView");
        }
        this.r = (EditText) ZeusTransformUtils.preCheckCast(view10.findViewById(ZeusTransformUtils.mapRes(R.id.text_input, "id", "text_input")), EditText.class, "com.byted.broadcast.lite");
        View view11 = this.d;
        if (view11 == null) {
            kotlin.jvm.internal.l.c("mRootView");
        }
        this.q = (TextView) ZeusTransformUtils.preCheckCast(view11.findViewById(ZeusTransformUtils.mapRes(R.id.protocol_text, "id", "protocol_text")), TextView.class, "com.byted.broadcast.lite");
        View view12 = this.d;
        if (view12 == null) {
            kotlin.jvm.internal.l.c("mRootView");
        }
        this.o = (Button) ZeusTransformUtils.preCheckCast(view12.findViewById(ZeusTransformUtils.mapRes(R.id.pay_button, "id", "pay_button")), Button.class, "com.byted.broadcast.lite");
        View view13 = this.d;
        if (view13 == null) {
            kotlin.jvm.internal.l.c("mRootView");
        }
        this.s = (ImageView) ZeusTransformUtils.preCheckCast(view13.findViewById(ZeusTransformUtils.mapRes(R.id.iv_clear, "id", "iv_clear")), ImageView.class, "com.byted.broadcast.lite");
        View view14 = this.d;
        if (view14 == null) {
            kotlin.jvm.internal.l.c("mRootView");
        }
        this.t = (TextView) ZeusTransformUtils.preCheckCast(view14.findViewById(ZeusTransformUtils.mapRes(R.id.input_total, "id", "input_total")), TextView.class, "com.byted.broadcast.lite");
        View view15 = this.d;
        if (view15 == null) {
            kotlin.jvm.internal.l.c("mRootView");
        }
        this.u = (LiveRechargeKeyBoardView) ZeusTransformUtils.preCheckCast(view15.findViewById(ZeusTransformUtils.mapRes(R.id.keyboard_view, "id", "keyboard_view")), LiveRechargeKeyBoardView.class, "com.byted.broadcast.lite");
        View view16 = this.d;
        if (view16 == null) {
            kotlin.jvm.internal.l.c("mRootView");
        }
        this.v = (LoadingStatusView) ZeusTransformUtils.preCheckCast(view16.findViewById(ZeusTransformUtils.mapRes(R.id.status_view, "id", "status_view")), LoadingStatusView.class, "com.byted.broadcast.lite");
        View view17 = this.h;
        if (view17 != null) {
            view17.setTranslationY(an.a(236.0f));
        }
        View view18 = this.d;
        if (view18 == null) {
            kotlin.jvm.internal.l.c("mRootView");
        }
        this.y = (TextView) ZeusTransformUtils.preCheckCast(view18.findViewById(ZeusTransformUtils.mapRes(R.id.balance_title, "id", "balance_title")), TextView.class, "com.byted.broadcast.lite");
        View view19 = this.d;
        if (view19 == null) {
            kotlin.jvm.internal.l.c("mRootView");
        }
        this.z = (ImageView) ZeusTransformUtils.preCheckCast(view19.findViewById(ZeusTransformUtils.mapRes(R.id.balance_settings, "id", "balance_settings")), ImageView.class, "com.byted.broadcast.lite");
        View view20 = this.d;
        if (view20 == null) {
            kotlin.jvm.internal.l.c("mRootView");
        }
        this.A = (ImageView) ZeusTransformUtils.preCheckCast(view20.findViewById(ZeusTransformUtils.mapRes(R.id.input_doubi, "id", "input_doubi")), ImageView.class, "com.byted.broadcast.lite");
        View view21 = this.d;
        if (view21 == null) {
            kotlin.jvm.internal.l.c("mRootView");
        }
        this.B = (TextView) ZeusTransformUtils.preCheckCast(view21.findViewById(ZeusTransformUtils.mapRes(R.id.diamond_balance_tips_left, "id", "diamond_balance_tips_left")), TextView.class, "com.byted.broadcast.lite");
        View view22 = this.d;
        if (view22 == null) {
            kotlin.jvm.internal.l.c("mRootView");
        }
        this.C = (TextView) ZeusTransformUtils.preCheckCast(view22.findViewById(ZeusTransformUtils.mapRes(R.id.diamond_balance_tips_right, "id", "diamond_balance_tips_right")), TextView.class, "com.byted.broadcast.lite");
        View view23 = this.d;
        if (view23 == null) {
            kotlin.jvm.internal.l.c("mRootView");
        }
        this.D = view23.findViewById(ZeusTransformUtils.mapRes(R.id.iv_balance_tip_container_new, "id", "iv_balance_tip_container_new"));
        View view24 = this.d;
        if (view24 == null) {
            kotlin.jvm.internal.l.c("mRootView");
        }
        this.E = view24.findViewById(ZeusTransformUtils.mapRes(R.id.balance_container, "id", "balance_container"));
        View view25 = this.d;
        if (view25 == null) {
            kotlin.jvm.internal.l.c("mRootView");
        }
        this.F = (TextView) ZeusTransformUtils.preCheckCast(view25.findViewById(ZeusTransformUtils.mapRes(R.id.protocol_text_new, "id", "protocol_text_new")), TextView.class, "com.byted.broadcast.lite");
        View view26 = this.d;
        if (view26 == null) {
            kotlin.jvm.internal.l.c("mRootView");
        }
        this.G = (ImageView) ZeusTransformUtils.preCheckCast(view26.findViewById(ZeusTransformUtils.mapRes(R.id.iv_balance_tip_new, "id", "iv_balance_tip_new")), ImageView.class, "com.byted.broadcast.lite");
        TextView textView = this.k;
        if (textView != null) {
            textView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new r(), View.OnClickListener.class, "com.byted.broadcast.lite"));
            kotlin.ab abVar = kotlin.ab.a;
        }
        if (LiveRechargeUtils.a.d()) {
            ImageView imageView = this.z;
            if (imageView != null) {
                ay.c((View) ZeusTransformUtils.preCheckCast(imageView, View.class, "com.byted.broadcast.lite"));
                kotlin.ab abVar2 = kotlin.ab.a;
            }
            ImageView imageView2 = this.z;
            if (imageView2 != null) {
                imageView2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new s(), View.OnClickListener.class, "com.byted.broadcast.lite"));
                kotlin.ab abVar3 = kotlin.ab.a;
            }
            TextView textView2 = this.y;
            if (textView2 != null) {
                textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_title_new, "string", "ttlive_cash_exchange_title_new")), CharSequence.class, "com.byted.broadcast.lite"));
            }
            TextView textView3 = this.y;
            if (textView3 != null) {
                ay.c((View) ZeusTransformUtils.preCheckCast(textView3, View.class, "com.byted.broadcast.lite"));
                kotlin.ab abVar4 = kotlin.ab.a;
            }
            ImageView imageView3 = this.A;
            if (imageView3 != null) {
                ay.c((View) ZeusTransformUtils.preCheckCast(imageView3, View.class, "com.byted.broadcast.lite"));
                kotlin.ab abVar5 = kotlin.ab.a;
            }
            TextView textView4 = this.C;
            if (textView4 != null) {
                ay.c((View) ZeusTransformUtils.preCheckCast(textView4, View.class, "com.byted.broadcast.lite"));
                kotlin.ab abVar6 = kotlin.ab.a;
            }
            TextView textView5 = this.B;
            if (textView5 != null) {
                ay.c((View) ZeusTransformUtils.preCheckCast(textView5, View.class, "com.byted.broadcast.lite"));
                kotlin.ab abVar7 = kotlin.ab.a;
            }
            View view27 = this.D;
            if (view27 != null) {
                ay.c(view27);
                kotlin.ab abVar8 = kotlin.ab.a;
            }
            View view28 = this.E;
            if (view28 != null) {
                ay.a(view28);
                kotlin.ab abVar9 = kotlin.ab.a;
            }
            EditText editText = this.r;
            if (editText != null) {
                editText.setHint((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_custom_input_hint, "string", "ttlive_cash_exchange_custom_input_hint")), CharSequence.class, "com.byted.broadcast.lite"));
            }
        }
        if (LiveRechargeUtils.a.e()) {
            TextView textView6 = this.C;
            if (textView6 != null) {
                if (!LiveRechargeUtils.a.d()) {
                    textView6 = null;
                }
                if (textView6 != null) {
                    textView6.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new p(), View.OnClickListener.class, "com.byted.broadcast.lite"));
                    kotlin.ab abVar10 = kotlin.ab.a;
                }
            }
            ImageView imageView4 = this.z;
            if (imageView4 != null) {
                ay.c((View) ZeusTransformUtils.preCheckCast(imageView4, View.class, "com.byted.broadcast.lite"));
                kotlin.ab abVar11 = kotlin.ab.a;
            }
            ImageView imageView5 = this.z;
            if (imageView5 != null) {
                imageView5.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new t(), View.OnClickListener.class, "com.byted.broadcast.lite"));
                kotlin.ab abVar12 = kotlin.ab.a;
            }
        }
        Context context = this.c;
        if (context != null) {
            exchangePayDialog = new ExchangePayDialog(context);
            exchangePayDialog.setCancelable(false);
            exchangePayDialog.setCanceledOnTouchOutside(false);
            kotlin.ab abVar13 = kotlin.ab.a;
        } else {
            exchangePayDialog = null;
        }
        this.I = exchangePayDialog;
        Context context2 = this.c;
        if (context2 != null) {
            exchangePayDialogNew = new ExchangePayDialogNew(context2);
            exchangePayDialogNew.setCancelable(false);
            exchangePayDialogNew.setCanceledOnTouchOutside(false);
            kotlin.ab abVar14 = kotlin.ab.a;
        } else {
            exchangePayDialogNew = null;
        }
        this.H = exchangePayDialogNew;
        Context context3 = this.c;
        if (context3 != null) {
            dialog = bh.a(context3);
            dialog.setCancelable(false);
            dialog.setCanceledOnTouchOutside(false);
            kotlin.ab abVar15 = kotlin.ab.a;
        } else {
            dialog = null;
        }
        this.K = dialog;
        Context context4 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context4 != null) {
            DouyinLoadingLayout douyinLoadingLayout = new DouyinLoadingLayout(context4);
            douyinLoadingLayout.setBackgroundColor(-1);
            kotlin.ab abVar16 = kotlin.ab.a;
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(context4), ZeusTransformUtils.mapRes(R.layout.ttlive_layout_dialog_cash_exchange_error, "layout", "ttlive_layout_dialog_cash_exchange_error"), (ViewGroup) null, "com.byted.broadcast.lite");
            inflate.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new q(), View.OnClickListener.class, "com.byted.broadcast.lite"));
            kotlin.ab abVar17 = kotlin.ab.a;
            View inflate2 = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.liveuikit_view_default_empty_list, "layout", "liveuikit_view_default_empty_list"), (ViewGroup) null, "com.byted.broadcast.lite");
            if (inflate2 == null) {
                throw new kotlin.u("null cannot be cast to non-null type android.widget.TextView");
            }
            TextView textView7 = (TextView) ZeusTransformUtils.preCheckCast(inflate2, TextView.class, "com.byted.broadcast.lite");
            textView7.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_empty_text, "string", "ttlive_cash_exchange_empty_text")), CharSequence.class, "com.byted.broadcast.lite"));
            LoadingStatusView loadingStatusView = this.v;
            if (loadingStatusView != null) {
                loadingStatusView.setBuilder(LoadingStatusView.a.a(context4).a((View) ZeusTransformUtils.preCheckCast(douyinLoadingLayout, View.class, "com.byted.broadcast.lite")).c(inflate).b((View) ZeusTransformUtils.preCheckCast(textView7, View.class, "com.byted.broadcast.lite")));
                kotlin.ab abVar18 = kotlin.ab.a;
            }
        }
        f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.a$r */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class r implements View.OnClickListener {
        r() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CashExchangeFragment.this.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.a$s */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class s implements View.OnClickListener {
        s() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CashExchangeSettingDialog cashExchangeSettingDialog;
            LiveCashExchangeLogHelper.a.b(CashExchangeFragment.this.e, "exchange_diamond");
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(CashExchangeFragment.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (context != null) {
                kotlin.jvm.internal.l.b(context, "it1");
                cashExchangeSettingDialog = new CashExchangeSettingDialog(context, CashExchangeFragment.this.e);
            } else {
                cashExchangeSettingDialog = null;
            }
            if (cashExchangeSettingDialog != null) {
                cashExchangeSettingDialog.setOnDismissListener((DialogInterface.OnDismissListener) ZeusTransformUtils.preCheckCast(new DialogInterface.OnDismissListener() { // from class: com.bytedance.android.live.recharge.exchange.a.s.1
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        CashExchangeFragment.this.c();
                    }
                }, DialogInterface.OnDismissListener.class, "com.byted.broadcast.lite"));
            }
            if (cashExchangeSettingDialog != null) {
                cashExchangeSettingDialog.show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/live/recharge/exchange/CashExchangeFragment$initViews$4$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.a$p */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class p implements View.OnClickListener {
        p() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CashExchangeFragment.this.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.a$t */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class t implements View.OnClickListener {
        t() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CashExchangeSettingDialog cashExchangeSettingDialog;
            LiveCashExchangeLogHelper.a.b(CashExchangeFragment.this.e, "exchange_diamond");
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(CashExchangeFragment.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (context != null) {
                kotlin.jvm.internal.l.b(context, "it1");
                cashExchangeSettingDialog = new CashExchangeSettingDialog(context, CashExchangeFragment.this.e);
            } else {
                cashExchangeSettingDialog = null;
            }
            if (cashExchangeSettingDialog != null) {
                cashExchangeSettingDialog.setOnDismissListener((DialogInterface.OnDismissListener) ZeusTransformUtils.preCheckCast(new DialogInterface.OnDismissListener() { // from class: com.bytedance.android.live.recharge.exchange.a.t.1
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        CashExchangeFragment.this.c();
                    }
                }, DialogInterface.OnDismissListener.class, "com.byted.broadcast.lite"));
            }
            if (cashExchangeSettingDialog != null) {
                cashExchangeSettingDialog.show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/live/recharge/exchange/CashExchangeFragment$initViews$9$errorView$1$1", "com/bytedance/android/live/recharge/exchange/CashExchangeFragment$$special$$inlined$apply$lambda$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.a$q */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class q implements View.OnClickListener {
        q() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CashExchangeFragment.d(CashExchangeFragment.this).i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        EditText editText;
        kotlin.jvm.internal.l.b(com.bytedance.android.livesdk.ao.b.di, "LivePluginProperties.INC…BALANCE_VISIBLE_AUTHORITY");
        if (!kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(r0.getValue(), Boolean.class, "com.byted.broadcast.lite"), this.N)) {
            com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.di;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.INC…BALANCE_VISIBLE_AUTHORITY");
            this.N = (Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, "com.byted.broadcast.lite");
            ExchangeViewModel exchangeViewModel = this.b;
            if (exchangeViewModel == null) {
                kotlin.jvm.internal.l.c("mViewModel");
            }
            a((ExchangeInfo) ZeusTransformUtils.preCheckCast(exchangeViewModel.c().getValue(), ExchangeInfo.class, "com.byted.broadcast.lite"));
            EditText editText2 = this.r;
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(editText2 != null ? editText2.getText() : null, CharSequence.class, "com.byted.broadcast.lite")) && (editText = this.r) != null) {
                editText.setText((CharSequence) ZeusTransformUtils.preCheckCast(Editable.Factory.getInstance().newEditable((CharSequence) ZeusTransformUtils.preCheckCast("", CharSequence.class, "com.byted.broadcast.lite")), CharSequence.class, "com.byted.broadcast.lite"));
            }
            a(this.x != null ? Long.valueOf(r0.getDiamondCount()) : null, this.x != null ? Long.valueOf(r2.getRewardDiamondCount()) : null);
        }
    }

    private final void d() {
        e();
        LiveRechargeKeyBoardView liveRechargeKeyBoardView = this.u;
        if (liveRechargeKeyBoardView != null) {
            String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange, "string", "ttlive_cash_exchange"));
            kotlin.jvm.internal.l.b(a2, "ResUtil.getString(R.string.ttlive_cash_exchange)");
            liveRechargeKeyBoardView.setDoneLabel(a2);
        }
        ExchangeViewModel exchangeViewModel = this.b;
        if (exchangeViewModel == null) {
            kotlin.jvm.internal.l.c("mViewModel");
        }
        exchangeViewModel.d().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new b(), Observer.class, "com.byted.broadcast.lite"));
        ExchangeViewModel exchangeViewModel2 = this.b;
        if (exchangeViewModel2 == null) {
            kotlin.jvm.internal.l.c("mViewModel");
        }
        exchangeViewModel2.b().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new h(), Observer.class, "com.byted.broadcast.lite"));
        ExchangeViewModel exchangeViewModel3 = this.b;
        if (exchangeViewModel3 == null) {
            kotlin.jvm.internal.l.c("mViewModel");
        }
        exchangeViewModel3.c().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new i(), Observer.class, "com.byted.broadcast.lite"));
        ExchangeViewModel exchangeViewModel4 = this.b;
        if (exchangeViewModel4 == null) {
            kotlin.jvm.internal.l.c("mViewModel");
        }
        exchangeViewModel4.e().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new j(), Observer.class, "com.byted.broadcast.lite"));
        ExchangeViewModel exchangeViewModel5 = this.b;
        if (exchangeViewModel5 == null) {
            kotlin.jvm.internal.l.c("mViewModel");
        }
        exchangeViewModel5.f().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new k(), Observer.class, "com.byted.broadcast.lite"));
        ExchangeViewModel exchangeViewModel6 = this.b;
        if (exchangeViewModel6 == null) {
            kotlin.jvm.internal.l.c("mViewModel");
        }
        ExchangeInputAdapter exchangeInputAdapter = new ExchangeInputAdapter(exchangeViewModel6);
        this.M = exchangeInputAdapter;
        if (exchangeInputAdapter != null) {
            exchangeInputAdapter.a(this.u, this.r);
        }
        this.L = new ExchangeItemAdapter((OnDealSelectedListener) ZeusTransformUtils.preCheckCast(this, OnDealSelectedListener.class, "com.byted.broadcast.lite"));
        RecyclerView recyclerView = this.n;
        if (recyclerView != null) {
            recyclerView.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new GridLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 3), RecyclerView.LayoutManager.class, "com.byted.broadcast.lite"));
        }
        RecyclerView recyclerView2 = this.n;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(this.L, RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
        }
        ImageView imageView = this.s;
        if (imageView != null) {
            imageView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new l(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        View view = this.i;
        if (view != null) {
            view.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new m(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        TextView textView = this.t;
        if (textView != null) {
            textView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new n(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        ImageView imageView2 = this.l;
        if (imageView2 != null) {
            imageView2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new o(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        View view2 = this.m;
        if (view2 != null) {
            view2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        View view3 = this.D;
        if (view3 != null) {
            view3.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        View view4 = this.h;
        if (view4 != null) {
            view4.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(e.a, View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        View view5 = this.d;
        if (view5 == null) {
            kotlin.jvm.internal.l.c("mRootView");
        }
        view5.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new f(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        Button button = this.o;
        if (button != null) {
            button.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new g(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        ExchangeViewModel exchangeViewModel7 = this.b;
        if (exchangeViewModel7 == null) {
            kotlin.jvm.internal.l.c("mViewModel");
        }
        exchangeViewModel7.a(this.e);
        ExchangeViewModel exchangeViewModel8 = this.b;
        if (exchangeViewModel8 == null) {
            kotlin.jvm.internal.l.c("mViewModel");
        }
        exchangeViewModel8.h();
        ExchangeViewModel exchangeViewModel9 = this.b;
        if (exchangeViewModel9 == null) {
            kotlin.jvm.internal.l.c("mViewModel");
        }
        exchangeViewModel9.g();
        ExchangeViewModel exchangeViewModel10 = this.b;
        if (exchangeViewModel10 == null) {
            kotlin.jvm.internal.l.c("mViewModel");
        }
        exchangeViewModel10.i();
        LiveCashExchangeLogHelper.a.c(this.e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.a$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class l implements View.OnClickListener {
        l() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            EditText editText = CashExchangeFragment.this.r;
            if (editText != null) {
                editText.setText((CharSequence) ZeusTransformUtils.preCheckCast(Editable.Factory.getInstance().newEditable((CharSequence) ZeusTransformUtils.preCheckCast("", CharSequence.class, "com.byted.broadcast.lite")), CharSequence.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.a$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class m implements View.OnClickListener {
        m() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Button button;
            if (LiveRechargeUtils.a.d() && (button = CashExchangeFragment.this.o) != null && button.getVisibility() == 8) {
                CashExchangeFragment.this.a(false);
            } else {
                CashExchangeFragment.this.dismiss();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.a$n */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class n implements View.OnClickListener {
        n() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String valueOf;
            if (CashExchangeFragment.this.j()) {
                return;
            }
            EditText editText = CashExchangeFragment.this.r;
            if (editText != null) {
                Editable.Factory factory = Editable.Factory.getInstance();
                ExchangeInfo exchangeInfo = (ExchangeInfo) ZeusTransformUtils.preCheckCast(CashExchangeFragment.d(CashExchangeFragment.this).c().getValue(), ExchangeInfo.class, "com.byted.broadcast.lite");
                editText.setText((CharSequence) ZeusTransformUtils.preCheckCast(factory.newEditable((CharSequence) ((exchangeInfo == null || (valueOf = String.valueOf(exchangeInfo.getExchangeDiamond())) == null) ? ZeusTransformUtils.preCheckCast("", CharSequence.class, "com.byted.broadcast.lite") : ZeusTransformUtils.preCheckCast(valueOf, CharSequence.class, "com.byted.broadcast.lite"))), CharSequence.class, "com.byted.broadcast.lite"));
            }
            CashExchangeFragment.this.a(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.a$o */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class o implements View.OnClickListener {
        o() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CashExchangeFragment.this.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CashExchangeFragment.this.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CashExchangeFragment.this.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            View view2 = CashExchangeFragment.this.h;
            if (view2 != null) {
                if (view2.getTranslationY() <= 0) {
                    CashExchangeFragment.this.a(false);
                } else {
                    CashExchangeFragment.this.dismiss();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.a$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (CashExchangeFragment.this.x != null) {
                CashExchangeFragment.this.a(r6.getDiamondCount(), r6.getRewardDiamondCount());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.a$u */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class u implements View.OnClickListener {
        u() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (CashExchangeFragment.this.j()) {
                return;
            }
            EditText editText = CashExchangeFragment.this.r;
            if (editText != null) {
                editText.requestFocus();
            }
            CashExchangeFragment.this.a(true);
        }
    }

    private final void e() {
        EditText editText = this.r;
        if (editText != null) {
            editText.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new u(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        EditText editText2 = this.r;
        if (editText2 != null) {
            editText2.setOnFocusChangeListener((View.OnFocusChangeListener) ZeusTransformUtils.preCheckCast(new v(), View.OnFocusChangeListener.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", com.bytedance.android.livesdk.chatroom.ui.v.a, "Landroid/view/View;", "kotlin.jvm.PlatformType", "hasFocus", "", "onFocusChange"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.a$v */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class v implements View.OnFocusChangeListener {
        v() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z) {
            if (z) {
                if (CashExchangeFragment.this.j()) {
                    return;
                }
                CashExchangeFragment.this.a();
                View view2 = CashExchangeFragment.this.p;
                if (view2 != null) {
                    view2.setBackground(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_cash_exchange_panel_input_selected, "drawable", "ttlive_bg_cash_exchange_panel_input_selected")));
                }
                CashExchangeFragment.this.a(true);
                return;
            }
            View view3 = CashExchangeFragment.this.p;
            if (view3 != null) {
                view3.setBackground(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_cash_exchange_panel_input, "drawable", "ttlive_bg_cash_exchange_panel_input")));
            }
            CashExchangeFragment.this.a(false);
        }
    }

    private final void f() {
        String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_charge_present_agree, "string", "ttlive_charge_present_agree"));
        String a3 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_charge_protocal, "string", "ttlive_charge_protocal"));
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf((CharSequence) ZeusTransformUtils.preCheckCast(a2 + a3, CharSequence.class, "com.byted.broadcast.lite"));
        valueOf.setSpan(new ForegroundColorSpan(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_live_recharge_protocol_blue, "color", "ttlive_live_recharge_protocol_blue"))), a2.length(), a2.length() + a3.length(), 18);
        TextView textView = this.q;
        if (textView != null) {
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(valueOf, CharSequence.class, "com.byted.broadcast.lite"));
        }
        TextView textView2 = this.F;
        if (textView2 != null) {
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(valueOf, CharSequence.class, "com.byted.broadcast.lite"));
        }
        TextView textView3 = this.q;
        if (textView3 != null) {
            textView3.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new w(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        TextView textView4 = this.F;
        if (textView4 != null) {
            textView4.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new x(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.a$w */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class w implements View.OnClickListener {
        w() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            com.bytedance.android.livesdk.schema.interfaces.b actionHandler = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).actionHandler();
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(CashExchangeFragment.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            SettingKey<String> settingKey = LiveConfigSettingKeys.CHARGE_PROTOCOL;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.CHARGE_PROTOCOL");
            actionHandler.handle(context, (String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.a$x */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class x implements View.OnClickListener {
        x() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            com.bytedance.android.livesdk.schema.interfaces.b actionHandler = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).actionHandler();
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(CashExchangeFragment.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            SettingKey<String> settingKey = LiveConfigSettingKeys.CHARGE_PROTOCOL;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.CHARGE_PROTOCOL");
            actionHandler.handle(context, (String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_balance_tip_text, "string", "ttlive_cash_exchange_balance_tip_text"));
        if (LiveRechargeUtils.a.d()) {
            a2 = (String) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.setting.HostSettingCache.a(HostSettingKey.LIVE_SAAS_CASH_EXCHANGE_TIPS, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_balance_tip_text, "string", "ttlive_cash_exchange_balance_tip_text"))), String.class, "com.byted.broadcast.lite");
        }
        Dialog dialog = this.w;
        if (dialog != null) {
            dialog.dismiss();
        }
        Dialog dialog2 = (Dialog) ZeusTransformUtils.preCheckCast(new al.a((Context) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 1).c(ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_room_center_notice_layout, "layout", "ttlive_dialog_room_center_notice_layout")).b((CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, "com.byted.broadcast.lite")).f(17).a(true).b(true).a((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_I_know, "string", "ttlive_cash_exchange_I_know")), CharSequence.class, "com.byted.broadcast.lite"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(aa.a, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).a(), Dialog.class, "com.byted.broadcast.lite");
        this.w = dialog2;
        if (dialog2 != null) {
            dialog2.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "which", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.a$aa */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class aa implements DialogInterface.OnClickListener {
        public static final aa a = new aa();

        aa() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(StateBean stateBean) {
        Integer valueOf = stateBean != null ? Integer.valueOf(stateBean.getStatus()) : null;
        if (valueOf != null && valueOf.intValue() == 1) {
            LoadingStatusView loadingStatusView = this.v;
            if (loadingStatusView != null) {
                loadingStatusView.c();
                return;
            }
            return;
        }
        if (valueOf != null && valueOf.intValue() == 2) {
            LoadingStatusView loadingStatusView2 = this.v;
            if (loadingStatusView2 != null) {
                loadingStatusView2.a();
                return;
            }
            return;
        }
        if (valueOf != null && valueOf.intValue() == 3) {
            LoadingStatusView loadingStatusView3 = this.v;
            if (loadingStatusView3 != null) {
                loadingStatusView3.e();
                return;
            }
            return;
        }
        if (valueOf != null && valueOf.intValue() == 4) {
            h();
            return;
        }
        if (valueOf != null && valueOf.intValue() == 5) {
            i();
            return;
        }
        if (valueOf != null && valueOf.intValue() == 6) {
            a(stateBean.getMessage());
        } else if (valueOf != null && valueOf.intValue() == 8) {
            dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(ExchangeInfo exchangeInfo) {
        if (LiveRechargeUtils.a.e()) {
            com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.di;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.INC…BALANCE_VISIBLE_AUTHORITY");
            if (!((Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                TextView textView = this.C;
                if (textView != null) {
                    textView.setVisibility(LiveRechargeUtils.a.d() ? 0 : 8);
                }
                EditText editText = this.r;
                if (editText != null) {
                    editText.setHint((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_custom_input_hint, "string", "ttlive_cash_exchange_custom_input_hint")), CharSequence.class, "com.byted.broadcast.lite"));
                }
                if (LiveRechargeUtils.a.d()) {
                    TextView textView2 = this.B;
                    if (textView2 != null) {
                        textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_exchange_authority_undo_tips_left, "string", "ttlive_exchange_authority_undo_tips_left")), CharSequence.class, "com.byted.broadcast.lite"));
                    }
                    ImageView imageView = this.G;
                    if (imageView != null) {
                        imageView.setImageResource(ZeusTransformUtils.mapRes(R.drawable.cash_balance_help_iv, "drawable", "cash_balance_help_iv"));
                    }
                    TextView textView3 = this.C;
                    if (textView3 != null) {
                        textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_exchange_authority_undo_tips_right, "string", "ttlive_exchange_authority_undo_tips_right")), CharSequence.class, "com.byted.broadcast.lite"));
                    }
                    TextView textView4 = this.B;
                    if (textView4 != null) {
                        textView4.setTextColor(Color.parseColor("#57161823"));
                    }
                    TextView textView5 = this.C;
                    if (textView5 != null) {
                        textView5.setTextColor(Color.parseColor("#FE2C55"));
                        return;
                    }
                    return;
                }
                TextView textView6 = this.j;
                if (textView6 != null) {
                    textView6.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_exchange_authority_undo_tips_left, "string", "ttlive_exchange_authority_undo_tips_left")), CharSequence.class, "com.byted.broadcast.lite"));
                }
                ImageView imageView2 = this.l;
                if (imageView2 != null) {
                    imageView2.setImageResource(ZeusTransformUtils.mapRes(R.drawable.cash_balance_help_iv, "drawable", "cash_balance_help_iv"));
                }
                TextView textView7 = this.j;
                if (textView7 != null) {
                    textView7.setTextColor(Color.parseColor("#57161823"));
                }
                TextView textView8 = this.k;
                if (textView8 != null) {
                    ay.c((View) ZeusTransformUtils.preCheckCast(textView8, View.class, "com.byted.broadcast.lite"));
                }
                TextView textView9 = this.k;
                if (textView9 != null) {
                    textView9.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_exchange_authority_undo_tips_right, "string", "ttlive_exchange_authority_undo_tips_right")), CharSequence.class, "com.byted.broadcast.lite"));
                }
                TextView textView10 = this.k;
                if (textView10 != null) {
                    textView10.setTextColor(Color.parseColor("#FE2C55"));
                    return;
                }
                return;
            }
        }
        if (LiveRechargeUtils.a.d()) {
            ImageView imageView3 = this.G;
            if (imageView3 != null) {
                imageView3.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_cash_exchange_tip, "drawable", "ttlive_icon_cash_exchange_tip"));
            }
            TextView textView11 = this.B;
            if (textView11 != null) {
                textView11.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_cash_exchange_panel_balance, "color", "ttlive_cash_exchange_panel_balance")));
            }
            TextView textView12 = this.C;
            if (textView12 != null) {
                textView12.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_cash_exchange_panel_balance, "color", "ttlive_cash_exchange_panel_balance")));
            }
            TextView textView13 = this.B;
            if (textView13 != null) {
                int mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_price_money, "string", "ttlive_cash_exchange_price_money");
                Object[] objArr = new Object[1];
                objArr[0] = ExchangeUtils.a.a(exchangeInfo != null ? exchangeInfo.getExchangeBalance() : 0);
                textView13.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(mapRes, objArr), CharSequence.class, "com.byted.broadcast.lite"));
            }
            TextView textView14 = this.C;
            if (textView14 != null) {
                int mapRes2 = ZeusTransformUtils.mapRes(R.string.ttlive_max_cash_exchange, "string", "ttlive_max_cash_exchange");
                Object[] objArr2 = new Object[1];
                objArr2[0] = String.valueOf(exchangeInfo != null ? Integer.valueOf(exchangeInfo.getExchangeDiamond()) : null);
                textView14.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(mapRes2, objArr2), CharSequence.class, "com.byted.broadcast.lite"));
                return;
            }
            return;
        }
        TextView textView15 = this.j;
        if (textView15 != null) {
            int mapRes3 = ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_balance, "string", "ttlive_cash_exchange_balance");
            Object[] objArr3 = new Object[1];
            objArr3[0] = ExchangeUtils.a.a(exchangeInfo != null ? exchangeInfo.getExchangeBalance() : 0);
            textView15.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(mapRes3, objArr3), CharSequence.class, "com.byted.broadcast.lite"));
        }
        TextView textView16 = this.j;
        if (textView16 != null) {
            textView16.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_cash_exchange_panel_balance, "color", "ttlive_cash_exchange_panel_balance")));
        }
        TextView textView17 = this.k;
        if (textView17 != null) {
            ay.a((View) ZeusTransformUtils.preCheckCast(textView17, View.class, "com.byted.broadcast.lite"));
        }
        ImageView imageView4 = this.l;
        if (imageView4 != null) {
            imageView4.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_cash_exchange_tip, "drawable", "ttlive_icon_cash_exchange_tip"));
        }
        EditText editText2 = this.r;
        if (editText2 != null) {
            int mapRes4 = ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_hint, "string", "ttlive_cash_exchange_hint");
            Object[] objArr4 = new Object[1];
            objArr4[0] = exchangeInfo != null ? Integer.valueOf(exchangeInfo.getExchangeDiamond()) : 0;
            editText2.setHint((CharSequence) ZeusTransformUtils.preCheckCast(an.a(mapRes4, objArr4), CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    private final void a(Long l2) {
        if (LiveRechargeUtils.a.e()) {
            com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.di;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.INC…BALANCE_VISIBLE_AUTHORITY");
            if (!((Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                return;
            }
        }
        if (l2 == null || l2.longValue() == 0) {
            TextView textView = this.C;
            if (textView != null) {
                ay.c((View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"));
            }
            View view = this.D;
            if (view != null) {
                ay.c(view);
            }
            TextView textView2 = this.B;
            if (textView2 != null) {
                int mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_price_money, "string", "ttlive_cash_exchange_price_money");
                ExchangeUtils exchangeUtils = ExchangeUtils.a;
                com.bytedance.android.live.recharge.api.c rechargeCenter = ((IRechargeService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite")).rechargeCenter();
                kotlin.jvm.internal.l.b(rechargeCenter, "ServiceManager.getServic…        .rechargeCenter()");
                textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(mapRes, new Object[]{exchangeUtils.a(rechargeCenter.getExchangeInfo().getExchangeBalance())}), CharSequence.class, "com.byted.broadcast.lite"));
                return;
            }
            return;
        }
        TextView textView3 = this.B;
        if (textView3 != null) {
            textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_input_exchange_tip, "string", "ttlive_input_exchange_tip"), new Object[]{String.valueOf(l2.longValue() / 10)}), CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    private final void a(List<? extends ChargeDeal> list) {
        List<? extends ChargeDeal> list2;
        List list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list3 != null) {
            Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(list3, Iterable.class, "com.byted.broadcast.lite");
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
            for (Object obj : iterable) {
                int diamondCount = ((ChargeDeal) ZeusTransformUtils.preCheckCast(obj, ChargeDeal.class, "com.byted.broadcast.lite")).getDiamondCount();
                com.bytedance.android.live.recharge.api.c rechargeCenter = ((IRechargeService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite")).rechargeCenter();
                kotlin.jvm.internal.l.b(rechargeCenter, "ServiceManager.getServic…        .rechargeCenter()");
                if (diamondCount <= rechargeCenter.getExchangeInfo().getExchangeDiamond()) {
                    collection.add(obj);
                }
            }
            list2 = (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite");
        } else {
            list2 = null;
        }
        if (Lists.isEmpty(list2)) {
            LoadingStatusView loadingStatusView = this.v;
            if (loadingStatusView != null) {
                loadingStatusView.d();
            }
            RecyclerView recyclerView = this.n;
            if (recyclerView != null) {
                ay.a((View) ZeusTransformUtils.preCheckCast(recyclerView, View.class, "com.byted.broadcast.lite"));
                return;
            }
            return;
        }
        RecyclerView recyclerView2 = this.n;
        if (recyclerView2 != null) {
            ay.c((View) ZeusTransformUtils.preCheckCast(recyclerView2, View.class, "com.byted.broadcast.lite"));
        }
        if (list2 != null) {
            long id = ((ChargeDeal) ZeusTransformUtils.preCheckCast(kotlin.collections.s.g(list2), ChargeDeal.class, "com.byted.broadcast.lite")).getId();
            Iterator<? extends ChargeDeal> it = list2.iterator();
            while (it.hasNext()) {
                ChargeDeal chargeDeal = (ChargeDeal) ZeusTransformUtils.preCheckCast(it.next(), ChargeDeal.class, "com.byted.broadcast.lite");
                String describe = chargeDeal.getDescribe();
                kotlin.jvm.internal.l.b(describe, "chargedeal.describe");
                if (((CharSequence) ZeusTransformUtils.preCheckCast(describe, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                    id = chargeDeal.getId();
                }
            }
            ExchangeItemAdapter exchangeItemAdapter = this.L;
            if (exchangeItemAdapter != null) {
                exchangeItemAdapter.a(list2, id);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(long j2, long j3) {
        ExchangePayDialog exchangePayDialog;
        ExchangePayDialogNew exchangePayDialogNew;
        LiveCashExchangeLogHelper.a.a(this.e, Long.valueOf(j2));
        int i2 = (int) j2;
        if (i2 == 0) {
            au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_input_tip, "string", "ttlive_cash_exchange_input_tip")));
            return;
        }
        if (!LiveRechargeUtils.a.d()) {
            ExchangePayDialog exchangePayDialog2 = this.I;
            if (exchangePayDialog2 != null && exchangePayDialog2.isShowing() && (exchangePayDialog = this.I) != null) {
                exchangePayDialog.dismiss();
            }
            ExchangePayDialog exchangePayDialog3 = this.I;
            if (exchangePayDialog3 != null) {
                String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_pay_dialog_desc, "string", "ttlive_cash_exchange_pay_dialog_desc"), new Object[]{Integer.valueOf(i2), ((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).appName(), ExchangeUtils.a.a((int) (((float) j2) * 10.0f))});
                kotlin.jvm.internal.l.b(a2, "ResUtil.getString(R.stri…HANGE_RATE_10F).toInt()))");
                exchangePayDialog3.a(i2, a2, (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new ae(j2, j3), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new af(), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite"));
            }
            ExchangePayDialog exchangePayDialog4 = this.I;
            if (exchangePayDialog4 != null) {
                exchangePayDialog4.show();
            }
            LiveCashExchangeLogHelper.a.d(this.e);
            return;
        }
        ExchangePayDialogNew exchangePayDialogNew2 = this.H;
        if (exchangePayDialogNew2 != null && exchangePayDialogNew2.isShowing() && (exchangePayDialogNew = this.H) != null) {
            exchangePayDialogNew.dismiss();
        }
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.dh;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.SHO…GE_DIAMOND_CONFIRM_DIALOG");
        Boolean value = cVar.getValue();
        kotlin.jvm.internal.l.b(value, "LivePluginProperties.SHO…MOND_CONFIRM_DIALOG.value");
        if (!((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            LiveCashExchangeLogHelper.a.a(this.e, "confirm");
            ExchangeViewModel exchangeViewModel = this.b;
            if (exchangeViewModel == null) {
                kotlin.jvm.internal.l.c("mViewModel");
            }
            exchangeViewModel.a(j2, j3);
            return;
        }
        ExchangePayDialogNew exchangePayDialogNew3 = this.H;
        if (exchangePayDialogNew3 != null) {
            String a3 = com.bytedance.android.livesdk.utils.w.a((String) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.setting.HostSettingCache.a(HostSettingKey.LIVE_SAAS_CASH_EXCHANGE_PAY_DIALOG_TEXT, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_pay_dialog_desc_new, "string", "ttlive_cash_exchange_pay_dialog_desc_new"))), String.class, "com.byted.broadcast.lite"), new Object[]{ExchangeUtils.a.a((int) (((float) j2) * 10.0f))});
            kotlin.jvm.internal.l.b(a3, "FormatUtils.format(HostS…HANGE_RATE_10F).toInt()))");
            exchangePayDialogNew3.a(i2, a3, (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new ab(j2, j3), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new ac(), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new ad(), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        ExchangePayDialogNew exchangePayDialogNew4 = this.H;
        if (exchangePayDialogNew4 != null) {
            exchangePayDialogNew4.show();
        }
        LiveCashExchangeLogHelper.a.d(this.e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.a$ab */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class ab implements DialogInterface.OnClickListener {
        final /* synthetic */ long b;
        final /* synthetic */ long c;

        ab(long j, long j2) {
            this.b = j;
            this.c = j2;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            LiveCashExchangeLogHelper.a.a(CashExchangeFragment.this.e, "confirm");
            CashExchangeFragment.d(CashExchangeFragment.this).a(this.b, this.c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.a$ac */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class ac implements DialogInterface.OnClickListener {
        ac() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            LiveCashExchangeLogHelper.a.a(CashExchangeFragment.this.e, "cancel");
            dialogInterface2.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.a$ad */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class ad implements DialogInterface.OnClickListener {
        ad() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            LiveCashExchangeLogHelper.a.a(CashExchangeFragment.this.e, "not_remind");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.a$ae */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class ae implements DialogInterface.OnClickListener {
        final /* synthetic */ long b;
        final /* synthetic */ long c;

        ae(long j, long j2) {
            this.b = j;
            this.c = j2;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            LiveCashExchangeLogHelper.a.a(CashExchangeFragment.this.e, "confirm");
            CashExchangeFragment.d(CashExchangeFragment.this).a(this.b, this.c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.a$af */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class af implements DialogInterface.OnClickListener {
        af() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            LiveCashExchangeLogHelper.a.a(CashExchangeFragment.this.e, "cancel");
            dialogInterface2.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(Long l2) {
        String valueOf;
        ChargeDeal chargeDeal;
        if (LiveRechargeUtils.a.d()) {
            a(l2);
        }
        if (l2 != null && (chargeDeal = this.x) != null) {
            chargeDeal.setDiamondCount((int) l2.longValue());
        }
        if (l2 == null || l2.longValue() == 0) {
            ImageView imageView = this.s;
            if (imageView != null) {
                ay.a((View) ZeusTransformUtils.preCheckCast(imageView, View.class, "com.byted.broadcast.lite"));
            }
            a(l2, (Long) 0L);
            return;
        }
        long longValue = l2.longValue();
        ExchangeViewModel exchangeViewModel = this.b;
        if (exchangeViewModel == null) {
            kotlin.jvm.internal.l.c("mViewModel");
        }
        if (longValue > (((ExchangeInfo) ZeusTransformUtils.preCheckCast(exchangeViewModel.c().getValue(), ExchangeInfo.class, "com.byted.broadcast.lite")) != null ? r10.getExchangeDiamond() : 0)) {
            int mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_max_diamond, "string", "ttlive_cash_exchange_max_diamond");
            Object[] objArr = new Object[1];
            LiveRechargeUtils liveRechargeUtils = LiveRechargeUtils.a;
            ExchangeViewModel exchangeViewModel2 = this.b;
            if (exchangeViewModel2 == null) {
                kotlin.jvm.internal.l.c("mViewModel");
            }
            ExchangeInfo exchangeInfo = (ExchangeInfo) ZeusTransformUtils.preCheckCast(exchangeViewModel2.c().getValue(), ExchangeInfo.class, "com.byted.broadcast.lite");
            objArr[0] = liveRechargeUtils.a(exchangeInfo != null ? exchangeInfo.getExchangeDiamond() : 0);
            au.a(an.a(mapRes, objArr));
            EditText editText = this.r;
            if (editText != null) {
                Editable.Factory factory = Editable.Factory.getInstance();
                ExchangeViewModel exchangeViewModel3 = this.b;
                if (exchangeViewModel3 == null) {
                    kotlin.jvm.internal.l.c("mViewModel");
                }
                ExchangeInfo exchangeInfo2 = (ExchangeInfo) ZeusTransformUtils.preCheckCast(exchangeViewModel3.c().getValue(), ExchangeInfo.class, "com.byted.broadcast.lite");
                String str = "";
                if ((exchangeInfo2 != null ? exchangeInfo2.getExchangeDiamond() : 0) != -1) {
                    ExchangeViewModel exchangeViewModel4 = this.b;
                    if (exchangeViewModel4 == null) {
                        kotlin.jvm.internal.l.c("mViewModel");
                    }
                    ExchangeInfo exchangeInfo3 = (ExchangeInfo) ZeusTransformUtils.preCheckCast(exchangeViewModel4.c().getValue(), ExchangeInfo.class, "com.byted.broadcast.lite");
                    if (exchangeInfo3 != null && (valueOf = String.valueOf(exchangeInfo3.getExchangeDiamond())) != null) {
                        str = valueOf;
                    }
                }
                editText.setText((CharSequence) ZeusTransformUtils.preCheckCast(factory.newEditable((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")), CharSequence.class, "com.byted.broadcast.lite"));
            }
        }
        EditText editText2 = this.r;
        a(kotlin.e.n.d(String.valueOf(editText2 != null ? editText2.getText() : null)), (Long) 0L);
        ImageView imageView2 = this.s;
        if (imageView2 != null) {
            ay.c((View) ZeusTransformUtils.preCheckCast(imageView2, View.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(Long l2) {
        String valueOf;
        if (l2 == null || l2.longValue() == 0) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_input_tip, "string", "ttlive_cash_exchange_input_tip"));
            return;
        }
        long longValue = l2.longValue();
        ExchangeViewModel exchangeViewModel = this.b;
        if (exchangeViewModel == null) {
            kotlin.jvm.internal.l.c("mViewModel");
        }
        if (longValue > (((ExchangeInfo) ZeusTransformUtils.preCheckCast(exchangeViewModel.c().getValue(), ExchangeInfo.class, "com.byted.broadcast.lite")) != null ? r5.getExchangeDiamond() : 0)) {
            int mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_max_diamond, "string", "ttlive_cash_exchange_max_diamond");
            Object[] objArr = new Object[1];
            ExchangeViewModel exchangeViewModel2 = this.b;
            if (exchangeViewModel2 == null) {
                kotlin.jvm.internal.l.c("mViewModel");
            }
            ExchangeInfo exchangeInfo = (ExchangeInfo) ZeusTransformUtils.preCheckCast(exchangeViewModel2.c().getValue(), ExchangeInfo.class, "com.byted.broadcast.lite");
            objArr[0] = exchangeInfo != null ? Integer.valueOf(exchangeInfo.getExchangeDiamond()) : null;
            au.a(an.a(mapRes, objArr));
            EditText editText = this.r;
            if (editText != null) {
                Editable.Factory factory = Editable.Factory.getInstance();
                ExchangeViewModel exchangeViewModel3 = this.b;
                if (exchangeViewModel3 == null) {
                    kotlin.jvm.internal.l.c("mViewModel");
                }
                ExchangeInfo exchangeInfo2 = (ExchangeInfo) ZeusTransformUtils.preCheckCast(exchangeViewModel3.c().getValue(), ExchangeInfo.class, "com.byted.broadcast.lite");
                editText.setText((CharSequence) ZeusTransformUtils.preCheckCast(factory.newEditable((CharSequence) ((exchangeInfo2 == null || (valueOf = String.valueOf(exchangeInfo2.getExchangeDiamond())) == null) ? ZeusTransformUtils.preCheckCast("", CharSequence.class, "com.byted.broadcast.lite") : ZeusTransformUtils.preCheckCast(valueOf, CharSequence.class, "com.byted.broadcast.lite"))), CharSequence.class, "com.byted.broadcast.lite"));
                return;
            }
            return;
        }
        a(l2.longValue(), 0L);
    }

    private final void h() {
        Dialog dialog;
        Dialog dialog2 = this.K;
        if (dialog2 != null && dialog2.isShowing() && (dialog = this.K) != null) {
            dialog.dismiss();
        }
        Dialog dialog3 = this.K;
        if (dialog3 != null) {
            dialog3.show();
        }
    }

    private final void i() {
        ExchangeViewModel exchangeViewModel = this.b;
        if (exchangeViewModel == null) {
            kotlin.jvm.internal.l.c("mViewModel");
        }
        exchangeViewModel.h();
        Dialog dialog = this.K;
        if (dialog != null) {
            dialog.dismiss();
        }
        ExchangePayDialogNew exchangePayDialogNew = this.H;
        if (exchangePayDialogNew != null) {
            exchangePayDialogNew.dismiss();
        }
        ExchangePayDialog exchangePayDialog = this.I;
        if (exchangePayDialog != null) {
            exchangePayDialog.dismiss();
        }
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_pay_success, "string", "ttlive_cash_exchange_pay_success"));
        dismiss();
    }

    private final void a(Throwable th) {
        ExchangeViewModel exchangeViewModel = this.b;
        if (exchangeViewModel == null) {
            kotlin.jvm.internal.l.c("mViewModel");
        }
        exchangeViewModel.h();
        Dialog dialog = this.K;
        if (dialog != null) {
            dialog.dismiss();
        }
        ExchangePayDialogNew exchangePayDialogNew = this.H;
        if (exchangePayDialogNew != null) {
            exchangePayDialogNew.dismiss();
        }
        ExchangePayDialog exchangePayDialog = this.I;
        if (exchangePayDialog != null) {
            exchangePayDialog.dismiss();
        }
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.core.d.a_.class)) {
            au.a(((com.bytedance.android.live.core.d.a) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.core.d.a_.class, "com.byted.broadcast.lite")).c());
        } else {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_pay_fail, "string", "ttlive_cash_exchange_pay_fail"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z2) {
        View view;
        View view2;
        float a2 = an.a(236.0f);
        if (z2) {
            TextView textView = this.q;
            if (textView != null) {
                ay.a((View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"));
            }
            TextView textView2 = this.F;
            if (textView2 != null) {
                ay.c((View) ZeusTransformUtils.preCheckCast(textView2, View.class, "com.byted.broadcast.lite"));
            }
        } else {
            TextView textView3 = this.q;
            if (textView3 != null) {
                ay.c((View) ZeusTransformUtils.preCheckCast(textView3, View.class, "com.byted.broadcast.lite"));
            }
            TextView textView4 = this.F;
            if (textView4 != null) {
                ay.a((View) ZeusTransformUtils.preCheckCast(textView4, View.class, "com.byted.broadcast.lite"));
            }
        }
        if (z2 && (view2 = this.h) != null && view2.getTranslationY() == 0.0f) {
            return;
        }
        if (z2 || (view = this.h) == null || view.getTranslationY() != a2) {
            View view3 = this.h;
            if (view3 != null) {
                float[] fArr = new float[3];
                fArr[0] = z2 ? a2 : 0.0f;
                fArr[1] = z2 ? 0.0f : a2;
                if (z2) {
                    a2 = 0.0f;
                }
                fArr[2] = a2;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view3, "translationY", fArr);
                kotlin.jvm.internal.l.b(ofFloat, "animator");
                ofFloat.setDuration(300L);
                ofFloat.start();
            }
            if (LiveRechargeUtils.a.d() && !z2) {
                RecyclerView recyclerView = this.n;
                if (recyclerView != null) {
                    float[] fArr2 = new float[2];
                    fArr2[0] = 0.0f;
                    Float valueOf = this.J != null ? Float.valueOf(r11.intValue()) : null;
                    if (valueOf == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    fArr2[1] = valueOf.floatValue();
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(fArr2);
                    RecyclerView recyclerView2 = this.n;
                    ofFloat2.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new ah(recyclerView.getLayoutParams(), recyclerView2 != null ? Integer.valueOf(recyclerView2.getHeight()) : null, recyclerView), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
                    kotlin.jvm.internal.l.b(ofFloat2, "animator");
                    ofFloat2.setDuration(250L);
                    ofFloat2.start();
                }
                Button button = this.o;
                if (button != null) {
                    ay.c((View) ZeusTransformUtils.preCheckCast(button, View.class, "com.byted.broadcast.lite"));
                }
                ImageView imageView = this.z;
                if (imageView != null) {
                    ay.c((View) ZeusTransformUtils.preCheckCast(imageView, View.class, "com.byted.broadcast.lite"));
                }
            }
            if (LiveRechargeUtils.a.d() && z2) {
                Integer num = this.J;
                if (num != null && num.intValue() == 0) {
                    RecyclerView recyclerView3 = this.n;
                    this.J = recyclerView3 != null ? Integer.valueOf(recyclerView3.getHeight()) : null;
                }
                RecyclerView recyclerView4 = this.n;
                if (recyclerView4 != null) {
                    float[] fArr3 = new float[2];
                    fArr3[0] = 0.0f;
                    Float valueOf2 = this.J != null ? Float.valueOf(r2.intValue()) : null;
                    if (valueOf2 == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    fArr3[1] = valueOf2.floatValue();
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(fArr3);
                    ofFloat3.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new ag(recyclerView4.getLayoutParams(), recyclerView4, this), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
                    kotlin.jvm.internal.l.b(ofFloat3, "animator");
                    ofFloat3.setDuration(250L);
                    ofFloat3.start();
                }
                Button button2 = this.o;
                if (button2 != null) {
                    ay.a((View) ZeusTransformUtils.preCheckCast(button2, View.class, "com.byted.broadcast.lite"));
                }
                ImageView imageView2 = this.z;
                if (imageView2 != null) {
                    ay.a((View) ZeusTransformUtils.preCheckCast(imageView2, View.class, "com.byted.broadcast.lite"));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.a$ah */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class ah implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ ViewGroup.LayoutParams a;
        final /* synthetic */ Integer b;
        final /* synthetic */ RecyclerView c;

        ah(ViewGroup.LayoutParams layoutParams, Integer num, RecyclerView recyclerView) {
            this.a = layoutParams;
            this.b = num;
            this.c = recyclerView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            ViewGroup.LayoutParams layoutParams = this.a;
            Integer num = this.b;
            if (num == null) {
                kotlin.jvm.internal.l.a();
            }
            float intValue = num.intValue();
            kotlin.jvm.internal.l.b(valueAnimator, "it");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new kotlin.u("null cannot be cast to non-null type kotlin.Float");
            }
            layoutParams.height = (int) (intValue + ((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue());
            this.c.setLayoutParams(this.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/live/recharge/exchange/CashExchangeFragment$translateKeyBoardView$3$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.a$ag */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class ag implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ ViewGroup.LayoutParams a;
        final /* synthetic */ RecyclerView b;
        final /* synthetic */ CashExchangeFragment c;

        ag(ViewGroup.LayoutParams layoutParams, RecyclerView recyclerView, CashExchangeFragment cashExchangeFragment) {
            this.a = layoutParams;
            this.b = recyclerView;
            this.c = cashExchangeFragment;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            ViewGroup.LayoutParams layoutParams = this.a;
            Integer num = this.c.J;
            if (num == null) {
                kotlin.jvm.internal.l.a();
            }
            float intValue = num.intValue();
            kotlin.jvm.internal.l.b(valueAnimator, "it");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new kotlin.u("null cannot be cast to non-null type kotlin.Float");
            }
            layoutParams.height = (int) (intValue - ((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue());
            this.b.setLayoutParams(this.a);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        Dialog dialog = this.K;
        if (dialog != null) {
            dialog.dismiss();
        }
        ExchangePayDialogNew exchangePayDialogNew = this.H;
        if (exchangePayDialogNew != null) {
            exchangePayDialogNew.dismiss();
        }
        ExchangePayDialog exchangePayDialog = this.I;
        if (exchangePayDialog != null) {
            exchangePayDialog.dismiss();
        }
        Dialog dialog2 = this.w;
        if (dialog2 != null) {
            dialog2.dismiss();
        }
    }

    @Override // com.bytedance.android.live.recharge.exchange.adapter.OnDealSelectedListener
    public void a(ChargeDeal chargeDeal) {
        RecyclerView recyclerView;
        kotlin.jvm.internal.l.d(chargeDeal, "chargeDeal");
        Button button = this.o;
        if (button != null && button.getVisibility() == 8 && (recyclerView = this.n) != null && recyclerView.getHeight() == 0) {
            ExchangeItemAdapter exchangeItemAdapter = this.L;
            if (exchangeItemAdapter != null) {
                exchangeItemAdapter.a();
                return;
            }
            return;
        }
        this.x = chargeDeal;
        a(Long.valueOf(chargeDeal.getDiamondCount()), Long.valueOf(chargeDeal.getRewardDiamondCount()));
        EditText editText = this.r;
        if (editText != null) {
            editText.clearFocus();
        }
    }

    public void a() {
        ExchangeItemAdapter exchangeItemAdapter = this.L;
        if (exchangeItemAdapter != null) {
            exchangeItemAdapter.a();
        }
        ChargeDeal chargeDeal = new ChargeDeal();
        ExchangeViewModel exchangeViewModel = this.b;
        if (exchangeViewModel == null) {
            kotlin.jvm.internal.l.c("mViewModel");
        }
        if (exchangeViewModel.e().getValue() != null) {
            ExchangeViewModel exchangeViewModel2 = this.b;
            if (exchangeViewModel2 == null) {
                kotlin.jvm.internal.l.c("mViewModel");
            }
            Long l2 = (Long) ZeusTransformUtils.preCheckCast(exchangeViewModel2.e().getValue(), Long.class, "com.byted.broadcast.lite");
            Integer valueOf = l2 != null ? Integer.valueOf((int) l2.longValue()) : null;
            if (valueOf == null) {
                kotlin.jvm.internal.l.a();
            }
            chargeDeal.setDiamondCount(valueOf.intValue());
        }
        this.x = chargeDeal;
        ExchangeViewModel exchangeViewModel3 = this.b;
        if (exchangeViewModel3 == null) {
            kotlin.jvm.internal.l.c("mViewModel");
        }
        a((Long) ZeusTransformUtils.preCheckCast(exchangeViewModel3.e().getValue(), Long.class, "com.byted.broadcast.lite"), (Long) 0L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0027, code lost:
    
        if (((java.lang.Boolean) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r12.getValue(), java.lang.Boolean.class, "com.byted.broadcast.lite")).booleanValue() != false) goto L6;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a(java.lang.Long r11, java.lang.Long r12) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.recharge.exchange.CashExchangeFragment.a(java.lang.Long, java.lang.Long):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean j() {
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.setting.HostSettingCache.a(HostSettingKey.LIVE_EXCHANGE_AUTHORIZE_ENABLE, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.di;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.INC…BALANCE_VISIBLE_AUTHORITY");
            if (!((Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                new al.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 2).a((CharSequence) ZeusTransformUtils.preCheckCast(an.getResources().getString(ZeusTransformUtils.mapRes(R.string.ttlive_exchange_authority_title, "string", "ttlive_exchange_authority_title")), CharSequence.class, "com.byted.broadcast.lite")).b((CharSequence) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.setting.HostSettingCache.a(HostSettingKey.LIVE_EXCHANGE_AUTHORIZATION_ALERT_TEXT, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_exchange_authority_content, "string", "ttlive_exchange_authority_content"))), CharSequence.class, "com.byted.broadcast.lite")).b((CharSequence) ZeusTransformUtils.preCheckCast(an.getResources().getString(ZeusTransformUtils.mapRes(R.string.ttlive_exchange_authority_cancel, "string", "ttlive_exchange_authority_cancel")), CharSequence.class, "com.byted.broadcast.lite"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(y.a, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).c((CharSequence) ZeusTransformUtils.preCheckCast(an.getResources().getString(ZeusTransformUtils.mapRes(R.string.ttlive_exchange_authority_confirm, "string", "ttlive_exchange_authority_confirm")), CharSequence.class, "com.byted.broadcast.lite"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new z(), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).a(false).a().show();
                LiveCashExchangeLogHelper.a.b("tobsdk_livesdk_revenue_authorization_popup_show", null, null);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.a$y */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class y implements DialogInterface.OnClickListener {
        public static final y a = new y();

        y() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            LiveCashExchangeLogHelper.a.b("tobsdk_livesdk_revenue_authorization_popup_click", "cancel", null);
            dialogInterface2.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.a$z */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class z implements DialogInterface.OnClickListener {
        z() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.di;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.INC…BALANCE_VISIBLE_AUTHORITY");
            cVar.setValue(true);
            CashExchangeFragment.this.c();
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_exchange_authority_confirm_toast, "string", "ttlive_exchange_authority_confirm_toast"));
            LiveCashExchangeLogHelper.a.b("tobsdk_livesdk_revenue_authorization_popup_click", "authorization", null);
            dialogInterface2.dismiss();
        }
    }
}
