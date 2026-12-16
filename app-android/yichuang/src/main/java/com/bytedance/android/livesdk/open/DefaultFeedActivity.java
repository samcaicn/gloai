package com.bytedance.android.livesdk.open;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.feed.constant.FeedStyle;
import com.bytedance.android.livesdkapi.feed.constant.FeedType;
import com.bytedance.android.livesdkapi.feed.model.OpenFeedParams;
import com.bytedance.android.livesdkapi.feed.open.IOpenLiveListFactory;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Type;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: DefaultFeedActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0014J\u0012\u0010\u0010\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J\u001c\u0010\u0013\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/livesdk/open/DefaultFeedActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "lastFeedStyle", "Lcom/bytedance/android/livesdkapi/feed/constant/FeedStyle;", "lastFeedType", "Lcom/bytedance/android/livesdkapi/feed/constant/FeedType;", "addFragment", "", "replace", "", "feedParams", "Lcom/bytedance/android/livesdkapi/feed/model/OpenFeedParams;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onNewIntent", "intent", "Landroid/content/Intent;", "onSaveInstanceState", "outState", "outPersistentState", "Landroid/os/PersistableBundle;", "Companion", "liveplugin-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DefaultFeedActivity extends AppCompatActivity {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String FEED_PRAMS = "feed_prams";
    private HashMap _$_findViewCache;
    private FeedStyle lastFeedStyle;
    private FeedType lastFeedType;

    @JvmStatic
    public static final void start(Context context, OpenFeedParams openFeedParams) {
        INSTANCE.start((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), openFeedParams);
    }

    @JvmStatic
    public static final void start(Context context, String str) {
        INSTANCE.start((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), str);
    }

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this._$_findViewCache.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* compiled from: DefaultFeedActivity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/open/DefaultFeedActivity$Companion;", "", "()V", "FEED_PRAMS", "", "start", "", "context", "Landroid/content/Context;", "openFeedParams", "Lcom/bytedance/android/livesdkapi/feed/model/OpenFeedParams;", "openFeedParamsString", "liveplugin-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        @JvmStatic
        public final void start(Context context, OpenFeedParams openFeedParams) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            l.d(context2, "context");
            l.d(openFeedParams, "openFeedParams");
            Intent intent = new Intent(context2, (Class<?>) DefaultFeedActivity.class);
            intent.putExtra(DefaultFeedActivity.FEED_PRAMS, GsonHelper.get().toJson(openFeedParams, (Type) ZeusTransformUtils.preCheckCast(OpenFeedParams.class, Type.class, "com.byted.broadcast.lite")));
            ZeusTransformUtils.startActivity(context2, intent, "com.byted.broadcast.lite");
        }

        @JvmStatic
        public final void start(Context context, String openFeedParamsString) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            l.d(context2, "context");
            l.d(openFeedParamsString, "openFeedParamsString");
            Intent intent = new Intent(context2, (Class<?>) DefaultFeedActivity.class);
            intent.putExtra(DefaultFeedActivity.FEED_PRAMS, openFeedParamsString);
            ZeusTransformUtils.startActivity(context2, intent, "com.byted.broadcast.lite");
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(ZeusTransformUtils.mapRes(R.layout.ttlive_activty_feed, "layout", "ttlive_activty_feed"));
        try {
            OpenFeedParams openFeedParams = (OpenFeedParams) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(getIntent().getStringExtra(FEED_PRAMS), OpenFeedParams.class), OpenFeedParams.class, "com.byted.broadcast.lite");
            l.b(openFeedParams, "feedParams");
            addFragment(false, openFeedParams);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final void addFragment(boolean replace, OpenFeedParams feedParams) {
        IOpenLiveListFactory openLiveListFactory;
        if (!replace) {
            try {
                this.lastFeedStyle = feedParams.getFeedStyle();
                this.lastFeedType = feedParams.getFeedType();
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        ILiveService liveService = TTLiveService.getLiveService();
        Fragment createLiveFragment = (liveService == null || (openLiveListFactory = liveService.getOpenLiveListFactory()) == null) ? null : openLiveListFactory.createLiveFragment(feedParams);
        if (createLiveFragment == null) {
            finish();
        }
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        l.b(beginTransaction, "supportFragmentManager.beginTransaction()");
        if (replace) {
            int mapRes = ZeusTransformUtils.mapRes(R.id.feed_container, "id", "feed_container");
            if (createLiveFragment == null) {
                l.a();
            }
            beginTransaction.replace(mapRes, createLiveFragment);
        } else {
            int mapRes2 = ZeusTransformUtils.mapRes(R.id.feed_container, "id", "feed_container");
            if (createLiveFragment == null) {
                l.a();
            }
            beginTransaction.add(mapRes2, createLiveFragment);
        }
        beginTransaction.commitAllowingStateLoss();
    }

    public void onSaveInstanceState(Bundle outState, PersistableBundle outPersistentState) {
        super.onSaveInstanceState(outState, outPersistentState);
    }

    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        String stringExtra = intent != null ? intent.getStringExtra(FEED_PRAMS) : null;
        if (stringExtra != null) {
            try {
                OpenFeedParams openFeedParams = (OpenFeedParams) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(stringExtra, OpenFeedParams.class), OpenFeedParams.class, "com.byted.broadcast.lite");
                if (openFeedParams.getFeedType() == this.lastFeedType && openFeedParams.getFeedStyle() == this.lastFeedStyle) {
                    return;
                }
                l.b(openFeedParams, "feedParams");
                addFragment(true, openFeedParams);
            } catch (Exception unused) {
            }
        }
    }
}
