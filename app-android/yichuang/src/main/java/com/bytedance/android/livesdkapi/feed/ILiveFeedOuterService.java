package com.bytedance.android.livesdkapi.feed;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.IService;
import com.bytedance.applog.server.Api;
import com.google.gson.JsonObject;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: ILiveFeedOuterService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\n\u0010\b\u001a\u0004\u0018\u00010\u0005H&J\n\u0010\t\u001a\u0004\u0018\u00010\u0005H&J\n\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\rH&J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0001H&J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u0013\u001a\u00020\rH&J\u001c\u0010\u0014\u001a\u00020\r2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0016H&J\u0012\u0010\u0017\u001a\u00020\r2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010\u0018\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010\u0019\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010\u001a\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H&J\u001c\u0010\u001b\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH&¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/livesdkapi/feed/ILiveFeedOuterService;", "Lcom/bytedance/android/live/base/IService;", "appContext", "Landroid/content/Context;", "createChannelFragment", "Landroidx/fragment/app/Fragment;", Api.COL_CAT, "", "createDrawerFeedFragment", "createLiveFeedFragment", "currentLocale", "Ljava/util/Locale;", "delayInit", "", "feedProtoInit", "feedUrlService", "hasShowFlowRemindInOneMonth", "", "context", "init", "putCommonParams", "liveCommonParams", "", "setAppContext", "showRecordPublishChannelDot", "updateFlowRemind", "updateRecordPublishChannel", "updateSettings", "settings", "Lcom/google/gson/JsonObject;", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILiveFeedOuterService extends IService {
    Context appContext();

    Fragment createChannelFragment(String category);

    Fragment createDrawerFeedFragment();

    Fragment createLiveFeedFragment();

    Locale currentLocale();

    void delayInit();

    void feedProtoInit();

    IService feedUrlService();

    boolean hasShowFlowRemindInOneMonth(Context context);

    void init();

    void putCommonParams(Map<String, String> liveCommonParams);

    void setAppContext(Context appContext);

    boolean showRecordPublishChannelDot(Context context);

    void updateFlowRemind(Context context);

    void updateRecordPublishChannel(Context context);

    void updateSettings(Context context, JsonObject settings);
}
