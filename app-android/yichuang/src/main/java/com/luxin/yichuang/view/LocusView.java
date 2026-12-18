package com.luxin.yichuang.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import glide.r_.a.d.y;
import java.util.List;
import q.a.a.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LocusView extends RelativeLayout {
    public int a;
    public int b;
    public boolean c;

    @BindView(R.id.fl_locus_cir)
    public FrameLayout flLocusCir;

    @BindView(R.id.ll_wh)
    public LinearLayout llWh;

    @BindView(R.id.tv_locus_height)
    public TextView tvLocusHeight;

    @BindView(R.id.tv_locus_index)
    public TextView tvLocusIndex;

    @BindView(R.id.tv_locus_rotate)
    public TextView tvLocusRotate;

    @BindView(R.id.tv_locus_time)
    public TextView tvLocusTime;

    @BindView(R.id.tv_locus_time2)
    public TextView tvLocusTime2;

    @BindView(R.id.tv_locus_width)
    public TextView tvLocusWidth;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0) {
                return false;
            }
            y yVar = new y(1);
            yVar.l(LocusView.this.a);
            c.c().l(yVar);
            return false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public final /* synthetic */ BgBean.locusAnimBean a;

        public b(BgBean.locusAnimBean locusanimbean) {
            this.a = locusanimbean;
        }

        @Override // java.lang.Runnable
        public void run() {
            LocusView.this.setX(this.a.getCenterX() - (LocusView.this.llWh.getWidth() / 2.0f));
            LocusView.this.setY(this.a.getCenterY() - glide.w_.a.m.c.i(10.0f));
        }
    }

    public LocusView(Context context) {
        this(context, null);
    }

    public LocusView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public LocusView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_locus, (ViewGroup) this, true));
        this.flLocusCir.setOnTouchListener(new a());
    }

    public void setIndex(int i) {
        this.a = i;
        this.tvLocusIndex.setText(String.valueOf(i + 1));
    }

    public void setIsSel(boolean z) {
        if (!z) {
            this.flLocusCir.setBackgroundResource(R.drawable.icon_locus_cir);
            this.tvLocusIndex.setTextColor(getResources().getColor(2131099838));
            this.llWh.setVisibility(4);
        } else {
            this.flLocusCir.setBackgroundResource(R.drawable.icon_locus_cir_sel);
            this.tvLocusIndex.setTextColor(getResources().getColor(2131099969));
            if (this.b > 1) {
                this.llWh.setVisibility(0);
            }
        }
    }

    public void setLoop(boolean z) {
        this.c = z;
    }

    public void setTime(List<BgBean.locusAnimBean> list, BgBean.locusAnimBean locusanimbean, int i) {
        this.b = list.size();
        if (list.size() > 1) {
            this.llWh.setVisibility(0);
            if (i == 0) {
                this.tvLocusTime.setVisibility(8);
                this.tvLocusTime2.setText("1→2：" + list.get(i + 1).getAnimTime() + "秒");
                this.tvLocusTime2.setVisibility(0);
            } else if (i == list.size() - 1) {
                StringBuilder sb = new StringBuilder();
                sb.append(i);
                sb.append("→");
                int i2 = i + 1;
                sb.append(i2);
                sb.append("：");
                sb.append(locusanimbean.getAnimTime());
                sb.append("秒");
                this.tvLocusTime.setText(sb.toString());
                this.tvLocusTime.setVisibility(0);
                if (!this.c || list.size() <= 1) {
                    this.tvLocusTime2.setVisibility(8);
                } else {
                    float animTime = list.get(0).getAnimTime();
                    if (animTime == 0.0f) {
                        animTime = 1.0f;
                    }
                    this.tvLocusTime2.setText(i2 + "→1：" + animTime + "秒");
                    this.tvLocusTime2.setVisibility(0);
                }
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i);
                sb2.append("→");
                int i3 = i + 1;
                sb2.append(i3);
                sb2.append("：");
                sb2.append(locusanimbean.getAnimTime());
                sb2.append("秒");
                this.tvLocusTime.setText(sb2.toString());
                this.tvLocusTime.setVisibility(0);
                this.tvLocusTime2.setText(i3 + "→" + (i + 2) + "：" + list.get(i3).getAnimTime() + "秒");
                this.tvLocusTime2.setVisibility(0);
            }
        } else {
            this.llWh.setVisibility(4);
            this.tvLocusTime.setVisibility(8);
            this.tvLocusTime2.setVisibility(8);
        }
        this.tvLocusRotate.setVisibility(8);
        float layerRotation = locusanimbean.getLayerRotation();
        if (layerRotation != 0.0f) {
            float round = Math.round((Math.abs(layerRotation) / 360.0f) * 10.0f) / 10.0f;
            if (round < 0.1d) {
                round = 0.1f;
            }
            String str = "逆时针：" + round + "圈";
            if (layerRotation > 0.0f) {
                str = "顺时针：" + round + "圈";
            }
            this.tvLocusRotate.setVisibility(0);
            this.tvLocusRotate.setText(str);
        }
        this.llWh.post(new b(locusanimbean));
    }

    public void setWH(float f2, float f3) {
        this.tvLocusWidth.setText("宽：" + ((int) f2));
        this.tvLocusHeight.setText("高：" + ((int) f3));
        this.tvLocusWidth.setVisibility(8);
        this.tvLocusHeight.setVisibility(8);
    }

    public void setxy(BgBean.locusAnimBean locusanimbean) {
        setX(locusanimbean.getCenterX() - (this.llWh.getWidth() / 2.0f));
        setY(locusanimbean.getCenterY() - glide.w_.a.m.c.i(10.0f));
    }
}
