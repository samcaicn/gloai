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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GameAncientWhView extends LinearLayout {
    public List<Integer> a;
    public List<Integer> b;
    public float c;
    public float d;
    public float e;

    /* renamed from: f, reason: collision with root package name */
    public float f225f;

    @BindView(R.id.iv_ancient_sex)
    public ImageView iv_ancient_sex;

    @BindView(R.id.tv_ancient_family_heirloom)
    public TextView tv_ancient_family_heirloom;

    @BindView(R.id.tv_ancient_id)
    public TextView tv_ancient_id;

    @BindView(R.id.tv_ancient_method)
    public TextView tv_ancient_method;

    @BindView(R.id.tv_ancient_name)
    public TextView tv_ancient_name;

    @BindView(R.id.tv_ancient_origin)
    public TextView tv_ancient_origin;

    @BindView(R.id.tv_ancient_property)
    public TextView tv_ancient_property;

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
            GameAncientWhView.this.e = 0.0f;
            GameAncientWhView.this.f225f = 0.0f;
            GameAncientWhView gameAncientWhView = GameAncientWhView.this;
            gameAncientWhView.setTranslationX(gameAncientWhView.e);
            GameAncientWhView gameAncientWhView2 = GameAncientWhView.this;
            gameAncientWhView2.setTranslationY(gameAncientWhView2.f225f);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            GameAncientWhView.this.e = glide.r_.a.g.b.d;
            GameAncientWhView.this.f225f = glide.r_.a.g.b.e;
            GameAncientWhView gameAncientWhView = GameAncientWhView.this;
            gameAncientWhView.setTranslationX(gameAncientWhView.e);
            GameAncientWhView gameAncientWhView2 = GameAncientWhView.this;
            gameAncientWhView2.setTranslationY(gameAncientWhView2.f225f);
        }
    }

    public GameAncientWhView(@NonNull Context context) {
        this(context, null);
    }

    public GameAncientWhView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GameAncientWhView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new ArrayList();
        this.b = new ArrayList();
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_game_ancient_wh, (ViewGroup) this, true));
        if (glide.r_.a.g.b.b.size() > 0) {
            Iterator<GameInfoBean> it = glide.r_.a.g.b.b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                GameInfoBean next = it.next();
                if (TextUtils.equals("chuanyue", next.getName())) {
                    this.tv_ancient_title.setText(next.getTitle());
                    this.tv_bottom_tip.setText(next.getDesction());
                    break;
                }
            }
        }
        this.a.add(Integer.valueOf(R.drawable.img_game_ancient_wh_tx_nan01));
        this.a.add(Integer.valueOf(R.drawable.img_game_ancient_wh_tx_nan02));
        this.a.add(Integer.valueOf(R.drawable.img_game_ancient_wh_tx_nan03));
        this.a.add(Integer.valueOf(R.drawable.img_game_ancient_wh_tx_nan04));
        this.a.add(Integer.valueOf(R.drawable.img_game_ancient_wh_tx_nan05));
        this.a.add(Integer.valueOf(R.drawable.img_game_ancient_wh_tx_nan06));
        this.a.add(Integer.valueOf(R.drawable.img_game_ancient_wh_tx_nan07));
        this.a.add(Integer.valueOf(R.drawable.img_game_ancient_wh_tx_nan08));
        this.a.add(Integer.valueOf(R.drawable.img_game_ancient_wh_tx_nan09));
        this.a.add(Integer.valueOf(R.drawable.img_game_ancient_wh_tx_nan10));
        this.a.add(Integer.valueOf(R.drawable.img_game_ancient_wh_tx_nan11));
        this.a.add(Integer.valueOf(R.drawable.img_game_ancient_wh_tx_nan12));
        this.b.add(Integer.valueOf(R.drawable.img_game_ancient_wh_tx_nv01));
        this.b.add(Integer.valueOf(R.drawable.img_game_ancient_wh_tx_nv02));
        this.b.add(Integer.valueOf(R.drawable.img_game_ancient_wh_tx_nv03));
        this.b.add(Integer.valueOf(R.drawable.img_game_ancient_wh_tx_nv04));
        this.b.add(Integer.valueOf(R.drawable.img_game_ancient_wh_tx_nv05));
        this.b.add(Integer.valueOf(R.drawable.img_game_ancient_wh_tx_nv06));
        this.b.add(Integer.valueOf(R.drawable.img_game_ancient_wh_tx_nv07));
        this.b.add(Integer.valueOf(R.drawable.img_game_ancient_wh_tx_nv08));
        this.b.add(Integer.valueOf(R.drawable.img_game_ancient_wh_tx_nv09));
        this.b.add(Integer.valueOf(R.drawable.img_game_ancient_wh_tx_nv10));
    }

    public void e() {
        post(new a());
    }

    public String getWhVideoPath() {
        GameFileBean gameFileBean = glide.r_.a.g.b.a;
        if (gameFileBean == null) {
            return "";
        }
        String chuangyueshipin_wanghou = gameFileBean.getChuangyueshipin_wanghou();
        if (TextUtils.isEmpty(chuangyueshipin_wanghou)) {
            return "";
        }
        String str = chuangyueshipin_wanghou.split("/")[r0.length - 1];
        glide.w_.a.m.a.b("aaat", "王侯穿越视频名称：" + str);
        String str2 = getContext().getExternalFilesDir("game").getAbsolutePath() + "/whcytag_" + str;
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
            float r2 = r4.c
            float r0 = r0 - r2
            float r2 = r4.e
            float r0 = r0 + r2
            float r2 = r4.d
            float r5 = r5 - r2
            float r2 = r4.f225f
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
            r4.f225f = r5
            float r0 = r4.e
            glide.r_.a.g.b.d = r0
            glide.r_.a.g.b.e = r5
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            float r0 = r4.e
            r5.append(r0)
            java.lang.String r0 = "_"
            r5.append(r0)
            float r0 = r4.f225f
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
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.view.game.GameAncientWhView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setData(String str, GameAncientEntity gameAncientEntity) {
        if (gameAncientEntity == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = "你";
        }
        this.tv_user_name2.setText(str);
        this.tv_ancient_method.setText(str + " " + gameAncientEntity.getAncientMethod() + " 穿越了");
        String ancientSex = gameAncientEntity.getAncientSex();
        this.tv_ancient_sex.setText(ancientSex);
        Random random = new Random();
        if (TextUtils.equals("男", ancientSex)) {
            ImageView imageView = this.iv_ancient_sex;
            List<Integer> list = this.a;
            imageView.setImageResource(list.get(random.nextInt(list.size())).intValue());
        } else {
            ImageView imageView2 = this.iv_ancient_sex;
            List<Integer> list2 = this.b;
            imageView2.setImageResource(list2.get(random.nextInt(list2.size())).intValue());
        }
        this.tv_ancient_name.setText(gameAncientEntity.getAncientName());
        this.tv_ancient_years.setText(gameAncientEntity.getAncientYears());
        this.tv_ancient_id.setText(gameAncientEntity.getAncientId());
        this.tv_ancient_origin.setText(gameAncientEntity.getAncientOrigin());
        this.tv_ancient_work_ing.setText(gameAncientEntity.getAncientWorkIng());
        this.tv_ancient_family_heirloom.setText(gameAncientEntity.getAncientFamilyHeirloom());
        this.tv_ancient_property.setText(gameAncientEntity.getAncientProperty());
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
