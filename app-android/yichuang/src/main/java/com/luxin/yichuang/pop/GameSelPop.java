package com.luxin.yichuang.pop;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.GameSelAdapter;
import com.luxin.yichuang.bean.PtVipBean;
import com.luxin.yichuang.template.db.entity.GameEntity;
import com.luxin.yichuang.ui.act.GameTipActivity;
import com.luxin.yichuang.ui.act.HelpPlayActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.i_.a.a.a.g.d;
import glide.r_.a.g.e;
import glide.w_.a.f.f_;
import glide.w_.a.m.i;
import java.util.ArrayList;
import java.util.List;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GameSelPop extends BasePopupWindow {
    public final GameSelAdapter k;
    public c l;
    public int m;
    public String n;
    public String o;
    public String p;
    public String q;
    public String r;

    @BindView(R.id.recyclerView)
    public RecyclerView recyclerView;

    @BindView(R.id.tv_game_sm)
    public TextView tv_game_sm;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements d {
        public a() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            GameEntity gameEntity = (GameEntity) GameSelPop.this.k.getItem(i);
            if (GameSelPop.this.k.b() == gameEntity.getGameType()) {
                GameSelPop.this.tv_game_sm.setVisibility(4);
                GameSelPop.this.k.c(0);
                if (GameSelPop.this.l != null) {
                    GameSelPop.this.l.b(0);
                    return;
                }
                return;
            }
            GameSelPop.this.k.c(gameEntity.getGameType());
            if (GameSelPop.this.l != null) {
                GameSelPop.this.l.b(gameEntity.getGameType());
            }
            int gameType = gameEntity.getGameType();
            if (gameType == 1 || gameType == 2) {
                if (!glide.w_.a.b.b.t() && i.d("game_ancient_cunt", 0) >= 3) {
                    e.f(e.E);
                }
                GameSelPop.this.tv_game_sm.setText("穿越到古代玩法说明");
            } else if (gameType == 3) {
                if (!glide.w_.a.b.b.s() && glide.r_.a.n.g.i.b().d(3).size() >= 3) {
                    e.f(e.G);
                }
                GameSelPop.this.tv_game_sm.setText("测长大身高玩法说明");
            } else if (gameType == 4) {
                if (!glide.w_.a.b.b.w() && glide.r_.a.n.g.i.b().d(4).size() >= 3) {
                    e.f(e.H);
                }
                GameSelPop.this.tv_game_sm.setText("手机号估价玩法说明");
            } else if (gameType == 5) {
                if (!glide.w_.a.b.b.t() && i.d("game_one_gold_cunt", 0) >= 3) {
                    e.f(e.F);
                }
                GameSelPop.this.tv_game_sm.setText("你的第一桶金玩法说明");
            } else if (gameType == 6) {
                if (!glide.w_.a.b.b.s() && i.d("game_retire_test_cunt", 0) >= 3) {
                    e.f(e.I);
                }
                GameSelPop.this.tv_game_sm.setText("退休年龄计算说明");
            }
            GameSelPop.this.tv_game_sm.setVisibility(0);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<List<PtVipBean>>> {
        public b() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<PtVipBean>> baseObjectResponse) {
            try {
                for (PtVipBean ptVipBean : baseObjectResponse.getData()) {
                    if (TextUtils.equals("game_chuanyue", ptVipBean.getKey123())) {
                        GameSelPop.this.n = ptVipBean.getValue123();
                    }
                    if (TextUtils.equals("game_shengao", ptVipBean.getKey123())) {
                        GameSelPop.this.o = ptVipBean.getValue123();
                    }
                    if (TextUtils.equals("game_phone_price", ptVipBean.getKey123())) {
                        GameSelPop.this.p = ptVipBean.getValue123();
                    }
                    if (TextUtils.equals("game_tuixiu", ptVipBean.getKey123())) {
                        GameSelPop.this.q = ptVipBean.getValue123();
                    }
                    if (TextUtils.equals("game_yitongjin", ptVipBean.getKey123())) {
                        GameSelPop.this.r = ptVipBean.getValue123();
                    }
                    if (TextUtils.equals("game_yitongjin", ptVipBean.getKey123())) {
                        GameSelPop.this.r = ptVipBean.getValue123();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface c {
        void a();

        void b(int i);
    }

    public GameSelPop(Context context) {
        super(context);
        W(80);
        P(false);
        T(false);
        Q(context.getResources().getColor(2131099961));
        N(false);
        l().setFocusable(false);
        U(true);
        this.tv_game_sm.setVisibility(4);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(i(), 0, false));
        ArrayList arrayList = new ArrayList();
        GameEntity gameEntity = new GameEntity();
        gameEntity.setGameType(2);
        GameEntity gameEntity2 = new GameEntity();
        gameEntity2.setGameType(5);
        GameEntity gameEntity3 = new GameEntity();
        gameEntity3.setGameType(6);
        GameEntity gameEntity4 = new GameEntity();
        gameEntity4.setGameType(4);
        GameEntity gameEntity5 = new GameEntity();
        gameEntity5.setGameType(3);
        arrayList.add(gameEntity);
        arrayList.add(gameEntity2);
        arrayList.add(gameEntity3);
        arrayList.add(gameEntity4);
        arrayList.add(gameEntity5);
        GameSelAdapter gameSelAdapter = new GameSelAdapter(R.layout.item_game_sel, arrayList);
        this.k = gameSelAdapter;
        gameSelAdapter.setOnItemClickListener(new a());
        this.recyclerView.setAdapter(gameSelAdapter);
        PtVipBean ptVipBean = new PtVipBean();
        ptVipBean.setKey123("game");
        glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).q(ptVipBean), new b());
    }

    public View b() {
        View e = e(R.layout.pop_game_sel);
        ButterKnife.bind(this, e);
        return e;
    }

    public int l0() {
        return this.m;
    }

    public void m0(int i) {
        this.m = i;
        if (this.k.b() != i) {
            this.k.c(i);
        }
    }

    public void n0(c cVar) {
        this.l = cVar;
    }

    @OnClick({R.id.tv_fold, R.id.tv_game_sm, R.id.tv_game_help, R.id.iv_help, R.id.tv_init_poi})
    public void onClick(View view) {
        String str;
        switch (view.getId()) {
            case R.id.iv_help /* 2131362526 */:
                glide.r_.a.h.c.a(glide.r_.a.h.c.a);
                return;
            case R.id.tv_fold /* 2131364787 */:
                f();
                return;
            case R.id.tv_game_help /* 2131364806 */:
                String str2 = "";
                switch (this.k.b()) {
                    case 0:
                    case 1:
                    case 2:
                        str2 = this.n;
                        str = "穿越到古代教程";
                        break;
                    case 3:
                        str2 = this.o;
                        str = "测长大身高教程";
                        break;
                    case 4:
                        str2 = this.p;
                        str = "手机号估价教程";
                        break;
                    case 5:
                        str2 = this.r;
                        str = "第一桶金教程";
                        break;
                    case 6:
                        str2 = this.q;
                        str = "退休年龄计算教程";
                        break;
                    default:
                        str = "";
                        break;
                }
                if (TextUtils.isEmpty(str2)) {
                    glide.w_.a.m.b.f("获取教程资源失败");
                    return;
                } else {
                    HelpPlayActivity.a0(i(), str2, str);
                    return;
                }
            case R.id.tv_game_sm /* 2131364823 */:
                GameTipActivity.F(i(), this.k.b());
                return;
            case R.id.tv_init_poi /* 2131364896 */:
                i.m("game_wz", "0_0");
                c cVar = this.l;
                if (cVar != null) {
                    cVar.a();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
