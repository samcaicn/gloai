package com.android.ttcjpaysdk.base.ui.Utils;

import com.android.ttcjpaysdk.base.settings.CJPaySettingsManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: CJPayBrandPromotionUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/android/ttcjpaysdk/base/ui/Utils/CJPayBrandPromotionUtils;", "", "()V", "Companion", "base-ui_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayBrandPromotionUtils {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: CJPayBrandPromotionUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\u0006\u0010\u0006\u001a\u00020\u0004J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0004J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0004J\u0012\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004J\u0012\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0004J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0004¨\u0006\u0011"}, d2 = {"Lcom/android/ttcjpaysdk/base/ui/Utils/CJPayBrandPromotionUtils$Companion;", "", "()V", "getAddNewCardText", "", "newCardText", "getAddNewCardTitle", "getFullSetPasswordTitle", "passwordTitle", "getFullSetPasswordTitleAgain", "getInputPasswordTitle", "middleTitle", "getMiddleTitle", "title", "getOneKeyCashierTitle", "oneKeyTitle", "getVerifyPasswordTitle", "base-ui_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final String getInputPasswordTitle(String middleTitle) {
            CJPaySettingsManager cJPaySettingsManager = CJPaySettingsManager.getInstance();
            l.b(cJPaySettingsManager, "CJPaySettingsManager.getInstance()");
            String str = cJPaySettingsManager.getBrandPromotion().half_input_password_title;
            if (!(((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0)) {
                str = null;
            }
            return str != null ? str : middleTitle;
        }

        public final String getMiddleTitle(String title) {
            CJPaySettingsManager cJPaySettingsManager = CJPaySettingsManager.getInstance();
            l.b(cJPaySettingsManager, "CJPaySettingsManager.getInstance()");
            String str = cJPaySettingsManager.getBrandPromotion().cashier_title;
            if (!(((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0)) {
                str = null;
            }
            return str != null ? str : title;
        }

        public final String getAddNewCardTitle() {
            CJPaySettingsManager cJPaySettingsManager = CJPaySettingsManager.getInstance();
            l.b(cJPaySettingsManager, "CJPaySettingsManager.getInstance()");
            String str = cJPaySettingsManager.getBrandPromotion().add_card_title;
            if (!(((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0)) {
                str = null;
            }
            return str != null ? str : "";
        }

        public final String getAddNewCardText(String newCardText) {
            CJPaySettingsManager cJPaySettingsManager = CJPaySettingsManager.getInstance();
            l.b(cJPaySettingsManager, "CJPaySettingsManager.getInstance()");
            String str = cJPaySettingsManager.getBrandPromotion().add_card_h1;
            if (!(((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0)) {
                str = null;
            }
            return str != null ? str : newCardText;
        }

        public final String getVerifyPasswordTitle(String title) {
            CJPaySettingsManager cJPaySettingsManager = CJPaySettingsManager.getInstance();
            l.b(cJPaySettingsManager, "CJPaySettingsManager.getInstance()");
            String str = cJPaySettingsManager.getBrandPromotion().full_verify_password_title;
            if (!(((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0)) {
                str = null;
            }
            return str != null ? str : title;
        }

        public final String getFullSetPasswordTitle(String passwordTitle) {
            CJPaySettingsManager cJPaySettingsManager = CJPaySettingsManager.getInstance();
            l.b(cJPaySettingsManager, "CJPaySettingsManager.getInstance()");
            String str = cJPaySettingsManager.getBrandPromotion().full_set_password_title;
            if (!(((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0)) {
                str = null;
            }
            return str != null ? str : passwordTitle;
        }

        public final String getFullSetPasswordTitleAgain(String passwordTitle) {
            CJPaySettingsManager cJPaySettingsManager = CJPaySettingsManager.getInstance();
            l.b(cJPaySettingsManager, "CJPaySettingsManager.getInstance()");
            String str = cJPaySettingsManager.getBrandPromotion().full_set_password_title_again;
            if (!(((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0)) {
                str = null;
            }
            return str != null ? str : passwordTitle;
        }

        public final String getOneKeyCashierTitle(String oneKeyTitle) {
            CJPaySettingsManager cJPaySettingsManager = CJPaySettingsManager.getInstance();
            l.b(cJPaySettingsManager, "CJPaySettingsManager.getInstance()");
            String str = cJPaySettingsManager.getBrandPromotion().one_key_quick_cashier_title;
            if (!(((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0)) {
                str = null;
            }
            return str != null ? str : oneKeyTitle;
        }
    }
}
