package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.media.MediaPlayer;
import android.provider.MediaStore;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.google.gson.Gson;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.LocationSoundEffectAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.SoundEffectBean;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.SoundEffectEntity;
import com.luxin.yichuang.ui.act.LocationSoundEffectActivity;
import com.meicam.sdk.NvsARFaceContext;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import com.six.common.view.NoDataView;
import com.six.common.view.TitleBar;
import glide.r_.a.d.e0;
import glide.r_.a.d.m0;
import glide.r_.a.d.p;
import glide.r_.a.d.x0;
import glide.r_.a.n.g.q;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import q.a.a.l;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LocationSoundEffectActivity extends BaseActivity {
    public LocationSoundEffectAdapter g;
    public int k;

    @BindView(R.id.ll_search)
    public LinearLayout llSearch;

    @BindView(R.id.mEt_search)
    public EditText mEt_search;

    @BindView(R.id.mRecycler_location_sound_effect)
    public RecyclerView mRecycler_location_sound_effect;

    @BindView(R.id.mTv_finsh)
    public TextView mTvFinsh;

    @BindView(2131364269)
    public TitleBar titleBar;
    public List<SoundEffectBean> h = new ArrayList();
    public List<SoundEffectBean> i = new ArrayList();
    public List<SoundEffectEntity> j = new ArrayList();
    public int l = 1;
    public String m = "";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.length() == 0) {
                LocationSoundEffectActivity.this.g.setList(LocationSoundEffectActivity.this.h);
            } else {
                LocationSoundEffectActivity.this.O(editable.toString());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements LocationSoundEffectAdapter.d {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public final /* synthetic */ boolean a;
            public final /* synthetic */ SoundEffectBean b;

            public a(boolean z, SoundEffectBean soundEffectBean) {
                this.a = z;
                this.b = soundEffectBean;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (LocationSoundEffectActivity.this.g == null || this.a) {
                    return;
                }
                q.a.a.c.c().l(new e0(this.b.getUrl()));
                this.b.setPlay(true);
                LocationSoundEffectActivity.this.g.notifyDataSetChanged();
            }
        }

        public b() {
        }

        @Override // com.luxin.yichuang.adapter.LocationSoundEffectAdapter.d
        public void a(int i) {
            SoundEffectBean soundEffectBean = (SoundEffectBean) LocationSoundEffectActivity.this.h.get(i);
            boolean isPlay = soundEffectBean.isPlay();
            q.a.a.c.c().l(new m0());
            LocationSoundEffectActivity.this.m().postDelayed(new a(isPlay, soundEffectBean), 100L);
        }

        @Override // com.luxin.yichuang.adapter.LocationSoundEffectAdapter.d
        public void b(int i) {
            ((SoundEffectBean) LocationSoundEffectActivity.this.h.get(i)).setSelect(false);
            LocationSoundEffectActivity.this.g.notifyDataSetChanged();
            if (LocationSoundEffectActivity.this.K()) {
                LocationSoundEffectActivity.this.mTvFinsh.setEnabled(true);
            } else {
                LocationSoundEffectActivity.this.mTvFinsh.setEnabled(false);
            }
        }

        @Override // com.luxin.yichuang.adapter.LocationSoundEffectAdapter.d
        public void c(int i) {
            ((SoundEffectBean) LocationSoundEffectActivity.this.h.get(i)).setSelect(true);
            LocationSoundEffectActivity.this.g.notifyDataSetChanged();
            LocationSoundEffectActivity.this.mTvFinsh.setEnabled(true);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements Runnable {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Comparator<SoundEffectBean> {
            public a(c cVar) {
            }

            @Override // java.util.Comparator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(SoundEffectBean soundEffectBean, SoundEffectBean soundEffectBean2) {
                long modifyTime = soundEffectBean.getModifyTime();
                long modifyTime2 = soundEffectBean2.getModifyTime();
                if (modifyTime2 > modifyTime) {
                    return 1;
                }
                return modifyTime == modifyTime2 ? 0 : -1;
            }
        }

        public c() {
        }

        /* JADX WARN: Type inference failed for: r1v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.LocationSoundEffectActivity] */
        @Override // java.lang.Runnable
        public void run() {
            if (LocationSoundEffectActivity.this.g == null) {
                return;
            }
            LocationSoundEffectActivity.this.o();
            Collections.sort(LocationSoundEffectActivity.this.h, new a(this));
            if (LocationSoundEffectActivity.this.g.getEmptyLayout() == null) {
                var r1 = LocationSoundEffectActivity.this;
                r1.l();
                LocationSoundEffectActivity.this.g.setEmptyView(new NoDataView(r1));
            }
            LocationSoundEffectActivity.this.g.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: L, reason: merged with bridge method [inline-methods] */
    public /* synthetic */ void M() {
        Cursor query = getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, null, null, null, null);
        if (query != null) {
            while (query.moveToNext()) {
                query.getInt(query.getColumnIndex("_id"));
                String string = query.getString(query.getColumnIndex("_data"));
                query.getInt(query.getColumnIndex("duration"));
                query.getLong(query.getColumnIndex("_size"));
                String string2 = query.getString(query.getColumnIndex("_display_name"));
                long j = query.getLong(query.getColumnIndex("date_modified"));
                if (string.toLowerCase().endsWith(".mp3")) {
                    File file = new File(string);
                    long j2 = this.k == 0 ? NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_FINGER_INDEX : 0L;
                    if (file.exists() && file.length() > j2) {
                        SoundEffectBean soundEffectBean = new SoundEffectBean();
                        soundEffectBean.setUrl(string);
                        soundEffectBean.setName(string2);
                        soundEffectBean.setModifyTime(j);
                        soundEffectBean.setDownLoad(true);
                        soundEffectBean.setPlay(false);
                        soundEffectBean.setSelect(false);
                        this.h.add(soundEffectBean);
                    }
                }
            }
            query.close();
            N();
        }
    }

    public static void Q(Context context, int i) {
        Intent intent = new Intent(context, (Class<?>) LocationSoundEffectActivity.class);
        intent.putExtra("yyType", i);
        context.startActivity(intent);
    }

    public final void I(String str) {
        String str2 = str + "(" + this.l + ")";
        this.m = str2;
        if (J(str2)) {
            this.l++;
            I(str);
        }
    }

    public final boolean J(String str) {
        Iterator<SoundEffectEntity> it = this.j.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().getSoundEffectName())) {
                return true;
            }
        }
        return false;
    }

    public boolean K() {
        boolean z = false;
        for (int i = 0; i < this.h.size(); i++) {
            if (this.h.get(i).isSelect()) {
                z = true;
            }
        }
        return z;
    }

    public final void N() {
        m().post(new c());
    }

    public final void O(String str) {
        this.i.clear();
        for (SoundEffectBean soundEffectBean : this.h) {
            if (soundEffectBean.getName().contains(str)) {
                this.i.add(soundEffectBean);
            }
        }
        this.g.setList(this.i);
        this.g.notifyDataSetChanged();
    }

    public synchronized void P(String str) {
        ControllerService s = ((MyApp) CommonApp.e()).s();
        if (s != null && s.v() == 1 && s.x() == 3) {
            s.D(str);
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void VoicePlayFinsh(x0 x0Var) {
        Iterator<SoundEffectBean> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().setPlay(false);
        }
        this.g.notifyDataSetChanged();
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_location_sound_effect;
    }

    @OnClick({R.id.mTv_finsh})
    public void onClick(View view) {
        if (view.getId() != 2131363588) {
            return;
        }
        q.a.a.c.c().l(new m0());
        for (SoundEffectBean soundEffectBean : this.h) {
            if (soundEffectBean.isSelect()) {
                SoundEffectEntity soundEffectEntity = new SoundEffectEntity();
                soundEffectEntity.setSoundEffectPath(soundEffectBean.getUrl());
                if (J(soundEffectBean.getName())) {
                    I(soundEffectBean.getName());
                    soundEffectEntity.setSoundEffectName(this.m);
                } else {
                    soundEffectEntity.setSoundEffectName(soundEffectBean.getName());
                }
                soundEffectEntity.setCreateTime(System.currentTimeMillis());
                soundEffectEntity.setOrderTime(System.currentTimeMillis());
                MediaPlayer mediaPlayer = new MediaPlayer();
                try {
                    mediaPlayer.setDataSource(soundEffectBean.getUrl());
                    mediaPlayer.prepare();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                long duration = mediaPlayer.getDuration();
                mediaPlayer.release();
                soundEffectEntity.setSoundEffectDuration(duration);
                if (this.k == 0) {
                    soundEffectEntity.setSoundEffectType(1);
                }
                q.b().c(soundEffectEntity);
            }
        }
        q.a.a.c.c().l(new p("sound_effect_refresh"));
        P('s' + new Gson().toJson(q.b().e()));
        finish();
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        super.onDestroy();
        q.a.a.c.c().l(new m0());
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
        B();
        new Thread(new Runnable() { // from class: glide.r_.a.o.a.a
            @Override // java.lang.Runnable
            public final void run() {
                LocationSoundEffectActivity.this.M();
            }
        }).start();
        this.j.addAll(q.b().e());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        int i = this.k;
        if (i == 0) {
            this.mEt_search.setHint("请输入音乐名或歌手进行搜索");
            this.titleBar.setTitle("选择音乐");
        } else if (i == 1) {
            this.mEt_search.setHint("请输入音效名称进行搜索");
            this.titleBar.setTitle("选择音效");
        }
        this.titleBar.setIvBg(2131099961);
        this.titleBar.f(0);
        this.mEt_search.addTextChangedListener(new a());
        this.mRecycler_location_sound_effect.setLayoutManager(new LinearLayoutManager(this));
        LocationSoundEffectAdapter locationSoundEffectAdapter = new LocationSoundEffectAdapter(this.h);
        this.g = locationSoundEffectAdapter;
        locationSoundEffectAdapter.c(new b());
        this.mRecycler_location_sound_effect.setAdapter(this.g);
    }

    @Override // com.six.common.base.BaseActivity
    public boolean r() {
        return true;
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.k = intent.getIntExtra("yyType", 0);
    }
}
