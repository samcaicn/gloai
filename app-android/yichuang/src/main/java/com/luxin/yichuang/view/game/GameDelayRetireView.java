package com.luxin.yichuang.view.game;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.GameInfoBean;
import glide.w_.a.m.i;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GameDelayRetireView extends LinearLayout {
    public float a;
    public float b;
    public float c;
    public float d;

    @BindView(R.id.ll_woman50)
    public LinearLayout ll_woman50;

    @BindView(R.id.tv_birth_date)
    public TextView tv_birth_date;

    @BindView(R.id.tv_bottom_tip)
    public TextView tv_bottom_tip;

    @BindView(R.id.tv_delay_date)
    public TextView tv_delay_date;

    @BindView(R.id.tv_delay_date2)
    public TextView tv_delay_date2;

    @BindView(R.id.tv_delay_retire_title)
    public TextView tv_delay_retire_title;

    @BindView(R.id.tv_retire_age)
    public TextView tv_retire_age;

    @BindView(R.id.tv_retire_age2)
    public TextView tv_retire_age2;

    @BindView(R.id.tv_retire_date)
    public TextView tv_retire_date;

    @BindView(R.id.tv_retire_date2)
    public TextView tv_retire_date2;

    @BindView(R.id.tv_sex)
    public TextView tv_sex;

    @BindView(R.id.tv_woman55)
    public TextView tv_woman55;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            GameDelayRetireView.this.c = 0.0f;
            GameDelayRetireView.this.d = 0.0f;
            GameDelayRetireView gameDelayRetireView = GameDelayRetireView.this;
            gameDelayRetireView.setTranslationX(gameDelayRetireView.c);
            GameDelayRetireView gameDelayRetireView2 = GameDelayRetireView.this;
            gameDelayRetireView2.setTranslationY(gameDelayRetireView2.d);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            GameDelayRetireView.this.c = glide.r_.a.g.b.d;
            GameDelayRetireView.this.d = glide.r_.a.g.b.e;
            GameDelayRetireView gameDelayRetireView = GameDelayRetireView.this;
            gameDelayRetireView.setTranslationX(gameDelayRetireView.c);
            GameDelayRetireView gameDelayRetireView2 = GameDelayRetireView.this;
            gameDelayRetireView2.setTranslationY(gameDelayRetireView2.d);
        }
    }

    public GameDelayRetireView(@NonNull Context context) {
        this(context, null);
    }

    public GameDelayRetireView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GameDelayRetireView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_game_delay_retire, (ViewGroup) this, true));
        if (glide.r_.a.g.b.b.size() > 0) {
            for (GameInfoBean gameInfoBean : glide.r_.a.g.b.b) {
                if (TextUtils.equals("yanchituixiu", gameInfoBean.getName())) {
                    this.tv_delay_retire_title.setText(gameInfoBean.getTitle());
                    this.tv_bottom_tip.setText(gameInfoBean.getDesction());
                    return;
                }
            }
        }
    }

    public final void a(int i, int i2, int i3) {
        String str;
        String str2;
        String str3 = i3 + "岁";
        StringBuilder sb = new StringBuilder();
        int i4 = i + i3;
        sb.append(i4);
        sb.append("年");
        sb.append(i2);
        sb.append("月");
        String sb2 = sb.toString();
        if (i4 < 2025) {
            str2 = "0个月";
        } else {
            int i5 = ((i4 - 2025) * 12) + i2;
            int i6 = i5 % 4 == 0 ? i5 / 4 : (i5 / 4) + 1;
            if (i6 >= 36) {
                i6 = 36;
            }
            int i7 = i6 % 12;
            int i8 = i3 + (i6 / 12);
            String str4 = i6 + "个月";
            if (i7 == 0) {
                str3 = i8 + "岁";
                str = (i + i8) + "年" + i2 + "月";
            } else {
                int i9 = i2 + i7;
                String str5 = i8 + "岁" + i7 + "个月";
                if (i9 <= 12) {
                    str = (i + i8) + "年" + i9 + "月";
                } else {
                    str = (i + i8 + 1) + "年" + (i9 - 12) + "月";
                }
                str3 = str5;
            }
            sb2 = str;
            str2 = str4;
        }
        this.tv_retire_age.setText(str3);
        this.tv_retire_date.setText(sb2);
        this.tv_delay_date.setText(str2);
        glide.w_.a.m.a.b("aaat", "法定退休年龄：" + str3);
        glide.w_.a.m.a.b("aaat", "你的退休时间为：" + sb2);
        glide.w_.a.m.a.b("aaat", "你将延迟退休：" + str2);
        glide.w_.a.m.a.b("aaat", "\n");
    }

    public final void f(int i, int i2, int i3) {
        String str;
        String str2;
        String str3 = i3 + "岁";
        StringBuilder sb = new StringBuilder();
        int i4 = i + i3;
        sb.append(i4);
        sb.append("年");
        sb.append(i2);
        sb.append("月");
        String sb2 = sb.toString();
        if (i4 < 2025) {
            str2 = "0个月";
        } else {
            int i5 = ((i4 - 2025) * 12) + i2;
            int i6 = i5 % 2 == 0 ? i5 / 2 : (i5 / 2) + 1;
            if (i6 >= 60) {
                i6 = 60;
            }
            int i7 = i6 % 12;
            int i8 = i3 + (i6 / 12);
            String str4 = i6 + "个月";
            if (i7 == 0) {
                str3 = i8 + "岁";
                str = (i + i8) + "年" + i2 + "月";
            } else {
                int i9 = i2 + i7;
                String str5 = i8 + "岁" + i7 + "个月";
                if (i9 <= 12) {
                    str = (i + i8) + "年" + i9 + "月";
                } else {
                    str = (i + i8 + 1) + "年" + (i9 - 12) + "月";
                }
                str3 = str5;
            }
            sb2 = str;
            str2 = str4;
        }
        this.tv_retire_age2.setText(str3);
        this.tv_retire_date2.setText(sb2);
        this.tv_delay_date2.setText(str2);
        glide.w_.a.m.a.b("aaat", "法定退休年龄：" + str3);
        glide.w_.a.m.a.b("aaat", "你的退休时间为：" + sb2);
        glide.w_.a.m.a.b("aaat", "你将延迟退休：" + str2);
        glide.w_.a.m.a.b("aaat", "\n");
    }

    public void g() {
        post(new a());
    }

    public String h(String str, String str2, String str3) {
        try {
            String str4 = Integer.parseInt(str) < 50 ? "20" : "19";
            int parseInt = Integer.parseInt(str4 + str);
            int parseInt2 = Integer.parseInt(str2);
            String str5 = "出生年月：" + str4 + str + "-" + str2;
            this.tv_birth_date.setText(str5);
            glide.w_.a.m.a.b("aaat", str5);
            if (TextUtils.equals("0", str3)) {
                this.tv_sex.setText("性别：男");
                this.tv_woman55.setVisibility(8);
                this.ll_woman50.setVisibility(8);
                a(parseInt, parseInt2, 60);
            } else if (TextUtils.equals("1", str3)) {
                this.tv_sex.setText("性别：女");
                this.tv_woman55.setVisibility(0);
                this.ll_woman50.setVisibility(0);
                a(parseInt, parseInt2, 55);
                f(parseInt, parseInt2, 50);
            }
            return "";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x000d, code lost:
    
        if (r0 != 3) goto L18;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            int r0 = r5.getAction()
            r1 = 1
            if (r0 == 0) goto L64
            if (r0 == r1) goto L34
            r2 = 2
            if (r0 == r2) goto L10
            r5 = 3
            if (r0 == r5) goto L34
            goto L70
        L10:
            float r0 = r5.getRawX()
            float r5 = r5.getRawY()
            float r2 = r4.a
            float r0 = r0 - r2
            float r2 = r4.c
            float r0 = r0 + r2
            float r2 = r4.b
            float r5 = r5 - r2
            float r2 = r4.d
            float r5 = r5 + r2
            r2 = 0
            int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r3 == 0) goto L2c
            r4.setTranslationX(r0)
        L2c:
            int r0 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r0 == 0) goto L70
            r4.setTranslationY(r5)
            goto L70
        L34:
            float r5 = r4.getTranslationX()
            r4.c = r5
            float r5 = r4.getTranslationY()
            r4.d = r5
            float r0 = r4.c
            glide.r_.a.g.b.d = r0
            glide.r_.a.g.b.e = r5
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            float r0 = r4.c
            r5.append(r0)
            java.lang.String r0 = "_"
            r5.append(r0)
            float r0 = r4.d
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            java.lang.String r0 = "game_wz"
            glide.w_.a.m.i.m(r0, r5)
            goto L70
        L64:
            float r0 = r5.getRawX()
            r4.a = r0
            float r5 = r5.getRawY()
            r4.b = r5
        L70:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.view.game.GameDelayRetireView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        try {
            String h = i.h("game_wz");
            if (!TextUtils.isEmpty(h)) {
                String[] split = h.split("_");
                if (split.length == 2) {
                    float parseFloat = Float.parseFloat(split[0]);
                    float parseFloat2 = Float.parseFloat(split[1]);
                    glide.r_.a.g.b.d = parseFloat;
                    glide.r_.a.g.b.e = parseFloat2;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (glide.r_.a.g.b.d != 0.0f || glide.r_.a.g.b.e != 0.0f) {
            post(new b());
        }
        super.setVisibility(i);
    }
}
