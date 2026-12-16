package com.luxin.yichuang.pop;

import android.graphics.SurfaceTexture;
import android.text.TextUtils;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.SkipWxBean;
import com.luxin.yichuang.bean.TeacherBean;
import com.luxin.yichuang.ui.act.ZbReservationDetailsActivity;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import com.six.nicevideoplayer.NiceTextureView;
import com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import f.r.a.p.m;
import java.io.IOException;
import java.text.SimpleDateFormat;
import razerdp.basepopup.BasePopupWindow;
import tv.danmaku.ijk.media.player.AndroidMediaPlayer;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ZbReservationPop extends BasePopupWindow {

    @BindView(R.id.card_view)
    public CardView cardView;

    @BindView(2131362373)
    public ImageView ivBg;

    @BindView(R.id.iv_bg1)
    public ImageView ivBg1;

    @BindView(R.id.iv_close_qr_code)
    public ImageView ivCloseQrCode;

    @BindView(R.id.iv_close_yy)
    public ImageView ivCloseYy;

    @BindView(R.id.iv_play_status)
    public ImageView ivPlayStatus;

    @BindView(R.id.iv_qr_code)
    public ImageView ivQrCode;

    @BindView(R.id.iv_user_head)
    public ImageView ivUerHead;

    @BindView(R.id.iv_user_head2)
    public ImageView ivUserHead2;

    @BindView(R.id.iv_user_head_qr_code)
    public ImageView ivUserHeadQrCode;
    public IMediaPlayer k;
    public NiceTextureView l;

    @BindView(R.id.ll_help)
    public LinearLayout llHelp;

    @BindView(R.id.ll_open_close_voice)
    public LinearLayout llOpenCloseVoice;

    @BindView(R.id.ll_save_no_tip)
    public LinearLayout llSaveNoTip;
    public SurfaceTexture m;
    public Surface n;
    public TeacherBean o;
    public float p;
    public boolean q;
    public i r;

    @BindView(R.id.rl_content_qr_code)
    public RelativeLayout rlContentQrCode;

    @BindView(R.id.rl_content_yy)
    public RelativeLayout rlContentYy;

    @BindView(R.id.rl_surface)
    public RelativeLayout rlSurface;

    @BindView(R.id.tv_bc_qr_code2)
    public TextView tvBcQrCode2;

    @BindView(R.id.tv_bz_tx)
    public TextView tvBzTx;

    @BindView(R.id.tv_init_play)
    public TextView tvInitPlay;

    @BindView(R.id.tv_play_status)
    public TextView tvPlayStatus;

    @BindView(R.id.tv_qr_code_text)
    public TextView tvQrCodeText;

    @BindView(2131365529)
    public TextView tvTipTitle;

    @BindView(R.id.tv_wx_name)
    public TextView tvWxName;

    @BindView(R.id.tv_wx_name_qr_code)
    public TextView tvWxNameQrCode;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements IMediaPlayer.OnErrorListener {
        public a(ZbReservationPop zbReservationPop) {
        }

        public boolean onError(IMediaPlayer iMediaPlayer, int i, int i2) {
            f.w.a.m.a.c("onError");
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements IMediaPlayer.OnSeekCompleteListener {
        public b(ZbReservationPop zbReservationPop) {
        }

        public void onSeekComplete(IMediaPlayer iMediaPlayer) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements IMediaPlayer.OnVideoSizeChangedListener {
        public c() {
        }

        public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i, int i2, int i3, int i4) {
            f.w.a.m.a.b("aaat", "width:" + i + ",height:" + i2);
            ZbReservationPop.this.rlSurface.getLayoutParams().width = (int) (((float) ZbReservationPop.this.rlSurface.getHeight()) * ((((float) i) * 1.0f) / ((float) i2)));
            ZbReservationPop.this.rlSurface.requestLayout();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ZbReservationPop zbReservationPop = ZbReservationPop.this;
            if (zbReservationPop.ivBg != null) {
                zbReservationPop.o0(zbReservationPop.o.getTanchuangPic());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends f.w.a.g.e {
        public final /* synthetic */ BaseActivity a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements m.b {
            public a() {
            }

            @Override // f.r.a.p.m.b
            public void a(boolean z) {
                if (z) {
                    f.w.a.m.b.f("二维码保存成功！");
                    ZbReservationPop.this.ivUserHeadQrCode.setVisibility(8);
                    ZbReservationPop.this.rlContentQrCode.setVisibility(8);
                    ZbReservationPop.this.ivCloseQrCode.setVisibility(8);
                    ZbReservationPop.this.llHelp.setVisibility(0);
                    return;
                }
                f.w.a.m.b.f("二维码保存失败！");
            }
        }

        public e(BaseActivity baseActivity) {
            this.a = baseActivity;
        }

        @Override // f.w.a.g.d
        public void c() {
            m.c(this.a, ZbReservationPop.this.o.getLuqunErweima(), m.a() + ".jpg", new a());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements TextureView.SurfaceTextureListener {
        public f() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(@NonNull SurfaceTexture surfaceTexture, int i, int i2) {
            if (ZbReservationPop.this.m == null) {
                ZbReservationPop.this.m = surfaceTexture;
                if (ZbReservationPop.this.n == null) {
                    ZbReservationPop.this.n = new Surface(ZbReservationPop.this.m);
                }
                ZbReservationPop.this.k.setSurface(ZbReservationPop.this.n);
                return;
            }
            if (ZbReservationPop.this.l.getSurfaceTexture() == null) {
                ZbReservationPop.this.l.setSurfaceTexture(ZbReservationPop.this.m);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(@NonNull SurfaceTexture surfaceTexture) {
            return ZbReservationPop.this.m == null;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(@NonNull SurfaceTexture surfaceTexture, int i, int i2) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(@NonNull SurfaceTexture surfaceTexture) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements IMediaPlayer.OnPreparedListener {
        public g() {
        }

        public void onPrepared(IMediaPlayer iMediaPlayer) {
            ZbReservationPop.this.tvInitPlay.setVisibility(0);
            ZbReservationPop.this.llOpenCloseVoice.setVisibility(0);
            ZbReservationPop.this.k.setVolume(ZbReservationPop.this.p, ZbReservationPop.this.p);
            ZbReservationPop.this.k.start();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements IMediaPlayer.OnCompletionListener {
        public h() {
        }

        public void onCompletion(IMediaPlayer iMediaPlayer) {
            f.w.a.m.a.c("onCompletion");
            ZbReservationPop.this.k.seekTo(0L);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface i {
        void a();
    }

    public View b() {
        View e2 = e(R.layout.pop_zb_reservation);
        ButterKnife.bind(this, e2);
        return e2;
    }

    public void f() {
        super.f();
        n0();
        i iVar = this.r;
        if (iVar != null) {
            iVar.a();
        }
    }

    public final boolean m0() {
        try {
            long e2 = f.w.a.m.i.e("show_yc_zb_reservation_time");
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
            if (System.currentTimeMillis() - (simpleDateFormat.parse(simpleDateFormat.format(Long.valueOf(e2))).getTime() + 86400000) > 0) {
                f.w.a.m.a.b("aaae", "isNextDay_true:");
                f.w.a.m.i.j("is_day_no_show", false);
                return true;
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        f.w.a.m.a.b("aaae", "isNextDay_false:");
        return !f.w.a.m.i.a("is_day_no_show");
    }

    public void n0() {
        IMediaPlayer iMediaPlayer = this.k;
        if (iMediaPlayer != null) {
            iMediaPlayer.stop();
            this.k.release();
            this.k = null;
        }
        Surface surface = this.n;
        if (surface != null) {
            surface.release();
            this.n = null;
        }
        SurfaceTexture surfaceTexture = this.m;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.m = null;
        }
        RelativeLayout relativeLayout = this.rlSurface;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
    }

    public void o0(String str) {
        this.k = new AndroidMediaPlayer();
        NiceTextureView niceTextureView = new NiceTextureView(i());
        this.l = niceTextureView;
        niceTextureView.setSurfaceTextureListener(new f());
        this.rlSurface.addView(this.l, new RelativeLayout.LayoutParams(-1, -1));
        try {
            this.k.setDataSource(MyApp.r().j(str));
            this.k.prepareAsync();
            this.k.setOnPreparedListener(new g());
            this.k.setOnCompletionListener(new h());
            this.k.setLooping(true);
            this.k.setOnErrorListener(new a(this));
            this.k.setOnSeekCompleteListener(new b(this));
            this.k.setOnVideoSizeChangedListener(new c());
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    @OnClick({R.id.tv_init_play, R.id.ll_open_close_voice, R.id.tv_reservation, R.id.iv_close_yy, R.id.tv_list, R.id.tv_skip_wx, R.id.tv_bc_qr_code, R.id.tv_bc_qr_code2, R.id.tv_bz_tx, R.id.tv_wzd, R.id.iv_close_qr_code})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.iv_close_qr_code /* 2131362408 */:
                if (this.q) {
                    f();
                    return;
                } else {
                    f.w.a.m.i.k("show_yy_qr_code_num", f.w.a.m.i.c("show_yy_qr_code_num") + 1);
                    p0();
                    return;
                }
            case R.id.iv_close_yy /* 2131362411 */:
                f();
                return;
            case R.id.ll_open_close_voice /* 2131363267 */:
                IMediaPlayer iMediaPlayer = this.k;
                if (iMediaPlayer == null || !iMediaPlayer.isPlaying()) {
                    return;
                }
                float f2 = this.p;
                if (f2 == 0.0f) {
                    this.p = 1.0f;
                    this.ivPlayStatus.setImageResource(R.drawable.icon_zb_yy_voice_open);
                    this.tvPlayStatus.setText("关闭声音");
                } else if (f2 == 1.0f) {
                    this.p = 0.0f;
                    this.ivPlayStatus.setImageResource(R.drawable.icon_zb_yy_voice_close);
                    this.tvPlayStatus.setText("开启声音");
                }
                IMediaPlayer iMediaPlayer2 = this.k;
                float f3 = this.p;
                iMediaPlayer2.setVolume(f3, f3);
                return;
            case R.id.tv_bc_qr_code /* 2131364364 */:
            case R.id.tv_bc_qr_code2 /* 2131364365 */:
                BaseActivity baseActivity = (BaseActivity) i();
                new f.w.a.g.c(baseActivity).b(new e(baseActivity), "android.permission.WRITE_EXTERNAL_STORAGE");
                return;
            case R.id.tv_bz_tx /* 2131364575 */:
                f.w.a.m.i.k("show_yy_qr_code_num", 10086);
                p0();
                return;
            case R.id.tv_init_play /* 2131364895 */:
                IMediaPlayer iMediaPlayer3 = this.k;
                if (iMediaPlayer3 == null || !iMediaPlayer3.isPlaying()) {
                    return;
                }
                this.k.seekTo(0L);
                return;
            case R.id.tv_list /* 2131364975 */:
                f.w.a.m.i.j("is_day_no_show", true);
                f();
                return;
            case R.id.tv_reservation /* 2131365252 */:
                if (this.o != null) {
                    ZbReservationDetailsActivity.Y(i(), f.w.a.m.f.a(this.o));
                }
                f();
                return;
            case R.id.tv_skip_wx /* 2131365401 */:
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
            case R.id.tv_wzd /* 2131365653 */:
                if (this.q) {
                    f();
                    return;
                } else {
                    p0();
                    return;
                }
            default:
                return;
        }
    }

    public final void p0() {
        if (this.o.getYuyueKaiguan() == 0 && m0()) {
            this.ivUserHeadQrCode.setVisibility(8);
            this.rlContentQrCode.setVisibility(8);
            this.ivCloseQrCode.setVisibility(8);
            this.rlContentYy.setVisibility(0);
            this.ivCloseYy.setVisibility(0);
            if (TextUtils.isEmpty(this.o.getTanchuangPic())) {
                return;
            }
            if (f.w.a.m.e.v(this.o.getTanchuangPic())) {
                this.rlSurface.setVisibility(0);
                this.ivBg.postDelayed(new d(), 100L);
                return;
            } else {
                this.ivBg.setVisibility(0);
                f.g.a.b.t(i()).t(this.o.getTanchuangPic()).Z(2131232369).i(2131232369).A0(this.ivBg);
                return;
            }
        }
        f();
    }
}
