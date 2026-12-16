package com.luxin.yichuang.view.game;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.GameBankCardAdapter;
import com.luxin.yichuang.template.db.entity.GameEntity;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GameBankCardView extends LinearLayout {
    public float a;
    public float b;
    public float c;
    public float d;

    @BindView(R.id.rv_cur)
    public RecyclerView rv_cur;

    @BindView(R.id.rv_old)
    public RecyclerView rv_old;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends LinearLayoutManager {
        public a(GameBankCardView gameBankCardView, Context context) {
            super(context);
        }

        public boolean canScrollVertically() {
            return false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends LinearLayoutManager {
        public b(GameBankCardView gameBankCardView, Context context) {
            super(context);
        }

        public boolean canScrollVertically() {
            return false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            GameBankCardView.this.c = f.r.a.g.b.d;
            GameBankCardView.this.d = f.r.a.g.b.e;
            GameBankCardView gameBankCardView = GameBankCardView.this;
            gameBankCardView.setTranslationX(gameBankCardView.c);
            GameBankCardView gameBankCardView2 = GameBankCardView.this;
            gameBankCardView2.setTranslationY(gameBankCardView2.d);
        }
    }

    public GameBankCardView(@NonNull Context context) {
        this(context, null);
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
            if (r0 == 0) goto L47
            if (r0 == r1) goto L34
            r2 = 2
            if (r0 == r2) goto L10
            r5 = 3
            if (r0 == r5) goto L34
            goto L53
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
            if (r0 == 0) goto L53
            r4.setTranslationY(r5)
            goto L53
        L34:
            float r5 = r4.getTranslationX()
            r4.c = r5
            float r5 = r4.getTranslationY()
            r4.d = r5
            float r0 = r4.c
            f.r.a.g.b.d = r0
            f.r.a.g.b.e = r5
            goto L53
        L47:
            float r0 = r5.getRawX()
            r4.a = r0
            float r5 = r5.getRawY()
            r4.b = r5
        L53:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.view.game.GameBankCardView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (f.r.a.g.b.d != 0.0f || f.r.a.g.b.e != 0.0f) {
            post(new c());
        }
        super.setVisibility(i);
    }

    public GameBankCardView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GameBankCardView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_game_bank_card, (ViewGroup) this, true));
        this.rv_cur.setLayoutManager(new a(this, getContext()));
        ArrayList arrayList = new ArrayList();
        GameEntity gameEntity = new GameEntity();
        gameEntity.setIdCard("4587");
        gameEntity.setBankCardBalance("100,000 (10万)");
        arrayList.add(gameEntity);
        GameBankCardAdapter gameBankCardAdapter = new GameBankCardAdapter(arrayList);
        gameBankCardAdapter.b(true);
        this.rv_cur.setAdapter(gameBankCardAdapter);
        this.rv_old.setLayoutManager(new b(this, getContext()));
        ArrayList arrayList2 = new ArrayList();
        GameEntity gameEntity2 = new GameEntity();
        gameEntity2.setIdCard("7789");
        gameEntity2.setBankCardBalance("500,400(50万)");
        arrayList2.add(gameEntity2);
        arrayList2.add(new GameEntity());
        arrayList2.add(new GameEntity());
        arrayList2.add(new GameEntity());
        arrayList2.add(new GameEntity());
        this.rv_old.setAdapter(new GameBankCardAdapter(arrayList2));
    }
}
