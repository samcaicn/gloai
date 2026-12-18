package com.bytedance.android.livesdk.feed.i_;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livehostapi.business.depend.ad.IAdConvertWidgetUpdateListener;
import com.bytedance.android.livehostapi.business.depend.ad.IAdViewTrackService;
import com.bytedance.android.livehostapi.business.depend.ad.IHostDislikeListener;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.feed.context.LiveFeedContext;
import com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd;
import com.bytedance.android.livesdkapi.feed.ILiveRoomListDataSource;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: HotsoonLiveAdViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d extends com.bytedance.android.live.core.g.a<FeedItem> {
    protected final com.bytedance.android.livesdk.feed.c_.b a;
    protected final com.bytedance.android.livesdk.feed.k_.c b;
    private HSImageView c;
    private TextView d;
    private TextView e;
    private TextView f;
    private ImageView g;
    private int h;
    private FeedItem i;
    private View j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;
    private IAdConvertWidgetUpdateListener o;
    private PublishSubject<Object> p;
    private PublishSubject<Object> q;
    private IAdViewTrackService r;

    public String k() {
        return "feed_ad";
    }

    public int m() {
        return 1;
    }

    public /* synthetic */ void a(Object obj, int i) {
        a((FeedItem) ZeusTransformUtils.preCheckCast(obj, FeedItem.class, "com.byted.broadcast.lite"), i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(View view, com.bytedance.android.livesdk.feed.dislike.a aVar, com.bytedance.android.livesdk.feed.c_.b bVar, com.bytedance.android.livesdk.feed.k_.c cVar, com.bytedance.android.livesdk.feed.repository.a aVar2, ILiveRoomListDataSource iLiveRoomListDataSource, PublishSubject<FeedItem> publishSubject, PublishSubject<Boolean> publishSubject2, PublishSubject<Object> publishSubject3, PublishSubject<Object> publishSubject4) {
        super(view);
        com.bytedance.android.livesdk.feed.c_.b bVar2 = (com.bytedance.android.livesdk.feed.c_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.c_.b.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.feed.repository.a aVar3 = (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite");
        this.h = -1;
        boolean z = false;
        this.m = false;
        this.c = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_ad_cover, "id", "iv_ad_cover")), HSImageView.class, "com.byted.broadcast.lite");
        this.d = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.title, "id", IHostAction.BUNDLE_TITLE)), TextView.class, "com.byted.broadcast.lite");
        this.e = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_ad_button, "id", "tv_ad_button")), TextView.class, "com.byted.broadcast.lite");
        this.g = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_left_icon, "id", "iv_left_icon")), ImageView.class, "com.byted.broadcast.lite");
        this.j = view.findViewById(ZeusTransformUtils.mapRes(R.id.ad_view_convert, "id", "ad_view_convert"));
        this.f = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_ad_label, "id", "ttlive_ad_label")), TextView.class, "com.byted.broadcast.lite");
        this.o = new IAdConvertWidgetUpdateListener() { // from class: com.bytedance.android.livesdk.feed.i_.-$$Lambda$d$KChwpr2LkkRQevCU1wGltlsKraI
            @Override // com.bytedance.android.livehostapi.business.depend.ad.IAdConvertWidgetUpdateListener
            public final void adConvertWidgetUpdateCallBack(boolean z2, Drawable drawable, String str, int i, int i2) {
                d.this.a(z2, drawable, str, i, i2);
            }
        };
        if (cVar != null && aVar3 != null && aVar3.b(cVar.b())) {
            z = true;
        }
        this.k = z;
        this.a = bVar2;
        this.b = cVar;
        this.p = publishSubject3;
        this.q = publishSubject4;
        this.r = LiveFeedContext.hostService().hsHostFunc().provideViewTrackService();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z, Drawable drawable, String str, int i, int i2) {
        Log.d("Feed_ad", "percent = " + i);
        this.g.setVisibility(z ? 0 : 4);
        this.g.setImageDrawable(drawable);
        this.e.setText(str);
    }

    public void a(final FeedItem feedItem, int i) {
        this.i = feedItem;
        h();
        if (this.h <= 0) {
            this.h = UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.c.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        }
        HSImageView hSImageView = this.c;
        int i2 = this.h;
        hSImageView.setLayoutParams(new RelativeLayout.LayoutParams(i2, i2));
        if (feedItem == null || !ZeusTransformUtils.instanceOf(feedItem.item, HotsoonAd.class)) {
            return;
        }
        HotsoonAd hotsoonAd = (HotsoonAd) ZeusTransformUtils.preCheckCast(feedItem.item, HotsoonAd.class, "com.byted.broadcast.lite");
        this.d.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.feed.i_.-$$Lambda$d$jidWuQyQacCktc_PtEYucrrobBk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d.this.c(feedItem, view);
            }
        });
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.feed.i_.-$$Lambda$d$0DqlLNyDPZ0B8dL5GyEwch1JIPg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d.this.b(feedItem, view);
            }
        });
        if (this.k) {
            this.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.bytedance.android.livesdk.feed.i_.-$$Lambda$d$wig9DHLWO8QjAIL29VfBsh2YFM8
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    boolean a;
                    a = d.this.a(view);
                    return a;
                }
            });
        } else {
            this.itemView.setOnLongClickListener(null);
        }
        this.j.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.feed.i_.-$$Lambda$d$VGzkbzUUM0RoW7VgoPVxYx7QKTY
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d.this.a(feedItem, view);
            }
        });
        if (!CollectionUtils.isEmpty(hotsoonAd.getImageList()) && hotsoonAd.getImageList().get(0) != null && !CollectionUtils.isEmpty(((HotsoonAd.SimpleImage) ZeusTransformUtils.preCheckCast(hotsoonAd.getImageList().get(0), HotsoonAd.SimpleImage.class, "com.byted.broadcast.lite")).getUrlList())) {
            this.c.setImageURI((String) ZeusTransformUtils.preCheckCast(((HotsoonAd.SimpleImage) ZeusTransformUtils.preCheckCast(hotsoonAd.getImageList().get(0), HotsoonAd.SimpleImage.class, "com.byted.broadcast.lite")).getUrlList().get(0), String.class, "com.byted.broadcast.lite"));
        }
        if (!TextUtils.isEmpty(hotsoonAd.getTitle())) {
            this.d.setText(hotsoonAd.getTitle());
            this.d.setVisibility(0);
        } else {
            this.d.setVisibility(8);
        }
        if (!TextUtils.isEmpty(hotsoonAd.getLabel())) {
            this.f.setText(hotsoonAd.getLabel());
        }
        this.e.setText(hotsoonAd.getButtonText());
        f();
        PublishSubject<Object> publishSubject = this.p;
        if (publishSubject != null) {
            a(publishSubject.subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.i_.-$$Lambda$d$46iz5MY6AQlE9EV8Yz_6ALbpcGM
                public final void accept(Object obj) {
                    d.this.c(obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.feed.i_.-$$Lambda$lWHeFLNpgoRF5Mc-qX9gHqhQJaQ
                public final void accept(Object obj) {
                    ((Throwable) obj).printStackTrace();
                }
            }));
        }
        PublishSubject<Object> publishSubject2 = this.q;
        if (publishSubject2 != null) {
            a(publishSubject2.subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.i_.-$$Lambda$d$hSl-E1omG36WdRq9_zgnR5ipXuI
                public final void accept(Object obj) {
                    d.this.b(obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.feed.i_.-$$Lambda$lWHeFLNpgoRF5Mc-qX9gHqhQJaQ
                public final void accept(Object obj) {
                    ((Throwable) obj).printStackTrace();
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(FeedItem feedItem, View view) {
        b(feedItem, 1);
        a(IHostAction.BUNDLE_TITLE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(FeedItem feedItem, View view) {
        b(feedItem, 2);
        a("image");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(View view) {
        boolean o = o();
        if (o) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
        }
        return o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(FeedItem feedItem, View view) {
        b(feedItem, 3);
        if (feedItem == null || feedItem.item == null || !ZeusTransformUtils.instanceOf(feedItem.item, HotsoonAd.class) || TextUtils.equals(((HotsoonAd) ZeusTransformUtils.preCheckCast(feedItem.item, HotsoonAd.class, "com.byted.broadcast.lite")).getType(), "app")) {
            return;
        }
        a("more_button");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(Object obj) throws Exception {
        r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Object obj) throws Exception {
        s();
    }

    public void b(FeedItem feedItem, int i) {
        if (feedItem == null || feedItem.item == null || !ZeusTransformUtils.instanceOf(feedItem.item, HotsoonAd.class)) {
            return;
        }
        int i2 = -1;
        HotsoonAd hotsoonAd = (HotsoonAd) ZeusTransformUtils.preCheckCast(feedItem.item, HotsoonAd.class, "com.byted.broadcast.lite");
        if (i == 1 || i == 2) {
            if (hotsoonAd.getDisplayType() == 1) {
                i2 = 1;
            } else {
                i2 = hotsoonAd.isUseCompoundLandPage() ? 3 : 2;
            }
        }
        if (i == 3) {
            i2 = 4;
        }
        LiveFeedContext.hostService().hsHostFunc().onAdActionCLick((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), feedItem.adJSONObject, i2, new Object[0]);
    }

    public void a() {
        super.a();
        g();
        i();
    }

    public void f() {
        LiveFeedContext.hostService().hsHostFunc().tryBindDownloadManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.itemView.hashCode(), this.o, this.i.adJSONObject);
    }

    public void g() {
        if (this.i != null) {
            LiveFeedContext.hostService().hsHostFunc().tryUnBindDowloadManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.itemView.hashCode(), this.i.adJSONObject);
        }
    }

    private boolean o() {
        int[] iArr = new int[2];
        this.itemView.getLocationInWindow(iArr);
        int[] iArr2 = new int[2];
        View view = (View) ZeusTransformUtils.preCheckCast(this.itemView.getParent(), View.class, "com.byted.broadcast.lite");
        view.getLocationInWindow(iArr2);
        int a = an.a(78.0f);
        int max = Math.max(0, iArr2[1] - iArr[1]);
        int height = (this.itemView.getHeight() - max) - Math.max(0, ((iArr[1] + this.itemView.getHeight()) - iArr2[1]) - view.getHeight());
        float f = a / 2.0f;
        if (height < (this.itemView.getHeight() / 2.0f) + f) {
            return false;
        }
        View inflate = ZeusTransformUtils.inflate((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.layout.ttlive_feed_popup_window_dislike_with_mask, "layout", "ttlive_feed_popup_window_dislike_with_mask"), (ViewGroup) null, "com.byted.broadcast.lite");
        View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.dis_btn, "id", "dis_btn"));
        ((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(findViewById.getLayoutParams(), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite")).topMargin = (int) (((this.itemView.getHeight() / 2.0f) - f) - max);
        final PopupWindow popupWindow = new PopupWindow(inflate, this.itemView.getWidth(), height, true);
        inflate.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.feed.i_.-$$Lambda$d$n7q96Nc_JKg-uoVBbxGg85t2Vfk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                popupWindow.dismiss();
            }
        });
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.feed.i_.-$$Lambda$d$GVM_0FvhsQLIl6zF7T7sYgr56VM
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                d.this.a(popupWindow, view2);
            }
        });
        popupWindow.showAtLocation(this.itemView, 51, iArr[0], iArr[1] + max);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(PopupWindow popupWindow, View view) {
        p();
        popupWindow.dismiss();
    }

    private void p() {
        this.a.b(this.b, String.valueOf(this.i.item.getId()));
        LiveFeedContext.hostService().hsHostFunc().onDislikeAd((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.i.adJSONObject, null);
        com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.string.ttlive_feed_dislike_video_success, "string", "ttlive_feed_dislike_video_success"));
    }

    private void q() {
        this.a.b(this.b, String.valueOf(this.i.item.getId()));
        com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.string.ttlive_feed_dislike_video_success, "string", "ttlive_feed_dislike_video_success"));
        this.l = false;
    }

    public void c() {
        super.c();
        j();
        l();
    }

    public void h() {
        if (this.m) {
            return;
        }
        this.m = true;
        if (this.i != null) {
            LiveFeedContext.hostService().hsHostFunc().bindHost((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.i.adJSONObject, new IHostDislikeListener() { // from class: com.bytedance.android.livesdk.feed.i_.d.1
                @Override // com.bytedance.android.livehostapi.business.depend.ad.IHostDislikeListener
                public void onDislike(String str, boolean z) {
                    if (str.equals(((HotsoonAd) ZeusTransformUtils.preCheckCast(d.this.i.item, HotsoonAd.class, "com.byted.broadcast.lite")).getHostMixId())) {
                        d.this.l = true;
                        d.this.n = z;
                    }
                }
            });
        }
    }

    public void i() {
        if (this.m) {
            this.m = false;
            if (this.i != null) {
                LiveFeedContext.hostService().hsHostFunc().unBindHost((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.i.adJSONObject);
            }
        }
    }

    public void j() {
        FeedItem feedItem = this.i;
        if (feedItem == null || feedItem.item == null || !ZeusTransformUtils.instanceOf(this.i.item, HotsoonAd.class)) {
            return;
        }
        HotsoonAd hotsoonAd = (HotsoonAd) ZeusTransformUtils.preCheckCast(this.i.item, HotsoonAd.class, "com.byted.broadcast.lite");
        LiveFeedContext.hostService().hsHostFunc().adLog((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), k(), "show", hotsoonAd.getId(), 0L, hotsoonAd.buildEventCommonParams());
        LiveFeedContext.hostService().hsHostFunc().sendAdStats((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), hotsoonAd.getTrackUrlList(), false, this.i.adJSONObject, "show");
    }

    public void a(String str) {
        FeedItem feedItem = this.i;
        if (feedItem == null || feedItem.item == null || !ZeusTransformUtils.instanceOf(this.i.item, HotsoonAd.class)) {
            return;
        }
        HotsoonAd hotsoonAd = (HotsoonAd) ZeusTransformUtils.preCheckCast(this.i.item, HotsoonAd.class, "com.byted.broadcast.lite");
        if (hotsoonAd.getType().equals("app")) {
            LiveFeedContext.hostService().hsHostFunc().onClickEvent((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.i.adJSONObject, k(), str, true);
        } else {
            LiveFeedContext.hostService().hsHostFunc().adLog((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), k(), "click", hotsoonAd.getId(), 0L, hotsoonAd.buildEventCommonParams(str, 0L));
            LiveFeedContext.hostService().hsHostFunc().sendAdStats((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), hotsoonAd.getClickTrackUrlList(), true, this.i.adJSONObject, "click");
        }
    }

    public void l() {
        FeedItem feedItem;
        if (this.r == null || (feedItem = this.i) == null || feedItem.item == null || !ZeusTransformUtils.instanceOf(this.i.item, HotsoonAd.class)) {
            return;
        }
        this.r.bind(((HotsoonAd) ZeusTransformUtils.preCheckCast(this.i.item, HotsoonAd.class, "com.byted.broadcast.lite")).getTrackMixId(m()), this.itemView);
    }

    public void n() {
        FeedItem feedItem;
        if (this.r == null || (feedItem = this.i) == null || feedItem.item == null || !ZeusTransformUtils.instanceOf(this.i.item, HotsoonAd.class)) {
            return;
        }
        HotsoonAd hotsoonAd = (HotsoonAd) ZeusTransformUtils.preCheckCast(this.i.item, HotsoonAd.class, "com.byted.broadcast.lite");
        try {
            JSONObject unbind = this.r.unbind(hotsoonAd.getTrackMixId(m()));
            JSONObject buildEventCommonParams = hotsoonAd.buildEventCommonParams();
            if (unbind != null) {
                long optLong = unbind.optLong("duration", 0L);
                unbind.put("play_50", unbind.optLong("play_100", 0L));
                unbind.remove("duration");
                buildEventCommonParams.put("duration", optLong);
                buildEventCommonParams.put("ad_extra_data", unbind);
            }
            LiveFeedContext.hostService().hsHostFunc().adLog((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "feed_ad", "show_over", hotsoonAd.getId(), 0L, buildEventCommonParams);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public void d() {
        super.d();
        n();
    }

    private void r() {
        f();
        l();
        if (this.l) {
            q();
            this.l = false;
        }
        if (this.n) {
            LiveFeedContext.hostService().hsHostFunc().onDislikeAd((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.i.adJSONObject, null);
        }
        IAdViewTrackService iAdViewTrackService = this.r;
        if (iAdViewTrackService != null) {
            iAdViewTrackService.resume(((HotsoonAd) ZeusTransformUtils.preCheckCast(this.i.item, HotsoonAd.class, "com.byted.broadcast.lite")).getTrackMixId(m()));
        }
    }

    private void s() {
        IAdViewTrackService iAdViewTrackService = this.r;
        if (iAdViewTrackService != null) {
            iAdViewTrackService.pause(((HotsoonAd) ZeusTransformUtils.preCheckCast(this.i.item, HotsoonAd.class, "com.byted.broadcast.lite")).getTrackMixId(m()));
        }
    }
}
