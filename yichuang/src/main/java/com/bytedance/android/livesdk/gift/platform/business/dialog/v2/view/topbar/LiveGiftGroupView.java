package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.c;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.GradientStrokeView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.LiveGiftGroupView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.d;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveGiftGroupView extends FrameLayout {
    private RecyclerView a;
    private a b;
    private List<com.bytedance.android.livesdk.gift.platform.core.model.b> c;
    private View d;
    private View e;
    private com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b f;
    private r g;
    private Room h;
    private boolean i;

    public LiveGiftGroupView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    public LiveGiftGroupView(Context context, AttributeSet attributeSet, int i) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), i);
        a();
    }

    private void a() {
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_top_gift_group_view, "layout", "ttlive_top_gift_group_view"), this, "com.byted.broadcast.lite");
        this.a = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.gift_group_list, "id", "gift_group_list")), RecyclerView.class, "com.byted.broadcast.lite");
        this.d = findViewById(ZeusTransformUtils.mapRes(R.id.start_board, "id", "start_board"));
        this.e = findViewById(ZeusTransformUtils.mapRes(R.id.end_board, "id", "end_board"));
        this.b = new a();
        this.a.setLayoutManager(new LinearLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 0, false));
        this.a.setAdapter(this.b);
        this.a.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.LiveGiftGroupView.1
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                if (ZeusTransformUtils.instanceOf(LiveGiftGroupView.this.a.getLayoutManager(), LinearLayoutManager.class)) {
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) ZeusTransformUtils.preCheckCast(LiveGiftGroupView.this.a.getLayoutManager(), LinearLayoutManager.class, "com.byted.broadcast.lite");
                    int findFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
                    int findLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
                    LiveGiftGroupView.this.d.setVisibility(findFirstCompletelyVisibleItemPosition == 0 ? 8 : 0);
                    LiveGiftGroupView.this.e.setVisibility(findLastCompletelyVisibleItemPosition != LiveGiftGroupView.this.c.size() + (-1) ? 0 : 8);
                }
            }
        });
        this.i = (((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_GIFT_PANEL_FUNCTION.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() & 2) == 2;
    }

    public void a(r rVar, Room room) {
        this.g = rVar;
        this.h = room;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class a extends RecyclerView.Adapter<b> {
        private a() {
        }

        public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            a((b) ZeusTransformUtils.preCheckCast(viewHolder, b.class, "com.byted.broadcast.lite"), i);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public b onCreateViewHolder(ViewGroup viewGroup, int i) {
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveGiftGroupView.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_base_gift_group_view_holder, "layout", "ttlive_base_gift_group_view_holder"), (ViewGroup) null, "com.byted.broadcast.lite");
            b bVar = new b(inflate);
            int dip2Px = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveGiftGroupView.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 114.0f);
            int dip2Px2 = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveGiftGroupView.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 106.0f);
            int dip2Px3 = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveGiftGroupView.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 34.0f);
            int dip2Px4 = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveGiftGroupView.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 16.0f);
            if (i != 1) {
                if (i == 0) {
                    bVar.itemView.setLayoutParams(new ViewGroup.LayoutParams(dip2Px2, dip2Px3));
                } else if (i == 2) {
                    bVar.itemView.setLayoutParams(new ViewGroup.LayoutParams(dip2Px, dip2Px3));
                }
                View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.gift_group_bg, "id", "gift_group_bg"));
                if (ZeusTransformUtils.instanceOf(findViewById.getLayoutParams(), ConstraintLayout.LayoutParams.class)) {
                    ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) ZeusTransformUtils.preCheckCast(findViewById.getLayoutParams(), ConstraintLayout.LayoutParams.class, "com.byted.broadcast.lite");
                    if (i == 0) {
                        layoutParams.leftMargin = dip2Px4;
                        layoutParams.setMarginStart(dip2Px4);
                    } else if (i == 2) {
                        layoutParams.rightMargin = dip2Px4;
                        layoutParams.setMarginEnd(dip2Px4);
                    }
                    findViewById.setLayoutParams(layoutParams);
                }
            }
            return bVar;
        }

        public void a(b bVar, int i) {
            if (LiveGiftGroupView.this.c == null) {
                return;
            }
            bVar.a((com.bytedance.android.livesdk.gift.platform.core.model.b) ZeusTransformUtils.preCheckCast(LiveGiftGroupView.this.c.get(i), com.bytedance.android.livesdk.gift.platform.core.model.b.class, "com.byted.broadcast.lite"));
        }

        public int getItemCount() {
            if (LiveGiftGroupView.this.c != null) {
                return LiveGiftGroupView.this.c.size();
            }
            return 0;
        }

        public int getItemViewType(int i) {
            if (LiveGiftGroupView.this.c == null) {
                return 1;
            }
            if (i == 0) {
                return 0;
            }
            return i == LiveGiftGroupView.this.c.size() - 1 ? 2 : 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class b extends RecyclerView.ViewHolder {
        private GradientStrokeView b;
        private TextView c;
        private TextView d;

        public b(View view) {
            super(view);
            this.b = (GradientStrokeView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.gift_group_bg, "id", "gift_group_bg")), GradientStrokeView.class, "com.byted.broadcast.lite");
            this.c = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.gift_group_count, "id", "gift_group_count")), TextView.class, "com.byted.broadcast.lite");
            this.d = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.gift_group_title, "id", "gift_group_title")), TextView.class, "com.byted.broadcast.lite");
        }

        public void a(final com.bytedance.android.livesdk.gift.platform.core.model.b bVar) {
            if (bVar == null) {
                return;
            }
            this.b.setShowStroke(bVar.c());
            this.c.setText(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveGiftGroupView.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_gift_prop_num, "string", "ttlive_live_gift_prop_num"), Integer.valueOf(bVar.a)));
            boolean z = !TextUtils.isEmpty(bVar.b);
            if (z) {
                this.d.setVisibility(0);
                this.d.setText(String.valueOf(bVar.b));
            } else {
                this.d.setVisibility(8);
            }
            if (ZeusTransformUtils.instanceOf(this.c.getLayoutParams(), ConstraintLayout.LayoutParams.class)) {
                ViewGroup.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.c.getLayoutParams(), ConstraintLayout.LayoutParams.class, "com.byted.broadcast.lite");
                ((ConstraintLayout.LayoutParams) layoutParams).topToTop = 0;
                ((ConstraintLayout.LayoutParams) layoutParams).bottomToBottom = z ? -1 : 0;
                this.c.setLayoutParams(layoutParams);
            }
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.-$$Lambda$LiveGiftGroupView$b$rLDFezhA69SYxLNP9sv6_ZWEr8k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LiveGiftGroupView.b.this.a(bVar, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(com.bytedance.android.livesdk.gift.platform.core.model.b bVar, View view) {
            c.a(LiveGiftGroupView.this.h, LiveGiftGroupView.this.f, bVar.a);
            if (LiveGiftGroupView.this.g != null) {
                LiveGiftGroupView.this.g.a(new d(10, bVar));
            }
        }
    }
}
