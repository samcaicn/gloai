package com.bytedance.android.livesdk.gift.doodle;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.n;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.core.utils.r;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.at;
import com.bytedance.android.livesdk.chatroom.ui.RtlViewPagerShower;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.gift.doodle.DoodleCanvasView;
import com.bytedance.android.livesdk.gift.doodle.api.DoodleGiftApi;
import com.bytedance.android.livesdk.gift.doodle.view.CustomConstraintLayout;
import com.bytedance.android.livesdk.gift.doodle.view.DoodleGiftView;
import com.bytedance.android.livesdk.gift.model.DoodleTemplate;
import com.bytedance.android.livesdk.gift.model.GiftPage;
import com.bytedance.android.livesdk.gift.model.c;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.model.u;
import com.bytedance.android.livesdk.log.model.x;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.utils.ak;
import com.bytedance.android.livesdk.utils.LiveTypeUtils;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdk.utils.k;
import com.bytedance.android.livesdk.widget.g;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.VCDCoinBean;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DoodleGiftDialogFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c extends LiveDialogFragment implements View.OnClickListener, i {
    private HSImageView A;
    private View B;
    private ImageView C;
    private HSImageView D;
    private RecyclerView E;
    private com.bytedance.android.livesdk.popup.c F;
    private com.bytedance.android.livesdk.gift.doodle.a.a G;
    private com.bytedance.android.livesdk.gift.doodle.a.c H;
    private b I;
    private boolean J;
    private boolean K;
    private int L;
    private c.a M;
    private String N;
    private int O;
    private int P;
    private int Q;
    private long R;
    private boolean S;
    private AnimatorSet T = new AnimatorSet();
    private AnimatorSet U = new AnimatorSet();
    private com.bytedance.android.livesdk.user.g<com.bytedance.android.live.base.model.user.h> V = new com.bytedance.android.livesdk.user.g<com.bytedance.android.live.base.model.user.h>() { // from class: com.bytedance.android.livesdk.gift.doodle.c.1
        public /* synthetic */ void onNext(Object obj) {
            a((com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite"));
        }

        public void a(com.bytedance.android.live.base.model.user.h hVar) {
            super.onNext((com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite"));
            IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
            if (iWalletService != null) {
                iWalletService.walletCenter().c();
            }
            c.this.g();
        }
    };
    private Activity a;
    private boolean b;
    private boolean c;
    private boolean d;
    private long e;
    private com.bytedance.ies.sdk.widgets.a f;
    private Room g;
    private User h;
    private User i;
    private View j;
    private View k;
    private View l;
    private DoodleGiftView m;
    private DoodleCanvasView n;
    private TextView o;
    private ImageView p;
    private ImageView q;
    private ImageView r;
    private RecyclerView s;
    private View t;
    private TextView u;
    private ImageView v;
    private TextView w;
    private ImageView x;
    private RtlViewPagerShower y;
    private Button z;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean C() {
        return true;
    }

    public static c a(Activity activity, User user, boolean z, boolean z2, com.bytedance.ies.sdk.widgets.a aVar, Room room, long j, String str) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        c cVar = new c();
        cVar.a = ZeusTransformUtils.wrapperContext2Activity(activity2, "com.byted.broadcast.lite");
        cVar.h = user;
        cVar.b = z;
        cVar.c = z2;
        cVar.f = aVar;
        cVar.g = room;
        cVar.e = j;
        cVar.N = str;
        cVar.d = z2 && (z || n.a(activity2));
        return cVar;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onCreate(Bundle bundle) {
        int i;
        String str;
        super.onCreate(bundle);
        if (this.d) {
            i = R.style.ttlive_gift_dialog_with_status_bar;
            str = "ttlive_gift_dialog_with_status_bar";
        } else {
            i = R.style.ttlive_gift_dialog;
            str = "ttlive_gift_dialog";
        }
        setStyle(1, ZeusTransformUtils.mapRes(i, "style", str));
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_gift_doodle, "layout", "ttlive_dialog_gift_doodle"), viewGroup, false, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onActivityCreated(Bundle bundle) {
        Dialog dialog = getDialog();
        ak.a(dialog, 1);
        dialog.setCanceledOnTouchOutside(true);
        super.onActivityCreated(bundle);
        Window window = getDialog().getWindow();
        if (window != null) {
            if (!this.c || (!this.b && !n.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")))) {
                window.addFlags(1024);
            } else {
                window.clearFlags(1024);
            }
            if (this.c) {
                window.setGravity(80);
            } else {
                window.setGravity(8388613);
            }
            window.setSoftInputMode(48);
            if (this.d) {
                window.setLayout(-1, -2);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = an.b();
                attributes.height = an.a() - an.c();
                window.setAttributes(attributes);
                if (getView() != null && ZeusTransformUtils.instanceOf(getView().getLayoutParams(), ViewGroup.MarginLayoutParams.class)) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(getView().getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
                    marginLayoutParams.height = an.a() - an.c();
                    getView().setLayoutParams(marginLayoutParams);
                }
            } else {
                window.setLayout(-1, -1);
                if (getView() != null && ZeusTransformUtils.instanceOf(getView().getLayoutParams(), ViewGroup.MarginLayoutParams.class)) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(getView().getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
                    marginLayoutParams2.height = an.a();
                    getView().setLayoutParams(marginLayoutParams2);
                }
            }
        }
        setBottomSheetSlideProcessor(new g.c() { // from class: com.bytedance.android.livesdk.gift.doodle.-$$Lambda$c$9eVQ6Cg-k1HGwqSvylchn30QxUs
            public /* synthetic */ boolean a(int i) {
                return g.c.-CC.$default$a(this, i);
            }

            public final boolean disableDragDown() {
                boolean C;
                C = c.C();
                return C;
            }
        });
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.g == null) {
            dismiss();
        } else {
            a();
            k();
        }
    }

    private void a() {
        View view = getView();
        this.j = view;
        if (view == null) {
            return;
        }
        this.k = view.findViewById(ZeusTransformUtils.mapRes(R.id.doodle_layout, "id", "doodle_layout"));
        this.l = this.j.findViewById(ZeusTransformUtils.mapRes(R.id.doodle_tip, "id", "doodle_tip"));
        this.m = (DoodleGiftView) ZeusTransformUtils.preCheckCast(this.j.findViewById(ZeusTransformUtils.mapRes(R.id.draw_doodle_gift_view, "id", "draw_doodle_gift_view")), DoodleGiftView.class, "com.byted.broadcast.lite");
        this.n = (DoodleCanvasView) ZeusTransformUtils.preCheckCast(this.j.findViewById(ZeusTransformUtils.mapRes(R.id.doodle_canvas_view, "id", "doodle_canvas_view")), DoodleCanvasView.class, "com.byted.broadcast.lite");
        this.o = (TextView) ZeusTransformUtils.preCheckCast(this.j.findViewById(ZeusTransformUtils.mapRes(R.id.tip_tv, "id", "tip_tv")), TextView.class, "com.byted.broadcast.lite");
        ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(this.j.findViewById(ZeusTransformUtils.mapRes(R.id.close_dialog, "id", "close_dialog")), ImageView.class, "com.byted.broadcast.lite");
        this.r = imageView;
        imageView.setOnClickListener(this);
        this.p = (ImageView) ZeusTransformUtils.preCheckCast(this.j.findViewById(ZeusTransformUtils.mapRes(R.id.doodle_undo, "id", "doodle_undo")), ImageView.class, "com.byted.broadcast.lite");
        this.q = (ImageView) ZeusTransformUtils.preCheckCast(this.j.findViewById(ZeusTransformUtils.mapRes(R.id.doodle_clear, "id", "doodle_clear")), ImageView.class, "com.byted.broadcast.lite");
        ImageView imageView2 = (ImageView) ZeusTransformUtils.preCheckCast(this.j.findViewById(ZeusTransformUtils.mapRes(R.id.doodle_tip_iv, "id", "doodle_tip_iv")), ImageView.class, "com.byted.broadcast.lite");
        if (d.e()) {
            imageView2.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_doodle_guide_tip_new, "drawable", "ttlive_doodle_guide_tip_new"));
        } else {
            imageView2.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_gift_doodle_tip, "drawable", "ttlive_ic_gift_doodle_tip"));
        }
        this.t = this.j.findViewById(ZeusTransformUtils.mapRes(R.id.diamond_layout, "id", "diamond_layout"));
        this.u = (TextView) ZeusTransformUtils.preCheckCast(this.j.findViewById(ZeusTransformUtils.mapRes(R.id.diamond_tv, "id", "diamond_tv")), TextView.class, "com.byted.broadcast.lite");
        ImageView imageView3 = (ImageView) ZeusTransformUtils.preCheckCast(this.j.findViewById(ZeusTransformUtils.mapRes(R.id.iv_diamond, "id", "iv_diamond")), ImageView.class, "com.byted.broadcast.lite");
        this.v = imageView3;
        l.a(imageView3, ((VCDCoinBean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_VCD_COIN_BEAN.getValue(), VCDCoinBean.class, "com.byted.broadcast.lite")).getCoinImageModel());
        this.w = (TextView) ZeusTransformUtils.preCheckCast(this.j.findViewById(ZeusTransformUtils.mapRes(R.id.recharge_tv, "id", "recharge_tv")), TextView.class, "com.byted.broadcast.lite");
        this.x = (ImageView) ZeusTransformUtils.preCheckCast(this.j.findViewById(ZeusTransformUtils.mapRes(R.id.recharge_iv, "id", "recharge_iv")), ImageView.class, "com.byted.broadcast.lite");
        this.t.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.gift.doodle.-$$Lambda$c$lNoSzG68hrYm5mBntZzAK1QtMpE
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                c.this.c(view2);
            }
        });
        this.y = (RtlViewPagerShower) ZeusTransformUtils.preCheckCast(this.j.findViewById(ZeusTransformUtils.mapRes(R.id.pager_shower, "id", "pager_shower")), RtlViewPagerShower.class, "com.byted.broadcast.lite");
        Button button = (Button) ZeusTransformUtils.preCheckCast(this.j.findViewById(ZeusTransformUtils.mapRes(R.id.gift_send, "id", "gift_send")), Button.class, "com.byted.broadcast.lite");
        this.z = button;
        button.setOnClickListener(this);
        this.s = (RecyclerView) ZeusTransformUtils.preCheckCast(this.j.findViewById(ZeusTransformUtils.mapRes(R.id.gift_list, "id", "gift_list")), RecyclerView.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.gift.doodle.a.a aVar = new com.bytedance.android.livesdk.gift.doodle.a.a(this.a);
        this.G = aVar;
        aVar.a(this);
        this.s.setAdapter(this.G);
        ViewGroup.LayoutParams layoutParams = this.s.getLayoutParams();
        this.s.setVerticalScrollBarEnabled(false);
        this.s.setVerticalFadingEdgeEnabled(false);
        layoutParams.height = -2;
        this.s.setLayoutManager(new LinearLayoutManager(this.a, 0, false));
        this.j.findViewById(ZeusTransformUtils.mapRes(R.id.divider_view, "id", "divider_view")).setVisibility(0);
        this.j.findViewById(ZeusTransformUtils.mapRes(R.id.diamond_layout_board, "id", "diamond_layout_board")).setVisibility(0);
        this.A = (HSImageView) ZeusTransformUtils.preCheckCast(this.j.findViewById(ZeusTransformUtils.mapRes(R.id.template_image, "id", "template_image")), HSImageView.class, "com.byted.broadcast.lite");
        ImageView imageView4 = (ImageView) ZeusTransformUtils.preCheckCast(this.j.findViewById(ZeusTransformUtils.mapRes(R.id.template_close_tip, "id", "template_close_tip")), ImageView.class, "com.byted.broadcast.lite");
        this.C = imageView4;
        imageView4.setOnClickListener(this);
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(this.j.findViewById(ZeusTransformUtils.mapRes(R.id.no_template, "id", "no_template")), HSImageView.class, "com.byted.broadcast.lite");
        this.D = hSImageView;
        hSImageView.setOnClickListener(this);
        this.B = this.j.findViewById(ZeusTransformUtils.mapRes(R.id.template_layout, "id", "template_layout"));
        this.E = (RecyclerView) ZeusTransformUtils.preCheckCast(this.j.findViewById(ZeusTransformUtils.mapRes(R.id.template_recycler, "id", "template_recycler")), RecyclerView.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.gift.doodle.a.c cVar = new com.bytedance.android.livesdk.gift.doodle.a.c(this.a);
        this.H = cVar;
        cVar.a(this);
        this.E.setAdapter(this.H);
        this.E.setLayoutManager(new LinearLayoutManager(this.a, 0, false));
        this.E.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.bytedance.android.livesdk.gift.doodle.c.6
            public void getItemOffsets(Rect rect, View view2, RecyclerView recyclerView, RecyclerView.State state) {
                rect.left = an.a(8.0f);
                if (recyclerView.getChildAdapterPosition(view2) == c.this.H.getItemCount() - 1) {
                    rect.right = an.a(8.0f);
                }
            }
        });
        com.bytedance.ies.sdk.widgets.a aVar2 = this.f;
        if (aVar2 != null) {
            this.i = (User) ZeusTransformUtils.preCheckCast(aVar2.b("data_user_in_room", (Object) null), User.class, "com.byted.broadcast.lite");
        }
        b();
        h();
        a(t());
        m();
        c();
        d();
        i();
        j();
        c(this.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(View view) {
        v();
    }

    private void b() {
        com.bytedance.android.livesdk.gift.platform.core.ui.a.a aVar = new com.bytedance.android.livesdk.gift.platform.core.ui.a.a() { // from class: com.bytedance.android.livesdk.gift.doodle.c.7
            @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a.a, com.bytedance.android.livesdk.gift.platform.core.ui.a.c
            public int a(RecyclerView.LayoutManager layoutManager, int i, int i2) {
                c.this.P = super.a(layoutManager, i, i2);
                c cVar = c.this;
                cVar.a(cVar.P);
                return c.this.P;
            }

            @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a.a, com.bytedance.android.livesdk.gift.platform.core.ui.a.c
            public View a(RecyclerView.LayoutManager layoutManager) {
                View a = super.a(layoutManager);
                if (a == null) {
                    return null;
                }
                c.this.P = layoutManager.getPosition(a);
                c cVar = c.this;
                cVar.a(cVar.P);
                return a;
            }
        };
        aVar.a(1).b(4);
        aVar.a(this.s);
        this.s.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.bytedance.android.livesdk.gift.doodle.c.8
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                if (i == 0) {
                    return;
                }
                c cVar = c.this;
                cVar.a(cVar.P);
                super.onScrollStateChanged(recyclerView, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        int i2 = i / 4;
        if (i2 < 0 || i2 >= this.O) {
            return;
        }
        this.Q = i2;
        this.y.a(i2);
    }

    private void c() {
        this.n.setDoodleCanvasBackground(0);
        this.n.setDrawDoodleGiftView(this.m);
        this.n.setDoodleCanvasListener(new DoodleCanvasView.a() { // from class: com.bytedance.android.livesdk.gift.doodle.c.9
            @Override // com.bytedance.android.livesdk.gift.doodle.DoodleCanvasView.a
            public void a(List<g> list, int i, int i2, int i3) {
                List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
                if (list2 == null || list2.isEmpty()) {
                    c.this.a((b) null, false);
                } else {
                    c.this.a(new b(list2, i, i2, i3), false);
                }
            }
        });
    }

    private void d() {
        a(false, a(0, 0));
        this.p.setEnabled(false);
        this.q.setEnabled(false);
        this.p.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.gift.doodle.-$$Lambda$c$e3XSFWEL2GkghocZNJDJh7a9Two
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c.this.b(view);
            }
        });
        this.q.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.gift.doodle.-$$Lambda$c$THw2vvR8zPUzfjdHW6U0jpasey8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c.this.a(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        if (this.n.c()) {
            this.n.b();
            if (Lists.isEmpty(this.n.getMoveActions())) {
                a((b) null, true);
            } else {
                a(new b(this.n.getMoveActions(), this.n.getWidth(), this.n.getHeight(), this.n.getTotalCostDiamondCount()), false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        this.n.a();
        a((b) null, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.M.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || !getIsViewValid()) {
            return;
        }
        f();
        try {
            this.F = (com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.popup.c.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).b(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_popup_doodle_template_tip, "layout", "ttlive_view_popup_doodle_template_tip"), (ViewGroup) null, "com.byted.broadcast.lite")), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).b(an.a(44.0f)), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).d(true), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).c(), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite");
        } catch (Exception e) {
            e.printStackTrace();
        }
        com.bytedance.android.livesdk.popup.c cVar = this.F;
        if (cVar != null) {
            cVar.a(this.B, 1, 3, an.a(8.0f), -an.a(6.0f));
            com.bytedance.android.livesdk.ao.b.M.setValue(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        com.bytedance.android.livesdk.popup.c cVar = this.F;
        if (cVar == null || !cVar.i()) {
            return;
        }
        this.F.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        Room room;
        if (!((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d() || (room = this.g) == null || room.getOwner() == null) {
            return;
        }
        ((ac) ZeusTransformUtils.preCheckCast(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b(), ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().c(), this.g.getId(), this.g.getOwnerUserId(), this.g.getOwnerUnionId()).map(new Function() { // from class: com.bytedance.android.livesdk.gift.doodle.-$$Lambda$c$rQrLg3aSXR0g2Wkhfa4axspCsk8
            public final Object apply(Object obj) {
                User a;
                a = c.a((com.bytedance.android.live.network.response.b) obj);
                return a;
            }
        }).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this)), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.gift.doodle.-$$Lambda$c$9WKrLZgpdYQpT3PwZRu1nIAROPk
            public final void accept(Object obj) {
                c.this.a((User) obj);
            }
        }, j.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ User a(com.bytedance.android.live.network.response.b bVar) throws Exception {
        return (User) ZeusTransformUtils.preCheckCast(bVar.data, User.class, "com.byted.broadcast.lite");
    }

    private void h() {
        User user = this.h;
        if (user == null || this.g == null || TextUtils.equals(user.getId(), this.g.getOwnerUserId())) {
            this.M = c.a.ANCHOR;
        } else {
            this.M = c.a.GUEST;
        }
        if (com.bytedance.android.livesdk.gift.util.a.b() == null || !com.bytedance.android.livesdk.gift.util.a.b().c()) {
            return;
        }
        this.M = c.a.OTHER_ANCHORS;
    }

    private void i() {
        if (ZeusTransformUtils.instanceOf(this.j, CustomConstraintLayout.class)) {
            ((CustomConstraintLayout) ZeusTransformUtils.preCheckCast(this.j, CustomConstraintLayout.class, "com.byted.broadcast.lite")).setDispatchTouchEventCallback(new Runnable() { // from class: com.bytedance.android.livesdk.gift.doodle.c.10
                @Override // java.lang.Runnable
                public void run() {
                    c.this.f();
                }
            });
        }
    }

    private void j() {
        UIUtils.setViewVisibility(this.w, 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(User user) {
        if (this.G == null || user == null) {
            return;
        }
        this.i = user;
        a(t());
        c(this.e);
    }

    private void a(List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.f> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        this.G.a(t());
        this.G.notifyDataSetChanged();
        b(list2.size());
    }

    private void b(int i) {
        int i2 = ((i - 1) / 4) + 1;
        this.O = i2;
        if (i2 == 1) {
            UIUtils.setViewVisibility(this.y, 8);
            return;
        }
        Drawable drawable = ZeusTransformUtils.getResources(this.a, "com.byted.broadcast.lite").getDrawable(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_doodle_panel_dot_normal, "drawable", "ttlive_bg_doodle_panel_dot_normal"));
        Drawable drawable2 = ZeusTransformUtils.getResources(this.a, "com.byted.broadcast.lite").getDrawable(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_doodle_panel_dot_selected, "drawable", "ttlive_bg_doodle_panel_dot_selected"));
        int a = an.a(60.0f) / this.O;
        if (ZeusTransformUtils.instanceOf(drawable, GradientDrawable.class)) {
            ((GradientDrawable) ZeusTransformUtils.preCheckCast(drawable, GradientDrawable.class, "com.byted.broadcast.lite")).setSize(a, an.a(1.0f));
            ((GradientDrawable) ZeusTransformUtils.preCheckCast(drawable2, GradientDrawable.class, "com.byted.broadcast.lite")).setSize(a, an.a(1.0f));
        }
        this.y.setMargin(0);
        this.y.a(drawable, drawable2);
        this.y.a(this.O, this.Q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(b bVar, boolean z) {
        if (bVar != null && !bVar.a().isEmpty()) {
            boolean z2 = this.I == null || bVar.d() > this.I.d();
            this.S = true;
            this.I = bVar;
            this.p.setEnabled(true);
            this.q.setEnabled(true);
            UIUtils.setViewVisibility(this.l, 8);
            int size = bVar.a().size();
            a(size >= ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.config.ak.E.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue(), a(size, bVar.d()));
            if (z2) {
                o();
                return;
            }
            return;
        }
        this.I = null;
        this.S = false;
        this.p.setEnabled(false);
        this.q.setEnabled(false);
        a(false, a(0, 0));
        if (z) {
            n();
            com.bytedance.android.livesdk.gift.doodle.a.c cVar = this.H;
            if (cVar != null && cVar.b() == null) {
                a(true);
            }
        }
        if (this.J) {
            return;
        }
        UIUtils.setViewVisibility(this.l, 0);
    }

    private CharSequence a(int i, int i2) {
        if (i < ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.config.ak.E.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue()) {
            return r.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_gift_doodle_not_enough, "string", "ttlive_gift_doodle_not_enough")), new Object[]{com.bytedance.android.livesdk.config.ak.E.getValue()});
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(String.valueOf(i2));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_doodle_panel_tip_diamond, "color", "ttlive_doodle_panel_tip_diamond"))), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.insert(0, (CharSequence) an.a(ZeusTransformUtils.mapRes(R.string.ttlive_doodle_gift_need_diamond, "string", "ttlive_doodle_gift_need_diamond")));
        spannableStringBuilder.append((CharSequence) "抖币");
        return spannableStringBuilder;
    }

    private void a(boolean z, CharSequence charSequence) {
        this.o.setText((CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite"));
        if (z) {
            this.z.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_white, "color", "ttlive_white")));
            this.z.setBackground(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_doodle_gift_send_btn, "drawable", "ttlive_bg_doodle_gift_send_btn")));
        } else {
            this.z.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_color_white_5, "color", "ttlive_color_white_5")));
            this.z.setBackground(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_doodle_gift_send_btn_grey, "drawable", "ttlive_bg_doodle_gift_send_btn_grey")));
        }
    }

    private void k() {
        IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
        if (iWalletService != null) {
            b(iWalletService.walletCenter().b());
            ((y) ZeusTransformUtils.preCheckCast(iWalletService.walletCenter().a().as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this)), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.gift.doodle.-$$Lambda$c$k5TFZr17PARwPWjQxVDNbq9T4V4
                public final void accept(Object obj) {
                    c.this.a((Long) obj);
                }
            }, j.b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l) throws Exception {
        l();
    }

    private void b(long j) {
        this.R = j;
        if (this.u != null) {
            boolean d = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d();
            TextView textView = this.u;
            if (!d) {
                j = 0;
            }
            textView.setText(String.valueOf(j));
        }
    }

    private void l() {
        IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
        if (iWalletService != null) {
            b(iWalletService.walletCenter().b());
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == ZeusTransformUtils.mapRes(R.id.close_dialog, "id", "close_dialog")) {
            dismiss();
            return;
        }
        if (view.getId() == ZeusTransformUtils.mapRes(R.id.gift_send, "id", "gift_send")) {
            b bVar = this.I;
            if (bVar == null || bVar.a().size() < ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.config.ak.E.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue()) {
                au.a(r.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_gift_doodle_not_enough, "string", "ttlive_gift_doodle_not_enough")), new Object[]{com.bytedance.android.livesdk.config.ak.E.getValue()}));
                return;
            } else {
                x();
                return;
            }
        }
        if (view.getId() == ZeusTransformUtils.mapRes(R.id.no_template, "id", "no_template")) {
            a(true);
        } else if (view.getId() == ZeusTransformUtils.mapRes(R.id.template_close_tip, "id", "template_close_tip")) {
            n();
        }
    }

    public void onResume() {
        super.onResume();
        z();
        IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
        if (iWalletService != null) {
            iWalletService.walletCenter().c();
        }
    }

    private void c(long j) {
        int b;
        if (j == 0 || (b = this.G.b(j)) == -1) {
            return;
        }
        com.bytedance.android.livesdk.gift.doodle.a.a aVar = this.G;
        aVar.a(aVar.a(j));
        a(b);
        this.s.scrollToPosition((b / 4) * 4);
    }

    @Override // com.bytedance.android.livesdk.gift.doodle.i
    public void a(Object obj, b.a aVar) {
        boolean z = aVar != b.a.IDLE;
        if (ZeusTransformUtils.instanceOf(obj, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.f.class)) {
            if (this.s == null) {
                return;
            }
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.f fVar = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.f) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.f.class, "com.byted.broadcast.lite");
            fVar.a(aVar);
            int b = this.G.b(fVar.s());
            if (b != -1) {
                this.e = fVar.s();
                RecyclerView.ViewHolder findViewHolderForAdapterPosition = this.s.findViewHolderForAdapterPosition(b);
                if (ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, e.class)) {
                    ((e) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, e.class, "com.byted.broadcast.lite")).a(z);
                } else {
                    this.G.notifyItemChanged(b);
                }
            }
            if (z) {
                com.bytedance.android.livesdk.gift.model.c E = fVar.E();
                this.n.a(E.d(), E.e(), E.b());
                return;
            }
            return;
        }
        if (!ZeusTransformUtils.instanceOf(obj, DoodleTemplate.class) || this.E == null) {
            return;
        }
        DoodleTemplate doodleTemplate = (DoodleTemplate) ZeusTransformUtils.preCheckCast(obj, DoodleTemplate.class, "com.byted.broadcast.lite");
        doodleTemplate.setSelected(z);
        int a = this.H.a(doodleTemplate.getId());
        if (a != -1) {
            RecyclerView.ViewHolder findViewHolderForAdapterPosition2 = this.E.findViewHolderForAdapterPosition(a);
            if (ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition2, f.class)) {
                ((f) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition2, f.class, "com.byted.broadcast.lite")).a(z);
                a(doodleTemplate);
                if (z) {
                    a(false);
                    return;
                }
                return;
            }
            this.H.notifyItemChanged(a);
        }
    }

    private void m() {
        List<DoodleTemplate> s = s();
        boolean z = (s == null || s.isEmpty() || !a.a()) ? false : true;
        this.J = z;
        if (z) {
            this.H.a(s);
            UIUtils.setViewVisibility(this.A, 0);
            UIUtils.setViewVisibility(this.B, 0);
            ViewGroup.LayoutParams layoutParams = this.A.getLayoutParams();
            layoutParams.width = (int) (bs.a(this.a) * 0.85f);
            layoutParams.height = layoutParams.width;
            this.A.setLayoutParams(layoutParams);
            a(true);
            View view = this.j;
            if (view != null) {
                view.post(new Runnable() { // from class: com.bytedance.android.livesdk.gift.doodle.-$$Lambda$c$vJ0s10JxcRlmQKnJxcuyaC0vmz0
                    @Override // java.lang.Runnable
                    public final void run() {
                        c.this.e();
                    }
                });
            }
        }
    }

    private void a(DoodleTemplate doodleTemplate) {
        UIUtils.setViewVisibility(this.A, 0);
        l.a(this.A, doodleTemplate.image);
        this.A.setAlpha(0.2f);
        UIUtils.setViewVisibility(this.l, 8);
    }

    private void n() {
        q();
    }

    private void o() {
        p();
    }

    private void p() {
        if (this.E == null || this.U.isRunning() || this.C.getVisibility() == 0) {
            return;
        }
        if (this.T.isRunning()) {
            this.T.cancel();
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.E, "translationX", 0.0f, -240.0f, -240.0f);
        ofFloat.setDuration(333L);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.E, "alpha", 1.0f, 0.0f);
        ofFloat2.setDuration(167L);
        ofFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.gift.doodle.c.11
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                UIUtils.setViewVisibility(c.this.E, 8);
            }
        });
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.D, "scaleX", 1.0f, 0.65f);
        ofFloat3.setStartDelay(167L);
        ofFloat3.setDuration(166L);
        this.D.setPivotX(0.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.D, "alpha", 1.0f, 0.0f);
        ofFloat4.setStartDelay(167L);
        ofFloat4.setDuration(166L);
        ofFloat4.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.gift.doodle.c.12
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                UIUtils.setViewVisibility(c.this.D, 8);
            }
        });
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.C, "alpha", 0.0f, 1.0f);
        ofFloat5.setStartDelay(300L);
        ofFloat5.setDuration(166L);
        ofFloat5.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.gift.doodle.c.13
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                UIUtils.setViewVisibility(c.this.C, 0);
            }
        });
        this.U.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5);
        this.U.setInterpolator(new LinearInterpolator());
        this.U.start();
    }

    private void q() {
        if (this.E == null || this.T.isRunning() || this.C.getVisibility() == 8) {
            return;
        }
        if (this.U.isRunning()) {
            this.U.cancel();
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.C, "alpha", 1.0f, 0.0f);
        ofFloat.setDuration(167L);
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.gift.doodle.c.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                UIUtils.setViewVisibility(c.this.C, 8);
            }
        });
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.D, "scaleX", 0.65f, 1.0f);
        ofFloat2.setDuration(167L);
        this.D.setPivotX(0.0f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.D, "alpha", 0.0f, 1.0f);
        ofFloat3.setStartDelay(67L);
        ofFloat3.setDuration(66L);
        ofFloat3.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.gift.doodle.c.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                UIUtils.setViewVisibility(c.this.D, 0);
            }
        });
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.E, "translationX", -240.0f, 0.0f, 0.0f);
        ofFloat4.setStartDelay(167L);
        ofFloat4.setDuration(333L);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.E, "alpha", 0.0f, 1.0f);
        ofFloat5.setStartDelay(167L);
        ofFloat5.setDuration(166L);
        ofFloat5.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.gift.doodle.c.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                UIUtils.setViewVisibility(c.this.E, 0);
            }
        });
        this.T.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5);
        this.T.setInterpolator(new LinearInterpolator());
        this.T.start();
    }

    private void a(boolean z) {
        if (z) {
            this.H.a();
            r();
            if (!this.S) {
                UIUtils.setViewVisibility(this.l, 0);
            }
            this.D.setBackground(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_doodle_template_selected, "drawable", "ttlive_bg_doodle_template_selected")));
            this.D.setAlpha(1.0f);
            return;
        }
        this.D.setBackground(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_doodle_template_unselected, "drawable", "ttlive_bg_doodle_template_unselected")));
    }

    private void r() {
        UIUtils.setViewVisibility(this.A, 8);
    }

    private List<DoodleTemplate> s() {
        return GiftManager.inst().getDoodleTemplates();
    }

    private List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.f> t() {
        List<com.bytedance.android.livesdk.gift.model.c> arrayList = new ArrayList<>();
        if (GiftManager.inst().isGiftListLoaded()) {
            arrayList = u();
        }
        if (this.M == c.a.GUEST) {
            GiftManager.filterInteractNotSupportGift(arrayList, this.b);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<com.bytedance.android.livesdk.gift.model.c> it = arrayList.iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
            if (cVar != null && cVar.j() && cVar.p() && ((IHostFrescoHelper) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite")).isDownloaded(cVar.b())) {
                arrayList2.add(new com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.f(cVar));
            }
        }
        return arrayList2;
    }

    private boolean a(com.bytedance.android.livesdk.gift.model.c cVar) {
        return GiftManager.inst().canSendHonorGift(this.i, cVar);
    }

    private boolean b(com.bytedance.android.livesdk.gift.model.c cVar) {
        return GiftManager.inst().canSendNobleGift(this.i, cVar);
    }

    private boolean c(com.bytedance.android.livesdk.gift.model.c cVar) {
        Room room = this.g;
        if (room == null || room.getOwner() == null) {
            return false;
        }
        return GiftManager.inst().canSendFansClubGift(this.g.getOwner(), this.i, cVar);
    }

    private List<com.bytedance.android.livesdk.gift.model.c> u() {
        List<GiftPage> giftPageList;
        ArrayList arrayList = new ArrayList();
        if (this.M == c.a.OTHER_ANCHORS) {
            giftPageList = GiftManager.inst().getGiftPageList(Long.valueOf(this.h.getLiveRoomId()));
        } else {
            giftPageList = GiftManager.inst().getGiftPageList();
        }
        if (giftPageList != null && !giftPageList.isEmpty()) {
            Iterator<GiftPage> it = giftPageList.iterator();
            while (it.hasNext()) {
                GiftPage giftPage = (GiftPage) ZeusTransformUtils.preCheckCast(it.next(), GiftPage.class, "com.byted.broadcast.lite");
                if (giftPage != null && giftPage.gifts != null && !giftPage.gifts.isEmpty()) {
                    if (giftPage.pageType == 2) {
                        arrayList.addAll(b(giftPage.gifts));
                    } else if (giftPage.pageType == 3) {
                        arrayList.addAll(c(giftPage.gifts));
                    } else if (giftPage.pageType == 4) {
                        arrayList.addAll(d(giftPage.gifts));
                    } else if (giftPage.pageType != 5) {
                        arrayList.addAll(giftPage.gifts);
                    }
                }
            }
        }
        return arrayList;
    }

    private List<com.bytedance.android.livesdk.gift.model.c> b(List<com.bytedance.android.livesdk.gift.model.c> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        ArrayList arrayList = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
            if (c(cVar)) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    private List<com.bytedance.android.livesdk.gift.model.c> c(List<com.bytedance.android.livesdk.gift.model.c> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        ArrayList arrayList = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
            if (a(cVar)) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    private List<com.bytedance.android.livesdk.gift.model.c> d(List<com.bytedance.android.livesdk.gift.model.c> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        ArrayList arrayList = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
            if (b(cVar)) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    private void v() {
        if (!((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            ((y) ZeusTransformUtils.preCheckCast(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(this.a, LoginParams.a().setSource("gift").build()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this)), y.class, "com.byted.broadcast.lite")).a(this.V);
            return;
        }
        if (((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(com.bytedance.android.livesdk.user.h.f)) {
            return;
        }
        if (((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_ROOM_CHARGE_TYPE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 1) {
            w();
            return;
        }
        IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
        if (iWalletService != null) {
            iWalletService.openWallet(this.a);
        }
    }

    private void b(final boolean z) {
        final View view = getView();
        if (view != null) {
            if (z) {
                this.L = view.getHeight();
            }
            view.post(new Runnable() { // from class: com.bytedance.android.livesdk.gift.doodle.c.5
                @Override // java.lang.Runnable
                public void run() {
                    TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, z ? 0.0f : c.this.L, z ? c.this.L : 0.0f);
                    translateAnimation.setDuration(300L);
                    translateAnimation.setFillAfter(true);
                    view.startAnimation(translateAnimation);
                }
            });
        }
    }

    private void w() {
        if (ZeusTransformUtils.instanceOf(this.a, FragmentActivity.class)) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("key_bundle_is_anchor", this.b);
            bundle.putString("KEY_CHARGE_REASON", "click");
            IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
            if (iWalletService != null) {
                if (iWalletService.getRechargeType() != 3) {
                    iWalletService.showRechargeDialog((FragmentActivity) ZeusTransformUtils.preCheckCast(this.a, FragmentActivity.class, "com.byted.broadcast.lite"), bundle, this.f, new com.bytedance.android.live.wallet.c() { // from class: com.bytedance.android.livesdk.gift.doodle.-$$Lambda$c$ssLLZ30Qssp_8T8roe0yG9gj_V4
                        public final void onDismiss(DialogInterface dialogInterface) {
                            c.this.a(dialogInterface);
                        }
                    });
                    b(true);
                } else {
                    iWalletService.showRechargeDialog((FragmentActivity) ZeusTransformUtils.preCheckCast(this.a, FragmentActivity.class, "com.byted.broadcast.lite"), bundle, this.f, null);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface) {
        b(false);
    }

    private void x() {
        b bVar = this.I;
        if (bVar == null || bVar.d() <= 0 || this.K || this.g == null) {
            return;
        }
        if (!y()) {
            this.K = false;
            return;
        }
        if (!k.a() && this.R < this.I.d()) {
            v();
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_send_failed_insufficient_balance, "string", "ttlive_send_failed_insufficient_balance"));
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(this.a)) {
            com.bytedance.android.live.uikit.c.a.a(this.a, ZeusTransformUtils.mapRes(R.string.ttlive_core_network_unavailable, "string", "ttlive_core_network_unavailable"));
            return;
        }
        if (!((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            ((y) ZeusTransformUtils.preCheckCast(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(this.a, LoginParams.a().setMsg(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_login_dialog_2_1_live_gift, "string", "ttlive_login_dialog_2_1_live_gift"))).setFromType(1001).setEnterFrom("live_detail").setActionType("gift_send").setSource("gift").build()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this)), y.class, "com.byted.broadcast.lite")).a(this.V);
            return;
        }
        if (((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(com.bytedance.android.livesdk.user.h.d)) {
            return;
        }
        if (((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).isNeedProtectUnderage()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_protect_underage, "string", "ttlive_live_protect_underage"));
        } else {
            a(this.I);
            dismiss();
        }
    }

    private boolean y() {
        if (com.bytedance.android.live.network.impl.utils.f.a().c() || com.bytedance.android.livesdk.gift.util.a.b() == null) {
            return false;
        }
        return com.bytedance.android.livesdk.gift.util.a.b().b();
    }

    private void a(final b bVar) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < bVar.a().size(); i++) {
            g gVar = (g) ZeusTransformUtils.preCheckCast(bVar.a().get(i), g.class, "com.byted.broadcast.lite");
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("id", gVar.c());
                jSONObject2.put("x", gVar.a());
                jSONObject2.put("y", gVar.b());
                jSONArray.put(jSONObject2);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        try {
            jSONObject.put("points", jSONArray);
            jSONObject.put("origin_width", bVar.b());
            jSONObject.put("origin_height", bVar.c());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        this.K = true;
        final long uptimeMillis = SystemClock.uptimeMillis();
        int d = com.bytedance.android.livesdk.gift.util.a.b() != null ? com.bytedance.android.livesdk.gift.util.a.b().d() : 1;
        long id = this.g.getId();
        if (this.M == c.a.OTHER_ANCHORS) {
            id = this.h.getLiveRoomId();
        }
        ((DoodleGiftApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(DoodleGiftApi.class), DoodleGiftApi.class, "com.byted.broadcast.lite")).sendDoodleGift(998L, this.g.getId(), jSONObject.toString(), this.h.getId(), d, id).compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.gift.doodle.-$$Lambda$c$rt9mLdV_tpg8mgjwPO1z9Eq42S0
            public final void accept(Object obj) {
                c.this.a(bVar, uptimeMillis, (com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.gift.doodle.-$$Lambda$c$9vtqSlEsvjllp42hlpjLWlfFidg
            public final void accept(Object obj) {
                c.this.a((Throwable) obj);
            }
        }, new Action() { // from class: com.bytedance.android.livesdk.gift.doodle.-$$Lambda$c$eC3-4fkVkSe162qYikQM1FBFQGU
            public final void run() {
                c.this.B();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(b bVar, long j, com.bytedance.android.live.network.response.d dVar) throws Exception {
        com.bytedance.android.livesdk.gift.model.j jVar = (com.bytedance.android.livesdk.gift.model.j) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.gift.model.j.class, "com.byted.broadcast.lite");
        jVar.a = dVar.logId;
        jVar.a(bVar.a().size());
        IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
        if (iWalletService != null) {
            iWalletService.walletCenter().a(jVar.c());
        }
        a(jVar.m(), bVar);
        com.bytedance.android.livesdk.gift.platform.core.h.a(998L, this.g.getId(), dVar.logId, SystemClock.uptimeMillis() - j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Throwable th) throws Exception {
        this.K = false;
        if (ZeusTransformUtils.instanceOf(th, Exception.class)) {
            a((Exception) ZeusTransformUtils.preCheckCast(th, Exception.class, "com.byted.broadcast.lite"));
            com.bytedance.android.livesdk.gift.platform.core.h.a(998L, this.g.getId(), th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B() throws Exception {
        this.K = false;
    }

    public void a(long j) {
        RoomContext roomContext = (RoomContext) ZeusTransformUtils.preCheckCast(com.bytedance.live.datacontext.DataContexts.a(Integer.valueOf(this.f.hashCode())), RoomContext.class, "com.byted.broadcast.lite");
        if (roomContext != null) {
            roomContext.f().a(Long.valueOf(j));
        }
    }

    void a(int i, b bVar) {
        List<g> a;
        long j = 0;
        long longValue = ((Long) ZeusTransformUtils.preCheckCast(this.f.b("data_gift_group_id", 0L), Long.class, "com.byted.broadcast.lite")).longValue();
        com.bytedance.android.livesdk.gift.doodle.a.c cVar = this.H;
        if (cVar != null && cVar.b() != null) {
            j = this.H.b().getId();
        }
        a(this.N, i, longValue, bVar, j);
        if (bVar == null || (a = bVar.a()) == null || a.isEmpty()) {
            return;
        }
        a(((g) ZeusTransformUtils.preCheckCast(a.get(0), g.class, "com.byted.broadcast.lite")).c());
    }

    void a(Exception exc) {
        if (ZeusTransformUtils.instanceOf(exc, com.bytedance.android.live.core.gift.b.class) || (ZeusTransformUtils.instanceOf(exc, com.bytedance.android.live.base.c.b.class) && ((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(exc, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite")).b() == 40001)) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_send_failed_insufficient_balance, "string", "ttlive_send_failed_insufficient_balance"));
            v();
        } else if (ZeusTransformUtils.instanceOf(exc, com.bytedance.android.live.base.c.b.class)) {
            o.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), exc);
        } else {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_send_gift_fail, "string", "ttlive_send_gift_fail"));
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onDismiss(DialogInterface dialogInterface) {
        DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.ak.a.a().a(new at(false));
        super.onDismiss(dialogInterface2);
        f();
    }

    private void z() {
        HashMap hashMap = new HashMap();
        hashMap.put("user_id", ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b());
        com.bytedance.android.livesdk.log.h.a().a("livesdk_doodling_gift_canvas_opend_show", hashMap, new Object[]{Room.class, new s()});
    }

    public void a(String str, int i, long j, b bVar, long j2) {
        if (this.g == null || bVar == null) {
            return;
        }
        String str2 = c.a.GUEST == this.M ? "guest_tuya_gift" : "tuya_gift";
        HashSet hashSet = new HashSet();
        try {
            JSONObject A = A();
            Iterator<g> it = this.I.a().iterator();
            int i2 = 0;
            while (it.hasNext()) {
                g gVar = (g) ZeusTransformUtils.preCheckCast(it.next(), g.class, "com.byted.broadcast.lite");
                hashSet.add(Long.valueOf(gVar.c()));
                i2 += gVar.d();
            }
            A.put("gift_id", hashSet);
            if (this.M != c.a.ANCHOR) {
                A.put("UID", this.h.getId());
            }
            A.put("enter_from", str);
            String str3 = "live_take_detail";
            A.put("event_page", this.b ? "live_take_detail" : "live_detail");
            HashMap hashMap = new HashMap();
            String str4 = "";
            if (j != 0) {
                hashMap.put("team_id", String.valueOf(j));
                User user = this.h;
                hashMap.put("top_anchor_id", user == null ? "" : user.getIdStr());
            }
            hashMap.put("request_id", this.g.getRequestId());
            hashMap.put(DefaultLivePlayerActivity.LOG_PB, this.g.getLog_pb());
            hashMap.put("gift_cnt", String.valueOf(i));
            HashMap hashMap2 = new HashMap();
            if (bVar != null && !Lists.isEmpty(bVar.a())) {
                Iterator<g> it2 = bVar.a().iterator();
                while (it2.hasNext()) {
                    g gVar2 = (g) ZeusTransformUtils.preCheckCast(it2.next(), g.class, "com.byted.broadcast.lite");
                    if (!hashMap2.containsKey(Long.valueOf(gVar2.c()))) {
                        hashMap2.put(Long.valueOf(gVar2.c()), 1);
                    } else {
                        hashMap2.put(Long.valueOf(gVar2.c()), Integer.valueOf(((Integer) ZeusTransformUtils.preCheckCast(hashMap2.get(Long.valueOf(gVar2.c())), Integer.class, "com.byted.broadcast.lite")).intValue() + 1));
                    }
                }
            } else {
                hashMap2.put(998L, 1);
            }
            hashMap.put("gift_info", com.bytedance.android.livesdk.gift.d.a.a(hashMap2));
            hashMap.put("growth_deepevent", String.valueOf(1));
            hashMap.put("template_id", String.valueOf(j2));
            hashMap.put("is_gaming", ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).isPlayingGame() ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
            hashMap.putAll(ar.a.a(this.g));
            hashMap.put("live_type", ar.a.a(this.g.getStreamType()));
            if (this.g != null) {
                User user2 = this.h;
                if (user2 != null && !TextUtils.equals(user2.getId(), this.g.getOwnerUserId())) {
                    hashMap.put("to_user_id", this.h.getId());
                    hashMap.put("to_user_type", "guest");
                } else {
                    hashMap.put("to_user_id", this.g.getOwnerUserId());
                    hashMap.put("to_user_type", "anchor");
                }
            }
            com.bytedance.ies.sdk.widgets.a aVar = this.f;
            if (aVar != null) {
                hashMap.put("send_gift_scene", ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).changeMode2String(((Integer) ZeusTransformUtils.preCheckCast(aVar.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue()));
            }
            Room room = this.g;
            if (room != null && room.getAutoCover() != 0) {
                hashMap.put("cover_type", this.g.getAutoCover() == 1 ? "autocover" : "other");
            }
            LiveAccessibilityHelper.a(hashMap, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            com.bytedance.android.livesdk.log.h a = com.bytedance.android.livesdk.log.h.a();
            Object[] objArr = new Object[7];
            objArr[0] = p.class;
            String obj = hashSet.toString();
            int i3 = this.M == c.a.GUEST ? com.bytedance.android.livesdk.log.model.r.b : com.bytedance.android.livesdk.log.model.r.a;
            User user3 = this.h;
            if (user3 != null) {
                str4 = user3.getId();
            }
            objArr[1] = new x(str2, obj, i2, i3, str4);
            s sVar = new s();
            if (!this.b) {
                str3 = "live_detail";
            }
            objArr[2] = sVar.a(str3).c("bottom_tab").b("live_interact").f("other");
            objArr[3] = Room.class;
            objArr[4] = ((com.bytedance.android.live.linkpk.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.linkpk.b.class), com.bytedance.android.live.linkpk.b.class, "com.byted.broadcast.lite")).getLinkCrossRoomLog();
            objArr[5] = u.class;
            objArr[6] = com.bytedance.android.livesdk.log.model.j.a();
            a.a("livesdk_send_gift", hashMap, objArr);
        } catch (Exception e) {
            com.bytedance.android.live.core.b.a.e("DoodleGiftDialogFragment", e.toString());
        }
    }

    private JSONObject A() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (this.g != null) {
            jSONObject.put("UID", ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b());
            jSONObject.put(DefaultLivePlayerActivity.ROOM_ID, this.g.getId());
            jSONObject.put("source", this.g.getUserFrom());
            jSONObject.put("request_id", this.g.getRequestId());
            jSONObject.put(DefaultLivePlayerActivity.LOG_PB, this.g.getLog_pb());
            if (!TextUtils.isEmpty(this.g.getSourceType())) {
                jSONObject.put("moment_room_source", this.g.getSourceType());
            }
        }
        return jSONObject;
    }
}
