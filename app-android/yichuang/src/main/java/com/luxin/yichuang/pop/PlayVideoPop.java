package com.luxin.yichuang.pop;

import android.content.Context;
import android.graphics.Color;
import android.graphics.SurfaceTexture;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.RelatedCourseAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.CourseStudyBean;
import com.luxin.yichuang.ui.act.MainActivity;
import com.six.common.base.BaseActivity;
import com.six.nicevideoplayer.NiceTextureView;
import glide.r_.a.d.m;
import glide.r_.a.p.h0.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;
import razerdp.basepopup.BasePopupWindow;
import tv.danmaku.ijk.media.player.AndroidMediaPlayer;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PlayVideoPop extends BasePopupWindow {
    public RelatedCourseAdapter A;
    public boolean B;

    @BindView(R.id.iv_play_or_stop)
    public ImageView ivPlayOrStop;
    public IMediaPlayer k;
    public boolean l;

    @BindView(R.id.ll_btn)
    public LinearLayout llBtn;

    @BindView(R.id.ll_related_course)
    public LinearLayout llRelatedCourse;

    @BindView(R.id.ll_video_info)
    public LinearLayout llVideoInfo;
    public long m;
    public Timer n;
    public boolean o;
    public boolean p;
    public String q;
    public String r;

    @BindView(R.id.recycler_view)
    public RecyclerView rlRelatedCourse;

    @BindView(R.id.rl_root_view)
    public RelativeLayout rlRootView;

    @BindView(R.id.rl_surface)
    public RelativeLayout rlSurface;

    @BindView(R.id.rl_video)
    public RelativeLayout rlVideo;
    public Runnable s;

    @BindView(R.id.seek_bar)
    public SeekBar seekBarTime;
    public NiceTextureView t;

    @BindView(R.id.tv_end_time)
    public TextView tvEndTime;

    @BindView(R.id.tv_full_play)
    public TextView tvFullPlay;

    @BindView(R.id.tv_init_time)
    public TextView tvInitTime;

    @BindView(R.id.tv_screen_state)
    public TextView tvScreenState;

    @BindView(2131365523)
    public TextView tvTip;

    @BindView(2131365529)
    public TextView tvTipTitle;
    public SurfaceTexture u;
    public Surface v;

    @BindView(R.id.view_placeholder)
    public View viewPlaceHolder;
    public final BaseActivity w;
    public View x;
    public long y;
    public boolean z;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.d {

        /* renamed from: com.luxin.yichuang.pop.PlayVideoPop$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0008a implements a.e {
            public C0008a() {
            }

            @Override // glide.r_.a.p.h0.a.e
            public void a(CourseStudyBean courseStudyBean) {
                PlayVideoPop.this.q = courseStudyBean.getTitle();
                PlayVideoPop playVideoPop = PlayVideoPop.this;
                playVideoPop.tvTipTitle.setText(playVideoPop.B0(courseStudyBean.getTitle()));
                PlayVideoPop.this.I0(courseStudyBean.getCourseUrl());
                PlayVideoPop.this.G0(courseStudyBean);
            }
        }

        public a() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (PlayVideoPop.this.k.isPlaying()) {
                PlayVideoPop.this.E0();
            }
            PlayVideoPop.this.y = 0L;
            glide.r_.a.p.h0.a.a(((CourseStudyBean.CourseBean) baseQuickAdapter.getData().get(i)).getId(), new C0008a());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (PlayVideoPop.this.k.isPlaying()) {
                PlayVideoPop.this.llBtn.setVisibility(8);
                PlayVideoPop.this.tvScreenState.setVisibility(8);
                PlayVideoPop.this.ivPlayOrStop.setVisibility(8);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements TextureView.SurfaceTextureListener {
        public c() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(@NonNull SurfaceTexture surfaceTexture, int i, int i2) {
            glide.w_.a.m.a.c("onSurfaceTextureAvailable");
            if (PlayVideoPop.this.u == null) {
                PlayVideoPop.this.u = surfaceTexture;
                if (PlayVideoPop.this.v == null) {
                    PlayVideoPop.this.v = new Surface(PlayVideoPop.this.u);
                }
                PlayVideoPop.this.k.setSurface(PlayVideoPop.this.v);
                return;
            }
            if (PlayVideoPop.this.t.getSurfaceTexture() == null) {
                PlayVideoPop.this.t.setSurfaceTexture(PlayVideoPop.this.u);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(@NonNull SurfaceTexture surfaceTexture) {
            return PlayVideoPop.this.u == null;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(@NonNull SurfaceTexture surfaceTexture, int i, int i2) {
            glide.w_.a.m.a.c("onSurfaceTextureSizeChanged");
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(@NonNull SurfaceTexture surfaceTexture) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements IMediaPlayer.OnPreparedListener {
        public d() {
        }

        public void onPrepared(IMediaPlayer iMediaPlayer) {
            PlayVideoPop playVideoPop = PlayVideoPop.this;
            playVideoPop.m = playVideoPop.k.getDuration();
            PlayVideoPop playVideoPop2 = PlayVideoPop.this;
            playVideoPop2.tvEndTime.setText(glide.w_.a.m.j.j(playVideoPop2.m));
            PlayVideoPop playVideoPop3 = PlayVideoPop.this;
            playVideoPop3.seekBarTime.setMax((int) playVideoPop3.m);
            PlayVideoPop.this.l = true;
            glide.w_.a.m.a.c("seekTime:" + PlayVideoPop.this.y);
            PlayVideoPop.this.k.seekTo(PlayVideoPop.this.y);
            if (!PlayVideoPop.this.B) {
                PlayVideoPop.this.D0();
                PlayVideoPop.this.B = true;
            } else {
                PlayVideoPop.this.E0();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements IMediaPlayer.OnCompletionListener {
        public e() {
        }

        public void onCompletion(IMediaPlayer iMediaPlayer) {
            glide.w_.a.m.a.c("onCompletion");
            if (PlayVideoPop.this.n != null) {
                PlayVideoPop.this.n.cancel();
                PlayVideoPop.this.n = null;
            }
            PlayVideoPop.this.p = true;
            PlayVideoPop.this.ivPlayOrStop.setImageResource(R.drawable.icon_record_stop);
            PlayVideoPop.this.J0();
            PlayVideoPop.this.seekBarTime.setProgress(0);
            PlayVideoPop.this.k.seekTo(0L);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements IMediaPlayer.OnErrorListener {
        public f(PlayVideoPop playVideoPop) {
        }

        public boolean onError(IMediaPlayer iMediaPlayer, int i, int i2) {
            glide.w_.a.m.a.c("onError");
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements IMediaPlayer.OnSeekCompleteListener {
        public g() {
        }

        public void onSeekComplete(IMediaPlayer iMediaPlayer) {
            PlayVideoPop.this.o = false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements IMediaPlayer.OnVideoSizeChangedListener {
        public h() {
        }

        public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i, int i2, int i3, int i4) {
            glide.w_.a.m.a.c("onVideoSizeChanged");
            PlayVideoPop.this.t.a(i, i2);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements SeekBar.OnSeekBarChangeListener {
        public i() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (i == 0) {
                PlayVideoPop.this.tvInitTime.setText("00:00");
            } else {
                PlayVideoPop.this.tvInitTime.setText(glide.w_.a.m.j.j((int) PlayVideoPop.this.k.getCurrentPosition()));
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            PlayVideoPop.this.o = true;
            glide.w_.a.m.a.c("onStartTrackingTouch");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            glide.w_.a.m.a.c("onStopTrackingTouch");
            PlayVideoPop.this.o = false;
            PlayVideoPop.this.k.seekTo(seekBar.getProgress());
            PlayVideoPop playVideoPop = PlayVideoPop.this;
            playVideoPop.tvInitTime.setText(glide.w_.a.m.j.j(playVideoPop.k.getCurrentPosition()));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends TimerTask {
        public j() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (PlayVideoPop.this.o) {
                return;
            }
            if (PlayVideoPop.this.p) {
                PlayVideoPop.this.seekBarTime.setProgress(0);
                PlayVideoPop.this.p = false;
            } else {
                PlayVideoPop playVideoPop = PlayVideoPop.this;
                playVideoPop.seekBarTime.setProgress((int) playVideoPop.k.getCurrentPosition());
            }
        }
    }

    public PlayVideoPop(Context context) {
        super(context);
        this.y = 0L;
        this.B = false;
        W(17);
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099961));
        this.w = (BaseActivity) i();
        SpannableString spannableString = new SpannableString("场景组内的场景关联了配套的表演挂件，您切换到这些场景时，遥控器手机的【关联挂件】中会自动显示关联挂件，让你直播表演更流畅");
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FFFF6464")), 34, 40, 18);
        this.tvTip.setText(spannableString);
    }

    public void A0() {
        this.z = false;
        this.y = this.seekBarTime.getProgress();
        F0();
        this.rlRootView.removeView(this.rlVideo);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.height = glide.w_.a.m.c.i(284.0f);
        layoutParams.topMargin = glide.w_.a.m.c.i(18.0f);
        layoutParams.leftMargin = glide.w_.a.m.c.i(35.0f);
        layoutParams.rightMargin = glide.w_.a.m.c.i(35.0f);
        layoutParams.weight = 1.0f;
        this.llVideoInfo.addView(this.rlVideo, 1, layoutParams);
        this.tvScreenState.setText("全屏");
        this.viewPlaceHolder.setVisibility(8);
        I0(this.r);
    }

    public String B0(String str) {
        String str2;
        int length = str.length() / 11;
        if (length <= 0) {
            return str;
        }
        int i2 = 0;
        String str3 = "";
        while (i2 <= length) {
            int i3 = i2 + 1;
            int i4 = i3 * 11;
            if (i4 < str.length()) {
                str2 = str3 + str.substring(i2 * 11, i4) + "\n";
            } else {
                str2 = str3 + str.substring(i2 * 11, str.length());
            }
            str3 = str2;
            i2 = i3;
        }
        return str3;
    }

    public void C0() {
        if (this.k == null) {
            return;
        }
        if (this.s == null) {
            this.s = new b();
        }
        this.w.m().removeCallbacks(this.s);
        this.w.m().postDelayed(this.s, 4000L);
    }

    public void D0() {
        IMediaPlayer iMediaPlayer = this.k;
        if (iMediaPlayer == null) {
            return;
        }
        if (iMediaPlayer.isPlaying()) {
            this.k.pause();
        }
        Timer timer = this.n;
        if (timer != null) {
            timer.cancel();
            this.n = null;
        }
        this.ivPlayOrStop.setImageResource(R.drawable.icon_record_stop);
    }

    public void E0() {
        if (this.k == null) {
            return;
        }
        C0();
        if (this.k.isPlaying()) {
            D0();
            return;
        }
        if (this.l) {
            this.k.start();
            if (this.n == null) {
                this.n = new Timer();
            }
            this.n.schedule(new j(), 0L, 60L);
            this.ivPlayOrStop.setImageResource(R.drawable.icon_record_play);
        }
    }

    public void F0() {
        BaseActivity baseActivity = this.w;
        if (baseActivity != null && this.s != null) {
            baseActivity.m().removeCallbacks(this.s);
        }
        SeekBar seekBar = this.seekBarTime;
        if (seekBar != null) {
            seekBar.setOnSeekBarChangeListener(null);
        }
        Timer timer = this.n;
        if (timer != null) {
            timer.cancel();
            this.n = null;
        }
        IMediaPlayer iMediaPlayer = this.k;
        if (iMediaPlayer != null) {
            iMediaPlayer.stop();
            this.k.release();
            this.k = null;
        }
        Surface surface = this.v;
        if (surface != null) {
            surface.release();
            this.v = null;
        }
        SurfaceTexture surfaceTexture = this.u;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.u = null;
        }
        RelativeLayout relativeLayout = this.rlSurface;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
    }

    public final void G0(CourseStudyBean courseStudyBean) {
        this.A.setList(courseStudyBean.getList());
    }

    public void H0(CourseStudyBean courseStudyBean) {
        this.q = courseStudyBean.getTitle();
        this.tvTipTitle.setText(B0(courseStudyBean.getTitle()));
        I0(courseStudyBean.getCourseUrl());
        if (courseStudyBean.getList().size() > 0) {
            this.llRelatedCourse.setVisibility(0);
            this.rlRelatedCourse.setLayoutManager(new LinearLayoutManager(i()));
            RelatedCourseAdapter relatedCourseAdapter = new RelatedCourseAdapter(new ArrayList());
            this.A = relatedCourseAdapter;
            this.rlRelatedCourse.setAdapter(relatedCourseAdapter);
            this.A.setOnItemClickListener(new a());
            G0(courseStudyBean);
        }
    }

    public void I0(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.r = str;
        if (this.k == null) {
            this.k = new AndroidMediaPlayer();
            NiceTextureView niceTextureView = new NiceTextureView(i());
            this.t = niceTextureView;
            niceTextureView.setSurfaceTextureListener(new c());
            this.rlSurface.addView(this.t, new LinearLayout.LayoutParams(-1, -1));
        }
        try {
            this.k.reset();
            this.k.setDataSource(MyApp.r().j(str));
            this.k.prepareAsync();
            this.k.setOnPreparedListener(new d());
            this.k.setOnCompletionListener(new e());
            this.k.setOnErrorListener(new f(this));
            this.k.setOnSeekCompleteListener(new g());
            this.k.setOnVideoSizeChangedListener(new h());
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        this.seekBarTime.setOnSeekBarChangeListener(new i());
    }

    public void J0() {
        IMediaPlayer iMediaPlayer = this.k;
        if (iMediaPlayer == null) {
            return;
        }
        if (!iMediaPlayer.isPlaying() && this.s != null) {
            this.w.m().removeCallbacks(this.s);
        }
        this.llBtn.setVisibility(0);
        this.tvScreenState.setVisibility(0);
        this.ivPlayOrStop.setVisibility(0);
    }

    public View b() {
        View e2 = e(R.layout.pop_play_vedio);
        this.x = e2;
        ButterKnife.bind(this, e2);
        return this.x;
    }

    public void f() {
        super.f();
        this.B = false;
        F0();
    }

    @OnClick({R.id.rl_surface, R.id.iv_play_or_stop, 2131364299, R.id.tv_screen_state, 2131364579, R.id.tv_share_course, R.id.tv_to_h5_course, R.id.tv_full_play})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.iv_play_or_stop /* 2131362650 */:
                E0();
                return;
            case R.id.rl_surface /* 2131363891 */:
                if (this.llBtn.getVisibility() == 8) {
                    this.llBtn.setVisibility(0);
                    this.ivPlayOrStop.setVisibility(0);
                    this.tvScreenState.setVisibility(0);
                } else {
                    this.llBtn.setVisibility(8);
                    this.ivPlayOrStop.setVisibility(8);
                    this.tvScreenState.setVisibility(8);
                }
                C0();
                return;
            case 2131364299:
            case 2131364579:
                f();
                return;
            case R.id.tv_full_play /* 2131364796 */:
                z0();
                return;
            case R.id.tv_screen_state /* 2131365306 */:
                if (this.z) {
                    A0();
                    return;
                } else {
                    z0();
                    return;
                }
            case R.id.tv_share_course /* 2131365361 */:
                glide.w_.a.m.c.c("【APP内视频教程】" + this.q + "?【点开学习】" + this.r + "\n(温馨提示：APP教程内可以搜索你想要的内容，让你学习更方便)", "教程链接已复制，您可以\n粘贴分享给您的朋友学习哦。");
                return;
            case R.id.tv_to_h5_course /* 2131365535 */:
                MainActivity.C1(i());
                q.a.a.c.c().l(new m(1));
                f();
                return;
            default:
                return;
        }
    }

    public void z0() {
        this.z = true;
        this.y = this.seekBarTime.getProgress();
        F0();
        this.llVideoInfo.removeView(this.rlVideo);
        this.rlRootView.addView(this.rlVideo, new FrameLayout.LayoutParams(-1, -1));
        this.tvScreenState.setText("收起");
        this.viewPlaceHolder.setVisibility(0);
        this.tvFullPlay.setVisibility(8);
        I0(this.r);
    }
}
