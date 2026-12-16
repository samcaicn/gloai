package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _TextPiece_ProtoDecoder implements b<TextPiece> {
    public static TextPiece decodeStatic(g gVar) throws Exception {
        TextPiece textPiece = new TextPiece();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return textPiece;
            }
            if (b == 1) {
                textPiece.type = h.b(gVar);
            } else if (b == 2) {
                textPiece.format = _TextFormat_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 11) {
                textPiece.stringValue = h.d(gVar);
            } else {
                switch (b) {
                    case 21:
                        textPiece.userValue = _TextPieceUser_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 22:
                        textPiece.giftValue = _TextPieceGift_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case NewToolbarButtonConstants.TOOLBAR_VR /* 23 */:
                        textPiece.heartValue = _TextPieceHeart_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case NewToolbarButtonConstants.TOOLBAR_MORE /* 24 */:
                        textPiece.patternRefValue = _TextPiecePatternRef_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 25:
                        textPiece.imageValue = _TextPieceImage_ProtoDecoder.decodeStatic(gVar);
                        break;
                    default:
                        h.f(gVar);
                        break;
                }
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final TextPiece decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
