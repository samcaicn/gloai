package com.bytedance.android.livesdk.chatroom.textmessage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.monitor.f;
import com.bytedance.android.live.core.gift.IGiftCoreService;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livesdk.chatroom.model.aj;
import com.bytedance.android.livesdk.chatroom.ui.ah;
import com.bytedance.android.livesdk.gift.model.c;
import com.bytedance.android.livesdk.message.j;
import com.bytedance.android.livesdk.widget.b_;
import com.bytedance.android.livesdkapi.message.PieceType;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.message.TextFormat;
import com.bytedance.android.livesdkapi.message.TextPiece;
import com.bytedance.android.livesdkapi.message.TextPieceGift;
import com.bytedance.android.livesdkapi.message.TextPiecePatternRef;
import com.bytedance.android.livesdkapi.message.TextPieceUser;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: TextPieceHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class e {
    public static final Spannable a = new SpannableString("");

    public static CharSequence a(Text text) {
        return a(c(text), text, a()).a();
    }

    public static Spannable a(Text text, String str) {
        if (text == null && TextUtils.isEmpty(str)) {
            return a;
        }
        if (text == null) {
            return new SpannableString(str);
        }
        Spannable a2 = a(c(text), text, a()).a();
        Spannable spannable = a;
        return a2 != spannable ? a2 : TextUtils.isEmpty(str) ? spannable : new SpannableString(str);
    }

    public static Spannable a(String str, Text text) {
        return a(str, text, a()).a();
    }

    public static aj a(Text text, a aVar) {
        return a(c(text), text, aVar);
    }

    public static aj a(String str, Text text, a aVar) {
        aj ajVar = new aj();
        ajVar.a(a);
        if (!TextUtils.isEmpty(str) && text != null) {
            if (text.getPieces() == null || text.getPieces().size() == 0) {
                SpannableString spannableString = new SpannableString(str);
                spannableString.setSpan(new ForegroundColorSpan(a(PieceType.STRING.getPieceType(), (TextFormat) null, text.getDefaultFormat(), aVar)), 0, spannableString.length(), 18);
                ajVar.a(spannableString);
            } else {
                try {
                    ArrayList arrayList = new ArrayList();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    a(str, (List<TextPiece>) text.getPieces(), arrayList, linkedHashMap, aVar);
                    return (arrayList.size() <= 0 || arrayList.size() != linkedHashMap.size()) ? ajVar : a(arrayList, linkedHashMap, text.getDefaultFormat(), aVar);
                } catch (Exception e) {
                    com.bytedance.android.live.core.b_.a.a(6, "ttlive_exception", e.getStackTrace());
                    StringWriter stringWriter = new StringWriter();
                    e.printStackTrace(new PrintWriter(stringWriter));
                    HashMap hashMap = new HashMap();
                    hashMap.put("stack_trace", stringWriter.toString());
                    glide.a(com.bytedance.android.live.core.c.e.b("ttlive_parse_text_status"), 1, hashMap);
                    return ajVar;
                }
            }
        }
        return ajVar;
    }

    public static a a() {
        a aVar = new a();
        aVar.b(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_text_message_special_color, "color", "ttlive_text_message_special_color")));
        aVar.a(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_text_message_medium_color, "color", "ttlive_text_message_medium_color")));
        aVar.c(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_text_message_low_color, "color", "ttlive_text_message_low_color")));
        aVar.e(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_text_message_medium_color, "color", "ttlive_text_message_medium_color")));
        aVar.a("");
        aVar.a(false);
        return aVar;
    }

    private static String c(Text text) {
        return (text != null && TextUtils.isEmpty("")) ? text.getDefaultPattern() : "";
    }

    private static void a(String str, List<TextPiece> list, List<String> list2, Map<Integer, TextPiece> map, a aVar) {
        String str2;
        List list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (str == null || list3 == null || list3.size() == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(list4);
        arrayList.add(map2);
        StringBuilder sb = new StringBuilder();
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        while (i2 < str.length()) {
            char charAt = str.charAt(i2);
            if (charAt != ':') {
                if (charAt == '{') {
                    i3++;
                    if (i3 != 1) {
                        return;
                    }
                    i5 = i2 + 1;
                    if (sb.length() > 0 && sb.length() > 0) {
                        list4.add(sb.toString());
                        map2.put(Integer.valueOf(list4.size() - 1), new d());
                        sb.delete(0, sb.length());
                    }
                } else if (charAt == '}') {
                    if (i4 != i) {
                        str2 = str.subSequence(i4, i2).toString();
                    } else {
                        i6 = Integer.valueOf(str.subSequence(i5, i2).toString()).intValue();
                        str2 = "string";
                    }
                    if (i6 == i) {
                        return;
                    }
                    if (sb.length() > 0) {
                        sb.delete(0, sb.length());
                    }
                    TextPiece a2 = a(i6, str2, (List<TextPiece>) list3);
                    if (a2 != null) {
                        list4.add(a(a2, aVar));
                        map2.put(Integer.valueOf(list4.size() - 1), a2);
                    } else {
                        Logger.e("I18N_MESSAGE", "piece result is null !!! \npattern:" + str + "... index:" + i6 + "...tag:" + str2);
                    }
                    i3--;
                    i4 = -1;
                    i6 = -1;
                }
            } else if (i3 == 0) {
                continue;
                i2++;
                i = -1;
            } else {
                if (i3 != 1) {
                    return;
                }
                i6 = Integer.valueOf(str.subSequence(i5, i2).toString()).intValue();
                i4 = i2 + 1;
                i5 = -1;
            }
            if (charAt != '}') {
                sb.append(charAt);
            }
            i2++;
            i = -1;
        }
        if (sb.length() > 0) {
            list4.add(sb.toString());
            map2.put(Integer.valueOf(list4.size() - 1), new d());
            sb.delete(0, sb.length());
        }
    }

    private static aj a(List<String> list, Map<Integer, TextPiece> map, TextFormat textFormat, a aVar) {
        int length;
        int fontSize;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        aj ajVar = new aj();
        ajVar.a(a);
        if (!CollectionUtils.isEmpty(list2) && map2 != null && !map2.isEmpty()) {
            if (list2.size() != map2.size()) {
                com.bytedance.android.live.core.b_.a.e("I18N_MESSAGE", "parse error! mTarget.size() != mTextPieceMap.size()");
                return ajVar;
            }
            Spannable spannableString = new SpannableString(a((List<String>) list2));
            spannableString.setSpan(new ForegroundColorSpan(a(PieceType.STRING.getPieceType(), (TextFormat) null, textFormat, aVar)), 0, spannableString.length(), 18);
            int i = 0;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                String str = (String) ZeusTransformUtils.preCheckCast(list2.get(i2), String.class, "com.byted.broadcast.lite");
                if (str == null) {
                    str = "";
                }
                TextPiece textPiece = (TextPiece) ZeusTransformUtils.preCheckCast(map2.get(Integer.valueOf(i2)), TextPiece.class, "com.byted.broadcast.lite");
                if (textPiece == null || ZeusTransformUtils.instanceOf(textPiece, d.class)) {
                    length = str.length();
                } else {
                    int a2 = a(textPiece.getType(), textPiece.getFormat(), textFormat, aVar);
                    if (textPiece.getType() == PieceType.STRING.getPieceType() || textPiece.getType() == PieceType.PATTERN_REF.getPieceType()) {
                        spannableString = a(spannableString, a2, i, str.length() + i);
                    } else if (textPiece.getType() == PieceType.USER.getPieceType() && textPiece.getUserValue() != null) {
                        spannableString = a(spannableString, textPiece.getUserValue(), a2, i, str.length() + i);
                    } else if (textPiece.getType() == PieceType.GIFT.getPieceType() && textPiece.getGiftValue() != null) {
                        ajVar = a(ajVar, textPiece.getGiftValue(), (str.length() + i) - 2);
                    } else if (textPiece.getType() == PieceType.IMAGE.getPieceType() && textPiece.getImageValue() != null && textPiece.getImageValue().getImageModel() != null && !Lists.isEmpty(textPiece.getImageValue().getImageModel().getUrls())) {
                        spannableString = a(spannableString, textPiece.getImageValue().getImageModel(), i, i + 1);
                    }
                    if (textPiece.getFormat() != null) {
                        int weight = textPiece.getFormat().getWeight();
                        if (weight >= 700) {
                            spannableString.setSpan(new StyleSpan(1), i, str.length() + i, 33);
                        } else if (weight > 0) {
                            spannableString.setSpan(new StyleSpan(0), i, str.length() + i, 33);
                        }
                    }
                    if (textPiece.getFormat() != null && (fontSize = textPiece.getFormat().getFontSize()) > 0) {
                        spannableString.setSpan(new AbsoluteSizeSpan(fontSize, true), i, str.length() + i, 33);
                    }
                    length = str.length();
                }
                i += length;
            }
            ajVar.a(spannableString);
        }
        return ajVar;
    }

    private static PieceType a(int i) {
        if (i == PieceType.HEART.getPieceType()) {
            return PieceType.HEART;
        }
        if (i == PieceType.USER.getPieceType()) {
            return PieceType.USER;
        }
        if (i == PieceType.STRING.getPieceType()) {
            return PieceType.STRING;
        }
        if (i == PieceType.GIFT.getPieceType()) {
            return PieceType.GIFT;
        }
        if (i == PieceType.PATTERN_REF.getPieceType()) {
            return PieceType.PATTERN_REF;
        }
        if (i == PieceType.IMAGE.getPieceType()) {
            return PieceType.IMAGE;
        }
        return PieceType.UNKNOWN;
    }

    private static String a(TextPiece textPiece, a aVar) {
        if (textPiece == null) {
            return null;
        }
        int type = textPiece.getType();
        if (type == PieceType.STRING.getPieceType()) {
            return textPiece.getStringValue();
        }
        if (type == PieceType.USER.getPieceType()) {
            return a(textPiece.getUserValue(), aVar);
        }
        if (type == PieceType.GIFT.getPieceType()) {
            return a(textPiece.getGiftValue());
        }
        if (textPiece.getType() != PieceType.HEART.getPieceType()) {
            if (type == PieceType.PATTERN_REF.getPieceType()) {
                return a(textPiece.getPatternRefValue());
            }
            if (type != PieceType.IMAGE.getPieceType()) {
                return null;
            }
        }
        return " ";
    }

    private static String a(TextPieceUser textPieceUser, a aVar) {
        if (textPieceUser == null || textPieceUser.getUser() == null) {
            return null;
        }
        String str = textPieceUser.isWithColon() ? "：" : "";
        if (aVar.g() && TextUtils.equals(aVar.f(), textPieceUser.getUser().getId())) {
            return an.a(ZeusTransformUtils.mapRes(R.string.ttlive_comment_self_pronoun, "string", "ttlive_comment_self_pronoun")) + str;
        }
        return j.a(textPieceUser.getUser()) + str;
    }

    private static String a(TextPieceGift textPieceGift) {
        if (textPieceGift == null) {
            return null;
        }
        if (textPieceGift.getNameRef() != null && textPieceGift.getNameRef().getKey() != null) {
            String defaultPattern = TextUtils.isEmpty("") ? textPieceGift.getNameRef().getDefaultPattern() : "";
            if (TextUtils.isEmpty(defaultPattern)) {
                defaultPattern = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_gift, "string", "ttlive_live_gift"));
            }
            return defaultPattern + " . ";
        }
        return an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_gift, "string", "ttlive_live_gift")) + " . ";
    }

    private static String a(TextPiecePatternRef textPiecePatternRef) {
        return (textPiecePatternRef == null || TextUtils.isEmpty(textPiecePatternRef.getDefaultPattern())) ? "" : textPiecePatternRef.getDefaultPattern();
    }

    private static TextPiece a(int i, String str, List<TextPiece> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (i >= 0 && i < list2.size() && !TextUtils.isEmpty(str) && list2 != null && list2.size() != 0) {
            TextPiece textPiece = (TextPiece) ZeusTransformUtils.preCheckCast(list2.get(i), TextPiece.class, "com.byted.broadcast.lite");
            if (a(textPiece.getType()).getTag().equals(str)) {
                return textPiece;
            }
            Logger.e("I18N_MESSAGE", "TextPieceHelper: tag is false");
        }
        return null;
    }

    private static String a(List<String> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        StringBuilder sb = new StringBuilder();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            sb.append((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"));
        }
        return sb.toString();
    }

    private static Spannable a(Spannable spannable, int i, int i2, int i3) {
        Spannable spannable2 = (Spannable) ZeusTransformUtils.wrapperContextForParams(spannable, Spannable.class, "com.byted.broadcast.lite");
        spannable2.setSpan(new ForegroundColorSpan(i), i2, i3, 17);
        return spannable2;
    }

    private static aj a(aj ajVar, TextPieceGift textPieceGift, int i) {
        c findGiftById;
        if (com.bytedance.android.live.m.e.a(IGiftCoreService.class) != null && (findGiftById = ((IGiftCoreService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftCoreService.class), IGiftCoreService.class, "com.byted.broadcast.lite")).findGiftById(textPieceGift.getGiftId())) != null) {
            ajVar.a(new aj.a(i, findGiftById.b()));
        }
        return ajVar;
    }

    private static Spannable a(Spannable spannable, TextPieceUser textPieceUser, int i, int i2, int i3) {
        Spannable spannable2 = (Spannable) ZeusTransformUtils.wrapperContextForParams(spannable, Spannable.class, "com.byted.broadcast.lite");
        spannable2.setSpan(new ah(textPieceUser.getUser(), i, false), i2, i3, 17);
        if (i != 0) {
            spannable2.setSpan(new ForegroundColorSpan(i), i2, i3, 17);
        }
        return spannable2;
    }

    private static Spannable a(Spannable spannable, ImageModel imageModel, int i, int i2) {
        Spannable spannable2 = (Spannable) ZeusTransformUtils.wrapperContextForParams(spannable, Spannable.class, "com.byted.broadcast.lite");
        String imageFilePath = ((IHostFrescoHelper) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite")).getImageFilePath(imageModel);
        return !TextUtils.isEmpty(imageFilePath) ? a(spannable2, BitmapFactory.decodeFile(imageFilePath), imageModel, i, i2) : spannable2;
    }

    public static Spannable a(Spannable spannable, Bitmap bitmap, int i, int i2) {
        Spannable spannable2 = (Spannable) ZeusTransformUtils.wrapperContextForParams(spannable, Spannable.class, "com.byted.broadcast.lite");
        if (bitmap != null && !bitmap.isRecycled() && spannable2 != null && spannable2.length() != 0 && i >= 0 && i <= spannable2.length() && i <= i2) {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            int dip2Px = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 16.0f);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite"), bitmap);
            bitmapDrawable.setBounds(0, 0, dip2Px, dip2Px);
            spannable2.setSpan(new b(bitmapDrawable), i, i2, 33);
        }
        return spannable2;
    }

    public static Spannable a(Spannable spannable, Bitmap bitmap, int i, int i2, int i3, int i4) {
        Spannable spannable2 = (Spannable) ZeusTransformUtils.wrapperContextForParams(spannable, Spannable.class, "com.byted.broadcast.lite");
        if (bitmap != null && !bitmap.isRecycled() && spannable2 != null && spannable2.length() != 0 && i >= 0 && i <= spannable2.length() && i <= i2) {
            BitmapDrawable bitmapDrawable = new BitmapDrawable(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite"), bitmap);
            bitmapDrawable.setBounds(0, 0, i3, i4);
            spannable2.setSpan(new b(bitmapDrawable), i, i2, 33);
        }
        return spannable2;
    }

    public static Spannable a(Spannable spannable, Bitmap bitmap, ImageModel imageModel, int i, int i2) {
        int a2;
        int width;
        Spannable spannable2 = (Spannable) ZeusTransformUtils.wrapperContextForParams(spannable, Spannable.class, "com.byted.broadcast.lite");
        if (bitmap != null && !bitmap.isRecycled() && spannable2 != null && spannable2.length() != 0 && i >= 0 && i <= spannable2.length() && i <= i2 && imageModel != null) {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (imageModel.getWidth() == 0 || imageModel.getHeight() == 0) {
                a2 = an.a(20.0f);
                if (bitmap.getHeight() > a2) {
                    width = (int) ((a2 / bitmap.getHeight()) * bitmap.getWidth());
                } else {
                    a2 = bitmap.getHeight();
                    width = bitmap.getWidth();
                }
            } else {
                width = an.a(imageModel.getWidth());
                a2 = an.a(imageModel.getHeight());
            }
            BitmapDrawable bitmapDrawable = new BitmapDrawable(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite"), bitmap);
            bitmapDrawable.setBounds(0, 0, width, a2);
            spannable2.setSpan(new b(bitmapDrawable), i, i2, 33);
        }
        return spannable2;
    }

    public static List<ImageModel> b(Text text) {
        ArrayList arrayList = new ArrayList();
        if (text != null && text.getPieces() != null && !text.getPieces().isEmpty()) {
            Iterator it = text.getPieces().iterator();
            while (it.hasNext()) {
                TextPiece textPiece = (TextPiece) ZeusTransformUtils.preCheckCast(it.next(), TextPiece.class, "com.byted.broadcast.lite");
                if (textPiece != null && textPiece.getImageValue() != null && textPiece.getImageValue().getImageModel() != null && !Lists.isEmpty(textPiece.getImageValue().getImageModel().getUrls())) {
                    arrayList.add(textPiece.getImageValue().getImageModel());
                }
            }
        }
        return arrayList;
    }

    private static int a(int i, TextFormat textFormat, TextFormat textFormat2, a aVar) {
        if (aVar == null) {
            aVar = new a();
        }
        boolean z = textFormat != null && textFormat.isUseRemoteColor();
        boolean z2 = i == PieceType.STRING.getPieceType() && textFormat != null && textFormat.isUseHeighLight();
        int a2 = textFormat == null ? 0 : a(textFormat.getColor(), 0);
        int e = aVar.e();
        int a3 = a(aVar, i);
        int a4 = textFormat2 != null ? a(textFormat2.getColor(), 0) : 0;
        if (z && a2 != 0) {
            return a2;
        }
        if (z2 && e != 0) {
            return e;
        }
        if (a3 != 0 && textFormat2 != null && !textFormat2.isUseRemoteColor()) {
            return a3;
        }
        if (a4 != 0) {
            return a4;
        }
        return -1;
    }

    private static int a(a aVar, int i) {
        if (i == PieceType.STRING.getPieceType()) {
            return aVar.d();
        }
        if (i == PieceType.USER.getPieceType()) {
            return aVar.a();
        }
        if (i == PieceType.GIFT.getPieceType()) {
            return aVar.b();
        }
        if (i == PieceType.PATTERN_REF.getPieceType()) {
            return aVar.c();
        }
        return aVar.d();
    }

    private static int a(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        try {
            return Color.parseColor(str);
        } catch (Exception e) {
            Logger.e("I18N_MESSAGE", e.getMessage());
            return i;
        }
    }

    /* compiled from: TextPieceHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {
        int a;
        int b;
        int c;
        int d;
        int e;
        String f;
        boolean g;

        private a() {
            this.a = 0;
            this.b = 0;
            this.c = 0;
            this.d = 0;
            this.e = 0;
            this.f = "";
            this.g = false;
        }

        public int a() {
            return this.a;
        }

        public void a(int i) {
            this.a = i;
        }

        public int b() {
            return this.b;
        }

        public void b(int i) {
            this.b = i;
        }

        public int c() {
            return this.c;
        }

        public void c(int i) {
            this.c = i;
        }

        public int d() {
            return this.d;
        }

        public void d(int i) {
            this.d = i;
        }

        public int e() {
            return this.e;
        }

        public void e(int i) {
            this.e = i;
        }

        public String f() {
            return this.f;
        }

        public void a(String str) {
            this.f = str;
        }

        public boolean g() {
            return this.g;
        }

        public void a(boolean z) {
            this.g = z;
        }
    }
}
