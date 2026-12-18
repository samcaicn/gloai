package com.bytedance.android.livesdk.ap.core;

import android.text.TextUtils;
import com.bytedance.android.livesdk.ap.data.RenderPiece;
import com.bytedance.android.livesdk.ap.data.RenderText;
import com.bytedance.android.livesdk.ap.e.a;
import com.bytedance.android.livesdk.ap.utils.RenderMonitor;
import com.bytedance.android.livesdk.chatroom.textmessage.d;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.message.PieceType;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.message.TextPiece;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;

/* compiled from: TextDecoder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010%\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J>\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001c\u0010\u0010\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\rJ\u0012\u0010\u0013\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u000fH\u0002J*\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00072\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006H\u0002J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\nH\u0002JP\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00072\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00062\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u001e2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u001f2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002¨\u0006 "}, d2 = {"Lcom/bytedance/android/livesdk/textrender/core/TextDecoder;", "", "()V", "convertDecodedData", "Lcom/bytedance/android/livesdk/textrender/data/RenderText;", "targets", "", "", "tagMap", "", "", "Lcom/bytedance/android/livesdkapi/message/TextPiece;", "config", "Lcom/bytedance/android/livesdk/textrender/style/ParseConfig;", "origin", "Lcom/bytedance/android/livesdkapi/message/Text;", "decodeText", "text", "configIn", "getPatternByText", "getPieceByIndexAndTag", "index", "tag", "pieces", "getPieceTypeByType", "Lcom/bytedance/android/livesdkapi/message/PieceType;", "type", "parsePatternCore", "", "pattern", "", "", "livemessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.ap.a.p, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class TextDecoder {
    public static final TextDecoder a = new TextDecoder();

    private TextDecoder() {
    }

    public final RenderText a(Text text, a aVar) {
        if (text == null) {
            return new RenderText();
        }
        if (aVar == null) {
            aVar = l.a();
        }
        a aVar2 = aVar;
        if (CollectionUtils.isEmpty((Collection) ZeusTransformUtils.preCheckCast(text.getPieces(), Collection.class, "com.byted.broadcast.lite"))) {
            RenderText renderText = new RenderText();
            renderText.a(text.getDefaultFormat());
            renderText.a(aVar2);
            List<RenderPiece> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
            RenderPiece renderPiece = new RenderPiece();
            renderPiece.a(a(text));
            list.add(renderPiece);
            renderText.a(list);
            return renderText;
        }
        List<String> list2 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        HashMap hashMap = new HashMap();
        a(a(text), text.getPieces(), list2, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), aVar2);
        return a(list2, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), l.a(), text);
    }

    private final RenderText a(List<String> list, Map<Integer, ? extends TextPiece> map, a aVar, Text text) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        RenderText renderText = new RenderText();
        renderText.a(aVar);
        List<RenderPiece> list3 = (List) ZeusTransformUtils.preCheckCast(new LinkedList(), List.class, "com.byted.broadcast.lite");
        renderText.a(list3);
        renderText.a(text.getDefaultFormat());
        int size = ((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite")).size();
        for (int i = 0; i < size; i++) {
            String str = (String) ZeusTransformUtils.preCheckCast(list2.get(i), String.class, "com.byted.broadcast.lite");
            TextPiece textPiece = (TextPiece) ZeusTransformUtils.preCheckCast(map2.get(Integer.valueOf(i)), TextPiece.class, "com.byted.broadcast.lite");
            if (str == null) {
                str = "";
            }
            list3.add(new RenderPiece(textPiece, str));
        }
        return renderText;
    }

    private final void a(String str, List<? extends TextPiece> list, List<String> list2, Map<Integer, TextPiece> map, a aVar) {
        char c;
        int intValue;
        List<? extends TextPiece> list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (str == null || list3 == null || list3.isEmpty()) {
            return;
        }
        List list5 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        list5.add(list4);
        list5.add(map2);
        StringBuilder sb = new StringBuilder();
        w.d dVar = new w.d();
        int length = ((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length();
        int i = 0;
        int i2 = 0;
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        while (i < length) {
            char charAt = str.charAt(i);
            int i6 = length;
            int i7 = i5;
            if (charAt != ':') {
                if (charAt == '{') {
                    i2++;
                    if (i2 != 1) {
                        return;
                    }
                    int i8 = i + 1;
                    if (((CharSequence) ZeusTransformUtils.preCheckCast(sb, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                        list4.add(sb.toString());
                        map2.put(Integer.valueOf(list4.size() - 1), new d());
                        sb.delete(0, sb.length());
                    }
                    i4 = i8;
                } else if (charAt == '}') {
                    if (i3 != -1) {
                        dVar.a = str.subSequence(i3, i).toString();
                        intValue = i7;
                    } else {
                        dVar.a = "string";
                        Integer valueOf = Integer.valueOf(str.subSequence(i4, i).toString());
                        l.b(valueOf, "Integer.valueOf(pattern.…ndexStart, i).toString())");
                        intValue = valueOf.intValue();
                    }
                    if (intValue == -1) {
                        return;
                    }
                    if (((CharSequence) ZeusTransformUtils.preCheckCast(sb, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                        sb.delete(0, sb.length());
                    }
                    TextPiece a2 = a(intValue, (String) ZeusTransformUtils.preCheckCast(dVar.a, String.class, "com.byted.broadcast.lite"), list3);
                    if (a2 != null) {
                        CompatibleTextPieceHelper compatibleTextPieceHelper = CompatibleTextPieceHelper.a;
                        if (aVar == null) {
                            l.a();
                        }
                        list4.add(compatibleTextPieceHelper.a(a2, aVar));
                        map2.put(Integer.valueOf(list4.size() - 1), a2);
                    } else if (RenderMonitor.a.b()) {
                        com.bytedance.android.live.core.b_.a.c("ttlive_render_engine", "piece result is null !! pattern " + str + "  index: " + intValue + "  tag " + ((String) ZeusTransformUtils.preCheckCast(dVar.a, String.class, "com.byted.broadcast.lite")));
                    }
                    i2--;
                    c = '}';
                    i3 = -1;
                    i5 = -1;
                }
                i5 = i7;
                c = '}';
            } else if (i2 == 0) {
                i5 = i7;
                i++;
                length = i6;
            } else {
                if (i2 != 1) {
                    return;
                }
                Integer valueOf2 = Integer.valueOf(str.subSequence(i4, i).toString());
                l.b(valueOf2, "Integer.valueOf(pattern.…ndexStart, i).toString())");
                i5 = valueOf2.intValue();
                i3 = i + 1;
                c = '}';
                i4 = -1;
            }
            if (charAt != c) {
                sb.append(charAt);
            }
            i++;
            length = i6;
        }
        if (((CharSequence) ZeusTransformUtils.preCheckCast(sb, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
            list4.add(sb.toString());
            map2.put(Integer.valueOf(list4.size() - 1), new d());
            sb.delete(0, sb.length());
        }
    }

    private final String a(Text text) {
        String defaultPattern;
        return (text == null || !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast("", CharSequence.class, "com.byted.broadcast.lite")) || (defaultPattern = text.getDefaultPattern()) == null) ? "" : defaultPattern;
    }

    private final TextPiece a(int i, String str, List<? extends TextPiece> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 == null || i < 0 || i >= list2.size() || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")) || list2.isEmpty()) {
            return null;
        }
        TextPiece textPiece = (TextPiece) ZeusTransformUtils.preCheckCast(list2.get(i), TextPiece.class, "com.byted.broadcast.lite");
        if (l.a(a(textPiece.getType()).getTag(), str)) {
            return textPiece;
        }
        Logger.e("I18N_MESSAGE", "TextPieceHelper: tag is false");
        return null;
    }

    private final PieceType a(int i) {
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
}
