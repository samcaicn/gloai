package com.bytedance.android.livesdk.banner.ad;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.ak;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdkapi.depend.model.live.BannerInRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;

/* compiled from: BannerAdView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends RelativeLayout implements View.OnClickListener {
    private View a;
    private HSImageView b;
    private boolean c;
    private BannerInRoom d;
    private boolean e;

    public b(Context context) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), null);
    }

    public b(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public b(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r2.<init>(r3, r4, r5)
            r2.a(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.banner.ad.b.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void a(Context context) {
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_banner_ad, "layout", "ttlive_banner_ad"), this, true, "com.byted.broadcast.lite");
        setOnClickListener(this);
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.fl_close_banner, "id", "fl_close_banner"));
        this.a = findViewById;
        findViewById.setOnClickListener(this);
        this.b = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.iv_banner, "id", "iv_banner")), HSImageView.class, "com.byted.broadcast.lite");
    }

    public void a(BannerInRoom bannerInRoom) {
        this.d = bannerInRoom;
        if (this.c || bannerInRoom.getImage() == null) {
            return;
        }
        setTag(bannerInRoom);
        this.a.setTag(bannerInRoom);
        a(this.b, bannerInRoom.getImage());
        if (this.e) {
            return;
        }
        a("livesdk_game_ad_banner_show");
        this.e = true;
    }

    private void a(final HSImageView hSImageView, ImageModel imageModel) {
        if (hSImageView == null || imageModel == null) {
            return;
        }
        l.a(imageModel).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.banner.ad.-$$Lambda$b$VzAOrGyCvZkZaa64RqD9_sOfESI
            public final void accept(Object obj) {
                b.this.a(hSImageView, (Bitmap) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(HSImageView hSImageView, Bitmap bitmap) throws Exception {
        if (bitmap == null) {
            return;
        }
        hSImageView.setImageDrawable(new BitmapDrawable(bitmap));
        UIUtils.setViewVisibility(this, 0);
        com.bytedance.android.livesdk.ak.a.a().a(new a(true));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == ZeusTransformUtils.mapRes(R.id.fl_close_banner, "id", "fl_close_banner")) {
            a(view);
            return;
        }
        if (ak.a()) {
            if (!NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_no_network, "string", "ttlive_live_no_network"));
                return;
            }
            Object tag = view.getTag();
            if (ZeusTransformUtils.instanceOf(tag, BannerInRoom.class)) {
                com.bytedance.android.livesdk.chatroom.helper.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (BannerInRoom) ZeusTransformUtils.preCheckCast(tag, BannerInRoom.class, "com.byted.broadcast.lite"));
                a("livesdk_game_ad_banner_click");
            }
        }
    }

    private void a(View view) {
        if (ZeusTransformUtils.instanceOf(getParent(), View.class)) {
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(getParent(), View.class, "com.byted.broadcast.lite"), 8);
        }
        this.c = true;
        com.bytedance.android.livesdk.ak.a.a().a(new a(false));
        a("livesdk_game_ad_banner_close");
    }

    public void a(String str) {
        HashMap hashMap = new HashMap();
        BannerInRoom bannerInRoom = this.d;
        hashMap.put("banner_name", bannerInRoom != null ? bannerInRoom.getTitle() : "");
        BannerInRoom bannerInRoom2 = this.d;
        hashMap.put("banner_id", bannerInRoom2 != null ? String.valueOf(bannerInRoom2.getId()) : "");
        h.a().a(str, hashMap, new Object[]{new s().a("live_detail"), Room.class});
    }
}
