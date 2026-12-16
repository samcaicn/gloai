package com.bytedance.android.livesdk.ap.core;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.ap.e.a;
import com.bytedance.android.livesdk.message.j;
import com.bytedance.android.livesdkapi.message.PatternRef;
import com.bytedance.android.livesdkapi.message.PieceType;
import com.bytedance.android.livesdkapi.message.TextPiece;
import com.bytedance.android.livesdkapi.message.TextPieceGift;
import com.bytedance.android.livesdkapi.message.TextPiecePatternRef;
import com.bytedance.android.livesdkapi.message.TextPieceUser;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: CompatibleTextPieceHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\u0012\u0010\u0012\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u001c\u0010\u001a\u001a\u0004\u0018\u00010\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/livesdk/textrender/core/CompatibleTextPieceHelper;", "", "()V", "EMPTY_SPANNABLE", "Landroid/text/Spannable;", "getEMPTY_SPANNABLE", "()Landroid/text/Spannable;", "HEART_PLACE_HOLDER", "", "IMAGE_PLACE_HOLDER", "TEXT_MESSAGE_BITMAP_SIZE", "", "getTEXT_MESSAGE_BITMAP_SIZE", "()I", "giftPlaceHolder", "parseGiftText", "pieceGift", "Lcom/bytedance/android/livesdkapi/message/TextPieceGift;", "parsePatternRefText", "piecePatternRef", "Lcom/bytedance/android/livesdkapi/message/TextPiecePatternRef;", "parseText", "textPiece", "Lcom/bytedance/android/livesdkapi/message/TextPiece;", "config", "Lcom/bytedance/android/livesdk/textrender/style/ParseConfig;", "parseUserText", "pieceUser", "Lcom/bytedance/android/livesdkapi/message/TextPieceUser;", "livemessage-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.ap.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CompatibleTextPieceHelper {
    public static final CompatibleTextPieceHelper a = new CompatibleTextPieceHelper();
    private static final int b = 16;
    private static final Spannable c = (Spannable) ZeusTransformUtils.preCheckCast(new SpannableString((CharSequence) ZeusTransformUtils.preCheckCast("", CharSequence.class, "com.byted.broadcast.lite")), Spannable.class, "com.byted.broadcast.lite");

    private CompatibleTextPieceHelper() {
    }

    public final int a() {
        return b;
    }

    public final String a(TextPiece textPiece, a aVar) {
        l.d(aVar, "config");
        if (textPiece == null) {
            return null;
        }
        int type = textPiece.getType();
        String str = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
        if (type == PieceType.STRING.getPieceType()) {
            return textPiece.getStringValue();
        }
        if (type == PieceType.USER.getPieceType()) {
            return a(textPiece.getUserValue(), aVar);
        }
        if (type == PieceType.GIFT.getPieceType()) {
            return a(textPiece.getGiftValue());
        }
        if (textPiece.getType() == PieceType.HEART.getPieceType()) {
            return " ";
        }
        if (type == PieceType.PATTERN_REF.getPieceType()) {
            return a(textPiece.getPatternRefValue());
        }
        return type == PieceType.IMAGE.getPieceType() ? "  " : str;
    }

    private final String a(TextPieceUser textPieceUser, a aVar) {
        if (textPieceUser == null || textPieceUser.getUser() == null) {
            return null;
        }
        String str = textPieceUser.isWithColon() ? "：" : "";
        if (aVar.g()) {
            long f = aVar.f();
            User user = textPieceUser.getUser();
            l.b(user, "pieceUser.user");
            String id = user.getId();
            l.b(id, "pieceUser.user.id");
            if (f == Long.parseLong(id)) {
                return an.a(ZeusTransformUtils.mapRes(R.string.ttlive_comment_pronoun_self, "string", "ttlive_comment_pronoun_self")) + str;
            }
        }
        return j.a(textPieceUser.getUser()) + str;
    }

    private final String a(TextPieceGift textPieceGift) {
        String str;
        if (textPieceGift == null) {
            return null;
        }
        if (textPieceGift.getNameRef() != null) {
            PatternRef nameRef = textPieceGift.getNameRef();
            l.b(nameRef, "pieceGift.nameRef");
            if (nameRef.getKey() != null) {
                PatternRef nameRef2 = textPieceGift.getNameRef();
                if (nameRef2 == null || (str = nameRef2.getDefaultPattern()) == null) {
                    str = "";
                }
                if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
                    str = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_gift, "string", "ttlive_live_gift"));
                    l.b(str, "ResUtil.getString(R.string.ttlive_live_gift)");
                }
                return str + " . ";
            }
        }
        return an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_gift, "string", "ttlive_live_gift")) + " . ";
    }

    private final String a(TextPiecePatternRef textPiecePatternRef) {
        String defaultPattern;
        return (textPiecePatternRef == null || (defaultPattern = textPiecePatternRef.getDefaultPattern()) == null) ? "" : defaultPattern;
    }
}
