package com.six.nicevideoplayer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.DrawableRes;
import f.w.c.a;
import f.w.c.c;
import f.w.c.e;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TxVideoPlayerController extends NiceVideoPlayerController implements View.OnClickListener, SeekBar.OnSeekBarChangeListener, a.c {
    public SeekBar A;
    public TextView B;
    public ImageView C;
    public TextView D;
    public LinearLayout E;
    public TextView F;
    public LinearLayout G;
    public TextView H;
    public ProgressBar I;
    public LinearLayout J;
    public ProgressBar K;
    public LinearLayout L;
    public ProgressBar M;
    public LinearLayout N;
    public TextView O;
    public LinearLayout P;
    public TextView Q;
    public TextView R;
    public boolean S;
    public CountDownTimer T;
    public List<f.w.c.b> U;
    public int V;
    public f.w.c.a W;
    public boolean a0;
    public BroadcastReceiver b0;
    public Context n;
    public ImageView o;
    public ImageView p;
    public LinearLayout q;
    public ImageView r;
    public TextView s;
    public LinearLayout t;
    public ImageView u;
    public TextView v;
    public LinearLayout w;
    public ImageView x;
    public TextView y;
    public TextView z;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int intExtra = intent.getIntExtra("status", 1);
            if (intExtra == 2) {
                TxVideoPlayerController.this.u.setImageResource(R.drawable.battery_charging);
                return;
            }
            if (intExtra == 5) {
                TxVideoPlayerController.this.u.setImageResource(R.drawable.battery_full);
                return;
            }
            int intExtra2 = (int) ((intent.getIntExtra("level", 0) / intent.getIntExtra("scale", 0)) * 100.0f);
            if (intExtra2 <= 10) {
                TxVideoPlayerController.this.u.setImageResource(R.drawable.battery_10);
                return;
            }
            if (intExtra2 <= 20) {
                TxVideoPlayerController.this.u.setImageResource(R.drawable.battery_20);
                return;
            }
            if (intExtra2 <= 50) {
                TxVideoPlayerController.this.u.setImageResource(R.drawable.battery_50);
            } else if (intExtra2 <= 80) {
                TxVideoPlayerController.this.u.setImageResource(R.drawable.battery_80);
            } else if (intExtra2 <= 100) {
                TxVideoPlayerController.this.u.setImageResource(R.drawable.battery_100);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends CountDownTimer {
        public b(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            TxVideoPlayerController.this.setTopBottomVisible(false);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
        }
    }

    public TxVideoPlayerController(Context context) {
        super(context);
        this.b0 = new a();
        this.n = context;
        r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTopBottomVisible(boolean z) {
        this.q.setVisibility(z ? 0 : 8);
        this.w.setVisibility(z ? 0 : 8);
        this.S = z;
        if (z) {
            if (this.b.k() || this.b.g()) {
                return;
            }
            s();
            return;
        }
        q();
    }

    @Override // f.w.c.a.c
    public void a() {
        setTopBottomVisible(true);
    }

    @Override // f.w.c.a.c
    public void b(int i) {
        f.w.c.b bVar = this.U.get(i);
        this.B.setText(bVar.a);
        long currentPosition = this.b.getCurrentPosition();
        this.b.a();
        this.b.setUp(bVar.c, null);
        this.b.c(currentPosition);
    }

    @Override // com.six.nicevideoplayer.NiceVideoPlayerController
    public void d() {
        this.J.setVisibility(8);
    }

    @Override // com.six.nicevideoplayer.NiceVideoPlayerController
    public void e() {
        this.G.setVisibility(8);
    }

    @Override // com.six.nicevideoplayer.NiceVideoPlayerController
    public void f() {
        this.L.setVisibility(8);
    }

    @Override // com.six.nicevideoplayer.NiceVideoPlayerController
    public void g(int i) {
        if (i == 10) {
            this.r.setVisibility(8);
            this.C.setImageResource(R.drawable.ic_player_enlarge);
            this.C.setVisibility(0);
            this.B.setVisibility(8);
            this.t.setVisibility(8);
            if (this.a0) {
                this.n.unregisterReceiver(this.b0);
                this.a0 = false;
                return;
            }
            return;
        }
        if (i != 11) {
            if (i != 13) {
                return;
            }
            this.r.setVisibility(0);
            this.B.setVisibility(8);
            return;
        }
        this.r.setVisibility(0);
        this.C.setVisibility(8);
        this.C.setImageResource(R.drawable.ic_player_shrink);
        List<f.w.c.b> list = this.U;
        if (list != null && list.size() > 1) {
            this.B.setVisibility(0);
        }
        this.t.setVisibility(0);
        if (this.a0) {
            return;
        }
        this.n.registerReceiver(this.b0, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        this.a0 = true;
    }

    @Override // com.six.nicevideoplayer.NiceVideoPlayerController
    public void h(int i) {
        switch (i) {
            case -1:
                c();
                setTopBottomVisible(false);
                this.q.setVisibility(0);
                this.N.setVisibility(0);
                return;
            case 0:
            default:
                return;
            case 1:
                this.o.setVisibility(8);
                this.E.setVisibility(0);
                this.F.setText("正在准备...");
                this.N.setVisibility(8);
                this.P.setVisibility(8);
                this.q.setVisibility(8);
                this.w.setVisibility(8);
                this.p.setVisibility(8);
                this.D.setVisibility(8);
                return;
            case 2:
                m();
                return;
            case 3:
                this.E.setVisibility(8);
                this.x.setImageResource(R.drawable.ic_player_pause);
                s();
                return;
            case 4:
                this.E.setVisibility(8);
                this.x.setImageResource(R.drawable.ic_player_start);
                q();
                return;
            case 5:
                this.E.setVisibility(0);
                this.x.setImageResource(R.drawable.ic_player_pause);
                this.F.setText("正在缓冲...");
                s();
                return;
            case 6:
                this.E.setVisibility(0);
                this.x.setImageResource(R.drawable.ic_player_start);
                this.F.setText("正在缓冲...");
                q();
                return;
            case 7:
                c();
                setTopBottomVisible(false);
                this.o.setVisibility(0);
                this.P.setVisibility(0);
                return;
        }
    }

    @Override // com.six.nicevideoplayer.NiceVideoPlayerController
    public void i() {
        this.S = false;
        c();
        q();
        this.A.setProgress(0);
        this.A.setSecondaryProgress(0);
        this.p.setVisibility(0);
        this.o.setVisibility(0);
        this.w.setVisibility(8);
        this.C.setImageResource(R.drawable.ic_player_enlarge);
        this.D.setVisibility(0);
        this.q.setVisibility(0);
        this.r.setVisibility(8);
        this.E.setVisibility(8);
        this.N.setVisibility(8);
        this.P.setVisibility(8);
    }

    @Override // com.six.nicevideoplayer.NiceVideoPlayerController
    public void j(int i) {
        this.J.setVisibility(0);
        this.K.setProgress(i);
    }

    @Override // com.six.nicevideoplayer.NiceVideoPlayerController
    public void k(long j, int i) {
        this.G.setVisibility(0);
        long j2 = ((float) (j * i)) / 100.0f;
        this.H.setText(e.b(j2));
        this.I.setProgress(i);
        this.A.setProgress(i);
        this.y.setText(e.b(j2));
    }

    @Override // com.six.nicevideoplayer.NiceVideoPlayerController
    public void l(int i) {
        this.L.setVisibility(0);
        this.M.setProgress(i);
    }

    @Override // com.six.nicevideoplayer.NiceVideoPlayerController
    public void n() {
        long currentPosition = this.b.getCurrentPosition();
        long duration = this.b.getDuration();
        this.A.setSecondaryProgress(this.b.getBufferPercentage());
        this.A.setProgress((int) ((((float) currentPosition) * 100.0f) / ((float) duration)));
        this.y.setText(e.b(currentPosition));
        this.z.setText(e.b(duration));
        this.v.setText(new SimpleDateFormat("HH:mm", Locale.CHINA).format(new Date()));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.p) {
            if (this.b.j()) {
                this.b.start();
                return;
            }
            return;
        }
        if (view == this.r) {
            if (this.b.h()) {
                this.b.b();
                return;
            } else {
                if (this.b.i()) {
                    this.b.m();
                    return;
                }
                return;
            }
        }
        if (view == this.x) {
            if (!this.b.isPlaying() && !this.b.p()) {
                if (this.b.k() || this.b.g()) {
                    this.b.e();
                    return;
                }
                return;
            }
            this.b.pause();
            return;
        }
        if (view == this.C) {
            if (!this.b.q() && !this.b.i()) {
                if (this.b.h()) {
                    this.b.b();
                    return;
                }
                return;
            }
            this.b.o();
            return;
        }
        if (view == this.B) {
            setTopBottomVisible(false);
            this.W.show();
            return;
        }
        TextView textView = this.O;
        if (view == textView) {
            this.b.e();
            return;
        }
        if (view == this.Q) {
            textView.performClick();
            return;
        }
        if (view == this.R) {
            Toast.makeText(this.n, "分享", 0).show();
            return;
        }
        if (view == this) {
            if (this.b.isPlaying() || this.b.k() || this.b.p() || this.b.g()) {
                setTopBottomVisible(!this.S);
            }
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        if (this.b.g() || this.b.k()) {
            this.b.e();
        }
        this.b.seekTo(((float) (this.b.getDuration() * seekBar.getProgress())) / 100.0f);
        s();
    }

    public final void q() {
        CountDownTimer countDownTimer = this.T;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    public final void r() {
        LayoutInflater.from(this.n).inflate(R.layout.tx_video_palyer_controller, (ViewGroup) this, true);
        this.p = (ImageView) findViewById(R.id.center_start);
        this.o = (ImageView) findViewById(R.id.image);
        this.q = (LinearLayout) findViewById(R.id.top);
        this.r = (ImageView) findViewById(R.id.back);
        this.s = (TextView) findViewById(R.id.title);
        this.t = (LinearLayout) findViewById(R.id.battery_time);
        this.u = (ImageView) findViewById(R.id.battery);
        this.v = (TextView) findViewById(R.id.time);
        this.w = (LinearLayout) findViewById(R.id.bottom);
        this.x = (ImageView) findViewById(R.id.restart_or_pause);
        this.y = (TextView) findViewById(R.id.position);
        this.z = (TextView) findViewById(R.id.duration);
        this.A = (SeekBar) findViewById(R.id.seek);
        this.C = (ImageView) findViewById(R.id.full_screen);
        this.B = (TextView) findViewById(R.id.clarity);
        this.D = (TextView) findViewById(R.id.length);
        this.E = (LinearLayout) findViewById(R.id.loading);
        this.F = (TextView) findViewById(R.id.load_text);
        this.G = (LinearLayout) findViewById(R.id.change_position);
        this.H = (TextView) findViewById(R.id.change_position_current);
        this.I = (ProgressBar) findViewById(R.id.change_position_progress);
        this.J = (LinearLayout) findViewById(R.id.change_brightness);
        this.K = (ProgressBar) findViewById(R.id.change_brightness_progress);
        this.L = (LinearLayout) findViewById(R.id.change_volume);
        this.M = (ProgressBar) findViewById(R.id.change_volume_progress);
        this.N = (LinearLayout) findViewById(R.id.error);
        this.O = (TextView) findViewById(R.id.retry);
        this.P = (LinearLayout) findViewById(R.id.completed);
        this.Q = (TextView) findViewById(R.id.replay);
        this.R = (TextView) findViewById(R.id.share);
        this.p.setOnClickListener(this);
        this.r.setOnClickListener(this);
        this.x.setOnClickListener(this);
        this.C.setOnClickListener(this);
        this.B.setOnClickListener(this);
        this.O.setOnClickListener(this);
        this.Q.setOnClickListener(this);
        this.R.setOnClickListener(this);
        this.A.setOnSeekBarChangeListener(this);
        setOnClickListener(this);
    }

    public final void s() {
        q();
        if (this.T == null) {
            this.T = new b(8000L, 8000L);
        }
        this.T.start();
    }

    public void setClarity(List<f.w.c.b> list, int i) {
        if (list == null || list.size() <= 1) {
            return;
        }
        this.U = list;
        this.V = i;
        ArrayList arrayList = new ArrayList();
        for (f.w.c.b bVar : list) {
            arrayList.add(bVar.a + " " + bVar.b);
        }
        this.B.setText(list.get(i).a);
        f.w.c.a aVar = new f.w.c.a(this.n);
        this.W = aVar;
        aVar.f(arrayList, i);
        this.W.g(this);
        c cVar = this.b;
        if (cVar != null) {
            cVar.setUp(list.get(i).c, null);
        }
    }

    @Override // com.six.nicevideoplayer.NiceVideoPlayerController
    public void setImage(@DrawableRes int i) {
        this.o.setImageResource(i);
    }

    @Override // com.six.nicevideoplayer.NiceVideoPlayerController
    public void setLenght(long j) {
        this.D.setText(e.b(j));
    }

    @Override // com.six.nicevideoplayer.NiceVideoPlayerController
    public void setNiceVideoPlayer(c cVar) {
        super.setNiceVideoPlayer(cVar);
        List<f.w.c.b> list = this.U;
        if (list == null || list.size() <= 1) {
            return;
        }
        this.b.setUp(this.U.get(this.V).c, null);
    }

    @Override // com.six.nicevideoplayer.NiceVideoPlayerController
    public void setTitle(String str) {
        this.s.setText(str);
    }
}
