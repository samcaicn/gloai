package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.Gson;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.ZbReservationVideoAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.SkipWxBean;
import com.luxin.yichuang.bean.TeacherBean;
import com.luxin.yichuang.bean.UpUserBean;
import com.luxin.yichuang.bean.ZbReservationBean;
import com.luxin.yichuang.net.requestBean.CommonRequest;
import com.luxin.yichuang.pop.CopyTkLinkTipPop;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import com.six.common.bean.UserBean;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.photos.PhotoBean;
import com.six.common.pop.TipPop;
import com.six.nicevideoplayer.NiceTextureView;
import com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import tv.danmaku.ijk.media.player.AndroidMediaPlayer;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ZbReservationDetailsActivity extends BaseActivity {

    @BindView(R.id.fl_surface_root)
    public FrameLayout flSurfaceRoot;
    public ZbReservationVideoAdapter g;
    public ZbReservationBean h;
    public String i;

    @BindView(R.id.iv_bg1)
    public ImageView ivBg1;

    @BindView(R.id.iv_play_or_stop)
    public ImageView ivPlayOrStop;

    @BindView(2131362840)
    public ImageView ivTopBg;

    @BindView(R.id.iv_user_head)
    public ImageView ivUerHead;

    @BindView(R.id.iv_user_head2)
    public ImageView ivUserHead2;

    @BindView(R.id.iv_zb_ing1)
    public ImageView ivZbIng1;
    public String j;
    public CountDownTimer k;
    public long l;

    @BindView(R.id.ll_djs)
    public LinearLayout llDjs;

    @BindView(R.id.ll_jq)
    public LinearLayout llJq;
    public String m;
    public String n;
    public IMediaPlayer o;
    public NiceTextureView p;
    public SurfaceTexture q;
    public Surface r;

    @BindView(R.id.recyclerView)
    public RecyclerView recyclerView;

    @BindView(R.id.rl_surface)
    public RelativeLayout rlSurface;
    public Runnable s;

    @BindView(R.id.tv_content)
    public TextView tvContent;

    @BindView(R.id.tv_copy_link)
    public TextView tvCopyLink;

    @BindView(R.id.tv_day)
    public TextView tvDay;

    @BindView(R.id.tv_day_text)
    public TextView tvDayText;

    @BindView(R.id.tv_hour)
    public TextView tvHour;

    @BindView(R.id.tv_immediately_reservation)
    public TextView tvImmediatelyReservation;

    @BindView(R.id.tv_minute)
    public TextView tvMinute;

    @BindView(2131365057)
    public TextView tvName;

    @BindView(R.id.tv_ru_qun_content1)
    public TextView tvRuQunContent1;

    @BindView(R.id.tv_ru_qun_content2)
    public TextView tvRuQunContent2;

    @BindView(R.id.tv_s)
    public TextView tvS;

    @BindView(R.id.tv_show_rq_code)
    public TextView tvShowRqCode;

    @BindView(2131365518)
    public TextView tvTime;

    @BindView(2131365531)
    public TextView tvTitle;

    @BindView(R.id.tv_video)
    public TextView tvVideo;

    @BindView(R.id.tv_zb_ing2)
    public TextView tvZbIng2;

    @BindView(R.id.view_placeholder)
    public View viewPlaceholder;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements IMediaPlayer.OnSeekCompleteListener {
        public a(ZbReservationDetailsActivity zbReservationDetailsActivity) {
        }

        public void onSeekComplete(IMediaPlayer iMediaPlayer) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements IMediaPlayer.OnVideoSizeChangedListener {
        public b() {
        }

        public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i, int i2, int i3, int i4) {
            if (i == 0 || i2 == 0) {
                return;
            }
            f.w.a.m.a.b("aaat", "width:" + i + ",height:" + i2);
            ZbReservationDetailsActivity.this.rlSurface.getLayoutParams().width = (int) (((float) ZbReservationDetailsActivity.this.rlSurface.getHeight()) * ((((float) i) * 1.0f) / ((float) i2)));
            ZbReservationDetailsActivity.this.rlSurface.requestLayout();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends CountDownTimer {
        public c(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            ZbReservationDetailsActivity.this.S();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            ZbReservationDetailsActivity.this.l -= 1000;
            String[] split = f.w.a.m.j.o(ZbReservationDetailsActivity.this.l).split(":");
            if (split.length == 3) {
                ZbReservationDetailsActivity.this.tvHour.setText(split[0]);
                ZbReservationDetailsActivity.this.tvMinute.setText(split[1]);
                ZbReservationDetailsActivity.this.tvS.setText(split[2]);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends CountDownTimer {
        public d(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            ZbReservationDetailsActivity.this.S();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            ZbReservationDetailsActivity.this.l -= 1000;
            String[] split = f.w.a.m.j.o(ZbReservationDetailsActivity.this.l).split(":");
            if (split.length == 3) {
                ZbReservationDetailsActivity.this.tvHour.setText(split[0]);
                ZbReservationDetailsActivity.this.tvMinute.setText(split[1]);
                ZbReservationDetailsActivity.this.tvS.setText(split[2]);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements f.w.a.i.b.a {
        public final /* synthetic */ String a;

        public e(String str) {
            this.a = str;
        }

        /* JADX WARN: Type inference failed for: r1v2, types: [com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ZbReservationDetailsActivity, android.app.Activity] */
        @Override // f.w.a.i.b.a
        public void affirm() {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(this.a));
            ?? r1 = ZbReservationDetailsActivity.this;
            r1.l();
            r1.startActivity(intent);
        }

        @Override // f.w.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements f.i.a.a.a.g.d {
        public f() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ZbReservationDetailsActivity, android.app.Activity] */
        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            ?? r1 = ZbReservationDetailsActivity.this;
            r1.l();
            PreviewActivity.L(r1, i);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageView imageView = ZbReservationDetailsActivity.this.ivPlayOrStop;
            if (imageView != null && imageView.getVisibility() == 0) {
                ZbReservationDetailsActivity.this.ivPlayOrStop.setVisibility(8);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends BaseObserver<BaseObjectResponse<ZbReservationBean>> {
        public final /* synthetic */ TeacherBean d;

        public h(TeacherBean teacherBean) {
            this.d = teacherBean;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<ZbReservationBean> baseObjectResponse) {
            ZbReservationDetailsActivity.this.h = baseObjectResponse.getData();
            ZbReservationDetailsActivity.this.h.setTingkeUrl(this.d.getTingkeUrl());
            ZbReservationDetailsActivity.this.h.setName(this.d.getName());
            ZbReservationDetailsActivity.this.h.setUserId(this.d.getUserId());
            ZbReservationDetailsActivity.this.h.setaSwitch(this.d.getaSwitch());
            ZbReservationDetailsActivity.this.h.setbSwitch(this.d.getbSwitch());
            ZbReservationDetailsActivity.this.h.setWeixinUrl(this.d.getWeixinUrl());
            ZbReservationDetailsActivity.this.h.setXiangqingPic(this.d.getXiangqingPic());
            ZbReservationDetailsActivity.this.h.setTouxiang(this.d.getTouxiang());
            ZbReservationDetailsActivity.this.h.setName(this.d.getName());
            ZbReservationDetailsActivity.this.h.setLuqunErweima(this.d.getLuqunErweima());
            ZbReservationDetailsActivity.this.h.setLuqunWenan(this.d.getLuqunWenan());
            ZbReservationDetailsActivity.this.h.setLuqunWenan1(this.d.getLuqunWenan1());
            ZbReservationDetailsActivity.this.h.setAnniuText(this.d.getAnniuText());
            ZbReservationDetailsActivity.this.U();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements Runnable {
        public final /* synthetic */ String a;

        public i(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            ZbReservationDetailsActivity zbReservationDetailsActivity = ZbReservationDetailsActivity.this;
            if (zbReservationDetailsActivity.tvContent != null) {
                zbReservationDetailsActivity.W(this.a);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends BaseObserver<BaseObjectResponse<UpUserBean>> {
        public j() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<UpUserBean> baseObjectResponse) {
            UpUserBean.UpUserDTO upUser;
            if (ZbReservationDetailsActivity.this.ivUerHead == null || (upUser = baseObjectResponse.getData().getUpUser()) == null) {
                return;
            }
            if (!TextUtils.isEmpty(upUser.getHeadImage())) {
                ZbReservationDetailsActivity zbReservationDetailsActivity = ZbReservationDetailsActivity.this;
                zbReservationDetailsActivity.l();
                f.g.a.e Z = f.g.a.b.w(zbReservationDetailsActivity).i().Z(R.drawable.icon_zb_yy_gf_tx);
                Z.G0(upUser.getHeadImage());
                Z.i(R.drawable.icon_zb_yy_gf_tx).A0(ZbReservationDetailsActivity.this.ivUerHead);
                return;
            }
            ZbReservationDetailsActivity.this.ivUerHead.setImageResource(R.drawable.icon_zb_yy_gf_tx);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements TextureView.SurfaceTextureListener {
        public k() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(@NonNull SurfaceTexture surfaceTexture, int i, int i2) {
            if (ZbReservationDetailsActivity.this.q == null) {
                ZbReservationDetailsActivity.this.q = surfaceTexture;
                if (ZbReservationDetailsActivity.this.r == null) {
                    ZbReservationDetailsActivity.this.r = new Surface(ZbReservationDetailsActivity.this.q);
                }
                ZbReservationDetailsActivity.this.o.setSurface(ZbReservationDetailsActivity.this.r);
                return;
            }
            if (ZbReservationDetailsActivity.this.p.getSurfaceTexture() == null) {
                ZbReservationDetailsActivity.this.p.setSurfaceTexture(ZbReservationDetailsActivity.this.q);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(@NonNull SurfaceTexture surfaceTexture) {
            return ZbReservationDetailsActivity.this.q == null;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(@NonNull SurfaceTexture surfaceTexture, int i, int i2) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(@NonNull SurfaceTexture surfaceTexture) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l implements IMediaPlayer.OnPreparedListener {
        public l() {
        }

        public void onPrepared(IMediaPlayer iMediaPlayer) {
            ZbReservationDetailsActivity.this.o.start();
            ZbReservationDetailsActivity.this.ivPlayOrStop.setVisibility(0);
            ZbReservationDetailsActivity.this.m().removeCallbacks(ZbReservationDetailsActivity.this.s);
            ZbReservationDetailsActivity.this.m().postDelayed(ZbReservationDetailsActivity.this.s, 3000L);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m implements IMediaPlayer.OnCompletionListener {
        public m() {
        }

        public void onCompletion(IMediaPlayer iMediaPlayer) {
            f.w.a.m.a.c("onCompletion");
            ZbReservationDetailsActivity.this.o.seekTo(0L);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n implements IMediaPlayer.OnErrorListener {
        public n(ZbReservationDetailsActivity zbReservationDetailsActivity) {
        }

        public boolean onError(IMediaPlayer iMediaPlayer, int i, int i2) {
            f.w.a.m.a.c("onError");
            return true;
        }
    }

    public static void X(Context context, ZbReservationBean zbReservationBean) {
        Intent intent = new Intent(context, (Class<?>) ZbReservationDetailsActivity.class);
        intent.putExtra("zbReservationBean", zbReservationBean);
        context.startActivity(intent);
    }

    public static void Y(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) ZbReservationDetailsActivity.class);
        intent.putExtra("teacherBeanJson", str);
        context.startActivity(intent);
    }

    public final void S() {
        CountDownTimer countDownTimer = this.k;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.k = null;
        }
    }

    public void T() {
        IMediaPlayer iMediaPlayer = this.o;
        if (iMediaPlayer != null) {
            iMediaPlayer.stop();
            this.o.release();
            this.o = null;
        }
        Surface surface = this.r;
        if (surface != null) {
            surface.release();
            this.r = null;
        }
        SurfaceTexture surfaceTexture = this.q;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.q = null;
        }
        RelativeLayout relativeLayout = this.rlSurface;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
    }

    public final void U() {
        int i2;
        ZbReservationBean zbReservationBean = this.h;
        if (zbReservationBean == null) {
            return;
        }
        if (!TextUtils.isEmpty(zbReservationBean.getLuqunErweima()) && !TextUtils.isEmpty(this.h.getLuqunWenan()) && !TextUtils.isEmpty(this.h.getLuqunWenan1())) {
            this.tvRuQunContent1.setVisibility(0);
            this.tvRuQunContent2.setVisibility(0);
            this.llJq.setVisibility(0);
            this.tvRuQunContent1.setText(this.h.getLuqunWenan());
            this.tvRuQunContent2.setText(this.h.getLuqunWenan1());
        }
        if (!TextUtils.isEmpty(this.h.getAnniuText())) {
            this.tvShowRqCode.setText(this.h.getAnniuText());
        }
        if (this.h.getaSwitch() == 0) {
            this.tvImmediatelyReservation.setVisibility(0);
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (this.h.getbSwitch() == 0) {
            this.tvCopyLink.setVisibility(0);
            i2++;
        }
        if (!TextUtils.isEmpty(this.h.getaSwitchText())) {
            this.tvImmediatelyReservation.setText(this.h.getaSwitchText());
        }
        if (i2 >= 2) {
            this.viewPlaceholder.setVisibility(0);
        }
        String xiangqingPic = this.h.getXiangqingPic();
        if (TextUtils.isEmpty(xiangqingPic)) {
            xiangqingPic = this.h.getBiejingtu();
        }
        this.rlSurface.setVisibility(8);
        this.ivTopBg.setVisibility(8);
        if (!TextUtils.isEmpty(xiangqingPic)) {
            if (f.w.a.m.e.v(xiangqingPic)) {
                this.rlSurface.setVisibility(0);
                m().postDelayed(new i(xiangqingPic), 200L);
            } else {
                this.ivTopBg.setVisibility(0);
                l();
                f.g.a.b.w(this).t(xiangqingPic).Z(2131232369).i(2131232369).A0(this.ivTopBg);
            }
        }
        this.ivUerHead.setVisibility(8);
        this.ivUserHead2.setVisibility(8);
        if (!TextUtils.isEmpty(this.h.getTouxiang())) {
            l();
            f.g.a.b.w(this).t(this.h.getTouxiang()).Z(2131232369).i(2131232369).A0(this.ivUserHead2);
            this.ivUserHead2.setVisibility(0);
            this.ivBg1.setImageResource(R.drawable.img_zb_yy_bg150);
            this.ivBg1.getLayoutParams().height = f.w.a.m.c.i(150.0f);
            this.ivBg1.requestLayout();
        } else {
            this.ivBg1.setImageResource(R.drawable.img_zb_yy_bg);
            this.ivBg1.getLayoutParams().height = f.w.a.m.c.i(120.0f);
            this.ivBg1.requestLayout();
            f.w.a.m.a.b("aaat", "teacherBean.getUserId():" + this.h.getUserId());
            UserBean j2 = f.w.a.b.b.j();
            this.ivUerHead.setVisibility(0);
            if (TextUtils.isEmpty(j2.getUpUserId())) {
                this.ivUerHead.setImageResource(R.drawable.icon_zb_yy_gf_tx);
            } else if (this.h.getUserId() == null) {
                this.ivUerHead.setImageResource(R.drawable.icon_zb_yy_gf_tx);
            } else {
                f.w.a.f.f.a(((f.r.a.h.d.a) f.r.a.h.a.a().b(f.r.a.h.d.a.class)).X1(), new j());
            }
        }
        String str = this.h.getDate() + " " + this.h.getTimeStart() + "-" + this.h.getTimeEnd();
        V();
        this.tvTime.setText(str);
        this.i = this.h.getTimeStart();
        this.j = str + "的培训预约：" + this.h.getTitle();
        this.tvTitle.setText(this.h.getTitle());
        this.tvName.setText("邀请人：" + this.h.getName());
        this.tvContent.setText(this.h.getContent());
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(this.h.getShipinZhiliao1())) {
            arrayList.add(this.h.getShipinZhiliao1());
        }
        if (!TextUtils.isEmpty(this.h.getShipinZhiliao2())) {
            arrayList.add(this.h.getShipinZhiliao2());
        }
        if (!TextUtils.isEmpty(this.h.getShipinZhiliao3())) {
            arrayList.add(this.h.getShipinZhiliao3());
        }
        if (arrayList.size() > 0) {
            this.tvVideo.setVisibility(0);
            this.recyclerView.setVisibility(0);
            this.g.setList(arrayList);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(new PhotoBean((String) it.next()));
            }
            f.w.a.h.b.e(arrayList2);
            return;
        }
        this.tvVideo.setVisibility(8);
        this.recyclerView.setVisibility(8);
    }

    public final void V() {
        String str;
        this.tvDay.setVisibility(8);
        this.tvDayText.setVisibility(8);
        String date = this.h.getDate();
        if (TextUtils.isEmpty(date)) {
            return;
        }
        if (date.contains("每天")) {
            try {
                String str2 = f.w.a.m.j.h(System.currentTimeMillis()) + " " + this.h.getTimeStart();
                String str3 = f.w.a.m.j.h(System.currentTimeMillis()) + " " + this.h.getTimeEnd();
                f.w.a.m.a.b("aaat", "curStartTime:" + str2);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
                long time = simpleDateFormat.parse(str2).getTime() - System.currentTimeMillis();
                long time2 = simpleDateFormat.parse(str3).getTime() - System.currentTimeMillis();
                if (time > 0) {
                    S();
                    this.l = time;
                    c cVar = new c(time, 1000L);
                    this.k = cVar;
                    cVar.start();
                } else if (time2 > 0) {
                    this.tvCopyLink.setText("正在直播...\n复制到微信看培训");
                    this.n = "直播中";
                    this.tvZbIng2.setVisibility(0);
                } else {
                    this.tvCopyLink.setText("复制到微信看培训");
                }
                return;
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        try {
            if (date.contains("年")) {
                str = date.replace("年", "-");
            } else {
                str = f.w.a.m.j.g(System.currentTimeMillis()) + "-" + date;
            }
            if (str.contains("月")) {
                str = str.replace("月", "-");
            }
            if (str.contains("日")) {
                str = str.replace("日", "-");
            }
            String str4 = str + " " + this.h.getTimeStart();
            String str5 = str + " " + this.h.getTimeEnd();
            f.w.a.m.a.b("aaat", "curStartTime:" + str4);
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            long time3 = simpleDateFormat2.parse(str4).getTime();
            long currentTimeMillis = time3 - System.currentTimeMillis();
            f.w.a.m.a.b("aaat", "startTimeL:" + time3);
            f.w.a.m.a.b("aaat", "difStartTimeL:" + currentTimeMillis);
            long time4 = simpleDateFormat2.parse(str5).getTime();
            long currentTimeMillis2 = time4 - System.currentTimeMillis();
            f.w.a.m.a.b("aaat", "endTimeL:" + time4);
            f.w.a.m.a.b("aaat", "difEndTimeL:" + currentTimeMillis2);
            if (currentTimeMillis <= 0) {
                if (currentTimeMillis2 > 0) {
                    this.tvCopyLink.setText("正在直播...\n复制到微信看培训");
                    this.n = "直播中";
                    this.tvZbIng2.setVisibility(0);
                    return;
                }
                this.tvCopyLink.setText("复制到微信看培训");
                return;
            }
            if (currentTimeMillis > 86400000) {
                int i2 = (int) (currentTimeMillis / 86400000);
                currentTimeMillis %= 86400000;
                this.tvDay.setText(String.valueOf(i2));
                this.tvDay.setVisibility(0);
                this.tvDayText.setVisibility(0);
            }
            long j2 = currentTimeMillis;
            S();
            this.l = j2;
            d dVar = new d(j2, 1000L);
            this.k = dVar;
            dVar.start();
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void W(String str) {
        this.o = new AndroidMediaPlayer();
        l();
        NiceTextureView niceTextureView = new NiceTextureView(this);
        this.p = niceTextureView;
        niceTextureView.setSurfaceTextureListener(new k());
        this.rlSurface.addView(this.p, new RelativeLayout.LayoutParams(-1, -1));
        try {
            this.o.setDataSource(MyApp.r().j(str));
            this.o.prepareAsync();
            this.o.setOnPreparedListener(new l());
            this.o.setOnCompletionListener(new m());
            this.o.setLooping(true);
            this.o.setOnErrorListener(new n(this));
            this.o.setOnSeekCompleteListener(new a(this));
            this.o.setOnVideoSizeChangedListener(new b());
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_zb_reservation_details;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.tv_immediately_reservation, R.id.tv_copy_link, R.id.tv_skip_nz, R.id.iv_play_or_stop, R.id.fl_surface_root, R.id.ll_jq})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.fl_surface_root /* 2131362263 */:
                if (this.ivPlayOrStop.getVisibility() == 8) {
                    this.ivPlayOrStop.setVisibility(0);
                    m().removeCallbacks(this.s);
                    m().postDelayed(this.s, 3000L);
                    return;
                } else {
                    if (this.ivPlayOrStop.getVisibility() == 0) {
                        m().removeCallbacks(this.s);
                        this.ivPlayOrStop.setVisibility(8);
                        return;
                    }
                    return;
                }
            case R.id.iv_play_or_stop /* 2131362650 */:
                IMediaPlayer iMediaPlayer = this.o;
                if (iMediaPlayer != null) {
                    if (iMediaPlayer.isPlaying()) {
                        this.o.pause();
                        m().removeCallbacks(this.s);
                        this.ivPlayOrStop.setImageResource(R.drawable.icon_yy_play_stop);
                        return;
                    } else {
                        this.o.start();
                        m().removeCallbacks(this.s);
                        m().postDelayed(this.s, 3000L);
                        this.ivPlayOrStop.setImageResource(R.drawable.icon_yy_play_play);
                        return;
                    }
                }
                return;
            case R.id.ll_jq /* 2131363186 */:
                SkipWxBean skipWxBean = new SkipWxBean();
                skipWxBean.setPhone(f.w.a.b.b.g());
                skipWxBean.setToWhere("../xuexiqun/xuexiqun?userId=" + f.w.a.b.b.i());
                f.w.a.m.c.d(f.w.a.m.f.a(skipWxBean));
                IWXAPI g2 = CommonApp.g();
                WXLaunchMiniProgram.Req req = new WXLaunchMiniProgram.Req();
                req.userName = "gh_4a745bd43255";
                req.miniprogramType = 0;
                g2.sendReq(req);
                return;
            case R.id.tv_copy_link /* 2131364639 */:
                if (this.h == null) {
                    return;
                }
                l();
                CopyTkLinkTipPop copyTkLinkTipPop = new CopyTkLinkTipPop(this);
                copyTkLinkTipPop.f0(this.h);
                copyTkLinkTipPop.e0(this.n);
                copyTkLinkTipPop.a0();
                return;
            case R.id.tv_immediately_reservation /* 2131364891 */:
                ZbReservationBean zbReservationBean = this.h;
                if (zbReservationBean != null) {
                    String weixinUrl = zbReservationBean.getWeixinUrl();
                    if (!TextUtils.isEmpty(weixinUrl)) {
                        l();
                        TipPop tipPop = new TipPop(this);
                        tipPop.l0("接下来 会提示您 需要打开 微信\n请允许。");
                        tipPop.g0();
                        tipPop.r0();
                        tipPop.h0("继续 下一步");
                        tipPop.p0(new e(weixinUrl));
                        tipPop.a0();
                        return;
                    }
                    f.w.a.m.b.f("微信跳转链接异常");
                    return;
                }
                return;
            case R.id.tv_skip_nz /* 2131365395 */:
                if (!TextUtils.isEmpty(this.i)) {
                    try {
                        String[] split = this.i.split(":");
                        if (split.length == 2) {
                            String str = split[0];
                            String str2 = split[1];
                            if (str2.startsWith("0") && str2.length() >= 2) {
                                str2 = str2.substring(1);
                            }
                            int parseInt = Integer.parseInt(str);
                            int parseInt2 = Integer.parseInt(str2);
                            Intent intent = new Intent("android.intent.action.SET_ALARM");
                            intent.putExtra("android.intent.extra.alarm.MESSAGE", this.j);
                            intent.putExtra("android.intent.extra.alarm.HOUR", parseInt);
                            intent.putExtra("android.intent.extra.alarm.MINUTES", parseInt2);
                            startActivity(intent);
                            return;
                        }
                        return;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        return;
                    }
                }
                f.w.a.m.b.f("未获得直播起始时间~");
                return;
            default:
                return;
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        super.onDestroy();
        S();
        T();
        m().removeCallbacks(this.s);
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
        this.tvImmediatelyReservation.setVisibility(8);
        this.viewPlaceholder.setVisibility(8);
        this.tvCopyLink.setVisibility(8);
        this.tvRuQunContent1.setVisibility(8);
        this.tvRuQunContent2.setVisibility(8);
        this.llJq.setVisibility(8);
        if (this.h != null) {
            U();
            return;
        }
        TeacherBean teacherBean = (TeacherBean) new Gson().fromJson(this.m, TeacherBean.class);
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.setId(teacherBean.getZhiboid());
        f.w.a.f.f.a(((f.r.a.h.d.a) f.r.a.h.a.a().b(f.r.a.h.d.a.class)).F2(commonRequest).f(k()), new h(teacherBean));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle("培训预约");
        this.tvVideo.setVisibility(8);
        this.recyclerView.setVisibility(8);
        RecyclerView recyclerView = this.recyclerView;
        l();
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 0, false));
        ZbReservationVideoAdapter zbReservationVideoAdapter = new ZbReservationVideoAdapter(R.layout.item_zb_reservation_vedio, new ArrayList());
        this.g = zbReservationVideoAdapter;
        zbReservationVideoAdapter.setOnItemClickListener(new f());
        this.recyclerView.setAdapter(this.g);
        this.ivZbIng1.setVisibility(8);
        this.tvZbIng2.setVisibility(8);
        this.ivPlayOrStop.setVisibility(8);
        this.s = new g();
        this.flSurfaceRoot.getLayoutParams().height = (int) (f.w.a.m.c.y() * 0.5625f);
        this.flSurfaceRoot.requestLayout();
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.h = (ZbReservationBean) intent.getParcelableExtra("zbReservationBean");
        this.m = intent.getStringExtra("teacherBeanJson");
    }
}
