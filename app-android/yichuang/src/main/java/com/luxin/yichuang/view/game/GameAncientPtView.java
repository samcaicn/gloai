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
import butterknife.BindView;
import butterknife.ButterKnife;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.GameFileBean;
import com.luxin.yichuang.bean.GameInfoBean;
import com.luxin.yichuang.template.db.entity.GameAncientEntity;
import glide.w_.a.m.e;
import glide.w_.a.m.i;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GameAncientPtView extends LinearLayout {
    public float a;
    public float b;
    public float c;
    public float d;

    @BindView(R.id.iv_ancient_sex)
    public ImageView iv_ancient_sex;

    @BindView(R.id.tv_ancient_family_heirloom)
    public TextView tv_ancient_family_heirloom;

    @BindView(R.id.tv_ancient_id)
    public TextView tv_ancient_id;

    @BindView(R.id.tv_ancient_method)
    public TextView tv_ancient_method;

    @BindView(R.id.tv_ancient_origin)
    public TextView tv_ancient_origin;

    @BindView(R.id.tv_ancient_sex)
    public TextView tv_ancient_sex;

    @BindView(R.id.tv_ancient_title)
    public TextView tv_ancient_title;

    @BindView(R.id.tv_ancient_work_ing)
    public TextView tv_ancient_work_ing;

    @BindView(R.id.tv_ancient_years)
    public TextView tv_ancient_years;

    @BindView(R.id.tv_bottom_tip)
    public TextView tv_bottom_tip;

    @BindView(R.id.tv_user_name2)
    public TextView tv_user_name2;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            GameAncientPtView.this.c = glide.r_.a.g.b.d;
            GameAncientPtView.this.d = glide.r_.a.g.b.e;
            GameAncientPtView gameAncientPtView = GameAncientPtView.this;
            gameAncientPtView.setTranslationX(gameAncientPtView.c);
            GameAncientPtView gameAncientPtView2 = GameAncientPtView.this;
            gameAncientPtView2.setTranslationY(gameAncientPtView2.d);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            GameAncientPtView.this.c = 0.0f;
            GameAncientPtView.this.d = 0.0f;
            GameAncientPtView gameAncientPtView = GameAncientPtView.this;
            gameAncientPtView.setTranslationX(gameAncientPtView.c);
            GameAncientPtView gameAncientPtView2 = GameAncientPtView.this;
            gameAncientPtView2.setTranslationY(gameAncientPtView2.d);
        }
    }

    public GameAncientPtView(@NonNull Context context) {
        this(context, null);
    }

    public GameAncientPtView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GameAncientPtView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_game_ancient_pt, (ViewGroup) this, true));
        if (glide.r_.a.g.b.b.size() > 0) {
            for (GameInfoBean gameInfoBean : glide.r_.a.g.b.b) {
                if (TextUtils.equals("chuanyue", gameInfoBean.getName())) {
                    this.tv_ancient_title.setText(gameInfoBean.getTitle());
                    this.tv_bottom_tip.setText(gameInfoBean.getDesction());
                    return;
                }
            }
        }
    }

    public void e() {
        post(new b());
    }

    public String getPtVideoPath() {
        GameFileBean gameFileBean = glide.r_.a.g.b.a;
        if (gameFileBean == null) {
            return "";
        }
        String chuangyueshipin_putong = gameFileBean.getChuangyueshipin_putong();
        if (TextUtils.isEmpty(chuangyueshipin_putong)) {
            return "";
        }
        String str = chuangyueshipin_putong.split("/")[r0.length - 1];
        glide.w_.a.m.a.b("aaat", "普通穿越视频名称：" + str);
        String str2 = getContext().getExternalFilesDir("game").getAbsolutePath() + "/ptcytag_" + str;
        return !e.r(str2) ? "" : str2;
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
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.view.game.GameAncientPtView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setData(String str, GameAncientEntity gameAncientEntity) {
        if (gameAncientEntity == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = "你";
        }
        this.tv_ancient_method.setText(str + " " + gameAncientEntity.getAncientMethod() + " 穿越了");
        String ancientSex = gameAncientEntity.getAncientSex();
        this.tv_ancient_sex.setText(ancientSex);
        if (TextUtils.equals("男", ancientSex)) {
            this.iv_ancient_sex.setImageResource(R.drawable.img_game_ancient_pt_tx_nan);
        } else {
            this.iv_ancient_sex.setImageResource(R.drawable.img_game_ancient_pt_tx_nv);
        }
        this.tv_user_name2.setText(str);
        this.tv_ancient_years.setText(gameAncientEntity.getAncientYears());
        this.tv_ancient_id.setText(gameAncientEntity.getAncientId());
        this.tv_ancient_origin.setText(gameAncientEntity.getAncientOrigin());
        this.tv_ancient_work_ing.setText(gameAncientEntity.getAncientWorkIng());
        this.tv_ancient_family_heirloom.setText(gameAncientEntity.getAncientFamilyHeirloom());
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
            post(new a());
        }
        super.setVisibility(i);
    }
}
