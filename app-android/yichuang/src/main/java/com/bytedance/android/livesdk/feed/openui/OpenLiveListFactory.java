package com.bytedance.android.livesdk.feed.openui;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.uikit.base.ConfigDistribution;
import com.bytedance.android.livesdk.feed.openui.manager.LiveListManager;
import com.bytedance.android.livesdk.feed.openui.view.HSLargeLiveCardView;
import com.bytedance.android.livesdk.feed.openui.view.HorizontalLiveListView;
import com.bytedance.android.livesdk.feed.openui.view.LiveListBlock;
import com.bytedance.android.livesdk.feed.openui.view.TTLargeLiveCardView;
import com.bytedance.android.livesdk.feed.squarefeed.OpenFeedFragment;
import com.bytedance.android.livesdk.feed.squarefeed.OpenRankFragment;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.feed.constant.CardStyle;
import com.bytedance.android.livesdkapi.feed.constant.FeedStyle;
import com.bytedance.android.livesdkapi.feed.constant.FeedType;
import com.bytedance.android.livesdkapi.feed.manager.ILiveListManager;
import com.bytedance.android.livesdkapi.feed.model.HorFollowListParams;
import com.bytedance.android.livesdkapi.feed.model.OpenFeedParams;
import com.bytedance.android.livesdkapi.feed.open.IOpenLiveListFactory;
import com.bytedance.android.livesdkapi.feed.ui.ILiveBlock;
import com.bytedance.android.livesdkapi.feed.ui.ILiveCardView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.m;

/* compiled from: OpenLiveListFactory.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0007\u001a\u00020\nH\u0016J\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\nH\u0016J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/feed/openui/OpenLiveListFactory;", "Lcom/bytedance/android/livesdkapi/feed/open/IOpenLiveListFactory;", "()V", "createHorizontalLiveBlock", "Lcom/bytedance/android/livesdkapi/feed/ui/ILiveBlock;", "context", "Landroid/content/Context;", "params", "Lcom/bytedance/android/livesdkapi/feed/model/HorFollowListParams;", "createLiveBlock", "Lcom/bytedance/android/livesdkapi/feed/model/OpenFeedParams;", "createLiveCardManager", "Lcom/bytedance/android/livesdkapi/feed/manager/ILiveListManager;", "createLiveFragment", "Landroidx/fragment/app/Fragment;", "createSingleLiveCard", "Lcom/bytedance/android/livesdkapi/feed/ui/ILiveCardView;", "mapToEnterFromMerge", "", "feedType", "Lcom/bytedance/android/livesdkapi/feed/constant/FeedType;", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.openui.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class OpenLiveListFactory implements IOpenLiveListFactory {
    public static final OpenLiveListFactory a = new OpenLiveListFactory();

    private OpenLiveListFactory() {
    }

    public Fragment createLiveFragment(OpenFeedParams params) {
        l.d(params, "params");
        FeedStyle feedStyle = params.getFeedStyle();
        if (feedStyle != null) {
            int i = e.b[feedStyle.ordinal()];
            if (i == 1) {
                if (ConfigDistribution.a.d()) {
                    return (Fragment) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.feed.squarefeed.d.a(params), Fragment.class, "com.byted.broadcast.lite");
                }
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new m("暂未支持"), Throwable.class, "com.byted.broadcast.lite"));
            }
            if (i == 2) {
                if (ConfigDistribution.a.f()) {
                    return (Fragment) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.feed.squarefeed.d.a(params), Fragment.class, "com.byted.broadcast.lite");
                }
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new m("暂未支持"), Throwable.class, "com.byted.broadcast.lite"));
            }
            if (i == 3) {
                if (ConfigDistribution.a.g()) {
                    return (Fragment) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.feed.squarefeed.d.a(params), Fragment.class, "com.byted.broadcast.lite");
                }
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new m("暂未支持"), Throwable.class, "com.byted.broadcast.lite"));
            }
            if (i == 4) {
                if (ConfigDistribution.a.e()) {
                    return OpenFeedFragment.a.a(params);
                }
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new m("暂未支持"), Throwable.class, "com.byted.broadcast.lite"));
            }
            if (i == 5) {
                if (ConfigDistribution.a.i()) {
                    if (params.getFeedType() == FeedType.HOT_FEED) {
                        return OpenRankFragment.a.a(params);
                    }
                    return OpenFeedFragment.a.a(params);
                }
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new m("暂未支持"), Throwable.class, "com.byted.broadcast.lite"));
            }
        }
        return null;
    }

    public ILiveBlock createLiveBlock(Context context, OpenFeedParams params) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(params, "params");
        if (params.getFeedStyle() != FeedStyle.DOUBLE_LIST_D) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("feedStyle参数配置错误，仅支持FeedStyle.DOUBLE_LIST_D"), Throwable.class, "com.byted.broadcast.lite"));
        }
        if (ConfigDistribution.a.f()) {
            return (ILiveBlock) ZeusTransformUtils.preCheckCast(new LiveListBlock(params, context2, null, 0, 12, null), ILiveBlock.class, "com.byted.broadcast.lite");
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new m("暂未支持"), Throwable.class, "com.byted.broadcast.lite"));
    }

    public ILiveListManager createLiveCardManager(Context context) {
        l.d((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "context");
        return (ILiveListManager) ZeusTransformUtils.preCheckCast(LiveListManager.a, ILiveListManager.class, "com.byted.broadcast.lite");
    }

    public ILiveCardView createSingleLiveCard(Context context, OpenFeedParams params) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(params, "params");
        CardStyle cardStyle = params.getCardStyle();
        if (cardStyle != null) {
            int i = e.c[cardStyle.ordinal()];
            if (i == 1) {
                if (ConfigDistribution.a.a()) {
                    return (ILiveCardView) ZeusTransformUtils.preCheckCast(new HSLargeLiveCardView(context2, null, 0), ILiveCardView.class, "com.byted.broadcast.lite");
                }
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new m("暂未支持"), Throwable.class, "com.byted.broadcast.lite"));
            }
            if (i == 2) {
                if (ConfigDistribution.a.b()) {
                    return (ILiveCardView) ZeusTransformUtils.preCheckCast(new TTLargeLiveCardView(context2, null, 0), ILiveCardView.class, "com.byted.broadcast.lite");
                }
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new m("暂未支持"), Throwable.class, "com.byted.broadcast.lite"));
            }
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new m("暂未支持"), Throwable.class, "com.byted.broadcast.lite"));
    }

    public ILiveBlock createHorizontalLiveBlock(Context context, HorFollowListParams params) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(params, "params");
        if (ConfigDistribution.a.h()) {
            return (ILiveBlock) ZeusTransformUtils.preCheckCast(new HorizontalLiveListView(params, context2, null, 0, 12, null), ILiveBlock.class, "com.byted.broadcast.lite");
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new m("暂未支持"), Throwable.class, "com.byted.broadcast.lite"));
    }
}
