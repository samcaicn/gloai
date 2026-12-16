package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import butterknife.BindView;
import butterknife.OnClick;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.kwai.auth.ILoginListener;
import com.kwai.auth.KwaiAuthAPI;
import com.kwai.auth.common.InternalResponse;
import com.kwai.auth.login.kwailogin.KwaiAuthRequest;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.KsUserInfoBean;
import com.luxin.yichuang.bean.PushConfigBean;
import com.luxin.yichuang.net.requestBean.CommonRequest;
import com.luxin.yichuang.net.requestBean.KsGetTokenByCodeRequest;
import com.luxin.yichuang.net.requestBean.KsPushResultBean;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.view.TitleBar;
import com.six.nicevideoplayer.NiceTextureView;
import f.r.a.d.l0;
import f.r.a.d.v;
import f.r.a.p.a0;
import java.io.File;
import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;
import o.c0;
import o.d0;
import o.e0;
import o.g0;
import o.h0;
import o.i0;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.AndroidMediaPlayer;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PushStreamSettingsActivity extends BaseActivity {

    @BindView(2131361984)
    public TextView clarity;

    @BindView(R.id.et_ks_live_title)
    public EditText etKsLiveTitle;

    @BindView(R.id.et_url_host)
    public EditText etUrlHost;

    @BindView(R.id.et_url_key)
    public EditText etUrlKey;

    @BindView(2131362315)
    public ImageView fullScreen;
    public int g;
    public PushConfigBean i;

    @BindView(R.id.iv_add)
    public ImageView ivAdd;

    @BindView(R.id.iv_btn_take_goods_model)
    public ImageView ivBtnTakeGoodsModel;

    @BindView(R.id.iv_live_img)
    public ImageView ivLiveImg;

    @BindView(R.id.iv_play_or_stop)
    public ImageView ivPlayOrStop;
    public IMediaPlayer l;

    @BindView(R.id.ll_btn)
    public LinearLayout llBtn;

    @BindView(R.id.ll_fps_container)
    public LinearLayout llFpsContainer;

    @BindView(R.id.ll_fps_view_container)
    public LinearLayout llFpsViewContainer;

    @BindView(R.id.ll_ks_container)
    public LinearLayout llKsContainer;

    @BindView(R.id.ll_ks_root_view)
    public LinearLayout llKsRootView;

    @BindView(R.id.ll_ks_tl_container)
    public LinearLayout llKsTlContainer;

    @BindView(R.id.ll_manager_url_container)
    public LinearLayout llManagerUrlContainer;

    @BindView(R.id.ll_mic_view_container)
    public LinearLayout llMicViewContainer;

    @BindView(R.id.ll_push_edit_container)
    public LinearLayout llPushEditContainer;

    @BindView(R.id.ll_resolution_container)
    public LinearLayout llResolutionContainer;

    @BindView(R.id.ll_resolution_view_container)
    public LinearLayout llResolutionViewContainer;
    public boolean m;
    public long n;
    public Timer o;
    public boolean p;
    public boolean q;
    public String r;

    @BindView(R.id.rl_resolution_container_pdd)
    public RelativeLayout rlResolutionContainerPdd;

    @BindView(R.id.rl_surface)
    public RelativeLayout rlSurface;

    @BindView(2131363896)
    public RelativeLayout rlTitle;

    @BindView(R.id.rl_video)
    public RelativeLayout rlVideoContainer;
    public Runnable s;

    @BindView(R.id.sb_volume)
    public SeekBar sbVolume;

    @BindView(R.id.scrollView_container)
    public ScrollView scrollViewContainer;

    @BindView(R.id.seek_bar)
    public SeekBar seekBarTime;
    public NiceTextureView t;

    @BindView(2131364269)
    public TitleBar titleBar;

    @BindView(R.id.tv_btn_1080p)
    public TextView tvBtn1080p;

    @BindView(R.id.tv_btn_540p)
    public TextView tvBtn540p;

    @BindView(R.id.tv_btn_540p_pdd)
    public TextView tvBtn540pPdd;

    @BindView(R.id.tv_btn_720p)
    public TextView tvBtn720p;

    @BindView(R.id.tv_btn_720p_pdd)
    public TextView tvBtn720pPdd;

    @BindView(R.id.tv_btn_copy_url)
    public TextView tvBtnCopyUrl;

    @BindView(R.id.tv_btn_fps15)
    public TextView tvBtnFps15;

    @BindView(R.id.tv_btn_fps15_pdd)
    public TextView tvBtnFps15Pdd;

    @BindView(R.id.tv_btn_fps25)
    public TextView tvBtnFps25;

    @BindView(R.id.tv_btn_fps30)
    public TextView tvBtnFps30;

    @BindView(R.id.tv_btn_ks_bind)
    public TextView tvBtnKsBind;

    @BindView(R.id.tv_btn_ks_lpzb)
    public TextView tvBtnKsLpzb;

    @BindView(R.id.tv_btn_ks_tlzb)
    public TextView tvBtnKsTlzb;

    @BindView(R.id.tv_btn_start)
    public TextView tvBtnStart;

    @BindView(R.id.tv_end_time)
    public TextView tvEndTime;

    @BindView(R.id.tv_help_desc)
    public TextView tvHelpDesc;

    @BindView(R.id.tv_init_time)
    public TextView tvInitTime;

    @BindView(R.id.tv_ks_id)
    public EditText tvKsId;

    @BindView(R.id.tv_paste)
    public TextView tvPaste;

    @BindView(R.id.tv_paste2)
    public TextView tvPaste2;

    @BindView(R.id.tv_resolution_desc)
    public TextView tvResolutionDesc;

    @BindView(R.id.tv_url_desc)
    public TextView tvUrlDesc;

    @BindView(R.id.tv_volume_num)
    public TextView tvVolumeNum;
    public SurfaceTexture u;
    public Surface v;

    @BindView(2131365822)
    public WebView webView;
    public String h = "https://live.pinduoduo.com/login";
    public boolean j = false;
    public boolean k = false;
    public int w = 1;
    public final ILoginListener x = new o();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements IMediaPlayer.OnPreparedListener {
        public a() {
        }

        public void onPrepared(IMediaPlayer iMediaPlayer) {
            PushStreamSettingsActivity pushStreamSettingsActivity = PushStreamSettingsActivity.this;
            pushStreamSettingsActivity.n = pushStreamSettingsActivity.l.getDuration();
            PushStreamSettingsActivity pushStreamSettingsActivity2 = PushStreamSettingsActivity.this;
            pushStreamSettingsActivity2.tvEndTime.setText(f.w.a.m.j.j(pushStreamSettingsActivity2.n));
            PushStreamSettingsActivity pushStreamSettingsActivity3 = PushStreamSettingsActivity.this;
            pushStreamSettingsActivity3.seekBarTime.setMax((int) pushStreamSettingsActivity3.n);
            PushStreamSettingsActivity.this.m = true;
            PushStreamSettingsActivity.this.k0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements IMediaPlayer.OnCompletionListener {
        public b() {
        }

        public void onCompletion(IMediaPlayer iMediaPlayer) {
            f.w.a.m.a.c("onCompletion");
            if (PushStreamSettingsActivity.this.o != null) {
                PushStreamSettingsActivity.this.o.cancel();
                PushStreamSettingsActivity.this.o = null;
            }
            PushStreamSettingsActivity.this.q = true;
            PushStreamSettingsActivity.this.ivPlayOrStop.setImageResource(R.drawable.icon_record_stop);
            PushStreamSettingsActivity.this.n0();
            PushStreamSettingsActivity.this.seekBarTime.setProgress(0);
            PushStreamSettingsActivity.this.l.seekTo(0L);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements IMediaPlayer.OnErrorListener {
        public c(PushStreamSettingsActivity pushStreamSettingsActivity) {
        }

        public boolean onError(IMediaPlayer iMediaPlayer, int i, int i2) {
            f.w.a.m.a.c("onError");
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements IMediaPlayer.OnSeekCompleteListener {
        public d() {
        }

        public void onSeekComplete(IMediaPlayer iMediaPlayer) {
            PushStreamSettingsActivity.this.p = false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements IMediaPlayer.OnVideoSizeChangedListener {
        public e() {
        }

        public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i, int i2, int i3, int i4) {
            PushStreamSettingsActivity.this.t.a(i, i2);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements SeekBar.OnSeekBarChangeListener {
        public f() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (i == 0) {
                PushStreamSettingsActivity.this.tvInitTime.setText("00:00");
            } else {
                PushStreamSettingsActivity.this.tvInitTime.setText(f.w.a.m.j.j((int) PushStreamSettingsActivity.this.l.getCurrentPosition()));
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            PushStreamSettingsActivity.this.p = true;
            f.w.a.m.a.c("onStartTrackingTouch");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            f.w.a.m.a.c("onStopTrackingTouch");
            PushStreamSettingsActivity.this.p = false;
            PushStreamSettingsActivity.this.l.seekTo(seekBar.getProgress());
            PushStreamSettingsActivity pushStreamSettingsActivity = PushStreamSettingsActivity.this;
            pushStreamSettingsActivity.tvInitTime.setText(f.w.a.m.j.j(pushStreamSettingsActivity.l.getCurrentPosition()));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends TimerTask {
        public g() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (PushStreamSettingsActivity.this.p) {
                return;
            }
            if (PushStreamSettingsActivity.this.q) {
                PushStreamSettingsActivity.this.seekBarTime.setProgress(0);
                PushStreamSettingsActivity.this.q = false;
            } else {
                PushStreamSettingsActivity pushStreamSettingsActivity = PushStreamSettingsActivity.this;
                pushStreamSettingsActivity.seekBarTime.setProgress((int) pushStreamSettingsActivity.l.getCurrentPosition());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (PushStreamSettingsActivity.this.l != null && PushStreamSettingsActivity.this.l.isPlaying()) {
                PushStreamSettingsActivity.this.llBtn.setVisibility(8);
                PushStreamSettingsActivity.this.ivPlayOrStop.setVisibility(8);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements SeekBar.OnSeekBarChangeListener {
        public i() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            PushStreamSettingsActivity.this.tvVolumeNum.setText(i + "");
            PushStreamSettingsActivity.this.i.micVolume = i;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j implements TitleBar.a {
        public j() {
        }

        @Override // com.six.common.view.TitleBar.a
        public void a() {
            PushStreamSettingsActivity.this.finish();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k extends BaseObserver<BaseObjectResponse<JsonObject>> {
        public k() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<JsonObject> baseObjectResponse) {
            try {
                String optString = new JSONObject(baseObjectResponse.getData().toString()).optString("url");
                if (PushStreamSettingsActivity.this.tvBtnKsTlzb == null) {
                    return;
                }
                if (optString.equals("0")) {
                    PushStreamSettingsActivity.this.tvBtnKsTlzb.setVisibility(8);
                } else {
                    PushStreamSettingsActivity.this.tvBtnKsTlzb.setVisibility(0);
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l extends BaseObserver<BaseObjectResponse<JsonObject>> {
        public final /* synthetic */ String d;

        public l(String str) {
            this.d = str;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<JsonObject> baseObjectResponse) {
            try {
                String optString = new JSONObject(baseObjectResponse.getData().toString()).optString("url");
                if (!TextUtils.isEmpty(optString)) {
                    if (PushStreamSettingsActivity.this.g != 0 && PushStreamSettingsActivity.this.g != 2) {
                        HelpPlayActivity.a0(PushStreamSettingsActivity.this, optString, this.d);
                    }
                    PushStreamSettingsActivity.this.r = optString;
                    PushStreamSettingsActivity.this.b0();
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m extends BaseObserver<BaseObjectResponse<KsUserInfoBean>> {
        public m() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            PushStreamSettingsActivity.this.D(str + ":" + i);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<KsUserInfoBean> baseObjectResponse) {
            KsUserInfoBean data = baseObjectResponse.getData();
            if (!TextUtils.isEmpty(data.accessToken)) {
                PushStreamSettingsActivity.this.j = true;
                PushStreamSettingsActivity.this.i.ksToken = data.accessToken;
            } else {
                PushStreamSettingsActivity.this.j = false;
            }
            PushStreamSettingsActivity.this.m0(data.getName());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            PushStreamSettingsActivity.this.j = false;
            PushStreamSettingsActivity.this.m0("");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n implements o.k {
        public final /* synthetic */ String a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Intent intent = new Intent();
                intent.putExtra("pushConfigBean", PushStreamSettingsActivity.this.i);
                PushStreamSettingsActivity.this.setResult(101, intent);
                PushStreamSettingsActivity.this.finish();
            }
        }

        public n(String str) {
            this.a = str;
        }

        public void a(o.j jVar, i0 i0Var) {
            String R = i0Var.a().R();
            if (TextUtils.isEmpty(R)) {
                return;
            }
            KsPushResultBean ksPushResultBean = (KsPushResultBean) new Gson().fromJson(R, KsPushResultBean.class);
            if (ksPushResultBean.getResult() == 0) {
                PushStreamSettingsActivity.this.i.pushUrl = ksPushResultBean.getContent().getPushUrl();
                PushStreamSettingsActivity.this.i.ksLiveStreamName = ksPushResultBean.getContent().getLiveStreamName();
                PushStreamSettingsActivity.this.i.ksToken = this.a;
                PushStreamSettingsActivity.this.runOnUiThread(new a());
                return;
            }
            if (ksPushResultBean.getResult() == 400006) {
                PushStreamSettingsActivity.this.D("请先去快手app开通直播权限");
                return;
            }
            if (ksPushResultBean.getResult() == 400020) {
                if (ksPushResultBean.getContent() != null) {
                    if (!TextUtils.isEmpty(ksPushResultBean.getContent().getEnvokeKwaiFaceVerifyUrl())) {
                        PushStreamSettingsActivity.this.D("请先进行人脸识别");
                        PushStreamSettingsActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(ksPushResultBean.getContent().getEnvokeKwaiFaceVerifyUrl())));
                        return;
                    } else {
                        if (TextUtils.isEmpty(ksPushResultBean.getContent().getEnvokeKsnebulaFaceVerifyUrl())) {
                            return;
                        }
                        PushStreamSettingsActivity.this.D("请先进行人脸识别");
                        PushStreamSettingsActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(ksPushResultBean.getContent().getEnvokeKsnebulaFaceVerifyUrl())));
                        return;
                    }
                }
                return;
            }
            if (ksPushResultBean.getResult() == 400008) {
                PushStreamSettingsActivity.this.D("该账号无电商直播权限");
                return;
            }
            PushStreamSettingsActivity.this.D("推流失败:" + ksPushResultBean.getResult());
        }

        public void b(o.j jVar, IOException iOException) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o implements ILoginListener {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends BaseObserver<BaseObjectResponse<KsUserInfoBean>> {
            public a() {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void a(int i, String str) {
                PushStreamSettingsActivity.this.D("绑定失败:" + str);
            }

            @Override // com.six.common.net.base.BaseObserver
            public void d(String str, BaseObjectResponse<KsUserInfoBean> baseObjectResponse) {
                KsUserInfoBean data = baseObjectResponse.getData();
                if (!TextUtils.isEmpty(data.getAccessToken())) {
                    PushStreamSettingsActivity.this.i.ksToken = data.getAccessToken();
                    PushStreamSettingsActivity.this.j = true;
                    PushStreamSettingsActivity.this.m0(data.getName());
                    PushStreamSettingsActivity.this.D("绑定成功");
                    return;
                }
                PushStreamSettingsActivity.this.D("绑定失败");
            }

            @Override // com.six.common.net.base.BaseObserver
            public void e(String str) {
                PushStreamSettingsActivity.this.D("绑定失败:" + str);
            }
        }

        public o() {
        }

        public void onCancel() {
            PushStreamSettingsActivity.this.D("取消绑定");
        }

        public void onFailed(String str, int i, String str2) {
            if (i == -1005) {
                PushStreamSettingsActivity.this.D("绑定失败:请先安装快手app");
                return;
            }
            PushStreamSettingsActivity.this.D("绑定失败:" + str2);
        }

        public void onSuccess(@NonNull InternalResponse internalResponse) {
            if (internalResponse.getCode() == null) {
                PushStreamSettingsActivity.this.D("绑定失败");
                return;
            }
            KsGetTokenByCodeRequest ksGetTokenByCodeRequest = new KsGetTokenByCodeRequest();
            ksGetTokenByCodeRequest.setCode(internalResponse.getCode());
            f.w.a.f.f.a(((f.r.a.h.d.a) f.r.a.h.a.a().b(f.r.a.h.d.a.class)).N1(ksGetTokenByCodeRequest).f(PushStreamSettingsActivity.this.k()), new a());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p extends BaseObserver<BaseObjectResponse<String>> {
        public p() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            PushStreamSettingsActivity.this.D(str + ":" + i);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            PushStreamSettingsActivity.this.j = false;
            PushStreamSettingsActivity.this.m0("");
            PushStreamSettingsActivity.this.D("解绑成功");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class q implements TextureView.SurfaceTextureListener {
        public q() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(@NonNull SurfaceTexture surfaceTexture, int i, int i2) {
            if (PushStreamSettingsActivity.this.u == null) {
                PushStreamSettingsActivity.this.u = surfaceTexture;
                if (PushStreamSettingsActivity.this.v == null) {
                    PushStreamSettingsActivity.this.v = new Surface(PushStreamSettingsActivity.this.u);
                }
                PushStreamSettingsActivity.this.l.setSurface(PushStreamSettingsActivity.this.v);
                return;
            }
            if (PushStreamSettingsActivity.this.t.getSurfaceTexture() == null) {
                PushStreamSettingsActivity.this.t.setSurfaceTexture(PushStreamSettingsActivity.this.u);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(@NonNull SurfaceTexture surfaceTexture) {
            return PushStreamSettingsActivity.this.u == null;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(@NonNull SurfaceTexture surfaceTexture, int i, int i2) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(@NonNull SurfaceTexture surfaceTexture) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void q0(Context context, int i2) {
        Intent intent = new Intent(context, (Class<?>) PushStreamSettingsActivity.class);
        intent.putExtra("type", i2);
        ((BaseActivity) context).startActivityForResult(intent, 101);
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void KsTitleImgCropSaveSuccessEvent(v vVar) {
        String a2 = vVar.a();
        f.g.a.b.w(this).t(a2).q0(new f.g.a.n.e().n0(new f.g.a.j.i[]{new f.g.a.j.m.d.i(), new f.g.a.j.m.d.v(20)})).A0(this.ivLiveImg);
        if (!TextUtils.isEmpty(this.i.titleImgPath)) {
            f.w.a.m.e.e(this.i.titleImgPath);
        }
        this.i.titleImgPath = a2;
    }

    public void Y(int i2) {
        this.tvBtnFps30.setBackgroundResource(R.drawable.shape_btn_1ff_s1_normal);
        this.tvBtnFps25.setBackgroundResource(R.drawable.shape_btn_1ff_s1_normal);
        this.tvBtnFps15.setBackgroundResource(R.drawable.shape_btn_1ff_s1_normal);
        this.i.fps = i2;
    }

    public void Z(int i2) {
        this.tvBtn1080p.setBackgroundResource(R.drawable.shape_btn_1ff_s1_normal);
        this.tvBtn720p.setBackgroundResource(R.drawable.shape_btn_1ff_s1_normal);
        this.tvBtn540p.setBackgroundResource(R.drawable.shape_btn_1ff_s1_normal);
        this.i.resolution = i2;
    }

    public boolean a0() {
        if (this.g == 1) {
            if (!this.j) {
                D("请绑定快手账号");
                return false;
            }
            if (TextUtils.isEmpty(this.etKsLiveTitle.getText().toString())) {
                D("请填写直播标题");
                return false;
            }
            PushConfigBean pushConfigBean = this.i;
            if (pushConfigBean == null || TextUtils.isEmpty(pushConfigBean.titleImgPath)) {
                D("请添加封面图片");
                return false;
            }
        } else {
            if (TextUtils.isEmpty(this.etUrlHost.getText().toString())) {
                D("请填写推流地址");
                return false;
            }
            if (!this.etUrlHost.getText().toString().startsWith("rtmp://")) {
                D("请输入正确的推流地址");
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b0() {
        this.l = new AndroidMediaPlayer();
        l();
        NiceTextureView niceTextureView = new NiceTextureView(this);
        this.t = niceTextureView;
        niceTextureView.setSurfaceTextureListener(new q());
        this.rlSurface.addView(this.t, new LinearLayout.LayoutParams(-1, -1));
        try {
            this.l.setDataSource(MyApp.r().j(this.r));
            this.l.prepareAsync();
            this.l.setOnPreparedListener(new a());
            this.l.setOnCompletionListener(new b());
            this.l.setOnErrorListener(new c(this));
            this.l.setOnSeekCompleteListener(new d());
            this.l.setOnVideoSizeChangedListener(new e());
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        this.seekBarTime.setOnSeekBarChangeListener(new f());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c0() {
        int i2 = this.g;
        String str = "拼多多视频教程";
        if (i2 != 0) {
            if (i2 == 1) {
                str = "ks_use_course";
            } else if (i2 != 2) {
                if (i2 == 3) {
                    str = "sph_use_course";
                } else if (i2 == 4) {
                    str = "xcx_use_course";
                } else if (i2 == 5) {
                    str = "other_use_course";
                }
            }
            l();
            f.r.a.p.h0.a.b(this, str);
        }
        String str2 = i2 == 2 ? "xhs_help" : "dy_help_yc";
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.setKey(str2);
        f.w.a.f.f.a(((f.r.a.h.d.a) f.r.a.h.a.a().b(f.r.a.h.d.a.class)).F0(commonRequest).f(k()), new l("拼多多视频教程"));
        l();
        f.r.a.p.h0.a.b(this, str);
    }

    public void d0() {
        f.w.a.f.f.a(((f.r.a.h.d.a) f.r.a.h.a.a().b(f.r.a.h.d.a.class)).r().f(k()), new m());
    }

    public final void e0() {
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.setKey("kuaishou_tuiliu_switch");
        f.w.a.f.f.a(((f.r.a.h.d.a) f.r.a.h.a.a().b(f.r.a.h.d.a.class)).F0(commonRequest), new k());
    }

    public void f0(String str) {
        this.i.ksTitle = this.etKsLiveTitle.getText().toString();
        e0 e0Var = new e0();
        File file = new File(this.i.titleImgPath);
        h0 c2 = h0.c(c0.d("multipart/form-data"), file);
        d0.a aVar = new d0.a();
        aVar.f(d0.f);
        aVar.b("file", file.getName(), c2);
        aVar.a("caption", this.i.ksTitle);
        aVar.a("shopLive", this.i.isKsTakeGoodsMode() + "");
        d0 e2 = aVar.e();
        g0.a aVar2 = new g0.a();
        aVar2.k("https://open.kuaishou.com/openapi/kwaiUser/live/pushUrls?app_id=ks680325019062101056&access_token=" + str + "");
        aVar2.h(e2);
        e0Var.b(aVar2.b()).U(new n(str));
    }

    public void g0() {
        if (this.s == null) {
            this.s = new h();
        }
        m().removeCallbacks(this.s);
        m().postDelayed(this.s, 4000L);
    }

    public void h0() {
        WebSettings settings = this.webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
        settings.setDefaultTextEncodingName("UTF-8");
        int i2 = this.g;
        if (i2 == 1) {
            this.webView.loadUrl("http://go.ycxj.top/yc/h5/index.html#/pages/yichuang/kuaishou");
        } else {
            if (i2 != 3) {
                return;
            }
            this.webView.loadUrl("http://go.ycxj.top/yc/h5/index.html#/pages/yichuang/sph");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void i0() {
        KwaiAuthAPI.getInstance().sendRequest(this, new KwaiAuthRequest.Builder().setState(f.w.a.b.b.i()).setAuthMode("code").setLoginType(1).build(), this.x);
    }

    public void j0() {
        IMediaPlayer iMediaPlayer = this.l;
        if (iMediaPlayer == null) {
            return;
        }
        if (iMediaPlayer.isPlaying()) {
            this.l.pause();
        }
        Timer timer = this.o;
        if (timer != null) {
            timer.cancel();
            this.o = null;
        }
        this.ivPlayOrStop.setImageResource(R.drawable.icon_record_stop);
    }

    public void k0() {
        g0();
        IMediaPlayer iMediaPlayer = this.l;
        if (iMediaPlayer == null) {
            return;
        }
        if (iMediaPlayer.isPlaying()) {
            j0();
            return;
        }
        if (this.m) {
            this.l.start();
            if (this.o == null) {
                this.o = new Timer();
            }
            this.o.schedule(new g(), 0L, 60L);
            this.ivPlayOrStop.setImageResource(R.drawable.icon_record_play);
        }
    }

    public void l0() {
        Timer timer = this.o;
        if (timer != null) {
            timer.cancel();
            this.o = null;
        }
        IMediaPlayer iMediaPlayer = this.l;
        if (iMediaPlayer != null) {
            iMediaPlayer.stop();
            this.l.release();
            this.l = null;
        }
        Surface surface = this.v;
        if (surface != null) {
            surface.release();
            this.v = null;
        }
        SurfaceTexture surfaceTexture = this.u;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.u = null;
        }
        RelativeLayout relativeLayout = this.rlSurface;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
    }

    public void m0(String str) {
        if (this.j) {
            this.tvKsId.setText(str);
            this.tvBtnKsBind.setBackgroundResource(R.drawable.sel_33ffffff_r15);
            this.tvBtnKsBind.setText("解绑");
        } else {
            this.tvKsId.setText("");
            this.tvBtnKsBind.setText("去绑定");
            this.tvBtnKsBind.setBackgroundResource(R.drawable.sel_1ff_r15);
        }
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_push_stream_settings;
    }

    public void n0() {
        IMediaPlayer iMediaPlayer = this.l;
        if (iMediaPlayer == null) {
            return;
        }
        if (!iMediaPlayer.isPlaying() && this.s != null) {
            m().removeCallbacks(this.s);
        }
        this.llBtn.setVisibility(0);
        this.ivPlayOrStop.setVisibility(0);
    }

    public void o0(PushConfigBean pushConfigBean) {
        if (this.g == 1) {
            this.etKsLiveTitle.setText(pushConfigBean.ksTitle);
            f.g.a.b.w(this).t(pushConfigBean.getTitleImgPath()).q0(new f.g.a.n.e().n0(new f.g.a.j.i[]{new f.g.a.j.m.d.i(), new f.g.a.j.m.d.v(20)})).A0(this.ivLiveImg);
        } else {
            this.etUrlHost.setText(pushConfigBean.hostUrl);
            this.etUrlKey.setText(pushConfigBean.keyUrl);
        }
        int i2 = pushConfigBean.resolution;
        if (i2 == 540) {
            this.tvBtn540p.performClick();
        } else if (i2 == 720) {
            this.tvBtn720p.performClick();
        } else if (i2 == 1080) {
            this.tvBtn1080p.performClick();
        }
        int i3 = pushConfigBean.fps;
        if (i3 == 15) {
            this.tvBtnFps15.performClick();
        } else if (i3 == 25) {
            this.tvBtnFps25.performClick();
        } else {
            if (i3 != 30) {
                return;
            }
            this.tvBtnFps30.performClick();
        }
    }

    @OnClick({R.id.tv_btn_720p_pdd})
    public void onClick() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.tv_btn_720p_pdd, R.id.tv_btn_540p_pdd, R.id.tv_paste, R.id.tv_paste2, R.id.tv_btn_ks_tlzb, R.id.tv_btn_ks_lpzb, R.id.rl_surface, R.id.iv_play_or_stop, R.id.tv_help_desc, R.id.tv_btn_ks_bind, R.id.iv_btn_take_goods_model, R.id.iv_live_img, R.id.tv_btn_copy_url, R.id.tv_btn_1080p, R.id.tv_btn_720p, R.id.tv_btn_540p, R.id.tv_btn_fps30, R.id.tv_btn_fps25, R.id.tv_btn_fps15, R.id.tv_btn_start})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.iv_btn_take_goods_model /* 2131362396 */:
                boolean z = !this.k;
                this.k = z;
                if (z) {
                    this.ivBtnTakeGoodsModel.setImageResource(R.drawable.ic_jz_open);
                } else {
                    this.ivBtnTakeGoodsModel.setImageResource(R.drawable.ic_jz_close);
                }
                this.i.isKsTakeGoodsMode = this.k;
                return;
            case R.id.iv_live_img /* 2131362574 */:
                f.w.a.h.c.c(false, false, true);
                f.w.a.h.c.b(1, 1);
                PhotosActivity.I(this, LiveTitleCropActivity.class.getName());
                return;
            case R.id.iv_play_or_stop /* 2131362650 */:
                k0();
                return;
            case R.id.rl_surface /* 2131363891 */:
                if (this.llBtn.getVisibility() == 8) {
                    this.llBtn.setVisibility(0);
                    this.ivPlayOrStop.setVisibility(0);
                } else {
                    this.llBtn.setVisibility(8);
                    this.ivPlayOrStop.setVisibility(8);
                }
                g0();
                return;
            case R.id.tv_btn_1080p /* 2131364402 */:
                Z(1080);
                this.tvBtn1080p.setBackgroundResource(R.drawable.shape_btn_1ff_s1_selected);
                return;
            case R.id.tv_btn_540p /* 2131364403 */:
                Z(540);
                this.tvBtn540p.setBackgroundResource(R.drawable.shape_btn_1ff_s1_selected);
                return;
            case R.id.tv_btn_540p_pdd /* 2131364404 */:
                this.i.resolution = 540;
                this.tvBtn720pPdd.setBackgroundResource(R.drawable.shape_btn_1ff_s1_normal);
                this.tvBtn540pPdd.setBackgroundResource(R.drawable.shape_btn_1ff_s1_selected);
                return;
            case R.id.tv_btn_720p /* 2131364405 */:
                Z(720);
                this.tvBtn720p.setBackgroundResource(R.drawable.shape_btn_1ff_s1_selected);
                return;
            case R.id.tv_btn_720p_pdd /* 2131364406 */:
                this.i.resolution = 720;
                this.tvBtn540pPdd.setBackgroundResource(R.drawable.shape_btn_1ff_s1_normal);
                this.tvBtn720pPdd.setBackgroundResource(R.drawable.shape_btn_1ff_s1_selected);
                return;
            case R.id.tv_btn_copy_url /* 2131364444 */:
                f.w.a.m.c.b(this.h);
                D("链接已复制");
                return;
            case R.id.tv_btn_fps15 /* 2131364461 */:
                Y(15);
                this.tvBtnFps15.setBackgroundResource(R.drawable.shape_btn_1ff_s1_selected);
                return;
            case R.id.tv_btn_fps25 /* 2131364463 */:
                Y(25);
                this.tvBtnFps25.setBackgroundResource(R.drawable.shape_btn_1ff_s1_selected);
                return;
            case R.id.tv_btn_fps30 /* 2131364464 */:
                Y(30);
                this.tvBtnFps30.setBackgroundResource(R.drawable.shape_btn_1ff_s1_selected);
                return;
            case R.id.tv_btn_ks_bind /* 2131364472 */:
                if (this.j) {
                    r0();
                    return;
                } else {
                    i0();
                    return;
                }
            case R.id.tv_btn_ks_lpzb /* 2131364473 */:
                this.w = 1;
                this.tvBtnKsTlzb.setBackgroundResource(2131099961);
                this.tvBtnKsLpzb.setBackgroundResource(R.drawable.shape_1ff_c18);
                p0();
                return;
            case R.id.tv_btn_ks_tlzb /* 2131364474 */:
                this.w = 0;
                this.tvBtnKsTlzb.setBackgroundResource(R.drawable.shape_1ff_c18);
                this.tvBtnKsLpzb.setBackgroundResource(2131099961);
                p0();
                return;
            case R.id.tv_btn_start /* 2131364542 */:
                if (!a0.a(this)) {
                    D("请检查网络连接");
                    return;
                }
                int i2 = this.g;
                if (i2 != 0 && i2 != 2 && i2 != 3 && (i2 != 1 || this.w != 1)) {
                    if (a0()) {
                        if (this.g == 1) {
                            f0(this.i.ksToken);
                            return;
                        }
                        String obj = this.etUrlHost.getText().toString();
                        if (!TextUtils.isEmpty(this.etUrlKey.getText().toString())) {
                            obj = obj + this.etUrlKey.getText().toString();
                        }
                        PushConfigBean pushConfigBean = this.i;
                        pushConfigBean.pushUrl = obj;
                        pushConfigBean.hostUrl = this.etUrlHost.getText().toString();
                        this.i.keyUrl = this.etUrlKey.getText().toString();
                        Intent intent = new Intent();
                        intent.putExtra("pushConfigBean", this.i);
                        setResult(101, intent);
                        finish();
                        return;
                    }
                    return;
                }
                q.a.a.c.c().l(new l0(this.g));
                finish();
                return;
            case R.id.tv_help_desc /* 2131364872 */:
                c0();
                return;
            case R.id.tv_paste /* 2131365125 */:
                l();
                String o2 = f.w.a.m.c.o(this);
                if (TextUtils.isEmpty(o2)) {
                    D("剪切板内容为空!");
                    return;
                }
                this.etUrlHost.setText(o2);
                D("粘贴成功!");
                this.etUrlHost.setSelection(o2.length());
                return;
            case R.id.tv_paste2 /* 2131365126 */:
                l();
                String o3 = f.w.a.m.c.o(this);
                if (TextUtils.isEmpty(o3)) {
                    D("剪切板内容为空!");
                    return;
                }
                this.etUrlKey.setText(o3);
                this.etUrlKey.setSelection(o3.length());
                D("粘贴成功!");
                return;
            default:
                return;
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        l0();
        super.onDestroy();
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onPause() {
        super.onPause();
        if (this.l != null) {
            n0();
            j0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void p() {
        PushConfigBean pushConfigBean = (PushConfigBean) getIntent().getSerializableExtra("pushConfigBean");
        if (pushConfigBean == null) {
            this.i = new PushConfigBean();
        } else {
            this.i = pushConfigBean;
            o0(pushConfigBean);
        }
        this.i.pt_type = this.g;
        d0();
        int i2 = this.g;
        if (i2 == 0 || i2 == 2) {
            c0();
        }
        f.r.a.p.g.a(this.tvHelpDesc);
        e0();
    }

    public void p0() {
        int i2 = this.g;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 != 5) {
                                return;
                            }
                            this.scrollViewContainer.setVisibility(0);
                            this.rlVideoContainer.setVisibility(8);
                            this.llKsContainer.setVisibility(8);
                            this.llManagerUrlContainer.setVisibility(8);
                            this.llPushEditContainer.setVisibility(0);
                            this.tvHelpDesc.setText(f.r.a.b.a.a("other_use_course"));
                            this.tvUrlDesc.setText("其他平台直播管理后台地址");
                            this.tvResolutionDesc.setText("如果直播画面卡顿，建议降低清晰度。");
                            return;
                        }
                        this.scrollViewContainer.setVisibility(0);
                        this.rlVideoContainer.setVisibility(8);
                        this.titleBar.setTitle("小程序直播设置");
                        this.h = "https://live.weixin.qq.com/livemp/login";
                        this.llKsContainer.setVisibility(8);
                        this.llManagerUrlContainer.setVisibility(0);
                        this.llPushEditContainer.setVisibility(0);
                        this.tvHelpDesc.setText(f.r.a.b.a.a("xcx_use_course"));
                        this.tvUrlDesc.setText("小程序直播管理后台地址");
                        this.tvResolutionDesc.setText("如果直播画面卡顿，建议降低清晰度。");
                        return;
                    }
                }
            }
            this.scrollViewContainer.setVisibility(0);
            this.rlVideoContainer.setVisibility(8);
            this.llKsContainer.setVisibility(0);
            this.llManagerUrlContainer.setVisibility(8);
            this.llPushEditContainer.setVisibility(8);
            this.tvHelpDesc.setText(f.r.a.b.a.a("ks_use_course"));
            if (this.w == 0) {
                this.llKsTlContainer.setVisibility(0);
                this.webView.setVisibility(8);
                this.tvHelpDesc.setVisibility(0);
                this.llFpsViewContainer.setVisibility(0);
                this.llMicViewContainer.setVisibility(0);
                this.llResolutionViewContainer.setVisibility(0);
            } else {
                this.webView.setVisibility(0);
                this.tvHelpDesc.setVisibility(8);
                this.llKsTlContainer.setVisibility(8);
                this.llFpsViewContainer.setVisibility(8);
                this.llMicViewContainer.setVisibility(8);
                this.llResolutionViewContainer.setVisibility(8);
            }
            if (this.g == 1) {
                this.titleBar.setTitle("快手直播设置");
                this.llKsRootView.setVisibility(0);
            } else {
                this.titleBar.setTitle("视频号直播设置");
                this.llKsRootView.setVisibility(8);
                this.tvHelpDesc.setVisibility(0);
            }
            this.tvResolutionDesc.setText("如果直播画面卡顿，建议降低清晰度。");
            return;
        }
        this.titleBar.setTitle("抖音直播教程");
        if (this.g == 2) {
            this.titleBar.setTitle("小红书直播教程");
        }
        this.tvHelpDesc.setVisibility(8);
        this.scrollViewContainer.setVisibility(8);
        this.rlVideoContainer.setVisibility(0);
        this.tvResolutionDesc.setText("如果直播画面卡顿，建议降低清晰度。");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.g = getIntent().getIntExtra("type", 1);
        p0();
        this.sbVolume.setOnSeekBarChangeListener(new i());
        this.etKsLiveTitle.setFilters(new InputFilter[]{new f.r.a.p.v(13)});
        h0();
        this.titleBar.setOnBackListener(new j());
        this.tvBtnKsLpzb.performClick();
    }

    @Override // com.six.common.base.BaseActivity
    public boolean r() {
        return true;
    }

    public void r0() {
        f.w.a.f.f.a(((f.r.a.h.d.a) f.r.a.h.a.a().b(f.r.a.h.d.a.class)).Z0().f(k()), new p());
    }
}
