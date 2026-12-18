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
import androidx.recyclerview.widget.LinearLayoutManager;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.GameInfoBean;
import com.luxin.yichuang.template.db.entity.GameEntity;
import glide.r_.a.n.g.i;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GameChildHeightView extends LinearLayout {
    public float a;
    public float b;
    public float c;
    public float d;

    @BindView(R.id.tv_bb_height)
    public TextView tv_bb_height;

    @BindView(R.id.tv_bottom_tip)
    public TextView tv_bottom_tip;

    @BindView(R.id.tv_game_child_height_info)
    public TextView tv_game_child_height_info;

    @BindView(R.id.tv_game_child_height_title)
    public TextView tv_game_child_height_title;

    @BindView(R.id.tv_mm_height)
    public TextView tv_mm_height;

    @BindView(R.id.tv_test_height_nan)
    public TextView tv_test_height_nan;

    @BindView(R.id.tv_test_height_nv)
    public TextView tv_test_height_nv;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends LinearLayoutManager {
        public a(GameChildHeightView gameChildHeightView, Context context) {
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
            GameChildHeightView.this.c = 0.0f;
            GameChildHeightView.this.d = 0.0f;
            GameChildHeightView gameChildHeightView = GameChildHeightView.this;
            gameChildHeightView.setTranslationX(gameChildHeightView.c);
            GameChildHeightView gameChildHeightView2 = GameChildHeightView.this;
            gameChildHeightView2.setTranslationY(gameChildHeightView2.d);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            GameChildHeightView.this.c = glide.r_.a.g.b.d;
            GameChildHeightView.this.d = glide.r_.a.g.b.e;
            GameChildHeightView gameChildHeightView = GameChildHeightView.this;
            gameChildHeightView.setTranslationX(gameChildHeightView.c);
            GameChildHeightView gameChildHeightView2 = GameChildHeightView.this;
            gameChildHeightView2.setTranslationY(gameChildHeightView2.d);
        }
    }

    public GameChildHeightView(@NonNull Context context) {
        this(context, null);
    }

    public GameChildHeightView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GameChildHeightView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_game_child_height, (ViewGroup) this, true));
        new a(this, getContext());
        if (glide.r_.a.g.b.b.size() > 0) {
            for (GameInfoBean gameInfoBean : glide.r_.a.g.b.b) {
                if (TextUtils.equals("ceshihaizishengao", gameInfoBean.getName())) {
                    this.tv_game_child_height_title.setText(gameInfoBean.getTitle());
                    this.tv_bottom_tip.setText(gameInfoBean.getDesction());
                    return;
                }
            }
        }
    }

    public void e() {
        post(new b());
    }

    public String f(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            if (str.length() < 6) {
                return "输入格式有误";
            }
            int parseInt = Integer.parseInt(str.substring(0, 3));
            int parseInt2 = Integer.parseInt(str.substring(3));
            this.tv_game_child_height_info.setText(parseInt + " " + parseInt2);
            StringBuilder sb = new StringBuilder();
            sb.append("name:");
            sb.append("张三");
            glide.w_.a.m.a.b("aaat", sb.toString());
            glide.w_.a.m.a.b("aaat", "sex:男");
            glide.w_.a.m.a.b("aaat", "bbHeight:" + parseInt);
            glide.w_.a.m.a.b("aaat", "mmHeight:" + parseInt2);
            if (!TextUtils.equals("男", "男") && !TextUtils.equals("女", "男")) {
                return "格式输入有误";
            }
            float f2 = ((parseInt + parseInt2) * 1.05f) / 2.0f;
            int round = Math.round(f2);
            int round2 = Math.round(f2);
            int round3 = Math.round(((parseInt * 0.96f) + (parseInt2 * 1.05f)) / 2.0f);
            int i = parseInt - parseInt2;
            if (i < 5) {
                round2++;
            }
            if (i >= 5 && i < 10) {
                round2++;
            }
            if (i >= 10 && i < 20) {
                round2 += 3;
            }
            if (i >= 20 && i < 30) {
                round2 += 5;
            }
            if (i >= 30) {
                round2 += 7;
                round3 -= 4;
            }
            int i2 = parseInt2 - i;
            if (i2 < 5) {
                round3 += 2;
            }
            if (i2 >= 5 && i2 < 10) {
                round3 += 2;
            }
            if (i2 >= 10 && i2 < 20) {
                round3 += 2;
            }
            if (i2 >= 20 && i2 < 30) {
                round3++;
            }
            this.tv_bb_height.setText(parseInt + "cm");
            this.tv_mm_height.setText(parseInt2 + "cm");
            this.tv_test_height_nan.setText(round2 + "cm");
            this.tv_test_height_nv.setText(round3 + "cm");
            GameEntity gameEntity = new GameEntity();
            gameEntity.setName("张三");
            gameEntity.setSex("男");
            gameEntity.setBbHeight(parseInt + "cm");
            gameEntity.setMmHeight(parseInt2 + "cm");
            gameEntity.setTestHeight(round + "cm");
            gameEntity.setGameType(3);
            gameEntity.setCreateTime(System.currentTimeMillis());
            i.b().c(gameEntity);
            new ArrayList().add(gameEntity);
            List<GameEntity> d = i.b().d(3);
            if (d.size() > 5) {
                GameEntity gameEntity2 = d.get(d.size() - 1);
                i.b().a(gameEntity2);
                d.remove(gameEntity2);
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(d);
            if (d.size() >= 5) {
                return "";
            }
            for (int i3 = 0; i3 < 5 - d.size(); i3++) {
                arrayList.add(new GameEntity());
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
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.view.game.GameChildHeightView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setInput(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.length() < 4) {
            this.tv_game_child_height_info.setText(str);
            return;
        }
        int parseInt = Integer.parseInt(str.substring(0, 3));
        int parseInt2 = Integer.parseInt(str.substring(3));
        this.tv_game_child_height_info.setText(parseInt + " " + parseInt2);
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
            post(new c());
        }
        super.setVisibility(i);
    }
}
