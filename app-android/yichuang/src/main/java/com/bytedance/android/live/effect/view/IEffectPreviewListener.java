package com.bytedance.android.live.effect.view;

import kotlin.Metadata;

/* compiled from: IEffectPreviewListener.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0002\u0010\u0004J!\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\u0010\u0006\u001a\f\u0012\u0006\b\u0001\u0012\u00020\b\u0018\u00010\u0007H&¢\u0006\u0002\u0010\tJ3\u0010\n\u001a\u0004\u0018\u00010\u00032\u0010\u0010\u0006\u001a\f\u0012\u0006\b\u0001\u0012\u00020\b\u0018\u00010\u00072\u0010\u0010\u000b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\b\u0018\u00010\u0007H&¢\u0006\u0002\u0010\fJ\u000f\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u000eH\u0016J\u0012\u0010\u0014\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J!\u0010\u0017\u001a\u0004\u0018\u00010\u00032\u0010\u0010\u0006\u001a\f\u0012\u0006\b\u0001\u0012\u00020\b\u0018\u00010\u0007H&¢\u0006\u0002\u0010\tJ\u001f\u0010\u0018\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0003H&¢\u0006\u0002\u0010\u001bJ\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0002\u0010\tJ+\u0010\u001d\u001a\u0004\u0018\u00010\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0002\u0010\fJ\u0017\u0010\u001e\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001f\u001a\u00020\bH&¢\u0006\u0002\u0010 J'\u0010!\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020$H&¢\u0006\u0002\u0010%¨\u0006&"}, d2 = {"Lcom/bytedance/android/live/effect/view/IEffectPreviewListener;", "", "abSettingGroup", "", "()Ljava/lang/Integer;", "addComposerNodes", "nodePaths", "", "", "([Ljava/lang/String;)Ljava/lang/Integer;", "addComposerNodesWithExtra", "extra", "([Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/Integer;", "couldOpenDataSync", "", "()Ljava/lang/Boolean;", "filterItemClick", "", "pos", "isVideo", "onInsertEffectChanger", "insertEffect", "Lcom/ss/android/ugc/effectmanager/effect/model/Effect;", "removeComposerNodes", "setComposerMode", "i", "i1", "(II)Ljava/lang/Integer;", "setComposerNodes", "setComposerNodesWithExtra", "setComposerResourcePath", "path", "(Ljava/lang/String;)Ljava/lang/Integer;", "updateComposerNode", "nodeTag", "nodeValue", "", "(Ljava/lang/String;Ljava/lang/String;F)Ljava/lang/Integer;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.view.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IEffectPreviewListener {
    Integer a(int i, int i2);

    Integer a(String str);

    Integer a(String[] strArr);

    void a(int i);

    boolean a();

    Boolean b();

    Integer b(String[] strArr);

    Integer c();

    Integer c(String[] strArr);
}
