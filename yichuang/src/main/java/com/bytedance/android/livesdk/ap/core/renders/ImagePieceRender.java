package com.bytedance.android.livesdk.ap.core.renders;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livesdk.ap.core.AsyncPieceInfo;
import com.bytedance.android.livesdk.ap.core.PieceRender;
import com.bytedance.android.livesdk.ap.core.RendConfig;
import com.bytedance.android.livesdk.ap.core.SpannableCreator;
import com.bytedance.android.livesdk.ap.core.n;
import com.bytedance.android.livesdk.ap.data.RenderPiece;
import com.bytedance.android.livesdk.ap.e.a;
import com.bytedance.android.livesdk.ap.utils.ImageParamUtils;
import com.bytedance.android.livesdk.ap.utils.RenderMonitor;
import com.bytedance.android.livesdk.ap.utils.c;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.android.livesdk.utils.av;
import com.bytedance.android.livesdk.widget.b_;
import com.bytedance.android.livesdkapi.message.PieceType;
import com.bytedance.android.livesdkapi.message.TextFormat;
import com.bytedance.android.livesdkapi.message.TextPieceImage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ImagePieceRender.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J:\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0004H\u0002JF\u0010\u0013\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0014R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/livesdk/textrender/core/renders/ImagePieceRender;", "Lcom/bytedance/android/livesdk/textrender/core/PieceRender;", "()V", "MAX_HEIGHT", "", "getMAX_HEIGHT", "()I", "preLoadImg", "Lcom/bytedance/android/livesdk/textrender/core/AsyncPieceInfo;", "currentPieceStr", "", "spannable", "Landroid/text/SpannableString;", "textPieceImage", "Lcom/bytedance/android/livesdkapi/message/TextPieceImage;", "pieceLength", "renderPiece", "Lcom/bytedance/android/livesdk/textrender/data/RenderPiece;", "currentStartIndex", "rendPiece", "defaultFormat", "Lcom/bytedance/android/livesdkapi/message/TextFormat;", "parseConfig", "Lcom/bytedance/android/livesdk/textrender/style/ParseConfig;", "context", "Lcom/bytedance/android/livesdk/textrender/core/RendConfig;", "livemessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.ap.a.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ImagePieceRender extends PieceRender {
    public static final ImagePieceRender a = new ImagePieceRender();
    private static final int b = an.a(20.0f);

    private ImagePieceRender() {
        super(PieceType.IMAGE);
    }

    public final int b() {
        return b;
    }

    @Override // com.bytedance.android.livesdk.ap.core.PieceRender
    public AsyncPieceInfo a(String str, SpannableString spannableString, TextFormat textFormat, a aVar, RenderPiece renderPiece, int i, RendConfig rendConfig) {
        RendConfig rendConfig2 = (RendConfig) ZeusTransformUtils.wrapperContextForParams(rendConfig, RendConfig.class, "com.byted.broadcast.lite");
        l.d(str, "currentPieceStr");
        l.d(spannableString, "spannable");
        l.d(aVar, "parseConfig");
        l.d(renderPiece, "renderPiece");
        if (renderPiece.getImageValue() != null) {
            TextPieceImage imageValue = renderPiece.getImageValue();
            l.b(imageValue, "renderPiece.imageValue");
            if (imageValue.getResourceType() != null) {
                if (RenderMonitor.a.a()) {
                    Log.d("ttlive_render_engine", "new img piece");
                }
                TextPieceImage imageValue2 = renderPiece.getImageValue();
                TextPieceImage imageValue3 = renderPiece.getImageValue();
                l.b(imageValue3, "renderPiece.imageValue");
                int length = imageValue3.isNeedExtraSpace() ? str.length() - 1 : str.length();
                l.b(imageValue2, "textPieceImage");
                if (imageValue2.getResourceType() == TextPieceImage.ResourceType.Local) {
                    if ((imageValue2.getWidth() <= 0 || imageValue2.getHeight() <= 0) && RenderMonitor.a.b()) {
                        com.bytedance.android.live.core.b_.a.c("ttlive_render_engine", "warning in rend image invalide height " + imageValue2.getHeight() + " width " + imageValue2.getWidth() + " in piece " + imageValue2.getLocalResId());
                    }
                    Bitmap a2 = av.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), imageValue2.getLocalResId(), imageValue2.getWidth(), imageValue2.getHeight(), true);
                    if (a2 != null) {
                        int width = imageValue2.getWidth() <= 0 ? a2.getWidth() : imageValue2.getWidth();
                        int height = imageValue2.getHeight() <= 0 ? a2.getHeight() : imageValue2.getHeight();
                        TextPieceImage imageValue4 = renderPiece.getImageValue();
                        l.b(imageValue4, "renderPiece.imageValue");
                        if (imageValue4.getExtraOpt() != TextPieceImage.ExtraOpt.NONE) {
                            BitmapDrawable bitmapDrawable = new BitmapDrawable(an.getResources(), a2);
                            bitmapDrawable.setBounds(0, 0, width, height);
                            SpannableCreator.a.a(spannableString, renderPiece, (Drawable) ZeusTransformUtils.preCheckCast(bitmapDrawable, Drawable.class, "com.byted.broadcast.lite"), i, i + length);
                        } else {
                            n.a((Spannable) ZeusTransformUtils.preCheckCast(spannableString, Spannable.class, "com.byted.broadcast.lite"), a2, i, str.length() + i);
                        }
                        return null;
                    }
                    if (RenderMonitor.a.b()) {
                        com.bytedance.android.live.core.b_.a.c("ttlive_render_engine", "rend image failed , null bitmap in res: " + imageValue2.getLocalResId());
                    }
                    return null;
                }
                if (rendConfig2 != null && rendConfig2.a()) {
                    return a(str, spannableString, imageValue2, length, renderPiece, i);
                }
                com.bytedance.android.livesdk.ap.span.a aVar2 = new com.bytedance.android.livesdk.ap.span.a();
                spannableString.setSpan(aVar2, i, str.length() + i, 33);
                return new AsyncPieceInfo(i, i + length, renderPiece, null, 0, 0, 0.0f, aVar2, 120, null);
            }
        }
        if (RenderMonitor.a.b()) {
            com.bytedance.android.live.core.b_.a.c("ttlive_render_engine", "rend image failed, null data");
        }
        return null;
    }

    private final AsyncPieceInfo a(String str, SpannableString spannableString, TextPieceImage textPieceImage, int i, RenderPiece renderPiece, int i2) {
        int a2;
        int b2;
        ImageModel imageModel = textPieceImage.getImageModel();
        l.b(imageModel, "textPieceImage.imageModel");
        if (imageModel.isAnimated()) {
            ImageModel imageModel2 = textPieceImage.getImageModel();
            try {
                Drawable a3 = com.bytedance.android.livesdk.chatroom.utils.l.a(imageModel2, true);
                if (a3 != null && imageModel2.getWidth() > 0 && imageModel2.getHeight() > 0) {
                    a3.setBounds(0, 0, (int) c.a(imageModel2.width), (int) c.a(imageModel2.height));
                    TextPieceImage imageValue = renderPiece.getImageValue();
                    l.b(imageValue, "renderPiece.imageValue");
                    if (imageValue.getExtraOpt() != TextPieceImage.ExtraOpt.NONE) {
                        SpannableCreator.a.a(spannableString, renderPiece, a3, i2, i2 + i);
                    } else {
                        spannableString.setSpan(new b(a3), i2, i2 + i, 33);
                    }
                }
                return null;
            } catch (RuntimeException e) {
                Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
                map.put("event_name", "message gift badge load error");
                map.put("error_msg", e.getMessage());
                j.b().c("ttlive_msg", map);
                return null;
            }
        }
        String imageFilePath = ((IHostFrescoHelper) ZeusTransformUtils.preCheckCast(e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite")).getImageFilePath(textPieceImage.getImageModel());
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(imageFilePath, CharSequence.class, "com.byted.broadcast.lite"))) {
            com.bytedance.android.livesdk.ap.span.a aVar = new com.bytedance.android.livesdk.ap.span.a();
            spannableString.setSpan(aVar, i2, str.length() + i2, 33);
            return new AsyncPieceInfo(i2, i2 + i, renderPiece, null, 0, 0, 0.0f, aVar, 120, null);
        }
        Bitmap decodeFile = BitmapFactory.decodeFile(imageFilePath);
        if (textPieceImage.getWidth() != 0) {
            a2 = textPieceImage.getWidth();
        } else if (textPieceImage.getScaleX() != 0.0f) {
            l.b(decodeFile, "bitmap");
            a2 = (int) (decodeFile.getWidth() * textPieceImage.getScaleX());
        } else {
            ImageParamUtils imageParamUtils = ImageParamUtils.a;
            l.b(decodeFile, "bitmap");
            a2 = imageParamUtils.a(decodeFile);
        }
        int i3 = a2;
        if (textPieceImage.getHeight() != 0) {
            b2 = textPieceImage.getHeight();
        } else if (textPieceImage.getScaleY() != 0.0f) {
            l.b(decodeFile, "bitmap");
            b2 = (int) (decodeFile.getHeight() * textPieceImage.getScaleY());
        } else {
            ImageParamUtils imageParamUtils2 = ImageParamUtils.a;
            l.b(decodeFile, "bitmap");
            b2 = imageParamUtils2.b(decodeFile);
        }
        int i4 = b2;
        TextPieceImage imageValue2 = renderPiece.getImageValue();
        l.b(imageValue2, "renderPiece.imageValue");
        if (imageValue2.getExtraOpt() != TextPieceImage.ExtraOpt.NONE) {
            BitmapDrawable bitmapDrawable = new BitmapDrawable(an.getResources(), decodeFile);
            bitmapDrawable.setBounds(0, 0, i3, i4);
            SpannableCreator.a.a(spannableString, renderPiece, (Drawable) ZeusTransformUtils.preCheckCast(bitmapDrawable, Drawable.class, "com.byted.broadcast.lite"), i2, i2 + i);
            return null;
        }
        n.a((Spannable) ZeusTransformUtils.preCheckCast(spannableString, Spannable.class, "com.byted.broadcast.lite"), decodeFile, i2, i2 + i, i3, i4);
        return null;
    }
}
