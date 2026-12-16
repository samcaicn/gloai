package com.ss.ugc.effectplatform.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.l;

/* compiled from: AndroidParcelize.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001c\u0010\u0007\u001a\u00020\b*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/ss/ugc/effectplatform/model/AndroidEffectParceler;", "Lkotlinx/android/parcel/Parceler;", "Lcom/ss/ugc/effectplatform/model/Effect;", "()V", "create", "parcel", "Landroid/os/Parcel;", "write", "", "flags", "", "effect_model_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.model.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class AndroidEffectParceler {
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Effect b(Parcel parcel) {
        List list;
        Parcel parcel2 = parcel;
        l.d(parcel2, "parcel");
        String readString = parcel.readString();
        ArrayList<String> createStringArrayList = parcel.createStringArrayList();
        ArrayList<String> createStringArrayList2 = parcel.createStringArrayList();
        String readString2 = parcel.readString();
        String readString3 = parcel.readString();
        String readString4 = parcel.readString();
        Parcelable readParcelable = parcel2.readParcelable(Effect.class.getClassLoader());
        if (readParcelable == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.ss.ugc.effectplatform.model.UrlModel");
        }
        UrlModel urlModel = (UrlModel) ZeusTransformUtils.preCheckCast(readParcelable, UrlModel.class, "com.byted.broadcast.lite");
        Parcelable readParcelable2 = parcel2.readParcelable(Effect.class.getClassLoader());
        if (readParcelable2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.ss.ugc.effectplatform.model.UrlModel");
        }
        UrlModel urlModel2 = (UrlModel) ZeusTransformUtils.preCheckCast(readParcelable2, UrlModel.class, "com.byted.broadcast.lite");
        Parcelable readParcelable3 = parcel2.readParcelable(Effect.class.getClassLoader());
        if (readParcelable3 == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.ss.ugc.effectplatform.model.UrlModel");
        }
        UrlModel urlModel3 = (UrlModel) ZeusTransformUtils.preCheckCast(readParcelable3, UrlModel.class, "com.byted.broadcast.lite");
        Parcelable readParcelable4 = parcel2.readParcelable(Effect.class.getClassLoader());
        if (readParcelable4 == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.ss.ugc.effectplatform.model.UrlModel");
        }
        UrlModel urlModel4 = (UrlModel) ZeusTransformUtils.preCheckCast(readParcelable4, UrlModel.class, "com.byted.broadcast.lite");
        int readInt = parcel.readInt();
        ArrayList<String> createStringArrayList3 = parcel.createStringArrayList();
        ArrayList<String> createStringArrayList4 = parcel.createStringArrayList();
        ArrayList<String> createStringArrayList5 = parcel.createStringArrayList();
        String readString5 = parcel.readString();
        ArrayList<String> createStringArrayList6 = parcel.createStringArrayList();
        int readInt2 = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt2);
        while (readInt2 != 0) {
            Parcelable readParcelable5 = parcel2.readParcelable(Effect.class.getClassLoader());
            if (readParcelable5 == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.ss.ugc.effectplatform.model.Effect");
            }
            arrayList.add((Effect) ZeusTransformUtils.preCheckCast(readParcelable5, Effect.class, "com.byted.broadcast.lite"));
            readInt2--;
            parcel2 = parcel;
        }
        if (readString == null) {
            readString = "";
        }
        if (createStringArrayList == null) {
            createStringArrayList = new ArrayList<>();
        }
        List list2 = (List) ZeusTransformUtils.preCheckCast(createStringArrayList, List.class, "com.byted.broadcast.lite");
        List list3 = (List) ZeusTransformUtils.preCheckCast(createStringArrayList2, List.class, "com.byted.broadcast.lite");
        if (readString2 == null) {
            readString2 = "";
        }
        if (readString3 == null) {
            readString3 = "";
        }
        String str = readString4 != null ? readString4 : "";
        if (createStringArrayList3 != null) {
            list = (List) ZeusTransformUtils.preCheckCast(createStringArrayList3, List.class, "com.byted.broadcast.lite");
        } else {
            list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        }
        List list4 = list;
        List list5 = (List) ZeusTransformUtils.preCheckCast(createStringArrayList4, List.class, "com.byted.broadcast.lite");
        List list6 = (List) ZeusTransformUtils.preCheckCast(createStringArrayList5, List.class, "com.byted.broadcast.lite");
        String str2 = readString5 != null ? readString5 : "";
        List list7 = (List) ZeusTransformUtils.preCheckCast(createStringArrayList6, List.class, "com.byted.broadcast.lite");
        List list8 = (List) ZeusTransformUtils.preCheckCast(arrayList, List.class, "com.byted.broadcast.lite");
        String readString6 = parcel.readString();
        int readInt3 = parcel.readInt();
        int readInt4 = parcel.readInt();
        String readString7 = parcel.readString();
        String str3 = readString7 != null ? readString7 : "";
        String readString8 = parcel.readString();
        String str4 = readString8 != null ? readString8 : "";
        String readString9 = parcel.readString();
        String str5 = readString9 != null ? readString9 : "";
        String readString10 = parcel.readString();
        String str6 = readString10 != null ? readString10 : "";
        List list9 = (List) ZeusTransformUtils.preCheckCast(parcel.createStringArrayList(), List.class, "com.byted.broadcast.lite");
        String readString11 = parcel.readString();
        String readString12 = parcel.readString();
        String str7 = readString12 != null ? readString12 : "";
        String readString13 = parcel.readString();
        String str8 = readString13 != null ? readString13 : "";
        String readString14 = parcel.readString();
        String str9 = readString14 != null ? readString14 : "";
        boolean z = parcel.readInt() == 1;
        String readString15 = parcel.readString();
        String str10 = readString15 != null ? readString15 : "";
        boolean z2 = parcel.readInt() == 1;
        String readString16 = parcel.readString();
        String str11 = readString16 != null ? readString16 : "";
        List list10 = (List) ZeusTransformUtils.preCheckCast(parcel.createStringArrayList(), List.class, "com.byted.broadcast.lite");
        long readLong = parcel.readLong();
        String readString17 = parcel.readString();
        String str12 = readString17 != null ? readString17 : "";
        List list11 = (List) ZeusTransformUtils.preCheckCast(parcel.createStringArrayList(), List.class, "com.byted.broadcast.lite");
        List list12 = (List) ZeusTransformUtils.preCheckCast(parcel.createStringArrayList(), List.class, "com.byted.broadcast.lite");
        String readString18 = parcel.readString();
        String str13 = readString18 != null ? readString18 : "";
        String readString19 = parcel.readString();
        String str14 = readString19 != null ? readString19 : "";
        boolean z3 = parcel.readInt() == 1;
        String readString20 = parcel.readString();
        String str15 = readString20 != null ? readString20 : "";
        String readString21 = parcel.readString();
        Effect effect = new Effect(readString, list2, list3, readString2, readString3, str, urlModel, urlModel2, urlModel3, urlModel4, readInt, list4, list5, list6, str2, list7, list8, readString6, readInt3, readInt4, str3, str4, str5, str6, list9, readString11, str7, str8, str9, z, str10, z2, str11, list10, readLong, str12, list11, list12, str13, str14, z3, str15, readString21 != null ? readString21 : "", parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        ArrayList<String> createStringArrayList7 = parcel.createStringArrayList();
        if (createStringArrayList7 == null) {
            createStringArrayList7 = new ArrayList<>();
        }
        effect.setRequirements((List) ZeusTransformUtils.preCheckCast(createStringArrayList7, List.class, "com.byted.broadcast.lite"));
        ArrayList<String> createStringArrayList8 = parcel.createStringArrayList();
        if (createStringArrayList8 == null) {
            createStringArrayList8 = new ArrayList<>();
        }
        effect.setTypes((List) ZeusTransformUtils.preCheckCast(createStringArrayList8, List.class, "com.byted.broadcast.lite"));
        effect.setModel_names(parcel.readString());
        return effect;
    }

    public void a(Effect write, Parcel parcel, int i) {
        l.d(write, "$this$write");
        l.d(parcel, "parcel");
        parcel.writeString(write.getName());
        parcel.writeStringList(write.getInternalRequirements$effect_model_release());
        parcel.writeStringList(write.getRequirements_sec());
        parcel.writeString(write.getHint());
        parcel.writeString(write.getId());
        parcel.writeString(write.getEffect_id());
        parcel.writeParcelable((Parcelable) ZeusTransformUtils.preCheckCast(write.getFile_url(), Parcelable.class, "com.byted.broadcast.lite"), i);
        parcel.writeParcelable((Parcelable) ZeusTransformUtils.preCheckCast(write.getIcon_url(), Parcelable.class, "com.byted.broadcast.lite"), i);
        parcel.writeParcelable((Parcelable) ZeusTransformUtils.preCheckCast(write.getHint_icon(), Parcelable.class, "com.byted.broadcast.lite"), i);
        parcel.writeParcelable((Parcelable) ZeusTransformUtils.preCheckCast(write.getHint_file(), Parcelable.class, "com.byted.broadcast.lite"), i);
        parcel.writeInt(write.getHint_file_format());
        parcel.writeStringList(write.getInternalType$effect_model_release());
        parcel.writeStringList(write.getTypes_sec());
        parcel.writeStringList(write.getTags());
        parcel.writeString(write.getTags_updated_at());
        parcel.writeStringList(write.getChildren());
        List<Effect> child_effects = write.getChild_effects();
        parcel.writeInt(child_effects.size());
        Iterator<Effect> it = child_effects.iterator();
        while (it.hasNext()) {
            parcel.writeParcelable((Parcelable) ZeusTransformUtils.preCheckCast((Effect) ZeusTransformUtils.preCheckCast(it.next(), Effect.class, "com.byted.broadcast.lite"), Parcelable.class, "com.byted.broadcast.lite"), i);
        }
        parcel.writeString(write.getParent());
        parcel.writeInt(write.getEffect_type());
        parcel.writeInt(write.getSource());
        parcel.writeString(write.getDesigner_id());
        parcel.writeString(write.getDesigner_encrypted_id());
        parcel.writeString(write.getDevice_platform());
        parcel.writeString(write.getSchema());
        parcel.writeStringList(write.getMusic());
        parcel.writeString(write.getExtra());
        parcel.writeString(write.getSdk_extra());
        parcel.writeString(write.getAd_raw_data());
        parcel.writeString(write.getComposer_params());
        parcel.writeInt(write.getIs_busi() ? 1 : 0);
        parcel.writeString(write.getIop_id());
        parcel.writeInt(write.getIs_iop() ? 1 : 0);
        parcel.writeString(write.getResource_id());
        parcel.writeStringList(write.getBind_ids());
        parcel.writeLong(write.getPtime());
        parcel.writeString(write.getGrade_key());
        parcel.writeStringList(write.getChallenge());
        parcel.writeStringList(write.getComposerPath());
        parcel.writeString(write.getZipPath());
        parcel.writeString(write.getUnzipPath());
        parcel.writeInt(write.getIsDownloaded() ? 1 : 0);
        parcel.writeString(write.getPanel());
        parcel.writeString(write.getSearchType());
        parcel.writeString(write.getRecId());
        parcel.writeString(write.get_model_names());
        parcel.writeString(write.getModel_names_sec());
        parcel.writeString(write.getOriginal_effect_id());
        parcel.writeStringList(write.getRequirements());
        parcel.writeStringList(write.getTypes());
        parcel.writeString(write.getModel_names());
    }
}
