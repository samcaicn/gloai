package com.luxin.yichuang.ui.act;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.hardware.Camera;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.media.projection.MediaProjectionManager;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.LanSongSDK.box.LSOAIMattingType;
import com.LanSongSDK.box.LSOCameraSizeType;
import com.LanSongSDK.box.LSODataFormatType;
import com.LanSongSDK.box.LSODataSizeType;
import com.LanSongSDK.box.LSOGreenMattingType;
import com.faceunity.fulivedemo.event.OpenVipEvent;
import com.faceunity.fulivedemo.event.SelAvtEvent;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.MarqueeAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.DjwConfigBean;
import com.luxin.yichuang.bean.GcSetBean;
import com.luxin.yichuang.bean.LinkPromotionBean;
import com.luxin.yichuang.bean.LiveUseVipBean;
import com.luxin.yichuang.bean.LrcBean;
import com.luxin.yichuang.bean.MarqueeTemplateBean;
import com.luxin.yichuang.bean.MaterialHotListBean;
import com.luxin.yichuang.bean.PushConfigBean2;
import com.luxin.yichuang.net.requestBean.LinkPromotionRequest;
import com.luxin.yichuang.pop.BeautyPop;
import com.luxin.yichuang.pop.ClockPop;
import com.luxin.yichuang.pop.DjwPop;
import com.luxin.yichuang.pop.FenShenPop;
import com.luxin.yichuang.pop.GameSelPop;
import com.luxin.yichuang.pop.GuideShowPop2;
import com.luxin.yichuang.pop.LocusAllPop;
import com.luxin.yichuang.pop.LocusAnimPop;
import com.luxin.yichuang.pop.OpenZbPop;
import com.luxin.yichuang.pop.PmBjHelpTipPop;
import com.luxin.yichuang.pop.PmdPop;
import com.luxin.yichuang.pop.PromptDialog;
import com.luxin.yichuang.pop.RecordCountDownPop;
import com.luxin.yichuang.pop.RemoteControlConnectPop;
import com.luxin.yichuang.pop.RemoteControlPop;
import com.luxin.yichuang.pop.RxTsPop;
import com.luxin.yichuang.pop.SoundEffectPlayPop;
import com.luxin.yichuang.pop.SsTipPop;
import com.luxin.yichuang.pop.TieZhiPop;
import com.luxin.yichuang.pop.TierSelPop;
import com.luxin.yichuang.pop.YunJinPop;
import com.luxin.yichuang.pop.ZbSettingPop;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.service.RecordScreenService;
import com.luxin.yichuang.service.ScreenRecordingService;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.ClockEntity;
import com.luxin.yichuang.template.db.entity.FenShenEntity;
import com.luxin.yichuang.template.db.entity.GameAncientEntity;
import com.luxin.yichuang.template.db.entity.LocusEntity;
import com.luxin.yichuang.template.db.entity.PendantClassifyEntity;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.template.db.entity.SoundEffectEntity;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.template.db.entity.YunJinEntity;
import com.luxin.yichuang.view.ClockView;
import com.luxin.yichuang.view.FlMarquee;
import com.luxin.yichuang.view.GuidePageView;
import com.luxin.yichuang.view.LSOLayerProstectArea;
import com.luxin.yichuang.view.LrcView;
import com.luxin.yichuang.view.MoveGroup;
import com.luxin.yichuang.view.MoveGroup2;
import com.luxin.yichuang.view.PendantView;
import com.luxin.yichuang.view.TheThemeSelectedView;
import com.luxin.yichuang.view.VideoView4;
import com.luxin.yichuang.view.YqmView;
import com.luxin.yichuang.view.game.GameAncientPtView;
import com.luxin.yichuang.view.game.GameAncientWhView;
import com.luxin.yichuang.view.game.GameChildHeightView;
import com.luxin.yichuang.view.game.GameDelayRetireView;
import com.luxin.yichuang.view.game.GameOneGoldView;
import com.luxin.yichuang.view.game.GamePhoneView;
import com.luxin.yichuang.view.imgvideobanner.MyImgVideoBannerView2;
import com.luxin.yichuang.view.langsong.LSOLayerTouchViewCustom;
import com.luxin.yichuang.view.langsong.LSOSegmentLiveTest;
import com.luxin.yichuang.view.langsong.MyStartShootView;
import com.luxin.yichuang.view.langsong.tabView.ShootTabView;
import com.luxin.yichuang.zb.ZbSettingConfig;
import com.luxin.yichuang.zb.view.DoubleClickViewGroup;
import com.noober.background.drawable.DrawableCreator;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import com.six.common.bean.VersionBean;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.pop.TipPop;
import com.six.common.view.MyScrollView;
import com.tencent.live2.V2TXLiveDef;
import com.tencent.rtmp.ITXLivePushListener;
import com.tencent.rtmp.TXLivePushConfig;
import com.tencent.rtmp.TXLivePusher;
import com.theartofdev.edmodo.cropper.CropImageView;
import glide.r_.a.g.d;
import glide.r_.a.i.d.a_;
import glide.r_.a.i.f.c_;
import glide.r_.a.p.f0;
import glide.r_.a.p.x;
import glide.r_.a.p.z;
import glide.r_.a.q.v.a.b;
import glide.w_.a.m.k;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;
import java.util.Vector;
import java.util.regex.Pattern;
import net.ossrs.yasea.SrsEncoder;
import org.greenrobot.eventbus.ThreadMode;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LmZbActivity extends BaseActivity {
    public static float Y1 = 0.2f;
    public static boolean Z1;
    public boolean A;
    public SrsEncoder A0;
    public boolean A1;
    public float B;
    public glide.r_.a.i.d.a B0;
    public boolean B1;
    public float C;
    public boolean C0;
    public boolean C1;
    public float D;
    public TierSelPop D0;
    public TipPop D1;
    public boolean E0;
    public final Runnable E1;
    public TemplateEntity F0;
    public boolean F1;
    public int G;
    public long G0;
    public String G1;
    public int H;
    public Runnable H0;
    public glide.a_.c_.o H1;
    public int I;
    public boolean I0;
    public List<PendantCustomEntity> I1;
    public List<TimerTask> J0;
    public Runnable J1;
    public boolean K0;
    public long K1;
    public String L0;
    public boolean L1;
    public volatile boolean M;
    public LocusAnimPop M0;
    public long M1;
    public boolean N0;
    public int N1;
    public Timer O;
    public boolean O0;
    public boolean O1;
    public int P;
    public boolean P0;
    public float P1;
    public boolean Q;
    public CountDownTimer Q0;
    public float Q1;
    public glide.r_.a.g.d R;
    public Timer R0;
    public boolean R1;
    public RemoteControlPop S;
    public SoundEffectPlayPop S0;
    public float S1;
    public volatile boolean T;
    public glide.r_.a.k.i T0;
    public float T1;
    public V2TXLiveDef.V2TXLiveVideoResolution U;
    public boolean U0;
    public boolean U1;
    public boolean V;
    public LSODataSizeType V0;
    public int V1;
    public TXLivePusher W;
    public glide.w_.b.a W0;
    public int W1;
    public f4 X;
    public boolean X0;
    public long X1;
    public BgBean Y;
    public TieZhiPop Y0;
    public int Z;
    public Runnable Z0;
    public glide.r_.a.p.i a0;
    public boolean a1;
    public boolean b0;
    public YunJinPop b1;
    public MediaPlayer c0;
    public FenShenPop c1;

    @BindView(R.id.clockView)
    public ClockView clockView;

    @BindView(R.id.clockViewTouch)
    public MoveGroup2 clockViewTouch;

    @BindView(2131362021)
    public CropImageView cropImageView;
    public String d0;
    public ClockPop d1;

    @BindView(R.id.doubleClickViewGroup)
    public DoubleClickViewGroup doubleClickViewGroup;
    public boolean e0;
    public GameSelPop e1;
    public boolean f0;
    public OpenZbPop f1;

    @BindView(R.id.fl_clockView)
    public FrameLayout flClockView;

    @BindView(R.id.fl_countdown)
    public FrameLayout flCountdown;

    @BindView(R.id.fl_djw)
    public FrameLayout flDjw;

    @BindView(R.id.fl_forground_container)
    public FrameLayout flForgroundContainer;

    @BindView(R.id.fl_marquee)
    public FlMarquee flMarquee;

    @BindView(R.id.fl_video)
    public FrameLayout flVideo;

    @BindView(R.id.fl_voice_setting)
    public FrameLayout flVoiceSetting;

    @BindView(R.id.fl_zb_tc)
    public FrameLayout flZbTc;

    @BindView(R.id.fl_zb_tc2)
    public FrameLayout flZbTc2;

    @BindView(R.id.fl_zb_lz)
    public FrameLayout flZbZz;
    public TemplateEntity g;
    public long g0;
    public glide.a_.b_.d g1;

    @BindView(R.id.gameAncientPtView)
    public GameAncientPtView gameAncientPtView;

    @BindView(R.id.gameAncientWhView)
    public GameAncientWhView gameAncientWhView;

    @BindView(R.id.gameChildHeightView)
    public GameChildHeightView gameChildHeightView;

    @BindView(R.id.gameDelayRetireView)
    public GameDelayRetireView gameDelayRetireView;

    @BindView(R.id.gameOneGoldView)
    public GameOneGoldView gameOneGoldView;

    @BindView(R.id.gamePhoneView)
    public GamePhoneView gamePhoneView;

    @BindView(R.id.guidePageView)
    public GuidePageView guidePageView;
    public int h;
    public int h0;
    public boolean h1;

    @BindView(R.id.hs_marquee_conainer)
    public HorizontalScrollView hsMarqueeConainer;
    public int i0;
    public RxTsPop i1;

    @BindView(R.id.iv_finish)
    public ImageView ivFinish;

    @BindView(R.id.iv_more_function)
    public ImageView ivMoreFunction;

    @BindView(R.id.iv_mp_lz_or_lp)
    public ImageView ivMpLzOrLp;

    @BindView(R.id.iv_mp_tcq)
    public ImageView ivMpTcq;

    @BindView(R.id.iv_mp_tcq2)
    public ImageView ivMpTcq2;

    @BindView(R.id.iv_sh_more)
    public ImageView ivShMore;

    @BindView(R.id.iv_start_zb)
    public ImageView ivStartZb;

    @BindView(R.id.iv_tool_countdown)
    public ImageView ivToolCountdown;

    @BindView(R.id.iv_tool_rx)
    public ImageView ivToolRx;

    @BindView(R.id.iv_tool_rx2)
    public ImageView ivToolRx2;

    @BindView(R.id.iv_tool_stickers)
    public ImageView ivToolStickers;

    @BindView(R.id.iv_vip_mark_djw)
    public ImageView ivVipMarkDjw;

    @BindView(R.id.iv_vip_mark_fs)
    public ImageView ivVipMarkFs;

    @BindView(R.id.iv_vip_mark_fx_gj)
    public ImageView ivVipMarkFxGj;

    @BindView(R.id.iv_vip_mark_tie_zi)
    public ImageView ivVipMarkTieZhi;

    @BindView(R.id.iv_vip_mark_voice_setting)
    public ImageView ivVipMarkVoiceSetting;

    @BindView(R.id.iv_vip_mark_yun_jin)
    public ImageView ivVipMarkYunJin;

    @BindView(R.id.iv_zb_lz)
    public ImageView ivZbLz;

    @BindView(R.id.iv_zb_lz2)
    public ImageView ivZbLz2;
    public RecordCountDownPop j0;
    public float j1;
    public ZbSettingPop k;
    public CountDownTimer k0;
    public float k1;
    public PmdPop l;
    public CountDownTimer l0;
    public String l1;

    @BindView(R.id.ll_djw_cut)
    public LinearLayout llDjwCut;

    @BindView(R.id.ll_left_tool)
    public LinearLayout llLeftTool;

    @BindView(R.id.ll_live_model_container)
    public LinearLayout llLiveModelContainer;

    @BindView(R.id.ll_marquee)
    public RelativeLayout llMarquee;

    @BindView(R.id.ll_mp_lz_or_lp)
    public LinearLayout llMpLzOrLp;

    @BindView(R.id.ll_right_tool)
    public LinearLayout llRightTool;

    @BindView(R.id.ll_sel_shoot_scene)
    public LinearLayout llSelShootScene;

    @BindView(R.id.ll_shoot_gesture)
    public LinearLayout llShootGesture;

    @BindView(R.id.ll_start_zb)
    public LinearLayout llStartZb;

    @BindView(R.id.ll_toolbar)
    public LinearLayout llToolbar;

    @BindView(R.id.ll_yqm)
    public YqmView llYqm;

    @BindView(R.id.lrc_view)
    public LrcView lrcView;

    @BindView(R.id.lsolayer_prostect_area)
    public LSOLayerProstectArea lsoLayerProstectArea;
    public BeautyPop m;
    public e4 m0;
    public boolean m1;

    @BindView(R.id.moveGroup)
    public MoveGroup moveGroup;

    @BindView(R.id.myImgVideoBannerView)
    public MyImgVideoBannerView2 myImgVideoBannerView;
    public ZbSettingConfig n;
    public Intent n0;
    public boolean n1;
    public String o;
    public RecordScreenService o0;
    public LocusAllPop o1;
    public boolean p;
    public long p0;
    public boolean p1;

    @BindView(R.id.pendantSelView)
    public PendantView pendantView;
    public float q;
    public boolean q0;
    public boolean q1;
    public float r;
    public boolean r0;
    public int r1;

    @BindView(R.id.rl_bottom_tool_lz)
    public RelativeLayout rlBottomTool;

    @BindView(R.id.rl_bottom_tool_zb)
    public RelativeLayout rlBottomToolZb;

    @BindView(R.id.rl_frame)
    public RelativeLayout rlFrame;

    @BindView(R.id.rv_marquee)
    public RecyclerView rvMarquee;
    public boolean s;
    public List<glide.r_.a.q.u.a> s0;
    public int s1;

    @BindView(R.id.s_toolbar)
    public MyScrollView sToolbar;

    @BindView(R.id.segment_video_view_tab)
    public ShootTabView shootTabView;

    @BindView(R.id.shoot_video_camera)
    public LSOSegmentLiveTest shootVideoCamera;

    @BindView(R.id.shoot_video_camera_touch_view)
    public LSOLayerTouchViewCustom shootVideoCameraTouchView;

    @BindView(R.id.segment_startShoot_view)
    public MyStartShootView startShootView;
    public boolean t;
    public boolean t0;
    public int t1;

    @BindView(R.id.theThemeSelectedView)
    public TheThemeSelectedView theThemeSelectedView;

    @BindView(R.id.tv_btn_lanm)
    public TextView tvBtnLanm;

    @BindView(R.id.tv_btn_lm)
    public TextView tvBtnLm;

    @BindView(R.id.tv_btn_sj)
    public TextView tvBtnSj;

    @BindView(R.id.tv_btn_text)
    public TextView tvBtnText;

    @BindView(R.id.tv_btn_wlm)
    public TextView tvBtnWlm;

    @BindView(R.id.tv_countdown)
    public TextView tvCountdown;

    @BindView(R.id.tv_gesture_time)
    public TextView tvGestureTime;

    @BindView(R.id.tv_mp_lz_or_lp)
    public TextView tvMpLzOrLp;

    @BindView(R.id.tv_pmd)
    public TextView tvPmd;

    @BindView(R.id.tv_record_loop)
    public TextView tvRecordLoop;

    @BindView(R.id.tv_start_zb)
    public TextView tvStartZb;

    @BindView(R.id.tv_yqm)
    public TextView tvYqm;

    @BindView(R.id.tv_zb_lz)
    public TextView tvZbLz;

    @BindView(R.id.tv_zb_lz2)
    public TextView tvZbLz2;

    @BindView(R.id.tv_record_time)
    public TextView tv_record_time;
    public DjwPop u;
    public glide.w_.a.m.k u0;
    public boolean u1;
    public glide.r_.a.i.f.c v;
    public TranslateAnimation v0;
    public boolean v1;

    @BindView(R.id.view_compare_frame)
    public View viewCompareFrame;

    @BindView(R.id.view_right_more)
    public View viewRightMore;
    public glide.r_.a.i.d.a w;
    public MarqueeAdapter w0;
    public Timer w1;
    public glide.a_.c_.m1 x;
    public List<String> x0;
    public VideoView4 x1;
    public glide.a_.c_.m1 y;
    public Camera y0;
    public long y1;
    public Surface z;
    public glide.a_.c_.m1 z0;
    public final List<Long> z1;
    public final List<BgBean> i = new ArrayList();
    public final Gson j = new Gson();
    public int E = 3;
    public int F = 0;
    public boolean J = true;
    public boolean K = true;
    public int L = 3;
    public Vector<byte[]> N = new Vector<>();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements TierSelPop.v {

        /* renamed from: com.luxin.yichuang.ui.act.LmZbActivity$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class RunnableC0039a implements Runnable {
            public final /* synthetic */ String a;

            public RunnableC0039a(String str) {
                this.a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (LmZbActivity.this.N0) {
                    return;
                }
                if (!TextUtils.equals("P", this.a)) {
                    LmZbActivity.this.shootVideoCameraTouchView.v0(this.a);
                } else if (LmZbActivity.this.J) {
                    LmZbActivity.this.shootVideoCameraTouchView.v0(this.a);
                } else {
                    LmZbActivity.this.shootVideoCameraTouchView.X();
                }
            }
        }

        public a() {
        }

        @Override // com.luxin.yichuang.pop.TierSelPop.v
        public void a(String str) {
            LmZbActivity.this.shootVideoCameraTouchView.setEditTier(str);
            LmZbActivity.this.m().postDelayed(new RunnableC0039a(str), 100L);
            if (!str.equals("前景")) {
                LmZbActivity.this.moveGroup.setShowFrame(false);
            } else if (LmZbActivity.this.s0.size() == 0) {
                LmZbActivity.this.moveGroup.setShowFrame(false);
            } else {
                LmZbActivity.this.moveGroup.setShowFrame(true);
            }
            glide.r_.a.n.d.f375f = str;
            LmZbActivity lmZbActivity = LmZbActivity.this;
            if (lmZbActivity.myImgVideoBannerView == null || !lmZbActivity.n.isProductLoop()) {
                return;
            }
            LmZbActivity.this.myImgVideoBannerView.q();
        }

        @Override // com.luxin.yichuang.pop.TierSelPop.v
        public void b() {
            LmZbActivity lmZbActivity = LmZbActivity.this;
            lmZbActivity.o = glide.w_.a.m.f.a(lmZbActivity.n);
            LmZbActivity.this.k.K0(LmZbActivity.this.n);
            LmZbActivity.this.k.C0("画面");
            LmZbActivity.this.k.a0();
        }

        @Override // com.luxin.yichuang.pop.TierSelPop.v
        public void c(int i) {
            if (i == 1) {
                LmZbActivity.this.i5(true, true);
            } else if (i == 2) {
                LmZbActivity.this.p5(true, true);
            }
        }

        @Override // com.luxin.yichuang.pop.TierSelPop.v
        public void d() {
            LmZbActivity lmZbActivity = LmZbActivity.this;
            lmZbActivity.o = glide.w_.a.m.f.a(lmZbActivity.n);
            LmZbActivity.this.k.K0(LmZbActivity.this.n);
            LmZbActivity.this.k.C0("声音");
            LmZbActivity.this.k.y0(LmZbActivity.this.Y);
            LmZbActivity.this.k.a0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a0 implements glide.w_.a.i.b.a {
        public a0(LmZbActivity lmZbActivity) {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a1 implements f0.d {
        public a1(LmZbActivity lmZbActivity) {
        }

        @Override // glide.r_.a.p.f0.d
        public void a() {
            glide.r_.a.p.p.m().x(1);
            glide.r_.a.p.p.m().A();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a2 implements glide.a_.c_.d0 {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                float f2 = r0.a / 4.5f;
                float f3 = r0.b / 4.5f;
                LmZbActivity.this.z0.y0(0.0f);
                LmZbActivity.this.z0.D0(f2, f3);
                LmZbActivity.this.z0.k0(f2 / 2.0f, f3 / 2.0f);
                LmZbActivity.this.viewCompareFrame.getLayoutParams().width = ((int) f2) + glide.w_.a.m.c.i(6.0f);
                LmZbActivity.this.viewCompareFrame.getLayoutParams().height = ((int) f3) + glide.w_.a.m.c.i(6.0f);
                LmZbActivity.this.viewCompareFrame.requestLayout();
                File externalFilesDir = glide.w_.a.b.c.i().j().getExternalFilesDir("frame_fillet");
                File file = new File(externalFilesDir.getAbsolutePath() + "/alpha_corners2.png");
                if (!file.exists()) {
                    glide.w_.a.m.c.a("alpha_corners2.png", "/alpha_corners2.png", externalFilesDir);
                }
                LmZbActivity.this.z0.r0(BitmapFactory.decodeFile(file.getAbsolutePath()), true);
                LmZbActivity.this.z0.k0(LmZbActivity.this.z0.O() + glide.w_.a.m.c.i(33.0f), LmZbActivity.this.z0.P() + glide.w_.a.m.c.i(88.0f));
                LmZbActivity lmZbActivity = LmZbActivity.this;
                lmZbActivity.j1 = lmZbActivity.z0.O();
                LmZbActivity lmZbActivity2 = LmZbActivity.this;
                lmZbActivity2.k1 = lmZbActivity2.z0.P();
                float dbPosX = LmZbActivity.this.n.getDbPosX();
                float dbPosY = LmZbActivity.this.n.getDbPosY();
                if (dbPosX != 0.0f && dbPosY != 0.0f) {
                    LmZbActivity.this.z0.k0(dbPosX, dbPosY);
                    LmZbActivity lmZbActivity3 = LmZbActivity.this;
                    lmZbActivity3.viewCompareFrame.setTranslationX(dbPosX - lmZbActivity3.j1);
                    LmZbActivity lmZbActivity4 = LmZbActivity.this;
                    lmZbActivity4.viewCompareFrame.setTranslationY(dbPosY - lmZbActivity4.k1);
                }
                LmZbActivity.this.z0.y0(1.0f);
                LmZbActivity.this.viewCompareFrame.setVisibility(0);
                LmZbActivity.this.R.X0(LmZbActivity.this.z0);
                LmZbActivity lmZbActivity5 = LmZbActivity.this;
                lmZbActivity5.shootVideoCameraTouchView.setCompareLayer(lmZbActivity5.z0);
            }
        }

        public a2(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public void a(glide.a_.c_.m1 m1Var) {
            LmZbActivity.this.z0 = m1Var;
            List<glide.a_.c_.m1> overLayerList = LmZbActivity.this.shootVideoCamera.getOverLayerList();
            overLayerList.remove(LmZbActivity.this.z0);
            overLayerList.add(LmZbActivity.this.z0);
            LmZbActivity.this.shootVideoCamera.setOverLayList(overLayerList);
            LmZbActivity.this.m().post(new a());
            glide.w_.a.m.a.b("aaat", "compareLsoCamLayer.hashCode():" + LmZbActivity.this.z0.hashCode());
        }

        public void onError(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a3 implements ZbSettingPop.o {
        public a3() {
        }

        @Override // com.luxin.yichuang.pop.ZbSettingPop.o
        public void a() {
            LmZbActivity.this.L1 = true;
            LmZbActivity.this.finish();
        }

        @Override // com.luxin.yichuang.pop.ZbSettingPop.o
        public void b() {
            ZbSettingConfig zbSettingConfig = (ZbSettingConfig) glide.w_.a.m.f.b(LmZbActivity.this.o, ZbSettingConfig.class);
            glide.w_.a.m.a.b("aabb", "lastZbSettingConfigJson:" + zbSettingConfig.isAllTransitionsDisableOpen());
            glide.w_.a.m.a.b("aabb", "zbSettingConfig:" + LmZbActivity.this.n.isAllTransitionsDisableOpen());
            if (LmZbActivity.this.n == null || zbSettingConfig == null) {
                return;
            }
            if (LmZbActivity.this.n.getBgVagueNum() != zbSettingConfig.getBgVagueNum()) {
                int bgVagueNum2 = LmZbActivity.this.n.getBgVagueNum2();
                glide.w_.a.m.a.b("aaat", "vagueNum:" + bgVagueNum2);
                if (bgVagueNum2 > 0) {
                    if (LmZbActivity.this.g1 == null) {
                        LmZbActivity.this.g1 = new glide.a_.b_.d();
                        LmZbActivity.this.g1.v(bgVagueNum2);
                        LmZbActivity.this.shootVideoCamera.getBackGroundLayer().J(LmZbActivity.this.g1);
                    } else {
                        LmZbActivity.this.g1.v(bgVagueNum2);
                    }
                } else if (LmZbActivity.this.g1 != null) {
                    LmZbActivity.this.g1.v(1.0f);
                    LmZbActivity.this.g1.v(bgVagueNum2);
                }
                LmZbActivity.this.R.S0("Z002_" + LmZbActivity.this.n.getBgVagueNum());
            }
            if (LmZbActivity.this.n.isBgIsOpenBgLoop() != zbSettingConfig.isBgIsOpenBgLoop()) {
                LmZbActivity.this.J6();
                glide.r_.a.g.d dVar = LmZbActivity.this.R;
                StringBuilder sb = new StringBuilder();
                sb.append("Z00");
                sb.append(LmZbActivity.this.n.isBgIsOpenBgLoop() ? "5" : "6");
                dVar.S0(sb.toString());
                if (LmZbActivity.this.n.isBgIsOpenBgLoop()) {
                    LmZbActivity.this.R.R0(321);
                } else if (LmZbActivity.this.g != null) {
                    LmZbActivity.this.R.R0(LmZbActivity.this.g.getTemplateCarouselSwitch() ? 321 : 322);
                }
            }
            if (LmZbActivity.this.n.getBgLoopType() != zbSettingConfig.getBgLoopType()) {
                LmZbActivity.this.J6();
                LmZbActivity.this.R.S0("Z003_" + LmZbActivity.this.n.getBgLoopType());
            }
            if (LmZbActivity.this.n.getBgLoopTime() != zbSettingConfig.getBgLoopTime()) {
                LmZbActivity.this.J6();
                LmZbActivity.this.R.S0("Z004_" + LmZbActivity.this.n.getBgLoopTime());
            }
            if (LmZbActivity.this.n.isFrontCamera() != zbSettingConfig.isFrontCamera()) {
                LmZbActivity.this.t4();
            }
            if (LmZbActivity.this.n.getDpiType() != zbSettingConfig.getDpiType()) {
                LmZbActivity.this.L1 = true;
                LmZbActivity.this.finish();
            }
            if (LmZbActivity.this.n.getRxEdgeCropNum() != zbSettingConfig.getRxEdgeCropNum()) {
                LmZbActivity.this.R.f1();
                LmZbActivity.this.R.S0("Z0035_" + LmZbActivity.this.n.getRxEdgeCropNum());
            }
            if (LmZbActivity.this.n.isShowYqm() != zbSettingConfig.isShowYqm()) {
                if (LmZbActivity.this.n.isShowYqm()) {
                    LmZbActivity.this.llYqm.setVisibility(0);
                    LmZbActivity.this.R.R0(346);
                    LmZbActivity.this.m().removeCallbacks(LmZbActivity.this.Z0);
                    LmZbActivity.this.m().postDelayed(LmZbActivity.this.Z0, 10000L);
                } else {
                    LmZbActivity.this.llYqm.setVisibility(8);
                    LmZbActivity.this.m().removeCallbacks(LmZbActivity.this.Z0);
                    LmZbActivity.this.R.R0(347);
                }
            }
            if (LmZbActivity.this.n.isLSOProtectArea() != zbSettingConfig.isLSOProtectArea()) {
                LmZbActivity.this.X5();
                glide.r_.a.g.d dVar2 = LmZbActivity.this.R;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Z00");
                sb2.append(LmZbActivity.this.n.isLSOProtectArea() ? "40" : "41");
                dVar2.S0(sb2.toString());
            }
            if (LmZbActivity.this.n.isEditLSOProtectArea() != zbSettingConfig.isEditLSOProtectArea()) {
                LmZbActivity.this.E4();
            }
            if (LmZbActivity.this.n.getZsZbType() != zbSettingConfig.getZsZbType()) {
                LmZbActivity.this.e6(true, true);
                LmZbActivity.this.N6(false);
            }
            if (LmZbActivity.this.n.getKtStrength() != zbSettingConfig.getKtStrength() || LmZbActivity.this.n.getKtLanMuStrength() != zbSettingConfig.getKtLanMuStrength()) {
                LmZbActivity.this.R.p1();
                LmZbActivity.this.R.S0("Z0031_" + LmZbActivity.this.n.getKtStrength());
                LmZbActivity.this.R.S0("Z0033_" + LmZbActivity.this.n.getKtLanMuStrength());
            }
            if (LmZbActivity.this.n.getLmLatitude() != zbSettingConfig.getLmLatitude() || LmZbActivity.this.n.getLanMuLatitude() != zbSettingConfig.getLanMuLatitude()) {
                LmZbActivity.this.R.q1();
                LmZbActivity.this.R.S0("Z0032_" + LmZbActivity.this.n.getLmLatitude());
                LmZbActivity.this.R.S0("Z0034_" + LmZbActivity.this.n.getLanMuLatitude());
            }
            if (LmZbActivity.this.n.isKtReinforce() != zbSettingConfig.isKtReinforce()) {
                LmZbActivity.this.R.r1();
                glide.r_.a.g.d dVar3 = LmZbActivity.this.R;
                StringBuilder sb3 = new StringBuilder();
                sb3.append("Z00");
                sb3.append(!LmZbActivity.this.n.isKtReinforce() ? "36" : "37");
                dVar3.S0(sb3.toString());
            }
            if (LmZbActivity.this.n.isOpenFillet() != zbSettingConfig.isOpenFillet()) {
                LmZbActivity.this.R.s0();
                glide.r_.a.g.d dVar4 = LmZbActivity.this.R;
                StringBuilder sb4 = new StringBuilder();
                sb4.append("Z00");
                sb4.append(LmZbActivity.this.n.isOpenFillet() ? "16" : "17");
                dVar4.S0(sb4.toString());
            }
            if (LmZbActivity.this.n.getMirrorMap().get(LmZbActivity.this.n.getCameraName()) != zbSettingConfig.getMirrorMap().get(zbSettingConfig.getCameraName())) {
                LmZbActivity.this.R.t0();
                LmZbActivity.this.R.Y0();
                LmZbActivity.this.R.R0(LmZbActivity.this.n.getMirrorMap().get(LmZbActivity.this.n.getCameraName()).booleanValue() ? 235 : 236);
            }
            if (LmZbActivity.this.n.isOpenCompare() != zbSettingConfig.isOpenCompare()) {
                LmZbActivity.this.r5();
                glide.r_.a.g.d dVar5 = LmZbActivity.this.R;
                StringBuilder sb5 = new StringBuilder();
                sb5.append("Z00");
                sb5.append(LmZbActivity.this.n.isOpenCompare() ? "20" : "21");
                dVar5.S0(sb5.toString());
            }
            if (LmZbActivity.this.n.isOpenProduct() != zbSettingConfig.isOpenProduct()) {
                LmZbActivity.this.f5();
            }
            if (LmZbActivity.this.n.isProductLoop() != zbSettingConfig.isProductLoop()) {
                LmZbActivity.this.c5();
            }
            if (LmZbActivity.this.n.getProductLoopTime() != zbSettingConfig.getProductLoopTime()) {
                LmZbActivity.this.Z5();
            }
            if (LmZbActivity.this.n.isOpenProductVolume() != zbSettingConfig.isOpenProductVolume()) {
                LmZbActivity.this.a6();
            }
            if (LmZbActivity.this.n.getProductVolume() != zbSettingConfig.getProductVolume()) {
                LmZbActivity.this.a6();
            }
            if (LmZbActivity.this.n.isShow16bi9() != zbSettingConfig.isShow16bi9()) {
                LmZbActivity lmZbActivity = LmZbActivity.this;
                lmZbActivity.g6(lmZbActivity.n.isShow16bi9());
            }
            if (LmZbActivity.this.n.getSoundEffectVolume() != zbSettingConfig.getSoundEffectVolume()) {
                if (LmZbActivity.this.c0 != null) {
                    float soundEffectVolume = LmZbActivity.this.n.getSoundEffectVolume() / 100.0f;
                    if (glide.w_.a.m.i.a("is_close_voice")) {
                        soundEffectVolume = 0.0f;
                    }
                    LmZbActivity.this.c0.setVolume(soundEffectVolume, soundEffectVolume);
                }
                LmZbActivity.this.R.S0("H1_" + LmZbActivity.this.n.getSoundEffectVolume());
            }
            if (!LmZbActivity.this.n.getSelPortraitTransitions().equals(zbSettingConfig.getSelPortraitTransitions()) || LmZbActivity.this.n.getPortraitTransitionsTime() != zbSettingConfig.getPortraitTransitionsTime()) {
                if (LmZbActivity.this.D0 != null) {
                    LmZbActivity.this.D0.P0();
                    LmZbActivity.this.D0.o1(LmZbActivity.this.n);
                }
                if (!LmZbActivity.this.n.getSelPortraitTransitions().equals(zbSettingConfig.getSelPortraitTransitions())) {
                    LmZbActivity.this.R.S0('B' + LmZbActivity.this.n.getSelPortraitTransitions() + "-" + LmZbActivity.this.n.getSelPendantTransitions());
                }
            }
            if (!LmZbActivity.this.n.getSelPendantTransitions().equals(zbSettingConfig.getSelPendantTransitions())) {
                LmZbActivity.this.R.S0('B' + LmZbActivity.this.n.getSelPortraitTransitions() + "-" + LmZbActivity.this.n.getSelPendantTransitions());
            }
            if (LmZbActivity.this.n.isAllTransitionsDisableOpen() != zbSettingConfig.isAllTransitionsDisableOpen()) {
                LmZbActivity.this.R.R0(LmZbActivity.this.n.isAllTransitionsDisableOpen() ? 240 : 239);
            }
            LmZbActivity lmZbActivity2 = LmZbActivity.this;
            lmZbActivity2.o = glide.w_.a.m.f.a(lmZbActivity2.n);
        }

        @Override // com.luxin.yichuang.pop.ZbSettingPop.o
        public void c() {
            YqmView yqmView = LmZbActivity.this.llYqm;
            if (yqmView != null) {
                yqmView.j();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a4 extends TypeToken<List<BgBean>> {
        public a4(LmZbActivity lmZbActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends TypeToken<List<BgBean>> {
        public b(LmZbActivity lmZbActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b0 implements glide.w_.a.i.b.a {
        public b0() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            LmZbActivity.this.f1.a0();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b1 implements f0.d {
        public final /* synthetic */ int a;

        public b1(LmZbActivity lmZbActivity, int i) {
            this.a = i;
        }

        @Override // glide.r_.a.p.f0.d
        public void a() {
            glide.r_.a.p.r.s().P();
            glide.r_.a.p.r.s().v(this.a, false);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b2 implements LSOLayerTouchViewCustom.o {
        public b2() {
        }

        @Override // com.luxin.yichuang.view.langsong.LSOLayerTouchViewCustom.o
        public void a(boolean z) {
            if (LmZbActivity.this.M0 == null || !LmZbActivity.this.M0.o()) {
                boolean isRxWzFollow = LmZbActivity.this.n.isRxWzFollow();
                if (glide.w_.a.b.b.z() && isRxWzFollow) {
                    LmZbActivity.this.E5(true, 1);
                }
            } else {
                LmZbActivity.this.M0.b4();
            }
            glide.w_.a.m.a.b("aaat", "人像手势抬起");
        }

        @Override // com.luxin.yichuang.view.langsong.LSOLayerTouchViewCustom.o
        public void b() {
            if (LmZbActivity.this.M0 == null || !LmZbActivity.this.M0.o()) {
                return;
            }
            LmZbActivity.this.M0.b4();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b3 extends CountDownTimer {
        public final /* synthetic */ long a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b3(long j, long j2, long j3) {
            super(j, j2);
            this.a = j3;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            LmZbActivity.this.s4();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            LmZbActivity.this.M1 = this.a - j;
            String j2 = glide.w_.a.m.j.j(LmZbActivity.this.M1);
            if (LmZbActivity.this.tvZbLz != null && !TextUtils.isEmpty(j2)) {
                LmZbActivity.this.tvZbLz.setText(j2);
            }
            if (LmZbActivity.this.tvZbLz2 == null || TextUtils.isEmpty(j2)) {
                return;
            }
            LmZbActivity.this.tvZbLz2.setText(j2);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b4 extends TypeToken<List<BgBean>> {
        public b4(LmZbActivity lmZbActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements ViewTreeObserver.OnGlobalLayoutListener {
        public c() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            glide.w_.a.m.a.f("testsss", "走了 templateGoLmZbEvent case2 :bannerPageChange中的showForeGround");
            if (LmZbActivity.this.Y.getProductBeanList().size() > LmZbActivity.this.myImgVideoBannerView.getCurrentItem()) {
                LmZbActivity lmZbActivity = LmZbActivity.this;
                lmZbActivity.i6(lmZbActivity.Y.getProductBeanList().get(LmZbActivity.this.myImgVideoBannerView.getCurrentItem()));
            }
            LmZbActivity.this.f5();
            LmZbActivity.this.myImgVideoBannerView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c0 implements Runnable {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis() - LmZbActivity.this.p0;
                LmZbActivity.this.R.S0('l' + String.valueOf(currentTimeMillis));
            }
        }

        public c0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            if (glide.w_.a.m.i.a("djw_is_gl_set")) {
                LmZbActivity.this.R.R0(934);
            } else {
                LmZbActivity.this.R.R0(935);
            }
            LmZbActivity.this.R.R0(glide.w_.a.m.i.a("is_close_voice") ? 350 : 349);
            glide.r_.a.m.d.e().k("r" + LmZbActivity.this.g.getId() + "," + LmZbActivity.this.h);
            LmZbActivity.this.R.S0('B' + LmZbActivity.this.n.getSelPortraitTransitions() + "-" + LmZbActivity.this.n.getSelPendantTransitions());
            if (LmZbActivity.this.M0 != null) {
                LmZbActivity.this.M0.t3();
            }
            LmZbActivity.this.R.S0('a' + glide.w_.a.b.b.i() + "");
            LmZbActivity.this.R.R0(LmZbActivity.this.n.isAllTransitionsDisableOpen() ? 240 : 239);
            LmZbActivity.this.R.R0(LmZbActivity.this.K0 ? 329 : 328);
            LSOSegmentLiveTest lSOSegmentLiveTest = LmZbActivity.this.shootVideoCamera;
            if (lSOSegmentLiveTest != null) {
                MediaPlayer mediaPlayer = lSOSegmentLiveTest.getMediaPlayer();
                if (LmZbActivity.this.Y.getBgType() == 2 && mediaPlayer != null && mediaPlayer.isPlaying()) {
                    LmZbActivity.this.R.R0(310);
                } else {
                    LmZbActivity.this.R.R0(311);
                }
            }
            if (LmZbActivity.this.h1) {
                str = "1_" + LmZbActivity.this.M1;
            } else {
                str = "0_0";
            }
            LmZbActivity.this.R.S0('M' + str);
            glide.r_.a.m.d.e().j(LmZbActivity.this.g, LmZbActivity.this.i, LmZbActivity.this.h, LmZbActivity.this.Y);
            if (LmZbActivity.this.Y.isBgVoiceOpen()) {
                LmZbActivity.this.R.R0(302);
            } else {
                LmZbActivity.this.R.R0(303);
            }
            LmZbActivity.this.R.S0("Z002_" + LmZbActivity.this.n.getBgVagueNum());
            LmZbActivity.this.R.S0("Z003_" + LmZbActivity.this.n.getBgLoopType());
            LmZbActivity.this.R.S0("Z004_" + LmZbActivity.this.n.getBgLoopTime());
            glide.r_.a.g.d dVar = LmZbActivity.this.R;
            StringBuilder sb = new StringBuilder();
            sb.append("Z00");
            sb.append(LmZbActivity.this.n.isBgIsOpenBgLoop() ? "5" : "6");
            dVar.S0(sb.toString());
            if (LmZbActivity.this.n.isBgIsOpenBgLoop()) {
                LmZbActivity.this.R.R0(321);
            } else if (LmZbActivity.this.g != null) {
                LmZbActivity.this.R.R0(LmZbActivity.this.g.getTemplateCarouselSwitch() ? 321 : 322);
            }
            LmZbActivity.this.I5();
            glide.r_.a.g.d dVar2 = LmZbActivity.this.R;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Z00");
            sb2.append(LmZbActivity.this.n.isFrontCamera() ? "14" : "15");
            dVar2.S0(sb2.toString());
            glide.r_.a.g.d dVar3 = LmZbActivity.this.R;
            StringBuilder sb3 = new StringBuilder();
            sb3.append("Z00");
            sb3.append(LmZbActivity.this.n.isOpenFillet() ? "16" : "17");
            dVar3.S0(sb3.toString());
            LmZbActivity.this.R.R0(LmZbActivity.this.n.getMirrorMap().get(LmZbActivity.this.n.getCameraName()).booleanValue() ? 235 : 236);
            glide.r_.a.g.d dVar4 = LmZbActivity.this.R;
            StringBuilder sb4 = new StringBuilder();
            sb4.append("Z00");
            sb4.append(LmZbActivity.this.n.isOpenCompare() ? "20" : "21");
            dVar4.S0(sb4.toString());
            glide.r_.a.g.d dVar5 = LmZbActivity.this.R;
            StringBuilder sb5 = new StringBuilder();
            sb5.append("Z00");
            sb5.append(LmZbActivity.this.n.isShow16bi9() ? "22" : "23");
            dVar5.S0(sb5.toString());
            LmZbActivity.this.R.R0(LmZbActivity.this.n.isShowYqm() ? 346 : 347);
            if (glide.w_.a.m.i.a("is_good_mode")) {
                LmZbActivity.this.R.S0("Z0042");
            } else {
                LmZbActivity.this.R.S0("Z0043");
            }
            LmZbActivity.this.R.S0("Z0031_" + LmZbActivity.this.n.getKtStrength());
            LmZbActivity.this.R.S0("Z0032_" + LmZbActivity.this.n.getLmLatitude());
            LmZbActivity.this.R.S0("Z0033_" + LmZbActivity.this.n.getKtLanMuStrength());
            LmZbActivity.this.R.S0("Z0034_" + LmZbActivity.this.n.getLanMuLatitude());
            LmZbActivity.this.R.S0("Z0035_" + LmZbActivity.this.n.getRxEdgeCropNum());
            LmZbActivity.this.R.R0(LmZbActivity.this.n.isRxWzFollow() ? 700 : 701);
            glide.r_.a.g.d dVar6 = LmZbActivity.this.R;
            StringBuilder sb6 = new StringBuilder();
            sb6.append("Z00");
            sb6.append(!LmZbActivity.this.n.isKtReinforce() ? "36" : "37");
            dVar6.S0(sb6.toString());
            glide.r_.a.g.d dVar7 = LmZbActivity.this.R;
            StringBuilder sb7 = new StringBuilder();
            sb7.append("Z00");
            sb7.append(LmZbActivity.this.n.isOpenKtGlCj() ? "38" : "39");
            dVar7.S0(sb7.toString());
            glide.r_.a.g.d dVar8 = LmZbActivity.this.R;
            StringBuilder sb8 = new StringBuilder();
            sb8.append("Z00");
            sb8.append(LmZbActivity.this.n.isLSOProtectArea() ? "40" : "41");
            dVar8.S0(sb8.toString());
            boolean a2 = glide.w_.a.m.i.a("is_open_voice_alarm");
            glide.r_.a.g.d dVar9 = LmZbActivity.this.R;
            StringBuilder sb9 = new StringBuilder();
            sb9.append("Z00");
            sb9.append(a2 ? "44" : "45");
            dVar9.S0(sb9.toString());
            glide.r_.a.g.d dVar10 = LmZbActivity.this.R;
            StringBuilder sb10 = new StringBuilder();
            sb10.append("Z00");
            sb10.append(LmZbActivity.this.n.getIsOpenGjYjz() == 1 ? "47" : "48");
            dVar10.S0(sb10.toString());
            glide.r_.a.g.d dVar11 = LmZbActivity.this.R;
            StringBuilder sb11 = new StringBuilder();
            sb11.append("Z00");
            sb11.append(LmZbActivity.this.n.isRxShowHide() ? "49" : "50");
            dVar11.S0(sb11.toString());
            LmZbActivity.this.R.S0("Z0046_" + LmZbActivity.this.k.l0());
            if (LmZbActivity.this.n.getZbType() == 1) {
                LmZbActivity.this.R.R0(114);
            } else if (LmZbActivity.this.n.getZbType() == 2) {
                LmZbActivity.this.R.R0(113);
            } else if (LmZbActivity.this.n.getZbType() == 3) {
                LmZbActivity.this.R.R0(112);
            } else if (LmZbActivity.this.n.getZbType() == 4) {
                LmZbActivity.this.R.R0(116);
            }
            LmZbActivity lmZbActivity = LmZbActivity.this;
            if (lmZbActivity.shootVideoCamera != null) {
                lmZbActivity.R.T0(LmZbActivity.this.shootVideoCamera.getOverLayerList());
            }
            String json = LmZbActivity.this.j.toJson(glide.r_.a.n.g.s.i().m());
            LmZbActivity.this.R.S0('c' + json);
            String json2 = LmZbActivity.this.j.toJson(glide.r_.a.n.g.s.i().v());
            LmZbActivity.this.R.S0('d' + json2);
            String json3 = LmZbActivity.this.j.toJson(glide.r_.a.n.g.s.i().t());
            LmZbActivity.this.R.S0('e' + json3);
            List<PendantCustomEntity> f2 = glide.r_.a.n.g.n.c().f();
            f2.add(0, new PendantCustomEntity());
            String json4 = LmZbActivity.this.j.toJson(f2);
            LmZbActivity.this.R.S0(3 + json4);
            String json5 = LmZbActivity.this.j.toJson(glide.r_.a.n.g.n.c().k());
            LmZbActivity.this.R.S0(4 + json5);
            if (LmZbActivity.this.Y0 != null) {
                LmZbActivity.this.Y0.K0(0);
                LmZbActivity.this.Y0.J0();
            }
            LmZbActivity.this.b1.p0(LmZbActivity.this.Y);
            LmZbActivity.this.c1.K0(LmZbActivity.this.Y);
            LmZbActivity.this.d1.g0();
            LmZbActivity.this.i1.n0();
            LmZbActivity.this.o1.w0();
            String json6 = LmZbActivity.this.j.toJson(glide.r_.a.n.g.s.i().u());
            LmZbActivity.this.R.S0('n' + json6);
            LmZbActivity.this.R.R0(LmZbActivity.this.e0 ? 401 : 400);
            if (LmZbActivity.this.e0) {
                if (LmZbActivity.this.U0) {
                    LmZbActivity.this.R.R0(815);
                } else {
                    LmZbActivity.this.R.R0(814);
                }
                if (LmZbActivity.this.a1) {
                    LmZbActivity.this.R.R0(816);
                } else {
                    LmZbActivity.this.R.R0(817);
                }
                LmZbActivity.this.R.R0(LmZbActivity.this.startShootView.getCmd());
                String charSequence = LmZbActivity.this.tv_record_time.getText().toString();
                if (!TextUtils.isEmpty(charSequence) && !charSequence.equals("00:00")) {
                    LmZbActivity.this.R.R0(807);
                    LmZbActivity.this.m().postDelayed(new a(), 500L);
                }
            }
            PendantView pendantView = LmZbActivity.this.pendantView;
            if (pendantView != null) {
                pendantView.Q();
                LmZbActivity.this.pendantView.O();
            }
            LmZbActivity.this.R.S0('j' + LmZbActivity.this.Y.getBgVolume() + "");
            if (LmZbActivity.this.J) {
                LmZbActivity.this.R.R0(306);
            } else {
                LmZbActivity.this.R.R0(307);
            }
            LmZbActivity.this.R.S0("k" + LmZbActivity.this.n.getProductVolume() + "");
            if (LmZbActivity.this.s0 != null && LmZbActivity.this.s0.size() > 0) {
                if (((glide.r_.a.q.u.a) LmZbActivity.this.s0.get(LmZbActivity.this.myImgVideoBannerView.getCurrentItem())).c()) {
                    LmZbActivity.this.R.R0(327);
                } else {
                    LmZbActivity.this.R.R0(326);
                }
            }
            if (LmZbActivity.this.n.isOpenProductVolume()) {
                LmZbActivity.this.R.R0(323);
            } else {
                LmZbActivity.this.R.R0(324);
            }
            if (LmZbActivity.this.n.isOpenProduct()) {
                LmZbActivity.this.R.R0(304);
            } else {
                LmZbActivity.this.R.R0(305);
            }
            LmZbActivity.this.R.R0(910);
            LmZbActivity.this.R.S0('t' + LmZbActivity.this.n.getMarqueeTemplateContentJson());
            LmZbActivity.this.R.R0(LmZbActivity.this.n.isMarqueeIsOpen() ? 252 : 253);
            if (LmZbActivity.this.n.getDjwSaveWidth() != 0.0f) {
                LmZbActivity.this.R.R0(516);
            }
            if (LmZbActivity.this.n.getDjwSaveWidth2() != 0.0f) {
                LmZbActivity.this.R.R0(515);
            }
            List<PendantClassifyEntity> e = glide.r_.a.n.g.m.b().e();
            LmZbActivity.this.R.S0('v' + glide.w_.a.m.f.a(e));
            int i = LmZbActivity.this.E;
            if (i == 0) {
                LmZbActivity.this.m5("107");
                LmZbActivity.this.R.R0(912);
            } else if (i == 1) {
                LmZbActivity.this.m5("108");
                LmZbActivity.this.R.R0(913);
            } else if (i == 2) {
                LmZbActivity.this.m5("109");
                LmZbActivity.this.R.R0(914);
            } else if (i == 3) {
                LmZbActivity.this.m5("110");
                LmZbActivity.this.R.R0(915);
            }
            List<SoundEffectEntity> e2 = glide.r_.a.n.g.q.b().e();
            LmZbActivity.this.R.S0('s' + LmZbActivity.this.j.toJson(e2));
            LmZbActivity.this.R.S0("H1_" + LmZbActivity.this.n.getSoundEffectVolume());
            LmZbActivity.this.R.S0("H2_" + glide.r_.a.n.e.e());
            LmZbActivity.this.R.S0("H4_" + glide.r_.a.n.e.f() + "_" + glide.r_.a.n.e.d());
            glide.r_.a.g.d dVar12 = LmZbActivity.this.R;
            StringBuilder sb12 = new StringBuilder();
            sb12.append("H5_");
            sb12.append(glide.r_.a.n.e.c());
            dVar12.S0(sb12.toString());
            String z = glide.w_.a.m.e.z(LmZbActivity.this.getExternalFilesDir("data_info") + File.separator + "gc_config.txt");
            GcSetBean gcSetBean = !TextUtils.isEmpty(z) ? (GcSetBean) glide.w_.a.m.f.c().fromJson(z, GcSetBean.class) : new GcSetBean();
            LmZbActivity.this.R.S0("H8_" + gcSetBean.getGcLineType());
            LmZbActivity.this.R.S0("H9_" + gcSetBean.getGcTextSize());
            LmZbActivity.this.R.S0("H10_" + gcSetBean.getGcColor());
            LmZbActivity.this.R.S0("H11_" + gcSetBean.getGcTextType());
            LmZbActivity.this.R.S0("H12_" + gcSetBean.getGcShowType());
            if (LmZbActivity.this.g0 > 0) {
                LmZbActivity.this.R.S0('G' + String.valueOf(LmZbActivity.this.g0));
            } else {
                LmZbActivity.this.R.S0('G' + String.valueOf(0));
            }
            LmZbActivity.this.R.R0(LmZbActivity.this.m1 ? 517 : 518);
            if (LmZbActivity.this.Y.getDjwTier() == 0) {
                LmZbActivity.this.R.R0(523);
            } else if (LmZbActivity.this.Y.getDjwTier() == 1) {
                LmZbActivity.this.R.R0(519);
            } else if (LmZbActivity.this.Y.getDjwTier() == 2) {
                LmZbActivity.this.R.R0(520);
            }
            if (LmZbActivity.this.M) {
                int i2 = LmZbActivity.this.L;
                if (i2 == 1) {
                    LmZbActivity.this.R.R0(500);
                } else if (i2 == 2) {
                    LmZbActivity.this.R.R0(501);
                } else if (i2 == 3) {
                    LmZbActivity.this.R.R0(502);
                }
                LmZbActivity.this.R.R0(LmZbActivity.this.q1 ? 937 : 936);
            }
            LmZbActivity.this.R.S0('Y' + String.valueOf(LmZbActivity.this.n.getAllVoiceNum()));
            LmZbActivity.this.R.S0('W' + String.valueOf(LmZbActivity.this.e1.l0()));
            LmZbActivity.this.R.S0("Z06" + LmZbActivity.this.l1);
            if (glide.r_.a.i.a.h == 1) {
                LmZbActivity.this.R.R0(907);
            } else {
                LmZbActivity.this.R.R0(908);
            }
            if (glide.r_.a.p.r.s().C()) {
                LmZbActivity.this.R.S0("Z16" + glide.r_.a.p.r.s().u());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c1 extends CountDownTimer {
        public final /* synthetic */ int[] a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c1(long j, long j2, int[] iArr) {
            super(j, j2);
            this.a = iArr;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            glide.w_.a.m.a.b("aaat", "结束：");
            LmZbActivity.this.z6();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            glide.w_.a.m.a.b("aaat", "计时cont[0]：" + this.a[0]);
            int[] iArr = this.a;
            iArr[0] = iArr[0] + (-1);
            if (iArr[0] >= 0) {
                LmZbActivity.this.tvGestureTime.setText("跳过 " + this.a[0] + "(S)");
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c2 extends BaseObserver<BaseObjectResponse<LinkPromotionBean>> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<MarqueeTemplateBean>> {
            public a(c2 c2Var) {
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                LmZbActivity.this.U4();
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                LmZbActivity.this.U4();
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class d implements Runnable {
            public d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                LmZbActivity.this.U4();
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class e implements Runnable {
            public e() {
            }

            @Override // java.lang.Runnable
            public void run() {
                LmZbActivity.this.U4();
            }
        }

        public c2(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            LmZbActivity lmZbActivity = LmZbActivity.this;
            if (lmZbActivity.flMarquee == null) {
                return;
            }
            lmZbActivity.rvMarquee.postDelayed(new e(), 2000L);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<LinkPromotionBean> baseObjectResponse) {
            if (LmZbActivity.this.flMarquee == null) {
                return;
            }
            String picUrl = baseObjectResponse.getData().getPicUrl();
            ArrayList arrayList = new ArrayList();
            MarqueeTemplateBean marqueeTemplateBean = new MarqueeTemplateBean();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(picUrl);
            marqueeTemplateBean.setTemplateName("欢迎使用易创相机");
            marqueeTemplateBean.setMarqueeTextList(arrayList2);
            marqueeTemplateBean.setSel(true);
            arrayList.add(0, marqueeTemplateBean);
            LmZbActivity.this.L0 = glide.w_.a.m.f.a(arrayList);
            String marqueeTemplateContentJson = LmZbActivity.this.n.getMarqueeTemplateContentJson();
            if (LmZbActivity.this.n.isSaveMarquee()) {
                LmZbActivity.this.rvMarquee.postDelayed(new c(), 2000L);
                return;
            }
            List list = (List) glide.w_.a.m.f.c().fromJson(marqueeTemplateContentJson, new a(this).getType());
            if (list == null) {
                list = new ArrayList();
            }
            MarqueeTemplateBean marqueeTemplateBean2 = new MarqueeTemplateBean();
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(picUrl);
            marqueeTemplateBean2.setTemplateName("欢迎使用易创相机");
            marqueeTemplateBean2.setMarqueeTextList(arrayList3);
            marqueeTemplateBean2.setSel(true);
            list.add(0, marqueeTemplateBean2);
            LmZbActivity.this.n.setMarqueeTemplateContentJson(glide.w_.a.m.f.a(list), true);
            LmZbActivity lmZbActivity = LmZbActivity.this;
            lmZbActivity.o = glide.w_.a.m.f.a(lmZbActivity.n);
            LmZbActivity.this.l.t0();
            LmZbActivity.this.rvMarquee.postDelayed(new b(), 2000L);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            LmZbActivity.this.rvMarquee.postDelayed(new d(), 2000L);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c3 extends TypeToken<List<BgBean>> {
        public c3(LmZbActivity lmZbActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c4 implements Runnable {
        public c4() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LmZbActivity lmZbActivity = LmZbActivity.this;
            if (lmZbActivity.pendantView != null) {
                lmZbActivity.c6(lmZbActivity.g, LmZbActivity.this.h);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            glide.r_.a.n.g.s.i().F(LmZbActivity.this.Y);
            String json = LmZbActivity.this.j.toJson(glide.r_.a.n.g.s.i().m());
            LmZbActivity.this.R.S0('c' + json);
            String json2 = LmZbActivity.this.j.toJson(glide.r_.a.n.g.s.i().u());
            LmZbActivity.this.R.S0('n' + json2);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d0 implements MediaPlayer.OnPreparedListener {
        public final /* synthetic */ SoundEffectEntity a;
        public final /* synthetic */ String b;

        public d0(SoundEffectEntity soundEffectEntity, String str) {
            this.a = soundEffectEntity;
            this.b = str;
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            if (LmZbActivity.this.c0 == null || LmZbActivity.this.c0.isPlaying()) {
                return;
            }
            LmZbActivity.this.c0.start();
            LmZbActivity.this.R.S0("H4_" + this.a.getId() + "_1");
            LmZbActivity.this.G4();
            SoundEffectEntity soundEffectEntity = glide.r_.a.n.e.a;
            if (soundEffectEntity != null) {
                soundEffectEntity.setPlay(true);
                q.a.a.c.c().l(new glide.r_.a.d.d1());
            }
            LmZbActivity.this.d0 = this.b;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d1 extends CountDownTimer {
        public d1(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            LmZbActivity.this.A6();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            if (glide.r_.a.p.r.s().D()) {
                LmZbActivity.this.flCountdown.setAlpha(0.0f);
            } else {
                LmZbActivity.this.flCountdown.setAlpha(1.0f);
            }
            LmZbActivity.this.tvCountdown.setTextSize(168.0f);
            String str = LmZbActivity.this.i0 + "";
            ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 0.5f);
            scaleAnimation.setDuration(500L);
            LmZbActivity.this.tvCountdown.startAnimation(scaleAnimation);
            LmZbActivity.this.tvCountdown.setText(str);
            LmZbActivity.X2(LmZbActivity.this);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d2 extends TypeToken<List<BgBean>> {
        public d2(LmZbActivity lmZbActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d3 implements glide.w_.a.i.b.a {
        public d3() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            LmZbActivity.this.finish();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d4 implements Runnable {
        public d4() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (LmZbActivity.this.llToolbar.getVisibility() == 0 || LmZbActivity.this.llLeftTool.getVisibility() == 0) {
                return;
            }
            LmZbActivity.this.Q4(false);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends TypeToken<List<BgBean>> {
        public e(LmZbActivity lmZbActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e0 implements MediaPlayer.OnCompletionListener {
        public final /* synthetic */ SoundEffectEntity a;

        public e0(SoundEffectEntity soundEffectEntity) {
            this.a = soundEffectEntity;
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            LmZbActivity.this.R.S0("H4_" + this.a.getId() + "_0");
            if (this.a.getSoundEffectType() != 1) {
                q.a.a.c.c().l(new glide.r_.a.d.x0());
                LmZbActivity.this.G4();
            } else if (glide.r_.a.n.e.c != 2) {
                LmZbActivity.this.S0.s0(0, glide.r_.a.n.e.a().longValue());
            } else {
                q.a.a.c.c().l(new glide.r_.a.d.x0());
                LmZbActivity.this.G4();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e1 implements d.h0 {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements glide.a_.c_.e0 {
            public final /* synthetic */ List a;

            /* renamed from: com.luxin.yichuang.ui.act.LmZbActivity$e1$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class RunnableC0040a implements Runnable {
                public final /* synthetic */ boolean a;

                /* renamed from: com.luxin.yichuang.ui.act.LmZbActivity$e1$a$a$a, reason: collision with other inner class name */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
                public class C0041a implements FenShenPop.q {
                    public C0041a() {
                    }

                    @Override // com.luxin.yichuang.pop.FenShenPop.q
                    public void a() {
                        if (TextUtils.isEmpty(LmZbActivity.this.Y.getFenShenJson())) {
                            return;
                        }
                        RunnableC0040a runnableC0040a = RunnableC0040a.this;
                        if (runnableC0040a.a) {
                            LmZbActivity.this.Y.setShowRx(LmZbActivity.this.J);
                            LmZbActivity.this.c1.S0((FenShenEntity) glide.w_.a.m.f.c().fromJson(LmZbActivity.this.Y.getFenShenJson(), FenShenEntity.class), LmZbActivity.this.Y);
                        }
                    }
                }

                public RunnableC0040a(boolean z) {
                    this.a = z;
                }

                @Override // java.lang.Runnable
                public void run() {
                    LmZbActivity.this.c1.D0(new C0041a());
                    LmZbActivity.this.b1.n0(null);
                    if (TextUtils.isEmpty(LmZbActivity.this.Y.getYunJinEntityJson()) || !this.a) {
                        return;
                    }
                    LmZbActivity.this.b1.n0((YunJinEntity) glide.w_.a.m.f.c().fromJson(LmZbActivity.this.Y.getYunJinEntityJson(), YunJinEntity.class));
                }
            }

            public a(List list) {
                this.a = list;
            }

            /* JADX WARN: Code restructure failed: missing block: B:58:0x0204, code lost:
            
                if (r6.b.a.n.getSelPortraitTransitions().equals("move_and_scale") != false) goto L61;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void a(glide.a_.c_.o r7) {
                /*
                    Method dump skipped, instructions count: 622
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.act.LmZbActivity.e1.a.a(glide.a_.c_.o):void");
            }

            public void onError(String str) {
                LmZbActivity.this.R.n0();
            }
        }

        public e1() {
        }

        @Override // glide.r_.a.g.d.h0
        public void a() {
            glide.w_.a.m.a.b("ddd", "bgBean:" + LmZbActivity.this.Y.getBgPath());
            glide.w_.a.m.a.b("ddd", "selTemplateEntity:" + LmZbActivity.this.g.getTemplateName());
            ArrayList arrayList = new ArrayList();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (BgBean.RelevancePendantBean relevancePendantBean : LmZbActivity.this.Y.getRelevancePendantBeanList()) {
                if (TextUtils.equals("A", relevancePendantBean.getTier()) && glide.r_.a.n.d.k(LmZbActivity.this.Y.getPendantTierShowHideInfo(), relevancePendantBean.getTier()) && linkedHashMap.get(relevancePendantBean.getTier()) == null) {
                    linkedHashMap.put(relevancePendantBean.getTier(), relevancePendantBean);
                }
                if (TextUtils.equals("B", relevancePendantBean.getTier()) && glide.r_.a.n.d.k(LmZbActivity.this.Y.getPendantTierShowHideInfo(), relevancePendantBean.getTier()) && linkedHashMap.get(relevancePendantBean.getTier()) == null) {
                    linkedHashMap.put(relevancePendantBean.getTier(), relevancePendantBean);
                }
                if (TextUtils.equals("C", relevancePendantBean.getTier()) && glide.r_.a.n.d.k(LmZbActivity.this.Y.getPendantTierShowHideInfo(), relevancePendantBean.getTier()) && linkedHashMap.get(relevancePendantBean.getTier()) == null) {
                    linkedHashMap.put(relevancePendantBean.getTier(), relevancePendantBean);
                }
                if (TextUtils.equals("U", relevancePendantBean.getTier()) && glide.r_.a.n.d.k(LmZbActivity.this.Y.getPendantTierShowHideInfo(), relevancePendantBean.getTier()) && linkedHashMap.get(relevancePendantBean.getTier()) == null) {
                    linkedHashMap.put(relevancePendantBean.getTier(), relevancePendantBean);
                }
                if (TextUtils.equals("V", relevancePendantBean.getTier()) && glide.r_.a.n.d.k(LmZbActivity.this.Y.getPendantTierShowHideInfo(), relevancePendantBean.getTier()) && linkedHashMap.get(relevancePendantBean.getTier()) == null) {
                    linkedHashMap.put(relevancePendantBean.getTier(), relevancePendantBean);
                }
                if (TextUtils.equals("W", relevancePendantBean.getTier()) && glide.r_.a.n.d.k(LmZbActivity.this.Y.getPendantTierShowHideInfo(), relevancePendantBean.getTier()) && linkedHashMap.get(relevancePendantBean.getTier()) == null) {
                    linkedHashMap.put(relevancePendantBean.getTier(), relevancePendantBean);
                }
            }
            Iterator it = linkedHashMap.keySet().iterator();
            while (it.hasNext()) {
                BgBean.RelevancePendantBean relevancePendantBean2 = (BgBean.RelevancePendantBean) linkedHashMap.get((String) it.next());
                if (relevancePendantBean2 != null) {
                    PendantCustomEntity pendantCustomEntity = (PendantCustomEntity) LmZbActivity.this.j.fromJson(LmZbActivity.this.j.toJson(relevancePendantBean2), PendantCustomEntity.class);
                    pendantCustomEntity.setRelevance(true);
                    pendantCustomEntity.setPlay(relevancePendantBean2.isAutoPlay());
                    arrayList.add(pendantCustomEntity);
                }
            }
            LmZbActivity.this.R.G0(LmZbActivity.this.Y, arrayList, new ArrayList(), new ArrayList());
            float bgVolume = (LmZbActivity.this.Y.getBgVolume() / 100.0f) * (LmZbActivity.this.n.getAllVoiceNum() / 100.0f);
            if (!LmZbActivity.this.Y.isBgVoiceOpen() || glide.w_.a.m.i.a("is_close_voice")) {
                bgVolume = 0.0f;
            }
            LmZbActivity lmZbActivity = LmZbActivity.this;
            lmZbActivity.shootVideoCamera.setBackGroundPath(lmZbActivity.Y.getBgPath(), bgVolume, new a(arrayList));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e2 implements glide.r_.a.r.c {
        public final /* synthetic */ glide.r_.a.r.a a;

        public e2(glide.r_.a.r.a aVar) {
            this.a = aVar;
        }

        /* JADX WARN: Type inference failed for: r1v2, types: [android.content.Context, com.luxin.yichuang.ui.act.LmZbActivity, com.six.common.base.BaseActivity] */
        @Override // glide.r_.a.r.c
        public void a(int i) {
            if (i == 1) {
                LmZbActivity.this.o5(true);
                return;
            }
            if (i == 2) {
                LmZbActivity.this.h5();
                LmZbActivity.this.guidePageView.setVisibility(8);
                var r1 = LmZbActivity.this;
                r1.l();
                new SsTipPop(r1).a0();
                this.a.k(true);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e3 implements glide.w_.a.i.b.a {
        public e3() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
            LmZbActivity.this.R.A0(LmZbActivity.this.e0);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e4 implements ServiceConnection {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                LmZbActivity.this.B6();
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                LmZbActivity.this.E6();
            }
        }

        public e4() {
        }

        public /* synthetic */ e4(LmZbActivity lmZbActivity, u0 u0Var) {
            this();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            LmZbActivity.this.o0 = ((RecordScreenService.c) iBinder).a();
            if (LmZbActivity.this.e0) {
                LmZbActivity.this.m().postDelayed(new a(), 200L);
            } else {
                LmZbActivity.this.m().postDelayed(new b(), 200L);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements x.i {
        public f() {
        }

        @Override // glide.r_.a.p.x.i
        public void a(TimerTask timerTask) {
            LmZbActivity.this.J0.remove(timerTask);
            LmZbActivity.this.R1 = false;
            if (LmZbActivity.this.E0 && !TextUtils.isEmpty(glide.r_.a.n.d.f375f) && glide.r_.a.n.d.f375f.equals("P")) {
                LmZbActivity.this.shootVideoCameraTouchView.setShowFrame(true);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f0 extends TimerTask {
        public final /* synthetic */ List a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean z = true;
                if (LmZbActivity.this.c0 != null) {
                    boolean z2 = !LmZbActivity.this.c0.isPlaying();
                    LrcBean g = glide.r_.a.p.u.g(f0.this.a, LmZbActivity.this.c0.getCurrentPosition());
                    if (g == null) {
                        String d = glide.r_.a.p.u.d(f0.this.a, 0);
                        if (TextUtils.equals(d, LmZbActivity.this.lrcView.getDefaultText())) {
                            return;
                        }
                        LmZbActivity.this.lrcView.setPercent(0.0f);
                        LmZbActivity.this.lrcView.setDefaultText(d);
                        String d2 = glide.r_.a.p.u.d(f0.this.a, 1);
                        LmZbActivity.this.lrcView.setDefaultText2(d2);
                        LmZbActivity.this.lrcView.requestLayout();
                        glide.w_.a.m.a.b("aaau", "content:" + d);
                        glide.w_.a.m.a.b("aaau", "content2:" + d2);
                        return;
                    }
                    String str = g.content;
                    if (TextUtils.isEmpty(str)) {
                        str = g.getNextContent();
                    }
                    if (!TextUtils.equals(str, LmZbActivity.this.lrcView.getDefaultText())) {
                        LmZbActivity.this.lrcView.setDefaultText(str);
                        LmZbActivity.this.lrcView.setDefaultText2(g.getNextContent());
                        glide.w_.a.m.a.b("aaau", "curText:" + str);
                        glide.w_.a.m.a.b("aaau", "lrcBean.getNextContent():" + g.getNextContent());
                    }
                    if (TextUtils.isEmpty(g.content)) {
                        LmZbActivity.this.lrcView.setPercent(0.0f);
                    } else {
                        float timeCurSub = ((float) g.getTimeCurSub()) / (((float) g.getTimeSub()) * 1.0f);
                        if (timeCurSub <= 1.0f) {
                            LmZbActivity.this.lrcView.setPercent(timeCurSub);
                        }
                    }
                    z = z2;
                } else {
                    LmZbActivity.this.lrcView.setVisibility(8);
                }
                if (!z || LmZbActivity.this.R0 == null) {
                    return;
                }
                LmZbActivity.this.R0.cancel();
                LmZbActivity.this.R0 = null;
            }
        }

        public f0(List list) {
            this.a = list;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            LmZbActivity.this.m().post(new a());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f1 implements Runnable {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements glide.a_.c_.s0 {
            public a() {
            }

            public void a(LSODataFormatType lSODataFormatType, byte[] bArr, int i, int i2, long j) {
                LmZbActivity lmZbActivity = LmZbActivity.this;
                lmZbActivity.shootVideoCamera.setOnPlayerDataOutListener(LSODataFormatType.RGBA, lmZbActivity.V0, null);
                byte[] bArr2 = new byte[i * i2 * 4];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr2));
                String str = glide.w_.a.m.e.p() + File.separator + System.currentTimeMillis() + ".jpg";
                glide.w_.a.m.c.M(createBitmap, str);
                LmZbActivity.this.H6(str);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements RecordScreenService.b {
            public b() {
            }

            @Override // com.luxin.yichuang.service.RecordScreenService.b
            public void a(String str) {
                LmZbActivity.this.H6(str);
            }
        }

        public f1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LmZbActivity.this.R.R0(807);
            if (LmZbActivity.this.U0) {
                LmZbActivity.this.o0.h(false, new b());
            } else {
                LmZbActivity lmZbActivity = LmZbActivity.this;
                lmZbActivity.shootVideoCamera.setOnPlayerDataOutListener(LSODataFormatType.RGBA, lmZbActivity.V0, new a());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f2 implements LocusAnimPop.g1 {
        public f2() {
        }

        @Override // com.luxin.yichuang.pop.LocusAnimPop.g1
        public String a() {
            return LmZbActivity.this.o1.q0(LmZbActivity.this.Y.getBgName());
        }

        @Override // com.luxin.yichuang.pop.LocusAnimPop.g1
        public boolean b(String str) {
            return LmZbActivity.this.o1.u0(str);
        }

        @Override // com.luxin.yichuang.pop.LocusAnimPop.g1
        public void c(List<BgBean.locusAnimBean> list, String str, boolean z) {
            LmZbActivity.this.o1.m0(list, str, z);
        }

        @Override // com.luxin.yichuang.pop.LocusAnimPop.g1
        public void d(LocusEntity locusEntity) {
            LmZbActivity.this.o1.n0(locusEntity);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f3 implements Runnable {
        public f3() {
        }

        /* JADX WARN: Type inference failed for: r0v11, types: [com.luxin.yichuang.ui.act.LmZbActivity, android.app.Activity] */
        /* JADX WARN: Type inference failed for: r2v3, types: [android.content.Context, com.luxin.yichuang.ui.act.LmZbActivity, com.six.common.base.BaseActivity] */
        @Override // java.lang.Runnable
        public void run() {
            String str = glide.w_.a.m.e.p() + File.separator + glide.w_.a.m.j.f(System.currentTimeMillis()) + "录屏.mp4";
            String f2 = LmZbActivity.this.o0.f();
            if (glide.w_.a.m.e.A(f2, str)) {
                var r2 = LmZbActivity.this;
                r2.l();
                glide.w_.a.m.e.B(r2, str);
                glide.w_.a.m.e.e(f2);
            }
            LmZbActivity.this.o();
            glide.w_.a.m.b.f("录屏结束，视频已保存到相册");
            if (Build.VERSION.SDK_INT <= 33 || LmZbActivity.this.m0 == null || LmZbActivity.this.o0 == null) {
                return;
            }
            var r0 = LmZbActivity.this;
            r0.unbindService(r0.m0);
            LmZbActivity.this.m0 = null;
            LmZbActivity.this.n0 = null;
            LmZbActivity.this.o0 = null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f4 implements ITXLivePushListener {
        public f4() {
        }

        public /* synthetic */ f4(LmZbActivity lmZbActivity, u0 u0Var) {
            this();
        }

        public void onNetStatus(Bundle bundle) {
            glide.w_.a.m.a.f("testhehe", "Current status, CPU:" + bundle.getString("CPU_USAGE") + ", RES:" + bundle.getInt("VIDEO_WIDTH") + "*" + bundle.getInt("VIDEO_HEIGHT") + ", SPD:" + bundle.getInt("NET_SPEED") + "Kbps, FPS:" + bundle.getInt("VIDEO_FPS") + ", ARA:" + bundle.getInt("AUDIO_BITRATE") + "Kbps, VRA:" + bundle.getInt("VIDEO_BITRATE") + "Kbps");
            if (LmZbActivity.this.W1 == 0 && LmZbActivity.this.V1 == 5) {
                LmZbActivity.this.x5(null, 0);
                return;
            }
            if (bundle.getInt("NET_SPEED") == 0) {
                LmZbActivity.S1(LmZbActivity.this);
            }
            LmZbActivity.P1(LmZbActivity.this);
        }

        public void onPushEvent(int i, Bundle bundle) {
            LmZbActivity.this.o();
            if (i == 1002) {
                LmZbActivity.this.V = true;
                LmZbActivity.this.f1.E1(true);
                LmZbActivity.this.k.D0(true);
            } else if (i == -1308) {
                LmZbActivity.this.x5(null, 1);
            } else if (i == -1307) {
                LmZbActivity.this.F6();
            } else if (i == 1101) {
                Toast.makeText((Context) LmZbActivity.this, (CharSequence) "当前网络不佳", 0).show();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LmZbActivity.this.shootVideoCameraTouchView.setShowFrame(false);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g0 implements MoveGroup.d {
        public g0() {
        }

        @Override // com.luxin.yichuang.view.MoveGroup.d
        public void a() {
            LmZbActivity.this.d6("前景");
        }

        @Override // com.luxin.yichuang.view.MoveGroup.d
        public void b(int i, int i2, int[] iArr, float f2, float f3) {
            LmZbActivity.this.G5(i, i2, f2, iArr, f3);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g1 implements PendantView.j {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<BgBean>> {
            public a(g1 g1Var) {
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public final /* synthetic */ int a;

            public b(int i) {
                this.a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                LmZbActivity.this.D0.n1(LmZbActivity.this.g, LmZbActivity.this.Y);
                if (this.a == 5) {
                    LmZbActivity.this.shootVideoCameraTouchView.v0(glide.r_.a.n.d.f375f);
                }
                if (LmZbActivity.this.M0 != null) {
                    int i = this.a;
                    if (i == 0) {
                        LmZbActivity.this.M0.A3(LmZbActivity.this.g, LmZbActivity.this.Y, LmZbActivity.this.h);
                    } else if (i != 1) {
                        LmZbActivity.this.M0.B3(LmZbActivity.this.g, LmZbActivity.this.Y, LmZbActivity.this.h);
                    }
                }
            }
        }

        public g1() {
        }

        @Override // com.luxin.yichuang.view.PendantView.j
        public void a(TemplateEntity templateEntity, int i) {
            LmZbActivity lmZbActivity = LmZbActivity.this;
            lmZbActivity.q0 = lmZbActivity.g.getFinalIsYanBo();
            LmZbActivity.this.g = templateEntity;
            LmZbActivity lmZbActivity2 = LmZbActivity.this;
            lmZbActivity2.F0 = lmZbActivity2.g;
            if (LmZbActivity.this.g == null) {
                return;
            }
            List list = (List) LmZbActivity.this.j.fromJson(LmZbActivity.this.g.getBgBeanJson(), new a(this).getType());
            LmZbActivity.this.i.clear();
            LmZbActivity.this.i.addAll(list);
            if (list.size() <= LmZbActivity.this.h) {
                return;
            }
            glide.w_.a.m.a.b("aatt", "refreshTemplate_refreshType:" + i);
            LmZbActivity lmZbActivity3 = LmZbActivity.this;
            lmZbActivity3.Y = (BgBean) list.get(lmZbActivity3.h);
            glide.w_.a.m.a.f("testaaa", "走的refreshTemplate中的setTierPendant");
            LmZbActivity.this.m().post(new b(i));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g2 implements LocusAnimPop.h1 {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public final /* synthetic */ String a;

            public a(String str) {
                this.a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!TextUtils.equals("P", this.a)) {
                    LmZbActivity.this.shootVideoCameraTouchView.v0(this.a);
                } else if (LmZbActivity.this.J) {
                    LmZbActivity.this.shootVideoCameraTouchView.v0(this.a);
                } else {
                    LmZbActivity.this.shootVideoCameraTouchView.X();
                }
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b extends BasePopupWindow.d {
            public b() {
            }

            public void onDismiss() {
                LmZbActivity.this.N0 = false;
                LmZbActivity.this.Q4(false);
                LmZbActivity.this.moveGroup.setShowFrame(false);
                if (LmZbActivity.this.E0) {
                    q.a.a.c.c().l(new glide.r_.a.d.o(1));
                    LmZbActivity.this.D0.s1();
                } else {
                    LmZbActivity.this.shootVideoCameraTouchView.setEditTier(false);
                }
                if (LmZbActivity.this.o1.r0()) {
                    LmZbActivity.this.o1.o0();
                }
            }
        }

        public g2() {
        }

        @Override // com.luxin.yichuang.pop.LocusAnimPop.h1
        public void a(String str) {
            LmZbActivity.this.shootVideoCameraTouchView.setEditTier(str);
            LmZbActivity.this.shootVideoCameraTouchView.setEditTier(true);
            if (!LmZbActivity.this.M0.m2()) {
                LmZbActivity.this.m().postDelayed(new a(str), 100L);
            }
            LmZbActivity.this.M0.S(new b());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g3 implements glide.w_.a.i.b.a {
        public g3() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            LmZbActivity.this.F6();
            glide.w_.a.m.b.f("已关闭推流直播");
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements x.i {
        public final /* synthetic */ glide.r_.a.d.w0 a;

        public h(glide.r_.a.d.w0 w0Var) {
            this.a = w0Var;
        }

        @Override // glide.r_.a.p.x.i
        public void a(TimerTask timerTask) {
            LmZbActivity.this.J0.remove(timerTask);
            LmZbActivity.this.O1 = false;
            LmZbActivity lmZbActivity = LmZbActivity.this;
            if (lmZbActivity.shootVideoCameraTouchView != null && lmZbActivity.E0) {
                LmZbActivity.this.shootVideoCameraTouchView.setShowFrame(true, this.a.e);
            }
            glide.w_.a.m.a.f("testccc", "event.isPre=" + this.a.h);
            boolean z = this.a.h;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h0 implements x.i {
        public h0() {
        }

        @Override // glide.r_.a.p.x.i
        public void a(TimerTask timerTask) {
            LmZbActivity.this.J0.remove(timerTask);
            if (LmZbActivity.this.E0 && !TextUtils.isEmpty(glide.r_.a.n.d.f375f) && glide.r_.a.n.d.f375f.equals("P")) {
                LmZbActivity.this.shootVideoCameraTouchView.setShowFrame(true);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h1 implements Runnable {
        public final /* synthetic */ String a;

        public h1(String str) {
            this.a = str;
        }

        /* JADX WARN: Type inference failed for: r0v29, types: [android.content.Context, com.luxin.yichuang.ui.act.LmZbActivity, com.six.common.base.BaseActivity] */
        @Override // java.lang.Runnable
        public void run() {
            if (LmZbActivity.this.tv_record_time == null) {
                return;
            }
            if (TextUtils.isEmpty(this.a)) {
                glide.w_.a.m.b.f("拍照失败");
            } else {
                var r0 = LmZbActivity.this;
                r0.l();
                RecordSavePhotoActivity.K(r0, this.a, true);
            }
            if (!(LmZbActivity.this.llToolbar.getVisibility() == 0 || LmZbActivity.this.llLeftTool.getVisibility() == 0)) {
                LmZbActivity.this.Q4(false);
            }
            LmZbActivity.this.rlBottomTool.setVisibility(0);
            LmZbActivity.this.tv_record_time.setText("00:00");
            LmZbActivity.this.tv_record_time.setVisibility(8);
            LmZbActivity.this.shootTabView.setVisibility(0);
            LmZbActivity.this.startShootView.setEnabled(true);
            LmZbActivity.this.R.R0(808);
            LmZbActivity.this.startShootView.setRecordNoTip(false);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h2 implements glide.a_.c_.e0 {
        public final /* synthetic */ TemplateEntity a;
        public final /* synthetic */ List b;
        public final /* synthetic */ Long c;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements d.h0 {
            public a() {
            }

            @Override // glide.r_.a.g.d.h0
            public void a() {
                if (LmZbActivity.this.n.getIsOpenGjYjz() == 1) {
                    LmZbActivity.this.R.H0(LmZbActivity.this.L4(), h2.this.b);
                }
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public final /* synthetic */ boolean a;

            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class a implements FenShenPop.q {
                public a() {
                }

                @Override // com.luxin.yichuang.pop.FenShenPop.q
                public void a() {
                    if (TextUtils.isEmpty(LmZbActivity.this.Y.getFenShenJson())) {
                        return;
                    }
                    b bVar = b.this;
                    if (bVar.a) {
                        LmZbActivity.this.Y.setShowRx(LmZbActivity.this.J);
                        LmZbActivity.this.c1.S0((FenShenEntity) glide.w_.a.m.f.c().fromJson(LmZbActivity.this.Y.getFenShenJson(), FenShenEntity.class), LmZbActivity.this.Y);
                    }
                }
            }

            /* renamed from: com.luxin.yichuang.ui.act.LmZbActivity$h2$b$b, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0042b extends TypeToken<List<BgBean>> {
                public C0042b(b bVar) {
                }
            }

            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class c implements ViewTreeObserver.OnGlobalLayoutListener {
                public c() {
                }

                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    if (LmZbActivity.this.Y.getProductBeanList().size() > 0) {
                        glide.w_.a.m.a.f("testsss", "走了onGlobalLayout() showForeGround");
                        LmZbActivity lmZbActivity = LmZbActivity.this;
                        lmZbActivity.i6(lmZbActivity.Y.getProductBeanList().get(0));
                    } else {
                        LmZbActivity.this.f5();
                    }
                    LmZbActivity.this.myImgVideoBannerView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
            }

            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class d implements Runnable {
                public final /* synthetic */ TemplateEntity a;
                public final /* synthetic */ List b;

                public d(TemplateEntity templateEntity, List list) {
                    this.a = templateEntity;
                    this.b = list;
                }

                @Override // java.lang.Runnable
                public void run() {
                    Iterator<TemplateEntity> it = glide.r_.a.n.g.s.i().x().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        TemplateEntity next = it.next();
                        if (next.getCreateTime() != this.a.getCreateTime()) {
                            next.setTemplateIsSel(false);
                            glide.r_.a.n.g.s.i().H(next);
                            glide.w_.a.m.a.b("aacc", "更新之前选中的场景组为不选中");
                        }
                    }
                    LmZbActivity.this.b1.p0(LmZbActivity.this.Y);
                    LmZbActivity.this.c1.K0(LmZbActivity.this.Y);
                    this.a.setRecentlyUsedTime(System.currentTimeMillis());
                    LmZbActivity.this.Y.setRecentlyUsedTime(System.currentTimeMillis());
                    this.a.setBgBeanJson(LmZbActivity.this.j.toJson(this.b));
                    this.a.setTemplateIsSel(true);
                    glide.r_.a.n.g.s.i().H(this.a);
                    glide.r_.a.d.i0 i0Var = new glide.r_.a.d.i0();
                    i0Var.i(this.a.getTemplateName());
                    q.a.a.c.c().l(i0Var);
                    PendantView pendantView = LmZbActivity.this.pendantView;
                    if (pendantView != null) {
                        pendantView.Q();
                    }
                    try {
                        LSOSegmentLiveTest lSOSegmentLiveTest = LmZbActivity.this.shootVideoCamera;
                        if (lSOSegmentLiveTest != null) {
                            MediaPlayer mediaPlayer = lSOSegmentLiveTest.getMediaPlayer();
                            if (mediaPlayer != null) {
                                mediaPlayer.setLooping(LmZbActivity.this.Y.getBgPlayEndEffect() == 0);
                            }
                            if (LmZbActivity.this.Y.getBgType() == 2 && mediaPlayer != null && mediaPlayer.isPlaying()) {
                                LmZbActivity.this.R.R0(310);
                            } else {
                                LmZbActivity.this.R.R0(311);
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    glide.r_.a.m.d e2 = glide.r_.a.m.d.e();
                    h2 h2Var = h2.this;
                    e2.j(h2Var.a, LmZbActivity.this.i, LmZbActivity.this.h, LmZbActivity.this.Y);
                    if (LmZbActivity.this.M0 != null) {
                        LmZbActivity.this.M0.p3();
                    }
                    LmZbActivity.this.R.R0(312);
                }
            }

            public b(boolean z) {
                this.a = z;
            }

            @Override // java.lang.Runnable
            public void run() {
                h2 h2Var = h2.this;
                LmZbActivity.this.theThemeSelectedView.setCurUse(h2Var.a.getTemplateName(), LmZbActivity.this.Y.getBgName());
                LmZbActivity.this.c1.D0(new a());
                LmZbActivity.this.b1.n0(null);
                if (!TextUtils.isEmpty(LmZbActivity.this.Y.getYunJinEntityJson()) && this.a) {
                    LmZbActivity.this.b1.n0((YunJinEntity) glide.w_.a.m.f.c().fromJson(LmZbActivity.this.Y.getYunJinEntityJson(), YunJinEntity.class));
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (LmZbActivity.this.n.isOpenKtGlCj()) {
                    glide.w_.a.m.a.b("aaae", "bgBean.getKtMode()：" + LmZbActivity.this.Y.getKtMode());
                    glide.w_.a.m.a.b("aaae", "zbSettingConfig.getZsZbType()：" + LmZbActivity.this.n.getZsZbType());
                    if (LmZbActivity.this.Y.getKtMode() != 0 && LmZbActivity.this.n.getZsZbType() != LmZbActivity.this.Y.getKtMode()) {
                        LmZbActivity.this.n.setZbType(LmZbActivity.this.Y.getKtMode());
                        LmZbActivity lmZbActivity = LmZbActivity.this;
                        lmZbActivity.o = glide.w_.a.m.f.a(lmZbActivity.n);
                        LmZbActivity.this.k.K0(LmZbActivity.this.n);
                        LmZbActivity.this.f6(false, true);
                    }
                    glide.w_.a.m.a.b("aaae", "lmZbManager.getZbSettingConfigKtType()：" + LmZbActivity.this.R.m0());
                    if (LmZbActivity.this.Y.getKtMode() == 0 && LmZbActivity.this.n.getZsZbType() != LmZbActivity.this.R.m0()) {
                        LmZbActivity.this.n.setZbType(LmZbActivity.this.R.m0());
                        LmZbActivity lmZbActivity2 = LmZbActivity.this;
                        lmZbActivity2.o = glide.w_.a.m.f.a(lmZbActivity2.n);
                        LmZbActivity.this.k.K0(LmZbActivity.this.n);
                        LmZbActivity.this.e6(false, true);
                    }
                }
                if (glide.w_.a.m.i.a("djw_is_gl_set")) {
                    if (LmZbActivity.this.u != null && LmZbActivity.this.u.o()) {
                        LmZbActivity.this.u.w0(LmZbActivity.this.Y);
                    }
                    if (LmZbActivity.this.M && LmZbActivity.this.x != null) {
                        LmZbActivity lmZbActivity3 = LmZbActivity.this;
                        lmZbActivity3.D4(lmZbActivity3.Y.getDjwShowOrHide());
                        if (LmZbActivity.this.Y.getDjwCut() == 2) {
                            Bitmap H4 = LmZbActivity.this.H4();
                            if (H4 != null) {
                                LmZbActivity.this.shootVideoCameraTouchView.setShowCut(true);
                                LmZbActivity.this.shootVideoCameraTouchView.setIsShowDjwFrame(false);
                                LmZbActivity.this.x.r0(H4, true);
                            } else {
                                LmZbActivity.this.x.t();
                                LmZbActivity.this.shootVideoCameraTouchView.setShowCut(false);
                                LmZbActivity lmZbActivity4 = LmZbActivity.this;
                                lmZbActivity4.shootVideoCameraTouchView.setIsShowDjwFrame(lmZbActivity4.m1);
                                LmZbActivity.this.shootVideoCameraTouchView.b0();
                            }
                        } else if (LmZbActivity.this.Y.getDjwCut() == 1) {
                            LmZbActivity.this.x.t();
                            LmZbActivity.this.shootVideoCameraTouchView.setShowCut(false);
                            LmZbActivity lmZbActivity5 = LmZbActivity.this;
                            lmZbActivity5.shootVideoCameraTouchView.setIsShowDjwFrame(lmZbActivity5.m1);
                            LmZbActivity.this.shootVideoCameraTouchView.b0();
                        }
                        LmZbActivity lmZbActivity6 = LmZbActivity.this;
                        lmZbActivity6.E = lmZbActivity6.Y.getDjwKtMode();
                        LmZbActivity.this.T5();
                        LmZbActivity.this.V5();
                    }
                }
                glide.w_.a.m.a.b("aaax", "shootVideoCameraTouchView.isShowDjwFrame():" + LmZbActivity.this.shootVideoCameraTouchView.g0());
                LmZbActivity.this.R.R0(LmZbActivity.this.shootVideoCameraTouchView.g0() ? 517 : 518);
                glide.r_.a.p.d0.a = LmZbActivity.this.Y.getTierRelation();
                if (glide.r_.a.n.d.g) {
                    glide.r_.a.p.d0.a = glide.r_.a.n.d.b;
                }
                LmZbActivity.this.lsoLayerProstectArea.setVisibility(8);
                LmZbActivity.this.n.setEditLSOProtectArea(false);
                LmZbActivity.this.pendantView.J();
                TemplateEntity B = glide.r_.a.n.g.s.i().B(h2.this.c);
                if (B == null) {
                    return;
                }
                List list = (List) LmZbActivity.this.j.fromJson(B.getBgBeanJson(), new C0042b(this).getType());
                if (LmZbActivity.this.h <= list.size() - 1) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((BgBean) it.next()).setSel(false);
                    }
                    if (list.size() > LmZbActivity.this.h) {
                        LmZbActivity lmZbActivity7 = LmZbActivity.this;
                        lmZbActivity7.Y = (BgBean) list.get(lmZbActivity7.h);
                        LmZbActivity.this.Y.setSel(true);
                    }
                }
                LmZbActivity lmZbActivity8 = LmZbActivity.this;
                lmZbActivity8.N5(lmZbActivity8.Y);
                LmZbActivity.this.k.y0(LmZbActivity.this.Y);
                if (LmZbActivity.this.n.isOpenProduct()) {
                    glide.r_.a.d.f0 f0Var = new glide.r_.a.d.f0();
                    f0Var.h(0);
                    LmZbActivity.this.U1 = false;
                    f0Var.g(false);
                    f0Var.e(LmZbActivity.this.n);
                    q.a.a.c.c().l(f0Var);
                }
                LmZbActivity.this.s0.clear();
                if (LmZbActivity.this.Y.getProductBeanList().size() > 0) {
                    for (BgBean.ProductBean productBean : LmZbActivity.this.Y.getProductBeanList()) {
                        String productPath = productBean.getProductPath();
                        if (!TextUtils.isEmpty(productPath)) {
                            if (new File(productPath).exists()) {
                                LmZbActivity.this.s0.add(new glide.r_.a.q.u.a(productBean.getProductPath(), productBean.getName(), productBean.getProductType(), 3000L, productBean.getCreteTime(), productBean.getThemeId()));
                            } else if (productPath.contains("htt")) {
                                LmZbActivity.this.s0.add(new glide.r_.a.q.u.a(productBean.getProductPath(), productBean.getName(), productBean.getProductType(), 3000L, productBean.getCreteTime(), productBean.getThemeId()));
                            }
                        }
                        productBean.setSel(false);
                    }
                }
                if (LmZbActivity.this.Y.getProductBeanList().size() != 0 && LmZbActivity.this.s0.size() != 0) {
                    ((glide.r_.a.q.u.a) LmZbActivity.this.s0.get(0)).g(true);
                    LmZbActivity.this.Y.getProductBeanList().get(0).setSel(true);
                    LmZbActivity.this.Y.getProductBeanList().get(0).setRecentlyUsedTime(System.currentTimeMillis());
                }
                LmZbActivity lmZbActivity9 = LmZbActivity.this;
                lmZbActivity9.myImgVideoBannerView.setZbSettingConfig(lmZbActivity9.n);
                LmZbActivity lmZbActivity10 = LmZbActivity.this;
                lmZbActivity10.myImgVideoBannerView.setData(lmZbActivity10.s0);
                if (LmZbActivity.this.s0.size() > 0) {
                    LmZbActivity.this.moveGroup.setTouchEnable(true);
                    LmZbActivity.this.myImgVideoBannerView.getViewTreeObserver().addOnGlobalLayoutListener(new c());
                } else {
                    LmZbActivity.this.moveGroup.setTouchEnable(false);
                    LmZbActivity.this.moveGroup.setShowFrame(false);
                }
                LmZbActivity.Z1 = false;
                LmZbActivity.this.Y.setCurrentForeground(LmZbActivity.this.myImgVideoBannerView.getCurrentItem());
                if (LmZbActivity.this.D0 != null) {
                    LmZbActivity.this.D0.S0();
                    TierSelPop tierSelPop = LmZbActivity.this.D0;
                    h2 h2Var2 = h2.this;
                    tierSelPop.l1(h2Var2.a, LmZbActivity.this.h, LmZbActivity.this.n.isOpenProduct(), LmZbActivity.this.myImgVideoBannerView.getCurrentItem());
                }
                glide.w_.a.m.a.b("aaac", "耗时：" + (System.currentTimeMillis() - currentTimeMillis));
                LmZbActivity.this.J6();
                glide.w_.a.m.d.a(new d(B, list));
            }
        }

        public h2(TemplateEntity templateEntity, List list, Long l) {
            this.a = templateEntity;
            this.b = list;
            this.c = l;
        }

        /* JADX WARN: Code restructure failed: missing block: B:43:0x01e2, code lost:
        
            if (r10.d.n.getSelPortraitTransitions().equals("move_and_scale") != false) goto L47;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void a(glide.a_.c_.o r11) {
            /*
                Method dump skipped, instructions count: 728
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.act.LmZbActivity.h2.a(glide.a_.c_.o):void");
        }

        public void onError(String str) {
            LmZbActivity.this.R.Z0(false);
            glide.w_.a.m.a.b("aaat", "设置背景失败：" + str);
            LmZbActivity.this.J6();
            LmZbActivity.this.R.n0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h3 implements OpenZbPop.t {
        public h3() {
        }

        @Override // com.luxin.yichuang.pop.OpenZbPop.t
        public void a(PushConfigBean2 pushConfigBean2) {
            LmZbActivity.this.C("正在开启推流，请稍后");
            LmZbActivity.this.x6(pushConfigBean2);
        }

        @Override // com.luxin.yichuang.pop.OpenZbPop.t
        public void b() {
            LmZbActivity.this.F6();
            glide.w_.a.m.b.f("已关闭推流直播");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LmZbActivity.this.shootVideoCameraTouchView.setShowFrame(false);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i0 implements x.i {
        public i0() {
        }

        @Override // glide.r_.a.p.x.i
        public void a(TimerTask timerTask) {
            LmZbActivity.this.J0.remove(timerTask);
            if (LmZbActivity.this.E0 && !TextUtils.isEmpty(glide.r_.a.n.d.f375f) && glide.r_.a.n.d.f375f.equals("P")) {
                LmZbActivity.this.shootVideoCameraTouchView.setShowFrame(true);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i1 implements Runnable {
        public i1() {
        }

        /* JADX WARN: Type inference failed for: r0v6, types: [com.luxin.yichuang.ui.act.LmZbActivity, com.six.common.base.BaseActivity, android.app.Activity] */
        @Override // java.lang.Runnable
        public void run() {
            LmZbActivity.this.o();
            File file = new File(LmZbActivity.this.T0.a());
            if (!file.exists() || file.length() <= 0) {
                LmZbActivity.this.o();
                glide.w_.a.m.b.f("拍摄失败");
                return;
            }
            LmZbActivity.this.v4();
            MediaPlayer mediaPlayer = new MediaPlayer();
            try {
                mediaPlayer.setDataSource(LmZbActivity.this.T0.a());
                mediaPlayer.prepare();
            } catch (IOException e) {
                e.printStackTrace();
            }
            long duration = mediaPlayer.getDuration();
            glide.w_.a.m.a.b("aaae", "拍摄时长time：" + duration);
            mediaPlayer.release();
            if (!file.exists() || file.length() <= 0 || duration <= 0) {
                return;
            }
            var r0 = LmZbActivity.this;
            r0.l();
            RecordSaveVideoActivity.g0(r0, LmZbActivity.this.T0.a(), true);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i2 implements Runnable {
        public i2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LmZbActivity.this.M5();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i3 implements Runnable {
        public i3() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RelativeLayout relativeLayout = LmZbActivity.this.rlFrame;
            if (relativeLayout == null) {
                return;
            }
            relativeLayout.getLayoutParams().height = glide.r_.a.g.a.b;
            LmZbActivity.this.rlFrame.requestLayout();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j implements x.i {
        public j() {
        }

        @Override // glide.r_.a.p.x.i
        public void a(TimerTask timerTask) {
            LmZbActivity.this.J0.remove(timerTask);
            LmZbActivity lmZbActivity = LmZbActivity.this;
            if (lmZbActivity.shootVideoCameraTouchView != null) {
                if (lmZbActivity.E0 || glide.r_.a.n.d.e) {
                    String str = glide.r_.a.n.d.f375f;
                    if (LmZbActivity.this.N0) {
                        str = LmZbActivity.this.M0.b2();
                    }
                    if (glide.r_.a.n.d.e) {
                        str = "T1";
                    }
                    LmZbActivity.this.shootVideoCameraTouchView.setShowFrame(true, str);
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j0 implements x.i {
        public j0() {
        }

        @Override // glide.r_.a.p.x.i
        public void a(TimerTask timerTask) {
            LmZbActivity.this.J0.remove(timerTask);
            if (LmZbActivity.this.E0 && !TextUtils.isEmpty(glide.r_.a.n.d.f375f) && glide.r_.a.n.d.f375f.equals("P")) {
                LmZbActivity.this.shootVideoCameraTouchView.setShowFrame(true);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j1 implements Runnable {
        public j1() {
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [com.luxin.yichuang.ui.act.LmZbActivity, com.six.common.base.BaseActivity, android.app.Activity] */
        /* JADX WARN: Type inference failed for: r0v7, types: [com.luxin.yichuang.ui.act.LmZbActivity, android.app.Activity] */
        @Override // java.lang.Runnable
        public void run() {
            LmZbActivity.this.o();
            var r0 = LmZbActivity.this;
            r0.l();
            RecordSaveVideoActivity.g0(r0, LmZbActivity.this.o0.f(), true);
            if (Build.VERSION.SDK_INT <= 33 || LmZbActivity.this.m0 == null || LmZbActivity.this.o0 == null) {
                return;
            }
            var r02 = LmZbActivity.this;
            r02.unbindService(r02.m0);
            LmZbActivity.this.m0 = null;
            LmZbActivity.this.n0 = null;
            LmZbActivity.this.o0 = null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j2 implements x.i {
        public j2() {
        }

        @Override // glide.r_.a.p.x.i
        public void a(TimerTask timerTask) {
            LmZbActivity.this.J0.remove(timerTask);
            if (LmZbActivity.this.E0 && LmZbActivity.this.J && TextUtils.equals("P", glide.r_.a.n.d.f375f)) {
                LmZbActivity.this.shootVideoCameraTouchView.setShowFrame(true);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j3 implements MyImgVideoBannerView2.f {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public final /* synthetic */ ControllerService a;

            public a(ControllerService controllerService) {
                this.a = controllerService;
            }

            @Override // java.lang.Runnable
            public void run() {
                glide.r_.a.n.g.s.i().F(LmZbActivity.this.Y);
                ControllerService controllerService = this.a;
                if (controllerService != null && controllerService.v() == 1 && this.a.x() == 3) {
                    String json = LmZbActivity.this.j.toJson(glide.r_.a.n.g.s.i().m());
                    LmZbActivity.this.R.S0('c' + json);
                    String json2 = LmZbActivity.this.j.toJson(glide.r_.a.n.g.s.i().u());
                    LmZbActivity.this.R.S0('n' + json2);
                }
            }
        }

        public j3() {
        }

        @Override // com.luxin.yichuang.view.imgvideobanner.MyImgVideoBannerView2.f
        public void a(int i, boolean z) {
            boolean z2 = false;
            LmZbActivity.Z1 = false;
            LmZbActivity.this.U1 = true;
            ControllerService s = MyApp.q().s();
            if (s != null && s.v() == 1 && s.x() == 3) {
                if (LmZbActivity.this.U1) {
                    LmZbActivity.this.R.R0(326);
                } else {
                    LmZbActivity.this.R.R0(327);
                }
                if (LmZbActivity.this.n.isOpenProductVolume()) {
                    LmZbActivity.this.R.R0(323);
                } else {
                    LmZbActivity.this.R.R0(324);
                }
            }
            glide.r_.a.q.u.a aVar = (glide.r_.a.q.u.a) LmZbActivity.this.s0.get(i);
            String str = aVar.b;
            long j = aVar.d;
            if (LmZbActivity.this.Y != null) {
                List<BgBean.ProductBean> productBeanList = LmZbActivity.this.Y.getProductBeanList();
                for (int i2 = 0; i2 < productBeanList.size(); i2++) {
                    if (aVar.b.equals(productBeanList.get(i2).getProductPath()) && aVar.d == productBeanList.get(i2).getCreteTime()) {
                        productBeanList.get(i2).setSel(true);
                        productBeanList.get(i2).setRecentlyUsedTime(System.currentTimeMillis());
                        LmZbActivity.this.i6(productBeanList.get(i2));
                    } else {
                        productBeanList.get(i2).setSel(false);
                    }
                }
                glide.w_.a.m.d.a(new a(s));
            }
            if (z) {
                return;
            }
            for (int size = LmZbActivity.this.s0.size() - 1; size >= 0; size--) {
                if (((glide.r_.a.q.u.a) LmZbActivity.this.s0.get(size)).e()) {
                    LmZbActivity.this.s0.remove(size);
                    z2 = true;
                }
            }
            if (i >= LmZbActivity.this.s0.size()) {
                i = LmZbActivity.this.s0.size() - 1;
            }
            if (z2) {
                LmZbActivity lmZbActivity = LmZbActivity.this;
                lmZbActivity.myImgVideoBannerView.setData(lmZbActivity.s0, i);
                LmZbActivity.this.f5();
            }
            LmZbActivity.this.D0.g1(LmZbActivity.this.Y.getProductBeanList(), LmZbActivity.this.myImgVideoBannerView.getCurrentItem(), LmZbActivity.this.n.isOpenProduct());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements Runnable {
        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LmZbActivity.this.shootVideoCameraTouchView.setShowFrame(false);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k0 implements x.i {
        public final /* synthetic */ String a;

        public k0(String str) {
            this.a = str;
        }

        @Override // glide.r_.a.p.x.i
        public void a(TimerTask timerTask) {
            LmZbActivity.this.J0.remove(timerTask);
            if (LmZbActivity.this.E0 && !TextUtils.isEmpty(glide.r_.a.n.d.f375f) && glide.r_.a.n.d.f375f.equals(this.a)) {
                LmZbActivity.this.shootVideoCameraTouchView.setShowFrame(true, this.a);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k1 extends BaseObserver<BaseObjectResponse<LiveUseVipBean>> {
        public k1() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<LiveUseVipBean> baseObjectResponse) {
            if (baseObjectResponse.getData() == null) {
                return;
            }
            boolean z = baseObjectResponse.getData().getVip() == 1;
            boolean z2 = baseObjectResponse.getData().getVipType2() == 1;
            boolean z3 = baseObjectResponse.getData().getVipType2() == 3;
            boolean z4 = baseObjectResponse.getData().getVipType2() == 5;
            boolean z5 = baseObjectResponse.getData().getVipType2() == 6;
            boolean z6 = baseObjectResponse.getData().getIsTimeOut() == 0;
            boolean z7 = baseObjectResponse.getData().getTiYanOut() == 0;
            glide.w_.a.b.b.a = z;
            glide.w_.a.b.b.b = z2;
            glide.w_.a.b.b.c = z4;
            glide.w_.a.b.b.d = z5;
            glide.w_.a.b.b.e = z3;
            glide.w_.a.b.b.f416f = z6;
            glide.w_.a.b.b.g = z7;
            glide.w_.a.b.b.h = baseObjectResponse.getData().getDaoruTimeOutTy();
            glide.w_.a.b.b.i = baseObjectResponse.getData().getDaoruTimeOutPt();
            if (LmZbActivity.this.m != null) {
                LmZbActivity.this.m.m0();
            }
            glide.w_.a.m.a.b("aaat", "直播端请求，是否超级会员：" + z + "，是否特供会员：" + z4 + "，是否特惠会员：" + z2 + "，是否特邀会员：" + z3 + "，是否在体验期：" + z6);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k2 implements x.i {
        public k2() {
        }

        @Override // glide.r_.a.p.x.i
        public void a(TimerTask timerTask) {
            LmZbActivity.this.J0.remove(timerTask);
            if (LmZbActivity.this.E0 && LmZbActivity.this.J && TextUtils.equals("P", glide.r_.a.n.d.f375f)) {
                LmZbActivity.this.shootVideoCameraTouchView.setShowFrame(true);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k3 implements PromptDialog.e {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<BgBean>> {
            public a(k3 k3Var) {
            }
        }

        public k3() {
        }

        @Override // com.luxin.yichuang.pop.PromptDialog.e
        public void a(TemplateEntity templateEntity) {
            LmZbActivity.this.g = templateEntity;
            List list = (List) LmZbActivity.this.j.fromJson(LmZbActivity.this.g.getBgBeanJson(), new a(this).getType());
            if (list.size() > LmZbActivity.this.h) {
                LmZbActivity lmZbActivity = LmZbActivity.this;
                lmZbActivity.Y = (BgBean) list.get(lmZbActivity.h);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l implements x.i {
        public l() {
        }

        @Override // glide.r_.a.p.x.i
        public void a(TimerTask timerTask) {
            LmZbActivity.this.J0.remove(timerTask);
            LmZbActivity lmZbActivity = LmZbActivity.this;
            if (lmZbActivity.shootVideoCameraTouchView == null || !lmZbActivity.E0) {
                return;
            }
            String str = glide.r_.a.n.d.f375f;
            if (LmZbActivity.this.N0) {
                str = LmZbActivity.this.M0.b2();
            }
            LmZbActivity.this.shootVideoCameraTouchView.setShowFrame(true, str);
            glide.w_.a.m.a.f("testnnn", "显示动画框");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l0 extends TypeToken<List<BgBean>> {
        public l0(LmZbActivity lmZbActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l1 implements SoundEffectPlayPop.j {
        public l1() {
        }

        @Override // com.luxin.yichuang.pop.SoundEffectPlayPop.j
        public void a() {
            LmZbActivity.this.G4();
        }

        @Override // com.luxin.yichuang.pop.SoundEffectPlayPop.j
        public void b() {
            if (LmZbActivity.this.c0 != null) {
                LmZbActivity.this.c0.setLooping(glide.r_.a.n.e.c == 2);
            }
        }

        @Override // com.luxin.yichuang.pop.SoundEffectPlayPop.j
        public void c(int i) {
            LmZbActivity.this.n.setSoundEffectVolume(i);
            LmZbActivity lmZbActivity = LmZbActivity.this;
            lmZbActivity.o = glide.w_.a.m.f.a(lmZbActivity.n);
            LmZbActivity.this.k.K0(LmZbActivity.this.n);
            if (LmZbActivity.this.c0 != null) {
                float soundEffectVolume = LmZbActivity.this.n.getSoundEffectVolume() / 100.0f;
                if (glide.w_.a.m.i.a("is_close_voice")) {
                    soundEffectVolume = 0.0f;
                }
                LmZbActivity.this.c0.setVolume(soundEffectVolume, soundEffectVolume);
            }
            LmZbActivity.this.R.S0("H1_" + LmZbActivity.this.n.getSoundEffectVolume());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l2 implements x.i {
        public l2() {
        }

        @Override // glide.r_.a.p.x.i
        public void a(TimerTask timerTask) {
            LmZbActivity.this.J0.remove(timerTask);
            if (LmZbActivity.this.E0 && LmZbActivity.this.J && TextUtils.equals("P", glide.r_.a.n.d.f375f)) {
                LmZbActivity.this.shootVideoCameraTouchView.setShowFrame(true);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l3 implements glide.w_.a.i.b.a {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements f0.d {
            public a(l3 l3Var) {
            }

            @Override // glide.r_.a.p.f0.d
            public void a() {
                glide.r_.a.p.o.s().I();
            }
        }

        public l3() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [android.content.Context, com.luxin.yichuang.ui.act.LmZbActivity, com.six.common.base.BaseActivity] */
        @Override // glide.w_.a.i.b.a
        public void cancel() {
            if (glide.r_.a.p.o.s().x()) {
                return;
            }
            glide.r_.a.p.f0 c = glide.r_.a.p.f0.c();
            c.e(new a(this));
            var r1 = LmZbActivity.this;
            r1.l();
            c.h(r1);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m implements x.i {
        public m() {
        }

        @Override // glide.r_.a.p.x.i
        public void a(TimerTask timerTask) {
            LmZbActivity.this.J0.remove(timerTask);
            if (LmZbActivity.this.E0 && LmZbActivity.this.J && TextUtils.equals("P", glide.r_.a.n.d.f375f)) {
                LmZbActivity.this.shootVideoCameraTouchView.setShowFrame(true);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m0 extends TypeToken<List<BgBean>> {
        public m0(LmZbActivity lmZbActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m1 extends BasePopupWindow.d {
        public m1() {
        }

        public void onDismiss() {
            LmZbActivity.this.shootVideoCameraTouchView.W();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m2 implements TheThemeSelectedView.f {
        public m2() {
        }

        @Override // com.luxin.yichuang.view.TheThemeSelectedView.f
        public void a() {
            if (LmZbActivity.this.e0) {
                LmZbActivity lmZbActivity = LmZbActivity.this;
                lmZbActivity.shootTabView.c(lmZbActivity.startShootView.getIndex());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m3 implements RecordCountDownPop.b {
        public m3() {
        }

        @Override // com.luxin.yichuang.pop.RecordCountDownPop.b
        public void a(String str) {
            str.hashCode();
            char c = 65535;
            switch (str.hashCode()) {
                case 32767:
                    if (str.equals("3秒")) {
                        c = 0;
                        break;
                    }
                    break;
                case 32829:
                    if (str.equals("5秒")) {
                        c = 1;
                        break;
                    }
                    break;
                case 79763:
                    if (str.equals("10秒")) {
                        c = 2;
                        break;
                    }
                    break;
                case 684762:
                    if (str.equals("关闭")) {
                        c = 3;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    LmZbActivity.this.h0 = 3;
                    return;
                case 1:
                    LmZbActivity.this.h0 = 5;
                    return;
                case 2:
                    LmZbActivity.this.h0 = 10;
                    return;
                case 3:
                    LmZbActivity.this.h0 = 0;
                    return;
                default:
                    return;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n implements x.i {
        public n() {
        }

        @Override // glide.r_.a.p.x.i
        public void a(TimerTask timerTask) {
            LmZbActivity.this.J0.remove(timerTask);
            if (LmZbActivity.this.E0 && LmZbActivity.this.J && TextUtils.equals("P", glide.r_.a.n.d.f375f)) {
                LmZbActivity.this.shootVideoCameraTouchView.setShowFrame(true);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n0 implements MyScrollView.a {
        public n0() {
        }

        @Override // com.six.common.view.MyScrollView.a
        public void a(int i, int i2, boolean z) {
            if (LmZbActivity.this.s1 == 0) {
                LmZbActivity lmZbActivity = LmZbActivity.this;
                lmZbActivity.s1 = lmZbActivity.sToolbar.getChildAt(0).getMeasuredHeight();
            }
            if (LmZbActivity.this.t1 == 0) {
                LmZbActivity lmZbActivity2 = LmZbActivity.this;
                lmZbActivity2.t1 = lmZbActivity2.sToolbar.getMeasuredHeight();
            }
            if (i + LmZbActivity.this.t1 >= LmZbActivity.this.s1) {
                LmZbActivity.this.u1 = true;
                LmZbActivity.this.ivShMore.setVisibility(8);
            } else {
                LmZbActivity.this.u1 = false;
                LmZbActivity.this.ivShMore.setVisibility(0);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n1 implements ClockPop.b {
        public n1() {
        }

        @Override // com.luxin.yichuang.pop.ClockPop.b
        public void a(ClockEntity clockEntity) {
            if (clockEntity == null) {
                LmZbActivity.this.flClockView.setVisibility(8);
                LmZbActivity.this.clockView.setVisibility(8);
                return;
            }
            int i = glide.w_.a.m.c.i(clockEntity.getProtoWidth());
            int i2 = glide.w_.a.m.c.i(clockEntity.getProtoHeight());
            LmZbActivity.this.clockView.getLayoutParams().width = i;
            LmZbActivity.this.clockView.getLayoutParams().height = i2;
            LmZbActivity.this.clockView.setClockBean(clockEntity);
            int y = (glide.w_.a.m.c.y() - i) / 2;
            int i3 = (glide.r_.a.g.a.b / 2) - (i2 / 2);
            LmZbActivity.this.clockView.setVisibility(4);
            LmZbActivity.this.clockViewTouch.q();
            LmZbActivity lmZbActivity = LmZbActivity.this;
            lmZbActivity.clockViewTouch.setInit(i, i2, lmZbActivity.clockView, 0.0f, new int[]{y, i3, y + i, i3 + i2});
            LmZbActivity.this.clockViewTouch.setTouchEnable(true);
            LmZbActivity.this.clockViewTouch.setClockBean(clockEntity);
            if (LmZbActivity.this.flClockView.getVisibility() == 8) {
                LmZbActivity.this.flClockView.setVisibility(0);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n2 implements x.i {
        public n2() {
        }

        @Override // glide.r_.a.p.x.i
        public void a(TimerTask timerTask) {
            LmZbActivity.this.J0.remove(timerTask);
            if (LmZbActivity.this.E0 && LmZbActivity.this.J && TextUtils.equals("P", glide.r_.a.n.d.f375f)) {
                LmZbActivity.this.shootVideoCameraTouchView.setShowFrame(true);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n3 implements k.g {
        public final /* synthetic */ boolean a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements glide.w_.a.i.b.a {
            public a() {
            }

            @Override // glide.w_.a.i.b.a
            public void affirm() {
                MainActivity mainActivity = (MainActivity) glide.w_.a.b.c.i().h(MainActivity.class);
                if (mainActivity != null) {
                    mainActivity.z1();
                    glide.w_.a.b.c.i().f(MainActivity.class);
                }
            }

            @Override // glide.w_.a.i.b.a
            public void cancel() {
                n3 n3Var = n3.this;
                if (n3Var.a) {
                    LmZbActivity.this.X4();
                } else {
                    LmZbActivity.this.S4();
                    LmZbActivity.this.h6();
                }
            }
        }

        public n3(boolean z) {
            this.a = z;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.luxin.yichuang.ui.act.LmZbActivity, com.six.common.base.BaseActivity] */
        @Override // glide.w_.a.m.k.g
        public void a(VersionBean versionBean) {
            if (versionBean == null) {
                if (this.a) {
                    LmZbActivity.this.X4();
                    return;
                } else {
                    LmZbActivity.this.S4();
                    LmZbActivity.this.h6();
                    return;
                }
            }
            var r0 = LmZbActivity.this;
            r0.l();
            TipPop tipPop = new TipPop(r0);
            tipPop.l0("检测到有新版本，为了确保软件稳定性，建议您升级到最新版本再使用哦。");
            tipPop.j0("暂不升级");
            tipPop.i0("马上升级");
            tipPop.p0(new a());
            tipPop.a0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o implements x.i {
        public final /* synthetic */ int[] a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                o oVar = o.this;
                int[] iArr = oVar.a;
                iArr[0] = iArr[0] - 1;
                LmZbActivity.this.w5(iArr);
                glide.w_.a.m.a.f("testu", "走了onAnimFinish挂件:剩余" + o.this.a[0]);
            }
        }

        public o(int[] iArr) {
            this.a = iArr;
        }

        @Override // glide.r_.a.p.x.i
        public void a(TimerTask timerTask) {
            LmZbActivity.this.J0.remove(timerTask);
            LmZbActivity.this.runOnUiThread(new a());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o0 extends glide.g_.a.n.h.h<Bitmap> {
        public final /* synthetic */ BgBean.ProductBean d;

        public o0(BgBean.ProductBean productBean) {
            this.d = productBean;
        }

        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void b(@NonNull Bitmap bitmap, @Nullable glide.g_.a.n.i.b<? super Bitmap> bVar) {
            bitmap.getWidth();
            bitmap.getHeight();
            Bitmap f2 = glide.r_.a.p.z.f(bitmap, glide.w_.a.m.c.y(), glide.w_.a.m.c.x());
            int width = f2.getWidth();
            int height = f2.getHeight();
            this.d.setWidth(width);
            this.d.setHeight(height);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) LmZbActivity.this.myImgVideoBannerView.getLayoutParams();
            layoutParams.width = width;
            layoutParams.height = height;
            int y = (glide.w_.a.m.c.y() - width) / 2;
            int x = glide.w_.a.m.c.x() - height;
            int i = width + y;
            int i2 = height + x;
            layoutParams.setMargins(y, x, glide.w_.a.m.c.y() - i, glide.w_.a.m.c.x() - i2);
            this.d.setLayoutPoint(new int[]{y, x, i, i2});
            LmZbActivity.this.myImgVideoBannerView.requestLayout();
            LmZbActivity.this.myImgVideoBannerView.setRotation(0.0f);
            LmZbActivity.this.y5(this.d);
            LmZbActivity.this.v1 = false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o1 implements GameSelPop.c {
        public o1() {
        }

        @Override // com.luxin.yichuang.pop.GameSelPop.c
        public void a() {
            LmZbActivity.this.gameAncientPtView.e();
            LmZbActivity.this.gameAncientWhView.e();
            LmZbActivity.this.gameChildHeightView.e();
            LmZbActivity.this.gamePhoneView.e();
            LmZbActivity.this.gameOneGoldView.g();
            LmZbActivity.this.gameDelayRetireView.g();
            glide.w_.a.m.b.f("玩法位置复位成功~");
        }

        @Override // com.luxin.yichuang.pop.GameSelPop.c
        public void b(int i) {
            LmZbActivity.this.H5(i, "");
            LmZbActivity.this.R.S0('W' + String.valueOf(i));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o2 implements Runnable {
        public final /* synthetic */ long a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends glide.r_.a.p.i {
            public a(long j, long j2) {
                super(j, j2);
            }

            @Override // glide.r_.a.p.i
            public void g() {
                glide.w_.a.m.a.f("test888", "onFinish倒计时结束");
                glide.w_.a.m.a.c("倒计时结束");
                if (LmZbActivity.this.E0 || LmZbActivity.this.N0) {
                    return;
                }
                if (LmZbActivity.this.M0 == null || !LmZbActivity.this.M0.c2()) {
                    glide.w_.a.m.a.c("下一个场景");
                    LmZbActivity.this.p5(false, true);
                }
            }

            @Override // glide.r_.a.p.i
            public void h(long j) {
                StringBuilder sb = new StringBuilder();
                sb.append("倒计时 ");
                long j2 = j / 1000;
                sb.append(j2);
                sb.append("s");
                glide.w_.a.m.a.c(sb.toString());
                glide.w_.a.m.a.f("test888", "onTick轮播倒计时 " + j2 + "s");
            }
        }

        public o2(long j) {
            this.a = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            LmZbActivity.this.a0 = new a(this.a, 1000L);
            LmZbActivity.this.a0.j();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o3 implements DjwPop.k {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<BgBean>> {
            public a(o3 o3Var) {
            }
        }

        public o3() {
        }

        @Override // com.luxin.yichuang.pop.DjwPop.k
        public void a(int i) {
            if (LmZbActivity.this.E == 0) {
                if (i != LmZbActivity.this.n.getDjwKtStrength()) {
                    LmZbActivity.this.n.setDjwKtStrength(i);
                    if (LmZbActivity.this.x != null) {
                        LmZbActivity.this.x.n0(LmZbActivity.this.n.getDjwKtStrength());
                    }
                    LmZbActivity lmZbActivity = LmZbActivity.this;
                    lmZbActivity.n5("513", String.valueOf(lmZbActivity.n.getDjwKtStrength()));
                    return;
                }
                return;
            }
            if (LmZbActivity.this.E == 1) {
                if (i != LmZbActivity.this.n.getDjwLanMuKtStrength()) {
                    LmZbActivity.this.n.setDjwLanMuKtStrength(i);
                    if (LmZbActivity.this.x != null) {
                        LmZbActivity.this.x.n0(LmZbActivity.this.n.getDjwLanMuKtStrength());
                    }
                    LmZbActivity lmZbActivity2 = LmZbActivity.this;
                    lmZbActivity2.n5("517", String.valueOf(lmZbActivity2.n.getDjwLanMuKtStrength()));
                    return;
                }
                return;
            }
            if (LmZbActivity.this.E != 2 || i == LmZbActivity.this.n.getDjwHmStrength()) {
                return;
            }
            LmZbActivity.this.n.setDjwHmStrength(i);
            if (LmZbActivity.this.x != null) {
                LmZbActivity.this.x.n0(LmZbActivity.this.n.getDjwHmStrength());
            }
            LmZbActivity lmZbActivity3 = LmZbActivity.this;
            lmZbActivity3.n5("519", String.valueOf(lmZbActivity3.n.getDjwHmStrength()));
        }

        @Override // com.luxin.yichuang.pop.DjwPop.k
        public void b(int i) {
            if (LmZbActivity.this.E == 0) {
                if (i != LmZbActivity.this.n.getDjwLmLatitude()) {
                    LmZbActivity.this.n.setDjwLmLatitude(i);
                    if (LmZbActivity.this.x != null) {
                        LmZbActivity.this.x.u0(glide.r_.a.p.g0.e(0, LmZbActivity.this.n.getDjwLmLatitude()));
                    }
                    LmZbActivity lmZbActivity = LmZbActivity.this;
                    lmZbActivity.n5("514", String.valueOf(lmZbActivity.n.getDjwLmLatitude()));
                    return;
                }
                return;
            }
            if (LmZbActivity.this.E == 1) {
                if (i != LmZbActivity.this.n.getDjwLanMuLatitude()) {
                    LmZbActivity.this.n.setDjwLanMuLatitude(i);
                    if (LmZbActivity.this.x != null && LmZbActivity.this.E == 1) {
                        LmZbActivity.this.x.s0(glide.r_.a.p.g0.e(1, LmZbActivity.this.n.getDjwLanMuLatitude()));
                    }
                    LmZbActivity lmZbActivity2 = LmZbActivity.this;
                    lmZbActivity2.n5("518", String.valueOf(lmZbActivity2.n.getDjwLanMuLatitude()));
                    return;
                }
                return;
            }
            if (LmZbActivity.this.E != 2 || i == LmZbActivity.this.n.getDjwHmLatitude()) {
                return;
            }
            LmZbActivity.this.n.setDjwHmLatitude(i);
            if (LmZbActivity.this.x != null) {
                LmZbActivity.this.x.v0(glide.r_.a.p.g0.e(2, LmZbActivity.this.n.getDjwHmLatitude()));
            }
            LmZbActivity lmZbActivity3 = LmZbActivity.this;
            lmZbActivity3.n5("520", String.valueOf(lmZbActivity3.n.getDjwHmLatitude()));
        }

        /* JADX WARN: Type inference failed for: r0v19, types: [com.luxin.yichuang.ui.act.LmZbActivity, com.six.common.base.BaseActivity, android.app.Activity] */
        @Override // com.luxin.yichuang.pop.DjwPop.k
        public void c() {
            glide.r_.a.n.d.c = "";
            TemplateEntity A = glide.r_.a.n.g.s.i().A(LmZbActivity.this.g.getId().longValue());
            LmZbActivity.this.g = A;
            List list = (List) LmZbActivity.this.j.fromJson(LmZbActivity.this.g.getBgBeanJson(), new a(this).getType());
            LmZbActivity.this.i.clear();
            LmZbActivity.this.i.addAll(list);
            if (LmZbActivity.this.i.size() > LmZbActivity.this.h) {
                LmZbActivity lmZbActivity = LmZbActivity.this;
                lmZbActivity.Y = (BgBean) lmZbActivity.i.get(LmZbActivity.this.h);
            }
            glide.r_.a.p.d0.a = LmZbActivity.this.Y.getTierRelation();
            if (glide.r_.a.n.d.g) {
                glide.r_.a.p.d0.a = glide.r_.a.n.d.b;
            }
            LmZbActivity.this.D0.l1(A, LmZbActivity.this.h, false, 0);
            LmZbActivity.this.R.A1("", false);
            if (glide.w_.a.m.i.a("djw_is_gl_set")) {
                LmZbActivity.this.R.R0(934);
                if (LmZbActivity.this.M && LmZbActivity.this.x != null) {
                    LmZbActivity lmZbActivity2 = LmZbActivity.this;
                    lmZbActivity2.D4(lmZbActivity2.Y.getDjwShowOrHide());
                    if (LmZbActivity.this.Y.getDjwCut() == 2) {
                        Bitmap H4 = LmZbActivity.this.H4();
                        if (H4 != null) {
                            LmZbActivity.this.shootVideoCameraTouchView.setShowCut(true);
                            LmZbActivity.this.shootVideoCameraTouchView.setIsShowDjwFrame(false);
                            LmZbActivity.this.x.r0(H4, true);
                        } else {
                            LmZbActivity.this.x.t();
                            LmZbActivity.this.shootVideoCameraTouchView.setShowCut(false);
                            LmZbActivity lmZbActivity3 = LmZbActivity.this;
                            lmZbActivity3.shootVideoCameraTouchView.setIsShowDjwFrame(lmZbActivity3.m1);
                            LmZbActivity.this.shootVideoCameraTouchView.b0();
                        }
                    } else {
                        LmZbActivity.this.x.t();
                        LmZbActivity.this.shootVideoCameraTouchView.setShowCut(false);
                        LmZbActivity lmZbActivity4 = LmZbActivity.this;
                        lmZbActivity4.shootVideoCameraTouchView.setIsShowDjwFrame(lmZbActivity4.m1);
                        LmZbActivity.this.shootVideoCameraTouchView.b0();
                    }
                    LmZbActivity lmZbActivity5 = LmZbActivity.this;
                    lmZbActivity5.E = lmZbActivity5.Y.getDjwKtMode();
                    LmZbActivity.this.T5();
                    LmZbActivity.this.V5();
                }
            } else {
                LmZbActivity.this.R.R0(935);
                if (LmZbActivity.this.M && LmZbActivity.this.x != null) {
                    if (glide.w_.a.m.i.a("djw_is_cut")) {
                        var r0 = LmZbActivity.this;
                        r0.l();
                        String str = r0.getExternalFilesDir("djw_cut").getAbsolutePath() + File.separator + "mask.png";
                        if (glide.w_.a.m.e.r(str)) {
                            Bitmap decodeFile = BitmapFactory.decodeFile(str);
                            LmZbActivity.this.shootVideoCameraTouchView.setShowCut(true);
                            LmZbActivity.this.shootVideoCameraTouchView.setIsShowDjwFrame(false);
                            LmZbActivity.this.x.r0(decodeFile, true);
                        }
                    } else {
                        LmZbActivity.this.x.t();
                        LmZbActivity.this.shootVideoCameraTouchView.setShowCut(false);
                        LmZbActivity lmZbActivity6 = LmZbActivity.this;
                        lmZbActivity6.shootVideoCameraTouchView.setIsShowDjwFrame(lmZbActivity6.m1);
                        LmZbActivity.this.shootVideoCameraTouchView.b0();
                    }
                }
            }
            LmZbActivity.this.pendantView.L(glide.r_.a.n.g.s.i().A(LmZbActivity.this.g.getId().longValue()), true);
            LmZbActivity.this.R.S0("Z14" + glide.w_.a.m.f.a(LmZbActivity.this.Y));
        }

        @Override // com.luxin.yichuang.pop.DjwPop.k
        public void d(boolean z) {
            if (!glide.w_.a.m.c.L(LmZbActivity.this)) {
                LmZbActivity.this.D("请先连接WIFI");
            } else {
                if (!z) {
                    LmZbActivity.this.z4();
                    return;
                }
                new RemoteControlConnectPop(LmZbActivity.this, 0, 1).a0();
                LmZbActivity.this.z4();
                LmZbActivity.this.W4();
            }
        }

        /* JADX WARN: Type inference failed for: r4v10, types: [com.luxin.yichuang.ui.act.LmZbActivity, com.six.common.base.BaseActivity, android.app.Activity] */
        @Override // com.luxin.yichuang.pop.DjwPop.k
        public void e(int i) {
            if (LmZbActivity.this.x == null) {
                return;
            }
            LmZbActivity.this.x.t();
            LmZbActivity.this.shootVideoCameraTouchView.setShowCut(i != 0);
            if (i == 0) {
                LmZbActivity lmZbActivity = LmZbActivity.this;
                lmZbActivity.shootVideoCameraTouchView.setIsShowDjwFrame(lmZbActivity.m1);
                LmZbActivity.this.shootVideoCameraTouchView.b0();
                return;
            }
            if (i != 1) {
                if (i != 2 || LmZbActivity.this.w == null) {
                    return;
                }
                LmZbActivity.this.w.i();
                if (LmZbActivity.this.N.size() == 0) {
                    LmZbActivity.this.w.g(LmZbActivity.this.w.d());
                    return;
                }
                return;
            }
            var r4 = LmZbActivity.this;
            r4.l();
            String str = r4.getExternalFilesDir("djw_cut").getAbsolutePath() + File.separator + "mask.png";
            if (glide.w_.a.m.e.r(str)) {
                LmZbActivity.this.x.r0(BitmapFactory.decodeFile(str), true);
            } else if (LmZbActivity.this.w != null) {
                LmZbActivity.this.w.i();
                if (LmZbActivity.this.N.size() == 0) {
                    LmZbActivity.this.w.g(LmZbActivity.this.w.d());
                }
            }
        }

        @Override // com.luxin.yichuang.pop.DjwPop.k
        public void f(int i) {
            LmZbActivity.this.E = i;
            LmZbActivity.this.T5();
        }

        @Override // com.luxin.yichuang.pop.DjwPop.k
        public void g(boolean z) {
            LmZbActivity.this.v5(z);
        }

        @Override // com.luxin.yichuang.pop.DjwPop.k
        public void h() {
            LmZbActivity.this.d6("D");
        }

        @Override // com.luxin.yichuang.pop.DjwPop.k
        public void i(int i) {
            LmZbActivity.this.W5(i);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p implements Runnable {
        public p() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (LmZbActivity.this.D0 != null) {
                LmZbActivity lmZbActivity = LmZbActivity.this;
                if (lmZbActivity.shootVideoCamera == null || !lmZbActivity.E0 || TextUtils.isEmpty(glide.r_.a.n.d.f375f)) {
                    return;
                }
                LmZbActivity.this.shootVideoCameraTouchView.setShowFrame(true, glide.r_.a.n.d.f375f);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p0 implements Runnable {
        public final /* synthetic */ BgBean.ProductBean a;

        public p0(BgBean.ProductBean productBean) {
            this.a = productBean;
        }

        @Override // java.lang.Runnable
        public void run() {
            glide.w_.a.m.a.f("testsss", "走了reInitForground");
            LmZbActivity.this.y5(this.a);
            LmZbActivity.this.v1 = false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p1 implements VideoView4.g {
        public final /* synthetic */ int a;

        public p1(int i) {
            this.a = i;
        }

        @Override // com.luxin.yichuang.view.VideoView4.g
        public void a() {
            int i = this.a;
            if (i == 1) {
                LmZbActivity.this.gameAncientPtView.setVisibility(0);
            } else if (i == 2) {
                LmZbActivity.this.gameAncientWhView.setVisibility(0);
            }
            LmZbActivity.this.flVideo.removeAllViews();
            LmZbActivity.this.flVideo.setVisibility(8);
            glide.r_.a.g.b.c = false;
        }

        @Override // com.luxin.yichuang.view.VideoView4.g
        public void onPause() {
        }

        @Override // com.luxin.yichuang.view.VideoView4.g
        public void onPlay() {
            glide.r_.a.g.b.c = true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p2 implements DoubleClickViewGroup.a {
        public p2() {
        }

        @Override // com.luxin.yichuang.zb.view.DoubleClickViewGroup.a
        public void a(float f2, float f3) {
            LmZbActivity.this.theThemeSelectedView.g();
            LmZbActivity.this.pendantView.r();
        }

        @Override // com.luxin.yichuang.zb.view.DoubleClickViewGroup.a
        public void b(int i) {
            if (LmZbActivity.this.E0 || LmZbActivity.this.N0) {
                return;
            }
            if (LmZbActivity.this.e0) {
                if (LmZbActivity.this.startShootView.i()) {
                    LmZbActivity.this.startShootView.performClick();
                    return;
                }
                return;
            }
            glide.t_.a.f.b("gestureType:" + i);
            if (i != 1) {
                if (i == 3) {
                    LmZbActivity.this.P4();
                    return;
                } else {
                    if (i != 6) {
                        return;
                    }
                    LmZbActivity.this.P4();
                    return;
                }
            }
            LmZbActivity.this.R.L0();
            boolean isRxWzFollow = LmZbActivity.this.n.isRxWzFollow();
            if (glide.w_.a.b.b.z() && isRxWzFollow) {
                LmZbActivity.this.E5(true, 1);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p3 implements Runnable {
        public p3() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LmZbActivity.this.u.u0(LmZbActivity.this.E);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class q implements MediaPlayer.OnPreparedListener {
        public final /* synthetic */ MediaPlayer a;

        public q(LmZbActivity lmZbActivity, MediaPlayer mediaPlayer) {
            this.a = mediaPlayer;
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            this.a.setVolume(1.0f, 1.0f);
            this.a.start();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class q0 extends TypeToken<List<BgBean>> {
        public q0(LmZbActivity lmZbActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class q1 implements MediaPlayer.OnPreparedListener {
        public final /* synthetic */ MediaPlayer a;

        public q1(LmZbActivity lmZbActivity, MediaPlayer mediaPlayer) {
            this.a = mediaPlayer;
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            this.a.setVolume(1.0f, 1.0f);
            this.a.start();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class q2 implements LSOSegmentLiveTest.g {
        public q2() {
        }

        @Override // com.luxin.yichuang.view.langsong.LSOSegmentLiveTest.g
        public void a(int i) {
            if (LmZbActivity.this.E0 || LmZbActivity.this.N0) {
                return;
            }
            if (LmZbActivity.this.M0 != null && LmZbActivity.this.M0.c2()) {
                glide.w_.a.m.b.f("飞行轨迹未保存，请保存后切换场景或场景组！！！");
                return;
            }
            if (LmZbActivity.this.R.u0()) {
                glide.w_.a.m.b.f("正在加载关联素材，请稍后切换场景");
                return;
            }
            if (LmZbActivity.this.moveGroup.o() || LmZbActivity.this.clockViewTouch.u() || LmZbActivity.this.clockViewTouch.t()) {
                return;
            }
            glide.w_.a.m.a.b("aaac", "System.currentTimeMillis() - lastScrollTime:" + (System.currentTimeMillis() - LmZbActivity.this.K1));
            LmZbActivity.this.K1 = System.currentTimeMillis();
            if (i == 0) {
                if (LmZbActivity.this.e0) {
                    return;
                }
                glide.t_.a.f.b("SCROLL_TOP");
                LmZbActivity.this.I6();
                LmZbActivity.this.q5(true, false);
                return;
            }
            if (i == 1) {
                if (LmZbActivity.this.e0) {
                    return;
                }
                glide.t_.a.f.b("SCROLL_BOTTOM");
                LmZbActivity.this.I6();
                LmZbActivity.this.j5(true, false);
                return;
            }
            if (i == 2) {
                glide.t_.a.f.b("SCROLL_LEFT");
                LmZbActivity.this.I6();
                LmZbActivity.this.o5(true);
            } else {
                if (i != 3) {
                    return;
                }
                glide.t_.a.f.b("SCROLL_RIGHT");
                LmZbActivity.this.I6();
                LmZbActivity.this.h5();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class q3 implements glide.r_.a.i.e.a {
        public q3() {
        }

        @Override // glide.r_.a.i.e.a
        public void a(String str, String str2) {
        }

        @Override // glide.r_.a.i.e.a
        public void b() {
            LmZbActivity.this.z4();
        }

        @Override // glide.r_.a.i.e.a
        public void c() {
        }

        @Override // glide.r_.a.i.e.a
        public void d(String str) {
        }

        @Override // glide.r_.a.i.e.a
        public void e() {
            LmZbActivity.this.z4();
            if (LmZbActivity.this.v != null) {
                LmZbActivity.this.v.c();
                LmZbActivity.this.v = null;
            }
            LmZbActivity.this.W4();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class r implements MediaPlayer.OnCompletionListener {
        public final /* synthetic */ MediaPlayer a;

        public r(LmZbActivity lmZbActivity, MediaPlayer mediaPlayer) {
            this.a = mediaPlayer;
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            this.a.release();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class r0 implements ViewTreeObserver.OnGlobalLayoutListener {
        public r0() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (LmZbActivity.this.v0 != null) {
                LmZbActivity.this.v0.cancel();
                LmZbActivity.this.v0 = null;
            }
            RecyclerView recyclerView = LmZbActivity.this.rvMarquee;
            if (recyclerView == null) {
                return;
            }
            if (recyclerView.getWidth() < glide.w_.a.m.c.y()) {
                LmZbActivity.this.llMarquee.getLayoutParams().width = glide.w_.a.m.c.y();
                LmZbActivity.this.llMarquee.requestLayout();
                LmZbActivity.this.v0 = new TranslateAnimation(glide.w_.a.m.c.y() - LmZbActivity.this.rvMarquee.getLeft(), (-LmZbActivity.this.rvMarquee.getLeft()) - LmZbActivity.this.rvMarquee.getWidth(), 0.0f, 0.0f);
            } else {
                LmZbActivity.this.v0 = new TranslateAnimation(LmZbActivity.this.hsMarqueeConainer.getWidth(), -LmZbActivity.this.rvMarquee.getWidth(), 0.0f, 0.0f);
            }
            LmZbActivity.this.v0.setRepeatCount(-1);
            LmZbActivity.this.v0.setInterpolator(new LinearInterpolator());
            LmZbActivity.this.v0.setDuration((LmZbActivity.this.hsMarqueeConainer.getWidth() + LmZbActivity.this.rvMarquee.getWidth()) / LmZbActivity.Y1);
            LmZbActivity lmZbActivity = LmZbActivity.this;
            lmZbActivity.rvMarquee.startAnimation(lmZbActivity.v0);
            LmZbActivity.this.rvMarquee.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class r1 implements MediaPlayer.OnCompletionListener {
        public final /* synthetic */ MediaPlayer a;

        public r1(LmZbActivity lmZbActivity, MediaPlayer mediaPlayer) {
            this.a = mediaPlayer;
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            this.a.release();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class r2 extends TypeToken<List<BgBean>> {
        public r2(LmZbActivity lmZbActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class r3 implements glide.r_.a.i.e.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements glide.a_.c_.d0 {
            public final /* synthetic */ int a;
            public final /* synthetic */ int b;
            public final /* synthetic */ boolean c;
            public final /* synthetic */ int d;
            public final /* synthetic */ int e;

            /* renamed from: com.luxin.yichuang.ui.act.LmZbActivity$r3$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0043a implements glide.a_.c_.z0 {
                public C0043a() {
                }

                public void a() {
                }

                public void b(SurfaceTexture surfaceTexture, Surface surface) {
                    LmZbActivity.this.z = surface;
                    LmZbActivity lmZbActivity = LmZbActivity.this;
                    boolean z = lmZbActivity.p1;
                    a aVar = a.this;
                    lmZbActivity.u6(z, aVar.a, aVar.b, aVar.c, aVar.d, aVar.e);
                    int i = LmZbActivity.this.q1 ? -90 : 0;
                    if (LmZbActivity.this.x != null) {
                        LmZbActivity.this.x.B0(i);
                    }
                    if (LmZbActivity.this.y != null) {
                        LmZbActivity.this.y.B0(i);
                    }
                    LmZbActivity.this.A4();
                }

                public void c() {
                }

                public void d(String str) {
                }

                public void e(glide.a_.c_.m1 m1Var) {
                }
            }

            public a(int i, int i2, boolean z, int i3, int i4) {
                this.a = i;
                this.b = i2;
                this.c = z;
                this.d = i3;
                this.e = i4;
            }

            public void a(glide.a_.c_.m1 m1Var) {
                LmZbActivity.this.x = m1Var;
                LmZbActivity.this.R.b1(LmZbActivity.this.x);
                LmZbActivity lmZbActivity = LmZbActivity.this;
                lmZbActivity.shootVideoCameraTouchView.setDjwLayer(lmZbActivity.x);
                LmZbActivity.this.R.A1("", false);
                LmZbActivity.this.x.D0(Math.min(LmZbActivity.this.G, LmZbActivity.this.H), Math.max(LmZbActivity.this.G, LmZbActivity.this.H));
                LmZbActivity.this.x.M0(Math.min(LmZbActivity.this.G, LmZbActivity.this.H), Math.max(LmZbActivity.this.G, LmZbActivity.this.H), true, new C0043a());
            }

            public void onError(String str) {
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {

            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class a implements Runnable {
                public a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    glide.r_.a.m.d.e().j(LmZbActivity.this.g, LmZbActivity.this.i, LmZbActivity.this.h, LmZbActivity.this.Y);
                }
            }

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (LmZbActivity.this.S != null) {
                    LmZbActivity.this.S.h0(LmZbActivity.this.M, LmZbActivity.this.L);
                }
                q.a.a.c.c().l(new glide.r_.a.d.n());
                LmZbActivity.this.D0.Y0(true);
                if (LmZbActivity.this.u != null) {
                    LmZbActivity.this.u.t0(true);
                    glide.w_.a.m.d.a(new a());
                }
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int i = LmZbActivity.this.L;
                if (i == 1) {
                    LmZbActivity.this.R.R0(500);
                } else if (i == 2) {
                    LmZbActivity.this.R.R0(501);
                } else {
                    if (i != 3) {
                        return;
                    }
                    LmZbActivity.this.R.R0(502);
                }
            }
        }

        public r3() {
        }

        @Override // glide.r_.a.i.e.b
        public void a(String str, String str2) {
            str.hashCode();
            char c2 = 65535;
            switch (str.hashCode()) {
                case 48625:
                    if (str.equals("100")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case 48626:
                    if (str.equals("101")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case 48627:
                    if (str.equals("102")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case 48628:
                    if (str.equals("103")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 48629:
                    if (str.equals("104")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case 48632:
                    if (str.equals("107")) {
                        c2 = 5;
                        break;
                    }
                    break;
                case 48633:
                    if (str.equals("108")) {
                        c2 = 6;
                        break;
                    }
                    break;
                case 48634:
                    if (str.equals("109")) {
                        c2 = 7;
                        break;
                    }
                    break;
                case 48656:
                    if (str.equals("110")) {
                        c2 = '\b';
                        break;
                    }
                    break;
                case 52478:
                    if (str.equals("509")) {
                        c2 = '\t';
                        break;
                    }
                    break;
                case 52500:
                    if (str.equals("510")) {
                        c2 = '\n';
                        break;
                    }
                    break;
                case 52501:
                    if (str.equals("511")) {
                        c2 = 11;
                        break;
                    }
                    break;
                case 52502:
                    if (str.equals("512")) {
                        c2 = '\f';
                        break;
                    }
                    break;
                case 52503:
                    if (str.equals("513")) {
                        c2 = '\r';
                        break;
                    }
                    break;
                case 52504:
                    if (str.equals("514")) {
                        c2 = 14;
                        break;
                    }
                    break;
                case 52505:
                    if (str.equals("515")) {
                        c2 = 15;
                        break;
                    }
                    break;
                case 52506:
                    if (str.equals("516")) {
                        c2 = 16;
                        break;
                    }
                    break;
                case 52507:
                    if (str.equals("517")) {
                        c2 = 17;
                        break;
                    }
                    break;
                case 52508:
                    if (str.equals("518")) {
                        c2 = 18;
                        break;
                    }
                    break;
                case 52509:
                    if (str.equals("519")) {
                        c2 = 19;
                        break;
                    }
                    break;
                case 52531:
                    if (str.equals("520")) {
                        c2 = 20;
                        break;
                    }
                    break;
                case 52532:
                    if (str.equals("521")) {
                        c2 = 21;
                        break;
                    }
                    break;
                case 52533:
                    if (str.equals("522")) {
                        c2 = 22;
                        break;
                    }
                    break;
                case 52534:
                    if (str.equals("523")) {
                        c2 = 23;
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    LmZbActivity.this.W5(1);
                    return;
                case 1:
                    LmZbActivity.this.W5(2);
                    return;
                case 2:
                    LmZbActivity.this.W5(3);
                    return;
                case 3:
                    LmZbActivity.this.v5(true);
                    return;
                case 4:
                    LmZbActivity.this.v5(false);
                    return;
                case 5:
                    LmZbActivity.this.E = 0;
                    LmZbActivity.this.T5();
                    if (glide.w_.a.m.i.a("djw_is_gl_set")) {
                        LmZbActivity.this.D0.V0(LmZbActivity.this.E);
                        LmZbActivity.this.m5("529");
                        return;
                    }
                    return;
                case 6:
                    LmZbActivity.this.E = 1;
                    LmZbActivity.this.T5();
                    if (glide.w_.a.m.i.a("djw_is_gl_set")) {
                        LmZbActivity.this.D0.V0(LmZbActivity.this.E);
                        LmZbActivity.this.m5("529");
                        return;
                    }
                    return;
                case 7:
                    LmZbActivity.this.E = 2;
                    LmZbActivity.this.T5();
                    if (glide.w_.a.m.i.a("djw_is_gl_set")) {
                        LmZbActivity.this.D0.V0(LmZbActivity.this.E);
                        LmZbActivity.this.m5("529");
                        return;
                    }
                    return;
                case '\b':
                    LmZbActivity.this.E = 3;
                    LmZbActivity.this.T5();
                    if (glide.w_.a.m.i.a("djw_is_gl_set")) {
                        LmZbActivity.this.D0.V0(LmZbActivity.this.E);
                        LmZbActivity.this.m5("529");
                        return;
                    }
                    return;
                case '\t':
                    LmZbActivity.this.R.R0(509);
                    return;
                case '\n':
                    LmZbActivity.this.R.R0(510);
                    return;
                case 11:
                    LmZbActivity.this.R.R0(511);
                    return;
                case '\f':
                    LmZbActivity.this.S5();
                    return;
                case '\r':
                    LmZbActivity.this.n.setDjwKtStrength(Integer.parseInt(str2));
                    if (LmZbActivity.this.x != null && LmZbActivity.this.E == 0) {
                        LmZbActivity.this.x.n0(LmZbActivity.this.n.getDjwKtStrength());
                    }
                    if (LmZbActivity.this.u != null) {
                        LmZbActivity.this.u.y0(LmZbActivity.this.n);
                        return;
                    }
                    return;
                case 14:
                    LmZbActivity.this.n.setDjwLmLatitude(Integer.parseInt(str2));
                    if (LmZbActivity.this.x != null && LmZbActivity.this.E == 0) {
                        LmZbActivity.this.x.u0(glide.r_.a.p.g0.e(0, LmZbActivity.this.n.getDjwLmLatitude()));
                    }
                    if (LmZbActivity.this.u != null) {
                        LmZbActivity.this.u.y0(LmZbActivity.this.n);
                        return;
                    }
                    return;
                case 15:
                    LmZbActivity.this.R.a1(LmZbActivity.this.L);
                    LmZbActivity lmZbActivity = LmZbActivity.this;
                    lmZbActivity.C = lmZbActivity.R.h0();
                    LmZbActivity lmZbActivity2 = LmZbActivity.this;
                    lmZbActivity2.D = lmZbActivity2.R.j0();
                    return;
                case 16:
                    LmZbActivity.this.F = Integer.parseInt(str2);
                    boolean z = LmZbActivity.this.F == 1;
                    if (LmZbActivity.this.x != null) {
                        LmZbActivity.this.x.q0(z, false);
                        return;
                    }
                    return;
                case 17:
                    LmZbActivity.this.n.setDjwLanMuKtStrength(Integer.parseInt(str2));
                    if (LmZbActivity.this.x != null && LmZbActivity.this.E == 1) {
                        LmZbActivity.this.x.n0(LmZbActivity.this.n.getDjwLanMuKtStrength());
                    }
                    if (LmZbActivity.this.u != null) {
                        LmZbActivity.this.u.y0(LmZbActivity.this.n);
                        return;
                    }
                    return;
                case 18:
                    LmZbActivity.this.n.setDjwLanMuLatitude(Integer.parseInt(str2));
                    if (LmZbActivity.this.x != null && LmZbActivity.this.E == 1) {
                        LmZbActivity.this.x.s0(glide.r_.a.p.g0.e(1, LmZbActivity.this.n.getDjwLanMuLatitude()));
                    }
                    if (LmZbActivity.this.u != null) {
                        LmZbActivity.this.u.y0(LmZbActivity.this.n);
                        return;
                    }
                    return;
                case 19:
                    LmZbActivity.this.n.setDjwHmStrength(Integer.parseInt(str2));
                    if (LmZbActivity.this.x != null && LmZbActivity.this.E == 2) {
                        LmZbActivity.this.x.n0(LmZbActivity.this.n.getDjwHmStrength());
                    }
                    if (LmZbActivity.this.u != null) {
                        LmZbActivity.this.u.y0(LmZbActivity.this.n);
                        return;
                    }
                    return;
                case 20:
                    LmZbActivity.this.n.setDjwHmLatitude(Integer.parseInt(str2));
                    if (LmZbActivity.this.x != null && LmZbActivity.this.E == 2) {
                        LmZbActivity.this.x.v0(glide.r_.a.p.g0.e(2, LmZbActivity.this.n.getDjwHmLatitude()));
                    }
                    if (LmZbActivity.this.u != null) {
                        LmZbActivity.this.u.y0(LmZbActivity.this.n);
                        return;
                    }
                    return;
                case 21:
                    LmZbActivity.this.n.setDjwKtStrength(30);
                    LmZbActivity.this.n.setDjwLmLatitude(70);
                    LmZbActivity.this.n.setDjwLanMuKtStrength(30);
                    LmZbActivity.this.n.setDjwLanMuLatitude(70);
                    LmZbActivity.this.n.setDjwHmStrength(30);
                    LmZbActivity.this.n.setDjwHmLatitude(70);
                    if (LmZbActivity.this.u != null) {
                        LmZbActivity.this.u.y0(LmZbActivity.this.n);
                        return;
                    }
                    return;
                case 22:
                    LmZbActivity.this.R5(false);
                    return;
                case 23:
                    LmZbActivity.this.R5(true);
                    return;
                default:
                    return;
            }
        }

        @Override // glide.r_.a.i.e.b
        public void b() {
            glide.r_.a.g.d dVar = LmZbActivity.this.R;
            LmZbActivity lmZbActivity = LmZbActivity.this;
            lmZbActivity.l();
            dVar.C0(lmZbActivity);
            LmZbActivity.this.m().postDelayed(new c(), 1000L);
        }

        @Override // glide.r_.a.i.e.b
        public void c(String str) {
            LmZbActivity.this.y4();
            LmZbActivity.this.N.clear();
            try {
                DjwConfigBean djwConfigBean = (DjwConfigBean) glide.w_.a.m.f.c().fromJson(str, DjwConfigBean.class);
                LmZbActivity.this.G = djwConfigBean.getEncoderWidth();
                LmZbActivity.this.H = djwConfigBean.getEncoderHeight();
                LmZbActivity.this.I = djwConfigBean.getRotation();
                LmZbActivity.this.F = djwConfigBean.getMirror();
                LmZbActivity.this.p1 = djwConfigBean.isScreenRecord();
                int showWidth = djwConfigBean.getShowWidth();
                int showHeight = djwConfigBean.getShowHeight();
                boolean isLandscapeRecorded = djwConfigBean.isLandscapeRecorded();
                int showWidth2 = djwConfigBean.getShowWidth();
                int showHeight2 = djwConfigBean.getShowHeight();
                glide.w_.a.m.a.b("ddd", "outWidth:" + LmZbActivity.this.G + ",outHeight:" + LmZbActivity.this.H + ",previewRotation:" + LmZbActivity.this.I + ",surfaceLayerMirror:" + LmZbActivity.this.F + ",isScreen:" + LmZbActivity.this.p1 + ",cameraViewWidth:" + showWidth + ",cameraViewHeight:" + showHeight + ",isLandscapeRecorded:" + isLandscapeRecorded + ",screenRecordWidth:" + showWidth2 + ",screenRecordHeight:" + showHeight2);
                if (LmZbActivity.this.x == null) {
                    LmZbActivity.this.A = true;
                    LmZbActivity.this.shootVideoCamera.addForeGroundLayer(new a(showWidth, showHeight, isLandscapeRecorded, showWidth2, showHeight2));
                } else {
                    LmZbActivity lmZbActivity = LmZbActivity.this;
                    lmZbActivity.B = lmZbActivity.x.S();
                    LmZbActivity.this.A = false;
                    LmZbActivity lmZbActivity2 = LmZbActivity.this;
                    lmZbActivity2.u6(lmZbActivity2.p1, showWidth, showHeight, isLandscapeRecorded, showWidth2, showHeight2);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // glide.r_.a.i.e.b
        public void d(byte[] bArr) {
            LmZbActivity.this.N.add(bArr);
            int length = bArr.length;
        }

        @Override // glide.r_.a.i.e.b
        public void e() {
            if (glide.r_.a.i.a.h == 1) {
                LmZbActivity.this.R.R0(907);
            } else {
                LmZbActivity.this.R.R0(908);
            }
        }

        @Override // glide.r_.a.i.e.b
        public void f() {
            LmZbActivity.this.M = true;
            LmZbActivity lmZbActivity = LmZbActivity.this;
            lmZbActivity.shootVideoCameraTouchView.setDjwIsConnect(lmZbActivity.M);
            glide.w_.a.m.a.b("ddd", "onConnectVerify_djwIsConnect:" + LmZbActivity.this.M);
            glide.w_.a.m.a.b("ddd", "djwType:" + LmZbActivity.this.L);
            LmZbActivity.this.A4();
            LmZbActivity.this.m().post(new b());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class s extends TypeToken<List<BgBean>> {
        public s(LmZbActivity lmZbActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class s0 implements glide.r_.a.f.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<MarqueeTemplateBean>> {
            public a(s0 s0Var) {
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b extends TypeToken<List<MarqueeTemplateBean>> {
            public b(s0 s0Var) {
            }
        }

        public s0() {
        }

        @Override // glide.r_.a.f.b
        public void a(boolean z) {
            if (LmZbActivity.this.flMarquee == null) {
                return;
            }
            if (glide.w_.a.b.b.A()) {
                String marqueeTemplateContentJson = LmZbActivity.this.n.getMarqueeTemplateContentJson();
                if (TextUtils.isEmpty(marqueeTemplateContentJson)) {
                    return;
                }
                List list = (List) glide.w_.a.m.f.c().fromJson(marqueeTemplateContentJson, new a(this).getType());
                int i = 0;
                while (true) {
                    if (i >= list.size()) {
                        break;
                    }
                    if (((MarqueeTemplateBean) list.get(i)).isSel()) {
                        LmZbActivity.this.x0.addAll(((MarqueeTemplateBean) list.get(i)).getMarqueeTextList());
                        if (((MarqueeTemplateBean) list.get(i)).getMarqueeTextList().size() > 0) {
                            LmZbActivity.this.tvPmd.setText(((MarqueeTemplateBean) list.get(i)).getMarqueeTextList().get(0));
                        }
                    } else {
                        i++;
                    }
                }
                LmZbActivity.this.w0 = new MarqueeAdapter(LmZbActivity.this.x0);
                LmZbActivity.this.w0.c(LmZbActivity.this.n.getMarqueeBgColor());
                LmZbActivity.this.w0.d(LmZbActivity.this.n.getMarqueeTextColor());
                if (LmZbActivity.this.n.isMarqueeBgAlpha()) {
                    LmZbActivity.this.w0.b(0.0f);
                } else {
                    LmZbActivity.this.w0.b(LmZbActivity.this.n.getMarqueeBgAlphaNum() / 100.0f);
                }
                LmZbActivity.this.w0.e(LmZbActivity.this.n.getMarqueeTextSizeNum());
                LmZbActivity lmZbActivity = LmZbActivity.this;
                lmZbActivity.rvMarquee.setAdapter(lmZbActivity.w0);
                LmZbActivity.this.v6();
                return;
            }
            String marqueeTemplateContentJson2 = LmZbActivity.this.n.getMarqueeTemplateContentJson();
            if (TextUtils.isEmpty(LmZbActivity.this.L0)) {
                ArrayList arrayList = new ArrayList();
                MarqueeTemplateBean marqueeTemplateBean = new MarqueeTemplateBean();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add("欢迎使用易创相机");
                marqueeTemplateBean.setTemplateName("欢迎使用易创相机");
                marqueeTemplateBean.setMarqueeTextList(arrayList2);
                marqueeTemplateBean.setSel(true);
                arrayList.add(0, marqueeTemplateBean);
                LmZbActivity.this.L0 = glide.w_.a.m.f.a(arrayList);
            } else {
                marqueeTemplateContentJson2 = LmZbActivity.this.L0;
            }
            List list2 = (List) glide.w_.a.m.f.c().fromJson(marqueeTemplateContentJson2, new b(this).getType());
            int i2 = 0;
            while (true) {
                if (i2 >= list2.size()) {
                    break;
                }
                if (((MarqueeTemplateBean) list2.get(i2)).isSel()) {
                    LmZbActivity.this.x0.addAll(((MarqueeTemplateBean) list2.get(i2)).getMarqueeTextList());
                    if (((MarqueeTemplateBean) list2.get(i2)).getMarqueeTextList().size() > 0) {
                        LmZbActivity.this.tvPmd.setText(((MarqueeTemplateBean) list2.get(i2)).getMarqueeTextList().get(0));
                    }
                } else {
                    i2++;
                }
            }
            LmZbActivity.this.w0 = new MarqueeAdapter(LmZbActivity.this.x0);
            LmZbActivity.this.w0.c(LmZbActivity.this.n.getMarqueeBgColor());
            LmZbActivity.this.w0.d(LmZbActivity.this.n.getMarqueeTextColor());
            if (LmZbActivity.this.n.isMarqueeBgAlpha()) {
                LmZbActivity.this.w0.b(0.0f);
            } else {
                LmZbActivity.this.w0.b(LmZbActivity.this.n.getMarqueeBgAlphaNum() / 100.0f);
            }
            LmZbActivity.this.w0.e(LmZbActivity.this.n.getMarqueeTextSizeNum());
            LmZbActivity lmZbActivity2 = LmZbActivity.this;
            lmZbActivity2.rvMarquee.setAdapter(lmZbActivity2.w0);
            LmZbActivity.this.v6();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class s1 implements glide.a_.c_.n0 {
        public final /* synthetic */ boolean a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends CountDownTimer {

            /* renamed from: com.luxin.yichuang.ui.act.LmZbActivity$s1$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class RunnableC0044a implements Runnable {
                public RunnableC0044a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    LmZbActivity.this.pendantView.R();
                    if (MainActivity.T != 0) {
                        PendantCustomEntity i = glide.r_.a.n.g.n.c().i(MainActivity.T);
                        i.setRelevance(false);
                        i.setTier("B");
                        LmZbActivity.this.pendantView.k(i, null);
                        MainActivity.T = 0L;
                    }
                }
            }

            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class b implements Runnable {
                public b() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    LmZbActivity lmZbActivity = LmZbActivity.this;
                    if (lmZbActivity.tvZbLz == null) {
                        return;
                    }
                    lmZbActivity.S4();
                    LmZbActivity.this.W4();
                    LmZbActivity.this.R.R0(504);
                }
            }

            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class c implements Runnable {
                public c() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    LmZbActivity lmZbActivity = LmZbActivity.this;
                    if (lmZbActivity.tvZbLz == null) {
                        return;
                    }
                    lmZbActivity.D6(lmZbActivity.r1);
                }
            }

            public a(long j, long j2) {
                super(j, j2);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                StringBuilder sb = new StringBuilder();
                sb.append("isCamreStartcountDownTimer——onFinish_");
                sb.append(LmZbActivity.this.Q0 == null);
                glide.w_.a.m.a.b("aaat", sb.toString());
                if (LmZbActivity.this.Q0 != null) {
                    LmZbActivity.this.Q0 = null;
                }
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j) {
                if (LmZbActivity.this.shootVideoCamera.isRunning()) {
                    glide.w_.a.m.a.b("aaat", "sdk已经启动完成");
                    if (LmZbActivity.this.Q0 != null) {
                        LmZbActivity.this.Q0.cancel();
                        LmZbActivity.this.Q0 = null;
                    }
                    LSOSegmentLiveTest lSOSegmentLiveTest = LmZbActivity.this.shootVideoCamera;
                    if (lSOSegmentLiveTest == null || lSOSegmentLiveTest.getCameraLayer() == null) {
                        return;
                    }
                    LmZbActivity.this.shootVideoCamera.setAIMattingType(LSOAIMattingType.NONE);
                    LmZbActivity.this.shootVideoCamera.setGreenMattingType(LSOGreenMattingType.NONE);
                    LmZbActivity.this.e6(false, true);
                    LmZbActivity lmZbActivity = LmZbActivity.this;
                    lmZbActivity.shootVideoCameraTouchView.setShootVideoCamera(lmZbActivity.shootVideoCamera);
                    LmZbActivity.this.Y = null;
                    s1 s1Var = s1.this;
                    if (s1Var.a) {
                        LmZbActivity lmZbActivity2 = LmZbActivity.this;
                        lmZbActivity2.c6(lmZbActivity2.g, LmZbActivity.this.h);
                    } else {
                        LmZbActivity lmZbActivity3 = LmZbActivity.this;
                        lmZbActivity3.b6(lmZbActivity3.g);
                    }
                    LmZbActivity.this.R.s0();
                    LmZbActivity.this.c5();
                    LmZbActivity.this.Z5();
                    LmZbActivity.this.R.t0();
                    LmZbActivity.this.R.Y0();
                    LmZbActivity.this.R.L0();
                    LmZbActivity lmZbActivity4 = LmZbActivity.this;
                    lmZbActivity4.q = lmZbActivity4.shootVideoCamera.getCameraLayer().I();
                    LmZbActivity lmZbActivity5 = LmZbActivity.this;
                    lmZbActivity5.r = lmZbActivity5.shootVideoCamera.getCameraLayer().H();
                    LmZbActivity lmZbActivity6 = LmZbActivity.this;
                    lmZbActivity6.shootVideoCameraTouchView.setLayerWidth(lmZbActivity6.q);
                    LmZbActivity lmZbActivity7 = LmZbActivity.this;
                    lmZbActivity7.shootVideoCameraTouchView.setLayerHeight(lmZbActivity7.r);
                    glide.w_.a.m.a.b("aaat", "layerWidth:" + LmZbActivity.this.q + ",layerHeight:" + LmZbActivity.this.r);
                    LmZbActivity lmZbActivity8 = LmZbActivity.this;
                    lmZbActivity8.P = lmZbActivity8.shootVideoCamera.getCameraLayer().hashCode();
                    LmZbActivity lmZbActivity9 = LmZbActivity.this;
                    lmZbActivity9.shootVideoCameraTouchView.setCameraLayerHashCode(lmZbActivity9.P);
                    LmZbActivity.this.R.V0(LmZbActivity.this.shootVideoCamera.getCameraLayer());
                    if (LmZbActivity.this.n.isOpenBgVolume()) {
                        LmZbActivity.this.R.R0(302);
                    } else {
                        LmZbActivity.this.R.R0(303);
                    }
                    if (LmZbActivity.this.llToolbar.getVisibility() == 0 || LmZbActivity.this.llLeftTool.getVisibility() == 0) {
                        LmZbActivity.this.R.R0(300);
                    } else {
                        LmZbActivity.this.R.R0(301);
                    }
                    if (LmZbActivity.this.n.isOpenProduct()) {
                        LmZbActivity.this.R.R0(304);
                    } else {
                        LmZbActivity.this.R.R0(305);
                    }
                    if (LmZbActivity.this.Y != null) {
                        if (!LmZbActivity.this.n.isRxWzFollow() || LmZbActivity.this.Y.getRxDelayShowTime() <= 0) {
                            LmZbActivity.this.shootVideoCamera.getCameraLayer().y0(LmZbActivity.this.Y.getRxAlphaFloat());
                            if (LmZbActivity.this.R.l0() != null) {
                                LmZbActivity.this.R.l0().y0(LmZbActivity.this.Y.getRxAlphaFloat());
                            }
                        } else {
                            LmZbActivity.this.shootVideoCamera.getCameraLayer().y0(0.0f);
                            if (LmZbActivity.this.R.l0() != null) {
                                LmZbActivity.this.R.l0().y0(0.0f);
                            }
                        }
                    }
                    if (LmZbActivity.this.b1 != null) {
                        LmZbActivity.this.b1.r0(LmZbActivity.this.shootVideoCamera);
                    }
                    if (LmZbActivity.this.n1) {
                        LmZbActivity.this.m().post(new RunnableC0044a());
                    }
                    if (LmZbActivity.this.Q) {
                        LmZbActivity.this.m().postDelayed(new b(), 1000L);
                    }
                    if (LmZbActivity.this.f0) {
                        LmZbActivity.this.m().postDelayed(new c(), 200L);
                    }
                }
            }
        }

        public s1(boolean z) {
            this.a = z;
        }

        public void onCreate() {
            LmZbActivity.this.t6();
            if (LmZbActivity.this.Q0 != null) {
                LmZbActivity.this.Q0.cancel();
                LmZbActivity.this.Q0 = null;
            }
            LmZbActivity.this.Q0 = new a(2000L, 200L);
            LmZbActivity.this.Q0.start();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class s2 extends TypeToken<List<BgBean>> {
        public s2(LmZbActivity lmZbActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class s3 implements Runnable {
        public final /* synthetic */ boolean a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                LSOSegmentLiveTest lSOSegmentLiveTest = LmZbActivity.this.shootVideoCamera;
                if (lSOSegmentLiveTest != null) {
                    lSOSegmentLiveTest.getCameraLayer().y0(glide.r_.a.p.x.c);
                }
            }
        }

        public s3(boolean z) {
            this.a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            LmZbActivity lmZbActivity = LmZbActivity.this;
            if (lmZbActivity.shootVideoCameraTouchView == null || lmZbActivity.J == this.a) {
                return;
            }
            LSOLayerTouchViewCustom lSOLayerTouchViewCustom = LmZbActivity.this.shootVideoCameraTouchView;
            if (lSOLayerTouchViewCustom != null) {
                lSOLayerTouchViewCustom.W();
            }
            LmZbActivity.this.J = this.a;
            LmZbActivity lmZbActivity2 = LmZbActivity.this;
            lmZbActivity2.j6(lmZbActivity2.J);
            LmZbActivity.this.c1.J0(LmZbActivity.this.J);
            if (LmZbActivity.this.J) {
                if (!LmZbActivity.this.n.isAllTransitionsDisableOpen() && LmZbActivity.this.Y != null) {
                    if (!LmZbActivity.this.Y.getrXtransitionsSel().equals("no_animation")) {
                        LmZbActivity lmZbActivity3 = LmZbActivity.this;
                        lmZbActivity3.C6(lmZbActivity3.Y.getrXtransitionsSel(), LmZbActivity.this.Y.getrXtransitionsTime(), 0, false);
                    } else if (!LmZbActivity.this.n.getSelPortraitTransitions().equals("no_animation")) {
                        LmZbActivity lmZbActivity4 = LmZbActivity.this;
                        lmZbActivity4.C6(lmZbActivity4.n.getSelPortraitTransitions(), LmZbActivity.this.n.getPortraitTransitionsTime(), 0, false);
                    }
                }
                LSOSegmentLiveTest lSOSegmentLiveTest = LmZbActivity.this.shootVideoCamera;
                if (lSOSegmentLiveTest != null && lSOSegmentLiveTest.getCameraLayer() != null) {
                    if (!LmZbActivity.this.i1.k0()) {
                        LmZbActivity.this.shootVideoCamera.getCameraLayer().y0(0.0f);
                        LmZbActivity.this.shootVideoCamera.getCameraLayer().G0(LmZbActivity.this.J);
                        LmZbActivity.this.m().postDelayed(new a(), 100L);
                    } else if (LmZbActivity.this.R.l0() != null) {
                        LmZbActivity.this.R.l0().G0(LmZbActivity.this.J);
                    }
                }
            } else {
                LSOSegmentLiveTest lSOSegmentLiveTest2 = LmZbActivity.this.shootVideoCamera;
                if (lSOSegmentLiveTest2 != null && lSOSegmentLiveTest2.getCameraLayer() != null) {
                    if (!LmZbActivity.this.i1.k0()) {
                        LmZbActivity.this.shootVideoCamera.getCameraLayer().G0(LmZbActivity.this.J);
                    } else if (LmZbActivity.this.R.l0() != null) {
                        LmZbActivity.this.R.l0().G0(LmZbActivity.this.J);
                    }
                }
            }
            if (LmZbActivity.this.J) {
                LmZbActivity.this.ivToolRx.setImageResource(R.drawable.icon_tool_rx_show);
                LmZbActivity.this.ivToolRx2.setImageResource(R.drawable.icon_tool_rx_show);
                LmZbActivity.this.R.R0(306);
                LmZbActivity.this.m5("103");
                if (LmZbActivity.this.E0 && LmZbActivity.this.J && TextUtils.equals("P", glide.r_.a.n.d.f375f)) {
                    LmZbActivity.this.shootVideoCameraTouchView.v0("P");
                }
            } else {
                LmZbActivity.this.ivToolRx.setImageResource(R.drawable.icon_tool_rx_hide);
                LmZbActivity.this.ivToolRx2.setImageResource(R.drawable.icon_tool_rx_hide);
                LmZbActivity.this.R.R0(307);
                LmZbActivity.this.m5("104");
            }
            if (LmZbActivity.this.M0 != null) {
                LmZbActivity.this.M0.u3();
            }
            if (LmZbActivity.this.u != null) {
                LmZbActivity.this.u.z0(LmZbActivity.this.J);
            }
            if (LmZbActivity.this.D0 != null) {
                LmZbActivity.this.D0.f1(LmZbActivity.this.J);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class t implements Runnable {
        public final /* synthetic */ BgBean.ProductBean a;
        public final /* synthetic */ ControllerService b;

        public t(BgBean.ProductBean productBean, ControllerService controllerService) {
            this.a = productBean;
            this.b = controllerService;
        }

        @Override // java.lang.Runnable
        public void run() {
            glide.r_.a.n.g.s.i().F(LmZbActivity.this.Y);
            this.a.setRecentlyUsedTime(System.currentTimeMillis());
            this.a.setTemporarySelected(false);
            this.a.setSel(true);
            glide.r_.a.n.g.s.i().G(this.a);
            ControllerService controllerService = this.b;
            if (controllerService != null && controllerService.v() == 1 && this.b.x() == 3) {
                String json = LmZbActivity.this.j.toJson(glide.r_.a.n.g.s.i().m());
                LmZbActivity.this.R.S0('c' + json);
                String json2 = LmZbActivity.this.j.toJson(glide.r_.a.n.g.s.i().u());
                LmZbActivity.this.R.S0('n' + json2);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class t0 implements Runnable {
        public t0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LmZbActivity lmZbActivity = LmZbActivity.this;
            ShootTabView shootTabView = lmZbActivity.shootTabView;
            if (shootTabView != null) {
                shootTabView.c(lmZbActivity.startShootView.getIndex());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class t1 implements Runnable {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements glide.w_.a.i.b.a {
            public a() {
            }

            @Override // glide.w_.a.i.b.a
            public void affirm() {
                LmZbActivity.this.n.setZbType(2);
                LmZbActivity lmZbActivity = LmZbActivity.this;
                lmZbActivity.o = glide.w_.a.m.f.a(lmZbActivity.n);
                LmZbActivity.this.k.K0(LmZbActivity.this.n);
                LmZbActivity.this.e6(true, true);
            }

            @Override // glide.w_.a.i.b.a
            public void cancel() {
                glide.w_.a.m.b.f("如果您觉得卡顿，可以在设置中切换到绿幕直播模式。");
            }
        }

        public t1() {
        }

        /* JADX WARN: Type inference failed for: r4v0, types: [android.content.Context, com.luxin.yichuang.ui.act.LmZbActivity, com.six.common.base.BaseActivity] */
        @Override // java.lang.Runnable
        public void run() {
            if (LmZbActivity.this.n.getZbType() != 3) {
                LmZbActivity.this.B1 = false;
                LmZbActivity.this.A1 = true;
                return;
            }
            glide.w_.a.m.a.d("aaaa", "结束统计间隔时间:" + System.currentTimeMillis());
            LmZbActivity.this.A1 = false;
            if (LmZbActivity.this.z1.size() < 8) {
                LmZbActivity.this.B1 = false;
                LmZbActivity.this.A1 = true;
                return;
            }
            LmZbActivity.this.z1.remove(Collections.max(LmZbActivity.this.z1));
            LmZbActivity.this.z1.remove(Collections.min(LmZbActivity.this.z1));
            long j = 0;
            for (Long l : LmZbActivity.this.z1) {
                glide.w_.a.m.a.d("aaa", "time:" + l);
                j += l.longValue();
            }
            long size = j / LmZbActivity.this.z1.size();
            glide.w_.a.m.a.d("aaa", "mean:" + size);
            if (size > 400) {
                if (LmZbActivity.this.D1 == null) {
                    LmZbActivity lmZbActivity = LmZbActivity.this;
                    var r4 = LmZbActivity.this;
                    r4.l();
                    lmZbActivity.D1 = new TipPop(r4);
                    LmZbActivity.this.D1.q0("画面不流畅提示");
                    TipPop tipPop = LmZbActivity.this.D1;
                    tipPop.l0("您正在使用 AI 无绿幕抠像，因该模式对手机性能要求较高，导致画面不流畅。若有绿幕，建议切换至绿幕模式，更流畅。");
                    tipPop.i0("切换为绿幕模式");
                    tipPop.j0("继续用AI无绿幕");
                    tipPop.p0(new a());
                }
                LmZbActivity.this.D1.a0();
                LmZbActivity.this.C1 = false;
            }
            LmZbActivity.this.B1 = false;
            LmZbActivity.this.A1 = true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class t2 extends TypeToken<List<BgBean>> {
        public t2(LmZbActivity lmZbActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class t3 implements Runnable {
        public t3() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LmZbActivity lmZbActivity = LmZbActivity.this;
            LSOLayerTouchViewCustom lSOLayerTouchViewCustom = lmZbActivity.shootVideoCameraTouchView;
            if (lSOLayerTouchViewCustom != null) {
                lSOLayerTouchViewCustom.setDjwIsConnect(lmZbActivity.M);
                LmZbActivity.this.shootVideoCameraTouchView.a0();
            }
            if (LmZbActivity.this.S != null) {
                LmZbActivity.this.S.h0(LmZbActivity.this.M, LmZbActivity.this.L);
            }
            LmZbActivity.this.D0.Y0(false);
            if (LmZbActivity.this.u != null) {
                LmZbActivity.this.u.t0(false);
            }
            if (LmZbActivity.this.x != null) {
                LmZbActivity.this.R.K0();
            }
            if (LmZbActivity.this.x != null) {
                LmZbActivity.this.x.G0(false);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class u extends TypeToken<List<BgBean>> {
        public u(LmZbActivity lmZbActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class u0 implements Runnable {
        public u0(LmZbActivity lmZbActivity) {
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class u1 implements LSOLayerTouchViewCustom.p {
        public u1() {
        }

        @Override // com.luxin.yichuang.view.langsong.LSOLayerTouchViewCustom.p
        public void a(boolean z) {
            glide.t_.a.f.b("isShow:" + z);
            if (z) {
                glide.w_.a.m.b.f("人像已选中，您可以对人像进行拖动、缩放~");
            }
            glide.w_.a.m.a.f("testppp", "showCloseFrame");
        }

        @Override // com.luxin.yichuang.view.langsong.LSOLayerTouchViewCustom.p
        public void b(PendantCustomEntity pendantCustomEntity, boolean z) {
            if (pendantCustomEntity != null && z) {
                TextUtils.equals("T1", pendantCustomEntity.getTier());
            }
            glide.w_.a.m.a.f("testppp", "pendantShowFrame");
        }

        @Override // com.luxin.yichuang.view.langsong.LSOLayerTouchViewCustom.p
        public void c(glide.a_.c_.m1 m1Var, boolean z) {
            if (LmZbActivity.this.z0 != null && m1Var != null && LmZbActivity.this.z0.hashCode() == m1Var.hashCode()) {
                float O = LmZbActivity.this.z0.O();
                float P = LmZbActivity.this.z0.P();
                LmZbActivity lmZbActivity = LmZbActivity.this;
                lmZbActivity.viewCompareFrame.setTranslationX(O - lmZbActivity.j1);
                LmZbActivity lmZbActivity2 = LmZbActivity.this;
                lmZbActivity2.viewCompareFrame.setTranslationY(P - lmZbActivity2.k1);
                if (z) {
                    LmZbActivity.this.n.setDbPosX(O);
                    LmZbActivity.this.n.setDbPosY(P);
                    glide.w_.a.m.a.b("aaat", "对比模式保存数据:");
                }
                glide.w_.a.m.a.b("aaat", "comparisonLSOCamLayer.getPositionX():" + O);
                glide.w_.a.m.a.b("aaat", "comparisonLSOCamLayer.getPositionY():" + P);
            }
            if (LmZbActivity.this.x != null && m1Var != null && LmZbActivity.this.x.hashCode() == m1Var.hashCode() && glide.w_.a.m.i.a("djw_is_gl_set") && z) {
                LmZbActivity.this.D0.T0(LmZbActivity.this.x.I(), LmZbActivity.this.x.O(), LmZbActivity.this.x.P());
            }
        }

        @Override // com.luxin.yichuang.view.langsong.LSOLayerTouchViewCustom.p
        public void d(glide.a_.c_.m1 m1Var) {
            LmZbActivity.this.y = m1Var;
            if (LmZbActivity.this.y != null) {
                if (LmZbActivity.this.q1) {
                    LmZbActivity.this.y.B0(-90.0f);
                } else {
                    LmZbActivity.this.y.B0(0.0f);
                }
            }
            LmZbActivity.this.R.c1(m1Var);
            LmZbActivity.this.R.A1("", false);
        }

        @Override // com.luxin.yichuang.view.langsong.LSOLayerTouchViewCustom.p
        public void e(boolean z) {
            if (!z) {
                if (LmZbActivity.this.b0) {
                    LmZbActivity.this.b0 = false;
                    return;
                } else if (LmZbActivity.this.F1) {
                    LmZbActivity.this.l6(true);
                } else {
                    LmZbActivity.this.l6(false);
                }
            }
            glide.w_.a.m.a.f("testppp", "cameraLongPressed");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class u2 implements Runnable {
        public final /* synthetic */ BgBean a;

        public u2(BgBean bgBean) {
            this.a = bgBean;
        }

        @Override // java.lang.Runnable
        public void run() {
            glide.r_.a.m.d.e().j(LmZbActivity.this.g, LmZbActivity.this.i, LmZbActivity.this.h, this.a);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class u3 implements Runnable {
        public final /* synthetic */ int a;

        public u3(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (LmZbActivity.this.S != null) {
                LmZbActivity.this.S.h0(LmZbActivity.this.M, LmZbActivity.this.L);
            }
            LmZbActivity.this.L = this.a;
            if (LmZbActivity.this.u != null) {
                LmZbActivity.this.u.v0(LmZbActivity.this.L);
            }
            LmZbActivity.this.D0.a1(LmZbActivity.this.L);
            if (LmZbActivity.this.M) {
                if (LmZbActivity.this.n.getDjwSaveWidth() != 0.0f) {
                    LmZbActivity.this.R.R0(516);
                }
                if (LmZbActivity.this.n.getDjwSaveWidth2() != 0.0f) {
                    LmZbActivity.this.R.R0(515);
                }
                int i = LmZbActivity.this.L;
                if (i == 1) {
                    LmZbActivity.this.B4();
                    LmZbActivity.this.m5("100");
                } else if (i == 2) {
                    LmZbActivity.this.C4();
                    LmZbActivity.this.R.R0(501);
                    LmZbActivity.this.m5("101");
                } else {
                    if (i != 3) {
                        return;
                    }
                    LmZbActivity.this.C4();
                    LmZbActivity.this.R.R0(502);
                    LmZbActivity.this.m5("102");
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class v extends BasePopupWindow.d {
        public v() {
        }

        public void onDismiss() {
            LmZbActivity.this.E0 = false;
            glide.r_.a.n.d.d = false;
            if (!LmZbActivity.this.N0) {
                LmZbActivity.this.shootVideoCameraTouchView.setEditTier(false);
            }
            LmZbActivity.this.R.g1(false);
            LmZbActivity.this.shootVideoCameraTouchView.X();
            LmZbActivity.this.moveGroup.setShowFrame(false);
            LmZbActivity.this.m().removeCallbacks(LmZbActivity.this.H0);
            LmZbActivity.this.m().postDelayed(LmZbActivity.this.H0, 300L);
            LmZbActivity lmZbActivity = LmZbActivity.this;
            if (lmZbActivity.myImgVideoBannerView != null && lmZbActivity.n.isProductLoop()) {
                LmZbActivity.this.myImgVideoBannerView.k(true);
                LmZbActivity.this.myImgVideoBannerView.p();
            }
            LmZbActivity.this.J6();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class v0 implements d.i0 {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                LmZbActivity.this.y6();
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                LmZbActivity.this.d6("背景");
            }
        }

        public v0() {
        }

        @Override // glide.r_.a.g.d.i0
        public void a() {
            if (glide.r_.a.g.f.b) {
                LmZbActivity.this.runOnUiThread(new a());
            }
            if (LmZbActivity.this.X0) {
                LmZbActivity.this.X0 = false;
                LmZbActivity.this.runOnUiThread(new b());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class v1 implements glide.a_.c_.m0 {
        public v1() {
        }

        public void a(int i, int i2) {
            glide.w_.a.m.a.b("aaat", "分辨率更改：CameraSize:" + LmZbActivity.this.shootVideoCamera.getCameraSize());
            if (LmZbActivity.this.m != null) {
                LmZbActivity.this.m.k0(0, 90);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class v2 extends TypeToken<List<BgBean>> {
        public v2(LmZbActivity lmZbActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class v3 implements a.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {

            /* renamed from: com.luxin.yichuang.ui.act.LmZbActivity$v3$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0045a extends glide.g_.a.n.h.h<Bitmap> {
                public C0045a() {
                }

                /* renamed from: h, reason: merged with bridge method [inline-methods] */
                public void b(@NonNull Bitmap bitmap, @Nullable glide.g_.a.n.i.b<? super Bitmap> bVar) {
                    LmZbActivity.this.cropImageView.f();
                    LmZbActivity.this.cropImageView.setImageBitmap(bitmap);
                    LmZbActivity.this.Q5();
                    glide.w_.a.m.a.b("aaat", "onResourceReady:");
                    LmZbActivity.this.u.f();
                }
            }

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                LmZbActivity.this.llDjwCut.setVisibility(0);
                String str = CommonApp.e().getExternalFilesDir("djw_cut").getAbsolutePath() + File.separator + "cut.jpg";
                LmZbActivity lmZbActivity = LmZbActivity.this;
                lmZbActivity.l();
                glide.g_.a.e i = glide.g_.a.b.w(lmZbActivity).i();
                i.G0(str);
                i.i0(true).g(glide.g_.a.j.k.h.b).x0(new C0045a());
            }
        }

        public v3() {
        }

        @Override // glide.r_.a.i.d.a_.b
        public void a() {
            LmZbActivity.this.m().post(new a());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class w implements glide.a_.c_.x0 {
        public w() {
        }

        public void onResume() {
            glide.w_.a.m.a.b("aatt", "onResume-startCamera");
            LmZbActivity.this.t6();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class w0 implements b.InterfaceC0208b {
        public w0() {
        }

        @Override // glide.r_.a.q.v.a.b.InterfaceC0208b
        public void a(int i, String str) {
            LmZbActivity.this.startShootView.e(str);
            LmZbActivity.this.R.R0(LmZbActivity.this.startShootView.getCmd());
            LmZbActivity lmZbActivity = LmZbActivity.this;
            lmZbActivity.tvBtnText.setTextColor(lmZbActivity.getResources().getColor(2131099969));
            if (LmZbActivity.this.U0) {
                LmZbActivity.this.tvBtnText.setText("录屏");
            } else {
                LmZbActivity.this.tvBtnText.setText("拍摄");
            }
            if (i != 0) {
                return;
            }
            LmZbActivity.this.tvBtnText.setTextColor(Color.parseColor("#ffff4e4e"));
            LmZbActivity.this.tvBtnText.setText("拍照");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class w1 implements glide.a_.c_.q0 {
        public w1(LmZbActivity lmZbActivity) {
        }

        public void a(int i) {
            glide.t_.a.f.b("执行错误,错误码是:" + i);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class w2 implements RemoteControlPop.c {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                glide.r_.a.m.d.e().j(LmZbActivity.this.g, LmZbActivity.this.i, LmZbActivity.this.h, LmZbActivity.this.Y);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public b() {
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [android.content.Context, com.luxin.yichuang.ui.act.LmZbActivity, com.six.common.base.BaseActivity] */
            @Override // java.lang.Runnable
            public void run() {
                LmZbActivity.this.o();
                MyApp.q().x();
                var r1 = LmZbActivity.this;
                r1.l();
                new RemoteControlConnectPop(r1, 0, 0).a0();
            }
        }

        public w2() {
        }

        @Override // com.luxin.yichuang.pop.RemoteControlPop.c
        public void a() {
            ControllerService g = glide.r_.a.m.d.e().g();
            if (g != null && g.v() == 1 && g.x() == 3) {
                LmZbActivity.this.S.f();
                LmZbActivity.this.R.R0(929);
                LmZbActivity.this.C("正在断开，请稍后...");
                LmZbActivity.this.m().postDelayed(new b(), 400L);
            }
        }

        @Override // com.luxin.yichuang.pop.RemoteControlPop.c
        public void b(boolean z) {
            if (z) {
                glide.w_.a.m.d.a(new a());
                if (LmZbActivity.this.n.isOpenProduct()) {
                    LmZbActivity.this.R.R0(304);
                } else {
                    LmZbActivity.this.R.R0(305);
                }
                if (LmZbActivity.this.n.isOpenProductVolume()) {
                    LmZbActivity.this.R.R0(323);
                } else {
                    LmZbActivity.this.R.R0(324);
                }
                LmZbActivity.this.R.S0("k" + LmZbActivity.this.n.getProductVolume() + "");
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class w3 extends TimerTask {
        public w3() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            LmZbActivity.this.A5();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class x implements Runnable {
        public x() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LmZbActivity lmZbActivity = LmZbActivity.this;
            if (lmZbActivity.viewCompareFrame != null && lmZbActivity.n.isOpenCompare()) {
                LmZbActivity.this.r5();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class x0 implements View.OnClickListener {
        public x0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LmZbActivity.this.R.u0()) {
                glide.w_.a.m.b.f("正在加载关联素材，请稍后开始录制");
                return;
            }
            if (!LmZbActivity.this.t || !LmZbActivity.this.startShootView.isEnabled() || LmZbActivity.this.flCountdown.getVisibility() == 0 || LmZbActivity.this.f306f.isShowing()) {
                return;
            }
            LmZbActivity.this.startShootView.setEnabled(false);
            if (!LmZbActivity.this.startShootView.g()) {
                if (!LmZbActivity.this.U0) {
                    LmZbActivity.this.B6();
                    return;
                } else if (LmZbActivity.this.m0 == null || LmZbActivity.this.n0 == null) {
                    LmZbActivity.this.D5();
                    return;
                } else {
                    LmZbActivity.this.B6();
                    return;
                }
            }
            if (LmZbActivity.this.startShootView.i()) {
                LmZbActivity.this.B5();
                return;
            }
            if (!LmZbActivity.this.U0) {
                LmZbActivity.this.B6();
            } else if (LmZbActivity.this.m0 == null || LmZbActivity.this.n0 == null) {
                LmZbActivity.this.D5();
            } else {
                LmZbActivity.this.B6();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class x1 implements glide.a_.c_.r0 {
        public x1() {
        }

        public void a() {
            if (LmZbActivity.this.m != null) {
                LmZbActivity.this.m.n0();
            }
            if (LmZbActivity.this.W0 != null) {
                LmZbActivity.this.W0.l();
            }
            glide.w_.a.m.a.f("aaam", "onReleaseOnGPU:" + Thread.currentThread().getName());
            glide.w_.a.m.a.f("aaam", "AppToastUtils.isMainThread():" + glide.w_.a.m.b.d());
        }

        public int b(int i, int i2, int i3) {
            boolean o = LmZbActivity.this.D1 != null ? LmZbActivity.this.D1.o() : false;
            if (LmZbActivity.this.n.getZbType() == 3 && !LmZbActivity.this.p && LmZbActivity.this.C1 && !o && !LmZbActivity.this.R.w0()) {
                long currentTimeMillis = LmZbActivity.this.y1 != 0 ? System.currentTimeMillis() - LmZbActivity.this.y1 : 0L;
                LmZbActivity.this.y1 = System.currentTimeMillis();
                if (currentTimeMillis > 400) {
                    if (!LmZbActivity.this.B1) {
                        glide.w_.a.m.a.d("aaa", "开始统计间隔时间:" + System.currentTimeMillis());
                        LmZbActivity.this.z1.clear();
                        LmZbActivity.this.m().removeCallbacks(LmZbActivity.this.E1);
                        LmZbActivity.this.m().postDelayed(LmZbActivity.this.E1, 10000L);
                        LmZbActivity.this.B1 = true;
                    }
                    if (LmZbActivity.this.A1) {
                        glide.w_.a.m.a.d("aaa", "回调间隔：" + currentTimeMillis);
                        LmZbActivity.this.z1.add(Long.valueOf(currentTimeMillis));
                    }
                }
            }
            if (glide.w_.a.b.b.l) {
                if (LmZbActivity.this.m != null) {
                    return LmZbActivity.this.W0.k(LmZbActivity.this.m.o0(i, i2, i3), i2, i3);
                }
                return -1;
            }
            if (LmZbActivity.this.m == null) {
                return -1;
            }
            int k = LmZbActivity.this.W0.k(i, i2, i3);
            LmZbActivity.this.m.h0(k, i2, i3);
            return k;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class x2 implements glide.r_.a.f.e {
        public x2() {
        }

        @Override // glide.r_.a.f.e
        public void a(TemplateEntity templateEntity, int i) {
            LmZbActivity.this.z5(templateEntity, i);
        }

        @Override // glide.r_.a.f.e
        public void b(MaterialHotListBean.HotListBean hotListBean) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class x3 implements glide.a_.c_.i0 {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                LmZbActivity.this.k.k0();
            }
        }

        public x3() {
        }

        public void a() {
            if (LmZbActivity.this.s) {
                return;
            }
            glide.t_.a.f.b("onChanged");
            LmZbActivity.this.n.setIsFrontCamera(LmZbActivity.this.shootVideoCamera.isFrontCamera());
            LmZbActivity lmZbActivity = LmZbActivity.this;
            lmZbActivity.o = glide.w_.a.m.f.a(lmZbActivity.n);
            LmZbActivity.this.R.t0();
            LmZbActivity.this.y0 = null;
            LmZbActivity.this.r5();
            LmZbActivity.this.m().post(new a());
            LmZbActivity.this.s = true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class y implements Runnable {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<BgBean>> {
            public a(y yVar) {
            }
        }

        public y() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (LmZbActivity.this.g != null) {
                List list = (List) LmZbActivity.this.j.fromJson(LmZbActivity.this.g.getBgBeanJson(), new a(this).getType());
                if (LmZbActivity.this.h < list.size()) {
                    LmZbActivity lmZbActivity = LmZbActivity.this;
                    lmZbActivity.N5((BgBean) list.get(lmZbActivity.h));
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class y0 implements MyStartShootView.f {
        public y0(LmZbActivity lmZbActivity) {
        }

        @Override // com.luxin.yichuang.view.langsong.MyStartShootView.f
        public void onStart() {
        }

        @Override // com.luxin.yichuang.view.langsong.MyStartShootView.f
        public void onStop() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class y1 extends BasePopupWindow.d {
        public y1() {
        }

        public void onDismiss() {
            glide.r_.a.n.d.e = false;
            LmZbActivity.this.Q4(true);
            LmZbActivity.this.shootVideoCameraTouchView.W();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class y2 implements PmdPop.h {
        public y2() {
        }

        @Override // com.luxin.yichuang.pop.PmdPop.h
        public void a() {
            ZbSettingConfig zbSettingConfig = (ZbSettingConfig) glide.w_.a.m.f.b(LmZbActivity.this.o, ZbSettingConfig.class);
            if (LmZbActivity.this.n == null || zbSettingConfig == null) {
                return;
            }
            if (LmZbActivity.this.n.isFixed() != zbSettingConfig.isFixed()) {
                LmZbActivity.this.L6();
            }
            if (!LmZbActivity.this.n.getMarqueeTemplateContentJson().equals(zbSettingConfig.getMarqueeTemplateContentJson())) {
                LmZbActivity.this.L6();
            }
            if (!LmZbActivity.this.n.getMarqueeTextColor().equals(zbSettingConfig.getMarqueeTextColor())) {
                LmZbActivity.this.w0.d(LmZbActivity.this.n.getMarqueeTextColor());
                LmZbActivity.this.w0.notifyDataSetChanged();
                LmZbActivity.this.Y5();
            }
            if (!LmZbActivity.this.n.getMarqueeBgColor().equals(zbSettingConfig.getMarqueeBgColor())) {
                LmZbActivity.this.w0.c(LmZbActivity.this.n.getMarqueeBgColor());
                LmZbActivity.this.w0.notifyDataSetChanged();
                LmZbActivity.this.Y5();
            }
            if (LmZbActivity.this.n.getMarqueeTextSizeNum() != zbSettingConfig.getMarqueeTextSizeNum()) {
                LmZbActivity.this.w0.e(LmZbActivity.this.n.getMarqueeTextSizeNum());
                LmZbActivity.this.w0.notifyDataSetChanged();
                LmZbActivity.this.v6();
            }
            if (LmZbActivity.this.n.getTextSpeedNum() != zbSettingConfig.getTextSpeedNum()) {
                LmZbActivity lmZbActivity = LmZbActivity.this;
                lmZbActivity.M6(lmZbActivity.n.getTextSpeedNum());
            }
            if (LmZbActivity.this.n.getMarqueeBgAlphaNum() != zbSettingConfig.getMarqueeBgAlphaNum()) {
                LmZbActivity.this.w0.b(LmZbActivity.this.n.getMarqueeBgAlphaNum() / 100.0f);
                LmZbActivity.this.w0.notifyDataSetChanged();
                LmZbActivity.this.Y5();
            }
            if (LmZbActivity.this.n.isMarqueeBgAlpha() != zbSettingConfig.isMarqueeBgAlpha()) {
                if (LmZbActivity.this.n.isMarqueeBgAlpha()) {
                    LmZbActivity.this.w0.b(0.0f);
                } else {
                    LmZbActivity.this.w0.b(LmZbActivity.this.n.getMarqueeBgAlphaNum() / 100.0f);
                }
                LmZbActivity.this.w0.notifyDataSetChanged();
                LmZbActivity.this.Y5();
            }
            if (LmZbActivity.this.n.isMarqueeIsOpen() != zbSettingConfig.isMarqueeIsOpen()) {
                if (LmZbActivity.this.n.isMarqueeIsOpen()) {
                    LmZbActivity.this.flMarquee.setVisibility(0);
                    if (LmZbActivity.this.rvMarquee.getWidth() == 0) {
                        LmZbActivity.this.v6();
                    }
                } else {
                    LmZbActivity.this.flMarquee.setVisibility(8);
                }
            }
            LmZbActivity lmZbActivity2 = LmZbActivity.this;
            lmZbActivity2.o = glide.w_.a.m.f.a(lmZbActivity2.n);
        }

        @Override // com.luxin.yichuang.pop.PmdPop.h
        public void b() {
            LmZbActivity.this.flMarquee.d();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class y3 implements glide.r_.a.f.b {
        public y3() {
        }

        @Override // glide.r_.a.f.b
        public void a(boolean z) {
            if (LmZbActivity.this.flMarquee == null) {
                return;
            }
            if (!glide.w_.a.b.b.A()) {
                glide.w_.a.m.i.k("key_one_vip_close_marquee", 0);
                LmZbActivity.this.n.setMarqueeIsOpen(true);
                LmZbActivity.this.l.y0(LmZbActivity.this.n);
                LmZbActivity.this.flMarquee.setVisibility(0);
                return;
            }
            if (glide.w_.a.m.i.d("key_one_vip_close_marquee", 0) <= 0) {
                LmZbActivity.this.n.setMarqueeIsOpen(false);
                LmZbActivity.this.l.y0(LmZbActivity.this.n);
                glide.w_.a.m.i.k("key_one_vip_close_marquee", 1);
            }
            if (LmZbActivity.this.n.isMarqueeIsOpen()) {
                LmZbActivity.this.flMarquee.setVisibility(0);
            } else {
                LmZbActivity.this.flMarquee.setVisibility(8);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class z implements glide.w_.a.i.b.a {
        public z() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            LmZbActivity.this.startShootView.setEnabled(true);
            LmZbActivity.this.R.R0(808);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class z0 implements Animation.AnimationListener {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements glide.a_.c_.u0 {
            public a() {
            }

            public void a(long j) {
            }

            public void b(String str) {
                glide.w_.a.m.a.b("aaat", "s:" + str);
                LmZbActivity.this.T0.b(str);
            }

            public void onError(String str) {
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b extends CountDownTimer {

            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class a implements Runnable {
                public a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    MyStartShootView myStartShootView = LmZbActivity.this.startShootView;
                    if (myStartShootView != null && myStartShootView.i()) {
                        LmZbActivity.this.B5();
                    }
                }
            }

            public b(long j, long j2) {
                super(j, j2);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                LmZbActivity.this.s4();
                LmZbActivity.this.m().postDelayed(new a(), 500L);
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j) {
                String j2 = glide.w_.a.m.j.j(System.currentTimeMillis() - LmZbActivity.this.p0);
                if (LmZbActivity.this.tv_record_time == null || TextUtils.isEmpty(j2)) {
                    return;
                }
                LmZbActivity.this.tv_record_time.setText(j2);
            }
        }

        public z0() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            LmZbActivity.this.tvCountdown.setText("0");
            LmZbActivity.this.flCountdown.setVisibility(8);
            if (LmZbActivity.this.llToolbar.getVisibility() == 0 || LmZbActivity.this.llLeftTool.getVisibility() == 0) {
                LmZbActivity.this.tv_record_time.setVisibility(0);
            }
            LmZbActivity.this.tvBtnText.setText("结束");
            glide.w_.a.m.a.b("ddd", "开始录制");
            if (glide.w_.a.m.e.v(LmZbActivity.this.Y.getBgPath()) && LmZbActivity.this.shootVideoCamera.getMediaPlayer() != null) {
                LmZbActivity.this.shootVideoCamera.getMediaPlayer().start();
            }
            q.a.a.c.c().l(new glide.r_.a.d.w0(7));
            glide.r_.a.g.f.c = true;
            LmZbActivity.this.R.J0();
            if (!LmZbActivity.this.U0) {
                glide.r_.a.p.r.s().G();
                glide.r_.a.p.r.s().H(true);
                LmZbActivity.this.tv_record_time.setVisibility(0);
                LmZbActivity.this.startShootView.setStartRecord(true);
                LmZbActivity.this.shootVideoCamera.startRecord(true, new a());
            } else if (LmZbActivity.this.o0 != null) {
                LmZbActivity.this.o0.g();
                LmZbActivity.this.startShootView.setStartRecord(true);
            }
            LmZbActivity.this.s4();
            LmZbActivity.this.p0 = System.currentTimeMillis();
            LmZbActivity.this.l0 = new b(LmZbActivity.this.startShootView.getRecordTime() * 1000, 1000L);
            LmZbActivity.this.l0.start();
            LmZbActivity.this.startShootView.setEnabled(true);
            LmZbActivity.this.R.R0(807);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class z1 implements Camera.PreviewCallback {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (LmZbActivity.this.n.isFrontCamera()) {
                    if (LmZbActivity.this.n.getMirrorMap().get(LmZbActivity.this.n.getCameraName()).booleanValue()) {
                        LmZbActivity.this.z0.q0(false, false);
                        return;
                    } else {
                        LmZbActivity.this.z0.q0(true, false);
                        return;
                    }
                }
                if (LmZbActivity.this.n.getMirrorMap().get(LmZbActivity.this.n.getCameraName()).booleanValue()) {
                    LmZbActivity.this.z0.q0(true, false);
                } else {
                    LmZbActivity.this.z0.q0(false, false);
                }
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements glide.a_.c_.y0 {
            public b(z1 z1Var) {
            }

            public void a(glide.a_.c_.m1 m1Var, int i, int i2) {
            }

            public void onError(String str) {
            }
        }

        public z1(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        @Override // android.hardware.Camera.PreviewCallback
        public void onPreviewFrame(byte[] bArr, Camera camera) {
            if (LmZbActivity.this.n.isOpenCompare()) {
                int i = !LmZbActivity.this.n.isFrontCamera() ? 90 : 270;
                if (LmZbActivity.this.z0 != null) {
                    if (!LmZbActivity.this.C0) {
                        LmZbActivity.this.C0 = true;
                        glide.w_.a.m.a.b("aaat", "设置镜像");
                        LmZbActivity.this.m().postDelayed(new a(), 260L);
                    }
                    LmZbActivity.this.z0.K0(bArr, this.a, this.b, i, new b(this));
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class z2 implements BeautyPop.f {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public final /* synthetic */ String a;
            public final /* synthetic */ boolean b;
            public final /* synthetic */ String c;
            public final /* synthetic */ int d;

            /* renamed from: com.luxin.yichuang.ui.act.LmZbActivity$z2$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0046a extends TypeToken<List<BgBean>> {
                public C0046a(a aVar) {
                }
            }

            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class b implements Runnable {

                /* renamed from: com.luxin.yichuang.ui.act.LmZbActivity$z2$a$b$a, reason: collision with other inner class name */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
                public class RunnableC0047a implements Runnable {

                    /* renamed from: com.luxin.yichuang.ui.act.LmZbActivity$z2$a$b$a$a, reason: collision with other inner class name */
                    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
                    public class C0048a implements z.g {

                        /* renamed from: com.luxin.yichuang.ui.act.LmZbActivity$z2$a$b$a$a$a, reason: collision with other inner class name */
                        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
                        public class C0049a extends TypeToken<List<BgBean>> {
                            public C0049a(C0048a c0048a) {
                            }
                        }

                        public C0048a() {
                        }

                        @Override // glide.r_.a.p.z.g
                        public void a(String str) {
                            LmZbActivity.this.theThemeSelectedView.k();
                        }

                        @Override // glide.r_.a.p.z.g
                        public void onSuccess(String str) {
                            glide.w_.a.m.e.e(a.this.c);
                            glide.w_.a.m.a.b("aaax", "thumbnailUrl:" + str);
                            TemplateEntity B = glide.r_.a.n.g.s.i().B(LmZbActivity.this.g.getId());
                            List list = (List) glide.w_.a.m.f.c().fromJson(B.getBgBeanJson(), new C0049a(this).getType());
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                ((BgBean) it.next()).setBgThumbnailUrl(str);
                            }
                            B.setTemplateThumbnailUrl(str);
                            LmZbActivity.this.i.clear();
                            LmZbActivity.this.i.addAll(list);
                            B.setBgBeanJson(glide.w_.a.m.f.a(list));
                            glide.r_.a.n.g.s.i().H(B);
                            LmZbActivity.this.g = B;
                            LmZbActivity lmZbActivity = LmZbActivity.this;
                            lmZbActivity.Y = (BgBean) list.get(lmZbActivity.h);
                            LmZbActivity.this.theThemeSelectedView.k();
                        }
                    }

                    public RunnableC0047a() {
                    }

                    /* JADX WARN: Type inference failed for: r0v6, types: [android.content.Context, com.luxin.yichuang.ui.act.LmZbActivity, com.six.common.base.BaseActivity] */
                    @Override // java.lang.Runnable
                    public void run() {
                        a aVar = a.this;
                        if (aVar.d != 4) {
                            LmZbActivity.this.theThemeSelectedView.k();
                            return;
                        }
                        var r0 = LmZbActivity.this;
                        r0.l();
                        glide.r_.a.p.z.b(r0, a.this.c, new C0048a());
                    }
                }

                public b() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    LmZbActivity.this.R.R0(927);
                    LmZbActivity.this.R.U0("截屏成功，并设置完成");
                    LmZbActivity lmZbActivity = LmZbActivity.this;
                    if (lmZbActivity.pendantView != null) {
                        lmZbActivity.c6(lmZbActivity.g, LmZbActivity.this.h);
                    }
                    LmZbActivity.this.m().postDelayed(new RunnableC0047a(), 420L);
                }
            }

            public a(String str, boolean z, String str2, int i) {
                this.a = str;
                this.b = z;
                this.c = str2;
                this.d = i;
            }

            /* JADX WARN: Type inference failed for: r0v23, types: [android.content.Context, com.luxin.yichuang.ui.act.LmZbActivity, com.six.common.base.BaseActivity] */
            @Override // java.lang.Runnable
            public void run() {
                if (glide.w_.a.m.e.r(this.a)) {
                    var r0 = LmZbActivity.this;
                    r0.l();
                    glide.w_.a.m.e.B(r0, this.a);
                }
                if (this.b) {
                    LmZbActivity.this.i1.h0(this.c, true);
                    return;
                }
                TemplateEntity B = glide.r_.a.n.g.s.i().B(LmZbActivity.this.g.getId());
                List<BgBean> list = (List) glide.w_.a.m.f.c().fromJson(B.getBgBeanJson(), new C0046a(this).getType());
                int i = this.d;
                if (i == 1) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        BgBean bgBean = (BgBean) it.next();
                        if (TextUtils.equals(LmZbActivity.this.Y.getBgName(), LmZbActivity.this.Y.getBgName()) && bgBean.getCreteTime() == LmZbActivity.this.Y.getCreteTime()) {
                            bgBean.setBgPath(this.c);
                            bgBean.setBgThumbnailUrl("");
                            break;
                        }
                    }
                } else if (i == 2) {
                    BgBean bgBean2 = null;
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        BgBean bgBean3 = (BgBean) it2.next();
                        if (TextUtils.equals(bgBean3.getBgName(), LmZbActivity.this.Y.getBgName()) && bgBean3.getCreteTime() == LmZbActivity.this.Y.getCreteTime()) {
                            bgBean2 = (BgBean) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.a(bgBean3), BgBean.class);
                            bgBean2.setBgPath(this.c);
                            break;
                        }
                    }
                    if (bgBean2 != null) {
                        bgBean2.setCreteTime(System.currentTimeMillis());
                        LmZbActivity.this.p4(bgBean2);
                        bgBean2.setBgThumbnailUrl("");
                        list.add(bgBean2);
                        LmZbActivity.this.h = list.size() - 1;
                    }
                    LmZbActivity lmZbActivity = LmZbActivity.this;
                    lmZbActivity.K5(lmZbActivity.g.getId().longValue(), LmZbActivity.this.h);
                } else if (i == 3) {
                    BgBean bgBean4 = new BgBean();
                    bgBean4.setUpdGjAutoShow(2);
                    bgBean4.setBgOrder(1);
                    LmZbActivity.this.p4(bgBean4);
                    bgBean4.setBgPath(this.c);
                    bgBean4.setCreteTime(System.currentTimeMillis());
                    bgBean4.setPromptContent(glide.w_.a.b.a.u);
                    list.add(bgBean4);
                    LmZbActivity.this.h = list.size() - 1;
                    LmZbActivity lmZbActivity2 = LmZbActivity.this;
                    lmZbActivity2.K5(lmZbActivity2.g.getId().longValue(), LmZbActivity.this.h);
                } else if (i == 4) {
                    File externalFilesDir = CommonApp.e().getExternalFilesDir("material");
                    long currentTimeMillis = System.currentTimeMillis();
                    String[] split = this.c.split("\\.");
                    String str = split[split.length - 1];
                    StringBuilder sb = new StringBuilder();
                    sb.append(externalFilesDir);
                    String str2 = File.separator;
                    sb.append(str2);
                    sb.append("jie_ping");
                    sb.append(str2);
                    sb.append(currentTimeMillis);
                    sb.append(".");
                    sb.append(str);
                    String sb2 = sb.toString();
                    glide.w_.a.m.e.x(new File(this.c), new File(sb2));
                    glide.w_.a.m.a.b("aaax", "截屏替换所有场景_newBgSavePath：" + sb2);
                    for (BgBean bgBean5 : list) {
                        bgBean5.setBgPath(sb2);
                        bgBean5.setBgThumbnailUrl("");
                    }
                    B.setTemplateThumbnailUrl("");
                }
                LmZbActivity.this.i.clear();
                LmZbActivity.this.i.addAll(list);
                if (LmZbActivity.this.h == 0) {
                    B.setTemplateThumbnailUrl("");
                }
                B.setBgBeanJson(glide.w_.a.m.f.a(list));
                glide.r_.a.n.g.s.i().H(B);
                LmZbActivity.this.g = B;
                LmZbActivity lmZbActivity3 = LmZbActivity.this;
                lmZbActivity3.Y = (BgBean) list.get(lmZbActivity3.h);
                if (LmZbActivity.this.D0 != null) {
                    LmZbActivity.this.D0.S0();
                    LmZbActivity.this.D0.l1(LmZbActivity.this.g, LmZbActivity.this.h, LmZbActivity.this.n.isOpenProduct(), LmZbActivity.this.myImgVideoBannerView.getCurrentItem());
                }
                LmZbActivity.this.m().postDelayed(new b(), 50L);
            }
        }

        public z2() {
        }

        @Override // com.luxin.yichuang.pop.BeautyPop.f
        public void a(String str, String str2, boolean z, int i) {
            LmZbActivity.this.m().post(new a(str2, z, str, i));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class z3 extends TypeToken<List<BgBean>> {
        public z3(LmZbActivity lmZbActivity) {
        }
    }

    public LmZbActivity() {
        V2TXLiveDef.V2TXLiveVideoResolution v2TXLiveVideoResolution = V2TXLiveDef.V2TXLiveVideoResolution.V2TXLiveVideoResolution960x540;
        this.U = v2TXLiveVideoResolution;
        V2TXLiveDef.V2TXLiveAudioQuality v2TXLiveAudioQuality = V2TXLiveDef.V2TXLiveAudioQuality.V2TXLiveAudioQualityDefault;
        new V2TXLiveDef.V2TXLiveVideoEncoderParam(v2TXLiveVideoResolution);
        this.Z = 0;
        this.b0 = true;
        this.h0 = 3;
        this.i0 = 3;
        this.s0 = new ArrayList();
        this.I0 = true;
        this.J0 = new ArrayList();
        this.L0 = "";
        this.l1 = "无";
        this.m1 = true;
        this.r1 = -1;
        this.v1 = false;
        this.y1 = 0L;
        this.z1 = new ArrayList();
        this.A1 = true;
        this.C1 = true;
        this.E1 = new t1();
        this.F1 = true;
        this.I1 = new ArrayList();
        this.J1 = new i2();
        this.L1 = false;
        this.O1 = false;
        this.P1 = 0.0f;
        this.Q1 = 0.0f;
        this.R1 = false;
        this.S1 = 0.0f;
        this.T1 = 0.0f;
        this.U1 = true;
        this.V1 = 0;
        this.W1 = 5;
    }

    public static /* synthetic */ int P1(LmZbActivity lmZbActivity) {
        int i4 = lmZbActivity.W1;
        lmZbActivity.W1 = i4 - 1;
        return i4;
    }

    public static /* synthetic */ int S1(LmZbActivity lmZbActivity) {
        int i4 = lmZbActivity.V1;
        lmZbActivity.V1 = i4 + 1;
        return i4;
    }

    public static /* synthetic */ int X2(LmZbActivity lmZbActivity) {
        int i4 = lmZbActivity.i0;
        lmZbActivity.i0 = i4 - 1;
        return i4;
    }

    public static boolean d5(String str) {
        return Pattern.compile("[0-9]*").matcher(str).matches();
    }

    public static void m6(Context context) {
        if (Build.VERSION.SDK_INT < 23) {
            glide.w_.a.m.b.f("该功能最低支持安卓6.0，当前手机版本过底，请更换手机进行直播或者录制");
        } else {
            context.startActivity(new Intent(context, (Class<?>) LmZbActivity.class));
        }
    }

    public static void n6(Context context) {
        if (Build.VERSION.SDK_INT < 23) {
            glide.w_.a.m.b.f("该功能最低支持安卓6.0，当前手机版本过底，请更换手机进行直播或者录制");
            return;
        }
        Intent intent = new Intent(context, (Class<?>) LmZbActivity.class);
        intent.putExtra("isStartDjw", true);
        context.startActivity(intent);
    }

    public static void o6(Context context) {
        if (Build.VERSION.SDK_INT < 23) {
            glide.w_.a.m.b.f("该功能最低支持安卓6.0，当前手机版本过底，请更换手机进行直播或者录制");
            return;
        }
        Intent intent = new Intent(context, (Class<?>) LmZbActivity.class);
        intent.putExtra("isRecord", true);
        context.startActivity(intent);
    }

    public static void p6(Context context, int i4) {
        if (Build.VERSION.SDK_INT < 23) {
            glide.w_.a.m.b.f("该功能最低支持安卓6.0，当前手机版本过底，请更换手机进行直播或者录制");
            return;
        }
        Intent intent = new Intent(context, (Class<?>) LmZbActivity.class);
        intent.putExtra("isRecord", true);
        intent.putExtra("isRecordShowTcq", true);
        intent.putExtra("tcId", i4);
        context.startActivity(intent);
    }

    public static void q6(Context context) {
        if (Build.VERSION.SDK_INT < 23) {
            glide.w_.a.m.b.f("该功能最低支持安卓6.0，当前手机版本过底，请更换手机进行直播或者录制");
            return;
        }
        Intent intent = new Intent(context, (Class<?>) LmZbActivity.class);
        intent.putExtra("showGjPop", true);
        context.startActivity(intent);
    }

    public static void r6(Context context) {
        if (Build.VERSION.SDK_INT < 23) {
            glide.w_.a.m.b.f("该功能最低支持安卓6.0，当前手机版本过底，请更换手机进行直播或者录制");
            return;
        }
        Intent intent = new Intent(context, (Class<?>) LmZbActivity.class);
        intent.putExtra("isStartController", true);
        context.startActivity(intent);
    }

    public static void s6(Context context) {
        if (Build.VERSION.SDK_INT < 23) {
            glide.w_.a.m.b.f("该功能最低支持安卓6.0，当前手机版本过底，请更换手机进行直播或者录制");
            return;
        }
        Intent intent = new Intent(context, (Class<?>) LmZbActivity.class);
        intent.putExtra("isShowEdit", true);
        context.startActivity(intent);
    }

    public final void A4() {
        int i4 = this.L;
        if (i4 == 1) {
            this.R.R0(500);
            m5("100");
        } else if (i4 == 2) {
            this.R.R0(501);
            m5("101");
        } else if (i4 == 3) {
            this.R.R0(502);
            m5("102");
        }
        if (this.x != null) {
            n5("007", glide.w_.a.b.b.i());
            m5("taiBenId" + glide.w_.a.m.i.d("taiben_recently_edit_id", 1));
            m5(this.J ? "103" : "104");
            n5("513", String.valueOf(this.n.getDjwKtStrength()));
            n5("514", String.valueOf(this.n.getDjwLmLatitude()));
            n5("517", String.valueOf(this.n.getDjwLanMuKtStrength()));
            n5("518", String.valueOf(this.n.getDjwLanMuLatitude()));
            n5("519", String.valueOf(this.n.getDjwHmStrength()));
            n5("520", String.valueOf(this.n.getDjwHmLatitude()));
            if (glide.w_.a.m.i.a("djw_is_gl_set")) {
                this.E = this.Y.getDjwKtMode();
            }
            T5();
        }
    }

    public final void A5() {
        if (this.w != null) {
            byte[] bArr = null;
            if (this.T) {
                return;
            }
            if (this.N.size() > 0) {
                bArr = this.N.get(0);
                this.N.remove(0);
            }
            if (bArr != null) {
                this.w.g(bArr);
                if (bArr.length > 65000) {
                    glide.w_.a.m.a.b("aaav", "收到inputData.length>65000：" + bArr.length);
                }
            }
        }
    }

    public final void A6() {
        if (!this.startShootView.g()) {
            this.tvCountdown.setText("0");
            this.flCountdown.setVisibility(8);
            m().post(new f1());
            return;
        }
        glide.r_.a.g.f.b = true;
        this.tvCountdown.setTextSize(46.0f);
        this.tvCountdown.setText("正在布置场景");
        this.M0.A3(this.g, this.Y, this.h);
        u4();
        if (this.n.isRxWzFollow() && this.Y.getRxDelayShowTime() > 0) {
            this.shootVideoCamera.getCameraLayer().y0(0.0f);
            if (this.R.l0() != null) {
                this.R.l0().y0(0.0f);
            }
        }
        this.R.Y(new e1());
        this.startShootView.j();
    }

    public final void B4() {
        glide.a_.c_.m1 m1Var = this.x;
        if (m1Var != null) {
            m1Var.G0(false);
            this.shootVideoCameraTouchView.a0();
        }
        this.R.R0(500);
    }

    public final void B5() {
        glide.r_.a.g.f.b = false;
        glide.r_.a.g.f.c = false;
        this.startShootView.setStartRecord(false);
        this.startShootView.l();
        if (this.U0) {
            this.tvBtnText.setText("录屏");
        } else {
            this.tvBtnText.setText("拍摄");
        }
        if (this.U0) {
            RecordScreenService recordScreenService = this.o0;
            if (recordScreenService != null) {
                recordScreenService.j();
                B();
                m().postDelayed(new j1(), 1200L);
            }
        } else {
            this.shootVideoCamera.stopRecord();
            this.T0.c();
            B();
            m().postDelayed(new i1(), 800L);
        }
        if (!(this.llToolbar.getVisibility() == 0 || this.llLeftTool.getVisibility() == 0)) {
            Q4(false);
        }
        this.rlBottomTool.setVisibility(0);
        this.tv_record_time.setText("00:00");
        this.tv_record_time.setVisibility(8);
        this.shootTabView.setVisibility(0);
        s4();
        this.startShootView.setEnabled(true);
        this.R.R0(808);
        this.startShootView.setRecordNoTip(false);
    }

    public final void B6() {
        if (glide.r_.a.p.r.s().D() && !glide.r_.a.p.r.s().B()) {
            glide.r_.a.p.r.s().F();
            this.startShootView.setEnabled(true);
            return;
        }
        if (this.T0 == null) {
            this.T0 = new glide.r_.a.k.i();
        }
        int d5 = glide.w_.a.m.i.d("shoot_gesture_num", 0);
        if (d5 >= 3) {
            z6();
            return;
        }
        glide.w_.a.m.i.k("shoot_gesture_num", d5 + 1);
        if (this.llToolbar.getVisibility() == 0 || this.llLeftTool.getVisibility() == 0) {
            Q4(false);
        }
        this.llShootGesture.setVisibility(0);
        glide.w_.a.m.a.b("aaat", "开始");
        s4();
        c1 c1Var = new c1(4000L, 1000L, new int[]{4});
        this.k0 = c1Var;
        c1Var.start();
    }

    public final void C4() {
        glide.a_.c_.m1 m1Var = this.x;
        if (m1Var != null) {
            m1Var.G0(true);
            this.shootVideoCameraTouchView.a0();
            this.R.K0();
        }
    }

    public void C5() {
        TemplateEntity B = glide.r_.a.n.g.s.i().B(this.g.getId());
        List list = (List) glide.w_.a.m.f.c().fromJson(B.getBgBeanJson(), new m0(this).getType());
        this.g = B;
        BgBean bgBean = (BgBean) list.get(this.h);
        this.Y = bgBean;
        if (bgBean.getRelevancePendantBeanList() == null) {
            glide.w_.a.m.a.f("testxxx", "refreshBgBean:当前挂件数量" + this.Y.getRelevancePendantBeanList());
            return;
        }
        glide.w_.a.m.a.f("testxxx", "refreshBgBean:当前挂件数量" + this.Y.getRelevancePendantBeanList().size());
    }

    public void C6(String str, long j4, int i4, boolean z4) {
        boolean z5;
        if (!z4) {
            u4();
        }
        if (this.E0 && !TextUtils.isEmpty(glide.r_.a.n.d.f375f) && glide.r_.a.n.d.f375f.equals("P")) {
            this.shootVideoCameraTouchView.setShowFrame(false);
        }
        float centerX = this.Y.getCenterX();
        float centerY = this.Y.getCenterY();
        float layerWidth = this.Y.getLayerWidth();
        float layerHeight = this.Y.getLayerHeight();
        float centerX2 = this.Y.getCenterX2();
        float centerY2 = this.Y.getCenterY2();
        float layerWidth2 = this.Y.getLayerWidth2();
        float layerHeight2 = this.Y.getLayerHeight2();
        if (glide.r_.a.g.a.a) {
            z5 = true;
        } else {
            float y4 = glide.w_.a.m.c.y();
            float x4 = glide.w_.a.m.c.x();
            List<Float> c5 = glide.r_.a.g.a.c(y4, x4, glide.r_.a.g.a.c, glide.r_.a.g.a.d, centerX, centerY, true);
            centerX = c5.get(1).floatValue();
            centerY = c5.get(2).floatValue();
            layerWidth *= c5.get(0).floatValue();
            layerHeight *= c5.get(0).floatValue();
            z5 = true;
            List<Float> c6 = glide.r_.a.g.a.c(y4, x4, glide.r_.a.g.a.c, glide.r_.a.g.a.d, centerX2, centerY2, true);
            centerX2 = c6.get(1).floatValue();
            centerY2 = c6.get(2).floatValue();
            layerWidth2 *= c6.get(0).floatValue();
            layerHeight2 *= c6.get(0).floatValue();
        }
        float f5 = layerWidth;
        float f6 = centerX;
        float f7 = centerY;
        float f8 = layerHeight;
        float f9 = layerWidth2;
        float f10 = layerHeight2;
        if (str.equals("skip_location_1")) {
            this.J0.add(glide.r_.a.p.x.m(j4, this.shootVideoCamera.getCameraLayer(), this.shootVideoCamera.getCameraLayer().I(), this.shootVideoCamera.getCameraLayer().H(), this.shootVideoCamera.getCameraLayer().O(), this.shootVideoCamera.getCameraLayer().P(), f5, f8, f6, f7, new h0()));
            return;
        }
        if (str.equals("skip_location_2")) {
            this.J0.add(glide.r_.a.p.x.m(j4, this.shootVideoCamera.getCameraLayer(), this.shootVideoCamera.getCameraLayer().I(), this.shootVideoCamera.getCameraLayer().H(), this.shootVideoCamera.getCameraLayer().O(), this.shootVideoCamera.getCameraLayer().P(), f9, f10, centerX2, centerY2, new i0()));
        } else if (!str.equals("move_and_scale")) {
            this.J0.add(glide.r_.a.p.x.A(str, j4, this.shootVideoCamera.getCameraLayer(), new j0(), this.shootVideoCamera.getCameraLayer().O(), this.shootVideoCamera.getCameraLayer().P(), true));
        } else if (this.E0 && !TextUtils.isEmpty(glide.r_.a.n.d.f375f) && glide.r_.a.n.d.f375f.equals("P")) {
            this.shootVideoCameraTouchView.setShowFrame(z5);
        }
    }

    public final void D4(int i4) {
        if (i4 != 1) {
            if ((i4 == 2 || i4 == 0) && this.M && this.L != 1) {
                W5(1);
                return;
            }
            return;
        }
        if (this.M && this.L == 1) {
            int i5 = this.N1;
            if (i5 == 0) {
                W5(3);
            } else {
                W5(i5);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D5() {
        MediaProjectionManager mediaProjectionManager = (MediaProjectionManager) getSystemService("media_projection");
        startActivityForResult(mediaProjectionManager != null ? mediaProjectionManager.createScreenCaptureIntent() : null, 102);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D6(int i4) {
        if (i4 == -1) {
            if (glide.r_.a.p.p.m().o()) {
                glide.r_.a.p.p.m().s();
                return;
            }
            glide.r_.a.p.f0 c5 = glide.r_.a.p.f0.c();
            c5.e(new a1(this));
            l();
            c5.g(this);
            return;
        }
        if (glide.r_.a.p.r.s().C()) {
            glide.r_.a.p.r.s().I();
            return;
        }
        glide.r_.a.p.f0 c6 = glide.r_.a.p.f0.c();
        c6.e(new b1(this, i4));
        l();
        c6.g(this);
    }

    public void E4() {
        this.lsoLayerProstectArea.setVisibility(0);
        this.n.setEditLSOProtectArea(false);
    }

    public void E5(boolean z4, int i4) {
        F5(false, z4, i4);
    }

    public final void E6() {
        RecordScreenService recordScreenService = this.o0;
        if (recordScreenService != null) {
            recordScreenService.g();
            this.ivZbLz.setImageResource(R.drawable.icon_zb_lz_start);
            this.ivZbLz2.setImageResource(R.drawable.icon_zb_lz_start);
            this.h1 = true;
            s4();
            this.M1 = 0L;
            this.R.S0("M1_0");
            b3 b3Var = new b3(18000000L, 1000L, 18000000L);
            this.l0 = b3Var;
            b3Var.start();
        }
    }

    public final void F4(int i4, String str) {
        if (i4 == 3) {
            this.gameChildHeightView.setVisibility(0);
            if (TextUtils.isEmpty(str)) {
                this.gameChildHeightView.f("175165");
            }
            String f5 = this.gameChildHeightView.f(str);
            if (TextUtils.isEmpty(f5)) {
                return;
            }
            this.R.U0(f5);
            return;
        }
        if (i4 == 4) {
            this.gamePhoneView.setVisibility(0);
            if (TextUtils.isEmpty(str)) {
                this.gamePhoneView.f("6688");
            }
            String f6 = this.gamePhoneView.f(str);
            if (TextUtils.isEmpty(f6)) {
                return;
            }
            this.R.U0(f6);
            return;
        }
        if (i4 == 5) {
            this.gameOneGoldView.setVisibility(0);
            String h4 = this.gameOneGoldView.h(str);
            if (TextUtils.isEmpty(h4)) {
                return;
            }
            this.R.U0(h4);
        }
    }

    public void F5(boolean z4, boolean z5, int i4) {
        LSOSegmentLiveTest lSOSegmentLiveTest;
        if (!glide.w_.a.b.b.z()) {
            if (z4) {
                this.R.U0("保存人像位置限时体验已到期！请先在直播端开通VIP！");
                return;
            } else {
                glide.r_.a.g.e.n("人像体验");
                return;
            }
        }
        if (this.g == null || this.Y == null || (lSOSegmentLiveTest = this.shootVideoCamera) == null || lSOSegmentLiveTest.getCameraLayer() == null) {
            return;
        }
        glide.a_.c_.m1 cameraLayer = this.shootVideoCamera.getCameraLayer();
        TemplateEntity B = glide.r_.a.n.g.s.i().B(this.g.getId());
        if (B == null) {
            return;
        }
        List list = (List) this.j.fromJson(B.getBgBeanJson(), new t2(this).getType());
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            BgBean bgBean = (BgBean) it.next();
            if (bgBean.getBgPath().equals(this.Y.getBgPath()) && bgBean.getCreteTime() == this.Y.getCreteTime()) {
                if (i4 == 1) {
                    boolean z6 = (bgBean.getLayerWidth() == 0.0f || bgBean.getLayerHeight() == 0.0f) ? false : true;
                    float O = cameraLayer.O();
                    float P = cameraLayer.P();
                    float I = cameraLayer.I();
                    float H = cameraLayer.H();
                    if (!glide.r_.a.g.a.a) {
                        List<Float> b5 = glide.r_.a.g.a.b(glide.w_.a.m.c.y(), glide.r_.a.g.a.b, glide.r_.a.g.a.c, glide.r_.a.g.a.d, O, P);
                        O = b5.get(1).floatValue();
                        P = b5.get(2).floatValue();
                        I *= b5.get(0).floatValue();
                        H *= b5.get(0).floatValue();
                    }
                    bgBean.setLayerWidth(I);
                    bgBean.setLayerHeight(H);
                    bgBean.setCenterX(O);
                    bgBean.setCenterY(P);
                    bgBean.setRxRotation(cameraLayer.Q());
                    if (z5) {
                        this.R.U0(z6 ? "进场位置已重新保存生效" : "人像在本场景的进场位置已保存生效");
                    } else {
                        bgBean.setLayerWidth(0.0f);
                        bgBean.setLayerHeight(0.0f);
                        bgBean.setCenterX(0.0f);
                        bgBean.setCenterY(0.0f);
                        bgBean.setRxRotation(0.0f);
                        this.R.U0("进场位置已取消");
                        if (!z4) {
                            glide.w_.a.m.b.e("进场位置已取消");
                        }
                    }
                } else {
                    boolean z7 = (bgBean.getLayerWidth2() == 0.0f || bgBean.getLayerHeight2() == 0.0f) ? false : true;
                    float O2 = cameraLayer.O();
                    float P2 = cameraLayer.P();
                    float I2 = cameraLayer.I();
                    float H2 = cameraLayer.H();
                    if (!glide.r_.a.g.a.a) {
                        List<Float> b6 = glide.r_.a.g.a.b(glide.w_.a.m.c.y(), glide.r_.a.g.a.b, glide.r_.a.g.a.c, glide.r_.a.g.a.d, O2, P2);
                        O2 = b6.get(1).floatValue();
                        P2 = b6.get(2).floatValue();
                        I2 *= b6.get(0).floatValue();
                        H2 *= b6.get(0).floatValue();
                    }
                    bgBean.setLayerWidth2(I2);
                    bgBean.setLayerHeight2(H2);
                    bgBean.setCenterX2(O2);
                    bgBean.setCenterY2(P2);
                    bgBean.setRxRotation2(cameraLayer.Q());
                    if (z5) {
                        String str = z7 ? "第2个位置已重新保存生效" : "人像在本场景的第2个位置已保存生效";
                        this.R.U0(str);
                        if (!z4) {
                            glide.w_.a.m.b.e(str);
                        }
                    } else {
                        bgBean.setLayerWidth2(0.0f);
                        bgBean.setLayerHeight2(0.0f);
                        bgBean.setCenterX2(0.0f);
                        bgBean.setCenterY2(0.0f);
                        bgBean.setRxRotation2(0.0f);
                        this.R.U0("位置2已取消");
                        if (!z4) {
                            glide.w_.a.m.b.e("位置2已取消");
                        }
                    }
                }
                this.Y = bgBean;
                this.shootVideoCameraTouchView.setPortraitRecord(z5);
                glide.w_.a.m.d.a(new u2(bgBean));
            }
        }
        B.setBgBeanJson(this.j.toJson(list));
        glide.r_.a.n.g.s.i().H(B);
        this.g = B;
        this.D0.W0(this.Y);
        this.D0.n1(B, this.Y);
        glide.w_.a.m.a.f("testaaa", "走的saveCameraLayer中的setTierPendant");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F6() {
        TXLivePusher tXLivePusher = this.W;
        if (tXLivePusher != null) {
            tXLivePusher.stopPusher();
            this.W.setPushListener((ITXLivePushListener) null);
            this.W.stopScreenCapture();
            this.W = null;
            this.X = null;
            Toast.makeText((Context) this, (CharSequence) "已断开直播", 0).show();
        }
        ScreenRecordingService.d(this);
        this.p = false;
        OpenZbPop openZbPop = this.f1;
        if (openZbPop != null) {
            openZbPop.E1(false);
        }
        this.k.D0(false);
        if (isFinishing()) {
            return;
        }
        if (this.llToolbar != null) {
            this.p = false;
            this.tvStartZb.setText("开播教程");
            this.ivStartZb.setImageResource(R.drawable.sel_zb_start_bg);
        }
        this.W1 = 5;
        this.V1 = 0;
    }

    public final void G4() {
        Timer timer = this.R0;
        if (timer != null) {
            timer.cancel();
            this.R0 = null;
        }
        if (!new File(glide.r_.a.n.e.d).exists() || !glide.r_.a.n.e.b) {
            this.lrcView.setVisibility(8);
            return;
        }
        List<LrcBean> c5 = glide.r_.a.p.u.c(glide.r_.a.p.u.b(glide.r_.a.n.e.d));
        if (c5 != null) {
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c5.size(); i6++) {
                LrcBean lrcBean = c5.get(i6);
                if (i6 < c5.size() - 1) {
                    i5 += lrcBean.content.length();
                    long j4 = c5.get(i6 + 1).time - lrcBean.time;
                    i4 = (int) (i4 + j4);
                    lrcBean.setTimeSub(j4);
                } else {
                    lrcBean.setTimeSub((i4 / (i5 * 1.0f)) * lrcBean.content.length());
                }
            }
        }
        Timer timer2 = new Timer();
        this.R0 = timer2;
        timer2.schedule(new f0(c5), 0L, 80L);
        this.lrcView.setVisibility(0);
    }

    public void G5(int i4, int i5, float f5, int[] iArr, float f6) {
        Iterator it;
        if (this.s0.size() <= this.myImgVideoBannerView.getCurrentItem()) {
            return;
        }
        glide.r_.a.q.u.a aVar = this.s0.get(this.myImgVideoBannerView.getCurrentItem());
        TemplateEntity B = glide.r_.a.n.g.s.i().B(Long.valueOf(aVar.b()));
        if (B == null) {
            return;
        }
        List list = (List) new Gson().fromJson(B.getBgBeanJson(), new q0(this).getType());
        Iterator it2 = list.iterator();
        boolean z4 = false;
        while (it2.hasNext()) {
            BgBean bgBean = (BgBean) it2.next();
            List<BgBean.ProductBean> productBeanList = bgBean.getProductBeanList();
            if (productBeanList != null && productBeanList.size() > 0) {
                for (BgBean.ProductBean productBean : productBeanList) {
                    if (productBean.getProductPath().equals(aVar.b)) {
                        it = it2;
                        if (productBean.getCreteTime() == aVar.d) {
                            productBean.setWidth(i4);
                            productBean.setHeight(i5);
                            productBean.setAngle(f5);
                            productBean.setLayoutPoint(iArr);
                            productBean.setScale(f6);
                            z4 = (bgBean.getCreteTime() == this.Y.getCreteTime() && bgBean.getBgPath().equals(this.Y.getBgPath())) ? false : true;
                        }
                    } else {
                        it = it2;
                    }
                    it2 = it;
                }
            }
            it2 = it2;
        }
        for (BgBean.ProductBean productBean2 : this.Y.getProductBeanList()) {
            if (productBean2.getProductPath().equals(aVar.b) && productBean2.getCreteTime() == aVar.d) {
                productBean2.setWidth(i4);
                productBean2.setHeight(i5);
                productBean2.setAngle(f5);
                productBean2.setLayoutPoint(iArr);
                productBean2.setScale(f6);
            }
        }
        if (z4) {
            return;
        }
        B.setBgBeanJson(glide.w_.a.m.f.a(list));
        glide.r_.a.n.g.s.i().H(B);
        this.g = B;
    }

    public final void G6() {
        int size = this.i.size();
        int i4 = this.h;
        if (size <= i4) {
            return;
        }
        BgBean bgBean = this.i.get(i4);
        bgBean.setBgVoiceOpen(!bgBean.isBgVoiceOpen());
        glide.w_.a.m.a.f("testlll", "走了switchBgVolume的setBgVolume");
        N5(bgBean);
        this.Y = bgBean;
        this.g.setBgBeanJson(glide.w_.a.m.f.a(this.i));
        glide.r_.a.n.g.s.i().H(this.g);
        this.k.y0(bgBean);
        q.a.a.c.c().l(new glide.r_.a.d.i(this.i.get(this.h), 1));
        TierSelPop tierSelPop = this.D0;
        if (tierSelPop != null) {
            tierSelPop.n1(this.g, bgBean);
        }
    }

    public final Bitmap H4() {
        String djwCutFrameInfo = this.Y.getDjwCutFrameInfo();
        if (TextUtils.isEmpty(djwCutFrameInfo)) {
            return null;
        }
        String[] split = djwCutFrameInfo.split("_");
        if (split.length != 6) {
            return null;
        }
        int parseInt = Integer.parseInt(split[0]);
        int parseInt2 = Integer.parseInt(split[1]);
        int parseInt3 = Integer.parseInt(split[2]);
        int parseInt4 = Integer.parseInt(split[3]);
        int parseInt5 = Integer.parseInt(split[4]);
        int parseInt6 = Integer.parseInt(split[5]);
        glide.w_.a.m.a.b("aaat", "bitmapWidth:" + parseInt);
        glide.w_.a.m.a.b("aaat", "bitmapHeight:" + parseInt2);
        glide.w_.a.m.a.b("aaat", "djwCutFrameInfo_top:" + parseInt4);
        glide.w_.a.m.a.b("aaat", "djwCutFrameInfo_left:" + parseInt3);
        glide.w_.a.m.a.b("aaat", "djwCutFrameInfo_right:" + parseInt5);
        glide.w_.a.m.a.b("aaat", "djwCutFrameInfo_bottom:" + parseInt6);
        Bitmap createBitmap = Bitmap.createBitmap(parseInt, parseInt2, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(0);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        canvas.drawRect(parseInt3, parseInt4, parseInt5, parseInt6, paint);
        StringBuilder sb = new StringBuilder();
        sb.append("originalBitmap == null:");
        sb.append(createBitmap == null);
        glide.w_.a.m.a.b("aaat", sb.toString());
        return createBitmap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H5(int i4, String str) {
        if (i4 != 1 && i4 != 2) {
            this.flVideo.removeAllViews();
            this.flVideo.setVisibility(8);
            glide.r_.a.g.b.c = false;
        } else {
            if (glide.r_.a.g.b.c) {
                return;
            }
            if (!TextUtils.isEmpty(str)) {
                this.flVideo.setVisibility(0);
                this.flVideo.removeAllViews();
                l();
                VideoView4 videoView4 = new VideoView4(this);
                this.x1 = videoView4;
                videoView4.setLooping(false);
                this.x1.setOnPlayCallback(new p1(i4));
                this.x1.setQp(true);
                this.x1.setVoiceNum(1.0f);
                if (i4 == 1) {
                    this.x1.setVideoPath(this.gameAncientPtView.getPtVideoPath());
                } else if (i4 == 2) {
                    this.x1.setVideoPath(this.gameAncientWhView.getWhVideoPath());
                }
                this.flVideo.addView(this.x1);
            }
        }
        this.gameAncientPtView.setVisibility(8);
        this.gameAncientWhView.setVisibility(8);
        this.gameChildHeightView.setVisibility(8);
        this.gamePhoneView.setVisibility(8);
        this.gameOneGoldView.setVisibility(8);
        this.gameDelayRetireView.setVisibility(8);
        if (i4 == 1) {
            this.e1.m0(2);
        } else {
            this.e1.m0(i4);
        }
        if (i4 == 1) {
            this.gameAncientPtView.setData(str, J4(0));
            if (TextUtils.isEmpty(str)) {
                this.gameAncientPtView.setVisibility(0);
                return;
            }
            return;
        }
        if (i4 == 2) {
            this.gameAncientWhView.setData(str, J4(1));
            if (TextUtils.isEmpty(str)) {
                this.gameAncientWhView.setVisibility(0);
                return;
            }
            return;
        }
        if (i4 == 6) {
            if (TextUtils.isEmpty(str)) {
                this.gameDelayRetireView.h("69", "01", "0");
            } else {
                u5();
            }
            this.gameDelayRetireView.setVisibility(0);
            return;
        }
        F4(i4, str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        u5();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H6(String str) {
        runOnUiThread(new h1(str));
    }

    public final void I4() {
        LinkPromotionRequest linkPromotionRequest = new LinkPromotionRequest();
        linkPromotionRequest.setKey("raceContent");
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).G1(linkPromotionRequest), new c2(false));
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        if (r0 != 3) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002e, code lost:
    
        r1 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003a, code lost:
    
        if (r0 != 3) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0019, code lost:
    
        if (glide.w_.a.b.b.o() != false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I5() {
        /*
            r9 = this;
            com.luxin.yichuang.zb.ZbSettingConfig r0 = r9.n
            int r0 = r0.getDpiType()
            java.lang.String r1 = "13"
            java.lang.String r2 = "12"
            java.lang.String r3 = "11"
            if (r0 != 0) goto L1d
            boolean r0 = glide.w_.a.b.b.s()
            if (r0 == 0) goto L15
            goto L3e
        L15:
            boolean r0 = glide.w_.a.b.b.o()
            if (r0 == 0) goto L3d
        L1b:
            r1 = r2
            goto L3e
        L1d:
            boolean r4 = glide.w_.a.b.b.s()
            r5 = 3
            r6 = 2
            r7 = 1
            java.lang.String r8 = ""
            if (r4 == 0) goto L30
            if (r0 == r7) goto L3d
            if (r0 == r6) goto L1b
            if (r0 == r5) goto L3e
        L2e:
            r1 = r8
            goto L3e
        L30:
            boolean r1 = glide.w_.a.b.b.o()
            if (r1 == 0) goto L3d
            if (r0 == r7) goto L3d
            if (r0 == r6) goto L1b
            if (r0 == r5) goto L1b
            goto L2e
        L3d:
            r1 = r3
        L3e:
            glide.r_.a.g.d r0 = r9.R
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Z00"
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.S0(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.act.LmZbActivity.I5():void");
    }

    public final void I6() {
        glide.r_.a.p.i iVar = this.a0;
        if (iVar != null) {
            iVar.d();
            this.a0 = null;
        }
    }

    public final GameAncientEntity J4(int i4) {
        Random random = new Random();
        List<GameAncientEntity> d5 = glide.r_.a.n.g.h.b().d(i4);
        if (d5.size() > 0) {
            return d5.get(random.nextInt(d5.size()));
        }
        return null;
    }

    public void J5() {
        glide.w_.a.m.d.a(new c0());
    }

    public final synchronized void J6() {
        boolean isBgIsOpenBgLoop = this.n.isBgIsOpenBgLoop();
        I6();
        if (isBgIsOpenBgLoop || this.g.getTemplateCarouselSwitch()) {
            if (this.E0) {
                return;
            }
            if (this.N0) {
                return;
            }
            LocusAnimPop locusAnimPop = this.M0;
            if (locusAnimPop == null || !locusAnimPop.c2()) {
                if (this.i.size() <= 1) {
                    return;
                }
                glide.w_.a.m.a.c("场景组轮播:" + this.Y.getBgName());
                long bgLoopTime = isBgIsOpenBgLoop ? this.n.getBgLoopTime() : this.g.getLoopTime();
                if (this.Y.getBgType() == 1) {
                    if (bgLoopTime <= 0) {
                        bgLoopTime = 10000;
                    }
                    glide.w_.a.m.a.c("当前背景是图片，轮播时间 " + (bgLoopTime / 1000) + "s");
                } else {
                    glide.w_.a.m.a.c("当前背景是视频");
                    MediaPlayer mediaPlayer = new MediaPlayer();
                    try {
                        mediaPlayer.setDataSource(new File(this.Y.getBgPath()).getPath());
                        mediaPlayer.prepare();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                    long duration = mediaPlayer.getDuration();
                    mediaPlayer.release();
                    glide.w_.a.m.a.f("test888", "开始轮播,素材总时长:" + duration + "ms");
                    if (this.shootVideoCamera.getMediaPlayer() != null) {
                        glide.w_.a.m.a.f("test888", "当前时间:" + this.shootVideoCamera.getMediaPlayer().getCurrentPosition() + "ms");
                        int currentPosition = this.shootVideoCamera.getMediaPlayer().getCurrentPosition();
                        if (currentPosition > 0) {
                            long j4 = currentPosition;
                            if (j4 < duration) {
                                duration -= j4;
                            }
                        }
                    }
                    if (bgLoopTime <= 0 || bgLoopTime >= duration) {
                        bgLoopTime = duration;
                    }
                    glide.w_.a.m.a.f("test888", "开始轮播,轮播总时长:" + bgLoopTime + "ms");
                    glide.w_.a.m.a.f("test888", "播放完后切换：" + (bgLoopTime / 1000) + "s");
                }
                x4(bgLoopTime);
            }
        }
    }

    public PendantCustomEntity K4(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (PendantCustomEntity pendantCustomEntity : glide.r_.a.n.d.g()) {
            if (pendantCustomEntity.getId().equals(Long.valueOf(Long.parseLong(str)))) {
                return pendantCustomEntity;
            }
        }
        return null;
    }

    public void K5(long j4, int i4) {
        ControllerService s4 = MyApp.q().s();
        if (s4 != null && s4.v() == 1 && s4.x() == 3) {
            s4.D("r" + j4 + "," + i4);
        }
    }

    public void K6(int i4, boolean z4) {
        TemplateEntity B = glide.r_.a.n.g.s.i().B(this.g.getId());
        List list = (List) glide.w_.a.m.f.c().fromJson(B.getBgBeanJson(), new l0(this).getType());
        this.g = B;
        BgBean bgBean = (BgBean) list.get(this.h);
        bgBean.setBgVolume(i4);
        bgBean.setBgVoiceOpen(z4);
        N5(bgBean);
        this.Y = bgBean;
        glide.w_.a.m.a.f("testlll", "走了updateBgVoice_bgBean.isBgVoiceOpen()：" + this.Y.isBgVoiceOpen());
        this.g.setBgBeanJson(glide.w_.a.m.f.a(list));
        glide.r_.a.n.g.s.i().H(this.g);
        q.a.a.c.c().l(new glide.r_.a.d.i(bgBean, 1));
        q.a.a.c.c().l("sel_pop_bgbean_refresh");
    }

    public final BgBean L4() {
        if (this.i.size() <= 1) {
            TemplateEntity M4 = M4();
            if (M4 == null) {
                return null;
            }
            return (BgBean) ((List) new Gson().fromJson(M4.getBgBeanJson(), new r2(this).getType())).get(0);
        }
        int i4 = this.h + 1;
        if (i4 < this.i.size()) {
            return this.i.get(i4);
        }
        TemplateEntity M42 = M4();
        if (M42 == null) {
            return null;
        }
        return (BgBean) ((List) new Gson().fromJson(M42.getBgBeanJson(), new s2(this).getType())).get(0);
    }

    public void L5() {
        ControllerService s4 = MyApp.q().s();
        if (s4 != null && s4.v() == 1 && s4.x() == 3) {
            s4.D('d' + glide.w_.a.m.f.a(glide.r_.a.n.g.s.i().v()));
            s4.D('e' + glide.w_.a.m.f.a(glide.r_.a.n.g.s.i().t()));
            String json = this.j.toJson(glide.r_.a.n.g.s.i().u());
            this.R.S0('n' + json);
        }
    }

    public void L6() {
        this.x0.clear();
        glide.r_.a.h.c.b(new s0());
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void LocusEvent(glide.r_.a.d.y yVar) {
        switch (yVar.b()) {
            case 1:
                if (System.currentTimeMillis() - this.X1 > 50) {
                    this.M0.o3(yVar.e(), 4, this.M0.b2());
                    this.shootVideoCameraTouchView.setSelLocusChange(this.M0.e2());
                    if (this.N0 && !this.M0.m2()) {
                        this.shootVideoCameraTouchView.v0(this.M0.b2());
                    }
                    this.X1 = System.currentTimeMillis();
                    return;
                }
                return;
            case 2:
                this.shootVideoCameraTouchView.setSelLocusChange(yVar.e());
                if (yVar.e() == -1) {
                    if (this.E0) {
                        return;
                    }
                    this.shootVideoCameraTouchView.W();
                    return;
                } else {
                    if (!this.N0 || this.M0.m2()) {
                        return;
                    }
                    this.shootVideoCameraTouchView.v0(this.M0.b2());
                    return;
                }
            case 3:
                if (yVar.d() != null) {
                    this.shootVideoCameraTouchView.setLoop(this.M0.d2());
                    this.shootVideoCameraTouchView.w0(yVar.d());
                    if (yVar.e() == -1) {
                        if (this.E0) {
                            return;
                        }
                        this.shootVideoCameraTouchView.W();
                        return;
                    } else {
                        this.shootVideoCameraTouchView.setSelLocusChange(yVar.e());
                        if (!this.N0 || this.M0.m2()) {
                            return;
                        }
                        this.shootVideoCameraTouchView.v0(this.M0.b2());
                        return;
                    }
                }
                return;
            case 4:
                this.shootVideoCameraTouchView.setShowLocus(yVar.g());
                if (!yVar.g() || yVar.d() == null) {
                    return;
                }
                this.shootVideoCameraTouchView.setLoop(this.M0.d2());
                this.shootVideoCameraTouchView.w0(yVar.d());
                if (yVar.e() == -1) {
                    if (this.E0) {
                        return;
                    }
                    this.shootVideoCameraTouchView.W();
                    return;
                } else {
                    this.shootVideoCameraTouchView.setSelLocusChange(yVar.e());
                    if (!this.N0 || this.M0.m2()) {
                        return;
                    }
                    this.shootVideoCameraTouchView.v0(this.M0.b2());
                    return;
                }
            case 5:
                this.M0.C3("P");
                v5(true);
                this.M0.a0();
                this.N0 = true;
                l6(false);
                return;
            case 6:
                if (!this.N0 || this.M0.m2()) {
                    return;
                }
                this.shootVideoCameraTouchView.v0(this.M0.b2());
                return;
            case 7:
            default:
                return;
            case 8:
                this.D0.R0();
                v5(true);
                LocusAnimPop locusAnimPop = this.M0;
                if (locusAnimPop != null) {
                    locusAnimPop.C3(yVar.a());
                    this.M0.F3(null);
                    this.M0.a0();
                    this.N0 = true;
                    q.a.a.c.c().l(new glide.r_.a.d.o(0));
                }
                l6(false);
                return;
            case 9:
                this.b1.n0(yVar.f());
                return;
            case 10:
                this.b1.s0();
                return;
            case 11:
                this.shootVideoCameraTouchView.X();
                this.c1.S0(yVar.c(), null);
                return;
            case 12:
                this.c1.G0();
                return;
            case 13:
                this.D0.R0();
                this.c1.a0();
                return;
            case 14:
                this.o1.t0();
                return;
        }
    }

    public final synchronized TemplateEntity M4() {
        return this.theThemeSelectedView.getNextTemplate();
    }

    public final void M5() {
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        if (this.shootVideoCamera == null) {
            return;
        }
        this.M0.V1(true);
        boolean isRxWzFollow = this.n.isRxWzFollow();
        glide.a_.c_.m1 cameraLayer = this.shootVideoCamera.getCameraLayer();
        float rxAlphaFloat = this.Y.getRxAlphaFloat();
        if (!isRxWzFollow) {
            rxAlphaFloat = 1.0f;
        }
        glide.r_.a.p.x.c = rxAlphaFloat;
        glide.r_.a.p.x.y();
        glide.w_.a.m.a.b("aaat", "setBgRxShow_alpha:" + rxAlphaFloat);
        cameraLayer.y0(rxAlphaFloat);
        if (this.R.l0() != null) {
            this.R.l0().y0(rxAlphaFloat);
        }
        if (!TextUtils.isEmpty(this.Y.getFenShenJson())) {
            FenShenEntity fenShenEntity = (FenShenEntity) glide.w_.a.m.f.c().fromJson(this.Y.getFenShenJson(), FenShenEntity.class);
            if (fenShenEntity.getFollowRxType() == 0) {
                int fenShenType = fenShenEntity.getFenShenType();
                if (fenShenType == 8) {
                    this.c1.N0((100 - fenShenEntity.getCopyRxAlpha()) / 100.0f);
                    float rxAlpha = (100 - fenShenEntity.getRxAlpha()) / 100.0f;
                    cameraLayer.y0(rxAlpha);
                    if (this.R.l0() != null) {
                        this.R.l0().y0(rxAlpha);
                    }
                } else if (fenShenType == 5 || fenShenType == 6 || fenShenType == 7 || fenShenType == 10) {
                    this.c1.N0(0.7f);
                } else {
                    this.c1.N0(1.0f);
                }
            }
        }
        LSOSegmentLiveTest lSOSegmentLiveTest = this.shootVideoCamera;
        if (lSOSegmentLiveTest == null || lSOSegmentLiveTest.getCameraLayer() == null || !isRxWzFollow) {
            return;
        }
        boolean z4 = (this.Y.getLayerWidth() == 0.0f || this.Y.getLayerHeight() == 0.0f) ? false : true;
        boolean z5 = (this.Y.getLayerWidth2() == 0.0f || this.Y.getLayerHeight2() == 0.0f) ? false : true;
        boolean z6 = this.J;
        if (this.n.isAllTransitionsDisableOpen() || !z6) {
            O5();
            if (this.E0 && this.J && TextUtils.equals("P", glide.r_.a.n.d.f375f)) {
                this.shootVideoCameraTouchView.setShowFrame(true);
            }
        } else if (this.Y.getrXtransitionsSel() == null || this.Y.getrXtransitionsSel().equals("no_animation")) {
            if (!this.n.getSelPortraitTransitions().equals("move_and_scale")) {
                O5();
                C6(this.n.getSelPortraitTransitions(), this.n.getPortraitTransitionsTime(), 3, true);
                this.R.m1();
            } else if (z4) {
                this.J0.add(glide.r_.a.p.x.m(this.n.getPortraitTransitionsTime(), cameraLayer, cameraLayer.I(), cameraLayer.H(), cameraLayer.O(), cameraLayer.P(), this.Y.getLayerWidth(), this.Y.getLayerHeight(), this.Y.getCenterX(), this.Y.getCenterY(), new j2()));
            } else if (z5) {
                this.J0.add(glide.r_.a.p.x.m(this.n.getPortraitTransitionsTime(), cameraLayer, cameraLayer.I(), cameraLayer.H(), cameraLayer.O(), cameraLayer.P(), this.Y.getLayerWidth2(), this.Y.getLayerHeight2(), this.Y.getCenterX2(), this.Y.getCenterY2(), new k2()));
            }
        } else if (this.Y.getrXtransitionsSel().equals("move_and_scale")) {
            float centerX = this.Y.getCenterX();
            float centerY = this.Y.getCenterY();
            float layerWidth = this.Y.getLayerWidth();
            float layerHeight = this.Y.getLayerHeight();
            float centerX2 = this.Y.getCenterX2();
            float centerY2 = this.Y.getCenterY2();
            float layerWidth2 = this.Y.getLayerWidth2();
            float layerHeight2 = this.Y.getLayerHeight2();
            if (glide.r_.a.g.a.a) {
                f5 = layerWidth2;
                f6 = layerHeight2;
                f7 = centerX;
                f8 = centerY;
                f9 = layerWidth;
                f10 = layerHeight;
            } else {
                float y4 = glide.w_.a.m.c.y();
                float x4 = glide.w_.a.m.c.x();
                List<Float> c5 = glide.r_.a.g.a.c(y4, x4, glide.r_.a.g.a.c, glide.r_.a.g.a.d, centerX, centerY, true);
                float floatValue = c5.get(1).floatValue();
                float floatValue2 = c5.get(2).floatValue();
                float floatValue3 = layerWidth * c5.get(0).floatValue();
                float floatValue4 = layerHeight * c5.get(0).floatValue();
                List<Float> c6 = glide.r_.a.g.a.c(y4, x4, glide.r_.a.g.a.c, glide.r_.a.g.a.d, centerX2, centerY2, true);
                float floatValue5 = c6.get(1).floatValue();
                float floatValue6 = c6.get(2).floatValue();
                centerX2 = floatValue5;
                f9 = floatValue3;
                f10 = floatValue4;
                f5 = layerWidth2 * c6.get(0).floatValue();
                f6 = layerHeight2 * c6.get(0).floatValue();
                f7 = floatValue;
                centerY2 = floatValue6;
                f8 = floatValue2;
            }
            if (z4) {
                this.J0.add(glide.r_.a.p.x.m(this.Y.getrXtransitionsTime(), cameraLayer, cameraLayer.I(), cameraLayer.H(), cameraLayer.O(), cameraLayer.P(), f9, f10, f7, f8, new l2()));
            } else if (z5) {
                this.J0.add(glide.r_.a.p.x.m(this.Y.getrXtransitionsTime(), cameraLayer, cameraLayer.I(), cameraLayer.H(), cameraLayer.O(), cameraLayer.P(), f5, f6, centerX2, centerY2, new n2()));
            }
        } else if (TextUtils.equals(this.Y.getrXtransitionsSel(), "use_locus_anim")) {
            this.M0.b3(this.Y, false);
        } else {
            O5();
            C6(this.Y.getrXtransitionsSel(), this.Y.getrXtransitionsTime(), 3, true);
            this.R.m1();
        }
        this.R.m1();
    }

    public void M6(int i4) {
        Y1 = Float.parseFloat(i4 + "") / 300.0f;
        TranslateAnimation translateAnimation = this.v0;
        if (translateAnimation != null) {
            translateAnimation.setDuration((this.hsMarqueeConainer.getWidth() + this.rvMarquee.getWidth()) / Y1);
        }
    }

    public final int N4(int i4, int i5) {
        int nextInt = new Random().nextInt(i5);
        return nextInt == i4 ? N4(i4, i5) : nextInt;
    }

    public void N5(BgBean bgBean) {
        if (bgBean == null) {
            return;
        }
        glide.w_.a.m.a.f("testlll", "走了setBgVolume：" + bgBean.isBgVoiceOpen());
        float allVoiceNum = ((float) this.n.getAllVoiceNum()) / 100.0f;
        float bgVolume = (((float) bgBean.getBgVolume()) / 100.0f) * allVoiceNum;
        if (bgBean.getBgVolume() < 20) {
            bgVolume = (bgBean.getBgVolume() / 500.0f) * allVoiceNum;
        }
        if (!bgBean.isBgVoiceOpen() || glide.w_.a.m.i.a("is_close_voice")) {
            bgVolume = 0.0f;
        }
        if (glide.w_.a.m.e.v(bgBean.getBgPath())) {
            try {
                if (this.shootVideoCamera.getMediaPlayer() != null) {
                    this.shootVideoCamera.getMediaPlayer().setVolume(bgVolume, bgVolume);
                }
            } catch (Exception e5) {
                e5.printStackTrace();
            }
        }
        if (bgBean.isBgVoiceOpen()) {
            this.R.R0(302);
        } else {
            this.R.R0(303);
        }
        this.R.S0("j" + bgBean.getBgVolume() + "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N6(boolean z4) {
        if (this.n.getZsZbType() != 3 || Build.VERSION.SDK_INT >= 26) {
            return;
        }
        if (z4) {
            this.R.U0("当前手机系统版本过低，无法使用无绿幕");
            return;
        }
        l();
        TipPop tipPop = new TipPop(this);
        tipPop.l0("当前手机系统版本过低，低于Android 8.0无法使用【AI】抠像。建议当遥控手机使用或者使用【有绿幕】模式。");
        tipPop.g0();
        tipPop.r0();
        tipPop.a0();
    }

    public BgBean O4() {
        if (this.g != null) {
            TemplateEntity B = glide.r_.a.n.g.s.i().B(this.g.getId());
            if (B == null) {
                return this.Y;
            }
            List list = (List) glide.w_.a.m.f.c().fromJson(B.getBgBeanJson(), new v2(this).getType());
            this.g = B;
            int size = list.size();
            int i4 = this.h;
            if (size > i4) {
                this.Y = (BgBean) list.get(i4);
            }
        }
        return this.Y;
    }

    public final void O5() {
        P5(3);
    }

    public final void O6(int i4) {
        LocusAnimPop locusAnimPop = this.M0;
        if (locusAnimPop == null || !locusAnimPop.q2()) {
            List<glide.a_.c_.m1> j4 = glide.r_.a.p.x.j();
            if (k5()) {
                return;
            }
            float I = this.shootVideoCamera.getCameraLayer().I();
            float H = this.shootVideoCamera.getCameraLayer().H();
            this.shootVideoCamera.getCameraLayer().O();
            this.shootVideoCamera.getCameraLayer().P();
            float[] U = this.R.U(I, H, i4);
            if (i4 < 0 && (I <= this.q * 0.001f || H <= this.r * 0.001f || U[0] < 0.0f || U[1] < 0.0f)) {
                float I2 = this.shootVideoCamera.getCameraLayer().I();
                float H2 = this.shootVideoCamera.getCameraLayer().H();
                float O = this.shootVideoCamera.getCameraLayer().O();
                float P = this.shootVideoCamera.getCameraLayer().P();
                this.shootVideoCamera.getCameraLayer().D0(this.q * 0.001f, this.r * 0.001f);
                glide.r_.a.p.x.w(I2, H2, this.shootVideoCamera.getCameraLayer().I(), this.shootVideoCamera.getCameraLayer().H(), O, P, this.shootVideoCamera.getCameraLayer().O(), this.shootVideoCamera.getCameraLayer().P(), j4);
                if (!this.E0) {
                    this.shootVideoCameraTouchView.W();
                    return;
                } else {
                    if (TextUtils.equals("P", glide.r_.a.n.d.f375f)) {
                        this.shootVideoCameraTouchView.v0("P");
                        return;
                    }
                    return;
                }
            }
            if (i4 > 0 && (I >= this.q * 100.0f || H >= this.r * 100.0f)) {
                float I3 = this.shootVideoCamera.getCameraLayer().I();
                float H3 = this.shootVideoCamera.getCameraLayer().H();
                float O2 = this.shootVideoCamera.getCameraLayer().O();
                float P2 = this.shootVideoCamera.getCameraLayer().P();
                this.shootVideoCamera.getCameraLayer().j0();
                glide.r_.a.p.x.w(I3, H3, this.shootVideoCamera.getCameraLayer().I(), this.shootVideoCamera.getCameraLayer().H(), O2, P2, this.shootVideoCamera.getCameraLayer().O(), this.shootVideoCamera.getCameraLayer().P(), j4);
                if (!this.E0) {
                    this.shootVideoCameraTouchView.W();
                }
                if (!this.E0) {
                    this.shootVideoCameraTouchView.W();
                    return;
                } else {
                    if (TextUtils.equals("P", glide.r_.a.n.d.f375f)) {
                        this.shootVideoCameraTouchView.v0("P");
                        return;
                    }
                    return;
                }
            }
            float I4 = this.shootVideoCamera.getCameraLayer().I();
            float H4 = this.shootVideoCamera.getCameraLayer().H();
            float O3 = this.shootVideoCamera.getCameraLayer().O();
            float P3 = this.shootVideoCamera.getCameraLayer().P();
            this.shootVideoCamera.getCameraLayer().D0(U[0], U[1]);
            float I5 = this.shootVideoCamera.getCameraLayer().I();
            float H5 = this.shootVideoCamera.getCameraLayer().H();
            float O4 = this.shootVideoCamera.getCameraLayer().O();
            float P4 = this.shootVideoCamera.getCameraLayer().P();
            if (this.E0 && TextUtils.equals("P", glide.r_.a.n.d.f375f)) {
                this.shootVideoCameraTouchView.y0(U[0] / I);
            }
            if (!this.E0) {
                this.shootVideoCameraTouchView.W();
            }
            glide.r_.a.p.x.w(I4, H4, I5, H5, O3, P3, O4, P4, j4);
            this.R.K0();
        }
    }

    public final void P4() {
        Q4(true);
    }

    public final void P5(int i4) {
        glide.a_.c_.m1 cameraLayer;
        float f5;
        int i5;
        int i6;
        LSOSegmentLiveTest lSOSegmentLiveTest = this.shootVideoCamera;
        if (lSOSegmentLiveTest == null || (cameraLayer = lSOSegmentLiveTest.getCameraLayer()) == null || this.Y == null) {
            return;
        }
        float I = this.shootVideoCamera.getCameraLayer().I();
        float H = this.shootVideoCamera.getCameraLayer().H();
        float O = this.shootVideoCamera.getCameraLayer().O();
        float P = this.shootVideoCamera.getCameraLayer().P();
        float Q = this.shootVideoCamera.getCameraLayer().Q();
        float centerX = this.Y.getCenterX();
        float centerY = this.Y.getCenterY();
        float layerWidth = this.Y.getLayerWidth();
        float layerHeight = this.Y.getLayerHeight();
        float centerX2 = this.Y.getCenterX2();
        float centerY2 = this.Y.getCenterY2();
        float layerWidth2 = this.Y.getLayerWidth2();
        float layerHeight2 = this.Y.getLayerHeight2();
        if (glide.r_.a.g.a.a) {
            f5 = Q;
            i5 = 1;
            i6 = 2;
        } else {
            float y4 = glide.w_.a.m.c.y();
            float x4 = glide.w_.a.m.c.x();
            f5 = Q;
            i5 = 1;
            List<Float> c5 = glide.r_.a.g.a.c(y4, x4, glide.r_.a.g.a.c, glide.r_.a.g.a.d, centerX, centerY, true);
            centerX = c5.get(1).floatValue();
            i6 = 2;
            centerY = c5.get(2).floatValue();
            layerWidth *= c5.get(0).floatValue();
            layerHeight *= c5.get(0).floatValue();
            List<Float> c6 = glide.r_.a.g.a.c(y4, x4, glide.r_.a.g.a.c, glide.r_.a.g.a.d, centerX2, centerY2, true);
            centerX2 = c6.get(1).floatValue();
            centerY2 = c6.get(2).floatValue();
            layerWidth2 *= c6.get(0).floatValue();
            layerHeight2 *= c6.get(0).floatValue();
        }
        float f6 = centerX;
        float f7 = centerY;
        float f8 = centerX2;
        float f9 = centerY2;
        boolean z4 = (layerWidth == 0.0f || layerHeight == 0.0f) ? false : true;
        boolean z5 = (layerWidth2 == 0.0f || layerHeight2 == 0.0f) ? false : true;
        if (i4 == i5) {
            if (z4) {
                cameraLayer.k0(f6, f7);
                cameraLayer.D0(layerWidth, layerHeight);
                cameraLayer.B0(this.Y.getRxRotation());
            }
        } else if (i4 == i6) {
            if (z5) {
                cameraLayer.k0(f8, f9);
                cameraLayer.D0(layerWidth2, layerHeight2);
                cameraLayer.B0(this.Y.getRxRotation2());
            }
        } else if (i4 == 3) {
            if (z4) {
                cameraLayer.k0(f6, f7);
                cameraLayer.D0(layerWidth, layerHeight);
                cameraLayer.B0(this.Y.getRxRotation());
            } else if (z5) {
                cameraLayer.k0(f8, f9);
                cameraLayer.D0(layerWidth2, layerHeight2);
                cameraLayer.B0(this.Y.getRxRotation2());
            }
        }
        glide.r_.a.p.x.v(I, H, this.shootVideoCamera.getCameraLayer().I(), this.shootVideoCamera.getCameraLayer().H(), O, P, this.shootVideoCamera.getCameraLayer().O(), this.shootVideoCamera.getCameraLayer().P(), f5, this.shootVideoCamera.getCameraLayer().Q(), glide.r_.a.p.x.j());
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void PlaySoundEffectEvent(glide.r_.a.d.e0 e0Var) {
        SoundEffectEntity soundEffectEntity = new SoundEffectEntity();
        soundEffectEntity.setSoundEffectPath(e0Var.b());
        soundEffectEntity.setSoundEffectLyricPath(e0Var.a());
        soundEffectEntity.setSoundEffectType(e0Var.d());
        soundEffectEntity.setId(Long.valueOf(e0Var.c()));
        t5(soundEffectEntity);
    }

    public final void Q4(boolean z4) {
        if (this.llToolbar.getVisibility() == 0 || this.llLeftTool.getVisibility() == 0) {
            this.llToolbar.setVisibility(8);
            this.llLeftTool.setVisibility(8);
            this.llRightTool.setVisibility(8);
            this.rlBottomToolZb.setVisibility(8);
            this.llLiveModelContainer.setVisibility(8);
            this.ivMoreFunction.setVisibility(8);
            if (!this.startShootView.h()) {
                if (z4) {
                    glide.w_.a.m.b.f("点两下屏幕中间可显示操作菜单~");
                } else {
                    this.R.U0("再次点击 显示操作菜单~");
                }
            }
            this.R.R0(300);
            this.F1 = false;
            if (this.e0) {
                if (this.U0) {
                    this.rlBottomTool.setVisibility(8);
                    this.tv_record_time.setVisibility(8);
                } else {
                    this.llSelShootScene.setVisibility(8);
                }
                this.shootTabView.setVisibility(8);
            }
            this.ivFinish.setVisibility(8);
            this.ivShMore.setVisibility(8);
            return;
        }
        if (this.N0 || this.E0 || glide.r_.a.n.d.e) {
            return;
        }
        this.llLiveModelContainer.setVisibility(0);
        this.ivMoreFunction.setVisibility(0);
        if (this.n.isDoubleTool()) {
            this.llLeftTool.setVisibility(0);
            this.llRightTool.setVisibility(0);
            this.ivShMore.setVisibility(8);
        } else {
            this.llToolbar.setVisibility(0);
            if (!this.u1) {
                this.ivShMore.setVisibility(0);
            }
        }
        this.ivFinish.setVisibility(0);
        this.R.R0(301);
        this.F1 = true;
        this.shootVideoCameraTouchView.W();
        if (!this.e0) {
            this.rlBottomToolZb.setVisibility(0);
            return;
        }
        this.llSelShootScene.setVisibility(0);
        this.rlBottomTool.setVisibility(0);
        if (this.startShootView.i()) {
            this.tv_record_time.setVisibility(0);
        } else {
            if (this.startShootView.h()) {
                return;
            }
            this.shootTabView.setVisibility(0);
        }
    }

    public final void Q5() {
        String djwCutFrameInfo = glide.w_.a.m.i.a("djw_is_gl_set") ? this.Y.getDjwCutFrameInfo() : glide.w_.a.m.i.h("djw_cut_frame_info");
        if (TextUtils.isEmpty(djwCutFrameInfo)) {
            return;
        }
        String[] split = djwCutFrameInfo.split("_");
        if (split.length != 6) {
            return;
        }
        this.cropImageView.setCropRect(new Rect(Integer.parseInt(split[2]), Integer.parseInt(split[3]), Integer.parseInt(split[4]), Integer.parseInt(split[5])));
    }

    public final void R4(boolean z4) {
        int dpiType = this.n.getDpiType();
        if (dpiType == 0) {
            if (glide.w_.a.b.b.w()) {
                this.shootVideoCamera.setCameraSize(LSOCameraSizeType.TYPE_1080P);
            } else {
                this.shootVideoCamera.setCameraSize(LSOCameraSizeType.TYPE_720P);
            }
        } else if (!glide.w_.a.b.b.w()) {
            this.shootVideoCamera.setCameraSize(LSOCameraSizeType.TYPE_720P);
        } else if (dpiType == 1) {
            this.shootVideoCamera.setCameraSize(LSOCameraSizeType.TYPE_720P);
        } else if (dpiType == 2 || dpiType == 3) {
            this.shootVideoCamera.setCameraSize(LSOCameraSizeType.TYPE_1080P);
        }
        this.shootVideoCamera.setFrontCamera(this.n.isFrontCamera());
        this.shootVideoCamera.onCreateFullScreen(new s1(z4));
    }

    public final void R5(boolean z4) {
        int i4;
        this.q1 = z4;
        if (z4) {
            i4 = -90;
            m5("523");
            this.R.R0(937);
        } else {
            m5("522");
            this.R.R0(936);
            i4 = 0;
        }
        glide.a_.c_.m1 m1Var = this.x;
        if (m1Var != null) {
            m1Var.B0(i4);
        }
        glide.a_.c_.m1 m1Var2 = this.y;
        if (m1Var2 != null) {
            m1Var2.B0(i4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void S4() {
        if (this.u == null) {
            l();
            DjwPop djwPop = new DjwPop(this);
            this.u = djwPop;
            djwPop.u0(this.E);
            this.u.y0(this.n);
            this.u.s0(new o3());
        }
    }

    public final void S5() {
    }

    public final void T4() {
        this.doubleClickViewGroup.setOnDoubleClickListener(new p2());
    }

    public final void T5() {
        if (this.u != null) {
            m().post(new p3());
        }
        int i4 = this.E;
        if (i4 == 0) {
            m5("107");
            this.R.R0(912);
        } else if (i4 == 1) {
            m5("108");
            this.R.R0(913);
        } else if (i4 == 2) {
            m5("109");
            this.R.R0(914);
        } else if (i4 == 3) {
            m5("110");
            this.R.R0(915);
        }
        glide.a_.c_.m1 m1Var = this.x;
        if (m1Var != null) {
            int i5 = this.E;
            if (i5 == 0) {
                m1Var.p0(LSOGreenMattingType.GREEN_MATTING);
                this.x.n0(this.n.getDjwKtStrength());
                this.x.u0(glide.r_.a.p.g0.e(0, this.n.getDjwLmLatitude()));
            } else if (i5 == 1) {
                m1Var.p0(LSOGreenMattingType.BLUE_MATTING);
                this.x.n0(this.n.getDjwLanMuKtStrength());
                this.x.s0(glide.r_.a.p.g0.e(1, this.n.getDjwLanMuLatitude()));
            } else if (i5 != 2) {
                if (i5 != 3) {
                    return;
                }
                m1Var.p0(LSOGreenMattingType.NONE);
            } else {
                m1Var.p0(LSOGreenMattingType.RED_MATTING);
                this.x.n0(this.n.getDjwHmStrength());
                this.x.v0(glide.r_.a.p.g0.e(2, this.n.getDjwHmLatitude()));
            }
        }
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void TierChange(glide.r_.a.d.t0 t0Var) {
        glide.w_.a.m.a.b("aaae", "收到层级变化消息：" + t0Var.a());
        glide.r_.a.n.d.c = t0Var.a();
        glide.r_.a.p.d0.a = t0Var.a();
        LocusAnimPop locusAnimPop = this.M0;
        if (locusAnimPop != null) {
            locusAnimPop.A3(this.g, this.Y, this.h);
        }
        this.R.A1(t0Var.a(), false);
        LocusAnimPop locusAnimPop2 = this.M0;
        if (locusAnimPop2 != null) {
            locusAnimPop2.x3(t0Var.a());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void U4() {
        HorizontalScrollView horizontalScrollView = this.hsMarqueeConainer;
        if (horizontalScrollView != null) {
            horizontalScrollView.setVisibility(0);
            this.rvMarquee.setLayoutManager(new LinearLayoutManager(this, 0, false));
            this.x0 = new ArrayList();
            L6();
        }
    }

    public final void U5() {
        if (this.y == null || this.x == null) {
            return;
        }
        int i4 = glide.w_.a.m.c.i(16.0f);
        double I = this.x.I();
        double y4 = glide.w_.a.m.c.y();
        if (I < 0.9d * y4) {
            i4 = glide.w_.a.m.c.i(14.0f);
        }
        if (I < 0.8d * y4) {
            i4 = glide.w_.a.m.c.i(12.0f);
        }
        if (I < 0.7d * y4) {
            i4 = glide.w_.a.m.c.i(10.0f);
        }
        if (I < 0.6d * y4) {
            i4 = glide.w_.a.m.c.i(8.0f);
        }
        if (I < 0.5d * y4) {
            i4 = glide.w_.a.m.c.i(6.0f);
        }
        if (I < 0.4d * y4) {
            i4 = glide.w_.a.m.c.i(4.0f);
        }
        if (I < 0.3d * y4) {
            i4 = glide.w_.a.m.c.i(3.0f);
        }
        if (I < 0.2d * y4) {
            i4 = glide.w_.a.m.c.i(2.0f);
        }
        if (I < y4 * 0.1d) {
            i4 = glide.w_.a.m.c.i(1.0f);
        }
        this.y.k0(this.x.O(), this.x.P());
        float f5 = i4;
        this.y.D0(this.x.I() + f5, this.x.H() + f5);
    }

    public final void V4() {
        Z4();
        this.shootTabView.setOnSelectChangeListener(new w0());
        this.R.R0(this.startShootView.getCmd());
        this.startShootView.setOnClickListener(new x0());
        this.startShootView.setOnStartListener(new y0(this));
    }

    public final void V5() {
        if (!this.M || this.x == null || this.Y.getDjwSaveWidth() == 0.0f) {
            return;
        }
        glide.w_.a.m.a.b("aaax", "setDjwSize_bgBean:" + this.Y.getBgName());
        glide.w_.a.m.a.b("aaax", "surfaceLayer.getLayerWidth():" + this.x.I());
        glide.w_.a.m.a.b("aaax", "surfaceLayer.getPositionX():" + this.x.O());
        glide.w_.a.m.a.b("aaax", "surfaceLayer.getPositionY():" + this.x.P());
        this.D = this.Y.getDjwSaveWidth();
        this.C = this.Y.getDjwSaveWidth();
        if (this.p1) {
            float i02 = this.R.i0() / this.R.j0();
            glide.a_.c_.m1 m1Var = this.x;
            float f5 = this.D;
            m1Var.D0(f5, i02 * f5);
        } else {
            float g02 = this.R.g0() / this.R.h0();
            glide.a_.c_.m1 m1Var2 = this.x;
            float f6 = this.C;
            m1Var2.D0(f6, g02 * f6);
        }
        this.x.k0(this.Y.getDjwSaveCenterX(), this.Y.getDjwSaveCenterY());
        U5();
    }

    public final void W4() {
        if (this.v == null) {
            c.b bVar = new c.b();
            bVar.d(9555);
            bVar.c(new r3());
            bVar.b(new q3());
            this.v = bVar.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void W5(int i4) {
        glide.w_.a.m.a.b("ddd", "funDjwType:" + i4);
        glide.w_.a.m.a.b("ddd", "djwType:" + this.L);
        glide.w_.a.m.a.b("ddd", "setDjwType_djwIsConnect:" + this.M);
        if (i4 == 1) {
            this.N1 = this.L;
        }
        glide.a_.c_.m1 m1Var = this.x;
        if (m1Var != null) {
            int i5 = this.L;
            if (i5 == 2) {
                this.C = m1Var.I();
            } else if (i5 == 3) {
                this.D = m1Var.I();
            }
        }
        runOnUiThread(new u3(i4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void X4() {
        l();
        if (!glide.w_.a.m.c.L(this)) {
            glide.w_.a.m.b.g("请先连接WIFI");
            return;
        }
        ControllerService g4 = glide.r_.a.m.d.e().g();
        if (g4 != null && g4.v() == 1 && g4.x() == 3) {
            this.S.a0();
        } else {
            l();
            new RemoteControlConnectPop(this, 0, 0).a0();
        }
        this.r0 = false;
    }

    public void X5() {
        this.lsoLayerProstectArea.setVisibility(this.n.isLSOProtectArea() ? 0 : 8);
        this.R.m1();
    }

    public final void Y4() {
        this.shootVideoCamera.setOnScrollListener(new q2());
    }

    public final void Y5() {
        Drawable build = new DrawableCreator.Builder().setCornersRadius(glide.r_.a.p.j.a(CommonApp.e(), 15.0f)).setSolidColor(Color.parseColor(this.n.getMarqueeBgColor())).build();
        build.setAlpha((int) ((this.n.isMarqueeBgAlpha() ? 0.0f : this.n.getMarqueeBgAlphaNum() / 100.0f) * 255.0f));
        this.tvPmd.setBackgroundDrawable(build);
        this.tvPmd.setTextColor(Color.parseColor(this.n.getMarqueeTextColor()));
        this.tvPmd.setTextSize(this.n.getMarqueeTextSizeNum());
    }

    public final void Z4() {
        boolean z4 = this.shootTabView.getShineeTime() != this.g0;
        if (!(this.shootTabView.getTabText().size() > 0 ? z4 : true)) {
            glide.w_.a.m.a.b("aaat", "不需要重新设置数据");
            return;
        }
        glide.w_.a.m.a.b("aaat", "需要重新设置数据");
        this.shootTabView.b();
        this.shootTabView.a("拍照");
        this.shootTabView.setShineeTime(this.g0);
        this.shootTabView.a("自定义时长");
        this.shootTabView.a("拍15秒");
        this.shootTabView.a("拍30秒");
        this.shootTabView.a("拍60秒");
        this.shootTabView.a("拍3分钟");
        this.shootTabView.a("拍15分钟");
        this.shootTabView.a("拍60分钟");
        this.startShootView.setTabText(this.shootTabView.getTabText());
        if (z4) {
            this.R.S0('G' + String.valueOf(this.g0));
        } else {
            this.R.S0('G' + String.valueOf(0));
        }
        this.startShootView.e("拍30秒");
        this.R.R0(this.startShootView.getCmd());
        this.shootTabView.invalidate();
        m().postDelayed(new t0(), 200L);
    }

    public void Z5() {
        this.myImgVideoBannerView.setLoopTime(this.n.getProductLoopTime());
        this.D0.o1(this.n);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a5() {
        l();
        TieZhiPop tieZhiPop = new TieZhiPop(this);
        this.Y0 = tieZhiPop;
        tieZhiPop.S(new y1());
        this.Y0.N0(this.pendantView);
        this.Y0.P0(this.shootVideoCameraTouchView);
    }

    public void a6() {
        glide.r_.a.d.f0 f0Var = new glide.r_.a.d.f0();
        f0Var.h(0);
        f0Var.g(this.U1);
        f0Var.e(this.n);
        q.a.a.c.c().l(f0Var);
        this.D0.o1(this.n);
        this.R.S0("k" + this.n.getProductVolume() + "");
        if (this.n.isOpenProductVolume()) {
            this.R.U0("前景音量：" + this.n.getProductVolume() + "%");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b5() {
        if (this.S == null) {
            l();
            RemoteControlPop remoteControlPop = new RemoteControlPop(this, this.M, this.L);
            this.S = remoteControlPop;
            remoteControlPop.i0(new w2());
        }
        l();
        if (glide.w_.a.m.c.L(this)) {
            l();
            new RemoteControlConnectPop(this, 0, 0);
        }
        l();
        PmdPop pmdPop = new PmdPop(this);
        this.l = pmdPop;
        pmdPop.x0(new y2());
        ZbSettingPop zbSettingPop = new ZbSettingPop(this);
        this.k = zbSettingPop;
        zbSettingPop.B0(this.pendantView);
        l();
        BeautyPop beautyPop = new BeautyPop(this);
        this.m = beautyPop;
        beautyPop.r0(new z2());
        if (this.n.isShowYqm()) {
            this.llYqm.setVisibility(0);
            m().removeCallbacks(this.Z0);
            m().postDelayed(this.Z0, 10000L);
        } else {
            this.llYqm.setVisibility(8);
        }
        this.k.K0(this.n);
        this.k.z0(new a3());
    }

    public final void b6(TemplateEntity templateEntity) {
        if (this.R.u0()) {
            return;
        }
        templateEntity.getCreateTime();
        this.h = 0;
        c6(templateEntity, 0);
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void bgBeanSettingChange(glide.r_.a.d.h hVar) {
        BgBean a5 = hVar.a();
        switch (hVar.b()) {
            case 1:
                this.n.setZbType(a5.getKtMode());
                this.o = glide.w_.a.m.f.a(this.n);
                this.k.K0(this.n);
                f6(true, true);
                return;
            case 2:
            case 5:
            default:
                return;
            case 3:
                boolean c5 = hVar.c();
                this.m1 = c5;
                this.shootVideoCameraTouchView.setIsShowDjwFrame(c5);
                if (this.shootVideoCameraTouchView.f0()) {
                    if (this.m1) {
                        glide.w_.a.m.b.f("裁剪状态下不能显示手机边框");
                    }
                    this.u.x0(this.m1);
                }
                this.shootVideoCameraTouchView.b0();
                this.R.R0(this.shootVideoCameraTouchView.g0() ? 517 : 518);
                return;
            case 4:
                if (this.R.e0() != a5.getDjwTier()) {
                    this.R.e1(a5.getDjwTier());
                    this.R.A1("", false);
                    return;
                }
                return;
            case 6:
                this.R.A1("", false);
                return;
            case 7:
                this.Y.setBgPlayEndEffect(0);
                if (this.shootVideoCamera.getMediaPlayer() != null) {
                    if (!this.shootVideoCamera.getMediaPlayer().isPlaying()) {
                        this.shootVideoCamera.getMediaPlayer().start();
                    }
                    this.shootVideoCamera.getMediaPlayer().setLooping(true);
                    return;
                }
                return;
            case 8:
                this.Y.setBgPlayEndEffect(1);
                if (this.shootVideoCamera.getMediaPlayer() != null) {
                    this.shootVideoCamera.getMediaPlayer().setLooping(false);
                    return;
                }
                return;
            case 9:
                this.shootVideoCameraTouchView.W();
                return;
        }
    }

    public void c5() {
        if (glide.r_.a.n.d.d) {
            this.myImgVideoBannerView.k(false);
        } else {
            this.myImgVideoBannerView.k(this.n.isProductLoop());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x033a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0387 A[Catch: all -> 0x064b, TryCatch #5 {, blocks: (B:4:0x0005, B:9:0x0017, B:11:0x0052, B:13:0x0056, B:14:0x0059, B:16:0x0065, B:18:0x0079, B:20:0x007f, B:21:0x0081, B:22:0x0083, B:26:0x00c7, B:28:0x00da, B:30:0x00e2, B:32:0x00ec, B:34:0x00f2, B:35:0x0106, B:37:0x010a, B:39:0x0118, B:40:0x011b, B:41:0x0154, B:43:0x01ae, B:44:0x01b5, B:46:0x01c6, B:47:0x01cc, B:49:0x01d2, B:51:0x01e2, B:52:0x01e7, B:57:0x01fb, B:60:0x0205, B:65:0x020e, B:68:0x0212, B:71:0x0217, B:73:0x0232, B:75:0x023e, B:77:0x0244, B:79:0x024b, B:80:0x024e, B:81:0x0250, B:83:0x026b, B:85:0x0275, B:87:0x0286, B:88:0x028f, B:90:0x02ab, B:94:0x02b7, B:96:0x02c8, B:98:0x02d0, B:108:0x02f7, B:109:0x0334, B:112:0x033c, B:113:0x0342, B:115:0x0387, B:117:0x038d, B:118:0x03d9, B:120:0x03df, B:122:0x03f1, B:124:0x0401, B:126:0x040b, B:127:0x0412, B:129:0x041e, B:131:0x042e, B:133:0x0438, B:134:0x043f, B:136:0x044b, B:138:0x045b, B:140:0x0465, B:141:0x046c, B:143:0x0478, B:145:0x0488, B:147:0x0492, B:148:0x0499, B:150:0x04a5, B:152:0x04b5, B:154:0x04bf, B:155:0x04c6, B:158:0x04d2, B:161:0x04e2, B:164:0x04ec, B:171:0x04f5, B:172:0x04fd, B:174:0x0503, B:177:0x0511, B:184:0x0533, B:180:0x0537, B:188:0x053b, B:190:0x0553, B:191:0x0559, B:193:0x055f, B:194:0x056d, B:196:0x0573, B:202:0x058d, B:203:0x0591, B:205:0x0597, B:208:0x05a3, B:211:0x05b1, B:214:0x05cf, B:229:0x05d6, B:230:0x05ef, B:232:0x05fb, B:234:0x0609, B:237:0x062a, B:246:0x0313, B:253:0x031b, B:254:0x031e, B:261:0x031f), top: B:3:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03df A[Catch: all -> 0x064b, TryCatch #5 {, blocks: (B:4:0x0005, B:9:0x0017, B:11:0x0052, B:13:0x0056, B:14:0x0059, B:16:0x0065, B:18:0x0079, B:20:0x007f, B:21:0x0081, B:22:0x0083, B:26:0x00c7, B:28:0x00da, B:30:0x00e2, B:32:0x00ec, B:34:0x00f2, B:35:0x0106, B:37:0x010a, B:39:0x0118, B:40:0x011b, B:41:0x0154, B:43:0x01ae, B:44:0x01b5, B:46:0x01c6, B:47:0x01cc, B:49:0x01d2, B:51:0x01e2, B:52:0x01e7, B:57:0x01fb, B:60:0x0205, B:65:0x020e, B:68:0x0212, B:71:0x0217, B:73:0x0232, B:75:0x023e, B:77:0x0244, B:79:0x024b, B:80:0x024e, B:81:0x0250, B:83:0x026b, B:85:0x0275, B:87:0x0286, B:88:0x028f, B:90:0x02ab, B:94:0x02b7, B:96:0x02c8, B:98:0x02d0, B:108:0x02f7, B:109:0x0334, B:112:0x033c, B:113:0x0342, B:115:0x0387, B:117:0x038d, B:118:0x03d9, B:120:0x03df, B:122:0x03f1, B:124:0x0401, B:126:0x040b, B:127:0x0412, B:129:0x041e, B:131:0x042e, B:133:0x0438, B:134:0x043f, B:136:0x044b, B:138:0x045b, B:140:0x0465, B:141:0x046c, B:143:0x0478, B:145:0x0488, B:147:0x0492, B:148:0x0499, B:150:0x04a5, B:152:0x04b5, B:154:0x04bf, B:155:0x04c6, B:158:0x04d2, B:161:0x04e2, B:164:0x04ec, B:171:0x04f5, B:172:0x04fd, B:174:0x0503, B:177:0x0511, B:184:0x0533, B:180:0x0537, B:188:0x053b, B:190:0x0553, B:191:0x0559, B:193:0x055f, B:194:0x056d, B:196:0x0573, B:202:0x058d, B:203:0x0591, B:205:0x0597, B:208:0x05a3, B:211:0x05b1, B:214:0x05cf, B:229:0x05d6, B:230:0x05ef, B:232:0x05fb, B:234:0x0609, B:237:0x062a, B:246:0x0313, B:253:0x031b, B:254:0x031e, B:261:0x031f), top: B:3:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0503 A[Catch: all -> 0x064b, TryCatch #5 {, blocks: (B:4:0x0005, B:9:0x0017, B:11:0x0052, B:13:0x0056, B:14:0x0059, B:16:0x0065, B:18:0x0079, B:20:0x007f, B:21:0x0081, B:22:0x0083, B:26:0x00c7, B:28:0x00da, B:30:0x00e2, B:32:0x00ec, B:34:0x00f2, B:35:0x0106, B:37:0x010a, B:39:0x0118, B:40:0x011b, B:41:0x0154, B:43:0x01ae, B:44:0x01b5, B:46:0x01c6, B:47:0x01cc, B:49:0x01d2, B:51:0x01e2, B:52:0x01e7, B:57:0x01fb, B:60:0x0205, B:65:0x020e, B:68:0x0212, B:71:0x0217, B:73:0x0232, B:75:0x023e, B:77:0x0244, B:79:0x024b, B:80:0x024e, B:81:0x0250, B:83:0x026b, B:85:0x0275, B:87:0x0286, B:88:0x028f, B:90:0x02ab, B:94:0x02b7, B:96:0x02c8, B:98:0x02d0, B:108:0x02f7, B:109:0x0334, B:112:0x033c, B:113:0x0342, B:115:0x0387, B:117:0x038d, B:118:0x03d9, B:120:0x03df, B:122:0x03f1, B:124:0x0401, B:126:0x040b, B:127:0x0412, B:129:0x041e, B:131:0x042e, B:133:0x0438, B:134:0x043f, B:136:0x044b, B:138:0x045b, B:140:0x0465, B:141:0x046c, B:143:0x0478, B:145:0x0488, B:147:0x0492, B:148:0x0499, B:150:0x04a5, B:152:0x04b5, B:154:0x04bf, B:155:0x04c6, B:158:0x04d2, B:161:0x04e2, B:164:0x04ec, B:171:0x04f5, B:172:0x04fd, B:174:0x0503, B:177:0x0511, B:184:0x0533, B:180:0x0537, B:188:0x053b, B:190:0x0553, B:191:0x0559, B:193:0x055f, B:194:0x056d, B:196:0x0573, B:202:0x058d, B:203:0x0591, B:205:0x0597, B:208:0x05a3, B:211:0x05b1, B:214:0x05cf, B:229:0x05d6, B:230:0x05ef, B:232:0x05fb, B:234:0x0609, B:237:0x062a, B:246:0x0313, B:253:0x031b, B:254:0x031e, B:261:0x031f), top: B:3:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0553 A[Catch: all -> 0x064b, TryCatch #5 {, blocks: (B:4:0x0005, B:9:0x0017, B:11:0x0052, B:13:0x0056, B:14:0x0059, B:16:0x0065, B:18:0x0079, B:20:0x007f, B:21:0x0081, B:22:0x0083, B:26:0x00c7, B:28:0x00da, B:30:0x00e2, B:32:0x00ec, B:34:0x00f2, B:35:0x0106, B:37:0x010a, B:39:0x0118, B:40:0x011b, B:41:0x0154, B:43:0x01ae, B:44:0x01b5, B:46:0x01c6, B:47:0x01cc, B:49:0x01d2, B:51:0x01e2, B:52:0x01e7, B:57:0x01fb, B:60:0x0205, B:65:0x020e, B:68:0x0212, B:71:0x0217, B:73:0x0232, B:75:0x023e, B:77:0x0244, B:79:0x024b, B:80:0x024e, B:81:0x0250, B:83:0x026b, B:85:0x0275, B:87:0x0286, B:88:0x028f, B:90:0x02ab, B:94:0x02b7, B:96:0x02c8, B:98:0x02d0, B:108:0x02f7, B:109:0x0334, B:112:0x033c, B:113:0x0342, B:115:0x0387, B:117:0x038d, B:118:0x03d9, B:120:0x03df, B:122:0x03f1, B:124:0x0401, B:126:0x040b, B:127:0x0412, B:129:0x041e, B:131:0x042e, B:133:0x0438, B:134:0x043f, B:136:0x044b, B:138:0x045b, B:140:0x0465, B:141:0x046c, B:143:0x0478, B:145:0x0488, B:147:0x0492, B:148:0x0499, B:150:0x04a5, B:152:0x04b5, B:154:0x04bf, B:155:0x04c6, B:158:0x04d2, B:161:0x04e2, B:164:0x04ec, B:171:0x04f5, B:172:0x04fd, B:174:0x0503, B:177:0x0511, B:184:0x0533, B:180:0x0537, B:188:0x053b, B:190:0x0553, B:191:0x0559, B:193:0x055f, B:194:0x056d, B:196:0x0573, B:202:0x058d, B:203:0x0591, B:205:0x0597, B:208:0x05a3, B:211:0x05b1, B:214:0x05cf, B:229:0x05d6, B:230:0x05ef, B:232:0x05fb, B:234:0x0609, B:237:0x062a, B:246:0x0313, B:253:0x031b, B:254:0x031e, B:261:0x031f), top: B:3:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x05fb A[Catch: all -> 0x064b, TryCatch #5 {, blocks: (B:4:0x0005, B:9:0x0017, B:11:0x0052, B:13:0x0056, B:14:0x0059, B:16:0x0065, B:18:0x0079, B:20:0x007f, B:21:0x0081, B:22:0x0083, B:26:0x00c7, B:28:0x00da, B:30:0x00e2, B:32:0x00ec, B:34:0x00f2, B:35:0x0106, B:37:0x010a, B:39:0x0118, B:40:0x011b, B:41:0x0154, B:43:0x01ae, B:44:0x01b5, B:46:0x01c6, B:47:0x01cc, B:49:0x01d2, B:51:0x01e2, B:52:0x01e7, B:57:0x01fb, B:60:0x0205, B:65:0x020e, B:68:0x0212, B:71:0x0217, B:73:0x0232, B:75:0x023e, B:77:0x0244, B:79:0x024b, B:80:0x024e, B:81:0x0250, B:83:0x026b, B:85:0x0275, B:87:0x0286, B:88:0x028f, B:90:0x02ab, B:94:0x02b7, B:96:0x02c8, B:98:0x02d0, B:108:0x02f7, B:109:0x0334, B:112:0x033c, B:113:0x0342, B:115:0x0387, B:117:0x038d, B:118:0x03d9, B:120:0x03df, B:122:0x03f1, B:124:0x0401, B:126:0x040b, B:127:0x0412, B:129:0x041e, B:131:0x042e, B:133:0x0438, B:134:0x043f, B:136:0x044b, B:138:0x045b, B:140:0x0465, B:141:0x046c, B:143:0x0478, B:145:0x0488, B:147:0x0492, B:148:0x0499, B:150:0x04a5, B:152:0x04b5, B:154:0x04bf, B:155:0x04c6, B:158:0x04d2, B:161:0x04e2, B:164:0x04ec, B:171:0x04f5, B:172:0x04fd, B:174:0x0503, B:177:0x0511, B:184:0x0533, B:180:0x0537, B:188:0x053b, B:190:0x0553, B:191:0x0559, B:193:0x055f, B:194:0x056d, B:196:0x0573, B:202:0x058d, B:203:0x0591, B:205:0x0597, B:208:0x05a3, B:211:0x05b1, B:214:0x05cf, B:229:0x05d6, B:230:0x05ef, B:232:0x05fb, B:234:0x0609, B:237:0x062a, B:246:0x0313, B:253:0x031b, B:254:0x031e, B:261:0x031f), top: B:3:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0313 A[Catch: all -> 0x064b, TRY_ENTER, TryCatch #5 {, blocks: (B:4:0x0005, B:9:0x0017, B:11:0x0052, B:13:0x0056, B:14:0x0059, B:16:0x0065, B:18:0x0079, B:20:0x007f, B:21:0x0081, B:22:0x0083, B:26:0x00c7, B:28:0x00da, B:30:0x00e2, B:32:0x00ec, B:34:0x00f2, B:35:0x0106, B:37:0x010a, B:39:0x0118, B:40:0x011b, B:41:0x0154, B:43:0x01ae, B:44:0x01b5, B:46:0x01c6, B:47:0x01cc, B:49:0x01d2, B:51:0x01e2, B:52:0x01e7, B:57:0x01fb, B:60:0x0205, B:65:0x020e, B:68:0x0212, B:71:0x0217, B:73:0x0232, B:75:0x023e, B:77:0x0244, B:79:0x024b, B:80:0x024e, B:81:0x0250, B:83:0x026b, B:85:0x0275, B:87:0x0286, B:88:0x028f, B:90:0x02ab, B:94:0x02b7, B:96:0x02c8, B:98:0x02d0, B:108:0x02f7, B:109:0x0334, B:112:0x033c, B:113:0x0342, B:115:0x0387, B:117:0x038d, B:118:0x03d9, B:120:0x03df, B:122:0x03f1, B:124:0x0401, B:126:0x040b, B:127:0x0412, B:129:0x041e, B:131:0x042e, B:133:0x0438, B:134:0x043f, B:136:0x044b, B:138:0x045b, B:140:0x0465, B:141:0x046c, B:143:0x0478, B:145:0x0488, B:147:0x0492, B:148:0x0499, B:150:0x04a5, B:152:0x04b5, B:154:0x04bf, B:155:0x04c6, B:158:0x04d2, B:161:0x04e2, B:164:0x04ec, B:171:0x04f5, B:172:0x04fd, B:174:0x0503, B:177:0x0511, B:184:0x0533, B:180:0x0537, B:188:0x053b, B:190:0x0553, B:191:0x0559, B:193:0x055f, B:194:0x056d, B:196:0x0573, B:202:0x058d, B:203:0x0591, B:205:0x0597, B:208:0x05a3, B:211:0x05b1, B:214:0x05cf, B:229:0x05d6, B:230:0x05ef, B:232:0x05fb, B:234:0x0609, B:237:0x062a, B:246:0x0313, B:253:0x031b, B:254:0x031e, B:261:0x031f), top: B:3:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void c6(com.luxin.yichuang.template.db.entity.TemplateEntity r20, int r21) {
        /*
            Method dump skipped, instructions count: 1614
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.act.LmZbActivity.c6(com.luxin.yichuang.template.db.entity.TemplateEntity, int):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:1904:0x1709, code lost:
    
        r23 = r6;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:688:0x19f2. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:689:0x19f5. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:690:0x19f8. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:691:0x19fb. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1474:0x1cf3  */
    /* JADX WARN: Removed duplicated region for block: B:1793:0x1591  */
    /* JADX WARN: Removed duplicated region for block: B:1854:0x15a5  */
    /* JADX WARN: Removed duplicated region for block: B:1882:0x1659  */
    /* JADX WARN: Removed duplicated region for block: B:1925:0x170c  */
    /* JADX WARN: Removed duplicated region for block: B:664:0x19ac  */
    /* JADX WARN: Removed duplicated region for block: B:674:0x19d6  */
    /* JADX WARN: Removed duplicated region for block: B:697:0x1d36 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:698:0x1d37  */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v166 */
    /* JADX WARN: Type inference failed for: r2v167 */
    /* JADX WARN: Type inference failed for: r2v168 */
    /* JADX WARN: Type inference failed for: r2v170 */
    /* JADX WARN: Type inference failed for: r2v28, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v79 */
    @q.a.a.l(threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void controllerCmdEvent(glide.r_.a.d.k r36) {
        /*
            Method dump skipped, instructions count: 11870
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.act.LmZbActivity.controllerCmdEvent(glide.r_.a.d.k):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d6(String str) {
        if (glide.r_.a.g.f.c || this.N0 || this.c1.o()) {
            return;
        }
        LocusAnimPop locusAnimPop = this.M0;
        if (locusAnimPop != null && locusAnimPop.c2()) {
            v5(true);
            this.M0.a0();
            this.N0 = true;
            l6(false);
            return;
        }
        if (this.Y.isProtect()) {
            glide.w_.a.m.b.e(glide.r_.a.p.z.c(this.Y));
            return;
        }
        LocusAnimPop locusAnimPop2 = this.M0;
        if (locusAnimPop2 != null && locusAnimPop2.m2()) {
            this.M0.M1();
        }
        if (this.b1.o()) {
            this.b1.f();
        }
        if (this.d1.o()) {
            this.d1.f();
        }
        this.b1.n0(null);
        this.D0.b0(findViewById(R.id.view_edit_pop_anchor));
        this.D0.l1(this.g, this.h, this.n.isOpenProduct(), this.myImgVideoBannerView.getCurrentItem());
        this.E0 = true;
        glide.r_.a.n.d.d = true;
        this.D0.k1(str);
        this.D0.o1(this.n);
        l6(false);
        this.llLiveModelContainer.setVisibility(0);
        glide.r_.a.n.d.f375f = str;
        this.E0 = true;
        glide.r_.a.n.d.d = true;
        this.shootVideoCameraTouchView.setEditTier(true);
        this.R.g1(true);
        this.shootVideoCameraTouchView.setEditTier(str);
        glide.r_.a.g.f.a = this.e0;
        this.myImgVideoBannerView.q();
        if (glide.w_.a.m.i.a("is_show_yj_jc")) {
            return;
        }
        l();
        GuideShowPop2 guideShowPop2 = new GuideShowPop2(this);
        guideShowPop2.f0(this.D0.B0());
        guideShowPop2.e0(this.D0.I0());
        guideShowPop2.a0();
        glide.w_.a.m.i.j("is_show_yj_jc", true);
    }

    public final void e5() {
        glide.r_.a.h.c.b(new y3());
    }

    public final void e6(boolean z4, boolean z5) {
        this.R.B1(z4, z5);
        this.R.C1(this.n.getZbType());
        TierSelPop tierSelPop = this.D0;
        if (tierSelPop != null) {
            tierSelPop.c1(this.n.getZbTypeStr());
            this.D0.b1(this.n.getZbType());
        }
        ZbSettingPop zbSettingPop = this.k;
        if (zbSettingPop != null) {
            zbSettingPop.M0();
        }
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void eventString(glide.r_.a.d.p pVar) {
        if (pVar.a().equals("theme_thumbnail_and_update_compelete")) {
            TemplateEntity w4 = glide.r_.a.n.g.s.i().w();
            if (w4.getId().equals(this.g.getId())) {
                if (!TextUtils.isEmpty(w4.getTemplateThumbnailUrl())) {
                    this.g.setTemplateThumbnailUrl(w4.getTemplateThumbnailUrl());
                }
                String bgBeanJson = w4.getBgBeanJson();
                this.g.setBgBeanJson(bgBeanJson);
                List list = (List) this.j.fromJson(bgBeanJson, new e(this).getType());
                this.i.clear();
                this.i.addAll(list);
                BgBean bgBean = this.i.get(this.h);
                this.Y = bgBean;
                this.R.z1(bgBean, this.g.getFinalIsYanBo());
                return;
            }
            return;
        }
        if (!pVar.a().equals("zb_setting_config_change_refresh")) {
            if (pVar.a().equals("close_the_theme_selected_view")) {
                this.theThemeSelectedView.g();
                return;
            } else {
                if (!pVar.a().equals("show_theme_edit") || this.E0) {
                    return;
                }
                this.theThemeSelectedView.l();
                return;
            }
        }
        ZbSettingPop zbSettingPop = this.k;
        if (zbSettingPop != null) {
            zbSettingPop.K0(this.n);
            this.R.S0('B' + this.n.getSelPortraitTransitions() + "-" + this.n.getSelPendantTransitions());
        }
    }

    public void f5() {
        if (this.myImgVideoBannerView.getTestDataVideo().size() <= 0) {
            this.flForgroundContainer.setVisibility(4);
            this.myImgVideoBannerView.k(false);
            return;
        }
        glide.r_.a.d.f0 f0Var = new glide.r_.a.d.f0();
        f0Var.h(0);
        f0Var.e(this.n);
        if (this.n.isOpenProduct()) {
            c5();
            this.flForgroundContainer.setVisibility(0);
            this.R.R0(304);
            f0Var.g(true);
        } else {
            this.myImgVideoBannerView.k(false);
            this.flForgroundContainer.setVisibility(4);
            this.R.R0(305);
            f0Var.g(false);
        }
        q.a.a.c.c().l(f0Var);
        this.D0.o1(this.n);
    }

    public final void f6(boolean z4, boolean z5) {
        this.R.B1(z4, z5);
        TierSelPop tierSelPop = this.D0;
        if (tierSelPop != null) {
            tierSelPop.c1(this.n.getZbTypeStr());
        }
        ZbSettingPop zbSettingPop = this.k;
        if (zbSettingPop != null) {
            zbSettingPop.M0();
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void finish() {
        glide.r_.a.n.d.d();
        glide.r_.a.n.d.b = "";
        glide.w_.a.m.i.k("template_quit_sel_bg_index", this.h);
        glide.w_.a.m.i.l("template_quit_sel_id", this.g.getId().longValue());
        super.finish();
    }

    public final void g5(boolean z4) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(1);
        arrayList.add(2);
        arrayList.add(3);
        int indexOf = arrayList.indexOf(Integer.valueOf(this.n.getZbType())) + 1;
        if (indexOf >= arrayList.size()) {
            indexOf = 0;
        }
        this.n.setZbType(((Integer) arrayList.get(indexOf)).intValue());
        this.o = glide.w_.a.m.f.a(this.n);
        this.k.K0(this.n);
        e6(true, true);
    }

    public final void g6(boolean z4) {
        if (z4) {
            glide.r_.a.g.a.a = false;
            glide.r_.a.g.a.b = (int) (glide.w_.a.m.c.y() * 1.7777778f);
            this.rlFrame.getLayoutParams().height = glide.r_.a.g.a.b;
            this.shootVideoCamera.k();
            this.V0 = LSODataSizeType.TYPE_1080P;
            if (glide.w_.a.m.c.y() < 1080) {
                this.V0 = LSODataSizeType.TYPE_720P;
            }
            this.sToolbar.getLayoutParams().height = (glide.w_.a.m.c.i(47.0f) * 7) + glide.w_.a.m.c.i(110.0f);
        } else {
            glide.r_.a.g.a.a = true;
            glide.r_.a.g.a.b = glide.w_.a.m.c.x();
            this.rlFrame.getLayoutParams().height = glide.r_.a.g.a.b;
            this.shootVideoCamera.l();
            this.V0 = LSODataSizeType.TYPE_FULL;
            this.sToolbar.getLayoutParams().height = (glide.w_.a.m.c.i(47.0f) * 9) + glide.w_.a.m.c.i(130.0f);
        }
        this.flMarquee.e();
        this.R.Z();
        z4();
        this.x = null;
        finish();
        this.rlFrame.requestLayout();
        this.L1 = true;
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void gcSetChange(glide.r_.a.d.s sVar) {
        switch (sVar.f()) {
            case 1:
                MediaPlayer mediaPlayer = this.c0;
                if (mediaPlayer != null) {
                    mediaPlayer.setLooping(glide.r_.a.n.e.c == 2);
                    return;
                }
                return;
            case 2:
                glide.w_.a.m.a.b("aaat", "SoundEffectConfig.isShowGc:" + glide.r_.a.n.e.b);
                G4();
                return;
            case 3:
                this.lrcView.setGcLineType(sVar.b());
                this.lrcView.requestLayout();
                return;
            case 4:
                this.lrcView.setGcTextSize(sVar.d());
                this.lrcView.requestLayout();
                return;
            case 5:
                this.lrcView.setGcTextColor(sVar.a());
                this.lrcView.requestLayout();
                return;
            case 6:
                this.lrcView.setGcTextType(sVar.e());
                this.lrcView.requestLayout();
                return;
            case 7:
                ZbSettingConfig zbSettingConfig = (ZbSettingConfig) glide.w_.a.m.f.b(this.o, ZbSettingConfig.class);
                ZbSettingConfig zbSettingConfig2 = this.n;
                if (zbSettingConfig2 == null || zbSettingConfig == null) {
                    return;
                }
                zbSettingConfig2.setSoundEffectVolume(sVar.g());
                if (this.n.getSoundEffectVolume() != zbSettingConfig.getSoundEffectVolume()) {
                    if (this.c0 != null) {
                        float soundEffectVolume = this.n.getSoundEffectVolume() / 100.0f;
                        if (glide.w_.a.m.i.a("is_close_voice")) {
                            soundEffectVolume = 0.0f;
                        }
                        this.c0.setVolume(soundEffectVolume, soundEffectVolume);
                    }
                    this.R.S0("H1_" + this.n.getSoundEffectVolume());
                    this.o = glide.w_.a.m.f.a(this.n);
                    return;
                }
                return;
            case 8:
                this.lrcView.setGcShowType(sVar.c());
                this.lrcView.requestLayout();
                return;
            default:
                return;
        }
    }

    public final void h5() {
        i5(true, false);
    }

    public final void h6() {
        DjwPop djwPop = this.u;
        if (djwPop != null) {
            djwPop.v0(this.L);
            this.u.w0(this.Y);
            this.u.x0(this.m1);
            this.u.a0();
        }
    }

    public final void i5(boolean z4, boolean z5) {
        LSOSegmentLiveTest lSOSegmentLiveTest = this.shootVideoCamera;
        if (lSOSegmentLiveTest != null && lSOSegmentLiveTest.isBackGroundAdding()) {
            if (z4) {
                glide.w_.a.m.b.f("您切换场景过快~");
            } else {
                this.R.U0("您切换场景过快~");
            }
            J6();
            return;
        }
        if (this.i.size() <= 1) {
            j5(true, true);
            return;
        }
        if (this.R.u0()) {
            return;
        }
        int i4 = this.h;
        if (i4 > 0) {
            this.h = i4 - 1;
        } else {
            if (!z5) {
                j5(true, true);
                return;
            }
            this.h = this.i.size() - 1;
        }
        glide.t_.a.f.b("lastBg_selBgPosition:" + this.h);
        this.Z = 2;
        c6(this.g, this.h);
    }

    public void i6(BgBean.ProductBean productBean) {
        glide.w_.a.m.a.f("testsss", "走了showForeGround");
        if (this.v1) {
            return;
        }
        this.v1 = true;
        if (productBean.getWidth() == 0 || productBean.getHeight() == 0 || productBean.getLayoutPoint() == null) {
            glide.g_.a.e i4 = glide.g_.a.b.w(this).i();
            i4.G0(productBean.getProductPath());
            i4.x0(new o0(productBean));
            return;
        }
        int width = productBean.getWidth();
        int height = productBean.getHeight();
        int[] layoutPoint = productBean.getLayoutPoint();
        float angle = productBean.getAngle();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.myImgVideoBannerView.getLayoutParams();
        layoutParams.width = width;
        layoutParams.height = height;
        layoutParams.gravity = 0;
        layoutParams.setMargins(layoutPoint[0], layoutPoint[1], glide.w_.a.m.c.y() - layoutPoint[2], glide.w_.a.m.c.x() - layoutPoint[3]);
        this.myImgVideoBannerView.setLayoutParams(layoutParams);
        this.myImgVideoBannerView.requestLayout();
        this.myImgVideoBannerView.setRotation(angle);
        this.myImgVideoBannerView.post(new p0(productBean));
    }

    public final synchronized void j5(boolean z4, boolean z5) {
        LSOSegmentLiveTest lSOSegmentLiveTest = this.shootVideoCamera;
        if (lSOSegmentLiveTest != null && lSOSegmentLiveTest.isBackGroundAdding()) {
            if (z4) {
                glide.w_.a.m.b.f("您切换场景过快~");
            } else {
                this.R.U0("您切换场景过快~");
            }
            J6();
            return;
        }
        if (glide.r_.a.n.g.s.i().m().size() > 1) {
            this.Z = 0;
            this.theThemeSelectedView.i(z4, z5);
            return;
        }
        if (z5) {
            if (this.i.size() > 1) {
                c6(this.g, this.i.size() - 1);
            } else if (z4) {
                glide.w_.a.m.b.f("没有更多场景了，请先添加场景~");
            } else {
                this.R.U0("没有更多场景了，请先添加场景~");
            }
        } else if (z4) {
            glide.w_.a.m.b.f("没有更多场景组了，请先添加场景组~");
        } else {
            this.R.U0("没有更多场景组了，请先添加场景组~");
        }
    }

    public void j6(boolean z4) {
        if (!z4) {
            if (glide.r_.a.n.d.k && glide.r_.a.n.d.j("A") != null) {
                for (glide.a_.c_.m1 m1Var : this.shootVideoCamera.getOverLayerList()) {
                    if (!TextUtils.isEmpty(m1Var.T()) && Long.parseLong(m1Var.T()) == glide.r_.a.n.d.j("A").getId().longValue()) {
                        m1Var.G0(false);
                        if (glide.r_.a.n.d.j("A").getIsVideo()) {
                            m1Var.V().b(0.0f);
                        }
                    }
                }
            }
            if (glide.r_.a.n.d.l && glide.r_.a.n.d.j("B") != null) {
                for (glide.a_.c_.m1 m1Var2 : this.shootVideoCamera.getOverLayerList()) {
                    if (!TextUtils.isEmpty(m1Var2.T()) && Long.parseLong(m1Var2.T()) == glide.r_.a.n.d.j("B").getId().longValue()) {
                        m1Var2.G0(false);
                        if (glide.r_.a.n.d.j("B").getIsVideo()) {
                            m1Var2.V().b(0.0f);
                        }
                    }
                }
            }
            if (glide.r_.a.n.d.m && glide.r_.a.n.d.j("C") != null) {
                for (glide.a_.c_.m1 m1Var3 : this.shootVideoCamera.getOverLayerList()) {
                    if (!TextUtils.isEmpty(m1Var3.T()) && Long.parseLong(m1Var3.T()) == glide.r_.a.n.d.j("C").getId().longValue()) {
                        m1Var3.G0(false);
                        if (glide.r_.a.n.d.j("C").getIsVideo()) {
                            m1Var3.V().b(0.0f);
                        }
                    }
                }
            }
            if (glide.r_.a.n.d.n && glide.r_.a.n.d.j("U") != null) {
                for (glide.a_.c_.m1 m1Var4 : this.shootVideoCamera.getOverLayerList()) {
                    if (!TextUtils.isEmpty(m1Var4.T()) && Long.parseLong(m1Var4.T()) == glide.r_.a.n.d.j("U").getId().longValue()) {
                        m1Var4.G0(false);
                        if (glide.r_.a.n.d.j("U").getIsVideo()) {
                            m1Var4.V().b(0.0f);
                        }
                    }
                }
            }
            if (glide.r_.a.n.d.o && glide.r_.a.n.d.j("V") != null) {
                for (glide.a_.c_.m1 m1Var5 : this.shootVideoCamera.getOverLayerList()) {
                    if (!TextUtils.isEmpty(m1Var5.T()) && Long.parseLong(m1Var5.T()) == glide.r_.a.n.d.j("V").getId().longValue()) {
                        m1Var5.G0(false);
                        if (glide.r_.a.n.d.j("V").getIsVideo()) {
                            m1Var5.V().b(0.0f);
                        }
                    }
                }
            }
            if (!glide.r_.a.n.d.p || glide.r_.a.n.d.j("W") == null) {
                return;
            }
            for (glide.a_.c_.m1 m1Var6 : this.shootVideoCamera.getOverLayerList()) {
                if (!TextUtils.isEmpty(m1Var6.T()) && Long.parseLong(m1Var6.T()) == glide.r_.a.n.d.j("W").getId().longValue()) {
                    m1Var6.G0(false);
                    if (glide.r_.a.n.d.j("W").getIsVideo()) {
                        m1Var6.V().b(0.0f);
                    }
                }
            }
            return;
        }
        if (glide.r_.a.n.d.k && glide.r_.a.n.d.j("A") != null) {
            for (glide.a_.c_.m1 m1Var7 : this.shootVideoCamera.getOverLayerList()) {
                if (!TextUtils.isEmpty(m1Var7.T()) && Long.parseLong(m1Var7.T()) == glide.r_.a.n.d.j("A").getId().longValue()) {
                    m1Var7.G0(true);
                    if (glide.r_.a.n.d.j("A").getIsVideo() && glide.r_.a.n.d.j("A").getIsOpenVoice()) {
                        m1Var7.V().b(Float.parseFloat(glide.r_.a.n.d.j("A").getVoiceNum() + "") / 100.0f);
                    }
                }
            }
        }
        if (glide.r_.a.n.d.l && glide.r_.a.n.d.j("B") != null) {
            for (glide.a_.c_.m1 m1Var8 : this.shootVideoCamera.getOverLayerList()) {
                if (!TextUtils.isEmpty(m1Var8.T()) && Long.parseLong(m1Var8.T()) == glide.r_.a.n.d.j("B").getId().longValue()) {
                    m1Var8.G0(true);
                    if (glide.r_.a.n.d.j("B").getIsVideo() && glide.r_.a.n.d.j("B").getIsOpenVoice()) {
                        m1Var8.V().b(Float.parseFloat(glide.r_.a.n.d.j("B").getVoiceNum() + "") / 100.0f);
                    }
                }
            }
        }
        if (glide.r_.a.n.d.m && glide.r_.a.n.d.j("C") != null) {
            for (glide.a_.c_.m1 m1Var9 : this.shootVideoCamera.getOverLayerList()) {
                if (!TextUtils.isEmpty(m1Var9.T()) && Long.parseLong(m1Var9.T()) == glide.r_.a.n.d.j("C").getId().longValue()) {
                    m1Var9.G0(true);
                    if (glide.r_.a.n.d.j("C").getIsVideo() && glide.r_.a.n.d.j("C").getIsOpenVoice()) {
                        m1Var9.V().b(Float.parseFloat(glide.r_.a.n.d.j("C").getVoiceNum() + "") / 100.0f);
                    }
                }
            }
        }
        if (glide.r_.a.n.d.n && glide.r_.a.n.d.j("U") != null) {
            for (glide.a_.c_.m1 m1Var10 : this.shootVideoCamera.getOverLayerList()) {
                if (!TextUtils.isEmpty(m1Var10.T()) && Long.parseLong(m1Var10.T()) == glide.r_.a.n.d.j("U").getId().longValue()) {
                    m1Var10.G0(true);
                    if (glide.r_.a.n.d.j("U").getIsVideo() && glide.r_.a.n.d.j("U").getIsOpenVoice()) {
                        m1Var10.V().b(Float.parseFloat(glide.r_.a.n.d.j("U").getVoiceNum() + "") / 100.0f);
                    }
                }
            }
        }
        if (glide.r_.a.n.d.o && glide.r_.a.n.d.j("V") != null) {
            for (glide.a_.c_.m1 m1Var11 : this.shootVideoCamera.getOverLayerList()) {
                if (!TextUtils.isEmpty(m1Var11.T()) && Long.parseLong(m1Var11.T()) == glide.r_.a.n.d.j("V").getId().longValue()) {
                    m1Var11.G0(true);
                    if (glide.r_.a.n.d.j("V").getIsVideo() && glide.r_.a.n.d.j("V").getIsOpenVoice()) {
                        m1Var11.V().b(Float.parseFloat(glide.r_.a.n.d.j("V").getVoiceNum() + "") / 100.0f);
                    }
                }
            }
        }
        if (!glide.r_.a.n.d.p || glide.r_.a.n.d.j("W") == null) {
            return;
        }
        for (glide.a_.c_.m1 m1Var12 : this.shootVideoCamera.getOverLayerList()) {
            if (!TextUtils.isEmpty(m1Var12.T()) && Long.parseLong(m1Var12.T()) == glide.r_.a.n.d.j("W").getId().longValue()) {
                m1Var12.G0(true);
                if (glide.r_.a.n.d.j("W").getIsVideo() && glide.r_.a.n.d.j("W").getIsOpenVoice()) {
                    m1Var12.V().b(Float.parseFloat(glide.r_.a.n.d.j("W").getVoiceNum() + "") / 100.0f);
                }
            }
        }
    }

    public final boolean k5() {
        LSOSegmentLiveTest lSOSegmentLiveTest = this.shootVideoCamera;
        return lSOSegmentLiveTest == null || lSOSegmentLiveTest.getCameraLayer() == null;
    }

    public final void k6() {
        if (this.b1.o()) {
            this.b1.f();
        }
        this.b1.n0(null);
        if (this.c1.o()) {
            this.c1.f();
        }
        if (this.d1.o()) {
            this.d1.f();
        }
        l6(false);
        this.Y0.a0();
    }

    public final void l5() {
        Timer timer = this.R0;
        if (timer != null) {
            timer.cancel();
            this.R0 = null;
        }
        SoundEffectEntity soundEffectEntity = glide.r_.a.n.e.a;
        if (soundEffectEntity != null && soundEffectEntity.getSoundEffectType() == 1) {
            MediaPlayer mediaPlayer = this.c0;
            if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
                return;
            }
            this.c0.pause();
            glide.r_.a.n.e.a.setPlay(false);
            this.R.S0("H4_" + glide.r_.a.n.e.a() + "_0");
            q.a.a.c.c().l(new glide.r_.a.d.d1());
            return;
        }
        MediaPlayer mediaPlayer2 = this.c0;
        if (mediaPlayer2 != null) {
            if (mediaPlayer2.isPlaying()) {
                this.c0.stop();
            }
            this.c0.release();
            this.c0 = null;
            this.R.S0("H4_" + glide.r_.a.n.e.a() + "_0");
            q.a.a.c.c().l(new glide.r_.a.d.x0());
        }
    }

    public final void l6(boolean z4) {
        if (z4) {
            if (this.n.isDoubleTool()) {
                this.llLeftTool.setVisibility(0);
                this.llRightTool.setVisibility(0);
                this.ivShMore.setVisibility(8);
            } else {
                this.llToolbar.setVisibility(0);
                if (!this.u1) {
                    this.ivShMore.setVisibility(0);
                }
            }
            this.ivFinish.setVisibility(0);
            this.llLiveModelContainer.setVisibility(0);
            this.ivMoreFunction.setVisibility(0);
            this.R.R0(301);
            return;
        }
        this.llToolbar.setVisibility(8);
        this.llLeftTool.setVisibility(8);
        this.llRightTool.setVisibility(8);
        this.llLiveModelContainer.setVisibility(8);
        this.ivMoreFunction.setVisibility(8);
        this.R.R0(300);
        this.ivFinish.setVisibility(8);
        this.rlBottomTool.setVisibility(8);
        this.rlBottomToolZb.setVisibility(8);
        this.shootTabView.setVisibility(8);
        this.tv_record_time.setVisibility(8);
        this.ivShMore.setVisibility(8);
    }

    public final void m5(String str) {
        n5(str, "message");
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_lm_zb;
    }

    public final void n5(String str, String str2) {
        glide.r_.a.i.f.c cVar = this.v;
        if (cVar != null) {
            cVar.e(str, str2);
        }
    }

    public final void o5(boolean z4) {
        p5(z4, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void onActivityResult(int i4, int i5, @Nullable Intent intent) {
        super.onActivityResult(i4, i5, intent);
        if (i4 == 101) {
            return;
        }
        if (i4 == 102) {
            if (i5 == -1 && this.n0 == null) {
                Intent intent2 = new Intent((Context) this, (Class<?>) RecordScreenService.class);
                this.n0 = intent2;
                intent2.putExtra("code", i5);
                this.n0.putExtra("data", intent);
                e4 e4Var = new e4(this, null);
                this.m0 = e4Var;
                bindService(this.n0, e4Var, 1);
            }
            if (i5 == 0) {
                l();
                TipPop tipPop = new TipPop(this);
                tipPop.l0("请允许屏幕录制权限，否则拍摄功能不可以正常使用");
                tipPop.g0();
                tipPop.r0();
                tipPop.p0(new z());
                tipPop.a0();
                return;
            }
            return;
        }
        if (i4 == 105) {
            glide.w_.a.m.a.b("aatt", "AddThemeBgActivity.REQUEST_CODE");
            if (intent != null) {
                this.theThemeSelectedView.g();
                d6("背景");
                return;
            }
            return;
        }
        if (i4 != 1032) {
            this.pendantView.v(i4, i5, intent);
            this.S0.t0(i4, i5, intent);
            this.i1.l0(i4, i5, intent);
            return;
        }
        glide.w_.a.m.a.b("aatt", "跳转了会员返回");
        e5();
        if (!glide.w_.a.b.b.s()) {
            this.ivVipMarkDjw.setVisibility(0);
            this.ivVipMarkFxGj.setVisibility(0);
            this.ivVipMarkTieZhi.setVisibility(0);
            this.ivVipMarkVoiceSetting.setVisibility(0);
        }
        TierSelPop tierSelPop = this.D0;
        if (tierSelPop != null) {
            tierSelPop.Q0();
        }
        BeautyPop beautyPop = this.m;
        if (beautyPop != null) {
            beautyPop.m0();
        }
        boolean z4 = glide.w_.a.b.b.l;
    }

    public void onBackPressed() {
        if (this.E0 || this.N0) {
            return;
        }
        this.ivFinish.performClick();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.tv_btn_sj, R.id.tv_btn_wlm, R.id.tv_btn_lm, R.id.tv_btn_lanm, R.id.iv_finish, R.id.iv_tool_overturn, R.id.iv_tool_overturn2, R.id.iv_tool_stickers, R.id.iv_tool_stickers2, R.id.iv_tool_tie_zi, R.id.iv_tool_tie_zi2, R.id.iv_zb_lz, R.id.iv_zb_lz2, R.id.iv_tool_setting, R.id.iv_tool_setting2, R.id.ll_tool_hide, R.id.iv_tool_beauty, R.id.iv_tool_beauty2, R.id.ll_start_zb, R.id.iv_start_edit, R.id.iv_start_edit2, R.id.iv_tool_tc, R.id.iv_tool_tc2, R.id.iv_tool_djw, R.id.iv_tool_djw2, R.id.iv_tool_controller, R.id.iv_tool_controller2, R.id.iv_tool_yun_jin, R.id.iv_tool_yun_jin2, R.id.iv_tool_fs, R.id.iv_tool_fs2, R.id.iv_tool_game, R.id.iv_tool_game2, R.id.iv_tool_countdown, R.id.iv_voice_setting, R.id.iv_voice_setting2, R.id.iv_tool_pm_bz, R.id.iv_tool_pm_bz2, R.id.iv_more_function, R.id.ll_sel_shoot_scene, R.id.tv_shoot_tip, R.id.tv_gesture_time, R.id.iv_mp_tcq, R.id.iv_mp_tcq2, R.id.ll_mp_lz_or_lp, R.id.tv_record_loop, R.id.iv_pmd, R.id.iv_pmd2, R.id.ll_tool_bg, R.id.iv_tool_fx_gj, R.id.iv_tool_fx_gj2, R.id.iv_tool_rx, R.id.iv_tool_rx2, R.id.iv_tool_Rx_ts, R.id.iv_tool_Rx_ts2, R.id.iv_tool_clock, R.id.iv_tool_clock2, R.id.iv_djw_cut_back, R.id.tv_cut_affirm})
    public void onClick(View view) {
        glide.w_.a.m.a.f("testaaa", "走进了 @OnClick");
        if (view.getId() != 2131363498 && view.getId() != 2131363425) {
            this.theThemeSelectedView.g();
        }
        if (view.getId() != 2131362817 && view.getId() != 2131362818 && this.o1.o()) {
            this.o1.f();
        }
        if (view.getId() != 2131362836 && view.getId() != 2131362837 && this.b1.o()) {
            this.b1.f();
        }
        if (view.getId() != 2131362815 && view.getId() != 2131362816 && this.c1.o()) {
            this.c1.f();
        }
        if (view.getId() != 2131362808 && view.getId() != 2131362809 && this.d1.o()) {
            this.d1.f();
        }
        if (view.getId() != 2131362804 && view.getId() != 2131362805 && this.i1.o()) {
            this.i1.f();
        }
        if (view.getId() != 2131362830 && view.getId() != 2131362831) {
            this.pendantView.r();
        }
        int id = view.getId();
        switch (id) {
            case R.id.iv_djw_cut_back /* 2131362438 */:
                if (glide.w_.a.m.i.a("djw_is_gl_set")) {
                    this.D0.K0();
                    if (this.M && this.x != null) {
                        if (this.Y.getDjwCut() == 2) {
                            Bitmap H4 = H4();
                            if (H4 != null) {
                                this.shootVideoCameraTouchView.setShowCut(true);
                                this.shootVideoCameraTouchView.setIsShowDjwFrame(false);
                                this.x.r0(H4, true);
                            } else {
                                this.x.t();
                                this.shootVideoCameraTouchView.setShowCut(false);
                                this.shootVideoCameraTouchView.setIsShowDjwFrame(this.m1);
                                this.shootVideoCameraTouchView.b0();
                            }
                        } else {
                            this.x.t();
                            this.shootVideoCameraTouchView.setShowCut(false);
                            this.shootVideoCameraTouchView.setIsShowDjwFrame(this.m1);
                            this.shootVideoCameraTouchView.b0();
                        }
                    }
                } else {
                    this.u.o0();
                    if (this.M && this.x != null) {
                        if (glide.w_.a.m.i.a("djw_is_cut")) {
                            l();
                            String str = getExternalFilesDir("djw_cut").getAbsolutePath() + File.separator + "mask.png";
                            if (glide.w_.a.m.e.r(str)) {
                                Bitmap decodeFile = BitmapFactory.decodeFile(str);
                                this.shootVideoCameraTouchView.setShowCut(true);
                                this.shootVideoCameraTouchView.setIsShowDjwFrame(false);
                                this.x.r0(decodeFile, true);
                            }
                        } else {
                            this.x.t();
                            this.shootVideoCameraTouchView.setShowCut(false);
                            this.shootVideoCameraTouchView.setIsShowDjwFrame(this.m1);
                            this.shootVideoCameraTouchView.b0();
                        }
                    }
                }
                this.llDjwCut.setVisibility(8);
                if (this.D0.J0()) {
                    this.D0.G0();
                    return;
                }
                DjwPop djwPop = this.u;
                if (djwPop != null) {
                    djwPop.a0();
                    return;
                }
                return;
            case R.id.iv_finish /* 2131362479 */:
                boolean z4 = this.e0;
                if (z4 || this.h1) {
                    if (!this.startShootView.i() && !this.h1) {
                        this.R.A0(this.e0);
                        return;
                    }
                    l();
                    TipPop tipPop = new TipPop(this);
                    tipPop.l0("当前正在录制，是否确认退出？");
                    tipPop.p0(new d3());
                    tipPop.a0();
                    return;
                }
                if (!this.p) {
                    this.R.A0(z4);
                    return;
                }
                l();
                TipPop tipPop2 = new TipPop(this);
                tipPop2.q0("下播提醒");
                tipPop2.i0("继续直播");
                tipPop2.j0("结束直播");
                tipPop2.l0("你当前正在直播中，不能退出直播间");
                tipPop2.p0(new e3());
                tipPop2.a0();
                return;
            case R.id.iv_more_function /* 2131362600 */:
                boolean z5 = !this.n.isDoubleTool();
                this.n.setDoubleTool(z5);
                if (z5) {
                    this.ivMoreFunction.setImageResource(R.drawable.icon_zb_dan_tool);
                    this.llLeftTool.setVisibility(0);
                    this.llRightTool.setVisibility(0);
                    this.llToolbar.setVisibility(8);
                    this.ivShMore.setVisibility(8);
                    return;
                }
                this.ivMoreFunction.setImageResource(R.drawable.icon_zb_shuang_tool);
                this.llLeftTool.setVisibility(8);
                this.llRightTool.setVisibility(8);
                this.llToolbar.setVisibility(0);
                if (this.u1) {
                    return;
                }
                this.ivShMore.setVisibility(0);
                return;
            case R.id.ll_mp_lz_or_lp /* 2131363246 */:
                boolean z6 = !this.U0;
                this.U0 = z6;
                if (!z6) {
                    this.ivMpLzOrLp.setImageResource(R.drawable.icon_mp_lz0);
                    this.tvMpLzOrLp.setText("拍摄模式");
                    this.ivMpTcq.setVisibility(0);
                    this.ivMpTcq2.setVisibility(0);
                    if (!TextUtils.equals(this.tvBtnText.getText().toString(), "拍照")) {
                        this.tvBtnText.setText("拍摄");
                    }
                    this.R.R0(814);
                    return;
                }
                this.ivMpLzOrLp.setImageResource(R.drawable.icon_mp_lp0);
                this.tvMpLzOrLp.setText("录屏模式");
                this.ivMpTcq.setVisibility(8);
                this.ivMpTcq2.setVisibility(8);
                v4();
                if (!TextUtils.equals(this.tvBtnText.getText().toString(), "拍照")) {
                    this.tvBtnText.setText("录屏");
                }
                this.R.R0(815);
                return;
            case R.id.ll_sel_shoot_scene /* 2131363425 */:
                this.theThemeSelectedView.l();
                return;
            case R.id.ll_start_zb /* 2131363463 */:
                if (this.p) {
                    l();
                    TipPop tipPop3 = new TipPop(this);
                    tipPop3.i0("下播");
                    tipPop3.l0("是否确认下播？");
                    tipPop3.p0(new g3());
                    tipPop3.a0();
                    return;
                }
                if (this.f1 == null) {
                    l();
                    OpenZbPop openZbPop = new OpenZbPop(this);
                    this.f1 = openZbPop;
                    openZbPop.D1(new h3());
                }
                this.f1.a0();
                return;
            case R.id.tv_btn_sj /* 2131364538 */:
                this.n.setZbType(1);
                this.o = glide.w_.a.m.f.a(this.n);
                this.k.K0(this.n);
                e6(true, true);
                return;
            case R.id.tv_btn_wlm /* 2131364555 */:
                this.n.setZbType(3);
                this.o = glide.w_.a.m.f.a(this.n);
                this.k.K0(this.n);
                e6(true, true);
                N6(false);
                return;
            case R.id.tv_cut_affirm /* 2131364666 */:
                int i4 = this.cropImageView.getCropRect().left;
                int i5 = this.cropImageView.getCropRect().top;
                int i6 = this.cropImageView.getCropRect().right;
                int i7 = this.cropImageView.getCropRect().bottom;
                glide.w_.a.m.a.b("aaat", "cropImageView_top:" + i5);
                glide.w_.a.m.a.b("aaat", "cropImageView_left:" + i4);
                glide.w_.a.m.a.b("aaat", "cropImageView_right:" + i6);
                glide.w_.a.m.a.b("aaat", "cropImageView_bottom:" + i7);
                int min = Math.min(this.G, this.H);
                int max = Math.max(this.G, this.H);
                Bitmap createBitmap = Bitmap.createBitmap(min, max, Bitmap.Config.ARGB_8888);
                createBitmap.eraseColor(0);
                Canvas canvas = new Canvas(createBitmap);
                Paint paint = new Paint();
                paint.setColor(-1);
                paint.setStyle(Paint.Style.FILL);
                canvas.drawRect(i4, i5, i6, i7, paint);
                String str2 = min + "_" + max + "_" + i4 + "_" + i5 + "_" + i6 + "_" + i7;
                if (this.D0.J0()) {
                    this.D0.Z0(str2);
                    this.D0.G0();
                } else {
                    l();
                    String str3 = getExternalFilesDir("djw_cut").getAbsolutePath() + File.separator + "mask.png";
                    glide.w_.a.m.e.e(str3);
                    glide.w_.a.m.c.P(createBitmap, str3);
                    glide.w_.a.m.i.m("djw_cut_frame_info", str2);
                    DjwPop djwPop2 = this.u;
                    if (djwPop2 != null) {
                        djwPop2.a0();
                    }
                }
                this.shootVideoCameraTouchView.setShowCut(true);
                this.shootVideoCameraTouchView.setIsShowDjwFrame(false);
                this.x.r0(createBitmap, true);
                this.llDjwCut.setVisibility(8);
                return;
            case R.id.tv_gesture_time /* 2131364827 */:
                z6();
                return;
            case R.id.tv_record_loop /* 2131365238 */:
                boolean z7 = !this.a1;
                this.a1 = z7;
                if (z7) {
                    this.tvRecordLoop.setBackgroundResource(R.drawable.shape_anim_voice_sel_bg);
                    this.tvRecordLoop.setText("自动轮播已开启");
                    this.R.R0(816);
                } else {
                    this.tvRecordLoop.setBackgroundResource(R.drawable.shape_anim_voice_sel_bg_un);
                    this.tvRecordLoop.setText("自动轮播已关闭");
                    this.R.R0(817);
                }
                J6();
                return;
            case R.id.tv_shoot_tip /* 2131365366 */:
                break;
            default:
                switch (id) {
                    case R.id.iv_mp_tcq /* 2131362604 */:
                    case R.id.iv_mp_tcq2 /* 2131362605 */:
                        D6(this.r1);
                        return;
                    default:
                        switch (id) {
                            case R.id.iv_pmd /* 2131362656 */:
                            case R.id.iv_pmd2 /* 2131362657 */:
                                this.o = glide.w_.a.m.f.a(this.n);
                                this.l.y0(this.n);
                                this.l.a0();
                                return;
                            default:
                                switch (id) {
                                    case R.id.iv_start_edit /* 2131362759 */:
                                    case R.id.iv_start_edit2 /* 2131362760 */:
                                        d6("背景");
                                        return;
                                    default:
                                        switch (id) {
                                            case R.id.iv_tool_Rx_ts /* 2131362804 */:
                                            case R.id.iv_tool_Rx_ts2 /* 2131362805 */:
                                                this.i1.a0();
                                                return;
                                            case R.id.iv_tool_beauty /* 2131362806 */:
                                            case R.id.iv_tool_beauty2 /* 2131362807 */:
                                                this.m.a0();
                                                return;
                                            case R.id.iv_tool_clock /* 2131362808 */:
                                            case R.id.iv_tool_clock2 /* 2131362809 */:
                                                this.d1.a0();
                                                return;
                                            case R.id.iv_tool_controller /* 2131362810 */:
                                            case R.id.iv_tool_controller2 /* 2131362811 */:
                                                w4(true);
                                                return;
                                            case R.id.iv_tool_countdown /* 2131362812 */:
                                                if (this.j0 == null) {
                                                    l();
                                                    RecordCountDownPop recordCountDownPop = new RecordCountDownPop(this);
                                                    this.j0 = recordCountDownPop;
                                                    recordCountDownPop.f0(new m3());
                                                }
                                                this.j0.a0();
                                                return;
                                            case R.id.iv_tool_djw /* 2131362813 */:
                                            case R.id.iv_tool_djw2 /* 2131362814 */:
                                                if (glide.w_.a.b.b.s()) {
                                                    w4(false);
                                                    return;
                                                } else {
                                                    glide.r_.a.g.e.e();
                                                    return;
                                                }
                                            case R.id.iv_tool_fs /* 2131362815 */:
                                            case R.id.iv_tool_fs2 /* 2131362816 */:
                                                this.c1.a0();
                                                return;
                                            case R.id.iv_tool_fx_gj /* 2131362817 */:
                                            case R.id.iv_tool_fx_gj2 /* 2131362818 */:
                                                if (!glide.w_.a.b.b.s()) {
                                                    glide.r_.a.g.e.d(glide.r_.a.g.e.c0);
                                                    return;
                                                } else {
                                                    v5(true);
                                                    this.o1.a0();
                                                    return;
                                                }
                                            case R.id.iv_tool_game /* 2131362819 */:
                                            case R.id.iv_tool_game2 /* 2131362820 */:
                                                this.e1.a0();
                                                return;
                                            default:
                                                switch (id) {
                                                    case R.id.iv_tool_overturn /* 2131362822 */:
                                                    case R.id.iv_tool_overturn2 /* 2131362823 */:
                                                        t4();
                                                        return;
                                                    case R.id.iv_tool_pm_bz /* 2131362824 */:
                                                    case R.id.iv_tool_pm_bz2 /* 2131362825 */:
                                                        if (!glide.w_.a.b.b.t()) {
                                                            glide.r_.a.g.e.f(glide.r_.a.g.e.U);
                                                            return;
                                                        }
                                                        l();
                                                        PmBjHelpTipPop pmBjHelpTipPop = new PmBjHelpTipPop(this);
                                                        pmBjHelpTipPop.e0(new l3());
                                                        pmBjHelpTipPop.a0();
                                                        return;
                                                    case R.id.iv_tool_rx /* 2131362826 */:
                                                    case R.id.iv_tool_rx2 /* 2131362827 */:
                                                        if (this.n.isRxWzFollow()) {
                                                            if (this.J) {
                                                                this.Y.setRxShowOrHide(2);
                                                                glide.w_.a.m.b.f("人像已隐藏");
                                                            } else {
                                                                this.Y.setRxShowOrHide(1);
                                                                glide.w_.a.m.b.f("人像展示中");
                                                            }
                                                            TemplateEntity F = glide.r_.a.n.g.s.i().F(this.Y);
                                                            this.g = F;
                                                            List list = (List) this.j.fromJson(F.getBgBeanJson(), new c3(this).getType());
                                                            this.i.clear();
                                                            this.i.addAll(list);
                                                            int size = this.i.size();
                                                            int i8 = this.h;
                                                            if (size > i8) {
                                                                this.Y = this.i.get(i8);
                                                            }
                                                        } else if (this.J) {
                                                            glide.w_.a.m.b.f("人像临时隐藏中");
                                                        } else {
                                                            glide.w_.a.m.b.f("人像临时显示中");
                                                        }
                                                        boolean z8 = !this.J;
                                                        this.K = z8;
                                                        v5(z8);
                                                        return;
                                                    case R.id.iv_tool_setting /* 2131362828 */:
                                                    case R.id.iv_tool_setting2 /* 2131362829 */:
                                                        this.o = glide.w_.a.m.f.a(this.n);
                                                        this.k.K0(this.n);
                                                        this.k.a0();
                                                        return;
                                                    case R.id.iv_tool_stickers /* 2131362830 */:
                                                    case R.id.iv_tool_stickers2 /* 2131362831 */:
                                                        this.pendantView.R();
                                                        return;
                                                    case R.id.iv_tool_tc /* 2131362832 */:
                                                    case R.id.iv_tool_tc2 /* 2131362833 */:
                                                        break;
                                                    case R.id.iv_tool_tie_zi /* 2131362834 */:
                                                    case R.id.iv_tool_tie_zi2 /* 2131362835 */:
                                                        if (glide.w_.a.b.b.w()) {
                                                            k6();
                                                            return;
                                                        } else {
                                                            glide.r_.a.g.e.d(glide.r_.a.g.e.i0);
                                                            return;
                                                        }
                                                    case R.id.iv_tool_yun_jin /* 2131362836 */:
                                                    case R.id.iv_tool_yun_jin2 /* 2131362837 */:
                                                        this.b1.a0();
                                                        return;
                                                    default:
                                                        switch (id) {
                                                            case R.id.iv_voice_setting /* 2131362880 */:
                                                            case R.id.iv_voice_setting2 /* 2131362881 */:
                                                                this.S0.y0(this.n.getSoundEffectVolume());
                                                                this.S0.a0();
                                                                return;
                                                            default:
                                                                switch (id) {
                                                                    case R.id.iv_zb_lz /* 2131362905 */:
                                                                    case R.id.iv_zb_lz2 /* 2131362906 */:
                                                                        if (this.h1) {
                                                                            this.ivZbLz.setImageResource(R.drawable.icon_zb_lz_stop);
                                                                            this.ivZbLz2.setImageResource(R.drawable.icon_zb_lz_stop);
                                                                            this.tvZbLz.setText("录屏");
                                                                            this.tvZbLz2.setText("录屏");
                                                                            this.h1 = false;
                                                                            this.R.S0("M0_0");
                                                                            s4();
                                                                            RecordScreenService recordScreenService = this.o0;
                                                                            if (recordScreenService != null) {
                                                                                recordScreenService.j();
                                                                                B();
                                                                                m().postDelayed(new f3(), 1200L);
                                                                                return;
                                                                            }
                                                                        }
                                                                        if (this.m0 != null && this.n0 != null) {
                                                                            E6();
                                                                            return;
                                                                        }
                                                                        this.ivZbLz.setImageResource(R.drawable.icon_zb_lz_stop);
                                                                        this.ivZbLz2.setImageResource(R.drawable.icon_zb_lz_stop);
                                                                        this.tvZbLz.setText("录屏");
                                                                        this.tvZbLz2.setText("录屏");
                                                                        this.h1 = false;
                                                                        D5();
                                                                        return;
                                                                    default:
                                                                        switch (id) {
                                                                            case R.id.ll_tool_bg /* 2131363498 */:
                                                                                this.theThemeSelectedView.l();
                                                                                return;
                                                                            case R.id.ll_tool_hide /* 2131363499 */:
                                                                                P4();
                                                                                return;
                                                                            default:
                                                                                switch (id) {
                                                                                    case R.id.tv_btn_lanm /* 2131364475 */:
                                                                                        this.n.setZbType(4);
                                                                                        this.o = glide.w_.a.m.f.a(this.n);
                                                                                        this.k.K0(this.n);
                                                                                        e6(true, true);
                                                                                        this.R.m1();
                                                                                        return;
                                                                                    case R.id.tv_btn_lm /* 2131364476 */:
                                                                                        this.n.setZbType(2);
                                                                                        this.o = glide.w_.a.m.f.a(this.n);
                                                                                        this.k.K0(this.n);
                                                                                        e6(true, true);
                                                                                        this.R.m1();
                                                                                        return;
                                                                                    default:
                                                                                        return;
                                                                                }
                                                                        }
                                                                }
                                                        }
                                                }
                                        }
                                }
                        }
                }
        }
        if (!glide.w_.a.b.b.x() && !glide.w_.a.b.b.f416f) {
            glide.r_.a.g.e.c();
            return;
        }
        BgBean bgBean = this.Y;
        if (bgBean == null) {
            return;
        }
        bgBean.setThemeId(this.g.getId().longValue());
        l();
        PromptDialog promptDialog = new PromptDialog((Context) this, this.Y);
        promptDialog.d(new k3());
        promptDialog.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        LocusAnimPop locusAnimPop = this.M0;
        if (locusAnimPop != null) {
            locusAnimPop.Z1();
        }
        TieZhiPop tieZhiPop = this.Y0;
        if (tieZhiPop != null) {
            tieZhiPop.A0();
        }
        if (this.n.getZsZbType() != this.R.m0()) {
            this.n.setZbType(this.R.m0());
        }
        SoundEffectPlayPop soundEffectPlayPop = this.S0;
        if (soundEffectPlayPop != null) {
            soundEffectPlayPop.l0();
        }
        MyImgVideoBannerView2 myImgVideoBannerView2 = this.myImgVideoBannerView;
        if (myImgVideoBannerView2 != null) {
            myImgVideoBannerView2.q();
        }
        this.shootVideoCamera.setOnPlayerDataOutListener(LSODataFormatType.NV21, this.V0, null);
        LSOSegmentLiveTest lSOSegmentLiveTest = this.shootVideoCamera;
        if (lSOSegmentLiveTest != null) {
            lSOSegmentLiveTest.onDestroy();
        }
        Timer timer = this.w1;
        if (timer != null) {
            timer.cancel();
            this.w1 = null;
        }
        Timer timer2 = this.R0;
        if (timer2 != null) {
            timer2.cancel();
            this.R0 = null;
        }
        I6();
        this.n.setProstectRectF(this.lsoLayerProstectArea.getareaBox());
        m().removeCallbacks(this.E1);
        m().removeCallbacks(this.H0);
        m().removeCallbacks(this.J1);
        m().removeCallbacks(this.Z0);
        Camera camera = this.y0;
        if (camera != null) {
            camera.setPreviewCallback(null);
        }
        glide.r_.a.i.d.a aVar = this.B0;
        if (aVar != null) {
            aVar.c();
            this.B0 = null;
        }
        SrsEncoder srsEncoder = this.A0;
        if (srsEncoder != null) {
            srsEncoder.stop();
            this.A0 = null;
        }
        glide.r_.a.k.i iVar = this.T0;
        if (iVar != null) {
            iVar.c();
        }
        if (this.v != null) {
            m5("004");
            this.R.R0(506);
            this.v.c();
            this.v = null;
        }
        glide.r_.a.n.c.e();
        y4();
        glide.r_.a.n.e.b();
        glide.r_.a.m.d.e().o(false);
        v4();
        super.onDestroy();
        if (!this.e0) {
            q.a.a.c.c().l(new glide.r_.a.d.x());
        }
        F6();
        e4 e4Var = this.m0;
        if (e4Var != null && this.o0 != null) {
            unbindService(e4Var);
            this.o0 = null;
        }
        if (this.e0) {
            this.R.R0(400);
            this.R.R0(808);
        }
        this.R.S0("M0_0");
        String a5 = glide.w_.a.m.f.a(new ArrayList());
        this.R.S0('g' + a5);
        this.R.B0();
        l5();
        s4();
        glide.w_.a.m.a.a(".onDestroy()走完:" + System.currentTimeMillis());
        Z1 = false;
        glide.r_.a.g.f.a = false;
        glide.r_.a.g.f.b = false;
        glide.r_.a.g.f.c = false;
        if (this.L1) {
            if (this.e0) {
                l();
                o6(this);
            } else {
                l();
                m6(this);
            }
        }
    }

    public boolean onKeyDown(int i4, KeyEvent keyEvent) {
        if ((i4 != 4 || keyEvent.getRepeatCount() != 0) && this.t) {
            super.onKeyDown(i4, keyEvent);
            int unicodeChar = keyEvent.getUnicodeChar(keyEvent.getMetaState());
            glide.t_.a.f.b("keyCode:" + i4 + ",asciiKey:" + unicodeChar);
            return s5(i4, unicodeChar);
        }
        return super.onKeyDown(i4, keyEvent);
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onPause() {
        super.onPause();
        this.t = false;
        this.pendantView.setActResume(false);
        this.shootVideoCamera.onPause();
        this.y0 = null;
        if (this.n.isOpenProduct()) {
            glide.r_.a.d.f0 f0Var = new glide.r_.a.d.f0();
            f0Var.h(0);
            f0Var.g(false);
            f0Var.e(this.n);
            q.a.a.c.c().l(f0Var);
        }
        glide.w_.a.m.a.a("onPause");
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onResume() {
        super.onResume();
        glide.w_.a.m.a.f("testlll", "走了onResume()");
        this.t = true;
        this.pendantView.setActResume(true);
        LSOSegmentLiveTest lSOSegmentLiveTest = this.shootVideoCamera;
        if (lSOSegmentLiveTest != null) {
            lSOSegmentLiveTest.onResumeAsync(new w());
            m().postDelayed(new x(), 300L);
        }
        BeautyPop beautyPop = this.m;
        if (beautyPop != null) {
            beautyPop.l0();
        }
        if (this.n.isOpenProduct()) {
            glide.r_.a.d.f0 f0Var = new glide.r_.a.d.f0();
            f0Var.h(0);
            f0Var.e(this.n);
            f0Var.g(true);
            q.a.a.c.c().l(f0Var);
        }
        if (this.t0) {
            c6(this.g, this.h);
            this.t0 = false;
        }
        m().postDelayed(new y(), 260L);
        J6();
        glide.r_.a.g.f.a = this.e0;
        DjwPop djwPop = this.u;
        if (djwPop != null && djwPop.o()) {
            this.u.n0(false);
        }
        q.a.a.c.c().l(new glide.r_.a.d.y0());
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onStop() {
        super.onStop();
        I6();
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void openVipEvent(OpenVipEvent openVipEvent) {
        glide.r_.a.g.e.h();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void p() {
        if (this.e0) {
            this.g = glide.r_.a.n.g.s.i().w();
        } else {
            this.g = glide.r_.a.n.g.s.i().w();
        }
        int i4 = 0;
        if (this.g == null) {
            glide.w_.a.m.a.b("aaae", "没有获得选中的我的场景组");
            TemplateEntity templateEntity = glide.r_.a.n.g.s.i().m().get(0);
            this.g = templateEntity;
            templateEntity.setTemplateIsSel(true);
            glide.r_.a.n.g.s.i().H(this.g);
            glide.r_.a.d.i0 i0Var = new glide.r_.a.d.i0();
            i0Var.i(this.g.getTemplateName());
            i0Var.j(1);
            q.a.a.c.c().l(i0Var);
        }
        glide.w_.a.m.a.b("aatt", "initData_当前选中场景组:" + this.g.getTemplateName());
        I4();
        if (!glide.w_.a.m.i.a("djw_is_gl_set")) {
            this.shootVideoCameraTouchView.setShowCut(glide.w_.a.m.i.a("djw_is_cut"));
        }
        if (this.r0) {
            w4(true);
        }
        ControllerService g4 = glide.r_.a.m.d.e().g();
        if (!(g4 != null && g4.v() == 2 && g4.x() == 3)) {
            try {
                i4 = Integer.parseInt(glide.w_.a.b.b.i());
            } catch (Exception unused) {
            }
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).B2(i4), new k1());
        }
        l();
        SoundEffectPlayPop soundEffectPlayPop = new SoundEffectPlayPop(this);
        this.S0 = soundEffectPlayPop;
        soundEffectPlayPop.x0(new l1());
        l();
        YunJinPop yunJinPop = new YunJinPop(this);
        this.b1 = yunJinPop;
        yunJinPop.q0(this.doubleClickViewGroup);
        l();
        FenShenPop fenShenPop = new FenShenPop(this);
        this.c1 = fenShenPop;
        fenShenPop.S(new m1());
        this.c1.J0(this.J);
        this.c1.R0(this.shootVideoCamera);
        this.c1.Q0(this.R);
        l();
        ClockPop clockPop = new ClockPop(this);
        this.d1 = clockPop;
        clockPop.i0(new n1());
        l();
        GameSelPop gameSelPop = new GameSelPop(this);
        this.e1 = gameSelPop;
        gameSelPop.n0(new o1());
        l();
        RxTsPop rxTsPop = new RxTsPop(this);
        this.i1 = rxTsPop;
        rxTsPop.p0(this.R);
    }

    public final void p4(BgBean bgBean) {
        String bgName = bgBean.getBgName();
        if (TextUtils.isEmpty(bgName)) {
            bgName = "截屏场景";
            bgBean.setBgName("截屏场景");
        }
        Iterator<BgBean> it = this.i.iterator();
        while (it.hasNext()) {
            if (bgName.equals(it.next().getBgName())) {
                char[] charArray = bgName.toCharArray();
                StringBuilder sb = new StringBuilder();
                for (int length = charArray.length - 1; length >= 0; length--) {
                    char c5 = charArray[length];
                    if (!d5(String.valueOf(c5))) {
                        break;
                    }
                    sb.append(c5);
                }
                String sb2 = sb.toString();
                glide.w_.a.m.a.b("aaae", "number:" + sb2);
                if (TextUtils.isEmpty(sb2)) {
                    bgBean.setBgName(bgName + "1");
                } else {
                    String sb3 = sb.reverse().toString();
                    String replace = bgName.replace(sb3, "");
                    glide.w_.a.m.a.b("aaae", "number:" + sb3);
                    glide.w_.a.m.a.b("aaae", "startName:" + replace);
                    bgBean.setBgName(replace + (Integer.parseInt(sb3) + 1));
                }
                p4(bgBean);
                return;
            }
        }
    }

    public final void p5(boolean z4, boolean z5) {
        LSOSegmentLiveTest lSOSegmentLiveTest = this.shootVideoCamera;
        if (lSOSegmentLiveTest != null && lSOSegmentLiveTest.isBackGroundAdding()) {
            if (z4) {
                glide.w_.a.m.b.f("您切换场景过快~");
            } else {
                this.R.U0("您切换场景过快~");
            }
            J6();
            return;
        }
        if (this.i.size() <= 1) {
            q5(true, true);
            return;
        }
        if (this.R.u0()) {
            return;
        }
        if ((z5 ? this.n.isBgIsOpenBgLoop() ? this.n.getBgLoopType() : this.g.getLoopType() : 0) != 0) {
            this.h = N4(this.h, this.i.size());
        } else if (this.h < this.i.size() - 1) {
            this.h++;
        } else {
            if (!z5) {
                q5(true, true);
                return;
            }
            this.h = 0;
        }
        glide.t_.a.f.b("nextBg_selBgPosition:" + this.h);
        this.Z = 1;
        c6(this.g, this.h);
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void pendantSetting(glide.r_.a.d.c0 c0Var) {
        this.pendantView.s();
        this.shootVideoCameraTouchView.v0(c0Var.a());
        d6(c0Var.a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    @SuppressLint({"InvalidWakeLockTag"})
    public void q() {
        getWindow().addFlags(128);
        glide.w_.b.a c5 = glide.w_.b.a.c();
        this.W0 = c5;
        c5.j();
        this.Z0 = new u0(this);
        this.tvYqm.setText(glide.w_.a.b.b.j().getDiscountCode());
        glide.r_.a.g.d dVar = new glide.r_.a.g.d(m());
        this.R = dVar;
        glide.r_.a.p.x.t(dVar);
        this.R.s1(new v0());
        glide.w_.a.m.a.c("initView");
        glide.w_.a.m.c.C(getWindow());
        this.myImgVideoBannerView.j();
        this.myImgVideoBannerView.setZbBanner(true);
        this.R.D1(this.tvBtnSj, this.tvBtnLm, this.tvBtnLanm, this.tvBtnWlm);
        this.theThemeSelectedView.setShootVideoCamera(this.shootVideoCamera);
        this.pendantView.setShootVideoCamera(this.shootVideoCamera);
        this.pendantView.setOnRefreshTemplateCallback(new g1());
        this.R.W0(this.shootVideoCameraTouchView, this.shootVideoCamera);
        if (glide.w_.a.b.b.m()) {
            this.llStartZb.setVisibility(4);
        }
        this.n = this.R.p0(this.e0);
        this.llLeftTool.setVisibility(8);
        this.llRightTool.setVisibility(8);
        this.llToolbar.setVisibility(8);
        if (this.n.isDoubleTool()) {
            this.ivMoreFunction.setImageResource(R.drawable.icon_zb_dan_tool);
            this.llLeftTool.setVisibility(0);
            this.llRightTool.setVisibility(0);
            this.ivShMore.setVisibility(8);
        } else {
            this.ivMoreFunction.setImageResource(R.drawable.icon_zb_shuang_tool);
            this.llToolbar.setVisibility(0);
            if (!this.u1) {
                this.ivShMore.setVisibility(0);
            }
        }
        this.o = glide.w_.a.m.f.a(this.n);
        this.llYqm.setZbSettingConfig(this.n);
        this.shootVideoCameraTouchView.setPortraitRecordCallback(new b2());
        if (this.n.isShow16bi9()) {
            glide.r_.a.g.a.a = false;
            glide.r_.a.g.a.b = (int) (glide.w_.a.m.c.y() * 1.7777778f);
            this.shootVideoCamera.k();
            this.V0 = LSODataSizeType.TYPE_1080P;
            if (glide.w_.a.m.c.y() < 1080) {
                this.V0 = LSODataSizeType.TYPE_720P;
            }
            this.sToolbar.getLayoutParams().height = (glide.w_.a.m.c.i(47.0f) * 7) + glide.w_.a.m.c.i(110.0f);
        } else {
            glide.r_.a.g.a.a = true;
            glide.r_.a.g.a.b = glide.w_.a.m.c.x();
            this.shootVideoCamera.l();
            this.V0 = LSODataSizeType.TYPE_FULL;
            this.sToolbar.getLayoutParams().height = (glide.w_.a.m.c.i(47.0f) * 9) + glide.w_.a.m.c.i(130.0f);
        }
        this.flMarquee.e();
        T4();
        Y4();
        b5();
        R4(false);
        e5();
        if (glide.w_.a.m.i.d("key_auto_show_gesture_explain_num", 0) >= 0) {
            this.theThemeSelectedView.m();
        }
        this.theThemeSelectedView.setIHideViewCallback(new m2());
        this.theThemeSelectedView.setISelTemplateCallBack(new x2());
        this.R.w1(this.pendantView);
        this.n.setLSOProtectArea(false);
        this.lsoLayerProstectArea.setAreaBox(this.n.getProstectRectF());
        this.R.y1(this.lsoLayerProstectArea);
        this.rlFrame.post(new i3());
        if (!glide.w_.a.b.b.s()) {
            this.ivVipMarkDjw.setVisibility(0);
            this.ivVipMarkFxGj.setVisibility(0);
            this.ivVipMarkTieZhi.setVisibility(0);
            this.ivVipMarkVoiceSetting.setVisibility(0);
        }
        if (this.e0) {
            this.R.R0(401);
            glide.w_.a.m.a.a("isRecord:" + this.e0);
            this.rlBottomTool.setVisibility(0);
            this.rlBottomToolZb.setVisibility(8);
            this.flZbTc.setVisibility(8);
            this.flZbTc2.setVisibility(8);
            this.ivMpTcq.setVisibility(0);
            this.ivMpTcq2.setVisibility(0);
            V4();
        } else {
            this.R.R0(400);
            this.ivToolCountdown.setVisibility(8);
            this.rlBottomTool.setVisibility(8);
            this.rlBottomToolZb.setVisibility(0);
            this.shootTabView.setVisibility(8);
        }
        this.R.R0(328);
        glide.r_.a.n.d.g = this.K0;
        this.myImgVideoBannerView.setOnPageChangeListener(new j3());
        this.H0 = new d4();
        l();
        TierSelPop tierSelPop = new TierSelPop(this, this.n);
        this.D0 = tierSelPop;
        tierSelPop.d1(new a());
        this.D0.S(new v());
        this.D0.f1(this.J);
        this.D0.e1(this.pendantView);
        a5();
        l();
        this.o1 = new LocusAllPop(this, false);
        this.pendantView.setTierSelPop(this.D0);
        this.moveGroup.setOnActionListener(new g0());
        glide.r_.a.p.x.z(this.shootVideoCamera);
        this.sToolbar.setOnMyScrollListener(new n0());
    }

    public void q4(int i4) {
        r4(false, i4);
    }

    public final synchronized void q5(boolean z4, boolean z5) {
        LSOSegmentLiveTest lSOSegmentLiveTest = this.shootVideoCamera;
        if (lSOSegmentLiveTest != null && lSOSegmentLiveTest.isBackGroundAdding()) {
            if (z4) {
                glide.w_.a.m.b.f("您切换场景过快~");
            } else {
                this.R.U0("您切换场景过快~");
            }
            J6();
            return;
        }
        if (glide.r_.a.n.g.s.i().m().size() > 1) {
            this.Z = 0;
            this.theThemeSelectedView.j(z4);
            return;
        }
        if (z5) {
            if (this.i.size() > 1) {
                c6(this.g, 0);
            } else if (z4) {
                glide.w_.a.m.b.f("没有更多场景了，请先添加场景~");
            } else {
                this.R.U0("没有更多场景了，请先添加场景~");
            }
        } else if (z4) {
            glide.w_.a.m.b.f("没有更多场景组了，请先添加场景组~");
        } else {
            this.R.U0("没有更多场景组了，请先添加场景组~");
        }
    }

    @Override // com.six.common.base.BaseActivity
    public boolean r() {
        return true;
    }

    public void r4(boolean z4, int i4) {
        LSOSegmentLiveTest lSOSegmentLiveTest;
        String str;
        long j4;
        String str2;
        String str3;
        long j5;
        String str4;
        if (!glide.w_.a.b.b.z()) {
            if (z4) {
                this.R.U0("保存人像位置限时体验已到期！请先在直播端开通VIP！");
                return;
            } else {
                glide.r_.a.g.e.n("人像体验");
                return;
            }
        }
        LocusAnimPop locusAnimPop = this.M0;
        if ((locusAnimPop != null && locusAnimPop.q2()) || this.g == null || this.Y == null || (lSOSegmentLiveTest = this.shootVideoCamera) == null || lSOSegmentLiveTest.getCameraLayer() == null) {
            return;
        }
        u4();
        if (i4 == 1) {
            if (this.Y.getLayerWidth() == 0.0f || this.Y.getLayerHeight() == 0.0f) {
                if (z4) {
                    this.R.U0("人像位置1未保存，请先保存位置1");
                    return;
                }
                return;
            }
            glide.a_.c_.m1 cameraLayer = this.shootVideoCamera.getCameraLayer();
            if (this.n.isAllTransitionsDisableOpen() || (this.Y.getrXtransitionsSel().equals("no_animation") && this.n.getSelPortraitTransitions().equals("no_animation"))) {
                P5(1);
                if (this.E0 && this.J && TextUtils.equals("P", glide.r_.a.n.d.f375f)) {
                    this.shootVideoCameraTouchView.setShowFrame(true);
                    return;
                } else {
                    this.shootVideoCameraTouchView.setShowFrame(false);
                    return;
                }
            }
            if (this.Y.getrXtransitionsSel().equals("no_animation")) {
                str3 = this.n.getSelPortraitTransitions();
                j5 = this.n.getPortraitTransitionsTime();
            } else {
                str3 = this.Y.getrXtransitionsSel();
                j5 = this.Y.getrXtransitionsTime();
            }
            if (str3.equals("move_and_scale")) {
                str4 = "skip_location_1";
            } else {
                if (!this.i1.k0()) {
                    cameraLayer.y0(0.0f);
                } else if (this.R.l0() != null) {
                    this.R.l0().G0(false);
                }
                P5(1);
                str4 = str3;
            }
            if (!this.i1.k0()) {
                cameraLayer.y0(1.0f);
            } else if (this.R.l0() != null) {
                this.R.l0().G0(true);
            }
            C6(str4, j5, 1, false);
            return;
        }
        if (this.Y.getLayerWidth2() == 0.0f || this.Y.getLayerHeight2() == 0.0f) {
            if (z4) {
                this.R.U0("人像位置2未保存，请先保存位置2");
                return;
            }
            return;
        }
        glide.a_.c_.m1 cameraLayer2 = this.shootVideoCamera.getCameraLayer();
        if (this.n.isAllTransitionsDisableOpen() || (this.Y.getrXtransitionsSel().equals("no_animation") && this.n.getSelPortraitTransitions().equals("no_animation"))) {
            P5(2);
            if (this.E0 && this.J && TextUtils.equals("P", glide.r_.a.n.d.f375f)) {
                this.shootVideoCameraTouchView.setShowFrame(true);
                return;
            } else {
                this.shootVideoCameraTouchView.setShowFrame(false);
                return;
            }
        }
        if (this.Y.getrXtransitionsSel().equals("no_animation")) {
            str = this.n.getSelPortraitTransitions();
            j4 = this.n.getPortraitTransitionsTime();
        } else {
            str = this.Y.getrXtransitionsSel();
            j4 = this.Y.getrXtransitionsTime();
        }
        if (str.equals("move_and_scale")) {
            str2 = "skip_location_2";
        } else {
            if (!this.i1.k0()) {
                cameraLayer2.y0(0.0f);
            } else if (this.R.l0() != null) {
                this.R.l0().G0(false);
            }
            P5(2);
            str2 = str;
        }
        if (!this.i1.k0()) {
            cameraLayer2.y0(1.0f);
        } else if (this.R.l0() != null) {
            this.R.l0().G0(true);
        }
        C6(str2, j4, 2, false);
    }

    public final void r5() {
        this.C0 = false;
        if (!this.n.isOpenCompare()) {
            glide.a_.c_.m1 m1Var = this.z0;
            if (m1Var != null) {
                m1Var.G0(false);
            }
            this.viewCompareFrame.setVisibility(8);
            return;
        }
        glide.a_.c_.m1 m1Var2 = this.z0;
        if (m1Var2 != null) {
            m1Var2.G0(true);
            this.viewCompareFrame.setVisibility(0);
        }
        if (this.y0 == null) {
            this.y0 = this.shootVideoCamera.getCamera();
        }
        Camera camera = this.y0;
        if (camera == null) {
            return;
        }
        int i4 = camera.getParameters().getPreviewSize().width;
        int i5 = this.y0.getParameters().getPreviewSize().height;
        glide.w_.a.m.a.b("aaat", "width:" + i4);
        glide.w_.a.m.a.b("aaat", "height:" + i5);
        this.y0.setPreviewCallback(null);
        if (this.n.isOpenCompare()) {
            this.y0.setPreviewCallback(new z1(i4, i5));
        }
        if (this.z0 == null) {
            this.shootVideoCamera.addForeGroundLayer(new a2(i5, i4));
        }
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void refreshBgVolume(glide.r_.a.d.i iVar) {
        glide.a_.c_.k V;
        if (iVar.a() != null && iVar.b() == 0) {
            BgBean bgBean = this.i.get(this.h);
            bgBean.setBgVolume(iVar.a().getBgVolume());
            glide.w_.a.m.a.f("testlll", "走了refreshBgVolume的setBgVolume");
            N5(bgBean);
            if (iVar.c()) {
                this.g.setBgBeanJson(glide.w_.a.m.f.a(this.i));
                glide.r_.a.n.g.s.i().H(this.g);
                q.a.a.c.c().l(new glide.r_.a.d.i(bgBean, 1));
                TierSelPop tierSelPop = this.D0;
                if (tierSelPop != null) {
                    tierSelPop.n1(this.g, bgBean);
                    return;
                }
                return;
            }
            return;
        }
        if (iVar.b() == 2) {
            float allVoiceNum = this.n.getAllVoiceNum() / 100.0f;
            if (this.c0 != null) {
                float soundEffectVolume = (this.n.getSoundEffectVolume() / 100.0f) * allVoiceNum;
                if (glide.w_.a.m.i.a("is_close_voice")) {
                    soundEffectVolume = 0.0f;
                }
                this.c0.setVolume(soundEffectVolume, soundEffectVolume);
            }
            glide.w_.a.m.a.f("testlll", "走声音总开关改变.isBgVoiceOpen()：" + this.Y.isBgVoiceOpen());
            N5(this.Y);
            for (glide.a_.c_.m1 m1Var : this.shootVideoCamera.getOverLayerList()) {
                if (glide.r_.a.p.g0.a(m1Var.T()) && (V = m1Var.V()) != null) {
                    PendantCustomEntity h4 = glide.r_.a.n.d.h(Long.parseLong(m1Var.T()));
                    if (h4 == null || !h4.getIsOpenVoice() || glide.w_.a.m.i.a("is_close_voice")) {
                        V.b(0.0f);
                    } else {
                        V.b((h4.getVoiceNum().intValue() / 100.0f) * allVoiceNum);
                    }
                }
            }
        }
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void rxPositionSave(glide.r_.a.d.h0 h0Var) {
        if (glide.w_.a.b.b.z()) {
            E5(true, 1);
        }
    }

    public final void s4() {
        CountDownTimer countDownTimer = this.l0;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.l0 = null;
        }
        CountDownTimer countDownTimer2 = this.k0;
        if (countDownTimer2 != null) {
            countDownTimer2.cancel();
            this.k0 = null;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:19:0x0026. Please report as an issue. */
    public boolean s5(int i4, int i5) {
        if (i4 == 61) {
            glide.t_.a.f.b("--");
        } else if (i4 == 67) {
            q.a.a.c.c().l(new glide.r_.a.d.k(211));
        } else if (i4 == 160) {
            q.a.a.c.c().l(new glide.r_.a.d.k(109));
        } else if (i4 == 92) {
            q.a.a.c.c().l(new glide.r_.a.d.k(111));
        } else if (i4 != 93) {
            if (i4 != 122) {
                if (i4 != 123) {
                    if (i4 == 157) {
                        q.a.a.c.c().l(new glide.r_.a.d.k(210));
                    } else if (i4 != 158) {
                        switch (i4) {
                            case 19:
                                q.a.a.c.c().l(new glide.r_.a.d.k(102));
                                break;
                            case 20:
                                q.a.a.c.c().l(new glide.r_.a.d.k(103));
                                break;
                            case 21:
                                q.a.a.c.c().l(new glide.r_.a.d.k(221));
                                break;
                            case 22:
                                q.a.a.c.c().l(new glide.r_.a.d.k(220));
                                break;
                            default:
                                switch (i4) {
                                    case 144:
                                        q.a.a.c.c().l(new glide.r_.a.d.k(108));
                                        break;
                                    case 145:
                                        break;
                                    case 146:
                                        q.a.a.c.c().l(new glide.r_.a.d.k(206));
                                        break;
                                    case 147:
                                        q.a.a.c.c().l(new glide.r_.a.d.k(110));
                                        break;
                                    case 148:
                                        q.a.a.c.c().l(new glide.r_.a.d.k(207));
                                        break;
                                    case 149:
                                        break;
                                    case 150:
                                        q.a.a.c.c().l(new glide.r_.a.d.k(208));
                                        break;
                                    case 151:
                                        break;
                                    case 152:
                                        q.a.a.c.c().l(new glide.r_.a.d.k(205));
                                        break;
                                    case 153:
                                        q.a.a.c.c().l(new glide.r_.a.d.k(209));
                                        break;
                                    case 154:
                                        q.a.a.c.c().l(new glide.r_.a.d.k(104));
                                        break;
                                    case 155:
                                        q.a.a.c.c().l(new glide.r_.a.d.k(105));
                                        break;
                                    default:
                                        return false;
                                }
                            case 23:
                                q.a.a.c.c().l(new glide.r_.a.d.k(212));
                                break;
                        }
                    } else {
                        g5(false);
                        N6(false);
                    }
                }
                q.a.a.c.c().l(new glide.r_.a.d.k(107));
            }
            q.a.a.c.c().l(new glide.r_.a.d.k(106));
        } else {
            int i6 = this.L;
            if (i6 == 1) {
                W5(2);
            } else if (i6 == 2) {
                W5(3);
            } else if (i6 == 3) {
                W5(1);
            }
        }
        this.shootVideoCameraTouchView.W();
        return true;
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void selAvtEvent(SelAvtEvent selAvtEvent) {
        this.l1 = selAvtEvent.getAvtName();
        this.R.S0("Z06" + selAvtEvent.getAvtName());
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void shootSelSceneEvent(glide.r_.a.d.k0 k0Var) {
        if (k0Var.a() != null) {
            this.O0 = false;
            z5(k0Var.a(), 0);
        }
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void soketConnectState(glide.r_.a.d.l lVar) {
        lVar.a();
        if (lVar.a() != 3) {
            return;
        }
        J5();
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void startZb(glide.r_.a.d.l0 l0Var) {
        this.p = true;
        this.tvStartZb.setText("下播");
        this.ivStartZb.setImageResource(R.drawable.sel_zb_stop_bg);
        Q4(false);
        l0Var.a();
        this.R.K1(1, l0Var.a() + 1);
        glide.w_.a.m.b.f("已准备就绪，请到直播平台开启直播");
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void stopPlayEvent(glide.r_.a.d.m0 m0Var) {
        if (!m0Var.a()) {
            l5();
            return;
        }
        MediaPlayer mediaPlayer = this.c0;
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                this.c0.stop();
            }
            this.c0.release();
            this.c0 = null;
            this.R.S0("H4_" + glide.r_.a.n.e.a() + "_0");
            q.a.a.c.c().l(new glide.r_.a.d.x0());
        }
        G4();
    }

    public final void t4() {
        this.s = false;
        LSOSegmentLiveTest lSOSegmentLiveTest = this.shootVideoCamera;
        if (lSOSegmentLiveTest != null) {
            lSOSegmentLiveTest.setOnCameraChangedListener(new x3());
            this.shootVideoCamera.changeCamera();
        }
    }

    public void t5(SoundEffectEntity soundEffectEntity) {
        MediaPlayer mediaPlayer;
        try {
            String soundEffectPath = soundEffectEntity.getSoundEffectPath();
            Log.i(this.b, "play: 开始播放了");
            if (TextUtils.isEmpty(soundEffectPath)) {
                glide.w_.a.m.b.f("资源不存在");
                return;
            }
            glide.r_.a.n.e.d = soundEffectEntity.getSoundEffectLyricPath();
            glide.w_.a.m.a.c("playPath:" + soundEffectPath);
            boolean z4 = true;
            if (soundEffectEntity.getSoundEffectType() == 1 && glide.r_.a.n.e.a().equals(soundEffectEntity.getId()) && (mediaPlayer = this.c0) != null && !mediaPlayer.isPlaying()) {
                this.c0.start();
                G4();
                glide.r_.a.n.e.a.setPlay(true);
                this.R.S0("H4_" + soundEffectEntity.getId() + "_1");
                q.a.a.c.c().l(new glide.r_.a.d.d1());
                glide.w_.a.m.a.b("aaat", "暂停再次播放");
                return;
            }
            glide.w_.a.m.a.b("aaat", "重新开始播放");
            l5();
            MediaPlayer mediaPlayer2 = new MediaPlayer();
            this.c0 = mediaPlayer2;
            mediaPlayer2.setDataSource(soundEffectPath);
            float soundEffectVolume = this.n.getSoundEffectVolume() / 100.0f;
            if (glide.w_.a.m.i.a("is_close_voice")) {
                soundEffectVolume = 0.0f;
            }
            this.c0.setVolume(soundEffectVolume, soundEffectVolume);
            if (soundEffectEntity.getSoundEffectType() == 1) {
                MediaPlayer mediaPlayer3 = this.c0;
                if (glide.r_.a.n.e.c != 2) {
                    z4 = false;
                }
                mediaPlayer3.setLooping(z4);
            }
            if (glide.w_.a.m.i.a("is_open_voice_alarm")) {
                this.c0.setAudioAttributes(new AudioAttributes.Builder().setUsage(4).setContentType(2).build());
            } else {
                this.c0.setAudioStreamType(3);
            }
            this.c0.prepareAsync();
            this.c0.setOnPreparedListener(new d0(soundEffectEntity, soundEffectPath));
            this.c0.setOnCompletionListener(new e0(soundEffectEntity));
        } catch (IOException e5) {
            e5.printStackTrace();
        }
    }

    public final void t6() {
        if (this.shootVideoCamera.isRunning()) {
            return;
        }
        this.shootVideoCameraTouchView.setTouchEnable(true);
        this.shootVideoCameraTouchView.setIShowCloseFrameCallback(new u1());
        this.R.o0();
        this.shootVideoCamera.setOnCameraSizeChangedListener(new v1());
        this.shootVideoCamera.setOnLanSongSDKErrorListener(new w1(this));
        this.shootVideoCamera.setFrameRate(60);
        if (this.shootVideoCamera.m(this.n)) {
            this.shootVideoCamera.setOnCameraLayerTextureOutListener(new x1());
        } else {
            glide.t_.a.f.b("绿幕相机开启失败");
        }
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void taibenEditCloseEvent(glide.r_.a.d.o0 o0Var) {
        if (this.e0) {
            glide.r_.a.p.p.m().A();
        }
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void templateGoLmZbEvent(glide.r_.a.d.q0 q0Var) {
        TemplateEntity d5 = q0Var.d();
        switch (q0Var.a()) {
            case 0:
                if (d5 != null) {
                    z5(d5, q0Var.b());
                    return;
                }
                return;
            case 1:
                if (d5 != null) {
                    this.g = d5;
                }
                if (q0Var.b() != -1) {
                    int b5 = q0Var.b();
                    this.h = b5;
                    TierSelPop tierSelPop = this.D0;
                    if (tierSelPop != null) {
                        tierSelPop.i1(b5);
                    }
                }
                List list = (List) this.j.fromJson(this.g.getBgBeanJson(), new b4(this).getType());
                this.i.clear();
                this.i.addAll(list);
                this.Y.getBgPath();
                this.Y.getCreteTime();
                this.theThemeSelectedView.k();
                glide.w_.a.m.a.b("aabb", "selBgPosition:" + this.h);
                K5(this.g.getId().longValue(), this.h);
                if (((BgBean) list.get(this.h)).getCreteTime() != this.Y.getCreteTime()) {
                    m().postDelayed(new c4(), 50L);
                    return;
                }
                return;
            case 2:
                if (d5 != null) {
                    this.g = d5;
                }
                List list2 = (List) this.j.fromJson(this.g.getBgBeanJson(), new b(this).getType());
                this.i.clear();
                this.i.addAll(list2);
                this.Y = this.i.get(this.h);
                this.theThemeSelectedView.k();
                this.s0.size();
                this.s0.clear();
                if (this.Y.getProductBeanList().size() > 0) {
                    for (BgBean.ProductBean productBean : this.Y.getProductBeanList()) {
                        String productPath = productBean.getProductPath();
                        if (!TextUtils.isEmpty(productPath)) {
                            if (new File(productPath).exists()) {
                                this.s0.add(new glide.r_.a.q.u.a(productBean.getProductPath(), productBean.getName(), productBean.getProductType(), 3000L, productBean.getCreteTime(), productBean.getThemeId()));
                            } else if (productPath.contains("htt")) {
                                this.s0.add(new glide.r_.a.q.u.a(productBean.getProductPath(), productBean.getName(), productBean.getProductType(), 3000L, productBean.getCreteTime(), productBean.getThemeId()));
                            }
                        }
                        productBean.setSel(false);
                    }
                }
                this.myImgVideoBannerView.setZbSettingConfig(this.n);
                int c5 = q0Var.c();
                if (c5 != -1) {
                    this.myImgVideoBannerView.setData(this.s0, c5);
                } else {
                    this.myImgVideoBannerView.setData(this.s0);
                }
                if (this.s0.size() > 0) {
                    this.moveGroup.setTouchEnable(true);
                    this.myImgVideoBannerView.getViewTreeObserver().addOnGlobalLayoutListener(new c());
                } else {
                    this.moveGroup.setTouchEnable(false);
                    this.moveGroup.setShowFrame(false);
                }
                Z1 = false;
                this.Y.setCurrentForeground(this.myImgVideoBannerView.getCurrentItem());
                this.D0.g1(this.Y.getProductBeanList(), this.myImgVideoBannerView.getCurrentItem(), this.n.isOpenProduct());
                if (!glide.r_.a.n.d.d || TextUtils.isEmpty(glide.r_.a.n.d.f375f) || !glide.r_.a.n.d.f375f.equals("前景")) {
                    this.moveGroup.setShowFrame(false);
                } else if (this.s0.size() == 0) {
                    this.moveGroup.setShowFrame(false);
                } else {
                    this.moveGroup.setShowFrame(true);
                }
                BgBean bgBean = this.Y;
                if (bgBean != null) {
                    List<BgBean.ProductBean> productBeanList = bgBean.getProductBeanList();
                    glide.r_.a.q.u.a aVar = this.s0.get(this.myImgVideoBannerView.getCurrentItem());
                    for (int i4 = 0; i4 < productBeanList.size(); i4++) {
                        if (aVar.b.equals(productBeanList.get(i4).getProductPath()) && aVar.d == productBeanList.get(i4).getCreteTime()) {
                            productBeanList.get(i4).setSel(true);
                            productBeanList.get(i4).setRecentlyUsedTime(System.currentTimeMillis());
                            i6(productBeanList.get(i4));
                        } else {
                            productBeanList.get(i4).setSel(false);
                        }
                    }
                    glide.w_.a.m.d.a(new d());
                    return;
                }
                return;
            case 3:
                this.theThemeSelectedView.g();
                d6("背景");
                return;
            case 4:
                this.q0 = this.g.getFinalIsYanBo();
                if (d5 != null) {
                    this.g = d5;
                }
                this.theThemeSelectedView.k();
                glide.w_.a.m.a.b("aatt", "演播状态有变:" + this.g.getFinalIsYanBo());
                c6(this.g, this.h);
                return;
            case 5:
                this.g = d5;
                return;
            case 6:
                this.g = d5;
                J6();
                return;
            default:
                return;
        }
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void tierPortraitSaveLocationEvent(glide.r_.a.d.u0 u0Var) {
        switch (u0Var.d()) {
            case 0:
                E5(u0Var.j(), u0Var.b());
                return;
            case 1:
                BgBean bgBean = this.i.get(this.h);
                bgBean.setBgVolume(u0Var.a());
                glide.w_.a.m.a.f("testlll", "tierPortraitSaveLocationEvent=1的setBgVolume");
                N5(bgBean);
                this.g.setBgBeanJson(glide.w_.a.m.f.a(this.i));
                glide.r_.a.n.g.s.i().H(this.g);
                q.a.a.c.c().l(new glide.r_.a.d.i(bgBean, 1));
                TierSelPop tierSelPop = this.D0;
                if (tierSelPop != null) {
                    tierSelPop.n1(this.g, bgBean);
                }
                N5(bgBean);
                return;
            case 2:
                this.n.setProductVolume(u0Var.f());
                a6();
                return;
            case 3:
                this.n.setProductLoop(u0Var.i());
                f5();
                return;
            case 4:
                this.n.setProductLoopTime(u0Var.e());
                Z5();
                return;
            case 5:
                q4(1);
                return;
            case 6:
                q4(2);
                return;
            case 7:
                h5();
                return;
            case 8:
                o5(true);
                return;
            case 9:
            default:
                return;
            case 10:
                if (glide.w_.a.b.b.s()) {
                    w4(false);
                    return;
                } else {
                    glide.r_.a.g.e.e();
                    return;
                }
            case 11:
                if (u0Var.c() != 4) {
                    this.E = u0Var.c();
                    T5();
                    return;
                } else {
                    this.x.p0(LSOGreenMattingType.NONE);
                    m5("110");
                    this.R.R0(941);
                    return;
                }
            case 12:
                this.x.t();
                this.shootVideoCameraTouchView.setShowCut(true);
                Bitmap H4 = H4();
                if (H4 != null) {
                    this.x.r0(H4, true);
                    return;
                }
                glide.r_.a.i.d.a aVar = this.w;
                if (aVar != null) {
                    aVar.i();
                    if (this.N.size() == 0) {
                        glide.r_.a.i.d.a aVar2 = this.w;
                        aVar2.g(aVar2.d());
                    }
                    this.D0.q1();
                    return;
                }
                return;
            case 13:
                this.x.t();
                this.shootVideoCameraTouchView.setShowCut(false);
                this.shootVideoCameraTouchView.setIsShowDjwFrame(this.m1);
                this.shootVideoCameraTouchView.b0();
                return;
            case 14:
                this.x.t();
                this.shootVideoCameraTouchView.setShowCut(true);
                glide.r_.a.i.d.a aVar3 = this.w;
                if (aVar3 != null) {
                    aVar3.i();
                    if (this.N.size() == 0) {
                        glide.r_.a.i.d.a aVar4 = this.w;
                        aVar4.g(aVar4.d());
                    }
                    this.D0.q1();
                    return;
                }
                return;
            case 15:
                glide.a_.c_.m1 m1Var = this.x;
                if (m1Var != null) {
                    this.D0.T0(m1Var.I(), this.x.O(), this.x.P());
                    return;
                }
                return;
            case 16:
                D4(2);
                this.R.K0();
                return;
            case 17:
                D4(1);
                this.R.K0();
                return;
            case 18:
                this.x.t();
                D4(2);
                this.shootVideoCameraTouchView.setShowCut(false);
                this.shootVideoCameraTouchView.setIsShowDjwFrame(this.m1);
                this.shootVideoCameraTouchView.b0();
                this.R.K0();
                return;
            case 19:
                TemplateEntity A = glide.r_.a.n.g.s.i().A(this.g.getId().longValue());
                this.g = A;
                List list = (List) this.j.fromJson(A.getBgBeanJson(), new z3(this).getType());
                this.i.clear();
                this.i.addAll(list);
                int size = this.i.size();
                int i4 = this.h;
                if (size > i4) {
                    this.Y = this.i.get(i4);
                }
                this.D0.l1(A, this.h, false, 0);
                this.R.S0("Z14" + glide.w_.a.m.f.a(this.Y));
                return;
            case 20:
                glide.r_.a.n.d.t(u0Var.h(), 1);
                this.D0.O0(u0Var.h());
                this.R.S0("Z151_" + u0Var.h());
                return;
            case 21:
                this.R.K0();
                return;
            case 22:
                TemplateEntity A2 = glide.r_.a.n.g.s.i().A(this.g.getId().longValue());
                this.g = A2;
                List list2 = (List) this.j.fromJson(A2.getBgBeanJson(), new a4(this).getType());
                this.i.clear();
                this.i.addAll(list2);
                int size2 = this.i.size();
                int i5 = this.h;
                if (size2 > i5) {
                    this.Y = this.i.get(i5);
                    return;
                }
                return;
            case 23:
                int g4 = u0Var.g();
                if (g4 == 1) {
                    this.tvBtnSj.performClick();
                    return;
                }
                if (g4 == 2) {
                    this.tvBtnLm.performClick();
                    return;
                } else if (g4 == 3) {
                    this.tvBtnWlm.performClick();
                    return;
                } else {
                    if (g4 != 4) {
                        return;
                    }
                    this.tvBtnLanm.performClick();
                    return;
                }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void transitionsEvent(glide.r_.a.d.w0 w0Var) {
        char c5;
        glide.a_.c_.m1 m1Var;
        PendantCustomEntity pendantCustomEntity;
        char c6;
        ZbSettingConfig zbSettingConfig;
        List<glide.a_.c_.m1> overLayerList;
        Iterator<glide.a_.c_.m1> it;
        String transitionsSel;
        long transitionsTime;
        char c7;
        int i4 = w0Var.c;
        if (i4 == 0) {
            LocusAnimPop locusAnimPop = this.M0;
            if (locusAnimPop != null && locusAnimPop.q2()) {
                this.M0.Q1();
            }
            LSOSegmentLiveTest lSOSegmentLiveTest = this.shootVideoCamera;
            if (lSOSegmentLiveTest != null) {
                if (!this.R1) {
                    this.S1 = lSOSegmentLiveTest.getCameraLayer().O();
                    this.T1 = this.shootVideoCamera.getCameraLayer().P();
                }
                if (w0Var.a.equals("move_and_scale") || w0Var.a.equals("no_animation")) {
                    return;
                }
                v5(true);
                if (TextUtils.equals(w0Var.a, "use_locus_anim")) {
                    this.shootVideoCameraTouchView.setShowFrame(false);
                    this.M0.b3(this.Y, false);
                    return;
                }
                u4();
                if (this.E0 && !TextUtils.isEmpty(glide.r_.a.n.d.f375f) && glide.r_.a.n.d.f375f.equals("P")) {
                    this.shootVideoCameraTouchView.setShowFrame(false);
                }
                this.R1 = true;
                this.J0.add(glide.r_.a.p.x.A(w0Var.a, w0Var.b, this.shootVideoCamera.getCameraLayer(), new f(), this.S1, this.T1, true));
                return;
            }
            return;
        }
        if (i4 == 2) {
            LSOSegmentLiveTest lSOSegmentLiveTest2 = this.shootVideoCamera;
            if (lSOSegmentLiveTest2 != null) {
                List<glide.a_.c_.m1> overLayerList2 = lSOSegmentLiveTest2.getOverLayerList();
                if (overLayerList2.size() > 0) {
                    for (glide.a_.c_.m1 m1Var2 : overLayerList2) {
                        String T = m1Var2.T();
                        if (!TextUtils.isEmpty(T) && Long.parseLong(T) == w0Var.d) {
                            if (!this.O1) {
                                this.P1 = m1Var2.O();
                                this.Q1 = m1Var2.P();
                            }
                            u4();
                            if (this.E0 && !TextUtils.isEmpty(glide.r_.a.n.d.f375f)) {
                                this.shootVideoCameraTouchView.postDelayed(new g(), 100L);
                            }
                            if (!TextUtils.equals(w0Var.a, "use_locus_anim")) {
                                this.O1 = true;
                                this.J0.add(glide.r_.a.p.x.A(w0Var.a, w0Var.b, m1Var2, new h(w0Var), this.P1, this.Q1, false));
                                return;
                            }
                            String str = w0Var.e;
                            str.hashCode();
                            switch (str.hashCode()) {
                                case 65:
                                    if (str.equals("A")) {
                                        c5 = 0;
                                        break;
                                    }
                                    c5 = 65535;
                                    break;
                                case 66:
                                    if (str.equals("B")) {
                                        c5 = 1;
                                        break;
                                    }
                                    c5 = 65535;
                                    break;
                                case 67:
                                    if (str.equals("C")) {
                                        c5 = 2;
                                        break;
                                    }
                                    c5 = 65535;
                                    break;
                                case 85:
                                    if (str.equals("U")) {
                                        c5 = 3;
                                        break;
                                    }
                                    c5 = 65535;
                                    break;
                                case 86:
                                    if (str.equals("V")) {
                                        c5 = 4;
                                        break;
                                    }
                                    c5 = 65535;
                                    break;
                                case 87:
                                    if (str.equals("W")) {
                                        c5 = 5;
                                        break;
                                    }
                                    c5 = 65535;
                                    break;
                                default:
                                    c5 = 65535;
                                    break;
                            }
                            switch (c5) {
                                case 0:
                                    if (this.M0.n2()) {
                                        return;
                                    }
                                    this.M0.K3(true);
                                    this.M0.W2(this.Y, false);
                                    return;
                                case 1:
                                    if (this.M0.o2()) {
                                        return;
                                    }
                                    this.M0.L3(true);
                                    this.M0.Y2(this.Y, false);
                                    return;
                                case 2:
                                    if (this.M0.p2()) {
                                        return;
                                    }
                                    this.M0.M3(true);
                                    this.M0.Z2(this.Y, false);
                                    return;
                                case 3:
                                    if (this.M0.r2()) {
                                        return;
                                    }
                                    this.M0.O3(true);
                                    this.M0.d3(this.Y, false);
                                    return;
                                case 4:
                                    if (this.M0.s2()) {
                                        return;
                                    }
                                    this.M0.P3(true);
                                    this.M0.e3(this.Y, false);
                                    return;
                                case 5:
                                    if (this.M0.t2()) {
                                        return;
                                    }
                                    this.M0.Q3(true);
                                    this.M0.f3(this.Y, false);
                                    return;
                                default:
                                    return;
                            }
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i4 == 5) {
            if ((glide.r_.a.g.f.b && !glide.r_.a.g.f.c) || (m1Var = w0Var.f353f) == null || (pendantCustomEntity = w0Var.g) == null) {
                return;
            }
            glide.w_.a.m.a.b("aaat", "设置动画，lsoCamLayer.getTag():" + m1Var.T() + ",pendantCustomEntity.getPendantName():" + pendantCustomEntity.getPendantName());
            if (m1Var != null) {
                if (this.n.isAllTransitionsDisableOpen()) {
                    glide.w_.a.m.a.f("testu", "走了挂件添加成功不做动画");
                    return;
                }
                if (pendantCustomEntity.getTransitionsTime() == 0 || TextUtils.isEmpty(pendantCustomEntity.getTransitionsSel()) || pendantCustomEntity.getTransitionsSel().equals("no_animation")) {
                    if (this.n.getPendantTransitionsTime() == 0 || TextUtils.isEmpty(this.n.getSelPendantTransitions())) {
                        if (this.shootVideoCameraTouchView != null) {
                            if (this.E0 || glide.r_.a.n.d.e) {
                                String str2 = glide.r_.a.n.d.f375f;
                                if (this.N0) {
                                    str2 = this.M0.b2();
                                }
                                if (glide.r_.a.n.d.e) {
                                    str2 = "T1";
                                }
                                this.shootVideoCameraTouchView.setShowFrame(true, str2);
                                glide.w_.a.m.a.f("testnnn", "显示动画框");
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (!this.n.getSelPendantTransitions().equals("no_animation")) {
                        if (this.E0 && !TextUtils.isEmpty(glide.r_.a.n.d.f375f)) {
                            this.shootVideoCameraTouchView.postDelayed(new k(), 100L);
                        }
                        this.J0.add(glide.r_.a.p.x.A(this.n.getSelPendantTransitions(), this.n.getPendantTransitionsTime(), m1Var, new l(), m1Var.O(), m1Var.P(), false));
                        return;
                    }
                    if (this.shootVideoCameraTouchView == null || !this.E0) {
                        return;
                    }
                    String str3 = glide.r_.a.n.d.f375f;
                    if (this.N0) {
                        str3 = this.M0.b2();
                    }
                    this.shootVideoCameraTouchView.setShowFrame(true, str3);
                    glide.w_.a.m.a.f("testnnn", "显示动画框");
                    return;
                }
                if (this.E0 && !TextUtils.isEmpty(glide.r_.a.n.d.f375f)) {
                    this.shootVideoCameraTouchView.postDelayed(new i(), 100L);
                }
                if (!TextUtils.equals(pendantCustomEntity.getTransitionsSel(), "use_locus_anim")) {
                    this.J0.add(glide.r_.a.p.x.A(pendantCustomEntity.getTransitionsSel(), pendantCustomEntity.getTransitionsTime(), m1Var, new j(), m1Var.O(), m1Var.P(), false));
                    return;
                }
                String tier = pendantCustomEntity.getTier();
                tier.hashCode();
                switch (tier.hashCode()) {
                    case 65:
                        if (tier.equals("A")) {
                            c6 = 0;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 66:
                        if (tier.equals("B")) {
                            c6 = 1;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 67:
                        if (tier.equals("C")) {
                            c6 = 2;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 85:
                        if (tier.equals("U")) {
                            c6 = 3;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 86:
                        if (tier.equals("V")) {
                            c6 = 4;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 87:
                        if (tier.equals("W")) {
                            c6 = 5;
                            break;
                        }
                        c6 = 65535;
                        break;
                    default:
                        c6 = 65535;
                        break;
                }
                switch (c6) {
                    case 0:
                        if (this.M0.n2()) {
                            return;
                        }
                        this.M0.W2(this.Y, false);
                        return;
                    case 1:
                        if (this.M0.o2()) {
                            return;
                        }
                        this.M0.Y2(this.Y, false);
                        return;
                    case 2:
                        if (this.M0.p2()) {
                            return;
                        }
                        this.M0.Z2(this.Y, false);
                        return;
                    case 3:
                        if (this.M0.r2()) {
                            return;
                        }
                        this.M0.d3(this.Y, false);
                        return;
                    case 4:
                        if (this.M0.s2()) {
                            return;
                        }
                        this.M0.e3(this.Y, false);
                        return;
                    case 5:
                        if (this.M0.t2()) {
                            return;
                        }
                        this.M0.f3(this.Y, false);
                        return;
                    default:
                        return;
                }
            }
            return;
        }
        if (i4 == 6) {
            LocusAnimPop locusAnimPop2 = this.M0;
            if (locusAnimPop2 == null || !locusAnimPop2.q2()) {
                if (this.Y.getrXtransitionsSel().equals("no_animation")) {
                    if (this.n.getSelPortraitTransitions().equals("no_animation") || this.n.getSelPortraitTransitions().equals("move_and_scale") || (zbSettingConfig = this.n) == null) {
                        return;
                    }
                    long portraitTransitionsTime = zbSettingConfig.getPortraitTransitionsTime();
                    String selPortraitTransitions = this.n.getSelPortraitTransitions();
                    v5(true);
                    u4();
                    if (this.E0 && this.J && TextUtils.equals("P", glide.r_.a.n.d.f375f)) {
                        this.shootVideoCameraTouchView.setShowFrame(false);
                    }
                    glide.r_.a.p.x.t(this.R);
                    this.J0.add(glide.r_.a.p.x.A(selPortraitTransitions, portraitTransitionsTime, this.shootVideoCamera.getCameraLayer(), new m(), this.shootVideoCamera.getCameraLayer().O(), this.shootVideoCamera.getCameraLayer().P(), true));
                    return;
                }
                long j4 = this.Y.getrXtransitionsTime();
                String str4 = this.Y.getrXtransitionsSel();
                if (this.Y.getrXtransitionsSel().equals("move_and_scale")) {
                    return;
                }
                if (this.Y.getrXtransitionsSel().equals("use_locus_anim")) {
                    this.shootVideoCameraTouchView.setShowFrame(false);
                    this.M0.N3(true);
                    this.M0.b3(this.Y, false);
                    return;
                }
                v5(true);
                u4();
                if (this.E0 && this.J && TextUtils.equals("P", glide.r_.a.n.d.f375f)) {
                    this.shootVideoCameraTouchView.setShowFrame(false);
                }
                glide.r_.a.p.x.t(this.R);
                this.J0.add(glide.r_.a.p.x.A(str4, j4, this.shootVideoCamera.getCameraLayer(), new n(), this.shootVideoCamera.getCameraLayer().O(), this.shootVideoCamera.getCameraLayer().P(), true));
                return;
            }
            return;
        }
        if (i4 != 7) {
            return;
        }
        int[] iArr = {glide.r_.a.n.d.a_.size() + 1};
        glide.w_.a.m.a.f("aaat", "总共:剩余" + iArr[0]);
        LSOSegmentLiveTest lSOSegmentLiveTest3 = this.shootVideoCamera;
        if (lSOSegmentLiveTest3 == null || (overLayerList = lSOSegmentLiveTest3.getOverLayerList()) == null || overLayerList.size() == 0) {
            return;
        }
        Iterator<glide.a_.c_.m1> it2 = overLayerList.iterator();
        while (it2.hasNext()) {
            glide.a_.c_.m1 next = it2.next();
            String T2 = next.T();
            if (TextUtils.isEmpty(T2)) {
                it = it2;
            } else {
                PendantCustomEntity K4 = K4(T2);
                glide.w_.a.m.a.b("aatt", "lsoCamLayerPendant.getPendantName():" + K4.getPendantName() + ",transitionsSel:" + K4.getTransitionsSel());
                if (K4.getTransitionsSel().equals("no_animation")) {
                    ZbSettingConfig zbSettingConfig2 = this.n;
                    if (zbSettingConfig2 != null) {
                        transitionsSel = zbSettingConfig2.getSelPendantTransitions();
                        transitionsTime = this.n.getPendantTransitionsTime();
                    } else {
                        glide.w_.a.m.a.f("testu", "走了zbSettingConfig=null挂件:剩余" + iArr[0]);
                        iArr[0] = iArr[0] - 1;
                        w5(iArr);
                    }
                } else {
                    transitionsSel = K4.getTransitionsSel();
                    transitionsTime = K4.getTransitionsTime();
                    if (K4.getDelayShowTime() > 0 && transitionsSel.equals("alpha")) {
                        transitionsSel = "no_animation";
                    }
                }
                long j5 = transitionsTime;
                if (j5 != 0) {
                    next.F0(8);
                    next.F0(0);
                    if (this.E0) {
                        it = it2;
                        c7 = 0;
                        this.shootVideoCameraTouchView.setShowFrame(false);
                    } else {
                        it = it2;
                        c7 = 0;
                    }
                    if (transitionsSel.equals("no_animation")) {
                        iArr[c7] = iArr[c7] - 1;
                        w5(iArr);
                        glide.w_.a.m.a.f("testu", "走了transitionsSel.equals(TransitionsGloable.NO_ANIMATION)挂件:剩余" + iArr[c7]);
                    } else {
                        glide.w_.a.m.a.f("testppp", "pendantLsoCamLayer.getPositionX()=" + next.O() + ",pendantLsoCamLayer.getPositionY()=" + next.P());
                        glide.w_.a.m.a.f("testppp", "lsoCamLayerPendant.getCenterPositionX()=" + K4.getCenterPositionX() + ",lsoCamLayerPendant.getCenterPositionY()=" + K4.getCenterPositionY());
                        if (TextUtils.equals("use_locus_anim", transitionsSel)) {
                            iArr[0] = iArr[0] - 1;
                            String tier2 = K4.getTier();
                            if (TextUtils.equals(tier2, "A") && !this.M0.n2()) {
                                this.M0.K3(true);
                                this.M0.W2(this.Y, false);
                            }
                            if (TextUtils.equals(tier2, "B") && !this.M0.o2()) {
                                this.M0.L3(true);
                                this.M0.Y2(this.Y, false);
                            }
                            if (TextUtils.equals(tier2, "C") && !this.M0.p2()) {
                                this.M0.M3(true);
                                this.M0.Z2(this.Y, false);
                            }
                            if (TextUtils.equals(tier2, "U") && !this.M0.r2()) {
                                this.M0.O3(true);
                                this.M0.d3(this.Y, false);
                            }
                            if (TextUtils.equals(tier2, "V") && !this.M0.s2()) {
                                this.M0.P3(true);
                                this.M0.e3(this.Y, false);
                            }
                            if (TextUtils.equals(tier2, "W") && !this.M0.t2()) {
                                this.M0.Q3(true);
                                this.M0.f3(this.Y, false);
                            }
                        } else {
                            float centerPositionX = K4.getCenterPositionX();
                            float centerPositionY = K4.getCenterPositionY();
                            if (!glide.r_.a.g.a.a) {
                                List<Float> c8 = glide.r_.a.g.a.c(glide.w_.a.m.c.y(), glide.w_.a.m.c.x(), glide.r_.a.g.a.c, glide.r_.a.g.a.d, centerPositionX, centerPositionY, true);
                                centerPositionX = c8.get(1).floatValue();
                                centerPositionY = c8.get(2).floatValue();
                            }
                            float f5 = centerPositionX;
                            float f6 = centerPositionY;
                            if (f5 != 0.0f || f6 != 0.0f) {
                                next.k0(f5, f6);
                            }
                            this.J0.add(glide.r_.a.p.x.A(transitionsSel, j5, next, new o(iArr), next.O(), next.P(), false));
                        }
                    }
                } else {
                    it = it2;
                    iArr[0] = iArr[0] - 1;
                    w5(iArr);
                    glide.w_.a.m.a.f("testu", "走了transitionsTime==0挂件:剩余" + iArr[0]);
                }
                it2 = it;
            }
            it2 = it;
        }
    }

    public void u4() {
        if (this.J0.size() > 0) {
            for (int i4 = 0; i4 < this.J0.size(); i4++) {
                if (this.J0.get(i4) != null) {
                    this.J0.get(i4).cancel();
                }
            }
            this.J0.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u5() {
        try {
            String str = getExternalFilesDir("game").getAbsolutePath() + "/game_ding.mp3";
            MediaPlayer mediaPlayer = new MediaPlayer();
            mediaPlayer.setDataSource(str);
            mediaPlayer.prepareAsync();
            mediaPlayer.setOnPreparedListener(new q1(this, mediaPlayer));
            mediaPlayer.setOnCompletionListener(new r1(this, mediaPlayer));
            mediaPlayer.setLooping(false);
        } catch (Exception e5) {
            e5.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x00d2, code lost:
    
        if (r11 < r1) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004f A[Catch: all -> 0x02e9, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x000e, B:7:0x0013, B:14:0x0021, B:15:0x0040, B:17:0x004f, B:20:0x0059, B:23:0x0063, B:24:0x0069, B:26:0x00af, B:27:0x016a, B:29:0x0170, B:31:0x017b, B:40:0x01aa, B:41:0x01e1, B:43:0x01e9, B:45:0x01f2, B:47:0x01f8, B:48:0x025c, B:49:0x0208, B:50:0x0210, B:52:0x0218, B:54:0x0241, B:55:0x0255, B:56:0x01b0, B:60:0x01c4, B:61:0x01ca, B:62:0x0196, B:64:0x0261, B:66:0x0268, B:68:0x0272, B:69:0x0279, B:72:0x027e, B:74:0x0288, B:75:0x02c5, B:80:0x02a7, B:81:0x00b9, B:82:0x0030, B:83:0x00ca, B:85:0x00cf, B:87:0x00e3, B:89:0x00f2, B:92:0x00fc, B:95:0x0106, B:96:0x010c, B:98:0x0152, B:99:0x015b, B:100:0x00d4), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0059 A[Catch: all -> 0x02e9, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x000e, B:7:0x0013, B:14:0x0021, B:15:0x0040, B:17:0x004f, B:20:0x0059, B:23:0x0063, B:24:0x0069, B:26:0x00af, B:27:0x016a, B:29:0x0170, B:31:0x017b, B:40:0x01aa, B:41:0x01e1, B:43:0x01e9, B:45:0x01f2, B:47:0x01f8, B:48:0x025c, B:49:0x0208, B:50:0x0210, B:52:0x0218, B:54:0x0241, B:55:0x0255, B:56:0x01b0, B:60:0x01c4, B:61:0x01ca, B:62:0x0196, B:64:0x0261, B:66:0x0268, B:68:0x0272, B:69:0x0279, B:72:0x027e, B:74:0x0288, B:75:0x02c5, B:80:0x02a7, B:81:0x00b9, B:82:0x0030, B:83:0x00ca, B:85:0x00cf, B:87:0x00e3, B:89:0x00f2, B:92:0x00fc, B:95:0x0106, B:96:0x010c, B:98:0x0152, B:99:0x015b, B:100:0x00d4), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0063 A[Catch: all -> 0x02e9, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x000e, B:7:0x0013, B:14:0x0021, B:15:0x0040, B:17:0x004f, B:20:0x0059, B:23:0x0063, B:24:0x0069, B:26:0x00af, B:27:0x016a, B:29:0x0170, B:31:0x017b, B:40:0x01aa, B:41:0x01e1, B:43:0x01e9, B:45:0x01f2, B:47:0x01f8, B:48:0x025c, B:49:0x0208, B:50:0x0210, B:52:0x0218, B:54:0x0241, B:55:0x0255, B:56:0x01b0, B:60:0x01c4, B:61:0x01ca, B:62:0x0196, B:64:0x0261, B:66:0x0268, B:68:0x0272, B:69:0x0279, B:72:0x027e, B:74:0x0288, B:75:0x02c5, B:80:0x02a7, B:81:0x00b9, B:82:0x0030, B:83:0x00ca, B:85:0x00cf, B:87:0x00e3, B:89:0x00f2, B:92:0x00fc, B:95:0x0106, B:96:0x010c, B:98:0x0152, B:99:0x015b, B:100:0x00d4), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00af A[Catch: all -> 0x02e9, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x000e, B:7:0x0013, B:14:0x0021, B:15:0x0040, B:17:0x004f, B:20:0x0059, B:23:0x0063, B:24:0x0069, B:26:0x00af, B:27:0x016a, B:29:0x0170, B:31:0x017b, B:40:0x01aa, B:41:0x01e1, B:43:0x01e9, B:45:0x01f2, B:47:0x01f8, B:48:0x025c, B:49:0x0208, B:50:0x0210, B:52:0x0218, B:54:0x0241, B:55:0x0255, B:56:0x01b0, B:60:0x01c4, B:61:0x01ca, B:62:0x0196, B:64:0x0261, B:66:0x0268, B:68:0x0272, B:69:0x0279, B:72:0x027e, B:74:0x0288, B:75:0x02c5, B:80:0x02a7, B:81:0x00b9, B:82:0x0030, B:83:0x00ca, B:85:0x00cf, B:87:0x00e3, B:89:0x00f2, B:92:0x00fc, B:95:0x0106, B:96:0x010c, B:98:0x0152, B:99:0x015b, B:100:0x00d4), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00b9 A[Catch: all -> 0x02e9, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x000e, B:7:0x0013, B:14:0x0021, B:15:0x0040, B:17:0x004f, B:20:0x0059, B:23:0x0063, B:24:0x0069, B:26:0x00af, B:27:0x016a, B:29:0x0170, B:31:0x017b, B:40:0x01aa, B:41:0x01e1, B:43:0x01e9, B:45:0x01f2, B:47:0x01f8, B:48:0x025c, B:49:0x0208, B:50:0x0210, B:52:0x0218, B:54:0x0241, B:55:0x0255, B:56:0x01b0, B:60:0x01c4, B:61:0x01ca, B:62:0x0196, B:64:0x0261, B:66:0x0268, B:68:0x0272, B:69:0x0279, B:72:0x027e, B:74:0x0288, B:75:0x02c5, B:80:0x02a7, B:81:0x00b9, B:82:0x0030, B:83:0x00ca, B:85:0x00cf, B:87:0x00e3, B:89:0x00f2, B:92:0x00fc, B:95:0x0106, B:96:0x010c, B:98:0x0152, B:99:0x015b, B:100:0x00d4), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void u6(boolean r7, int r8, int r9, boolean r10, int r11, int r12) {
        /*
            Method dump skipped, instructions count: 748
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.act.LmZbActivity.u6(boolean, int, int, boolean, int, int):void");
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.Q = intent.getBooleanExtra("isStartDjw", false);
        this.e0 = intent.getBooleanExtra("isRecord", false);
        this.f0 = intent.getBooleanExtra("isRecordShowTcq", false);
        this.r0 = intent.getBooleanExtra("isStartController", false);
        this.X0 = intent.getBooleanExtra("isShowEdit", false);
        this.n1 = intent.getBooleanExtra("showGjPop", false);
        this.r1 = intent.getIntExtra("tcId", -1);
        glide.r_.a.g.f.a = this.e0;
        if (glide.w_.a.m.i.a("is_good_mode")) {
            glide.a_.a_.b.h();
        } else {
            glide.a_.a_.b.g();
        }
    }

    public final void v4() {
        glide.r_.a.p.p.m().s();
        glide.r_.a.p.r.s().I();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v5(boolean z4) {
        if (!this.N0 || z4) {
            LocusAnimPop locusAnimPop = this.M0;
            if (locusAnimPop == null || !locusAnimPop.q2()) {
                runOnUiThread(new s3(z4));
            }
        }
    }

    public void v6() {
        if (this.n.isMarqueeIsOpen()) {
            if (this.n.isFixed()) {
                TranslateAnimation translateAnimation = this.v0;
                if (translateAnimation != null) {
                    translateAnimation.cancel();
                    this.v0 = null;
                }
                this.hsMarqueeConainer.setVisibility(8);
                Y5();
                this.tvPmd.setVisibility(0);
                return;
            }
            this.hsMarqueeConainer.setVisibility(0);
            this.tvPmd.setVisibility(8);
            Y1 = Float.parseFloat(this.n.getTextSpeedNum() + "") / 300.0f;
            this.rvMarquee.getViewTreeObserver().addOnGlobalLayoutListener(new r0());
        }
    }

    public final void w4(boolean z4) {
        if (this.u0 == null) {
            l();
            this.u0 = new glide.w_.a.m.k(this);
        }
        this.u0.g(new n3(z4), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w5(int[] iArr) {
        if (glide.r_.a.g.f.b || iArr[0] != 0 || this.M0.l2()) {
            return;
        }
        runOnUiThread(new p());
    }

    public void w6(glide.a_.c_.m1 m1Var, String str, long j4, String str2) {
        u4();
        if (this.E0 && !TextUtils.isEmpty(glide.r_.a.n.d.f375f) && glide.r_.a.n.d.f375f.equals(str2)) {
            this.shootVideoCameraTouchView.setShowFrame(false, str2);
        }
        this.J0.add(glide.r_.a.p.x.A(str, j4, m1Var, new k0(str2), m1Var.O(), m1Var.P(), false));
    }

    public final void x4(long j4) {
        m().post(new o2(j4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void x5(PushConfigBean2 pushConfigBean2, int i4) {
        o();
        if (i4 == 1) {
            TipPop tipPop = new TipPop(this);
            tipPop.q0("温馨提示");
            tipPop.l0("直播需要打开屏幕录制权限才能使用哦");
            tipPop.i0("确定");
            tipPop.p0(new a0(this));
            tipPop.a0();
        } else {
            TipPop tipPop2 = new TipPop(this);
            tipPop2.q0("温馨提示");
            tipPop2.l0("推流失败，请确认您的网络畅通与推流地址输入正确。");
            tipPop2.i0("去修改推流地址");
            tipPop2.j0("取消");
            tipPop2.p0(new b0());
            tipPop2.a0();
        }
        F6();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void x6(PushConfigBean2 pushConfigBean2) {
        if (this.W == null) {
            this.W = new TXLivePusher(this);
        }
        if (this.X == null) {
            this.X = new f4(this, null);
        }
        TXLivePushConfig tXLivePushConfig = new TXLivePushConfig();
        tXLivePushConfig.enableNearestIP(false);
        glide.w_.a.m.a.b("aaat", "pushConfigBean.dpi:" + pushConfigBean2.dpi);
        tXLivePushConfig.setAutoAdjustBitrate(true);
        tXLivePushConfig.setMaxVideoBitrate(1500);
        tXLivePushConfig.setMinVideoBitrate(1200);
        int i4 = pushConfigBean2.dpi;
        if (i4 == 540) {
            tXLivePushConfig.setVideoResolution(1);
            glide.w_.a.m.a.b("aaat", "RESOLUTION_540P");
        } else if (i4 == 720) {
            tXLivePushConfig.setVideoResolution(2);
            glide.w_.a.m.a.b("aaat", "RESOLUTION_720P");
        } else if (i4 == 1080) {
            tXLivePushConfig.setVideoResolution(30);
            glide.w_.a.m.a.b("aaat", "RESOLUTION_1080P");
        }
        tXLivePushConfig.setVideoFPS(pushConfigBean2.fps);
        tXLivePushConfig.enableScreenCaptureAutoRotate(true);
        this.W.setConfig(tXLivePushConfig);
        this.W.getAudioEffectManager().setVoiceCaptureVolume(pushConfigBean2.micVolume);
        this.W.setPushListener(this.X);
        ScreenRecordingService.b(this);
        this.W.startScreenCapture();
        int startPusher = this.W.startPusher(pushConfigBean2.pushUrl);
        glide.w_.a.m.a.b("aaat", "pushConfigBean.pushUrl：" + pushConfigBean2.pushUrl);
        if (startPusher != 0) {
            x5(pushConfigBean2, 0);
            return;
        }
        this.p = true;
        this.ivStartZb.setImageResource(R.drawable.sel_zb_stop_bg);
        this.tvStartZb.setText("下播");
    }

    public final void y4() {
        glide.r_.a.i.d.a aVar = this.w;
        if (aVar != null) {
            aVar.c();
            this.w = null;
        }
        Timer timer = this.O;
        if (timer != null) {
            timer.cancel();
            this.O = null;
        }
    }

    public final void y5(BgBean.ProductBean productBean) {
        MoveGroup moveGroup = this.moveGroup;
        if (moveGroup == null) {
            return;
        }
        moveGroup.setInit(productBean.getWidth(), productBean.getHeight(), this.myImgVideoBannerView, productBean.getAngle(), productBean.getScale(), productBean.getLayoutPoint());
        f5();
    }

    public final void y6() {
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(1000L);
        scaleAnimation.setAnimationListener(new z0());
        this.tvCountdown.startAnimation(scaleAnimation);
        this.tvCountdown.setText("开始录制");
    }

    public final void z4() {
        glide.w_.a.m.a.b("ddd", "destroyNetty");
        m5("004");
        this.R.R0(506);
        this.M = false;
        y4();
        m().post(new t3());
    }

    public final void z5(TemplateEntity templateEntity, int i4) {
        TemplateEntity templateEntity2 = this.g;
        if (templateEntity2 != null) {
            this.q0 = templateEntity2.getFinalIsYanBo();
        }
        this.g = templateEntity;
        if (this.t) {
            c6(templateEntity, i4);
            return;
        }
        this.h = i4;
        this.t0 = true;
        K5(templateEntity.getId().longValue(), this.h);
    }

    public final void z6() {
        this.llShootGesture.setVisibility(8);
        boolean z4 = true;
        this.startShootView.setRecordNoTip(true);
        if (this.llToolbar.getVisibility() != 0 && this.llLeftTool.getVisibility() != 0) {
            z4 = false;
        }
        if (z4) {
            Q4(false);
        }
        this.i0 = this.h0;
        s4();
        if (glide.r_.a.p.r.s().D()) {
            glide.r_.a.p.r.s().F();
        }
        this.flCountdown.setVisibility(0);
        if (this.h0 <= 0) {
            A6();
            return;
        }
        d1 d1Var = new d1(this.h0 * 1000, 1000L);
        this.k0 = d1Var;
        d1Var.start();
    }
}
