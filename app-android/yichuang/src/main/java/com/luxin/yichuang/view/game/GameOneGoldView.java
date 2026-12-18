package com.luxin.yichuang.view.game;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.GameGoldAdapter;
import com.luxin.yichuang.bean.GameInfoBean;
import glide.w_.a.m.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GameOneGoldView extends LinearLayout {
    public List<String> a;
    public GameGoldAdapter b;
    public float c;
    public float d;
    public float e;

    /* renamed from: f, reason: collision with root package name */
    public float f226f;

    @BindView(R.id.iv_gold_icon)
    public ImageView iv_gold_icon;

    @BindView(R.id.rv_old_data)
    public RecyclerView rv_old_data;

    @BindView(R.id.tv_bottom_tip)
    public TextView tv_bottom_tip;

    @BindView(R.id.tv_gold_end_num)
    public TextView tv_gold_end_num;

    @BindView(R.id.tv_gold_end_num2)
    public TextView tv_gold_end_num2;

    @BindView(R.id.tv_gold_num)
    public TextView tv_gold_num;

    @BindView(R.id.tv_gold_num2)
    public TextView tv_gold_num2;

    @BindView(R.id.tv_gold_state)
    public TextView tv_gold_state;

    @BindView(R.id.tv_gold_title)
    public TextView tv_gold_title;

    @BindView(R.id.tv_w)
    public TextView tv_w;

    @BindView(R.id.tv_w_num)
    public TextView tv_w_num;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends LinearLayoutManager {
        public a(GameOneGoldView gameOneGoldView, Context context) {
            super(context);
        }

        public boolean canScrollVertically() {
            return false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            GameOneGoldView.this.e = glide.r_.a.g.b.d;
            GameOneGoldView.this.f226f = glide.r_.a.g.b.e;
            GameOneGoldView gameOneGoldView = GameOneGoldView.this;
            gameOneGoldView.setTranslationX(gameOneGoldView.e);
            GameOneGoldView gameOneGoldView2 = GameOneGoldView.this;
            gameOneGoldView2.setTranslationY(gameOneGoldView2.f226f);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            GameOneGoldView.this.e = 0.0f;
            GameOneGoldView.this.f226f = 0.0f;
            GameOneGoldView gameOneGoldView = GameOneGoldView.this;
            gameOneGoldView.setTranslationX(gameOneGoldView.e);
            GameOneGoldView gameOneGoldView2 = GameOneGoldView.this;
            gameOneGoldView2.setTranslationY(gameOneGoldView2.f226f);
        }
    }

    public GameOneGoldView(@NonNull Context context) {
        this(context, null);
    }

    public GameOneGoldView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GameOneGoldView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new ArrayList();
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_game_one_gold, (ViewGroup) this, true));
        if (glide.r_.a.g.b.b.size() > 0) {
            Iterator<GameInfoBean> it = glide.r_.a.g.b.b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                GameInfoBean next = it.next();
                if (TextUtils.equals("diyitongjin", next.getName())) {
                    this.tv_gold_title.setText(next.getTitle());
                    this.tv_bottom_tip.setText(next.getDesction());
                    break;
                }
            }
        }
        this.rv_old_data.setLayoutManager(new a(this, getContext()));
        this.a.add(0, "尾号:8888_99,999,999(9999万)");
        GameGoldAdapter gameGoldAdapter = new GameGoldAdapter(this.a);
        this.b = gameGoldAdapter;
        this.rv_old_data.setAdapter(gameGoldAdapter);
    }

    public final void e() {
        this.b.setList(new ArrayList(this.a));
    }

    public final int f(int i, int i2) {
        int nextInt = new Random().nextInt((i - i2) + 1) + i2;
        glide.w_.a.m.a.b("aaat", "max:" + i);
        glide.w_.a.m.a.b("aaat", "min:" + i2);
        glide.w_.a.m.a.b("aaat", "randomNumber:" + nextInt);
        return nextInt;
    }

    public void g() {
        post(new c());
    }

    public String h(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                if (str.length() == 4) {
                    this.tv_gold_end_num.setText(str);
                    this.tv_gold_end_num2.setText("尾号：" + str);
                    glide.w_.a.m.a.b("aaat", "info:" + str);
                    switch (new Random().nextInt(10) + 1) {
                        case 1:
                            int f2 = f(20000000, 10000000);
                            String format = String.format("%,d", Integer.valueOf(f2));
                            int i = f2 / 10000;
                            this.tv_gold_num.setText(format);
                            this.tv_gold_num2.setText("金额\n" + format + "元");
                            this.tv_gold_state.setText(i + "万元\n唉！家财万贯");
                            this.tv_w_num.setText(String.valueOf(i));
                            this.tv_w.setText("万元");
                            this.iv_gold_icon.setImageResource(R.drawable.img_game_one_gold_1000w_more);
                            this.a.add(0, "尾号:" + str + "_" + format + "(" + i + "万)");
                            break;
                        case 2:
                            int f3 = f(10000000, 5000000);
                            String format2 = String.format("%,d", Integer.valueOf(f3));
                            int i2 = f3 / 10000;
                            this.tv_gold_num.setText(format2);
                            this.tv_gold_num2.setText("金额\n" + format2 + "元");
                            this.tv_gold_state.setText(i2 + "万元\n哇噢！");
                            this.tv_w_num.setText(String.valueOf(i2));
                            this.tv_w.setText("万元");
                            this.iv_gold_icon.setImageResource(R.drawable.img_game_one_gold_1000w);
                            this.a.add(0, "尾号:" + str + "_" + format2 + "(" + i2 + "万)");
                            break;
                        case 3:
                            int f4 = f(5000000, 1000000);
                            String format3 = String.format("%,d", Integer.valueOf(f4));
                            int i3 = f4 / 10000;
                            this.tv_gold_num.setText(format3);
                            this.tv_gold_num2.setText("金额\n" + format3 + "元");
                            this.tv_gold_state.setText(i3 + "万元\n低调！低调！");
                            this.tv_w_num.setText(String.valueOf(i3));
                            this.tv_w.setText("万元");
                            this.iv_gold_icon.setImageResource(R.drawable.img_game_one_gold_500w);
                            this.a.add(0, "尾号:" + str + "_" + format3 + "(" + i3 + "万)");
                            break;
                        case 4:
                            int f5 = f(1000000, 500000);
                            String format4 = String.format("%,d", Integer.valueOf(f5));
                            int i4 = f5 / 10000;
                            this.tv_gold_num.setText(format4);
                            this.tv_gold_num2.setText("金额\n" + format4 + "元");
                            this.tv_gold_state.setText(i4 + "万元\n不好意思！");
                            this.tv_w_num.setText(String.valueOf(i4));
                            this.tv_w.setText("万元");
                            this.iv_gold_icon.setImageResource(R.drawable.img_game_one_gold_100w);
                            this.a.add(0, "尾号:" + str + "_" + format4 + "(" + i4 + "万)");
                            break;
                        case 5:
                            int f6 = f(500000, 100000);
                            String format5 = String.format("%,d", Integer.valueOf(f6));
                            int i5 = f6 / 10000;
                            this.tv_gold_num.setText(format5);
                            this.tv_gold_num2.setText("金额\n" + format5 + "元");
                            this.tv_gold_state.setText(i5 + "万元\n就这实力？");
                            this.tv_w_num.setText(String.valueOf(i5));
                            this.tv_w.setText("万元");
                            this.iv_gold_icon.setImageResource(R.drawable.img_game_one_gold_50w);
                            this.a.add(0, "尾号:" + str + "_" + format5 + "(" + i5 + "万)");
                            break;
                        case 6:
                            int f7 = f(100000, 10000);
                            String format6 = String.format("%,d", Integer.valueOf(f7));
                            int i6 = f7 / 10000;
                            this.tv_gold_num.setText(format6);
                            this.tv_gold_num2.setText("金额\n" + format6 + "元");
                            this.tv_gold_state.setText(i6 + "万元\n也是醉了！");
                            this.tv_w_num.setText(String.valueOf(i6));
                            this.tv_w.setText("万元");
                            this.iv_gold_icon.setImageResource(R.drawable.img_game_one_gold_10w);
                            this.a.add(0, "尾号:" + str + "_" + format6 + "(" + i6 + "万)");
                            break;
                        case 7:
                            String format7 = String.format("%,d", Integer.valueOf(f(10000, 1000)));
                            this.tv_gold_num.setText(format7);
                            this.tv_gold_num2.setText("金额\n" + format7 + "元");
                            this.tv_gold_state.setText(format7 + "元\n就这！");
                            this.tv_w_num.setText(format7);
                            this.tv_w.setText("元");
                            this.iv_gold_icon.setImageResource(R.drawable.img_game_one_gold_1w);
                            this.a.add(0, "尾号:" + str + "_" + format7 + "元");
                            break;
                        case 8:
                            String format8 = String.format("%,d", Integer.valueOf(f(1000, 100)));
                            this.tv_gold_num.setText(format8);
                            this.tv_gold_num2.setText("金额\n" + format8 + "元");
                            this.tv_gold_state.setText(format8 + "元\n脑壳疼！");
                            this.tv_w_num.setText(format8);
                            this.tv_w.setText("元");
                            this.iv_gold_icon.setImageResource(R.drawable.img_game_one_gold_1k);
                            this.a.add(0, "尾号:" + str + "_" + format8 + "元");
                            break;
                        case 9:
                            String format9 = String.format("%,d", Integer.valueOf(f(100, 1)));
                            this.tv_gold_num.setText(format9);
                            this.tv_gold_num2.setText("金额\n" + format9 + "元");
                            this.tv_gold_state.setText(format9 + "元\n绷不住了！");
                            this.tv_w_num.setText(format9);
                            this.tv_w.setText("元");
                            this.iv_gold_icon.setImageResource(R.drawable.img_game_one_gold_100);
                            this.a.add(0, "尾号:" + str + "_" + format9 + "元");
                            break;
                        case 10:
                            String format10 = String.format("%.2f", Double.valueOf(new Random().nextDouble()));
                            this.tv_gold_num.setText(format10);
                            this.tv_gold_num2.setText("金额\n" + format10 + "元");
                            this.tv_gold_state.setText(format10 + "元\n呜呜呜！");
                            this.tv_w_num.setText(format10);
                            this.tv_w.setText("元");
                            this.iv_gold_icon.setImageResource(R.drawable.img_game_one_gold_1);
                            this.a.add(0, "尾号:" + str + "_" + format10 + "元");
                            break;
                    }
                } else {
                    return "输入有误，请输入四位尾数";
                }
            }
            e();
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
            float r2 = r4.c
            float r0 = r0 - r2
            float r2 = r4.e
            float r0 = r0 + r2
            float r2 = r4.d
            float r5 = r5 - r2
            float r2 = r4.f226f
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
            r4.e = r5
            float r5 = r4.getTranslationY()
            r4.f226f = r5
            float r0 = r4.e
            glide.r_.a.g.b.d = r0
            glide.r_.a.g.b.e = r5
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            float r0 = r4.e
            r5.append(r0)
            java.lang.String r0 = "_"
            r5.append(r0)
            float r0 = r4.f226f
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            java.lang.String r0 = "game_wz"
            glide.w_.a.m.i.m(r0, r5)
            goto L70
        L64:
            float r0 = r5.getRawX()
            r4.c = r0
            float r5 = r5.getRawY()
            r4.d = r5
        L70:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.view.game.GameOneGoldView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setInput(String str) {
        this.tv_gold_end_num.setText(str);
        this.tv_gold_end_num2.setText("尾号：" + str);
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
