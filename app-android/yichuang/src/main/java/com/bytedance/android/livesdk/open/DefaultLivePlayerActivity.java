package com.bytedance.android.livesdk.open;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.api.JavaCallsUtils;
import com.bytedance.android.livesdk.open.utils.DeviceUtil;
import com.bytedance.android.livesdk.open.utils.ImmersedStatusBarUtils;
import com.bytedance.android.livesdkapi.ILiveRoomListener;
import com.bytedance.android.livesdkapi.LiveSaaSInternalService;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.chat.OnBackPressedListener;
import com.bytedance.android.livesdkapi.depend.live.IEventService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPageFragment;
import com.bytedance.android.livesdkapi.depend.live.gift.ILiveGiftPlayControllerManager;
import com.bytedance.android.livesdkapi.depend.model.open.OpenRoom;
import com.bytedance.android.livesdkapi.lifecycle.ILiveLifecycle;
import com.bytedance.android.livesdkapi.lifecycle.ILiveLifecycleConsumer;
import com.bytedance.android.livesdkapi.lifecycle.ILiveLifecycleInterceptor;
import com.bytedance.android.livesdkapi.lifecycle.ILiveLifecycleObserver;
import com.bytedance.android.livesdkapi.service.ISaaSInternalService;
import com.bytedance.android.livesdkapi.view.IBackPress;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class DefaultLivePlayerActivity extends AppCompatActivity implements ILiveRoomListener, ILiveLifecycleInterceptor, ILiveLifecycleObserver {
    public static final String CATEGORY_NAME = "category_name";
    public static final String CELL_TYPE = "cell_type";
    public static final String ENTER_FROM = "enter_from";
    public static final String KEY_REQUEST_CODE = "android.app.activity.request_code";
    public static final String LIVE_PLAY_PARAMS = "argument";
    public static final String LOG_PB = "log_pb";
    public static final int REQ_CODE_CSJ_REWARD = 1;
    public static final String ROOM_ID = "room_id";
    private static final String TAG = "DefaultLivePlayerActivity";
    private static long mStartTime = 0;
    public static boolean sUseBlackNavigationBar = false;
    private IntentFilter mIntentFilter = new IntentFilter();
    Fragment mLiveRoomFragment;

    private String getValueOrDefault(String str) {
        return str == null ? "empty_null" : str == "" ? "empty_value" : str;
    }

    public void onFragmentDestroy() {
    }

    public static void start(Context context, long j, Bundle bundle) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (LiveSaaSInternalService.getSaaSInternalService() != null) {
            LiveSaaSInternalService.getSaaSInternalService().beforeHostStartLivePlayerActivity(context2);
        }
        mStartTime = System.currentTimeMillis();
        Intent intent = new Intent(context2, (Class<?>) DefaultLivePlayerActivity.class);
        intent.putExtra(ROOM_ID, j);
        intent.putExtra(LIVE_PLAY_PARAMS, bundle);
        if (!ZeusTransformUtils.instanceOf(context2, Activity.class)) {
            intent.setFlags(268435456);
        }
        bundle.putLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", System.currentTimeMillis());
        bundle.putString("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE", "type_no_feed");
        if (!LiveSaaSInternalService.getSaaSInternalService().runInLiveProcess()) {
            LiveSaaSInternalService.getSaaSInternalService().prePullStream(j, bundle);
        }
        try {
            int i = bundle.getInt(KEY_REQUEST_CODE, -1);
            if (i >= 0 && ZeusTransformUtils.instanceOf(context2, Activity.class)) {
                ZeusTransformUtils.startActivityForResult((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite"), intent, i, "com.byted.broadcast.lite");
            } else {
                ZeusTransformUtils.startActivity(context2, intent, "com.byted.broadcast.lite");
            }
        } catch (Exception e) {
            e.printStackTrace();
            if (ZeusTransformUtils.instanceOf(e, RuntimeException.class)) {
                throw e;
            }
        }
    }

    public static Bundle buildOpenBundle(OpenRoom openRoom, String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        if (openRoom != null) {
            bundle.putString("live.intent.extra.LOG_PB", openRoom.getLogPb());
            bundle.putString("live.intent.extra.REQUEST_ID", openRoom.getResId());
            Bundle bundle2 = new Bundle();
            bundle2.putString("enter_from_merge", str);
            bundle2.putString("enter_method", str2);
            bundle2.putString("anchor_id", openRoom.getOwner() != null ? openRoom.getOwner().getOpenId() : "");
            bundle2.putString("live.intent.extra.EXTRA_LIVE_FEED_URL_NEW", str3);
            bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle2);
        }
        return bundle;
    }

    public void onCreate(Bundle bundle) {
        if (sUseBlackNavigationBar && Build.VERSION.SDK_INT >= 21 && getWindow() != null) {
            getWindow().addFlags(Integer.MIN_VALUE);
            getWindow().setNavigationBarColor(-16777216);
            try {
                getWindow().setBackgroundDrawable(new ColorDrawable(-16777216));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        super.onCreate(bundle);
        if (TTLiveService.getLiveService() == null) {
            finish();
            return;
        }
        adaptNotch();
        setContentView(ZeusTransformUtils.mapRes(R.layout.ttlive_live_player_root_layout, "layout", "ttlive_live_player_root_layout"));
        int hashCode = hashCode();
        if (isFinishing()) {
            return;
        }
        if (LiveSaaSInternalService.getSaaSInternalService() != null && LiveSaaSInternalService.getSaaSInternalService().getLiveGiftPlayControllerManager() != null) {
            LiveSaaSInternalService.getSaaSInternalService().getLiveGiftPlayControllerManager().initialize(hashCode, this);
        }
        addFragment(getIntent(), false);
        this.mIntentFilter.addAction("lynx");
        this.mIntentFilter.addAction("settings");
    }

    public void attachBaseContext(Context context) {
        super.attachBaseContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        checkAppCompatTheme();
    }

    private void checkAppCompatTheme() {
        try {
            TypedArray obtainStyledAttributes = obtainStyledAttributes(R.styleable.AppCompatTheme);
            if (obtainStyledAttributes == null || obtainStyledAttributes.hasValue(ZeusTransformUtils.mapRes(R.styleable.AppCompatTheme_windowActionBar, "styleable", "AppCompatTheme_windowActionBar"))) {
                return;
            }
            obtainStyledAttributes.recycle();
            Log.i("DefaultLivePlayerAct", "checkAppCompatTheme: ");
            int mapRes = ZeusTransformUtils.mapRes(R.style.Theme_AppCompat_NoActionBar, "style", "Theme_AppCompat_NoActionBar");
            setTheme(mapRes);
            JavaCallsUtils.callMethod(this, "setProxyTheme2Plugin", new Object[]{Integer.valueOf(mapRes)});
            Log.i("DefaultLivePlayerAct", "checkAppCompatTheme: setProxyTheme2Plugin");
        } catch (Throwable th) {
            Log.i("DefaultLivePlayerAct", "checkAppCompatTheme: " + th.getMessage());
        }
    }

    private void addFragment(Intent intent, boolean z) {
        if (intent != null) {
            long roomId = getRoomId(intent);
            Bundle bundleExtra = intent.getBundleExtra(LIVE_PLAY_PARAMS);
            ILiveRoomPageFragment createLiveRoomFragment = LiveSaaSInternalService.getSaaSInternalService().createLiveRoomFragment(roomId, bundleExtra);
            if (ZeusTransformUtils.instanceOf(createLiveRoomFragment, Fragment.class)) {
                r3 = ZeusTransformUtils.instanceOf(this.mLiveRoomFragment, ILiveRoomPageFragment.class) ? (ILiveRoomPageFragment) ZeusTransformUtils.preCheckCast(this.mLiveRoomFragment, ILiveRoomPageFragment.class, "com.byted.broadcast.lite") : null;
                this.mLiveRoomFragment = (Fragment) ZeusTransformUtils.preCheckCast(createLiveRoomFragment, Fragment.class, "com.byted.broadcast.lite");
            }
            FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
            if (this.mLiveRoomFragment.getArguments() != null) {
                this.mLiveRoomFragment.getArguments().putLong("live.intent.extra.ROOM_ID", roomId);
                this.mLiveRoomFragment.getArguments().putString("live.intent.extra.EXTRA_ENTER_ROOM_STAR_TYPE", "click");
                this.mLiveRoomFragment.getArguments().putLong("live.intent.extra.EXTRA_ENTER_ROOM_STAR_TIME", mStartTime);
            }
            if (z) {
                if (r3 != null) {
                    r3.saveBackRoomInfo(bundleExtra.getString("extra_live_room_enter_source"));
                }
                beginTransaction.replace(ZeusTransformUtils.mapRes(R.id.live_player_fragment_container, "id", "live_player_fragment_container"), this.mLiveRoomFragment);
            } else {
                beginTransaction.add(ZeusTransformUtils.mapRes(R.id.live_player_fragment_container, "id", "live_player_fragment_container"), this.mLiveRoomFragment);
            }
            beginTransaction.commitAllowingStateLoss();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private long getRoomId(android.content.Intent r7) {
        /*
            r6 = this;
            r0 = 0
            if (r7 != 0) goto L5
            return r0
        L5:
            java.lang.String r2 = "room_id"
            java.lang.String r3 = r7.getStringExtra(r2)
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Exception -> L16
            if (r4 != 0) goto L16
            long r3 = java.lang.Long.parseLong(r3)     // Catch: java.lang.Exception -> L16
            goto L17
        L16:
            r3 = r0
        L17:
            int r5 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r5 != 0) goto L1f
            long r3 = r7.getLongExtra(r2, r0)
        L1f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.open.DefaultLivePlayerActivity.getRoomId(android.content.Intent):long");
    }

    public void onNewIntent(Intent intent) {
        Intent ensureOnNewIntentIsLegal;
        super.onNewIntent(intent);
        if (intent == null || (ensureOnNewIntentIsLegal = ensureOnNewIntentIsLegal(intent)) == null) {
            return;
        }
        Bundle bundleExtra = ensureOnNewIntentIsLegal.getBundleExtra(LIVE_PLAY_PARAMS);
        String string = bundleExtra.getString("enter_method");
        String string2 = bundleExtra.getString("action_type");
        if ("debug_setting_code".equals(string) && "edit_setting".equals(string2)) {
            openSettingEdit();
            return;
        }
        long j = -1;
        try {
            j = TTLiveService.getLiveService().roomService().getCurrentRoom().getId();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (j == ensureOnNewIntentIsLegal.getLongExtra(ROOM_ID, -2L)) {
            return;
        }
        addFragment(ensureOnNewIntentIsLegal, true);
    }

    private Intent ensureOnNewIntentIsLegal(Intent intent) {
        if (intent == null || intent.getExtras() == null) {
            return null;
        }
        Bundle extras = intent.getExtras();
        if (!ZeusTransformUtils.instanceOf(extras.get("target_intent"), Intent.class)) {
            return intent;
        }
        Intent intent2 = (Intent) ZeusTransformUtils.preCheckCast(extras.get("target_intent"), Intent.class, "com.byted.broadcast.lite");
        intent2.setExtrasClassLoader(getClass().getClassLoader());
        return intent2;
    }

    private void openSettingEdit() {
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        beginTransaction.replace(ZeusTransformUtils.mapRes(R.id.live_player_fragment_container, "id", "live_player_fragment_container"), LiveSaaSInternalService.getSaaSInternalService().createLiveSettingFragment());
        beginTransaction.commitAllowingStateLoss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void adaptNotch() {
        if (!DeviceUtil.isConcaveScreen(this)) {
            ImmersedStatusBarUtils.enterFullScreen((Activity) this);
            if (getWindow() != null) {
                getWindow().setFlags(1024, 1024);
                getWindow().setBackgroundDrawable(null);
                return;
            }
            return;
        }
        Window window = getWindow();
        if (window == null || Build.VERSION.SDK_INT < 21) {
            return;
        }
        window.addFlags(Integer.MIN_VALUE);
        if (Build.VERSION.SDK_INT >= 21) {
            window.setStatusBarColor(-16777216);
        }
        window.getDecorView().setSystemUiVisibility(0);
    }

    public void onDestroy() {
        try {
            ILiveGiftPlayControllerManager liveGiftPlayControllerManager = LiveSaaSInternalService.getSaaSInternalService().getLiveGiftPlayControllerManager();
            if (liveGiftPlayControllerManager != null) {
                liveGiftPlayControllerManager.release(hashCode());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (TTLiveService.getLiveService() != null && TTLiveService.getLiveService().getLifeCycle() != null) {
            ILiveLifecycle lifeCycle = TTLiveService.getLiveService().getLifeCycle();
            lifeCycle.removeObserver(this);
            lifeCycle.removeInterceptor(this);
        }
        super.onDestroy();
    }

    public void onBackPressed() {
        if (ZeusTransformUtils.instanceOf(this.mLiveRoomFragment, IBackPress.class)) {
            if (((IBackPress) ZeusTransformUtils.preCheckCast(this.mLiveRoomFragment, IBackPress.class, "com.byted.broadcast.lite")).onBackPressed()) {
                return;
            }
            super.onBackPressed();
        } else {
            if (!ZeusTransformUtils.instanceOf(this.mLiveRoomFragment, OnBackPressedListener.class) || ((OnBackPressedListener) ZeusTransformUtils.preCheckCast(this.mLiveRoomFragment, OnBackPressedListener.class, "com.byted.broadcast.lite")).onBackPressed()) {
                return;
            }
            super.onBackPressed();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        if (isFinishing()) {
            return;
        }
        try {
            Intent launchIntentForPackage = isTaskRoot() ? getLaunchIntentForPackage(this, getPackageName()) : null;
            super.finish();
            if (launchIntentForPackage != null) {
                ZeusTransformUtils.startActivity(this, launchIntentForPackage, "com.byted.broadcast.lite");
            }
        } catch (IllegalStateException unused) {
            super.finish();
        }
    }

    private Intent getLaunchIntentForPackage(Context context, String str) {
        Intent launchIntentForPackage = ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return launchIntentForPackage;
        }
        if (!launchIntentForPackage.hasCategory("android.intent.category.LAUNCHER")) {
            launchIntentForPackage.addCategory("android.intent.category.LAUNCHER");
            Log.d("ToolUtils", "add category LAUNCHER in launch intent");
        }
        launchIntentForPackage.setPackage(null);
        launchIntentForPackage.addFlags(2097152);
        launchIntentForPackage.addFlags(268435456);
        return launchIntentForPackage;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (configuration.orientation == 2) {
            if (getWindow() != null) {
                ImmersedStatusBarUtils.enterFullScreenHideNavigation(this);
                getWindow().addFlags(1024);
                getWindow().clearFlags(2048);
                return;
            }
            return;
        }
        if (getWindow() != null) {
            ImmersedStatusBarUtils.exitFullScreen(this);
            getWindow().clearFlags(1024);
            getWindow().getDecorView().setSystemUiVisibility(0);
        }
        adaptNotch();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onWindowFocusChanged(boolean z) {
        if (z) {
            if ((getRequestedOrientation() == 0 || getRequestedOrientation() == 8) && getWindow() != null) {
                ImmersedStatusBarUtils.enterFullScreenHideNavigation(this);
                getWindow().addFlags(1024);
                getWindow().clearFlags(2048);
            }
        }
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        ISaaSInternalService saaSInternalService = LiveSaaSInternalService.getSaaSInternalService();
        IEventService eventService = saaSInternalService != null ? saaSInternalService.eventService() : null;
        boolean z = false;
        if (eventService != null && eventService.postKeyEvent(0, i, keyEvent)) {
            z = true;
        }
        if (z && (i == 24 || i == 25)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void interceptLifecycleEvent(ILiveLifecycleInterceptor.Event event, String str, Map<String, ?> map, Runnable runnable, ILiveLifecycleConsumer<Throwable> iLiveLifecycleConsumer) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        ILiveLifecycleConsumer iLiveLifecycleConsumer2 = (ILiveLifecycleConsumer) ZeusTransformUtils.wrapperContextForParams(iLiveLifecycleConsumer, ILiveLifecycleConsumer.class, "com.byted.broadcast.lite");
        if (event == ILiveLifecycleInterceptor.Event.PreEnterRoom) {
            runnable2.run();
            return;
        }
        iLiveLifecycleConsumer2.accept(new IllegalStateException("call bad event from:" + str));
    }

    public void onLifecycleEvent(ILiveLifecycleObserver.Event event, String str, Map<String, ?> map) {
        Log.d("PlayerActivity", event.name() + " happened in " + str);
    }
}
