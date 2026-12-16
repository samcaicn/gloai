package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.recharge.api.ICashExchangeDelegate;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livesdk.chatroom.event.ab;
import com.bytedance.android.livesdk.gift.model.GiftPage;
import com.bytedance.android.livesdk.gift.platform.business.config.DiamondConfig;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.GiftTabTextView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveGiftBottomWidget;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.combo.ComboBottomAnimationView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftLogUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveGiftBottomWidget extends LiveRecyclableWidget implements View.OnClickListener {
    private int a;
    private int b;
    private int c;
    private int d;
    private int e;
    private RecyclerView g;
    private b h;
    private r i;
    private TextView j;
    private HSImageView k;
    private int l;
    private View m;
    private View n;
    private boolean o;
    private View p;
    private View q;
    private boolean r;
    private boolean s;
    private int t;
    private ComboBottomAnimationView u;
    private View v;
    private TextView w;
    private TextView x;
    private ICashExchangeDelegate z;
    private final List<a> f = new ArrayList();
    private CompositeDisposable y = new CompositeDisposable();

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Throwable th) throws Exception {
    }

    public LiveGiftBottomWidget(r rVar) {
        this.i = rVar;
    }

    public void a(Object[] objArr) {
        this.g = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tab_list, "id", "tab_list")), RecyclerView.class, "com.byted.broadcast.lite");
        this.j = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.recharge_view, "id", "recharge_view")), TextView.class, "com.byted.broadcast.lite");
        this.k = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.coin_icon, "id", "coin_icon")), HSImageView.class, "com.byted.broadcast.lite");
        this.m = findViewById(ZeusTransformUtils.mapRes(R.id.charge_layout, "id", "charge_layout"));
        this.p = findViewById(ZeusTransformUtils.mapRes(R.id.start_board, "id", "start_board"));
        this.q = findViewById(ZeusTransformUtils.mapRes(R.id.end_board, "id", "end_board"));
        this.n = findViewById(ZeusTransformUtils.mapRes(R.id.recharge_arrow, "id", "recharge_arrow"));
        this.u = (ComboBottomAnimationView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.combo_bottom_animation, "id", "combo_bottom_animation")), ComboBottomAnimationView.class, "com.byted.broadcast.lite");
        this.v = findViewById(ZeusTransformUtils.mapRes(R.id.bottom_bg_view, "id", "bottom_bg_view"));
        this.w = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.income_to_coins_label, "id", "income_to_coins_label")), TextView.class, "com.byted.broadcast.lite");
        this.x = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.income_to_coins_num_tv, "id", "income_to_coins_num_tv")), TextView.class, "com.byted.broadcast.lite");
        this.a = (int) UIUtils.dip2Px(this.context, 12.0f);
        this.b = (int) UIUtils.dip2Px(this.context, 16.0f);
        this.c = (int) UIUtils.dip2Px(this.context, 18.0f);
        int dip2Px = (int) UIUtils.dip2Px(this.context, 25.0f);
        this.d = dip2Px;
        this.e = dip2Px * 2;
    }

    public void b(Object[] objArr) {
        this.h = new b();
        this.g.setItemViewCacheSize(16);
        this.g.setAdapter(this.h);
        this.g.setLayoutManager(new LinearLayoutManager(this.context, 0, false));
        a((com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e) null);
        com.bytedance.android.livesdk.gift.util.a.a("GiftListViewModel", this, new Observer() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.-$$Lambda$LiveGiftBottomWidget$CWU0r8wSHyJgzz1lGS1Pr4QRo9c
            public final void onChanged(Object obj) {
                LiveGiftBottomWidget.this.a((GiftStateMachineConfig.g) obj);
            }
        });
        com.bytedance.android.livesdk.gift.util.a.a("GiftTabViewModel", this, new Observer() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.-$$Lambda$LiveGiftBottomWidget$CWU0r8wSHyJgzz1lGS1Pr4QRo9c
            public final void onChanged(Object obj) {
                LiveGiftBottomWidget.this.a((GiftStateMachineConfig.g) obj);
            }
        });
        com.bytedance.android.livesdk.gift.util.a.a("GifDialogViewModel", this, new Observer() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.-$$Lambda$LiveGiftBottomWidget$CWU0r8wSHyJgzz1lGS1Pr4QRo9c
            public final void onChanged(Object obj) {
                LiveGiftBottomWidget.this.a((GiftStateMachineConfig.g) obj);
            }
        });
        this.m.setOnClickListener(this);
        if (!w()) {
            this.v.setVisibility(8);
        }
        if (com.bytedance.android.livesdk.utils.b.a.a(w())) {
            UIUtils.setViewVisibility(this.p, 8);
            UIUtils.setViewVisibility(this.q, 8);
        }
        this.g.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveGiftBottomWidget.1
            final int a = an.a(40.0f);

            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                if (com.bytedance.android.livesdk.utils.b.a.a(LiveGiftBottomWidget.this.w()) || !ZeusTransformUtils.instanceOf(LiveGiftBottomWidget.this.g.getLayoutManager(), LinearLayoutManager.class)) {
                    return;
                }
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) ZeusTransformUtils.preCheckCast(LiveGiftBottomWidget.this.g.getLayoutManager(), LinearLayoutManager.class, "com.byted.broadcast.lite");
                int findFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
                int findLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
                LiveGiftBottomWidget.this.p.setVisibility(findFirstCompletelyVisibleItemPosition == 0 ? 8 : 0);
                LiveGiftBottomWidget.this.q.setVisibility(findLastCompletelyVisibleItemPosition != LiveGiftBottomWidget.this.f.size() + (-1) ? 0 : 8);
            }

            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                if (com.bytedance.android.livesdk.utils.b.a.a(LiveGiftBottomWidget.this.w())) {
                    if (i == 0) {
                        if (com.bytedance.android.livesdk.utils.b.a.a(LiveGiftBottomWidget.this.w())) {
                            LiveGiftBottomWidget.this.g.setHorizontalFadingEdgeEnabled(false);
                        }
                    } else if (com.bytedance.android.livesdk.utils.b.a.a(LiveGiftBottomWidget.this.w())) {
                        LiveGiftBottomWidget.this.g.setFadingEdgeLength(this.a);
                        LiveGiftBottomWidget.this.g.setHorizontalFadingEdgeEnabled(true);
                    }
                }
            }
        });
        b();
        d();
    }

    private void b() {
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.cI.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.o = true;
        }
    }

    public void a_() {
        com.bytedance.android.livesdk.gift.util.a.a((LifecycleOwner) this);
        ComboBottomAnimationView comboBottomAnimationView = this.u;
        if (comboBottomAnimationView != null) {
            comboBottomAnimationView.a();
        }
        ICashExchangeDelegate iCashExchangeDelegate = this.z;
        if (iCashExchangeDelegate != null) {
            iCashExchangeDelegate.a();
        }
        this.y.clear();
    }

    public int getLayoutId() {
        if (com.bytedance.android.livesdk.gift.platform.core.utils.e.c()) {
            return ZeusTransformUtils.mapRes(R.layout.ttlive_base_gift_bottom_widget_top, "layout", "ttlive_base_gift_bottom_widget_top");
        }
        return ZeusTransformUtils.mapRes(R.layout.ttlive_base_gift_bottom_widget, "layout", "ttlive_base_gift_bottom_widget");
    }

    public void onResume() {
        super.onResume();
        ((IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite")).walletCenter().c();
    }

    private void a(com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e eVar) {
        IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
        long b2 = iWalletService != null ? iWalletService.walletCenter().b() : 0L;
        Log.d("test_diamonds_num", "diamonds: " + b2);
        boolean d = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d();
        this.r = false;
        if (eVar != null && eVar.k()) {
            this.j.setText(com.bytedance.android.live.core.utils.j.i(eVar.j()));
            this.j.setTextColor(ZeusTransformUtils.getResources(this.context, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_gift_bottom_diamond_color, "color", "ttlive_gift_bottom_diamond_color")));
            this.j.setTextSize(1, 14.0f);
            this.k.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_xg_coin_icon, "drawable", "ttlive_xg_coin_icon"));
            this.k.setVisibility(0);
            this.r = true;
            this.n.setVisibility(8);
        } else if (b2 <= 0 || !d) {
            this.j.setText(ZeusTransformUtils.mapRes(R.string.ttlive_title_charge, "string", "ttlive_title_charge"));
            this.j.setTextColor(ZeusTransformUtils.getResources(this.context, "com.byted.broadcast.lite").getColor(((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_BOTTOM_RECHARGE_COLOR, Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_gift_bottom_recharge_color, "color", "ttlive_gift_bottom_recharge_color"))), Integer.class, "com.byted.broadcast.lite")).intValue()));
            this.j.setTextSize(1, 14.0f);
            this.k.setVisibility(8);
            this.n.setVisibility(0);
        } else {
            this.j.setText(com.bytedance.android.live.core.utils.j.i(b2));
            this.j.setTextColor(ZeusTransformUtils.getResources(this.context, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_gift_bottom_diamond_color, "color", "ttlive_gift_bottom_diamond_color")));
            this.j.setTextSize(1, 16.0f);
            this.k.setVisibility(0);
            this.n.setVisibility(0);
            DiamondConfig diamondConfig = (DiamondConfig) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_DIALOG_DIAMOND, DiamondConfig.g()), DiamondConfig.class, "com.byted.broadcast.lite");
            if (diamondConfig.getB() == 2) {
                com.bytedance.android.livesdk.chatroom.utils.l.a((ImageView) this.k, diamondConfig.getD());
            } else if (diamondConfig.getC() != 0) {
                this.k.setImageResource(diamondConfig.getC());
            }
        }
        e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(GiftStateMachineConfig.g gVar) {
        GiftStateMachineConfig.g gVar2 = (GiftStateMachineConfig.g) ZeusTransformUtils.wrapperContextForParams(gVar, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite");
        if (gVar2 == null) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.e.b.class) || ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.e.c.class)) {
            c();
            a(((GiftStateMachineConfig.e) ZeusTransformUtils.preCheckCast(gVar2, GiftStateMachineConfig.e.class, "com.byted.broadcast.lite")).d());
        }
        if (ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.h.a.class)) {
            c();
        }
        if (ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.a.class)) {
            a((com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e) null);
        }
        if (ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.a.b.class) && this.t != ((GiftStateMachineConfig.a.b) ZeusTransformUtils.preCheckCast(gVar2, GiftStateMachineConfig.a.b.class, "com.byted.broadcast.lite")).getB()) {
            int b2 = ((GiftStateMachineConfig.a.b) ZeusTransformUtils.preCheckCast(gVar2, GiftStateMachineConfig.a.b.class, "com.byted.broadcast.lite")).getB();
            this.t = b2;
            ComboBottomAnimationView comboBottomAnimationView = this.u;
            if (comboBottomAnimationView != null) {
                comboBottomAnimationView.a(b2);
            }
        }
        if (ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.a.d.class)) {
            this.t = 0;
            ComboBottomAnimationView comboBottomAnimationView2 = this.u;
            if (comboBottomAnimationView2 != null) {
                comboBottomAnimationView2.a(0);
            }
        }
    }

    private void c() {
        List<GiftPage> g = com.bytedance.android.livesdk.gift.util.f.g();
        GiftPage h = com.bytedance.android.livesdk.gift.util.f.h();
        if (h != null && !TextUtils.isEmpty(h.eventName)) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.c.a(h.eventName, (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite"), ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        }
        int a2 = a(g, h);
        this.h.notifyDataSetChanged();
        this.g.scrollToPosition(a2);
        a((com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e) null);
    }

    private int a(List<GiftPage> list, GiftPage giftPage) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.f.clear();
        if (Lists.isEmpty(list2)) {
            a aVar = new a();
            aVar.b = 1;
            aVar.d = true;
            aVar.a = this.context.getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_gift, "string", "ttlive_live_gift"));
            this.f.add(aVar);
            return 0;
        }
        if (giftPage == null) {
            giftPage = (GiftPage) ZeusTransformUtils.preCheckCast(list2.get(0), GiftPage.class, "com.byted.broadcast.lite");
        }
        this.l = giftPage.pageType;
        Iterator it = list2.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            GiftPage giftPage2 = (GiftPage) ZeusTransformUtils.preCheckCast(it.next(), GiftPage.class, "com.byted.broadcast.lite");
            if (giftPage2 != null && giftPage2.display) {
                a aVar2 = new a();
                aVar2.a = giftPage2.pageName;
                aVar2.d = giftPage2.pageType == giftPage.pageType;
                aVar2.b = giftPage2.pageType;
                if (this.o) {
                    if (this.l == 5) {
                        com.bytedance.android.livesdk.gift.platform.core.manager.f.a().d();
                        this.o = false;
                    } else if (giftPage2.pageType == 5) {
                        aVar2.c = true;
                    }
                }
                this.f.add(aVar2);
                if (aVar2.d) {
                    i = i2;
                }
                i2++;
            }
        }
        return i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != ZeusTransformUtils.mapRes(R.id.charge_layout, "id", "charge_layout") || this.r) {
            return;
        }
        com.bytedance.android.livesdk.gift.util.a.a(new GiftStateMachineConfig.b.i(null));
    }

    private void a(boolean z) {
        if (!z || this.s) {
            return;
        }
        this.s = true;
        if (com.bytedance.android.livesdk.gift.platform.core.manager.f.a().b()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_prop_expire_toast, "string", "ttlive_live_prop_expire_toast"));
        }
        if (com.bytedance.android.livesdk.gift.platform.core.manager.f.a().c()) {
            Iterator<a> it = this.f.iterator();
            while (it.hasNext()) {
                a aVar = (a) ZeusTransformUtils.preCheckCast(it.next(), a.class, "com.byted.broadcast.lite");
                if (aVar.b == 5) {
                    aVar.c = true;
                    this.o = true;
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class b extends RecyclerView.Adapter<c> {
        private b() {
        }

        public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            a((c) ZeusTransformUtils.preCheckCast(viewHolder, c.class, "com.byted.broadcast.lite"), i);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public c onCreateViewHolder(ViewGroup viewGroup, int i) {
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(LiveGiftBottomWidget.this.context), ZeusTransformUtils.mapRes(R.layout.ttlive_gift_bottom_view_holder, "layout", "ttlive_gift_bottom_view_holder"), (ViewGroup) null, "com.byted.broadcast.lite");
            View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.gift_tab_text, "id", "gift_tab_text"));
            if (ZeusTransformUtils.instanceOf(findViewById.getLayoutParams(), ConstraintLayout.LayoutParams.class)) {
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) ZeusTransformUtils.preCheckCast(findViewById.getLayoutParams(), ConstraintLayout.LayoutParams.class, "com.byted.broadcast.lite");
                if (i == 0) {
                    a(layoutParams, LiveGiftBottomWidget.this.b, LiveGiftBottomWidget.this.a);
                    b(layoutParams, LiveGiftBottomWidget.this.c, LiveGiftBottomWidget.this.b);
                } else if (i == 1) {
                    b(layoutParams, LiveGiftBottomWidget.this.c, LiveGiftBottomWidget.this.b);
                } else if (i == 2) {
                    b(layoutParams, LiveGiftBottomWidget.this.c, LiveGiftBottomWidget.this.b);
                }
                findViewById.setLayoutParams(layoutParams);
            }
            return new c(inflate);
        }

        public void a(c cVar, int i) {
            cVar.a((a) ZeusTransformUtils.preCheckCast(LiveGiftBottomWidget.this.f.get(i), a.class, "com.byted.broadcast.lite"));
        }

        public int getItemCount() {
            return LiveGiftBottomWidget.this.f.size();
        }

        public int getItemViewType(int i) {
            if (i == 0) {
                return 0;
            }
            return i == getItemCount() - 1 ? 2 : 1;
        }

        private void a(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2) {
            if (com.bytedance.android.livesdk.gift.platform.core.utils.f.a(LiveGiftBottomWidget.this.i.j(), (ab) null)) {
                i = i2;
            }
            marginLayoutParams.leftMargin = i;
            if (Build.VERSION.SDK_INT >= 17) {
                marginLayoutParams.setMarginStart(i);
            }
        }

        private void b(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2) {
            if (com.bytedance.android.livesdk.gift.platform.core.utils.f.a(LiveGiftBottomWidget.this.i.j(), (ab) null)) {
                i = i2;
            }
            marginLayoutParams.rightMargin = i;
            if (Build.VERSION.SDK_INT >= 17) {
                marginLayoutParams.setMarginEnd(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class c extends RecyclerView.ViewHolder {
        private GiftTabTextView b;

        public c(View view) {
            super(view);
            this.b = (GiftTabTextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.gift_tab_text, "id", "gift_tab_text")), GiftTabTextView.class, "com.byted.broadcast.lite");
        }

        public void a(final a aVar) {
            if (aVar == null) {
                return;
            }
            this.b.setGravity(48);
            this.b.setText(aVar.a);
            kotlin.n nVar = (kotlin.n) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_TAB_TEXT_COLOR, new kotlin.n(Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_gift_bottom_tab_selected_color, "color", "ttlive_gift_bottom_tab_selected_color")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_gift_bottom_tab_normal_color, "color", "ttlive_gift_bottom_tab_normal_color")))), kotlin.n.class, "com.byted.broadcast.lite");
            this.b.setTextColor(ZeusTransformUtils.getResources(LiveGiftBottomWidget.this.context, "com.byted.broadcast.lite").getColor(((Integer) ZeusTransformUtils.preCheckCast(aVar.d ? nVar.a() : nVar.b(), Integer.class, "com.byted.broadcast.lite")).intValue()));
            this.b.a(aVar.c);
            this.b.setTextSize(14.0f);
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.-$$Lambda$LiveGiftBottomWidget$c$-q6BrktChUQgSg2_O0rrcjOUx3Y
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LiveGiftBottomWidget.c.this.a(aVar, view);
                }
            });
            if (aVar.c) {
                com.bytedance.android.livesdk.gift.platform.core.h.b(aVar.b);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(a aVar, View view) {
            int i = aVar.b;
            if (i == LiveGiftBottomWidget.this.l) {
                return;
            }
            com.bytedance.android.livesdk.gift.util.a.a(new GiftStateMachineConfig.b.C0119b(i, false, false, true, true));
            GiftLogUtils.a(i, "click", LiveGiftBottomWidget.this.dataCenter, LiveGiftBottomWidget.this.i.f() != null ? LiveGiftBottomWidget.this.i.f().getId() : "", LiveGiftBottomWidget.this.i.h());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class a {
        String a;
        int b;
        boolean c;
        boolean d;

        private a() {
        }
    }

    private void d() {
        if (this.w == null || this.x == null || !this.i.j() || !a((ab) null)) {
            return;
        }
        this.y.add(com.bytedance.android.livesdk.ak.a.a().a(ab.class).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.-$$Lambda$LiveGiftBottomWidget$5VBXylKGFRKd5yetGieXrIXgZjw
            public final void accept(Object obj) {
                LiveGiftBottomWidget.this.a((ab) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.-$$Lambda$LiveGiftBottomWidget$EHHvuo5l_CKwDfbOgjSNwf2q9Kk
            public final void accept(Object obj) {
                LiveGiftBottomWidget.a((Throwable) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(ab abVar) {
        ViewGroup.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.m.getLayoutParams(), ConstraintLayout.LayoutParams.class, "com.byted.broadcast.lite");
        boolean z = false;
        if (com.bytedance.android.livesdk.gift.platform.core.utils.f.a(this.i.j(), abVar)) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(this.w);
            arrayList.add(this.x);
            this.z = ((IRechargeService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite")).getCashExchangeDelegate(this.w, arrayList, this.x, f());
            this.w.setVisibility(0);
            ((ConstraintLayout.LayoutParams) layoutParams).rightMargin = this.a;
        } else {
            this.w.setVisibility(8);
            this.x.setVisibility(8);
            ((ConstraintLayout.LayoutParams) layoutParams).rightMargin = this.b;
            z = true;
        }
        this.m.setLayoutParams(layoutParams);
        e();
        return z;
    }

    private void e() {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(this.j.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
        if (com.bytedance.android.livesdk.gift.platform.core.utils.f.a(this.i.j(), (ab) null)) {
            this.n.setVisibility(8);
            marginLayoutParams.rightMargin = an.a(8.0f);
        } else {
            this.n.setVisibility(0);
            marginLayoutParams.rightMargin = an.a(20.0f);
        }
        this.j.setLayoutParams(marginLayoutParams);
    }

    private Function1<Integer, kotlin.ab> f() {
        if (this.contentView == null || this.v == null) {
            return null;
        }
        return new Function1() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.-$$Lambda$LiveGiftBottomWidget$Kmf8-EXAR5CqSqGCM10hVdvItSs
            public final Object invoke(Object obj) {
                kotlin.ab a2;
                a2 = LiveGiftBottomWidget.this.a((Integer) obj);
                return a2;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ kotlin.ab a(Integer num) {
        if (num.intValue() == 0) {
            this.contentView.getLayoutParams().height = an.a(45.0f);
            this.v.getLayoutParams().height = an.a(45.0f);
            return null;
        }
        this.contentView.getLayoutParams().height = an.a(42.0f);
        this.v.getLayoutParams().height = an.a(42.0f);
        return null;
    }
}
