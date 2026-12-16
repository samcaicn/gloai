package com.bytedance.android.livesdk.open;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdkapi.ILiveActivityResultListener;
import com.bytedance.android.livesdkapi.LiveSaaSInternalService;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.base.ILiveBrowserActivity;
import com.bytedance.android.livesdkapi.base.ILiveBrowserFragment;
import com.bytedance.android.livesdkapi.service.ISaaSInternalService;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveDummyActivity extends FragmentActivity implements ILiveActivityResultListener, ILiveBrowserActivity {
    public static final String INTENT_TYPE = "intent_type";
    public static final int TYPE_COMMON_VERIFY = 3;
    public static final int TYPE_LIVE_BROWSER = 1;
    public static final int TYPE_LIVE_LYNX = 4;
    public static final int TYPE_LIVE_WALLET = 2;
    private boolean activeStatus = false;
    private ILiveBrowserFragment liveBrowserFragment;
    private ILiveActivityResultListener.OnLiveActivityResultListener onLiveActivityResultListener;

    public void onCreate(Bundle bundle) {
        try {
            super.onCreate(bundle);
            if (TTLiveService.getLiveService() == null) {
                finish();
                return;
            }
            setContentView(ZeusTransformUtils.mapRes(R.layout.ttlive_live_dummy_root_layout, "layout", "ttlive_live_dummy_root_layout"));
            getWindow().getDecorView().setBackgroundColor(0);
            Intent intent = getIntent();
            int intExtra = intent.getIntExtra(INTENT_TYPE, 0);
            if (intExtra == 1) {
                handleLiveBrowser(intent.getExtras());
            } else if (intExtra == 4) {
                handleLiveLynx(intent.getExtras());
            } else {
                finish();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            finish();
        }
    }

    public void onResume() {
        super.onResume();
        this.activeStatus = true;
    }

    private void handleLiveBrowser(Bundle bundle) {
        ISaaSInternalService saaSInternalService = LiveSaaSInternalService.getSaaSInternalService();
        if (saaSInternalService != null) {
            if (bundle != null && bundle.getString("fragment_type", "").equals("simple")) {
                this.liveBrowserFragment = saaSInternalService.createSimpleBrowserFragment(bundle);
            } else {
                this.liveBrowserFragment = saaSInternalService.createLiveBrowserFragment(bundle);
            }
            Fragment fragment = this.liveBrowserFragment.getFragment();
            fragment.setArguments(bundle);
            getSupportFragmentManager().beginTransaction().add(ZeusTransformUtils.mapRes(R.id.fragment_container, "id", "fragment_container"), fragment).commitAllowingStateLoss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void handleLiveLynx(Bundle bundle) {
        Fragment createLiveLynxFragment;
        ISaaSInternalService saaSInternalService = LiveSaaSInternalService.getSaaSInternalService();
        if (saaSInternalService == null || (createLiveLynxFragment = saaSInternalService.createLiveLynxFragment(this, bundle)) == null) {
            return;
        }
        createLiveLynxFragment.setArguments(bundle);
        getSupportFragmentManager().beginTransaction().add(ZeusTransformUtils.mapRes(R.id.fragment_container, "id", "fragment_container"), createLiveLynxFragment).commitAllowingStateLoss();
    }

    public boolean isActive() {
        return this.activeStatus;
    }

    public ILiveBrowserFragment getBrowserFragment() {
        return this.liveBrowserFragment;
    }

    public void onBackPressed() {
        ILiveBrowserFragment iLiveBrowserFragment = this.liveBrowserFragment;
        if (iLiveBrowserFragment != null) {
            iLiveBrowserFragment.onBackPressed();
        } else {
            super.onBackPressed();
        }
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        ILiveActivityResultListener.OnLiveActivityResultListener onLiveActivityResultListener = this.onLiveActivityResultListener;
        if (onLiveActivityResultListener != null) {
            onLiveActivityResultListener.onActivityResult(i, i2, intent);
        }
    }

    public void setOnLiveActivityResultListener(ILiveActivityResultListener.OnLiveActivityResultListener onLiveActivityResultListener) {
        this.onLiveActivityResultListener = (ILiveActivityResultListener.OnLiveActivityResultListener) ZeusTransformUtils.wrapperContextForParams(onLiveActivityResultListener, ILiveActivityResultListener.OnLiveActivityResultListener.class, "com.byted.broadcast.lite");
    }

    public void onStop() {
        super.onStop();
        this.activeStatus = false;
    }

    public void onPause() {
        super.onPause();
        this.activeStatus = false;
    }
}
