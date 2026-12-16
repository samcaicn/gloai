package com.ss.android.ugc.effectmanager.effect.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.socialbase.downloader.constants.DBDefinition;
import com.ss.android.ugc.effectmanager.common.logger.EPLog;
import com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ugc.effectplatform.model.UrlModel;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: Effect.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\b2\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0010\u000b\n\u0002\b&\n\u0002\u0010\t\n\u0002\b6\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000 ë\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002ë\u0001B\u0011\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u001d\u0010æ\u0001\u001a\u00030ç\u00012\b\u0010è\u0001\u001a\u00030é\u00012\u0007\u0010ê\u0001\u001a\u00020DH\u0016R$\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR4\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00112\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00118V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R4\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00112\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00118V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R4\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00112\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00118V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R0\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00000\u00112\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\u00118F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u0014\"\u0004\b\u001f\u0010\u0016R0\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00112\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00118V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R4\u0010#\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00112\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00118V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b$\u0010\u0014\"\u0004\b%\u0010\u0016R$\u0010&\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b'\u0010\u000b\"\u0004\b(\u0010\rR4\u0010)\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00112\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00118V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b*\u0010\u0014\"\u0004\b+\u0010\u0016R$\u0010,\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b-\u0010\u000b\"\u0004\b.\u0010\rR$\u0010/\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b0\u0010\u000b\"\u0004\b1\u0010\rR$\u00102\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b3\u0010\u000b\"\u0004\b4\u0010\rR$\u00105\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b6\u0010\u000b\"\u0004\b7\u0010\rR$\u00108\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b9\u0010\u000b\"\u0004\b:\u0010\rR$\u0010;\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b<\u0010\u000b\"\u0004\b=\u0010\rR$\u0010>\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b?\u0010\u000b\"\u0004\b@\u0010\rR$\u0010A\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bB\u0010\u000b\"\u0004\bC\u0010\rR$\u0010E\u001a\u00020D2\u0006\u0010\u0007\u001a\u00020D8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR$\u0010J\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bK\u0010\u000b\"\u0004\bL\u0010\rR$\u0010M\u001a\u00020D2\u0006\u0010\u0007\u001a\u00020D8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bN\u0010G\"\u0004\bO\u0010IR(\u0010P\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bQ\u0010\u000b\"\u0004\bR\u0010\rR$\u0010T\u001a\u00020S2\u0006\u0010\u0007\u001a\u00020S8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR$\u0010Z\u001a\u00020Y2\u0006\u0010\u0007\u001a\u00020Y8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R$\u0010_\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b`\u0010\u000b\"\u0004\ba\u0010\rR$\u0010b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bc\u0010\u000b\"\u0004\bd\u0010\rR$\u0010e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bf\u0010\u000b\"\u0004\bg\u0010\rR$\u0010h\u001a\u00020S2\u0006\u0010\u0007\u001a\u00020S8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bi\u0010V\"\u0004\bj\u0010XR$\u0010k\u001a\u00020D2\u0006\u0010\u0007\u001a\u00020D8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bl\u0010G\"\u0004\bm\u0010IR$\u0010n\u001a\u00020S2\u0006\u0010\u0007\u001a\u00020S8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bo\u0010V\"\u0004\bp\u0010XR$\u0010q\u001a\u00020Y2\u0006\u0010\u0007\u001a\u00020Y8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\br\u0010\\\"\u0004\bs\u0010^R$\u0010t\u001a\u00020D2\u0006\u0010\u0007\u001a\u00020D8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bu\u0010G\"\u0004\bv\u0010IR$\u0010w\u001a\u00020Y2\u0006\u0010\u0007\u001a\u00020Y8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bx\u0010\\\"\u0004\by\u0010^R$\u0010z\u001a\u00020S2\u0006\u0010\u0007\u001a\u00020S8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b{\u0010V\"\u0004\b|\u0010XR$\u0010}\u001a\u00020Y2\u0006\u0010\u0007\u001a\u00020Y8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b~\u0010\\\"\u0004\b\u007f\u0010^R'\u0010\u0080\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0081\u0001\u0010\u000b\"\u0005\b\u0082\u0001\u0010\rR'\u0010\u0083\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0084\u0001\u0010\u000b\"\u0005\b\u0085\u0001\u0010\rR'\u0010\u0086\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0087\u0001\u0010\u000b\"\u0005\b\u0088\u0001\u0010\rR+\u0010\u008a\u0001\u001a\u00030\u0089\u00012\u0007\u0010\u0007\u001a\u00030\u0089\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R+\u0010\u008e\u0001\u001a\u00030\u0089\u00012\u0007\u0010\u0007\u001a\u00030\u0089\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u008e\u0001\u0010\u008b\u0001\"\u0006\b\u008f\u0001\u0010\u008d\u0001R+\u0010\u0090\u0001\u001a\u00030\u0089\u00012\u0007\u0010\u0007\u001a\u00030\u0089\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0090\u0001\u0010\u008b\u0001\"\u0006\b\u0091\u0001\u0010\u008d\u0001R+\u0010\u0092\u0001\u001a\u00030\u0089\u00012\u0007\u0010\u0007\u001a\u00030\u0089\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0092\u0001\u0010\u008b\u0001\"\u0006\b\u0093\u0001\u0010\u008d\u0001R+\u0010\u0094\u0001\u001a\u00030\u0089\u00012\u0007\u0010\u0007\u001a\u00030\u0089\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0094\u0001\u0010\u008b\u0001\"\u0006\b\u0095\u0001\u0010\u008d\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R+\u0010\u0098\u0001\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0099\u0001\u0010\u000b\"\u0005\b\u009a\u0001\u0010\rR+\u0010\u009b\u0001\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u009c\u0001\u0010\u000b\"\u0005\b\u009d\u0001\u0010\rR7\u0010\u009e\u0001\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00112\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00118V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u009f\u0001\u0010\u0014\"\u0005\b \u0001\u0010\u0016R'\u0010¡\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b¢\u0001\u0010\u000b\"\u0005\b£\u0001\u0010\rR+\u0010¤\u0001\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b¥\u0001\u0010\u000b\"\u0005\b¦\u0001\u0010\rR'\u0010§\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b¨\u0001\u0010\u000b\"\u0005\b©\u0001\u0010\rR+\u0010ª\u0001\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b«\u0001\u0010\u000b\"\u0005\b¬\u0001\u0010\rR+\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b®\u0001\u0010\u000b\"\u0005\b¯\u0001\u0010\rR+\u0010±\u0001\u001a\u00030°\u00012\u0007\u0010\u0007\u001a\u00030°\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b²\u0001\u0010³\u0001\"\u0006\b´\u0001\u0010µ\u0001R+\u0010¶\u0001\u001a\u00030°\u00012\u0007\u0010\u0007\u001a\u00030°\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b·\u0001\u0010³\u0001\"\u0006\b¸\u0001\u0010µ\u0001R+\u0010¹\u0001\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\bº\u0001\u0010\u000b\"\u0005\b»\u0001\u0010\rR3\u0010¼\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00118V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b½\u0001\u0010\u0014\"\u0005\b¾\u0001\u0010\u0016R'\u0010¿\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\bÀ\u0001\u0010\u000b\"\u0005\bÁ\u0001\u0010\rR'\u0010Â\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\bÃ\u0001\u0010\u000b\"\u0005\bÄ\u0001\u0010\rR'\u0010Å\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\bÆ\u0001\u0010\u000b\"\u0005\bÇ\u0001\u0010\rR'\u0010È\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\bÉ\u0001\u0010\u000b\"\u0005\bÊ\u0001\u0010\rR'\u0010Ë\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\bÌ\u0001\u0010\u000b\"\u0005\bÍ\u0001\u0010\rR'\u0010Î\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\bÏ\u0001\u0010\u000b\"\u0005\bÐ\u0001\u0010\rR'\u0010Ñ\u0001\u001a\u00020D2\u0006\u0010\u0007\u001a\u00020D8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\bÒ\u0001\u0010G\"\u0005\bÓ\u0001\u0010IR7\u0010Ô\u0001\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00112\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00118V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\bÕ\u0001\u0010\u0014\"\u0005\bÖ\u0001\u0010\u0016R'\u0010×\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\bØ\u0001\u0010\u000b\"\u0005\bÙ\u0001\u0010\rR'\u0010Ú\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\bÛ\u0001\u0010\u000b\"\u0005\bÜ\u0001\u0010\rR3\u0010Ý\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00118V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\bÞ\u0001\u0010\u0014\"\u0005\bß\u0001\u0010\u0016R'\u0010à\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\bá\u0001\u0010\u000b\"\u0005\bâ\u0001\u0010\rR'\u0010ã\u0001\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\bä\u0001\u0010\u000b\"\u0005\bå\u0001\u0010\r¨\u0006ì\u0001"}, d2 = {"Lcom/ss/android/ugc/effectmanager/effect/model/Effect;", "Lcom/ss/android/ugc/effectmanager/effect/model/template/EffectTemplate;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "kEffect", "Lcom/ss/ugc/effectplatform/model/Effect;", "(Lcom/ss/ugc/effectplatform/model/Effect;)V", "value", "", "adRawData", "getAdRawData", "()Ljava/lang/String;", "setAdRawData", "(Ljava/lang/String;)V", "ad_raw_data", "getAd_raw_data", "setAd_raw_data", "", "bindIds", "getBindIds", "()Ljava/util/List;", "setBindIds", "(Ljava/util/List;)V", "bind_ids", "getBind_ids", "setBind_ids", "challenge", "getChallenge", "setChallenge", "childEffects", "getChildEffects", "setChildEffects", "child_effects", "getChild_effects", "setChild_effects", "children", "getChildren", "setChildren", "composerParams", "getComposerParams", "setComposerParams", "composerPath", "getComposerPath", "setComposerPath", "composer_params", "getComposer_params", "setComposer_params", "designerEncryptedId", "getDesignerEncryptedId", "setDesignerEncryptedId", "designerId", "getDesignerId", "setDesignerId", "designer_encrypted_id", "getDesigner_encrypted_id", "setDesigner_encrypted_id", "designer_id", "getDesigner_id", "setDesigner_id", "devicePlatform", "getDevicePlatform", "setDevicePlatform", "device_platform", "getDevice_platform", "setDevice_platform", "effectId", "getEffectId", "setEffectId", "", "effectType", "getEffectType", "()I", "setEffectType", "(I)V", "effect_id", "getEffect_id", "setEffect_id", TextureRenderKeys.KEY_IS_EFFECT_TYPE, "getEffect_type", "setEffect_type", "extra", "getExtra", "setExtra", "Lcom/ss/android/ugc/effectmanager/common/model/UrlModel;", "fileUrl", "getFileUrl", "()Lcom/ss/android/ugc/effectmanager/common/model/UrlModel;", "setFileUrl", "(Lcom/ss/android/ugc/effectmanager/common/model/UrlModel;)V", "Lcom/ss/ugc/effectplatform/model/UrlModel;", "file_url", "getFile_url", "()Lcom/ss/ugc/effectplatform/model/UrlModel;", "setFile_url", "(Lcom/ss/ugc/effectplatform/model/UrlModel;)V", "gradeKey", "getGradeKey", "setGradeKey", "grade_key", "getGrade_key", "setGrade_key", "hint", "getHint", "setHint", "hintFile", "getHintFile", "setHintFile", "hintFileFormat", "getHintFileFormat", "setHintFileFormat", "hintIcon", "getHintIcon", "setHintIcon", "hint_file", "getHint_file", "setHint_file", "hint_file_format", "getHint_file_format", "setHint_file_format", "hint_icon", "getHint_icon", "setHint_icon", DBDefinition.ICON_URL, "getIconUrl", "setIconUrl", "icon_url", "getIcon_url", "setIcon_url", "id", "getId", "setId", "iopId", "getIopId", "setIopId", "iop_id", "getIop_id", "setIop_id", "", "isBusiness", "()Z", "setBusiness", "(Z)V", "isDownloaded", "setDownloaded", "isIsIop", "setIsIop", "is_busi", "set_busi", "is_iop", "set_iop", "getKEffect", "()Lcom/ss/ugc/effectplatform/model/Effect;", "modelNames", "getModelNames", "setModelNames", "model_names_sec", "getModel_names_sec", "setModel_names_sec", "music", "getMusic", "setMusic", "name", "getName", "setName", "original_effect_id", "getOriginal_effect_id", "setOriginal_effect_id", "panel", "getPanel", "setPanel", "parent", "getParent", "setParent", "parentId", "getParentId", "setParentId", "", "ptime", "getPtime", "()J", "setPtime", "(J)V", "publishTime", "getPublishTime", "setPublishTime", "recId", "getRecId", "setRecId", "requirements", "getRequirements", "setRequirements", "resourceId", "getResourceId", "setResourceId", "resource_id", "getResource_id", "setResource_id", "schema", "getSchema", "setSchema", "sdkExtra", "getSdkExtra", "setSdkExtra", "sdk_extra", "getSdk_extra", "setSdk_extra", "searchType", "getSearchType", "setSearchType", "source", "getSource", "setSource", "tags", "getTags", "setTags", "tagsUpdatedAt", "getTagsUpdatedAt", "setTagsUpdatedAt", "tags_updated_at", "getTags_updated_at", "setTags_updated_at", "types", "getTypes", "setTypes", "unzipPath", "getUnzipPath", "setUnzipPath", "zipPath", "getZipPath", "setZipPath", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "effectmanager_release"}, k = 1, mv = {1, 1, 15})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class Effect extends EffectTemplate implements Parcelable, Serializable {
    private final transient com.ss.ugc.effectplatform.model.Effect kEffect;
    public static final Parcelable.Creator<Effect> CREATOR = (Parcelable.Creator) ZeusTransformUtils.preCheckCast(new b(), Parcelable.Creator.class, "com.byted.broadcast.lite");

    /* JADX WARN: Multi-variable type inference failed */
    public Effect() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ Effect(com.ss.ugc.effectplatform.model.Effect effect, int i, g gVar) {
        this((i & 1) != 0 ? (com.ss.ugc.effectplatform.model.Effect) ZeusTransformUtils.preCheckCast(null, com.ss.ugc.effectplatform.model.Effect.class, "com.byted.broadcast.lite") : effect);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public com.ss.ugc.effectplatform.model.Effect getKEffect() {
        return this.kEffect;
    }

    public Effect(com.ss.ugc.effectplatform.model.Effect effect) {
        super(effect);
        this.kEffect = effect;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            String ad_raw_data = kEffect.getAd_raw_data();
            if (ad_raw_data != null) {
                super.setAd_raw_data(ad_raw_data);
            }
            List<String> bind_ids = kEffect.getBind_ids();
            if (bind_ids != null) {
                super.setBind_ids(bind_ids);
            }
            List<String> challenge = kEffect.getChallenge();
            if (challenge != null) {
                super.setChallenge(challenge);
            }
            List<com.ss.ugc.effectplatform.model.Effect> child_effects = kEffect.getChild_effects();
            if (child_effects != null) {
                super.setChild_effects(child_effects);
            }
            List<String> children = kEffect.getChildren();
            if (children != null) {
                super.setChildren(children);
            }
            List<String> composerPath = kEffect.getComposerPath();
            if (composerPath != null) {
                super.setComposerPath(composerPath);
            }
            String composer_params = kEffect.getComposer_params();
            if (composer_params != null) {
                super.setComposer_params(composer_params);
            }
            String designer_encrypted_id = kEffect.getDesigner_encrypted_id();
            if (designer_encrypted_id != null) {
                super.setDesigner_encrypted_id(designer_encrypted_id);
            }
            String designer_id = kEffect.getDesigner_id();
            if (designer_id != null) {
                super.setDesigner_id(designer_id);
            }
            String device_platform = kEffect.getDevice_platform();
            if (device_platform != null) {
                super.setDevice_platform(device_platform);
            }
            String effect_id = kEffect.getEffect_id();
            if (effect_id != null) {
                super.setEffect_id(effect_id);
            }
            super.setEffect_type(kEffect.getEffect_type());
            String extra = kEffect.getExtra();
            if (extra != null) {
                super.setExtra(extra);
            }
            UrlModel file_url = kEffect.getFile_url();
            if (file_url != null) {
                super.setFile_url(file_url);
            }
            String grade_key = kEffect.getGrade_key();
            if (grade_key != null) {
                super.setGrade_key(grade_key);
            }
            String hint = kEffect.getHint();
            if (hint != null) {
                super.setHint(hint);
            }
            UrlModel hint_file = kEffect.getHint_file();
            if (hint_file != null) {
                super.setHint_file(hint_file);
            }
            super.setHint_file_format(kEffect.getHint_file_format());
            UrlModel hint_icon = kEffect.getHint_icon();
            if (hint_icon != null) {
                super.setHint_icon(hint_icon);
            }
            UrlModel icon_url = kEffect.getIcon_url();
            if (icon_url != null) {
                super.setIcon_url(icon_url);
            }
            String id = kEffect.getId();
            if (id != null) {
                super.setId(id);
            }
            String iop_id = kEffect.getIop_id();
            if (iop_id != null) {
                super.setIop_id(iop_id);
            }
            super.setDownloaded(kEffect.getIsDownloaded());
            super.set_busi(kEffect.getIs_busi());
            super.set_iop(kEffect.getIs_iop());
            String model_names = kEffect.getModel_names();
            if (model_names != null) {
                super.setModel_names(model_names);
            }
            String model_names_sec = kEffect.getModel_names_sec();
            if (model_names_sec != null) {
                super.setModel_names_sec(model_names_sec);
            }
            List<String> music = kEffect.getMusic();
            if (music != null) {
                super.setMusic(music);
            }
            String name = kEffect.getName();
            if (name != null) {
                super.setName(name);
            }
            String original_effect_id = kEffect.getOriginal_effect_id();
            if (original_effect_id != null) {
                super.setOriginal_effect_id(original_effect_id);
            }
            String panel = kEffect.getPanel();
            if (panel != null) {
                super.setPanel(panel);
            }
            String parent = kEffect.getParent();
            if (parent != null) {
                super.setParent(parent);
            }
            super.setPtime(kEffect.getPtime());
            String recId = kEffect.getRecId();
            if (recId != null) {
                super.setRecId(recId);
            }
            List<String> requirements = kEffect.getRequirements();
            if (requirements != null) {
                super.setRequirements(requirements);
            }
            List<String> requirements_sec = kEffect.getRequirements_sec();
            if (requirements_sec != null) {
                super.setRequirements_sec(requirements_sec);
            }
            String resource_id = kEffect.getResource_id();
            if (resource_id != null) {
                super.setResource_id(resource_id);
            }
            String schema = kEffect.getSchema();
            if (schema != null) {
                super.setSchema(schema);
            }
            String sdk_extra = kEffect.getSdk_extra();
            if (sdk_extra != null) {
                super.setSdk_extra(sdk_extra);
            }
            String searchType = kEffect.getSearchType();
            if (searchType != null) {
                super.setSearchType(searchType);
            }
            super.setSource(kEffect.getSource());
            List<String> tags = kEffect.getTags();
            if (tags != null) {
                super.setTags(tags);
            }
            String tags_updated_at = kEffect.getTags_updated_at();
            if (tags_updated_at != null) {
                super.setTags_updated_at(tags_updated_at);
            }
            List<String> types = kEffect.getTypes();
            if (types != null) {
                super.setTypes(types);
            }
            List<String> types_sec = kEffect.getTypes_sec();
            if (types_sec != null) {
                super.setTypes_sec(types_sec);
            }
            String unzipPath = kEffect.getUnzipPath();
            if (unzipPath != null) {
                super.setUnzipPath(unzipPath);
            }
            String zipPath = kEffect.getZipPath();
            if (zipPath != null) {
                super.setZipPath(zipPath);
            }
        }
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public String getAd_raw_data() {
        String ad_raw_data;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (ad_raw_data = kEffect.getAd_raw_data()) == null) ? super.getAd_raw_data() : ad_raw_data;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setAd_raw_data(String value) {
        l.d(value, "value");
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setAd_raw_data(value);
        }
        super.setAd_raw_data(value);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public List<String> getBind_ids() {
        List<String> bind_ids;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (bind_ids = kEffect.getBind_ids()) == null) ? super.getBind_ids() : bind_ids;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setBind_ids(List<String> list) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setBind_ids(list2);
        }
        super.setBind_ids(list2);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public List<String> getChallenge() {
        List<String> challenge;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (challenge = kEffect.getChallenge()) == null) ? super.getChallenge() : challenge;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setChallenge(List<String> list) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setChallenge(list2);
        }
        super.setChallenge(list2);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public List<com.ss.ugc.effectplatform.model.Effect> getChild_effects() {
        List<com.ss.ugc.effectplatform.model.Effect> child_effects;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (child_effects = kEffect.getChild_effects()) == null) ? super.getChild_effects() : child_effects;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setChild_effects(List<? extends com.ss.ugc.effectplatform.model.Effect> list) {
        List<? extends com.ss.ugc.effectplatform.model.Effect> value = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(value, "value");
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setChild_effects(value);
        }
        super.setChild_effects(value);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public List<String> getChildren() {
        List<String> children;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (children = kEffect.getChildren()) == null) ? super.getChildren() : children;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setChildren(List<String> list) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setChildren(list2);
        }
        super.setChildren(list2);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public List<String> getComposerPath() {
        List<String> composerPath;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (composerPath = kEffect.getComposerPath()) == null) ? super.getComposerPath() : composerPath;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setComposerPath(List<String> list) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setComposerPath(list2);
        }
        super.setComposerPath(list2);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public String getComposer_params() {
        String composer_params;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (composer_params = kEffect.getComposer_params()) == null) ? super.getComposer_params() : composer_params;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setComposer_params(String value) {
        l.d(value, "value");
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setComposer_params(value);
        }
        super.setComposer_params(value);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public String getDesigner_encrypted_id() {
        String designer_encrypted_id;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (designer_encrypted_id = kEffect.getDesigner_encrypted_id()) == null) ? super.getDesigner_encrypted_id() : designer_encrypted_id;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setDesigner_encrypted_id(String value) {
        l.d(value, "value");
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setDesigner_encrypted_id(value);
        }
        super.setDesigner_encrypted_id(value);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public String getDesigner_id() {
        String designer_id;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (designer_id = kEffect.getDesigner_id()) == null) ? super.getDesigner_id() : designer_id;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setDesigner_id(String value) {
        l.d(value, "value");
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setDesigner_id(value);
        }
        super.setDesigner_id(value);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public String getDevice_platform() {
        String device_platform;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (device_platform = kEffect.getDevice_platform()) == null) ? super.getDevice_platform() : device_platform;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setDevice_platform(String value) {
        l.d(value, "value");
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setDevice_platform(value);
        }
        super.setDevice_platform(value);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public String getEffect_id() {
        String effect_id;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (effect_id = kEffect.getEffect_id()) == null) ? super.getEffect_id() : effect_id;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setEffect_id(String value) {
        l.d(value, "value");
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setEffect_id(value);
        }
        super.setEffect_id(value);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public int getEffect_type() {
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return kEffect != null ? kEffect.getEffect_type() : super.getEffect_type();
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setEffect_type(int i) {
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setEffect_type(i);
        }
        super.setEffect_type(i);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public String getExtra() {
        String extra;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (extra = kEffect.getExtra()) == null) ? super.getExtra() : extra;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setExtra(String str) {
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setExtra(str);
        }
        super.setExtra(str);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public UrlModel getFile_url() {
        UrlModel file_url;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (file_url = kEffect.getFile_url()) == null) ? super.getFile_url() : file_url;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setFile_url(UrlModel value) {
        l.d(value, "value");
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setFile_url(value);
        }
        super.setFile_url(value);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public String getGrade_key() {
        String grade_key;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (grade_key = kEffect.getGrade_key()) == null) ? super.getGrade_key() : grade_key;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setGrade_key(String value) {
        l.d(value, "value");
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setGrade_key(value);
        }
        super.setGrade_key(value);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public String getHint() {
        String hint;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (hint = kEffect.getHint()) == null) ? super.getHint() : hint;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setHint(String value) {
        l.d(value, "value");
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setHint(value);
        }
        super.setHint(value);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public UrlModel getHint_file() {
        UrlModel hint_file;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (hint_file = kEffect.getHint_file()) == null) ? super.getHint_file() : hint_file;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setHint_file(UrlModel value) {
        l.d(value, "value");
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setHint_file(value);
        }
        super.setHint_file(value);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public int getHint_file_format() {
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return kEffect != null ? kEffect.getHint_file_format() : super.getHint_file_format();
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setHint_file_format(int i) {
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setHint_file_format(i);
        }
        super.setHint_file_format(i);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public UrlModel getHint_icon() {
        UrlModel hint_icon;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (hint_icon = kEffect.getHint_icon()) == null) ? super.getHint_icon() : hint_icon;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setHint_icon(UrlModel value) {
        l.d(value, "value");
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setHint_icon(value);
        }
        super.setHint_icon(value);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public UrlModel getIcon_url() {
        UrlModel icon_url;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (icon_url = kEffect.getIcon_url()) == null) ? super.getIcon_url() : icon_url;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setIcon_url(UrlModel value) {
        l.d(value, "value");
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setIcon_url(value);
        }
        super.setIcon_url(value);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public String getId() {
        String id;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (id = kEffect.getId()) == null) ? super.getId() : id;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setId(String value) {
        l.d(value, "value");
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setId(value);
        }
        super.setId(value);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public String getIop_id() {
        String iop_id;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (iop_id = kEffect.getIop_id()) == null) ? super.getIop_id() : iop_id;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setIop_id(String value) {
        l.d(value, "value");
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setIop_id(value);
        }
        super.setIop_id(value);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    /* renamed from: isDownloaded */
    public boolean getIsDownloaded() {
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return kEffect != null ? kEffect.getIsDownloaded() : super.getIsDownloaded();
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setDownloaded(boolean z) {
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setDownloaded(z);
        }
        super.setDownloaded(z);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    /* renamed from: is_busi */
    public boolean getIs_busi() {
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return kEffect != null ? kEffect.getIs_busi() : super.getIs_busi();
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void set_busi(boolean z) {
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.set_busi(z);
        }
        super.set_busi(z);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    /* renamed from: is_iop */
    public boolean getIs_iop() {
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return kEffect != null ? kEffect.getIs_iop() : super.getIs_iop();
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void set_iop(boolean z) {
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.set_iop(z);
        }
        super.set_iop(z);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public String getModel_names_sec() {
        String model_names_sec;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (model_names_sec = kEffect.getModel_names_sec()) == null) ? super.getModel_names_sec() : model_names_sec;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setModel_names_sec(String str) {
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setModel_names_sec(str);
        }
        super.setModel_names_sec(str);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public List<String> getMusic() {
        List<String> music;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (music = kEffect.getMusic()) == null) ? super.getMusic() : music;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setMusic(List<String> list) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setMusic(list2);
        }
        super.setMusic(list2);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public String getName() {
        String name;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (name = kEffect.getName()) == null) ? super.getName() : name;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setName(String value) {
        l.d(value, "value");
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setName(value);
        }
        super.setName(value);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public String getOriginal_effect_id() {
        String original_effect_id;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (original_effect_id = kEffect.getOriginal_effect_id()) == null) ? super.getOriginal_effect_id() : original_effect_id;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setOriginal_effect_id(String str) {
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setOriginal_effect_id(str);
        }
        super.setOriginal_effect_id(str);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public String getPanel() {
        String panel;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (panel = kEffect.getPanel()) == null) ? super.getPanel() : panel;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setPanel(String value) {
        l.d(value, "value");
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setPanel(value);
        }
        super.setPanel(value);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public String getParent() {
        String parent;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (parent = kEffect.getParent()) == null) ? super.getParent() : parent;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setParent(String str) {
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setParent(str);
        }
        super.setParent(str);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public long getPtime() {
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return kEffect != null ? kEffect.getPtime() : super.getPtime();
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setPtime(long j) {
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setPtime(j);
        }
        super.setPtime(j);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public String getRecId() {
        String recId;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (recId = kEffect.getRecId()) == null) ? super.getRecId() : recId;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setRecId(String str) {
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setRecId(str);
        }
        super.setRecId(str);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public List<String> getRequirements() {
        List<String> requirements;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (requirements = kEffect.getRequirements()) == null) ? super.getRequirements() : requirements;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setRequirements(List<String> list) {
        List<String> value = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(value, "value");
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setRequirements(value);
        }
        super.setRequirements(value);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public String getResource_id() {
        String resource_id;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (resource_id = kEffect.getResource_id()) == null) ? super.getResource_id() : resource_id;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setResource_id(String value) {
        l.d(value, "value");
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setResource_id(value);
        }
        super.setResource_id(value);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public String getSchema() {
        String schema;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (schema = kEffect.getSchema()) == null) ? super.getSchema() : schema;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setSchema(String value) {
        l.d(value, "value");
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setSchema(value);
        }
        super.setSchema(value);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public String getSdk_extra() {
        String sdk_extra;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (sdk_extra = kEffect.getSdk_extra()) == null) ? super.getSdk_extra() : sdk_extra;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setSdk_extra(String value) {
        l.d(value, "value");
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setSdk_extra(value);
        }
        super.setSdk_extra(value);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public String getSearchType() {
        String searchType;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (searchType = kEffect.getSearchType()) == null) ? super.getSearchType() : searchType;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setSearchType(String value) {
        l.d(value, "value");
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setSearchType(value);
        }
        super.setSearchType(value);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public int getSource() {
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return kEffect != null ? kEffect.getSource() : super.getSource();
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setSource(int i) {
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setSource(i);
        }
        super.setSource(i);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public List<String> getTags() {
        List<String> tags;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (tags = kEffect.getTags()) == null) ? super.getTags() : tags;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setTags(List<String> list) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setTags(list2);
        }
        super.setTags(list2);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public String getTags_updated_at() {
        String tags_updated_at;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (tags_updated_at = kEffect.getTags_updated_at()) == null) ? super.getTags_updated_at() : tags_updated_at;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setTags_updated_at(String value) {
        l.d(value, "value");
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setTags_updated_at(value);
        }
        super.setTags_updated_at(value);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public List<String> getTypes() {
        List<String> types;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (types = kEffect.getTypes()) == null) ? super.getTypes() : types;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setTypes(List<String> list) {
        List<String> value = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(value, "value");
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setTypes(value);
        }
        super.setTypes(value);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public String getUnzipPath() {
        String unzipPath;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (unzipPath = kEffect.getUnzipPath()) == null) ? super.getUnzipPath() : unzipPath;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setUnzipPath(String value) {
        l.d(value, "value");
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setUnzipPath(value);
        }
        super.setUnzipPath(value);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public String getZipPath() {
        String zipPath;
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        return (kEffect == null || (zipPath = kEffect.getZipPath()) == null) ? super.getZipPath() : zipPath;
    }

    @Override // com.ss.ugc.effectplatform.model.Effect
    public void setZipPath(String value) {
        l.d(value, "value");
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setZipPath(value);
        }
        super.setZipPath(value);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public String getEffectId() {
        return super.getEffectId();
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public void setEffectId(String value) {
        l.d(value, "value");
        super.setEffectId(value);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public com.ss.android.ugc.effectmanager.common.model.UrlModel getFileUrl() {
        return super.getFileUrl();
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public void setFileUrl(com.ss.android.ugc.effectmanager.common.model.UrlModel value) {
        l.d(value, "value");
        super.setFileUrl(value);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public com.ss.android.ugc.effectmanager.common.model.UrlModel getIconUrl() {
        return super.getIconUrl();
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public void setIconUrl(com.ss.android.ugc.effectmanager.common.model.UrlModel value) {
        l.d(value, "value");
        super.setIconUrl(value);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public com.ss.android.ugc.effectmanager.common.model.UrlModel getHintIcon() {
        return super.getHintIcon();
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public void setHintIcon(com.ss.android.ugc.effectmanager.common.model.UrlModel value) {
        l.d(value, "value");
        super.setHintIcon(value);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public com.ss.android.ugc.effectmanager.common.model.UrlModel getHintFile() {
        return super.getHintFile();
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public void setHintFile(com.ss.android.ugc.effectmanager.common.model.UrlModel value) {
        l.d(value, "value");
        super.setHintFile(value);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public int getHintFileFormat() {
        return super.getHintFileFormat();
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public void setHintFileFormat(int i) {
        super.setHintFileFormat(i);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public String getTagsUpdatedAt() {
        return super.getTagsUpdatedAt();
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public void setTagsUpdatedAt(String value) {
        l.d(value, "value");
        super.setTagsUpdatedAt(value);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000a, code lost:
    
        if (r1 != null) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.effectmanager.effect.model.Effect> getChildEffects() {
        /*
            r6 = this;
            com.ss.ugc.effectplatform.model.Effect r0 = r6.getKEffect()
            if (r0 == 0) goto Ld
            java.util.List r1 = r0.getChild_effects()
            if (r1 == 0) goto Ld
            goto L11
        Ld:
            java.util.List r1 = super.getChild_effects()
        L11:
            java.lang.Class<java.util.Collection> r2 = java.util.Collection.class
            java.lang.String r3 = "com.byted.broadcast.lite"
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r2, r3)
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            r2 = r2 ^ 1
            if (r2 == 0) goto L86
            r2 = 0
            java.lang.Object r2 = r1.get(r2)
            java.lang.Class<com.ss.android.ugc.effectmanager.effect.model.Effect> r4 = com.ss.android.ugc.effectmanager.effect.model.Effect.class
            boolean r2 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r2, r4)
            if (r2 == 0) goto L3b
            if (r1 == 0) goto L33
            goto L94
        L33:
            kotlin.u r0 = new kotlin.u
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.collections.List<com.ss.android.ugc.effectmanager.effect.model.Effect>"
            r0.<init>(r1)
            throw r0
        L3b:
            java.lang.Class<java.lang.Iterable> r2 = java.lang.Iterable.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r2, r3)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r4 = 10
            int r4 = kotlin.collections.s.a(r1, r4)
            r2.<init>(r4)
            java.lang.Class<java.util.Collection> r4 = java.util.Collection.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r4, r3)
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.Iterator r1 = r1.iterator()
        L5a:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L75
            java.lang.Object r4 = r1.next()
            java.lang.Class<com.ss.ugc.effectplatform.model.Effect> r5 = com.ss.ugc.effectplatform.model.Effect.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r3)
            com.ss.ugc.effectplatform.model.Effect r4 = (com.ss.ugc.effectplatform.model.Effect) r4
            com.ss.android.ugc.effectmanager.effect.model.Effect r5 = new com.ss.android.ugc.effectmanager.effect.model.Effect
            r5.<init>(r4)
            r2.add(r5)
            goto L5a
        L75:
            java.lang.Class<java.util.List> r1 = java.util.List.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r1, r3)
            java.util.List r1 = (java.util.List) r1
            if (r0 == 0) goto L82
            r0.setChild_effects(r1)
        L82:
            super.setChild_effects(r1)
            goto L94
        L86:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.Class<java.util.List> r1 = java.util.List.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r3)
            r1 = r0
            java.util.List r1 = (java.util.List) r1
        L94:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.effectmanager.effect.model.Effect.getChildEffects():java.util.List");
    }

    public final void setChildEffects(List<? extends Effect> list) {
        List<? extends com.ss.ugc.effectplatform.model.Effect> value = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(value, "value");
        com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setChild_effects(value);
        }
        super.setChild_effects(value);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public String getParentId() {
        return super.getParentId();
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public void setParentId(String str) {
        super.setParentId(str);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public int getEffectType() {
        return super.getEffectType();
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public void setEffectType(int i) {
        super.setEffectType(i);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public String getDesignerId() {
        return super.getDesignerId();
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public void setDesignerId(String value) {
        l.d(value, "value");
        super.setDesignerId(value);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public String getDesignerEncryptedId() {
        return super.getDesignerEncryptedId();
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public void setDesignerEncryptedId(String value) {
        l.d(value, "value");
        super.setDesignerEncryptedId(value);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public String getSdkExtra() {
        return super.getSdkExtra();
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public void setSdkExtra(String value) {
        l.d(value, "value");
        super.setSdkExtra(value);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public String getAdRawData() {
        return super.getAdRawData();
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public void setAdRawData(String value) {
        l.d(value, "value");
        super.setAdRawData(value);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public boolean isBusiness() {
        return super.isBusiness();
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public void setBusiness(boolean z) {
        super.setBusiness(z);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public String getIopId() {
        return super.getIopId();
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public void setIopId(String value) {
        l.d(value, "value");
        super.setIopId(value);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public boolean isIsIop() {
        return super.isIsIop();
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public void setIsIop(boolean z) {
        super.setIsIop(z);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public String getResourceId() {
        return super.getResourceId();
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public void setResourceId(String value) {
        l.d(value, "value");
        super.setResourceId(value);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public List<String> getBindIds() {
        return super.getBindIds();
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public void setBindIds(List<String> list) {
        super.setBindIds((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public long getPublishTime() {
        return super.getPublishTime();
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public void setPublishTime(long j) {
        super.setPublishTime(j);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public String getGradeKey() {
        return super.getGradeKey();
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public void setGradeKey(String value) {
        l.d(value, "value");
        super.setGradeKey(value);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public String getDevicePlatform() {
        return super.getDevicePlatform();
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public void setDevicePlatform(String value) {
        l.d(value, "value");
        super.setDevicePlatform(value);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public String getModelNames() {
        return super.getModelNames();
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public void setModelNames(String str) {
        super.setModelNames(str);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public String getComposerParams() {
        return super.getComposerParams();
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate
    public void setComposerParams(String value) {
        l.d(value, "value");
        super.setComposerParams(value);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.EffectTemplate, com.ss.ugc.effectplatform.model.Effect, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        l.d(dest, "dest");
        if (getKEffect() != null) {
            com.ss.ugc.effectplatform.model.Effect kEffect = getKEffect();
            if (kEffect != null) {
                kEffect.writeToParcel(dest, flags);
                return;
            }
            return;
        }
        super.writeToParcel(dest, flags);
    }

    /* compiled from: Effect.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u001d\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"com/ss/android/ugc/effectmanager/effect/model/Effect$Companion$CREATOR$1", "Landroid/os/Parcelable$Creator;", "Lcom/ss/android/ugc/effectmanager/effect/model/Effect;", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/ss/android/ugc/effectmanager/effect/model/Effect;", "effectmanager_release"}, k = 1, mv = {1, 1, 15})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class b implements Parcelable.Creator<Effect> {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Effect createFromParcel(Parcel parcel) {
            l.d(parcel, "parcel");
            com.ss.ugc.effectplatform.model.Effect effect = null;
            try {
                Object obj = com.ss.ugc.effectplatform.model.Effect.class.getField("CREATOR").get(null);
                if (!ZeusTransformUtils.instanceOf(obj, Parcelable.Creator.class)) {
                    obj = null;
                }
                Parcelable.Creator creator = (Parcelable.Creator) ZeusTransformUtils.preCheckCast(obj, Parcelable.Creator.class, "com.byted.broadcast.lite");
                Object createFromParcel = creator != null ? creator.createFromParcel(parcel) : null;
                if (!ZeusTransformUtils.instanceOf(createFromParcel, com.ss.ugc.effectplatform.model.Effect.class)) {
                    createFromParcel = null;
                }
                effect = (com.ss.ugc.effectplatform.model.Effect) ZeusTransformUtils.preCheckCast(createFromParcel, com.ss.ugc.effectplatform.model.Effect.class, "com.byted.broadcast.lite");
            } catch (Exception e2) {
                EPLog.a("createFromParcel", "get creator failed!", (Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, "com.byted.broadcast.lite"));
            }
            return new Effect(effect);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Effect[] newArray(int i) {
            return new Effect[i];
        }
    }
}
