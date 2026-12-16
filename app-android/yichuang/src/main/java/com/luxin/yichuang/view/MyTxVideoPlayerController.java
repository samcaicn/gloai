package com.luxin.yichuang.view;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import com.six.nicevideoplayer.NiceVideoPlayerController;
import f.w.c.a;
import f.w.c.b;
import f.w.c.c;
import f.w.c.e;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MyTxVideoPlayerController extends NiceVideoPlayerController implements View.OnClickListener, SeekBar.OnSeekBarChangeListener, a.c {
    public TextView A;
    public ImageView B;
    public TextView C;
    public LinearLayout D;
    public TextView E;
    public LinearLayout F;
    public TextView G;
    public ProgressBar H;
    public LinearLayout I;
    public ProgressBar J;
    public LinearLayout K;
    public ProgressBar L;
    public LinearLayout M;
    public TextView N;
    public LinearLayout O;
    public TextView P;
    public TextView Q;
    public boolean R;
    public CountDownTimer S;
    public List<b> T;
    public int U;
    public f.w.c.a V;
    public boolean W;
    public int a0;
    public BroadcastReceiver b0;
    public Context n;
    public ImageView o;
    public ImageView p;
    public LinearLayout q;
    public ImageView r;
    public TextView s;
    public LinearLayout t;
    public TextView u;
    public LinearLayout v;
    public ImageView w;
    public TextView x;
    public TextView y;
    public SeekBar z;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends CountDownTimer {
        public a(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            MyTxVideoPlayerController.this.setTopBottomVisible(false);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
        }
    }

    @Override // f.w.c.a.c
    public void a() {
        setTopBottomVisible(true);
    }

    @Override // f.w.c.a.c
    public void b(int i) {
        b bVar = this.T.get(i);
        this.A.setText(bVar.a);
        long currentPosition = this.b.getCurrentPosition();
        this.b.a();
        this.b.setUp(bVar.c, null);
        this.b.c(currentPosition);
    }

    @Override // com.six.nicevideoplayer.NiceVideoPlayerController
    public void d() {
        this.I.setVisibility(8);
    }

    @Override // com.six.nicevideoplayer.NiceVideoPlayerController
    public void e() {
        this.F.setVisibility(8);
    }

    @Override // com.six.nicevideoplayer.NiceVideoPlayerController
    public void f() {
        this.K.setVisibility(8);
    }

    @Override // com.six.nicevideoplayer.NiceVideoPlayerController
    public void g(int i) {
        switch (i) {
            case 10:
                this.r.setVisibility(8);
                this.B.setImageResource(2131231167);
                this.B.setVisibility(0);
                this.A.setVisibility(8);
                this.t.setVisibility(8);
                if (this.W) {
                    this.n.unregisterReceiver(this.b0);
                    this.W = false;
                    return;
                }
                return;
            case 11:
            case 12:
                this.r.setVisibility(0);
                this.B.setVisibility(0);
                this.B.setImageResource(2131231170);
                List<b> list = this.T;
                if (list != null && list.size() > 1) {
                    this.A.setVisibility(0);
                }
                this.t.setVisibility(0);
                if (this.W) {
                    return;
                }
                this.n.registerReceiver(this.b0, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                this.W = true;
                return;
            case 13:
                this.r.setVisibility(0);
                this.A.setVisibility(8);
                return;
            default:
                return;
        }
    }

    @Override // com.six.nicevideoplayer.NiceVideoPlayerController
    public void h(int i) {
        switch (i) {
            case -1:
                c();
                setTopBottomVisible(false);
                this.M.setVisibility(0);
                return;
            case 0:
            default:
                return;
            case 1:
                this.o.setVisibility(8);
                this.D.setVisibility(0);
                this.E.setText("正在准备...");
                this.M.setVisibility(8);
                this.O.setVisibility(8);
                this.q.setVisibility(8);
                this.v.setVisibility(8);
                this.w.setVisibility(8);
                this.p.setVisibility(8);
                this.C.setVisibility(8);
                return;
            case 2:
                m();
                return;
            case 3:
                this.D.setVisibility(8);
                this.w.setImageResource(2131232040);
                p();
                return;
            case 4:
                this.D.setVisibility(8);
                this.w.setImageResource(2131232039);
                o();
                return;
            case 5:
                this.D.setVisibility(0);
                this.w.setImageResource(2131232040);
                this.E.setText("正在缓冲...");
                p();
                return;
            case 6:
                this.D.setVisibility(0);
                this.w.setImageResource(2131232039);
                this.E.setText("正在缓冲...");
                o();
                return;
            case 7:
                c();
                setTopBottomVisible(false);
                this.o.setVisibility(0);
                this.O.setVisibility(0);
                return;
        }
    }

    @Override // com.six.nicevideoplayer.NiceVideoPlayerController
    public void i() {
        this.R = false;
        c();
        o();
        this.z.setProgress(0);
        this.z.setSecondaryProgress(0);
        this.p.setVisibility(0);
        this.o.setVisibility(0);
        this.v.setVisibility(8);
        this.w.setVisibility(8);
        this.B.setImageResource(2131231167);
        this.r.setVisibility(8);
        this.D.setVisibility(8);
        this.M.setVisibility(8);
        this.O.setVisibility(8);
    }

    @Override // com.six.nicevideoplayer.NiceVideoPlayerController
    public void j(int i) {
        this.I.setVisibility(0);
        this.J.setProgress(i);
    }

    @Override // com.six.nicevideoplayer.NiceVideoPlayerController
    public void k(long j, int i) {
        this.F.setVisibility(0);
        long j2 = ((float) (j * i)) / 100.0f;
        this.G.setText(e.b(j2));
        this.H.setProgress(i);
        this.z.setProgress(i);
        this.x.setText(e.b(j2));
    }

    @Override // com.six.nicevideoplayer.NiceVideoPlayerController
    public void l(int i) {
        this.K.setVisibility(0);
        this.L.setProgress(i);
    }

    @Override // com.six.nicevideoplayer.NiceVideoPlayerController
    public void n() {
        long currentPosition = this.b.getCurrentPosition();
        long duration = this.b.getDuration();
        this.z.setSecondaryProgress(this.b.getBufferPercentage());
        this.z.setProgress((int) ((((float) currentPosition) * 100.0f) / ((float) duration)));
        this.x.setText(e.b(currentPosition));
        this.y.setText(e.b(duration));
        this.u.setText(new SimpleDateFormat("HH:mm", Locale.CHINA).format(new Date()));
    }

    public final void o() {
        CountDownTimer countDownTimer = this.S;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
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
        if (view == this.w) {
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
        if (view == this.B) {
            if (!this.b.q() && !this.b.i()) {
                if (this.b.h()) {
                    this.b.b();
                    return;
                }
                return;
            } else if (this.a0 == 11) {
                this.b.o();
                return;
            } else {
                this.b.f();
                return;
            }
        }
        if (view == this.A) {
            setTopBottomVisible(false);
            this.V.show();
            return;
        }
        TextView textView = this.N;
        if (view == textView) {
            this.b.e();
            return;
        }
        if (view == this.P) {
            textView.performClick();
            return;
        }
        if (view != this.Q && view == this) {
            if (this.b.isPlaying() || this.b.k() || this.b.p() || this.b.g()) {
                setTopBottomVisible(!this.R);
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
        p();
    }

    public final void p() {
        o();
        if (this.S == null) {
            this.S = new a(8000L, 8000L);
        }
        this.S.start();
    }

    public void setClarity(List<b> list, int i) {
        if (list == null || list.size() <= 1) {
            return;
        }
        this.T = list;
        this.U = i;
        ArrayList arrayList = new ArrayList();
        for (b bVar : list) {
            arrayList.add(bVar.a + " " + bVar.b);
        }
        this.A.setText(list.get(i).a);
        f.w.c.a aVar = new f.w.c.a(this.n);
        this.V = aVar;
        aVar.f(arrayList, i);
        this.V.g(this);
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
        this.C.setText(e.b(j));
    }

    @Override // com.six.nicevideoplayer.NiceVideoPlayerController
    public void setNiceVideoPlayer(c cVar) {
        super.setNiceVideoPlayer(cVar);
        List<b> list = this.T;
        if (list == null || list.size() <= 1) {
            return;
        }
        this.b.setUp(this.T.get(this.U).c, null);
    }

    @Override // com.six.nicevideoplayer.NiceVideoPlayerController
    public void setTitle(String str) {
        this.s.setText(str);
    }

    public void setTopBottomVisible(boolean z) {
        this.v.setVisibility(z ? 0 : 8);
        this.w.setVisibility(z ? 0 : 8);
        this.R = z;
        if (z) {
            if (this.b.k() || this.b.g()) {
                return;
            }
            p();
            return;
        }
        o();
    }
}
