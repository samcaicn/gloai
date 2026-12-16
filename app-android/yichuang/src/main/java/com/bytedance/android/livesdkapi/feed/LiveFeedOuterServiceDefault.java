package com.bytedance.android.livesdkapi.feed;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveFeedOuterServiceDefault.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0016J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0016J\n\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0016J\n\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\u0015\u001a\u00020\u000eH\u0016J\u001c\u0010\u0016\u001a\u00020\u000e2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0018H\u0016J\u0012\u0010\u0019\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\u001a\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\u001b\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\u001c\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004H\u0016J\u001c\u0010\u001d\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016¨\u0006 "}, d2 = {"Lcom/bytedance/android/livesdkapi/feed/LiveFeedOuterServiceDefault;", "Lcom/bytedance/android/livesdkapi/feed/ILiveFeedOuterService;", "()V", "appContext", "Landroid/content/Context;", "createChannelFragment", "Landroidx/fragment/app/Fragment;", Api.COL_CAT, "", "createDrawerFeedFragment", "createLiveFeedFragment", "currentLocale", "Ljava/util/Locale;", "delayInit", "", "feedProtoInit", "feedUrlService", "Lcom/bytedance/android/live/base/IService;", "hasShowFlowRemindInOneMonth", "", "context", "init", "putCommonParams", "liveCommonParams", "", "setAppContext", "showRecordPublishChannelDot", "updateFlowRemind", "updateRecordPublishChannel", "updateSettings", "settings", "Lcom/google/gson/JsonObject;", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LiveFeedOuterServiceDefault implements ILiveFeedOuterService {
    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public Context appContext() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public Fragment createChannelFragment(String category) {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public Fragment createDrawerFeedFragment() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public Fragment createLiveFeedFragment() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public Locale currentLocale() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public void delayInit() {
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public void feedProtoInit() {
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public IService feedUrlService() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public boolean hasShowFlowRemindInOneMonth(Context context) {
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public void init() {
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public void putCommonParams(Map<String, String> liveCommonParams) {
        l.d((Map) ZeusTransformUtils.wrapperContextForParams(liveCommonParams, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "liveCommonParams");
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public void setAppContext(Context appContext) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public boolean showRecordPublishChannelDot(Context context) {
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public void updateFlowRemind(Context context) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public void updateRecordPublishChannel(Context context) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public void updateSettings(Context context, JsonObject settings) {
    }
}
