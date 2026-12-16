package com.bytedance.android.livesdkapi.feed.model;

import android.os.Bundle;
import com.bytedance.android.live.base.api.ILiveBorderAnimControllerWrapper;
import com.bytedance.android.livesdkapi.feed.constant.FeedType;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: OpenFeedParams.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001:\u0001 Ba\b\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u001c\u0010\u0014R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u001d\u0010\u0014R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u001e\u0010\u0014R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u001f\u0010\u0014¨\u0006!"}, d2 = {"Lcom/bytedance/android/livesdkapi/feed/model/HorFollowListParams;", "", "feedType", "Lcom/bytedance/android/livesdkapi/feed/constant/FeedType;", "backgroundColor", "", "liveTagColor", "liveTagRadius", "liveTvNicknameColor", "liveUseNewStyle", "enterFromMerge", "", "avatarBorderAnimController", "Lcom/bytedance/android/live/base/api/ILiveBorderAnimControllerWrapper;", "bundle", "Landroid/os/Bundle;", "(Lcom/bytedance/android/livesdkapi/feed/constant/FeedType;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/bytedance/android/live/base/api/ILiveBorderAnimControllerWrapper;Landroid/os/Bundle;)V", "getAvatarBorderAnimController", "()Lcom/bytedance/android/live/base/api/ILiveBorderAnimControllerWrapper;", "getBackgroundColor", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBundle", "()Landroid/os/Bundle;", "getEnterFromMerge", "()Ljava/lang/String;", "getFeedType", "()Lcom/bytedance/android/livesdkapi/feed/constant/FeedType;", "getLiveTagColor", "getLiveTagRadius", "getLiveTvNicknameColor", "getLiveUseNewStyle", "Builder", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class HorFollowListParams {
    private final ILiveBorderAnimControllerWrapper avatarBorderAnimController;
    private final Integer backgroundColor;
    private final Bundle bundle;
    private final String enterFromMerge;
    private final FeedType feedType;
    private final Integer liveTagColor;
    private final Integer liveTagRadius;
    private final Integer liveTvNicknameColor;
    private final Integer liveUseNewStyle;

    private HorFollowListParams(FeedType feedType, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, String str, ILiveBorderAnimControllerWrapper iLiveBorderAnimControllerWrapper, Bundle bundle) {
        ILiveBorderAnimControllerWrapper iLiveBorderAnimControllerWrapper2 = (ILiveBorderAnimControllerWrapper) ZeusTransformUtils.wrapperContextForParams(iLiveBorderAnimControllerWrapper, ILiveBorderAnimControllerWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.feedType = feedType;
        this.backgroundColor = num;
        this.liveTagColor = num2;
        this.liveTagRadius = num3;
        this.liveTvNicknameColor = num4;
        this.liveUseNewStyle = num5;
        this.enterFromMerge = str;
        this.avatarBorderAnimController = iLiveBorderAnimControllerWrapper2;
        this.bundle = bundle;
    }

    public /* synthetic */ HorFollowListParams(FeedType feedType, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, String str, ILiveBorderAnimControllerWrapper iLiveBorderAnimControllerWrapper, Bundle bundle, g gVar) {
        this(feedType, num, num2, num3, num4, num5, str, (ILiveBorderAnimControllerWrapper) ZeusTransformUtils.wrapperContextForParams(iLiveBorderAnimControllerWrapper, ILiveBorderAnimControllerWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), bundle);
    }

    /* synthetic */ HorFollowListParams(FeedType feedType, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, String str, ILiveBorderAnimControllerWrapper iLiveBorderAnimControllerWrapper, Bundle bundle, int i, g gVar) {
        this((i & 1) != 0 ? FeedType.FOLLOW_FEED : feedType, num, num2, num3, num4, num5, str, (ILiveBorderAnimControllerWrapper) ZeusTransformUtils.wrapperContextForParams(iLiveBorderAnimControllerWrapper, ILiveBorderAnimControllerWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), bundle);
    }

    public final FeedType getFeedType() {
        return this.feedType;
    }

    public final Integer getBackgroundColor() {
        return this.backgroundColor;
    }

    public final Integer getLiveTagColor() {
        return this.liveTagColor;
    }

    public final Integer getLiveTagRadius() {
        return this.liveTagRadius;
    }

    public final Integer getLiveTvNicknameColor() {
        return this.liveTvNicknameColor;
    }

    public final Integer getLiveUseNewStyle() {
        return this.liveUseNewStyle;
    }

    public final String getEnterFromMerge() {
        return this.enterFromMerge;
    }

    public final ILiveBorderAnimControllerWrapper getAvatarBorderAnimController() {
        return this.avatarBorderAnimController;
    }

    public final Bundle getBundle() {
        return this.bundle;
    }

    /* compiled from: OpenFeedParams.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0013\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\tJ\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\tJ\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\tJ\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\tJ\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\tR\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR\u0012\u0010\u0010\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR\u0012\u0010\u0011\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR\u0012\u0010\u0012\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/livesdkapi/feed/model/HorFollowListParams$Builder;", "", "()V", "enterFromMerge", "", "(Ljava/lang/String;)V", "avatarBorderAnimController", "Lcom/bytedance/android/live/base/api/ILiveBorderAnimControllerWrapper;", "backgroundColor", "", "Ljava/lang/Integer;", "bundle", "Landroid/os/Bundle;", "feedType", "Lcom/bytedance/android/livesdkapi/feed/constant/FeedType;", "liveTagColor", "liveTagRadius", "liveTvNicknameColor", "liveUseNewStyle", "arguments", "animController", "color", "build", "Lcom/bytedance/android/livesdkapi/feed/model/HorFollowListParams;", "style", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Builder {
        private ILiveBorderAnimControllerWrapper avatarBorderAnimController;
        private Integer backgroundColor;
        private Bundle bundle;
        private String enterFromMerge;
        private FeedType feedType;
        private Integer liveTagColor;
        private Integer liveTagRadius;
        private Integer liveTvNicknameColor;
        private Integer liveUseNewStyle;

        public Builder() {
            this.feedType = FeedType.FOLLOW_FEED;
        }

        public Builder(String str) {
            l.d(str, "enterFromMerge");
            this.feedType = FeedType.FOLLOW_FEED;
            this.enterFromMerge = str;
        }

        public final Builder feedType(FeedType feedType) {
            l.d(feedType, "feedType");
            this.feedType = feedType;
            return this;
        }

        public final Builder backgroundColor(int color) {
            this.backgroundColor = Integer.valueOf(color);
            return this;
        }

        public final Builder liveTagColor(int color) {
            this.liveTagColor = Integer.valueOf(color);
            return this;
        }

        public final Builder liveTagRadius(int color) {
            this.liveTagRadius = Integer.valueOf(color);
            return this;
        }

        public final Builder liveTvNicknameColor(int color) {
            this.liveTvNicknameColor = Integer.valueOf(color);
            return this;
        }

        public final Builder liveUseNewStyle(int style) {
            this.liveUseNewStyle = Integer.valueOf(style);
            return this;
        }

        public final Builder avatarBorderAnimController(ILiveBorderAnimControllerWrapper animController) {
            ILiveBorderAnimControllerWrapper iLiveBorderAnimControllerWrapper = (ILiveBorderAnimControllerWrapper) ZeusTransformUtils.wrapperContextForParams(animController, ILiveBorderAnimControllerWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(iLiveBorderAnimControllerWrapper, "animController");
            this.avatarBorderAnimController = iLiveBorderAnimControllerWrapper;
            return this;
        }

        public final Builder arguments(Bundle bundle) {
            this.bundle = bundle;
            return this;
        }

        public final HorFollowListParams build() {
            return new HorFollowListParams(this.feedType, this.backgroundColor, this.liveTagColor, this.liveTagRadius, this.liveTvNicknameColor, this.liveUseNewStyle, this.enterFromMerge, this.avatarBorderAnimController, this.bundle, null);
        }
    }
}
