package com.bytedance.android.livesdk.gift.middleware.config;

import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.gift.platform.business.config.DefaultConfigFactory;
import com.bytedance.android.livesdk.gift.platform.business.config.DiamondConfig;
import com.bytedance.android.livesdk.gift.platform.business.config.DouyinGiftDialogUIStrategy;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigStore;
import com.bytedance.android.livesdk.gift.platform.business.config.IGiftCoreStrategy;
import com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogStrategy;
import com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogUIStrategy;
import com.bytedance.android.livesdk.gift.platform.business.config.IGiftPlayerStrategy;
import com.bytedance.android.livesdk.gift.platform.business.config.IGiftStrategy;
import com.bytedance.android.livesdk.gift.platform.core.strategy.DouyinGiftUIStrategy;
import com.bytedance.android.livesdk.gift.platform.core.strategy.c;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.model.VCDCoinBean;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DouyinConfigFactory.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/gift/middleware/config/DouyinConfigFactory;", "Lcom/bytedance/android/livesdk/gift/platform/business/config/DefaultConfigFactory;", "()V", "create", "Lcom/bytedance/android/livesdk/gift/platform/business/config/GiftConfigStore;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.middleware.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class DouyinConfigFactory extends DefaultConfigFactory {
    @Override // com.bytedance.android.livesdk.gift.platform.business.config.DefaultConfigFactory, com.bytedance.android.livesdk.gift.platform.business.config.IGiftConfigFactory
    public GiftConfigStore a() {
        GiftConfigStore a = super.a();
        GiftConfigKey giftConfigKey = GiftConfigKey.KEY_GIFT_DIALOG_DIAMOND;
        SettingKey<VCDCoinBean> settingKey = LiveSettingKeys.LIVE_VCD_COIN_BEAN;
        l.b(settingKey, "LiveSettingKeys.LIVE_VCD_COIN_BEAN");
        Object value = settingKey.getValue();
        l.b(value, "LiveSettingKeys.LIVE_VCD_COIN_BEAN.value");
        GiftConfigStore a2 = a.a(giftConfigKey, (GiftConfigKey) new DiamondConfig(2, 0, ((VCDCoinBean) ZeusTransformUtils.preCheckCast(value, VCDCoinBean.class, "com.byted.broadcast.lite")).getCoinImageModel(), "抖币", "抖币", null, 32, null)).a(GiftConfigKey.KEY_GIFT_DIALOG_ITEM_HEIGHT_DIP, (GiftConfigKey) 110).a(GiftConfigKey.KEY_GIFT_DIALOG_ENABLE_HONOR_LEVEL, (GiftConfigKey) true).a(GiftConfigKey.KEY_GIFT_DIALOG_DEFAULT_TOP_TEXT, (GiftConfigKey) Integer.valueOf(ZeusTransformUtils.mapRes(R.string.ttlive_gift_top_bar_not_login, "string", "ttlive_gift_top_bar_not_login"))).a(GiftConfigKey.KEY_GIFT_DIALOG_SEND_GIFT_FANS_CLUB_PRE_CHECK, (GiftConfigKey) true).a(GiftConfigKey.KEY_VIDEO_GIFT_ENABLE_TRAY_BG_EFFECT, (GiftConfigKey) true).a(GiftConfigKey.KEY_VIDEO_GIFT_ENABLE_LANDSCAPE_EFFECT, (GiftConfigKey) false).a(GiftConfigKey.KEY_GIFT_DIALOG_ENABLE_NEW_STYLE_VH, (GiftConfigKey) true).a(GiftConfigKey.KEY_NORMAL_GIFT_COMBO_ANIM_STYLE, (GiftConfigKey) 1).a(GiftConfigKey.KEY_GIFT_SHOW_HONOR_ICON, (GiftConfigKey) false).a(GiftConfigKey.KEY_GIFT_SHOW_AVATAR_BORDER, (GiftConfigKey) false).a(GiftConfigKey.KEY_CORE_HONOR_WIDGET_USE_NEW_MARGIN, (GiftConfigKey) true).a(GiftConfigKey.KEY_CORE_HONOR_WIDGET_NEED_LABEL_COLOR, (GiftConfigKey) true).a(GiftConfigKey.KEY_CORE_HONOR_VIEW_USE_PIC, (GiftConfigKey) true).a(GiftConfigKey.KEY_GIFT_GUIDE_SHOW_FIRST_CHARGE_GUIDE, (GiftConfigKey) true).a(GiftConfigKey.KEY_GIFT_GUIDE_SHOW_AUTO_DISMISS, (GiftConfigKey) true).a(GiftConfigKey.KEY_GIFT_GUIDE_SHOW_SPECIAL_NICK, (GiftConfigKey) true);
        GiftConfigKey giftConfigKey2 = GiftConfigKey.KEY_GIFT_DIALOG_DIAMOND_V1;
        SettingKey<VCDCoinBean> settingKey2 = LiveSettingKeys.LIVE_VCD_COIN_BEAN;
        l.b(settingKey2, "LiveSettingKeys.LIVE_VCD_COIN_BEAN");
        Object value2 = settingKey2.getValue();
        l.b(value2, "LiveSettingKeys.LIVE_VCD_COIN_BEAN.value");
        return a2.a(giftConfigKey2, (GiftConfigKey) new DiamondConfig(2, 0, ((VCDCoinBean) ZeusTransformUtils.preCheckCast(value2, VCDCoinBean.class, "com.byted.broadcast.lite")).getCoinImageModel(), "抖币", null, null, 50, null)).a(IGiftDialogStrategy.class, (IGiftStrategy) ZeusTransformUtils.preCheckCast(new DouyinGiftDialogStrategy(), IGiftStrategy.class, "com.byted.broadcast.lite")).a(c.class, (IGiftStrategy) ZeusTransformUtils.preCheckCast(new DouyinGiftUIStrategy(), IGiftStrategy.class, "com.byted.broadcast.lite")).a(IGiftPlayerStrategy.class, (IGiftStrategy) ZeusTransformUtils.preCheckCast(new DouyinGiftPlayerStrategy(), IGiftStrategy.class, "com.byted.broadcast.lite")).a(IGiftCoreStrategy.class, (IGiftStrategy) ZeusTransformUtils.preCheckCast(new DouyinGiftCoreStrategy(), IGiftStrategy.class, "com.byted.broadcast.lite")).a(IGiftDialogUIStrategy.class, (IGiftStrategy) ZeusTransformUtils.preCheckCast(new DouyinGiftDialogUIStrategy(), IGiftStrategy.class, "com.byted.broadcast.lite"));
    }
}
