package com.bytedance.android.live.recharge.period.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.viewpager.widget.PagerAdapter;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.recharge.period.model.PeriodCardResult;
import com.bytedance.android.live.recharge.period.model.SingleCardInfo;
import com.bytedance.android.live.recharge.view.ShadowView;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.bs;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: PeriodViewPagerAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ \u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\f2\u0006\u0010-\u001a\u00020.H\u0016J\b\u0010/\u001a\u00020\fH\u0016J\u0010\u00100\u001a\u0004\u0018\u0001012\u0006\u0010,\u001a\u00020\fJ\u0015\u00102\u001a\u0004\u0018\u00010\f2\u0006\u0010,\u001a\u00020\f¢\u0006\u0002\u00103J\u0010\u00104\u001a\u0004\u0018\u00010&2\u0006\u0010,\u001a\u00020\fJ\u0010\u00105\u001a\u00020\u00142\u0006\u0010,\u001a\u00020\fH\u0016J\b\u00106\u001a\u00020)H\u0002J\b\u00107\u001a\u000208H\u0002J\u0018\u00109\u001a\u00020.2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\fH\u0016J\u0018\u0010:\u001a\u00020\t2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020.H\u0016J\u000e\u0010>\u001a\u00020)2\u0006\u0010,\u001a\u00020\fR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u001e\"\u0004\b\u001f\u0010 R\u000e\u0010!\u001a\u00020\fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010$\u001a\u0012\u0012\u0004\u0012\u00020&0%j\b\u0012\u0004\u0012\u00020&`'X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/bytedance/android/live/recharge/period/adapter/PeriodViewPagerAdapter;", "Landroidx/viewpager/widget/PagerAdapter;", "data", "Lcom/bytedance/android/live/recharge/period/model/PeriodCardResult;", "context", "Landroid/content/Context;", "itemClickCallback", "Lcom/bytedance/android/live/recharge/period/adapter/ItemClickCallback;", "isVertical", "", "(Lcom/bytedance/android/live/recharge/period/model/PeriodCardResult;Landroid/content/Context;Lcom/bytedance/android/live/recharge/period/adapter/ItemClickCallback;Z)V", "FULL_SCREEN_WIDTH", "", "PERIOD_PACKAGE_HEIGHT", "PERIOD_PACKAGE_IMG_HEIGHT", "PERIOD_PACKAGE_IMG_WIDTH", "PERIOD_PACKAGE_SHADOW_WIDTH", "VIEWPAGER_MARGIN_LEFT", "VIEWPAGER_MARGIN_RIGHT", "VIEWPAGER_WIDTH_ONE_CARD", "", "clickCallback", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "getData", "()Lcom/bytedance/android/live/recharge/period/model/PeriodCardResult;", "setData", "(Lcom/bytedance/android/live/recharge/period/model/PeriodCardResult;)V", "()Z", "setVertical", "(Z)V", "itemImgIndex", "itemShadowIndex", "pageWidth", "viewList", "Ljava/util/ArrayList;", "Landroid/widget/RelativeLayout;", "Lkotlin/collections/ArrayList;", "destroyItem", "", "container", "Landroid/view/ViewGroup;", "position", "object", "", "getCount", "getCurrentPeriodCard", "Lcom/bytedance/android/live/recharge/period/model/SingleCardInfo;", "getCurrentPeriodCardType", "(I)Ljava/lang/Integer;", "getItem", "getPageWidth", "initData", "initImageView", "Landroid/widget/ImageView;", "instantiateItem", "isViewFromObject", "view", "Landroid/view/View;", "obj", "setShadowVisible", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.recharge.d.a_.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PeriodViewPagerAdapter extends PagerAdapter {
    private final int a;
    private final int b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;
    private final int g;
    private final float h;
    private final ArrayList<RelativeLayout> i;
    private ItemClickCallback j;
    private final int k;
    private final int l;
    private float m;
    private PeriodCardResult n;
    private Context o;
    private boolean p;

    public PeriodViewPagerAdapter(PeriodCardResult periodCardResult, Context context, ItemClickCallback itemClickCallback, boolean z) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ItemClickCallback itemClickCallback2 = (ItemClickCallback) ZeusTransformUtils.wrapperContextForParams(itemClickCallback, ItemClickCallback.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        this.n = periodCardResult;
        this.o = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.p = z;
        this.a = an.a(173.0f);
        this.b = an.a(288.0f);
        this.c = an.a(168.0f);
        this.d = an.a(252.0f);
        this.e = an.a(15.0f);
        this.f = an.a(16.0f);
        this.g = bs.a(this.o);
        this.h = 1.0f;
        ArrayList<RelativeLayout> arrayList = new ArrayList<>();
        this.i = arrayList;
        this.l = 1;
        this.m = 1.0f;
        arrayList.clear();
        this.j = itemClickCallback2;
        a();
        a(0);
    }

    /* renamed from: getContext, reason: from getter */
    public final Context getO() {
        return this.o;
    }

    private final void a() {
        List<SingleCardInfo> a2;
        PeriodCardResult periodCardResult = this.n;
        if (periodCardResult != null && (a2 = periodCardResult.a()) != null) {
            int i = 0;
            for (Object obj : (Iterable) ZeusTransformUtils.preCheckCast(a2, Iterable.class, "com.byted.broadcast.lite")) {
                int i2 = i + 1;
                if (i < 0) {
                    s.b();
                }
                SingleCardInfo singleCardInfo = (SingleCardInfo) ZeusTransformUtils.preCheckCast(obj, SingleCardInfo.class, "com.byted.broadcast.lite");
                ImageView b = b();
                ShadowView shadowView = new ShadowView(this.o, null, singleCardInfo.getCardType());
                com.bytedance.android.livesdk.chatroom.utils.l.a(b, singleCardInfo.getBeforeBuyIntroImage());
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(this.b, this.a);
                layoutParams.addRule(13);
                RelativeLayout relativeLayout = new RelativeLayout(this.o);
                relativeLayout.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                relativeLayout.setGravity(1);
                relativeLayout.addView((View) ZeusTransformUtils.preCheckCast(shadowView, View.class, "com.byted.broadcast.lite"), this.d, this.b);
                relativeLayout.addView((View) ZeusTransformUtils.preCheckCast(b, View.class, "com.byted.broadcast.lite"));
                View childAt = relativeLayout.getChildAt(this.k);
                l.b(childAt, "getChildAt(itemShadowIndex)");
                ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
                if (layoutParams2 == null) {
                    throw new u("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite")).setMargins(an.a(18.0f), an.a(19.0f), 0, 0);
                this.i.add(relativeLayout);
                i = i2;
            }
        }
        int i3 = this.g;
        int i4 = this.e;
        int i5 = this.f;
        int i6 = (i3 - i4) - i5;
        if (!this.p) {
            i6 = (i3 - i4) - i5;
        }
        if (i6 > 0) {
            this.m = this.b / i6;
        }
    }

    private final ImageView b() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.b, this.c);
        ImageView imageView = new ImageView(this.o);
        imageView.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        return imageView;
    }

    public Object instantiateItem(ViewGroup container, int position) {
        l.d(container, "container");
        RelativeLayout relativeLayout = this.i.get(position);
        l.b(relativeLayout, "viewList[position]");
        RelativeLayout relativeLayout2 = (RelativeLayout) ZeusTransformUtils.preCheckCast(relativeLayout, RelativeLayout.class, "com.byted.broadcast.lite");
        if (this.j != null) {
            relativeLayout2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new a(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        container.addView((View) ZeusTransformUtils.preCheckCast(relativeLayout2, View.class, "com.byted.broadcast.lite"));
        RelativeLayout relativeLayout3 = this.i.get(position);
        l.b(relativeLayout3, "viewList[position]");
        return relativeLayout3;
    }

    /* compiled from: PeriodViewPagerAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", v.a, "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.d.a_.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ItemClickCallback itemClickCallback;
            l.b(view, v.a);
            if (com.bytedance.android.livesdk.utils.s.a(view.getId()) || (itemClickCallback = PeriodViewPagerAdapter.this.j) == null) {
                return;
            }
            itemClickCallback.a(s.a((List) ZeusTransformUtils.preCheckCast(PeriodViewPagerAdapter.this.i, List.class, "com.byted.broadcast.lite"), view));
        }
    }

    public void destroyItem(ViewGroup container, int position, Object object) {
        l.d(container, "container");
        l.d(object, "object");
        container.removeView((View) ZeusTransformUtils.preCheckCast(this.i.get(position), View.class, "com.byted.broadcast.lite"));
    }

    public final void a(int i) {
        if (i > getCount()) {
            return;
        }
        int i2 = 0;
        for (Object obj : (Iterable) ZeusTransformUtils.preCheckCast(this.i, Iterable.class, "com.byted.broadcast.lite")) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                s.b();
            }
            RelativeLayout relativeLayout = (RelativeLayout) ZeusTransformUtils.preCheckCast(obj, RelativeLayout.class, "com.byted.broadcast.lite");
            if (i2 == i) {
                View childAt = relativeLayout.getChildAt(this.k);
                l.b(childAt, "item.getChildAt(itemShadowIndex)");
                childAt.setVisibility(0);
            } else {
                View childAt2 = relativeLayout.getChildAt(this.k);
                l.b(childAt2, "item.getChildAt(itemShadowIndex)");
                childAt2.setVisibility(4);
            }
            i2 = i3;
        }
    }

    public boolean isViewFromObject(View view, Object obj) {
        l.d(view, "view");
        l.d(obj, "obj");
        return l.a(view, obj);
    }

    public int getCount() {
        return this.i.size();
    }

    public float getPageWidth(int position) {
        if (this.i.size() == 1) {
            return this.h;
        }
        return this.m;
    }

    public final SingleCardInfo b(int i) {
        List<SingleCardInfo> a2;
        PeriodCardResult periodCardResult = this.n;
        if (periodCardResult == null || (a2 = periodCardResult.a()) == null) {
            return null;
        }
        return (SingleCardInfo) ZeusTransformUtils.preCheckCast(a2.get(i), SingleCardInfo.class, "com.byted.broadcast.lite");
    }

    public final Integer c(int i) {
        List<SingleCardInfo> a2;
        SingleCardInfo singleCardInfo;
        PeriodCardResult periodCardResult = this.n;
        if (periodCardResult == null || (a2 = periodCardResult.a()) == null || (singleCardInfo = (SingleCardInfo) ZeusTransformUtils.preCheckCast(a2.get(i), SingleCardInfo.class, "com.byted.broadcast.lite")) == null) {
            return null;
        }
        return Integer.valueOf(singleCardInfo.getCardType());
    }
}
