package com.bytedance.android.livesdkapi.feed.model;

import android.graphics.drawable.Drawable;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.feed.constant.CardStyle;
import com.bytedance.android.livesdkapi.feed.constant.FeedStyle;
import com.bytedance.android.livesdkapi.feed.constant.FeedType;
import com.bytedance.android.livesdkapi.feed.constant.OpenFeedConstantKt;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: OpenFeedParams.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b)\u0018\u00002\u00020\u0001:\u0004?@ABBñ\u0001\b\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u001eR\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0016\u0010\u0012\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0016\u0010\u0011\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010(R\u0016\u0010\u0015\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010(R\u001a\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010-\u001a\u0004\b+\u0010,R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010(R\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010-\u001a\u0004\b/\u0010,R\u0016\u0010\u0010\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010(R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0016\u0010\u0016\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0016\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u00104R\u0016\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00104R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010%R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010!\u001a\u0004\b<\u0010 R\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010!\u001a\u0004\b=\u0010 R\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010-\u001a\u0004\b>\u0010,¨\u0006C"}, d2 = {"Lcom/bytedance/android/livesdkapi/feed/model/OpenFeedParams;", "", "feedType", "Lcom/bytedance/android/livesdkapi/feed/constant/FeedType;", "feedStyle", "Lcom/bytedance/android/livesdkapi/feed/constant/FeedStyle;", "enableFeedTitle", "", "feedTitle", "", "enableFeedBackIcon", "feedBackIcon", "Landroid/graphics/drawable/Drawable;", "feedItemDecorationVertical", "", "feedItemDecorationHorizontal", "enableOperationLabel", "enableContentLabel", "enableCategoryLabel", "liveTagColor", "liveTagRadius", "enableCoverAvatar", "feedCardCornerRadius", "supportFollowListInFeed", "enableMoreLiveEntry", "cardStyle", "Lcom/bytedance/android/livesdkapi/feed/constant/CardStyle;", "cardCount", "channelName", "drawerPage", "(Lcom/bytedance/android/livesdkapi/feed/constant/FeedType;Lcom/bytedance/android/livesdkapi/feed/constant/FeedStyle;ZLjava/lang/String;Ljava/lang/Boolean;Landroid/graphics/drawable/Drawable;IIZZZLjava/lang/Integer;Ljava/lang/Integer;ZILjava/lang/Boolean;Ljava/lang/Boolean;Lcom/bytedance/android/livesdkapi/feed/constant/CardStyle;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getCardCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCardStyle", "()Lcom/bytedance/android/livesdkapi/feed/constant/CardStyle;", "getChannelName", "()Ljava/lang/String;", "getDrawerPage", "getEnableCategoryLabel", "()Z", "getEnableContentLabel", "getEnableCoverAvatar", "getEnableFeedBackIcon", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getEnableFeedTitle", "getEnableMoreLiveEntry", "getEnableOperationLabel", "getFeedBackIcon", "()Landroid/graphics/drawable/Drawable;", "getFeedCardCornerRadius", "()I", "getFeedItemDecorationHorizontal", "getFeedItemDecorationVertical", "getFeedStyle", "()Lcom/bytedance/android/livesdkapi/feed/constant/FeedStyle;", "getFeedTitle", "getFeedType", "()Lcom/bytedance/android/livesdkapi/feed/constant/FeedType;", "getLiveTagColor", "getLiveTagRadius", "getSupportFollowListInFeed", "BlockParamsBuilder", "Builder", "CardParamsBuilder", "FeedBuilder", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class OpenFeedParams {

    @SerializedName("card_count")
    private final Integer cardCount;

    @SerializedName("card_style")
    private final CardStyle cardStyle;

    @SerializedName(OpenFeedConstantKt.KEY_CHANNEL_NAME)
    private final String channelName;

    @SerializedName("drawer_page")
    private final String drawerPage;

    @SerializedName("enable_category_label")
    private final boolean enableCategoryLabel;

    @SerializedName("enable_content_label")
    private final boolean enableContentLabel;

    @SerializedName("enable_cover_avatar")
    private final boolean enableCoverAvatar;

    @SerializedName("enable_feed_back_icon")
    private final Boolean enableFeedBackIcon;

    @SerializedName("enable_feed_title")
    private final boolean enableFeedTitle;

    @SerializedName("enable_more_live_entry")
    private final Boolean enableMoreLiveEntry;

    @SerializedName("enable_operation_label")
    private final boolean enableOperationLabel;

    @SerializedName("feed_back_icon")
    private final Drawable feedBackIcon;

    @SerializedName("feed_card_corner_radius")
    private final int feedCardCornerRadius;

    @SerializedName("feed_ite_decoration_horizontal")
    private final int feedItemDecorationHorizontal;

    @SerializedName("feed_item_decoration_vertical")
    private final int feedItemDecorationVertical;

    @SerializedName("feed_style")
    private final FeedStyle feedStyle;

    @SerializedName("feed_title")
    private final String feedTitle;

    @SerializedName("feed_type")
    private final FeedType feedType;

    @SerializedName("live_tag_color")
    private final Integer liveTagColor;

    @SerializedName("live_tag_radius")
    private final Integer liveTagRadius;

    @SerializedName("support_follow_list_in_feed")
    private final Boolean supportFollowListInFeed;

    /* compiled from: OpenFeedParams.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdkapi/feed/model/OpenFeedParams$CardParamsBuilder;", "", "()V", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class CardParamsBuilder {
    }

    private OpenFeedParams(FeedType feedType, FeedStyle feedStyle, boolean z, String str, Boolean bool, Drawable drawable, int i, int i2, boolean z2, boolean z3, boolean z4, Integer num, Integer num2, boolean z5, int i3, Boolean bool2, Boolean bool3, CardStyle cardStyle, Integer num3, String str2, String str3) {
        this.feedType = feedType;
        this.feedStyle = feedStyle;
        this.enableFeedTitle = z;
        this.feedTitle = str;
        this.enableFeedBackIcon = bool;
        this.feedBackIcon = drawable;
        this.feedItemDecorationVertical = i;
        this.feedItemDecorationHorizontal = i2;
        this.enableOperationLabel = z2;
        this.enableContentLabel = z3;
        this.enableCategoryLabel = z4;
        this.liveTagColor = num;
        this.liveTagRadius = num2;
        this.enableCoverAvatar = z5;
        this.feedCardCornerRadius = i3;
        this.supportFollowListInFeed = bool2;
        this.enableMoreLiveEntry = bool3;
        this.cardStyle = cardStyle;
        this.cardCount = num3;
        this.channelName = str2;
        this.drawerPage = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    /* synthetic */ OpenFeedParams(com.bytedance.android.livesdkapi.feed.constant.FeedType r24, com.bytedance.android.livesdkapi.feed.constant.FeedStyle r25, boolean r26, java.lang.String r27, java.lang.Boolean r28, android.graphics.drawable.Drawable r29, int r30, int r31, boolean r32, boolean r33, boolean r34, java.lang.Integer r35, java.lang.Integer r36, boolean r37, int r38, java.lang.Boolean r39, java.lang.Boolean r40, com.bytedance.android.livesdkapi.feed.constant.CardStyle r41, java.lang.Integer r42, java.lang.String r43, java.lang.String r44, int r45, kotlin.jvm.internal.g r46) {
        /*
            Method dump skipped, instructions count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdkapi.feed.model.OpenFeedParams.<init>(com.bytedance.android.livesdkapi.feed.constant.FeedType, com.bytedance.android.livesdkapi.feed.constant.FeedStyle, boolean, java.lang.String, java.lang.Boolean, android.graphics.drawable.Drawable, int, int, boolean, boolean, boolean, java.lang.Integer, java.lang.Integer, boolean, int, java.lang.Boolean, java.lang.Boolean, com.bytedance.android.livesdkapi.feed.constant.CardStyle, java.lang.Integer, java.lang.String, java.lang.String, int, kotlin.jvm.internal.g):void");
    }

    public final FeedType getFeedType() {
        return this.feedType;
    }

    public final FeedStyle getFeedStyle() {
        return this.feedStyle;
    }

    public final boolean getEnableFeedTitle() {
        return this.enableFeedTitle;
    }

    public final String getFeedTitle() {
        return this.feedTitle;
    }

    public final Boolean getEnableFeedBackIcon() {
        return this.enableFeedBackIcon;
    }

    public final Drawable getFeedBackIcon() {
        return this.feedBackIcon;
    }

    public final int getFeedItemDecorationVertical() {
        return this.feedItemDecorationVertical;
    }

    public final int getFeedItemDecorationHorizontal() {
        return this.feedItemDecorationHorizontal;
    }

    public final boolean getEnableOperationLabel() {
        return this.enableOperationLabel;
    }

    public final boolean getEnableContentLabel() {
        return this.enableContentLabel;
    }

    public final boolean getEnableCategoryLabel() {
        return this.enableCategoryLabel;
    }

    public final Integer getLiveTagColor() {
        return this.liveTagColor;
    }

    public final Integer getLiveTagRadius() {
        return this.liveTagRadius;
    }

    public final boolean getEnableCoverAvatar() {
        return this.enableCoverAvatar;
    }

    public final int getFeedCardCornerRadius() {
        return this.feedCardCornerRadius;
    }

    public final Boolean getSupportFollowListInFeed() {
        return this.supportFollowListInFeed;
    }

    public final Boolean getEnableMoreLiveEntry() {
        return this.enableMoreLiveEntry;
    }

    public final CardStyle getCardStyle() {
        return this.cardStyle;
    }

    public final Integer getCardCount() {
        return this.cardCount;
    }

    public final String getChannelName() {
        return this.channelName;
    }

    public final String getDrawerPage() {
        return this.drawerPage;
    }

    /* compiled from: OpenFeedParams.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u001f\u001a\u00020 J\u000e\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\u0006J\u000e\u0010#\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010$\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\fJ\u000e\u0010'\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\fJ\u000e\u0010(\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\fJ\u000e\u0010)\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\fJ\u000e\u0010*\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\fJ\u000e\u0010+\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\fJ\u000e\u0010,\u001a\u00020\u00002\u0006\u0010-\u001a\u00020\u0014J\u000e\u0010.\u001a\u00020\u00002\u0006\u0010/\u001a\u00020\u0006J\u000e\u00100\u001a\u00020\u00002\u0006\u00101\u001a\u00020\nJ\u000e\u00102\u001a\u00020\u00002\u0006\u00103\u001a\u00020\u0006J\u000e\u00104\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0006J\u000e\u00105\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u0006J\u000e\u00106\u001a\u00020\u00002\u0006\u00103\u001a\u00020\u0006J\u000e\u0010\u001e\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\fR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001cR\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001cR\u000e\u0010\u001e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/bytedance/android/livesdkapi/feed/model/OpenFeedParams$Builder;", "", "feedType", "Lcom/bytedance/android/livesdkapi/feed/constant/FeedType;", "(Lcom/bytedance/android/livesdkapi/feed/constant/FeedType;)V", "cardCount", "", "cardStyle", "Lcom/bytedance/android/livesdkapi/feed/constant/CardStyle;", "channelName", "", "enableCategoryLabel", "", "enableContentLabel", "enableCoverAvatar", "enableFeedBackIcon", "enableFeedTitle", "enableMoreLiveEntry", "enableOperationLabel", "feedBackIcon", "Landroid/graphics/drawable/Drawable;", "feedCardCornerRadius", "feedItemDecorationHorizontal", "feedItemDecorationVertical", "feedStyle", "Lcom/bytedance/android/livesdkapi/feed/constant/FeedStyle;", "feedTitle", "liveTagColor", "Ljava/lang/Integer;", "liveTagRadius", "supportFollowListInFeed", "build", "Lcom/bytedance/android/livesdkapi/feed/model/OpenFeedParams;", "setCardCount", "count", "setCardStyle", "setChannelName", "setEnableCategoryLabel", "enable", "setEnableContentLabel", "setEnableCoverAvatar", "setEnableFeedBackIcon", "setEnableFeedTitle", "setEnableOperationLabel", "setFeedBackIcon", "icon", "setFeedCardCornerRadius", "radius", "setFeedTitle", AppConstants.BUNDLE_TITLE, "setHorizontalFeedItemDecoration", "itemDecorationPx", "setLiveTagColor", "setLiveTagRadius", "setVerticalFeedItemDecoration", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Builder {
        private int cardCount;
        private CardStyle cardStyle;
        private String channelName;
        private boolean enableCategoryLabel;
        private boolean enableContentLabel;
        private boolean enableCoverAvatar;
        private boolean enableFeedBackIcon;
        private boolean enableFeedTitle;
        private boolean enableMoreLiveEntry;
        private boolean enableOperationLabel;
        private Drawable feedBackIcon;
        private int feedCardCornerRadius;
        private int feedItemDecorationHorizontal;
        private int feedItemDecorationVertical;
        private FeedStyle feedStyle;
        private String feedTitle;
        private final FeedType feedType;
        private Integer liveTagColor;
        private Integer liveTagRadius;
        private boolean supportFollowListInFeed;

        public Builder(FeedType feedType) {
            l.d(feedType, "feedType");
            this.feedType = feedType;
            this.enableOperationLabel = true;
            this.enableContentLabel = true;
            this.enableCategoryLabel = true;
            this.enableCoverAvatar = true;
            this.feedCardCornerRadius = -1;
        }

        public final Builder feedStyle(FeedStyle feedStyle) {
            l.d(feedStyle, "feedStyle");
            this.feedStyle = feedStyle;
            return this;
        }

        public final Builder supportFollowListInFeed(boolean enable) {
            this.supportFollowListInFeed = enable;
            return this;
        }

        public final Builder setEnableFeedTitle(boolean enable) {
            this.enableFeedTitle = enable;
            return this;
        }

        public final Builder setFeedTitle(String title) {
            l.d(title, AppConstants.BUNDLE_TITLE);
            this.feedTitle = title;
            return this;
        }

        public final Builder setEnableFeedBackIcon(boolean enable) {
            this.enableFeedBackIcon = enable;
            return this;
        }

        public final Builder setFeedBackIcon(Drawable icon) {
            l.d(icon, "icon");
            this.feedBackIcon = icon;
            return this;
        }

        public final Builder setVerticalFeedItemDecoration(int itemDecorationPx) {
            this.feedItemDecorationVertical = itemDecorationPx;
            return this;
        }

        public final Builder setHorizontalFeedItemDecoration(int itemDecorationPx) {
            this.feedItemDecorationHorizontal = itemDecorationPx;
            return this;
        }

        public final Builder setCardStyle(CardStyle cardStyle) {
            l.d(cardStyle, "cardStyle");
            this.cardStyle = cardStyle;
            return this;
        }

        public final Builder setCardCount(int count) {
            this.cardCount = count;
            return this;
        }

        public final Builder setEnableOperationLabel(boolean enable) {
            this.enableOperationLabel = enable;
            return this;
        }

        public final Builder setEnableContentLabel(boolean enable) {
            this.enableContentLabel = enable;
            return this;
        }

        public final Builder setEnableCategoryLabel(boolean enable) {
            this.enableCategoryLabel = enable;
            return this;
        }

        public final Builder setFeedCardCornerRadius(int radius) {
            this.feedCardCornerRadius = radius;
            return this;
        }

        public final Builder setEnableCoverAvatar(boolean enable) {
            this.enableCoverAvatar = enable;
            return this;
        }

        public final Builder setChannelName(String channelName) {
            l.d(channelName, "channelName");
            this.channelName = channelName;
            return this;
        }

        public final Builder setLiveTagColor(int liveTagColor) {
            this.liveTagColor = Integer.valueOf(liveTagColor);
            return this;
        }

        public final Builder setLiveTagRadius(int liveTagRadius) {
            this.liveTagRadius = Integer.valueOf(liveTagRadius);
            return this;
        }

        public final OpenFeedParams build() {
            FeedType feedType = this.feedType;
            FeedStyle feedStyle = this.feedStyle;
            boolean z = this.enableFeedTitle;
            String str = this.feedTitle;
            Boolean valueOf = Boolean.valueOf(this.enableFeedBackIcon);
            boolean z2 = this.enableCategoryLabel;
            boolean z3 = this.enableCoverAvatar;
            int i = this.feedCardCornerRadius;
            Boolean valueOf2 = Boolean.valueOf(this.supportFollowListInFeed);
            Boolean valueOf3 = Boolean.valueOf(this.enableMoreLiveEntry);
            CardStyle cardStyle = this.cardStyle;
            Integer num = this.liveTagRadius;
            Integer num2 = this.liveTagColor;
            String str2 = this.channelName;
            return new OpenFeedParams(feedType, feedStyle, z, str, valueOf, null, 0, 0, false, false, z2, num2, num, z3, i, valueOf2, valueOf3, cardStyle, Integer.valueOf(this.cardCount), str2, null, 1049568, null);
        }
    }

    /* compiled from: OpenFeedParams.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\bJ\u000e\u0010!\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\bJ\u000e\u0010\"\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\bJ\u000e\u0010#\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\bJ\u000e\u0010$\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\bJ\u000e\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u000eJ\u000e\u0010'\u001a\u00020\u00002\u0006\u0010(\u001a\u00020\u0010J\u000e\u0010)\u001a\u00020\u00002\u0006\u0010*\u001a\u00020\u0006J\u000e\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u0010J\u000e\u0010-\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0010J\u000e\u0010.\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0010J\u000e\u0010/\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u0010J\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\bR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0019R\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0019R\u000e\u0010\u001b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/bytedance/android/livesdkapi/feed/model/OpenFeedParams$FeedBuilder;", "", "feedType", "Lcom/bytedance/android/livesdkapi/feed/constant/FeedType;", "(Lcom/bytedance/android/livesdkapi/feed/constant/FeedType;)V", "channelName", "", "enableCategoryLabel", "", "enableContentLabel", "enableFeedBackIcon", "enableFeedTitle", "enableOperationLabel", "feedBackIcon", "Landroid/graphics/drawable/Drawable;", "feedCardCornerRadius", "", "feedItemDecorationHorizontal", "feedItemDecorationVertical", "feedStyle", "Lcom/bytedance/android/livesdkapi/feed/constant/FeedStyle;", "feedTitle", "getFeedType", "()Lcom/bytedance/android/livesdkapi/feed/constant/FeedType;", "liveTagColor", "Ljava/lang/Integer;", "liveTagRadius", "supportFollowListInFeed", "build", "Lcom/bytedance/android/livesdkapi/feed/model/OpenFeedParams;", "setChannelName", "setEnableCategoryLabel", "enable", "setEnableContentLabel", "setEnableFeedBackIcon", "setEnableFeedTitle", "setEnableOperationLabel", "setFeedBackIcon", "icon", "setFeedCardCornerRadius", "radius", "setFeedTitle", AppConstants.BUNDLE_TITLE, "setHorizontalFeedItemDecoration", "itemDecorationPx", "setLiveTagColor", "setLiveTagRadius", "setVerticalFeedItemDecoration", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class FeedBuilder {
        private String channelName;
        private boolean enableCategoryLabel;
        private boolean enableContentLabel;
        private boolean enableFeedBackIcon;
        private boolean enableFeedTitle;
        private boolean enableOperationLabel;
        private Drawable feedBackIcon;
        private int feedCardCornerRadius;
        private int feedItemDecorationHorizontal;
        private int feedItemDecorationVertical;
        private FeedStyle feedStyle;
        private String feedTitle;
        private final FeedType feedType;
        private Integer liveTagColor;
        private Integer liveTagRadius;
        private boolean supportFollowListInFeed;

        public FeedBuilder(FeedType feedType) {
            l.d(feedType, "feedType");
            this.feedType = feedType;
            this.enableOperationLabel = true;
            this.enableContentLabel = true;
            this.enableCategoryLabel = true;
            this.feedCardCornerRadius = -1;
        }

        public final FeedType getFeedType() {
            return this.feedType;
        }

        public final FeedBuilder feedStyle(FeedStyle feedStyle) {
            l.d(feedStyle, "feedStyle");
            this.feedStyle = feedStyle;
            return this;
        }

        public final FeedBuilder supportFollowListInFeed(boolean enable) {
            this.supportFollowListInFeed = enable;
            return this;
        }

        public final FeedBuilder setEnableFeedTitle(boolean enable) {
            this.enableFeedTitle = enable;
            return this;
        }

        public final FeedBuilder setFeedTitle(String title) {
            l.d(title, AppConstants.BUNDLE_TITLE);
            this.feedTitle = title;
            return this;
        }

        public final FeedBuilder setEnableFeedBackIcon(boolean enable) {
            this.enableFeedBackIcon = enable;
            return this;
        }

        public final FeedBuilder setFeedBackIcon(Drawable icon) {
            l.d(icon, "icon");
            this.feedBackIcon = icon;
            return this;
        }

        public final FeedBuilder setVerticalFeedItemDecoration(int itemDecorationPx) {
            this.feedItemDecorationVertical = itemDecorationPx;
            return this;
        }

        public final FeedBuilder setHorizontalFeedItemDecoration(int itemDecorationPx) {
            this.feedItemDecorationHorizontal = itemDecorationPx;
            return this;
        }

        public final FeedBuilder setEnableOperationLabel(boolean enable) {
            this.enableOperationLabel = enable;
            return this;
        }

        public final FeedBuilder setEnableContentLabel(boolean enable) {
            this.enableContentLabel = enable;
            return this;
        }

        public final FeedBuilder setEnableCategoryLabel(boolean enable) {
            this.enableCategoryLabel = enable;
            return this;
        }

        public final FeedBuilder setFeedCardCornerRadius(int radius) {
            this.feedCardCornerRadius = radius;
            return this;
        }

        public final FeedBuilder setLiveTagColor(int liveTagColor) {
            this.liveTagColor = Integer.valueOf(liveTagColor);
            return this;
        }

        public final FeedBuilder setLiveTagRadius(int liveTagRadius) {
            this.liveTagRadius = Integer.valueOf(liveTagRadius);
            return this;
        }

        public final FeedBuilder setChannelName(String channelName) {
            l.d(channelName, "channelName");
            this.channelName = channelName;
            return this;
        }

        public final OpenFeedParams build() {
            return new OpenFeedParams(this.feedType, this.feedStyle, this.enableFeedTitle, this.feedTitle, Boolean.valueOf(this.enableFeedBackIcon), this.feedBackIcon, this.feedItemDecorationVertical, this.feedItemDecorationHorizontal, this.enableOperationLabel, this.enableContentLabel, this.enableCategoryLabel, this.liveTagColor, this.liveTagRadius, false, this.feedCardCornerRadius, null, null, null, null, this.channelName, null, 1548288, null);
        }
    }

    /* compiled from: OpenFeedParams.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0004J\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdkapi/feed/model/OpenFeedParams$BlockParamsBuilder;", "", "()V", "enableMoreLiveEntry", "", "feedStyle", "Lcom/bytedance/android/livesdkapi/feed/constant/FeedStyle;", "feedTitle", "", "build", "Lcom/bytedance/android/livesdkapi/feed/model/OpenFeedParams;", "setEnableMoreLiveEntry", "enable", "setFeedTitle", AppConstants.BUNDLE_TITLE, "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class BlockParamsBuilder {
        private boolean enableMoreLiveEntry;
        private FeedStyle feedStyle = FeedStyle.DOUBLE_LIST_D;
        private String feedTitle;

        public final BlockParamsBuilder setEnableMoreLiveEntry(boolean enable) {
            this.enableMoreLiveEntry = enable;
            return this;
        }

        public final BlockParamsBuilder feedStyle(FeedStyle feedStyle) {
            l.d(feedStyle, "feedStyle");
            this.feedStyle = feedStyle;
            return this;
        }

        public final BlockParamsBuilder setFeedTitle(String title) {
            l.d(title, AppConstants.BUNDLE_TITLE);
            this.feedTitle = title;
            return this;
        }

        public final OpenFeedParams build() {
            return new OpenFeedParams(null, this.feedStyle, true, this.feedTitle, null, null, 0, 0, false, false, false, null, null, false, 0, null, Boolean.valueOf(this.enableMoreLiveEntry), null, null, null, "homepage_hot_more", 983025, null);
        }
    }
}
