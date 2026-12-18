package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Vibrator;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.platform.business.config.DiamondConfig;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveGiftGroupComboViewNew;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.LiveGiftGroupViewNew;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.d;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveGiftGroupViewNew extends FrameLayout {
    private RecyclerView a;
    private b b;
    private List<com.bytedance.android.livesdk.gift.platform.core.model.b> c;
    private View d;
    private View e;
    private com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b f;
    private r g;
    private Room h;
    private com.bytedance.android.livesdk.gift.model.c i;
    private Disposable j;
    private int k;
    private int l;
    private boolean m;

    static /* synthetic */ Disposable a(LiveGiftGroupViewNew liveGiftGroupViewNew, Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        liveGiftGroupViewNew.j = disposable2;
        return disposable2;
    }

    static /* synthetic */ int g(LiveGiftGroupViewNew liveGiftGroupViewNew) {
        int i = liveGiftGroupViewNew.k;
        liveGiftGroupViewNew.k = i + 1;
        return i;
    }

    public LiveGiftGroupViewNew(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    public LiveGiftGroupViewNew(Context context, AttributeSet attributeSet, int i) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), i);
        this.j = null;
        this.k = 0;
        this.l = -1;
        this.m = true;
        c();
    }

    private void c() {
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_top_gift_group_view, "layout", "ttlive_top_gift_group_view"), this, "com.byted.broadcast.lite");
        this.a = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.gift_group_list, "id", "gift_group_list")), RecyclerView.class, "com.byted.broadcast.lite");
        this.d = findViewById(ZeusTransformUtils.mapRes(R.id.start_board, "id", "start_board"));
        this.e = findViewById(ZeusTransformUtils.mapRes(R.id.end_board, "id", "end_board"));
        this.b = new b();
        this.a.setLayoutManager(new a(this, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 0, false));
        this.a.setAdapter(this.b);
        this.a.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.LiveGiftGroupViewNew.1
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                if (com.bytedance.android.livesdk.utils.b.a.a(LiveGiftGroupViewNew.this.m) || !ZeusTransformUtils.instanceOf(LiveGiftGroupViewNew.this.a.getLayoutManager(), LinearLayoutManager.class)) {
                    return;
                }
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) ZeusTransformUtils.preCheckCast(LiveGiftGroupViewNew.this.a.getLayoutManager(), LinearLayoutManager.class, "com.byted.broadcast.lite");
                int findFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
                int findLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
                LiveGiftGroupViewNew.this.d.setVisibility(findFirstCompletelyVisibleItemPosition == 0 ? 8 : 0);
                LiveGiftGroupViewNew.this.e.setVisibility(findLastCompletelyVisibleItemPosition != LiveGiftGroupViewNew.this.c.size() + (-1) ? 0 : 8);
            }
        });
    }

    public void a(r rVar, Room room) {
        this.g = rVar;
        this.h = room;
        boolean z = rVar == null || rVar.j();
        this.m = z;
        if (com.bytedance.android.livesdk.utils.b.a.a(z)) {
            UIUtils.setViewVisibility(this.d, 8);
            UIUtils.setViewVisibility(this.e, 8);
            RecyclerView recyclerView = this.a;
            if (recyclerView != null) {
                recyclerView.setFadingEdgeLength(an.a(40.0f));
                this.a.setHorizontalFadingEdgeEnabled(true);
            }
        }
    }

    void a() {
        c cVar = (c) ZeusTransformUtils.preCheckCast(this.a.findViewHolderForAdapterPosition(this.l), c.class, "com.byted.broadcast.lite");
        if (cVar != null) {
            cVar.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        c cVar = (c) ZeusTransformUtils.preCheckCast(this.a.findViewHolderForAdapterPosition(this.k), c.class, "com.byted.broadcast.lite");
        if (cVar != null) {
            cVar.a();
        } else {
            e();
        }
    }

    public void b() {
        this.k = 0;
        e();
        com.bytedance.android.livesdk.utils.c.b.a(0L, 100L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Long>() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.LiveGiftGroupViewNew.2
            public /* synthetic */ void onNext(Object obj) {
                a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
            }

            public void onSubscribe(Disposable disposable) {
                LiveGiftGroupViewNew.a(LiveGiftGroupViewNew.this, (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
            }

            public void a(Long l) {
                LiveGiftGroupViewNew.this.d();
                LiveGiftGroupViewNew.g(LiveGiftGroupViewNew.this);
                if (LiveGiftGroupViewNew.this.k >= 5) {
                    LiveGiftGroupViewNew.this.e();
                }
            }

            public void onError(Throwable th) {
                LiveGiftGroupViewNew.this.e();
            }

            public void onComplete() {
                LiveGiftGroupViewNew.this.e();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        Disposable disposable = this.j;
        if (disposable == null || disposable.isDisposed()) {
            return;
        }
        this.j.dispose();
    }

    private void a(int i, float f) {
        if (ZeusTransformUtils.instanceOf(this.a.getLayoutManager(), a.class)) {
            a aVar = (a) ZeusTransformUtils.preCheckCast(this.a.getLayoutManager(), a.class, "com.byted.broadcast.lite");
            if (f == 0.4f) {
                this.l = i;
                aVar.a(false);
            } else {
                this.l = -1;
                aVar.a(true);
            }
        }
        for (int i2 = 0; i2 < this.c.size(); i2++) {
            c cVar = (c) ZeusTransformUtils.preCheckCast(this.a.findViewHolderForAdapterPosition(i2), c.class, "com.byted.broadcast.lite");
            if (cVar != null && i2 != i) {
                cVar.a(f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        a(i, 0.4f);
        for (int i2 = 0; i2 < this.c.size(); i2++) {
            c cVar = (c) ZeusTransformUtils.preCheckCast(this.a.findViewHolderForAdapterPosition(i2), c.class, "com.byted.broadcast.lite");
            if (cVar != null) {
                if (i2 < i) {
                    cVar.d();
                }
                if (i2 > i) {
                    cVar.e();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i) {
        a(i, 1.0f);
        for (int i2 = 0; i2 < this.c.size(); i2++) {
            c cVar = (c) ZeusTransformUtils.preCheckCast(this.a.findViewHolderForAdapterPosition(i2), c.class, "com.byted.broadcast.lite");
            if (cVar != null) {
                if (i2 < i) {
                    cVar.f();
                }
                if (i2 > i) {
                    cVar.g();
                }
            }
        }
    }

    public boolean a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar) {
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) ZeusTransformUtils.preCheckCast(this.a.getLayoutManager(), LinearLayoutManager.class, "com.byted.broadcast.lite");
        int i = 0;
        if (linearLayoutManager != null) {
            linearLayoutManager.scrollToPosition(0);
        }
        this.f = bVar;
        if (bVar != null && ZeusTransformUtils.instanceOf(bVar, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class)) {
            com.bytedance.android.livesdk.gift.model.c cVar = null;
            if (ZeusTransformUtils.instanceOf(this.f.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
                cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(this.f.y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
            } else if (ZeusTransformUtils.instanceOf(this.f.y(), Prop.class) && (cVar = ((Prop) ZeusTransformUtils.preCheckCast(this.f.y(), Prop.class, "com.byted.broadcast.lite")).gift) != null && cVar.F()) {
                return false;
            }
            this.i = cVar;
            List<com.bytedance.android.livesdk.gift.platform.core.model.b> groupCountInfo = GiftManager.inst().getGroupCountInfo();
            this.c = groupCountInfo;
            if (((com.bytedance.android.livesdk.gift.platform.core.model.b) ZeusTransformUtils.preCheckCast(groupCountInfo.get(0), com.bytedance.android.livesdk.gift.platform.core.model.b.class, "com.byted.broadcast.lite")).a() == 1) {
                this.c.remove(0);
            }
            if (cVar != null && cVar.g() && !Lists.isEmpty(this.c) && cVar.getType() != 5) {
                if (!com.bytedance.android.livesdk.utils.b.a.a(this.m)) {
                    if (((com.bytedance.android.livesdk.gift.platform.core.model.b) ZeusTransformUtils.preCheckCast(this.c.get(0), com.bytedance.android.livesdk.gift.platform.core.model.b.class, "com.byted.broadcast.lite")).c()) {
                        this.d.setVisibility(8);
                        this.e.setVisibility(0);
                    } else {
                        List<com.bytedance.android.livesdk.gift.platform.core.model.b> list = this.c;
                        if (((com.bytedance.android.livesdk.gift.platform.core.model.b) ZeusTransformUtils.preCheckCast(list.get(list.size() - 1), com.bytedance.android.livesdk.gift.platform.core.model.b.class, "com.byted.broadcast.lite")).c()) {
                            this.d.setVisibility(0);
                            this.e.setVisibility(8);
                        } else {
                            this.d.setVisibility(0);
                            this.e.setVisibility(0);
                        }
                    }
                }
                while (true) {
                    if (i < this.c.size()) {
                        com.bytedance.android.livesdk.gift.platform.core.model.b bVar2 = (com.bytedance.android.livesdk.gift.platform.core.model.b) ZeusTransformUtils.preCheckCast(this.c.get(i), com.bytedance.android.livesdk.gift.platform.core.model.b.class, "com.byted.broadcast.lite");
                        if (bVar2 != null && bVar2.c()) {
                            this.a.scrollToPosition(i);
                            break;
                        }
                        i++;
                    } else {
                        break;
                    }
                }
                this.b.notifyDataSetChanged();
                return true;
            }
        }
        return false;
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
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveGiftGroupViewNew.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_base_gift_group_view_holder_new, "layout", "ttlive_base_gift_group_view_holder_new"), (ViewGroup) null, "com.byted.broadcast.lite");
            c cVar = new c(inflate);
            int dip2Px = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveGiftGroupViewNew.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 106.0f);
            int dip2Px2 = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveGiftGroupViewNew.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 102.0f);
            int dip2Px3 = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveGiftGroupViewNew.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 94.0f);
            int dip2Px4 = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveGiftGroupViewNew.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 54.0f);
            int dip2Px5 = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveGiftGroupViewNew.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 16.0f);
            if (i != 1) {
                if (i == 0) {
                    cVar.itemView.setLayoutParams(new ViewGroup.LayoutParams(dip2Px2, dip2Px4));
                } else if (i == 2) {
                    cVar.itemView.setLayoutParams(new ViewGroup.LayoutParams(dip2Px, dip2Px4));
                }
                View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.gift_group_bg, "id", "gift_group_bg"));
                if (ZeusTransformUtils.instanceOf(findViewById.getLayoutParams(), ConstraintLayout.LayoutParams.class)) {
                    ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) ZeusTransformUtils.preCheckCast(findViewById.getLayoutParams(), ConstraintLayout.LayoutParams.class, "com.byted.broadcast.lite");
                    if (i == 0) {
                        layoutParams.leftMargin = dip2Px5;
                        layoutParams.setMarginStart(dip2Px5);
                        layoutParams.setMarginStart(dip2Px5);
                    } else if (i == 2) {
                        layoutParams.rightMargin = dip2Px5;
                        layoutParams.setMarginEnd(dip2Px5);
                    }
                    findViewById.setLayoutParams(layoutParams);
                }
            } else {
                cVar.itemView.setLayoutParams(new ViewGroup.LayoutParams(dip2Px3, dip2Px4));
            }
            return cVar;
        }

        public void a(c cVar, int i) {
            if (LiveGiftGroupViewNew.this.c == null) {
                return;
            }
            cVar.a((com.bytedance.android.livesdk.gift.platform.core.model.b) ZeusTransformUtils.preCheckCast(LiveGiftGroupViewNew.this.c.get(i), com.bytedance.android.livesdk.gift.platform.core.model.b.class, "com.byted.broadcast.lite"), i);
        }

        public int getItemCount() {
            if (LiveGiftGroupViewNew.this.c != null) {
                return LiveGiftGroupViewNew.this.c.size();
            }
            return 0;
        }

        public int getItemViewType(int i) {
            if (LiveGiftGroupViewNew.this.c == null) {
                return 1;
            }
            if (i == 0) {
                return 0;
            }
            return i == LiveGiftGroupViewNew.this.c.size() - 1 ? 2 : 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class a extends LinearLayoutManager {
        final /* synthetic */ LiveGiftGroupViewNew a;
        private boolean b;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public a(com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.LiveGiftGroupViewNew r3, android.content.Context r4, int r5, boolean r6) {
            /*
                r2 = this;
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                android.content.Context r4 = (android.content.Context) r4
                r2.a = r3
                r2.<init>(r4, r5, r6)
                r3 = 1
                r2.b = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.LiveGiftGroupViewNew.a.<init>(com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.LiveGiftGroupViewNew, android.content.Context, int, boolean):void");
        }

        public void a(boolean z) {
            Log.d("gift_group", "set_enabled " + z);
            this.b = z;
        }

        public boolean canScrollHorizontally() {
            return this.b && super.canScrollHorizontally();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class c extends RecyclerView.ViewHolder {
        private View b;
        private TextView c;
        private TextView d;
        private LiveGiftGroupComboViewNew e;
        private AnimatorSet f;
        private View g;
        private boolean h;
        private int i;

        public c(View view) {
            super(view);
            this.i = 0;
            this.g = view;
            this.b = view.findViewById(ZeusTransformUtils.mapRes(R.id.gift_group_bg, "id", "gift_group_bg"));
            this.c = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.gift_group_count, "id", "gift_group_count")), TextView.class, "com.byted.broadcast.lite");
            this.d = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.gift_group_title, "id", "gift_group_title")), TextView.class, "com.byted.broadcast.lite");
            this.e = (LiveGiftGroupComboViewNew) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.gift_group_combo_view, "id", "gift_group_combo_view")), LiveGiftGroupComboViewNew.class, "com.byted.broadcast.lite");
        }

        public void a(final com.bytedance.android.livesdk.gift.platform.core.model.b bVar, int i) {
            if (bVar == null) {
                return;
            }
            this.i = i;
            b();
            this.c.setText(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveGiftGroupViewNew.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_gift_prop_num, "string", "ttlive_live_gift_prop_num"), Integer.valueOf(bVar.a)));
            boolean z = !TextUtils.isEmpty(bVar.b);
            this.h = z;
            if (z) {
                this.d.setVisibility(0);
                this.d.setText(String.valueOf(bVar.b));
            } else {
                this.d.setVisibility(8);
            }
            if (ZeusTransformUtils.instanceOf(this.c.getLayoutParams(), ConstraintLayout.LayoutParams.class)) {
                ViewGroup.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.c.getLayoutParams(), ConstraintLayout.LayoutParams.class, "com.byted.broadcast.lite");
                ((ConstraintLayout.LayoutParams) layoutParams).topToTop = 0;
                ((ConstraintLayout.LayoutParams) layoutParams).bottomToBottom = this.h ? -1 : 0;
                this.c.setLayoutParams(layoutParams);
            }
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.-$$Lambda$LiveGiftGroupViewNew$c$-HMYa82HSC2X_03OvD4oAJl1pAo
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LiveGiftGroupViewNew.c.this.a(bVar, view);
                }
            });
            if (i < 4) {
                a(8);
            }
            if (i == 0) {
                LiveGiftGroupViewNew.this.b();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(com.bytedance.android.livesdk.gift.platform.core.model.b bVar, View view) {
            if (LiveGiftGroupViewNew.this.l == -1 || LiveGiftGroupViewNew.this.l == this.i) {
                com.bytedance.android.livesdk.gift.platform.business.dialog.v2.c.a(LiveGiftGroupViewNew.this.h, LiveGiftGroupViewNew.this.f, bVar.a);
                if (LiveGiftGroupViewNew.this.g == null || !LiveGiftGroupViewNew.this.g.a()) {
                    return;
                }
                if (!ZeusTransformUtils.instanceOf(LiveGiftGroupViewNew.this.f, g.class)) {
                    if (LiveGiftGroupViewNew.this.i != null) {
                        a(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveGiftGroupViewNew.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_group_gift_confirm_message, "string", "ttlive_live_group_gift_confirm_message"), Integer.valueOf(bVar.a * LiveGiftGroupViewNew.this.i.e()), ((DiamondConfig) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_DIALOG_DIAMOND, DiamondConfig.g()), DiamondConfig.class, "com.byted.broadcast.lite")).getE()), bVar.a);
                        return;
                    }
                    return;
                }
                c(bVar.a);
                return;
            }
            LiveGiftGroupViewNew.this.a();
        }

        void a() {
            i();
            a(0);
            this.f = new AnimatorSet();
            this.f.playTogether(ObjectAnimator.ofFloat(this.g, "scaleX", 1.0f, 1.1f, 1.0f), ObjectAnimator.ofFloat(this.g, "scaleY", 1.0f, 1.1f, 1.0f));
            this.f.setDuration(100L);
            if (Build.VERSION.SDK_INT >= 21) {
                this.f.setInterpolator(new PathInterpolator(0.42f, 0.0f, 0.58f, 1.0f));
            }
            this.f.addListener(new com.bytedance.android.livesdk.gift.platform.core.ui.a() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.LiveGiftGroupViewNew.c.1
                @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                }
            });
            this.f.start();
        }

        void a(int i) {
            if (i == 8) {
                this.g.setAlpha(0.0f);
            } else {
                this.g.setAlpha(1.0f);
            }
        }

        private void h() {
            ((Vibrator) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveGiftGroupViewNew.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSystemService("vibrator"), Vibrator.class, "com.byted.broadcast.lite")).vibrate(50L);
            LiveGiftGroupViewNew.this.a.scrollToPosition(this.i);
            this.b.setVisibility(8);
            this.c.setVisibility(8);
            if (this.h) {
                this.d.setVisibility(8);
            }
            if (this.e.getVisibility() == 8) {
                this.e.setVisibility(0);
                LiveGiftGroupViewNew.this.a(this.i);
            }
            this.e.a(new Runnable() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.-$$Lambda$AEBbIQO4oo3OT6wQsHHvnhyv_Zg
                @Override // java.lang.Runnable
                public final void run() {
                    LiveGiftGroupViewNew.c.this.c();
                }
            });
        }

        void b() {
            this.b.setVisibility(0);
            this.c.setVisibility(0);
            a(1.0f);
            if (LiveGiftGroupViewNew.this.l != -1 && LiveGiftGroupViewNew.this.l != this.i) {
                a(0.4f);
            }
            if (this.h) {
                this.d.setVisibility(0);
            }
            this.e.setVisibility(8);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void c() {
            this.e.a();
            b();
            LiveGiftGroupViewNew.this.b(this.i);
            LiveGiftGroupViewNew.this.g.a(new d(12, null));
            com.bytedance.android.livesdk.gift.util.a.a(new GiftStateMachineConfig.b.c(LiveGiftGroupViewNew.this.f));
        }

        void d() {
            a(true);
        }

        void e() {
            a(false);
        }

        void f() {
            b(true);
        }

        void g() {
            b(false);
        }

        int b(int i) {
            return (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveGiftGroupViewNew.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), i);
        }

        void a(boolean z) {
            i();
            this.f = new AnimatorSet();
            if (z) {
                this.f.playSequentially(ObjectAnimator.ofFloat(this.g, "translationX", 0.0f, b(-10)), ObjectAnimator.ofFloat(this.g, "translationX", b(-10), b(-5)));
            } else {
                this.f.playSequentially(ObjectAnimator.ofFloat(this.g, "translationX", 0.0f, b(10)), ObjectAnimator.ofFloat(this.g, "translationX", b(10), b(5)));
            }
            this.f.setDuration(150L);
            if (Build.VERSION.SDK_INT >= 21) {
                this.f.setInterpolator(new PathInterpolator(0.42f, 0.0f, 0.58f, 1.0f));
            }
            this.f.start();
        }

        void b(boolean z) {
            i();
            this.f = new AnimatorSet();
            if (z) {
                this.f.playSequentially(ObjectAnimator.ofFloat(this.g, "translationX", b(-5), 0.0f));
            } else {
                this.f.playSequentially(ObjectAnimator.ofFloat(this.g, "translationX", b(5), 0.0f));
            }
            this.f.setDuration(150L);
            if (Build.VERSION.SDK_INT >= 21) {
                this.f.setInterpolator(new PathInterpolator(0.42f, 0.0f, 0.58f, 1.0f));
            }
            this.f.start();
        }

        private void i() {
            AnimatorSet animatorSet = this.f;
            if (animatorSet == null || !animatorSet.isRunning()) {
                return;
            }
            this.f.cancel();
        }

        void a(float f) {
            this.itemView.setAlpha(f);
        }

        void a(String str, final int i) {
            if (!j()) {
                c(i);
                return;
            }
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.a aVar = new com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveGiftGroupViewNew.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            aVar.setTitle(str);
            com.bytedance.android.livesdk.b_.a().b();
            new j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveGiftGroupViewNew.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 4).a(6).b(aVar).a(0, ZeusTransformUtils.mapRes(R.string.ttlive_live_fast_gift_send, "string", "ttlive_live_fast_gift_send"), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.-$$Lambda$LiveGiftGroupViewNew$c$llETtl0bpnbglgD8uCfuMHLNbBY
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    LiveGiftGroupViewNew.c.this.a(i, dialogInterface, i2);
                }
            }).a(1, ZeusTransformUtils.mapRes(R.string.ttlive_live_fast_gift_cancel, "string", "ttlive_live_fast_gift_cancel"), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.LiveGiftGroupViewNew.c.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i2) {
                    ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
                }
            }).b();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(int i, DialogInterface dialogInterface, int i2) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            k();
            dialogInterface2.dismiss();
            c(i);
        }

        private boolean j() {
            return !((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.aj.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        }

        private void k() {
            com.bytedance.android.livesdk.ao.b.aj.setValue(true);
        }

        private void c(int i) {
            LiveGiftGroupViewNew.this.g.a(new d(17, Integer.valueOf(i)));
            com.bytedance.android.livesdk.gift.util.a.a(new GiftStateMachineConfig.b.n(LiveGiftGroupViewNew.this.f, i, 0));
            h();
        }
    }
}
