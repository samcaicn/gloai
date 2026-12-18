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
import com.luxin.yichuang.template.db.entity.GameEntity;
import com.luxin.yichuang.template.db.entity.GamePhoneEntity;
import glide.r_.a.n.g.i;
import glide.r_.a.n.g.j;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GamePhoneView extends LinearLayout {
    public float a;
    public float b;
    public float c;
    public float d;

    @BindView(R.id.tv_bottom_tip)
    public TextView tv_bottom_tip;

    @BindView(R.id.tv_game_phone_title)
    public TextView tv_game_phone_title;

    @BindView(R.id.tv_level)
    public TextView tv_level;

    @BindView(R.id.tv_phone)
    public TextView tv_phone;

    @BindView(R.id.tv_phone_end)
    public TextView tv_phone_end;

    @BindView(R.id.tv_price)
    public TextView tv_price;

    @BindView(R.id.tv_proposal)
    public TextView tv_proposal;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            GamePhoneView.this.c = 0.0f;
            GamePhoneView.this.d = 0.0f;
            GamePhoneView gamePhoneView = GamePhoneView.this;
            gamePhoneView.setTranslationX(gamePhoneView.c);
            GamePhoneView gamePhoneView2 = GamePhoneView.this;
            gamePhoneView2.setTranslationY(gamePhoneView2.d);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            GamePhoneView.this.c = glide.r_.a.g.b.d;
            GamePhoneView.this.d = glide.r_.a.g.b.e;
            GamePhoneView gamePhoneView = GamePhoneView.this;
            gamePhoneView.setTranslationX(gamePhoneView.c);
            GamePhoneView gamePhoneView2 = GamePhoneView.this;
            gamePhoneView2.setTranslationY(gamePhoneView2.d);
        }
    }

    public GamePhoneView(@NonNull Context context) {
        this(context, null);
    }

    public GamePhoneView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GamePhoneView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_game_phone, (ViewGroup) this, true));
        if (glide.r_.a.g.b.b.size() > 0) {
            for (GameInfoBean gameInfoBean : glide.r_.a.g.b.b) {
                if (TextUtils.equals("shoujihaogujia", gameInfoBean.getName())) {
                    this.tv_game_phone_title.setText(gameInfoBean.getTitle());
                    this.tv_bottom_tip.setText(gameInfoBean.getDesction());
                    return;
                }
            }
        }
    }

    public void e() {
        post(new a());
    }

    public String f(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            this.tv_phone.setText(str);
            if (str.length() != 4) {
                return "输入有误，请输入四位尾数";
            }
            glide.w_.a.m.a.b("aaat", "info:" + str);
            GamePhoneEntity d = j.b().d(str);
            if (d == null) {
                return "预测失败";
            }
            GameEntity gameEntity = new GameEntity();
            gameEntity.setPhoneNum(str);
            gameEntity.setPhonePrice(d.getPhonePrice());
            gameEntity.setPhoneLevel(d.getPhoneLevel());
            gameEntity.setPhoneProposal(d.getPhoneProposal());
            gameEntity.setGameType(4);
            this.tv_phone_end.setText(str);
            this.tv_price.setText(d.getPhonePrice() + "元");
            this.tv_level.setText(d.getPhoneLevel());
            this.tv_proposal.setText(d.getPhoneProposal());
            gameEntity.setCreateTime(System.currentTimeMillis());
            i.b().c(gameEntity);
            List<GameEntity> d2 = i.b().d(4);
            if (d2.size() <= 5) {
                return "";
            }
            GameEntity gameEntity2 = d2.get(d2.size() - 1);
            i.b().a(gameEntity2);
            d2.remove(gameEntity2);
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
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.view.game.GamePhoneView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setInput(String str) {
        this.tv_phone.setText(str);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        try {
            String h = glide.w_.a.m.i.h("game_wz");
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
