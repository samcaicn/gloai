package com.luxin.yichuang.view;

import android.content.Context;
import android.os.Build;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.WeekAdapter;
import com.luxin.yichuang.template.db.entity.ClockEntity;
import glide.w_.a.m.c;
import glide.w_.a.m.j;
import java.text.SimpleDateFormat;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ClockView extends FrameLayout {
    public final WeekAdapter a;
    public CountDownTimer b;
    public long c;

    @BindView(R.id.ll_clock)
    public LinearLayout llClock;

    @BindView(R.id.ll_time)
    public LinearLayout llTime;

    @BindView(R.id.rv_week)
    public RecyclerView rvWeek;

    @BindView(R.id.tv_clock_date)
    public TextView tvClockDate;

    @BindView(R.id.tv_clock_time)
    public TextView tvClockTime;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends CountDownTimer {
        public a(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            ClockView.this.e();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            ClockView.this.c += 1000;
            ClockView.this.tvClockTime.setText(j.o(ClockView.this.c));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[DayOfWeek.values().length];
            a = iArr;
            try {
                iArr[DayOfWeek.MONDAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[DayOfWeek.TUESDAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[DayOfWeek.WEDNESDAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[DayOfWeek.THURSDAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[DayOfWeek.FRIDAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[DayOfWeek.SATURDAY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[DayOfWeek.SUNDAY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public ClockView(@NonNull Context context) {
        this(context, null);
    }

    public ClockView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ClockView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_clock, this));
        this.rvWeek.setLayoutManager(new GridLayoutManager(context, 7));
        ArrayList arrayList = new ArrayList();
        arrayList.add("一");
        arrayList.add("二");
        arrayList.add("三");
        arrayList.add("四");
        arrayList.add("五");
        arrayList.add("六");
        arrayList.add("日");
        WeekAdapter weekAdapter = new WeekAdapter(arrayList);
        this.a = weekAdapter;
        this.rvWeek.setAdapter(weekAdapter);
    }

    public final void d() {
        CountDownTimer countDownTimer = this.b;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.b = null;
        }
    }

    public final void e() {
        String str;
        if (Build.VERSION.SDK_INT >= 26) {
            switch (b.a[LocalDate.now(ZoneId.systemDefault()).getDayOfWeek().ordinal()]) {
                case 1:
                    this.a.b("一");
                    str = "星期一";
                    break;
                case 2:
                    this.a.b("二");
                    str = "星期二";
                    break;
                case 3:
                    this.a.b("三");
                    str = "星期三";
                    break;
                case 4:
                    this.a.b("四");
                    str = "星期四";
                    break;
                case 5:
                    this.a.b("五");
                    str = "星期五";
                    break;
                case 6:
                    this.a.b("六");
                    str = "星期六";
                    break;
                case 7:
                    this.a.b("日");
                    str = "星期日";
                    break;
                default:
                    str = "";
                    break;
            }
            try {
                long currentTimeMillis = System.currentTimeMillis();
                this.tvClockDate.setText(j.e(currentTimeMillis) + "  " + str);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
                long time = currentTimeMillis - simpleDateFormat.parse(simpleDateFormat.format(Long.valueOf(currentTimeMillis))).getTime();
                this.c = time;
                d();
                a aVar = new a(86400000 - time, 1000L);
                this.b = aVar;
                aVar.start();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        glide.w_.a.m.a.b("aaaer", "onDetachedFromWindow");
    }

    public void setClockBean(ClockEntity clockEntity) {
        glide.r_.a.n.g.b d = glide.r_.a.n.g.b.d();
        int a2 = d.a(clockEntity.getClockName());
        if (a2 == 0) {
            this.llClock.setBackgroundResource(0);
        } else {
            this.llClock.setBackgroundResource(a2);
        }
        int c = d.c(clockEntity.getClockName());
        this.tvClockTime.setTextColor(c.p(c));
        this.tvClockDate.setTextColor(c.p(c));
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.llTime.getLayoutParams();
        layoutParams.topMargin = c.i(clockEntity.getProtoTextMarginTop());
        layoutParams.leftMargin = c.i(clockEntity.getProtoTextMarginLeft());
        this.tvClockTime.requestLayout();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        glide.w_.a.m.a.b("aaaer", "setVisibility");
        if (i == 8) {
            d();
        } else if (i == 0) {
            e();
        }
    }
}
