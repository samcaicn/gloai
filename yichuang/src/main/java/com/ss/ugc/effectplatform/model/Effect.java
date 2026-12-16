package com.ss.ugc.effectplatform.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ugc.effectplatform.EffectPlatformEncryptor;
import com.ss.ugc.effectplatform.IEffectPlatformEncryptor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.text.n;

/* compiled from: Effect.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\bz\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000 ³\u00012\u00020\u0001:\u0002³\u0001B¹\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010 \u001a\u00020\u0003\u0012\b\b\u0002\u0010!\u001a\u00020\u0003\u0012\b\b\u0002\u0010\"\u001a\u00020\u0003\u0012\b\b\u0002\u0010#\u001a\u00020$\u0012\b\b\u0002\u0010%\u001a\u00020\u0003\u0012\b\b\u0002\u0010&\u001a\u00020$\u0012\b\b\u0002\u0010'\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\b\u0002\u0010)\u001a\u00020*\u0012\b\b\u0002\u0010+\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\b\u0002\u0010.\u001a\u00020\u0003\u0012\b\b\u0002\u0010/\u001a\u00020\u0003\u0012\b\b\u0002\u00100\u001a\u00020$\u0012\b\b\u0002\u00101\u001a\u00020\u0003\u0012\b\b\u0002\u00102\u001a\u00020\u0003\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u00107J\n\u0010¢\u0001\u001a\u00020\u0010HÖ\u0001J\u0016\u0010£\u0001\u001a\u00020$2\n\u0010¤\u0001\u001a\u0005\u0018\u00010¥\u0001H\u0096\u0002J\u0011\u0010¦\u0001\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0003\b§\u0001J\u0015\u0010¨\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0000¢\u0006\u0003\b©\u0001J\u0015\u0010ª\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0000¢\u0006\u0003\b«\u0001J\t\u0010¬\u0001\u001a\u00020\u0010H\u0016J\t\u0010\u00ad\u0001\u001a\u00020\u0003H\u0016J\u001e\u0010®\u0001\u001a\u00030¯\u00012\b\u0010°\u0001\u001a\u00030±\u00012\u0007\u0010²\u0001\u001a\u00020\u0010HÖ\u0001R\u0010\u00104\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010!\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010=\"\u0004\bA\u0010?R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010=\"\u0004\bC\u0010?R\"\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010=\"\u0004\bE\u0010?R\"\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010=\"\u0004\bG\u0010?R\u001a\u0010\"\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u00109\"\u0004\bI\u0010;R\u001a\u0010\u001b\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u00109\"\u0004\bK\u0010;R\u001a\u0010\u001a\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u00109\"\u0004\bM\u0010;R\u001a\u0010\u001c\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u00109\"\u0004\bO\u0010;R\u001a\u0010\t\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u00109\"\u0004\bQ\u0010;R\u001a\u0010\u0018\u001a\u00020\u0010X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u00109\"\u0004\bW\u0010;R\u001a\u0010\n\u001a\u00020\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u001a\u0010+\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u00109\"\u0004\b]\u0010;R\u001a\u0010\u0007\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u00109\"\u0004\b_\u0010;R\u001a\u0010\u000e\u001a\u00020\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010Y\"\u0004\ba\u0010[R\u001a\u0010\u000f\u001a\u00020\u0010X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010S\"\u0004\bc\u0010UR\u001a\u0010\r\u001a\u00020\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010Y\"\u0004\be\u0010[R\u001a\u0010\f\u001a\u00020\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010Y\"\u0004\bg\u0010[R\u001a\u0010\b\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u00109\"\u0004\bi\u0010;R\u001a\u0010%\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bj\u00109\"\u0004\bk\u0010;R\u001a\u00100\u001a\u00020$X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010l\"\u0004\bm\u0010nR\u001a\u0010#\u001a\u00020$X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010l\"\u0004\bo\u0010nR\u001a\u0010&\u001a\u00020$X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010l\"\u0004\bp\u0010nR\u001e\u0010q\u001a\u0004\u0018\u00010\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u00109\"\u0004\bs\u0010;R\u001c\u00105\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u00109\"\u0004\bu\u0010;R\"\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bv\u0010=\"\u0004\bw\u0010?R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bx\u00109\"\u0004\by\u0010;R\u001c\u00106\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u00109\"\u0004\b{\u0010;R\u001a\u00101\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b|\u00109\"\u0004\b}\u0010;R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b~\u00109\"\u0004\b\u007f\u0010;R\u001e\u0010)\u001a\u00020*X\u0096\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001e\u00103\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0084\u0001\u00109\"\u0005\b\u0085\u0001\u0010;R%\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058VX\u0096\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0087\u0001\u0010=\"\u0005\b\u0088\u0001\u0010?R$\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0089\u0001\u0010=\"\u0005\b\u008a\u0001\u0010?R\u001c\u0010'\u001a\u00020\u0003X\u0096\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008b\u0001\u00109\"\u0005\b\u008c\u0001\u0010;R\u001c\u0010\u001d\u001a\u00020\u0003X\u0096\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008d\u0001\u00109\"\u0005\b\u008e\u0001\u0010;R\u001c\u0010 \u001a\u00020\u0003X\u0096\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008f\u0001\u00109\"\u0005\b\u0090\u0001\u0010;R\u001c\u00102\u001a\u00020\u0003X\u0096\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0091\u0001\u00109\"\u0005\b\u0092\u0001\u0010;R\u001c\u0010\u0019\u001a\u00020\u0010X\u0096\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0093\u0001\u0010S\"\u0005\b\u0094\u0001\u0010UR$\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005X\u0096\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0095\u0001\u0010=\"\u0005\b\u0096\u0001\u0010?R\u001c\u0010\u0014\u001a\u00020\u0003X\u0096\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0097\u0001\u00109\"\u0005\b\u0098\u0001\u0010;R%\u0010\u0099\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058VX\u0096\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009a\u0001\u0010=\"\u0005\b\u009b\u0001\u0010?R$\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009c\u0001\u0010=\"\u0005\b\u009d\u0001\u0010?R\u001c\u0010/\u001a\u00020\u0003X\u0096\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009e\u0001\u00109\"\u0005\b\u009f\u0001\u0010;R\u001c\u0010.\u001a\u00020\u0003X\u0096\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b \u0001\u00109\"\u0005\b¡\u0001\u0010;¨\u0006´\u0001"}, d2 = {"Lcom/ss/ugc/effectplatform/model/Effect;", "Lcom/ss/ugc/effectplatform/model/AndroidParcelable;", "name", "", "_requirements", "", "requirements_sec", "hint", "id", "effect_id", "file_url", "Lcom/ss/ugc/effectplatform/model/UrlModel;", "icon_url", "hint_icon", "hint_file", "hint_file_format", "", "_type", "types_sec", "tags", "tags_updated_at", "children", "child_effects", "parent", TextureRenderKeys.KEY_IS_EFFECT_TYPE, "source", "designer_id", "designer_encrypted_id", "device_platform", "schema", "music", "extra", "sdk_extra", "ad_raw_data", "composer_params", "is_busi", "", "iop_id", "is_iop", "resource_id", "bind_ids", "ptime", "", "grade_key", "challenge", "composerPath", "zipPath", "unzipPath", "isDownloaded", "panel", "searchType", "recId", "_model_names", "model_names_sec", "original_effect_id", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/ugc/effectplatform/model/UrlModel;Lcom/ss/ugc/effectplatform/model/UrlModel;Lcom/ss/ugc/effectplatform/model/UrlModel;Lcom/ss/ugc/effectplatform/model/UrlModel;ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/util/List;JLjava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAd_raw_data", "()Ljava/lang/String;", "setAd_raw_data", "(Ljava/lang/String;)V", "getBind_ids", "()Ljava/util/List;", "setBind_ids", "(Ljava/util/List;)V", "getChallenge", "setChallenge", "getChild_effects", "setChild_effects", "getChildren", "setChildren", "getComposerPath", "setComposerPath", "getComposer_params", "setComposer_params", "getDesigner_encrypted_id", "setDesigner_encrypted_id", "getDesigner_id", "setDesigner_id", "getDevice_platform", "setDevice_platform", "getEffect_id", "setEffect_id", "getEffect_type", "()I", "setEffect_type", "(I)V", "getExtra", "setExtra", "getFile_url", "()Lcom/ss/ugc/effectplatform/model/UrlModel;", "setFile_url", "(Lcom/ss/ugc/effectplatform/model/UrlModel;)V", "getGrade_key", "setGrade_key", "getHint", "setHint", "getHint_file", "setHint_file", "getHint_file_format", "setHint_file_format", "getHint_icon", "setHint_icon", "getIcon_url", "setIcon_url", "getId", "setId", "getIop_id", "setIop_id", "()Z", "setDownloaded", "(Z)V", "set_busi", "set_iop", "model_names", "getModel_names", "setModel_names", "getModel_names_sec", "setModel_names_sec", "getMusic", "setMusic", "getName", "setName", "getOriginal_effect_id", "setOriginal_effect_id", "getPanel", "setPanel", "getParent", "setParent", "getPtime", "()J", "setPtime", "(J)V", "getRecId", "setRecId", "requirements", "getRequirements", "setRequirements", "getRequirements_sec", "setRequirements_sec", "getResource_id", "setResource_id", "getSchema", "setSchema", "getSdk_extra", "setSdk_extra", "getSearchType", "setSearchType", "getSource", "setSource", "getTags", "setTags", "getTags_updated_at", "setTags_updated_at", "types", "getTypes", "setTypes", "getTypes_sec", "setTypes_sec", "getUnzipPath", "setUnzipPath", "getZipPath", "setZipPath", "describeContents", "equals", "other", "", "getInternalModelNames", "getInternalModelNames$effect_model_release", "getInternalRequirements", "getInternalRequirements$effect_model_release", "getInternalType", "getInternalType$effect_model_release", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Companion", "effect_model_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class Effect implements AndroidParcelable {
    private String _model_names;
    private List<String> _requirements;
    private List<String> _type;
    private String ad_raw_data;
    private List<String> bind_ids;
    private List<String> challenge;
    private List<? extends Effect> child_effects;
    private List<String> children;
    private List<String> composerPath;
    private String composer_params;
    private String designer_encrypted_id;
    private String designer_id;
    private String device_platform;
    private String effect_id;
    private int effect_type;
    private String extra;
    private UrlModel file_url;
    private String grade_key;
    private String hint;
    private UrlModel hint_file;
    private int hint_file_format;
    private UrlModel hint_icon;
    private UrlModel icon_url;
    private String id;
    private String iop_id;
    private boolean isDownloaded;
    private boolean is_busi;
    private boolean is_iop;
    private String model_names;
    private String model_names_sec;
    private List<String> music;
    private String name;
    private String original_effect_id;
    private String panel;
    private String parent;
    private long ptime;
    private String recId;
    private List<String> requirements;
    private List<String> requirements_sec;
    private String resource_id;
    private String schema;
    private String sdk_extra;
    private String searchType;
    private int source;
    private List<String> tags;
    private String tags_updated_at;
    private List<String> types;
    private List<String> types_sec;
    private String unzipPath;
    private String zipPath;

    /* renamed from: Companion, reason: from kotlin metadata */
    @Deprecated
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator CREATOR = new b();

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class b implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel in) {
            l.d(in, "in");
            return Effect.INSTANCE.b(in);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new Effect[i];
        }
    }

    public Effect() {
        this(null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, 0, 0, null, null, null, null, null, null, null, null, null, false, null, false, null, null, 0L, null, null, null, null, null, false, null, null, null, null, null, null, -1, 32767, null);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        l.d(parcel, "parcel");
        INSTANCE.a(this, parcel, flags);
    }

    public Effect(String name, List<String> list, List<String> list2, String hint, String id, String effect_id, UrlModel file_url, UrlModel icon_url, UrlModel hint_icon, UrlModel hint_file, int i, List<String> list3, List<String> list4, List<String> list5, String tags_updated_at, List<String> list6, List<? extends Effect> list7, String str, int i2, int i3, String designer_id, String designer_encrypted_id, String device_platform, String schema, List<String> list8, String str2, String sdk_extra, String ad_raw_data, String composer_params, boolean z, String iop_id, boolean z2, String resource_id, List<String> list9, long j, String grade_key, List<String> list10, List<String> list11, String zipPath, String unzipPath, boolean z3, String panel, String searchType, String str3, String str4, String str5, String str6) {
        List<String> _requirements = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List<String> list12 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        List<String> _type = (List) ZeusTransformUtils.wrapperContextForParams(list3, List.class, "com.byted.broadcast.lite");
        List<String> list13 = (List) ZeusTransformUtils.wrapperContextForParams(list4, List.class, "com.byted.broadcast.lite");
        List<String> list14 = (List) ZeusTransformUtils.wrapperContextForParams(list5, List.class, "com.byted.broadcast.lite");
        List<String> list15 = (List) ZeusTransformUtils.wrapperContextForParams(list6, List.class, "com.byted.broadcast.lite");
        List<? extends Effect> child_effects = (List) ZeusTransformUtils.wrapperContextForParams(list7, List.class, "com.byted.broadcast.lite");
        List<String> list16 = (List) ZeusTransformUtils.wrapperContextForParams(list8, List.class, "com.byted.broadcast.lite");
        List<String> list17 = (List) ZeusTransformUtils.wrapperContextForParams(list9, List.class, "com.byted.broadcast.lite");
        List<String> list18 = (List) ZeusTransformUtils.wrapperContextForParams(list10, List.class, "com.byted.broadcast.lite");
        List<String> list19 = (List) ZeusTransformUtils.wrapperContextForParams(list11, List.class, "com.byted.broadcast.lite");
        l.d(name, "name");
        l.d(_requirements, "_requirements");
        l.d(hint, "hint");
        l.d(id, "id");
        l.d(effect_id, "effect_id");
        l.d(file_url, "file_url");
        l.d(icon_url, "icon_url");
        l.d(hint_icon, "hint_icon");
        l.d(hint_file, "hint_file");
        l.d(_type, "_type");
        l.d(tags_updated_at, "tags_updated_at");
        l.d(child_effects, "child_effects");
        l.d(designer_id, "designer_id");
        l.d(designer_encrypted_id, "designer_encrypted_id");
        l.d(device_platform, "device_platform");
        l.d(schema, "schema");
        l.d(sdk_extra, "sdk_extra");
        l.d(ad_raw_data, "ad_raw_data");
        l.d(composer_params, "composer_params");
        l.d(iop_id, "iop_id");
        l.d(resource_id, "resource_id");
        l.d(grade_key, "grade_key");
        l.d(zipPath, "zipPath");
        l.d(unzipPath, "unzipPath");
        l.d(panel, "panel");
        l.d(searchType, "searchType");
        this.name = name;
        this._requirements = _requirements;
        this.requirements_sec = list12;
        this.hint = hint;
        this.id = id;
        this.effect_id = effect_id;
        this.file_url = file_url;
        this.icon_url = icon_url;
        this.hint_icon = hint_icon;
        this.hint_file = hint_file;
        this.hint_file_format = i;
        this._type = _type;
        this.types_sec = list13;
        this.tags = list14;
        this.tags_updated_at = tags_updated_at;
        this.children = list15;
        this.child_effects = child_effects;
        this.parent = str;
        this.effect_type = i2;
        this.source = i3;
        this.designer_id = designer_id;
        this.designer_encrypted_id = designer_encrypted_id;
        this.device_platform = device_platform;
        this.schema = schema;
        this.music = list16;
        this.extra = str2;
        this.sdk_extra = sdk_extra;
        this.ad_raw_data = ad_raw_data;
        this.composer_params = composer_params;
        this.is_busi = z;
        this.iop_id = iop_id;
        this.is_iop = z2;
        this.resource_id = resource_id;
        this.bind_ids = list17;
        this.ptime = j;
        this.grade_key = grade_key;
        this.challenge = list18;
        this.composerPath = list19;
        this.zipPath = zipPath;
        this.unzipPath = unzipPath;
        this.isDownloaded = z3;
        this.panel = panel;
        this.searchType = searchType;
        this.recId = str3;
        this._model_names = str4;
        this.model_names_sec = str5;
        this.original_effect_id = str6;
        this.requirements = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.types = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        l.d(str, "<set-?>");
        this.name = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.util.List, java.lang.String, kotlin.jvm.internal.g] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.util.List, java.lang.String, kotlin.jvm.internal.g] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ Effect(java.lang.String r45, java.util.List r46, java.util.List r47, java.lang.String r48, java.lang.String r49, java.lang.String r50, com.ss.ugc.effectplatform.model.UrlModel r51, com.ss.ugc.effectplatform.model.UrlModel r52, com.ss.ugc.effectplatform.model.UrlModel r53, com.ss.ugc.effectplatform.model.UrlModel r54, int r55, java.util.List r56, java.util.List r57, java.util.List r58, java.lang.String r59, java.util.List r60, java.util.List r61, java.lang.String r62, int r63, int r64, java.lang.String r65, java.lang.String r66, java.lang.String r67, java.lang.String r68, java.util.List r69, java.lang.String r70, java.lang.String r71, java.lang.String r72, java.lang.String r73, boolean r74, java.lang.String r75, boolean r76, java.lang.String r77, java.util.List r78, long r79, java.lang.String r81, java.util.List r82, java.util.List r83, java.lang.String r84, java.lang.String r85, boolean r86, java.lang.String r87, java.lang.String r88, java.lang.String r89, java.lang.String r90, java.lang.String r91, java.lang.String r92, int r93, int r94, kotlin.jvm.internal.g r95) {
        /*
            Method dump skipped, instructions count: 929
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.effectplatform.model.Effect.<init>(java.lang.String, java.util.List, java.util.List, java.lang.String, java.lang.String, java.lang.String, com.ss.ugc.effectplatform.model.UrlModel, com.ss.ugc.effectplatform.model.UrlModel, com.ss.ugc.effectplatform.model.UrlModel, com.ss.ugc.effectplatform.model.UrlModel, int, java.util.List, java.util.List, java.util.List, java.lang.String, java.util.List, java.util.List, java.lang.String, int, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.List, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, boolean, java.lang.String, java.util.List, long, java.lang.String, java.util.List, java.util.List, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, int, kotlin.jvm.internal.g):void");
    }

    public final List<String> getRequirements_sec() {
        return this.requirements_sec;
    }

    public final void setRequirements_sec(List<String> list) {
        this.requirements_sec = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public String getHint() {
        return this.hint;
    }

    public void setHint(String str) {
        l.d(str, "<set-?>");
        this.hint = str;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        l.d(str, "<set-?>");
        this.id = str;
    }

    public String getEffect_id() {
        return this.effect_id;
    }

    public void setEffect_id(String str) {
        l.d(str, "<set-?>");
        this.effect_id = str;
    }

    public UrlModel getFile_url() {
        return this.file_url;
    }

    public void setFile_url(UrlModel urlModel) {
        l.d(urlModel, "<set-?>");
        this.file_url = urlModel;
    }

    public UrlModel getIcon_url() {
        return this.icon_url;
    }

    public void setIcon_url(UrlModel urlModel) {
        l.d(urlModel, "<set-?>");
        this.icon_url = urlModel;
    }

    public UrlModel getHint_icon() {
        return this.hint_icon;
    }

    public void setHint_icon(UrlModel urlModel) {
        l.d(urlModel, "<set-?>");
        this.hint_icon = urlModel;
    }

    public UrlModel getHint_file() {
        return this.hint_file;
    }

    public void setHint_file(UrlModel urlModel) {
        l.d(urlModel, "<set-?>");
        this.hint_file = urlModel;
    }

    public int getHint_file_format() {
        return this.hint_file_format;
    }

    public void setHint_file_format(int i) {
        this.hint_file_format = i;
    }

    public final List<String> getTypes_sec() {
        return this.types_sec;
    }

    public final void setTypes_sec(List<String> list) {
        this.types_sec = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public List<String> getTags() {
        return this.tags;
    }

    public void setTags(List<String> list) {
        this.tags = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public String getTags_updated_at() {
        return this.tags_updated_at;
    }

    public void setTags_updated_at(String str) {
        l.d(str, "<set-?>");
        this.tags_updated_at = str;
    }

    public List<String> getChildren() {
        return this.children;
    }

    public void setChildren(List<String> list) {
        this.children = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public List<Effect> getChild_effects() {
        return this.child_effects;
    }

    public void setChild_effects(List<? extends Effect> list) {
        List<? extends Effect> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "<set-?>");
        this.child_effects = list2;
    }

    public String getParent() {
        return this.parent;
    }

    public void setParent(String str) {
        this.parent = str;
    }

    public int getEffect_type() {
        return this.effect_type;
    }

    public void setEffect_type(int i) {
        this.effect_type = i;
    }

    public int getSource() {
        return this.source;
    }

    public void setSource(int i) {
        this.source = i;
    }

    public String getDesigner_id() {
        return this.designer_id;
    }

    public void setDesigner_id(String str) {
        l.d(str, "<set-?>");
        this.designer_id = str;
    }

    public String getDesigner_encrypted_id() {
        return this.designer_encrypted_id;
    }

    public void setDesigner_encrypted_id(String str) {
        l.d(str, "<set-?>");
        this.designer_encrypted_id = str;
    }

    public String getDevice_platform() {
        return this.device_platform;
    }

    public void setDevice_platform(String str) {
        l.d(str, "<set-?>");
        this.device_platform = str;
    }

    public String getSchema() {
        return this.schema;
    }

    public void setSchema(String str) {
        l.d(str, "<set-?>");
        this.schema = str;
    }

    public List<String> getMusic() {
        return this.music;
    }

    public void setMusic(List<String> list) {
        this.music = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public String getExtra() {
        return this.extra;
    }

    public void setExtra(String str) {
        this.extra = str;
    }

    public String getSdk_extra() {
        return this.sdk_extra;
    }

    public void setSdk_extra(String str) {
        l.d(str, "<set-?>");
        this.sdk_extra = str;
    }

    public String getAd_raw_data() {
        return this.ad_raw_data;
    }

    public void setAd_raw_data(String str) {
        l.d(str, "<set-?>");
        this.ad_raw_data = str;
    }

    public String getComposer_params() {
        return this.composer_params;
    }

    public void setComposer_params(String str) {
        l.d(str, "<set-?>");
        this.composer_params = str;
    }

    /* renamed from: is_busi, reason: from getter */
    public boolean getIs_busi() {
        return this.is_busi;
    }

    public void set_busi(boolean z) {
        this.is_busi = z;
    }

    public String getIop_id() {
        return this.iop_id;
    }

    public void setIop_id(String str) {
        l.d(str, "<set-?>");
        this.iop_id = str;
    }

    /* renamed from: is_iop, reason: from getter */
    public boolean getIs_iop() {
        return this.is_iop;
    }

    public void set_iop(boolean z) {
        this.is_iop = z;
    }

    public String getResource_id() {
        return this.resource_id;
    }

    public void setResource_id(String str) {
        l.d(str, "<set-?>");
        this.resource_id = str;
    }

    public List<String> getBind_ids() {
        return this.bind_ids;
    }

    public void setBind_ids(List<String> list) {
        this.bind_ids = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public long getPtime() {
        return this.ptime;
    }

    public void setPtime(long j) {
        this.ptime = j;
    }

    public String getGrade_key() {
        return this.grade_key;
    }

    public void setGrade_key(String str) {
        l.d(str, "<set-?>");
        this.grade_key = str;
    }

    public List<String> getChallenge() {
        return this.challenge;
    }

    public void setChallenge(List<String> list) {
        this.challenge = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public List<String> getComposerPath() {
        return this.composerPath;
    }

    public void setComposerPath(List<String> list) {
        this.composerPath = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public String getZipPath() {
        return this.zipPath;
    }

    public void setZipPath(String str) {
        l.d(str, "<set-?>");
        this.zipPath = str;
    }

    public String getUnzipPath() {
        return this.unzipPath;
    }

    public void setUnzipPath(String str) {
        l.d(str, "<set-?>");
        this.unzipPath = str;
    }

    /* renamed from: isDownloaded, reason: from getter */
    public boolean getIsDownloaded() {
        return this.isDownloaded;
    }

    public void setDownloaded(boolean z) {
        this.isDownloaded = z;
    }

    public String getPanel() {
        return this.panel;
    }

    public void setPanel(String str) {
        l.d(str, "<set-?>");
        this.panel = str;
    }

    public String getSearchType() {
        return this.searchType;
    }

    public void setSearchType(String str) {
        l.d(str, "<set-?>");
        this.searchType = str;
    }

    public String getRecId() {
        return this.recId;
    }

    public void setRecId(String str) {
        this.recId = str;
    }

    public String getModel_names_sec() {
        return this.model_names_sec;
    }

    public void setModel_names_sec(String str) {
        this.model_names_sec = str;
    }

    public String getOriginal_effect_id() {
        return this.original_effect_id;
    }

    public void setOriginal_effect_id(String str) {
        this.original_effect_id = str;
    }

    public void setRequirements(List<String> list) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "<set-?>");
        this.requirements = list2;
    }

    public List<String> getRequirements() {
        List<String> list;
        List<String> list2;
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(this.requirements_sec, Collection.class, "com.byted.broadcast.lite");
        if (!(collection == null || collection.isEmpty()) && ((list = this.requirements_sec) == null || list.size() != this._requirements.size())) {
            IEffectPlatformEncryptor a = EffectPlatformEncryptor.a.a();
            if (a == null || (list2 = com.ss.ugc.effectplatform.d.a(a, this.requirements_sec)) == null) {
                list2 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
            }
            this._requirements = list2;
        }
        if (this._requirements.isEmpty()) {
            return this.requirements;
        }
        return this._requirements;
    }

    public void setTypes(List<String> list) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "<set-?>");
        this.types = list2;
    }

    public List<String> getTypes() {
        List<String> list;
        List<String> list2;
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(this.types_sec, Collection.class, "com.byted.broadcast.lite");
        if (!(collection == null || collection.isEmpty()) && ((list = this.types_sec) == null || list.size() != this._type.size())) {
            IEffectPlatformEncryptor a = EffectPlatformEncryptor.a.a();
            if (a == null || (list2 = com.ss.ugc.effectplatform.d.a(a, this.types_sec)) == null) {
                list2 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
            }
            this._type = list2;
        }
        if (this._type.isEmpty()) {
            return this.types;
        }
        return this._type;
    }

    public final void setModel_names(String str) {
        this.model_names = str;
    }

    public final String getModel_names() {
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(this._model_names, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || n.a(charSequence)) {
            CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(getModel_names_sec(), CharSequence.class, "com.byted.broadcast.lite");
            if (!(charSequence2 == null || n.a(charSequence2))) {
                IEffectPlatformEncryptor a = EffectPlatformEncryptor.a.a();
                this._model_names = a != null ? a.a(getModel_names_sec()) : null;
            }
        }
        CharSequence charSequence3 = (CharSequence) ZeusTransformUtils.preCheckCast(this._model_names, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence3 == null || n.a(charSequence3)) {
            return this.model_names;
        }
        return this._model_names;
    }

    public boolean equals(Object other) {
        if (((Effect) ZeusTransformUtils.preCheckCast(this, Effect.class, "com.byted.broadcast.lite")) == other) {
            return true;
        }
        return (!ZeusTransformUtils.instanceOf(other, Effect.class) || (l.a((Object) getId(), (Object) ((Effect) ZeusTransformUtils.preCheckCast(other, Effect.class, "com.byted.broadcast.lite")).getId()) ^ true) || (l.a((Object) getEffect_id(), (Object) ((Effect) ZeusTransformUtils.preCheckCast(other, Effect.class, "com.byted.broadcast.lite")).getEffect_id()) ^ true) || (l.a((Object) getResource_id(), (Object) ((Effect) ZeusTransformUtils.preCheckCast(other, Effect.class, "com.byted.broadcast.lite")).getResource_id()) ^ true)) ? false : true;
    }

    public int hashCode() {
        return (((getId().hashCode() * 31) + getEffect_id().hashCode()) * 31) + getResource_id().hashCode();
    }

    public String toString() {
        return "Effect(name='" + getName() + "', _requirements=" + this._requirements + ", requirements_sec=" + this.requirements_sec + ", hint='" + getHint() + "', id='" + getId() + "', original_effect_id='" + getOriginal_effect_id() + "', effect_id='" + getEffect_id() + "', file_url=" + getFile_url() + ", icon_url=" + getIcon_url() + ", hint_icon=" + getHint_icon() + ", hint_file=" + getHint_file() + ", hint_file_format=" + getHint_file_format() + ", _type=" + this._type + ", types_sec=" + this.types_sec + ", tags=" + getTags() + ", tags_updated_at='" + getTags_updated_at() + "', children=" + getChildren() + ", child_effects=" + getChild_effects() + ", parent=" + getParent() + ", effect_type=" + getEffect_type() + ", source=" + getSource() + ", designer_id='" + getDesigner_id() + "', designer_encrypted_id='" + getDesigner_encrypted_id() + "', device_platform='" + getDevice_platform() + "', schema='" + getSchema() + "', music=" + getMusic() + ", extra='" + getExtra() + "', sdk_extra='" + getSdk_extra() + "', ad_raw_data='" + getAd_raw_data() + "', composer_params='" + getComposer_params() + "', is_busi=" + getIs_busi() + ", iop_id='" + getIop_id() + "', is_iop=" + getIs_iop() + ", resource_id='" + getResource_id() + "', bind_ids=" + getBind_ids() + ", publish_time=" + getPtime() + ", grade_key='" + getGrade_key() + "', composerPath=" + getComposerPath() + ", zipPath='" + getZipPath() + "', unzipPath='" + getUnzipPath() + "', isDownloaded=" + getIsDownloaded() + ", panel='" + getPanel() + "', recId=" + getRecId() + ", _model_names=" + this._model_names + ", model_names_sec='" + getModel_names_sec() + "')";
    }

    public final List<String> getInternalRequirements$effect_model_release() {
        return this._requirements;
    }

    public final List<String> getInternalType$effect_model_release() {
        return this._type;
    }

    /* renamed from: getInternalModelNames$effect_model_release, reason: from getter */
    public final String get_model_names() {
        return this._model_names;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Effect.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/ss/ugc/effectplatform/model/Effect$Companion;", "Lcom/ss/ugc/effectplatform/model/AndroidEffectParceler;", "()V", "effect_model_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.model.Effect$a, reason: from kotlin metadata */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class Companion extends AndroidEffectParceler {
        private Companion() {
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
