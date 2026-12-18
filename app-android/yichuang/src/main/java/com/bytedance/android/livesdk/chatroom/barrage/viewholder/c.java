package com.bytedance.android.livesdk.chatroom.barrage.viewholder;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.FansClubData;
import com.bytedance.android.live.base.model.user.FraternityInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.emoji.api.a_;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.uikit.c.b;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.chatroom.viewmodule.BarrageWidget;
import com.bytedance.android.livesdk.message.model.eg;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.depend.model.TextImageModel;
import com.ss.ugc.live.barrage.barrage.ViewWrapperBarrage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;

/* compiled from: BarrageViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c {
    public final View a;
    private final BarrageWidget b;
    private final ImageView c;
    private final ImageView d;
    private final ImageView e;
    private final TextView f;
    private final ImageView g;
    private final TextView h;
    private final TextView i;
    private final ImageView j;
    private final ImageView k;
    private final TextView l;
    private byte m = 0;

    public c(View view, BarrageWidget barrageWidget) {
        this.a = view;
        this.b = barrageWidget;
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_content, "id", "tv_content")), TextView.class, "com.byted.broadcast.lite");
        this.i = textView;
        if (AppConstants.IS_I18N && Build.VERSION.SDK_INT >= 17 && !b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            textView.setTextDirection(3);
        }
        this.c = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.head_view, "id", "head_view")), ImageView.class, "com.byted.broadcast.lite");
        this.d = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_honor, "id", "iv_honor")), ImageView.class, "com.byted.broadcast.lite");
        this.e = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.fans_group_icon, "id", "fans_group_icon")), ImageView.class, "com.byted.broadcast.lite");
        this.f = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.fans_group_name, "id", "fans_group_name")), TextView.class, "com.byted.broadcast.lite");
        this.g = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.fraternity_icon, "id", "fraternity_icon")), ImageView.class, "com.byted.broadcast.lite");
        this.h = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.fraternity_name, "id", "fraternity_name")), TextView.class, "com.byted.broadcast.lite");
        this.j = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.bg_head_view, "id", "bg_head_view")), ImageView.class, "com.byted.broadcast.lite");
        this.l = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_nick_name, "id", "tv_nick_name")), TextView.class, "com.byted.broadcast.lite");
        this.k = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.special_medal, "id", "special_medal")), ImageView.class, "com.byted.broadcast.lite");
    }

    public void a(eg egVar) {
        this.m = (byte) 0;
        this.c.setImageBitmap(null);
        this.i.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_barrage_normal, "drawable", "ttlive_bg_barrage_normal"));
        this.c.setImageBitmap(null);
        ImageView imageView = this.j;
        if (imageView != null) {
            imageView.setImageBitmap(null);
        }
        this.d.setImageBitmap(null);
        this.d.setVisibility(8);
        ImageView imageView2 = this.e;
        if (imageView2 != null) {
            imageView2.setImageBitmap(null);
            this.f.setText((CharSequence) null);
            this.e.setVisibility(8);
            this.f.setVisibility(8);
        }
        this.g.setImageBitmap(null);
        this.h.setText((CharSequence) null);
        this.g.setVisibility(8);
        this.h.setVisibility(8);
        this.i.setText(((a) ZeusTransformUtils.preCheckCast(e.a(a.class), a.class, "com.byted.broadcast.lite")).parseEmojiWithFontSize((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), egVar.c(), this.i.getTextSize(), false));
        this.l.setText(egVar.d().getNickName());
        this.i.forceLayout();
        this.l.forceLayout();
        this.l.measure(0, 0);
        this.i.measure(0, 0);
        if (this.i.getMeasuredWidth() < this.l.getMeasuredWidth()) {
            this.i.setWidth(this.l.getMeasuredWidth());
        }
        if (egVar.d() != null && !TextUtils.isEmpty(egVar.d().getSpecialId())) {
            this.k.setVisibility(0);
        } else {
            this.k.setVisibility(8);
        }
    }

    public void a(eg egVar, final g gVar) {
        final FansClubData fansClubData;
        ImageModel background;
        boolean z = true;
        if (egVar.d() != null) {
            ((IHostFrescoHelper) ZeusTransformUtils.preCheckCast(e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite")).loadFirstAvailableImageBitmap(egVar.d().getAvatarThumb(), new IHostFrescoHelper.GetBitmapCallBack() { // from class: com.bytedance.android.livesdk.chatroom.barrage.d.c.1
                @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
                public void onNewResultImpl(Bitmap bitmap) {
                    Bitmap a;
                    if (bitmap == null || bitmap.isRecycled() || (a = com.bytedance.android.livesdk.gift.effect.c.a.a.a(bitmap)) == null || a.isRecycled()) {
                        return;
                    }
                    c.this.c.setImageBitmap(a);
                    c.this.a((byte) 1, gVar);
                }

                @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
                public void fail(IHostFrescoHelper.BitmapDataSource bitmapDataSource) {
                    c.this.a((byte) 1, gVar, false);
                }
            });
        } else {
            a((byte) 1, gVar, false);
        }
        if (egVar.d() != null && egVar.d().getUserHonor() != null && egVar.d().getUserHonor().f() > 0) {
            ((IHostFrescoHelper) ZeusTransformUtils.preCheckCast(e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite")).loadFirstAvailableImageBitmap(egVar.d().getUserHonor().e(), new IHostFrescoHelper.GetBitmapCallBack() { // from class: com.bytedance.android.livesdk.chatroom.barrage.d.c.2
                @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
                public void onNewResultImpl(Bitmap bitmap) {
                    if (bitmap == null || bitmap.isRecycled()) {
                        return;
                    }
                    c.this.d.setImageBitmap(c.b(bitmap));
                    c.this.d.setVisibility(0);
                    c.this.a((byte) 2, gVar);
                }

                @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
                public void fail(IHostFrescoHelper.BitmapDataSource bitmapDataSource) {
                    c.this.a((byte) 2, gVar, false);
                }
            });
        } else {
            a((byte) 2, gVar, false);
        }
        if (egVar.f() != null) {
            if (egVar.f().a() != null && egVar.f().a().getUrls() != null) {
                ((INetworkService) ZeusTransformUtils.preCheckCast(e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite")).loadNinePatchDrawable(egVar.f().a(), this.i, b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.barrage.d.-$$Lambda$c$0NO4iwiRxaJCaQTT_kZb8W6AtEY
                    @Override // java.lang.Runnable
                    public final void run() {
                        c.this.a(gVar);
                    }
                });
            } else {
                a((byte) 4, gVar, false);
            }
            if (egVar.f().b() != null && this.j != null) {
                ((IHostFrescoHelper) ZeusTransformUtils.preCheckCast(e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite")).loadFirstAvailableImageBitmap(egVar.f().b(), new IHostFrescoHelper.GetBitmapCallBack() { // from class: com.bytedance.android.livesdk.chatroom.barrage.d.c.3
                    @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
                    public void onNewResultImpl(Bitmap bitmap) {
                        if (bitmap == null || bitmap.isRecycled()) {
                            return;
                        }
                        c.this.j.setImageBitmap(bitmap.copy(Bitmap.Config.ARGB_8888, true));
                        c.this.a((byte) 8, gVar);
                    }

                    @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
                    public void fail(IHostFrescoHelper.BitmapDataSource bitmapDataSource) {
                        c.this.a((byte) 8, gVar, false);
                    }
                });
            } else {
                a((byte) 8, gVar, false);
            }
        } else {
            a((byte) 12, gVar, false);
        }
        User d = egVar.d();
        if (d != null && d.getFansClub() != null) {
            if (FansClubData.isValid(d.getFansClub().getData())) {
                fansClubData = d.getFansClub().getData();
            } else {
                fansClubData = d.getFansClub().getPreferData() != null ? (FansClubData) ZeusTransformUtils.preCheckCast(d.getFansClub().getPreferData().get(1), FansClubData.class, "com.byted.broadcast.lite") : null;
            }
            if (FansClubData.isValid(fansClubData) && fansClubData.userFansClubStatus == 1 && fansClubData.badge != null && fansClubData.badge.icons != null && fansClubData.badge.icons.get(2) != null) {
                TextImageModel textImageModel = new TextImageModel((ImageModel) ZeusTransformUtils.preCheckCast(fansClubData.badge.icons.get(2), ImageModel.class, "com.byted.broadcast.lite"), 1);
                textImageModel.setContent(fansClubData.clubName);
                ((y) ZeusTransformUtils.preCheckCast(l.a((ImageModel) textImageModel).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(this.b.autoDispose()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.barrage.d.-$$Lambda$c$K4Dy_-8Vh2KgBDDcD2h5defB3Zw
                    public final void accept(Object obj) {
                        c.this.a(fansClubData, gVar, (Bitmap) obj);
                    }
                }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.barrage.d.-$$Lambda$c$0bMGHK4Z4pauhVd04v6uLZXkr6g
                    public final void accept(Object obj) {
                        c.this.b(gVar, (Throwable) obj);
                    }
                });
            } else {
                a((byte) 16, gVar, false);
            }
            FraternityInfo fraternityInfo = d.getFraternityInfo();
            if (this.g != null && this.h != null) {
                if (fraternityInfo != null && fraternityInfo.isValid() && (background = fraternityInfo.getBackground()) != null) {
                    final TextImageModel textImageModel2 = new TextImageModel(background, 4);
                    textImageModel2.setContent(fraternityInfo.getName());
                    try {
                        textImageModel2.setColor(Color.parseColor(fraternityInfo.getFontColor()));
                    } catch (IllegalArgumentException e) {
                        com.bytedance.android.live.core.b_.a.a("BarrageViewHolder", e);
                    }
                    ((y) ZeusTransformUtils.preCheckCast(l.a((ImageModel) textImageModel2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(this.b.autoDispose()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.barrage.d.-$$Lambda$c$b3amu5mF6v4wvvu1oC_J1I45PQM
                        public final void accept(Object obj) {
                            c.this.a(textImageModel2, gVar, (Bitmap) obj);
                        }
                    }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.barrage.d.-$$Lambda$c$CmpepKqdjWy_MVdWoXfLesp9gRA
                        public final void accept(Object obj) {
                            c.this.a(gVar, (Throwable) obj);
                        }
                    });
                    z = false;
                }
                if (z) {
                    a((byte) 32, gVar, false);
                    return;
                }
                return;
            }
            a((byte) 32, gVar, false);
            return;
        }
        a((byte) 48, gVar, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(g gVar) {
        a((byte) 4, gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(FansClubData fansClubData, g gVar, Bitmap bitmap) throws Exception {
        if (bitmap == null || bitmap.isRecycled()) {
            this.e.setVisibility(8);
            this.f.setVisibility(8);
            return;
        }
        this.e.setImageBitmap(bitmap.copy(Bitmap.Config.ARGB_8888, true));
        this.f.setText(fansClubData.clubName);
        this.e.setVisibility(0);
        this.f.setVisibility(0);
        a((byte) 16, gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(g gVar, Throwable th) throws Exception {
        j.b().a(5, th.getStackTrace());
        a((byte) 16, gVar, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(TextImageModel textImageModel, g gVar, Bitmap bitmap) throws Exception {
        if (bitmap == null || bitmap.isRecycled()) {
            this.g.setVisibility(8);
            this.h.setVisibility(8);
            return;
        }
        this.g.setImageBitmap(bitmap.copy(Bitmap.Config.ARGB_8888, true));
        this.h.setText(textImageModel.getContent());
        this.h.setTextColor(textImageModel.getColor());
        this.g.setVisibility(0);
        this.h.setVisibility(0);
        a((byte) 32, gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(g gVar, Throwable th) throws Exception {
        j.b().a(5, th.getStackTrace());
        a((byte) 32, gVar, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap b(Bitmap bitmap) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        RectF rectF = new RectF(rect);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas.drawOval(rectF, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return createBitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(byte b, g gVar) {
        a(b, gVar, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(byte b, g gVar, boolean z) {
        this.m = (byte) (b | this.m);
        if (gVar == null) {
            return;
        }
        if (z) {
            gVar.s();
        }
        if (this.m == 63) {
            gVar.t();
            this.b.a(this);
        }
    }
}
