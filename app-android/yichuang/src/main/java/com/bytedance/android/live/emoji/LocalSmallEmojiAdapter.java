package com.bytedance.android.live.emoji;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LocalSmallEmojiAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\u0018\u0000 #2\u00020\u0001:\u0001#B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000bH\u0016J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000bH\u0002J\u0012\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0007H\u0002J\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u000bH\u0002J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0007H\u0016J\u001e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\r2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000bH\u0016J&\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\r2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010!2\u0006\u0010\"\u001a\u00020\u000bH\u0016R\u0018\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\bR\u001c\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/bytedance/android/live/emoji/LocalSmallEmojiAdapter;", "Lcom/bytedance/android/live/emoji/ISmallEmojiAdapter;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "sEmojiIndexNameArray", "", "", "[Ljava/lang/String;", "sEmojiNameIdMap", "", "", "sEmojiNameList", "", "check", "", "getAllEmojiCount", "getEmojiResourceMd5", "getIdByIndex", "index", "getIdByText", "text", "getRealDrawable", "Landroid/graphics/drawable/Drawable;", "getText", "isValidEmojiText", "", "loadBaseEmoji", "Lcom/bytedance/android/live/base/model/emoji/BaseEmoji;", "startIndex", "size", "loadBaseEmojiAndEnsureSize", "textList", "", "minSize", "Companion", "liveemoji-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.emoji.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LocalSmallEmojiAdapter implements ISmallEmojiAdapter {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4182a = new a(null);
    private static final Integer[] e = {Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.im_e1, "drawable", "im_e1")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.im_e2, "drawable", "im_e2")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.im_e3, "drawable", "im_e3")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.im_e4, "drawable", "im_e4")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.im_e5, "drawable", "im_e5")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.im_e6, "drawable", "im_e6")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.im_e7, "drawable", "im_e7")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.im_e8, "drawable", "im_e8")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.im_e9, "drawable", "im_e9")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.im_e10, "drawable", "im_e10")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.im_e11, "drawable", "im_e11")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.im_e12, "drawable", "im_e12")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.im_e13, "drawable", "im_e13")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.im_e14, "drawable", "im_e14")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.im_e15, "drawable", "im_e15")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.im_e16, "drawable", "im_e16")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.im_e17, "drawable", "im_e17")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.im_e18, "drawable", "im_e18")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.im_e19, "drawable", "im_e19")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.im_e20, "drawable", "im_e20")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.im_e21, "drawable", "im_e21")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.im_e22, "drawable", "im_e22")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.im_e23, "drawable", "im_e23")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.im_e24, "drawable", "im_e24")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.im_e25, "drawable", "im_e25")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.im_e26, "drawable", "im_e26")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.im_e27, "drawable", "im_e27")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.im_e28, "drawable", "im_e28")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.im_e29, "drawable", "im_e29")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.im_e30, "drawable", "im_e30"))};

    /* renamed from: b, reason: collision with root package name */
    private Map<String, Integer> f4183b;

    /* renamed from: c, reason: collision with root package name */
    private String[] f4184c;
    private List<String> d;

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if ((r0.length == 0) != false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LocalSmallEmojiAdapter(android.content.Context r5) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r5, r0)
            r4.<init>()
            java.lang.String[] r0 = r4.f4184c
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L20
            int r0 = r0.length
            if (r0 != 0) goto L1d
            r0 = 1
            goto L1e
        L1d:
            r0 = 0
        L1e:
            if (r0 == 0) goto L21
        L20:
            r2 = 1
        L21:
            if (r2 == 0) goto L37
            android.content.res.Resources r5 = com.volcengine.zeus.transform.ZeusTransformUtils.getResources(r5, r1)
            int r0 = com.byted.broadcast.lite.R.array.im_emoji_index_name
            java.lang.String r1 = "array"
            java.lang.String r2 = "im_emoji_index_name"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r1, r2)
            java.lang.String[] r5 = r5.getStringArray(r0)
            r4.f4184c = r5
        L37:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.emoji.LocalSmallEmojiAdapter.<init>(android.content.Context):void");
    }

    /* compiled from: LocalSmallEmojiAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/emoji/LocalSmallEmojiAdapter$Companion;", "", "()V", "FORMAT_EMOJI_ID_NAME", "", "localRes", "", "", "[Ljava/lang/Integer;", "liveemoji-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.emoji.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    @Override // com.bytedance.android.live.emoji.ISmallEmojiAdapter
    public List<com.bytedance.android.live.base.model.d.a> a(int i, int i2) {
        ArrayList arrayList = new ArrayList();
        int i3 = i2 + i;
        while (i < i3) {
            com.bytedance.android.live.base.model.d.a aVar = new com.bytedance.android.live.base.model.d.a();
            aVar.b(b(i));
            aVar.a(a(i));
            arrayList.add(aVar);
            i++;
        }
        return (List) ZeusTransformUtils.preCheckCast(arrayList, List.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.emoji.ISmallEmojiAdapter
    public List<com.bytedance.android.live.base.model.d.a> a(List<String> list, int i) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 == null) {
            return (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        }
        b();
        ArrayList arrayList = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
            if (a(str) > 0) {
                arrayList.add(str);
            }
        }
        if (arrayList.size() < i) {
            List<String> list3 = this.d;
            if (list3 == null) {
                l.a();
            }
            Iterator<String> it2 = list3.iterator();
            while (it2.hasNext()) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, "com.byted.broadcast.lite");
                if (!arrayList.contains(str2)) {
                    arrayList.add(str2);
                }
                if (arrayList.size() >= i) {
                    break;
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            String str3 = (String) ZeusTransformUtils.preCheckCast(it3.next(), String.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.base.model.d.a aVar = new com.bytedance.android.live.base.model.d.a();
            aVar.b(str3);
            aVar.a(a(str3));
            arrayList2.add(aVar);
        }
        return (List) ZeusTransformUtils.preCheckCast(arrayList2, List.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.emoji.ISmallEmojiAdapter
    public int a() {
        b();
        List<String> list = this.d;
        if (list == null) {
            l.a();
        }
        return list.size();
    }

    @Override // com.bytedance.android.live.emoji.ISmallEmojiAdapter
    public Drawable a(Context context, String str) {
        int a2;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return null;
        }
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        if ((charSequence == null || charSequence.length() == 0) || (a2 = a(str)) <= 0) {
            return null;
        }
        return ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getDrawable(a2);
    }

    private final int a(int i) {
        if (i < 0) {
            return 0;
        }
        Integer[] numArr = e;
        if (i < numArr.length) {
            return numArr[i].intValue();
        }
        return 0;
    }

    private final String b(int i) {
        b();
        List<String> list = this.d;
        return (list == null || i >= list.size()) ? "" : (String) ZeusTransformUtils.preCheckCast(list.get(i), String.class, "com.byted.broadcast.lite");
    }

    private final int a(String str) {
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            return 0;
        }
        b();
        Map<String, Integer> map = this.f4183b;
        if (map == null) {
            l.a();
        }
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(map.get(str), Integer.class, "com.byted.broadcast.lite");
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    private final void b() {
        boolean z;
        String[] a2;
        String[] strArr = this.f4184c;
        if (strArr != null) {
            if (!(strArr.length == 0)) {
                z = false;
                if (z && this.f4183b == null) {
                    this.d = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
                    String[] strArr2 = this.f4184c;
                    if (strArr2 == null) {
                        l.a();
                    }
                    this.f4183b = (Map) ZeusTransformUtils.preCheckCast(new HashMap(strArr2.length), Map.class, "com.byted.broadcast.lite");
                    String[] strArr3 = this.f4184c;
                    if (strArr3 == null) {
                        l.a();
                    }
                    for (String str : strArr3) {
                        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")) && (a2 = b.a(str, "\\|", 2)) != null && a2.length >= 2) {
                            int parseInt = Integer.parseInt(a2[0]);
                            Map<String, Integer> map = this.f4183b;
                            if (map == null) {
                                l.a();
                            }
                            String str2 = a2[1];
                            l.b(str2, "emojiIdAndName[1]");
                            int i = parseInt - 1;
                            map.put(str2, Integer.valueOf(a(i)));
                            List<String> list = this.d;
                            if (list == null) {
                                l.a();
                            }
                            if (list.size() == parseInt) {
                                List<String> list2 = this.d;
                                if (list2 == null) {
                                    l.a();
                                }
                                String str3 = a2[1];
                                l.b(str3, "emojiIdAndName[1]");
                                list2.set(i, str3);
                            } else {
                                List<String> list3 = this.d;
                                if (list3 == null) {
                                    l.a();
                                }
                                String str4 = a2[1];
                                l.b(str4, "emojiIdAndName[1]");
                                list3.add(str4);
                            }
                        }
                    }
                    return;
                }
            }
        }
        z = true;
        if (z) {
        }
    }
}
